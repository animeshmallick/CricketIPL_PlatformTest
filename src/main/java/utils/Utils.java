package utils;

import pojos.OnHoldInstruction;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Utils {
    private String extractRegex(String text, String regex) {
        Matcher m = Pattern.compile(regex).matcher(text);
        if (m.find()) {
            return m.group(1);
        }
        return null;
    }
    public OnHoldInstruction extract(String instruction){
        String activationRegex = "(?i)ACTIVATE\\s*(\\d+)";
        String receiverRegex = "to\\s*(\\+\\d{1,3}[-]?\\d+)";
        String senderRegex = "mobile number\\s*\\((\\+\\d{1,3}[-]?\\d+)\\)";

        String activation = extractRegex(instruction, activationRegex);
        String receiver = extractRegex(instruction, receiverRegex);
        String sender = extractRegex(instruction, senderRegex);

        return new OnHoldInstruction(activation, sender, receiver);
    }
}
