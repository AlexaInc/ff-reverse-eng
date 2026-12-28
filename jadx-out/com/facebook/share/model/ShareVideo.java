package com.facebook.share.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ShareVideo extends com.facebook.share.model.ShareMedia<com.facebook.share.model.ShareVideo, com.facebook.share.model.ShareVideo.a> {

    /* renamed from: b, reason: collision with root package name */
    private final android.net.Uri f14631b;

    /* renamed from: c, reason: collision with root package name */
    private final com.facebook.share.model.ShareMedia.b f14632c;

    /* renamed from: d, reason: collision with root package name */
    public static final com.facebook.share.model.ShareVideo.c f14630d = new com.facebook.share.model.ShareVideo.c(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.share.model.ShareVideo> CREATOR = new com.facebook.share.model.ShareVideo.b();

    public static final class a extends com.facebook.share.model.ShareMedia.a {

        /* renamed from: c, reason: collision with root package name */
        private android.net.Uri f14633c;

        public com.facebook.share.model.ShareVideo d() {
            return new com.facebook.share.model.ShareVideo(this, null);
        }

        public final android.net.Uri e() {
            return this.f14633c;
        }

        public com.facebook.share.model.ShareVideo.a f(com.facebook.share.model.ShareVideo shareVideo) {
            return shareVideo == null ? this : h(shareVideo.m());
        }

        public final com.facebook.share.model.ShareVideo.a g(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return f((com.facebook.share.model.ShareVideo) parcel.readParcelable(com.facebook.share.model.ShareVideo.class.getClassLoader()));
        }

        public final com.facebook.share.model.ShareVideo.a h(android.net.Uri uri) {
            this.f14633c = uri;
            return this;
        }
    }

    public static final class b implements android.os.Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.ShareVideo createFromParcel(android.os.Parcel source) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
            return new com.facebook.share.model.ShareVideo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.ShareVideo[] newArray(int i9) {
            return new com.facebook.share.model.ShareVideo[i9];
        }
    }

    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ ShareVideo(com.facebook.share.model.ShareVideo.a aVar, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.share.model.ShareMedia
    public com.facebook.share.model.ShareMedia.b l() {
        return this.f14632c;
    }

    public final android.net.Uri m() {
        return this.f14631b;
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i9);
        out.writeParcelable(this.f14631b, 0);
    }

    private ShareVideo(com.facebook.share.model.ShareVideo.a aVar) {
        super(aVar);
        this.f14632c = com.facebook.share.model.ShareMedia.b.f14594b;
        this.f14631b = aVar.e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareVideo(android.os.Parcel parcel) {
        super(parcel);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f14632c = com.facebook.share.model.ShareMedia.b.f14594b;
        this.f14631b = (android.net.Uri) parcel.readParcelable(android.net.Uri.class.getClassLoader());
    }
}
