package O7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class y0 extends T7.r implements O7.InterfaceC0545o0, O7.Y, O7.InterfaceC0541m0 {

    /* renamed from: d, reason: collision with root package name */
    public O7.z0 f3167d;

    @Override // O7.InterfaceC0541m0
    public boolean a() {
        return true;
    }

    @Override // O7.InterfaceC0541m0
    public O7.E0 d() {
        return null;
    }

    @Override // O7.Y
    public void e() {
        w().H0(this);
    }

    @Override // T7.r
    public java.lang.String toString() {
        return O7.L.a(this) + '@' + O7.L.b(this) + "[job@" + O7.L.b(w()) + ']';
    }

    public final O7.z0 w() {
        O7.z0 z0Var = this.f3167d;
        if (z0Var != null) {
            return z0Var;
        }
        kotlin.jvm.internal.Intrinsics.q("job");
        return null;
    }

    public final void x(O7.z0 z0Var) {
        this.f3167d = z0Var;
    }
}
