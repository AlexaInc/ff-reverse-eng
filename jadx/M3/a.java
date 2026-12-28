package M3;

import android.os.Bundle;
import java.util.Collection;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a extends L3.b {
    public a(String str, int i5) {
        super(str, i5);
    }

    @Override // L3.b
    protected final /* synthetic */ Object b(Bundle bundle) {
        return Boolean.valueOf(bundle.getBoolean(getName()));
    }

    public a(String str, Collection collection, Collection collection2, int i5) {
        super(str, collection, collection2, 7000000);
    }
}
