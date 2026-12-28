package co.datadome.sdk;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    private final Z7.e f9473a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f9474b;

    /* renamed from: c, reason: collision with root package name */
    private final String f9475c;

    public p(Z7.e eVar, Map map, String str) {
        Intrinsics.e(eVar, "call");
        Intrinsics.e(map, "headers");
        Intrinsics.e(str, "data");
        this.f9473a = eVar;
        this.f9474b = map;
        this.f9475c = str;
    }

    public final Z7.e a() {
        return this.f9473a;
    }

    public final String b() {
        return this.f9475c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.a(this.f9473a, pVar.f9473a) && Intrinsics.a(this.f9474b, pVar.f9474b) && Intrinsics.a(this.f9475c, pVar.f9475c);
    }

    public int hashCode() {
        Z7.e eVar = this.f9473a;
        int hashCode = (eVar != null ? eVar.hashCode() : 0) * 31;
        Map map = this.f9474b;
        int hashCode2 = (hashCode + (map != null ? map.hashCode() : 0)) * 31;
        String str = this.f9475c;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "SDKCallModel(call=" + this.f9473a + ", headers=" + this.f9474b + ", data=" + this.f9475c + ")";
    }
}
