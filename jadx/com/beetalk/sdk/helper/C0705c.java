package com.beetalk.sdk.helper;

import android.app.Activity;
import androidx.annotation.NonNull;

/* renamed from: com.beetalk.sdk.helper.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0705c {

    /* renamed from: com.beetalk.sdk.helper.c$a */
    public static class a extends H {

        /* renamed from: a, reason: collision with root package name */
        private Activity f10277a;

        /* renamed from: b, reason: collision with root package name */
        private final b f10278b;

        public a(@NonNull Activity activity, @NonNull b bVar) {
            this.f10277a = activity;
            this.f10278b = bVar;
        }

        public void a() {
            Activity activity = this.f10277a;
            if (activity != null) {
                activity.getApplication().unregisterActivityLifecycleCallbacks(this);
                this.f10277a = null;
            }
        }

        @Override // com.beetalk.sdk.helper.H, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            super.onActivityDestroyed(activity);
            if (activity == this.f10277a) {
                this.f10278b.a();
                a();
            }
        }
    }

    @FunctionalInterface
    /* renamed from: com.beetalk.sdk.helper.c$b */
    public interface b {
        void a();
    }

    public static a a(Activity activity, b bVar) {
        a aVar = new a(activity, bVar);
        activity.getApplication().registerActivityLifecycleCallbacks(aVar);
        return aVar;
    }
}
