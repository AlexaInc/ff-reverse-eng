package x7;

/* renamed from: x7.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C3461c implements v7.InterfaceC3351c {

    /* renamed from: a, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final x7.C3461c f32765a = new x7.C3461c();

    private C3461c() {
    }

    @Override // v7.InterfaceC3351c
    public kotlin.coroutines.CoroutineContext getContext() {
        throw new java.lang.IllegalStateException("This continuation is already complete");
    }

    @Override // v7.InterfaceC3351c
    public void resumeWith(java.lang.Object obj) {
        throw new java.lang.IllegalStateException("This continuation is already complete");
    }

    public java.lang.String toString() {
        return "This continuation is already complete";
    }
}
