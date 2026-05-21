// Hacker adalah Agent + bisa Hackable
public class Hacker extends Agent implements Hackable {

    public Hacker(String name, int hp) {
        super(name, hp);
    }

    // Ultimate skill milik Hacker
    @Override
    public void ultimateSkill() {
        System.out.println(name + " -> Menyebarkan Virus EMP!");
    }

    // Implementasi interface Hackable
    @Override
    public void bypassFirewall() {
        System.out.println(name + " -> Firewall jebol dalam 3 detik.");
    }
}