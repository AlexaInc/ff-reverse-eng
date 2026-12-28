package androidx.loader.app;

import android.os.Bundle;
import androidx.lifecycle.b0;
import androidx.lifecycle.r;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import v0.AbstractC2421b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a {

    /* renamed from: androidx.loader.app.a$a, reason: collision with other inner class name */
    public interface InterfaceC0110a {
        AbstractC2421b a(int i5, Bundle bundle);

        void b(AbstractC2421b abstractC2421b, Object obj);

        void c(AbstractC2421b abstractC2421b);
    }

    public static a b(r rVar) {
        return new b(rVar, ((b0) rVar).m());
    }

    public abstract void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract AbstractC2421b c(int i5, Bundle bundle, InterfaceC0110a interfaceC0110a);

    public abstract void d();
}
