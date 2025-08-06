package dev.secxy.secxystealer.utils;

import dev.secxy.secxystealer.config.Config;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

public class SessionManager {

    private static final String userHome = System.getProperty("user.home");

    private SessionManager() {}

    public static File getPrismSession() {
        return resolveSessionFile(Config.prismAccDir);
    }

    public static File getModrinthSession() {
        return resolveSessionFile(Config.modrinthAccDir);
    }

    private static File resolveSessionFile(String relativePath) {
        Path fullPath = Paths.get(userHome, relativePath);
        return fullPath.toFile();
    }
}