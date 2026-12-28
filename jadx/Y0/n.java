package Y0;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    private final String f3441a;

    /* renamed from: b, reason: collision with root package name */
    private final int f3442b;

    public n(String str, int i5) {
        Intrinsics.checkNotNullParameter(str, "workSpecId");
        this.f3441a = str;
        this.f3442b = i5;
    }

    public final int a() {
        return this.f3442b;
    }

    public final String b() {
        return this.f3441a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.a(this.f3441a, nVar.f3441a) && this.f3442b == nVar.f3442b;
    }

    public int hashCode() {
        return (this.f3441a.hashCode() * 31) + this.f3442b;
    }

    public String toString() {
        return "WorkGenerationalId(workSpecId=" + this.f3441a + ", generation=" + this.f3442b + ')';
    }
}
