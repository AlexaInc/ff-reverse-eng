package com.beetalk.sdk.tiktok;

import android.os.Parcel;
import android.os.Parcelable;
import com.garena.android.share.model.ShareContent;
import com.garena.android.share.model.ShareImageContent;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class TiktokGreenScreenImageShareContent implements ShareContent {
    public static final Parcelable.Creator<TiktokGreenScreenImageShareContent> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final ShareImageContent f10868a;

    class a implements Parcelable.Creator<TiktokGreenScreenImageShareContent> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TiktokGreenScreenImageShareContent createFromParcel(Parcel parcel) {
            return new TiktokGreenScreenImageShareContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TiktokGreenScreenImageShareContent[] newArray(int i5) {
            return new TiktokGreenScreenImageShareContent[i5];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private ShareImageContent f10869a = null;
    }

    public TiktokGreenScreenImageShareContent(ShareImageContent shareImageContent) {
        this.f10868a = shareImageContent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ShareImageContent i() {
        return this.f10868a;
    }

    @Override // com.garena.android.share.model.ShareContent
    public boolean t() {
        return this.f10868a != null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        this.f10868a.writeToParcel(parcel, i5);
    }

    public TiktokGreenScreenImageShareContent(Parcel parcel) {
        this.f10868a = ShareImageContent.CREATOR.createFromParcel(parcel);
    }
}
