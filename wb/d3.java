package wb;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class d3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicReference f17917b = new AtomicReference();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReference f17918c = new AtomicReference();
    public static final AtomicReference d = new AtomicReference();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r1.b f17919a;

    public d3(r1.b bVar) {
        this.f17919a = bVar;
    }

    public static final String g(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        com.google.android.gms.common.internal.l.h(atomicReference);
        com.google.android.gms.common.internal.l.b(strArr.length == strArr2.length);
        for (int i10 = 0; i10 < strArr.length; i10++) {
            Object obj = strArr[i10];
            if (str == obj || str.equals(obj)) {
                synchronized (atomicReference) {
                    String[] strArr3 = (String[]) atomicReference.get();
                    if (strArr3 == null) {
                        strArr3 = new String[strArr2.length];
                        atomicReference.set(strArr3);
                    }
                    str2 = strArr3[i10];
                    if (str2 == null) {
                        str2 = strArr2[i10] + "(" + strArr[i10] + ")";
                        strArr3[i10] = str2;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    public final String a(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sbH = a.a.h("[");
        for (Object obj : objArr) {
            String strB = obj instanceof Bundle ? b((Bundle) obj) : String.valueOf(obj);
            if (strB != null) {
                if (sbH.length() != 1) {
                    sbH.append(", ");
                }
                sbH.append(strB);
            }
        }
        sbH.append("]");
        return sbH.toString();
    }

    public final String b(Bundle bundle) {
        String strA;
        if (bundle == null) {
            return null;
        }
        if (!this.f17919a.a()) {
            return bundle.toString();
        }
        StringBuilder sbH = a.a.h("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sbH.length() != 8) {
                sbH.append(", ");
            }
            sbH.append(e(str));
            sbH.append("=");
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strA = a(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strA = a((Object[]) obj);
            } else {
                strA = obj instanceof ArrayList ? a(((ArrayList) obj).toArray()) : String.valueOf(obj);
            }
            sbH.append(strA);
        }
        sbH.append("}]");
        return sbH.toString();
    }

    public final String c(s sVar) {
        String string;
        r1.b bVar = this.f17919a;
        if (!bVar.a()) {
            return sVar.toString();
        }
        StringBuilder sb2 = new StringBuilder("origin=");
        sb2.append(sVar.f18299c);
        sb2.append(",name=");
        sb2.append(d(sVar.f18297a));
        sb2.append(",params=");
        q qVar = sVar.f18298b;
        if (qVar == null) {
            string = null;
        } else {
            string = !bVar.a() ? qVar.toString() : b(qVar.s());
        }
        sb2.append(string);
        return sb2.toString();
    }

    public final String d(String str) {
        if (str == null) {
            return null;
        }
        return !this.f17919a.a() ? str : g(str, a0.b.f88a0, a0.b.Y, f17917b);
    }

    public final String e(String str) {
        if (str == null) {
            return null;
        }
        return !this.f17919a.a() ? str : g(str, a.m.G, a.m.F, f17918c);
    }

    public final String f(String str) {
        if (str == null) {
            return null;
        }
        if (this.f17919a.a()) {
            return str.startsWith("_exp_") ? androidx.appcompat.widget.wps.fc.codec.a.i("experiment_id(", str, ")") : g(str, rb.a.c0, rb.a.f15828b0, d);
        }
        return str;
    }
}
