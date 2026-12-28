package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SaveAccountLinkingTokenRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<SaveAccountLinkingTokenRequest> CREATOR = new i();

    /* renamed from: a, reason: collision with root package name */
    private final PendingIntent f12514a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12515b;

    /* renamed from: c, reason: collision with root package name */
    private final String f12516c;

    /* renamed from: d, reason: collision with root package name */
    private final List f12517d;

    /* renamed from: e, reason: collision with root package name */
    private final String f12518e;

    /* renamed from: f, reason: collision with root package name */
    private final int f12519f;

    SaveAccountLinkingTokenRequest(PendingIntent pendingIntent, String str, String str2, List list, String str3, int i5) {
        this.f12514a = pendingIntent;
        this.f12515b = str;
        this.f12516c = str2;
        this.f12517d = list;
        this.f12518e = str3;
        this.f12519f = i5;
    }

    public PendingIntent I2() {
        return this.f12514a;
    }

    public List J2() {
        return this.f12517d;
    }

    public String K2() {
        return this.f12516c;
    }

    public String L2() {
        return this.f12515b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SaveAccountLinkingTokenRequest)) {
            return false;
        }
        SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest = (SaveAccountLinkingTokenRequest) obj;
        return this.f12517d.size() == saveAccountLinkingTokenRequest.f12517d.size() && this.f12517d.containsAll(saveAccountLinkingTokenRequest.f12517d) && AbstractC2544i.a(this.f12514a, saveAccountLinkingTokenRequest.f12514a) && AbstractC2544i.a(this.f12515b, saveAccountLinkingTokenRequest.f12515b) && AbstractC2544i.a(this.f12516c, saveAccountLinkingTokenRequest.f12516c) && AbstractC2544i.a(this.f12518e, saveAccountLinkingTokenRequest.f12518e) && this.f12519f == saveAccountLinkingTokenRequest.f12519f;
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f12514a, this.f12515b, this.f12516c, this.f12517d, this.f12518e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, I2(), i5, false);
        A3.b.w(parcel, 2, L2(), false);
        A3.b.w(parcel, 3, K2(), false);
        A3.b.y(parcel, 4, J2(), false);
        A3.b.w(parcel, 5, this.f12518e, false);
        A3.b.n(parcel, 6, this.f12519f);
        A3.b.b(parcel, a5);
    }
}
