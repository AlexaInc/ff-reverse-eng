package com.beetalk.sdk.tiktok;

/* loaded from: /home/user/ff_apk/classes.dex */
public class TiktokVideoShareContent implements com.garena.android.share.model.ShareContent {
    public static final android.os.Parcelable.Creator<com.beetalk.sdk.tiktok.TiktokVideoShareContent> CREATOR = new com.beetalk.sdk.tiktok.TiktokVideoShareContent.a();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f13957a;

    class a implements android.os.Parcelable.Creator<com.beetalk.sdk.tiktok.TiktokVideoShareContent> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.beetalk.sdk.tiktok.TiktokVideoShareContent createFromParcel(android.os.Parcel parcel) {
            return new com.beetalk.sdk.tiktok.TiktokVideoShareContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.beetalk.sdk.tiktok.TiktokVideoShareContent[] newArray(int i9) {
            return new com.beetalk.sdk.tiktok.TiktokVideoShareContent[i9];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        java.util.List f13958a = new java.util.ArrayList(12);

        public com.beetalk.sdk.tiktok.TiktokVideoShareContent.b a(java.lang.String str) {
            if (!android.text.TextUtils.isEmpty(str) && c()) {
                com.garena.android.share.model.ShareVideoContent.b bVar = new com.garena.android.share.model.ShareVideoContent.b();
                bVar.b(str);
                this.f13958a.add(bVar.a());
            }
            return this;
        }

        public com.beetalk.sdk.tiktok.TiktokVideoShareContent b() {
            return new com.beetalk.sdk.tiktok.TiktokVideoShareContent((java.util.List<com.garena.android.share.model.ShareVideoContent>) this.f13958a);
        }

        public boolean c() {
            return this.f13958a.size() < 12;
        }
    }

    public TiktokVideoShareContent(java.util.List<com.garena.android.share.model.ShareVideoContent> list) {
        this.f13957a = j$.util.DesugarCollections.unmodifiableList(list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public java.util.List i() {
        return this.f13957a;
    }

    @Override // com.garena.android.share.model.ShareContent
    public boolean t() {
        return !this.f13957a.isEmpty();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeTypedList(this.f13957a);
    }

    public TiktokVideoShareContent(android.os.Parcel parcel) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.f13957a = arrayList;
        parcel.readTypedList(arrayList, com.garena.android.share.model.ShareVideoContent.CREATOR);
    }
}
