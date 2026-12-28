package H4;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import w4.AbstractC2443a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private final TimeInterpolator f889a;

    /* renamed from: b, reason: collision with root package name */
    protected final View f890b;

    /* renamed from: c, reason: collision with root package name */
    protected final int f891c;

    /* renamed from: d, reason: collision with root package name */
    protected final int f892d;

    /* renamed from: e, reason: collision with root package name */
    protected final int f893e;

    public a(View view) {
        this.f890b = view;
        Context context = view.getContext();
        this.f889a = d.g(context, AbstractC2443a.f23286I, Y.a.a(0.0f, 0.0f, 0.0f, 1.0f));
        this.f891c = d.f(context, AbstractC2443a.f23278A, 300);
        this.f892d = d.f(context, AbstractC2443a.f23281D, 150);
        this.f893e = d.f(context, AbstractC2443a.f23280C, 100);
    }
}
