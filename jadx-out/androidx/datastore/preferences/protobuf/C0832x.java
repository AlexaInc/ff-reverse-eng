package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.x, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
class C0832x implements java.util.Iterator {

    /* renamed from: a, reason: collision with root package name */
    private java.util.Iterator f9701a;

    public C0832x(java.util.Iterator it) {
        this.f9701a = it;
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public java.util.Map.Entry next() {
        java.util.Map.Entry entry = (java.util.Map.Entry) this.f9701a.next();
        entry.getValue();
        return entry;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f9701a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f9701a.remove();
    }
}
