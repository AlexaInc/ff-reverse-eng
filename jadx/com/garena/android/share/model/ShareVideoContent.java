package com.garena.android.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ShareVideoContent implements ShareContent {
    public static final Parcelable.Creator<ShareVideoContent> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f11604a;

    /* renamed from: b, reason: collision with root package name */
    private final int f11605b;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareVideoContent createFromParcel(Parcel parcel) {
            return new ShareVideoContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareVideoContent[] newArray(int i5) {
            return new ShareVideoContent[i5];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private int f11606a = 0;

        /* renamed from: b, reason: collision with root package name */
        private String f11607b;

        public ShareVideoContent a() {
            return new ShareVideoContent(this.f11607b, this.f11606a);
        }

        public b b(String str) {
            this.f11607b = str;
            return this;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String i() {
        return this.f11604a;
    }

    public int l() {
        return this.f11605b;
    }

    @Override // com.garena.android.share.model.ShareContent
    public boolean t() {
        return !TextUtils.isEmpty(this.f11604a) || this.f11605b > 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f11604a);
        parcel.writeInt(this.f11605b);
    }

    private ShareVideoContent(String str, int i5) {
        this.f11604a = str;
        this.f11605b = i5;
    }

    protected ShareVideoContent(Parcel parcel) {
        this.f11604a = parcel.readString();
        this.f11605b = parcel.readInt();
    }
}
