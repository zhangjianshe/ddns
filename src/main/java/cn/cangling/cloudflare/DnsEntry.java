package cn.cangling.cloudflare;

import lombok.Getter;
import lombok.Setter;
import org.nutz.json.Json;
import org.nutz.json.JsonField;

import java.util.List;
import java.util.Map;

@Getter
@Setter
public class DnsEntry {
    private String id;

    private String name;

    private String type;

    private String content;

    private boolean proxiable;

    private boolean proxied;

    private int ttl;

    private Map<String, Object> settings;

    private Map<String, Object> meta;

    private String comment;

    private List<String> tags;

    @JsonField("created_on")
    private String createdOn;

    @JsonField("modified_on")
    private String modifiedOn;
}
