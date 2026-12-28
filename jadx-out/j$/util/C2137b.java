package j$.util;

/* renamed from: j$.util.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class C2137b implements java.util.Comparator, java.io.Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25327a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25328b;

    public /* synthetic */ C2137b(int i9, java.lang.Object obj) {
        this.f25327a = i9;
        this.f25328b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Object obj, java.lang.Object obj2) {
        switch (this.f25327a) {
            case 0:
                java.util.function.ToIntFunction toIntFunction = (java.util.function.ToIntFunction) this.f25328b;
                return java.lang.Integer.compare(toIntFunction.applyAsInt(obj), toIntFunction.applyAsInt(obj2));
            case 1:
                java.util.function.ToDoubleFunction toDoubleFunction = (java.util.function.ToDoubleFunction) this.f25328b;
                return java.lang.Double.compare(toDoubleFunction.applyAsDouble(obj), toDoubleFunction.applyAsDouble(obj2));
            case 2:
                java.util.function.Function function = (java.util.function.Function) this.f25328b;
                return ((java.lang.Comparable) function.apply(obj)).compareTo(function.apply(obj2));
            default:
                java.util.function.ToLongFunction toLongFunction = (java.util.function.ToLongFunction) this.f25328b;
                return java.lang.Long.compare(toLongFunction.applyAsLong(obj), toLongFunction.applyAsLong(obj2));
        }
    }
}
