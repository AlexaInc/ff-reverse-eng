package O1;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a implements G1.a {

    /* renamed from: a, reason: collision with root package name */
    private android.content.Context f3004a;

    /* renamed from: b, reason: collision with root package name */
    private final com.bytedance.sdk.open.tiktok.base.c[] f3005b;

    /* renamed from: c, reason: collision with root package name */
    private final com.bytedance.sdk.open.tiktok.base.c[] f3006c;

    /* renamed from: d, reason: collision with root package name */
    private java.util.Map f3007d;

    /* renamed from: e, reason: collision with root package name */
    private P1.e f3008e;

    /* renamed from: f, reason: collision with root package name */
    private H1.a f3009f;

    public a(android.content.Context context, H1.a aVar, P1.e eVar) {
        java.util.HashMap hashMap = new java.util.HashMap(2);
        this.f3007d = hashMap;
        this.f3004a = context;
        this.f3008e = eVar;
        this.f3009f = aVar;
        hashMap.put(1, new I1.a());
        this.f3007d.put(2, new P1.d());
        this.f3005b = new com.bytedance.sdk.open.tiktok.base.c[]{new N1.a(context), new N1.b(context)};
        this.f3006c = new com.bytedance.sdk.open.tiktok.base.c[]{new N1.a(context), new N1.b(context)};
    }

    private com.bytedance.sdk.open.tiktok.base.c c(int i9) {
        int i10 = 0;
        if (i9 == 0) {
            com.bytedance.sdk.open.tiktok.base.c[] cVarArr = this.f3005b;
            int length = cVarArr.length;
            while (i10 < length) {
                com.bytedance.sdk.open.tiktok.base.c cVar = cVarArr[i10];
                if (cVar.c()) {
                    return cVar;
                }
                i10++;
            }
            return null;
        }
        if (i9 != 1) {
            return null;
        }
        com.bytedance.sdk.open.tiktok.base.c[] cVarArr2 = this.f3006c;
        int length2 = cVarArr2.length;
        while (i10 < length2) {
            com.bytedance.sdk.open.tiktok.base.c cVar2 = cVarArr2[i10];
            if (cVar2.a()) {
                return cVar2;
            }
            i10++;
        }
        return null;
    }

    @Override // G1.a
    public boolean a(android.content.Intent intent, L1.a aVar) {
        if (aVar == null) {
            return false;
        }
        if (intent == null) {
            aVar.c(intent);
            return false;
        }
        android.os.Bundle extras = intent.getExtras();
        if (extras == null) {
            aVar.c(intent);
            return false;
        }
        int i9 = extras.getInt("_bytedance_params_type");
        if (i9 == 0) {
            i9 = extras.getInt("_aweme_open_sdk_params_type");
        }
        return (i9 == 1 || i9 == 2) ? ((L1.b) this.f3007d.get(1)).a(i9, extras, aVar) : (i9 == 3 || i9 == 4) ? ((L1.b) this.f3007d.get(2)).a(i9, extras, aVar) : ((L1.b) this.f3007d.get(2)).a(i9, extras, aVar);
    }

    @Override // G1.a
    public boolean b(P1.b bVar) {
        if (bVar == null || !d()) {
            return false;
        }
        return this.f3008e.b("tiktokapi.TikTokEntryActivity", c(1).d(), "share.SystemShareActivity", bVar, c(1).b(), "opensdk-oversea-external", "0.2.1.0");
    }

    public boolean d() {
        return c(1) != null;
    }
}
