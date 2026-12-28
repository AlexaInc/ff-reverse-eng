package com.beetalk.sdk.tiktok;

/* loaded from: /home/user/ff_apk/classes.dex */
public class TiktokGreenScreenImageShareContent implements com.garena.android.share.model.ShareContent {
    public static final android.os.Parcelable.Creator<com.beetalk.sdk.tiktok.TiktokGreenScreenImageShareContent> CREATOR = new com.beetalk.sdk.tiktok.TiktokGreenScreenImageShareContent.a();

    /* renamed from: a, reason: collision with root package name */
    private final com.garena.android.share.model.ShareImageContent f13951a;

    class a implements android.os.Parcelable.Creator<com.beetalk.sdk.tiktok.TiktokGreenScreenImageShareContent> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.beetalk.sdk.tiktok.TiktokGreenScreenImageShareContent createFromParcel(android.os.Parcel parcel) {
            return new com.beetalk.sdk.tiktok.TiktokGreenScreenImageShareContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.beetalk.sdk.tiktok.TiktokGreenScreenImageShareContent[] newArray(int i9) {
            return new com.beetalk.sdk.tiktok.TiktokGreenScreenImageShareContent[i9];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private com.garena.android.share.model.ShareImageContent f13952a = null;
    }

    public TiktokGreenScreenImageShareContent(com.garena.android.share.model.ShareImageContent shareImageContent) {
        this.f13951a = shareImageContent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public com.garena.android.share.model.ShareImageContent i() {
        return this.f13951a;
    }

    @Override // com.garena.android.share.model.ShareContent
    public boolean t() {
        return this.f13951a != null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        this.f13951a.writeToParcel(parcel, i9);
    }

    public TiktokGreenScreenImageShareContent(android.os.Parcel parcel) {
        this.f13951a = com.garena.android.share.model.ShareImageContent.CREATOR.createFromParcel(parcel);
    }
}
