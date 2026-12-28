package com.facebook.share.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ShareHashtag implements com.facebook.share.model.ShareModel {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f14585a;

    /* renamed from: b, reason: collision with root package name */
    public static final com.facebook.share.model.ShareHashtag.c f14584b = new com.facebook.share.model.ShareHashtag.c(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.share.model.ShareHashtag> CREATOR = new com.facebook.share.model.ShareHashtag.b();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f14586a;

        public com.facebook.share.model.ShareHashtag a() {
            return new com.facebook.share.model.ShareHashtag(this, null);
        }

        public final java.lang.String b() {
            return this.f14586a;
        }

        public com.facebook.share.model.ShareHashtag.a c(com.facebook.share.model.ShareHashtag shareHashtag) {
            return shareHashtag == null ? this : e(shareHashtag.i());
        }

        public final com.facebook.share.model.ShareHashtag.a d(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return c((com.facebook.share.model.ShareHashtag) parcel.readParcelable(com.facebook.share.model.ShareHashtag.class.getClassLoader()));
        }

        public final com.facebook.share.model.ShareHashtag.a e(java.lang.String str) {
            this.f14586a = str;
            return this;
        }
    }

    public static final class b implements android.os.Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.ShareHashtag createFromParcel(android.os.Parcel source) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
            return new com.facebook.share.model.ShareHashtag(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.ShareHashtag[] newArray(int i9) {
            return new com.facebook.share.model.ShareHashtag[i9];
        }
    }

    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ ShareHashtag(com.facebook.share.model.ShareHashtag.a aVar, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final java.lang.String i() {
        return this.f14585a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel dest, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.f14585a);
    }

    private ShareHashtag(com.facebook.share.model.ShareHashtag.a aVar) {
        this.f14585a = aVar.b();
    }

    public ShareHashtag(android.os.Parcel parcel) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f14585a = parcel.readString();
    }
}
