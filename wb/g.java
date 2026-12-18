package wb;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzah;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f17994b = new g(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumMap f17995a;

    public g(Boolean bool, Boolean bool2) {
        EnumMap enumMap = new EnumMap(zzah.class);
        this.f17995a = enumMap;
        enumMap.put(zzah.AD_STORAGE, bool);
        enumMap.put(zzah.ANALYTICS_STORAGE, bool2);
    }

    public g(EnumMap enumMap) {
        EnumMap enumMap2 = new EnumMap(zzah.class);
        this.f17995a = enumMap2;
        enumMap2.putAll(enumMap);
    }

    public static g a(Bundle bundle) {
        if (bundle == null) {
            return f17994b;
        }
        EnumMap enumMap = new EnumMap(zzah.class);
        for (zzah zzahVar : zzah.values()) {
            String string = bundle.getString(zzahVar.zzd);
            Boolean bool = null;
            if (string != null) {
                if (string.equals("granted")) {
                    bool = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    bool = Boolean.FALSE;
                }
            }
            enumMap.put(zzahVar, bool);
        }
        return new g(enumMap);
    }

    public static g b(String str) {
        EnumMap enumMap = new EnumMap(zzah.class);
        if (str != null) {
            int i10 = 0;
            while (true) {
                zzah[] zzahVarArr = zzah.zzc;
                int length = zzahVarArr.length;
                if (i10 >= 2) {
                    break;
                }
                zzah zzahVar = zzahVarArr[i10];
                int i11 = i10 + 2;
                if (i11 < str.length()) {
                    char cCharAt = str.charAt(i11);
                    Boolean bool = null;
                    if (cCharAt != '-') {
                        if (cCharAt == '0') {
                            bool = Boolean.FALSE;
                        } else if (cCharAt == '1') {
                            bool = Boolean.TRUE;
                        }
                    }
                    enumMap.put(zzahVar, bool);
                }
                i10++;
            }
        }
        return new g(enumMap);
    }

    public final g c(g gVar) {
        EnumMap enumMap = new EnumMap(zzah.class);
        for (zzah zzahVar : zzah.values()) {
            Boolean boolValueOf = (Boolean) this.f17995a.get(zzahVar);
            Boolean bool = (Boolean) gVar.f17995a.get(zzahVar);
            if (boolValueOf == null) {
                boolValueOf = bool;
            } else if (bool != null) {
                boolValueOf = Boolean.valueOf(boolValueOf.booleanValue() && bool.booleanValue());
            }
            enumMap.put(zzahVar, boolValueOf);
        }
        return new g(enumMap);
    }

    public final g d(g gVar) {
        EnumMap enumMap = new EnumMap(zzah.class);
        for (zzah zzahVar : zzah.values()) {
            Boolean bool = (Boolean) this.f17995a.get(zzahVar);
            if (bool == null) {
                bool = (Boolean) gVar.f17995a.get(zzahVar);
            }
            enumMap.put(zzahVar, bool);
        }
        return new g(enumMap);
    }

    public final String e() {
        StringBuilder sb2 = new StringBuilder("G1");
        zzah[] zzahVarArr = zzah.zzc;
        int length = zzahVarArr.length;
        for (int i10 = 0; i10 < 2; i10++) {
            Boolean bool = (Boolean) this.f17995a.get(zzahVarArr[i10]);
            sb2.append(bool == null ? '-' : bool.booleanValue() ? '1' : '0');
        }
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        char c4;
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        zzah[] zzahVarArrValues = zzah.values();
        int length = zzahVarArrValues.length;
        int i10 = 0;
        while (true) {
            char c10 = 1;
            if (i10 >= length) {
                return true;
            }
            zzah zzahVar = zzahVarArrValues[i10];
            Boolean bool = (Boolean) this.f17995a.get(zzahVar);
            if (bool == null) {
                c4 = 0;
            } else {
                c4 = bool.booleanValue() ? (char) 1 : (char) 2;
            }
            Boolean bool2 = (Boolean) gVar.f17995a.get(zzahVar);
            if (bool2 == null) {
                c10 = 0;
            } else if (!bool2.booleanValue()) {
                c10 = 2;
            }
            if (c4 != c10) {
                return false;
            }
            i10++;
        }
    }

    public final boolean f(zzah zzahVar) {
        Boolean bool = (Boolean) this.f17995a.get(zzahVar);
        return bool == null || bool.booleanValue();
    }

    public final boolean g(g gVar, zzah... zzahVarArr) {
        for (zzah zzahVar : zzahVarArr) {
            Boolean bool = (Boolean) this.f17995a.get(zzahVar);
            Boolean bool2 = (Boolean) gVar.f17995a.get(zzahVar);
            Boolean bool3 = Boolean.FALSE;
            if (bool == bool3 && bool2 != bool3) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = 17;
        for (Boolean bool : this.f17995a.values()) {
            i10 = (i10 * 31) + (bool == null ? 0 : bool.booleanValue() ? 1 : 2);
        }
        return i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("settings: ");
        zzah[] zzahVarArrValues = zzah.values();
        int length = zzahVarArrValues.length;
        for (int i10 = 0; i10 < length; i10++) {
            zzah zzahVar = zzahVarArrValues[i10];
            if (i10 != 0) {
                sb2.append(", ");
            }
            sb2.append(zzahVar.name());
            sb2.append("=");
            Boolean bool = (Boolean) this.f17995a.get(zzahVar);
            sb2.append(bool == null ? "uninitialized" : true != bool.booleanValue() ? "denied" : "granted");
        }
        return sb2.toString();
    }
}
