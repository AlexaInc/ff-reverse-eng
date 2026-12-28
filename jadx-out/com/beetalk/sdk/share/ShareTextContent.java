package com.beetalk.sdk.share;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ShareTextContent implements com.beetalk.sdk.share.ShareContent {

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.beetalk.sdk.share.ShareTextContent> CREATOR = new com.beetalk.sdk.share.ShareTextContent.b();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f13897a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f13898b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String[] f13899c;

    @kotlin.Metadata
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f13900a = "";

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f13901b = "";

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String[] f13902c = new java.lang.String[0];
    }

    @kotlin.Metadata
    public static final class b implements android.os.Parcelable.Creator<com.beetalk.sdk.share.ShareTextContent> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.beetalk.sdk.share.ShareTextContent createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.beetalk.sdk.share.ShareTextContent(parcel.readString(), parcel.readString(), parcel.createStringArray(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final com.beetalk.sdk.share.ShareTextContent[] newArray(int i9) {
            return new com.beetalk.sdk.share.ShareTextContent[i9];
        }
    }

    public /* synthetic */ ShareTextContent(java.lang.String str, java.lang.String str2, java.lang.String[] strArr, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, strArr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.f13897a);
        out.writeString(this.f13898b);
        out.writeStringArray(this.f13899c);
    }

    private ShareTextContent(java.lang.String str, java.lang.String str2, java.lang.String[] strArr) {
        this.f13897a = str;
        this.f13898b = str2;
        this.f13899c = strArr;
    }
}
