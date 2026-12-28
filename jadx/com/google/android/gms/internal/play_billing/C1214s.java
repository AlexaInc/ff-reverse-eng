package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.play_billing.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1214s {

    /* renamed from: a, reason: collision with root package name */
    private final String f15569a;

    /* renamed from: b, reason: collision with root package name */
    private final r f15570b;

    /* renamed from: c, reason: collision with root package name */
    private r f15571c;

    /* synthetic */ C1214s(String str, AbstractC1218t abstractC1218t) {
        r rVar = new r();
        this.f15570b = rVar;
        this.f15571c = rVar;
        str.getClass();
        this.f15569a = str;
    }

    public final C1214s a(Object obj) {
        r rVar = new r();
        this.f15571c.f15564b = rVar;
        this.f15571c = rVar;
        rVar.f15563a = obj;
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.f15569a);
        sb.append('{');
        r rVar = this.f15570b.f15564b;
        String str = "";
        while (rVar != null) {
            Object obj = rVar.f15563a;
            sb.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r3.length() - 1);
            }
            rVar = rVar.f15564b;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }
}
