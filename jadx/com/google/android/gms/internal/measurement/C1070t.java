package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.measurement.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1070t implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    private int f14886a = 0;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1078u f14887b;

    C1070t(C1078u c1078u) {
        this.f14887b = c1078u;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String str;
        C1078u c1078u = this.f14887b;
        int i5 = this.f14886a;
        str = c1078u.f14900a;
        return i5 < str.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        String str;
        String str2;
        C1078u c1078u = this.f14887b;
        int i5 = this.f14886a;
        str = c1078u.f14900a;
        if (i5 >= str.length()) {
            throw new NoSuchElementException();
        }
        str2 = c1078u.f14900a;
        this.f14886a = i5 + 1;
        return new C1078u(String.valueOf(str2.charAt(i5)));
    }
}
