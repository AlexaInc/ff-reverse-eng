package com.facebook.share.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ShareLinkContent extends com.facebook.share.model.ShareContent<com.facebook.share.model.ShareLinkContent, com.facebook.share.model.ShareLinkContent.a> {

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f14588g;

    /* renamed from: h, reason: collision with root package name */
    public static final com.facebook.share.model.ShareLinkContent.c f14587h = new com.facebook.share.model.ShareLinkContent.c(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.share.model.ShareLinkContent> CREATOR = new com.facebook.share.model.ShareLinkContent.b();

    public static final class a extends com.facebook.share.model.ShareContent.a {

        /* renamed from: g, reason: collision with root package name */
        private java.lang.String f14589g;

        public com.facebook.share.model.ShareLinkContent n() {
            return new com.facebook.share.model.ShareLinkContent(this, null);
        }

        public final java.lang.String o() {
            return this.f14589g;
        }
    }

    public static final class b implements android.os.Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.ShareLinkContent createFromParcel(android.os.Parcel source) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
            return new com.facebook.share.model.ShareLinkContent(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.ShareLinkContent[] newArray(int i9) {
            return new com.facebook.share.model.ShareLinkContent[i9];
        }
    }

    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ ShareLinkContent(com.facebook.share.model.ShareLinkContent.a aVar, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final java.lang.String r() {
        return this.f14588g;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i9);
        out.writeString(this.f14588g);
    }

    private ShareLinkContent(com.facebook.share.model.ShareLinkContent.a aVar) {
        super(aVar);
        this.f14588g = aVar.o();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareLinkContent(android.os.Parcel source) {
        super(source);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        this.f14588g = source.readString();
    }
}
