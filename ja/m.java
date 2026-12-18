package ja;

import android.content.Context;
import android.os.Handler;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.AdError;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m implements d, x {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ImmutableList<Long> f13064n = ImmutableList.of(5400000L, 3300000L, 2000000L, 1300000L, 760000L);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final ImmutableList<Long> f13065o = ImmutableList.of(1700000L, 820000L, 450000L, 180000L, 130000L);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final ImmutableList<Long> f13066p = ImmutableList.of(2300000L, 1300000L, 1000000L, 820000L, 570000L);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ImmutableList<Long> f13067q = ImmutableList.of(3400000L, 2000000L, 1400000L, 1000000L, 620000L);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ImmutableList<Long> f13068r = ImmutableList.of(7500000L, 5200000L, 3700000L, 1800000L, 1100000L);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ImmutableList<Long> f13069s = ImmutableList.of(3300000L, 1900000L, 1700000L, 1500000L, 1200000L);
    public static m t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableMap<Integer, Long> f13070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d.a.C0139a f13071b = new d.a.C0139a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f13072c;
    public final ka.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f13075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f13076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13077i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f13078j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f13079k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f13080l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f13081m;

    public m(Context context, HashMap map, int i10, ka.t tVar, boolean z10) {
        ka.p pVar;
        this.f13070a = ImmutableMap.copyOf((Map) map);
        this.f13072c = new v(i10);
        this.d = tVar;
        this.f13073e = z10;
        if (context == null) {
            this.f13077i = 0;
            this.f13080l = k(0);
            return;
        }
        synchronized (ka.p.class) {
            if (ka.p.f13430e == null) {
                ka.p.f13430e = new ka.p(context);
            }
            pVar = ka.p.f13430e;
        }
        int iB = pVar.b();
        this.f13077i = iB;
        this.f13080l = k(iB);
        ka.p.a aVar = new ka.p.a() { // from class: ja.l
            @Override // ka.p.a
            public final void a(int i11) {
                m mVar = this.f13063a;
                synchronized (mVar) {
                    int i12 = mVar.f13077i;
                    if ((i12 == 0 || mVar.f13073e) && i12 != i11) {
                        mVar.f13077i = i11;
                        if (i11 != 1 && i11 != 0 && i11 != 8) {
                            mVar.f13080l = mVar.k(i11);
                            long jA = mVar.d.a();
                            mVar.l(mVar.f13074f > 0 ? (int) (jA - mVar.f13075g) : 0, mVar.f13076h, mVar.f13080l);
                            mVar.f13075g = jA;
                            mVar.f13076h = 0L;
                            mVar.f13079k = 0L;
                            mVar.f13078j = 0L;
                            v vVar = mVar.f13072c;
                            vVar.f13120b.clear();
                            vVar.d = -1;
                            vVar.f13122e = 0;
                            vVar.f13123f = 0;
                        }
                    }
                }
            }
        };
        CopyOnWriteArrayList<WeakReference<ka.p.a>> copyOnWriteArrayList = pVar.f13432b;
        for (WeakReference<ka.p.a> weakReference : copyOnWriteArrayList) {
            if (weakReference.get() == null) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        copyOnWriteArrayList.add(new WeakReference<>(aVar));
        pVar.f13431a.post(new androidx.appcompat.app.d.a(5, pVar, aVar));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int[] j(String str) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case 2083:
                if (str.equals("AD")) {
                    b10 = 0;
                }
                break;
            case 2084:
                if (str.equals("AE")) {
                    b10 = 1;
                }
                break;
            case 2085:
                if (str.equals("AF")) {
                    b10 = 2;
                }
                break;
            case 2086:
                if (str.equals("AG")) {
                    b10 = 3;
                }
                break;
            case 2088:
                if (str.equals("AI")) {
                    b10 = 4;
                }
                break;
            case 2091:
                if (str.equals("AL")) {
                    b10 = 5;
                }
                break;
            case 2092:
                if (str.equals("AM")) {
                    b10 = 6;
                }
                break;
            case 2094:
                if (str.equals("AO")) {
                    b10 = 7;
                }
                break;
            case 2096:
                if (str.equals("AQ")) {
                    b10 = 8;
                }
                break;
            case 2097:
                if (str.equals("AR")) {
                    b10 = 9;
                }
                break;
            case 2098:
                if (str.equals("AS")) {
                    b10 = 10;
                }
                break;
            case 2099:
                if (str.equals("AT")) {
                    b10 = 11;
                }
                break;
            case AdError.BROKEN_MEDIA_ERROR_CODE /* 2100 */:
                if (str.equals("AU")) {
                    b10 = 12;
                }
                break;
            case 2102:
                if (str.equals("AW")) {
                    b10 = 13;
                }
                break;
            case 2103:
                if (str.equals("AX")) {
                    b10 = 14;
                }
                break;
            case 2105:
                if (str.equals("AZ")) {
                    b10 = 15;
                }
                break;
            case 2111:
                if (str.equals("BA")) {
                    b10 = 16;
                }
                break;
            case 2112:
                if (str.equals("BB")) {
                    b10 = 17;
                }
                break;
            case 2114:
                if (str.equals("BD")) {
                    b10 = 18;
                }
                break;
            case 2115:
                if (str.equals("BE")) {
                    b10 = 19;
                }
                break;
            case 2116:
                if (str.equals("BF")) {
                    b10 = 20;
                }
                break;
            case 2117:
                if (str.equals("BG")) {
                    b10 = 21;
                }
                break;
            case 2118:
                if (str.equals("BH")) {
                    b10 = 22;
                }
                break;
            case 2119:
                if (str.equals("BI")) {
                    b10 = 23;
                }
                break;
            case 2120:
                if (str.equals("BJ")) {
                    b10 = 24;
                }
                break;
            case 2122:
                if (str.equals("BL")) {
                    b10 = 25;
                }
                break;
            case 2123:
                if (str.equals("BM")) {
                    b10 = 26;
                }
                break;
            case 2124:
                if (str.equals("BN")) {
                    b10 = Field.NUMWORDS;
                }
                break;
            case 2125:
                if (str.equals("BO")) {
                    b10 = Field.NUMCHARS;
                }
                break;
            case 2127:
                if (str.equals("BQ")) {
                    b10 = 29;
                }
                break;
            case 2128:
                if (str.equals("BR")) {
                    b10 = 30;
                }
                break;
            case 2129:
                if (str.equals("BS")) {
                    b10 = 31;
                }
                break;
            case 2130:
                if (str.equals("BT")) {
                    b10 = 32;
                }
                break;
            case 2133:
                if (str.equals("BW")) {
                    b10 = 33;
                }
                break;
            case 2135:
                if (str.equals("BY")) {
                    b10 = 34;
                }
                break;
            case 2136:
                if (str.equals("BZ")) {
                    b10 = Field.QUOTE;
                }
                break;
            case 2142:
                if (str.equals("CA")) {
                    b10 = 36;
                }
                break;
            case 2145:
                if (str.equals("CD")) {
                    b10 = Field.PAGEREF;
                }
                break;
            case 2147:
                if (str.equals("CF")) {
                    b10 = Field.ASK;
                }
                break;
            case 2148:
                if (str.equals("CG")) {
                    b10 = Field.FILLIN;
                }
                break;
            case 2149:
                if (str.equals("CH")) {
                    b10 = Field.DATA;
                }
                break;
            case 2150:
                if (str.equals("CI")) {
                    b10 = 41;
                }
                break;
            case 2152:
                if (str.equals("CK")) {
                    b10 = 42;
                }
                break;
            case 2153:
                if (str.equals("CL")) {
                    b10 = 43;
                }
                break;
            case 2154:
                if (str.equals("CM")) {
                    b10 = 44;
                }
                break;
            case 2155:
                if (str.equals("CN")) {
                    b10 = Field.DDE;
                }
                break;
            case 2156:
                if (str.equals("CO")) {
                    b10 = Field.DDEAUTO;
                }
                break;
            case 2159:
                if (str.equals("CR")) {
                    b10 = Field.GLOSSARY;
                }
                break;
            case 2162:
                if (str.equals("CU")) {
                    b10 = 48;
                }
                break;
            case 2163:
                if (str.equals("CV")) {
                    b10 = Field.EQ;
                }
                break;
            case 2164:
                if (str.equals("CW")) {
                    b10 = Field.GOTOBUTTON;
                }
                break;
            case 2165:
                if (str.equals("CX")) {
                    b10 = Field.MACROBUTTON;
                }
                break;
            case 2166:
                if (str.equals("CY")) {
                    b10 = Field.AUTONUMOUT;
                }
                break;
            case 2167:
                if (str.equals("CZ")) {
                    b10 = Field.AUTONUMLGL;
                }
                break;
            case 2177:
                if (str.equals("DE")) {
                    b10 = Field.AUTONUM;
                }
                break;
            case 2182:
                if (str.equals("DJ")) {
                    b10 = Field.IMPORT;
                }
                break;
            case 2183:
                if (str.equals("DK")) {
                    b10 = 56;
                }
                break;
            case 2185:
                if (str.equals("DM")) {
                    b10 = Field.SYMBOL;
                }
                break;
            case 2187:
                if (str.equals("DO")) {
                    b10 = 58;
                }
                break;
            case 2198:
                if (str.equals("DZ")) {
                    b10 = 59;
                }
                break;
            case 2206:
                if (str.equals("EC")) {
                    b10 = 60;
                }
                break;
            case 2208:
                if (str.equals("EE")) {
                    b10 = 61;
                }
                break;
            case 2210:
                if (str.equals("EG")) {
                    b10 = Field.USERADDRESS;
                }
                break;
            case 2221:
                if (str.equals("ER")) {
                    b10 = Field.BARCODE;
                }
                break;
            case 2222:
                if (str.equals("ES")) {
                    b10 = 64;
                }
                break;
            case 2223:
                if (str.equals("ET")) {
                    b10 = Field.SECTION;
                }
                break;
            case 2243:
                if (str.equals("FI")) {
                    b10 = Field.SECTIONPAGES;
                }
                break;
            case 2244:
                if (str.equals("FJ")) {
                    b10 = Field.INCLUDEPICTURE;
                }
                break;
            case 2245:
                if (str.equals("FK")) {
                    b10 = Field.INCLUDETEXT;
                }
                break;
            case 2247:
                if (str.equals("FM")) {
                    b10 = Field.FILESIZE;
                }
                break;
            case 2249:
                if (str.equals("FO")) {
                    b10 = Field.FORMTEXT;
                }
                break;
            case 2252:
                if (str.equals("FR")) {
                    b10 = Field.FORMCHECKBOX;
                }
                break;
            case 2266:
                if (str.equals("GA")) {
                    b10 = Field.NOTEREF;
                }
                break;
            case 2267:
                if (str.equals("GB")) {
                    b10 = Field.TOA;
                }
                break;
            case 2269:
                if (str.equals("GD")) {
                    b10 = 74;
                }
                break;
            case 2270:
                if (str.equals("GE")) {
                    b10 = Field.MERGESEQ;
                }
                break;
            case 2271:
                if (str.equals("GF")) {
                    b10 = 76;
                }
                break;
            case 2272:
                if (str.equals("GG")) {
                    b10 = 77;
                }
                break;
            case 2273:
                if (str.equals("GH")) {
                    b10 = 78;
                }
                break;
            case 2274:
                if (str.equals("GI")) {
                    b10 = Field.AUTOTEXT;
                }
                break;
            case 2277:
                if (str.equals("GL")) {
                    b10 = 80;
                }
                break;
            case 2278:
                if (str.equals("GM")) {
                    b10 = Field.ADDIN;
                }
                break;
            case 2279:
                if (str.equals("GN")) {
                    b10 = 82;
                }
                break;
            case 2281:
                if (str.equals("GP")) {
                    b10 = Field.FORMDROPDOWN;
                }
                break;
            case 2282:
                if (str.equals("GQ")) {
                    b10 = Field.ADVANCE;
                }
                break;
            case 2283:
                if (str.equals("GR")) {
                    b10 = Field.DOCPROPERTY;
                }
                break;
            case 2285:
                if (str.equals("GT")) {
                    b10 = 86;
                }
                break;
            case 2286:
                if (str.equals("GU")) {
                    b10 = Field.CONTROL;
                }
                break;
            case 2288:
                if (str.equals("GW")) {
                    b10 = Field.HYPERLINK;
                }
                break;
            case 2290:
                if (str.equals("GY")) {
                    b10 = Field.AUTOTEXTLIST;
                }
                break;
            case 2307:
                if (str.equals("HK")) {
                    b10 = Field.LISTNUM;
                }
                break;
            case 2310:
                if (str.equals("HN")) {
                    b10 = Field.HTMLCONTROL;
                }
                break;
            case 2314:
                if (str.equals("HR")) {
                    b10 = Field.BIDIOUTLINE;
                }
                break;
            case 2316:
                if (str.equals("HT")) {
                    b10 = Field.ADDRESSBLOCK;
                }
                break;
            case 2317:
                if (str.equals("HU")) {
                    b10 = Field.GREETINGLINE;
                }
                break;
            case 2331:
                if (str.equals("ID")) {
                    b10 = Field.SHAPE;
                }
                break;
            case 2332:
                if (str.equals("IE")) {
                    b10 = 96;
                }
                break;
            case 2339:
                if (str.equals("IL")) {
                    b10 = 97;
                }
                break;
            case 2340:
                if (str.equals("IM")) {
                    b10 = 98;
                }
                break;
            case 2341:
                if (str.equals("IN")) {
                    b10 = 99;
                }
                break;
            case 2342:
                if (str.equals("IO")) {
                    b10 = 100;
                }
                break;
            case 2344:
                if (str.equals("IQ")) {
                    b10 = 101;
                }
                break;
            case 2345:
                if (str.equals("IR")) {
                    b10 = 102;
                }
                break;
            case 2346:
                if (str.equals("IS")) {
                    b10 = 103;
                }
                break;
            case 2347:
                if (str.equals("IT")) {
                    b10 = 104;
                }
                break;
            case 2363:
                if (str.equals("JE")) {
                    b10 = 105;
                }
                break;
            case 2371:
                if (str.equals("JM")) {
                    b10 = 106;
                }
                break;
            case 2373:
                if (str.equals("JO")) {
                    b10 = 107;
                }
                break;
            case 2374:
                if (str.equals("JP")) {
                    b10 = 108;
                }
                break;
            case 2394:
                if (str.equals("KE")) {
                    b10 = 109;
                }
                break;
            case 2396:
                if (str.equals("KG")) {
                    b10 = 110;
                }
                break;
            case 2397:
                if (str.equals("KH")) {
                    b10 = 111;
                }
                break;
            case 2398:
                if (str.equals("KI")) {
                    b10 = 112;
                }
                break;
            case 2402:
                if (str.equals("KM")) {
                    b10 = 113;
                }
                break;
            case 2405:
                if (str.equals("KP")) {
                    b10 = 114;
                }
                break;
            case 2407:
                if (str.equals("KR")) {
                    b10 = 115;
                }
                break;
            case 2412:
                if (str.equals("KW")) {
                    b10 = 116;
                }
                break;
            case 2414:
                if (str.equals("KY")) {
                    b10 = 117;
                }
                break;
            case 2415:
                if (str.equals("KZ")) {
                    b10 = 118;
                }
                break;
            case 2421:
                if (str.equals("LA")) {
                    b10 = 119;
                }
                break;
            case 2422:
                if (str.equals("LB")) {
                    b10 = 120;
                }
                break;
            case 2423:
                if (str.equals("LC")) {
                    b10 = 121;
                }
                break;
            case 2429:
                if (str.equals("LI")) {
                    b10 = 122;
                }
                break;
            case 2431:
                if (str.equals("LK")) {
                    b10 = 123;
                }
                break;
            case 2438:
                if (str.equals("LR")) {
                    b10 = 124;
                }
                break;
            case 2439:
                if (str.equals("LS")) {
                    b10 = 125;
                }
                break;
            case 2440:
                if (str.equals("LT")) {
                    b10 = 126;
                }
                break;
            case 2441:
                if (str.equals("LU")) {
                    b10 = 127;
                }
                break;
            case 2442:
                if (str.equals("LV")) {
                    b10 = 128;
                }
                break;
            case 2445:
                if (str.equals("LY")) {
                    b10 = 129;
                }
                break;
            case 2452:
                if (str.equals("MA")) {
                    b10 = 130;
                }
                break;
            case 2454:
                if (str.equals("MC")) {
                    b10 = 131;
                }
                break;
            case 2455:
                if (str.equals("MD")) {
                    b10 = 132;
                }
                break;
            case 2456:
                if (str.equals("ME")) {
                    b10 = 133;
                }
                break;
            case 2457:
                if (str.equals("MF")) {
                    b10 = 134;
                }
                break;
            case 2458:
                if (str.equals("MG")) {
                    b10 = 135;
                }
                break;
            case 2459:
                if (str.equals("MH")) {
                    b10 = 136;
                }
                break;
            case 2462:
                if (str.equals("MK")) {
                    b10 = 137;
                }
                break;
            case 2463:
                if (str.equals("ML")) {
                    b10 = 138;
                }
                break;
            case 2464:
                if (str.equals("MM")) {
                    b10 = 139;
                }
                break;
            case 2465:
                if (str.equals("MN")) {
                    b10 = 140;
                }
                break;
            case 2466:
                if (str.equals("MO")) {
                    b10 = 141;
                }
                break;
            case 2467:
                if (str.equals("MP")) {
                    b10 = 142;
                }
                break;
            case 2468:
                if (str.equals("MQ")) {
                    b10 = 143;
                }
                break;
            case 2469:
                if (str.equals("MR")) {
                    b10 = 144;
                }
                break;
            case 2470:
                if (str.equals("MS")) {
                    b10 = 145;
                }
                break;
            case 2471:
                if (str.equals("MT")) {
                    b10 = 146;
                }
                break;
            case 2472:
                if (str.equals("MU")) {
                    b10 = 147;
                }
                break;
            case 2473:
                if (str.equals("MV")) {
                    b10 = 148;
                }
                break;
            case 2474:
                if (str.equals("MW")) {
                    b10 = 149;
                }
                break;
            case 2475:
                if (str.equals("MX")) {
                    b10 = 150;
                }
                break;
            case 2476:
                if (str.equals("MY")) {
                    b10 = 151;
                }
                break;
            case 2477:
                if (str.equals("MZ")) {
                    b10 = 152;
                }
                break;
            case 2483:
                if (str.equals("NA")) {
                    b10 = 153;
                }
                break;
            case 2485:
                if (str.equals("NC")) {
                    b10 = 154;
                }
                break;
            case 2487:
                if (str.equals("NE")) {
                    b10 = 155;
                }
                break;
            case 2489:
                if (str.equals("NG")) {
                    b10 = 156;
                }
                break;
            case 2491:
                if (str.equals("NI")) {
                    b10 = 157;
                }
                break;
            case 2494:
                if (str.equals("NL")) {
                    b10 = 158;
                }
                break;
            case 2497:
                if (str.equals("NO")) {
                    b10 = 159;
                }
                break;
            case 2498:
                if (str.equals("NP")) {
                    b10 = 160;
                }
                break;
            case 2500:
                if (str.equals("NR")) {
                    b10 = 161;
                }
                break;
            case 2503:
                if (str.equals("NU")) {
                    b10 = 162;
                }
                break;
            case 2508:
                if (str.equals("NZ")) {
                    b10 = 163;
                }
                break;
            case 2526:
                if (str.equals("OM")) {
                    b10 = 164;
                }
                break;
            case 2545:
                if (str.equals("PA")) {
                    b10 = 165;
                }
                break;
            case 2549:
                if (str.equals("PE")) {
                    b10 = 166;
                }
                break;
            case 2550:
                if (str.equals("PF")) {
                    b10 = 167;
                }
                break;
            case 2551:
                if (str.equals("PG")) {
                    b10 = 168;
                }
                break;
            case 2552:
                if (str.equals("PH")) {
                    b10 = 169;
                }
                break;
            case 2555:
                if (str.equals("PK")) {
                    b10 = 170;
                }
                break;
            case 2556:
                if (str.equals("PL")) {
                    b10 = 171;
                }
                break;
            case 2557:
                if (str.equals("PM")) {
                    b10 = 172;
                }
                break;
            case 2562:
                if (str.equals("PR")) {
                    b10 = 173;
                }
                break;
            case 2563:
                if (str.equals("PS")) {
                    b10 = 174;
                }
                break;
            case 2564:
                if (str.equals("PT")) {
                    b10 = 175;
                }
                break;
            case 2567:
                if (str.equals("PW")) {
                    b10 = 176;
                }
                break;
            case 2569:
                if (str.equals("PY")) {
                    b10 = 177;
                }
                break;
            case 2576:
                if (str.equals("QA")) {
                    b10 = 178;
                }
                break;
            case 2611:
                if (str.equals("RE")) {
                    b10 = 179;
                }
                break;
            case 2621:
                if (str.equals("RO")) {
                    b10 = 180;
                }
                break;
            case 2625:
                if (str.equals("RS")) {
                    b10 = 181;
                }
                break;
            case 2627:
                if (str.equals("RU")) {
                    b10 = 182;
                }
                break;
            case 2629:
                if (str.equals("RW")) {
                    b10 = 183;
                }
                break;
            case 2638:
                if (str.equals("SA")) {
                    b10 = 184;
                }
                break;
            case 2639:
                if (str.equals("SB")) {
                    b10 = 185;
                }
                break;
            case 2640:
                if (str.equals("SC")) {
                    b10 = 186;
                }
                break;
            case 2641:
                if (str.equals("SD")) {
                    b10 = 187;
                }
                break;
            case 2642:
                if (str.equals("SE")) {
                    b10 = 188;
                }
                break;
            case 2644:
                if (str.equals("SG")) {
                    b10 = 189;
                }
                break;
            case 2645:
                if (str.equals("SH")) {
                    b10 = 190;
                }
                break;
            case 2646:
                if (str.equals("SI")) {
                    b10 = 191;
                }
                break;
            case 2647:
                if (str.equals("SJ")) {
                    b10 = 192;
                }
                break;
            case 2648:
                if (str.equals("SK")) {
                    b10 = 193;
                }
                break;
            case 2649:
                if (str.equals("SL")) {
                    b10 = 194;
                }
                break;
            case 2650:
                if (str.equals("SM")) {
                    b10 = 195;
                }
                break;
            case 2651:
                if (str.equals("SN")) {
                    b10 = 196;
                }
                break;
            case 2652:
                if (str.equals("SO")) {
                    b10 = 197;
                }
                break;
            case 2655:
                if (str.equals("SR")) {
                    b10 = 198;
                }
                break;
            case 2656:
                if (str.equals("SS")) {
                    b10 = 199;
                }
                break;
            case 2657:
                if (str.equals("ST")) {
                    b10 = 200;
                }
                break;
            case 2659:
                if (str.equals("SV")) {
                    b10 = 201;
                }
                break;
            case 2661:
                if (str.equals("SX")) {
                    b10 = 202;
                }
                break;
            case 2662:
                if (str.equals("SY")) {
                    b10 = 203;
                }
                break;
            case 2663:
                if (str.equals("SZ")) {
                    b10 = 204;
                }
                break;
            case 2671:
                if (str.equals("TC")) {
                    b10 = 205;
                }
                break;
            case 2672:
                if (str.equals("TD")) {
                    b10 = 206;
                }
                break;
            case 2675:
                if (str.equals("TG")) {
                    b10 = 207;
                }
                break;
            case 2676:
                if (str.equals("TH")) {
                    b10 = 208;
                }
                break;
            case 2678:
                if (str.equals("TJ")) {
                    b10 = 209;
                }
                break;
            case 2680:
                if (str.equals("TL")) {
                    b10 = 210;
                }
                break;
            case 2681:
                if (str.equals("TM")) {
                    b10 = 211;
                }
                break;
            case 2682:
                if (str.equals("TN")) {
                    b10 = 212;
                }
                break;
            case 2683:
                if (str.equals("TO")) {
                    b10 = 213;
                }
                break;
            case 2686:
                if (str.equals("TR")) {
                    b10 = 214;
                }
                break;
            case 2688:
                if (str.equals("TT")) {
                    b10 = 215;
                }
                break;
            case 2690:
                if (str.equals("TV")) {
                    b10 = 216;
                }
                break;
            case 2691:
                if (str.equals("TW")) {
                    b10 = 217;
                }
                break;
            case 2694:
                if (str.equals("TZ")) {
                    b10 = 218;
                }
                break;
            case 2700:
                if (str.equals("UA")) {
                    b10 = 219;
                }
                break;
            case 2706:
                if (str.equals("UG")) {
                    b10 = 220;
                }
                break;
            case 2718:
                if (str.equals("US")) {
                    b10 = 221;
                }
                break;
            case 2724:
                if (str.equals("UY")) {
                    b10 = 222;
                }
                break;
            case 2725:
                if (str.equals("UZ")) {
                    b10 = 223;
                }
                break;
            case 2733:
                if (str.equals("VC")) {
                    b10 = 224;
                }
                break;
            case 2735:
                if (str.equals("VE")) {
                    b10 = 225;
                }
                break;
            case 2737:
                if (str.equals("VG")) {
                    b10 = 226;
                }
                break;
            case 2739:
                if (str.equals("VI")) {
                    b10 = 227;
                }
                break;
            case 2744:
                if (str.equals("VN")) {
                    b10 = 228;
                }
                break;
            case 2751:
                if (str.equals("VU")) {
                    b10 = 229;
                }
                break;
            case 2767:
                if (str.equals("WF")) {
                    b10 = 230;
                }
                break;
            case 2780:
                if (str.equals("WS")) {
                    b10 = 231;
                }
                break;
            case 2803:
                if (str.equals("XK")) {
                    b10 = 232;
                }
                break;
            case 2828:
                if (str.equals("YE")) {
                    b10 = 233;
                }
                break;
            case 2843:
                if (str.equals("YT")) {
                    b10 = 234;
                }
                break;
            case 2855:
                if (str.equals("ZA")) {
                    b10 = 235;
                }
                break;
            case 2867:
                if (str.equals("ZM")) {
                    b10 = 236;
                }
                break;
            case 2877:
                if (str.equals("ZW")) {
                    b10 = 237;
                }
                break;
        }
        int[] iArr = {1, 2, 0, 0, 2, 2};
        switch (b10) {
            case 0:
            case 26:
            case 80:
            case ShapeTypes.CLOUD /* 121 */:
                break;
            case 1:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 4;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 3;
                iArr[5] = 2;
                break;
            case 2:
            case ShapeTypes.RIGHT_BRACE /* 93 */:
            case ShapeTypes.FLOW_CHART_MAGNETIC_DISK /* 155 */:
            case ShapeTypes.CHART_PLUS /* 187 */:
            case 196:
            case 206:
            case 225:
            case UnknownRecord.BITMAP_00E9 /* 233 */:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 4;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 3:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 3;
                iArr[2] = 1;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 4:
            case 25:
            case 51:
            case 57:
            case 74:
            case ShapeTypes.FLOW_CHART_PUNCHED_TAPE /* 145 */:
            case 224:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 5:
            case 16:
            case ShapeTypes.WEDGE_RECT_CALLOUT /* 117 */:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 2;
                iArr[2] = 0;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 6:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 3;
                iArr[2] = 2;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 7:
            case 44:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 8:
            case 63:
            case 100:
            case ShapeTypes.ACTION_BUTTON_HOME /* 162 */:
            case 190:
            case 199:
            case 216:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 9:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 4;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 10:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 11:
            case 40:
            case 103:
            case 188:
            case 193:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 0;
                iArr[5] = 2;
                break;
            case 12:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 1;
                iArr[2] = 0;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 13:
            case 87:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 2;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 14:
            case 79:
            case ShapeTypes.RIBBON /* 122 */:
            case ShapeTypes.FLOW_CHART_MANUAL_OPERATION /* 142 */:
            case ShapeTypes.ACTION_BUTTON_MOVIE /* 172 */:
            case 192:
            case 195:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 15:
            case ShapeTypes.FLOW_CHART_MAGNETIC_TAPE /* 154 */:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 2;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 17:
            case 70:
            case 77:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 2;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 18:
            case ShapeTypes.FLOW_CHART_MERGE /* 151 */:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 1;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 19:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 20:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 3;
                iArr[2] = 4;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 21:
            case 53:
            case 191:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 1;
                iArr[5] = 2;
                break;
            case 22:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 4;
                iArr[4] = 4;
                iArr[5] = 2;
                break;
            case 23:
            case 59:
            case 203:
            case 210:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 3;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 24:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 4;
                iArr[2] = 3;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 27:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 28:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 3;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 29:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 30:
            case 198:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 3;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 31:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 32:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 1;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 33:
            case 89:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 1;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 34:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 1;
                iArr[2] = 1;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 35:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 4;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 36:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 2;
                iArr[4] = 4;
                iArr[5] = 1;
                break;
            case 37:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 3;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 38:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 39:
            case ShapeTypes.FLOW_CHART_EXTRACT /* 150 */:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 4;
                iArr[2] = 3;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 41:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 3;
                iArr[2] = 3;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 42:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 43:
            case ShapeTypes.ACTION_BUTTON_SOUND /* 171 */:
            case 221:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 1;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 3;
                iArr[5] = 2;
                break;
            case 45:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 0;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 3;
                iArr[5] = 1;
                break;
            case 46:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 4;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 47:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 48:
            case ShapeTypes.ACTION_BUTTON_BEGINNING /* 168 */:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 4;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 49:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 3;
                iArr[2] = 1;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 50:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 52:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 1;
                iArr[5] = 2;
                break;
            case 54:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 1;
                iArr[5] = 2;
                break;
            case 55:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 1;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 56:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 1;
                iArr[3] = 0;
                iArr[4] = 0;
                iArr[5] = 2;
                break;
            case 58:
            case 106:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 60:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 4;
                iArr[2] = 2;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 61:
            case ShapeTypes.LEFT_RIGHT_RIBBON /* 126 */:
            case 128:
            case ShapeTypes.FLOW_CHART_SUMMING_JUNCTION /* 146 */:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 62:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 2;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 64:
            case 96:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 1;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 65:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 4;
                iArr[2] = 3;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 66:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 1;
                iArr[4] = 0;
                iArr[5] = 2;
                break;
            case 67:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 1;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 68:
            case ShapeTypes.ACCENT_BORDER_CALLOUT_1 /* 114 */:
            case ShapeTypes.DOUBLE_WAVE /* 130 */:
            case ShapeTypes.FLOW_CHART_OFFLINE_STORAGE /* 152 */:
            case 200:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 69:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 2;
                iArr[2] = 4;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 71:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 1;
                iArr[2] = 2;
                iArr[3] = 1;
                iArr[4] = 1;
                iArr[5] = 1;
                break;
            case 72:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 3;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 73:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 3;
                break;
            case 75:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 1;
                iArr[2] = 1;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 76:
            case 83:
            case ShapeTypes.FLOW_CHART_CONNECTOR /* 143 */:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 1;
                iArr[2] = 2;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 78:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 2;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 81:
            case 230:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 82:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 3;
                iArr[2] = 4;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 84:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 3;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 85:
            case 92:
            case ShapeTypes.FLOW_CHART_PROCESS /* 132 */:
            case ShapeTypes.FLOW_CHART_DOCUMENT /* 137 */:
            case ShapeTypes.MATH_NOT_EQUAL /* 181 */:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 86:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 3;
                iArr[2] = 2;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 88:
            case 218:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 90:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 1;
                iArr[2] = 2;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 0;
                break;
            case 91:
            case ShapeTypes.ACTION_BUTTON_DOCUMENT /* 170 */:
            case 197:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 2;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.BRACKET_PAIR /* 94 */:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 1;
                iArr[4] = 3;
                iArr[5] = 2;
                break;
            case ShapeTypes.BRACE_PAIR /* 95 */:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 2;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 3;
                iArr[5] = 2;
                break;
            case ShapeTypes.BENT_CONNECTOR_2 /* 97 */:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 1;
                iArr[2] = 2;
                iArr[3] = 3;
                iArr[4] = 4;
                iArr[5] = 2;
                break;
            case ShapeTypes.BENT_CONNECTOR_3 /* 98 */:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 2;
                iArr[2] = 0;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.BENT_CONNECTOR_4 /* 99 */:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 1;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 4;
                iArr[5] = 3;
                break;
            case 101:
            case 220:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 3;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 102:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 0;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 3;
                iArr[5] = 0;
                break;
            case 104:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 1;
                iArr[2] = 0;
                iArr[3] = 1;
                iArr[4] = 1;
                iArr[5] = 2;
                break;
            case 105:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 107:
            case ShapeTypes.FLOW_CHART_DECISION /* 133 */:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 108:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 1;
                iArr[2] = 0;
                iArr[3] = 1;
                iArr[4] = 1;
                iArr[5] = 1;
                break;
            case 109:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 3;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 110:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 1;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 111:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 1;
                iArr[2] = 4;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.BORDER_CALLOUT_2 /* 112 */:
            case ShapeTypes.BORDER_CALLOUT_3 /* 113 */:
            case 129:
            case ShapeTypes.CHART_X /* 185 */:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 4;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.ACCENT_BORDER_CALLOUT_2 /* 115 */:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 1;
                iArr[3] = 3;
                iArr[4] = 4;
                iArr[5] = 4;
                break;
            case ShapeTypes.ACCENT_BORDER_CALLOUT_3 /* 116 */:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 1;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 0;
                iArr[5] = 2;
                break;
            case ShapeTypes.WEDGE_ROUND_RECT_CALLOUT /* 118 */:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 1;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.WEDGE_ELLIPSE_CALLOUT /* 119 */:
            case 222:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.CLOUD_CALLOUT /* 120 */:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.RIBBON_2 /* 123 */:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 1;
                iArr[2] = 3;
                iArr[3] = 4;
                iArr[4] = 4;
                iArr[5] = 2;
                break;
            case ShapeTypes.ELLIPSE_RIBBON /* 124 */:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 4;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.ELLIPSE_RIBBON_2 /* 125 */:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 3;
                iArr[2] = 4;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.VERTICAL_SCROLL /* 127 */:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 0;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.PLUS /* 131 */:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.FLOW_CHART_INPUT_OUTPUT /* 134 */:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS /* 135 */:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.FLOW_CHART_INTERNAL_STORAGE /* 136 */:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.FLOW_CHART_MULTIDOCUMENT /* 138 */:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 3;
                iArr[2] = 3;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.FLOW_CHART_TERMINATOR /* 139 */:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 4;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.FLOW_CHART_PREPARATION /* 140 */:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 0;
                iArr[2] = 1;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.FLOW_CHART_MANUAL_INPUT /* 141 */:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 2;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 144:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 1;
                iArr[2] = 3;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.FLOW_CHART_OR /* 147 */:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 1;
                iArr[2] = 1;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 148:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 1;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.FLOW_CHART_SORT /* 149 */:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 153:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 3;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.FLOW_CHART_MAGNETIC_DRUM /* 156 */:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.FLOW_CHART_DISPLAY /* 157 */:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 3;
                iArr[2] = 4;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.FLOW_CHART_DELAY /* 158 */:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 0;
                iArr[5] = 4;
                break;
            case ShapeTypes.FLOW_CHART_ALTERNATE_PROCESS /* 159 */:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 2;
                iArr[3] = 0;
                iArr[4] = 0;
                iArr[5] = 2;
                break;
            case 160:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 1;
                iArr[2] = 4;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.ACTION_BUTTON_BLANK /* 161 */:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.ACTION_BUTTON_HELP /* 163 */:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 0;
                iArr[2] = 1;
                iArr[3] = 2;
                iArr[4] = 4;
                iArr[5] = 2;
                break;
            case 164:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 3;
                iArr[2] = 1;
                iArr[3] = 3;
                iArr[4] = 4;
                iArr[5] = 2;
                break;
            case ShapeTypes.ACTION_BUTTON_FORWARD_NEXT /* 165 */:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 3;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.ACTION_BUTTON_BACK_PREVIOUS /* 166 */:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 3;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 4;
                iArr[5] = 2;
                break;
            case ShapeTypes.ACTION_BUTTON_END /* 167 */:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 3;
                iArr[2] = 3;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.ACTION_BUTTON_RETURN /* 169 */:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 3;
                iArr[5] = 2;
                break;
            case ShapeTypes.GEAR_6 /* 173 */:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 3;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 3;
                iArr[5] = 3;
                break;
            case ShapeTypes.GEAR_9 /* 174 */:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 1;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.FUNNEL /* 175 */:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 1;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.MATH_PLUS /* 176 */:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 4;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.MATH_MINUS /* 177 */:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 3;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.MATH_MULTIPLY /* 178 */:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 4;
                iArr[2] = 2;
                iArr[3] = 4;
                iArr[4] = 4;
                iArr[5] = 2;
                break;
            case ShapeTypes.MATH_DIVIDE /* 179 */:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 1;
                iArr[2] = 1;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.MATH_EQUAL /* 180 */:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 1;
                iArr[5] = 2;
                break;
            case ShapeTypes.CORNER_TABS /* 182 */:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.SQUARE_TABS /* 183 */:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 4;
                iArr[2] = 3;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.PLAQUE_TABS /* 184 */:
            case 212:
            case 226:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case ShapeTypes.CHART_STAR /* 186 */:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 3;
                iArr[2] = 0;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 189:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 1;
                iArr[2] = 2;
                iArr[3] = 3;
                iArr[4] = 1;
                iArr[5] = 4;
                break;
            case 194:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 3;
                iArr[2] = 4;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 201:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 202:
            case 205:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 204:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 3;
                iArr[2] = 2;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 207:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 3;
                iArr[2] = 2;
                iArr[3] = 0;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 208:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 3;
                iArr[2] = 2;
                iArr[3] = 3;
                iArr[4] = 3;
                iArr[5] = 0;
                break;
            case 209:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 4;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 211:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 4;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 213:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 3;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 214:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 1;
                iArr[2] = 0;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 215:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 4;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 217:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr[3] = 0;
                iArr[4] = 0;
                iArr[5] = 0;
                break;
            case 219:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 3;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 223:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 3;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 227:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 2;
                iArr[2] = 1;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 228:
                // fill-array-data instruction
                iArr[0] = 0;
                iArr[1] = 3;
                iArr[2] = 3;
                iArr[3] = 4;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 229:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 231:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 1;
                iArr[2] = 2;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 232:
                // fill-array-data instruction
                iArr[0] = 1;
                iArr[1] = 1;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 234:
                // fill-array-data instruction
                iArr[0] = 4;
                iArr[1] = 1;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 235:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 3;
                iArr[2] = 1;
                iArr[3] = 1;
                iArr[4] = 1;
                iArr[5] = 2;
                break;
            case 236:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 3;
                iArr[2] = 4;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            case 237:
                // fill-array-data instruction
                iArr[0] = 3;
                iArr[1] = 2;
                iArr[2] = 4;
                iArr[3] = 3;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
            default:
                // fill-array-data instruction
                iArr[0] = 2;
                iArr[1] = 2;
                iArr[2] = 2;
                iArr[3] = 2;
                iArr[4] = 2;
                iArr[5] = 2;
                break;
        }
        return iArr;
    }

    @Override // ja.d
    public final void a(Handler handler, u8.a aVar) {
        aVar.getClass();
        d.a.C0139a c0139a = this.f13071b;
        c0139a.getClass();
        c0139a.a(aVar);
        c0139a.f13033a.add(new d.a.C0139a.C0140a(handler, aVar));
    }

    @Override // ja.d
    public final /* synthetic */ void b() {
    }

    @Override // ja.x
    public final void c() {
    }

    @Override // ja.d
    public final void d(u8.a aVar) {
        this.f13071b.a(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0014 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:15:0x0016 A[Catch: all -> 0x001e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0004, B:15:0x0016), top: B:21:0x0004 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:13:0x0014, please report this as an issue */
    @Override // ja.x
    public final synchronized void e(j jVar, boolean z10, int i10) {
        boolean z11 = false;
        if (!z10) {
            if (z11) {
                this.f13076h += (long) i10;
                return;
            }
            return;
        } else {
            if (!((jVar.f13056i & 8) == 8)) {
                z11 = true;
            }
            if (z11) {
                return;
            }
            this.f13076h += (long) i10;
            return;
        }
        throw th;
    }

    @Override // ja.d
    public final m f() {
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0013  */
    /* JADX WARN: Code duplicated, block: B:14:0x0016 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:16:0x0018 A[Catch: all -> 0x007b, TRY_ENTER, TryCatch #0 {, blocks: (B:5:0x0005, B:16:0x0018, B:19:0x001d, B:21:0x003a, B:23:0x0054, B:26:0x0066, B:25:0x005d, B:27:0x0074), top: B:33:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x001c  */
    /* JADX WARN: Code duplicated, block: B:21:0x003a A[Catch: all -> 0x007b, TryCatch #0 {, blocks: (B:5:0x0005, B:16:0x0018, B:19:0x001d, B:21:0x003a, B:23:0x0054, B:26:0x0066, B:25:0x005d, B:27:0x0074), top: B:33:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x005d A[Catch: all -> 0x007b, TryCatch #0 {, blocks: (B:5:0x0005, B:16:0x0018, B:19:0x001d, B:21:0x003a, B:23:0x0054, B:26:0x0066, B:25:0x005d, B:27:0x0074), top: B:33:0x0005 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:14:0x0016, please report this as an issue */
    @Override // ja.x
    public final synchronized void g(j jVar, boolean z10) {
        boolean z11;
        long jA;
        int i10;
        long j10;
        if (!z10) {
            z11 = false;
            if (z11) {
                ka.a.e(this.f13074f > 0);
                jA = this.d.a();
                i10 = (int) (jA - this.f13075g);
                this.f13078j += (long) i10;
                long j11 = this.f13079k;
                j10 = this.f13076h;
                this.f13079k = j11 + j10;
                if (i10 > 0) {
                    this.f13072c.a((j10 * 8000.0f) / i10, (int) Math.sqrt(j10));
                    if (this.f13078j < 2000) {
                        this.f13080l = (long) this.f13072c.b();
                    } else {
                        this.f13080l = (long) this.f13072c.b();
                    }
                    l(i10, this.f13076h, this.f13080l);
                    this.f13075g = jA;
                    this.f13076h = 0L;
                }
                this.f13074f--;
                return;
            }
            return;
        }
        if ((jVar.f13056i & 8) == 8) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            return;
        }
        ka.a.e(this.f13074f > 0);
        jA = this.d.a();
        i10 = (int) (jA - this.f13075g);
        this.f13078j += (long) i10;
        long j12 = this.f13079k;
        j10 = this.f13076h;
        this.f13079k = j12 + j10;
        if (i10 > 0) {
            this.f13072c.a((j10 * 8000.0f) / i10, (int) Math.sqrt(j10));
            if (this.f13078j < 2000 || this.f13079k >= 524288) {
                this.f13080l = (long) this.f13072c.b();
            }
            l(i10, this.f13076h, this.f13080l);
            this.f13075g = jA;
            this.f13076h = 0L;
        }
        this.f13074f--;
        return;
        throw th;
    }

    @Override // ja.d
    public final synchronized long h() {
        return this.f13080l;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0014 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:15:0x0016 A[Catch: all -> 0x0029, TRY_ENTER, TryCatch #0 {, blocks: (B:5:0x0005, B:15:0x0016, B:17:0x001a, B:18:0x0022), top: B:24:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x001a A[Catch: all -> 0x0029, TryCatch #0 {, blocks: (B:5:0x0005, B:15:0x0016, B:17:0x001a, B:18:0x0022), top: B:24:0x0005 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:13:0x0014, please report this as an issue */
    @Override // ja.x
    public final synchronized void i(j jVar, boolean z10) {
        boolean z11 = false;
        if (!z10) {
            if (z11) {
                if (this.f13074f == 0) {
                    this.f13075g = this.d.a();
                }
                this.f13074f++;
                return;
            }
            return;
        }
        if (!((jVar.f13056i & 8) == 8)) {
            z11 = true;
        }
        if (z11) {
            return;
        }
        if (this.f13074f == 0) {
            this.f13075g = this.d.a();
        }
        this.f13074f++;
        return;
        throw th;
    }

    public final long k(int i10) {
        Integer numValueOf = Integer.valueOf(i10);
        ImmutableMap<Integer, Long> immutableMap = this.f13070a;
        Long l10 = immutableMap.get(numValueOf);
        if (l10 == null) {
            l10 = immutableMap.get(0);
        }
        if (l10 == null) {
            l10 = 1000000L;
        }
        return l10.longValue();
    }

    public final void l(final int i10, final long j10, final long j11) {
        if (i10 == 0 && j10 == 0 && j11 == this.f13081m) {
            return;
        }
        this.f13081m = j11;
        for (final d.a.C0139a.C0140a c0140a : this.f13071b.f13033a) {
            if (!c0140a.f13036c) {
                c0140a.f13034a.post(new Runnable() { // from class: ja.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        c0140a.f13035b.r(i10, j10, j11);
                    }
                });
            }
        }
    }
}
