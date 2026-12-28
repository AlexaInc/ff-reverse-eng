package com.facebook.share.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareContent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ShareFeedContent extends ShareContent<ShareFeedContent, Object> {

    /* renamed from: g, reason: collision with root package name */
    private final String f11434g;

    /* renamed from: h, reason: collision with root package name */
    private final String f11435h;

    /* renamed from: i, reason: collision with root package name */
    private final String f11436i;

    /* renamed from: j, reason: collision with root package name */
    private final String f11437j;

    /* renamed from: k, reason: collision with root package name */
    private final String f11438k;

    /* renamed from: l, reason: collision with root package name */
    private final String f11439l;

    /* renamed from: v, reason: collision with root package name */
    private final String f11440v;

    /* renamed from: w, reason: collision with root package name */
    public static final b f11433w = new b(null);

    @NotNull
    public static final Parcelable.Creator<ShareFeedContent> CREATOR = new a();

    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareFeedContent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ShareFeedContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareFeedContent[] newArray(int i5) {
            return new ShareFeedContent[i5];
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
    public ShareFeedContent(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f11434g = parcel.readString();
        this.f11435h = parcel.readString();
        this.f11436i = parcel.readString();
        this.f11437j = parcel.readString();
        this.f11438k = parcel.readString();
        this.f11439l = parcel.readString();
        this.f11440v = parcel.readString();
    }

    public final String B() {
        return this.f11439l;
    }

    public final String C() {
        return this.f11434g;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String r() {
        return this.f11435h;
    }

    public final String v() {
        return this.f11437j;
    }

    public final String w() {
        return this.f11438k;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        super.writeToParcel(parcel, i5);
        parcel.writeString(this.f11434g);
        parcel.writeString(this.f11435h);
        parcel.writeString(this.f11436i);
        parcel.writeString(this.f11437j);
        parcel.writeString(this.f11438k);
        parcel.writeString(this.f11439l);
        parcel.writeString(this.f11440v);
    }

    public final String y() {
        return this.f11436i;
    }

    public final String z() {
        return this.f11440v;
    }
}
