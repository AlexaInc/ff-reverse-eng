package j4;

/* renamed from: j4.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2344g {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f26040a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object f26041b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object f26042c;

    C2344g(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
        this.f26040a = obj;
        this.f26041b = obj2;
        this.f26042c = obj3;
    }

    final java.lang.IllegalArgumentException a() {
        java.lang.Object obj = this.f26042c;
        java.lang.Object obj2 = this.f26041b;
        java.lang.Object obj3 = this.f26040a;
        return new java.lang.IllegalArgumentException("Multiple entries with same key: " + java.lang.String.valueOf(obj3) + "=" + java.lang.String.valueOf(obj2) + " and " + java.lang.String.valueOf(obj3) + "=" + java.lang.String.valueOf(obj));
    }
}
