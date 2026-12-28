package com.google.gson.internal.bind;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class DefaultDateTypeAdapter<T extends java.util.Date> extends com.google.gson.TypeAdapter<T> {
    public static final com.google.gson.TypeAdapterFactory DEFAULT_STYLE_FACTORY = new com.google.gson.TypeAdapterFactory() { // from class: com.google.gson.internal.bind.DefaultDateTypeAdapter.1
        @Override // com.google.gson.TypeAdapterFactory
        public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson gson, com.google.gson.reflect.TypeToken<T> typeToken) {
            if (typeToken.getRawType() != java.util.Date.class) {
                return null;
            }
            int i9 = 2;
            return new com.google.gson.internal.bind.DefaultDateTypeAdapter(com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType.DATE, i9, i9);
        }

        public java.lang.String toString() {
            return "DefaultDateTypeAdapter#DEFAULT_STYLE_FACTORY";
        }
    };
    private static final java.lang.String SIMPLE_NAME = "DefaultDateTypeAdapter";
    private final java.util.List<java.text.DateFormat> dateFormats;
    private final com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType<T> dateType;

    public static abstract class DateType<T extends java.util.Date> {
        public static final com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType<java.util.Date> DATE = new com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType<java.util.Date>(java.util.Date.class) { // from class: com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType.1
            @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType
            protected java.util.Date deserialize(java.util.Date date) {
                return date;
            }
        };
        private final java.lang.Class<T> dateClass;

        protected DateType(java.lang.Class<T> cls) {
            this.dateClass = cls;
        }

        private com.google.gson.TypeAdapterFactory createFactory(com.google.gson.internal.bind.DefaultDateTypeAdapter<T> defaultDateTypeAdapter) {
            return com.google.gson.internal.bind.TypeAdapters.newFactory(this.dateClass, defaultDateTypeAdapter);
        }

        public final com.google.gson.TypeAdapterFactory createAdapterFactory(java.lang.String str) {
            return createFactory(new com.google.gson.internal.bind.DefaultDateTypeAdapter<>(this, str));
        }

        protected abstract T deserialize(java.util.Date date);

        public final com.google.gson.TypeAdapterFactory createAdapterFactory(int i9, int i10) {
            return createFactory(new com.google.gson.internal.bind.DefaultDateTypeAdapter<>(this, i9, i10));
        }
    }

    private java.util.Date deserializeToDate(com.google.gson.stream.JsonReader jsonReader) throws java.io.IOException {
        java.lang.String nextString = jsonReader.nextString();
        synchronized (this.dateFormats) {
            try {
                java.util.Iterator<java.text.DateFormat> it = this.dateFormats.iterator();
                while (it.hasNext()) {
                    java.text.DateFormat next = it.next();
                    java.util.TimeZone timeZone = next.getTimeZone();
                    try {
                        try {
                            return next.parse(nextString);
                        } finally {
                            next.setTimeZone(timeZone);
                        }
                    } catch (java.text.ParseException unused) {
                        next.setTimeZone(timeZone);
                    }
                }
                try {
                    return com.google.gson.internal.bind.util.ISO8601Utils.parse(nextString, new java.text.ParsePosition(0));
                } catch (java.text.ParseException e9) {
                    throw new com.google.gson.JsonSyntaxException("Failed parsing '" + nextString + "' as Date; at path " + jsonReader.getPreviousPath(), e9);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public java.lang.String toString() {
        java.text.DateFormat dateFormat = this.dateFormats.get(0);
        if (dateFormat instanceof java.text.SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((java.text.SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public T read2(com.google.gson.stream.JsonReader jsonReader) throws java.io.IOException {
        if (jsonReader.peek() == com.google.gson.stream.JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        return this.dateType.deserialize(deserializeToDate(jsonReader));
    }

    @Override // com.google.gson.TypeAdapter
    public void write(com.google.gson.stream.JsonWriter jsonWriter, java.util.Date date) throws java.io.IOException {
        java.lang.String format;
        if (date == null) {
            jsonWriter.nullValue();
            return;
        }
        java.text.DateFormat dateFormat = this.dateFormats.get(0);
        synchronized (this.dateFormats) {
            format = dateFormat.format(date);
        }
        jsonWriter.value(format);
    }

    private DefaultDateTypeAdapter(com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType<T> dateType, java.lang.String str) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.dateFormats = arrayList;
        j$.util.Objects.requireNonNull(dateType);
        this.dateType = dateType;
        java.util.Locale locale = java.util.Locale.US;
        arrayList.add(new java.text.SimpleDateFormat(str, locale));
        if (java.util.Locale.getDefault().equals(locale)) {
            return;
        }
        arrayList.add(new java.text.SimpleDateFormat(str));
    }

    private DefaultDateTypeAdapter(com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType<T> dateType, int i9, int i10) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.dateFormats = arrayList;
        j$.util.Objects.requireNonNull(dateType);
        this.dateType = dateType;
        java.util.Locale locale = java.util.Locale.US;
        arrayList.add(java.text.DateFormat.getDateTimeInstance(i9, i10, locale));
        if (!java.util.Locale.getDefault().equals(locale)) {
            arrayList.add(java.text.DateFormat.getDateTimeInstance(i9, i10));
        }
        if (com.google.gson.internal.JavaVersion.isJava9OrLater()) {
            arrayList.add(com.google.gson.internal.PreJava9DateFormatProvider.getUsDateTimeFormat(i9, i10));
        }
    }
}
