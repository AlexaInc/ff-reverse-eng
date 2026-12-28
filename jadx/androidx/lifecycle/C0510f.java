package androidx.lifecycle;

import androidx.lifecycle.AbstractC0515k;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.lifecycle.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0510f implements InterfaceC0519o {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC0509e f7328a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC0519o f7329b;

    /* renamed from: androidx.lifecycle.f$a */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7330a;

        static {
            int[] iArr = new int[AbstractC0515k.a.values().length];
            try {
                iArr[AbstractC0515k.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC0515k.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC0515k.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC0515k.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractC0515k.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AbstractC0515k.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AbstractC0515k.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f7330a = iArr;
        }
    }

    public C0510f(InterfaceC0509e interfaceC0509e, InterfaceC0519o interfaceC0519o) {
        Intrinsics.checkNotNullParameter(interfaceC0509e, "defaultLifecycleObserver");
        this.f7328a = interfaceC0509e;
        this.f7329b = interfaceC0519o;
    }

    @Override // androidx.lifecycle.InterfaceC0519o
    public void d(r rVar, AbstractC0515k.a aVar) {
        Intrinsics.checkNotNullParameter(rVar, "source");
        Intrinsics.checkNotNullParameter(aVar, "event");
        switch (a.f7330a[aVar.ordinal()]) {
            case 1:
                this.f7328a.b(rVar);
                break;
            case 2:
                this.f7328a.h(rVar);
                break;
            case 3:
                this.f7328a.a(rVar);
                break;
            case 4:
                this.f7328a.e(rVar);
                break;
            case 5:
                this.f7328a.f(rVar);
                break;
            case 6:
                this.f7328a.g(rVar);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        InterfaceC0519o interfaceC0519o = this.f7329b;
        if (interfaceC0519o != null) {
            interfaceC0519o.d(rVar, aVar);
        }
    }
}
