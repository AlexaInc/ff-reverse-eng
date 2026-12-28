package d6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class m {

    /* renamed from: b, reason: collision with root package name */
    public static final q5.c f23372b = q5.c.c(d6.m.class).b(q5.n.k(d6.C1914i.class)).b(q5.n.k(android.content.Context.class)).f(new q5.h() { // from class: d6.E
        @Override // q5.h
        public final java.lang.Object a(q5.e eVar) {
            return new d6.m((android.content.Context) eVar.a(android.content.Context.class));
        }
    }).d();

    /* renamed from: a, reason: collision with root package name */
    protected final android.content.Context f23373a;

    public m(android.content.Context context) {
        this.f23373a = context;
    }

    public synchronized java.lang.String a() {
        java.lang.String string = b().getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        java.lang.String uuid = java.util.UUID.randomUUID().toString();
        b().edit().putString("ml_sdk_instance_id", uuid).apply();
        return uuid;
    }

    protected final android.content.SharedPreferences b() {
        return this.f23373a.getSharedPreferences("com.google.mlkit.internal", 0);
    }
}
