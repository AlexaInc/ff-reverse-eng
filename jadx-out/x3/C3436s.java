package x3;

/* renamed from: x3.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C3436s implements w3.AbstractC3364e.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.common.api.internal.BasePendingResult f32262a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ x3.C3438u f32263b;

    C3436s(x3.C3438u c3438u, com.google.android.gms.common.api.internal.BasePendingResult basePendingResult) {
        this.f32262a = basePendingResult;
        this.f32263b = c3438u;
    }

    @Override // w3.AbstractC3364e.a
    public final void a(com.google.android.gms.common.api.Status status) {
        java.util.Map map;
        map = this.f32263b.f32266a;
        map.remove(this.f32262a);
    }
}
