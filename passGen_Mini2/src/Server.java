import java.util.Random;

public class Server {
    public static final String LOWERCASE_CHAR = "abcdefghijklmnopqrstuvwxyz";
    public static final String UPPERCASE_CHAR = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static final String NUMBERS = "1234567890";
    public static final String SPECIAL_CHAR = "!@#$%^&*()[]{}:';,.<>/?|";

    private final Random random;


    public Server() {
        random = new Random();
    }
    public String generatePass(int length, boolean incUppercase, boolean incLowercase, boolean incNumbers, boolean incSpecial){
        StringBuilder passBuilder = new StringBuilder();
        String validChar = "";
        if(incLowercase) validChar += LOWERCASE_CHAR;
        if(incUppercase) validChar += UPPERCASE_CHAR;
        if(incNumbers) validChar += NUMBERS;
        if(incSpecial) validChar += SPECIAL_CHAR;

        for(int i=0; i<length; i++){
            int randomIndex = random.nextInt(validChar.length());
            char randomChar = validChar.charAt(randomIndex);
            passBuilder.append(randomChar);
        }
        return passBuilder.toString();
    }
}
