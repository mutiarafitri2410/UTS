// Class dasar semua Agent
public abstract class Agent {

    protected String name; // bisa diakses subclass
    private int hp;        // ENCAPSULATION: tidak bisa diakses langsung

    // Constructor
    public Agent(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    // Getter HP
    public int getHp() {
        return hp;
    }

    // Setter HP dengan validasi + custom exception
    public void setHp(int hp) throws DeadAgentException {
        if (hp <= 0) {
            // THROW custom exception jika HP habis
            throw new DeadAgentException(name + " telah mati (HP <= 0)!");
        }
        this.hp = hp;
    }

    // Method abstrak wajib di-override
    public abstract void ultimateSkill();
}