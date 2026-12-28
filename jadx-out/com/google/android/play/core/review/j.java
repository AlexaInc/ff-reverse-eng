package com.google.android.play.core.review;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class j {

    /* renamed from: c, reason: collision with root package name */
    private static final T4.i f21309c = new T4.i("ReviewService");

    /* renamed from: a, reason: collision with root package name */
    T4.t f21310a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f21311b;

    public j(android.content.Context context) {
        this.f21311b = context.getPackageName();
        if (T4.w.a(context)) {
            this.f21310a = new T4.t(context, f21309c, "com.google.android.finsky.inappreviewservice.InAppReviewService", new android.content.Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage(com.google.android.gms.common.GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE), com.google.android.play.core.review.f.f21302a, null, null);
        }
    }

    public final com.google.android.gms.tasks.Task a() {
        T4.i iVar = f21309c;
        iVar.d("requestInAppReview (%s)", this.f21311b);
        if (this.f21310a == null) {
            iVar.b("Play Store app is either not installed or not the official version", new java.lang.Object[0]);
            return com.google.android.gms.tasks.AbstractC1789c.e(new com.google.android.play.core.review.a(-1));
        }
        com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = new com.google.android.gms.tasks.TaskCompletionSource();
        this.f21310a.p(new com.google.android.play.core.review.g(this, taskCompletionSource, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.a();
    }
}
