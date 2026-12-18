package wb;

import com.google.android.gms.internal.measurement.zzfo;
import com.google.android.gms.internal.measurement.zzfp;
import com.google.android.gms.internal.measurement.zzfq;
import com.google.android.gms.internal.measurement.zzfr;
import com.google.android.gms.internal.measurement.zzgh;
import com.google.android.gms.internal.measurement.zzgi;
import com.google.android.gms.internal.measurement.zzgj;
import com.google.android.gms.internal.measurement.zzgk;
import com.google.android.gms.internal.measurement.zzov;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class p7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zzgi f18263c;
    public final BitSet d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BitSet f18264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f18265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t3.b f18266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b f18267h;

    public /* synthetic */ p7(b bVar, String str) {
        this.f18267h = bVar;
        this.f18261a = str;
        this.f18262b = true;
        this.d = new BitSet();
        this.f18264e = new BitSet();
        this.f18265f = new t3.b();
        this.f18266g = new t3.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p7(b bVar, String str, zzgi zzgiVar, BitSet bitSet, BitSet bitSet2, t3.b bVar2, t3.b bVar3) {
        this.f18267h = bVar;
        this.f18261a = str;
        this.d = bitSet;
        this.f18264e = bitSet2;
        this.f18265f = bVar2;
        this.f18266g = new t3.b();
        for (Integer num : (t3.g.c) bVar3.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) bVar3.getOrDefault(num, null));
            this.f18266g.put(num, arrayList);
        }
        this.f18262b = false;
        this.f18263c = zzgiVar;
    }

    public final zzfp a(int i10) {
        ArrayList arrayList;
        List listEmptyList;
        zzfo zzfoVarZzb = zzfp.zzb();
        zzfoVarZzb.zza(i10);
        zzfoVarZzb.zzc(this.f18262b);
        zzgi zzgiVar = this.f18263c;
        if (zzgiVar != null) {
            zzfoVarZzb.zzd(zzgiVar);
        }
        zzgh zzghVarZze = zzgi.zze();
        zzghVarZze.zzb(f7.y(this.d));
        zzghVarZze.zzd(f7.y(this.f18264e));
        Map map = this.f18265f;
        if (map == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(map.size());
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                Long l10 = (Long) map.get(Integer.valueOf(iIntValue));
                if (l10 != null) {
                    zzfq zzfqVarZzc = zzfr.zzc();
                    zzfqVarZzc.zzb(iIntValue);
                    zzfqVarZzc.zza(l10.longValue());
                    arrayList.add((zzfr) zzfqVarZzc.zzaD());
                }
            }
        }
        if (arrayList != null) {
            zzghVarZze.zza(arrayList);
        }
        t3.b bVar = this.f18266g;
        if (bVar == null) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList2 = new ArrayList(bVar.f16212c);
            for (Integer num : (t3.g.c) bVar.keySet()) {
                zzgj zzgjVarZzd = zzgk.zzd();
                zzgjVarZzd.zzb(num.intValue());
                List list = (List) bVar.getOrDefault(num, null);
                if (list != null) {
                    Collections.sort(list);
                    zzgjVarZzd.zza(list);
                }
                arrayList2.add((zzgk) zzgjVarZzd.zzaD());
            }
            listEmptyList = arrayList2;
        }
        zzghVarZze.zzc(listEmptyList);
        zzfoVarZzb.zzb(zzghVarZze);
        return (zzfp) zzfoVarZzb.zzaD();
    }

    public final void b(s7 s7Var) {
        int iA = s7Var.a();
        Boolean bool = s7Var.f18317c;
        if (bool != null) {
            bool.booleanValue();
            this.f18264e.set(iA, true);
        }
        Boolean bool2 = s7Var.d;
        if (bool2 != null) {
            this.d.set(iA, bool2.booleanValue());
        }
        if (s7Var.f18318e != null) {
            Integer numValueOf = Integer.valueOf(iA);
            Map map = this.f18265f;
            Long l10 = (Long) map.get(numValueOf);
            long jLongValue = s7Var.f18318e.longValue() / 1000;
            if (l10 == null || jLongValue > l10.longValue()) {
                map.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (s7Var.f18319f != null) {
            t3.b bVar = this.f18266g;
            Integer numValueOf2 = Integer.valueOf(iA);
            List arrayList = (List) bVar.getOrDefault(numValueOf2, null);
            if (arrayList == null) {
                arrayList = new ArrayList();
                bVar.put(numValueOf2, arrayList);
            }
            if (s7Var.c()) {
                arrayList.clear();
            }
            zzov.zzc();
            b bVar2 = this.f18267h;
            f fVar = bVar2.f18367a.f18129g;
            v2 v2Var = w2.Y;
            String str = this.f18261a;
            if (fVar.k(str, v2Var) && s7Var.b()) {
                arrayList.clear();
            }
            zzov.zzc();
            boolean zK = bVar2.f18367a.f18129g.k(str, v2Var);
            Long l11 = s7Var.f18319f;
            if (!zK) {
                arrayList.add(Long.valueOf(l11.longValue() / 1000));
                return;
            }
            Long lValueOf = Long.valueOf(l11.longValue() / 1000);
            if (arrayList.contains(lValueOf)) {
                return;
            }
            arrayList.add(lValueOf);
        }
    }
}
