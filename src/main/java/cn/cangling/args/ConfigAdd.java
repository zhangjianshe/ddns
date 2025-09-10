package cn.cangling.args;

import cn.cangling.config.ConfigFile;
import cn.cangling.config.Zone;
import org.nutz.lang.Strings;
import picocli.CommandLine;

import java.util.concurrent.Callable;

@CommandLine.Command(
        name = "add",
        mixinStandardHelpOptions = true,
        description = "add or modify a zone"
)
public class ConfigAdd implements Callable<Integer> {
    @CommandLine.Option(names = {"-z", "--zone"}, description = "The zone to add.", required = true)
    String zone;

    @CommandLine.Option(names = {"-d", "--domain"}, description = "The domain of the zone.")
    String domain;

    @CommandLine.Option(names = {"-t", "--token"}, description = "The token of the zone.")
    String token;

    @CommandLine.Option(names = {"-i", "--id"}, description = "id of the zone.")
    String id;
    @Override
    public Integer call() throws Exception {
        ConfigFile load = ConfigFile.load();
        Zone zoneObj =load.addZone(zone);

        if(!Strings.isBlank(domain)){
            zoneObj.addDomain(domain);
            System.out.println( domain+" added");
        }

        if(!Strings.isBlank(token)){
            token = token.trim();
            if(token.length()>0){
                zoneObj.token = token;
                System.out.println( "TOKEN "+token+" set!");
            }
        }
        if(!Strings.isBlank(id)){
            id = id.trim();
            if(id.length()>0){
                zoneObj.id = id;
                System.out.println( "ID "+id+" set!");
            }
        }
        load.save();
        return 0;
    }
}
