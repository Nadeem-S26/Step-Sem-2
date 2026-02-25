public class OTPGenerator {
    // Method to generate a 6-digit OTP using Math.random()
    public static int generateOTP() {
        return (int) (Math.random() * 900000) + 100000; // Generates a random number between 100000 and 999999
    }

    // Method to ensure all OTPs are unique
    public static boolean areOTPsUnique(int[] otps) {
        for (int i = 0; i < otps.length; i++) {
            for (int j = i + 1; j < otps.length; j++) {
                if (otps[i] == otps[j]) {
                    return false; // If duplicate is found, OTPs are not unique
                }
            }
        }
        return true; // All OTPs are unique
    }

    public static void main(String[] args) {
        int[] otpArray = new int[10];

        // Generate 10 OTPs and store them in the array
        for (int i = 0; i < 10; i++) {
            otpArray[i] = generateOTP();
        }

        // Display the generated OTPs
        System.out.println("Generated OTPs: ");
        for (int otp : otpArray) {
            System.out.print(otp + " ");
        }
        System.out.println();

        // Validate if all OTPs are unique
        boolean unique = areOTPsUnique(otpArray);
        if (unique) {
            System.out.println("All OTPs are unique.");
        } else {
            System.out.println("Some OTPs are not unique.");
        }
    }
}
