package androidx.core.app;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class x {
    static int a(boolean z9, int i9) {
        int i10;
        if (z9) {
            if (android.os.Build.VERSION.SDK_INT >= 31) {
                i10 = 33554432;
                return i10 | i9;
            }
            return i9;
        }
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            i10 = 67108864;
            return i10 | i9;
        }
        return i9;
    }

    public static android.app.PendingIntent b(android.content.Context context, int i9, android.content.Intent intent, int i10, boolean z9) {
        return android.app.PendingIntent.getActivity(context, i9, intent, a(z9, i10));
    }
}
