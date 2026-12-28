package M3;

import android.os.Bundle;
import java.util.Date;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c extends L3.e {
    public c(String str, int i5) {
        super(str, i5);
    }

    @Override // L3.b
    protected final /* synthetic */ Object b(Bundle bundle) {
        return new Date(bundle.getLong(getName()));
    }
}
