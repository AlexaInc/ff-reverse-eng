package com.vk.id.internal.auth.app;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class VkAuthSilentAuthProvider {

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.app.VkAuthSilentAuthProvider.Companion Companion = new com.vk.id.internal.auth.app.VkAuthSilentAuthProvider.Companion(null);

    @org.jetbrains.annotations.NotNull
    private final java.lang.String appPackage;
    private final java.lang.String appSha;
    private final int weight;

    @kotlin.Metadata
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @org.jetbrains.annotations.NotNull
        public final com.vk.id.internal.auth.app.VkAuthSilentAuthProvider parse(@org.jetbrains.annotations.NotNull org.json.JSONObject json) {
            int i9;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(json, "json");
            java.lang.String string = json.getString("pkg");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            java.lang.String string2 = json.getString("sha256");
            i9 = com.vk.id.internal.auth.app.VkAuthSilentAuthProviderKt.getInt(json, "weight", 0);
            return new com.vk.id.internal.auth.app.VkAuthSilentAuthProvider(string, string2, i9);
        }

        private Companion() {
        }
    }

    public VkAuthSilentAuthProvider(@org.jetbrains.annotations.NotNull java.lang.String appPackage, java.lang.String str, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appPackage, "appPackage");
        this.appPackage = appPackage;
        this.appSha = str;
        this.weight = i9;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.vk.id.internal.auth.app.VkAuthSilentAuthProvider)) {
            return false;
        }
        com.vk.id.internal.auth.app.VkAuthSilentAuthProvider vkAuthSilentAuthProvider = (com.vk.id.internal.auth.app.VkAuthSilentAuthProvider) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.appPackage, vkAuthSilentAuthProvider.appPackage) && kotlin.jvm.internal.Intrinsics.a(this.appSha, vkAuthSilentAuthProvider.appSha) && this.weight == vkAuthSilentAuthProvider.weight;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getAppPackage() {
        return this.appPackage;
    }

    public final java.lang.String getAppSha() {
        return this.appSha;
    }

    public final int getWeight() {
        return this.weight;
    }

    public int hashCode() {
        int hashCode = this.appPackage.hashCode() * 31;
        java.lang.String str = this.appSha;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.weight;
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "VkAuthSilentAuthProvider(appPackage=" + this.appPackage + ", appSha=" + this.appSha + ", weight=" + this.weight + ")";
    }
}
