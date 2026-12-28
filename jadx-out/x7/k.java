package x7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class k extends x7.j implements G7.i {

    /* renamed from: a, reason: collision with root package name */
    private final int f32772a;

    public k(int i9, v7.InterfaceC3351c interfaceC3351c) {
        super(interfaceC3351c);
        this.f32772a = i9;
    }

    @Override // G7.i
    public int getArity() {
        return this.f32772a;
    }

    @Override // x7.AbstractC3459a
    public java.lang.String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        java.lang.String h9 = G7.D.h(this);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(h9, "renderLambdaToString(...)");
        return h9;
    }
}
