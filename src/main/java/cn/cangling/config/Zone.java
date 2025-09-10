package cn.cangling.config;

import org.nutz.lang.Strings;

import java.util.ArrayList;
import java.util.List;

public class Zone {
    public String token;
    public String name;
    public String id;
    public List<String> domains;
    public Zone() {
        domains = new ArrayList<>();
    }

    public void addDomain(String domain) {
        if(Strings.isBlank(domain)){
            return;
        }
        for(String d:domains){
            if(d.equals(domain)){
                return;
            }
        }
        domains.add(domain);
    }

    public void removeDomain(String domain) {
        if(Strings.isBlank(domain)){
            return;
        }
        domains.remove(domain);
    }
}
