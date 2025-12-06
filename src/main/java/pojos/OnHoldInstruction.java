package pojos;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class OnHoldInstruction {
    private String activationCode;
    private String senderPhone;
    private String receiverNumber;
}
