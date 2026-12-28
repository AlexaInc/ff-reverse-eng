package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.W;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ExpandedMenuView extends ListView implements AdapterView.OnItemClickListener, e.b, k {

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f4458c = {R.attr.background, R.attr.divider};

    /* renamed from: a, reason: collision with root package name */
    private e f4459a;

    /* renamed from: b, reason: collision with root package name */
    private int f4460b;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // androidx.appcompat.view.menu.e.b
    public boolean a(g gVar) {
        return this.f4459a.M(gVar, 0);
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(e eVar) {
        this.f4459a = eVar;
    }

    public int getWindowAnimations() {
        return this.f4460b;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i5, long j5) {
        a((g) getAdapter().getItem(i5));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        W v5 = W.v(context, attributeSet, f4458c, i5, 0);
        if (v5.s(0)) {
            setBackgroundDrawable(v5.g(0));
        }
        if (v5.s(1)) {
            setDivider(v5.g(1));
        }
        v5.x();
    }
}
