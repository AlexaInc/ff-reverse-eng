package u0;

import androidx.lifecycle.InterfaceC0513i;
import androidx.lifecycle.V;
import androidx.lifecycle.X;
import androidx.lifecycle.b0;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC2364a;

/* renamed from: u0.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2410g {

    /* renamed from: a, reason: collision with root package name */
    public static final C2410g f23128a = new C2410g();

    /* renamed from: u0.g$a */
    public static final class a implements AbstractC2364a.b {

        /* renamed from: a, reason: collision with root package name */
        public static final a f23129a = new a();

        private a() {
        }
    }

    private C2410g() {
    }

    public final AbstractC2364a a(b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "owner");
        return b0Var instanceof InterfaceC0513i ? ((InterfaceC0513i) b0Var).g() : AbstractC2364a.C0251a.f23065b;
    }

    public final X.c b(b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "owner");
        return b0Var instanceof InterfaceC0513i ? ((InterfaceC0513i) b0Var).f() : C2406c.f23122a;
    }

    public final String c(L7.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "modelClass");
        String a5 = AbstractC2411h.a(bVar);
        if (a5 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return "androidx.lifecycle.ViewModelProvider.DefaultKey:" + a5;
    }

    public final V d() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
