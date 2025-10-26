/**
 * 
 */
package com.gsk.sbjms;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

/**
 * 
 */
@Component
public class MessageReceiver {
	@JmsListener(destination = "your-queue-name")
    public void receiveMessage(String message) {
        System.out.println("Received message: " + message);
    }
}
