package com.beetalk.sdk.registration.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import y1.C2509b;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class RegistrationFormResult implements Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f10695a;

    /* renamed from: b, reason: collision with root package name */
    private final int f10696b;

    /* renamed from: c, reason: collision with root package name */
    private final int f10697c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f10698d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f10699e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f10700f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f10701g;

    /* renamed from: h, reason: collision with root package name */
    private final String f10702h;

    /* renamed from: i, reason: collision with root package name */
    private final String f10703i;

    /* renamed from: j, reason: collision with root package name */
    private final int f10704j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f10705k;

    /* renamed from: l, reason: collision with root package name */
    private final String f10706l;

    /* renamed from: v, reason: collision with root package name */
    private final boolean f10707v;

    /* renamed from: w, reason: collision with root package name */
    private final List f10708w;

    /* renamed from: x, reason: collision with root package name */
    public static final a f10694x = new a(null);

    @NotNull
    public static final Parcelable.Creator<RegistrationFormResult> CREATOR = new b();

    @Metadata
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata
    public static final class b implements Parcelable.Creator<RegistrationFormResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RegistrationFormResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RegistrationFormResult(parcel.readInt() != 0, parcel.readInt(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt() != 0, parcel.readString(), parcel.readInt() != 0, parcel.createStringArrayList());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final RegistrationFormResult[] newArray(int i5) {
            return new RegistrationFormResult[i5];
        }
    }

    public RegistrationFormResult(boolean z5, int i5, int i6, boolean z6, boolean z7, boolean z8, boolean z9, @NotNull String str, @NotNull String str2, int i7, boolean z10, @NotNull String str3, boolean z11, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(str, "verificationStatus");
        Intrinsics.checkNotNullParameter(str2, "ageGroup");
        Intrinsics.checkNotNullParameter(str3, "policyRegion");
        Intrinsics.checkNotNullParameter(list, "verifyOrder");
        this.f10695a = z5;
        this.f10696b = i5;
        this.f10697c = i6;
        this.f10698d = z6;
        this.f10699e = z7;
        this.f10700f = z8;
        this.f10701g = z9;
        this.f10702h = str;
        this.f10703i = str2;
        this.f10704j = i7;
        this.f10705k = z10;
        this.f10706l = str3;
        this.f10707v = z11;
        this.f10708w = list;
    }

    public final boolean B() {
        return this.f10695a;
    }

    public final boolean C() {
        return this.f10698d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String i() {
        return this.f10703i;
    }

    public final int l() {
        return this.f10696b;
    }

    public final int m() {
        return this.f10697c;
    }

    public final boolean n() {
        return this.f10707v;
    }

    public final boolean o() {
        return this.f10705k;
    }

    public final boolean p() {
        return this.f10700f;
    }

    public final boolean q() {
        return this.f10699e;
    }

    public final String r() {
        return this.f10706l;
    }

    public final String v() {
        return this.f10702h;
    }

    public final List w() {
        return this.f10708w;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeInt(this.f10695a ? 1 : 0);
        parcel.writeInt(this.f10696b);
        parcel.writeInt(this.f10697c);
        parcel.writeInt(this.f10698d ? 1 : 0);
        parcel.writeInt(this.f10699e ? 1 : 0);
        parcel.writeInt(this.f10700f ? 1 : 0);
        parcel.writeInt(this.f10701g ? 1 : 0);
        parcel.writeString(this.f10702h);
        parcel.writeString(this.f10703i);
        parcel.writeInt(this.f10704j);
        parcel.writeInt(this.f10705k ? 1 : 0);
        parcel.writeString(this.f10706l);
        parcel.writeInt(this.f10707v ? 1 : 0);
        parcel.writeStringList(this.f10708w);
    }

    public final int y() {
        return this.f10704j;
    }

    public final boolean z() {
        return this.f10701g;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RegistrationFormResult(@NotNull C2509b c2509b, boolean z5, boolean z6, boolean z7, @NotNull j jVar) {
        this(c2509b.f(), c2509b.a(), c2509b.b(), c2509b.g(), z5, z6, z7, jVar.c(), jVar.a(), jVar.d(), jVar.b(), c2509b.d(), c2509b.c(), c2509b.e());
        Intrinsics.checkNotNullParameter(c2509b, "response");
        Intrinsics.checkNotNullParameter(jVar, "userVerificationInfo");
    }
}
