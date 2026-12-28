package com.google.android.gms.drive.events;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;
import java.util.List;
import java.util.Locale;
import z3.C2540e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class CompletionEvent extends AbstractSafeParcelable implements ResourceEvent {

    /* renamed from: a, reason: collision with root package name */
    private final DriveId f13106a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13107b;

    /* renamed from: c, reason: collision with root package name */
    private final ParcelFileDescriptor f13108c;

    /* renamed from: d, reason: collision with root package name */
    private final ParcelFileDescriptor f13109d;

    /* renamed from: e, reason: collision with root package name */
    private final MetadataBundle f13110e;

    /* renamed from: f, reason: collision with root package name */
    private final List f13111f;

    /* renamed from: g, reason: collision with root package name */
    private final int f13112g;

    /* renamed from: h, reason: collision with root package name */
    private final IBinder f13113h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f13114i = false;

    /* renamed from: j, reason: collision with root package name */
    private boolean f13115j = false;

    /* renamed from: k, reason: collision with root package name */
    private boolean f13116k = false;

    /* renamed from: l, reason: collision with root package name */
    private static final C2540e f13105l = new C2540e("CompletionEvent", "");
    public static final Parcelable.Creator<CompletionEvent> CREATOR = new b();

    CompletionEvent(DriveId driveId, String str, ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2, MetadataBundle metadataBundle, List list, int i5, IBinder iBinder) {
        this.f13106a = driveId;
        this.f13107b = str;
        this.f13108c = parcelFileDescriptor;
        this.f13109d = parcelFileDescriptor2;
        this.f13110e = metadataBundle;
        this.f13111f = list;
        this.f13112g = i5;
        this.f13113h = iBinder;
    }

    public final String toString() {
        String sb;
        List list = this.f13111f;
        if (list == null) {
            sb = "<null>";
        } else {
            String join = TextUtils.join("','", list);
            StringBuilder sb2 = new StringBuilder(String.valueOf(join).length() + 2);
            sb2.append("'");
            sb2.append(join);
            sb2.append("'");
            sb = sb2.toString();
        }
        return String.format(Locale.US, "CompletionEvent [id=%s, status=%s, trackingTag=%s]", this.f13106a, Integer.valueOf(this.f13112g), sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int i6 = i5 | 1;
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f13106a, i6, false);
        A3.b.w(parcel, 3, this.f13107b, false);
        A3.b.u(parcel, 4, this.f13108c, i6, false);
        A3.b.u(parcel, 5, this.f13109d, i6, false);
        A3.b.u(parcel, 6, this.f13110e, i6, false);
        A3.b.y(parcel, 7, this.f13111f, false);
        A3.b.n(parcel, 8, this.f13112g);
        A3.b.m(parcel, 9, this.f13113h, false);
        A3.b.b(parcel, a5);
    }
}
