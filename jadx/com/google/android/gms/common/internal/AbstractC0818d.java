package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.Executor;
import z3.H;

/* renamed from: com.google.android.gms.common.internal.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0818d {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f12894a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static int f12895b = 9;

    /* renamed from: c, reason: collision with root package name */
    private static C f12896c;

    /* renamed from: d, reason: collision with root package name */
    static HandlerThread f12897d;

    /* renamed from: e, reason: collision with root package name */
    private static Executor f12898e;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f12899f;

    public static AbstractC0818d a(Context context) {
        synchronized (f12894a) {
            try {
                if (f12896c == null) {
                    f12896c = new C(context.getApplicationContext(), f12899f ? b().getLooper() : context.getMainLooper(), f12898e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f12896c;
    }

    public static HandlerThread b() {
        synchronized (f12894a) {
            try {
                HandlerThread handlerThread = f12897d;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", f12895b);
                f12897d = handlerThread2;
                handlerThread2.start();
                return f12897d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract ConnectionResult c(H h5, ServiceConnection serviceConnection, String str, Executor executor);

    public final void d(String str, String str2, int i5, ServiceConnection serviceConnection, String str3, boolean z5) {
        e(new H(str, str2, 4225, z5), serviceConnection, str3);
    }

    protected abstract void e(H h5, ServiceConnection serviceConnection, String str);
}
