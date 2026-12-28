package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.r0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1239r0 implements java.util.Comparator {
    C1239r0() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(java.lang.Object obj, java.lang.Object obj2) {
        int b9;
        int b10;
        com.google.android.gms.internal.drive.AbstractC1234p0 abstractC1234p0 = (com.google.android.gms.internal.drive.AbstractC1234p0) obj;
        com.google.android.gms.internal.drive.AbstractC1234p0 abstractC1234p02 = (com.google.android.gms.internal.drive.AbstractC1234p0) obj2;
        com.google.android.gms.internal.drive.InterfaceC1254w0 interfaceC1254w0 = (com.google.android.gms.internal.drive.InterfaceC1254w0) abstractC1234p0.iterator();
        com.google.android.gms.internal.drive.InterfaceC1254w0 interfaceC1254w02 = (com.google.android.gms.internal.drive.InterfaceC1254w0) abstractC1234p02.iterator();
        while (interfaceC1254w0.hasNext() && interfaceC1254w02.hasNext()) {
            b9 = com.google.android.gms.internal.drive.AbstractC1234p0.b(interfaceC1254w0.nextByte());
            b10 = com.google.android.gms.internal.drive.AbstractC1234p0.b(interfaceC1254w02.nextByte());
            int compare = java.lang.Integer.compare(b9, b10);
            if (compare != 0) {
                return compare;
            }
        }
        return java.lang.Integer.compare(abstractC1234p0.size(), abstractC1234p02.size());
    }
}
