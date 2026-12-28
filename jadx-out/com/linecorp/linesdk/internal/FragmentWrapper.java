package com.linecorp.linesdk.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class FragmentWrapper {

    /* renamed from: a, reason: collision with root package name */
    private android.app.Fragment f22691a;

    /* renamed from: b, reason: collision with root package name */
    private androidx.fragment.app.Fragment f22692b;

    public FragmentWrapper(android.app.Fragment fragment) {
        this.f22691a = fragment;
    }

    public void a(android.content.Intent intent, int i9) {
        android.app.Fragment fragment = this.f22691a;
        if (fragment != null) {
            fragment.startActivityForResult(intent, i9);
            return;
        }
        androidx.fragment.app.Fragment fragment2 = this.f22692b;
        if (fragment2 != null) {
            fragment2.startActivityForResult(intent, i9);
        }
    }

    public FragmentWrapper(androidx.fragment.app.Fragment fragment) {
        this.f22692b = fragment;
    }
}
