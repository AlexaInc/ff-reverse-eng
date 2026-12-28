package Q0;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class T extends D0.b {

    /* renamed from: c, reason: collision with root package name */
    private final Context f2004c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(Context context) {
        super(9, 10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f2004c = context;
    }

    @Override // D0.b
    public void a(G0.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "db");
        gVar.J("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        Z0.A.c(this.f2004c, gVar);
        Z0.n.c(this.f2004c, gVar);
    }
}
