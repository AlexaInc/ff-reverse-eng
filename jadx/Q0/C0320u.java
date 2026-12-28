package Q0;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Q0.u, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0320u extends D0.b {

    /* renamed from: c, reason: collision with root package name */
    private final Context f2091c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0320u(Context context, int i5, int i6) {
        super(i5, i6);
        Intrinsics.checkNotNullParameter(context, "mContext");
        this.f2091c = context;
    }

    @Override // D0.b
    public void a(G0.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "db");
        if (this.f335b >= 10) {
            gVar.H0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
        } else {
            this.f2091c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
        }
    }
}
