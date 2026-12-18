package androidx.appcompat.widget.wps.fc.openxml4j.util;

/* JADX INFO: loaded from: classes.dex */
public final class Nullable<E> {
    private E value;

    public Nullable() {
    }

    public Nullable(E e4) {
        this.value = e4;
    }

    public E getValue() {
        return this.value;
    }

    public boolean hasValue() {
        return this.value != null;
    }

    public void nullify() {
        this.value = null;
    }
}
