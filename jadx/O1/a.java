package O1;

import N1.b;
import P1.d;
import P1.e;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.sdk.open.tiktok.base.c;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a implements G1.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f1779a;

    /* renamed from: b, reason: collision with root package name */
    private final c[] f1780b;

    /* renamed from: c, reason: collision with root package name */
    private final c[] f1781c;

    /* renamed from: d, reason: collision with root package name */
    private Map f1782d;

    /* renamed from: e, reason: collision with root package name */
    private e f1783e;

    /* renamed from: f, reason: collision with root package name */
    private H1.a f1784f;

    public a(Context context, H1.a aVar, e eVar) {
        HashMap hashMap = new HashMap(2);
        this.f1782d = hashMap;
        this.f1779a = context;
        this.f1783e = eVar;
        this.f1784f = aVar;
        hashMap.put(1, new I1.a());
        this.f1782d.put(2, new d());
        this.f1780b = new c[]{new N1.a(context), new b(context)};
        this.f1781c = new c[]{new N1.a(context), new b(context)};
    }

    private c c(int i5) {
        int i6 = 0;
        if (i5 == 0) {
            c[] cVarArr = this.f1780b;
            int length = cVarArr.length;
            while (i6 < length) {
                c cVar = cVarArr[i6];
                if (cVar.c()) {
                    return cVar;
                }
                i6++;
            }
            return null;
        }
        if (i5 != 1) {
            return null;
        }
        c[] cVarArr2 = this.f1781c;
        int length2 = cVarArr2.length;
        while (i6 < length2) {
            c cVar2 = cVarArr2[i6];
            if (cVar2.a()) {
                return cVar2;
            }
            i6++;
        }
        return null;
    }

    @Override // G1.a
    public boolean a(Intent intent, L1.a aVar) {
        if (aVar == null) {
            return false;
        }
        if (intent == null) {
            aVar.c(intent);
            return false;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            aVar.c(intent);
            return false;
        }
        int i5 = extras.getInt("_bytedance_params_type");
        if (i5 == 0) {
            i5 = extras.getInt("_aweme_open_sdk_params_type");
        }
        return (i5 == 1 || i5 == 2) ? ((L1.b) this.f1782d.get(1)).a(i5, extras, aVar) : (i5 == 3 || i5 == 4) ? ((L1.b) this.f1782d.get(2)).a(i5, extras, aVar) : ((L1.b) this.f1782d.get(2)).a(i5, extras, aVar);
    }

    @Override // G1.a
    public boolean b(P1.b bVar) {
        if (bVar == null || !d()) {
            return false;
        }
        return this.f1783e.b("tiktokapi.TikTokEntryActivity", c(1).d(), "share.SystemShareActivity", bVar, c(1).b(), "opensdk-oversea-external", "0.2.1.0");
    }

    public boolean d() {
        return c(1) != null;
    }
}
