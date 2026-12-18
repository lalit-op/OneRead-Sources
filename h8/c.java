package h8;

import alldocumentreader.office.viewer.filereader.viewer.pdf.g0;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import i8.g;
import ie.d;
import ie.e;
import j8.h;
import j8.l;
import j8.m;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import k8.j;

/* JADX INFO: loaded from: classes.dex */
public final class c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f11844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConnectivityManager f11845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f11846c;
    public final URL d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s8.a f11847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s8.a f11848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f11849g;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final URL f11850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f11851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f11852c;

        public a(URL url, g gVar, String str) {
            this.f11850a = url;
            this.f11851b = gVar;
            this.f11852c = str;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final URL f11854b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f11855c;

        public b(int i10, URL url, long j10) {
            this.f11853a = i10;
            this.f11854b = url;
            this.f11855c = j10;
        }
    }

    public c(Context context, s8.a aVar, s8.a aVar2) {
        e eVar = new e();
        com.google.android.datatransport.cct.internal.a.f5735a.a(eVar);
        eVar.d = true;
        this.f11844a = new d(eVar);
        this.f11846c = context;
        this.f11845b = (ConnectivityManager) context.getSystemService("connectivity");
        String str = h8.a.f11840c;
        try {
            this.d = new URL(str);
            this.f11847e = aVar2;
            this.f11848f = aVar;
            this.f11849g = 130000;
        } catch (MalformedURLException e4) {
            throw new IllegalArgumentException(a.a.d("Invalid url: ", str), e4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:32:0x0104  */
    @Override // k8.j
    public final h a(m mVar) {
        int subtype;
        NetworkConnectionInfo.MobileSubtype mobileSubtype;
        Map<String, String> map;
        NetworkInfo activeNetworkInfo = this.f11845b.getActiveNetworkInfo();
        h.a aVarI = mVar.i();
        int i10 = Build.VERSION.SDK_INT;
        Map<String, String> map2 = aVarI.f12949f;
        if (map2 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map2.put("sdk-version", String.valueOf(i10));
        aVarI.a("model", Build.MODEL);
        aVarI.a("hardware", Build.HARDWARE);
        aVarI.a("device", Build.DEVICE);
        aVarI.a("product", Build.PRODUCT);
        aVarI.a("os-uild", Build.ID);
        aVarI.a("manufacturer", Build.MANUFACTURER);
        aVarI.a("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        Map<String, String> map3 = aVarI.f12949f;
        if (map3 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map3.put("tz-offset", String.valueOf(offset));
        int value = activeNetworkInfo == null ? NetworkConnectionInfo.NetworkType.NONE.getValue() : activeNetworkInfo.getType();
        Map<String, String> map4 = aVarI.f12949f;
        if (map4 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map4.put("net-type", String.valueOf(value));
        int i11 = -1;
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                mobileSubtype = NetworkConnectionInfo.MobileSubtype.COMBINED;
            } else if (NetworkConnectionInfo.MobileSubtype.forNumber(subtype) == null) {
                subtype = 0;
            }
            map = aVarI.f12949f;
            if (map != null) {
                throw new IllegalStateException("Property \"autoMetadata\" has not been set");
            }
            map.put("mobile-subtype", String.valueOf(subtype));
            aVarI.a("country", Locale.getDefault().getCountry());
            aVarI.a("locale", Locale.getDefault().getLanguage());
            Context context = this.f11846c;
            aVarI.a("mcc_mnc", ((TelephonyManager) context.getSystemService("phone")).getSimOperator());
            try {
                i11 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e4) {
                n8.a.b("CctTransportBackend", "Unable to find version code for package", e4);
            }
            aVarI.a("application_build", Integer.toString(i11));
            return aVarI.b();
        }
        mobileSubtype = NetworkConnectionInfo.MobileSubtype.UNKNOWN_MOBILE_SUBTYPE;
        subtype = mobileSubtype.getValue();
        map = aVarI.f12949f;
        if (map != null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put("mobile-subtype", String.valueOf(subtype));
        aVarI.a("country", Locale.getDefault().getCountry());
        aVarI.a("locale", Locale.getDefault().getLanguage());
        Context context2 = this.f11846c;
        aVarI.a("mcc_mnc", ((TelephonyManager) context2.getSystemService("phone")).getSimOperator());
        i11 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode;
        aVarI.a("application_build", Integer.toString(i11));
        return aVarI.b();
    }

    @Override // k8.j
    public final com.google.android.datatransport.runtime.backends.a b(k8.a aVar) {
        String str;
        Object objApply;
        Integer numValueOf;
        String str2;
        i8.d.a aVar2;
        HashMap map = new HashMap();
        for (m mVar : aVar.f13350a) {
            String strG = mVar.g();
            if (map.containsKey(strG)) {
                ((List) map.get(strG)).add(mVar);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(mVar);
                map.put(strG, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            m mVar2 = (m) ((List) entry.getValue()).get(0);
            QosTier qosTier = QosTier.DEFAULT;
            Long lValueOf = Long.valueOf(this.f11848f.a());
            Long lValueOf2 = Long.valueOf(this.f11847e.a());
            com.google.android.datatransport.cct.internal.b bVar = new com.google.android.datatransport.cct.internal.b(ClientInfo.ClientType.ANDROID_FIREBASE, new i8.b(Integer.valueOf(mVar2.f("sdk-version")), mVar2.a("model"), mVar2.a("hardware"), mVar2.a("device"), mVar2.a("product"), mVar2.a("os-uild"), mVar2.a("manufacturer"), mVar2.a("fingerprint"), mVar2.a("locale"), mVar2.a("country"), mVar2.a("mcc_mnc"), mVar2.a("application_build")));
            try {
                str2 = null;
                numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                numValueOf = null;
                str2 = (String) entry.getKey();
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = ((List) entry.getValue()).iterator();
            while (it2.hasNext()) {
                m mVar3 = (m) it2.next();
                l lVarD = mVar3.d();
                Iterator it3 = it;
                g8.b bVar2 = lVarD.f12965a;
                Iterator it4 = it2;
                boolean zEquals = bVar2.equals(new g8.b("proto"));
                byte[] bArr = lVarD.f12966b;
                if (zEquals) {
                    aVar2 = new i8.d.a();
                    aVar2.d = bArr;
                } else {
                    if (bVar2.equals(new g8.b("json"))) {
                        String str3 = new String(bArr, Charset.forName("UTF-8"));
                        i8.d.a aVar3 = new i8.d.a();
                        aVar3.f12418e = str3;
                        aVar2 = aVar3;
                    } else {
                        String strC = n8.a.c("CctTransportBackend");
                        if (Log.isLoggable(strC, 5)) {
                            Log.w(strC, String.format("Received event of unsupported encoding %s. Skipping...", bVar2));
                        }
                    }
                    it2 = it4;
                    it = it3;
                }
                aVar2.f12415a = Long.valueOf(mVar3.e());
                aVar2.f12417c = Long.valueOf(mVar3.h());
                String str4 = mVar3.b().get("tz-offset");
                aVar2.f12419f = Long.valueOf(str4 == null ? 0L : Long.valueOf(str4).longValue());
                aVar2.f12420g = new com.google.android.datatransport.cct.internal.c(NetworkConnectionInfo.NetworkType.forNumber(mVar3.f("net-type")), NetworkConnectionInfo.MobileSubtype.forNumber(mVar3.f("mobile-subtype")));
                if (mVar3.c() != null) {
                    aVar2.f12416b = mVar3.c();
                }
                String strH = aVar2.f12415a == null ? " eventTimeMs" : "";
                if (aVar2.f12417c == null) {
                    strH = strH.concat(" eventUptimeMs");
                }
                if (aVar2.f12419f == null) {
                    strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " timezoneOffsetSeconds");
                }
                if (!strH.isEmpty()) {
                    throw new IllegalStateException("Missing required properties:".concat(strH));
                }
                arrayList3.add(new i8.d(aVar2.f12415a.longValue(), aVar2.f12416b, aVar2.f12417c.longValue(), aVar2.d, aVar2.f12418e, aVar2.f12419f.longValue(), aVar2.f12420g));
                it2 = it4;
                it = it3;
            }
            Iterator it5 = it;
            String strConcat = lValueOf == null ? " requestTimeMs" : "";
            if (lValueOf2 == null) {
                strConcat = strConcat.concat(" requestUptimeMs");
            }
            if (!strConcat.isEmpty()) {
                throw new IllegalStateException("Missing required properties:".concat(strConcat));
            }
            arrayList2.add(new i8.e(lValueOf.longValue(), lValueOf2.longValue(), bVar, numValueOf, str2, arrayList3, qosTier));
            it = it5;
        }
        int i10 = 5;
        i8.c cVar = new i8.c(arrayList2);
        byte[] bArr2 = aVar.f13351b;
        URL url = this.d;
        if (bArr2 != null) {
            try {
                h8.a aVarA = h8.a.a(bArr2);
                str = aVarA.f11842b;
                if (str == null) {
                    str = null;
                }
                String str5 = aVarA.f11841a;
                if (str5 != null) {
                    try {
                        url = new URL(str5);
                    } catch (MalformedURLException e4) {
                        throw new IllegalArgumentException("Invalid url: " + str5, e4);
                    }
                }
            } catch (IllegalArgumentException unused2) {
                return new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.FATAL_ERROR, -1L);
            }
        } else {
            str = null;
        }
        try {
            a aVar4 = new a(url, cVar, str);
            g0 g0Var = new g0(this, 2);
            do {
                objApply = g0Var.apply(aVar4);
                b bVar3 = (b) objApply;
                URL url2 = bVar3.f11854b;
                if (url2 != null) {
                    n8.a.a(url2, "CctTransportBackend", "Following redirect to: %s");
                    aVar4 = new a(bVar3.f11854b, aVar4.f11851b, aVar4.f11852c);
                } else {
                    aVar4 = null;
                }
                if (aVar4 == null) {
                    break;
                }
                i10--;
            } while (i10 >= 1);
            b bVar4 = (b) objApply;
            int i11 = bVar4.f11853a;
            if (i11 == 200) {
                return new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.OK, bVar4.f11855c);
            }
            if (i11 < 500 && i11 != 404) {
                return i11 == 400 ? new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.INVALID_PAYLOAD, -1L) : new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.FATAL_ERROR, -1L);
            }
            return new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.TRANSIENT_ERROR, -1L);
        } catch (IOException e10) {
            n8.a.b("CctTransportBackend", "Could not make request to the backend", e10);
            return new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.TRANSIENT_ERROR, -1L);
        }
    }
}
