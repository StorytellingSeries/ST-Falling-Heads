package com.storyteam.stfallingheads;

import lombok.Builder;
import lombok.Getter;

import java.util.List;
import java.util.Map;

@Getter
@Builder
public class ConfigData {
    private Map<String, Float> dropInitiators;
    private boolean requiredChargedCreeper;
    private boolean customSkullName;
    private String skullName;
    private boolean customSkullLore;
    private List<String> skullLore;
}
