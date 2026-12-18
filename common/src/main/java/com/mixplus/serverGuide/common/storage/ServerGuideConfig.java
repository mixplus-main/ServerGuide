package com.mixplus.serverGuide.common.storage;

import java.util.List;
import java.util.Map;

public record ServerGuideConfig(
        List<String> rule,
        Map<String, List<String>> rules,

        List<String> info,
        Map<String, List<String>> infos,

        Map<String, Object> method
) {
}
