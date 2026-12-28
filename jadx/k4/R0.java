package k4;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class R0 implements H5.b {

    /* renamed from: d, reason: collision with root package name */
    private static final G5.d f20218d = new G5.d() { // from class: k4.Q0
        public final void a(Object obj, Object obj2) {
            int i5 = R0.f20219e;
            throw new G5.b("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f20219e = 0;

    /* renamed from: a, reason: collision with root package name */
    private final Map f20220a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map f20221b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final G5.d f20222c = f20218d;

    public final /* bridge */ /* synthetic */ H5.b a(Class cls, G5.d dVar) {
        this.f20220a.put(cls, dVar);
        this.f20221b.remove(cls);
        return this;
    }

    public final S0 b() {
        return new S0(new HashMap(this.f20220a), new HashMap(this.f20221b), this.f20222c);
    }
}
