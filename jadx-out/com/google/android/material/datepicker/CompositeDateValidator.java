package com.google.android.material.datepicker;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class CompositeDateValidator implements com.google.android.material.datepicker.CalendarConstraints.DateValidator {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.material.datepicker.CompositeDateValidator.d f20441a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f20442b;

    /* renamed from: c, reason: collision with root package name */
    private static final com.google.android.material.datepicker.CompositeDateValidator.d f20439c = new com.google.android.material.datepicker.CompositeDateValidator.a();

    /* renamed from: d, reason: collision with root package name */
    private static final com.google.android.material.datepicker.CompositeDateValidator.d f20440d = new com.google.android.material.datepicker.CompositeDateValidator.b();
    public static final android.os.Parcelable.Creator<com.google.android.material.datepicker.CompositeDateValidator> CREATOR = new com.google.android.material.datepicker.CompositeDateValidator.c();

    class a implements com.google.android.material.datepicker.CompositeDateValidator.d {
        a() {
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.d
        public boolean a(java.util.List list, long j9) {
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                com.google.android.material.datepicker.CalendarConstraints.DateValidator dateValidator = (com.google.android.material.datepicker.CalendarConstraints.DateValidator) it.next();
                if (dateValidator != null && dateValidator.v1(j9)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.d
        public int getId() {
            return 1;
        }
    }

    class b implements com.google.android.material.datepicker.CompositeDateValidator.d {
        b() {
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.d
        public boolean a(java.util.List list, long j9) {
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                com.google.android.material.datepicker.CalendarConstraints.DateValidator dateValidator = (com.google.android.material.datepicker.CalendarConstraints.DateValidator) it.next();
                if (dateValidator != null && !dateValidator.v1(j9)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.d
        public int getId() {
            return 2;
        }
    }

    class c implements android.os.Parcelable.Creator {
        c() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.datepicker.CompositeDateValidator createFromParcel(android.os.Parcel parcel) {
            java.util.ArrayList readArrayList = parcel.readArrayList(com.google.android.material.datepicker.CalendarConstraints.DateValidator.class.getClassLoader());
            int readInt = parcel.readInt();
            return new com.google.android.material.datepicker.CompositeDateValidator((java.util.List) V.g.g(readArrayList), readInt == 2 ? com.google.android.material.datepicker.CompositeDateValidator.f20440d : readInt == 1 ? com.google.android.material.datepicker.CompositeDateValidator.f20439c : com.google.android.material.datepicker.CompositeDateValidator.f20440d, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.datepicker.CompositeDateValidator[] newArray(int i9) {
            return new com.google.android.material.datepicker.CompositeDateValidator[i9];
        }
    }

    private interface d {
        boolean a(java.util.List list, long j9);

        int getId();
    }

    /* synthetic */ CompositeDateValidator(java.util.List list, com.google.android.material.datepicker.CompositeDateValidator.d dVar, com.google.android.material.datepicker.CompositeDateValidator.a aVar) {
        this(list, dVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.material.datepicker.CompositeDateValidator)) {
            return false;
        }
        com.google.android.material.datepicker.CompositeDateValidator compositeDateValidator = (com.google.android.material.datepicker.CompositeDateValidator) obj;
        return this.f20442b.equals(compositeDateValidator.f20442b) && this.f20441a.getId() == compositeDateValidator.f20441a.getId();
    }

    public int hashCode() {
        return this.f20442b.hashCode();
    }

    @Override // com.google.android.material.datepicker.CalendarConstraints.DateValidator
    public boolean v1(long j9) {
        return this.f20441a.a(this.f20442b, j9);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeList(this.f20442b);
        parcel.writeInt(this.f20441a.getId());
    }

    private CompositeDateValidator(java.util.List list, com.google.android.material.datepicker.CompositeDateValidator.d dVar) {
        this.f20442b = list;
        this.f20441a = dVar;
    }
}
