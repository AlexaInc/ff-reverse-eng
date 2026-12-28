package com.beetalk.sdk.vk;

import G7.n;
import android.content.Context;
import androidx.lifecycle.E;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;
import com.vk.id.VKID;
import com.vk.id.internal.di.VKComponents;
import com.vk.id.logout.VKIDLogoutParams;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f10906a = new h();

    /* renamed from: b, reason: collision with root package name */
    private static final s7.i f10907b = s7.j.a(a.f10910b);

    /* renamed from: c, reason: collision with root package name */
    private static volatile boolean f10908c;

    /* renamed from: d, reason: collision with root package name */
    private static volatile boolean f10909d;

    @Metadata
    static final class a extends n implements Function0<VKComponents> {

        /* renamed from: b, reason: collision with root package name */
        public static final a f10910b = new a();

        a() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final VKComponents invoke() {
            return new VKComponents();
        }
    }

    private h() {
    }

    public static final String a() {
        String clientId = f10906a.b().getClientId();
        Intrinsics.checkNotNullExpressionValue(clientId, "getClientId(...)");
        return clientId;
    }

    private final VKComponents b() {
        return (VKComponents) f10907b.getValue();
    }

    public static final synchronized boolean c(Context context, boolean z5) {
        synchronized (h.class) {
            boolean z6 = true;
            if (z5) {
                try {
                    f10909d = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (f10908c) {
                return true;
            }
            if (context == null) {
                C0713k.c("VKID init failed: context is null", new Object[0]);
                return false;
            }
            try {
                String clientId = f10906a.b().getClientId();
                Intrinsics.c(clientId);
                if (clientId.length() == 0) {
                    C0713k.c("VKID init failed: VKIDClientID is empty", new Object[0]);
                    return false;
                }
                try {
                    H6.i.q(context);
                    d dVar = new d();
                    VKID.Companion.init(context, dVar.e(), dVar.a(), dVar.b(), dVar.c(), dVar.d());
                    f10908c = true;
                } catch (Exception e5) {
                    C0713k.b(e5);
                    z6 = false;
                }
                return z6;
            } catch (Exception e6) {
                C0713k.b(e6);
                return false;
            }
        }
    }

    public static final void d() {
        if (f10908c && f10909d) {
            Context M5 = X.M();
            Intrinsics.checkNotNullExpressionValue(M5, "getApplicationContext(...)");
            H6.i.q(M5);
            H6.i.s();
            f10906a.b().clearToken();
            VKID.Companion.getInstance().logout(new g(), E.f7254i.a(), new VKIDLogoutParams.Builder().build());
        }
    }
}
