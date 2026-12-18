package wb;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.ads.ADRequestList;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.internal.measurement.zzpn;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class k7 extends w4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f18108g = {"firebase_", "google_", "ga_"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f18109h = {"_err"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SecureRandom f18110c;
    public final AtomicLong d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f18112f;

    public k7(l4 l4Var) {
        super(l4Var);
        this.f18112f = null;
        this.d = new AtomicLong(0L);
    }

    public static boolean M(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    public static boolean P(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    public static boolean Q(String str) {
        com.google.android.gms.common.internal.l.e(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public static boolean R(Context context) {
        ActivityInfo receiverInfo;
        com.google.android.gms.common.internal.l.h(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static boolean S(Context context) {
        com.google.android.gms.common.internal.l.h(context);
        return Z(context, Build.VERSION.SDK_INT >= 24 ? "com.google.android.gms.measurement.AppMeasurementJobService" : "com.google.android.gms.measurement.AppMeasurementService");
    }

    public static boolean T(String str, String str2, String str3, String str4) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            com.google.android.gms.common.internal.l.h(str);
            return !str.equals(str2);
        }
        if (zIsEmpty && zIsEmpty2) {
            if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                return !TextUtils.isEmpty(str4);
            }
            return !str3.equals(str4);
        }
        if (zIsEmpty) {
            return TextUtils.isEmpty(str3) || !str3.equals(str4);
        }
        if (TextUtils.isEmpty(str4)) {
            return false;
        }
        return TextUtils.isEmpty(str3) || !str3.equals(str4);
    }

    public static byte[] U(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    public static final boolean V(int i10, Bundle bundle) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i10);
        return true;
    }

    public static boolean Y(String str, String[] strArr) {
        com.google.android.gms.common.internal.l.h(strArr);
        for (int i10 = 0; i10 < strArr.length; i10++) {
            Object obj = strArr[i10];
            if (str == obj || (str != null && str.equals(obj))) {
                return true;
            }
        }
        return false;
    }

    public static boolean Z(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) == null || !serviceInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static long g0(byte[] bArr) {
        com.google.android.gms.common.internal.l.h(bArr);
        int length = bArr.length;
        int i10 = 0;
        com.google.android.gms.common.internal.l.k(length > 0);
        long j10 = 0;
        for (int i11 = length - 1; i11 >= 0 && i11 >= bArr.length - 8; i11--) {
            j10 += (((long) bArr[i11]) & 255) << i10;
            i10 += 8;
        }
        return j10;
    }

    public static String j(int i10, String str, boolean z10) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i10) {
            return str;
        }
        if (z10) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i10))).concat("...");
        }
        return null;
    }

    public static MessageDigest k() {
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static ArrayList m(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", cVar.f17891a);
            bundle.putString("origin", cVar.f17892b);
            bundle.putLong("creation_timestamp", cVar.d);
            bundle.putString("name", cVar.f17893c.f18010b);
            Object objS = cVar.f17893c.s();
            com.google.android.gms.common.internal.l.h(objS);
            a0.a.U(bundle, objS);
            bundle.putBoolean("active", cVar.f17894e);
            String str = cVar.f17895f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            s sVar = cVar.f17896g;
            if (sVar != null) {
                bundle.putString("timed_out_event_name", sVar.f18297a);
                q qVar = sVar.f18298b;
                if (qVar != null) {
                    bundle.putBundle("timed_out_event_params", qVar.s());
                }
            }
            bundle.putLong("trigger_timeout", cVar.f17897h);
            s sVar2 = cVar.f17898i;
            if (sVar2 != null) {
                bundle.putString("triggered_event_name", sVar2.f18297a);
                q qVar2 = sVar2.f18298b;
                if (qVar2 != null) {
                    bundle.putBundle("triggered_event_params", qVar2.s());
                }
            }
            bundle.putLong("triggered_timestamp", cVar.f17893c.f18011c);
            bundle.putLong("time_to_live", cVar.f17899j);
            s sVar3 = cVar.f17900k;
            if (sVar3 != null) {
                bundle.putString("expired_event_name", sVar3.f18297a);
                q qVar3 = sVar3.f18298b;
                if (qVar3 != null) {
                    bundle.putBundle("expired_event_params", qVar3.s());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static void p(s5 s5Var, Bundle bundle, boolean z10) {
        if (bundle != null && s5Var != null) {
            if (!bundle.containsKey("_sc") || z10) {
                String str = s5Var.f18307a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = s5Var.f18308b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", s5Var.f18309c);
                return;
            }
            z10 = false;
        }
        if (bundle != null && s5Var == null && z10) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    public static void t(j7 j7Var, String str, int i10, String str2, String str3, int i11) {
        Bundle bundle = new Bundle();
        V(i10, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i10 == 6 || i10 == 7 || i10 == 2) {
            bundle.putLong("_el", i11);
        }
        j7Var.f(bundle, str);
    }

    public final void A(zzcf zzcfVar, long j10) {
        Bundle bundle = new Bundle();
        bundle.putLong(ADRequestList.ORDER_R, j10);
        try {
            zzcfVar.zze(bundle);
        } catch (RemoteException e4) {
            i3 i3Var = this.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18038i.b(e4, "Error returning long value to wrapper");
        }
    }

    public final void B(String str, zzcf zzcfVar) {
        Bundle bundle = new Bundle();
        bundle.putString(ADRequestList.ORDER_R, str);
        try {
            zzcfVar.zze(bundle);
        } catch (RemoteException e4) {
            i3 i3Var = this.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18038i.b(e4, "Error returning string value to wrapper");
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0034  */
    public final void C(String str, String str2, Bundle bundle, List list, boolean z10) {
        int i10;
        int iD0;
        int iF;
        String str3;
        if (bundle == null) {
            return;
        }
        l4 l4Var = this.f18367a;
        f fVar = l4Var.f18129g;
        zzpn.zzc();
        String str4 = null;
        if (fVar.f18367a.f18129g.k(null, w2.f18410t0)) {
            k7 k7Var = fVar.f18367a.f18134l;
            l4.e(k7Var);
            if (k7Var.O(231100000)) {
                i10 = 35;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        int i11 = 0;
        for (String str5 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str5)) {
                iD0 = !z10 ? d0(str5) : 0;
                if (iD0 == 0) {
                    iD0 = c0(str5);
                }
            } else {
                iD0 = 0;
            }
            if (iD0 != 0) {
                o(bundle, iD0, str5, iD0 == 3 ? str5 : str4);
                bundle.remove(str5);
                str3 = str4;
                i10 = i10;
            } else {
                boolean zM = M(bundle.get(str5));
                i3 i3Var = l4Var.f18131i;
                if (zM) {
                    l4.g(i3Var);
                    i3Var.f18040k.d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str, str2, str5);
                    iF = 22;
                } else {
                    iF = F(str, str5, bundle.get(str5), bundle, list, z10, false);
                }
                if (iF != 0 && !"_ev".equals(str5)) {
                    o(bundle, iF, str5, bundle.get(str5));
                    bundle.remove(str5);
                } else if (Q(str5) && !Y(str5, a.m.I)) {
                    int i12 = i11 + 1;
                    boolean zO = O(231100000);
                    d3 d3Var = l4Var.f18135m;
                    int i13 = 23;
                    if (zO) {
                        if (i12 > i10) {
                            zzpn.zzc();
                            str3 = null;
                            if (l4Var.f18129g.k(null, w2.f18410t0)) {
                                l4.g(i3Var);
                                i3Var.f18037h.c(d3Var.d(str), "Item can't contain more than " + i10 + " item-scoped custom params", d3Var.b(bundle));
                                i13 = 28;
                            } else {
                                l4.g(i3Var);
                                i3Var.f18037h.c(d3Var.d(str), "Item cannot contain custom parameters", d3Var.b(bundle));
                            }
                            V(i13, bundle);
                            bundle.remove(str5);
                        }
                        i11 = i12;
                    } else {
                        l4.g(i3Var);
                        i3Var.f18037h.c(d3Var.d(str), "Item array not supported on client's version of Google Play Services (Android Only)", d3Var.b(bundle));
                        V(23, bundle);
                        bundle.remove(str5);
                    }
                    str3 = null;
                    i11 = i12;
                }
                str3 = null;
            }
            i10 = i10;
            str4 = str3;
        }
    }

    public final boolean D(String str, String str2) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        l4 l4Var = this.f18367a;
        if (!zIsEmpty) {
            com.google.android.gms.common.internal.l.h(str);
            if (str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                return true;
            }
            if (TextUtils.isEmpty(l4Var.f18125b)) {
                i3 i3Var = l4Var.f18131i;
                l4.g(i3Var);
                i3Var.f18037h.b(i3.l(str), "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id");
            }
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(l4Var.f18125b)) {
                i3 i3Var2 = l4Var.f18131i;
                l4.g(i3Var2);
                i3Var2.f18037h.a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
            return false;
        }
        com.google.android.gms.common.internal.l.h(str2);
        if (str2.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
            return true;
        }
        i3 i3Var3 = l4Var.f18131i;
        l4.g(i3Var3);
        i3Var3.f18037h.b(i3.l(str2), "Invalid admob_app_id. Analytics disabled.");
        return false;
    }

    public final boolean E(int i10, String str, String str2) {
        l4 l4Var = this.f18367a;
        if (str2 == null) {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18037h.b(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i10) {
            return true;
        }
        i3 i3Var2 = l4Var.f18131i;
        l4.g(i3Var2);
        i3Var2.f18037h.d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i10), str2);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    public final int F(String str, String str2, Object obj, Bundle bundle, List list, boolean z10, boolean z11) {
        int i10;
        int i11;
        i3 i3Var;
        Object obj2;
        String str3;
        int size;
        b();
        boolean zM = M(obj);
        l4 l4Var = this.f18367a;
        if (!zM) {
            i10 = 0;
        } else {
            if (!z11) {
                return 21;
            }
            if (!Y(str2, a.m.H)) {
                return 20;
            }
            j6 j6VarP = l4Var.p();
            j6VarP.b();
            j6VarP.c();
            if (j6VarP.k()) {
                k7 k7Var = j6VarP.f18367a.f18134l;
                l4.e(k7Var);
                if (k7Var.f0() < 200900) {
                    return 25;
                }
            }
            boolean z12 = obj instanceof Parcelable[];
            if (z12) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            } else {
                i10 = 0;
            }
            if (size > 200) {
                i3 i3Var2 = l4Var.f18131i;
                l4.g(i3Var2);
                i3Var2.f18040k.d("Parameter array is too long; discarded. Value kind, name, array length", "param", str2, Integer.valueOf(size));
                if (z12) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str2, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str2, new ArrayList<>(arrayList.subList(0, 200)));
                    }
                }
                i10 = 17;
            } else {
                i10 = 0;
            }
        }
        if (P(str) || P(str2)) {
            l4Var.getClass();
            i11 = 256;
        } else {
            l4Var.getClass();
            i11 = 100;
        }
        if (I("param", str2, i11, obj)) {
            return i10;
        }
        if (!z11) {
            return 4;
        }
        if (obj instanceof Bundle) {
            C(str, str2, (Bundle) obj, list, z10);
        } else if (obj instanceof Parcelable[]) {
            for (Parcelable parcelable : (Parcelable[]) obj) {
                if (!(parcelable instanceof Bundle)) {
                    i3Var = l4Var.f18131i;
                    l4.g(i3Var);
                    obj2 = parcelable.getClass();
                    str3 = "All Parcelable[] elements must be of type Bundle. Value type, name";
                    i3Var.f18040k.c(obj2, str3, str2);
                    return 4;
                }
                C(str, str2, (Bundle) parcelable, list, z10);
            }
        } else {
            if (!(obj instanceof ArrayList)) {
                return 4;
            }
            ArrayList arrayList2 = (ArrayList) obj;
            int size2 = arrayList2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                Object obj3 = arrayList2.get(i12);
                if (!(obj3 instanceof Bundle)) {
                    i3Var = l4Var.f18131i;
                    l4.g(i3Var);
                    obj2 = obj3 != null ? obj3.getClass() : "null";
                    str3 = "All ArrayList elements must be of type Bundle. Value type, name";
                    i3Var.f18040k.c(obj2, str3, str2);
                    return 4;
                }
                C(str, str2, (Bundle) obj3, list, z10);
            }
        }
        return i10;
    }

    public final void G() {
        b();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                i3 i3Var = this.f18367a.f18131i;
                l4.g(i3Var);
                i3Var.f18038i.a("Utils falling back to Random for random id");
            }
        }
        this.d.set(jNextLong);
    }

    public final boolean H(String str, String[] strArr, String[] strArr2, String str2) {
        l4 l4Var = this.f18367a;
        if (str2 == null) {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18037h.b(str, "Name is required and can't be null. Type");
            return false;
        }
        String[] strArr3 = f18108g;
        for (int i10 = 0; i10 < 3; i10++) {
            if (str2.startsWith(strArr3[i10])) {
                i3 i3Var2 = l4Var.f18131i;
                l4.g(i3Var2);
                i3Var2.f18037h.c(str, "Name starts with reserved prefix. Type, name", str2);
                return false;
            }
        }
        if (strArr == null || !Y(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && Y(str2, strArr2)) {
            return true;
        }
        i3 i3Var3 = l4Var.f18131i;
        l4.g(i3Var3);
        i3Var3.f18037h.c(str, "Name is reserved. Type, name", str2);
        return false;
    }

    public final boolean I(String str, String str2, int i10, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String string = obj.toString();
            if (string.codePointCount(0, string.length()) > i10) {
                i3 i3Var = this.f18367a.f18131i;
                l4.g(i3Var);
                i3Var.f18040k.d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(string.length()));
                return false;
            }
        }
        return true;
    }

    public final boolean J(String str, String str2) {
        l4 l4Var = this.f18367a;
        if (str2 == null) {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18037h.b(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            i3 i3Var2 = l4Var.f18131i;
            l4.g(i3Var2);
            i3Var2.f18037h.b(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            if (iCodePointAt != 95) {
                i3 i3Var3 = l4Var.f18131i;
                l4.g(i3Var3);
                i3Var3.f18037h.c(str, "Name must start with a letter or _ (underscore). Type, name", str2);
                return false;
            }
            iCodePointAt = 95;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                i3 i3Var4 = l4Var.f18131i;
                l4.g(i3Var4);
                i3Var4.f18037h.c(str, "Name must consist of letters, digits or _ (underscores). Type, name", str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final boolean K(String str, String str2) {
        l4 l4Var = this.f18367a;
        if (str2 == null) {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18037h.b(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            i3 i3Var2 = l4Var.f18131i;
            l4.g(i3Var2);
            i3Var2.f18037h.b(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            i3 i3Var3 = l4Var.f18131i;
            l4.g(i3Var3);
            i3Var3.f18037h.c(str, "Name must start with a letter. Type, name", str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                i3 i3Var4 = l4Var.f18131i;
                l4.g(i3Var4);
                i3Var4.f18037h.c(str, "Name must consist of letters, digits or _ (underscores). Type, name", str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final boolean L(String str) {
        b();
        l4 l4Var = this.f18367a;
        if (rb.c.a(l4Var.f18124a).f15850a.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        i3 i3Var = l4Var.f18131i;
        l4.g(i3Var);
        i3Var.f18042m.b(str, "Permission not granted");
        return false;
    }

    public final boolean N(Context context, String str) {
        i3 i3Var;
        String str2;
        Signature[] signatureArr;
        l4 l4Var = this.f18367a;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoB = rb.c.a(context).b(64, str);
            if (packageInfoB == null || (signatureArr = packageInfoB.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e4) {
            e = e4;
            i3Var = l4Var.f18131i;
            l4.g(i3Var);
            str2 = "Package name not found";
            i3Var.f18035f.b(e, str2);
            return true;
        } catch (CertificateException e10) {
            e = e10;
            i3Var = l4Var.f18131i;
            l4.g(i3Var);
            str2 = "Error obtaining certificate";
            i3Var.f18035f.b(e, str2);
            return true;
        }
    }

    public final boolean O(int i10) {
        Boolean bool = this.f18367a.p().f18084e;
        return f0() >= i10 / 1000 || !(bool == null || bool.booleanValue());
    }

    public final int W(String str) {
        boolean zEquals = "_ldl".equals(str);
        l4 l4Var = this.f18367a;
        if (zEquals) {
            l4Var.getClass();
            return 2048;
        }
        if ("_id".equals(str)) {
            l4Var.getClass();
            return 256;
        }
        boolean zEquals2 = "_lgclid".equals(str);
        l4Var.getClass();
        return zEquals2 ? 100 : 36;
    }

    public final Object X(int i10, Object obj, boolean z10, boolean z11) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return j(i10, obj.toString(), z10);
        }
        if (!z11 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleJ0 = j0((Bundle) parcelable);
                if (!bundleJ0.isEmpty()) {
                    arrayList.add(bundleJ0);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public final int a0(Object obj, String str) {
        int iW;
        String str2;
        if ("_ldl".equals(str)) {
            iW = W(str);
            str2 = "user property referrer";
        } else {
            iW = W(str);
            str2 = "user property";
        }
        return I(str2, str, iW, obj) ? 0 : 7;
    }

    public final int b0(String str) {
        if (!J("event", str)) {
            return 2;
        }
        if (!H("event", a0.b.Y, a0.b.Z, str)) {
            return 13;
        }
        this.f18367a.getClass();
        return !E(40, "event", str) ? 2 : 0;
    }

    @Override // wb.w4
    public final boolean c() {
        return true;
    }

    public final int c0(String str) {
        if (!J("event param", str)) {
            return 3;
        }
        if (!H("event param", null, null, str)) {
            return 14;
        }
        this.f18367a.getClass();
        return !E(40, "event param", str) ? 3 : 0;
    }

    public final int d0(String str) {
        if (!K("event param", str)) {
            return 3;
        }
        if (!H("event param", null, null, str)) {
            return 14;
        }
        this.f18367a.getClass();
        return !E(40, "event param", str) ? 3 : 0;
    }

    public final int e0(String str) {
        if (!J("user property", str)) {
            return 6;
        }
        if (!H("user property", rb.a.f15828b0, null, str)) {
            return 15;
        }
        this.f18367a.getClass();
        return !E(24, "user property", str) ? 6 : 0;
    }

    @EnsuresNonNull({"this.apkVersion"})
    public final int f0() {
        if (this.f18112f == null) {
            lb.f fVar = lb.f.f13924b;
            Context context = this.f18367a.f18124a;
            fVar.getClass();
            this.f18112f = Integer.valueOf(lb.f.a(context) / 1000);
        }
        return this.f18112f.intValue();
    }

    public final Object g(Object obj, String str) {
        boolean zEquals = "_ev".equals(str);
        l4 l4Var = this.f18367a;
        if (zEquals) {
            l4Var.getClass();
            return X(256, obj, true, true);
        }
        boolean zP = P(str);
        l4Var.getClass();
        return X(zP ? 256 : 100, obj, false, true);
    }

    public final Object h(Object obj, String str) {
        boolean zEquals = "_ldl".equals(str);
        int iW = W(str);
        return zEquals ? X(iW, obj, true, false) : X(iW, obj, false, false);
    }

    public final long h0() {
        long j10 = this.d.get();
        synchronized (this.d) {
            if (j10 != 0) {
                this.d.compareAndSet(-1L, 1L);
                return this.d.getAndIncrement();
            }
            long jNanoTime = System.nanoTime();
            this.f18367a.f18136n.getClass();
            long jNextLong = new Random(jNanoTime ^ System.currentTimeMillis()).nextLong();
            int i10 = this.f18111e + 1;
            this.f18111e = i10;
            return jNextLong + ((long) i10);
        }
    }

    public final String i() {
        byte[] bArr = new byte[16];
        l().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final Bundle i0(Uri uri, boolean z10) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                queryParameter = uri.getQueryParameter("utm_campaign");
                queryParameter2 = uri.getQueryParameter("utm_source");
                queryParameter3 = uri.getQueryParameter("utm_medium");
                queryParameter4 = uri.getQueryParameter("gclid");
                queryParameter5 = uri.getQueryParameter("utm_id");
                queryParameter6 = uri.getQueryParameter("dclid");
                queryParameter7 = uri.getQueryParameter("srsltid");
                queryParameter8 = z10 ? uri.getQueryParameter("sfmc_id") : null;
            } else {
                queryParameter = null;
                queryParameter2 = null;
                queryParameter3 = null;
                queryParameter4 = null;
                queryParameter5 = null;
                queryParameter6 = null;
                queryParameter7 = null;
                queryParameter8 = null;
            }
            if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4) && TextUtils.isEmpty(queryParameter5) && TextUtils.isEmpty(queryParameter6) && TextUtils.isEmpty(queryParameter7) && (!z10 || TextUtils.isEmpty(queryParameter8))) {
                return null;
            }
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(queryParameter)) {
                bundle.putString("campaign", queryParameter);
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString("source", queryParameter2);
            }
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString("medium", queryParameter3);
            }
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString("gclid", queryParameter4);
            }
            String queryParameter9 = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter9)) {
                bundle.putString("term", queryParameter9);
            }
            String queryParameter10 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter10)) {
                bundle.putString("content", queryParameter10);
            }
            String queryParameter11 = uri.getQueryParameter("aclid");
            if (!TextUtils.isEmpty(queryParameter11)) {
                bundle.putString("aclid", queryParameter11);
            }
            String queryParameter12 = uri.getQueryParameter("cp1");
            if (!TextUtils.isEmpty(queryParameter12)) {
                bundle.putString("cp1", queryParameter12);
            }
            String queryParameter13 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter13)) {
                bundle.putString("anid", queryParameter13);
            }
            if (!TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("campaign_id", queryParameter5);
            }
            if (!TextUtils.isEmpty(queryParameter6)) {
                bundle.putString("dclid", queryParameter6);
            }
            String queryParameter14 = uri.getQueryParameter("utm_source_platform");
            if (!TextUtils.isEmpty(queryParameter14)) {
                bundle.putString("source_platform", queryParameter14);
            }
            String queryParameter15 = uri.getQueryParameter("utm_creative_format");
            if (!TextUtils.isEmpty(queryParameter15)) {
                bundle.putString("creative_format", queryParameter15);
            }
            String queryParameter16 = uri.getQueryParameter("utm_marketing_tactic");
            if (!TextUtils.isEmpty(queryParameter16)) {
                bundle.putString("marketing_tactic", queryParameter16);
            }
            if (!TextUtils.isEmpty(queryParameter7)) {
                bundle.putString("srsltid", queryParameter7);
            }
            if (z10 && !TextUtils.isEmpty(queryParameter8)) {
                bundle.putString("sfmc_id", queryParameter8);
            }
            return bundle;
        } catch (UnsupportedOperationException e4) {
            i3 i3Var = this.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18038i.b(e4, "Install referrer url isn't a hierarchical URI");
            return null;
        }
    }

    public final Bundle j0(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objG = g(bundle.get(str), str);
                if (objG == null) {
                    l4 l4Var = this.f18367a;
                    i3 i3Var = l4Var.f18131i;
                    l4.g(i3Var);
                    i3Var.f18040k.b(l4Var.f18135m.e(str), "Param value can't be null");
                } else {
                    u(bundle2, str, objG);
                }
            }
        }
        return bundle2;
    }

    public final Bundle k0(String str, Bundle bundle, List list, boolean z10) {
        int iD0;
        boolean zY = Y(str, a0.b.f90b0);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        l4 l4Var = this.f18367a;
        k7 k7Var = l4Var.f18129g.f18367a.f18134l;
        l4.e(k7Var);
        int i10 = k7Var.O(201500000) ? 100 : 25;
        int i11 = 0;
        for (String str2 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str2)) {
                iD0 = !z10 ? d0(str2) : 0;
                if (iD0 == 0) {
                    iD0 = c0(str2);
                }
            } else {
                iD0 = 0;
            }
            if (iD0 != 0) {
                o(bundle2, iD0, str2, iD0 == 3 ? str2 : null);
                bundle2.remove(str2);
            } else {
                int iF = F(str, str2, bundle.get(str2), bundle2, list, z10, zY);
                if (iF == 17) {
                    o(bundle2, 17, str2, Boolean.FALSE);
                } else if (iF != 0 && !"_ev".equals(str2)) {
                    o(bundle2, iF, iF == 21 ? str : str2, bundle.get(str2));
                    bundle2.remove(str2);
                }
                if (Q(str2)) {
                    int i12 = i11 + 1;
                    if (i12 > i10) {
                        String strH = a.j.h("Event can't contain more than ", i10, " params");
                        i3 i3Var = l4Var.f18131i;
                        l4.g(i3Var);
                        d3 d3Var = l4Var.f18135m;
                        i3Var.f18037h.c(d3Var.d(str), strH, d3Var.b(bundle));
                        V(5, bundle2);
                        bundle2.remove(str2);
                    }
                    i11 = i12;
                }
            }
        }
        return bundle2;
    }

    @EnsuresNonNull({"this.secureRandom"})
    public final SecureRandom l() {
        b();
        if (this.f18110c == null) {
            this.f18110c = new SecureRandom();
        }
        return this.f18110c;
    }

    public final s l0(String str, Bundle bundle, String str2, long j10, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (b0(str) != 0) {
            l4 l4Var = this.f18367a;
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18035f.b(l4Var.f18135m.f(str), "Invalid conditional property event name");
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str2);
        Bundle bundleK0 = k0(str, bundle2, Collections.singletonList("_o"), true);
        if (z10) {
            bundleK0 = j0(bundleK0);
        }
        com.google.android.gms.common.internal.l.h(bundleK0);
        return new s(str, new q(bundleK0), str2, j10);
    }

    public final void n(Bundle bundle, long j10) {
        long j11 = bundle.getLong("_et");
        if (j11 != 0) {
            i3 i3Var = this.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18038i.b(Long.valueOf(j11), "Params already contained engagement");
        } else {
            j11 = 0;
        }
        bundle.putLong("_et", j10 + j11);
    }

    public final void o(Bundle bundle, int i10, String str, Object obj) {
        if (V(i10, bundle)) {
            this.f18367a.getClass();
            bundle.putString("_ev", j(40, str, true));
            if (obj != null) {
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    public final void q(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                k7 k7Var = this.f18367a.f18134l;
                l4.e(k7Var);
                k7Var.u(bundle, str, bundle2.get(str));
            }
        }
    }

    public final void r(Parcelable[] parcelableArr, int i10, boolean z10) {
        int i11;
        com.google.android.gms.common.internal.l.h(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i12 = 0;
            for (String str : new TreeSet(bundle.keySet())) {
                if (Q(str) && !Y(str, a.m.I) && (i12 = i12 + 1) > i10) {
                    l4 l4Var = this.f18367a;
                    if (z10) {
                        i3 i3Var = l4Var.f18131i;
                        l4.g(i3Var);
                        d3 d3Var = l4Var.f18135m;
                        i3Var.f18037h.c(d3Var.e(str), "Param can't contain more than " + i10 + " item-scoped custom parameters", d3Var.b(bundle));
                        i11 = 28;
                    } else {
                        i3 i3Var2 = l4Var.f18131i;
                        l4.g(i3Var2);
                        d3 d3Var2 = l4Var.f18135m;
                        i3Var2.f18037h.c(d3Var2.e(str), "Param cannot contain item-scoped custom parameters", d3Var2.b(bundle));
                        i11 = 23;
                    }
                    V(i11, bundle);
                    bundle.remove(str);
                }
            }
        }
    }

    public final void s(j3 j3Var, int i10) {
        Bundle bundle = j3Var.d;
        int i11 = 0;
        for (String str : new TreeSet(bundle.keySet())) {
            if (Q(str) && (i11 = i11 + 1) > i10) {
                String strH = a.j.h("Event can't contain more than ", i10, " params");
                l4 l4Var = this.f18367a;
                i3 i3Var = l4Var.f18131i;
                l4.g(i3Var);
                String str2 = j3Var.f18071a;
                d3 d3Var = l4Var.f18135m;
                i3Var.f18037h.c(d3Var.d(str2), strH, d3Var.b(bundle));
                V(5, bundle);
                bundle.remove(str);
            }
        }
    }

    public final void u(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
            return;
        }
        if (str != null) {
            String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
            l4 l4Var = this.f18367a;
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18040k.c(l4Var.f18135m.e(str), "Not putting event parameter. Invalid value type. name, type", simpleName);
        }
    }

    public final void v(zzcf zzcfVar, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(ADRequestList.ORDER_R, z10);
        try {
            zzcfVar.zze(bundle);
        } catch (RemoteException e4) {
            i3 i3Var = this.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18038i.b(e4, "Error returning boolean value to wrapper");
        }
    }

    public final void w(zzcf zzcfVar, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(ADRequestList.ORDER_R, arrayList);
        try {
            zzcfVar.zze(bundle);
        } catch (RemoteException e4) {
            i3 i3Var = this.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18038i.b(e4, "Error returning bundle list to wrapper");
        }
    }

    public final void x(zzcf zzcfVar, Bundle bundle) {
        try {
            zzcfVar.zze(bundle);
        } catch (RemoteException e4) {
            i3 i3Var = this.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18038i.b(e4, "Error returning bundle value to wrapper");
        }
    }

    public final void y(zzcf zzcfVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray(ADRequestList.ORDER_R, bArr);
        try {
            zzcfVar.zze(bundle);
        } catch (RemoteException e4) {
            i3 i3Var = this.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18038i.b(e4, "Error returning byte array to wrapper");
        }
    }

    public final void z(zzcf zzcfVar, int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt(ADRequestList.ORDER_R, i10);
        try {
            zzcfVar.zze(bundle);
        } catch (RemoteException e4) {
            i3 i3Var = this.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18038i.b(e4, "Error returning int value to wrapper");
        }
    }
}
