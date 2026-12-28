package androidx.core.app;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c {

    private static class a extends androidx.core.app.c {

        /* renamed from: a, reason: collision with root package name */
        private final android.app.ActivityOptions f9083a;

        a(android.app.ActivityOptions activityOptions) {
            this.f9083a = activityOptions;
        }

        @Override // androidx.core.app.c
        public android.os.Bundle b() {
            return this.f9083a.toBundle();
        }
    }

    protected c() {
    }

    public static androidx.core.app.c a(android.content.Context context, int i9, int i10) {
        return new androidx.core.app.c.a(android.app.ActivityOptions.makeCustomAnimation(context, i9, i10));
    }

    public abstract android.os.Bundle b();
}
