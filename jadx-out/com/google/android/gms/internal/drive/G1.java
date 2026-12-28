package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
final class G1 extends com.google.android.gms.internal.drive.F1 {
    G1(int i9) {
        super(i9, null);
    }

    @Override // com.google.android.gms.internal.drive.F1
    public final void l() {
        if (!c()) {
            if (o() > 0) {
                android.support.v4.media.session.b.a(i(0).getKey());
                throw null;
            }
            java.util.Iterator it = p().iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(((java.util.Map.Entry) it.next()).getKey());
                throw null;
            }
        }
        super.l();
    }
}
