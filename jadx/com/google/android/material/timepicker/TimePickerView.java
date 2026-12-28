package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import w4.g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class TimePickerView extends ConstraintLayout {

    /* renamed from: d1, reason: collision with root package name */
    private final Chip f18105d1;

    /* renamed from: e1, reason: collision with root package name */
    private final Chip f18106e1;

    /* renamed from: f1, reason: collision with root package name */
    private final ClockHandView f18107f1;

    /* renamed from: g1, reason: collision with root package name */
    private final ClockFaceView f18108g1;

    /* renamed from: h1, reason: collision with root package name */
    private final MaterialButtonToggleGroup f18109h1;

    /* renamed from: i1, reason: collision with root package name */
    private final View.OnClickListener f18110i1;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TimePickerView.u(TimePickerView.this);
        }
    }

    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            TimePickerView.v(TimePickerView.this);
            return false;
        }
    }

    class c implements View.OnTouchListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ GestureDetector f18113a;

        c(GestureDetector gestureDetector) {
            this.f18113a = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f18113a.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    interface d {
    }

    interface e {
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    static /* synthetic */ e u(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    static /* synthetic */ d v(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    private void w() {
        this.f18105d1.setTag(w4.e.f23408H, 12);
        this.f18106e1.setTag(w4.e.f23408H, 10);
        this.f18105d1.setOnClickListener(this.f18110i1);
        this.f18106e1.setOnClickListener(this.f18110i1);
        this.f18105d1.setAccessibilityClassName("android.view.View");
        this.f18106e1.setAccessibilityClassName("android.view.View");
    }

    private void x() {
        c cVar = new c(new GestureDetector(getContext(), new b()));
        this.f18105d1.setOnTouchListener(cVar);
        this.f18106e1.setOnTouchListener(cVar);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i5) {
        super.onVisibilityChanged(view, i5);
        if (view == this && i5 == 0) {
            this.f18106e1.sendAccessibilityEvent(8);
        }
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f18110i1 = new a();
        LayoutInflater.from(context).inflate(g.f23456i, this);
        this.f18108g1 = (ClockFaceView) findViewById(w4.e.f23428i);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(w4.e.f23431l);
        this.f18109h1 = materialButtonToggleGroup;
        materialButtonToggleGroup.b(new MaterialButtonToggleGroup.d() { // from class: com.google.android.material.timepicker.f
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.d
            public final void a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i6, boolean z5) {
                TimePickerView.this.getClass();
            }
        });
        this.f18105d1 = (Chip) findViewById(w4.e.f23434o);
        this.f18106e1 = (Chip) findViewById(w4.e.f23432m);
        this.f18107f1 = (ClockHandView) findViewById(w4.e.f23429j);
        x();
        w();
    }
}
