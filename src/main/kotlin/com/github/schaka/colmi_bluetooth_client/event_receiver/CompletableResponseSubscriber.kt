package com.github.schaka.colmi_bluetooth_client.event_receiver

import com.github.schaka.colmi_bluetooth_client.command.ResponseDelegate
import com.github.schaka.colmi_bluetooth_client.command.ResponsePacket
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Flow

class CompletableResponseSubscriber<T>(
    private val commandId: Byte,
    private val parser: (ResponsePacket) -> T = ResponseDelegate::convert
): Flow.Subscriber<ResponsePacket> {

    private var subscription: Flow.Subscription? = null
    private val future = CompletableFuture<T>()

    override fun onSubscribe(subscription: Flow.Subscription?) {
        this.subscription = subscription
        this.subscription?.request(1)

    }

    override fun onNext(item: ResponsePacket) {
        if (this.commandId == item.commandId) {
            try {
                val parsedResult = parser.invoke(item)
                future.complete(parsedResult)
            } catch (e: Exception) {
                future.completeExceptionally(e)
            } finally {
                // Ensure subscription is cancelled once we have our response
                subscription?.cancel()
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

    fun toCompletableFuture(): CompletableFuture<T> {
        return future
    }
}