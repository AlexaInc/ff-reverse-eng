package com.facebook.share.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ShareStoryContent extends com.facebook.share.model.ShareContent<com.facebook.share.model.ShareStoryContent, java.lang.Object> {

    /* renamed from: g, reason: collision with root package name */
    private final com.facebook.share.model.ShareMedia f14626g;

    /* renamed from: h, reason: collision with root package name */
    private final com.facebook.share.model.SharePhoto f14627h;

    /* renamed from: i, reason: collision with root package name */
    private final java.util.List f14628i;

    /* renamed from: j, reason: collision with root package name */
    private final java.lang.String f14629j;

    /* renamed from: k, reason: collision with root package name */
    public static final com.facebook.share.model.ShareStoryContent.b f14625k = new com.facebook.share.model.ShareStoryContent.b(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.share.model.ShareStoryContent> CREATOR = new com.facebook.share.model.ShareStoryContent.a();

    public static final class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.ShareStoryContent createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.facebook.share.model.ShareStoryContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.ShareStoryContent[] newArray(int i9) {
            return new com.facebook.share.model.ShareStoryContent[i9];
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareStoryContent(android.os.Parcel parcel) {
        super(parcel);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f14626g = (com.facebook.share.model.ShareMedia) parcel.readParcelable(com.facebook.share.model.ShareMedia.class.getClassLoader());
        this.f14627h = (com.facebook.share.model.SharePhoto) parcel.readParcelable(com.facebook.share.model.SharePhoto.class.getClassLoader());
        this.f14628i = q(parcel);
        this.f14629j = parcel.readString();
    }

    private final java.util.List q(android.os.Parcel parcel) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        parcel.readStringList(arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return kotlin.collections.CollectionsKt.m0(arrayList);
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final java.lang.String r() {
        return this.f14629j;
    }

    public final com.facebook.share.model.ShareMedia v() {
        return this.f14626g;
    }

    public final java.util.List w() {
        java.util.List list = this.f14628i;
        if (list != null) {
            return kotlin.collections.CollectionsKt.m0(list);
        }
        return null;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i9);
        out.writeParcelable(this.f14626g, 0);
        out.writeParcelable(this.f14627h, 0);
        out.writeStringList(w());
        out.writeString(this.f14629j);
    }

    public final com.facebook.share.model.SharePhoto y() {
        return this.f14627h;
    }
}
