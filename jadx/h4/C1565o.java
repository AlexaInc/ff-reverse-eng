package h4;

import android.app.Application;
import com.google.android.gms.tasks.Task;
import j$.util.Objects;

/* renamed from: h4.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1565o {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1574t f19208a;

    private C1565o(InterfaceC1574t interfaceC1574t) {
        this.f19208a = interfaceC1574t;
    }

    public static C1565o a(Application application) {
        return new C1565o(AbstractC1578v.a(application));
    }

    public final Task b(InterfaceC1563n interfaceC1563n) {
        Objects.requireNonNull(interfaceC1563n);
        return this.f19208a.b(new C1561m(interfaceC1563n));
    }
}
