package com.google.android.play.agesignals;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.tasks.AbstractC1429c;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.agesignals.b;
import m4.C2175d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class p {

    /* renamed from: d, reason: collision with root package name */
    private static final C2175d f18145d = new C2175d("AgeSignalsService");

    /* renamed from: a, reason: collision with root package name */
    private final Handler f18146a = new Handler(Looper.getMainLooper());

    /* renamed from: b, reason: collision with root package name */
    private final Context f18147b;

    /* renamed from: c, reason: collision with root package name */
    final m4.o f18148c;

    /* JADX WARN: Type inference failed for: r6v0, types: [com.google.android.play.agesignals.k] */
    public p(Context context) {
        this.f18147b = context;
        if (m4.r.a(context)) {
            this.f18148c = new m4.o(context, f18145d, "AgeSignalsService", h.f18130a, new Object() { // from class: com.google.android.play.agesignals.k
            }, null);
        } else {
            this.f18148c = null;
        }
    }

    static /* bridge */ /* synthetic */ Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt("playcore.version.code", 4);
        return bundle;
    }

    static /* bridge */ /* synthetic */ b e(int i5) {
        b.a b5 = b.b();
        b5.b(Integer.valueOf(i5));
        return b5.a();
    }

    static /* bridge */ /* synthetic */ void g(p pVar, PendingIntent pendingIntent, Activity activity, TaskCompletionSource taskCompletionSource) {
        Intent intent = new Intent(activity, (Class<?>) AgeSharingConsentWrapperActivity.class);
        intent.putExtra("confirmation_intent", pendingIntent);
        intent.putExtra("result_receiver", new zzg(pVar, pVar.f18146a, taskCompletionSource));
        activity.startActivity(intent);
    }

    private static Task h(int i5) {
        f18145d.a("onError(%d)", Integer.valueOf(i5));
        return AbstractC1429c.e(new c(i5));
    }

    private final boolean i() {
        try {
            return ((long) this.f18147b.getPackageManager().getPackageInfo(GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE, 0).versionCode) >= 85222500;
        } catch (PackageManager.NameNotFoundException e5) {
            f18145d.b(e5, "Phonesky not found.", new Object[0]);
            return false;
        }
    }

    public final Task c(f fVar) {
        m4.o oVar = this.f18148c;
        if (oVar == null) {
            return h(-2);
        }
        if (!i()) {
            return h(-6);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        oVar.t(new l(this, taskCompletionSource, taskCompletionSource, fVar), taskCompletionSource);
        return taskCompletionSource.a();
    }

    public final Task d(a aVar) {
        m4.o oVar = this.f18148c;
        if (oVar == null) {
            return h(-2);
        }
        if (!i()) {
            return h(-6);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        oVar.t(new m(this, taskCompletionSource, taskCompletionSource, aVar), taskCompletionSource);
        return taskCompletionSource.a();
    }
}
