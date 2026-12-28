package j$.util.stream;

/* renamed from: j$.util.stream.k0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class C2205k0 implements java.util.function.Supplier {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25768a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j$.util.stream.EnumC2235q0 f25769b;

    public /* synthetic */ C2205k0(j$.util.stream.EnumC2235q0 enumC2235q0, int i9) {
        this.f25768a = i9;
        this.f25769b = enumC2235q0;
    }

    @Override // java.util.function.Supplier
    public final java.lang.Object get() {
        switch (this.f25768a) {
            case 0:
                return new j$.util.stream.C2220n0(this.f25769b);
            case 1:
                return new j$.util.stream.C2215m0(this.f25769b);
            default:
                return new j$.util.stream.C2225o0(this.f25769b);
        }
    }
}
