package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.measurement.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1062s implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    private int f14876a = 0;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1078u f14877b;

    C1062s(C1078u c1078u) {
        this.f14877b = c1078u;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String str;
        C1078u c1078u = this.f14877b;
        int i5 = this.f14876a;
        str = c1078u.f14900a;
        return i5 < str.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        String str;
        C1078u c1078u = this.f14877b;
        int i5 = this.f14876a;
        str = c1078u.f14900a;
        if (i5 >= str.length()) {
            throw new NoSuchElementException();
        }
        this.f14876a = i5 + 1;
        return new C1078u(String.valueOf(i5));
    }
}
