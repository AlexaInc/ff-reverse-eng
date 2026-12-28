package Y0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: Y0.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0416d {

    /* renamed from: a, reason: collision with root package name */
    private final String f3426a;

    /* renamed from: b, reason: collision with root package name */
    private final Long f3427b;

    public C0416d(String str, Long l5) {
        Intrinsics.checkNotNullParameter(str, "key");
        this.f3426a = str;
        this.f3427b = l5;
    }

    public final String a() {
        return this.f3426a;
    }

    public final Long b() {
        return this.f3427b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0416d)) {
            return false;
        }
        C0416d c0416d = (C0416d) obj;
        return Intrinsics.a(this.f3426a, c0416d.f3426a) && Intrinsics.a(this.f3427b, c0416d.f3427b);
    }

    public int hashCode() {
        int hashCode = this.f3426a.hashCode() * 31;
        Long l5 = this.f3427b;
        return hashCode + (l5 == null ? 0 : l5.hashCode());
    }

    public String toString() {
        return "Preference(key=" + this.f3426a + ", value=" + this.f3427b + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0416d(String str, boolean z5) {
        this(str, Long.valueOf(z5 ? 1L : 0L));
        Intrinsics.checkNotNullParameter(str, "key");
    }
}
