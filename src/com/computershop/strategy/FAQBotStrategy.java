package com.computershop.strategy;

import com.computershop.dto.SupportRequest;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class FAQBotStrategy implements RoutingStrategy {
    private final Map<String,String> faq = new HashMap<>();
    public FAQBotStrategy() {
        faq.put("ram", "If you want to upgrade RAM, check compatibility: DDR4 vs DDR5 and max capacity of your motherboard.");
        faq.put("ssd", "To install an SSD, mount it in the drive bay or M.2 slot and format it in Disk Management.");
        faq.put("warranty", "Our warranty is 1 year for parts and 6 months for labor. Receipts required.");
        faq.put("psu", "Choose a PSU with enough wattage and an 80+ efficiency rating.");
        faq.put("virus", "Run a full antivirus scan and consider reinstalling Windows if infections persist.");
    }

    @Override
    public String assign(SupportRequest req, List<String> availableAgents) {
        String t = req.text.toLowerCase();
        for (String k : faq.keySet()) {
            if (t.contains(k)) {
                return "BOT_REPLY: " + faq.get(k);
            }
        }
        return null;
    }

    @Override public String name() { return "FAQ_BOT"; }
}
