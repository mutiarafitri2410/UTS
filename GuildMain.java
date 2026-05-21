public class GuildMain {

    public static void main(String[] args) {

        // UPCASTING: Array bertipe parent class (Agent)
        Agent[] agents = new Agent[2];

        agents[0] = new Hacker("ZeroCool", 100);
        agents[1] = new Cyborg("TitanX", 120);

        System.out.println("=== BATTLE START ===");

        // POLYMORPHISM: dynamic method dispatch
        for (Agent a : agents) {
            a.ultimateSkill();

            // instanceof untuk cek tipe object
            if (a instanceof Hackable) {
                // DOWNCASTING aman
                Hackable h = (Hackable) a;
                h.bypassFirewall();
            }

            System.out.println();
        }

        System.out.println("=== TESTING HP SYSTEM ===");

        // TRY-CATCH untuk custom exception
        try {
            Agent hacker = agents[0];

            // serang sampai HP habis
            hacker.setHp(50);
            System.out.println("HP sekarang: " + hacker.getHp());

            hacker.setHp(-10); // ini akan trigger exception

        } catch (DeadAgentException e) {
            // menangkap custom exception
            System.out.println("EXCEPTION CAUGHT: " + e.getMessage());
        }

        System.out.println("=== PROGRAM FINISH ===");
    }
}