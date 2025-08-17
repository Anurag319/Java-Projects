package com.hldcode.ratelimiting;

import java.time.Instant;
import java.util.LinkedList;
import java.util.Queue;

// cons : allow request burst, since in a single window, we can get 2x requests
public class FixedWindowCounter{

    private final long maxRequestsPerWindow;
    private final long windowSizeInSeconds;
    private long currWindowStart;
    private long requestCount;

    public FixedWindowCounter(long max_Requests,long windowSizeinSeconds){
        this.maxRequestsPerWindow = max_Requests;
        this.windowSizeInSeconds = windowSizeinSeconds;
        this.currWindowStart = Instant.now().getEpochSecond();
        this.requestCount = 0;
    }

    public boolean allowRequest(){

        long currTimeStamp = Instant.now().getEpochSecond();
        long elapsedTime = currTimeStamp - currWindowStart;

        // Check if we've moved to a new window
        if(elapsedTime>=windowSizeInSeconds){
            currWindowStart = currTimeStamp;
            requestCount = 0;
        }

        if(requestCount<maxRequestsPerWindow){
            requestCount++;
            return true;
        }
        else{
            return false;
        }
    }
}


