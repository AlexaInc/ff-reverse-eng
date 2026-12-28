package com.beetalk.sdk.tiktok;

/* loaded from: /home/user/ff_apk/classes.dex */
public class TiktokImageShareContent implements com.garena.android.share.model.ShareContent {
    public static final android.os.Parcelable.Creator<com.beetalk.sdk.tiktok.TiktokImageShareContent> CREATOR = new com.beetalk.sdk.tiktok.TiktokImageShareContent.a();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f13955a;

    class a implements android.os.Parcelable.Creator<com.beetalk.sdk.tiktok.TiktokImageShareContent> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.beetalk.sdk.tiktok.TiktokImageShareContent createFromParcel(android.os.Parcel parcel) {
            return new com.beetalk.sdk.tiktok.TiktokImageShareContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.beetalk.sdk.tiktok.TiktokImageShareContent[] newArray(int i9) {
            return new com.beetalk.sdk.tiktok.TiktokImageShareContent[i9];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        java.util.List f13956a = new java.util.ArrayList();
    }

    private TiktokImageShareContent(java.util.List<com.garena.android.share.model.ShareImageContent> list) {
        this.f13955a = j$.util.DesugarCollections.unmodifiableList(list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public java.util.List i() {
        return this.f13955a;
    }

    @Override // com.garena.android.share.model.ShareContent
    public boolean t() {
        return !this.f13955a.isEmpty();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeTypedList(this.f13955a);
    }

    public TiktokImageShareContent(android.os.Parcel parcel) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.f13955a = arrayList;
        parcel.readTypedList(arrayList, com.garena.android.share.model.ShareImageContent.CREATOR);
    }
}
