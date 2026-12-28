package androidx.appcompat.view.menu;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a implements androidx.appcompat.view.menu.j {

    /* renamed from: a, reason: collision with root package name */
    protected android.content.Context f7421a;

    /* renamed from: b, reason: collision with root package name */
    protected android.content.Context f7422b;

    /* renamed from: c, reason: collision with root package name */
    protected androidx.appcompat.view.menu.e f7423c;

    /* renamed from: d, reason: collision with root package name */
    protected android.view.LayoutInflater f7424d;

    /* renamed from: e, reason: collision with root package name */
    protected android.view.LayoutInflater f7425e;

    /* renamed from: f, reason: collision with root package name */
    private androidx.appcompat.view.menu.j.a f7426f;

    /* renamed from: g, reason: collision with root package name */
    private int f7427g;

    /* renamed from: h, reason: collision with root package name */
    private int f7428h;

    /* renamed from: i, reason: collision with root package name */
    protected androidx.appcompat.view.menu.k f7429i;

    /* renamed from: j, reason: collision with root package name */
    private int f7430j;

    public a(android.content.Context context, int i9, int i10) {
        this.f7421a = context;
        this.f7424d = android.view.LayoutInflater.from(context);
        this.f7427g = i9;
        this.f7428h = i10;
    }

    protected void a(android.view.View view, int i9) {
        android.view.ViewGroup viewGroup = (android.view.ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((android.view.ViewGroup) this.f7429i).addView(view, i9);
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(androidx.appcompat.view.menu.e eVar, boolean z9) {
        androidx.appcompat.view.menu.j.a aVar = this.f7426f;
        if (aVar != null) {
            aVar.b(eVar, z9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.j
    public void c(boolean z9) {
        android.view.ViewGroup viewGroup = (android.view.ViewGroup) this.f7429i;
        if (viewGroup == null) {
            return;
        }
        androidx.appcompat.view.menu.e eVar = this.f7423c;
        int i9 = 0;
        if (eVar != null) {
            eVar.r();
            java.util.ArrayList E9 = this.f7423c.E();
            int size = E9.size();
            int i10 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) E9.get(i11);
                if (q(i10, gVar)) {
                    android.view.View childAt = viewGroup.getChildAt(i10);
                    androidx.appcompat.view.menu.g itemData = childAt instanceof androidx.appcompat.view.menu.k.a ? ((androidx.appcompat.view.menu.k.a) childAt).getItemData() : null;
                    android.view.View n9 = n(gVar, childAt, viewGroup);
                    if (gVar != itemData) {
                        n9.setPressed(false);
                        n9.jumpDrawablesToCurrentState();
                    }
                    if (n9 != childAt) {
                        a(n9, i10);
                    }
                    i10++;
                }
            }
            i9 = i10;
        }
        while (i9 < viewGroup.getChildCount()) {
            if (!l(viewGroup, i9)) {
                i9++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean f(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void g(androidx.appcompat.view.menu.j.a aVar) {
        this.f7426f = aVar;
    }

    public abstract void h(androidx.appcompat.view.menu.g gVar, androidx.appcompat.view.menu.k.a aVar);

    @Override // androidx.appcompat.view.menu.j
    public void i(android.content.Context context, androidx.appcompat.view.menu.e eVar) {
        this.f7422b = context;
        this.f7425e = android.view.LayoutInflater.from(context);
        this.f7423c = eVar;
    }

    public androidx.appcompat.view.menu.k.a j(android.view.ViewGroup viewGroup) {
        return (androidx.appcompat.view.menu.k.a) this.f7424d.inflate(this.f7428h, viewGroup, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.appcompat.view.menu.e] */
    @Override // androidx.appcompat.view.menu.j
    public boolean k(androidx.appcompat.view.menu.m mVar) {
        androidx.appcompat.view.menu.j.a aVar = this.f7426f;
        androidx.appcompat.view.menu.m mVar2 = mVar;
        if (aVar == null) {
            return false;
        }
        if (mVar == null) {
            mVar2 = this.f7423c;
        }
        return aVar.c(mVar2);
    }

    protected boolean l(android.view.ViewGroup viewGroup, int i9) {
        viewGroup.removeViewAt(i9);
        return true;
    }

    public androidx.appcompat.view.menu.j.a m() {
        return this.f7426f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public android.view.View n(androidx.appcompat.view.menu.g gVar, android.view.View view, android.view.ViewGroup viewGroup) {
        androidx.appcompat.view.menu.k.a j9 = view instanceof androidx.appcompat.view.menu.k.a ? (androidx.appcompat.view.menu.k.a) view : j(viewGroup);
        h(gVar, j9);
        return (android.view.View) j9;
    }

    public androidx.appcompat.view.menu.k o(android.view.ViewGroup viewGroup) {
        if (this.f7429i == null) {
            androidx.appcompat.view.menu.k kVar = (androidx.appcompat.view.menu.k) this.f7424d.inflate(this.f7427g, viewGroup, false);
            this.f7429i = kVar;
            kVar.b(this.f7423c);
            c(true);
        }
        return this.f7429i;
    }

    public void p(int i9) {
        this.f7430j = i9;
    }

    public abstract boolean q(int i9, androidx.appcompat.view.menu.g gVar);
}
