package Z;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final c f3591a;

    private interface c {
        Uri a();

        void b();

        Uri c();

        Object d();

        ClipDescription getDescription();
    }

    public f(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f3591a = new a(uri, clipDescription, uri2);
        } else {
            this.f3591a = new b(uri, clipDescription, uri2);
        }
    }

    public static f f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new f(new a(obj));
        }
        return null;
    }

    public Uri a() {
        return this.f3591a.a();
    }

    public ClipDescription b() {
        return this.f3591a.getDescription();
    }

    public Uri c() {
        return this.f3591a.c();
    }

    public void d() {
        this.f3591a.b();
    }

    public Object e() {
        return this.f3591a.d();
    }

    private static final class a implements c {

        /* renamed from: a, reason: collision with root package name */
        final InputContentInfo f3592a;

        a(Object obj) {
            this.f3592a = (InputContentInfo) obj;
        }

        @Override // Z.f.c
        public Uri a() {
            return this.f3592a.getContentUri();
        }

        @Override // Z.f.c
        public void b() {
            this.f3592a.requestPermission();
        }

        @Override // Z.f.c
        public Uri c() {
            return this.f3592a.getLinkUri();
        }

        @Override // Z.f.c
        public Object d() {
            return this.f3592a;
        }

        @Override // Z.f.c
        public ClipDescription getDescription() {
            return this.f3592a.getDescription();
        }

        a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f3592a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    private f(c cVar) {
        this.f3591a = cVar;
    }

    private static final class b implements c {

        /* renamed from: a, reason: collision with root package name */
        private final Uri f3593a;

        /* renamed from: b, reason: collision with root package name */
        private final ClipDescription f3594b;

        /* renamed from: c, reason: collision with root package name */
        private final Uri f3595c;

        b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f3593a = uri;
            this.f3594b = clipDescription;
            this.f3595c = uri2;
        }

        @Override // Z.f.c
        public Uri a() {
            return this.f3593a;
        }

        @Override // Z.f.c
        public Uri c() {
            return this.f3595c;
        }

        @Override // Z.f.c
        public Object d() {
            return null;
        }

        @Override // Z.f.c
        public ClipDescription getDescription() {
            return this.f3594b;
        }

        @Override // Z.f.c
        public void b() {
        }
    }
}
