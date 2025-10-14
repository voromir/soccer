// In a separate file, e.g., src/MenuOption.java
import java.util.Scanner;
import java.util.function.Consumer;

public enum MenuOption {
    VIEW_PLAYERS(1, "View All Players", League::viewPlayers),
    VIEW_TEAMS(2, "View Team Info", League::viewTeams),
    CREATE_PLAYER(3, "Create Player", League::createPlayer),
    CREATE_TEAM(4, "Create Team", League::createTeam),
    DELETE_PLAYER(5, "Delete Player", League::deletePlayer),
    DELETE_TEAM(6, "Delete Team", League::deleteTeam),
    PLAY_MATCH(7, "Play a Match!", League::playMatch),
    LEAGUE_RESULTS(8, "View League results", League::leagueResults),
    EXIT(9, "Exit", null);

    public final int option;
    public final String description;
    public final Consumer<Scanner> action;

    MenuOption(int option, String description, Consumer<Scanner> action) {
        this.option = option;
        this.description = description;
        this.action = action;
    }

    public static MenuOption fromOption(int option) {
        for (MenuOption mo : values()) {
            if (mo.option == option) return mo;
        }
        return null;
    }
}
