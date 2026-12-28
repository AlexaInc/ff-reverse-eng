package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC0491u;
import java.util.List;

/* renamed from: androidx.datastore.preferences.protobuf.z, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0496z implements InterfaceC0495y {
    C0496z() {
    }

    static AbstractC0491u.b d(Object obj, long j5) {
        return (AbstractC0491u.b) i0.z(obj, j5);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0495y
    public void a(Object obj, Object obj2, long j5) {
        AbstractC0491u.b d5 = d(obj, j5);
        AbstractC0491u.b d6 = d(obj2, j5);
        int size = d5.size();
        int size2 = d6.size();
        if (size > 0 && size2 > 0) {
            if (!d5.isModifiable()) {
                d5 = d5.mutableCopyWithCapacity(size2 + size);
            }
            d5.addAll(d6);
        }
        if (size > 0) {
            d6 = d5;
        }
        i0.O(obj, j5, d6);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0495y
    public void b(Object obj, long j5) {
        d(obj, j5).makeImmutable();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0495y
    public List c(Object obj, long j5) {
        AbstractC0491u.b d5 = d(obj, j5);
        if (d5.isModifiable()) {
            return d5;
        }
        int size = d5.size();
        AbstractC0491u.b mutableCopyWithCapacity = d5.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
        i0.O(obj, j5, mutableCopyWithCapacity);
        return mutableCopyWithCapacity;
    }
}
