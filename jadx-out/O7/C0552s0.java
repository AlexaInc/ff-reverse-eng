package O7;

/* renamed from: O7.s0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C0552s0 extends java.util.concurrent.CancellationException {

    /* renamed from: a, reason: collision with root package name */
    public final transient O7.InterfaceC0550r0 f3160a;

    public C0552s0(java.lang.String str, java.lang.Throwable th, O7.InterfaceC0550r0 interfaceC0550r0) {
        super(str);
        this.f3160a = interfaceC0550r0;
        if (th != null) {
            initCause(th);
        }
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof O7.C0552s0)) {
            return false;
        }
        O7.C0552s0 c0552s0 = (O7.C0552s0) obj;
        return kotlin.jvm.internal.Intrinsics.a(c0552s0.getMessage(), getMessage()) && kotlin.jvm.internal.Intrinsics.a(c0552s0.f3160a, this.f3160a) && kotlin.jvm.internal.Intrinsics.a(c0552s0.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public java.lang.Throwable fillInStackTrace() {
        setStackTrace(new java.lang.StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        java.lang.String message = getMessage();
        kotlin.jvm.internal.Intrinsics.c(message);
        int hashCode = ((message.hashCode() * 31) + this.f3160a.hashCode()) * 31;
        java.lang.Throwable cause = getCause();
        return hashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public java.lang.String toString() {
        return super.toString() + "; job=" + this.f3160a;
    }
}
