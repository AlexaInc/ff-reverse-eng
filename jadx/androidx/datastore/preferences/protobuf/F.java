package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class F implements E {
    F() {
    }

    private static int a(int i5, Object obj, Object obj2) {
        D d5 = (D) obj;
        C c5 = (C) obj2;
        int i6 = 0;
        if (d5.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : d5.entrySet()) {
            i6 += c5.a(i5, entry.getKey(), entry.getValue());
        }
        return i6;
    }

    private static D b(Object obj, Object obj2) {
        D d5 = (D) obj;
        D d6 = (D) obj2;
        if (!d6.isEmpty()) {
            if (!d5.p()) {
                d5 = d5.t();
            }
            d5.s(d6);
        }
        return d5;
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public Map forMapData(Object obj) {
        return (D) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public C.a forMapMetadata(Object obj) {
        return ((C) obj).c();
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public Map forMutableMapData(Object obj) {
        return (D) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public int getSerializedSize(int i5, Object obj, Object obj2) {
        return a(i5, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public boolean isImmutable(Object obj) {
        return !((D) obj).p();
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public Object mergeFrom(Object obj, Object obj2) {
        return b(obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public Object newMapField(Object obj) {
        return D.g().t();
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public Object toImmutable(Object obj) {
        ((D) obj).q();
        return obj;
    }
}
