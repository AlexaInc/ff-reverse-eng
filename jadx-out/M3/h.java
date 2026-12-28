package M3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class h extends L3.c {
    public h(java.lang.String str, java.util.Collection collection, java.util.Collection collection2, int i9) {
        super(str, collection, collection2, i9);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // L3.b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public java.util.Collection b(android.os.Bundle bundle) {
        return bundle.getParcelableArrayList(getName());
    }
}
