package j$.util.concurrent;

/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class a extends j$.util.concurrent.p {

    /* renamed from: i, reason: collision with root package name */
    public final j$.util.concurrent.ConcurrentHashMap f25355i;

    /* renamed from: j, reason: collision with root package name */
    public j$.util.concurrent.l f25356j;

    public a(j$.util.concurrent.l[] lVarArr, int i9, int i10, j$.util.concurrent.ConcurrentHashMap concurrentHashMap) {
        super(lVarArr, i9, 0, i10);
        this.f25355i = concurrentHashMap;
        a();
    }

    public final boolean hasNext() {
        return this.f25376b != null;
    }

    public final boolean hasMoreElements() {
        return this.f25376b != null;
    }

    public final void remove() {
        j$.util.concurrent.l lVar = this.f25356j;
        if (lVar == null) {
            throw new java.lang.IllegalStateException();
        }
        this.f25356j = null;
        this.f25355i.g(lVar.f25368b, null, null);
    }
}
