package l4;

import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class K3 extends AbstractC2067l4 {

    /* renamed from: a, reason: collision with root package name */
    Object[] f21081a = new Object[4];

    /* renamed from: b, reason: collision with root package name */
    int f21082b = 0;

    /* renamed from: c, reason: collision with root package name */
    boolean f21083c;

    K3(int i5) {
    }

    private final void b(int i5) {
        Object[] objArr = this.f21081a;
        int length = objArr.length;
        if (length >= i5) {
            if (this.f21083c) {
                this.f21081a = (Object[]) objArr.clone();
                this.f21083c = false;
                return;
            }
            return;
        }
        int i6 = length + (length >> 1) + 1;
        if (i6 < i5) {
            int highestOneBit = Integer.highestOneBit(i5 - 1);
            i6 = highestOneBit + highestOneBit;
        }
        if (i6 < 0) {
            i6 = Integer.MAX_VALUE;
        }
        this.f21081a = Arrays.copyOf(objArr, i6);
        this.f21083c = false;
    }

    public final K3 a(Object obj) {
        obj.getClass();
        b(this.f21082b + 1);
        Object[] objArr = this.f21081a;
        int i5 = this.f21082b;
        this.f21082b = i5 + 1;
        objArr[i5] = obj;
        return this;
    }
}
