package com.mixplus.serverGuide.common.storage;

import java.util.List;
import java.util.Map;

public interface ConfigStorage {

    void load();

    void reload();

    void save();

    void setRule(List<String> rule);

    void setInfo(List<String> info);

    void setMethod(Map<String, Object> method);

    ServerGuideConfig get();

    void allClear();
}
