package k1;

/* loaded from: /home/user/ff_apk/classes.dex */
public class e implements java.io.Serializable {
    private static final long serialVersionUID = 7257503697027410888L;

    /* renamed from: a, reason: collision with root package name */
    private final com.garena.pay.android.p f26177a;

    /* renamed from: b, reason: collision with root package name */
    private final k1.e.a f26178b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f26179c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Integer f26180d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.Map f26181e;

    public enum a {
        SUCCESS(0),
        CANCEL(1),
        ERROR(2);


        /* renamed from: a, reason: collision with root package name */
        private final java.lang.Integer f26186a;

        a(java.lang.Integer num) {
            this.f26186a = num;
        }

        public java.lang.Integer b() {
            return this.f26186a;
        }
    }

    public e(com.garena.pay.android.p pVar, k1.e.a aVar, java.lang.String str, java.lang.Integer num, java.util.Map<java.lang.String, java.lang.String> map) {
        this.f26177a = pVar;
        this.f26178b = aVar;
        this.f26179c = str;
        this.f26180d = num;
        this.f26181e = map;
    }

    public static k1.e a(com.garena.pay.android.p pVar, java.lang.String str) {
        return new k1.e(pVar, k1.e.a.CANCEL, str, com.garena.pay.android.l.ERROR.b(), null);
    }

    public static k1.e b(com.garena.pay.android.p pVar, com.garena.pay.android.l lVar, java.lang.String str) {
        return new k1.e(pVar, k1.e.a.ERROR, str, lVar.b(), null);
    }

    public static k1.e c(com.garena.pay.android.p pVar, com.garena.pay.android.l lVar, java.lang.String str, java.util.Map map) {
        return new k1.e(pVar, k1.e.a.ERROR, str, lVar.b(), map);
    }

    public static k1.e d(com.garena.pay.android.p pVar, java.util.Map map) {
        return new k1.e(pVar, k1.e.a.SUCCESS, null, null, map);
    }

    public static boolean i(k1.e.a aVar) {
        return aVar != k1.e.a.SUCCESS;
    }

    public java.util.Map e() {
        return this.f26181e;
    }

    public java.lang.Integer f() {
        return this.f26180d;
    }

    public java.lang.String g() {
        return this.f26179c;
    }

    public k1.e.a h() {
        return this.f26178b;
    }
}
