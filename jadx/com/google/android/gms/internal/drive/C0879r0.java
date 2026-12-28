package com.google.android.gms.internal.drive;

import java.util.Comparator;

/* renamed from: com.google.android.gms.internal.drive.r0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0879r0 implements Comparator {
    C0879r0() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        int b5;
        int b6;
        AbstractC0874p0 abstractC0874p0 = (AbstractC0874p0) obj;
        AbstractC0874p0 abstractC0874p02 = (AbstractC0874p0) obj2;
        InterfaceC0894w0 interfaceC0894w0 = (InterfaceC0894w0) abstractC0874p0.iterator();
        InterfaceC0894w0 interfaceC0894w02 = (InterfaceC0894w0) abstractC0874p02.iterator();
        while (interfaceC0894w0.hasNext() && interfaceC0894w02.hasNext()) {
            b5 = AbstractC0874p0.b(interfaceC0894w0.nextByte());
            b6 = AbstractC0874p0.b(interfaceC0894w02.nextByte());
            int compare = Integer.compare(b5, b6);
            if (compare != 0) {
                return compare;
            }
        }
        return Integer.compare(abstractC0874p0.size(), abstractC0874p02.size());
    }
}
