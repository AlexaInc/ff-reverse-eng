package a0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c extends a0.AbstractC0747a {

    /* renamed from: i, reason: collision with root package name */
    private int f6525i;

    /* renamed from: j, reason: collision with root package name */
    private int f6526j;

    /* renamed from: k, reason: collision with root package name */
    private android.view.LayoutInflater f6527k;

    public c(android.content.Context context, int i9, android.database.Cursor cursor, boolean z9) {
        super(context, cursor, z9);
        this.f6526j = i9;
        this.f6525i = i9;
        this.f6527k = (android.view.LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // a0.AbstractC0747a
    public android.view.View g(android.content.Context context, android.database.Cursor cursor, android.view.ViewGroup viewGroup) {
        return this.f6527k.inflate(this.f6526j, viewGroup, false);
    }

    @Override // a0.AbstractC0747a
    public android.view.View h(android.content.Context context, android.database.Cursor cursor, android.view.ViewGroup viewGroup) {
        return this.f6527k.inflate(this.f6525i, viewGroup, false);
    }
}
