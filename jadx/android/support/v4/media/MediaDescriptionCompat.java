package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.a;
import android.support.v4.media.d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f3988a;

    /* renamed from: b, reason: collision with root package name */
    private final CharSequence f3989b;

    /* renamed from: c, reason: collision with root package name */
    private final CharSequence f3990c;

    /* renamed from: d, reason: collision with root package name */
    private final CharSequence f3991d;

    /* renamed from: e, reason: collision with root package name */
    private final Bitmap f3992e;

    /* renamed from: f, reason: collision with root package name */
    private final Uri f3993f;

    /* renamed from: g, reason: collision with root package name */
    private final Bundle f3994g;

    /* renamed from: h, reason: collision with root package name */
    private final Uri f3995h;

    /* renamed from: i, reason: collision with root package name */
    private Object f3996i;

    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.i(android.support.v4.media.a.a(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i5) {
            return new MediaDescriptionCompat[i5];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private String f3997a;

        /* renamed from: b, reason: collision with root package name */
        private CharSequence f3998b;

        /* renamed from: c, reason: collision with root package name */
        private CharSequence f3999c;

        /* renamed from: d, reason: collision with root package name */
        private CharSequence f4000d;

        /* renamed from: e, reason: collision with root package name */
        private Bitmap f4001e;

        /* renamed from: f, reason: collision with root package name */
        private Uri f4002f;

        /* renamed from: g, reason: collision with root package name */
        private Bundle f4003g;

        /* renamed from: h, reason: collision with root package name */
        private Uri f4004h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f3997a, this.f3998b, this.f3999c, this.f4000d, this.f4001e, this.f4002f, this.f4003g, this.f4004h);
        }

        public b b(CharSequence charSequence) {
            this.f4000d = charSequence;
            return this;
        }

        public b c(Bundle bundle) {
            this.f4003g = bundle;
            return this;
        }

        public b d(Bitmap bitmap) {
            this.f4001e = bitmap;
            return this;
        }

        public b e(Uri uri) {
            this.f4002f = uri;
            return this;
        }

        public b f(String str) {
            this.f3997a = str;
            return this;
        }

        public b g(Uri uri) {
            this.f4004h = uri;
            return this;
        }

        public b h(CharSequence charSequence) {
            this.f3999c = charSequence;
            return this;
        }

        public b i(CharSequence charSequence) {
            this.f3998b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f3988a = str;
        this.f3989b = charSequence;
        this.f3990c = charSequence2;
        this.f3991d = charSequence3;
        this.f3992e = bitmap;
        this.f3993f = uri;
        this.f3994g = bundle;
        this.f3995h = uri2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.support.v4.media.MediaDescriptionCompat i(java.lang.Object r9) {
        /*
            r0 = 0
            if (r9 == 0) goto L7a
            int r1 = android.os.Build.VERSION.SDK_INT
            android.support.v4.media.MediaDescriptionCompat$b r2 = new android.support.v4.media.MediaDescriptionCompat$b
            r2.<init>()
            java.lang.String r3 = android.support.v4.media.a.f(r9)
            r2.f(r3)
            java.lang.CharSequence r3 = android.support.v4.media.a.h(r9)
            r2.i(r3)
            java.lang.CharSequence r3 = android.support.v4.media.a.g(r9)
            r2.h(r3)
            java.lang.CharSequence r3 = android.support.v4.media.a.b(r9)
            r2.b(r3)
            android.graphics.Bitmap r3 = android.support.v4.media.a.d(r9)
            r2.d(r3)
            android.net.Uri r3 = android.support.v4.media.a.e(r9)
            r2.e(r3)
            android.os.Bundle r3 = android.support.v4.media.a.c(r9)
            java.lang.String r4 = "android.support.v4.media.description.MEDIA_URI"
            if (r3 == 0) goto L46
            android.support.v4.media.session.MediaSessionCompat.a(r3)
            android.os.Parcelable r5 = r3.getParcelable(r4)
            android.net.Uri r5 = (android.net.Uri) r5
            goto L47
        L46:
            r5 = r0
        L47:
            if (r5 == 0) goto L5f
            java.lang.String r6 = "android.support.v4.media.description.NULL_BUNDLE_FLAG"
            boolean r7 = r3.containsKey(r6)
            if (r7 == 0) goto L59
            int r7 = r3.size()
            r8 = 2
            if (r7 != r8) goto L59
            goto L60
        L59:
            r3.remove(r4)
            r3.remove(r6)
        L5f:
            r0 = r3
        L60:
            r2.c(r0)
            if (r5 == 0) goto L69
            r2.g(r5)
            goto L74
        L69:
            r0 = 23
            if (r1 < r0) goto L74
            android.net.Uri r0 = android.support.v4.media.d.a(r9)
            r2.g(r0)
        L74:
            android.support.v4.media.MediaDescriptionCompat r0 = r2.a()
            r0.f3996i = r9
        L7a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.MediaDescriptionCompat.i(java.lang.Object):android.support.v4.media.MediaDescriptionCompat");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Object l() {
        Object obj = this.f3996i;
        if (obj != null) {
            return obj;
        }
        int i5 = Build.VERSION.SDK_INT;
        Object b5 = a.C0076a.b();
        a.C0076a.g(b5, this.f3988a);
        a.C0076a.i(b5, this.f3989b);
        a.C0076a.h(b5, this.f3990c);
        a.C0076a.c(b5, this.f3991d);
        a.C0076a.e(b5, this.f3992e);
        a.C0076a.f(b5, this.f3993f);
        Bundle bundle = this.f3994g;
        if (i5 < 23 && this.f3995h != null) {
            if (bundle == null) {
                bundle = new Bundle();
                bundle.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
            }
            bundle.putParcelable("android.support.v4.media.description.MEDIA_URI", this.f3995h);
        }
        a.C0076a.d(b5, bundle);
        if (i5 >= 23) {
            d.a.a(b5, this.f3995h);
        }
        Object a5 = a.C0076a.a(b5);
        this.f3996i = a5;
        return a5;
    }

    public String toString() {
        return ((Object) this.f3989b) + ", " + ((Object) this.f3990c) + ", " + ((Object) this.f3991d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        android.support.v4.media.a.i(l(), parcel, i5);
    }
}
