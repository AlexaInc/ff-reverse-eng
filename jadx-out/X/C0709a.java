package X;

/* renamed from: X.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0709a extends android.text.style.ClickableSpan {

    /* renamed from: a, reason: collision with root package name */
    private final int f5598a;

    /* renamed from: b, reason: collision with root package name */
    private final X.I f5599b;

    /* renamed from: c, reason: collision with root package name */
    private final int f5600c;

    public C0709a(int i9, X.I i10, int i11) {
        this.f5598a = i9;
        this.f5599b = i10;
        this.f5600c = i11;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(android.view.View view) {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f5598a);
        this.f5599b.b0(this.f5600c, bundle);
    }
}
