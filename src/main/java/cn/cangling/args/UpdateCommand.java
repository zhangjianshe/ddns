package cn.cangling.args;

import cn.cangling.cloudflare.DnsEntry;
import cn.cangling.config.ConfigFile;
import cn.cangling.config.Zone;
import org.nutz.http.*;
import org.nutz.json.Json;
import org.nutz.lang.Lang;
import org.nutz.lang.Strings;
import org.nutz.lang.util.NutType;
import org.nutz.mapl.Mapl;
import picocli.CommandLine;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.*;
import java.util.concurrent.Callable;

@CommandLine.Command(
        name = "update",
        description = "update config to cloudflare"
)
public class UpdateCommand implements Callable<Integer> {
    @CommandLine.Option(names = {"-f", "--force"}, description = "是否强制更新")
    boolean force = false;
    @Override
    public Integer call() throws Exception {
        ConfigFile cfg = ConfigFile.load();
        String newIp = "";
        try {
            newIp = getNewIp();
        } catch (Exception e) {
            System.out.println("ERROR GET NEW IP:" + e.getMessage());
        }

        if(!force) {
            if (Strings.isBlank(newIp) || Objects.equals(newIp, cfg.lastIp)) {
                System.out.println("无需更改");
                return 0;
            }
        }

        for (Zone zone : cfg.zones) {

            List<DnsEntry> entries = listZoneDns(zone, cfg.lastIp);
            if (Lang.isEmpty(entries)) {
                System.out.println("no entries found");
                return 0;
            }

            for (DnsEntry entry : entries) {
                System.out.println("process entry:" + entry.getName() + "\t" + entry.getType());
                entry.setContent(newIp);
                modifyDns(zone.id, zone.token, entry);
            }
        }
        cfg.lastIp = newIp;
        cfg.save();
        return 0;
    }

    private List<DnsEntry> listZoneDns(Zone zone, String lastIp) {
        String zoneId = zone.id;
        String token = zone.token;
        String url = String.format("https://api.cloudflare.com/client/v4/zones/%s/dns_records", zoneId);
        Header header = Header.create();
        header.set("Authorization", "Bearer " + token);
        Map<String, Object> parames = new HashMap<>();
        parames.put("type", "A");
        parames.put("content", lastIp);
        Response response = Sender.create(Request.get(url).setParams(parames).setHeader(header)).setTimeout(50000).setConnTimeout(50000).send();
        if (response.getStatus() != 200) {
            System.out.println("ERROR GET NEW IP:" + response.getContent());
            return new ArrayList<>();
        } else {
            Object object = Json.fromJson(response.getContent());
            Object result = Mapl.cell(object, "result");
            List<DnsEntry> entries = (List<DnsEntry>) Mapl.maplistToObj(result, NutType.list(DnsEntry.class));
            return entries;
        }
    }

    private void modifyDns(String zoneId, String token, DnsEntry entry) {
        String dnsId = entry.getId();
        String url = String.format("https://api.cloudflare.com/client/v4/zones/%s/dns_records/%s", zoneId, dnsId);
        Header header = Header.create();
        header.set("Authorization", "Bearer " + token);
        Response response = Sender.create(Request.create(url, Request.METHOD.PUT).setData(Json.toJson(entry)).setHeader(header)).setTimeout(50000).setConnTimeout(50000).send();
        if (response.getStatus() != 200) {
            System.out.println("modifyDns " + entry.getName() + "failed");
        } else {
            System.out.println("modifyDns " + entry.getName() + "success");
        }
    }


    private String getNewIp() {
        String ipUrl = "https://myip.mapway.cn";

        Http.disableJvmHttpsCheck();
        String proxy = System.getenv("http_proxy");
        String proxys = System.getenv("https_proxy");

        String host = "";
        int port = 0;
        if (Strings.isNotBlank(proxy)) {
            // general http_proxy=http://localhost::7890
            URL url = null;
            try {
                url = new URL(proxy);
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            }
            host = url.getHost();
            port = url.getPort();
        } else if (Strings.isNotBlank(proxys)) {
            // general http_proxy=http://localhost::7890
            URL url = null;
            try {
                url = new URL(proxys);
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            }
            host = url.getHost();
            port = url.getPort();
        }

        if (Strings.isNotBlank(host)) {
            Http.setHttpProxy(host, port);
            System.out.println("set http proxy" + host + ":" + port);
        }
        Response response = Http.get(ipUrl, Header.create(), 5000);
        if (response.isOK()) {
            response.getContent();
        } else {
            throw new RuntimeException(response.getContent());
        }
        return "";
    }
}
