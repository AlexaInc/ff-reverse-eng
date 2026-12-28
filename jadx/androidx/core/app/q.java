package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class q {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        final Bundle f6142a;

        /* renamed from: b, reason: collision with root package name */
        private IconCompat f6143b;

        /* renamed from: c, reason: collision with root package name */
        private final z[] f6144c;

        /* renamed from: d, reason: collision with root package name */
        private final z[] f6145d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f6146e;

        /* renamed from: f, reason: collision with root package name */
        boolean f6147f;

        /* renamed from: g, reason: collision with root package name */
        private final int f6148g;

        /* renamed from: h, reason: collision with root package name */
        private final boolean f6149h;

        /* renamed from: i, reason: collision with root package name */
        public int f6150i;

        /* renamed from: j, reason: collision with root package name */
        public CharSequence f6151j;

        /* renamed from: k, reason: collision with root package name */
        public PendingIntent f6152k;

        /* renamed from: l, reason: collision with root package name */
        private boolean f6153l;

        public a(int i5, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i5 != 0 ? IconCompat.c(null, "", i5) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.f6152k;
        }

        public boolean b() {
            return this.f6146e;
        }

        public Bundle c() {
            return this.f6142a;
        }

        public IconCompat d() {
            int i5;
            if (this.f6143b == null && (i5 = this.f6150i) != 0) {
                this.f6143b = IconCompat.c(null, "", i5);
            }
            return this.f6143b;
        }

        public z[] e() {
            return this.f6144c;
        }

        public int f() {
            return this.f6148g;
        }

        public boolean g() {
            return this.f6147f;
        }

        public CharSequence h() {
            return this.f6151j;
        }

        public boolean i() {
            return this.f6153l;
        }

        public boolean j() {
            return this.f6149h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, z[] zVarArr, z[] zVarArr2, boolean z5, int i5, boolean z6, boolean z7, boolean z8) {
            this.f6147f = true;
            this.f6143b = iconCompat;
            if (iconCompat != null && iconCompat.g() == 2) {
                this.f6150i = iconCompat.e();
            }
            this.f6151j = e.d(charSequence);
            this.f6152k = pendingIntent;
            this.f6142a = bundle == null ? new Bundle() : bundle;
            this.f6144c = zVarArr;
            this.f6145d = zVarArr2;
            this.f6146e = z5;
            this.f6148g = i5;
            this.f6147f = z6;
            this.f6149h = z7;
            this.f6153l = z8;
        }
    }

    public static class b extends f {

        /* renamed from: e, reason: collision with root package name */
        private IconCompat f6154e;

        /* renamed from: f, reason: collision with root package name */
        private IconCompat f6155f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f6156g;

        /* renamed from: h, reason: collision with root package name */
        private CharSequence f6157h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f6158i;

        private static class a {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* renamed from: androidx.core.app.q$b$b, reason: collision with other inner class name */
        private static class C0094b {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            static void c(Notification.BigPictureStyle bigPictureStyle, boolean z5) {
                bigPictureStyle.showBigPictureWhenCollapsed(z5);
            }
        }

        @Override // androidx.core.app.q.f
        public void b(p pVar) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(pVar.a()).setBigContentTitle(this.f6208b);
            IconCompat iconCompat = this.f6154e;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    C0094b.a(bigContentTitle, this.f6154e.m(pVar instanceof r ? ((r) pVar).f() : null));
                } else if (iconCompat.g() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f6154e.d());
                }
            }
            if (this.f6156g) {
                IconCompat iconCompat2 = this.f6155f;
                if (iconCompat2 == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else if (Build.VERSION.SDK_INT >= 23) {
                    a.a(bigContentTitle, this.f6155f.m(pVar instanceof r ? ((r) pVar).f() : null));
                } else if (iconCompat2.g() == 1) {
                    bigContentTitle.bigLargeIcon(this.f6155f.d());
                } else {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                }
            }
            if (this.f6210d) {
                bigContentTitle.setSummaryText(this.f6209c);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                C0094b.c(bigContentTitle, this.f6158i);
                C0094b.b(bigContentTitle, this.f6157h);
            }
        }

        @Override // androidx.core.app.q.f
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        public b h(Bitmap bitmap) {
            this.f6155f = bitmap == null ? null : IconCompat.b(bitmap);
            this.f6156g = true;
            return this;
        }

        public b i(Bitmap bitmap) {
            this.f6154e = bitmap == null ? null : IconCompat.b(bitmap);
            return this;
        }
    }

    public static class c extends f {

        /* renamed from: e, reason: collision with root package name */
        private CharSequence f6159e;

        @Override // androidx.core.app.q.f
        public void a(Bundle bundle) {
            super.a(bundle);
        }

        @Override // androidx.core.app.q.f
        public void b(p pVar) {
            Notification.BigTextStyle bigText = new Notification.BigTextStyle(pVar.a()).setBigContentTitle(this.f6208b).bigText(this.f6159e);
            if (this.f6210d) {
                bigText.setSummaryText(this.f6209c);
            }
        }

        @Override // androidx.core.app.q.f
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        public c h(CharSequence charSequence) {
            this.f6159e = e.d(charSequence);
            return this;
        }
    }

    public static final class d {
        public static Notification.BubbleMetadata a(d dVar) {
            return null;
        }
    }

    public static abstract class f {

        /* renamed from: a, reason: collision with root package name */
        protected e f6207a;

        /* renamed from: b, reason: collision with root package name */
        CharSequence f6208b;

        /* renamed from: c, reason: collision with root package name */
        CharSequence f6209c;

        /* renamed from: d, reason: collision with root package name */
        boolean f6210d = false;

        public void a(Bundle bundle) {
            if (this.f6210d) {
                bundle.putCharSequence("android.summaryText", this.f6209c);
            }
            CharSequence charSequence = this.f6208b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String c5 = c();
            if (c5 != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", c5);
            }
        }

        public abstract void b(p pVar);

        protected abstract String c();

        public RemoteViews d(p pVar) {
            return null;
        }

        public RemoteViews e(p pVar) {
            return null;
        }

        public RemoteViews f(p pVar) {
            return null;
        }

        public void g(e eVar) {
            if (this.f6207a != eVar) {
                this.f6207a = eVar;
                if (eVar != null) {
                    eVar.w(this);
                }
            }
        }
    }

    public static Bundle a(Notification notification) {
        return notification.extras;
    }

    public static Bitmap b(Context context, Bitmap bitmap) {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(J.b.f973b);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(J.b.f972a);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
        return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
    }

    public static class e {

        /* renamed from: A, reason: collision with root package name */
        boolean f6160A;

        /* renamed from: B, reason: collision with root package name */
        boolean f6161B;

        /* renamed from: C, reason: collision with root package name */
        String f6162C;

        /* renamed from: D, reason: collision with root package name */
        Bundle f6163D;

        /* renamed from: E, reason: collision with root package name */
        int f6164E;

        /* renamed from: F, reason: collision with root package name */
        int f6165F;

        /* renamed from: G, reason: collision with root package name */
        Notification f6166G;

        /* renamed from: H, reason: collision with root package name */
        RemoteViews f6167H;

        /* renamed from: I, reason: collision with root package name */
        RemoteViews f6168I;

        /* renamed from: J, reason: collision with root package name */
        RemoteViews f6169J;

        /* renamed from: K, reason: collision with root package name */
        String f6170K;

        /* renamed from: L, reason: collision with root package name */
        int f6171L;

        /* renamed from: M, reason: collision with root package name */
        String f6172M;

        /* renamed from: N, reason: collision with root package name */
        long f6173N;

        /* renamed from: O, reason: collision with root package name */
        int f6174O;

        /* renamed from: P, reason: collision with root package name */
        int f6175P;

        /* renamed from: Q, reason: collision with root package name */
        boolean f6176Q;

        /* renamed from: R, reason: collision with root package name */
        Notification f6177R;

        /* renamed from: S, reason: collision with root package name */
        boolean f6178S;

        /* renamed from: T, reason: collision with root package name */
        Object f6179T;

        /* renamed from: U, reason: collision with root package name */
        public ArrayList f6180U;

        /* renamed from: a, reason: collision with root package name */
        public Context f6181a;

        /* renamed from: b, reason: collision with root package name */
        public ArrayList f6182b;

        /* renamed from: c, reason: collision with root package name */
        public ArrayList f6183c;

        /* renamed from: d, reason: collision with root package name */
        ArrayList f6184d;

        /* renamed from: e, reason: collision with root package name */
        CharSequence f6185e;

        /* renamed from: f, reason: collision with root package name */
        CharSequence f6186f;

        /* renamed from: g, reason: collision with root package name */
        PendingIntent f6187g;

        /* renamed from: h, reason: collision with root package name */
        PendingIntent f6188h;

        /* renamed from: i, reason: collision with root package name */
        RemoteViews f6189i;

        /* renamed from: j, reason: collision with root package name */
        IconCompat f6190j;

        /* renamed from: k, reason: collision with root package name */
        CharSequence f6191k;

        /* renamed from: l, reason: collision with root package name */
        int f6192l;

        /* renamed from: m, reason: collision with root package name */
        int f6193m;

        /* renamed from: n, reason: collision with root package name */
        boolean f6194n;

        /* renamed from: o, reason: collision with root package name */
        boolean f6195o;

        /* renamed from: p, reason: collision with root package name */
        f f6196p;

        /* renamed from: q, reason: collision with root package name */
        CharSequence f6197q;

        /* renamed from: r, reason: collision with root package name */
        CharSequence f6198r;

        /* renamed from: s, reason: collision with root package name */
        CharSequence[] f6199s;

        /* renamed from: t, reason: collision with root package name */
        int f6200t;

        /* renamed from: u, reason: collision with root package name */
        int f6201u;

        /* renamed from: v, reason: collision with root package name */
        boolean f6202v;

        /* renamed from: w, reason: collision with root package name */
        String f6203w;

        /* renamed from: x, reason: collision with root package name */
        boolean f6204x;

        /* renamed from: y, reason: collision with root package name */
        String f6205y;

        /* renamed from: z, reason: collision with root package name */
        boolean f6206z;

        static class a {
            static AudioAttributes a(AudioAttributes.Builder builder) {
                return builder.build();
            }

            static AudioAttributes.Builder b() {
                return new AudioAttributes.Builder();
            }

            static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i5) {
                return builder.setContentType(i5);
            }

            static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i5) {
                return builder.setLegacyStreamType(i5);
            }

            static AudioAttributes.Builder e(AudioAttributes.Builder builder, int i5) {
                return builder.setUsage(i5);
            }
        }

        public e(Context context, String str) {
            this.f6182b = new ArrayList();
            this.f6183c = new ArrayList();
            this.f6184d = new ArrayList();
            this.f6194n = true;
            this.f6206z = false;
            this.f6164E = 0;
            this.f6165F = 0;
            this.f6171L = 0;
            this.f6174O = 0;
            this.f6175P = 0;
            Notification notification = new Notification();
            this.f6177R = notification;
            this.f6181a = context;
            this.f6170K = str;
            notification.when = System.currentTimeMillis();
            this.f6177R.audioStreamType = -1;
            this.f6193m = 0;
            this.f6180U = new ArrayList();
            this.f6176Q = true;
        }

        protected static CharSequence d(CharSequence charSequence) {
            return charSequence == null ? charSequence : charSequence.length() > 5120 ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private void m(int i5, boolean z5) {
            if (z5) {
                Notification notification = this.f6177R;
                notification.flags = i5 | notification.flags;
            } else {
                Notification notification2 = this.f6177R;
                notification2.flags = (~i5) & notification2.flags;
            }
        }

        public e A(long j5) {
            this.f6177R.when = j5;
            return this;
        }

        public e a(int i5, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f6182b.add(new a(i5, charSequence, pendingIntent));
            return this;
        }

        public Notification b() {
            return new r(this).c();
        }

        public Bundle c() {
            if (this.f6163D == null) {
                this.f6163D = new Bundle();
            }
            return this.f6163D;
        }

        public e e(boolean z5) {
            m(16, z5);
            return this;
        }

        public e f(String str) {
            this.f6170K = str;
            return this;
        }

        public e g(int i5) {
            this.f6164E = i5;
            return this;
        }

        public e h(PendingIntent pendingIntent) {
            this.f6187g = pendingIntent;
            return this;
        }

        public e i(CharSequence charSequence) {
            this.f6186f = d(charSequence);
            return this;
        }

        public e j(CharSequence charSequence) {
            this.f6185e = d(charSequence);
            return this;
        }

        public e k(int i5) {
            Notification notification = this.f6177R;
            notification.defaults = i5;
            if ((i5 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public e l(PendingIntent pendingIntent) {
            this.f6177R.deleteIntent = pendingIntent;
            return this;
        }

        public e n(Bitmap bitmap) {
            this.f6190j = bitmap == null ? null : IconCompat.b(q.b(this.f6181a, bitmap));
            return this;
        }

        public e o(int i5, int i6, int i7) {
            Notification notification = this.f6177R;
            notification.ledARGB = i5;
            notification.ledOnMS = i6;
            notification.ledOffMS = i7;
            notification.flags = ((i6 == 0 || i7 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public e p(boolean z5) {
            this.f6206z = z5;
            return this;
        }

        public e q(int i5) {
            this.f6192l = i5;
            return this;
        }

        public e r(int i5) {
            this.f6193m = i5;
            return this;
        }

        public e s(boolean z5) {
            this.f6194n = z5;
            return this;
        }

        public e t(int i5) {
            this.f6177R.icon = i5;
            return this;
        }

        public e u(Uri uri) {
            Notification notification = this.f6177R;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder e5 = a.e(a.c(a.b(), 4), 5);
            this.f6177R.audioAttributes = a.a(e5);
            return this;
        }

        public e v(Uri uri, int i5) {
            Notification notification = this.f6177R;
            notification.sound = uri;
            notification.audioStreamType = i5;
            AudioAttributes.Builder d5 = a.d(a.c(a.b(), 4), i5);
            this.f6177R.audioAttributes = a.a(d5);
            return this;
        }

        public e w(f fVar) {
            if (this.f6196p != fVar) {
                this.f6196p = fVar;
                if (fVar != null) {
                    fVar.g(this);
                }
            }
            return this;
        }

        public e x(CharSequence charSequence) {
            this.f6177R.tickerText = d(charSequence);
            return this;
        }

        public e y(long[] jArr) {
            this.f6177R.vibrate = jArr;
            return this;
        }

        public e z(int i5) {
            this.f6165F = i5;
            return this;
        }

        public e(Context context) {
            this(context, null);
        }
    }
}
