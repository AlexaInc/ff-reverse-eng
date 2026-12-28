package j$.util.concurrent;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class h extends j$.util.concurrent.a implements java.util.Iterator, java.util.Enumeration {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f25361k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(j$.util.concurrent.l[] lVarArr, int i9, int i10, j$.util.concurrent.ConcurrentHashMap concurrentHashMap, int i11) {
        super(lVarArr, i9, i10, concurrentHashMap);
        this.f25361k = i11;
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
        switch (this.f25361k) {
            case 0:
                j$.util.concurrent.l lVar = this.f25376b;
                if (lVar == null) {
                    throw new java.util.NoSuchElementException();
                }
                this.f25356j = lVar;
                a();
                return lVar.f25368b;
            default:
                j$.util.concurrent.l lVar2 = this.f25376b;
                if (lVar2 == null) {
                    throw new java.util.NoSuchElementException();
                }
                java.lang.Object obj = lVar2.f25369c;
                this.f25356j = lVar2;
                a();
                return obj;
        }
    }

    @Override // java.util.Enumeration
    public final java.lang.Object nextElement() {
        switch (this.f25361k) {
        }
        return next();
    }
}
