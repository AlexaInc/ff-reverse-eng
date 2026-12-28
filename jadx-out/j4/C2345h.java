package j4;

/* renamed from: j4.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2345h {

    /* renamed from: a, reason: collision with root package name */
    java.lang.Object[] f26043a = new java.lang.Object[8];

    /* renamed from: b, reason: collision with root package name */
    int f26044b = 0;

    /* renamed from: c, reason: collision with root package name */
    j4.C2344g f26045c;

    public final j4.C2345h a(java.lang.Object obj, java.lang.Object obj2) {
        int i9 = this.f26044b + 1;
        java.lang.Object[] objArr = this.f26043a;
        int length = objArr.length;
        int i10 = i9 + i9;
        if (i10 > length) {
            this.f26043a = java.util.Arrays.copyOf(objArr, j4.AbstractC2339b.a(length, i10));
        }
        j4.X.a(obj, obj2);
        java.lang.Object[] objArr2 = this.f26043a;
        int i11 = this.f26044b;
        int i12 = i11 + i11;
        objArr2[i12] = obj;
        objArr2[i12 + 1] = obj2;
        this.f26044b = i11 + 1;
        return this;
    }

    public final j4.AbstractC2346i b() {
        j4.C2344g c2344g = this.f26045c;
        if (c2344g != null) {
            throw c2344g.a();
        }
        j4.C2354q i9 = j4.C2354q.i(this.f26044b, this.f26043a, this);
        j4.C2344g c2344g2 = this.f26045c;
        if (c2344g2 == null) {
            return i9;
        }
        throw c2344g2.a();
    }
}
