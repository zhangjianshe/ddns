package cn.cangling.args;

import cn.cangling.config.ConfigFile;
import cn.cangling.config.Zone;
import org.nutz.lang.Strings;
import picocli.CommandLine;

import java.util.concurrent.Callable;

@CommandLine.Command(
        name = "list",
        mixinStandardHelpOptions = true,
        description = "list current config"
)
public class ConfigList implements Callable<Integer> {
    @Override
    public Integer call() throws Exception {
        ConfigFile load = ConfigFile.load();
        System.out.println("LAST IP:" + load.lastIp);
        for (Zone zone : load.zones) {
            System.out.print("ZONE:" + zone.name);
            if (Strings.isBlank(zone.token)) {
                System.out.println(" TOKEN[ NOT SET  ]");
            } else {
                System.out.println(" TOKEN[" + Strings.dup("*", zone.token.length()) + "]");
            }
            for (String doamin : zone.domains) {
                System.out.println("  " + doamin);
            }
        }
        return 0;
    }
}
