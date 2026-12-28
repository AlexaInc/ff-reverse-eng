package j$.util;

/* renamed from: j$.util.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class C2138c implements java.util.Comparator, java.io.Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25330a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.Comparator f25331b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25332c;

    public /* synthetic */ C2138c(java.util.Comparator comparator, java.lang.Object obj, int i9) {
        this.f25330a = i9;
        this.f25331b = comparator;
        this.f25332c = obj;
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Object obj, java.lang.Object obj2) {
        switch (this.f25330a) {
            case 0:
                int compare = this.f25331b.compare(obj, obj2);
                return compare != 0 ? compare : ((java.util.Comparator) this.f25332c).compare(obj, obj2);
            default:
                java.util.function.Function function = (java.util.function.Function) this.f25332c;
                return this.f25331b.compare(function.apply(obj), function.apply(obj2));
        }
    }
}
