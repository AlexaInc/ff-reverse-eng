package G6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f1223a = false;

    public static void a(int i9, java.lang.String str) {
        if (f1223a) {
            return;
        }
        if (i9 == 6) {
            android.util.Log.e("Unity", str);
        }
        if (i9 == 5) {
            android.util.Log.w("Unity", str);
        }
    }
}
