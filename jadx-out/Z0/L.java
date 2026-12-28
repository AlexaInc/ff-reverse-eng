package Z0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class L {
    public static final void a(V.a aVar, P0.O info, java.lang.String tag) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aVar, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(info, "info");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            aVar.accept(info);
        } catch (java.lang.Throwable th) {
            P0.AbstractC0581u.e().d(tag, "Exception handler threw an exception", th);
        }
    }
}
