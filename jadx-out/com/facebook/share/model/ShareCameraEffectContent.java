package com.facebook.share.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ShareCameraEffectContent extends com.facebook.share.model.ShareContent<com.facebook.share.model.ShareCameraEffectContent, java.lang.Object> {

    /* renamed from: g, reason: collision with root package name */
    private java.lang.String f14569g;

    /* renamed from: h, reason: collision with root package name */
    private com.facebook.share.model.CameraEffectArguments f14570h;

    /* renamed from: i, reason: collision with root package name */
    private com.facebook.share.model.CameraEffectTextures f14571i;

    /* renamed from: j, reason: collision with root package name */
    public static final com.facebook.share.model.ShareCameraEffectContent.b f14568j = new com.facebook.share.model.ShareCameraEffectContent.b(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.share.model.ShareCameraEffectContent> CREATOR = new com.facebook.share.model.ShareCameraEffectContent.a();

    public static final class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.ShareCameraEffectContent createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.facebook.share.model.ShareCameraEffectContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.ShareCameraEffectContent[] newArray(int i9) {
            return new com.facebook.share.model.ShareCameraEffectContent[i9];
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
    public ShareCameraEffectContent(android.os.Parcel parcel) {
        super(parcel);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f14569g = parcel.readString();
        this.f14570h = new com.facebook.share.model.CameraEffectArguments.a().c(parcel).a();
        this.f14571i = new com.facebook.share.model.CameraEffectTextures.a().c(parcel).a();
    }

    public final com.facebook.share.model.CameraEffectArguments r() {
        return this.f14570h;
    }

    public final java.lang.String v() {
        return this.f14569g;
    }

    public final com.facebook.share.model.CameraEffectTextures w() {
        return this.f14571i;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i9);
        out.writeString(this.f14569g);
        out.writeParcelable(this.f14570h, 0);
        out.writeParcelable(this.f14571i, 0);
    }
}
