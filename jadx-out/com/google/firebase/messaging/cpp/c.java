package com.google.firebase.messaging.cpp;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.messaging.cpp.c f22405a = new com.google.firebase.messaging.cpp.c();

    public static com.google.firebase.messaging.cpp.c a() {
        return f22405a;
    }

    private static java.lang.String b(java.lang.String str) {
        return str != null ? str : "";
    }

    private static byte[] c(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.util.Map map, byte[] bArr, com.google.firebase.messaging.RemoteMessage.b bVar, boolean z9, java.lang.String str6, java.lang.String str7, int i9, int i10, long j9, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        Y5.a aVar = new Y5.a(0);
        int m9 = aVar.m(b(str));
        int m10 = aVar.m(b(str2));
        int m11 = aVar.m(b(str3));
        int m12 = aVar.m(b(str4));
        int m13 = aVar.m(b(str5));
        int m14 = aVar.m(b(str6));
        int m15 = aVar.m(b(str7));
        int m16 = aVar.m(d(i9));
        int m17 = aVar.m(d(i10));
        if (map != null) {
            int[] iArr = new int[map.size()];
            int i27 = 0;
            for (java.util.Map.Entry entry : map.entrySet()) {
                iArr[i27] = com.google.firebase.messaging.cpp.a.c(aVar, aVar.m((java.lang.CharSequence) entry.getKey()), aVar.m((java.lang.CharSequence) entry.getValue()));
                i27++;
            }
            i12 = com.google.firebase.messaging.cpp.e.p(aVar, iArr);
        } else {
            i12 = 0;
        }
        int l9 = bArr != null ? aVar.l(bArr) : 0;
        if (bVar != null) {
            int m18 = aVar.m(b(bVar.l()));
            int m19 = aVar.m(b(bVar.a()));
            int m20 = aVar.m(b(bVar.g()));
            int m21 = aVar.m(b(bVar.j()));
            i19 = m14;
            int m22 = aVar.m("");
            i23 = l9;
            int m23 = aVar.m(b(bVar.k()));
            i13 = i12;
            int m24 = aVar.m(b(bVar.f()));
            i20 = m15;
            int m25 = aVar.m(b(bVar.e()));
            i18 = m13;
            int m26 = aVar.m(b(bVar.d()));
            i22 = m17;
            int m27 = aVar.m(b(bVar.c()));
            i21 = m16;
            java.lang.String[] b9 = bVar.b();
            if (b9 != null) {
                i17 = m12;
                int[] iArr2 = new int[b9.length];
                i16 = m11;
                int length = b9.length;
                int i28 = 0;
                int i29 = 0;
                while (i28 < length) {
                    iArr2[i29] = aVar.m(b9[i28]);
                    i28++;
                    length = length;
                    i29++;
                }
                i25 = com.google.firebase.messaging.cpp.f.n(aVar, iArr2);
            } else {
                i16 = m11;
                i17 = m12;
                i25 = 0;
            }
            int m28 = aVar.m(b(bVar.n()));
            java.lang.String[] m29 = bVar.m();
            if (m29 != null) {
                i15 = m10;
                int[] iArr3 = new int[m29.length];
                i14 = m9;
                int length2 = m29.length;
                int i30 = 0;
                int i31 = 0;
                while (i30 < length2) {
                    iArr3[i31] = aVar.m(m29[i30]);
                    i30++;
                    length2 = length2;
                    i31++;
                }
                i26 = com.google.firebase.messaging.cpp.f.o(aVar, iArr3);
            } else {
                i14 = m9;
                i15 = m10;
                i26 = 0;
            }
            com.google.firebase.messaging.cpp.f.q(aVar);
            com.google.firebase.messaging.cpp.f.k(aVar, m18);
            com.google.firebase.messaging.cpp.f.c(aVar, m19);
            com.google.firebase.messaging.cpp.f.h(aVar, m20);
            com.google.firebase.messaging.cpp.f.i(aVar, m21);
            com.google.firebase.messaging.cpp.f.b(aVar, m22);
            com.google.firebase.messaging.cpp.f.j(aVar, m23);
            com.google.firebase.messaging.cpp.f.g(aVar, m24);
            com.google.firebase.messaging.cpp.f.f(aVar, m25);
            com.google.firebase.messaging.cpp.f.a(aVar, m26);
            com.google.firebase.messaging.cpp.f.e(aVar, m27);
            com.google.firebase.messaging.cpp.f.d(aVar, i25);
            com.google.firebase.messaging.cpp.f.m(aVar, m28);
            com.google.firebase.messaging.cpp.f.l(aVar, i26);
            i24 = com.google.firebase.messaging.cpp.f.p(aVar);
        } else {
            i13 = i12;
            i14 = m9;
            i15 = m10;
            i16 = m11;
            i17 = m12;
            i18 = m13;
            i19 = m14;
            i20 = m15;
            i21 = m16;
            i22 = m17;
            i23 = l9;
            i24 = 0;
        }
        com.google.firebase.messaging.cpp.e.r(aVar);
        com.google.firebase.messaging.cpp.e.d(aVar, i14);
        com.google.firebase.messaging.cpp.e.o(aVar, i15);
        com.google.firebase.messaging.cpp.e.f(aVar, i16);
        com.google.firebase.messaging.cpp.e.g(aVar, i17);
        com.google.firebase.messaging.cpp.e.k(aVar, i21);
        com.google.firebase.messaging.cpp.e.j(aVar, i22);
        com.google.firebase.messaging.cpp.e.m(aVar, j9);
        com.google.firebase.messaging.cpp.e.n(aVar, i11);
        com.google.firebase.messaging.cpp.e.c(aVar, i18);
        com.google.firebase.messaging.cpp.e.a(aVar, i20);
        if (map != null) {
            com.google.firebase.messaging.cpp.e.b(aVar, i13);
        }
        if (bArr != null) {
            com.google.firebase.messaging.cpp.e.l(aVar, i23);
        }
        if (bVar != null) {
            com.google.firebase.messaging.cpp.e.h(aVar, i24);
        }
        com.google.firebase.messaging.cpp.e.i(aVar, z9);
        com.google.firebase.messaging.cpp.e.e(aVar, i19);
        int q9 = com.google.firebase.messaging.cpp.e.q(aVar);
        com.google.firebase.messaging.cpp.d.d(aVar);
        com.google.firebase.messaging.cpp.d.b(aVar, (byte) 1);
        com.google.firebase.messaging.cpp.d.a(aVar, q9);
        aVar.p(com.google.firebase.messaging.cpp.d.c(aVar));
        return aVar.C();
    }

    private static java.lang.String d(int i9) {
        return i9 != 1 ? i9 != 2 ? "" : "normal" : "high";
    }

    public void e(android.content.Context context, com.google.firebase.messaging.RemoteMessage remoteMessage, boolean z9, android.net.Uri uri) {
        java.lang.String K22 = remoteMessage.K2();
        java.lang.String T22 = remoteMessage.T2();
        java.lang.String L22 = remoteMessage.L2();
        java.lang.String N22 = remoteMessage.N2();
        java.util.Map J22 = remoteMessage.J2();
        byte[] R22 = remoteMessage.R2();
        com.google.firebase.messaging.RemoteMessage.b O22 = remoteMessage.O2();
        java.lang.String I22 = remoteMessage.I2();
        int Q22 = remoteMessage.Q2();
        int P22 = remoteMessage.P2();
        long S22 = remoteMessage.S2();
        int U22 = remoteMessage.U2();
        android.net.Uri h9 = (uri != null || O22 == null) ? uri : O22.h();
        java.lang.String uri2 = h9 != null ? h9.toString() : null;
        com.google.firebase.messaging.cpp.b.a("FIREBASE_MESSAGE_WRITER", java.lang.String.format("onMessageReceived from=%s message_id=%s, data=%s, notification=%s", K22, L22, J22 == null ? "(null)" : J22.toString(), O22 != null ? O22.toString() : "(null)"));
        g(context, K22, T22, L22, N22, null, J22, R22, O22, z9, uri2, I22, Q22, P22, S22, U22);
    }

    void f(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        g(context, null, null, str, str2, null, null, null, null, false, null, null, 0, 0, 0L, 0);
    }

    void g(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.util.Map map, byte[] bArr, com.google.firebase.messaging.RemoteMessage.b bVar, boolean z9, java.lang.String str6, java.lang.String str7, int i9, int i10, long j9, int i11) {
        byte[] c9 = c(str, str2, str3, str4, str5, map, bArr, bVar, z9, str6, str7, i9, i10, j9, i11);
        java.nio.ByteBuffer allocate = java.nio.ByteBuffer.allocate(4);
        allocate.order(java.nio.ByteOrder.LITTLE_ENDIAN);
        allocate.putInt(c9.length);
        java.nio.channels.FileLock fileLock = null;
        try {
            try {
                try {
                    fileLock = context.openFileOutput("FIREBASE_CLOUD_MESSAGING_LOCKFILE", 0).getChannel().lock();
                    java.io.FileOutputStream openFileOutput = context.openFileOutput("FIREBASE_CLOUD_MESSAGING_LOCAL_STORAGE", org.webrtc.PeerConnection.PORTALLOCATOR_ENABLE_ANY_ADDRESS_PORTS);
                    openFileOutput.write(allocate.array());
                    openFileOutput.write(c9);
                    openFileOutput.close();
                    if (fileLock != null) {
                        fileLock.release();
                    }
                } catch (java.lang.Exception e9) {
                    e9.printStackTrace();
                }
            } catch (java.lang.Exception e10) {
                e10.printStackTrace();
                if (fileLock != null) {
                    fileLock.release();
                }
            }
        } finally {
        }
    }
}
