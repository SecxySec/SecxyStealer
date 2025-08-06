package dev.secxy.secxystealer.utils;

import dev.secxy.secxystealer.config.Config;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class IPManager {

    public static String getIP() {
        try {
            HttpURLConnection conn =  (HttpURLConnection) new URL(Config.ipApiUrl).openConnection();
            conn.setRequestMethod("GET");

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()))) {
                return reader.readLine();
            }
        }
        catch (Exception e) {
            return "IP Lookup Failed : " + e.getMessage();
        }
    }
}
