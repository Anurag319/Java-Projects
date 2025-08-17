package com.hldcode.consistenthasing;

// Write a program to create a Consistent Hashing system allowing
// 2.hash function
// 3.add server
// 4.remove server
// 5.get server

// create the servers list
// create hash ring
// assign servers to the hash ring (using hash function)

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;
import java.util.logging.LogManager;

// data structure -
//1. Hash ring - contains mapping of hash value -> server {97-1,188-2,500-3,777-4}
//1. Server set - To save hash value of actual physical servers
//2. Sorted keys - To save hash value of all the servers (physical + virtual) for fast lookups

// Things to decide -
//1. No. of replicas = 3
public class Main {
    public static void main(String[] args) {
        // define servers
        List<String> servers = Arrays.asList("S0","S1","S2","S3","S4","S5");
        ConsistentHashing ch = new ConsistentHashing(servers,3); // this will create servers on ring

        System.out.println("UserA is assigned to: " + ch.getServer("UserA"));
        System.out.println("UserB is assigned to: " + ch.getServer("UserB"));

        // add a server dynamically
        ch.addServer("S6");
        System.out.println("UserA is assigned to: " + ch.getServer("UserA"));

        ch.removerServer("S4");
        System.out.println("UserB is assigned to: " + ch.getServer("UserB"));
    }
}

