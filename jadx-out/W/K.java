package W;

/* loaded from: /home/user/ff_apk/classes.dex */
public class K {

    /* renamed from: a, reason: collision with root package name */
    private final W.K.d f5182a;

    private static class b implements W.K.d {

        /* renamed from: a, reason: collision with root package name */
        private final android.view.ScrollFeedbackProvider f5183a;

        b(android.view.View view) {
            this.f5183a = android.view.ScrollFeedbackProvider.createProvider(view);
        }

        @Override // W.K.d
        public void a(int i9, int i10, int i11, boolean z9) {
            this.f5183a.onScrollLimit(i9, i10, i11, z9);
        }

        @Override // W.K.d
        public void b(int i9, int i10, int i11, int i12) {
            this.f5183a.onScrollProgress(i9, i10, i11, i12);
        }
    }

    private interface d {
        void a(int i9, int i10, int i11, boolean z9);

        void b(int i9, int i10, int i11, int i12);
    }

    private K(android.view.View view) {
        if (android.os.Build.VERSION.SDK_INT >= 35) {
            this.f5182a = new W.K.b(view);
        } else {
            this.f5182a = new W.K.c();
        }
    }

    public static W.K a(android.view.View view) {
        return new W.K(view);
    }

    public void b(int i9, int i10, int i11, boolean z9) {
        this.f5182a.a(i9, i10, i11, z9);
    }

    public void c(int i9, int i10, int i11, int i12) {
        this.f5182a.b(i9, i10, i11, i12);
    }

    private static class c implements W.K.d {
        private c() {
        }

        @Override // W.K.d
        public void a(int i9, int i10, int i11, boolean z9) {
        }

        @Override // W.K.d
        public void b(int i9, int i10, int i11, int i12) {
        }
    }
}
