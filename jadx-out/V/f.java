package V;

/* loaded from: /home/user/ff_apk/classes.dex */
public class f extends V.e {

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object f4988c;

    public f(int i9) {
        super(i9);
        this.f4988c = new java.lang.Object();
    }

    @Override // V.e, V.d
    public boolean a(java.lang.Object instance) {
        boolean a9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(instance, "instance");
        synchronized (this.f4988c) {
            a9 = super.a(instance);
        }
        return a9;
    }

    @Override // V.e, V.d
    public java.lang.Object b() {
        java.lang.Object b9;
        synchronized (this.f4988c) {
            b9 = super.b();
        }
        return b9;
    }
}
