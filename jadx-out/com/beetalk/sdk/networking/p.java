package com.beetalk.sdk.networking;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class p<T> {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f13468a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f13469b;

    public p(T t9, @org.jetbrains.annotations.NotNull java.lang.String dataJson) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dataJson, "dataJson");
        this.f13468a = t9;
        this.f13469b = dataJson;
    }

    public final java.lang.String a() {
        return this.f13469b;
    }

    public final java.lang.Object b() {
        return this.f13468a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.beetalk.sdk.networking.p)) {
            return false;
        }
        com.beetalk.sdk.networking.p pVar = (com.beetalk.sdk.networking.p) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f13468a, pVar.f13468a) && kotlin.jvm.internal.Intrinsics.a(this.f13469b, pVar.f13469b);
    }

    public int hashCode() {
        java.lang.Object obj = this.f13468a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.f13469b.hashCode();
    }

    public java.lang.String toString() {
        return "ParsedResponse(value=" + this.f13468a + ", dataJson=" + this.f13469b + ")";
    }
}
