package z2;

import com.facebook.share.model.GameRequestContent;
import n2.X;

/* renamed from: z2.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2526c {
    public static void a(GameRequestContent gameRequestContent) {
        X.m(gameRequestContent.o(), "message");
        if ((gameRequestContent.p() != null) ^ (gameRequestContent.i() == GameRequestContent.a.f11466b || gameRequestContent.i() == GameRequestContent.a.f11465a)) {
            throw new IllegalArgumentException("Object id should be provided if and only if action type is send or askfor");
        }
        int i5 = gameRequestContent.q() != null ? 1 : 0;
        if (gameRequestContent.r() != null) {
            i5++;
        }
        if (gameRequestContent.n() != null) {
            i5++;
        }
        if (i5 > 1) {
            throw new IllegalArgumentException("Parameters to, filters and suggestions are mutually exclusive");
        }
    }
}
