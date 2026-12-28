package b3;

import com.google.android.datatransport.TransportFactory;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class q implements TransportFactory {

    /* renamed from: a, reason: collision with root package name */
    private final Set f9047a;

    /* renamed from: b, reason: collision with root package name */
    private final p f9048b;

    /* renamed from: c, reason: collision with root package name */
    private final t f9049c;

    q(Set set, p pVar, t tVar) {
        this.f9047a = set;
        this.f9048b = pVar;
        this.f9049c = tVar;
    }

    @Override // com.google.android.datatransport.TransportFactory
    public Z2.i a(String str, Class cls, Z2.c cVar, Z2.h hVar) {
        if (this.f9047a.contains(cVar)) {
            return new s(this.f9048b, str, cVar, hVar, this.f9049c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, this.f9047a));
    }
}
