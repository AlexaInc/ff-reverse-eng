package x3;

/* renamed from: x3.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3433p {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.Feature[] f32255a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f32256b;

    /* renamed from: c, reason: collision with root package name */
    private final int f32257c;

    /* renamed from: x3.p$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private x3.InterfaceC3429l f32258a;

        /* renamed from: c, reason: collision with root package name */
        private com.google.android.gms.common.Feature[] f32260c;

        /* renamed from: b, reason: collision with root package name */
        private boolean f32259b = true;

        /* renamed from: d, reason: collision with root package name */
        private int f32261d = 0;

        /* synthetic */ a(x3.V v9) {
        }

        public x3.AbstractC3433p a() {
            z3.AbstractC3519k.b(this.f32258a != null, "execute parameter required");
            return new x3.C3417U(this, this.f32260c, this.f32259b, this.f32261d);
        }

        public x3.AbstractC3433p.a b(x3.InterfaceC3429l interfaceC3429l) {
            this.f32258a = interfaceC3429l;
            return this;
        }

        public x3.AbstractC3433p.a c(boolean z9) {
            this.f32259b = z9;
            return this;
        }

        public x3.AbstractC3433p.a d(com.google.android.gms.common.Feature... featureArr) {
            this.f32260c = featureArr;
            return this;
        }

        public x3.AbstractC3433p.a e(int i9) {
            this.f32261d = i9;
            return this;
        }
    }

    protected AbstractC3433p(com.google.android.gms.common.Feature[] featureArr, boolean z9, int i9) {
        this.f32255a = featureArr;
        boolean z10 = false;
        if (featureArr != null && z9) {
            z10 = true;
        }
        this.f32256b = z10;
        this.f32257c = i9;
    }

    public static x3.AbstractC3433p.a a() {
        return new x3.AbstractC3433p.a(null);
    }

    protected abstract void b(com.google.android.gms.common.api.a.b bVar, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource);

    public boolean c() {
        return this.f32256b;
    }

    public final int d() {
        return this.f32257c;
    }

    public final com.google.android.gms.common.Feature[] e() {
        return this.f32255a;
    }
}
