package j$.time.format;

/* renamed from: j$.time.format.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2128a extends j$.time.format.B {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j$.time.format.A f25085d;

    public C2128a(j$.time.format.A a9) {
        this.f25085d = a9;
    }

    @Override // j$.time.format.B
    public final java.lang.String b(j$.time.chrono.m mVar, j$.time.temporal.q qVar, long j9, j$.time.format.G g9, java.util.Locale locale) {
        return this.f25085d.a(j9, g9);
    }

    @Override // j$.time.format.B
    public final java.lang.String c(j$.time.temporal.q qVar, long j9, j$.time.format.G g9, java.util.Locale locale) {
        return this.f25085d.a(j9, g9);
    }

    @Override // j$.time.format.B
    public final java.util.Iterator d(j$.time.chrono.m mVar, j$.time.temporal.q qVar, j$.time.format.G g9, java.util.Locale locale) {
        java.util.List list = (java.util.List) this.f25085d.f25055b.get(g9);
        if (list != null) {
            return list.iterator();
        }
        return null;
    }

    @Override // j$.time.format.B
    public final java.util.Iterator e(j$.time.temporal.q qVar, j$.time.format.G g9, java.util.Locale locale) {
        java.util.List list = (java.util.List) this.f25085d.f25055b.get(g9);
        if (list != null) {
            return list.iterator();
        }
        return null;
    }
}
