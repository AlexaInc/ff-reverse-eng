package com.google.android.gms.drive.events;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class CompletionEvent extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.drive.events.ResourceEvent {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.DriveId f16189a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16190b;

    /* renamed from: c, reason: collision with root package name */
    private final android.os.ParcelFileDescriptor f16191c;

    /* renamed from: d, reason: collision with root package name */
    private final android.os.ParcelFileDescriptor f16192d;

    /* renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.drive.metadata.internal.MetadataBundle f16193e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.List f16194f;

    /* renamed from: g, reason: collision with root package name */
    private final int f16195g;

    /* renamed from: h, reason: collision with root package name */
    private final android.os.IBinder f16196h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f16197i = false;

    /* renamed from: j, reason: collision with root package name */
    private boolean f16198j = false;

    /* renamed from: k, reason: collision with root package name */
    private boolean f16199k = false;

    /* renamed from: l, reason: collision with root package name */
    private static final z3.C3513e f16188l = new z3.C3513e("CompletionEvent", "");
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.events.CompletionEvent> CREATOR = new com.google.android.gms.drive.events.b();

    CompletionEvent(com.google.android.gms.drive.DriveId driveId, java.lang.String str, android.os.ParcelFileDescriptor parcelFileDescriptor, android.os.ParcelFileDescriptor parcelFileDescriptor2, com.google.android.gms.drive.metadata.internal.MetadataBundle metadataBundle, java.util.List list, int i9, android.os.IBinder iBinder) {
        this.f16189a = driveId;
        this.f16190b = str;
        this.f16191c = parcelFileDescriptor;
        this.f16192d = parcelFileDescriptor2;
        this.f16193e = metadataBundle;
        this.f16194f = list;
        this.f16195g = i9;
        this.f16196h = iBinder;
    }

    public final java.lang.String toString() {
        java.lang.String sb;
        java.util.List list = this.f16194f;
        if (list == null) {
            sb = "<null>";
        } else {
            java.lang.String join = android.text.TextUtils.join("','", list);
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder(java.lang.String.valueOf(join).length() + 2);
            sb2.append("'");
            sb2.append(join);
            sb2.append("'");
            sb = sb2.toString();
        }
        return java.lang.String.format(java.util.Locale.US, "CompletionEvent [id=%s, status=%s, trackingTag=%s]", this.f16189a, java.lang.Integer.valueOf(this.f16195g), sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = i9 | 1;
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f16189a, i10, false);
        A3.b.w(parcel, 3, this.f16190b, false);
        A3.b.u(parcel, 4, this.f16191c, i10, false);
        A3.b.u(parcel, 5, this.f16192d, i10, false);
        A3.b.u(parcel, 6, this.f16193e, i10, false);
        A3.b.y(parcel, 7, this.f16194f, false);
        A3.b.n(parcel, 8, this.f16195g);
        A3.b.m(parcel, 9, this.f16196h, false);
        A3.b.b(parcel, a9);
    }
}
