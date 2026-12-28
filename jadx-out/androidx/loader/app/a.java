package androidx.loader.app;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {

    /* renamed from: androidx.loader.app.a$a, reason: collision with other inner class name */
    public interface InterfaceC0174a {
        v0.AbstractC3333b a(int i9, android.os.Bundle bundle);

        void b(v0.AbstractC3333b abstractC3333b, java.lang.Object obj);

        void c(v0.AbstractC3333b abstractC3333b);
    }

    public static androidx.loader.app.a b(androidx.lifecycle.r rVar) {
        return new androidx.loader.app.b(rVar, ((androidx.lifecycle.b0) rVar).m());
    }

    public abstract void a(java.lang.String str, java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, java.lang.String[] strArr);

    public abstract v0.AbstractC3333b c(int i9, android.os.Bundle bundle, androidx.loader.app.a.InterfaceC0174a interfaceC0174a);

    public abstract void d();
}
