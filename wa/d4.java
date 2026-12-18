package wa;

import android.content.Context;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.internal.ads.zzbyt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d4 f17655a = new d4();

    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    public static z3 a(Context context, o2 o2Var) {
        boolean z10;
        String strZzr;
        Date date = o2Var.f17737a;
        long time = date != null ? date.getTime() : -1L;
        int i10 = o2Var.f17739c;
        Set set = o2Var.d;
        List listUnmodifiableList = !set.isEmpty() ? Collections.unmodifiableList(new ArrayList(set)) : null;
        oa.p pVar = w2.b().f17815g;
        zzbyt zzbytVar = s.f17771f.f17772a;
        String strZzz = zzbyt.zzz(context);
        if (o2Var.f17743h.contains(strZzz)) {
            z10 = true;
        } else {
            pVar.getClass();
            if (new ArrayList(pVar.d).contains(strZzz)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        Bundle bundle = o2Var.f17740e.getBundle(AdMobAdapter.class.getName());
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            strZzr = zzbyt.zzr(Thread.currentThread().getStackTrace(), applicationContext.getPackageName());
        } else {
            strZzr = null;
        }
        boolean z11 = o2Var.f17746k;
        oa.p pVar2 = w2.b().f17815g;
        int iMax = Math.max(o2Var.f17742g, pVar2.f15058a);
        int iMax2 = Math.max(-1, pVar2.f15059b);
        String[] strArr = new String[2];
        strArr[0] = null;
        String str = pVar2.f15060c;
        if (str == null) {
            str = "";
        }
        strArr[1] = str;
        return new z3(8, time, bundle, i10, listUnmodifiableList, z10, iMax, false, null, null, null, null, o2Var.f17740e, o2Var.f17744i, Collections.unmodifiableList(new ArrayList(o2Var.f17745j)), o2Var.f17741f, strZzr, z11, null, iMax2, (String) Collections.max(Arrays.asList(strArr), new Comparator() { // from class: wa.c4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                List list = oa.p.f15057e;
                return list.indexOf((String) obj) - list.indexOf((String) obj2);
            }
        }), new ArrayList(o2Var.f17738b), o2Var.f17747l, null);
    }
}
