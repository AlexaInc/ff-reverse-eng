package V;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class f extends e {

    /* renamed from: c, reason: collision with root package name */
    private final Object f2907c;

    public f(int i5) {
        super(i5);
        this.f2907c = new Object();
    }

    @Override // V.e, V.d
    public boolean a(Object obj) {
        boolean a5;
        Intrinsics.checkNotNullParameter(obj, "instance");
        synchronized (this.f2907c) {
            a5 = super.a(obj);
        }
        return a5;
    }

    @Override // V.e, V.d
    public Object b() {
        Object b5;
        synchronized (this.f2907c) {
            b5 = super.b();
        }
        return b5;
    }
}
