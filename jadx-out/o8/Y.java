package o8;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class Y extends o8.C3063c {

    /* renamed from: o, reason: collision with root package name */
    private final java.net.Socket f29929o;

    public Y(java.net.Socket socket) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(socket, "socket");
        this.f29929o = socket;
    }

    @Override // o8.C3063c
    protected void B() {
        java.util.logging.Logger logger;
        java.util.logging.Logger logger2;
        try {
            this.f29929o.close();
        } catch (java.lang.AssertionError e9) {
            if (!o8.K.e(e9)) {
                throw e9;
            }
            logger2 = o8.L.f29897a;
            logger2.log(java.util.logging.Level.WARNING, "Failed to close timed out socket " + this.f29929o, (java.lang.Throwable) e9);
        } catch (java.lang.Exception e10) {
            logger = o8.L.f29897a;
            logger.log(java.util.logging.Level.WARNING, "Failed to close timed out socket " + this.f29929o, (java.lang.Throwable) e10);
        }
    }

    @Override // o8.C3063c
    protected java.io.IOException x(java.io.IOException iOException) {
        java.net.SocketTimeoutException socketTimeoutException = new java.net.SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
