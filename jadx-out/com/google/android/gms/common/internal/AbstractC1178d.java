package com.google.android.gms.common.internal;

/* renamed from: com.google.android.gms.common.internal.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1178d {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.Object f15977a = new java.lang.Object();

    /* renamed from: b, reason: collision with root package name */
    private static int f15978b = 9;

    /* renamed from: c, reason: collision with root package name */
    private static com.google.android.gms.common.internal.C f15979c;

    /* renamed from: d, reason: collision with root package name */
    static android.os.HandlerThread f15980d;

    /* renamed from: e, reason: collision with root package name */
    private static java.util.concurrent.Executor f15981e;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f15982f;

    public static com.google.android.gms.common.internal.AbstractC1178d a(android.content.Context context) {
        synchronized (f15977a) {
            try {
                if (f15979c == null) {
                    f15979c = new com.google.android.gms.common.internal.C(context.getApplicationContext(), f15982f ? b().getLooper() : context.getMainLooper(), f15981e);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return f15979c;
    }

    public static android.os.HandlerThread b() {
        synchronized (f15977a) {
            try {
                android.os.HandlerThread handlerThread = f15980d;
                if (handlerThread != null) {
                    return handlerThread;
                }
                android.os.HandlerThread handlerThread2 = new android.os.HandlerThread("GoogleApiHandler", f15978b);
                f15980d = handlerThread2;
                handlerThread2.start();
                return f15980d;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    protected abstract com.google.android.gms.common.ConnectionResult c(z3.H h9, android.content.ServiceConnection serviceConnection, java.lang.String str, java.util.concurrent.Executor executor);

    public final void d(java.lang.String str, java.lang.String str2, int i9, android.content.ServiceConnection serviceConnection, java.lang.String str3, boolean z9) {
        e(new z3.H(str, str2, 4225, z9), serviceConnection, str3);
    }

    protected abstract void e(z3.H h9, android.content.ServiceConnection serviceConnection, java.lang.String str);
}
