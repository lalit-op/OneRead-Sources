package com.google.common.collect;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MultimapBuilder<K0, V0> {

    public static final class ArrayListSupplier<V> implements com.google.common.base.l<List<V>>, Serializable {
        private final int expectedValuesPerKey;

        public ArrayListSupplier(int i10) {
            rb.a.j(i10, "expectedValuesPerKey");
            this.expectedValuesPerKey = i10;
        }

        @Override // com.google.common.base.l
        public List<V> get() {
            return new ArrayList(this.expectedValuesPerKey);
        }
    }

    public static abstract class a<K0, V0> extends MultimapBuilder<K0, V0> {
    }

    public static abstract class b<K0> {
    }
}
