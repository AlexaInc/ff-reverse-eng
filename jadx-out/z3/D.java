package z3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class D {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.Object f33044a = new java.lang.Object();

    /* renamed from: b, reason: collision with root package name */
    private static boolean f33045b;

    /* renamed from: c, reason: collision with root package name */
    private static java.lang.String f33046c;

    /* renamed from: d, reason: collision with root package name */
    private static int f33047d;

    public static int a(android.content.Context context) {
        b(context);
        return f33047d;
    }

    private static void b(android.content.Context context) {
        android.os.Bundle bundle;
        synchronized (f33044a) {
            try {
                if (f33045b) {
                    return;
                }
                f33045b = true;
                try {
                    bundle = I3.e.a(context).c(context.getPackageName(), 128).metaData;
                } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
                    android.util.Log.wtf("MetadataValueReader", "This should never happen.", e9);
                }
                if (bundle == null) {
                    return;
                }
                f33046c = bundle.getString("com.google.app.id");
                f33047d = bundle.getInt("com.google.android.gms.version");
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
