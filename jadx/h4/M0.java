package h4;

import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class M0 extends J0 {
    public M0() {
        super(4);
    }

    public final M0 a(Object obj) {
        obj.getClass();
        int i5 = this.f19128b;
        int i6 = i5 + 1;
        Object[] objArr = this.f19127a;
        int length = objArr.length;
        if (length < i6) {
            int i7 = length + (length >> 1) + 1;
            if (i7 < i6) {
                int highestOneBit = Integer.highestOneBit(i5);
                i7 = highestOneBit + highestOneBit;
            }
            if (i7 < 0) {
                i7 = Integer.MAX_VALUE;
            }
            this.f19127a = Arrays.copyOf(objArr, i7);
            this.f19129c = false;
        } else if (this.f19129c) {
            this.f19127a = (Object[]) objArr.clone();
            this.f19129c = false;
        }
        Object[] objArr2 = this.f19127a;
        int i8 = this.f19128b;
        this.f19128b = i8 + 1;
        objArr2[i8] = obj;
        return this;
    }

    public final P0 b() {
        this.f19129c = true;
        Object[] objArr = this.f19127a;
        int i5 = this.f19128b;
        int i6 = P0.f19151c;
        return i5 == 0 ? Q0.f19153f : new Q0(objArr, i5);
    }
}
