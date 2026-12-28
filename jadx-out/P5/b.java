package P5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class b implements P5.a {

    /* renamed from: a, reason: collision with root package name */
    private static P5.b f3340a;

    private b() {
    }

    public static P5.b b() {
        if (f3340a == null) {
            f3340a = new P5.b();
        }
        return f3340a;
    }

    @Override // P5.a
    public long a() {
        return java.lang.System.currentTimeMillis();
    }
}
