package M3;

import android.os.Bundle;
import java.util.Collections;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class m extends L3.c {
    public m(String str, int i5) {
        super(str, Collections.singleton(str), Collections.EMPTY_SET, 4300000);
    }

    @Override // L3.b
    protected final /* synthetic */ Object b(Bundle bundle) {
        return bundle.getStringArrayList(getName());
    }
}
