package com.mixplus.serverGuide.common.storage;

import java.util.List;
import java.util.Map;

public record ServerGuideConfig(
        List<String> rule,
        List<String> info,
        Map<String, Object> method
) {
}
