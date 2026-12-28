package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    Object[] f15237a = new Object[8];

    /* renamed from: b, reason: collision with root package name */
    int f15238b = 0;

    /* renamed from: c, reason: collision with root package name */
    K f15239c;

    public final L a(Object obj, Object obj2) {
        int i5 = this.f15238b + 1;
        Object[] objArr = this.f15237a;
        int length = objArr.length;
        int i6 = i5 + i5;
        if (i6 > length) {
            if (i6 > length) {
                length = length + (length >> 1) + 1;
                if (length < i6) {
                    int highestOneBit = Integer.highestOneBit(i6 - 1);
                    length = highestOneBit + highestOneBit;
                }
                if (length < 0) {
                    length = Integer.MAX_VALUE;
                }
            }
            this.f15237a = Arrays.copyOf(objArr, length);
        }
        E.a(obj, obj2);
        Object[] objArr2 = this.f15237a;
        int i7 = this.f15238b;
        int i8 = i7 + i7;
        objArr2[i8] = obj;
        objArr2[i8 + 1] = obj2;
        this.f15238b = i7 + 1;
        return this;
    }

    public final M b() {
        K k5 = this.f15239c;
        if (k5 != null) {
            throw k5.a();
        }
        X i5 = X.i(this.f15238b, this.f15237a, this);
        K k6 = this.f15239c;
        if (k6 == null) {
            return i5;
        }
        throw k6.a();
    }
}
