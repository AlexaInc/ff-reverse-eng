package v0;

/* renamed from: v0.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3333b {

    /* renamed from: a, reason: collision with root package name */
    private int f31078a;

    /* renamed from: b, reason: collision with root package name */
    private v0.AbstractC3333b.a f31079b;

    /* renamed from: c, reason: collision with root package name */
    private android.content.Context f31080c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f31081d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f31082e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f31083f = true;

    /* renamed from: g, reason: collision with root package name */
    private boolean f31084g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f31085h = false;

    /* renamed from: v0.b$a */
    public interface a {
        void a(v0.AbstractC3333b abstractC3333b, java.lang.Object obj);
    }

    public AbstractC3333b(android.content.Context context) {
        this.f31080c = context.getApplicationContext();
    }

    public void a() {
        this.f31082e = true;
        k();
    }

    public boolean b() {
        return l();
    }

    public void c() {
        this.f31085h = false;
    }

    public java.lang.String d(java.lang.Object obj) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(64);
        if (obj == null) {
            sb.append("null");
        } else {
            java.lang.Class<?> cls = obj.getClass();
            sb.append(cls.getSimpleName());
            sb.append("{");
            sb.append(java.lang.Integer.toHexString(java.lang.System.identityHashCode(cls)));
            sb.append("}");
        }
        return sb.toString();
    }

    public void f(java.lang.Object obj) {
        v0.AbstractC3333b.a aVar = this.f31079b;
        if (aVar != null) {
            aVar.a(this, obj);
        }
    }

    public void g(java.lang.String str, java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, java.lang.String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f31078a);
        printWriter.print(" mListener=");
        printWriter.println(this.f31079b);
        if (this.f31081d || this.f31084g || this.f31085h) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f31081d);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.f31084g);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.f31085h);
        }
        if (this.f31082e || this.f31083f) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f31082e);
            printWriter.print(" mReset=");
            printWriter.println(this.f31083f);
        }
    }

    public void h() {
        n();
    }

    public boolean i() {
        return this.f31082e;
    }

    public boolean j() {
        return this.f31081d;
    }

    protected abstract boolean l();

    public void m() {
        if (this.f31081d) {
            h();
        } else {
            this.f31084g = true;
        }
    }

    protected abstract void p();

    public void r(int i9, v0.AbstractC3333b.a aVar) {
        if (this.f31079b != null) {
            throw new java.lang.IllegalStateException("There is already a listener registered");
        }
        this.f31079b = aVar;
        this.f31078a = i9;
    }

    public void s() {
        o();
        this.f31083f = true;
        this.f31081d = false;
        this.f31082e = false;
        this.f31084g = false;
        this.f31085h = false;
    }

    public void t() {
        if (this.f31085h) {
            m();
        }
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(64);
        java.lang.Class<?> cls = getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(java.lang.Integer.toHexString(java.lang.System.identityHashCode(cls)));
        sb.append(" id=");
        sb.append(this.f31078a);
        sb.append("}");
        return sb.toString();
    }

    public final void u() {
        this.f31081d = true;
        this.f31083f = false;
        this.f31082e = false;
        p();
    }

    public void v() {
        this.f31081d = false;
        q();
    }

    public void w(v0.AbstractC3333b.a aVar) {
        v0.AbstractC3333b.a aVar2 = this.f31079b;
        if (aVar2 == null) {
            throw new java.lang.IllegalStateException("No listener register");
        }
        if (aVar2 != aVar) {
            throw new java.lang.IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        this.f31079b = null;
    }

    public void e() {
    }

    protected void k() {
    }

    protected void n() {
    }

    protected void o() {
    }

    protected void q() {
    }
}
