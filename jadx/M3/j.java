package M3;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class j extends h implements L3.a {

    /* renamed from: e, reason: collision with root package name */
    public static final e f1446e = new k();

    public j(int i5) {
        super("parents", Collections.EMPTY_SET, Arrays.asList("parentsExtra", "dbInstanceId", "parentsExtraHolder"), 4100000);
    }

    @Override // M3.h, L3.b
    protected final /* synthetic */ Object b(Bundle bundle) {
        return b(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // M3.h
    /* renamed from: c */
    public final Collection b(Bundle bundle) {
        Collection b5 = super.b(bundle);
        if (b5 == null) {
            return null;
        }
        return new HashSet(b5);
    }
}
