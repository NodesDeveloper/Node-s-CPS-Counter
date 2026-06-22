package nodo.cpscounter;

import java.util.ArrayList;
import java.util.List;

public class ClickTracker {
    private final List<Long> clicks = new ArrayList<>();

    public void addClick() {
        clicks.add(System.currentTimeMillis());
    }

    // İsmi kesinlikle bu şekilde yap
    public int getCps() {
        long now = System.currentTimeMillis();
        clicks.removeIf(time -> now - time > 1000);
        return clicks.size();
    }
}