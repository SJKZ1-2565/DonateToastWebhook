package com.sjkz1.donate_toast.webhook;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
public class WebhookController
{
    @PostMapping("/webhook")
    public String handleWebhook(@RequestBody Map<String, Object> payload)
    {
        System.out.println("Received webhook: " + payload);
        return "Webhook received successfully";
    }

    @GetMapping("/")
    public String home()
    {
        return "Webhook receiver is running!";
    }
}
