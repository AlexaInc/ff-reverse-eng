package com.facebook.share.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ShareMediaContent extends com.facebook.share.model.ShareContent<com.facebook.share.model.ShareMediaContent, java.lang.Object> {

    /* renamed from: g, reason: collision with root package name */
    private final java.util.List f14598g;

    /* renamed from: h, reason: collision with root package name */
    public static final com.facebook.share.model.ShareMediaContent.b f14597h = new com.facebook.share.model.ShareMediaContent.b(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.share.model.ShareMediaContent> CREATOR = new com.facebook.share.model.ShareMediaContent.a();

    public static final class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.ShareMediaContent createFromParcel(android.os.Parcel source) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
            return new com.facebook.share.model.ShareMediaContent(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.ShareMediaContent[] newArray(int i9) {
            return new com.facebook.share.model.ShareMediaContent[i9];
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
    public ShareMediaContent(android.os.Parcel source) {
        super(source);
        java.util.List k9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        android.os.Parcelable[] readParcelableArray = source.readParcelableArray(com.facebook.share.model.ShareMedia.class.getClassLoader());
        if (readParcelableArray != null) {
            k9 = new java.util.ArrayList();
            for (android.os.Parcelable parcelable : readParcelableArray) {
                com.facebook.share.model.ShareMedia shareMedia = (com.facebook.share.model.ShareMedia) parcelable;
                if (shareMedia != null) {
                    k9.add(shareMedia);
                }
            }
        } else {
            k9 = kotlin.collections.CollectionsKt.k();
        }
        this.f14598g = k9;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final java.util.List r() {
        return this.f14598g;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i9);
        out.writeParcelableArray((android.os.Parcelable[]) this.f14598g.toArray(new com.facebook.share.model.ShareMedia[0]), i9);
    }
}
