import java.util.HashSet;
import java.util.ArrayList;
import java.util.HashMap;

public class GuildSystem {
    public static void main(String[] args) {

        // ========== SET: Pencegah ID Dobel ==========
        HashSet<String> registeredID = new HashSet<>();
        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); // Sengaja dobel — HashSet otomatis mengabaikan duplikat

        System.out.println("=== Registered Members ===");
        System.out.println("Total ID terdaftar: " + registeredID.size());
        // Hasilnya 2, bukan 3, karena Set tidak menyimpan nilai duplikat


        // ========== LIST: History Log Login ==========
        ArrayList<String> loginHistory = new ArrayList<>();
        loginHistory.add("A01 logged in");
        loginHistory.add("A02 logged in");

        System.out.println("\n=== Login History ===");
        for (String log : loginHistory) {
            System.out.println(log);
        }


        // ========== MAP: Database Job Class ==========
        HashMap<String, String> memberJob = new HashMap<>();
        memberJob.put("A01", "Sniper");
        memberJob.put("A02", "Healer");

        System.out.println("\n=== Job Class Lookup ===");
        // Mengambil nilai (Job) berdasarkan Key "A02" secara langsung dari HashMap —
        // .get() bekerja dengan O(1) / instan tanpa perlu iterasi seluruh data
        String jobA02 = memberJob.get("A02");
        System.out.println("Job Class A02: " + jobA02);
    }
}
