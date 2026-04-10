package com.nagaitech.schedule.management.utils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class PazzwordUtils {
	
	public static String encryptPzwd(String input) throws NoSuchAlgorithmException  {
        // 1. Initialize MessageDigest for SHA-256
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        
        // 2. Perform the "encryption" (hashing)
        // Convert input string to bytes and compute the 32-byte hash
        byte[] hashBytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));
        
        // 3. Encode the resulting hash object (byte array) to Base64
        String encodeToString = Base64.getEncoder().encodeToString(hashBytes);
        return encodeToString;
    }

}
