package j$.util.stream;

/* renamed from: j$.util.stream.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class C2219n implements java.util.function.BinaryOperator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25785a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.function.BiConsumer f25786b;

    public /* synthetic */ C2219n(java.util.function.BiConsumer biConsumer, int i9) {
        this.f25785a = i9;
        this.f25786b = biConsumer;
    }

    public final /* synthetic */ java.util.function.BiFunction andThen(java.util.function.Function function) {
        switch (this.f25785a) {
        }
        return j$.util.function.a.b(this, function);
    }

    @Override // java.util.function.BiFunction
    public final java.lang.Object apply(java.lang.Object obj, java.lang.Object obj2) {
        switch (this.f25785a) {
            case 0:
                this.f25786b.accept(obj, obj2);
                break;
            case 1:
                this.f25786b.accept(obj, obj2);
                break;
            default:
                this.f25786b.accept(obj, obj2);
                break;
        }
        return obj;
    }
}
