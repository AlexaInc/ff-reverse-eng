package com.google.android.play.agesignals;

import android.app.Activity;
import com.google.android.play.agesignals.a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class q extends a.AbstractC0192a {

    /* renamed from: a, reason: collision with root package name */
    private Activity f18149a;

    q() {
    }

    @Override // com.google.android.play.agesignals.a.AbstractC0192a
    public final a a() {
        Activity activity = this.f18149a;
        if (activity != null) {
            return new s(activity, null);
        }
        throw new IllegalStateException("Missing required properties: activity");
    }

    @Override // com.google.android.play.agesignals.a.AbstractC0192a
    public final a.AbstractC0192a b(Activity activity) {
        if (activity == null) {
            throw new NullPointerException("Null activity");
        }
        this.f18149a = activity;
        return this;
    }
}
