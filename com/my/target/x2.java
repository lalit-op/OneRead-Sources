package com.my.target;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class x2 extends q.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10012b;

    public x2(int i10) {
        this.f10012b = i10;
    }

    public static q a(int i10) {
        return new x2(i10);
    }

    @Override // com.my.target.q.a
    public Map<String, String> b(j jVar, Context context) {
        Map<String, String> mapB = super.b(jVar, context);
        mapB.put("duration", Integer.toString(this.f10012b));
        return mapB;
    }
}
