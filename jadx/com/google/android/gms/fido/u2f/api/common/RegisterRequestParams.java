package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class RegisterRequestParams extends RequestParams {

    @NonNull
    public static final Parcelable.Creator<RegisterRequestParams> CREATOR = new h();

    /* renamed from: a, reason: collision with root package name */
    private final Integer f13418a;

    /* renamed from: b, reason: collision with root package name */
    private final Double f13419b;

    /* renamed from: c, reason: collision with root package name */
    private final Uri f13420c;

    /* renamed from: d, reason: collision with root package name */
    private final List f13421d;

    /* renamed from: e, reason: collision with root package name */
    private final List f13422e;

    /* renamed from: f, reason: collision with root package name */
    private final ChannelIdValue f13423f;

    /* renamed from: g, reason: collision with root package name */
    private final String f13424g;

    /* renamed from: h, reason: collision with root package name */
    private Set f13425h;

    RegisterRequestParams(Integer num, Double d5, Uri uri, List list, List list2, ChannelIdValue channelIdValue, String str) {
        this.f13418a = num;
        this.f13419b = d5;
        this.f13420c = uri;
        AbstractC2546k.b((list == null || list.isEmpty()) ? false : true, "empty list of register requests is provided");
        this.f13421d = list;
        this.f13422e = list2;
        this.f13423f = channelIdValue;
        HashSet hashSet = new HashSet();
        if (uri != null) {
            hashSet.add(uri);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            RegisterRequest registerRequest = (RegisterRequest) it.next();
            AbstractC2546k.b((uri == null && registerRequest.I2() == null) ? false : true, "register request has null appId and no request appId is provided");
            if (registerRequest.I2() != null) {
                hashSet.add(Uri.parse(registerRequest.I2()));
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            RegisteredKey registeredKey = (RegisteredKey) it2.next();
            AbstractC2546k.b((uri == null && registeredKey.I2() == null) ? false : true, "registered key has null appId and no request appId is provided");
            if (registeredKey.I2() != null) {
                hashSet.add(Uri.parse(registeredKey.I2()));
            }
        }
        this.f13425h = hashSet;
        AbstractC2546k.b(str == null || str.length() <= 80, "Display Hint cannot be longer than 80 characters");
        this.f13424g = str;
    }

    public Uri I2() {
        return this.f13420c;
    }

    public ChannelIdValue J2() {
        return this.f13423f;
    }

    public String K2() {
        return this.f13424g;
    }

    public List L2() {
        return this.f13421d;
    }

    public List M2() {
        return this.f13422e;
    }

    public Integer N2() {
        return this.f13418a;
    }

    public Double O2() {
        return this.f13419b;
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisterRequestParams)) {
            return false;
        }
        RegisterRequestParams registerRequestParams = (RegisterRequestParams) obj;
        return AbstractC2544i.a(this.f13418a, registerRequestParams.f13418a) && AbstractC2544i.a(this.f13419b, registerRequestParams.f13419b) && AbstractC2544i.a(this.f13420c, registerRequestParams.f13420c) && AbstractC2544i.a(this.f13421d, registerRequestParams.f13421d) && (((list = this.f13422e) == null && registerRequestParams.f13422e == null) || (list != null && (list2 = registerRequestParams.f13422e) != null && list.containsAll(list2) && registerRequestParams.f13422e.containsAll(this.f13422e))) && AbstractC2544i.a(this.f13423f, registerRequestParams.f13423f) && AbstractC2544i.a(this.f13424g, registerRequestParams.f13424g);
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f13418a, this.f13420c, this.f13419b, this.f13421d, this.f13422e, this.f13423f, this.f13424g);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.q(parcel, 2, N2(), false);
        A3.b.j(parcel, 3, O2(), false);
        A3.b.u(parcel, 4, I2(), i5, false);
        A3.b.A(parcel, 5, L2(), false);
        A3.b.A(parcel, 6, M2(), false);
        A3.b.u(parcel, 7, J2(), i5, false);
        A3.b.w(parcel, 8, K2(), false);
        A3.b.b(parcel, a5);
    }
}
