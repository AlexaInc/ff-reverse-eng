package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1574s {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f18652a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.r f18653b;

    /* renamed from: c, reason: collision with root package name */
    private com.google.android.gms.internal.play_billing.r f18654c;

    /* synthetic */ C1574s(java.lang.String str, com.google.android.gms.internal.play_billing.AbstractC1578t abstractC1578t) {
        com.google.android.gms.internal.play_billing.r rVar = new com.google.android.gms.internal.play_billing.r();
        this.f18653b = rVar;
        this.f18654c = rVar;
        str.getClass();
        this.f18652a = str;
    }

    public final com.google.android.gms.internal.play_billing.C1574s a(java.lang.Object obj) {
        com.google.android.gms.internal.play_billing.r rVar = new com.google.android.gms.internal.play_billing.r();
        this.f18654c.f18647b = rVar;
        this.f18654c = rVar;
        rVar.f18646a = obj;
        return this;
    }

    public final java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(32);
        sb.append(this.f18652a);
        sb.append('{');
        com.google.android.gms.internal.play_billing.r rVar = this.f18653b.f18647b;
        java.lang.String str = "";
        while (rVar != null) {
            java.lang.Object obj = rVar.f18646a;
            sb.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                sb.append((java.lang.CharSequence) java.util.Arrays.deepToString(new java.lang.Object[]{obj}), 1, r3.length() - 1);
            }
            rVar = rVar.f18647b;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }
}
