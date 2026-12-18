package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import wa.k4;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfau implements zzfat {
    private final Object[] zza;

    /* JADX WARN: Code duplicated, block: B:17:0x0066  */
    /* JADX WARN: Code duplicated, block: B:20:0x0078  */
    /* JADX WARN: Code duplicated, block: B:22:0x007c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0084  */
    /* JADX WARN: Code duplicated, block: B:26:0x008f  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00db  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:50:0x0104  */
    /* JADX WARN: Code duplicated, block: B:53:0x0115  */
    /* JADX WARN: Code duplicated, block: B:55:0x0119  */
    /* JADX WARN: Code duplicated, block: B:56:0x0121  */
    /* JADX WARN: Code duplicated, block: B:59:0x012c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0139  */
    /* JADX WARN: Code duplicated, block: B:65:0x0146  */
    /* JADX WARN: Code duplicated, block: B:68:0x0157  */
    /* JADX WARN: Code duplicated, block: B:71:0x0168  */
    /* JADX WARN: Code duplicated, block: B:74:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0177  */
    /* JADX WARN: Code duplicated, block: B:76:0x0181  */
    public zzfau(z3 z3Var, String str, int i10, String str2, k4 k4Var) {
        List list;
        Location location;
        List list2;
        String string;
        HashSet hashSet = new HashSet(Arrays.asList(str2.split(",")));
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        arrayList.add(str);
        if (hashSet.contains("networkType")) {
            arrayList.add(Integer.valueOf(i10));
        }
        if (hashSet.contains("birthday")) {
            arrayList.add(Long.valueOf(z3Var.f17825b));
        }
        if (!hashSet.contains("extras")) {
            string = hashSet.contains("npa") ? z3Var.f17826c.getString("npa") : string;
            if (hashSet.contains("gender")) {
                arrayList.add(Integer.valueOf(z3Var.d));
            }
            if (hashSet.contains("keywords")) {
                list2 = z3Var.f17827e;
                if (list2 != null) {
                    arrayList.add(list2.toString());
                } else {
                    arrayList.add(null);
                }
            }
            if (hashSet.contains("isTestDevice")) {
                arrayList.add(Boolean.valueOf(z3Var.f17828f));
            }
            if (hashSet.contains("tagForChildDirectedTreatment")) {
                arrayList.add(Integer.valueOf(z3Var.f17829g));
            }
            if (hashSet.contains("manualImpressionsEnabled")) {
                arrayList.add(Boolean.valueOf(z3Var.f17830h));
            }
            if (hashSet.contains("publisherProvidedId")) {
                arrayList.add(z3Var.f17831i);
            }
            if (hashSet.contains("location")) {
                location = z3Var.f17833k;
                if (location != null) {
                    arrayList.add(location.toString());
                } else {
                    arrayList.add(null);
                }
            }
            if (hashSet.contains("contentUrl")) {
                arrayList.add(z3Var.f17834l);
            }
            if (hashSet.contains("networkExtras")) {
                arrayList.add(zza(z3Var.f17835m));
            }
            if (hashSet.contains("customTargeting")) {
                arrayList.add(zza(z3Var.f17836n));
            }
            if (hashSet.contains("categoryExclusions")) {
                list = z3Var.f17837o;
                if (list != null) {
                    arrayList.add(list.toString());
                } else {
                    arrayList.add(null);
                }
            }
            if (hashSet.contains("requestAgent")) {
                arrayList.add(z3Var.f17838p);
            }
            if (hashSet.contains("requestPackage")) {
                arrayList.add(z3Var.f17839q);
            }
            if (hashSet.contains("isDesignedForFamilies")) {
                arrayList.add(Boolean.valueOf(z3Var.f17840r));
            }
            if (hashSet.contains("tagForUnderAgeOfConsent")) {
                arrayList.add(Integer.valueOf(z3Var.t));
            }
            if (hashSet.contains("maxAdContentRating")) {
                arrayList.add(z3Var.f17842u);
            }
            if (hashSet.contains("orientation")) {
                if (k4Var != null) {
                    arrayList.add(Integer.valueOf(k4Var.f17707a));
                } else {
                    arrayList.add(null);
                }
            }
            this.zza = arrayList.toArray();
        }
        string = zza(z3Var.f17826c);
        arrayList.add(string);
        if (hashSet.contains("gender")) {
            arrayList.add(Integer.valueOf(z3Var.d));
        }
        if (hashSet.contains("keywords")) {
            list2 = z3Var.f17827e;
            if (list2 != null) {
                arrayList.add(list2.toString());
            } else {
                arrayList.add(null);
            }
        }
        if (hashSet.contains("isTestDevice")) {
            arrayList.add(Boolean.valueOf(z3Var.f17828f));
        }
        if (hashSet.contains("tagForChildDirectedTreatment")) {
            arrayList.add(Integer.valueOf(z3Var.f17829g));
        }
        if (hashSet.contains("manualImpressionsEnabled")) {
            arrayList.add(Boolean.valueOf(z3Var.f17830h));
        }
        if (hashSet.contains("publisherProvidedId")) {
            arrayList.add(z3Var.f17831i);
        }
        if (hashSet.contains("location")) {
            location = z3Var.f17833k;
            if (location != null) {
                arrayList.add(location.toString());
            } else {
                arrayList.add(null);
            }
        }
        if (hashSet.contains("contentUrl")) {
            arrayList.add(z3Var.f17834l);
        }
        if (hashSet.contains("networkExtras")) {
            arrayList.add(zza(z3Var.f17835m));
        }
        if (hashSet.contains("customTargeting")) {
            arrayList.add(zza(z3Var.f17836n));
        }
        if (hashSet.contains("categoryExclusions")) {
            list = z3Var.f17837o;
            if (list != null) {
                arrayList.add(list.toString());
            } else {
                arrayList.add(null);
            }
        }
        if (hashSet.contains("requestAgent")) {
            arrayList.add(z3Var.f17838p);
        }
        if (hashSet.contains("requestPackage")) {
            arrayList.add(z3Var.f17839q);
        }
        if (hashSet.contains("isDesignedForFamilies")) {
            arrayList.add(Boolean.valueOf(z3Var.f17840r));
        }
        if (hashSet.contains("tagForUnderAgeOfConsent")) {
            arrayList.add(Integer.valueOf(z3Var.t));
        }
        if (hashSet.contains("maxAdContentRating")) {
            arrayList.add(z3Var.f17842u);
        }
        if (hashSet.contains("orientation")) {
            if (k4Var != null) {
                arrayList.add(Integer.valueOf(k4Var.f17707a));
            } else {
                arrayList.add(null);
            }
        }
        this.zza = arrayList.toArray();
    }

    private static String zza(Bundle bundle) {
        String strZza;
        if (bundle == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        while (it.hasNext()) {
            Object obj = bundle.get((String) it.next());
            if (obj == null) {
                strZza = "null";
            } else {
                strZza = obj instanceof Bundle ? zza((Bundle) obj) : obj.toString();
            }
            sb2.append(strZza);
        }
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfat
    public final boolean equals(Object obj) {
        if (obj instanceof zzfau) {
            return Arrays.equals(this.zza, ((zzfau) obj).zza);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfat
    public final int hashCode() {
        return Arrays.hashCode(this.zza);
    }

    public final String toString() {
        return "[PoolKey#" + Arrays.hashCode(this.zza) + " " + Arrays.toString(this.zza) + "]";
    }
}
