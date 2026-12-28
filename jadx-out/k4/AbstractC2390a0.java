package k4;

/* renamed from: k4.a0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC2390a0 extends k4.AbstractC2401b0 {

    /* renamed from: a, reason: collision with root package name */
    java.lang.Object[] f26974a = new java.lang.Object[4];

    /* renamed from: b, reason: collision with root package name */
    int f26975b = 0;

    /* renamed from: c, reason: collision with root package name */
    boolean f26976c;

    AbstractC2390a0(int i9) {
    }

    private final void d(int i9) {
        java.lang.Object[] objArr = this.f26974a;
        int length = objArr.length;
        if (length >= i9) {
            if (this.f26976c) {
                this.f26974a = (java.lang.Object[]) objArr.clone();
                this.f26976c = false;
                return;
            }
            return;
        }
        int i10 = length + (length >> 1) + 1;
        if (i10 < i9) {
            int highestOneBit = java.lang.Integer.highestOneBit(i9 - 1);
            i10 = highestOneBit + highestOneBit;
        }
        if (i10 < 0) {
            i10 = com.google.protobuf.Reader.READ_DONE;
        }
        this.f26974a = java.util.Arrays.copyOf(objArr, i10);
        this.f26976c = false;
    }

    public final k4.AbstractC2390a0 b(java.lang.Object obj) {
        obj.getClass();
        d(this.f26975b + 1);
        java.lang.Object[] objArr = this.f26974a;
        int i9 = this.f26975b;
        this.f26975b = i9 + 1;
        objArr[i9] = obj;
        return this;
    }

    public final k4.AbstractC2401b0 c(java.lang.Iterable iterable) {
        if (iterable instanceof java.util.Collection) {
            java.util.Collection collection = (java.util.Collection) iterable;
            d(this.f26975b + collection.size());
            if (collection instanceof k4.AbstractC2412c0) {
                this.f26975b = ((k4.AbstractC2412c0) collection).b(this.f26974a, this.f26975b);
                return this;
            }
        }
        java.util.Iterator it = iterable.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        return this;
    }
}
