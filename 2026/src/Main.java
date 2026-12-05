import utils.Day;

import static utils.Logger.info;

import java.io.IOException;

void main() throws IOException {
    var days = new Day[]{
            new Day01(),
            new Day02(),
            new Day03(),
            new Day04(),
            new Day05()
    };

    for (var day : days) {
        info("== Solving " + day.getClass().getSimpleName());
        day.solve();
        info("");
    }
}
