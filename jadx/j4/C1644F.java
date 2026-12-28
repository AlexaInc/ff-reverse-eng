package j4;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* renamed from: j4.F, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1644F implements InterfaceC1640B {

    /* renamed from: a, reason: collision with root package name */
    final List f19492a;

    public C1644F(Context context, AbstractC1643E abstractC1643E) {
        ArrayList arrayList = new ArrayList();
        this.f19492a = arrayList;
        if (abstractC1643E.c()) {
            arrayList.add(new N(context, abstractC1643E));
        }
    }
}
