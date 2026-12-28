package Y0;

/* renamed from: Y0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0721a {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f5675a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f5676b;

    public C0721a(java.lang.String workSpecId, java.lang.String prerequisiteId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prerequisiteId, "prerequisiteId");
        this.f5675a = workSpecId;
        this.f5676b = prerequisiteId;
    }

    public final java.lang.String a() {
        return this.f5676b;
    }

    public final java.lang.String b() {
        return this.f5675a;
    }
}
