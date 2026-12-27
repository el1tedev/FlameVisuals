package ru.flamevisuals.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.lwjgl.glfw.GLFW;

public class FlameVisualsClient implements ClientModInitializer {

    private static boolean wasRightShiftPressed = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.getWindow() == null) return;

            long windowHandle = client.getWindow().handle();
            boolean isPressed = GLFW.glfwGetKey(windowHandle, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;

            if (isPressed && !wasRightShiftPressed) {
                if (client.screen == null) {
                    client.setScreen(new FlameClickGui());
                } else if (client.screen instanceof FlameClickGui) {
                    client.setScreen(null);
                }
            }

            wasRightShiftPressed = isPressed;
        });
    }
}
