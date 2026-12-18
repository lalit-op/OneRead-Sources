package com.my.target;

import com.my.target.common.models.ShoppableAdsItem;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class f8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<ShoppableAdsItem> f9101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x8 f9102b;

    public f8(List<ShoppableAdsItem> list, x8 x8Var) {
        this.f9101a = list;
        this.f9102b = x8Var;
    }

    public static f8 a(List<ShoppableAdsItem> list, x8 x8Var) {
        return new f8(list, x8Var);
    }

    public List<ShoppableAdsItem> a() {
        return this.f9101a;
    }

    public x8 b() {
        return this.f9102b;
    }
}
