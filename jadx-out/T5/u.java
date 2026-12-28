package T5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public static final T5.u f4558a = new T5.u();

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.String f4559b;

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.String f4560c;

    /* renamed from: d, reason: collision with root package name */
    private static final java.lang.String f4561d;

    static {
        java.lang.String encodeToString = android.util.Base64.encodeToString(kotlin.text.StringsKt.v(T5.t.f4557a.e()), 10);
        f4559b = encodeToString;
        f4560c = "firebase_session_" + encodeToString + "_data";
        f4561d = "firebase_session_" + encodeToString + "_settings";
    }

    private u() {
    }

    public final java.lang.String a() {
        return f4560c;
    }

    public final java.lang.String b() {
        return f4561d;
    }
}
