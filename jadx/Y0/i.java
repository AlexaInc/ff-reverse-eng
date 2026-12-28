package Y0;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f3431a;

    /* renamed from: b, reason: collision with root package name */
    private final int f3432b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3433c;

    public i(String str, int i5, int i6) {
        Intrinsics.checkNotNullParameter(str, "workSpecId");
        this.f3431a = str;
        this.f3432b = i5;
        this.f3433c = i6;
    }

    public final int a() {
        return this.f3432b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.a(this.f3431a, iVar.f3431a) && this.f3432b == iVar.f3432b && this.f3433c == iVar.f3433c;
    }

    public int hashCode() {
        return (((this.f3431a.hashCode() * 31) + this.f3432b) * 31) + this.f3433c;
    }

    public String toString() {
        return "SystemIdInfo(workSpecId=" + this.f3431a + ", generation=" + this.f3432b + ", systemId=" + this.f3433c + ')';
    }
}
