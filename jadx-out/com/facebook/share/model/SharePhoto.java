package com.facebook.share.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class SharePhoto extends com.facebook.share.model.ShareMedia<com.facebook.share.model.SharePhoto, com.facebook.share.model.SharePhoto.a> {

    /* renamed from: b, reason: collision with root package name */
    private final android.graphics.Bitmap f14612b;

    /* renamed from: c, reason: collision with root package name */
    private final android.net.Uri f14613c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f14614d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f14615e;

    /* renamed from: f, reason: collision with root package name */
    private final com.facebook.share.model.ShareMedia.b f14616f;

    /* renamed from: g, reason: collision with root package name */
    public static final com.facebook.share.model.SharePhoto.c f14611g = new com.facebook.share.model.SharePhoto.c(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.share.model.SharePhoto> CREATOR = new com.facebook.share.model.SharePhoto.b();

    public static final class a extends com.facebook.share.model.ShareMedia.a {

        /* renamed from: g, reason: collision with root package name */
        public static final com.facebook.share.model.SharePhoto.a.C0243a f14617g = new com.facebook.share.model.SharePhoto.a.C0243a(null);

        /* renamed from: c, reason: collision with root package name */
        private android.graphics.Bitmap f14618c;

        /* renamed from: d, reason: collision with root package name */
        private android.net.Uri f14619d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f14620e;

        /* renamed from: f, reason: collision with root package name */
        private java.lang.String f14621f;

        /* renamed from: com.facebook.share.model.SharePhoto$a$a, reason: collision with other inner class name */
        public static final class C0243a {
            public /* synthetic */ C0243a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final java.util.List a(android.os.Parcel parcel) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
                java.util.List a9 = com.facebook.share.model.ShareMedia.a.f14591b.a(parcel);
                java.util.ArrayList arrayList = new java.util.ArrayList();
                for (java.lang.Object obj : a9) {
                    if (obj instanceof com.facebook.share.model.SharePhoto) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }

            public final void b(android.os.Parcel out, int i9, java.util.List photos) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(photos, "photos");
                out.writeParcelableArray((com.facebook.share.model.SharePhoto[]) photos.toArray(new com.facebook.share.model.SharePhoto[0]), i9);
            }

            private C0243a() {
            }
        }

        public com.facebook.share.model.SharePhoto d() {
            return new com.facebook.share.model.SharePhoto(this, null);
        }

        public final android.graphics.Bitmap e() {
            return this.f14618c;
        }

        public final java.lang.String f() {
            return this.f14621f;
        }

        public final android.net.Uri g() {
            return this.f14619d;
        }

        public final boolean h() {
            return this.f14620e;
        }

        public com.facebook.share.model.SharePhoto.a i(com.facebook.share.model.SharePhoto sharePhoto) {
            return sharePhoto == null ? this : ((com.facebook.share.model.SharePhoto.a) super.b(sharePhoto)).k(sharePhoto.m()).m(sharePhoto.o()).n(sharePhoto.p()).l(sharePhoto.n());
        }

        public final com.facebook.share.model.SharePhoto.a j(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return i((com.facebook.share.model.SharePhoto) parcel.readParcelable(com.facebook.share.model.SharePhoto.class.getClassLoader()));
        }

        public final com.facebook.share.model.SharePhoto.a k(android.graphics.Bitmap bitmap) {
            this.f14618c = bitmap;
            return this;
        }

        public final com.facebook.share.model.SharePhoto.a l(java.lang.String str) {
            this.f14621f = str;
            return this;
        }

        public final com.facebook.share.model.SharePhoto.a m(android.net.Uri uri) {
            this.f14619d = uri;
            return this;
        }

        public final com.facebook.share.model.SharePhoto.a n(boolean z9) {
            this.f14620e = z9;
            return this;
        }
    }

    public static final class b implements android.os.Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.SharePhoto createFromParcel(android.os.Parcel source) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
            return new com.facebook.share.model.SharePhoto(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.SharePhoto[] newArray(int i9) {
            return new com.facebook.share.model.SharePhoto[i9];
        }
    }

    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ SharePhoto(com.facebook.share.model.SharePhoto.a aVar, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.share.model.ShareMedia
    public com.facebook.share.model.ShareMedia.b l() {
        return this.f14616f;
    }

    public final android.graphics.Bitmap m() {
        return this.f14612b;
    }

    public final java.lang.String n() {
        return this.f14615e;
    }

    public final android.net.Uri o() {
        return this.f14613c;
    }

    public final boolean p() {
        return this.f14614d;
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i9);
        out.writeParcelable(this.f14612b, 0);
        out.writeParcelable(this.f14613c, 0);
        out.writeByte(this.f14614d ? (byte) 1 : (byte) 0);
        out.writeString(this.f14615e);
    }

    private SharePhoto(com.facebook.share.model.SharePhoto.a aVar) {
        super(aVar);
        this.f14616f = com.facebook.share.model.ShareMedia.b.f14593a;
        this.f14612b = aVar.e();
        this.f14613c = aVar.g();
        this.f14614d = aVar.h();
        this.f14615e = aVar.f();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePhoto(android.os.Parcel parcel) {
        super(parcel);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f14616f = com.facebook.share.model.ShareMedia.b.f14593a;
        this.f14612b = (android.graphics.Bitmap) parcel.readParcelable(android.graphics.Bitmap.class.getClassLoader());
        this.f14613c = (android.net.Uri) parcel.readParcelable(android.net.Uri.class.getClassLoader());
        this.f14614d = parcel.readByte() != 0;
        this.f14615e = parcel.readString();
    }
}
