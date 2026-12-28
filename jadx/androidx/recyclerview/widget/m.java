package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class m {
    static int a(RecyclerView.y yVar, i iVar, View view, View view2, RecyclerView.o oVar, boolean z5) {
        if (oVar.O() == 0 || yVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z5) {
            return Math.abs(oVar.l0(view) - oVar.l0(view2)) + 1;
        }
        return Math.min(iVar.n(), iVar.d(view2) - iVar.g(view));
    }

    static int b(RecyclerView.y yVar, i iVar, View view, View view2, RecyclerView.o oVar, boolean z5, boolean z6) {
        if (oVar.O() == 0 || yVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z6 ? Math.max(0, (yVar.b() - Math.max(oVar.l0(view), oVar.l0(view2))) - 1) : Math.max(0, Math.min(oVar.l0(view), oVar.l0(view2)));
        if (z5) {
            return Math.round((max * (Math.abs(iVar.d(view2) - iVar.g(view)) / (Math.abs(oVar.l0(view) - oVar.l0(view2)) + 1))) + (iVar.m() - iVar.g(view)));
        }
        return max;
    }

    static int c(RecyclerView.y yVar, i iVar, View view, View view2, RecyclerView.o oVar, boolean z5) {
        if (oVar.O() == 0 || yVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z5) {
            return yVar.b();
        }
        return (int) (((iVar.d(view2) - iVar.g(view)) / (Math.abs(oVar.l0(view) - oVar.l0(view2)) + 1)) * yVar.b());
    }
}
