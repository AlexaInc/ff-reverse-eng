package com.beetalk.sdk.tiktok;

/* loaded from: /home/user/ff_apk/classes.dex */
public class TiktokGreenScreenVideoShareContent implements com.garena.android.share.model.ShareContent {
    public static final android.os.Parcelable.Creator<com.beetalk.sdk.tiktok.TiktokGreenScreenVideoShareContent> CREATOR = new com.beetalk.sdk.tiktok.TiktokGreenScreenVideoShareContent.a();

    /* renamed from: a, reason: collision with root package name */
    private final com.garena.android.share.model.ShareVideoContent f13953a;

    class a implements android.os.Parcelable.Creator<com.beetalk.sdk.tiktok.TiktokGreenScreenVideoShareContent> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.beetalk.sdk.tiktok.TiktokGreenScreenVideoShareContent createFromParcel(android.os.Parcel parcel) {
            return new com.beetalk.sdk.tiktok.TiktokGreenScreenVideoShareContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.beetalk.sdk.tiktok.TiktokGreenScreenVideoShareContent[] newArray(int i9) {
            return new com.beetalk.sdk.tiktok.TiktokGreenScreenVideoShareContent[i9];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private com.garena.android.share.model.ShareVideoContent f13954a = null;
    }

    public TiktokGreenScreenVideoShareContent(com.garena.android.share.model.ShareVideoContent shareVideoContent) {
        this.f13953a = shareVideoContent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public com.garena.android.share.model.ShareVideoContent i() {
        return this.f13953a;
    }

    @Override // com.garena.android.share.model.ShareContent
    public boolean t() {
        return this.f13953a != null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        this.f13953a.writeToParcel(parcel, i9);
    }

    public TiktokGreenScreenVideoShareContent(android.os.Parcel parcel) {
        this.f13953a = com.garena.android.share.model.ShareVideoContent.CREATOR.createFromParcel(parcel);
    }
}
