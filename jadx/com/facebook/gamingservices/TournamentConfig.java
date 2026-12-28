package com.facebook.gamingservices;

import android.media.Image;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareModel;
import j$.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m2.C2168a;
import m2.EnumC2169b;
import m2.EnumC2170c;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class TournamentConfig implements ShareModel {

    @NotNull
    public static final a CREATOR = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final String f11149a;

    /* renamed from: b, reason: collision with root package name */
    private final EnumC2170c f11150b;

    /* renamed from: c, reason: collision with root package name */
    private final EnumC2169b f11151c;

    /* renamed from: d, reason: collision with root package name */
    private final Instant f11152d;

    /* renamed from: e, reason: collision with root package name */
    private final Image f11153e;

    /* renamed from: f, reason: collision with root package name */
    private final String f11154f;

    public static final class a implements Parcelable.Creator {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TournamentConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TournamentConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TournamentConfig[] newArray(int i5) {
            return new TournamentConfig[i5];
        }

        private a() {
        }
    }

    public TournamentConfig(Parcel parcel) {
        EnumC2170c enumC2170c;
        EnumC2169b enumC2169b;
        String readString;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f11149a = parcel.readString();
        EnumC2170c[] valuesCustom = EnumC2170c.valuesCustom();
        int length = valuesCustom.length;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                enumC2170c = null;
                break;
            }
            enumC2170c = valuesCustom[i6];
            if (Intrinsics.a(enumC2170c.name(), parcel.readString())) {
                break;
            } else {
                i6++;
            }
        }
        this.f11150b = enumC2170c;
        EnumC2169b[] valuesCustom2 = EnumC2169b.valuesCustom();
        int length2 = valuesCustom2.length;
        while (true) {
            if (i5 >= length2) {
                enumC2169b = null;
                break;
            }
            enumC2169b = valuesCustom2[i5];
            if (Intrinsics.a(enumC2169b.name(), parcel.readString())) {
                break;
            } else {
                i5++;
            }
        }
        this.f11151c = enumC2169b;
        this.f11152d = (Build.VERSION.SDK_INT < 26 || (readString = parcel.readString()) == null) ? null : Instant.from(C2168a.f21866a.a(readString));
        this.f11154f = parcel.readString();
        this.f11153e = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(String.valueOf(this.f11150b));
        parcel.writeString(String.valueOf(this.f11151c));
        parcel.writeString(String.valueOf(this.f11152d));
        parcel.writeString(this.f11149a);
        parcel.writeString(this.f11154f);
    }
}
