## 动态设置 DDNS for cloudflare


## 使用方法

1. 配置客户端访问cloudflare API的 信息
   java -jar ddns.jar config add -z cangling -i<zoneId>  -t<token>
2. 定时更新 cloudflare 数据 编辑一个 crontab
      * * * * *  java -jar ddns.jar update
3. 查看当前配置 
   java -jar ddns.jar config list 
4. 删除当前的配置zonID
   java -jar ddns.jar config remove -t cangling
5. 设置lastIp
   java -jar ddns.jar ip set <ip address>
6. 获取当前的路由配置的本地IP
   java -jar ddns.jar ip 
## 该方法 会获取域名列表  （符合 A类型 并且原来的ip配置为 本地配置的IP），并更新他的内容为 当前获取的IP
   注意不要使用代理配置 http_proxy 或者 https_proxy
   java -jar ddns.jar update -f 会强制更新 不检查当前的IP是否与配置文件中的IP一致