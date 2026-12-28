package com.facebook.share.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class SharePhotoContent extends com.facebook.share.model.ShareContent<com.facebook.share.model.SharePhotoContent, com.facebook.share.model.SharePhotoContent.a> {

    /* renamed from: g, reason: collision with root package name */
    private final java.util.List f14623g;

    /* renamed from: h, reason: collision with root package name */
    public static final com.facebook.share.model.SharePhotoContent.c f14622h = new com.facebook.share.model.SharePhotoContent.c(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.share.model.SharePhotoContent> CREATOR = new com.facebook.share.model.SharePhotoContent.b();

    public static final class a extends com.facebook.share.model.ShareContent.a {

        /* renamed from: g, reason: collision with root package name */
        private final java.util.List f14624g = new java.util.ArrayList();

        public final com.facebook.share.model.SharePhotoContent.a n(com.facebook.share.model.SharePhoto sharePhoto) {
            if (sharePhoto != null) {
                this.f14624g.add(new com.facebook.share.model.SharePhoto.a().i(sharePhoto).d());
            }
            return this;
        }

        public final com.facebook.share.model.SharePhotoContent.a o(java.util.List list) {
            if (list != null) {
                java.util.Iterator it = list.iterator();
                while (it.hasNext()) {
                    n((com.facebook.share.model.SharePhoto) it.next());
                }
            }
            return this;
        }

        public com.facebook.share.model.SharePhotoContent p() {
            return new com.facebook.share.model.SharePhotoContent(this, null);
        }

        public final java.util.List q() {
            return this.f14624g;
        }

        public com.facebook.share.model.SharePhotoContent.a r(com.facebook.share.model.SharePhotoContent sharePhotoContent) {
            return sharePhotoContent == null ? this : ((com.facebook.share.model.SharePhotoContent.a) super.g(sharePhotoContent)).o(sharePhotoContent.r());
        }

        public final com.facebook.share.model.SharePhotoContent.a s(java.util.List list) {
            this.f14624g.clear();
            o(list);
            return this;
        }
    }

    public static final class b implements android.os.Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.SharePhotoContent createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.facebook.share.model.SharePhotoContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.SharePhotoContent[] newArray(int i9) {
            return new com.facebook.share.model.SharePhotoContent[i9];
        }
    }

    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ SharePhotoContent(com.facebook.share.model.SharePhotoContent.a aVar, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final java.util.List r() {
        return this.f14623g;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i9);
        com.facebook.share.model.SharePhoto.a.f14617g.b(out, i9, this.f14623g);
    }

    private SharePhotoContent(com.facebook.share.model.SharePhotoContent.a aVar) {
        super(aVar);
        this.f14623g = kotlin.collections.CollectionsKt.m0(aVar.q());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePhotoContent(android.os.Parcel parcel) {
        super(parcel);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f14623g = kotlin.collections.CollectionsKt.m0(com.facebook.share.model.SharePhoto.a.f14617g.a(parcel));
    }
}
