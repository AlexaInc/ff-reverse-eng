package com.google.android.play.core.review;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.AbstractC1429c;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e implements b {

    /* renamed from: a, reason: collision with root package name */
    private final j f18217a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f18218b = new Handler(Looper.getMainLooper());

    e(j jVar) {
        this.f18217a = jVar;
    }

    @Override // com.google.android.play.core.review.b
    public final Task a(Activity activity, ReviewInfo reviewInfo) {
        if (reviewInfo.zzb()) {
            return AbstractC1429c.f(null);
        }
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", reviewInfo.i());
        intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        intent.putExtra("result_receiver", new zzc(this, this.f18218b, taskCompletionSource));
        activity.startActivity(intent);
        return taskCompletionSource.a();
    }

    @Override // com.google.android.play.core.review.b
    public final Task b() {
        return this.f18217a.a();
    }
}
