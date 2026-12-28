package C0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class j extends C0.x {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(C0.r database) {
        super(database);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(database, "database");
    }

    protected abstract void i(G0.k kVar, java.lang.Object obj);

    public final void j(java.lang.Object obj) {
        G0.k b9 = b();
        try {
            i(b9, obj);
            b9.x2();
        } finally {
            h(b9);
        }
    }
}
