package com.beetalk.sdk.registration.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class RegistrationFormResult implements android.os.Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f13778a;

    /* renamed from: b, reason: collision with root package name */
    private final int f13779b;

    /* renamed from: c, reason: collision with root package name */
    private final int f13780c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f13781d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f13782e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f13783f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f13784g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f13785h;

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.String f13786i;

    /* renamed from: j, reason: collision with root package name */
    private final int f13787j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f13788k;

    /* renamed from: l, reason: collision with root package name */
    private final java.lang.String f13789l;

    /* renamed from: v, reason: collision with root package name */
    private final boolean f13790v;

    /* renamed from: w, reason: collision with root package name */
    private final java.util.List f13791w;

    /* renamed from: x, reason: collision with root package name */
    public static final com.beetalk.sdk.registration.model.RegistrationFormResult.a f13777x = new com.beetalk.sdk.registration.model.RegistrationFormResult.a(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.beetalk.sdk.registration.model.RegistrationFormResult> CREATOR = new com.beetalk.sdk.registration.model.RegistrationFormResult.b();

    @kotlin.Metadata
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @kotlin.Metadata
    public static final class b implements android.os.Parcelable.Creator<com.beetalk.sdk.registration.model.RegistrationFormResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.beetalk.sdk.registration.model.RegistrationFormResult createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.beetalk.sdk.registration.model.RegistrationFormResult(parcel.readInt() != 0, parcel.readInt(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt() != 0, parcel.readString(), parcel.readInt() != 0, parcel.createStringArrayList());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final com.beetalk.sdk.registration.model.RegistrationFormResult[] newArray(int i9) {
            return new com.beetalk.sdk.registration.model.RegistrationFormResult[i9];
        }
    }

    public RegistrationFormResult(boolean z9, int i9, int i10, boolean z10, boolean z11, boolean z12, boolean z13, @org.jetbrains.annotations.NotNull java.lang.String verificationStatus, @org.jetbrains.annotations.NotNull java.lang.String ageGroup, int i11, boolean z14, @org.jetbrains.annotations.NotNull java.lang.String policyRegion, boolean z15, @org.jetbrains.annotations.NotNull java.util.List<java.lang.String> verifyOrder) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(verificationStatus, "verificationStatus");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ageGroup, "ageGroup");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(policyRegion, "policyRegion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(verifyOrder, "verifyOrder");
        this.f13778a = z9;
        this.f13779b = i9;
        this.f13780c = i10;
        this.f13781d = z10;
        this.f13782e = z11;
        this.f13783f = z12;
        this.f13784g = z13;
        this.f13785h = verificationStatus;
        this.f13786i = ageGroup;
        this.f13787j = i11;
        this.f13788k = z14;
        this.f13789l = policyRegion;
        this.f13790v = z15;
        this.f13791w = verifyOrder;
    }

    public final boolean B() {
        return this.f13778a;
    }

    public final boolean C() {
        return this.f13781d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final java.lang.String i() {
        return this.f13786i;
    }

    public final int l() {
        return this.f13779b;
    }

    public final int m() {
        return this.f13780c;
    }

    public final boolean n() {
        return this.f13790v;
    }

    public final boolean o() {
        return this.f13788k;
    }

    public final boolean p() {
        return this.f13783f;
    }

    public final boolean q() {
        return this.f13782e;
    }

    public final java.lang.String r() {
        return this.f13789l;
    }

    public final java.lang.String v() {
        return this.f13785h;
    }

    public final java.util.List w() {
        return this.f13791w;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        out.writeInt(this.f13778a ? 1 : 0);
        out.writeInt(this.f13779b);
        out.writeInt(this.f13780c);
        out.writeInt(this.f13781d ? 1 : 0);
        out.writeInt(this.f13782e ? 1 : 0);
        out.writeInt(this.f13783f ? 1 : 0);
        out.writeInt(this.f13784g ? 1 : 0);
        out.writeString(this.f13785h);
        out.writeString(this.f13786i);
        out.writeInt(this.f13787j);
        out.writeInt(this.f13788k ? 1 : 0);
        out.writeString(this.f13789l);
        out.writeInt(this.f13790v ? 1 : 0);
        out.writeStringList(this.f13791w);
    }

    public final int y() {
        return this.f13787j;
    }

    public final boolean z() {
        return this.f13784g;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RegistrationFormResult(@org.jetbrains.annotations.NotNull y1.C3470b response, boolean z9, boolean z10, boolean z11, @org.jetbrains.annotations.NotNull com.beetalk.sdk.registration.model.j userVerificationInfo) {
        this(response.f(), response.a(), response.b(), response.g(), z9, z10, z11, userVerificationInfo.c(), userVerificationInfo.a(), userVerificationInfo.d(), userVerificationInfo.b(), response.d(), response.c(), response.e());
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(response, "response");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(userVerificationInfo, "userVerificationInfo");
    }
}
