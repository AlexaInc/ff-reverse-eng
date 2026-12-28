package j$.util.function;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class b implements java.util.function.BinaryOperator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25418a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.Comparator f25419b;

    public /* synthetic */ b(java.util.Comparator comparator, int i9) {
        this.f25418a = i9;
        this.f25419b = comparator;
    }

    public final /* synthetic */ java.util.function.BiFunction andThen(java.util.function.Function function) {
        switch (this.f25418a) {
        }
        return j$.util.function.a.b(this, function);
    }

    @Override // java.util.function.BiFunction
    public final java.lang.Object apply(java.lang.Object obj, java.lang.Object obj2) {
        switch (this.f25418a) {
            case 0:
                if (this.f25419b.compare(obj, obj2) < 0) {
                    break;
                }
                break;
            default:
                if (this.f25419b.compare(obj, obj2) > 0) {
                    break;
                }
                break;
        }
        return obj2;
    }
}
