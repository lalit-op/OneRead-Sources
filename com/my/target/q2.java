package com.my.target;

import android.content.Context;
import com.my.target.common.models.AudioData;
import com.my.target.common.models.ImageData;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class q2 extends n<r2> {
    public static q2 a() {
        return new q2();
    }

    @Override // com.my.target.n
    public r2 a(r2 r2Var, j jVar, Context context) {
        ArrayList<m4<AudioData>> arrayListC = r2Var.c();
        Iterator<m4<AudioData>> it = arrayListC.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<m4<AudioData>> it2 = arrayListC.iterator();
        while (it2.hasNext()) {
            Iterator it3 = it2.next().d().iterator();
            while (it3.hasNext()) {
                c adChoices = ((k4) it3.next()).getAdChoices();
                if (adChoices != null) {
                    ImageData imageDataC = adChoices.c();
                    imageDataC.useCache(true);
                    arrayList.add(imageDataC);
                }
            }
        }
        if (arrayList.size() > 0) {
            d2.a(arrayList).c(context);
        }
        return r2Var;
    }
}
