package j$.util.concurrent;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class d extends j$.util.concurrent.a implements java.util.Iterator {
    @Override // java.util.Iterator
    public final java.lang.Object next() {
        j$.util.concurrent.l lVar = this.f25376b;
        if (lVar == null) {
            throw new java.util.NoSuchElementException();
        }
        java.lang.Object obj = lVar.f25368b;
        java.lang.Object obj2 = lVar.f25369c;
        this.f25356j = lVar;
        a();
        return new j$.util.concurrent.k(obj, obj2, this.f25355i);
    }
}
