package com.beetalk.sdk.tiktok;

import android.os.Parcel;
import android.os.Parcelable;
import com.garena.android.share.model.ShareContent;
import com.garena.android.share.model.ShareVideoContent;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class TiktokGreenScreenVideoShareContent implements ShareContent {
    public static final Parcelable.Creator<TiktokGreenScreenVideoShareContent> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final ShareVideoContent f10870a;

    class a implements Parcelable.Creator<TiktokGreenScreenVideoShareContent> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TiktokGreenScreenVideoShareContent createFromParcel(Parcel parcel) {
            return new TiktokGreenScreenVideoShareContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TiktokGreenScreenVideoShareContent[] newArray(int i5) {
            return new TiktokGreenScreenVideoShareContent[i5];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private ShareVideoContent f10871a = null;
    }

    public TiktokGreenScreenVideoShareContent(ShareVideoContent shareVideoContent) {
        this.f10870a = shareVideoContent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ShareVideoContent i() {
        return this.f10870a;
    }

    @Override // com.garena.android.share.model.ShareContent
    public boolean t() {
        return this.f10870a != null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        this.f10870a.writeToParcel(parcel, i5);
    }

    public TiktokGreenScreenVideoShareContent(Parcel parcel) {
        this.f10870a = ShareVideoContent.CREATOR.createFromParcel(parcel);
    }
}
