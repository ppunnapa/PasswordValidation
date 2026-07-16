// ดูโจทย์ spec และวิธีทำใน README.md
public class PasswordValidator {

    static final int MIN_LEN = 8;
    static final int MAX_LEN = 20;

    public static boolean validate(String pw){
        if (pw == null) {
            throw new IllegalArgumentException("Password cannot  be null");
        }
        if (pw.length() < MIN_LEN || pw.length() > MAX_LEN) {
            return false;
        }
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;

        for (int i = 0; i< pw.length(); i++){
            char ch = pw.charAt(i);
            if (ch == ' ') return false;
            if (Character.isUpperCase(ch)) hasUpper = true;
                else if (Character.isLowerCase(ch)) hasLower = true;
                else if (Character.isDigit(ch)) hasDigit = true;
        }
        return hasUpper && hasLower && hasDigit;
    }
}

