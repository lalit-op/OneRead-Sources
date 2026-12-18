package com.my.target;

import android.content.Context;
import android.graphics.Point;

/* JADX INFO: loaded from: classes2.dex */
public class q9 extends i1 {
    @Override // com.my.target.i1
    public synchronized void collectData(Context context) {
        Point pointB = d9.b(context);
        int i10 = pointB.x;
        int i11 = pointB.y;
        if (i10 != 0 && i11 != 0) {
            addParam("vpw", String.valueOf(i10));
            addParam("vph", String.valueOf(i11));
        }
    }
}
