import java.security.SecureRandom;
public class TestCF {
    public static void main(String[] args) {
        SecureRandom random = new SecureRandom();
        int totalFlips = 100000;
        int falseFalseTrue = 0;
        int falseFalseFalse = 0;
        
        boolean prev2 = false;
        boolean prev1 = false;
        boolean hasPrev2 = false;
        boolean hasPrev1 = false;
        
        for (int i = 0; i < totalFlips; i++) {
            boolean current = random.nextBoolean();
            if (hasPrev2 && hasPrev1 && !prev2 && !prev1) {
                if (current) {
                    falseFalseTrue++;
                } else {
                    falseFalseFalse++;
                }
            }
            prev2 = prev1;
            prev1 = current;
            if (hasPrev1) hasPrev2 = true;
            hasPrev1 = true;
        }
        System.out.println("After 2 losses (False, False):");
        System.out.println("Won 3rd (False, False, True): " + falseFalseTrue);
        System.out.println("Lost 3rd (False, False, False): " + falseFalseFalse);
        double winRate = (double) falseFalseTrue / (falseFalseTrue + falseFalseFalse) * 100;
        System.out.println("Win Rate after 2 losses: " + winRate + "%");
    }
}
