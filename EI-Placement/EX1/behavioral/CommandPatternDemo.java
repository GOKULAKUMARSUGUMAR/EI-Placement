package exercise1.behavioral;

import java.util.*;

public class CommandPatternDemo {
    public static void runDemo() {
        Light light = new Light();
        Command switchOn = () -> light.on();
        Command switchOff = () -> light.off();

        List<Command> commands = Arrays.asList(switchOn, switchOff, switchOn);
        for(Command cmd : commands) cmd.execute();
    }
}
