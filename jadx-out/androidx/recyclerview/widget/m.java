package androidx.recyclerview.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class m {
    static int a(androidx.recyclerview.widget.RecyclerView.y yVar, androidx.recyclerview.widget.i iVar, android.view.View view, android.view.View view2, androidx.recyclerview.widget.RecyclerView.o oVar, boolean z9) {
        if (oVar.O() == 0 || yVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z9) {
            return java.lang.Math.abs(oVar.l0(view) - oVar.l0(view2)) + 1;
        }
        return java.lang.Math.min(iVar.n(), iVar.d(view2) - iVar.g(view));
    }

    static int b(androidx.recyclerview.widget.RecyclerView.y yVar, androidx.recyclerview.widget.i iVar, android.view.View view, android.view.View view2, androidx.recyclerview.widget.RecyclerView.o oVar, boolean z9, boolean z10) {
        if (oVar.O() == 0 || yVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z10 ? java.lang.Math.max(0, (yVar.b() - java.lang.Math.max(oVar.l0(view), oVar.l0(view2))) - 1) : java.lang.Math.max(0, java.lang.Math.min(oVar.l0(view), oVar.l0(view2)));
        if (z9) {
            return java.lang.Math.round((max * (java.lang.Math.abs(iVar.d(view2) - iVar.g(view)) / (java.lang.Math.abs(oVar.l0(view) - oVar.l0(view2)) + 1))) + (iVar.m() - iVar.g(view)));
        }
        return max;
    }

    static int c(androidx.recyclerview.widget.RecyclerView.y yVar, androidx.recyclerview.widget.i iVar, android.view.View view, android.view.View view2, androidx.recyclerview.widget.RecyclerView.o oVar, boolean z9) {
        if (oVar.O() == 0 || yVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z9) {
            return yVar.b();
        }
        return (int) (((iVar.d(view2) - iVar.g(view)) / (java.lang.Math.abs(oVar.l0(view) - oVar.l0(view2)) + 1)) * yVar.b());
    }
}
