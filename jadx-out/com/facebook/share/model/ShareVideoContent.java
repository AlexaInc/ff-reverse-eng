package com.facebook.share.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ShareVideoContent extends com.facebook.share.model.ShareContent<com.facebook.share.model.ShareVideoContent, com.facebook.share.model.ShareVideoContent.a> implements com.facebook.share.model.ShareModel {

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f14635g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f14636h;

    /* renamed from: i, reason: collision with root package name */
    private final com.facebook.share.model.SharePhoto f14637i;

    /* renamed from: j, reason: collision with root package name */
    private final com.facebook.share.model.ShareVideo f14638j;

    /* renamed from: k, reason: collision with root package name */
    public static final com.facebook.share.model.ShareVideoContent.c f14634k = new com.facebook.share.model.ShareVideoContent.c(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.share.model.ShareVideoContent> CREATOR = new com.facebook.share.model.ShareVideoContent.b();

    public static final class a extends com.facebook.share.model.ShareContent.a {

        /* renamed from: g, reason: collision with root package name */
        private java.lang.String f14639g;

        /* renamed from: h, reason: collision with root package name */
        private java.lang.String f14640h;

        /* renamed from: i, reason: collision with root package name */
        private com.facebook.share.model.SharePhoto f14641i;

        /* renamed from: j, reason: collision with root package name */
        private com.facebook.share.model.ShareVideo f14642j;

        public com.facebook.share.model.ShareVideoContent n() {
            return new com.facebook.share.model.ShareVideoContent(this, null);
        }

        public final java.lang.String o() {
            return this.f14639g;
        }

        public final java.lang.String p() {
            return this.f14640h;
        }

        public final com.facebook.share.model.SharePhoto q() {
            return this.f14641i;
        }

        public final com.facebook.share.model.ShareVideo r() {
            return this.f14642j;
        }

        public final com.facebook.share.model.ShareVideoContent.a s(com.facebook.share.model.ShareVideo shareVideo) {
            if (shareVideo == null) {
                return this;
            }
            this.f14642j = new com.facebook.share.model.ShareVideo.a().f(shareVideo).d();
            return this;
        }
    }

    public static final class b implements android.os.Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.ShareVideoContent createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.facebook.share.model.ShareVideoContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.ShareVideoContent[] newArray(int i9) {
            return new com.facebook.share.model.ShareVideoContent[i9];
        }
    }

    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ ShareVideoContent(com.facebook.share.model.ShareVideoContent.a aVar, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final java.lang.String r() {
        return this.f14635g;
    }

    public final java.lang.String v() {
        return this.f14636h;
    }

    public final com.facebook.share.model.SharePhoto w() {
        return this.f14637i;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i9);
        out.writeString(this.f14635g);
        out.writeString(this.f14636h);
        out.writeParcelable(this.f14637i, 0);
        out.writeParcelable(this.f14638j, 0);
    }

    public final com.facebook.share.model.ShareVideo y() {
        return this.f14638j;
    }

    private ShareVideoContent(com.facebook.share.model.ShareVideoContent.a aVar) {
        super(aVar);
        this.f14635g = aVar.o();
        this.f14636h = aVar.p();
        this.f14637i = aVar.q();
        this.f14638j = aVar.r();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareVideoContent(android.os.Parcel parcel) {
        super(parcel);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f14635g = parcel.readString();
        this.f14636h = parcel.readString();
        com.facebook.share.model.SharePhoto.a j9 = new com.facebook.share.model.SharePhoto.a().j(parcel);
        this.f14637i = (j9.g() == null && j9.e() == null) ? null : j9.d();
        this.f14638j = new com.facebook.share.model.ShareVideo.a().g(parcel).d();
    }
}
