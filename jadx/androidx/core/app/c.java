package androidx.core.app;

import android.app.ActivityOptions;
import android.content.Context;
import android.os.Bundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c {

    private static class a extends c {

        /* renamed from: a, reason: collision with root package name */
        private final ActivityOptions f6117a;

        a(ActivityOptions activityOptions) {
            this.f6117a = activityOptions;
        }

        @Override // androidx.core.app.c
        public Bundle b() {
            return this.f6117a.toBundle();
        }
    }

    protected c() {
    }

    public static c a(Context context, int i5, int i6) {
        return new a(ActivityOptions.makeCustomAnimation(context, i5, i6));
    }

    public abstract Bundle b();
}
