package z2;

/* renamed from: z2.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3503g {

    /* renamed from: a, reason: collision with root package name */
    private final R1.g f33019a;

    public AbstractC3503g(R1.g gVar) {
        this.f33019a = gVar;
    }

    public void a(n2.C2988a appCall) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appCall, "appCall");
        R1.g gVar = this.f33019a;
        if (gVar != null) {
            gVar.a();
        }
    }

    public void b(n2.C2988a appCall, R1.j error) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appCall, "appCall");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(error, "error");
        R1.g gVar = this.f33019a;
        if (gVar != null) {
            gVar.b(error);
        }
    }

    public abstract void c(n2.C2988a c2988a, android.os.Bundle bundle);
}
