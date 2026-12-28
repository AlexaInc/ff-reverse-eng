package com.beetalk.sdk.tiktok;

import android.os.Parcel;
import android.os.Parcelable;
import com.garena.android.share.model.ShareContent;
import com.garena.android.share.model.ShareImageContent;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class TiktokImageShareContent implements ShareContent {
    public static final Parcelable.Creator<TiktokImageShareContent> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final List f10872a;

    class a implements Parcelable.Creator<TiktokImageShareContent> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TiktokImageShareContent createFromParcel(Parcel parcel) {
            return new TiktokImageShareContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TiktokImageShareContent[] newArray(int i5) {
            return new TiktokImageShareContent[i5];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        List f10873a = new ArrayList();
    }

    private TiktokImageShareContent(List<ShareImageContent> list) {
        this.f10872a = DesugarCollections.unmodifiableList(list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List i() {
        return this.f10872a;
    }

    @Override // com.garena.android.share.model.ShareContent
    public boolean t() {
        return !this.f10872a.isEmpty();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeTypedList(this.f10872a);
    }

    public TiktokImageShareContent(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        this.f10872a = arrayList;
        parcel.readTypedList(arrayList, ShareImageContent.CREATOR);
    }
}
