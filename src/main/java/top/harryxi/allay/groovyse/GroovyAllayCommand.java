package top.harryxi.allay.groovyse;
import org.allaymc.api.command.Command;
import org.allaymc.api.command.tree.CommandTree;

public class GroovyAllayCommand extends Command {

    public GroovyAllayCommand() {
        super("gvs", "command of GroovyAllay", "groovyse.command");
    }

    @Override
    public boolean isServerSideOnly() {
        return true;
    }

    @Override
    public void prepareCommandTree(CommandTree tree) {

    }
}
