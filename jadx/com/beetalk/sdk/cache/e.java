package com.beetalk.sdk.cache;

import android.content.Context;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.networking.model.ChannelsReq;
import com.beetalk.sdk.networking.model.ChannelsResp;
import com.beetalk.sdk.networking.service.E;
import com.garena.pay.android.p;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class e {

    /* renamed from: d, reason: collision with root package name */
    private static volatile e f10169d;

    /* renamed from: a, reason: collision with root package name */
    private String f10170a;

    /* renamed from: b, reason: collision with root package name */
    private ChannelsResp f10171b;

    /* renamed from: c, reason: collision with root package name */
    private long f10172c = 0;

    class a implements c1.g {
        a() {
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChannelsResp a(c1.i iVar) {
            if (iVar.z() || iVar.v() == null) {
                e.this.c();
                return null;
            }
            ChannelsResp channelsResp = (ChannelsResp) iVar.v();
            if (channelsResp.b() != com.garena.pay.android.l.SUCCESS.b().intValue()) {
                e.this.c();
                return channelsResp;
            }
            if (channelsResp.j() == null || channelsResp.j().isEmpty()) {
                e.this.c();
                return null;
            }
            e.this.f10171b = channelsResp;
            e.this.f10172c = System.currentTimeMillis();
            return channelsResp;
        }
    }

    public static e d() {
        if (f10169d == null) {
            synchronized (e.class) {
                try {
                    if (f10169d == null) {
                        f10169d = new e();
                    }
                } finally {
                }
            }
        }
        return f10169d;
    }

    public void c() {
        this.f10172c = 0L;
        this.f10171b = null;
        this.f10170a = null;
    }

    public c1.i e(Context context, boolean z5, p pVar) {
        if (C0755s.w() == null || X.N() == null) {
            c();
            return c1.i.t(null);
        }
        Map a5 = ChannelsReq.a(context, pVar);
        String str = new JSONObject(a5).toString() + pVar.c().m();
        if (z5 || this.f10171b == null || System.currentTimeMillis() - this.f10172c > 60000 || !V.b.a(this.f10170a, str)) {
            this.f10170a = str;
            return E.z(context, pVar, a5).l(new a(), c1.i.f9285k);
        }
        C0713k.a("Cache hit: " + this.f10170a, new Object[0]);
        return c1.i.t(this.f10171b);
    }
}
