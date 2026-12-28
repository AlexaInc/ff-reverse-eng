package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import r4.AbstractC2346v;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class W0 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f14531e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f14532f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ Context f14533g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ Bundle f14534h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ zzff f14535i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    W0(zzff zzffVar, String str, String str2, Context context, Bundle bundle) {
        super(zzffVar, true);
        this.f14531e = str;
        this.f14532f = str2;
        this.f14533g = context;
        this.f14534h = bundle;
        this.f14535i = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    public final void a() {
        boolean t5;
        String str;
        String str2;
        String str3;
        InterfaceC1111y0 interfaceC1111y0;
        InterfaceC1111y0 interfaceC1111y02;
        String str4;
        String str5;
        try {
            zzff zzffVar = this.f14535i;
            String str6 = this.f14531e;
            String str7 = this.f14532f;
            t5 = zzffVar.t(str6, str7);
            if (t5) {
                str5 = zzffVar.f14963a;
                str2 = str6;
                str3 = str7;
                str = str5;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            Context context = this.f14533g;
            AbstractC2546k.l(context);
            zzffVar.f14971i = zzffVar.y(context, true);
            interfaceC1111y0 = zzffVar.f14971i;
            if (interfaceC1111y0 == null) {
                str4 = zzffVar.f14963a;
                Log.w(str4, "Failed to connect to measurement client.");
                return;
            }
            int a5 = DynamiteModule.a(context, ModuleDescriptor.MODULE_ID);
            zzdh zzdhVar = new zzdh(119002L, Math.max(a5, r0), DynamiteModule.b(context, ModuleDescriptor.MODULE_ID) < a5, str, str2, str3, this.f14534h, AbstractC2346v.a(context));
            interfaceC1111y02 = zzffVar.f14971i;
            ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y02)).initialize(P3.b.M1(context), zzdhVar, this.f14878a);
        } catch (Exception e5) {
            this.f14535i.q(e5, true, false);
        }
    }
}
