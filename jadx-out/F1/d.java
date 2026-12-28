package F1;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static F1.e f747a;

    public static G1.a a(android.app.Activity activity) {
        F1.e eVar = f747a;
        if (eVar == null) {
            return null;
        }
        return new O1.a(activity, new H1.a(activity, f747a.f748a), new P1.e(activity, eVar.f748a));
    }

    public static boolean b(F1.e eVar) {
        if (eVar == null || android.text.TextUtils.isEmpty(eVar.f748a)) {
            return false;
        }
        f747a = eVar;
        return true;
    }
}
