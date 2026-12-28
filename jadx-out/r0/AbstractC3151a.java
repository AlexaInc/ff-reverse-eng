package r0;

/* renamed from: r0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3151a extends android.content.BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private static final android.util.SparseArray f30430a = new android.util.SparseArray();

    /* renamed from: b, reason: collision with root package name */
    private static int f30431b = 1;

    public static boolean b(android.content.Intent intent) {
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra == 0) {
            return false;
        }
        android.util.SparseArray sparseArray = f30430a;
        synchronized (sparseArray) {
            try {
                android.os.PowerManager.WakeLock wakeLock = (android.os.PowerManager.WakeLock) sparseArray.get(intExtra);
                if (wakeLock != null) {
                    wakeLock.release();
                    sparseArray.remove(intExtra);
                    return true;
                }
                android.util.Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + intExtra);
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public static android.content.ComponentName c(android.content.Context context, android.content.Intent intent) {
        android.util.SparseArray sparseArray = f30430a;
        synchronized (sparseArray) {
            try {
                int i9 = f30431b;
                int i10 = i9 + 1;
                f30431b = i10;
                if (i10 <= 0) {
                    f30431b = 1;
                }
                intent.putExtra("androidx.contentpager.content.wakelockid", i9);
                android.content.ComponentName startService = context.startService(intent);
                if (startService == null) {
                    return null;
                }
                android.os.PowerManager.WakeLock newWakeLock = ((android.os.PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + startService.flattenToShortString());
                newWakeLock.setReferenceCounted(false);
                newWakeLock.acquire(60000L);
                sparseArray.put(i9, newWakeLock);
                return startService;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
