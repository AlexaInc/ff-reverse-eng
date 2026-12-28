package androidx.work;

import P0.AbstractC0299u;
import P0.M;
import android.content.Context;
import androidx.work.a;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class WorkManagerInitializer implements J0.a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f8672a = AbstractC0299u.i("WrkMgrInitializer");

    @Override // J0.a
    public List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // J0.a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public M b(Context context) {
        AbstractC0299u.e().a(f8672a, "Initializing WorkManager with default configuration.");
        M.f(context, new a.C0132a().a());
        return M.e(context);
    }
}
