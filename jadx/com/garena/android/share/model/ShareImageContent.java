package com.garena.android.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ShareImageContent implements ShareContent {
    public static final Parcelable.Creator<ShareImageContent> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f11600a;

    /* renamed from: b, reason: collision with root package name */
    private final int f11601b;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareImageContent createFromParcel(Parcel parcel) {
            return new ShareImageContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareImageContent[] newArray(int i5) {
            return new ShareImageContent[i5];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private int f11602a = 0;

        /* renamed from: b, reason: collision with root package name */
        private String f11603b;

        public ShareImageContent a() {
            return new ShareImageContent(this.f11603b, this.f11602a);
        }

        public b b(String str) {
            this.f11603b = str;
            return this;
        }
    }

    public ShareImageContent(String str, int i5) {
        this.f11600a = str;
        this.f11601b = i5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String i() {
        return this.f11600a;
    }

    public int l() {
        return this.f11601b;
    }

    @Override // com.garena.android.share.model.ShareContent
    public boolean t() {
        return (TextUtils.isEmpty(this.f11600a) && this.f11601b == 0) ? false : true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f11600a);
        parcel.writeInt(this.f11601b);
    }

    protected ShareImageContent(Parcel parcel) {
        this.f11600a = parcel.readString();
        this.f11601b = parcel.readInt();
    }
}
