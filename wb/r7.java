package wb;

import android.util.Log;
import com.google.android.gms.internal.measurement.zzek;
import com.google.android.gms.internal.measurement.zzem;
import com.google.android.gms.internal.measurement.zzer;
import com.google.android.gms.internal.measurement.zzey;
import com.google.android.gms.internal.measurement.zzft;
import com.google.android.gms.internal.measurement.zzfx;
import com.google.android.gms.internal.measurement.zzov;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class r7 extends s7 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final zzek f18295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b f18296h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(b bVar, String str, int i10, zzek zzekVar) {
        super(str, i10);
        this.f18296h = bVar;
        this.f18295g = zzekVar;
    }

    @Override // wb.s7
    public final int a() {
        return this.f18295g.zzb();
    }

    @Override // wb.s7
    public final boolean b() {
        return this.f18295g.zzo();
    }

    @Override // wb.s7
    public final boolean c() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0271  */
    /* JADX WARN: Code duplicated, block: B:104:0x027a  */
    /* JADX WARN: Code duplicated, block: B:107:0x0294  */
    /* JADX WARN: Code duplicated, block: B:113:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:117:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:119:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:122:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:128:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:131:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:133:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:135:0x0304  */
    /* JADX WARN: Code duplicated, block: B:136:0x0314  */
    /* JADX WARN: Code duplicated, block: B:138:0x031a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0322  */
    /* JADX WARN: Code duplicated, block: B:142:0x032c  */
    /* JADX WARN: Code duplicated, block: B:148:0x033e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0371  */
    /* JADX WARN: Code duplicated, block: B:156:0x038c  */
    /* JADX WARN: Code duplicated, block: B:195:0x032e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x0192 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x022f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0389 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x036f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x035a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x0345 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x026e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0389 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x03a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x025c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x0280 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x026e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x0389 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x02c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x026e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x016f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0182  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a1 A[LOOP:1: B:60:0x017c->B:65:0x01a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:81:0x01fe A[PHI: r14
  0x01fe: PHI (r14v14 java.lang.String) = (r14v13 java.lang.String), (r14v16 java.lang.String) binds: [B:79:0x01f3, B:74:0x01da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x0200  */
    /* JADX WARN: Code duplicated, block: B:84:0x0206  */
    /* JADX WARN: Code duplicated, block: B:91:0x023d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0251  */
    public final boolean g(Long l10, Long l11, zzft zzftVar, long j10, o oVar, boolean z10) {
        HashSet hashSet;
        Iterator it;
        t3.b bVar;
        Iterator it2;
        Iterator it3;
        Boolean bool;
        zzem zzemVar;
        boolean z11;
        String strZze;
        i3 i3Var;
        String strD;
        String str;
        Object orDefault;
        i3 i3Var2;
        String strD2;
        String strE;
        String str2;
        String str3;
        zzer zzerVarZzc;
        Boolean boolD;
        Boolean boolD2;
        Boolean boolD3;
        zzfx zzfxVar;
        String strZzg;
        Object objZzh;
        zzem zzemVar2;
        Boolean boolD4;
        zzov.zzc();
        b bVar2 = this.f18296h;
        f fVar = bVar2.f18367a.f18129g;
        v2 v2Var = w2.Y;
        String str4 = this.f18315a;
        boolean zK = fVar.k(str4, v2Var);
        zzek zzekVar = this.f18295g;
        long j11 = zzekVar.zzn() ? oVar.f18228e : j10;
        l4 l4Var = bVar2.f18367a;
        i3 i3Var3 = l4Var.f18131i;
        l4.g(i3Var3);
        boolean zIsLoggable = Log.isLoggable(i3Var3.p(), 2);
        int i10 = this.f18316b;
        if (zIsLoggable) {
            i3 i3Var4 = l4Var.f18131i;
            l4.g(i3Var4);
            i3Var4.f18043n.d("Evaluating filter. audience, filter, event", Integer.valueOf(i10), zzekVar.zzp() ? Integer.valueOf(zzekVar.zzb()) : null, l4Var.f18135m.d(zzekVar.zzg()));
            i3 i3Var5 = l4Var.f18131i;
            l4.g(i3Var5);
            f7 f7Var = bVar2.f18495b.f17931g;
            d7.D(f7Var);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("\nevent_filter {\n");
            if (zzekVar.zzp()) {
                f7.n(sb2, 0, "filter_id", Integer.valueOf(zzekVar.zzb()));
            }
            f7.n(sb2, 0, "event_name", f7Var.f18367a.f18135m.d(zzekVar.zzg()));
            String strL = f7.l(zzekVar.zzk(), zzekVar.zzm(), zzekVar.zzn());
            if (!strL.isEmpty()) {
                f7.n(sb2, 0, "filter_type", strL);
            }
            if (zzekVar.zzo()) {
                f7.o(sb2, 1, "event_count_filter", zzekVar.zzf());
            }
            if (zzekVar.zza() > 0) {
                sb2.append("  filters {\n");
                Iterator it4 = zzekVar.zzh().iterator();
                while (it4.hasNext()) {
                    f7Var.j(sb2, 2, (zzem) it4.next());
                }
            }
            f7.k(sb2, 1);
            sb2.append("}\n}\n");
            i3Var5.f18043n.b(sb2.toString(), "Filter definition");
        }
        if (!zzekVar.zzp() || zzekVar.zzb() > 256) {
            i3 i3Var6 = l4Var.f18131i;
            l4.g(i3Var6);
            i3Var6.f18038i.c(i3.l(str4), "Invalid event filter ID. appId, id", String.valueOf(zzekVar.zzp() ? Integer.valueOf(zzekVar.zzb()) : null));
            return false;
        }
        boolean z12 = zzekVar.zzk() || zzekVar.zzm() || zzekVar.zzn();
        if (z10 && !z12) {
            i3 i3Var7 = l4Var.f18131i;
            l4.g(i3Var7);
            i3Var7.f18043n.c(Integer.valueOf(i10), "Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", zzekVar.zzp() ? Integer.valueOf(zzekVar.zzb()) : null);
            return true;
        }
        String strZzh = zzftVar.zzh();
        if (zzekVar.zzo()) {
            try {
                boolD4 = s7.d(new BigDecimal(j11), zzekVar.zzf(), 0.0d);
            } catch (NumberFormatException unused) {
                boolD4 = null;
            }
            if (boolD4 == null) {
                bool = null;
            } else if (boolD4.booleanValue()) {
                hashSet = new HashSet();
                it = zzekVar.zzh().iterator();
                while (true) {
                    if (it.hasNext()) {
                        zzemVar2 = (zzem) it.next();
                        if (zzemVar2.zze().isEmpty()) {
                            i3Var = l4Var.f18131i;
                            l4.g(i3Var);
                            strD = l4Var.f18135m.d(strZzh);
                            str = "null or empty param name in filter. event";
                        } else {
                            hashSet.add(zzemVar2.zze());
                        }
                    } else {
                        bVar = new t3.b();
                        it2 = zzftVar.zzi().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                zzfxVar = (zzfx) it2.next();
                                if (!hashSet.contains(zzfxVar.zzg())) {
                                    if (zzfxVar.zzw()) {
                                        strZzg = zzfxVar.zzg();
                                        if (zzfxVar.zzw()) {
                                            objZzh = Long.valueOf(zzfxVar.zzd());
                                        } else {
                                            objZzh = null;
                                        }
                                    } else if (zzfxVar.zzu()) {
                                        strZzg = zzfxVar.zzg();
                                        if (zzfxVar.zzu()) {
                                            objZzh = Double.valueOf(zzfxVar.zza());
                                        } else {
                                            objZzh = null;
                                        }
                                    } else if (zzfxVar.zzy()) {
                                        strZzg = zzfxVar.zzg();
                                        objZzh = zzfxVar.zzh();
                                    } else {
                                        i3Var2 = l4Var.f18131i;
                                        l4.g(i3Var2);
                                        strD2 = l4Var.f18135m.d(strZzh);
                                        strE = l4Var.f18135m.e(zzfxVar.zzg());
                                        str2 = "Unknown value for param. event, param";
                                    }
                                    bVar.put(strZzg, objZzh);
                                }
                            } else {
                                it3 = zzekVar.zzh().iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        zzemVar = (zzem) it3.next();
                                        if (zzemVar.zzh() || !zzemVar.zzg()) {
                                            z11 = false;
                                        } else {
                                            z11 = true;
                                        }
                                        strZze = zzemVar.zze();
                                        if (strZze.isEmpty()) {
                                            i3Var = l4Var.f18131i;
                                            l4.g(i3Var);
                                            strD = l4Var.f18135m.d(strZzh);
                                            str = "Event has empty param name. event";
                                        } else {
                                            orDefault = bVar.getOrDefault(strZze, null);
                                            if (orDefault instanceof Long) {
                                                if (zzemVar.zzi()) {
                                                    try {
                                                        boolD3 = s7.d(new BigDecimal(((Long) orDefault).longValue()), zzemVar.zzc(), 0.0d);
                                                    } catch (NumberFormatException unused2) {
                                                        boolD3 = null;
                                                    }
                                                    if (boolD3 == null) {
                                                        if (boolD3.booleanValue() == z11) {
                                                            bool = Boolean.FALSE;
                                                        }
                                                    }
                                                } else {
                                                    i3Var2 = l4Var.f18131i;
                                                    l4.g(i3Var2);
                                                    strD2 = l4Var.f18135m.d(strZzh);
                                                    strE = l4Var.f18135m.e(strZze);
                                                    str2 = "No number filter for long param. event, param";
                                                }
                                            } else if (orDefault instanceof Double) {
                                                if (zzemVar.zzi()) {
                                                    double dDoubleValue = ((Double) orDefault).doubleValue();
                                                    try {
                                                        boolD2 = s7.d(new BigDecimal(dDoubleValue), zzemVar.zzc(), Math.ulp(dDoubleValue));
                                                    } catch (NumberFormatException unused3) {
                                                        boolD2 = null;
                                                    }
                                                    if (boolD2 == null) {
                                                        if (boolD2.booleanValue() == z11) {
                                                            bool = Boolean.FALSE;
                                                        }
                                                    }
                                                } else {
                                                    i3Var2 = l4Var.f18131i;
                                                    l4.g(i3Var2);
                                                    strD2 = l4Var.f18135m.d(strZzh);
                                                    strE = l4Var.f18135m.e(strZze);
                                                    str2 = "No number filter for double param. event, param";
                                                }
                                            } else if (orDefault instanceof String) {
                                                if (zzemVar.zzk()) {
                                                    zzey zzeyVarZzd = zzemVar.zzd();
                                                    i3 i3Var8 = l4Var.f18131i;
                                                    l4.g(i3Var8);
                                                    boolD = s7.e((String) orDefault, zzeyVarZzd, i3Var8);
                                                } else if (zzemVar.zzi()) {
                                                    str3 = (String) orDefault;
                                                    if (f7.D(str3)) {
                                                        zzerVarZzc = zzemVar.zzc();
                                                        if (f7.D(str3)) {
                                                            try {
                                                                boolD = s7.d(new BigDecimal(str3), zzerVarZzc, 0.0d);
                                                            } catch (NumberFormatException unused4) {
                                                                boolD = null;
                                                            }
                                                        } else {
                                                            boolD = null;
                                                        }
                                                    } else {
                                                        i3Var2 = l4Var.f18131i;
                                                        l4.g(i3Var2);
                                                        strD2 = l4Var.f18135m.d(strZzh);
                                                        strE = l4Var.f18135m.e(strZze);
                                                        str2 = "Invalid param value for number filter. event, param";
                                                    }
                                                } else {
                                                    i3Var2 = l4Var.f18131i;
                                                    l4.g(i3Var2);
                                                    strD2 = l4Var.f18135m.d(strZzh);
                                                    strE = l4Var.f18135m.e(strZze);
                                                    str2 = "No filter for String param. event, param";
                                                }
                                                if (boolD == null) {
                                                    if (boolD.booleanValue() == z11) {
                                                        bool = Boolean.FALSE;
                                                    }
                                                }
                                            } else if (orDefault == null) {
                                                i3 i3Var9 = l4Var.f18131i;
                                                l4.g(i3Var9);
                                                i3Var9.f18043n.c(l4Var.f18135m.d(strZzh), "Missing param for filter. event, param", l4Var.f18135m.e(strZze));
                                                bool = Boolean.FALSE;
                                            } else {
                                                i3Var2 = l4Var.f18131i;
                                                l4.g(i3Var2);
                                                strD2 = l4Var.f18135m.d(strZzh);
                                                strE = l4Var.f18135m.e(strZze);
                                                str2 = "Unknown param type. event, param";
                                            }
                                        }
                                        bool = null;
                                    } else {
                                        bool = Boolean.TRUE;
                                    }
                                }
                            }
                            i3Var2.f18038i.c(strD2, str2, strE);
                            bool = null;
                        }
                    }
                    i3Var.f18038i.b(strD, str);
                    bool = null;
                }
            } else {
                bool = Boolean.FALSE;
            }
        } else {
            hashSet = new HashSet();
            it = zzekVar.zzh().iterator();
            while (true) {
                if (it.hasNext()) {
                    zzemVar2 = (zzem) it.next();
                    if (zzemVar2.zze().isEmpty()) {
                        i3Var = l4Var.f18131i;
                        l4.g(i3Var);
                        strD = l4Var.f18135m.d(strZzh);
                        str = "null or empty param name in filter. event";
                    } else {
                        hashSet.add(zzemVar2.zze());
                    }
                } else {
                    bVar = new t3.b();
                    it2 = zzftVar.zzi().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            zzfxVar = (zzfx) it2.next();
                            if (!hashSet.contains(zzfxVar.zzg())) {
                                if (zzfxVar.zzw()) {
                                    strZzg = zzfxVar.zzg();
                                    if (zzfxVar.zzw()) {
                                        objZzh = Long.valueOf(zzfxVar.zzd());
                                    } else {
                                        objZzh = null;
                                    }
                                } else if (zzfxVar.zzu()) {
                                    strZzg = zzfxVar.zzg();
                                    if (zzfxVar.zzu()) {
                                        objZzh = Double.valueOf(zzfxVar.zza());
                                    } else {
                                        objZzh = null;
                                    }
                                } else if (zzfxVar.zzy()) {
                                    strZzg = zzfxVar.zzg();
                                    objZzh = zzfxVar.zzh();
                                } else {
                                    i3Var2 = l4Var.f18131i;
                                    l4.g(i3Var2);
                                    strD2 = l4Var.f18135m.d(strZzh);
                                    strE = l4Var.f18135m.e(zzfxVar.zzg());
                                    str2 = "Unknown value for param. event, param";
                                }
                                bVar.put(strZzg, objZzh);
                            }
                        } else {
                            it3 = zzekVar.zzh().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    zzemVar = (zzem) it3.next();
                                    if (zzemVar.zzh()) {
                                        z11 = false;
                                    } else {
                                        z11 = false;
                                    }
                                    strZze = zzemVar.zze();
                                    if (strZze.isEmpty()) {
                                        i3Var = l4Var.f18131i;
                                        l4.g(i3Var);
                                        strD = l4Var.f18135m.d(strZzh);
                                        str = "Event has empty param name. event";
                                    } else {
                                        orDefault = bVar.getOrDefault(strZze, null);
                                        if (orDefault instanceof Long) {
                                            if (zzemVar.zzi()) {
                                                i3Var2 = l4Var.f18131i;
                                                l4.g(i3Var2);
                                                strD2 = l4Var.f18135m.d(strZzh);
                                                strE = l4Var.f18135m.e(strZze);
                                                str2 = "No number filter for long param. event, param";
                                            } else {
                                                boolD3 = s7.d(new BigDecimal(((Long) orDefault).longValue()), zzemVar.zzc(), 0.0d);
                                                if (boolD3 == null) {
                                                    if (boolD3.booleanValue() == z11) {
                                                        bool = Boolean.FALSE;
                                                    }
                                                }
                                            }
                                        } else if (orDefault instanceof Double) {
                                            if (zzemVar.zzi()) {
                                                i3Var2 = l4Var.f18131i;
                                                l4.g(i3Var2);
                                                strD2 = l4Var.f18135m.d(strZzh);
                                                strE = l4Var.f18135m.e(strZze);
                                                str2 = "No number filter for double param. event, param";
                                            } else {
                                                double dDoubleValue2 = ((Double) orDefault).doubleValue();
                                                boolD2 = s7.d(new BigDecimal(dDoubleValue2), zzemVar.zzc(), Math.ulp(dDoubleValue2));
                                                if (boolD2 == null) {
                                                    if (boolD2.booleanValue() == z11) {
                                                        bool = Boolean.FALSE;
                                                    }
                                                }
                                            }
                                        } else if (orDefault instanceof String) {
                                            if (zzemVar.zzk()) {
                                                zzey zzeyVarZzd2 = zzemVar.zzd();
                                                i3 i3Var10 = l4Var.f18131i;
                                                l4.g(i3Var10);
                                                boolD = s7.e((String) orDefault, zzeyVarZzd2, i3Var10);
                                            } else if (zzemVar.zzi()) {
                                                str3 = (String) orDefault;
                                                if (f7.D(str3)) {
                                                    zzerVarZzc = zzemVar.zzc();
                                                    if (f7.D(str3)) {
                                                        boolD = null;
                                                    } else {
                                                        boolD = s7.d(new BigDecimal(str3), zzerVarZzc, 0.0d);
                                                    }
                                                } else {
                                                    i3Var2 = l4Var.f18131i;
                                                    l4.g(i3Var2);
                                                    strD2 = l4Var.f18135m.d(strZzh);
                                                    strE = l4Var.f18135m.e(strZze);
                                                    str2 = "Invalid param value for number filter. event, param";
                                                }
                                            } else {
                                                i3Var2 = l4Var.f18131i;
                                                l4.g(i3Var2);
                                                strD2 = l4Var.f18135m.d(strZzh);
                                                strE = l4Var.f18135m.e(strZze);
                                                str2 = "No filter for String param. event, param";
                                            }
                                            if (boolD == null) {
                                                if (boolD.booleanValue() == z11) {
                                                    bool = Boolean.FALSE;
                                                }
                                            }
                                        } else if (orDefault == null) {
                                            i3 i3Var11 = l4Var.f18131i;
                                            l4.g(i3Var11);
                                            i3Var11.f18043n.c(l4Var.f18135m.d(strZzh), "Missing param for filter. event, param", l4Var.f18135m.e(strZze));
                                            bool = Boolean.FALSE;
                                        } else {
                                            i3Var2 = l4Var.f18131i;
                                            l4.g(i3Var2);
                                            strD2 = l4Var.f18135m.d(strZzh);
                                            strE = l4Var.f18135m.e(strZze);
                                            str2 = "Unknown param type. event, param";
                                        }
                                    }
                                    bool = null;
                                } else {
                                    bool = Boolean.TRUE;
                                }
                            }
                        }
                        i3Var2.f18038i.c(strD2, str2, strE);
                        bool = null;
                    }
                }
                i3Var.f18038i.b(strD, str);
                bool = null;
            }
        }
        i3 i3Var12 = l4Var.f18131i;
        l4.g(i3Var12);
        i3Var12.f18043n.b(bool == null ? "null" : bool, "Event filter result");
        if (bool == null) {
            return false;
        }
        Boolean bool2 = Boolean.TRUE;
        this.f18317c = bool2;
        if (!bool.booleanValue()) {
            return true;
        }
        this.d = bool2;
        if (!z12 || !zzftVar.zzu()) {
            return true;
        }
        Long lValueOf = Long.valueOf(zzftVar.zzd());
        if (zzekVar.zzm()) {
            if (zK && zzekVar.zzo()) {
                lValueOf = l10;
            }
            this.f18319f = lValueOf;
            return true;
        }
        if (zK && zzekVar.zzo()) {
            lValueOf = l11;
        }
        this.f18318e = lValueOf;
        return true;
    }
}
