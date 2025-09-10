package cn.cangling.args;

import cn.cangling.config.ConfigFile;
import org.nutz.http.Header;
import org.nutz.http.Http;
import org.nutz.http.Response;
import org.nutz.lang.Strings;
import picocli.CommandLine;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.Callable;

@CommandLine.Command(
        name = "ip",
        description = "get local out ip"
)
public class IpCommand implements Callable<Integer> {
    @CommandLine.Option(names = {"-s", "--set"}, description = "是否设置新的ip")
    String set;

    @Override
    public Integer call() throws Exception {
        if (!Strings.isBlank(set)) {
            ConfigFile configFile = ConfigFile.load();
            configFile.lastIp = set;
            configFile.save();
            System.out.println("last ip has been set to :" + set);
        } else {
            showIp();
        }
        return 0;
    }

    private void showIp() throws MalformedURLException {
        String ipUrl = "https://myip.mapway.cn";

        Http.disableJvmHttpsCheck();
        String proxy = System.getenv("http_proxy");
        String proxys = System.getenv("https_proxy");

        String host = "";
        int port = 0;
        if (Strings.isNotBlank(proxy)) {
            // general http_proxy=http://localhost::7890
            URL url = new URL(proxy);
            host = url.getHost();
            port = url.getPort();
        } else if (Strings.isNotBlank(proxys)) {
            // general http_proxy=http://localhost::7890
            URL url = new URL(proxys);
            host = url.getHost();
            port = url.getPort();
        }

        if (Strings.isNotBlank(host)) {
            Http.setHttpProxy(host, port);
            System.out.println("set http proxy" + host + ":" + port);
        }
        Response response = Http.get(ipUrl, Header.create(), 5000);
        if (response.isOK()) {
            System.out.println(response.getContent());
        } else {
            System.out.println(response.getContent());
        }
    }
}
