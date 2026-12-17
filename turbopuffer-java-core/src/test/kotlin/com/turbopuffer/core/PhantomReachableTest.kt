package com.turbopuffer.core

import java.util.concurrent.Executors
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PhantomReachableTest {

    @Test
    fun closeWhenPhantomReachable_whenObservedIsGarbageCollected_closesCloseable() {
        var closed = false
        val closeable = AutoCloseable { closed = true }

        closeWhenPhantomReachable(
            // Pass an inline object for the object to observe so that it becomes immediately
            // unreachable.
            Any(),
            closeable,
        )

        assertThat(closed).isFalse()

        System.gc()
        Thread.sleep(100)

        assertThat(closed).isTrue()
    }

    @Test
    fun phantomReachableExecutorService_whenGarbageCollected_shutsDownWrappedExecutor() {
        val wrapped = Executors.newCachedThreadPool()

        // Don't hold on to the wrapper so that it becomes immediately unreachable.
        PhantomReachableExecutorService(wrapped)

        // The cleanup runs on another thread some time after garbage collection, so poll for it.
        for (i in 1..50) {
            System.gc()
            if (wrapped.isShutdown) break
            Thread.sleep(100)
        }

        assertThat(wrapped.isShutdown).isTrue()
    }
}
