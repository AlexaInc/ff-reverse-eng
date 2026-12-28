package S;

import android.util.Base64;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    private final String f2313a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2314b;

    /* renamed from: c, reason: collision with root package name */
    private final String f2315c;

    /* renamed from: d, reason: collision with root package name */
    private final List f2316d;

    /* renamed from: e, reason: collision with root package name */
    private final int f2317e = 0;

    /* renamed from: f, reason: collision with root package name */
    private final String f2318f;

    public j(String str, String str2, String str3, List list) {
        this.f2313a = (String) V.g.g(str);
        this.f2314b = (String) V.g.g(str2);
        this.f2315c = (String) V.g.g(str3);
        this.f2316d = (List) V.g.g(list);
        this.f2318f = a(str, str2, str3);
    }

    private String a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public List b() {
        return this.f2316d;
    }

    public int c() {
        return this.f2317e;
    }

    String d() {
        return this.f2318f;
    }

    public String e() {
        return this.f2313a;
    }

    public String f() {
        return this.f2314b;
    }

    public String g() {
        return this.f2315c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f2313a + ", mProviderPackage: " + this.f2314b + ", mQuery: " + this.f2315c + ", mCertificates:");
        for (int i5 = 0; i5 < this.f2316d.size(); i5++) {
            sb.append(" [");
            List list = (List) this.f2316d.get(i5);
            for (int i6 = 0; i6 < list.size(); i6++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list.get(i6), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f2317e);
        return sb.toString();
    }
}
