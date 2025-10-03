package com.github.schaka.colmi_bluetooth_client.event_receiver

import com.github.schaka.colmi_bluetooth_client.ResponseDelegate
import com.github.schaka.colmi_bluetooth_client.ResponsePacket
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.Executors
import java.util.concurrent.Flow

/**
 * Collects elements until no new elements are received for <timeout> milliseconds.
 */
class CompletableListResponseSubscriber<T>(
    private val commandId: Byte,
    private val parser: (ResponsePacket) -> T = ResponseDelegate::convert,
    private val timeout: Long = 2000
): Flow.Subscriber<ResponsePacket> {

    private var subscription: Flow.Subscription? = null
    private val future = CompletableFuture<List<T>>()
    private val results = ArrayList<T>()
    private var lastElementHandled = System.currentTimeMillis()

    override fun onSubscribe(subscription: Flow.Subscription?) {
        this.subscription = subscription
        this.subscription?.request(1)
        lastElementHandled = System.currentTimeMillis()
        Executors.newVirtualThreadPerTaskExecutor().submit {
            while(true) {
                if ( System.currentTimeMillis() - lastElementHandled > timeout ) {
                    future.complete(results)
                    subscription?.cancel()
                    break
                }
                Thread.sleep(100)
            }
        }
    }

    override fun onNext(item: ResponsePacket) {
        if (this.commandId == item.commandId) {
            try {
                val parsedResult = parser.invoke(item)
                results.add(parsedResult)
                lastElementHandled = System.currentTimeMillis()
            } catch (e: Exception) {
                future.completeExceptionally(e)
            }
        }
        subscription?.request(1)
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