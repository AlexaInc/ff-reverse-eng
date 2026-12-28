package j$.util.function;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class d implements java.util.function.Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25422a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.function.Function f25423b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.function.Function f25424c;

    public /* synthetic */ d(java.util.function.Function function, java.util.function.Function function2, int i9) {
        this.f25422a = i9;
        this.f25423b = function;
        this.f25424c = function2;
    }

    public final /* synthetic */ java.util.function.Function andThen(java.util.function.Function function) {
        switch (this.f25422a) {
        }
        return j$.util.function.Function$CC.$default$andThen(this, function);
    }

    public final /* synthetic */ java.util.function.Function compose(java.util.function.Function function) {
        switch (this.f25422a) {
        }
        return j$.util.function.Function$CC.$default$compose(this, function);
    }

    @Override // java.util.function.Function
    public final java.lang.Object apply(java.lang.Object obj) {
        switch (this.f25422a) {
            case 0:
                return this.f25424c.apply(this.f25423b.apply(obj));
            default:
                return this.f25423b.apply(this.f25424c.apply(obj));
        }
    }
}
