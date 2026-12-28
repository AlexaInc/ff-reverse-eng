package k4;

import java.util.AbstractSet;
import java.util.Collection;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class B0 extends AbstractSet {
    B0() {
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        return C0.c(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        collection.getClass();
        return super.retainAll(collection);
    }
}
