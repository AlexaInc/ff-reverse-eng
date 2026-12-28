package w3;

import com.google.android.gms.common.api.Status;

/* renamed from: w3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2438a extends Exception {

    /* renamed from: a, reason: collision with root package name */
    protected final Status f23275a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2438a(com.google.android.gms.common.api.Status r6) {
        /*
            r5 = this;
            int r0 = r6.K2()
            java.lang.String r1 = r6.L2()
            if (r1 == 0) goto Lf
            java.lang.String r1 = r6.L2()
            goto L11
        Lf:
            java.lang.String r1 = ""
        L11:
            java.lang.String r2 = java.lang.String.valueOf(r0)
            int r2 = r2.length()
            java.lang.String r3 = java.lang.String.valueOf(r1)
            int r2 = r2 + 2
            int r3 = r3.length()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r2 = r2 + r3
            r4.<init>(r2)
            r4.append(r0)
            java.lang.String r0 = ": "
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = r4.toString()
            r5.<init>(r0)
            r5.f23275a = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w3.C2438a.<init>(com.google.android.gms.common.api.Status):void");
    }

    public Status a() {
        return this.f23275a;
    }

    public int b() {
        return this.f23275a.K2();
    }
}
