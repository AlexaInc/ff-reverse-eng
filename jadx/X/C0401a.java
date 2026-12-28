package X;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: X.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0401a extends ClickableSpan {

    /* renamed from: a, reason: collision with root package name */
    private final int f3379a;

    /* renamed from: b, reason: collision with root package name */
    private final I f3380b;

    /* renamed from: c, reason: collision with root package name */
    private final int f3381c;

    public C0401a(int i5, I i6, int i7) {
        this.f3379a = i5;
        this.f3380b = i6;
        this.f3381c = i7;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f3379a);
        this.f3380b.b0(this.f3381c, bundle);
    }
}
