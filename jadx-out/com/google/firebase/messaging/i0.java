package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class i0 {

    /* renamed from: a, reason: collision with root package name */
    static final long f22444a = java.util.concurrent.TimeUnit.MINUTES.toMillis(1);

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.Object f22445b = new java.lang.Object();

    /* renamed from: c, reason: collision with root package name */
    private static u4.C3324a f22446c;

    private static void b(android.content.Context context) {
        if (f22446c == null) {
            u4.C3324a c3324a = new u4.C3324a(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            f22446c = c3324a;
            c3324a.d(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(android.content.Intent intent) {
        synchronized (f22445b) {
            try {
                if (f22446c != null && d(intent)) {
                    f(intent, false);
                    f22446c.c();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    static boolean d(android.content.Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    static void e(android.content.Context context, com.google.firebase.messaging.n0 n0Var, final android.content.Intent intent) {
        synchronized (f22445b) {
            try {
                b(context);
                boolean d9 = d(intent);
                f(intent, true);
                if (!d9) {
                    f22446c.a(f22444a);
                }
                n0Var.d(intent).addOnCompleteListener(new com.google.android.gms.tasks.OnCompleteListener() { // from class: com.google.firebase.messaging.h0
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(com.google.android.gms.tasks.Task task) {
                        com.google.firebase.messaging.i0.c(intent);
                    }
                });
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private static void f(android.content.Intent intent, boolean z9) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z9);
    }

    static android.content.ComponentName g(android.content.Context context, android.content.Intent intent) {
        synchronized (f22445b) {
            try {
                b(context);
                boolean d9 = d(intent);
                f(intent, true);
                android.content.ComponentName startService = context.startService(intent);
                if (startService == null) {
                    return null;
                }
                if (!d9) {
                    f22446c.a(f22444a);
                }
                return startService;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
