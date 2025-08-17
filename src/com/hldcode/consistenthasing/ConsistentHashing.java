package com.hldcode.consistenthasing;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

public class ConsistentHashing{

    private final int numReplicas;
    private final TreeMap<Long,String> ring;
    private final Set<String> servers;

    public ConsistentHashing(List<String> servers, int numReplicas){
        // create ring (key : hash value, value : serverName)
        // server set (set of physical servers)
        // sorted keys
        this.numReplicas = numReplicas;
        this.ring = new TreeMap<>();
        this.servers = new HashSet<>();

        for(String server : servers){
            addServer(server);
        }
    }

    public void addServer(String server){
        servers.add(server);
        for(int i=0;i<numReplicas;i++){
            long hash = Hash(server + "_" + i);
            ring.put(hash,server);
        }
        printRing();
    }

    public void removerServer(String server){
        servers.remove(server);
        for(int i=0;i<numReplicas;i++){
            long hash = Hash(server + "_" + i);
            ring.remove(hash);
        }
        printRing();
    }

    private long Hash(String key){
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            md.update(key.getBytes());
            byte[] digest = md.digest();
            //This is the core logic. Let’s break it down:
            //What it does:
            //Extracts the first 4 bytes (32 bits) from the 16-byte MD5 hash.
            //Combines them into a single 32-bit integer (but cast to long for return type compatibility).

            //Why & 0xFF?
            //In Java, bytes are signed (range -128 to 127), but we want to treat them as unsigned.
            //& 0xFF masks out the sign bit, effectively converting a signed byte to an unsigned int.

            //Example:
            //Suppose the first 4 bytes of digest are:
            //[0x12, 0x34, 0x56, 0x78] // hex
            //Then the result will be:
            //(0x12 << 24) | (0x34 << 16) | (0x56 << 8) | 0x78
            //= 0x12345678 (305419896 in decimal)
            return ((long)(digest[0] & 0xFF) << 24) | ((long)(digest[1] & 0xFF) <<16) |
                    ((long)(digest[2] & 0xFF) << 8) | ((long)(digest[3] & 0xFF));
        }catch (NoSuchAlgorithmException ex){
            throw new RuntimeException("MD5 algorithm not found", ex);
        }
    }

    public String getServer(String key){
        if(ring.isEmpty()){
            return null; // No servers
        }

        long hash = Hash(key);
        System.out.println("Hash for key " + key + " is " + hash);

        // Find the closest server in a clockwise direction
        Map.Entry<Long,String> entry = ring.ceilingEntry(hash);
        if(entry == null){
            // if we are not getting any value, it is itself the highest value on the ring, so return first node from the ring
            entry = ring.firstEntry();
        }
        return entry.getValue();
    }

    private void printRing(){
//        for(Map.Entry<Long,String> entry : ring.entrySet()){
//            Long hash = entry.getKey();
//            String server = entry.getValue();
//
//            System.out.println("Server " + server + " is mapped to " + hash);
//        }
//        System.out.println("\n");
    }
}
