import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Theatre {
    private final int id;
    private final String name;
    private final String location;
    private final List<Show> shows;
    private final Map<Integer, Screen> screens;

    public Theatre(int id, String name, String location) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.shows = new ArrayList<>();
        this.screens = new HashMap<>();
    }

    public void addScreen(Screen screen) {
        screens.put(screen.getScreenId(), screen);
    }

    public void addShow(Show show) {
        shows.add(show);
    }

    public Screen getScreenForShow(Show show) {
        return screens.values().iterator().next();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public List<Show> getShows() { return shows; }
}
