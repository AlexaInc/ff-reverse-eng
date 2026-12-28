package M3;

import android.os.Bundle;
import java.util.Collection;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class h extends L3.c {
    public h(String str, Collection collection, Collection collection2, int i5) {
        super(str, collection, collection2, i5);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // L3.b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Collection b(Bundle bundle) {
        return bundle.getParcelableArrayList(getName());
    }
}
