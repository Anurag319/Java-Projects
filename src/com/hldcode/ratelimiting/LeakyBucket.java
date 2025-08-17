package com.hldcode.ratelimiting;

import java.time.Instant;
import java.util.LinkedList;
import java.util.Queue;

//Aspect	                 Token Bucket	                                Leaky Bucket
//Allows Bursts	               ✅ Yes	                                           ❌ No
//Smooths Traffic	      ❌ Not guaranteed	                                   ✅ Yes
//Common Use Case	  API request limits (e.g., AWS, GitHub)	Network traffic shaping (e.g., routers)
//Algorithm Basis	    Add tokens over time	                      Fixed rate leak from request queue


public class LeakyBucket{

    private final long capacity; // max no. of request buckets can hold
    private final double leakRate; // Rate at which requests leak out of the bucket (requests per second)
    Queue<Instant> bucket;
    private Instant lastLeakTimestamp;

    LeakyBucket(long capacity, double leakRate){
        this.capacity = capacity;
        this.leakRate = leakRate;
        this.bucket = new LinkedList<>();
        lastLeakTimestamp = Instant.now();
    }

    public synchronized boolean allowRequest(){
        leak();

        if(bucket.size()<capacity){
            bucket.offer(Instant.now());
            return true;
        }

        return false;
    }

    private void leak(){
        Instant currTime = Instant.now();
        long elapsedMillis = currTime.toEpochMilli()-lastLeakTimestamp.toEpochMilli();
        int leakedItems = (int)(elapsedMillis*leakRate/1000.0);

        for(int i=0;i<leakedItems && !bucket.isEmpty();i++){
            bucket.poll();
        }

        lastLeakTimestamp = currTime;
    }
}


