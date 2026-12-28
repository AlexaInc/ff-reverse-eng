package j$.util.function;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class g implements java.util.function.Predicate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25429a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.function.Predicate f25430b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.function.Predicate f25431c;

    public /* synthetic */ g(java.util.function.Predicate predicate, java.util.function.Predicate predicate2, int i9) {
        this.f25429a = i9;
        this.f25430b = predicate;
        this.f25431c = predicate2;
    }

    public final /* synthetic */ java.util.function.Predicate and(java.util.function.Predicate predicate) {
        switch (this.f25429a) {
        }
        return j$.util.function.a.a(this, predicate);
    }

    public final /* synthetic */ java.util.function.Predicate or(java.util.function.Predicate predicate) {
        switch (this.f25429a) {
        }
        return j$.util.function.a.f(this, predicate);
    }

    public final java.util.function.Predicate negate() {
        switch (this.f25429a) {
        }
        return new j$.util.C2150o(1, this);
    }

    @Override // java.util.function.Predicate
    public final boolean test(java.lang.Object obj) {
        switch (this.f25429a) {
            case 0:
                return this.f25430b.test(obj) && this.f25431c.test(obj);
            default:
                return this.f25430b.test(obj) || this.f25431c.test(obj);
        }
    }
}
