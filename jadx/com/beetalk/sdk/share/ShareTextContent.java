package com.beetalk.sdk.share;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ShareTextContent implements ShareContent {

    @NotNull
    public static final Parcelable.Creator<ShareTextContent> CREATOR = new b();

    /* renamed from: a, reason: collision with root package name */
    private final String f10814a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10815b;

    /* renamed from: c, reason: collision with root package name */
    private final String[] f10816c;

    @Metadata
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private String f10817a = "";

        /* renamed from: b, reason: collision with root package name */
        private String f10818b = "";

        /* renamed from: c, reason: collision with root package name */
        private String[] f10819c = new String[0];
    }

    @Metadata
    public static final class b implements Parcelable.Creator<ShareTextContent> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ShareTextContent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ShareTextContent(parcel.readString(), parcel.readString(), parcel.createStringArray(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ShareTextContent[] newArray(int i5) {
            return new ShareTextContent[i5];
        }
    }

    public /* synthetic */ ShareTextContent(String str, String str2, String[] strArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, strArr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.f10814a);
        parcel.writeString(this.f10815b);
        parcel.writeStringArray(this.f10816c);
    }

    private ShareTextContent(String str, String str2, String[] strArr) {
        this.f10814a = str;
        this.f10815b = str2;
        this.f10816c = strArr;
    }
}
