package com.google.android.material.search;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class SearchView extends android.widget.FrameLayout implements androidx.coordinatorlayout.widget.CoordinatorLayout.b {

    public static class Behavior extends androidx.coordinatorlayout.widget.CoordinatorLayout.c {
        public Behavior() {
        }

        public boolean E(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, com.google.android.material.search.SearchView searchView, android.view.View view) {
            throw null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean h(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2) {
            android.support.v4.media.session.b.a(view);
            return E(coordinatorLayout, null, view2);
        }

        public Behavior(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    static class SavedState extends androidx.customview.view.AbsSavedState {
        public static final android.os.Parcelable.Creator<com.google.android.material.search.SearchView.SavedState> CREATOR = new com.google.android.material.search.SearchView.SavedState.a();

        /* renamed from: c, reason: collision with root package name */
        java.lang.String f20774c;

        /* renamed from: d, reason: collision with root package name */
        int f20775d;

        class a implements android.os.Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public com.google.android.material.search.SearchView.SavedState createFromParcel(android.os.Parcel parcel) {
                return new com.google.android.material.search.SearchView.SavedState(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.google.android.material.search.SearchView.SavedState createFromParcel(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
                return new com.google.android.material.search.SearchView.SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public com.google.android.material.search.SearchView.SavedState[] newArray(int i9) {
                return new com.google.android.material.search.SearchView.SavedState[i9];
            }
        }

        public SavedState(android.os.Parcel parcel) {
            this(parcel, null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeString(this.f20774c);
            parcel.writeInt(this.f20775d);
        }

        public SavedState(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f20774c = parcel.readString();
            this.f20775d = parcel.readInt();
        }
    }
}
