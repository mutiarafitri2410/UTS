// Cyborg hanya Agent biasa (tidak bisa hack)
public class Cyborg extends Agent {

    public Cyborg(String name, int hp) {
        super(name, hp);
    }

    // Ultimate skill milik Cyborg
    @Override
    public void ultimateSkill() {
        System.out.println(name + " -> Menembakkan Laser Plasma!");
    }
}