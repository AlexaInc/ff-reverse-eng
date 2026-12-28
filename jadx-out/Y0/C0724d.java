package Y0;

/* renamed from: Y0.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0724d {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f5680a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Long f5681b;

    public C0724d(java.lang.String key, java.lang.Long l9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        this.f5680a = key;
        this.f5681b = l9;
    }

    public final java.lang.String a() {
        return this.f5680a;
    }

    public final java.lang.Long b() {
        return this.f5681b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y0.C0724d)) {
            return false;
        }
        Y0.C0724d c0724d = (Y0.C0724d) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f5680a, c0724d.f5680a) && kotlin.jvm.internal.Intrinsics.a(this.f5681b, c0724d.f5681b);
    }

    public int hashCode() {
        int hashCode = this.f5680a.hashCode() * 31;
        java.lang.Long l9 = this.f5681b;
        return hashCode + (l9 == null ? 0 : l9.hashCode());
    }

    public java.lang.String toString() {
        return "Preference(key=" + this.f5680a + ", value=" + this.f5681b + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0724d(java.lang.String key, boolean z9) {
        this(key, java.lang.Long.valueOf(z9 ? 1L : 0L));
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
    }
}
