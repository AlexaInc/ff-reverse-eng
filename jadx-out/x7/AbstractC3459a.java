package x7;

/* renamed from: x7.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3459a implements v7.InterfaceC3351c, x7.InterfaceC3463e, java.io.Serializable {
    private final v7.InterfaceC3351c<java.lang.Object> completion;

    public AbstractC3459a(v7.InterfaceC3351c interfaceC3351c) {
        this.completion = interfaceC3351c;
    }

    @org.jetbrains.annotations.NotNull
    public v7.InterfaceC3351c<kotlin.Unit> create(java.lang.Object obj, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<?> completion) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(completion, "completion");
        throw new java.lang.UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public x7.InterfaceC3463e getCallerFrame() {
        v7.InterfaceC3351c<java.lang.Object> interfaceC3351c = this.completion;
        if (interfaceC3351c instanceof x7.InterfaceC3463e) {
            return (x7.InterfaceC3463e) interfaceC3351c;
        }
        return null;
    }

    public final v7.InterfaceC3351c<java.lang.Object> getCompletion() {
        return this.completion;
    }

    public java.lang.StackTraceElement getStackTraceElement() {
        return x7.g.d(this);
    }

    protected abstract java.lang.Object invokeSuspend(java.lang.Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // v7.InterfaceC3351c
    public final void resumeWith(@org.jetbrains.annotations.NotNull java.lang.Object obj) {
        java.lang.Object invokeSuspend;
        v7.InterfaceC3351c interfaceC3351c = this;
        while (true) {
            x7.h.b(interfaceC3351c);
            x7.AbstractC3459a abstractC3459a = (x7.AbstractC3459a) interfaceC3351c;
            v7.InterfaceC3351c interfaceC3351c2 = abstractC3459a.completion;
            kotlin.jvm.internal.Intrinsics.c(interfaceC3351c2);
            try {
                invokeSuspend = abstractC3459a.invokeSuspend(obj);
            } catch (java.lang.Throwable th) {
                s7.C3243p.a aVar = s7.C3243p.f30730b;
                obj = s7.C3243p.b(s7.AbstractC3244q.a(th));
            }
            if (invokeSuspend == w7.b.e()) {
                return;
            }
            obj = s7.C3243p.b(invokeSuspend);
            abstractC3459a.releaseIntercepted();
            if (!(interfaceC3351c2 instanceof x7.AbstractC3459a)) {
                interfaceC3351c2.resumeWith(obj);
                return;
            }
            interfaceC3351c = interfaceC3351c2;
        }
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Continuation at ");
        java.lang.Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    protected void releaseIntercepted() {
    }
}
