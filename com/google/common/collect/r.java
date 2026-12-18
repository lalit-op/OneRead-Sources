package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends h0<Map.Entry<Object, Object>, Object> {
    public r(Iterator it) {
        super(it);
    }

    @Override // com.google.common.collect.h0
    public final Object a(Map.Entry<Object, Object> entry) {
        return entry.getValue();
    }
}
