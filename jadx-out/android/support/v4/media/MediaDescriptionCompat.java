package android.support.v4.media;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class MediaDescriptionCompat implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<android.support.v4.media.MediaDescriptionCompat> CREATOR = new android.support.v4.media.MediaDescriptionCompat.a();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f6931a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.CharSequence f6932b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.CharSequence f6933c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.CharSequence f6934d;

    /* renamed from: e, reason: collision with root package name */
    private final android.graphics.Bitmap f6935e;

    /* renamed from: f, reason: collision with root package name */
    private final android.net.Uri f6936f;

    /* renamed from: g, reason: collision with root package name */
    private final android.os.Bundle f6937g;

    /* renamed from: h, reason: collision with root package name */
    private final android.net.Uri f6938h;

    /* renamed from: i, reason: collision with root package name */
    private java.lang.Object f6939i;

    static class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public android.support.v4.media.MediaDescriptionCompat createFromParcel(android.os.Parcel parcel) {
            return android.support.v4.media.MediaDescriptionCompat.i(android.support.v4.media.a.a(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public android.support.v4.media.MediaDescriptionCompat[] newArray(int i9) {
            return new android.support.v4.media.MediaDescriptionCompat[i9];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f6940a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.CharSequence f6941b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.CharSequence f6942c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.CharSequence f6943d;

        /* renamed from: e, reason: collision with root package name */
        private android.graphics.Bitmap f6944e;

        /* renamed from: f, reason: collision with root package name */
        private android.net.Uri f6945f;

        /* renamed from: g, reason: collision with root package name */
        private android.os.Bundle f6946g;

        /* renamed from: h, reason: collision with root package name */
        private android.net.Uri f6947h;

        public android.support.v4.media.MediaDescriptionCompat a() {
            return new android.support.v4.media.MediaDescriptionCompat(this.f6940a, this.f6941b, this.f6942c, this.f6943d, this.f6944e, this.f6945f, this.f6946g, this.f6947h);
        }

        public android.support.v4.media.MediaDescriptionCompat.b b(java.lang.CharSequence charSequence) {
            this.f6943d = charSequence;
            return this;
        }

        public android.support.v4.media.MediaDescriptionCompat.b c(android.os.Bundle bundle) {
            this.f6946g = bundle;
            return this;
        }

        public android.support.v4.media.MediaDescriptionCompat.b d(android.graphics.Bitmap bitmap) {
            this.f6944e = bitmap;
            return this;
        }

        public android.support.v4.media.MediaDescriptionCompat.b e(android.net.Uri uri) {
            this.f6945f = uri;
            return this;
        }

        public android.support.v4.media.MediaDescriptionCompat.b f(java.lang.String str) {
            this.f6940a = str;
            return this;
        }

        public android.support.v4.media.MediaDescriptionCompat.b g(android.net.Uri uri) {
            this.f6947h = uri;
            return this;
        }

        public android.support.v4.media.MediaDescriptionCompat.b h(java.lang.CharSequence charSequence) {
            this.f6942c = charSequence;
            return this;
        }

        public android.support.v4.media.MediaDescriptionCompat.b i(java.lang.CharSequence charSequence) {
            this.f6941b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(java.lang.String str, java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2, java.lang.CharSequence charSequence3, android.graphics.Bitmap bitmap, android.net.Uri uri, android.os.Bundle bundle, android.net.Uri uri2) {
        this.f6931a = str;
        this.f6932b = charSequence;
        this.f6933c = charSequence2;
        this.f6934d = charSequence3;
        this.f6935e = bitmap;
        this.f6936f = uri;
        this.f6937g = bundle;
        this.f6938h = uri2;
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
            r0.f6939i = r9
        L7a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.MediaDescriptionCompat.i(java.lang.Object):android.support.v4.media.MediaDescriptionCompat");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public java.lang.Object l() {
        java.lang.Object obj = this.f6939i;
        if (obj != null) {
            return obj;
        }
        int i9 = android.os.Build.VERSION.SDK_INT;
        java.lang.Object b9 = android.support.v4.media.a.C0140a.b();
        android.support.v4.media.a.C0140a.g(b9, this.f6931a);
        android.support.v4.media.a.C0140a.i(b9, this.f6932b);
        android.support.v4.media.a.C0140a.h(b9, this.f6933c);
        android.support.v4.media.a.C0140a.c(b9, this.f6934d);
        android.support.v4.media.a.C0140a.e(b9, this.f6935e);
        android.support.v4.media.a.C0140a.f(b9, this.f6936f);
        android.os.Bundle bundle = this.f6937g;
        if (i9 < 23 && this.f6938h != null) {
            if (bundle == null) {
                bundle = new android.os.Bundle();
                bundle.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
            }
            bundle.putParcelable("android.support.v4.media.description.MEDIA_URI", this.f6938h);
        }
        android.support.v4.media.a.C0140a.d(b9, bundle);
        if (i9 >= 23) {
            android.support.v4.media.d.a.a(b9, this.f6938h);
        }
        java.lang.Object a9 = android.support.v4.media.a.C0140a.a(b9);
        this.f6939i = a9;
        return a9;
    }

    public java.lang.String toString() {
        return ((java.lang.Object) this.f6932b) + ", " + ((java.lang.Object) this.f6933c) + ", " + ((java.lang.Object) this.f6934d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        android.support.v4.media.a.i(l(), parcel, i9);
    }
}
