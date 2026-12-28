package com.garena.opsysext.userage;

import android.app.Activity;
import android.os.Build;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.agesignals.f;
import com.google.android.play.agesignals.g;
import com.unity3d.player.UnityPlayer;
import java.util.Date;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class TestUserAgeMgr {

    /* renamed from: a, reason: collision with root package name */
    private static final Executor f11855a = Executors.newSingleThreadExecutor();

    /* renamed from: b, reason: collision with root package name */
    private static IUserAgeMgrCallback f11856b;

    /* renamed from: c, reason: collision with root package name */
    private static R4.a f11857c;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f11858a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ R4.a f11859b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f11860c;

        /* renamed from: com.garena.opsysext.userage.TestUserAgeMgr$a$a, reason: collision with other inner class name */
        class C0177a implements OnCompleteListener {
            C0177a() {
            }

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task task) {
                if (!task.isSuccessful()) {
                    TestUserAgeMgr.h(a.this.f11860c, task.getException());
                    return;
                }
                com.google.android.play.agesignals.b bVar = (com.google.android.play.agesignals.b) task.getResult();
                if (bVar == null) {
                    TestUserAgeMgr.g(a.this.f11860c, -1, "ANDROID_NULL_RESULT", "");
                } else {
                    TestUserAgeMgr.g(a.this.f11860c, U2.a.d(bVar.a()), "", "");
                }
            }
        }

        a(Activity activity, R4.a aVar, long j5) {
            this.f11858a = activity;
            this.f11859b = aVar;
            this.f11860c = j5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11859b.a(com.google.android.play.agesignals.a.b().b(this.f11858a).a()).addOnCompleteListener(TestUserAgeMgr.f11855a, new C0177a());
        }
    }

    class b implements OnCompleteListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f11862a;

        b(long j5) {
            this.f11862a = j5;
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public void onComplete(Task task) {
            if (!task.isSuccessful()) {
                TestUserAgeMgr.j(this.f11862a, task.getException());
                return;
            }
            g gVar = (g) task.getResult();
            if (gVar == null) {
                TestUserAgeMgr.i(this.f11862a, "", -1, -1, -1, -1, -1L, "ANDROID_NULL_RESULT", "");
            } else {
                TestUserAgeMgr.i(this.f11862a, gVar.e() != null ? gVar.e() : "", U2.a.d(gVar.a()), U2.a.d(gVar.c()), U2.a.d(gVar.b()), U2.a.d(gVar.g()), U2.a.c(gVar.f()), "", "");
            }
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IUserAgeMgrCallback f11863a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f11864b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f11865c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f11866d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f11867e;

        c(IUserAgeMgrCallback iUserAgeMgrCallback, long j5, int i5, String str, String str2) {
            this.f11863a = iUserAgeMgrCallback;
            this.f11864b = j5;
            this.f11865c = i5;
            this.f11866d = str;
            this.f11867e = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11863a.onAgeSignalsAccessResult(this.f11864b, this.f11865c, this.f11866d, this.f11867e);
        }
    }

    class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IUserAgeMgrCallback f11868a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f11869b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f11870c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f11871d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f11872e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f11873f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f11874g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f11875h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f11876i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f11877j;

        d(IUserAgeMgrCallback iUserAgeMgrCallback, long j5, String str, int i5, int i6, int i7, int i8, long j6, String str2, String str3) {
            this.f11868a = iUserAgeMgrCallback;
            this.f11869b = j5;
            this.f11870c = str;
            this.f11871d = i5;
            this.f11872e = i6;
            this.f11873f = i7;
            this.f11874g = i8;
            this.f11875h = j6;
            this.f11876i = str2;
            this.f11877j = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11868a.onAgeSignalsResult(this.f11869b, this.f11870c, this.f11871d, this.f11872e, this.f11873f, this.f11874g, this.f11875h, this.f11876i, this.f11877j);
        }
    }

    public static void checkAgeSignals(long j5) {
        R4.a f5 = f();
        if (f5 == null) {
            i(j5, "", -1, -1, -1, -1, -1L, "API_NOT_AVAILABLE", "");
        } else {
            f5.b(f.a().a()).addOnCompleteListener(f11855a, new b(j5));
        }
    }

    private static R4.a f() {
        if (UnityPlayer.currentActivity == null) {
            return null;
        }
        if (f11857c == null) {
            f11857c = new R4.a();
        }
        return f11857c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(long j5, int i5, String str, String str2) {
        IUserAgeMgrCallback iUserAgeMgrCallback = f11856b;
        Activity activity = UnityPlayer.currentActivity;
        if (iUserAgeMgrCallback == null || activity == null) {
            return;
        }
        activity.runOnUiThread(new c(iUserAgeMgrCallback, j5, i5, str, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(long j5, Exception exc) {
        g(j5, -1, exc instanceof com.google.android.play.agesignals.c ? U2.a.b(((com.google.android.play.agesignals.c) exc).c()) : "UNKNOWN_ERROR", k(exc));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i(long j5, String str, int i5, int i6, int i7, int i8, long j6, String str2, String str3) {
        IUserAgeMgrCallback iUserAgeMgrCallback = f11856b;
        Activity activity = UnityPlayer.currentActivity;
        if (iUserAgeMgrCallback == null || activity == null) {
            return;
        }
        activity.runOnUiThread(new d(iUserAgeMgrCallback, j5, str, i5, i6, i7, i8, j6, str2, str3));
    }

    public static boolean isAvailable() {
        return (Build.VERSION.SDK_INT < 23 || UnityPlayer.currentActivity == null || f() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void j(long j5, Exception exc) {
        i(j5, "", -1, -1, -1, -1, -1L, exc instanceof com.google.android.play.agesignals.c ? U2.a.b(((com.google.android.play.agesignals.c) exc).c()) : "UNKNOWN_ERROR", k(exc));
    }

    private static String k(Exception exc) {
        return (exc == null || exc.getMessage() == null) ? "" : exc.getMessage();
    }

    public static void prepareTestResult(int i5, String str, String str2, String str3, int i6, int i7, int i8, int i9, long j5) {
        R4.a f5 = f();
        if (f5 == null) {
            return;
        }
        if (str2 != null && !str2.isEmpty()) {
            f5.d(new com.google.android.play.agesignals.c(U2.a.a(str2)));
            f5.f(new com.google.android.play.agesignals.c(U2.a.a(str2)));
            return;
        }
        f5.c(com.google.android.play.agesignals.b.b().b(Integer.valueOf(i5)).a());
        g.a d5 = g.d();
        if (str == null) {
            str = "";
        }
        g.a e5 = d5.e(str);
        if (i6 >= 0) {
            e5.b(Integer.valueOf(i6));
        }
        if (i7 >= 0) {
            e5.d(Integer.valueOf(i7));
        }
        if (i8 >= 0) {
            e5.c(Integer.valueOf(i8));
        }
        if (i9 >= 0) {
            e5.g(Integer.valueOf(i9));
        }
        if (j5 >= 0) {
            e5.f(new Date(j5));
        }
        f5.e(e5.a());
    }

    public static void requestAgeSignalsAccess(long j5) {
        Activity activity = UnityPlayer.currentActivity;
        if (activity == null) {
            g(j5, -1, "ANDROID_ACTIVITY_NULL", "");
            return;
        }
        R4.a f5 = f();
        if (f5 == null) {
            g(j5, -1, "API_NOT_AVAILABLE", "");
        } else {
            activity.runOnUiThread(new a(activity, f5, j5));
        }
    }

    public static void setCallback(IUserAgeMgrCallback iUserAgeMgrCallback) {
        f11856b = iUserAgeMgrCallback;
    }
}
