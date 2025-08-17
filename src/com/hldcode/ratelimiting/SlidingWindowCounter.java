package com.hldcode.ratelimiting;

import java.time.Instant;


//pros
// 1. More accurate than Fixed Window Counter.
// 2. More memory-efficient than Sliding Window Log.
// 3. Smooths out edges between windows.
public class SlidingWindowCounter{

    private final long windowSizeInSeconds;
    private final long maxRequestsPerWindow;
    private long currentWindowStart;
    private long currentWindowCount;
    private long previousWindowCount;

    public SlidingWindowCounter(long windowSizeInSeconds, long maxRequestsPerWindow){
        this.windowSizeInSeconds = windowSizeInSeconds;
        this.maxRequestsPerWindow = maxRequestsPerWindow;
        currentWindowCount = previousWindowCount = 0;
        currentWindowStart = Instant.now().getEpochSecond();
    }


    public synchronized boolean allowRequest(){

        long currTimeStamp = Instant.now().getEpochSecond();
        long elapsedTime = currTimeStamp - currentWindowStart;

        // Check if we've moved to a new window
        if(elapsedTime>=windowSizeInSeconds){
            previousWindowCount = currentWindowCount;
            currentWindowCount = 0;
            currentWindowStart = Instant.now().getEpochSecond();
            elapsedTime = 0;
        }

        // get weighted request count
        double weightedCount = previousWindowCount*((windowSizeInSeconds-elapsedTime)/(double)windowSizeInSeconds)
                + currentWindowCount;

        if(weightedCount<maxRequestsPerWindow){
            currentWindowCount++;
            return  true;
        }
        
        return false;
    }
}
