package o2;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: o2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2255a {

    /* renamed from: a, reason: collision with root package name */
    private final String f22702a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f22703b;

    public C2255a(String str, boolean z5) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.f22702a = str;
        this.f22703b = z5;
    }

    public final String a() {
        return this.f22702a;
    }

    public final boolean b() {
        return this.f22703b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2255a)) {
            return false;
        }
        C2255a c2255a = (C2255a) obj;
        return Intrinsics.a(this.f22702a, c2255a.f22702a) && this.f22703b == c2255a.f22703b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.f22702a.hashCode() * 31;
        boolean z5 = this.f22703b;
        int i5 = z5;
        if (z5 != 0) {
            i5 = 1;
        }
        return hashCode + i5;
    }

    public String toString() {
        return "GateKeeper(name=" + this.f22702a + ", value=" + this.f22703b + ")";
    }
}
