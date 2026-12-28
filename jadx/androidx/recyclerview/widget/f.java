package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class f {

    /* renamed from: b, reason: collision with root package name */
    int f8139b;

    /* renamed from: c, reason: collision with root package name */
    int f8140c;

    /* renamed from: d, reason: collision with root package name */
    int f8141d;

    /* renamed from: e, reason: collision with root package name */
    int f8142e;

    /* renamed from: h, reason: collision with root package name */
    boolean f8145h;

    /* renamed from: i, reason: collision with root package name */
    boolean f8146i;

    /* renamed from: a, reason: collision with root package name */
    boolean f8138a = true;

    /* renamed from: f, reason: collision with root package name */
    int f8143f = 0;

    /* renamed from: g, reason: collision with root package name */
    int f8144g = 0;

    f() {
    }

    boolean a(RecyclerView.y yVar) {
        int i5 = this.f8140c;
        return i5 >= 0 && i5 < yVar.b();
    }

    View b(RecyclerView.u uVar) {
        View o5 = uVar.o(this.f8140c);
        this.f8140c += this.f8141d;
        return o5;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f8139b + ", mCurrentPosition=" + this.f8140c + ", mItemDirection=" + this.f8141d + ", mLayoutDirection=" + this.f8142e + ", mStartLine=" + this.f8143f + ", mEndLine=" + this.f8144g + '}';
    }
}
