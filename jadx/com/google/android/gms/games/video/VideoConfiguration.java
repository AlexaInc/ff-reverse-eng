package com.google.android.gms.games.video;

import Z3.b;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class VideoConfiguration extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<VideoConfiguration> CREATOR = new b();

    /* renamed from: a, reason: collision with root package name */
    private final int f13691a;

    /* renamed from: b, reason: collision with root package name */
    private final int f13692b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f13693c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f13694d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f13695e;

    public VideoConfiguration(int i5, int i6, boolean z5, boolean z6, boolean z7) {
        AbstractC2546k.a(N2(i5, false));
        AbstractC2546k.a(M2(i6, false));
        this.f13691a = i5;
        this.f13692b = i6;
        this.f13693c = z5;
        this.f13694d = z6;
        this.f13695e = z7;
    }

    public static boolean M2(int i5, boolean z5) {
        if (i5 != -1) {
            z5 = true;
            if (i5 != 0 && i5 != 1) {
                return false;
            }
        }
        return z5;
    }

    public static boolean N2(int i5, boolean z5) {
        if (i5 != -1) {
            z5 = true;
            if (i5 != 0 && i5 != 1 && i5 != 2 && i5 != 3) {
                return false;
            }
        }
        return z5;
    }

    public boolean I2() {
        return this.f13694d;
    }

    public int J2() {
        return this.f13692b;
    }

    public boolean K2() {
        return this.f13695e;
    }

    public int L2() {
        return this.f13691a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, L2());
        A3.b.n(parcel, 2, J2());
        A3.b.c(parcel, 7, this.f13693c);
        A3.b.c(parcel, 8, I2());
        A3.b.c(parcel, 9, K2());
        A3.b.b(parcel, a5);
    }
}
