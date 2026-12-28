package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SignRequestParams extends RequestParams {

    @NonNull
    public static final Parcelable.Creator<SignRequestParams> CREATOR = new j();

    /* renamed from: a, reason: collision with root package name */
    private final Integer f13432a;

    /* renamed from: b, reason: collision with root package name */
    private final Double f13433b;

    /* renamed from: c, reason: collision with root package name */
    private final Uri f13434c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f13435d;

    /* renamed from: e, reason: collision with root package name */
    private final List f13436e;

    /* renamed from: f, reason: collision with root package name */
    private final ChannelIdValue f13437f;

    /* renamed from: g, reason: collision with root package name */
    private final String f13438g;

    /* renamed from: h, reason: collision with root package name */
    private final Set f13439h;

    SignRequestParams(Integer num, Double d5, Uri uri, byte[] bArr, List list, ChannelIdValue channelIdValue, String str) {
        this.f13432a = num;
        this.f13433b = d5;
        this.f13434c = uri;
        this.f13435d = bArr;
        AbstractC2546k.b((list == null || list.isEmpty()) ? false : true, "registeredKeys must not be null or empty");
        this.f13436e = list;
        this.f13437f = channelIdValue;
        HashSet hashSet = new HashSet();
        if (uri != null) {
            hashSet.add(uri);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            RegisteredKey registeredKey = (RegisteredKey) it.next();
            AbstractC2546k.b((registeredKey.I2() == null && uri == null) ? false : true, "registered key has null appId and no request appId is provided");
            registeredKey.J2();
            AbstractC2546k.b(true, "register request has null challenge and no default challenge isprovided");
            if (registeredKey.I2() != null) {
                hashSet.add(Uri.parse(registeredKey.I2()));
            }
        }
        this.f13439h = hashSet;
        AbstractC2546k.b(str == null || str.length() <= 80, "Display Hint cannot be longer than 80 characters");
        this.f13438g = str;
    }

    public Uri I2() {
        return this.f13434c;
    }

    public ChannelIdValue J2() {
        return this.f13437f;
    }

    public byte[] K2() {
        return this.f13435d;
    }

    public String L2() {
        return this.f13438g;
    }

    public List M2() {
        return this.f13436e;
    }

    public Integer N2() {
        return this.f13432a;
    }

    public Double O2() {
        return this.f13433b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SignRequestParams)) {
            return false;
        }
        SignRequestParams signRequestParams = (SignRequestParams) obj;
        return AbstractC2544i.a(this.f13432a, signRequestParams.f13432a) && AbstractC2544i.a(this.f13433b, signRequestParams.f13433b) && AbstractC2544i.a(this.f13434c, signRequestParams.f13434c) && Arrays.equals(this.f13435d, signRequestParams.f13435d) && this.f13436e.containsAll(signRequestParams.f13436e) && signRequestParams.f13436e.containsAll(this.f13436e) && AbstractC2544i.a(this.f13437f, signRequestParams.f13437f) && AbstractC2544i.a(this.f13438g, signRequestParams.f13438g);
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f13432a, this.f13434c, this.f13433b, this.f13436e, this.f13437f, this.f13438g, Integer.valueOf(Arrays.hashCode(this.f13435d)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.q(parcel, 2, N2(), false);
        A3.b.j(parcel, 3, O2(), false);
        A3.b.u(parcel, 4, I2(), i5, false);
        A3.b.g(parcel, 5, K2(), false);
        A3.b.A(parcel, 6, M2(), false);
        A3.b.u(parcel, 7, J2(), i5, false);
        A3.b.w(parcel, 8, L2(), false);
        A3.b.b(parcel, a5);
    }
}
