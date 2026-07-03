import java.util.ArrayList;
import java.util.List;

public class SimulatedRegistration {

    private static final List<String[]> roster = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("  Wazalendo SACCO — Registration Simulator");
        System.out.println("  (Console Dry-Run)");
        System.out.println("==============================================\n");

        System.out.println("TEST 1: Valid member — Joseph Opoka");
        register("AMU-001", "Joseph Opoka", "CJ112233445566", "0702345678", "80000");

        System.out.println("TEST 2: Empty NIN rejected");
        register("AMU-001", "Joseph Opoka", "", "0702345678", "80000");

        System.out.println("TEST 3: NIN too short rejected");
        register("AMU-001", "Joseph Opoka", "CJ11", "0702345678", "80000");

        System.out.println("TEST 4: Phone too short rejected");
        register("AMU-001", "Joseph Opoka", "CJ112233445566", "070234", "80000");

        System.out.println("TEST 5: Non-numeric phone rejected");
        register("AMU-001", "Joseph Opoka", "CJ112233445566", "070234XYZW", "80000");

        System.out.println("TEST 6: Negative deposit rejected");
        register("AMU-001", "Joseph Opoka", "CJ112233445566", "0702345678", "-2000");

        System.out.println("TEST 7: Valid member — Patricia Owino");
        register("AMU-002", "Patricia Owino", "CK987654321098", "0713456789", "150000");

        System.out.println("TEST 8: Zero deposit rejected");
        register("AMU-002", "Patricia Owino", "CK987654321098", "0713456789", "0");

        System.out.println("==============================================");
        System.out.println("  REGISTRATION SUMMARY");
        System.out.println("==============================================");
        System.out.println("  Attempts   : 8");
        System.out.println("  Successful : " + roster.size());
        System.out.println("  Rejected   : " + (8 - roster.size()));
        System.out.println("==============================================\n");

        System.out.println("  REGISTERED MEMBERS:");
        for (String[] rec : roster) {
            System.out.printf("    %s | %-25s | NIN %s | Phone %s | UGX %s%n",
                    rec[0], rec[1], rec[2], rec[3], rec[4]);
        }

        System.out.println("\n==============================================");
        System.out.println("  End of simulation");
        System.out.println("==============================================");
    }

    static void register(String id, String name, String nin,
                         String phone, String depositRaw) {
        System.out.println("  >> " + id + " | " + name + " | " + nin
                + " | " + phone + " | " + depositRaw);

        if (id.isEmpty() || name.isEmpty() || nin.isEmpty()
                || phone.isEmpty() || depositRaw.isEmpty()) {
            System.out.println("  >> FAIL: All fields are required.\n");
            return;
        }

        if (nin.length() != 14) {
            System.out.println("  >> FAIL: NIN must be 14 characters (got "
                    + nin.length() + ").\n");
            return;
        }

        if (!phone.matches("\\d{10}")) {
            System.out.println("  >> FAIL: Phone must be 10 numeric digits.\n");
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(depositRaw);
            if (amount <= 0) {
                System.out.println("  >> FAIL: Deposit must be positive.\n");
                return;
            }
        } catch (NumberFormatException ex) {
            System.out.println("  >> FAIL: Deposit is not a valid number.\n");
            return;
        }

        roster.add(new String[]{id, name, nin, phone,
                String.format("%.0f", amount)});
        System.out.printf("  >> OK: Registered — UGX %,.0f%n%n", amount);
    }
}
