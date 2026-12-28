package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ShareStoryContent extends ShareContent<ShareStoryContent, Object> {

    /* renamed from: g, reason: collision with root package name */
    private final ShareMedia f11543g;

    /* renamed from: h, reason: collision with root package name */
    private final SharePhoto f11544h;

    /* renamed from: i, reason: collision with root package name */
    private final List f11545i;

    /* renamed from: j, reason: collision with root package name */
    private final String f11546j;

    /* renamed from: k, reason: collision with root package name */
    public static final b f11542k = new b(null);

    @NotNull
    public static final Parcelable.Creator<ShareStoryContent> CREATOR = new a();

    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareStoryContent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ShareStoryContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareStoryContent[] newArray(int i5) {
            return new ShareStoryContent[i5];
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareStoryContent(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f11543g = (ShareMedia) parcel.readParcelable(ShareMedia.class.getClassLoader());
        this.f11544h = (SharePhoto) parcel.readParcelable(SharePhoto.class.getClassLoader());
        this.f11545i = q(parcel);
        this.f11546j = parcel.readString();
    }

    private final List q(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return CollectionsKt.m0(arrayList);
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String r() {
        return this.f11546j;
    }

    public final ShareMedia v() {
        return this.f11543g;
    }

    public final List w() {
        List list = this.f11545i;
        if (list != null) {
            return CollectionsKt.m0(list);
        }
        return null;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        super.writeToParcel(parcel, i5);
        parcel.writeParcelable(this.f11543g, 0);
        parcel.writeParcelable(this.f11544h, 0);
        parcel.writeStringList(w());
        parcel.writeString(this.f11546j);
    }

    public final SharePhoto y() {
        return this.f11544h;
    }
}
