package com.my.target;

import android.text.TextUtils;
import android.util.Xml;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.my.target.common.models.AudioData;
import com.my.target.common.models.VideoData;
import com.my.target.l4;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes2.dex */
public class f9<T extends l4> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f9103l = {"video/mp4", "application/vnd.apple.mpegurl", "application/x-mpegurl"};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f9104m = {"AdVerifications", "linkTxt"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f9105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f9106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<w8> f9107c = new ArrayList<>();
    public final ArrayList<a7> d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<z0> f9108e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<w8> f9109f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<k4<T>> f9110g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f9112i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p f9113j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public s6 f9114k;

    public f9(j jVar, p pVar) {
        this.f9105a = jVar;
        this.f9106b = pVar;
        this.f9114k = pVar.v();
    }

    public static <T extends l4> f9<T> a(j jVar, p pVar) {
        return new f9<>(jVar, pVar);
    }

    public static String a(String str) {
        return str.replaceAll("&amp;", "&").replaceAll("&lt;", "<").replaceAll("&gt;", ">").trim();
    }

    public static String a(String str, XmlPullParser xmlPullParser) {
        return xmlPullParser.getAttributeValue(null, str);
    }

    public static int j(XmlPullParser xmlPullParser) {
        try {
            return xmlPullParser.getEventType();
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("VastParser: Error - "));
            return Integer.MIN_VALUE;
        }
    }

    public static int k(XmlPullParser xmlPullParser) {
        try {
            return xmlPullParser.next();
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("VastParser: Error - "));
            return Integer.MIN_VALUE;
        }
    }

    public static int l(XmlPullParser xmlPullParser) {
        try {
            return xmlPullParser.nextTag();
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("VastParser: Error - "));
            return Integer.MIN_VALUE;
        }
    }

    public static String m(XmlPullParser xmlPullParser) {
        String text;
        if (k(xmlPullParser) == 4) {
            text = xmlPullParser.getText();
            l(xmlPullParser);
        } else {
            c9.a("VastParser: No text - " + xmlPullParser.getName());
            text = "";
        }
        return text.trim();
    }

    public static void n(XmlPullParser xmlPullParser) {
        if (j(xmlPullParser) != 2) {
            return;
        }
        int i10 = 1;
        while (i10 != 0) {
            int iK = k(xmlPullParser);
            if (iK == 2) {
                i10++;
            } else if (iK == 3) {
                i10--;
            }
        }
    }

    public final void a() {
        ArrayList<w8> arrayListT = this.f9106b.t();
        if (arrayListT != null) {
            this.f9107c.addAll(arrayListT);
        }
        ArrayList<z0> arrayListO = this.f9106b.o();
        if (arrayListO != null) {
            this.f9108e.addAll(arrayListO);
        }
    }

    public final void a(float f10, String str, b bVar) {
        a7 a7VarA = a7.a(str);
        if (bVar == null || bVar.getDuration() <= 0.0f) {
            a7VarA.a(f10);
            this.d.add(a7VarA);
        } else {
            a7VarA.b((f10 / 100.0f) * bVar.getDuration());
            bVar.getStatHolder().a(a7VarA);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0056  */
    public void a(k4 k4Var, String str) {
        float fB;
        if (str == null) {
            fB = -1.0f;
        } else if (str.contains("%")) {
            int i10 = Integer.parseInt(str.substring(0, str.length() - 1));
            c9.a("VastParser: Linear skipoffset is " + str + " [%]");
            fB = (k4Var.getDuration() / 100.0f) * ((float) i10);
        } else if (str.contains(":")) {
            try {
                fB = b(str);
            } catch (Throwable unused) {
                a(k4Var.getId(), "Bad value", "Failed to convert ISO time skipoffset string ".concat(str));
                fB = -1.0f;
            }
        } else {
            fB = -1.0f;
        }
        if (fB > 0.0f) {
            k4Var.setAllowCloseDelay(fB);
        }
    }

    public final void a(String str, String str2, b bVar) {
        float fB;
        try {
            fB = b(str);
        } catch (Throwable unused) {
            fB = -1.0f;
        }
        if (fB < 0.0f) {
            c9.a("VastParser: Unable to parse progress stat with value " + str);
        } else {
            a7 a7VarA = a7.a(str2);
            a7VarA.b(fB);
            if (bVar != null) {
                bVar.getStatHolder().a(a7VarA);
            } else {
                this.f9109f.add(a7VarA);
            }
        }
    }

    public final void a(String str, String str2, String str3) {
        StringBuilder sbL = a.a.l("VastParser: Error ", str2, " with banner id ", str, " - ");
        sbL.append(str3);
        c9.a(sbL.toString());
    }

    public final void a(XmlPullParser xmlPullParser) {
        while (l(xmlPullParser) == 2) {
            if (j(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if ("Wrapper".equals(name)) {
                    this.f9111h = true;
                    c9.a("VastParser: VAST file contains wrapped ad information");
                    int iB = this.f9106b.B();
                    if (iB < 5) {
                        a(xmlPullParser, iB);
                    } else {
                        c9.a("VastParser: Got VAST wrapper, but max redirects limit exceeded");
                        n(xmlPullParser);
                    }
                } else if ("InLine".equals(name)) {
                    this.f9111h = false;
                    c9.a("VastParser: VAST file contains inline ad information.");
                    g(xmlPullParser);
                } else {
                    n(xmlPullParser);
                }
            }
        }
    }

    public final void a(XmlPullParser xmlPullParser, int i10) {
        String strM = null;
        while (l(xmlPullParser) == 2) {
            if (j(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if ("Impression".equals(name)) {
                    f(xmlPullParser);
                } else if ("Creatives".equals(name)) {
                    c(xmlPullParser);
                } else if ("Extensions".equals(name)) {
                    e(xmlPullParser);
                } else if ("VASTAdTagURI".equals(name)) {
                    strM = m(xmlPullParser);
                } else if ("AdVerifications".equals(name)) {
                    b(xmlPullParser);
                } else {
                    n(xmlPullParser);
                }
            }
        }
        if (strM == null) {
            c9.a("VastParser: Got VAST wrapper, but no vastAdTagUri");
            return;
        }
        String strP = this.f9106b.p();
        p pVarB = p.b(strM);
        this.f9113j = pVarB;
        pVarB.e(i10 + 1);
        this.f9113j.c(this.f9107c);
        this.f9113j.a(this.f9114k);
        p pVar = this.f9113j;
        if (TextUtils.isEmpty(strP)) {
            strP = this.f9112i;
        }
        pVar.d(strP);
        this.f9113j.b(this.f9108e);
        this.f9113j.b(this.f9106b.d());
        this.f9113j.c(this.f9106b.f());
        this.f9113j.e(this.f9106b.h());
        this.f9113j.f(this.f9106b.i());
        this.f9113j.g(this.f9106b.j());
        this.f9113j.j(this.f9106b.q());
        this.f9113j.l(this.f9106b.x());
        this.f9113j.a(this.f9106b.e());
        this.f9113j.d(this.f9106b.g());
        this.f9113j.a(this.f9106b.a());
        this.f9113j.c(this.f9106b.b());
        x8 x8VarM = this.f9113j.m();
        x8VarM.a(this.f9109f);
        x8VarM.a(this.d);
        x8VarM.a(this.f9106b.m(), -1.0f);
        this.f9106b.a(this.f9113j);
    }

    public final void a(XmlPullParser xmlPullParser, b bVar) {
        while (l(xmlPullParser) == 2) {
            if (j(xmlPullParser) == 2) {
                if ("Tracking".equals(xmlPullParser.getName())) {
                    String strA = a("event", xmlPullParser);
                    String strA2 = a("offset", xmlPullParser);
                    if (strA != null) {
                        if (!"progress".equals(strA) || TextUtils.isEmpty(strA2)) {
                            c(strA, m(xmlPullParser), bVar);
                        } else if (strA2.endsWith("%")) {
                            try {
                                a(Integer.parseInt(strA2.replace("%", "")), m(xmlPullParser), bVar);
                            } catch (Throwable unused) {
                                c9.a("VastParser: Unable to parse progress stat with value ".concat(strA2));
                            }
                        } else {
                            a(strA2, m(xmlPullParser), bVar);
                        }
                    }
                    c9.a("VastParser: Added VAST tracking \"" + strA + "\"");
                } else {
                    n(xmlPullParser);
                }
            }
        }
    }

    public final void a(XmlPullParser xmlPullParser, k4 k4Var, String str) {
        while (l(xmlPullParser) == 2) {
            String name = xmlPullParser.getName();
            if (j(xmlPullParser) == 2) {
                if ("Duration".equals(name)) {
                    if (k4Var == null) {
                        continue;
                    } else if (!a(xmlPullParser, k4Var)) {
                        return;
                    } else {
                        a(k4Var, str);
                    }
                } else if ("TrackingEvents".equals(name)) {
                    a(xmlPullParser, (b) k4Var);
                } else if ("MediaFiles".equals(name)) {
                    if (k4Var == null) {
                        continue;
                    } else {
                        b(xmlPullParser, k4Var);
                        if (k4Var.getMediaData() == null) {
                            c9.a("VastParser: Unable to find valid mediafile!");
                            return;
                        }
                    }
                } else if ("VideoClicks".equals(name)) {
                    c(xmlPullParser, k4Var);
                } else {
                    n(xmlPullParser);
                }
            }
        }
    }

    public final void a(XmlPullParser xmlPullParser, String str) {
        String id2;
        String str2;
        while (l(xmlPullParser) == 2) {
            if (j(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                k4<T> k4VarNewBanner = null;
                String str3 = null;
                if ("Linear".equals(name)) {
                    if (!this.f9111h) {
                        k4VarNewBanner = k4.newBanner();
                        k4VarNewBanner.setId(str != null ? str : "");
                    }
                    a(xmlPullParser, k4VarNewBanner, a("skipoffset", xmlPullParser));
                    if (k4VarNewBanner != null) {
                        if (k4VarNewBanner.getDuration() <= 0.0f) {
                            id2 = k4VarNewBanner.getId();
                            str2 = "VAST has no valid Duration";
                        } else if (k4VarNewBanner.getMediaData() != null) {
                            this.f9110g.add(k4VarNewBanner);
                        } else {
                            id2 = k4VarNewBanner.getId();
                            str2 = "VAST has no valid mediaData";
                        }
                        a(id2, "Required field", str2);
                    }
                } else if (name == null || !name.equals("CompanionAds")) {
                    n(xmlPullParser);
                } else {
                    String strA = a("required", xmlPullParser);
                    if (strA == null || "all".equals(strA) || "any".equals(strA) || "none".equals(strA)) {
                        str3 = strA;
                    } else {
                        a(str, "Bad value", "Wrong companion required attribute:".concat(strA));
                    }
                    b(xmlPullParser, str, str3);
                }
            }
        }
    }

    public final boolean a(XmlPullParser xmlPullParser, k4 k4Var) {
        float fB;
        try {
            fB = b(m(xmlPullParser));
        } catch (Throwable unused) {
            fB = 0.0f;
        }
        if (fB <= 0.0f) {
            return false;
        }
        k4Var.setDuration(fB);
        return true;
    }

    public float b(String str) {
        long j10;
        String strSubstring = str;
        try {
            if (strSubstring.contains(".")) {
                int iIndexOf = strSubstring.indexOf(".");
                j10 = Long.parseLong(strSubstring.substring(iIndexOf + 1));
                if (j10 > 1000) {
                    return -1.0f;
                }
                strSubstring = strSubstring.substring(0, iIndexOf);
            } else {
                j10 = 0;
            }
            String[] strArrSplit = strSubstring.split(":", 3);
            long j11 = Integer.parseInt(strArrSplit[0]);
            long j12 = Integer.parseInt(strArrSplit[1]);
            long j13 = Integer.parseInt(strArrSplit[2]);
            if (j11 >= 24 || j12 >= 60 || j13 >= 60) {
                return -1.0f;
            }
            Long.signum(j13);
            return ((j11 * 3600000) + ((j12 * 60000) + ((j13 * 1000) + j10))) / 1000.0f;
        } catch (Throwable unused) {
            return -1.0f;
        }
    }

    public final void b() {
        for (int i10 = 0; i10 < this.f9110g.size(); i10++) {
            k4<T> k4Var = this.f9110g.get(i10);
            x8 statHolder = k4Var.getStatHolder();
            statHolder.a(this.f9106b.m(), k4Var.getDuration());
            String strP = this.f9106b.p();
            if (TextUtils.isEmpty(strP)) {
                strP = this.f9112i;
            }
            k4Var.setCtaText(strP);
            for (a7 a7Var : this.d) {
                a(a7Var.d(), a7Var.b(), k4Var);
            }
            statHolder.a(this.f9109f);
            Iterator<z0> it = this.f9108e.iterator();
            while (it.hasNext()) {
                k4Var.addCompanion(it.next());
            }
            if (i10 == 0) {
                statHolder.a(this.f9107c);
            }
            k4Var.setOmData(this.f9114k);
        }
    }

    public final void b(String str, String str2, b bVar) {
        if (bVar == null) {
            this.f9109f.add(w8.a(str, str2));
        } else {
            bVar.getStatHolder().a(w8.a(str, str2));
        }
    }

    public final void b(XmlPullParser xmlPullParser) {
        while (l(xmlPullParser) == 2) {
            if (j(xmlPullParser) == 2) {
                if ("Verification".equals(xmlPullParser.getName())) {
                    i(xmlPullParser);
                } else {
                    n(xmlPullParser);
                }
            }
        }
    }

    public final void b(XmlPullParser xmlPullParser, k4 k4Var) {
        if ("instreamads".equals(this.f9105a.getFormat()) || "fullscreen".equals(this.f9105a.getFormat()) || "rewarded".equals(this.f9105a.getFormat())) {
            e(xmlPullParser, k4Var);
        } else if ("instreamaudioads".equals(this.f9105a.getFormat())) {
            d(xmlPullParser, k4Var);
        }
    }

    public final void b(XmlPullParser xmlPullParser, String str, String str2) {
        while (l(xmlPullParser) == 2) {
            a(xmlPullParser, str, str2);
        }
    }

    public ArrayList<k4<T>> c() {
        return this.f9110g;
    }

    public void c(String str) {
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        try {
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
            xmlPullParserNewPullParser.setInput(new StringReader(str));
            a();
            for (int iJ = j(xmlPullParserNewPullParser); iJ != 1 && iJ != Integer.MIN_VALUE; iJ = k(xmlPullParserNewPullParser)) {
                if (iJ == 2 && "VAST".equalsIgnoreCase(xmlPullParserNewPullParser.getName())) {
                    h(xmlPullParserNewPullParser);
                }
            }
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("VastParser: Unable to parse VAST - "));
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    public final void c(String str, String str2, b bVar) {
        String str3;
        float f10;
        if (!"start".equalsIgnoreCase(str)) {
            if ("firstQuartile".equalsIgnoreCase(str)) {
                f10 = 25.0f;
            } else if ("midpoint".equalsIgnoreCase(str)) {
                f10 = 50.0f;
            } else if ("thirdQuartile".equalsIgnoreCase(str)) {
                f10 = 75.0f;
            } else if ("complete".equalsIgnoreCase(str)) {
                f10 = 100.0f;
            } else if ("creativeView".equalsIgnoreCase(str)) {
                str3 = "playbackStarted";
            } else if ("mute".equalsIgnoreCase(str)) {
                str3 = "volumeOff";
            } else if ("unmute".equalsIgnoreCase(str)) {
                str3 = "volumeOn";
            } else if ("pause".equalsIgnoreCase(str)) {
                str3 = "playbackPaused";
            } else if ("resume".equalsIgnoreCase(str)) {
                str3 = "playbackResumed";
            } else if ("fullscreen".equalsIgnoreCase(str)) {
                str3 = "fullscreenOn";
            } else if ("exitFullscreen".equalsIgnoreCase(str)) {
                str3 = "fullscreenOff";
            } else if ("skip".equalsIgnoreCase(str)) {
                str3 = "closedByUser";
            } else if ("error".equalsIgnoreCase(str)) {
                str3 = "error";
            } else if ("ClickTracking".equalsIgnoreCase(str)) {
                str3 = "click";
            } else {
                if (!"close".equalsIgnoreCase(str) && !"closeLinear".equalsIgnoreCase(str)) {
                    return;
                }
                str3 = "closedByUser";
            }
            a(f10, str2, bVar);
            return;
        }
        str3 = "playbackStarted";
        b(str3, str2, bVar);
    }

    public final void c(XmlPullParser xmlPullParser) {
        while (l(xmlPullParser) == 2) {
            if (j(xmlPullParser) == 2) {
                if ("Creative".equals(xmlPullParser.getName())) {
                    a(xmlPullParser, a(FacebookMediationAdapter.KEY_ID, xmlPullParser));
                } else {
                    n(xmlPullParser);
                }
            }
        }
    }

    public final void c(XmlPullParser xmlPullParser, k4 k4Var) {
        while (l(xmlPullParser) == 2) {
            if (j(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if ("ClickThrough".equals(name)) {
                    if (k4Var != null) {
                        String strM = m(xmlPullParser);
                        if (!TextUtils.isEmpty(strM)) {
                            k4Var.setTrackingLink(a(strM));
                        }
                    }
                } else if ("ClickTracking".equals(name)) {
                    String strM2 = m(xmlPullParser);
                    if (!TextUtils.isEmpty(strM2)) {
                        this.f9109f.add(w8.a("click", strM2));
                    }
                } else {
                    n(xmlPullParser);
                }
            }
        }
    }

    public p d() {
        return this.f9113j;
    }

    public final void d(XmlPullParser xmlPullParser) {
        String strA = a("type", xmlPullParser);
        if (strA == null || Arrays.binarySearch(f9104m, strA) < 0) {
            n(xmlPullParser);
            return;
        }
        if (!"linkTxt".equals(strA)) {
            while (l(xmlPullParser) == 2) {
                if (j(xmlPullParser) == 2) {
                    if ("AdVerifications".equals(xmlPullParser.getName())) {
                        b(xmlPullParser);
                    } else {
                        n(xmlPullParser);
                    }
                }
            }
            return;
        }
        String strM = m(xmlPullParser);
        this.f9112i = e9.a(strM);
        c9.a("VastParser: VAST linkTxt raw text: " + strM);
        n(xmlPullParser);
    }

    public final void d(XmlPullParser xmlPullParser, k4<AudioData> k4Var) {
        AudioData audioDataNewAudioData;
        int i10;
        while (l(xmlPullParser) == 2) {
            if (j(xmlPullParser) == 2) {
                if ("MediaFile".equals(xmlPullParser.getName())) {
                    String strA = a("type", xmlPullParser);
                    String strA2 = a("bitrate", xmlPullParser);
                    String strA3 = a(m(xmlPullParser));
                    if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA3) || !strA.toLowerCase(Locale.ROOT).trim().startsWith("audio")) {
                        audioDataNewAudioData = null;
                    } else {
                        if (strA2 != null) {
                            try {
                                i10 = Integer.parseInt(strA2);
                            } catch (Throwable unused) {
                                i10 = 0;
                            }
                        } else {
                            i10 = 0;
                        }
                        audioDataNewAudioData = AudioData.newAudioData(strA3);
                        audioDataNewAudioData.setBitrate(i10);
                    }
                    if (audioDataNewAudioData == null) {
                        c9.a("VastParser: Skipping unsupported VAST file (mimetype=" + strA + ",url=" + strA3);
                    } else {
                        k4Var.setMediaData(audioDataNewAudioData);
                    }
                } else {
                    n(xmlPullParser);
                }
            }
        }
    }

    public final void e(XmlPullParser xmlPullParser) {
        while (l(xmlPullParser) == 2) {
            if (j(xmlPullParser) == 2) {
                if ("Extension".equals(xmlPullParser.getName())) {
                    d(xmlPullParser);
                } else {
                    n(xmlPullParser);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0088 A[EDGE_INSN: B:37:0x0088->B:38:0x0089 BREAK  A[LOOP:1: B:15:0x0050->B:36:0x0085]] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x008b A[SYNTHETIC] */
    public final void e(XmlPullParser xmlPullParser, k4<VideoData> k4Var) {
        VideoData videoDataNewVideoData;
        int i10;
        int i11;
        int i12;
        ArrayList arrayList = new ArrayList();
        while (l(xmlPullParser) == 2) {
            if (j(xmlPullParser) == 2) {
                if ("MediaFile".equals(xmlPullParser.getName())) {
                    String strA = a("type", xmlPullParser);
                    String strA2 = a("bitrate", xmlPullParser);
                    String strA3 = a("width", xmlPullParser);
                    String strA4 = a("height", xmlPullParser);
                    String strA5 = a(m(xmlPullParser));
                    if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(strA5)) {
                        String[] strArr = f9103l;
                        int length = strArr.length;
                        int i13 = 0;
                        int i14 = 0;
                        while (true) {
                            if (i14 < length) {
                                if (strArr[i14].equals(strA)) {
                                    if (strA3 != null) {
                                        try {
                                            i11 = Integer.parseInt(strA3);
                                        } catch (Throwable unused) {
                                            i10 = 0;
                                            i11 = i10;
                                            i12 = 0;
                                            if (i11 > 0) {
                                                videoDataNewVideoData = null;
                                                break;
                                            } else {
                                                videoDataNewVideoData = null;
                                                break;
                                            }
                                            if (videoDataNewVideoData == null) {
                                                StringBuilder sbL = a.a.l("VastParser: Skipping unsupported VAST file (mimeType=", strA, ",width=", strA3, ",height=");
                                                sbL.append(strA4);
                                                sbL.append(",url=");
                                                sbL.append(strA5);
                                                c9.a(sbL.toString());
                                            } else {
                                                arrayList.add(videoDataNewVideoData);
                                            }
                                        }
                                    } else {
                                        i11 = 0;
                                    }
                                    if (strA4 != null) {
                                        try {
                                            i12 = Integer.parseInt(strA4);
                                        } catch (Throwable unused2) {
                                            i10 = i11;
                                            i11 = i10;
                                            i12 = 0;
                                        }
                                    } else {
                                        i12 = 0;
                                    }
                                    if (strA2 != null) {
                                        try {
                                            i13 = Integer.parseInt(strA2);
                                        } catch (Throwable unused3) {
                                        }
                                    }
                                    if (i11 > 0 && i12 > 0) {
                                        videoDataNewVideoData = VideoData.newVideoData(strA5, i11, i12);
                                        videoDataNewVideoData.setBitrate(i13);
                                        break;
                                    }
                                    break;
                                }
                                i14++;
                            }
                            videoDataNewVideoData = null;
                            break;
                        }
                    } else {
                        videoDataNewVideoData = null;
                        break;
                    }
                    if (videoDataNewVideoData == null) {
                        StringBuilder sbL2 = a.a.l("VastParser: Skipping unsupported VAST file (mimeType=", strA, ",width=", strA3, ",height=");
                        sbL2.append(strA4);
                        sbL2.append(",url=");
                        sbL2.append(strA5);
                        c9.a(sbL2.toString());
                    } else {
                        arrayList.add(videoDataNewVideoData);
                    }
                } else {
                    n(xmlPullParser);
                }
            }
        }
        k4Var.setMediaData(VideoData.chooseBest(arrayList, this.f9105a.getVideoQuality()));
    }

    public final void f(XmlPullParser xmlPullParser) {
        String strM = m(xmlPullParser);
        if (TextUtils.isEmpty(strM)) {
            return;
        }
        this.f9107c.add(w8.a("playbackStarted", strM));
        c9.a("VastParser: Impression tracker url for wrapper - " + strM);
    }

    public final void g(XmlPullParser xmlPullParser) {
        while (l(xmlPullParser) == 2) {
            if (j(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if ("Impression".equals(name)) {
                    f(xmlPullParser);
                } else if ("Creatives".equals(name)) {
                    c(xmlPullParser);
                } else if ("Extensions".equals(name)) {
                    e(xmlPullParser);
                } else if ("AdVerifications".equals(name)) {
                    b(xmlPullParser);
                } else {
                    n(xmlPullParser);
                }
            }
        }
        b();
    }

    public final void h(XmlPullParser xmlPullParser) {
        while (l(xmlPullParser) == 2) {
            if (j(xmlPullParser) == 2 && "Ad".equals(xmlPullParser.getName())) {
                a(xmlPullParser);
            }
        }
    }

    public final void i(XmlPullParser xmlPullParser) {
        String strA = a("vendor", xmlPullParser);
        String strM = null;
        String strM2 = null;
        while (l(xmlPullParser) == 2) {
            if (j(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if ("JavaScriptResource".equals(name)) {
                    strM = m(xmlPullParser);
                } else if ("VerificationParameters".equals(name)) {
                    strM2 = m(xmlPullParser);
                } else {
                    n(xmlPullParser);
                }
            }
        }
        if (strM == null) {
            return;
        }
        if (this.f9114k == null) {
            this.f9114k = s6.a(null, null);
        }
        this.f9114k.f9818c.add((TextUtils.isEmpty(strA) || TextUtils.isEmpty(strM2)) ? g9.a(strM) : g9.a(strM, strA, strM2));
    }

    public final void a(XmlPullParser xmlPullParser, String str, String str2) {
        if (j(xmlPullParser) != 2) {
            return;
        }
        String name = xmlPullParser.getName();
        if (name == null || !name.equals("Companion")) {
            n(xmlPullParser);
            return;
        }
        String strA = a("width", xmlPullParser);
        String strA2 = a("height", xmlPullParser);
        String strA3 = a(FacebookMediationAdapter.KEY_ID, xmlPullParser);
        z0 z0VarNewBanner = z0.newBanner();
        if (strA3 == null) {
            strA3 = "";
        }
        z0VarNewBanner.setId(strA3);
        try {
            z0VarNewBanner.setWidth(Integer.parseInt(strA));
            z0VarNewBanner.setHeight(Integer.parseInt(strA2));
        } catch (Throwable unused) {
            a(str, "Bad value", "Unable  to convert required companion attributes, width = " + strA + " height = " + strA2);
        }
        z0VarNewBanner.setRequired(str2);
        String strA4 = a("assetWidth", xmlPullParser);
        String strA5 = a("assetHeight", xmlPullParser);
        try {
            if (!TextUtils.isEmpty(strA4)) {
                z0VarNewBanner.setAssetWidth(Integer.parseInt(strA4));
            }
            if (!TextUtils.isEmpty(strA5)) {
                z0VarNewBanner.setAssetHeight(Integer.parseInt(strA5));
            }
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("VastParser: Wrong VAST asset dimensions - "));
        }
        String strA6 = a("expandedWidth", xmlPullParser);
        String strA7 = a("expandedHeight", xmlPullParser);
        try {
            if (!TextUtils.isEmpty(strA6)) {
                z0VarNewBanner.setExpandedWidth(Integer.parseInt(strA6));
            }
            if (!TextUtils.isEmpty(strA7)) {
                z0VarNewBanner.setExpandedHeight(Integer.parseInt(strA7));
            }
        } catch (Throwable th3) {
            a.j.n(th3, new StringBuilder("VastParser: Wrong VAST expanded dimensions "));
        }
        z0VarNewBanner.setAdSlotID(a("adSlotID", xmlPullParser));
        z0VarNewBanner.setApiFramework(a("apiFramework", xmlPullParser));
        this.f9108e.add(z0VarNewBanner);
        while (l(xmlPullParser) == 2) {
            String name2 = xmlPullParser.getName();
            if ("StaticResource".equals(name2)) {
                z0VarNewBanner.setStaticResource(e9.a(m(xmlPullParser)));
            } else if ("HTMLResource".equals(name2)) {
                z0VarNewBanner.setHtmlResource(e9.a(m(xmlPullParser)));
            } else if ("IFrameResource".equals(name2)) {
                z0VarNewBanner.setIframeResource(e9.a(m(xmlPullParser)));
            } else if ("CompanionClickThrough".equals(name2)) {
                String strM = m(xmlPullParser);
                if (!TextUtils.isEmpty(strM)) {
                    z0VarNewBanner.setTrackingLink(a(strM));
                }
            } else if ("CompanionClickTracking".equals(name2)) {
                String strM2 = m(xmlPullParser);
                if (!TextUtils.isEmpty(strM2)) {
                    z0VarNewBanner.getStatHolder().a(w8.a("click", strM2));
                }
            } else if ("TrackingEvents".equals(name2)) {
                a(xmlPullParser, z0VarNewBanner);
            } else {
                n(xmlPullParser);
            }
        }
    }
}
