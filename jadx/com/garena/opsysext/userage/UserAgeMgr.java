package com.garena.opsysext.userage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.agesignals.e;
import com.google.android.play.agesignals.f;
import com.google.android.play.agesignals.g;
import com.unity3d.player.UnityPlayer;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class UserAgeMgr {

    /* renamed from: a, reason: collision with root package name */
    private static final Executor f11878a = Executors.newSingleThreadExecutor();

    /* renamed from: b, reason: collision with root package name */
    private static IUserAgeMgrCallback f11879b;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f11880a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f11881b;

        /* renamed from: com.garena.opsysext.userage.UserAgeMgr$a$a, reason: collision with other inner class name */
        class C0178a implements OnCompleteListener {
            C0178a() {
            }

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task task) {
                UserAgeMgr.i(a.this.f11881b, task);
            }
        }

        a(Activity activity, long j5) {
            this.f11880a = activity;
            this.f11881b = j5;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.google.android.play.agesignals.d h5 = UserAgeMgr.h(this.f11880a.getApplicationContext());
                if (h5 == null) {
                    UserAgeMgr.k(this.f11881b, -1, "API_NOT_AVAILABLE", "");
                } else {
                    h5.a(com.google.android.play.agesignals.a.b().b(this.f11880a).a()).addOnCompleteListener(UserAgeMgr.f11878a, new C0178a());
                }
            } catch (Exception e5) {
                Log.e("UserAgeMgr", "requestAgeSignalsAccess failed", e5);
                UserAgeMgr.k(this.f11881b, -1, "EXCEPTION", UserAgeMgr.o(e5));
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f11883a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f11884b;

        class a implements OnCompleteListener {
            a() {
            }

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task task) {
                UserAgeMgr.j(b.this.f11884b, task);
            }
        }

        b(Activity activity, long j5) {
            this.f11883a = activity;
            this.f11884b = j5;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.google.android.play.agesignals.d h5 = UserAgeMgr.h(this.f11883a.getApplicationContext());
                if (h5 == null) {
                    UserAgeMgr.m(this.f11884b, "", -1, -1, -1, -1, -1L, "API_NOT_AVAILABLE", "");
                } else {
                    h5.b(f.a().a()).addOnCompleteListener(UserAgeMgr.f11878a, new a());
                }
            } catch (Exception e5) {
                Log.e("UserAgeMgr", "checkAgeSignals failed", e5);
                UserAgeMgr.m(this.f11884b, "", -1, -1, -1, -1, -1L, "EXCEPTION", UserAgeMgr.o(e5));
            }
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IUserAgeMgrCallback f11886a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f11887b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f11888c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f11889d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f11890e;

        c(IUserAgeMgrCallback iUserAgeMgrCallback, long j5, int i5, String str, String str2) {
            this.f11886a = iUserAgeMgrCallback;
            this.f11887b = j5;
            this.f11888c = i5;
            this.f11889d = str;
            this.f11890e = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11886a.onAgeSignalsAccessResult(this.f11887b, this.f11888c, this.f11889d, this.f11890e);
        }
    }

    class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IUserAgeMgrCallback f11891a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f11892b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f11893c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f11894d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f11895e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f11896f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f11897g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f11898h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f11899i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f11900j;

        d(IUserAgeMgrCallback iUserAgeMgrCallback, long j5, String str, int i5, int i6, int i7, int i8, long j6, String str2, String str3) {
            this.f11891a = iUserAgeMgrCallback;
            this.f11892b = j5;
            this.f11893c = str;
            this.f11894d = i5;
            this.f11895e = i6;
            this.f11896f = i7;
            this.f11897g = i8;
            this.f11898h = j6;
            this.f11899i = str2;
            this.f11900j = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11891a.onAgeSignalsResult(this.f11892b, this.f11893c, this.f11894d, this.f11895e, this.f11896f, this.f11897g, this.f11898h, this.f11899i, this.f11900j);
        }
    }

    public static void checkAgeSignals(long j5) {
        Activity activity = UnityPlayer.currentActivity;
        if (activity == null) {
            m(j5, "", -1, -1, -1, -1, -1L, "ANDROID_ACTIVITY_NULL", "");
        } else {
            f11878a.execute(new b(activity, j5));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.android.play.agesignals.d h(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return e.a(context);
        } catch (Exception e5) {
            Log.e("UserAgeMgr", "Unable to create AgeSignalsManager", e5);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i(long j5, Task task) {
        if (!task.isSuccessful()) {
            l(j5, task.getException());
            return;
        }
        com.google.android.play.agesignals.b bVar = (com.google.android.play.agesignals.b) task.getResult();
        if (bVar == null) {
            k(j5, -1, "ANDROID_NULL_RESULT", "");
        } else {
            k(j5, U2.a.d(bVar.a()), "", "");
        }
    }

    public static boolean isAvailable() {
        Activity activity;
        return (Build.VERSION.SDK_INT < 23 || (activity = UnityPlayer.currentActivity) == null || h(activity.getApplicationContext()) == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void j(long j5, Task task) {
        if (!task.isSuccessful()) {
            n(j5, task.getException());
            return;
        }
        g gVar = (g) task.getResult();
        if (gVar == null) {
            m(j5, "", -1, -1, -1, -1, -1L, "ANDROID_NULL_RESULT", "");
        } else {
            m(j5, gVar.e() != null ? gVar.e() : "", U2.a.d(gVar.a()), U2.a.d(gVar.c()), U2.a.d(gVar.b()), U2.a.d(gVar.g()), U2.a.c(gVar.f()), "", "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void k(long j5, int i5, String str, String str2) {
        IUserAgeMgrCallback iUserAgeMgrCallback = f11879b;
        Activity activity = UnityPlayer.currentActivity;
        if (iUserAgeMgrCallback == null) {
            return;
        }
        if (activity == null) {
            iUserAgeMgrCallback.onAgeSignalsAccessResult(j5, i5, str, str2);
        } else {
            activity.runOnUiThread(new c(iUserAgeMgrCallback, j5, i5, str, str2));
        }
    }

    private static void l(long j5, Exception exc) {
        if (exc instanceof com.google.android.play.agesignals.c) {
            k(j5, -1, U2.a.b(((com.google.android.play.agesignals.c) exc).c()), o(exc));
        } else {
            k(j5, -1, "UNKNOWN_ERROR", o(exc));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m(long j5, String str, int i5, int i6, int i7, int i8, long j6, String str2, String str3) {
        IUserAgeMgrCallback iUserAgeMgrCallback = f11879b;
        Activity activity = UnityPlayer.currentActivity;
        if (iUserAgeMgrCallback == null) {
            return;
        }
        if (activity == null) {
            iUserAgeMgrCallback.onAgeSignalsResult(j5, str, i5, i6, i7, i8, j6, str2, str3);
        } else {
            activity.runOnUiThread(new d(iUserAgeMgrCallback, j5, str, i5, i6, i7, i8, j6, str2, str3));
        }
    }

    private static void n(long j5, Exception exc) {
        if (exc instanceof com.google.android.play.agesignals.c) {
            m(j5, "", -1, -1, -1, -1, -1L, U2.a.b(((com.google.android.play.agesignals.c) exc).c()), o(exc));
        } else {
            m(j5, "", -1, -1, -1, -1, -1L, "UNKNOWN_ERROR", o(exc));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String o(Exception exc) {
        return (exc == null || exc.getMessage() == null) ? "" : exc.getMessage();
    }

    public static void requestAgeSignalsAccess(long j5) {
        Activity activity = UnityPlayer.currentActivity;
        if (activity == null) {
            k(j5, -1, "ANDROID_ACTIVITY_NULL", "");
        } else {
            activity.runOnUiThread(new a(activity, j5));
        }
    }

    public static void setCallback(IUserAgeMgrCallback iUserAgeMgrCallback) {
        f11879b = iUserAgeMgrCallback;
    }
}
