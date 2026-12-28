package Q7;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract /* synthetic */ class l {
    public static final void a(Q7.t tVar, java.lang.Throwable th) {
        if (th != null) {
            r0 = th instanceof java.util.concurrent.CancellationException ? (java.util.concurrent.CancellationException) th : null;
            if (r0 == null) {
                r0 = O7.AbstractC0529g0.a("Channel was consumed, consumer had failed", th);
            }
        }
        tVar.c(r0);
    }
}
