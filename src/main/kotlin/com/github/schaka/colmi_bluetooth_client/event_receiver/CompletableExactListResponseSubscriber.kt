package com.github.schaka.colmi_bluetooth_client.event_receiver

import com.github.schaka.colmi_bluetooth_client.ResponseDelegate
import com.github.schaka.colmi_bluetooth_client.ResponsePacket
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executors
import java.util.concurrent.Flow

/**
 * Collects elements until no new elements are received for <timeout> milliseconds.
 */
class CompletableExactListResponseSubscriber<T>(
    private val commandId: Byte,
    private val size: Int,
    private val parser: (ResponsePacket) -> T = ResponseDelegate::convert
): Flow.Subscriber<ResponsePacket> {

    private var subscription: Flow.Subscription? = null
    private val future = CompletableFuture<List<T>>()
    private val results = ArrayList<T>(size)

    override fun onSubscribe(subscription: Flow.Subscription?) {
        this.subscription = subscription
        this.subscription?.request(size.toLong())
    }

    override fun onNext(item: ResponsePacket) {
        if (this.commandId == item.commandId) {
            try {
                val parsedResult = parser.invoke(item)
                results.add(parsedResult)
                if (results.size == size) {
                    future.complete(results)
                }
            } catch (e: Exception) {
                future.completeExceptionally(e)
            }
        } else {
            // If it's not the commandId we're looking for, request more
            subscription?.request(1)
        }
    }

    override fun onError(throwable: Throwable) {
        future.completeExceptionally(throwable)
    }

    override fun onComplete() {
        if (!future.isDone) {
            future.completeExceptionally(
                IllegalStateException("Publisher completed without delivering expected response for commandId: $commandId")
            )
        }
    }

    fun toCompletableFuture(): CompletableFuture<List<T>> {
        return future
    }
}