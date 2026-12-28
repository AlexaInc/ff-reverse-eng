package c2;

import S1.C0336e;
import android.os.Bundle;
import c2.e;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import n2.C2200A;
import n2.C2235w;
import n2.W;
import org.json.JSONArray;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f9345a = new d();

    /* renamed from: b, reason: collision with root package name */
    private static final String f9346b = e.class.getSimpleName();

    private d() {
    }

    public static final Bundle a(e.a aVar, String str, List list) {
        Intrinsics.checkNotNullParameter(aVar, "eventType");
        Intrinsics.checkNotNullParameter(str, "applicationId");
        Intrinsics.checkNotNullParameter(list, "appEvents");
        Bundle bundle = new Bundle();
        bundle.putString("event", aVar.toString());
        bundle.putString("app_id", str);
        if (e.a.f9351c == aVar) {
            JSONArray b5 = f9345a.b(list, str);
            if (b5.length() == 0) {
                return null;
            }
            bundle.putString("custom_events", b5.toString());
        }
        return bundle;
    }

    private final JSONArray b(List list, String str) {
        JSONArray jSONArray = new JSONArray();
        List<C0336e> o02 = CollectionsKt.o0(list);
        X1.a.d(o02);
        boolean c5 = c(str);
        for (C0336e c0336e : o02) {
            if (!c0336e.g()) {
                W.k0(f9346b, "Event with invalid checksum: " + c0336e);
            } else if (!c0336e.h() || (c0336e.h() && c5)) {
                jSONArray.put(c0336e.e());
            }
        }
        return jSONArray;
    }

    private final boolean c(String str) {
        C2235w o5 = C2200A.o(str, false);
        if (o5 != null) {
            return o5.o();
        }
        return false;
    }
}
