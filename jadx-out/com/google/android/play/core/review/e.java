package com.google.android.play.core.review;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class e implements com.google.android.play.core.review.b {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.play.core.review.j f21300a;

    /* renamed from: b, reason: collision with root package name */
    private final android.os.Handler f21301b = new android.os.Handler(android.os.Looper.getMainLooper());

    e(com.google.android.play.core.review.j jVar) {
        this.f21300a = jVar;
    }

    @Override // com.google.android.play.core.review.b
    public final com.google.android.gms.tasks.Task a(android.app.Activity activity, com.google.android.play.core.review.ReviewInfo reviewInfo) {
        if (reviewInfo.zzb()) {
            return com.google.android.gms.tasks.AbstractC1789c.f(null);
        }
        android.content.Intent intent = new android.content.Intent(activity, (java.lang.Class<?>) com.google.android.play.core.common.PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", reviewInfo.i());
        intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
        com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = new com.google.android.gms.tasks.TaskCompletionSource();
        intent.putExtra("result_receiver", new com.google.android.play.core.review.zzc(this, this.f21301b, taskCompletionSource));
        activity.startActivity(intent);
        return taskCompletionSource.a();
    }

    @Override // com.google.android.play.core.review.b
    public final com.google.android.gms.tasks.Task b() {
        return this.f21300a.a();
    }
}
