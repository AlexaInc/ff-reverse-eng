package v0;

import android.content.Context;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: v0.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2421b {

    /* renamed from: a, reason: collision with root package name */
    private int f23180a;

    /* renamed from: b, reason: collision with root package name */
    private a f23181b;

    /* renamed from: c, reason: collision with root package name */
    private Context f23182c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f23183d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f23184e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f23185f = true;

    /* renamed from: g, reason: collision with root package name */
    private boolean f23186g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f23187h = false;

    /* renamed from: v0.b$a */
    public interface a {
        void a(AbstractC2421b abstractC2421b, Object obj);
    }

    public AbstractC2421b(Context context) {
        this.f23182c = context.getApplicationContext();
    }

    public void a() {
        this.f23184e = true;
        k();
    }

    public boolean b() {
        return l();
    }

    public void c() {
        this.f23187h = false;
    }

    public String d(Object obj) {
        StringBuilder sb = new StringBuilder(64);
        if (obj == null) {
            sb.append("null");
        } else {
            Class<?> cls = obj.getClass();
            sb.append(cls.getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(cls)));
            sb.append("}");
        }
        return sb.toString();
    }

    public void f(Object obj) {
        a aVar = this.f23181b;
        if (aVar != null) {
            aVar.a(this, obj);
        }
    }

    public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f23180a);
        printWriter.print(" mListener=");
        printWriter.println(this.f23181b);
        if (this.f23183d || this.f23186g || this.f23187h) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f23183d);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.f23186g);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.f23187h);
        }
        if (this.f23184e || this.f23185f) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f23184e);
            printWriter.print(" mReset=");
            printWriter.println(this.f23185f);
        }
    }

    public void h() {
        n();
    }

    public boolean i() {
        return this.f23184e;
    }

    public boolean j() {
        return this.f23183d;
    }

    protected abstract boolean l();

    public void m() {
        if (this.f23183d) {
            h();
        } else {
            this.f23186g = true;
        }
    }

    protected abstract void p();

    public void r(int i5, a aVar) {
        if (this.f23181b != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        this.f23181b = aVar;
        this.f23180a = i5;
    }

    public void s() {
        o();
        this.f23185f = true;
        this.f23183d = false;
        this.f23184e = false;
        this.f23186g = false;
        this.f23187h = false;
    }

    public void t() {
        if (this.f23187h) {
            m();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        Class<?> cls = getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append(" id=");
        sb.append(this.f23180a);
        sb.append("}");
        return sb.toString();
    }

    public final void u() {
        this.f23183d = true;
        this.f23185f = false;
        this.f23184e = false;
        p();
    }

    public void v() {
        this.f23183d = false;
        q();
    }

    public void w(a aVar) {
        a aVar2 = this.f23181b;
        if (aVar2 == null) {
            throw new IllegalStateException("No listener register");
        }
        if (aVar2 != aVar) {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        this.f23181b = null;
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
