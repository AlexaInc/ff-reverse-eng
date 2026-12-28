package T5;

/* renamed from: T5.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C0629e {

    /* renamed from: a, reason: collision with root package name */
    private final T5.EnumC0628d f4517a;

    /* renamed from: b, reason: collision with root package name */
    private final T5.EnumC0628d f4518b;

    /* renamed from: c, reason: collision with root package name */
    private final double f4519c;

    public C0629e(T5.EnumC0628d performance, T5.EnumC0628d crashlytics, double d9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(performance, "performance");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(crashlytics, "crashlytics");
        this.f4517a = performance;
        this.f4518b = crashlytics;
        this.f4519c = d9;
    }

    public final T5.EnumC0628d a() {
        return this.f4518b;
    }

    public final T5.EnumC0628d b() {
        return this.f4517a;
    }

    public final double c() {
        return this.f4519c;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T5.C0629e)) {
            return false;
        }
        T5.C0629e c0629e = (T5.C0629e) obj;
        return this.f4517a == c0629e.f4517a && this.f4518b == c0629e.f4518b && java.lang.Double.compare(this.f4519c, c0629e.f4519c) == 0;
    }

    public int hashCode() {
        return (((this.f4517a.hashCode() * 31) + this.f4518b.hashCode()) * 31) + com.appsflyer.a.a(this.f4519c);
    }

    public java.lang.String toString() {
        return "DataCollectionStatus(performance=" + this.f4517a + ", crashlytics=" + this.f4518b + ", sessionSamplingRate=" + this.f4519c + ')';
    }
}
