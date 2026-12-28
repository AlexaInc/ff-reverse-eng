package androidx.core.app;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class q {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        final android.os.Bundle f9108a;

        /* renamed from: b, reason: collision with root package name */
        private androidx.core.graphics.drawable.IconCompat f9109b;

        /* renamed from: c, reason: collision with root package name */
        private final androidx.core.app.z[] f9110c;

        /* renamed from: d, reason: collision with root package name */
        private final androidx.core.app.z[] f9111d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f9112e;

        /* renamed from: f, reason: collision with root package name */
        boolean f9113f;

        /* renamed from: g, reason: collision with root package name */
        private final int f9114g;

        /* renamed from: h, reason: collision with root package name */
        private final boolean f9115h;

        /* renamed from: i, reason: collision with root package name */
        public int f9116i;

        /* renamed from: j, reason: collision with root package name */
        public java.lang.CharSequence f9117j;

        /* renamed from: k, reason: collision with root package name */
        public android.app.PendingIntent f9118k;

        /* renamed from: l, reason: collision with root package name */
        private boolean f9119l;

        public a(int i9, java.lang.CharSequence charSequence, android.app.PendingIntent pendingIntent) {
            this(i9 != 0 ? androidx.core.graphics.drawable.IconCompat.c(null, "", i9) : null, charSequence, pendingIntent);
        }

        public android.app.PendingIntent a() {
            return this.f9118k;
        }

        public boolean b() {
            return this.f9112e;
        }

        public android.os.Bundle c() {
            return this.f9108a;
        }

        public androidx.core.graphics.drawable.IconCompat d() {
            int i9;
            if (this.f9109b == null && (i9 = this.f9116i) != 0) {
                this.f9109b = androidx.core.graphics.drawable.IconCompat.c(null, "", i9);
            }
            return this.f9109b;
        }

        public androidx.core.app.z[] e() {
            return this.f9110c;
        }

        public int f() {
            return this.f9114g;
        }

        public boolean g() {
            return this.f9113f;
        }

        public java.lang.CharSequence h() {
            return this.f9117j;
        }

        public boolean i() {
            return this.f9119l;
        }

        public boolean j() {
            return this.f9115h;
        }

        public a(androidx.core.graphics.drawable.IconCompat iconCompat, java.lang.CharSequence charSequence, android.app.PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new android.os.Bundle(), null, null, true, 0, true, false, false);
        }

        a(androidx.core.graphics.drawable.IconCompat iconCompat, java.lang.CharSequence charSequence, android.app.PendingIntent pendingIntent, android.os.Bundle bundle, androidx.core.app.z[] zVarArr, androidx.core.app.z[] zVarArr2, boolean z9, int i9, boolean z10, boolean z11, boolean z12) {
            this.f9113f = true;
            this.f9109b = iconCompat;
            if (iconCompat != null && iconCompat.g() == 2) {
                this.f9116i = iconCompat.e();
            }
            this.f9117j = androidx.core.app.q.e.d(charSequence);
            this.f9118k = pendingIntent;
            this.f9108a = bundle == null ? new android.os.Bundle() : bundle;
            this.f9110c = zVarArr;
            this.f9111d = zVarArr2;
            this.f9112e = z9;
            this.f9114g = i9;
            this.f9113f = z10;
            this.f9115h = z11;
            this.f9119l = z12;
        }
    }

    public static class b extends androidx.core.app.q.f {

        /* renamed from: e, reason: collision with root package name */
        private androidx.core.graphics.drawable.IconCompat f9120e;

        /* renamed from: f, reason: collision with root package name */
        private androidx.core.graphics.drawable.IconCompat f9121f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f9122g;

        /* renamed from: h, reason: collision with root package name */
        private java.lang.CharSequence f9123h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f9124i;

        private static class a {
            static void a(android.app.Notification.BigPictureStyle bigPictureStyle, android.graphics.drawable.Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* renamed from: androidx.core.app.q$b$b, reason: collision with other inner class name */
        private static class C0158b {
            static void a(android.app.Notification.BigPictureStyle bigPictureStyle, android.graphics.drawable.Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            static void b(android.app.Notification.BigPictureStyle bigPictureStyle, java.lang.CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            static void c(android.app.Notification.BigPictureStyle bigPictureStyle, boolean z9) {
                bigPictureStyle.showBigPictureWhenCollapsed(z9);
            }
        }

        @Override // androidx.core.app.q.f
        public void b(androidx.core.app.p pVar) {
            android.app.Notification.BigPictureStyle bigContentTitle = new android.app.Notification.BigPictureStyle(pVar.a()).setBigContentTitle(this.f9174b);
            androidx.core.graphics.drawable.IconCompat iconCompat = this.f9120e;
            if (iconCompat != null) {
                if (android.os.Build.VERSION.SDK_INT >= 31) {
                    androidx.core.app.q.b.C0158b.a(bigContentTitle, this.f9120e.m(pVar instanceof androidx.core.app.r ? ((androidx.core.app.r) pVar).f() : null));
                } else if (iconCompat.g() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f9120e.d());
                }
            }
            if (this.f9122g) {
                androidx.core.graphics.drawable.IconCompat iconCompat2 = this.f9121f;
                if (iconCompat2 == null) {
                    bigContentTitle.bigLargeIcon((android.graphics.Bitmap) null);
                } else if (android.os.Build.VERSION.SDK_INT >= 23) {
                    androidx.core.app.q.b.a.a(bigContentTitle, this.f9121f.m(pVar instanceof androidx.core.app.r ? ((androidx.core.app.r) pVar).f() : null));
                } else if (iconCompat2.g() == 1) {
                    bigContentTitle.bigLargeIcon(this.f9121f.d());
                } else {
                    bigContentTitle.bigLargeIcon((android.graphics.Bitmap) null);
                }
            }
            if (this.f9176d) {
                bigContentTitle.setSummaryText(this.f9175c);
            }
            if (android.os.Build.VERSION.SDK_INT >= 31) {
                androidx.core.app.q.b.C0158b.c(bigContentTitle, this.f9124i);
                androidx.core.app.q.b.C0158b.b(bigContentTitle, this.f9123h);
            }
        }

        @Override // androidx.core.app.q.f
        protected java.lang.String c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        public androidx.core.app.q.b h(android.graphics.Bitmap bitmap) {
            this.f9121f = bitmap == null ? null : androidx.core.graphics.drawable.IconCompat.b(bitmap);
            this.f9122g = true;
            return this;
        }

        public androidx.core.app.q.b i(android.graphics.Bitmap bitmap) {
            this.f9120e = bitmap == null ? null : androidx.core.graphics.drawable.IconCompat.b(bitmap);
            return this;
        }
    }

    public static class c extends androidx.core.app.q.f {

        /* renamed from: e, reason: collision with root package name */
        private java.lang.CharSequence f9125e;

        @Override // androidx.core.app.q.f
        public void a(android.os.Bundle bundle) {
            super.a(bundle);
        }

        @Override // androidx.core.app.q.f
        public void b(androidx.core.app.p pVar) {
            android.app.Notification.BigTextStyle bigText = new android.app.Notification.BigTextStyle(pVar.a()).setBigContentTitle(this.f9174b).bigText(this.f9125e);
            if (this.f9176d) {
                bigText.setSummaryText(this.f9175c);
            }
        }

        @Override // androidx.core.app.q.f
        protected java.lang.String c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        public androidx.core.app.q.c h(java.lang.CharSequence charSequence) {
            this.f9125e = androidx.core.app.q.e.d(charSequence);
            return this;
        }
    }

    public static final class d {
        public static android.app.Notification.BubbleMetadata a(androidx.core.app.q.d dVar) {
            return null;
        }
    }

    public static abstract class f {

        /* renamed from: a, reason: collision with root package name */
        protected androidx.core.app.q.e f9173a;

        /* renamed from: b, reason: collision with root package name */
        java.lang.CharSequence f9174b;

        /* renamed from: c, reason: collision with root package name */
        java.lang.CharSequence f9175c;

        /* renamed from: d, reason: collision with root package name */
        boolean f9176d = false;

        public void a(android.os.Bundle bundle) {
            if (this.f9176d) {
                bundle.putCharSequence("android.summaryText", this.f9175c);
            }
            java.lang.CharSequence charSequence = this.f9174b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            java.lang.String c9 = c();
            if (c9 != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", c9);
            }
        }

        public abstract void b(androidx.core.app.p pVar);

        protected abstract java.lang.String c();

        public android.widget.RemoteViews d(androidx.core.app.p pVar) {
            return null;
        }

        public android.widget.RemoteViews e(androidx.core.app.p pVar) {
            return null;
        }

        public android.widget.RemoteViews f(androidx.core.app.p pVar) {
            return null;
        }

        public void g(androidx.core.app.q.e eVar) {
            if (this.f9173a != eVar) {
                this.f9173a = eVar;
                if (eVar != null) {
                    eVar.w(this);
                }
            }
        }
    }

    public static android.os.Bundle a(android.app.Notification notification) {
        return notification.extras;
    }

    public static android.graphics.Bitmap b(android.content.Context context, android.graphics.Bitmap bitmap) {
        if (bitmap == null || android.os.Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        android.content.res.Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(J.b.f1680b);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(J.b.f1679a);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double min = java.lang.Math.min(dimensionPixelSize / java.lang.Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / java.lang.Math.max(1, bitmap.getHeight()));
        return android.graphics.Bitmap.createScaledBitmap(bitmap, (int) java.lang.Math.ceil(bitmap.getWidth() * min), (int) java.lang.Math.ceil(bitmap.getHeight() * min), true);
    }

    public static class e {

        /* renamed from: A, reason: collision with root package name */
        boolean f9126A;

        /* renamed from: B, reason: collision with root package name */
        boolean f9127B;

        /* renamed from: C, reason: collision with root package name */
        java.lang.String f9128C;

        /* renamed from: D, reason: collision with root package name */
        android.os.Bundle f9129D;

        /* renamed from: E, reason: collision with root package name */
        int f9130E;

        /* renamed from: F, reason: collision with root package name */
        int f9131F;

        /* renamed from: G, reason: collision with root package name */
        android.app.Notification f9132G;

        /* renamed from: H, reason: collision with root package name */
        android.widget.RemoteViews f9133H;

        /* renamed from: I, reason: collision with root package name */
        android.widget.RemoteViews f9134I;

        /* renamed from: J, reason: collision with root package name */
        android.widget.RemoteViews f9135J;

        /* renamed from: K, reason: collision with root package name */
        java.lang.String f9136K;

        /* renamed from: L, reason: collision with root package name */
        int f9137L;

        /* renamed from: M, reason: collision with root package name */
        java.lang.String f9138M;

        /* renamed from: N, reason: collision with root package name */
        long f9139N;

        /* renamed from: O, reason: collision with root package name */
        int f9140O;

        /* renamed from: P, reason: collision with root package name */
        int f9141P;

        /* renamed from: Q, reason: collision with root package name */
        boolean f9142Q;

        /* renamed from: R, reason: collision with root package name */
        android.app.Notification f9143R;

        /* renamed from: S, reason: collision with root package name */
        boolean f9144S;

        /* renamed from: T, reason: collision with root package name */
        java.lang.Object f9145T;

        /* renamed from: U, reason: collision with root package name */
        public java.util.ArrayList f9146U;

        /* renamed from: a, reason: collision with root package name */
        public android.content.Context f9147a;

        /* renamed from: b, reason: collision with root package name */
        public java.util.ArrayList f9148b;

        /* renamed from: c, reason: collision with root package name */
        public java.util.ArrayList f9149c;

        /* renamed from: d, reason: collision with root package name */
        java.util.ArrayList f9150d;

        /* renamed from: e, reason: collision with root package name */
        java.lang.CharSequence f9151e;

        /* renamed from: f, reason: collision with root package name */
        java.lang.CharSequence f9152f;

        /* renamed from: g, reason: collision with root package name */
        android.app.PendingIntent f9153g;

        /* renamed from: h, reason: collision with root package name */
        android.app.PendingIntent f9154h;

        /* renamed from: i, reason: collision with root package name */
        android.widget.RemoteViews f9155i;

        /* renamed from: j, reason: collision with root package name */
        androidx.core.graphics.drawable.IconCompat f9156j;

        /* renamed from: k, reason: collision with root package name */
        java.lang.CharSequence f9157k;

        /* renamed from: l, reason: collision with root package name */
        int f9158l;

        /* renamed from: m, reason: collision with root package name */
        int f9159m;

        /* renamed from: n, reason: collision with root package name */
        boolean f9160n;

        /* renamed from: o, reason: collision with root package name */
        boolean f9161o;

        /* renamed from: p, reason: collision with root package name */
        androidx.core.app.q.f f9162p;

        /* renamed from: q, reason: collision with root package name */
        java.lang.CharSequence f9163q;

        /* renamed from: r, reason: collision with root package name */
        java.lang.CharSequence f9164r;

        /* renamed from: s, reason: collision with root package name */
        java.lang.CharSequence[] f9165s;

        /* renamed from: t, reason: collision with root package name */
        int f9166t;

        /* renamed from: u, reason: collision with root package name */
        int f9167u;

        /* renamed from: v, reason: collision with root package name */
        boolean f9168v;

        /* renamed from: w, reason: collision with root package name */
        java.lang.String f9169w;

        /* renamed from: x, reason: collision with root package name */
        boolean f9170x;

        /* renamed from: y, reason: collision with root package name */
        java.lang.String f9171y;

        /* renamed from: z, reason: collision with root package name */
        boolean f9172z;

        static class a {
            static android.media.AudioAttributes a(android.media.AudioAttributes.Builder builder) {
                return builder.build();
            }

            static android.media.AudioAttributes.Builder b() {
                return new android.media.AudioAttributes.Builder();
            }

            static android.media.AudioAttributes.Builder c(android.media.AudioAttributes.Builder builder, int i9) {
                return builder.setContentType(i9);
            }

            static android.media.AudioAttributes.Builder d(android.media.AudioAttributes.Builder builder, int i9) {
                return builder.setLegacyStreamType(i9);
            }

            static android.media.AudioAttributes.Builder e(android.media.AudioAttributes.Builder builder, int i9) {
                return builder.setUsage(i9);
            }
        }

        public e(android.content.Context context, java.lang.String str) {
            this.f9148b = new java.util.ArrayList();
            this.f9149c = new java.util.ArrayList();
            this.f9150d = new java.util.ArrayList();
            this.f9160n = true;
            this.f9172z = false;
            this.f9130E = 0;
            this.f9131F = 0;
            this.f9137L = 0;
            this.f9140O = 0;
            this.f9141P = 0;
            android.app.Notification notification = new android.app.Notification();
            this.f9143R = notification;
            this.f9147a = context;
            this.f9136K = str;
            notification.when = java.lang.System.currentTimeMillis();
            this.f9143R.audioStreamType = -1;
            this.f9159m = 0;
            this.f9146U = new java.util.ArrayList();
            this.f9142Q = true;
        }

        protected static java.lang.CharSequence d(java.lang.CharSequence charSequence) {
            return charSequence == null ? charSequence : charSequence.length() > 5120 ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private void m(int i9, boolean z9) {
            if (z9) {
                android.app.Notification notification = this.f9143R;
                notification.flags = i9 | notification.flags;
            } else {
                android.app.Notification notification2 = this.f9143R;
                notification2.flags = (~i9) & notification2.flags;
            }
        }

        public androidx.core.app.q.e A(long j9) {
            this.f9143R.when = j9;
            return this;
        }

        public androidx.core.app.q.e a(int i9, java.lang.CharSequence charSequence, android.app.PendingIntent pendingIntent) {
            this.f9148b.add(new androidx.core.app.q.a(i9, charSequence, pendingIntent));
            return this;
        }

        public android.app.Notification b() {
            return new androidx.core.app.r(this).c();
        }

        public android.os.Bundle c() {
            if (this.f9129D == null) {
                this.f9129D = new android.os.Bundle();
            }
            return this.f9129D;
        }

        public androidx.core.app.q.e e(boolean z9) {
            m(16, z9);
            return this;
        }

        public androidx.core.app.q.e f(java.lang.String str) {
            this.f9136K = str;
            return this;
        }

        public androidx.core.app.q.e g(int i9) {
            this.f9130E = i9;
            return this;
        }

        public androidx.core.app.q.e h(android.app.PendingIntent pendingIntent) {
            this.f9153g = pendingIntent;
            return this;
        }

        public androidx.core.app.q.e i(java.lang.CharSequence charSequence) {
            this.f9152f = d(charSequence);
            return this;
        }

        public androidx.core.app.q.e j(java.lang.CharSequence charSequence) {
            this.f9151e = d(charSequence);
            return this;
        }

        public androidx.core.app.q.e k(int i9) {
            android.app.Notification notification = this.f9143R;
            notification.defaults = i9;
            if ((i9 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public androidx.core.app.q.e l(android.app.PendingIntent pendingIntent) {
            this.f9143R.deleteIntent = pendingIntent;
            return this;
        }

        public androidx.core.app.q.e n(android.graphics.Bitmap bitmap) {
            this.f9156j = bitmap == null ? null : androidx.core.graphics.drawable.IconCompat.b(androidx.core.app.q.b(this.f9147a, bitmap));
            return this;
        }

        public androidx.core.app.q.e o(int i9, int i10, int i11) {
            android.app.Notification notification = this.f9143R;
            notification.ledARGB = i9;
            notification.ledOnMS = i10;
            notification.ledOffMS = i11;
            notification.flags = ((i10 == 0 || i11 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public androidx.core.app.q.e p(boolean z9) {
            this.f9172z = z9;
            return this;
        }

        public androidx.core.app.q.e q(int i9) {
            this.f9158l = i9;
            return this;
        }

        public androidx.core.app.q.e r(int i9) {
            this.f9159m = i9;
            return this;
        }

        public androidx.core.app.q.e s(boolean z9) {
            this.f9160n = z9;
            return this;
        }

        public androidx.core.app.q.e t(int i9) {
            this.f9143R.icon = i9;
            return this;
        }

        public androidx.core.app.q.e u(android.net.Uri uri) {
            android.app.Notification notification = this.f9143R;
            notification.sound = uri;
            notification.audioStreamType = -1;
            android.media.AudioAttributes.Builder e9 = androidx.core.app.q.e.a.e(androidx.core.app.q.e.a.c(androidx.core.app.q.e.a.b(), 4), 5);
            this.f9143R.audioAttributes = androidx.core.app.q.e.a.a(e9);
            return this;
        }

        public androidx.core.app.q.e v(android.net.Uri uri, int i9) {
            android.app.Notification notification = this.f9143R;
            notification.sound = uri;
            notification.audioStreamType = i9;
            android.media.AudioAttributes.Builder d9 = androidx.core.app.q.e.a.d(androidx.core.app.q.e.a.c(androidx.core.app.q.e.a.b(), 4), i9);
            this.f9143R.audioAttributes = androidx.core.app.q.e.a.a(d9);
            return this;
        }

        public androidx.core.app.q.e w(androidx.core.app.q.f fVar) {
            if (this.f9162p != fVar) {
                this.f9162p = fVar;
                if (fVar != null) {
                    fVar.g(this);
                }
            }
            return this;
        }

        public androidx.core.app.q.e x(java.lang.CharSequence charSequence) {
            this.f9143R.tickerText = d(charSequence);
            return this;
        }

        public androidx.core.app.q.e y(long[] jArr) {
            this.f9143R.vibrate = jArr;
            return this;
        }

        public androidx.core.app.q.e z(int i9) {
            this.f9131F = i9;
            return this;
        }

        public e(android.content.Context context) {
            this(context, null);
        }
    }
}
