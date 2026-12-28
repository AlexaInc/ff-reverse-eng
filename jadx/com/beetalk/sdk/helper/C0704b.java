package com.beetalk.sdk.helper;

import android.app.Activity;
import com.beetalk.sdk.helper.C0705c;

/* renamed from: com.beetalk.sdk.helper.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0704b extends c1.f {

    /* renamed from: g, reason: collision with root package name */
    private C0705c.a f10276g;

    public C0704b(Activity activity) {
        this.f10276g = C0705c.a(activity, new C0705c.b() { // from class: com.beetalk.sdk.helper.a
            @Override // com.beetalk.sdk.helper.C0705c.b
            public final void a() {
                C0704b.this.a();
            }
        });
    }

    public static C0704b i(Activity activity) {
        return new C0704b(activity);
    }

    public void j() {
        C0705c.a aVar = this.f10276g;
        if (aVar != null) {
            aVar.a();
            this.f10276g = null;
        }
    }
}
