package M6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {
    public final java.lang.Object execute(@org.jetbrains.annotations.NotNull H6.p manager) throws java.lang.InterruptedException, java.io.IOException, K6.f {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manager, "manager");
        return onExecute(manager);
    }

    protected abstract java.lang.Object onExecute(H6.p pVar);
}
