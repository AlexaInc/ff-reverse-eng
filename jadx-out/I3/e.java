package I3;

/* loaded from: /home/user/ff_apk/classes.dex */
public class e {

    /* renamed from: b, reason: collision with root package name */
    private static final I3.e f1613b = new I3.e();

    /* renamed from: a, reason: collision with root package name */
    private I3.d f1614a = null;

    public static I3.d a(android.content.Context context) {
        return f1613b.b(context);
    }

    public final synchronized I3.d b(android.content.Context context) {
        try {
            if (this.f1614a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f1614a = new I3.d(context);
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.f1614a;
    }
}
