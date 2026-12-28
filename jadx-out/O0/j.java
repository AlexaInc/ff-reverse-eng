package O0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class j {

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.Set f2922c = new java.util.HashSet();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f2923a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f2924b;

    public static class a extends O0.j {
        a(java.lang.String str, java.lang.String str2) {
            super(str, str2);
        }
    }

    public static class b extends O0.j {
        b(java.lang.String str, java.lang.String str2) {
            super(str, str2);
        }
    }

    j(java.lang.String str, java.lang.String str2) {
        this.f2923a = str;
        this.f2924b = str2;
        f2922c.add(this);
    }
}
