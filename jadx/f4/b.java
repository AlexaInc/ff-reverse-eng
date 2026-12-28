package f4;

import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class b extends c {

    /* renamed from: a, reason: collision with root package name */
    Object[] f18719a = new Object[4];

    /* renamed from: b, reason: collision with root package name */
    int f18720b = 0;

    /* renamed from: c, reason: collision with root package name */
    boolean f18721c;

    b(int i5) {
    }

    public final b a(Object obj) {
        int i5;
        obj.getClass();
        int length = this.f18719a.length;
        int i6 = this.f18720b;
        int i7 = i6 + 1;
        if (i7 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i7 <= length) {
            i5 = length;
        } else {
            i5 = (length >> 1) + length + 1;
            if (i5 < i7) {
                int highestOneBit = Integer.highestOneBit(i6);
                i5 = highestOneBit + highestOneBit;
            }
            if (i5 < 0) {
                i5 = Integer.MAX_VALUE;
            }
        }
        if (i5 > length || this.f18721c) {
            this.f18719a = Arrays.copyOf(this.f18719a, i5);
            this.f18721c = false;
        }
        Object[] objArr = this.f18719a;
        int i8 = this.f18720b;
        this.f18720b = i8 + 1;
        objArr[i8] = obj;
        return this;
    }
}
