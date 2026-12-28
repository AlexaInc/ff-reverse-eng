package T5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f4553a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4554b;

    /* renamed from: c, reason: collision with root package name */
    private final int f4555c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f4556d;

    public s(java.lang.String processName, int i9, int i10, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(processName, "processName");
        this.f4553a = processName;
        this.f4554b = i9;
        this.f4555c = i10;
        this.f4556d = z9;
    }

    public final int a() {
        return this.f4555c;
    }

    public final int b() {
        return this.f4554b;
    }

    public final java.lang.String c() {
        return this.f4553a;
    }

    public final boolean d() {
        return this.f4556d;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T5.s)) {
            return false;
        }
        T5.s sVar = (T5.s) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f4553a, sVar.f4553a) && this.f4554b == sVar.f4554b && this.f4555c == sVar.f4555c && this.f4556d == sVar.f4556d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((this.f4553a.hashCode() * 31) + this.f4554b) * 31) + this.f4555c) * 31;
        boolean z9 = this.f4556d;
        int i9 = z9;
        if (z9 != 0) {
            i9 = 1;
        }
        return hashCode + i9;
    }

    public java.lang.String toString() {
        return "ProcessDetails(processName=" + this.f4553a + ", pid=" + this.f4554b + ", importance=" + this.f4555c + ", isDefaultProcess=" + this.f4556d + ')';
    }
}
