package com.google.android.exoplayer2.source.hls.playlist;

import a.j;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.i;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.source.hls.n;
import com.google.common.collect.ImmutableList;
import f9.h;
import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ka.x;
import ka.z;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes.dex */
public final class HlsPlaylistParser implements com.google.android.exoplayer2.upstream.c.a<x9.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f6675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f6676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f6654c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    public static final Pattern d = Pattern.compile("VIDEO=\"(.+?)\"");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f6655e = Pattern.compile("AUDIO=\"(.+?)\"");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f6656f = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f6657g = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f6658h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Pattern f6659i = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f6660j = Pattern.compile("CODECS=\"(.+?)\"");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Pattern f6661k = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f6662l = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f6663m = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Pattern f6664n = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Pattern f6665o = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Pattern f6666p = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Pattern f6667q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Pattern f6668r = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Pattern f6669s = b("CAN-SKIP-DATERANGES");
    public static final Pattern t = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Pattern f6670u = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Pattern f6671v = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Pattern f6672w = b("CAN-BLOCK-RELOAD");
    public static final Pattern x = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Pattern f6673y = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Pattern f6674z = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    public static final Pattern A = Pattern.compile("LAST-MSN=(\\d+)\\b");
    public static final Pattern B = Pattern.compile("LAST-PART=(\\d+)\\b");
    public static final Pattern C = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern D = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    public static final Pattern E = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    public static final Pattern F = Pattern.compile("BYTERANGE-START=(\\d+)\\b");
    public static final Pattern G = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");
    public static final Pattern H = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    public static final Pattern I = Pattern.compile("KEYFORMAT=\"(.+?)\"");
    public static final Pattern J = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");
    public static final Pattern K = Pattern.compile("URI=\"(.+?)\"");
    public static final Pattern L = Pattern.compile("IV=([^,.*]+)");
    public static final Pattern M = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern N = Pattern.compile("TYPE=(PART|MAP)");
    public static final Pattern O = Pattern.compile("LANGUAGE=\"(.+?)\"");
    public static final Pattern P = Pattern.compile("NAME=\"(.+?)\"");
    public static final Pattern Q = Pattern.compile("GROUP-ID=\"(.+?)\"");
    public static final Pattern R = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");
    public static final Pattern S = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    public static final Pattern T = b("AUTOSELECT");
    public static final Pattern U = b("DEFAULT");
    public static final Pattern V = b("FORCED");
    public static final Pattern W = b("INDEPENDENT");
    public static final Pattern X = b("GAP");
    public static final Pattern Y = b("PRECISE");
    public static final Pattern Z = Pattern.compile("VALUE=\"(.+?)\"");

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final Pattern f6652a0 = Pattern.compile("IMPORT=\"(.+?)\"");

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final Pattern f6653b0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    public static final class DeltaUpdateException extends IOException {
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BufferedReader f6677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Queue<String> f6678b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f6679c;

        public a(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
            this.f6678b = arrayDeque;
            this.f6677a = bufferedReader;
        }

        @EnsuresNonNullIf(expression = {"next"}, result = true)
        public final boolean a() throws IOException {
            String strTrim;
            if (this.f6679c != null) {
                return true;
            }
            Queue<String> queue = this.f6678b;
            if (!queue.isEmpty()) {
                String strPoll = queue.poll();
                strPoll.getClass();
                this.f6679c = strPoll;
                return true;
            }
            do {
                String line = this.f6677a.readLine();
                this.f6679c = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.f6679c = strTrim;
            } while (strTrim.isEmpty());
            return true;
        }

        public final String b() {
            if (!a()) {
                throw new NoSuchElementException();
            }
            String str = this.f6679c;
            this.f6679c = null;
            return str;
        }
    }

    public HlsPlaylistParser(d dVar, c cVar) {
        this.f6675a = dVar;
        this.f6676b = cVar;
    }

    public static Pattern b(String str) {
        StringBuilder sb2 = new StringBuilder(str.length() + 9);
        sb2.append(str);
        sb2.append("=(NO|YES)");
        return Pattern.compile(sb2.toString());
    }

    public static com.google.android.exoplayer2.drm.b c(String str, com.google.android.exoplayer2.drm.b.C0058b[] c0058bArr) {
        com.google.android.exoplayer2.drm.b.C0058b[] c0058bArr2 = new com.google.android.exoplayer2.drm.b.C0058b[c0058bArr.length];
        for (int i10 = 0; i10 < c0058bArr.length; i10++) {
            com.google.android.exoplayer2.drm.b.C0058b c0058b = c0058bArr[i10];
            c0058bArr2[i10] = new com.google.android.exoplayer2.drm.b.C0058b(c0058b.f6059b, c0058b.f6060c, c0058b.d, null);
        }
        return new com.google.android.exoplayer2.drm.b(str, true, c0058bArr2);
    }

    public static com.google.android.exoplayer2.drm.b.C0058b d(String str, String str2, HashMap map) throws ParserException {
        String strK = k(str, J, "1", map);
        boolean zEquals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = K;
        if (zEquals) {
            String strL = l(str, pattern, map);
            return new com.google.android.exoplayer2.drm.b.C0058b(i.d, null, "video/mp4", Base64.decode(strL.substring(strL.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            return new com.google.android.exoplayer2.drm.b.C0058b(i.d, null, "hls", z.w(str));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strK)) {
            return null;
        }
        String strL2 = l(str, pattern, map);
        byte[] bArrDecode = Base64.decode(strL2.substring(strL2.indexOf(44)), 0);
        UUID uuid = i.f6154e;
        return new com.google.android.exoplayer2.drm.b.C0058b(uuid, null, "video/mp4", h.a(uuid, bArrDecode));
    }

    public static int e(String str, Pattern pattern) {
        return Integer.parseInt(l(str, pattern, Collections.emptyMap()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static c f(d dVar, c cVar, a aVar, String str) throws DeltaUpdateException, ParserException {
        HashMap map;
        ArrayList arrayList;
        String strL;
        int i10;
        String strK;
        int i11;
        int i12;
        long j10;
        long j11;
        HashMap map2;
        HashMap map3;
        com.google.android.exoplayer2.drm.b bVar;
        boolean z10 = dVar.f18744c;
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        c.e eVar = new c.e(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap = new TreeMap();
        cVar = cVar;
        dVar = dVar;
        boolean z11 = z10;
        c.e eVar2 = eVar;
        String strK2 = "";
        long jA = 0;
        long j12 = 0;
        long j13 = 0;
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        long jLongValue = 0;
        long j17 = 0;
        long j18 = -1;
        int i13 = 0;
        long j19 = -9223372036854775807L;
        boolean zH = false;
        boolean z12 = false;
        int i14 = 0;
        int iE = 1;
        long jE = -9223372036854775807L;
        long j20 = -9223372036854775807L;
        boolean z13 = false;
        com.google.android.exoplayer2.drm.b bVarC = null;
        com.google.android.exoplayer2.drm.b bVar2 = null;
        boolean z14 = false;
        String str2 = null;
        String strL2 = null;
        String str3 = null;
        int i15 = 0;
        boolean z15 = false;
        c.C0063c c0063c = null;
        ArrayList arrayList6 = arrayList3;
        c.a aVar2 = null;
        while (aVar.a()) {
            String strB = aVar.b();
            if (strB.startsWith("#EXT")) {
                arrayList5.add(strB);
            }
            if (strB.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String strL3 = l(strB, f6667q, map4);
                if ("VOD".equals(strL3)) {
                    i13 = 1;
                } else if ("EVENT".equals(strL3)) {
                    i13 = 2;
                }
            } else if (strB.equals("#EXT-X-I-FRAMES-ONLY")) {
                z15 = true;
            } else if (strB.startsWith("#EXT-X-START")) {
                double d10 = Double.parseDouble(l(strB, C, Collections.emptyMap()));
                zH = h(strB, Y);
                j19 = (long) (d10 * 1000000.0d);
                i13 = i13;
            } else {
                int i16 = i13;
                if (strB.startsWith("#EXT-X-SERVER-CONTROL")) {
                    double dI = i(strB, f6668r);
                    long j21 = dI == -9.223372036854776E18d ? -9223372036854775807L : (long) (dI * 1000000.0d);
                    boolean zH2 = h(strB, f6669s);
                    double dI2 = i(strB, f6670u);
                    long j22 = dI2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dI2 * 1000000.0d);
                    double dI3 = i(strB, f6671v);
                    eVar2 = new c.e(j21, zH2, j22, dI3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dI3 * 1000000.0d), h(strB, f6672w));
                } else if (strB.startsWith("#EXT-X-PART-INF")) {
                    j20 = (long) (Double.parseDouble(l(strB, f6665o, Collections.emptyMap())) * 1000000.0d);
                } else {
                    boolean zStartsWith = strB.startsWith("#EXT-X-MAP");
                    Pattern pattern = E;
                    arrayList = arrayList5;
                    Pattern pattern2 = K;
                    if (zStartsWith) {
                        String strL4 = l(strB, pattern2, map4);
                        String strK3 = k(strB, pattern, null, map4);
                        if (strK3 != null) {
                            int i17 = z.f13456a;
                            String[] strArrSplit = strK3.split("@", -1);
                            j18 = Long.parseLong(strArrSplit[0]);
                            if (strArrSplit.length > 1) {
                                j13 = Long.parseLong(strArrSplit[1]);
                            }
                        }
                        if (j18 == -1) {
                            j13 = 0;
                        }
                        if (strL2 != null && str2 == null) {
                            throw ParserException.createForMalformedManifest("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
                        }
                        c0063c = new c.C0063c(j13, j18, strL4, strL2, str2);
                        if (j18 != -1) {
                            j13 += j18;
                        }
                        i13 = i16;
                        j18 = -1;
                        arrayList5 = arrayList;
                    } else {
                        map = map5;
                        c.a aVar3 = aVar2;
                        if (strB.startsWith("#EXT-X-TARGETDURATION")) {
                            jE = ((long) e(strB, f6663m)) * 1000000;
                        } else if (strB.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                            j12 = Long.parseLong(l(strB, x, Collections.emptyMap()));
                            j14 = j12;
                            aVar2 = aVar3;
                            dVar = dVar;
                            str3 = str3;
                            arrayList5 = arrayList;
                            map5 = map;
                            i13 = i16;
                        } else if (strB.startsWith("#EXT-X-VERSION")) {
                            iE = e(strB, f6666p);
                        } else {
                            if (strB.startsWith("#EXT-X-DEFINE")) {
                                String strK4 = k(strB, f6652a0, null, map4);
                                if (strK4 != null) {
                                    strL = dVar.f6751l.get(strK4);
                                    if (strL != null) {
                                    }
                                    i16 = i16;
                                    str3 = str3;
                                } else {
                                    strK4 = l(strB, P, map4);
                                    strL = l(strB, Z, map4);
                                }
                                map4.put(strK4, strL);
                                i16 = i16;
                                str3 = str3;
                            } else if (strB.startsWith("#EXTINF")) {
                                jLongValue = new BigDecimal(l(strB, f6673y, Collections.emptyMap())).multiply(new BigDecimal(1000000L)).longValue();
                                strK2 = k(strB, f6674z, "", map4);
                            } else {
                                if (strB.startsWith("#EXT-X-SKIP")) {
                                    int iE2 = e(strB, t);
                                    ka.a.e(cVar != null && arrayList2.isEmpty());
                                    int i18 = z.f13456a;
                                    int i19 = (int) (j12 - cVar.f6711k);
                                    int i20 = iE2 + i19;
                                    if (i19 < 0 || i20 > cVar.f6718r.size()) {
                                        throw new DeltaUpdateException();
                                    }
                                    while (i19 < i20) {
                                        c.C0063c c0063c2 = (c.C0063c) cVar.f6718r.get(i19);
                                        if (j12 != cVar.f6711k) {
                                            int i21 = (cVar.f6710j - i14) + c0063c2.d;
                                            ArrayList arrayList7 = new ArrayList();
                                            long j23 = j16;
                                            int i22 = 0;
                                            while (true) {
                                                ImmutableList immutableList = c0063c2.f6728m;
                                                if (i22 >= immutableList.size()) {
                                                    break;
                                                }
                                                c.a aVar4 = (c.a) immutableList.get(i22);
                                                arrayList7.add(new c.a(aVar4.f6729a, aVar4.f6730b, aVar4.f6731c, i21, j23, aVar4.f6733f, aVar4.f6734g, aVar4.f6735h, aVar4.f6736i, aVar4.f6737j, aVar4.f6738k, aVar4.f6722l, aVar4.f6723m));
                                                j23 += aVar4.f6731c;
                                                i22++;
                                                i16 = i16;
                                            }
                                            i10 = i16;
                                            c0063c2 = new c.C0063c(c0063c2.f6729a, c0063c2.f6730b, c0063c2.f6727l, c0063c2.f6731c, i21, j16, c0063c2.f6733f, c0063c2.f6734g, c0063c2.f6735h, c0063c2.f6736i, c0063c2.f6737j, c0063c2.f6738k, arrayList7);
                                        } else {
                                            i10 = i16;
                                        }
                                        arrayList2.add(c0063c2);
                                        j16 += c0063c2.f6731c;
                                        long j24 = c0063c2.f6737j;
                                        if (j24 != -1) {
                                            j13 = c0063c2.f6736i + j24;
                                        }
                                        String str4 = c0063c2.f6735h;
                                        if (str4 == null || !str4.equals(Long.toHexString(j14))) {
                                            str2 = str4;
                                        }
                                        j14++;
                                        i19++;
                                        int i23 = c0063c2.d;
                                        c.C0063c c0063c3 = c0063c2.f6730b;
                                        com.google.android.exoplayer2.drm.b bVar3 = c0063c2.f6733f;
                                        cVar = cVar;
                                        i15 = i23;
                                        c0063c = c0063c3;
                                        strL2 = c0063c2.f6734g;
                                        bVar2 = bVar3;
                                        j15 = j16;
                                        i16 = i10;
                                    }
                                    i16 = i16;
                                    str3 = str3;
                                } else {
                                    i16 = i16;
                                    if (strB.startsWith("#EXT-X-KEY")) {
                                        String strL5 = l(strB, H, map4);
                                        String strK5 = k(strB, I, "identity", map4);
                                        if ("NONE".equals(strL5)) {
                                            treeMap.clear();
                                            strK = null;
                                        } else {
                                            strK = k(strB, L, null, map4);
                                            if ("identity".equals(strK5)) {
                                                if ("AES-128".equals(strL5)) {
                                                    strL2 = l(strB, pattern2, map4);
                                                    str2 = strK;
                                                }
                                                dVar = dVar;
                                            } else {
                                                String str5 = str3;
                                                str3 = str5 == null ? ("SAMPLE-AES-CENC".equals(strL5) || "SAMPLE-AES-CTR".equals(strL5)) ? "cenc" : "cbcs" : str5;
                                                com.google.android.exoplayer2.drm.b.C0058b c0058bD = d(strB, strK5, map4);
                                                if (c0058bD != null) {
                                                    treeMap.put(strK5, c0058bD);
                                                }
                                                strL2 = null;
                                                dVar = dVar;
                                            }
                                            str2 = strK;
                                            strL2 = null;
                                            dVar = dVar;
                                        }
                                        str2 = strK;
                                        bVar2 = null;
                                        strL2 = null;
                                        dVar = dVar;
                                    } else {
                                        str3 = str3;
                                        if (strB.startsWith("#EXT-X-BYTERANGE")) {
                                            String strL6 = l(strB, D, map4);
                                            int i24 = z.f13456a;
                                            String[] strArrSplit2 = strL6.split("@", -1);
                                            j18 = Long.parseLong(strArrSplit2[0]);
                                            if (strArrSplit2.length > 1) {
                                                j13 = Long.parseLong(strArrSplit2[1]);
                                            }
                                        } else {
                                            if (strB.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                                i14 = Integer.parseInt(strB.substring(strB.indexOf(58) + 1));
                                                dVar = dVar;
                                                cVar = cVar;
                                                aVar2 = aVar3;
                                                z12 = true;
                                            } else if (strB.equals("#EXT-X-DISCONTINUITY")) {
                                                i15++;
                                            } else if (strB.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                                if (jA == 0) {
                                                    String strSubstring = strB.substring(strB.indexOf(58) + 1);
                                                    Matcher matcher = z.f13461g.matcher(strSubstring);
                                                    if (!matcher.matches()) {
                                                        String strValueOf = String.valueOf(strSubstring);
                                                        throw ParserException.createForMalformedContainer(strValueOf.length() != 0 ? "Invalid date/time format: ".concat(strValueOf) : new String("Invalid date/time format: "), null);
                                                    }
                                                    if (matcher.group(9) == null || matcher.group(9).equalsIgnoreCase("Z")) {
                                                        i11 = 0;
                                                    } else {
                                                        i11 = (Integer.parseInt(matcher.group(12)) * 60) + Integer.parseInt(matcher.group(13));
                                                        if ("-".equals(matcher.group(11))) {
                                                            i11 *= -1;
                                                        }
                                                    }
                                                    GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
                                                    gregorianCalendar.clear();
                                                    gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
                                                    if (!TextUtils.isEmpty(matcher.group(8))) {
                                                        String strValueOf2 = String.valueOf(matcher.group(8));
                                                        gregorianCalendar.set(14, new BigDecimal(strValueOf2.length() != 0 ? "0.".concat(strValueOf2) : new String("0.")).movePointRight(3).intValue());
                                                    }
                                                    long timeInMillis = gregorianCalendar.getTimeInMillis();
                                                    if (i11 != 0) {
                                                        timeInMillis -= (long) (i11 * 60000);
                                                    }
                                                    jA = z.A(timeInMillis) - j16;
                                                }
                                            } else if (strB.equals("#EXT-X-GAP")) {
                                                dVar = dVar;
                                                cVar = cVar;
                                                aVar2 = aVar3;
                                                z14 = true;
                                            } else if (strB.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                                dVar = dVar;
                                                cVar = cVar;
                                                aVar2 = aVar3;
                                                z11 = true;
                                            } else if (strB.equals("#EXT-X-ENDLIST")) {
                                                dVar = dVar;
                                                cVar = cVar;
                                                aVar2 = aVar3;
                                                z13 = true;
                                            } else if (strB.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                long j25 = j(strB, A);
                                                Matcher matcher2 = B.matcher(strB);
                                                if (matcher2.find()) {
                                                    String strGroup = matcher2.group(1);
                                                    strGroup.getClass();
                                                    i12 = Integer.parseInt(strGroup);
                                                } else {
                                                    i12 = -1;
                                                }
                                                arrayList4.add(new c.b(Uri.parse(x.c(str, l(strB, pattern2, map4))), j25, i12));
                                            } else if (strB.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                if (aVar3 == null && "PART".equals(l(strB, N, map4))) {
                                                    String strL7 = l(strB, pattern2, map4);
                                                    long j26 = j(strB, F);
                                                    long j27 = j(strB, G);
                                                    String hexString = strL2 == null ? null : str2 != null ? str2 : Long.toHexString(j14);
                                                    if (bVar2 == null && !treeMap.isEmpty()) {
                                                        com.google.android.exoplayer2.drm.b.C0058b[] c0058bArr = (com.google.android.exoplayer2.drm.b.C0058b[]) treeMap.values().toArray(new com.google.android.exoplayer2.drm.b.C0058b[0]);
                                                        com.google.android.exoplayer2.drm.b bVar4 = new com.google.android.exoplayer2.drm.b(str3, true, c0058bArr);
                                                        if (bVarC == null) {
                                                            bVarC = c(str3, c0058bArr);
                                                        }
                                                        bVar2 = bVar4;
                                                    }
                                                    aVar2 = (j26 == -1 || j27 != -1) ? new c.a(strL7, c0063c, 0L, i15, j15, bVar2, strL2, hexString, j26 != -1 ? j26 : 0L, j27, false, false, true) : aVar3;
                                                    dVar = dVar;
                                                    cVar = cVar;
                                                }
                                            } else if (strB.startsWith("#EXT-X-PART")) {
                                                String hexString2 = strL2 == null ? null : str2 != null ? str2 : Long.toHexString(j14);
                                                String strL8 = l(strB, pattern2, map4);
                                                long j28 = (long) (Double.parseDouble(l(strB, f6664n, Collections.emptyMap())) * 1000000.0d);
                                                boolean zH3 = h(strB, W) | (z11 && arrayList6.isEmpty());
                                                boolean zH4 = h(strB, X);
                                                String strK6 = k(strB, pattern, null, map4);
                                                if (strK6 != null) {
                                                    int i25 = z.f13456a;
                                                    String[] strArrSplit3 = strK6.split("@", -1);
                                                    j10 = Long.parseLong(strArrSplit3[0]);
                                                    if (strArrSplit3.length > 1) {
                                                        j17 = Long.parseLong(strArrSplit3[1]);
                                                    }
                                                } else {
                                                    j10 = -1;
                                                }
                                                if (j10 == -1) {
                                                    j17 = 0;
                                                }
                                                if (bVar2 == null && !treeMap.isEmpty()) {
                                                    com.google.android.exoplayer2.drm.b.C0058b[] c0058bArr2 = (com.google.android.exoplayer2.drm.b.C0058b[]) treeMap.values().toArray(new com.google.android.exoplayer2.drm.b.C0058b[0]);
                                                    com.google.android.exoplayer2.drm.b bVar5 = new com.google.android.exoplayer2.drm.b(str3, true, c0058bArr2);
                                                    if (bVarC == null) {
                                                        bVarC = c(str3, c0058bArr2);
                                                    }
                                                    bVar2 = bVar5;
                                                }
                                                arrayList6.add(new c.a(strL8, c0063c, j28, i15, j15, bVar2, strL2, hexString2, j17, j10, zH4, zH3, false));
                                                j15 += j28;
                                                if (j10 != -1) {
                                                    j17 += j10;
                                                }
                                                dVar = dVar;
                                                str3 = str3;
                                            } else if (!strB.startsWith("#")) {
                                                String hexString3 = strL2 == null ? null : str2 != null ? str2 : Long.toHexString(j14);
                                                long j29 = j14 + 1;
                                                String strM = m(strB, map4);
                                                c.C0063c c0063c4 = (c.C0063c) map.get(strM);
                                                if (j18 == -1) {
                                                    j11 = 0;
                                                } else {
                                                    if (z15 && c0063c == null && c0063c4 == null) {
                                                        c0063c4 = new c.C0063c(0L, j13, strM, null, null);
                                                        map.put(strM, c0063c4);
                                                    }
                                                    j11 = j13;
                                                }
                                                if (bVar2 != null || treeMap.isEmpty()) {
                                                    map2 = map4;
                                                    map3 = map;
                                                    bVar = bVar2;
                                                } else {
                                                    map2 = map4;
                                                    map3 = map;
                                                    com.google.android.exoplayer2.drm.b.C0058b[] c0058bArr3 = (com.google.android.exoplayer2.drm.b.C0058b[]) treeMap.values().toArray(new com.google.android.exoplayer2.drm.b.C0058b[0]);
                                                    bVar = new com.google.android.exoplayer2.drm.b(str3, true, c0058bArr3);
                                                    if (bVarC == null) {
                                                        bVarC = c(str3, c0058bArr3);
                                                    }
                                                }
                                                arrayList2.add(new c.C0063c(strM, c0063c != null ? c0063c : c0063c4, strK2, jLongValue, i15, j16, bVar, strL2, hexString3, j11, j18, z14, arrayList6));
                                                j15 = j16 + jLongValue;
                                                arrayList6 = new ArrayList();
                                                if (j18 != -1) {
                                                    j11 += j18;
                                                }
                                                j13 = j11;
                                                dVar = dVar;
                                                str3 = str3;
                                                strK2 = "";
                                                bVar2 = bVar;
                                                j14 = j29;
                                                jLongValue = 0;
                                                j18 = -1;
                                                j16 = j15;
                                                map4 = map2;
                                                arrayList5 = arrayList;
                                                map5 = map3;
                                                aVar2 = aVar3;
                                                i13 = i16;
                                                z14 = false;
                                                cVar = cVar;
                                            }
                                            dVar = dVar;
                                            str3 = str3;
                                            arrayList5 = arrayList;
                                            map5 = map;
                                            i13 = i16;
                                        }
                                    }
                                    arrayList5 = arrayList;
                                    map5 = map;
                                    aVar2 = aVar3;
                                    i13 = i16;
                                }
                                aVar2 = aVar3;
                                dVar = dVar;
                                str3 = str3;
                                arrayList5 = arrayList;
                                map5 = map;
                                i13 = i16;
                            }
                            dVar = dVar;
                            str3 = str3;
                            map4 = map4;
                            arrayList5 = arrayList;
                            map5 = map;
                            aVar2 = aVar3;
                            i13 = i16;
                        }
                        aVar2 = aVar3;
                        dVar = dVar;
                        str3 = str3;
                        arrayList5 = arrayList;
                        map5 = map;
                        i13 = i16;
                    }
                }
                map = map5;
                arrayList = arrayList5;
                dVar = dVar;
                i16 = i16;
                dVar = dVar;
                str3 = str3;
                arrayList5 = arrayList;
                map5 = map;
                i13 = i16;
            }
        }
        int i26 = i13;
        c.a aVar5 = aVar2;
        ArrayList arrayList8 = arrayList5;
        HashMap map6 = new HashMap();
        for (int i27 = 0; i27 < arrayList4.size(); i27++) {
            c.b bVar6 = (c.b) arrayList4.get(i27);
            long size = bVar6.f6725b;
            if (size == -1) {
                size = (j12 + ((long) arrayList2.size())) - (arrayList6.isEmpty() ? 1L : 0L);
            }
            int size2 = bVar6.f6726c;
            if (size2 == -1 && j20 != -9223372036854775807L) {
                size2 = (arrayList6.isEmpty() ? ((c.C0063c) fd.b.D(arrayList2)).f6728m : arrayList6).size() - 1;
            }
            Uri uri = bVar6.f6724a;
            map6.put(uri, new c.b(uri, size, size2));
        }
        if (aVar5 != null) {
            arrayList6.add(aVar5);
        }
        return new c(i26, str, arrayList8, j19, zH, jA, z12, i14, j12, iE, jE, j20, z11, z13, jA != 0, bVarC, arrayList2, arrayList6, eVar2, map6);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:128:0x03af  */
    /* JADX WARN: Code duplicated, block: B:147:0x03f5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    public static d g(a aVar, String str) throws IOException {
        String str2;
        int i10;
        byte b10;
        j0 j0Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        d.b bVar;
        String strD;
        ArrayList arrayList3;
        j0 j0Var2;
        j0 j0Var3;
        int i11;
        String str3;
        d.b bVar2;
        String strD2;
        d.b bVar3;
        int i12;
        ArrayList arrayList4;
        int i13;
        int i14;
        String strM;
        HashMap map;
        String str4 = str;
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            boolean zA = aVar.a();
            Pattern pattern = K;
            String str5 = "application/x-mpegURL";
            boolean z12 = z11;
            Pattern pattern2 = P;
            if (!zA) {
                ArrayList arrayList13 = arrayList10;
                ArrayList arrayList14 = arrayList6;
                ArrayList arrayList15 = arrayList7;
                ArrayList arrayList16 = arrayList8;
                ArrayList arrayList17 = arrayList9;
                ArrayList arrayList18 = arrayList12;
                ArrayList arrayList19 = arrayList11;
                HashMap map4 = map2;
                ArrayList arrayList20 = new ArrayList();
                HashSet hashSet = new HashSet();
                int i15 = 0;
                while (i15 < arrayList5.size()) {
                    d.b bVar4 = (d.b) arrayList5.get(i15);
                    if (hashSet.add(bVar4.f6756a)) {
                        j0 j0Var4 = bVar4.f6757b;
                        ka.a.e(j0Var4.f6181j == null);
                        ArrayList arrayList21 = (ArrayList) map4.get(bVar4.f6756a);
                        arrayList21.getClass();
                        k9.a aVar2 = new k9.a(new n(null, null, arrayList21));
                        j0.a aVar3 = new j0.a(j0Var4);
                        aVar3.f6203i = aVar2;
                        arrayList20.add(new d.b(bVar4.f6756a, new j0(aVar3), bVar4.f6758c, bVar4.d, bVar4.f6759e, bVar4.f6760f));
                    }
                    i15++;
                    hashSet = hashSet;
                    map4 = map4;
                }
                int i16 = 0;
                ArrayList arrayList22 = null;
                j0 j0Var5 = null;
                while (i16 < arrayList13.size()) {
                    String str6 = (String) arrayList13.get(i16);
                    String strL = l(str6, Q, map3);
                    String strL2 = l(str6, pattern2, map3);
                    j0.a aVar4 = new j0.a();
                    Pattern pattern3 = pattern2;
                    aVar4.f6196a = a.i.f(strL2.length() + strL.length() + 1, strL, ":", strL2);
                    aVar4.f6197b = strL2;
                    aVar4.f6204j = str5;
                    boolean zH = h(str6, U);
                    ?? r10 = zH;
                    if (h(str6, V)) {
                        r10 = (zH ? 1 : 0) | 2;
                    }
                    int i17 = r10;
                    if (h(str6, T)) {
                        i17 = (r10 == true ? 1 : 0) | 4;
                    }
                    aVar4.d = i17;
                    String strK = k(str6, R, null, map3);
                    if (TextUtils.isEmpty(strK)) {
                        i10 = 0;
                        str2 = str5;
                    } else {
                        int i18 = z.f13456a;
                        str2 = str5;
                        String[] strArrSplit = strK.split(",", -1);
                        int i19 = z.j("public.accessibility.describes-video", strArrSplit) ? 512 : 0;
                        if (z.j("public.accessibility.transcribes-spoken-dialog", strArrSplit)) {
                            i19 |= 4096;
                        }
                        if (z.j("public.accessibility.describes-music-and-sound", strArrSplit)) {
                            i19 |= 1024;
                        }
                        i10 = z.j("public.easy-to-read", strArrSplit) ? i19 | 8192 : i19;
                    }
                    aVar4.f6199e = i10;
                    aVar4.f6198c = k(str6, O, null, map3);
                    String strK2 = k(str6, pattern, null, map3);
                    Uri uriD = strK2 == null ? null : x.d(str4, strK2);
                    Pattern pattern4 = pattern;
                    k9.a aVar5 = new k9.a(new n(strL, strL2, Collections.emptyList()));
                    switch (l(str6, M, map3)) {
                        case "SUBTITLES":
                            b10 = 0;
                            break;
                        case "CLOSED-CAPTIONS":
                            b10 = 1;
                            break;
                        case "AUDIO":
                            b10 = 2;
                            break;
                        case "VIDEO":
                            b10 = 3;
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    if (b10 != 0) {
                        if (b10 == 1) {
                            j0Var3 = j0Var5;
                            arrayList = arrayList15;
                            arrayList2 = arrayList14;
                            String strL3 = l(str6, S, map3);
                            if (strL3.startsWith("CC")) {
                                i11 = Integer.parseInt(strL3.substring(2));
                                str3 = "application/cea-608";
                            } else {
                                i11 = Integer.parseInt(strL3.substring(7));
                                str3 = "application/cea-708";
                            }
                            if (arrayList22 == null) {
                                arrayList22 = new ArrayList();
                            }
                            aVar4.f6205k = str3;
                            aVar4.C = i11;
                            arrayList22.add(new j0(aVar4));
                        } else if (b10 != 2) {
                            if (b10 != 3) {
                                arrayList2 = arrayList14;
                            } else {
                                int i20 = 0;
                                while (true) {
                                    if (i20 < arrayList5.size()) {
                                        bVar3 = (d.b) arrayList5.get(i20);
                                        if (!strL.equals(bVar3.f6758c)) {
                                            i20++;
                                        }
                                    } else {
                                        bVar3 = null;
                                    }
                                }
                                if (bVar3 != null) {
                                    j0 j0Var6 = bVar3.f6757b;
                                    String strP = z.p(2, j0Var6.f6180i);
                                    aVar4.f6202h = strP;
                                    aVar4.f6205k = ka.n.d(strP);
                                    aVar4.f6210p = j0Var6.f6188q;
                                    aVar4.f6211q = j0Var6.f6189r;
                                    aVar4.f6212r = j0Var6.f6190s;
                                }
                                if (uriD == null) {
                                    arrayList2 = arrayList14;
                                } else {
                                    aVar4.f6203i = aVar5;
                                    arrayList2 = arrayList14;
                                    arrayList2.add(new d.a(uriD, new j0(aVar4), strL2));
                                }
                            }
                            j0Var = j0Var5;
                            arrayList3 = arrayList16;
                            arrayList = arrayList15;
                        } else {
                            arrayList2 = arrayList14;
                            int i21 = 0;
                            while (true) {
                                if (i21 < arrayList5.size()) {
                                    bVar2 = (d.b) arrayList5.get(i21);
                                    j0Var3 = j0Var5;
                                    if (!strL.equals(bVar2.d)) {
                                        i21++;
                                        j0Var5 = j0Var3;
                                    }
                                } else {
                                    j0Var3 = j0Var5;
                                    bVar2 = null;
                                }
                            }
                            if (bVar2 != null) {
                                String strP2 = z.p(1, bVar2.f6757b.f6180i);
                                aVar4.f6202h = strP2;
                                strD2 = ka.n.d(strP2);
                            } else {
                                strD2 = null;
                            }
                            String strK3 = k(str6, f6659i, null, map3);
                            if (strK3 != null) {
                                int i22 = z.f13456a;
                                aVar4.x = Integer.parseInt(strK3.split(PackagingURIHelper.FORWARD_SLASH_STRING, 2)[0]);
                                if ("audio/eac3".equals(strD2) && strK3.endsWith("/JOC")) {
                                    aVar4.f6202h = "ec+3";
                                    strD2 = "audio/eac3-joc";
                                }
                            }
                            aVar4.f6205k = strD2;
                            if (uriD != null) {
                                aVar4.f6203i = aVar5;
                                arrayList = arrayList15;
                                arrayList.add(new d.a(uriD, new j0(aVar4), strL2));
                            } else {
                                arrayList = arrayList15;
                                if (bVar2 != null) {
                                    j0Var2 = new j0(aVar4);
                                }
                                arrayList3 = arrayList16;
                                i16++;
                                arrayList16 = arrayList3;
                                arrayList15 = arrayList;
                                arrayList14 = arrayList2;
                                pattern2 = pattern3;
                                str5 = str2;
                                pattern = pattern4;
                                j0Var5 = j0Var2;
                                str4 = str;
                            }
                        }
                        j0Var2 = j0Var3;
                        arrayList3 = arrayList16;
                        i16++;
                        arrayList16 = arrayList3;
                        arrayList15 = arrayList;
                        arrayList14 = arrayList2;
                        pattern2 = pattern3;
                        str5 = str2;
                        pattern = pattern4;
                        j0Var5 = j0Var2;
                        str4 = str;
                    } else {
                        j0Var = j0Var5;
                        arrayList = arrayList15;
                        arrayList2 = arrayList14;
                        int i23 = 0;
                        while (true) {
                            if (i23 < arrayList5.size()) {
                                bVar = (d.b) arrayList5.get(i23);
                                if (!strL.equals(bVar.f6759e)) {
                                    i23++;
                                }
                            } else {
                                bVar = null;
                            }
                        }
                        if (bVar != null) {
                            String strP3 = z.p(3, bVar.f6757b.f6180i);
                            aVar4.f6202h = strP3;
                            strD = ka.n.d(strP3);
                        } else {
                            strD = null;
                        }
                        if (strD == null) {
                            strD = "text/vtt";
                        }
                        aVar4.f6205k = strD;
                        aVar4.f6203i = aVar5;
                        if (uriD != null) {
                            arrayList3 = arrayList16;
                            arrayList3.add(new d.a(uriD, new j0(aVar4), strL2));
                        } else {
                            arrayList3 = arrayList16;
                            Log.w("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                        }
                    }
                    j0Var2 = j0Var;
                    i16++;
                    arrayList16 = arrayList3;
                    arrayList15 = arrayList;
                    arrayList14 = arrayList2;
                    pattern2 = pattern3;
                    str5 = str2;
                    pattern = pattern4;
                    j0Var5 = j0Var2;
                    str4 = str;
                }
                return new d(str, arrayList18, arrayList20, arrayList14, arrayList15, arrayList16, arrayList17, j0Var5, z10 ? Collections.emptyList() : arrayList22, z12, map3, arrayList19);
            }
            String strB = aVar.b();
            ArrayList arrayList23 = arrayList9;
            if (strB.startsWith("#EXT")) {
                arrayList12.add(strB);
            }
            boolean zStartsWith = strB.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            ArrayList arrayList24 = arrayList12;
            if (strB.startsWith("#EXT-X-DEFINE")) {
                map3.put(l(strB, pattern2, map3), l(strB, Z, map3));
            } else {
                if (strB.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    z11 = true;
                    arrayList4 = arrayList6;
                    map = map2;
                } else if (strB.startsWith("#EXT-X-MEDIA")) {
                    arrayList10.add(strB);
                } else if (strB.startsWith("#EXT-X-SESSION-KEY")) {
                    com.google.android.exoplayer2.drm.b.C0058b c0058bD = d(strB, k(strB, I, "identity", map3), map3);
                    if (c0058bD != null) {
                        String strL4 = l(strB, H, map3);
                        arrayList11.add(new com.google.android.exoplayer2.drm.b(("SAMPLE-AES-CENC".equals(strL4) || "SAMPLE-AES-CTR".equals(strL4)) ? "cenc" : "cbcs", true, c0058bD));
                    }
                } else if (strB.startsWith("#EXT-X-STREAM-INF") || zStartsWith) {
                    boolean zContains = strB.contains("CLOSED-CAPTIONS=NONE") | z10;
                    int i24 = zStartsWith ? 16384 : 0;
                    int iE = e(strB, f6658h);
                    Matcher matcher = f6654c.matcher(strB);
                    if (matcher.find()) {
                        String strGroup = matcher.group(1);
                        strGroup.getClass();
                        i12 = Integer.parseInt(strGroup);
                    } else {
                        i12 = -1;
                    }
                    String strK4 = k(strB, f6660j, null, map3);
                    String strK5 = k(strB, f6661k, null, map3);
                    if (strK5 != null) {
                        int i25 = z.f13456a;
                        arrayList4 = arrayList6;
                        String[] strArrSplit2 = strK5.split("x", -1);
                        i13 = Integer.parseInt(strArrSplit2[0]);
                        i14 = Integer.parseInt(strArrSplit2[1]);
                        if (i13 <= 0 || i14 <= 0) {
                            i14 = -1;
                            i13 = -1;
                        }
                    } else {
                        arrayList4 = arrayList6;
                        i13 = -1;
                        i14 = -1;
                    }
                    String strK6 = k(strB, f6662l, null, map3);
                    float f10 = strK6 != null ? Float.parseFloat(strK6) : -1.0f;
                    HashMap map5 = map2;
                    String strK7 = k(strB, d, null, map3);
                    String strK8 = k(strB, f6655e, null, map3);
                    String strK9 = k(strB, f6656f, null, map3);
                    String strK10 = k(strB, f6657g, null, map3);
                    if (zStartsWith) {
                        strM = l(strB, pattern, map3);
                    } else {
                        if (!aVar.a()) {
                            throw ParserException.createForMalformedManifest("#EXT-X-STREAM-INF must be followed by another line", null);
                        }
                        strM = m(aVar.b(), map3);
                    }
                    Uri uriD2 = x.d(str4, strM);
                    j0.a aVar6 = new j0.a();
                    aVar6.b(arrayList5.size());
                    aVar6.f6204j = "application/x-mpegURL";
                    aVar6.f6202h = strK4;
                    aVar6.f6200f = i12;
                    aVar6.f6201g = iE;
                    aVar6.f6210p = i13;
                    aVar6.f6211q = i14;
                    aVar6.f6212r = f10;
                    aVar6.f6199e = i24;
                    arrayList5.add(new d.b(uriD2, new j0(aVar6), strK7, strK8, strK9, strK10));
                    map = map5;
                    ArrayList arrayList25 = (ArrayList) map.get(uriD2);
                    if (arrayList25 == null) {
                        arrayList25 = new ArrayList();
                        map.put(uriD2, arrayList25);
                    }
                    arrayList25.add(new n.b(i12, iE, strK7, strK8, strK9, strK10));
                    z11 = z12;
                    z10 = zContains;
                }
                map2 = map;
                arrayList9 = arrayList23;
                arrayList12 = arrayList24;
                arrayList11 = arrayList11;
                arrayList8 = arrayList8;
                arrayList7 = arrayList7;
                arrayList6 = arrayList4;
                arrayList10 = arrayList10;
            }
            z11 = z12;
            arrayList4 = arrayList6;
            map = map2;
            map2 = map;
            arrayList9 = arrayList23;
            arrayList12 = arrayList24;
            arrayList11 = arrayList11;
            arrayList8 = arrayList8;
            arrayList7 = arrayList7;
            arrayList6 = arrayList4;
            arrayList10 = arrayList10;
        }
    }

    public static boolean h(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return "YES".equals(matcher.group(1));
        }
        return false;
    }

    public static double i(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return -9.223372036854776E18d;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        return Double.parseDouble(strGroup);
    }

    public static long j(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return -1L;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        return Long.parseLong(strGroup);
    }

    public static String k(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
            str2.getClass();
        }
        return (map.isEmpty() || str2 == null) ? str2 : m(str2, map);
    }

    public static String l(String str, Pattern pattern, Map<String, String> map) throws ParserException {
        String strK = k(str, pattern, null, map);
        if (strK != null) {
            return strK;
        }
        String strPattern = pattern.pattern();
        StringBuilder sb2 = new StringBuilder(j.f(str, j.f(strPattern, 19)));
        sb2.append("Couldn't match ");
        sb2.append(strPattern);
        sb2.append(" in ");
        sb2.append(str);
        throw ParserException.createForMalformedManifest(sb2.toString(), null);
    }

    public static String m(String str, Map<String, String> map) {
        Matcher matcher = f6653b0.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x004a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0042 A[Catch: all -> 0x003b, TryCatch #2 {all -> 0x003b, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:43:0x007a, B:45:0x0080, B:48:0x008b, B:50:0x0093, B:51:0x00a4, B:53:0x00ac, B:55:0x00b4, B:57:0x00bc, B:59:0x00c4, B:61:0x00cc, B:63:0x00d4, B:65:0x00dc, B:68:0x00e5, B:69:0x00e9, B:77:0x010f, B:78:0x0115, B:13:0x0030, B:15:0x0036, B:21:0x0042, B:24:0x004b, B:27:0x0059, B:29:0x005f, B:36:0x006b, B:37:0x0070), top: B:89:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:24:0x004b A[Catch: all -> 0x003b, LOOP:2: B:19:0x003f->B:24:0x004b, LOOP_END, TryCatch #2 {all -> 0x003b, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:43:0x007a, B:45:0x0080, B:48:0x008b, B:50:0x0093, B:51:0x00a4, B:53:0x00ac, B:55:0x00b4, B:57:0x00bc, B:59:0x00c4, B:61:0x00cc, B:63:0x00d4, B:65:0x00dc, B:68:0x00e5, B:69:0x00e9, B:77:0x010f, B:78:0x0115, B:13:0x0030, B:15:0x0036, B:21:0x0042, B:24:0x004b, B:27:0x0059, B:29:0x005f, B:36:0x006b, B:37:0x0070), top: B:89:0x000f }] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:26:0x0057
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.google.android.exoplayer2.upstream.c.a
    public final java.lang.Object a(android.net.Uri r9, ja.i r10) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.a(android.net.Uri, ja.i):java.lang.Object");
    }
}
