package com.hldcode.ratelimiting;

import java.time.Instant;
import java.util.LinkedList;
import java.util.Queue;

public class TokenBucket{

    private final long capacity;
    private final double fillRate;
    private double tokens;
    private Instant lastRefillTimeStamp;

    public TokenBucket(long capacity, double fillRate){
        this.capacity = capacity;
        this.fillRate = fillRate;
        this.tokens = capacity;
        lastRefillTimeStamp = Instant.now();
    }

    // whenever a request comes, check if we can fill some token into the bucket
    // synchronised ensure only one thread can access this method
    public synchronized boolean allowRequest(int tokens){
        refill(); // this will help to fill up bucket

        if(this.tokens<tokens){
            return false;
        }

        this.tokens -= tokens;
        return true;
    }

    private void refill(){
        Instant currTime = Instant.now();

        // check how many tokens we can add in the time-lapse from last request to current request
        double tokensToAdd = (currTime.toEpochMilli() - lastRefillTimeStamp.toEpochMilli())*fillRate/1000.0;
        this.tokens = Math.min(capacity,this.tokens+tokensToAdd);
        this.lastRefillTimeStamp = currTime;
    }
}


