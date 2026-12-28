package x7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class l extends x7.AbstractC3462d implements G7.i {
    private final int arity;

    public l(int i9, v7.InterfaceC3351c interfaceC3351c) {
        super(interfaceC3351c);
        this.arity = i9;
    }

    @Override // G7.i
    public int getArity() {
        return this.arity;
    }

    @Override // x7.AbstractC3459a
    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        java.lang.String h9 = G7.D.h(this);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(h9, "renderLambdaToString(...)");
        return h9;
    }
}
