package com.facebook.share.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class ShareContent<M extends com.facebook.share.model.ShareContent<M, B>, B extends com.facebook.share.model.ShareContent.a> implements com.facebook.share.model.ShareModel {

    /* renamed from: a, reason: collision with root package name */
    private final android.net.Uri f14572a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f14573b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f14574c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f14575d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f14576e;

    /* renamed from: f, reason: collision with root package name */
    private final com.facebook.share.model.ShareHashtag f14577f;

    public static abstract class a {

        /* renamed from: a, reason: collision with root package name */
        private android.net.Uri f14578a;

        /* renamed from: b, reason: collision with root package name */
        private java.util.List f14579b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String f14580c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.String f14581d;

        /* renamed from: e, reason: collision with root package name */
        private java.lang.String f14582e;

        /* renamed from: f, reason: collision with root package name */
        private com.facebook.share.model.ShareHashtag f14583f;

        public final android.net.Uri a() {
            return this.f14578a;
        }

        public final com.facebook.share.model.ShareHashtag b() {
            return this.f14583f;
        }

        public final java.lang.String c() {
            return this.f14581d;
        }

        public final java.util.List d() {
            return this.f14579b;
        }

        public final java.lang.String e() {
            return this.f14580c;
        }

        public final java.lang.String f() {
            return this.f14582e;
        }

        public com.facebook.share.model.ShareContent.a g(com.facebook.share.model.ShareContent shareContent) {
            if (shareContent != null) {
                return h(shareContent.i()).j(shareContent.m()).k(shareContent.n()).i(shareContent.l()).l(shareContent.o()).m(shareContent.p());
            }
            kotlin.jvm.internal.Intrinsics.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final com.facebook.share.model.ShareContent.a h(android.net.Uri uri) {
            this.f14578a = uri;
            kotlin.jvm.internal.Intrinsics.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final com.facebook.share.model.ShareContent.a i(java.lang.String str) {
            this.f14581d = str;
            kotlin.jvm.internal.Intrinsics.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final com.facebook.share.model.ShareContent.a j(java.util.List list) {
            this.f14579b = list == null ? null : j$.util.DesugarCollections.unmodifiableList(list);
            kotlin.jvm.internal.Intrinsics.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final com.facebook.share.model.ShareContent.a k(java.lang.String str) {
            this.f14580c = str;
            kotlin.jvm.internal.Intrinsics.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final com.facebook.share.model.ShareContent.a l(java.lang.String str) {
            this.f14582e = str;
            kotlin.jvm.internal.Intrinsics.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final com.facebook.share.model.ShareContent.a m(com.facebook.share.model.ShareHashtag shareHashtag) {
            this.f14583f = shareHashtag;
            kotlin.jvm.internal.Intrinsics.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }
    }

    protected ShareContent(com.facebook.share.model.ShareContent.a builder) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(builder, "builder");
        this.f14572a = builder.a();
        this.f14573b = builder.d();
        this.f14574c = builder.e();
        this.f14575d = builder.c();
        this.f14576e = builder.f();
        this.f14577f = builder.b();
    }

    private final java.util.List q(android.os.Parcel parcel) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        parcel.readStringList(arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return j$.util.DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final android.net.Uri i() {
        return this.f14572a;
    }

    public final java.lang.String l() {
        return this.f14575d;
    }

    public final java.util.List m() {
        return this.f14573b;
    }

    public final java.lang.String n() {
        return this.f14574c;
    }

    public final java.lang.String o() {
        return this.f14576e;
    }

    public final com.facebook.share.model.ShareHashtag p() {
        return this.f14577f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        out.writeParcelable(this.f14572a, 0);
        out.writeStringList(this.f14573b);
        out.writeString(this.f14574c);
        out.writeString(this.f14575d);
        out.writeString(this.f14576e);
        out.writeParcelable(this.f14577f, 0);
    }

    protected ShareContent(android.os.Parcel parcel) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f14572a = (android.net.Uri) parcel.readParcelable(android.net.Uri.class.getClassLoader());
        this.f14573b = q(parcel);
        this.f14574c = parcel.readString();
        this.f14575d = parcel.readString();
        this.f14576e = parcel.readString();
        this.f14577f = new com.facebook.share.model.ShareHashtag.a().d(parcel).a();
    }
}
