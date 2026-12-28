package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFi1gSDK implements com.appsflyer.internal.AFi1lSDK {

    @org.jetbrains.annotations.NotNull
    private com.appsflyer.internal.platform_extension.PluginInfo getMediationNetwork = new com.appsflyer.internal.platform_extension.PluginInfo(com.appsflyer.internal.platform_extension.Plugin.NATIVE, "6.17.3", null, 4, null);

    @Override // com.appsflyer.internal.AFi1lSDK
    @org.jetbrains.annotations.NotNull
    public final java.util.Map<java.lang.String, java.lang.Object> AFAdRevenueData() {
        java.util.Map<java.lang.String, java.lang.Object> m9 = kotlin.collections.F.m(s7.AbstractC3248u.a("platform", this.getMediationNetwork.getPlugin().getPluginName()), s7.AbstractC3248u.a("version", this.getMediationNetwork.getVersion()));
        if (!this.getMediationNetwork.getAdditionalParams().isEmpty()) {
            m9.put("extras", this.getMediationNetwork.getAdditionalParams());
        }
        return m9;
    }

    @Override // com.appsflyer.internal.AFi1lSDK
    public final void getMediationNetwork(@org.jetbrains.annotations.NotNull com.appsflyer.internal.platform_extension.PluginInfo pluginInfo) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pluginInfo, "");
        this.getMediationNetwork = pluginInfo;
    }
}
