package co.datadome.sdk;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    private final Z7.InterfaceC0742e f12556a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f12557b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f12558c;

    public p(Z7.InterfaceC0742e call, java.util.Map headers, java.lang.String data) {
        kotlin.jvm.internal.Intrinsics.e(call, "call");
        kotlin.jvm.internal.Intrinsics.e(headers, "headers");
        kotlin.jvm.internal.Intrinsics.e(data, "data");
        this.f12556a = call;
        this.f12557b = headers;
        this.f12558c = data;
    }

    public final Z7.InterfaceC0742e a() {
        return this.f12556a;
    }

    public final java.lang.String b() {
        return this.f12558c;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof co.datadome.sdk.p)) {
            return false;
        }
        co.datadome.sdk.p pVar = (co.datadome.sdk.p) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f12556a, pVar.f12556a) && kotlin.jvm.internal.Intrinsics.a(this.f12557b, pVar.f12557b) && kotlin.jvm.internal.Intrinsics.a(this.f12558c, pVar.f12558c);
    }

    public int hashCode() {
        Z7.InterfaceC0742e interfaceC0742e = this.f12556a;
        int hashCode = (interfaceC0742e != null ? interfaceC0742e.hashCode() : 0) * 31;
        java.util.Map map = this.f12557b;
        int hashCode2 = (hashCode + (map != null ? map.hashCode() : 0)) * 31;
        java.lang.String str = this.f12558c;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "SDKCallModel(call=" + this.f12556a + ", headers=" + this.f12557b + ", data=" + this.f12558c + ")";
    }
}
