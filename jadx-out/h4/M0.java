package h4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class M0 extends h4.J0 {
    public M0() {
        super(4);
    }

    public final h4.M0 a(java.lang.Object obj) {
        obj.getClass();
        int i9 = this.f24385b;
        int i10 = i9 + 1;
        java.lang.Object[] objArr = this.f24384a;
        int length = objArr.length;
        if (length < i10) {
            int i11 = length + (length >> 1) + 1;
            if (i11 < i10) {
                int highestOneBit = java.lang.Integer.highestOneBit(i9);
                i11 = highestOneBit + highestOneBit;
            }
            if (i11 < 0) {
                i11 = com.google.protobuf.Reader.READ_DONE;
            }
            this.f24384a = java.util.Arrays.copyOf(objArr, i11);
            this.f24386c = false;
        } else if (this.f24386c) {
            this.f24384a = (java.lang.Object[]) objArr.clone();
            this.f24386c = false;
        }
        java.lang.Object[] objArr2 = this.f24384a;
        int i12 = this.f24385b;
        this.f24385b = i12 + 1;
        objArr2[i12] = obj;
        return this;
    }

    public final h4.P0 b() {
        this.f24386c = true;
        java.lang.Object[] objArr = this.f24384a;
        int i9 = this.f24385b;
        int i10 = h4.P0.f24408c;
        return i9 == 0 ? h4.Q0.f24410f : new h4.Q0(objArr, i9);
    }
}
