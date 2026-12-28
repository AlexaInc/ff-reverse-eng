package com.google.gson;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class JsonArray extends com.google.gson.JsonElement implements java.lang.Iterable<com.google.gson.JsonElement> {
    private final java.util.ArrayList<com.google.gson.JsonElement> elements;

    public JsonArray() {
        this.elements = new java.util.ArrayList<>();
    }

    private com.google.gson.JsonElement getAsSingleElement() {
        int size = this.elements.size();
        if (size == 1) {
            return this.elements.get(0);
        }
        throw new java.lang.IllegalStateException("Array must have size 1, but has size " + size);
    }

    public void add(java.lang.Boolean bool) {
        this.elements.add(bool == null ? com.google.gson.JsonNull.INSTANCE : new com.google.gson.JsonPrimitive(bool));
    }

    public void addAll(com.google.gson.JsonArray jsonArray) {
        this.elements.addAll(jsonArray.elements);
    }

    public java.util.List<com.google.gson.JsonElement> asList() {
        return new com.google.gson.internal.NonNullElementWrapperList(this.elements);
    }

    public boolean contains(com.google.gson.JsonElement jsonElement) {
        return this.elements.contains(jsonElement);
    }

    public boolean equals(java.lang.Object obj) {
        if (obj != this) {
            return (obj instanceof com.google.gson.JsonArray) && ((com.google.gson.JsonArray) obj).elements.equals(this.elements);
        }
        return true;
    }

    public com.google.gson.JsonElement get(int i9) {
        return this.elements.get(i9);
    }

    @Override // com.google.gson.JsonElement
    public java.math.BigDecimal getAsBigDecimal() {
        return getAsSingleElement().getAsBigDecimal();
    }

    @Override // com.google.gson.JsonElement
    public java.math.BigInteger getAsBigInteger() {
        return getAsSingleElement().getAsBigInteger();
    }

    @Override // com.google.gson.JsonElement
    public boolean getAsBoolean() {
        return getAsSingleElement().getAsBoolean();
    }

    @Override // com.google.gson.JsonElement
    public byte getAsByte() {
        return getAsSingleElement().getAsByte();
    }

    @Override // com.google.gson.JsonElement
    @java.lang.Deprecated
    public char getAsCharacter() {
        return getAsSingleElement().getAsCharacter();
    }

    @Override // com.google.gson.JsonElement
    public double getAsDouble() {
        return getAsSingleElement().getAsDouble();
    }

    @Override // com.google.gson.JsonElement
    public float getAsFloat() {
        return getAsSingleElement().getAsFloat();
    }

    @Override // com.google.gson.JsonElement
    public int getAsInt() {
        return getAsSingleElement().getAsInt();
    }

    @Override // com.google.gson.JsonElement
    public long getAsLong() {
        return getAsSingleElement().getAsLong();
    }

    @Override // com.google.gson.JsonElement
    public java.lang.Number getAsNumber() {
        return getAsSingleElement().getAsNumber();
    }

    @Override // com.google.gson.JsonElement
    public short getAsShort() {
        return getAsSingleElement().getAsShort();
    }

    @Override // com.google.gson.JsonElement
    public java.lang.String getAsString() {
        return getAsSingleElement().getAsString();
    }

    public int hashCode() {
        return this.elements.hashCode();
    }

    public boolean isEmpty() {
        return this.elements.isEmpty();
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<com.google.gson.JsonElement> iterator() {
        return this.elements.iterator();
    }

    public boolean remove(com.google.gson.JsonElement jsonElement) {
        return this.elements.remove(jsonElement);
    }

    public com.google.gson.JsonElement set(int i9, com.google.gson.JsonElement jsonElement) {
        java.util.ArrayList<com.google.gson.JsonElement> arrayList = this.elements;
        if (jsonElement == null) {
            jsonElement = com.google.gson.JsonNull.INSTANCE;
        }
        return arrayList.set(i9, jsonElement);
    }

    public int size() {
        return this.elements.size();
    }

    public void add(java.lang.Character ch) {
        this.elements.add(ch == null ? com.google.gson.JsonNull.INSTANCE : new com.google.gson.JsonPrimitive(ch));
    }

    @Override // com.google.gson.JsonElement
    public com.google.gson.JsonArray deepCopy() {
        if (this.elements.isEmpty()) {
            return new com.google.gson.JsonArray();
        }
        com.google.gson.JsonArray jsonArray = new com.google.gson.JsonArray(this.elements.size());
        java.util.ArrayList<com.google.gson.JsonElement> arrayList = this.elements;
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            com.google.gson.JsonElement jsonElement = arrayList.get(i9);
            i9++;
            jsonArray.add(jsonElement.deepCopy());
        }
        return jsonArray;
    }

    public com.google.gson.JsonElement remove(int i9) {
        return this.elements.remove(i9);
    }

    public JsonArray(int i9) {
        this.elements = new java.util.ArrayList<>(i9);
    }

    public void add(java.lang.Number number) {
        this.elements.add(number == null ? com.google.gson.JsonNull.INSTANCE : new com.google.gson.JsonPrimitive(number));
    }

    public void add(java.lang.String str) {
        this.elements.add(str == null ? com.google.gson.JsonNull.INSTANCE : new com.google.gson.JsonPrimitive(str));
    }

    public void add(com.google.gson.JsonElement jsonElement) {
        if (jsonElement == null) {
            jsonElement = com.google.gson.JsonNull.INSTANCE;
        }
        this.elements.add(jsonElement);
    }
}
