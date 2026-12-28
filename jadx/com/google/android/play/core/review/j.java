package com.google.android.play.core.review;

import T4.t;
import T4.w;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.tasks.AbstractC1429c;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class j {

    /* renamed from: c, reason: collision with root package name */
    private static final T4.i f18226c = new T4.i("ReviewService");

    /* renamed from: a, reason: collision with root package name */
    t f18227a;

    /* renamed from: b, reason: collision with root package name */
    private final String f18228b;

    public j(Context context) {
        this.f18228b = context.getPackageName();
        if (w.a(context)) {
            this.f18227a = new t(context, f18226c, "com.google.android.finsky.inappreviewservice.InAppReviewService", new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage(GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE), f.f18219a, null, null);
        }
    }

    public final Task a() {
        T4.i iVar = f18226c;
        iVar.d("requestInAppReview (%s)", this.f18228b);
        if (this.f18227a == null) {
            iVar.b("Play Store app is either not installed or not the official version", new Object[0]);
            return AbstractC1429c.e(new a(-1));
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f18227a.p(new g(this, taskCompletionSource, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.a();
    }
}
