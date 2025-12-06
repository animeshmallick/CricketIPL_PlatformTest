package testData;

import lombok.Getter;
import lombok.Setter;

@Getter
public class TestData {
    //Customer Credentials
    private final String customerPhone = "1112223334";
    private final String customerName = "Test Account";
    private final String customerPassword = "test_password";

    //Admin Credentials
    private final String adminPhone = "9934311887";
    private final String adminPassword = "123456789";

    @Setter
    private String customerActivationCode = null;
}
