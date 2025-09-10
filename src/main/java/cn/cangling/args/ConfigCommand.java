package cn.cangling.args;

import picocli.CommandLine;

import java.util.concurrent.Callable;

@CommandLine.Command(
        name = "config",
        mixinStandardHelpOptions = true,
        description = "config operation",
        subcommands = {
                ConfigList.class,
                ConfigAdd.class,
                ConfigRemove.class,
        }

)
public class ConfigCommand  implements Callable<Integer> {
    @Override
    public Integer call() throws Exception {

        return 0;
    }
}
