package H4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private final android.animation.TimeInterpolator f1383a;

    /* renamed from: b, reason: collision with root package name */
    protected final android.view.View f1384b;

    /* renamed from: c, reason: collision with root package name */
    protected final int f1385c;

    /* renamed from: d, reason: collision with root package name */
    protected final int f1386d;

    /* renamed from: e, reason: collision with root package name */
    protected final int f1387e;

    public a(android.view.View view) {
        this.f1384b = view;
        android.content.Context context = view.getContext();
        this.f1383a = H4.d.g(context, w4.AbstractC3365a.f31198I, Y.a.a(0.0f, 0.0f, 0.0f, 1.0f));
        this.f1385c = H4.d.f(context, w4.AbstractC3365a.f31190A, 300);
        this.f1386d = H4.d.f(context, w4.AbstractC3365a.f31193D, 150);
        this.f1387e = H4.d.f(context, w4.AbstractC3365a.f31192C, 100);
    }
}
