package com.vk.id.internal.auth.app;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class SilentAuthProviderData {

    @org.jetbrains.annotations.NotNull
    private final android.content.ComponentName componentName;
    private final int weight;

    public SilentAuthProviderData(@org.jetbrains.annotations.NotNull android.content.ComponentName componentName, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(componentName, "componentName");
        this.componentName = componentName;
        this.weight = i9;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.vk.id.internal.auth.app.SilentAuthProviderData)) {
            return false;
        }
        com.vk.id.internal.auth.app.SilentAuthProviderData silentAuthProviderData = (com.vk.id.internal.auth.app.SilentAuthProviderData) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.componentName, silentAuthProviderData.componentName) && this.weight == silentAuthProviderData.weight;
    }

    @org.jetbrains.annotations.NotNull
    public final android.content.ComponentName getComponentName() {
        return this.componentName;
    }

    public final int getWeight() {
        return this.weight;
    }

    public int hashCode() {
        return (this.componentName.hashCode() * 31) + this.weight;
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "SilentAuthProviderData(componentName=" + this.componentName + ", weight=" + this.weight + ")";
    }
}
