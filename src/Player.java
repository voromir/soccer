public class Player {

    private final String name;
    private final int dorsal;
    private final String position;

    public Player(String name, int dorsal, String position) {
        this.name = name;
        this.dorsal = dorsal;
        this.position = position;
    }

    public String getName() {
        return name;
    }
    public int getDorsal() {
        return dorsal;
    }

    public String getPosition() {
        return position;
    }
}
