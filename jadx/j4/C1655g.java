package j4;

/* renamed from: j4.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1655g {

    /* renamed from: a, reason: collision with root package name */
    private final Object f19521a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f19522b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f19523c;

    C1655g(Object obj, Object obj2, Object obj3) {
        this.f19521a = obj;
        this.f19522b = obj2;
        this.f19523c = obj3;
    }

    final IllegalArgumentException a() {
        Object obj = this.f19523c;
        Object obj2 = this.f19522b;
        Object obj3 = this.f19521a;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(obj3) + "=" + String.valueOf(obj2) + " and " + String.valueOf(obj3) + "=" + String.valueOf(obj));
    }
}
