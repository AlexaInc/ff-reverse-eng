package v1;

import android.app.Activity;
import android.content.Intent;
import c1.i;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.helper.t;
import com.beetalk.sdk.networking.service.I;
import com.beetalk.sdk.plugin.c;
import com.garena.pay.android.l;
import java.util.concurrent.Callable;
import k1.b;
import org.json.JSONObject;

/* renamed from: v1.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2424b extends com.beetalk.sdk.plugin.a<Void, b.i> {
    public static /* synthetic */ Object k(C2424b c2424b, Activity activity) {
        c2424b.getClass();
        JSONObject a5 = I.a();
        b.i iVar = new b.i();
        iVar.f19599c = l.UNKNOWN_ERROR.b().intValue();
        iVar.f19598b = C0755s.w().D().intValue();
        C0713k.i("UserInfoPlugin: Received response from server %s", a5);
        l c5 = t.c(a5);
        if (c5 != null) {
            iVar.f19599c = c5.b().intValue();
        } else {
            try {
                iVar.f19599c = l.SUCCESS.b().intValue();
                iVar.f19598b = a5.optInt("platform");
                b.h hVar = new b.h();
                hVar.a(a5);
                iVar.f19597a = hVar;
            } catch (Exception e5) {
                C0713k.b(e5);
                iVar.f19599c = l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue();
            }
        }
        c.k().o(iVar, activity, c2424b.d());
        return null;
    }

    @Override // com.beetalk.sdk.plugin.a
    public boolean a() {
        return false;
    }

    @Override // com.beetalk.sdk.plugin.a
    public String d() {
        return "msdk.user.info.get";
    }

    @Override // com.beetalk.sdk.plugin.a
    public Integer e() {
        return 2878;
    }

    @Override // com.beetalk.sdk.plugin.a
    public boolean f(Activity activity, int i5, Intent intent) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.beetalk.sdk.plugin.a
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public void b(final Activity activity, Void r22) {
        i.f(new Callable() { // from class: v1.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C2424b.k(C2424b.this, activity);
            }
        });
    }
}
