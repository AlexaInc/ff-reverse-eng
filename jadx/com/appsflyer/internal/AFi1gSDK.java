package com.appsflyer.internal;

import com.appsflyer.internal.platform_extension.Plugin;
import com.appsflyer.internal.platform_extension.PluginInfo;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFi1gSDK implements AFi1lSDK {

    @NotNull
    private PluginInfo getMediationNetwork = new PluginInfo(Plugin.NATIVE, "6.17.3", null, 4, null);

    @Override // com.appsflyer.internal.AFi1lSDK
    @NotNull
    public final Map<String, Object> AFAdRevenueData() {
        Map<String, Object> m5 = kotlin.collections.F.m(new Pair[]{s7.u.a("platform", this.getMediationNetwork.getPlugin().getPluginName()), s7.u.a("version", this.getMediationNetwork.getVersion())});
        if (!this.getMediationNetwork.getAdditionalParams().isEmpty()) {
            m5.put("extras", this.getMediationNetwork.getAdditionalParams());
        }
        return m5;
    }

    @Override // com.appsflyer.internal.AFi1lSDK
    public final void getMediationNetwork(@NotNull PluginInfo pluginInfo) {
        Intrinsics.checkNotNullParameter(pluginInfo, "");
        this.getMediationNetwork = pluginInfo;
    }
}
