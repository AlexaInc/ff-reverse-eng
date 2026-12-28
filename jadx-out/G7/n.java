package G7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class n implements G7.i, java.io.Serializable {
    private final int arity;

    public n(int i9) {
        this.arity = i9;
    }

    @Override // G7.i
    public int getArity() {
        return this.arity;
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        java.lang.String i9 = G7.D.i(this);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(i9, "renderLambdaToString(...)");
        return i9;
    }
}
