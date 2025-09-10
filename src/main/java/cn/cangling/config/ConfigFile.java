package cn.cangling.config;

import org.nutz.json.Json;
import org.nutz.json.JsonFormat;
import org.nutz.lang.Strings;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ConfigFile {
    public String lastIp;
    public List<Zone> zones;

    public ConfigFile() {
        zones = new ArrayList<>();
    }

    public static ConfigFile load() {
        //从配置文件中读取 如果不存在 就创建一个
        String homeDir = sureHomeDir();
        Path configFile = Path.of(homeDir, "config.json");
        File file = configFile.toFile();
        if (!file.exists()) {
            return new ConfigFile();
        }
        return Json.fromJson(ConfigFile.class, org.nutz.lang.Files.read(file));
    }

    private static String sureHomeDir() {
        String homeDir = System.getProperty("user.home");
        Path path = Path.of(homeDir, ".ddns");
        try {
            Files.createDirectories(path);
            return path.toString();
        } catch (IOException e) {
            System.out.println(e.getMessage());
            System.exit(1);
            return "";
        }
    }

    public void save() {
        //从配置文件中读取 如果不存在 就创建一个
        String homeDir = sureHomeDir();
        Path configFile = Path.of(homeDir, "config.json");
        org.nutz.lang.Files.write(configFile.toFile(), Json.toJson(this, JsonFormat.nice()));
    }

    public Zone findZone(String zone) {
        if (Strings.isBlank(zone)) {
            return null;
        }
        for (Zone z : zones) {
            if (z.name.equals(zone)) {
                return z;
            }
        }
        return null;
    }

    public Zone addZone(String zone) {
        Zone z = findZone(zone);
        if (z == null) {
            z = new Zone();
            z.name = zone;
            zones.add(z);
        }
        return z;
    }

    public void removeZone(Zone zone1) {
        zones.remove(zone1);
    }
}
