public class UserInfoParser {
    public static void main(String[] args) {
        // Given user data string
        String userData = "USERID:Deepa | FULLNAME:Deepika Mittha | ROLE:Student";

        // Step 1: Extract Full Name
        int fullNameStart = userData.indexOf("FULLNAME:") + "FULLNAME:".length();
        int fullNameEnd = userData.indexOf("|", fullNameStart);
        String fullName = userData.substring(fullNameStart, fullNameEnd).trim();

        // Step 2: Extract Role
        int roleStart = userData.indexOf("ROLE:") + "ROLE:".length();
        String role = userData.substring(roleStart).trim();

        // Bonus: Role in lowercase
        String roleLower = role.toLowerCase();

        // Step 3: Print results
        System.out.println("Full Name: " + fullName);
        System.out.println("Role: " + roleLower);
    }
}
