package G7;

/* renamed from: G7.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0493d implements L7.a, java.io.Serializable {
    public static final java.lang.Object NO_RECEIVER = G7.AbstractC0493d.a.f1237a;
    private final boolean isTopLevel;
    private final java.lang.String name;
    private final java.lang.Class owner;
    protected final java.lang.Object receiver;
    private transient L7.a reflected;
    private final java.lang.String signature;

    /* renamed from: G7.d$a */
    private static class a implements java.io.Serializable {

        /* renamed from: a, reason: collision with root package name */
        private static final G7.AbstractC0493d.a f1237a = new G7.AbstractC0493d.a();

        private a() {
        }

        private java.lang.Object readResolve() throws java.io.ObjectStreamException {
            return f1237a;
        }
    }

    public AbstractC0493d() {
        this(NO_RECEIVER);
    }

    protected L7.a a() {
        L7.a compute = compute();
        if (compute != this) {
            return compute;
        }
        throw new E7.b();
    }

    public L7.a compute() {
        L7.a aVar = this.reflected;
        if (aVar != null) {
            return aVar;
        }
        L7.a computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    protected abstract L7.a computeReflected();

    public java.lang.Object getBoundReceiver() {
        return this.receiver;
    }

    public java.lang.String getName() {
        return this.name;
    }

    public L7.c getOwner() {
        java.lang.Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? G7.D.c(cls) : G7.D.b(cls);
    }

    public java.lang.String getSignature() {
        return this.signature;
    }

    protected AbstractC0493d(java.lang.Object obj) {
        this(obj, null, null, null, false);
    }

    protected AbstractC0493d(java.lang.Object obj, java.lang.Class cls, java.lang.String str, java.lang.String str2, boolean z9) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z9;
    }
}
