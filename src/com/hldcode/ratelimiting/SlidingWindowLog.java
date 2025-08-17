package com.hldcode.ratelimiting;

import java.time.Instant;
import java.util.LinkedList;
import java.util.Queue;

public class SlidingWindowLog{

    private final long windowSizeInSeconds;   // Size of the sliding window in seconds
    private final long maxRequestsPerWindow;  // Maximum number of requests allowed in the window
    private final Queue<Long> requestLog;     // Log of request timestamps

    SlidingWindowLog(long windowSizeInSeconds, long maxRequestsPerWindow){
        this.windowSizeInSeconds = windowSizeInSeconds;
        this.maxRequestsPerWindow = maxRequestsPerWindow;
        this.requestLog = new LinkedList<>();
    }

    public synchronized boolean allowRequest(){

        long currTimeStamp = Instant.now().getEpochSecond();
        long windowStart = currTimeStamp - windowSizeInSeconds;

        // slide the window and remove all the request before that window
        while(!requestLog.isEmpty() && requestLog.peek()<=windowStart){
            requestLog.poll();
        }

        // check if window is not reached its maximum size
        if(requestLog.size()<maxRequestsPerWindow){
            requestLog.offer(currTimeStamp);
            return true;
        }

        return false;
    }
}


