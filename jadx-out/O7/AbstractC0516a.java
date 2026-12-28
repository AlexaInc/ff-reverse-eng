package O7;

/* renamed from: O7.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0516a extends O7.z0 implements O7.InterfaceC0550r0, v7.InterfaceC3351c, O7.H {

    /* renamed from: c, reason: collision with root package name */
    private final kotlin.coroutines.CoroutineContext f3118c;

    public AbstractC0516a(kotlin.coroutines.CoroutineContext coroutineContext, boolean z9, boolean z10) {
        super(z10);
        if (z9) {
            r0((O7.InterfaceC0550r0) coroutineContext.b(O7.InterfaceC0550r0.f3157o));
        }
        this.f3118c = coroutineContext.h(this);
    }

    @Override // O7.z0
    protected final void D0(java.lang.Object obj) {
        if (!(obj instanceof O7.C0561z)) {
            V0(obj);
        } else {
            O7.C0561z c0561z = (O7.C0561z) obj;
            U0(c0561z.f3169a, c0561z.a());
        }
    }

    protected void T0(java.lang.Object obj) {
        Q(obj);
    }

    public final void W0(O7.J j9, java.lang.Object obj, kotlin.jvm.functions.Function2 function2) {
        j9.b(function2, obj, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // O7.z0
    public java.lang.String Y() {
        return O7.L.a(this) + " was cancelled";
    }

    @Override // O7.z0, O7.InterfaceC0550r0
    public boolean a() {
        return super.a();
    }

    @Override // v7.InterfaceC3351c
    public final kotlin.coroutines.CoroutineContext getContext() {
        return this.f3118c;
    }

    @Override // O7.z0
    public final void q0(java.lang.Throwable th) {
        O7.G.a(this.f3118c, th);
    }

    @Override // v7.InterfaceC3351c
    public final void resumeWith(java.lang.Object obj) {
        java.lang.Object w02 = w0(O7.C.d(obj, null, 1, null));
        if (w02 == O7.A0.f3072b) {
            return;
        }
        T0(w02);
    }

    @Override // O7.H
    public kotlin.coroutines.CoroutineContext t() {
        return this.f3118c;
    }

    @Override // O7.z0
    public java.lang.String y0() {
        java.lang.String b9 = O7.D.b(this.f3118c);
        if (b9 == null) {
            return super.y0();
        }
        return '\"' + b9 + "\":" + super.y0();
    }

    protected void V0(java.lang.Object obj) {
    }

    protected void U0(java.lang.Throwable th, boolean z9) {
    }
}
