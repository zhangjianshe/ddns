package cn.cangling.args;

import picocli.CommandLine;

import java.util.concurrent.Callable;

@CommandLine.Command(
        name = "ddns",
        mixinStandardHelpOptions = true,
        version = "ddns 1.0",
        description = "update ddns for cloudflare.",
        subcommands = {
                ConfigCommand.class,
                IpCommand.class,
                UpdateCommand.class,
        }
)
public class MainArg implements Callable<Integer> {

    public MainArg()
    {

    }

    @Override
    public Integer call() throws Exception {

        return 0;
    }
}
