package k1;

import com.garena.pay.android.l;
import com.garena.pay.android.p;
import java.io.Serializable;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class e implements Serializable {
    private static final long serialVersionUID = 7257503697027410888L;

    /* renamed from: a, reason: collision with root package name */
    private final p f19601a;

    /* renamed from: b, reason: collision with root package name */
    private final a f19602b;

    /* renamed from: c, reason: collision with root package name */
    private final String f19603c;

    /* renamed from: d, reason: collision with root package name */
    private final Integer f19604d;

    /* renamed from: e, reason: collision with root package name */
    private final Map f19605e;

    public enum a {
        SUCCESS(0),
        CANCEL(1),
        ERROR(2);


        /* renamed from: a, reason: collision with root package name */
        private final Integer f19610a;

        a(Integer num) {
            this.f19610a = num;
        }

        public Integer b() {
            return this.f19610a;
        }
    }

    public e(p pVar, a aVar, String str, Integer num, Map<String, String> map) {
        this.f19601a = pVar;
        this.f19602b = aVar;
        this.f19603c = str;
        this.f19604d = num;
        this.f19605e = map;
    }

    public static e a(p pVar, String str) {
        return new e(pVar, a.CANCEL, str, l.ERROR.b(), null);
    }

    public static e b(p pVar, l lVar, String str) {
        return new e(pVar, a.ERROR, str, lVar.b(), null);
    }

    public static e c(p pVar, l lVar, String str, Map map) {
        return new e(pVar, a.ERROR, str, lVar.b(), map);
    }

    public static e d(p pVar, Map map) {
        return new e(pVar, a.SUCCESS, null, null, map);
    }

    public static boolean i(a aVar) {
        return aVar != a.SUCCESS;
    }

    public Map e() {
        return this.f19605e;
    }

    public Integer f() {
        return this.f19604d;
    }

    public String g() {
        return this.f19603c;
    }

    public a h() {
        return this.f19602b;
    }
}
