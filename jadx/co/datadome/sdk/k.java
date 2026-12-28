package co.datadome.sdk;

import co.datadome.sdk.DataDomeSDK;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class k implements Z7.n {

    /* renamed from: c, reason: collision with root package name */
    private Z7.n f9435c;

    /* renamed from: d, reason: collision with root package name */
    private DataDomeSDK.Builder f9436d;

    /* renamed from: e, reason: collision with root package name */
    private String f9437e = "datadome";

    public k(Z7.n nVar, DataDomeSDK.Builder builder) {
        this.f9435c = nVar;
        this.f9436d = builder;
    }

    private List c(List list) {
        ArrayList arrayList = new ArrayList(list);
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            if (((Z7.m) arrayList.get(i5)).e().equals(this.f9437e)) {
                r.a("removing old DataDome cookie " + ((Z7.m) arrayList.get(i5)).h() + " from DataDomeCookieJar");
                arrayList.remove(i5);
                return arrayList;
            }
        }
        return arrayList;
    }

    public void a(Z7.v vVar, List list) {
        r.a("saveFromResponse cookies: " + list);
        this.f9435c.a(vVar, list);
    }

    public List b(Z7.v vVar) {
        List b5 = this.f9435c.b(vVar);
        Z7.m f5 = Z7.m.f(vVar, this.f9436d.y());
        if (f5 != null) {
            b5 = c(b5);
            b5.add(f5);
        }
        r.a("loadForRequest cookies: " + b5);
        return b5;
    }
}
