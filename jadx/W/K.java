package W;

import android.os.Build;
import android.view.ScrollFeedbackProvider;
import android.view.View;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class K {

    /* renamed from: a, reason: collision with root package name */
    private final d f3038a;

    private static class b implements d {

        /* renamed from: a, reason: collision with root package name */
        private final ScrollFeedbackProvider f3039a;

        b(View view) {
            this.f3039a = ScrollFeedbackProvider.createProvider(view);
        }

        @Override // W.K.d
        public void a(int i5, int i6, int i7, boolean z5) {
            this.f3039a.onScrollLimit(i5, i6, i7, z5);
        }

        @Override // W.K.d
        public void b(int i5, int i6, int i7, int i8) {
            this.f3039a.onScrollProgress(i5, i6, i7, i8);
        }
    }

    private interface d {
        void a(int i5, int i6, int i7, boolean z5);

        void b(int i5, int i6, int i7, int i8);
    }

    private K(View view) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f3038a = new b(view);
        } else {
            this.f3038a = new c();
        }
    }

    public static K a(View view) {
        return new K(view);
    }

    public void b(int i5, int i6, int i7, boolean z5) {
        this.f3038a.a(i5, i6, i7, z5);
    }

    public void c(int i5, int i6, int i7, int i8) {
        this.f3038a.b(i5, i6, i7, i8);
    }

    private static class c implements d {
        private c() {
        }

        @Override // W.K.d
        public void a(int i5, int i6, int i7, boolean z5) {
        }

        @Override // W.K.d
        public void b(int i5, int i6, int i7, int i8) {
        }
    }
}
