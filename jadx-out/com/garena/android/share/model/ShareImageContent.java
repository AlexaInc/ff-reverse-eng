package com.garena.android.share.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ShareImageContent implements com.garena.android.share.model.ShareContent {
    public static final android.os.Parcelable.Creator<com.garena.android.share.model.ShareImageContent> CREATOR = new com.garena.android.share.model.ShareImageContent.a();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f14683a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14684b;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.garena.android.share.model.ShareImageContent createFromParcel(android.os.Parcel parcel) {
            return new com.garena.android.share.model.ShareImageContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.garena.android.share.model.ShareImageContent[] newArray(int i9) {
            return new com.garena.android.share.model.ShareImageContent[i9];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private int f14685a = 0;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f14686b;

        public com.garena.android.share.model.ShareImageContent a() {
            return new com.garena.android.share.model.ShareImageContent(this.f14686b, this.f14685a);
        }

        public com.garena.android.share.model.ShareImageContent.b b(java.lang.String str) {
            this.f14686b = str;
            return this;
        }
    }

    public ShareImageContent(java.lang.String str, int i9) {
        this.f14683a = str;
        this.f14684b = i9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public java.lang.String i() {
        return this.f14683a;
    }

    public int l() {
        return this.f14684b;
    }

    @Override // com.garena.android.share.model.ShareContent
    public boolean t() {
        return (android.text.TextUtils.isEmpty(this.f14683a) && this.f14684b == 0) ? false : true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this.f14683a);
        parcel.writeInt(this.f14684b);
    }

    protected ShareImageContent(android.os.Parcel parcel) {
        this.f14683a = parcel.readString();
        this.f14684b = parcel.readInt();
    }
}
