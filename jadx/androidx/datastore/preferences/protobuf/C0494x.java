package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.x, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class C0494x implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    private Iterator f6735a;

    public C0494x(Iterator it) {
        this.f6735a = it;
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        Map.Entry entry = (Map.Entry) this.f6735a.next();
        entry.getValue();
        return entry;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f6735a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f6735a.remove();
    }
}
