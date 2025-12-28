package com.auth.extension;

import java.nio.ByteBuffer;

import com.hivemq.extension.sdk.api.auth.SimpleAuthenticator;
import com.hivemq.extension.sdk.api.auth.parameter.SimpleAuthInput;
import com.hivemq.extension.sdk.api.auth.parameter.SimpleAuthOutput;
import com.hivemq.extension.sdk.api.packets.connect.ConnectPacket;

public class SimpleAuth implements SimpleAuthenticator {

    @Override
    public void onConnect(SimpleAuthInput input, SimpleAuthOutput output) {

        ConnectPacket packet = input.getConnectPacket();

        String username = packet.getUserName().orElse("");

        String password = "";
        if (packet.getPassword().isPresent()) {
            ByteBuffer buffer = packet.getPassword().get();
            byte[] bytes = new byte[buffer.remaining()];
            buffer.get(bytes);
            password = new String(bytes);
        }

        if ("admin".equals(username) && "admin123".equals(password)) {
            output.authenticateSuccessfully();
            System.out.println("Authentication success: " + username);
        } else {
            output.failAuthentication();
            System.out.println("Authentication failed: " + username);
        }
    }
}
