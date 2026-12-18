package com.google.android.gms.internal.ads;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
final class zzgry {
    private static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static String zza(zzgrw zzgrwVar, String str) {
        StringBuilder sbK = a.a.k("# ", str);
        zzd(zzgrwVar, sbK, 0);
        return sbK.toString();
    }

    public static void zzb(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                zzb(sb2, i10, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                zzb(sb2, i10, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        zzc(i10, sb2);
        if (!str.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Character.toLowerCase(str.charAt(0)));
            for (int i11 = 1; i11 < str.length(); i11++) {
                char cCharAt = str.charAt(i11);
                if (Character.isUpperCase(cCharAt)) {
                    sb3.append("_");
                }
                sb3.append(Character.toLowerCase(cCharAt));
            }
            str = sb3.toString();
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            sb2.append(zzgte.zza(zzgpe.zzx((String) obj)));
            sb2.append('\"');
            return;
        }
        if (obj instanceof zzgpe) {
            sb2.append(": \"");
            sb2.append(zzgte.zza((zzgpe) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof zzgqm) {
            sb2.append(" {");
            zzd((zzgqm) obj, sb2, i10 + 2);
            sb2.append("\n");
            zzc(i10, sb2);
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj);
            return;
        }
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i12 = i10 + 2;
        zzb(sb2, i12, "key", entry.getKey());
        zzb(sb2, i12, "value", entry.getValue());
        sb2.append("\n");
        zzc(i10, sb2);
        sb2.append("}");
    }

    private static void zzc(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(zza, 0, i11);
            i10 -= i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01f4  */
    private static void zzd(zzgrw zzgrwVar, StringBuilder sb2, int i10) {
        int i11;
        Object obj;
        Method method;
        String strSubstring;
        Object objZzaP;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zzgrwVar.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i12 = 0;
        while (true) {
            i11 = 3;
            if (i12 >= length) {
                break;
            }
            Method method3 = declaredMethods[i12];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i12++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring2 = ((String) entry.getKey()).substring(i11);
            if (!strSubstring2.endsWith("List") || strSubstring2.endsWith("OrBuilderList") || strSubstring2.equals("List") || (method2 = (Method) entry.getValue()) == null || !method2.getReturnType().equals(List.class)) {
                if (strSubstring2.endsWith("Map") && !strSubstring2.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                    strSubstring = strSubstring2.substring(0, strSubstring2.length() - 3);
                    objZzaP = zzgqm.zzaP(method, zzgrwVar, new Object[0]);
                } else if (hashSet.contains("set".concat(strSubstring2)) && (!strSubstring2.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring2.substring(0, strSubstring2.length() - 5)))))) {
                    Method method4 = (Method) entry.getValue();
                    Method method5 = (Method) map.get("has".concat(strSubstring2));
                    if (method4 != null) {
                        Object objZzaP2 = zzgqm.zzaP(method4, zzgrwVar, new Object[0]);
                        if (method5 == null) {
                            if (objZzaP2 instanceof Boolean) {
                                if (((Boolean) objZzaP2).booleanValue()) {
                                    zzb(sb2, i10, strSubstring2, objZzaP2);
                                }
                            } else if (objZzaP2 instanceof Integer) {
                                if (((Integer) objZzaP2).intValue() != 0) {
                                    zzb(sb2, i10, strSubstring2, objZzaP2);
                                }
                            } else if (objZzaP2 instanceof Float) {
                                if (Float.floatToRawIntBits(((Float) objZzaP2).floatValue()) != 0) {
                                    zzb(sb2, i10, strSubstring2, objZzaP2);
                                }
                            } else if (!(objZzaP2 instanceof Double)) {
                                if (objZzaP2 instanceof String) {
                                    obj = "";
                                } else if (objZzaP2 instanceof zzgpe) {
                                    obj = zzgpe.zzb;
                                } else if (objZzaP2 instanceof zzgrw) {
                                    if (objZzaP2 != ((zzgrw) objZzaP2).zzbf()) {
                                        zzb(sb2, i10, strSubstring2, objZzaP2);
                                    }
                                } else if (!(objZzaP2 instanceof Enum) || ((Enum) objZzaP2).ordinal() != 0) {
                                    zzb(sb2, i10, strSubstring2, objZzaP2);
                                }
                                if (!objZzaP2.equals(obj)) {
                                    zzb(sb2, i10, strSubstring2, objZzaP2);
                                }
                            } else if (Double.doubleToRawLongBits(((Double) objZzaP2).doubleValue()) != 0) {
                                zzb(sb2, i10, strSubstring2, objZzaP2);
                            }
                        } else if (((Boolean) zzgqm.zzaP(method5, zzgrwVar, new Object[0])).booleanValue()) {
                            zzb(sb2, i10, strSubstring2, objZzaP2);
                        }
                    }
                }
                i11 = 3;
            } else {
                strSubstring = strSubstring2.substring(0, strSubstring2.length() - 4);
                objZzaP = zzgqm.zzaP(method2, zzgrwVar, new Object[0]);
            }
            zzb(sb2, i10, strSubstring, objZzaP);
            i11 = 3;
        }
        if (zzgrwVar instanceof zzgqj) {
            throw null;
        }
        zzgth zzgthVar = ((zzgqm) zzgrwVar).zzc;
        if (zzgthVar != null) {
            zzgthVar.zzi(sb2, i10);
        }
    }
}
