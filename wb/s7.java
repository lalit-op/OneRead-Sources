package wb;

import com.google.android.gms.internal.measurement.zzer;
import com.google.android.gms.internal.measurement.zzey;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f18317c;
    public Boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f18318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Long f18319f;

    public s7(String str, int i10) {
        this.f18315a = str;
        this.f18316b = i10;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00e3  */
    public static Boolean d(BigDecimal bigDecimal, zzer zzerVar, double d) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        com.google.android.gms.common.internal.l.h(zzerVar);
        if (zzerVar.zzg()) {
            boolean z10 = true;
            if (zzerVar.zzm() != 1) {
                if (zzerVar.zzm() == 5) {
                    if (!zzerVar.zzk() || !zzerVar.zzj()) {
                        return null;
                    }
                } else if (!zzerVar.zzh()) {
                    return null;
                }
                int iZzm = zzerVar.zzm();
                if (zzerVar.zzm() == 5) {
                    if (f7.D(zzerVar.zze()) && f7.D(zzerVar.zzd())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(zzerVar.zze());
                            bigDecimal4 = new BigDecimal(zzerVar.zzd());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!f7.D(zzerVar.zzc())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(zzerVar.zzc());
                    bigDecimal3 = null;
                    bigDecimal4 = null;
                } catch (NumberFormatException unused2) {
                }
                if (iZzm == 5) {
                    if (bigDecimal3 == null) {
                        return null;
                    }
                } else if (bigDecimal2 == null) {
                    return null;
                }
                int i10 = iZzm - 1;
                if (i10 == 1) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                }
                if (i10 == 2) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
                if (i10 != 3) {
                    if (i10 != 4 || bigDecimal3 == null) {
                        return null;
                    }
                    if (bigDecimal.compareTo(bigDecimal3) < 0 || bigDecimal.compareTo(bigDecimal4) > 0) {
                        z10 = false;
                    }
                } else {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    if (d == 0.0d ? bigDecimal.compareTo(bigDecimal2) != 0 : bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) <= 0 || bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) >= 0) {
                        z10 = false;
                    }
                }
                return Boolean.valueOf(z10);
            }
        }
        return null;
    }

    public static Boolean e(String str, zzey zzeyVar, i3 i3Var) {
        List listZze;
        boolean zStartsWith;
        com.google.android.gms.common.internal.l.h(zzeyVar);
        if (str == null || !zzeyVar.zzi() || zzeyVar.zzj() == 1) {
            return null;
        }
        if (zzeyVar.zzj() == 7) {
            if (zzeyVar.zza() == 0) {
                return null;
            }
        } else if (!zzeyVar.zzh()) {
            return null;
        }
        int iZzj = zzeyVar.zzj();
        boolean zZzf = zzeyVar.zzf();
        String strZzd = (zZzf || iZzj == 2 || iZzj == 7) ? zzeyVar.zzd() : zzeyVar.zzd().toUpperCase(Locale.ENGLISH);
        if (zzeyVar.zza() == 0) {
            listZze = null;
        } else {
            listZze = zzeyVar.zze();
            if (!zZzf) {
                ArrayList arrayList = new ArrayList(listZze.size());
                Iterator it = listZze.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                }
                listZze = Collections.unmodifiableList(arrayList);
            }
        }
        String str2 = iZzj == 2 ? strZzd : null;
        if (iZzj == 7) {
            if (listZze == null || listZze.isEmpty()) {
                return null;
            }
        } else if (strZzd == null) {
            return null;
        }
        if (!zZzf && iZzj != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (iZzj - 1) {
            case 1:
                if (str2 == null) {
                    return null;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str2, true != zZzf ? 66 : 0).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    i3Var.f18038i.b(str2, "Invalid regular expression in REGEXP audience filter. expression");
                    return null;
                }
            case 2:
                zStartsWith = str.startsWith(strZzd);
                break;
            case 3:
                zStartsWith = str.endsWith(strZzd);
                break;
            case 4:
                zStartsWith = str.contains(strZzd);
                break;
            case 5:
                zStartsWith = str.equals(strZzd);
                break;
            case 6:
                if (listZze == null) {
                    return null;
                }
                zStartsWith = listZze.contains(str);
                break;
            default:
                return null;
        }
        return Boolean.valueOf(zStartsWith);
    }

    public static Boolean f(Boolean bool, boolean z10) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z10);
    }

    public abstract int a();

    public abstract boolean b();

    public abstract boolean c();
}
