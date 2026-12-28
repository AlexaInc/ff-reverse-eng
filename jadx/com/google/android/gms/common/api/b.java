package com.google.android.gms.common.api;

import android.text.TextUtils;
import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;
import x3.C2475b;
import y.C2504a;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b extends Exception {

    /* renamed from: a, reason: collision with root package name */
    private final C2504a f12734a;

    public b(C2504a c2504a) {
        this.f12734a = c2504a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        boolean z5 = true;
        for (C2475b c2475b : this.f12734a.keySet()) {
            ConnectionResult connectionResult = (ConnectionResult) AbstractC2546k.l((ConnectionResult) this.f12734a.get(c2475b));
            z5 &= !connectionResult.N2();
            arrayList.add(c2475b.b() + ": " + String.valueOf(connectionResult));
        }
        StringBuilder sb = new StringBuilder();
        if (z5) {
            sb.append("None of the queried APIs are available. ");
        } else {
            sb.append("Some of the queried APIs are unavailable. ");
        }
        sb.append(TextUtils.join("; ", arrayList));
        return sb.toString();
    }
}
