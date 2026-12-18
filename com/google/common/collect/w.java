package com.google.common.collect;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends Multisets.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f8375a;

    public w(Map.Entry entry) {
        this.f8375a = entry;
    }

    @Override // com.google.common.collect.y.a
    public final int getCount() {
        return ((Collection) this.f8375a.getValue()).size();
    }

    @Override // com.google.common.collect.y.a
    public final Object getElement() {
        return this.f8375a.getKey();
    }
}
