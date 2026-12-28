package I3;

import android.content.Context;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class e {

    /* renamed from: b, reason: collision with root package name */
    private static final e f963b = new e();

    /* renamed from: a, reason: collision with root package name */
    private d f964a = null;

    public static d a(Context context) {
        return f963b.b(context);
    }

    public final synchronized d b(Context context) {
        try {
            if (this.f964a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f964a = new d(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f964a;
    }
}
