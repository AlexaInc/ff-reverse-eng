package com.garena.android.share.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ShareVideoContent implements com.garena.android.share.model.ShareContent {
    public static final android.os.Parcelable.Creator<com.garena.android.share.model.ShareVideoContent> CREATOR = new com.garena.android.share.model.ShareVideoContent.a();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f14687a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14688b;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.garena.android.share.model.ShareVideoContent createFromParcel(android.os.Parcel parcel) {
            return new com.garena.android.share.model.ShareVideoContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.garena.android.share.model.ShareVideoContent[] newArray(int i9) {
            return new com.garena.android.share.model.ShareVideoContent[i9];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private int f14689a = 0;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f14690b;

        public com.garena.android.share.model.ShareVideoContent a() {
            return new com.garena.android.share.model.ShareVideoContent(this.f14690b, this.f14689a);
        }

        public com.garena.android.share.model.ShareVideoContent.b b(java.lang.String str) {
            this.f14690b = str;
            return this;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public java.lang.String i() {
        return this.f14687a;
    }

    public int l() {
        return this.f14688b;
    }

    @Override // com.garena.android.share.model.ShareContent
    public boolean t() {
        return !android.text.TextUtils.isEmpty(this.f14687a) || this.f14688b > 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this.f14687a);
        parcel.writeInt(this.f14688b);
    }

    private ShareVideoContent(java.lang.String str, int i9) {
        this.f14687a = str;
        this.f14688b = i9;
    }

    protected ShareVideoContent(android.os.Parcel parcel) {
        this.f14687a = parcel.readString();
        this.f14688b = parcel.readInt();
    }
}
