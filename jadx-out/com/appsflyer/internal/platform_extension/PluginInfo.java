package com.appsflyer.internal.platform_extension;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class PluginInfo {

    @org.jetbrains.annotations.NotNull
    private final java.util.Map<java.lang.String, java.lang.String> additionalParams;

    @org.jetbrains.annotations.NotNull
    private final com.appsflyer.internal.platform_extension.Plugin plugin;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String version;

    public PluginInfo(@org.jetbrains.annotations.NotNull com.appsflyer.internal.platform_extension.Plugin plugin, @org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.String> map) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(plugin, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "");
        this.plugin = plugin;
        this.version = str;
        this.additionalParams = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.appsflyer.internal.platform_extension.PluginInfo copy$default(com.appsflyer.internal.platform_extension.PluginInfo pluginInfo, com.appsflyer.internal.platform_extension.Plugin plugin, java.lang.String str, java.util.Map map, int i9, java.lang.Object obj) {
        if ((i9 & 1) != 0) {
            plugin = pluginInfo.plugin;
        }
        if ((i9 & 2) != 0) {
            str = pluginInfo.version;
        }
        if ((i9 & 4) != 0) {
            map = pluginInfo.additionalParams;
        }
        return pluginInfo.copy(plugin, str, map);
    }

    @org.jetbrains.annotations.NotNull
    public final com.appsflyer.internal.platform_extension.Plugin component1() {
        return this.plugin;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component2() {
        return this.version;
    }

    @org.jetbrains.annotations.NotNull
    public final java.util.Map<java.lang.String, java.lang.String> component3() {
        return this.additionalParams;
    }

    @org.jetbrains.annotations.NotNull
    public final com.appsflyer.internal.platform_extension.PluginInfo copy(@org.jetbrains.annotations.NotNull com.appsflyer.internal.platform_extension.Plugin plugin, @org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.String> map) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(plugin, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "");
        return new com.appsflyer.internal.platform_extension.PluginInfo(plugin, str, map);
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.appsflyer.internal.platform_extension.PluginInfo)) {
            return false;
        }
        com.appsflyer.internal.platform_extension.PluginInfo pluginInfo = (com.appsflyer.internal.platform_extension.PluginInfo) obj;
        return this.plugin == pluginInfo.plugin && kotlin.jvm.internal.Intrinsics.a(this.version, pluginInfo.version) && kotlin.jvm.internal.Intrinsics.a(this.additionalParams, pluginInfo.additionalParams);
    }

    @org.jetbrains.annotations.NotNull
    public final java.util.Map<java.lang.String, java.lang.String> getAdditionalParams() {
        return this.additionalParams;
    }

    @org.jetbrains.annotations.NotNull
    public final com.appsflyer.internal.platform_extension.Plugin getPlugin() {
        return this.plugin;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getVersion() {
        return this.version;
    }

    public final int hashCode() {
        return (((this.plugin.hashCode() * 31) + this.version.hashCode()) * 31) + this.additionalParams.hashCode();
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String toString() {
        return "PluginInfo(plugin=" + this.plugin + ", version=" + this.version + ", additionalParams=" + this.additionalParams + ")";
    }

    public /* synthetic */ PluginInfo(com.appsflyer.internal.platform_extension.Plugin plugin, java.lang.String str, java.util.Map map, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(plugin, str, (i9 & 4) != 0 ? kotlin.collections.F.i() : map);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PluginInfo(@org.jetbrains.annotations.NotNull com.appsflyer.internal.platform_extension.Plugin plugin, @org.jetbrains.annotations.NotNull java.lang.String str) {
        this(plugin, str, null, 4, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(plugin, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
    }
}
