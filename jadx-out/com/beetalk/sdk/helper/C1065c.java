package com.beetalk.sdk.helper;

/* renamed from: com.beetalk.sdk.helper.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C1065c {

    /* renamed from: com.beetalk.sdk.helper.c$a */
    public static class a extends com.beetalk.sdk.helper.H {

        /* renamed from: a, reason: collision with root package name */
        private android.app.Activity f13360a;

        /* renamed from: b, reason: collision with root package name */
        private final com.beetalk.sdk.helper.C1065c.b f13361b;

        public a(@androidx.annotation.NonNull android.app.Activity activity, @androidx.annotation.NonNull com.beetalk.sdk.helper.C1065c.b bVar) {
            this.f13360a = activity;
            this.f13361b = bVar;
        }

        public void a() {
            android.app.Activity activity = this.f13360a;
            if (activity != null) {
                activity.getApplication().unregisterActivityLifecycleCallbacks(this);
                this.f13360a = null;
            }
        }

        @Override // com.beetalk.sdk.helper.H, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(android.app.Activity activity) {
            super.onActivityDestroyed(activity);
            if (activity == this.f13360a) {
                this.f13361b.a();
                a();
            }
        }
    }

    @java.lang.FunctionalInterface
    /* renamed from: com.beetalk.sdk.helper.c$b */
    public interface b {
        void a();
    }

    public static com.beetalk.sdk.helper.C1065c.a a(android.app.Activity activity, com.beetalk.sdk.helper.C1065c.b bVar) {
        com.beetalk.sdk.helper.C1065c.a aVar = new com.beetalk.sdk.helper.C1065c.a(activity, bVar);
        activity.getApplication().registerActivityLifecycleCallbacks(aVar);
        return aVar;
    }
}
