package m0;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* renamed from: m0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2165a {

    /* renamed from: a, reason: collision with root package name */
    private final b f21837a;

    /* renamed from: b, reason: collision with root package name */
    private int f21838b = Integer.MAX_VALUE;

    /* renamed from: c, reason: collision with root package name */
    private int f21839c = 0;

    /* renamed from: m0.a$a, reason: collision with other inner class name */
    private static class C0234a extends b {

        /* renamed from: a, reason: collision with root package name */
        private final EditText f21840a;

        /* renamed from: b, reason: collision with root package name */
        private final g f21841b;

        C0234a(EditText editText, boolean z5) {
            this.f21840a = editText;
            g gVar = new g(editText, z5);
            this.f21841b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(m0.b.getInstance());
        }

        @Override // m0.C2165a.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
        }

        @Override // m0.C2165a.b
        InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.f21840a, inputConnection, editorInfo);
        }

        @Override // m0.C2165a.b
        void c(boolean z5) {
            this.f21841b.c(z5);
        }
    }

    /* renamed from: m0.a$b */
    static class b {
        b() {
        }

        abstract KeyListener a(KeyListener keyListener);

        abstract InputConnection b(InputConnection inputConnection, EditorInfo editorInfo);

        abstract void c(boolean z5);
    }

    public C2165a(EditText editText, boolean z5) {
        V.g.h(editText, "editText cannot be null");
        this.f21837a = new C0234a(editText, z5);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.f21837a.a(keyListener);
    }

    public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f21837a.b(inputConnection, editorInfo);
    }

    public void c(boolean z5) {
        this.f21837a.c(z5);
    }
}
