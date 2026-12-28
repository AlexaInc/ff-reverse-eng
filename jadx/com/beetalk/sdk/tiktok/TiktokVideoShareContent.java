package com.beetalk.sdk.tiktok;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.garena.android.share.model.ShareContent;
import com.garena.android.share.model.ShareVideoContent;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class TiktokVideoShareContent implements ShareContent {
    public static final Parcelable.Creator<TiktokVideoShareContent> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final List f10874a;

    class a implements Parcelable.Creator<TiktokVideoShareContent> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TiktokVideoShareContent createFromParcel(Parcel parcel) {
            return new TiktokVideoShareContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TiktokVideoShareContent[] newArray(int i5) {
            return new TiktokVideoShareContent[i5];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        List f10875a = new ArrayList(12);

        public b a(String str) {
            if (!TextUtils.isEmpty(str) && c()) {
                ShareVideoContent.b bVar = new ShareVideoContent.b();
                bVar.b(str);
                this.f10875a.add(bVar.a());
            }
            return this;
        }

        public TiktokVideoShareContent b() {
            return new TiktokVideoShareContent((List<ShareVideoContent>) this.f10875a);
        }

        public boolean c() {
            return this.f10875a.size() < 12;
        }
    }

    public TiktokVideoShareContent(List<ShareVideoContent> list) {
        this.f10874a = DesugarCollections.unmodifiableList(list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List i() {
        return this.f10874a;
    }

    @Override // com.garena.android.share.model.ShareContent
    public boolean t() {
        return !this.f10874a.isEmpty();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeTypedList(this.f10874a);
    }

    public TiktokVideoShareContent(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        this.f10874a = arrayList;
        parcel.readTypedList(arrayList, ShareVideoContent.CREATOR);
    }
}
