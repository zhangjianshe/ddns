package cn.cangling;

import cn.cangling.args.MainArg;
import cn.cangling.util.SSLUtil;
import org.nutz.log.Logs;
import picocli.CommandLine;

public class App {
    public static void main(String[] args) {
        Logs.setAdapter(Logs.NOP_ADAPTER);
        SSLUtil.trustAllCerts();
        MainArg mainArg = new MainArg();
        int exitCode = new CommandLine(mainArg).execute(args);
        System.exit(exitCode);
    }
}
