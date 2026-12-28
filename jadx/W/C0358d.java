package W;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import j$.util.Objects;

/* renamed from: W.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0358d {

    /* renamed from: a, reason: collision with root package name */
    private final f f3093a;

    /* renamed from: W.d$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final c f3094a;

        public a(ClipData clipData, int i5) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f3094a = new b(clipData, i5);
            } else {
                this.f3094a = new C0066d(clipData, i5);
            }
        }

        public C0358d a() {
            return this.f3094a.build();
        }

        public a b(Bundle bundle) {
            this.f3094a.setExtras(bundle);
            return this;
        }

        public a c(int i5) {
            this.f3094a.b(i5);
            return this;
        }

        public a d(Uri uri) {
            this.f3094a.a(uri);
            return this;
        }
    }

    /* renamed from: W.d$b */
    private static final class b implements c {

        /* renamed from: a, reason: collision with root package name */
        private final ContentInfo.Builder f3095a;

        b(ClipData clipData, int i5) {
            this.f3095a = AbstractC0364g.a(clipData, i5);
        }

        @Override // W.C0358d.c
        public void a(Uri uri) {
            this.f3095a.setLinkUri(uri);
        }

        @Override // W.C0358d.c
        public void b(int i5) {
            this.f3095a.setFlags(i5);
        }

        @Override // W.C0358d.c
        public C0358d build() {
            ContentInfo build;
            build = this.f3095a.build();
            return new C0358d(new e(build));
        }

        @Override // W.C0358d.c
        public void setExtras(Bundle bundle) {
            this.f3095a.setExtras(bundle);
        }
    }

    /* renamed from: W.d$c */
    private interface c {
        void a(Uri uri);

        void b(int i5);

        C0358d build();

        void setExtras(Bundle bundle);
    }

    /* renamed from: W.d$d, reason: collision with other inner class name */
    private static final class C0066d implements c {

        /* renamed from: a, reason: collision with root package name */
        ClipData f3096a;

        /* renamed from: b, reason: collision with root package name */
        int f3097b;

        /* renamed from: c, reason: collision with root package name */
        int f3098c;

        /* renamed from: d, reason: collision with root package name */
        Uri f3099d;

        /* renamed from: e, reason: collision with root package name */
        Bundle f3100e;

        C0066d(ClipData clipData, int i5) {
            this.f3096a = clipData;
            this.f3097b = i5;
        }

        @Override // W.C0358d.c
        public void a(Uri uri) {
            this.f3099d = uri;
        }

        @Override // W.C0358d.c
        public void b(int i5) {
            this.f3098c = i5;
        }

        @Override // W.C0358d.c
        public C0358d build() {
            return new C0358d(new g(this));
        }

        @Override // W.C0358d.c
        public void setExtras(Bundle bundle) {
            this.f3100e = bundle;
        }
    }

    /* renamed from: W.d$e */
    private static final class e implements f {

        /* renamed from: a, reason: collision with root package name */
        private final ContentInfo f3101a;

        e(ContentInfo contentInfo) {
            this.f3101a = AbstractC0356c.a(V.g.g(contentInfo));
        }

        @Override // W.C0358d.f
        public ClipData a() {
            ClipData clip;
            clip = this.f3101a.getClip();
            return clip;
        }

        @Override // W.C0358d.f
        public int b() {
            int flags;
            flags = this.f3101a.getFlags();
            return flags;
        }

        @Override // W.C0358d.f
        public ContentInfo c() {
            return this.f3101a;
        }

        @Override // W.C0358d.f
        public int d() {
            int source;
            source = this.f3101a.getSource();
            return source;
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f3101a + "}";
        }
    }

    /* renamed from: W.d$f */
    private interface f {
        ClipData a();

        int b();

        ContentInfo c();

        int d();
    }

    /* renamed from: W.d$g */
    private static final class g implements f {

        /* renamed from: a, reason: collision with root package name */
        private final ClipData f3102a;

        /* renamed from: b, reason: collision with root package name */
        private final int f3103b;

        /* renamed from: c, reason: collision with root package name */
        private final int f3104c;

        /* renamed from: d, reason: collision with root package name */
        private final Uri f3105d;

        /* renamed from: e, reason: collision with root package name */
        private final Bundle f3106e;

        g(C0066d c0066d) {
            this.f3102a = (ClipData) V.g.g(c0066d.f3096a);
            this.f3103b = V.g.c(c0066d.f3097b, 0, 5, "source");
            this.f3104c = V.g.f(c0066d.f3098c, 1);
            this.f3105d = c0066d.f3099d;
            this.f3106e = c0066d.f3100e;
        }

        @Override // W.C0358d.f
        public ClipData a() {
            return this.f3102a;
        }

        @Override // W.C0358d.f
        public int b() {
            return this.f3104c;
        }

        @Override // W.C0358d.f
        public ContentInfo c() {
            return null;
        }

        @Override // W.C0358d.f
        public int d() {
            return this.f3103b;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.f3102a.getDescription());
            sb.append(", source=");
            sb.append(C0358d.e(this.f3103b));
            sb.append(", flags=");
            sb.append(C0358d.a(this.f3104c));
            if (this.f3105d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f3105d.toString().length() + ")";
            }
            sb.append(str);
            sb.append(this.f3106e != null ? ", hasExtras" : "");
            sb.append("}");
            return sb.toString();
        }
    }

    C0358d(f fVar) {
        this.f3093a = fVar;
    }

    static String a(int i5) {
        return (i5 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i5);
    }

    static String e(int i5) {
        return i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? i5 != 5 ? String.valueOf(i5) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    public static C0358d g(ContentInfo contentInfo) {
        return new C0358d(new e(contentInfo));
    }

    public ClipData b() {
        return this.f3093a.a();
    }

    public int c() {
        return this.f3093a.b();
    }

    public int d() {
        return this.f3093a.d();
    }

    public ContentInfo f() {
        ContentInfo c5 = this.f3093a.c();
        Objects.requireNonNull(c5);
        return AbstractC0356c.a(c5);
    }

    public String toString() {
        return this.f3093a.toString();
    }
}
