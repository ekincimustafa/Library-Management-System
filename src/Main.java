import java.util.List;

public class Main {

    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: java Main items.txt users.txt commands.txt");
            return;
        }

        ItemsReader itemsReader = new ItemsReader();
        List<LibraryItems> items = itemsReader.readItems(args[0]);

        UsersReader usersReader = new UsersReader();
        List<Users> users = usersReader.readUsers(args[1]);

        LibrarySystem librarySystem = new LibrarySystem(users, items);
        CommandsReader commandsReader = new CommandsReader(librarySystem);
        commandsReader.processCommands(args[2]);

        OutputWriter outputWriter = new OutputWriter(args[3]);
        outputWriter.writeOutput(librarySystem.getOutputLines());
    }
}