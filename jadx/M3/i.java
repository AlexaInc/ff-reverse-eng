package M3;

import android.os.Bundle;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Collection;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class i extends L3.b {
    public i(String str, Collection collection, Collection collection2, int i5) {
        super(str, collection, collection2, i5);
    }

    @Override // L3.b
    protected final /* synthetic */ Object b(Bundle bundle) {
        return (ReflectedParcelable) bundle.getParcelable(getName());
    }
}
