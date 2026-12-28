package z2;

/* renamed from: z2.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3499c {
    public static void a(com.facebook.share.model.GameRequestContent gameRequestContent) {
        n2.X.m(gameRequestContent.o(), "message");
        if ((gameRequestContent.p() != null) ^ (gameRequestContent.i() == com.facebook.share.model.GameRequestContent.a.f14549b || gameRequestContent.i() == com.facebook.share.model.GameRequestContent.a.f14548a)) {
            throw new java.lang.IllegalArgumentException("Object id should be provided if and only if action type is send or askfor");
        }
        int i9 = gameRequestContent.q() != null ? 1 : 0;
        if (gameRequestContent.r() != null) {
            i9++;
        }
        if (gameRequestContent.n() != null) {
            i9++;
        }
        if (i9 > 1) {
            throw new java.lang.IllegalArgumentException("Parameters to, filters and suggestions are mutually exclusive");
        }
    }
}
