package cn.cangling.args;

import cn.cangling.config.ConfigFile;
import cn.cangling.config.Zone;
import org.nutz.lang.Strings;
import picocli.CommandLine;

import java.util.concurrent.Callable;

@CommandLine.Command(
        name = "remove",
        mixinStandardHelpOptions = true,
        description = "remove a zone"
)
public class ConfigRemove implements Callable<Integer> {
    @CommandLine.Option(names = {"-z", "--zone"}, description = "The zone to add.", required = true)
    String zone;

    @CommandLine.Option(names = {"-d", "--domain"}, description = "The domain of the zone.")
    String domain;
    @Override
    public Integer call() throws Exception {
        ConfigFile configFile=ConfigFile.load();
        if(Strings.isNotBlank(domain)){
            Zone zone1 = configFile.findZone(zone);
            if(zone1==null){
                System.out.println("zone "+zone+" not found");
                return 1;
            }
            zone1.removeDomain(domain);
            System.out.println("domain "+domain+" removed");
            configFile.save();
        }
        else {
            Zone zone1 = configFile.findZone(zone);
            if (zone1 == null) {
                System.out.println("zone " + zone + " not found");
                return 1;
            }
            configFile.removeZone(zone1);
            System.out.println("zone " + zone1.name + " removed");
            configFile.save();
        }
        return 0;
    }
}
