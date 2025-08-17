package com.learnmultithread.ThreadPools;



// Thread pools are important because
// 1. Resource management (no need to create and destroy and check whether memory is left or not)
// 2. Response time (already resource is preallocated, so serving becomes fast)
// 3. Control over thread count (Handles threads in a controlled manner)


// Executors framework in java

// part of the java.util.concurrent package to simplify the development of concurrent applications by abstracting away
// many of the complexities involved in creating and managing thread

// Problems before this framework
// 1. Manual thread management
// 2. Resource management
// 3. Scalability
// 4. Thread reuse
// 5. Error handling

// Executor framework has 3 core interfaces
// 1. Executor
// 2. Executor service
// 3. ScheduledExecutorService


// .submit(return) --> Callable
// .submit() ---> Runnable
// .submit(runnable, return) ---> Runnable, return
// shutdown()
// shutdownNow()
//awaitTermination()
// isShutdown()
// isTerminated()
// invokeAll()
// invokeAll(time)
// invokeAny()


public class Test {
}
