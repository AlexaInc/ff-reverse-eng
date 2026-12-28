package k4;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: k4.a0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC1690a0 extends AbstractC1701b0 {

    /* renamed from: a, reason: collision with root package name */
    Object[] f20336a = new Object[4];

    /* renamed from: b, reason: collision with root package name */
    int f20337b = 0;

    /* renamed from: c, reason: collision with root package name */
    boolean f20338c;

    AbstractC1690a0(int i5) {
    }

    private final void d(int i5) {
        Object[] objArr = this.f20336a;
        int length = objArr.length;
        if (length >= i5) {
            if (this.f20338c) {
                this.f20336a = (Object[]) objArr.clone();
                this.f20338c = false;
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
        this.f20336a = Arrays.copyOf(objArr, i6);
        this.f20338c = false;
    }

    public final AbstractC1690a0 b(Object obj) {
        obj.getClass();
        d(this.f20337b + 1);
        Object[] objArr = this.f20336a;
        int i5 = this.f20337b;
        this.f20337b = i5 + 1;
        objArr[i5] = obj;
        return this;
    }

    public final AbstractC1701b0 c(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            d(this.f20337b + collection.size());
            if (collection instanceof AbstractC1712c0) {
                this.f20337b = ((AbstractC1712c0) collection).b(this.f20336a, this.f20337b);
                return this;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        return this;
    }
}
