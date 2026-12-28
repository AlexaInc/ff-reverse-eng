package L8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.reflect.Method f2163a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f2164b;

    n(java.lang.reflect.Method method, java.util.List list) {
        this.f2163a = method;
        this.f2164b = j$.util.DesugarCollections.unmodifiableList(list);
    }

    public java.lang.reflect.Method a() {
        return this.f2163a;
    }

    public java.lang.String toString() {
        return java.lang.String.format("%s.%s() %s", this.f2163a.getDeclaringClass().getName(), this.f2163a.getName(), this.f2164b);
    }
}
