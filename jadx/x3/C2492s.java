package x3;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Map;
import w3.AbstractC2442e;

/* renamed from: x3.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2492s implements AbstractC2442e.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ BasePendingResult f23997a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C2494u f23998b;

    C2492s(C2494u c2494u, BasePendingResult basePendingResult) {
        this.f23997a = basePendingResult;
        this.f23998b = c2494u;
    }

    @Override // w3.AbstractC2442e.a
    public final void a(Status status) {
        Map map;
        map = this.f23998b.f24001a;
        map.remove(this.f23997a);
    }
}
