package j$.time.format;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final j$.time.temporal.TemporalAccessor f25154a;

    /* renamed from: b, reason: collision with root package name */
    public final j$.time.format.DateTimeFormatter f25155b;

    /* renamed from: c, reason: collision with root package name */
    public int f25156c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [j$.time.chrono.m, java.lang.Object] */
    public y(j$.time.temporal.TemporalAccessor temporalAccessor, j$.time.format.DateTimeFormatter dateTimeFormatter) {
        j$.time.chrono.t tVar = dateTimeFormatter.f25073e;
        if (tVar != null) {
            ?? r12 = (j$.time.chrono.m) temporalAccessor.o(j$.time.temporal.r.f25216b);
            j$.time.x xVar = (j$.time.x) temporalAccessor.o(j$.time.temporal.r.f25215a);
            j$.time.chrono.InterfaceC2118b interfaceC2118b = null;
            tVar = j$.util.Objects.equals(tVar, r12) ? null : tVar;
            j$.util.Objects.equals(null, xVar);
            if (tVar != null) {
                j$.time.chrono.t tVar2 = tVar != null ? tVar : r12;
                if (tVar != null) {
                    if (temporalAccessor.f(j$.time.temporal.a.EPOCH_DAY)) {
                        interfaceC2118b = tVar2.q(temporalAccessor);
                    } else if (tVar != j$.time.chrono.t.f25033c || r12 != 0) {
                        for (j$.time.temporal.a aVar : j$.time.temporal.a.values()) {
                            if (aVar.A() && temporalAccessor.f(aVar)) {
                                throw new j$.time.b("Unable to apply override chronology '" + tVar + "' because the temporal object being formatted contains date fields but does not represent a whole date: " + temporalAccessor);
                            }
                        }
                    }
                }
                temporalAccessor = new j$.time.format.x(interfaceC2118b, temporalAccessor, tVar2, xVar);
            }
        }
        this.f25154a = temporalAccessor;
        this.f25155b = dateTimeFormatter;
    }

    public final java.lang.Object b(j$.time.z zVar) {
        j$.time.temporal.TemporalAccessor temporalAccessor = this.f25154a;
        java.lang.Object o9 = temporalAccessor.o(zVar);
        if (o9 != null || this.f25156c != 0) {
            return o9;
        }
        throw new j$.time.b("Unable to extract " + zVar + " from temporal " + temporalAccessor);
    }

    public final java.lang.Long a(j$.time.temporal.q qVar) {
        int i9 = this.f25156c;
        j$.time.temporal.TemporalAccessor temporalAccessor = this.f25154a;
        if (i9 <= 0 || temporalAccessor.f(qVar)) {
            return java.lang.Long.valueOf(temporalAccessor.w(qVar));
        }
        return null;
    }

    public final java.lang.String toString() {
        return this.f25154a.toString();
    }
}
