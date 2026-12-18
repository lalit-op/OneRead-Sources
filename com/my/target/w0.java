package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.ads.mediation.mytarget.MyTargetNativeAdapter;
import com.my.target.common.NavigationType;
import com.my.target.common.models.ImageData;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f9987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f9988c;
    public final z8 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f9989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9990f = true;

    public w0(p pVar, j jVar, Context context) {
        this.f9987b = pVar;
        this.f9988c = jVar;
        this.f9986a = context;
        this.d = z8.a(pVar, jVar, context);
    }

    public static w0 a(p pVar, j jVar, Context context) {
        return new w0(pVar, jVar, context);
    }

    public static String a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            StringBuilder sb2 = new StringBuilder(str2);
            if (sb2.length() > 0) {
                Matcher matcher = Pattern.compile("<script\\s+[^>]*\\bsrc\\s*=\\s*(\\\\?[\\\"\\'])mraid\\.js\\1[^>]*>\\s*<\\/script>\\n*", 2).matcher(str2);
                if (matcher.find()) {
                    int iStart = matcher.start();
                    sb2.delete(iStart, matcher.end());
                    sb2.insert(iStart, "<script src=\"" + str + "\"></script>");
                    return sb2.toString();
                }
            }
        }
        return null;
    }

    public static String a(JSONObject jSONObject) {
        String strA;
        String strOptString = jSONObject.optString("src", "");
        if (TextUtils.isEmpty(strOptString)) {
            strA = null;
        } else {
            strA = f1.a(strOptString);
            if (strA != null) {
                return strA;
            }
        }
        String strOptString2 = jSONObject.optString("source", "");
        return !TextUtils.isEmpty(strOptString2) ? e9.a(strOptString2) : strA;
    }

    public final s6 a(s6 s6Var, JSONObject jSONObject) {
        return jSONObject == null ? s6Var : t6.a(this.f9988c, this.f9987b.f9564b, this.f9990f, this.f9986a).a(s6Var, jSONObject);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:106:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:109:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:111:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:112:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    /* JADX WARN: Code duplicated, block: B:14:0x005a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0083  */
    /* JADX WARN: Code duplicated, block: B:20:0x0092  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:40:0x010f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0115  */
    /* JADX WARN: Code duplicated, block: B:43:0x011b  */
    /* JADX WARN: Code duplicated, block: B:46:0x012a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0139  */
    /* JADX WARN: Code duplicated, block: B:52:0x0148  */
    /* JADX WARN: Code duplicated, block: B:55:0x0164  */
    /* JADX WARN: Code duplicated, block: B:58:0x0173  */
    /* JADX WARN: Code duplicated, block: B:61:0x0182  */
    /* JADX WARN: Code duplicated, block: B:64:0x019e  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:75:0x020b  */
    /* JADX WARN: Code duplicated, block: B:79:0x021b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0223  */
    /* JADX WARN: Code duplicated, block: B:83:0x0229  */
    /* JADX WARN: Code duplicated, block: B:84:0x023b A[PHI: r2
  0x023b: PHI (r2v46 int) = (r2v45 int), (r2v53 int) binds: [B:77:0x0218, B:82:0x0227] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x0243  */
    /* JADX WARN: Code duplicated, block: B:88:0x024b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0251  */
    /* JADX WARN: Code duplicated, block: B:91:0x0254  */
    /* JADX WARN: Code duplicated, block: B:99:0x0295  */
    /* JADX WARN: Instruction removed from duplicated block: B:106:0x02b4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:112:0x02dc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x01b6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:83:0x0229, please report this as an issue */
    public void a(JSONObject jSONObject, b bVar) {
        z8 z8Var;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        Boolean boolX;
        boolean zOptBoolean;
        Boolean boolQ;
        boolean zOptBoolean2;
        String strOptString8;
        String strOptString9;
        String strOptString10;
        String strOptString11;
        String strOptString12;
        String strOptString13;
        String strOptString14;
        String strOptString15;
        int iOptInt;
        int iOptInt2;
        String strOptString16;
        int iOptInt3;
        int iOptInt4;
        int iN;
        t0 t0VarA;
        c cVarA;
        JSONObject jSONObjectOptJSONObject;
        l9 viewability;
        double dOptDouble;
        int iOptInt5;
        JSONObject jSONObjectOptJSONObject2;
        float fOptDouble;
        double d;
        Boolean boolG = this.f9987b.G();
        if (boolG == null) {
            if (jSONObject.has("logErrors")) {
                boolean zOptBoolean3 = jSONObject.optBoolean("logErrors", true);
                this.f9990f = zOptBoolean3;
                z8Var = this.d;
                boolG = Boolean.valueOf(zOptBoolean3);
            }
            strOptString = jSONObject.optString(FacebookMediationAdapter.KEY_ID);
            this.f9989e = strOptString;
            if (TextUtils.isEmpty(strOptString)) {
                this.f9989e = jSONObject.optString("bannerID", bVar.getId());
            }
            bVar.setId(this.f9989e);
            strOptString2 = jSONObject.optString("type");
            if (!TextUtils.isEmpty(strOptString2)) {
                bVar.setType(strOptString2);
            }
            bVar.setWidth(jSONObject.optInt("width", bVar.getWidth()));
            bVar.setHeight(jSONObject.optInt("height", bVar.getHeight()));
            strOptString3 = jSONObject.optString(MyTargetNativeAdapter.EXTRA_KEY_AGE_RESTRICTIONS);
            if (!TextUtils.isEmpty(strOptString3)) {
                bVar.setAgeRestrictions(strOptString3);
            }
            strOptString4 = jSONObject.optString("deeplink");
            if (!TextUtils.isEmpty(strOptString4)) {
                bVar.setDeeplink(strOptString4);
            }
            strOptString5 = jSONObject.optString("trackingLink");
            if (!TextUtils.isEmpty(strOptString5)) {
                bVar.setTrackingLink(strOptString5);
            }
            strOptString6 = jSONObject.optString("bundle_id");
            if (!TextUtils.isEmpty(strOptString6)) {
                bVar.setBundleId(strOptString6);
            }
            strOptString7 = jSONObject.optString("urlscheme");
            if (!TextUtils.isEmpty(strOptString7)) {
                bVar.setUrlscheme(strOptString7);
            }
            boolX = this.f9987b.x();
            if (boolX != null) {
                zOptBoolean = boolX.booleanValue();
            } else {
                zOptBoolean = jSONObject.optBoolean("openInBrowser", bVar.isOpenInBrowser());
            }
            bVar.setOpenInBrowser(zOptBoolean);
            boolQ = this.f9987b.q();
            if (boolQ != null) {
                zOptBoolean2 = boolQ.booleanValue();
            } else {
                zOptBoolean2 = jSONObject.optBoolean("directLink", bVar.isDirectLink());
            }
            bVar.setDirectLink(zOptBoolean2);
            bVar.setPaidType(jSONObject.optString("paidType", bVar.getPaidType()));
            strOptString8 = jSONObject.optString("navigationType");
            if (!TextUtils.isEmpty(strOptString8)) {
                if ("deeplink".equals(strOptString8)) {
                    bVar.setNavigationType(NavigationType.STORE);
                } else {
                    bVar.setNavigationType(strOptString8);
                }
            }
            strOptString9 = jSONObject.optString("title");
            if (!TextUtils.isEmpty(strOptString9)) {
                bVar.setTitle(strOptString9);
            }
            strOptString10 = jSONObject.optString("description");
            if (!TextUtils.isEmpty(strOptString10)) {
                bVar.setDescription(strOptString10);
            }
            strOptString11 = jSONObject.optString("disclaimer");
            if (!TextUtils.isEmpty(strOptString11)) {
                bVar.setDisclaimer(strOptString11);
            }
            bVar.setVotes(jSONObject.optInt(MyTargetNativeAdapter.EXTRA_KEY_VOTES, bVar.getVotes()));
            strOptString12 = jSONObject.optString(MyTargetNativeAdapter.EXTRA_KEY_CATEGORY);
            if (!TextUtils.isEmpty(strOptString12)) {
                bVar.setCategory(strOptString12);
            }
            strOptString13 = jSONObject.optString(MyTargetNativeAdapter.EXTRA_KEY_SUBCATEGORY);
            if (!TextUtils.isEmpty(strOptString13)) {
                bVar.setSubCategory(strOptString13);
            }
            strOptString14 = jSONObject.optString("domain");
            if (!TextUtils.isEmpty(strOptString14)) {
                bVar.setDomain(strOptString14);
            }
            bVar.setDuration((float) jSONObject.optDouble("duration", bVar.getDuration()));
            if (jSONObject.has("rating")) {
                fOptDouble = (float) jSONObject.optDouble("rating", -1.0d);
                d = fOptDouble;
                if (d <= 5.0d || d < 0.0d) {
                    b("Bad value", "unable to parse rating " + fOptDouble);
                } else {
                    bVar.setRating(fOptDouble);
                }
            }
            bVar.setCtaText(jSONObject.optString("ctaText", bVar.getCtaText()));
            strOptString15 = jSONObject.optString("iconLink");
            iOptInt = jSONObject.optInt("iconWidth");
            iOptInt2 = jSONObject.optInt("iconHeight");
            if (!TextUtils.isEmpty(strOptString15)) {
                bVar.setIcon(ImageData.newImageData(strOptString15, iOptInt, iOptInt2));
            }
            strOptString16 = jSONObject.optString("imageLink");
            iOptInt3 = jSONObject.optInt("imageWidth");
            iOptInt4 = jSONObject.optInt("imageHeight");
            if (!TextUtils.isEmpty(strOptString16)) {
                bVar.setImage(ImageData.newImageData(strOptString16, iOptInt3, iOptInt4));
            }
            iN = this.f9987b.n();
            if (iN < 0) {
                t0VarA = t0.a(iN);
                bVar.setClickArea(t0VarA);
            } else if (jSONObject.has("clickArea")) {
                iN = jSONObject.optInt("clickArea");
                if (iN <= 0) {
                    b("Bad value", "Bad ClickArea mask " + iN);
                } else {
                    t0VarA = t0.a(iN);
                    bVar.setClickArea(t0VarA);
                }
            } else if (jSONObject.has("extendedClickArea")) {
                if (jSONObject.optBoolean("extendedClickArea", true)) {
                    t0VarA = t0.f9848p;
                } else {
                    t0VarA = t0.f9849q;
                }
                bVar.setClickArea(t0VarA);
            }
            bVar.setAdvertisingLabel(jSONObject.optString(MyTargetNativeAdapter.EXTRA_KEY_ADVERTISING_LABEL, ""));
            cVarA = this.f9987b.a();
            if (cVarA == null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("adChoices")) != null) {
                cVarA = h.a().a(jSONObjectOptJSONObject2, this.f9989e, this.f9987b.f9563a, this.f9988c.getSlotId(), this.f9990f, this.f9986a);
            }
            bVar.setAdChoices(cVarA);
            jSONObjectOptJSONObject = jSONObject.optJSONObject("viewability");
            if (jSONObjectOptJSONObject != null) {
                viewability = bVar.getViewability();
                if (jSONObjectOptJSONObject.has("percent")) {
                    iOptInt5 = jSONObjectOptJSONObject.optInt("percent");
                    if (iOptInt5 >= 5 || iOptInt5 > 100) {
                        b("Bad value", "invalid viewability percent " + iOptInt5);
                    } else {
                        viewability.c(iOptInt5 / 100.0f);
                    }
                }
                if (jSONObjectOptJSONObject.has("rate")) {
                    dOptDouble = jSONObjectOptJSONObject.optDouble("rate");
                    if (dOptDouble >= 0.5d) {
                        viewability.b((float) dOptDouble);
                    } else {
                        b("Bad value", "invalid viewability rate " + dOptDouble);
                    }
                }
                viewability.a((float) jSONObjectOptJSONObject.optDouble("duration", viewability.a()));
            }
            bVar.setAppInWhiteList(jSONObject.optBoolean("isAppInWhitelist", bVar.isAppInWhiteList()));
            bVar.setOmData(a(this.f9987b.v(), jSONObject.optJSONObject("omdata")));
            this.d.a(bVar.getStatHolder(), jSONObject, this.f9989e, bVar.getDuration());
        }
        this.f9990f = boolG.booleanValue();
        z8Var = this.d;
        z8Var.a(boolG);
        bVar.setLogErrors(this.f9990f);
        strOptString = jSONObject.optString(FacebookMediationAdapter.KEY_ID);
        this.f9989e = strOptString;
        if (TextUtils.isEmpty(strOptString)) {
            this.f9989e = jSONObject.optString("bannerID", bVar.getId());
        }
        bVar.setId(this.f9989e);
        strOptString2 = jSONObject.optString("type");
        if (!TextUtils.isEmpty(strOptString2)) {
            bVar.setType(strOptString2);
        }
        bVar.setWidth(jSONObject.optInt("width", bVar.getWidth()));
        bVar.setHeight(jSONObject.optInt("height", bVar.getHeight()));
        strOptString3 = jSONObject.optString(MyTargetNativeAdapter.EXTRA_KEY_AGE_RESTRICTIONS);
        if (!TextUtils.isEmpty(strOptString3)) {
            bVar.setAgeRestrictions(strOptString3);
        }
        strOptString4 = jSONObject.optString("deeplink");
        if (!TextUtils.isEmpty(strOptString4)) {
            bVar.setDeeplink(strOptString4);
        }
        strOptString5 = jSONObject.optString("trackingLink");
        if (!TextUtils.isEmpty(strOptString5)) {
            bVar.setTrackingLink(strOptString5);
        }
        strOptString6 = jSONObject.optString("bundle_id");
        if (!TextUtils.isEmpty(strOptString6)) {
            bVar.setBundleId(strOptString6);
        }
        strOptString7 = jSONObject.optString("urlscheme");
        if (!TextUtils.isEmpty(strOptString7)) {
            bVar.setUrlscheme(strOptString7);
        }
        boolX = this.f9987b.x();
        if (boolX != null) {
            zOptBoolean = boolX.booleanValue();
        } else {
            zOptBoolean = jSONObject.optBoolean("openInBrowser", bVar.isOpenInBrowser());
        }
        bVar.setOpenInBrowser(zOptBoolean);
        boolQ = this.f9987b.q();
        if (boolQ != null) {
            zOptBoolean2 = boolQ.booleanValue();
        } else {
            zOptBoolean2 = jSONObject.optBoolean("directLink", bVar.isDirectLink());
        }
        bVar.setDirectLink(zOptBoolean2);
        bVar.setPaidType(jSONObject.optString("paidType", bVar.getPaidType()));
        strOptString8 = jSONObject.optString("navigationType");
        if (!TextUtils.isEmpty(strOptString8)) {
            if ("deeplink".equals(strOptString8)) {
                bVar.setNavigationType(NavigationType.STORE);
            } else {
                bVar.setNavigationType(strOptString8);
            }
        }
        strOptString9 = jSONObject.optString("title");
        if (!TextUtils.isEmpty(strOptString9)) {
            bVar.setTitle(strOptString9);
        }
        strOptString10 = jSONObject.optString("description");
        if (!TextUtils.isEmpty(strOptString10)) {
            bVar.setDescription(strOptString10);
        }
        strOptString11 = jSONObject.optString("disclaimer");
        if (!TextUtils.isEmpty(strOptString11)) {
            bVar.setDisclaimer(strOptString11);
        }
        bVar.setVotes(jSONObject.optInt(MyTargetNativeAdapter.EXTRA_KEY_VOTES, bVar.getVotes()));
        strOptString12 = jSONObject.optString(MyTargetNativeAdapter.EXTRA_KEY_CATEGORY);
        if (!TextUtils.isEmpty(strOptString12)) {
            bVar.setCategory(strOptString12);
        }
        strOptString13 = jSONObject.optString(MyTargetNativeAdapter.EXTRA_KEY_SUBCATEGORY);
        if (!TextUtils.isEmpty(strOptString13)) {
            bVar.setSubCategory(strOptString13);
        }
        strOptString14 = jSONObject.optString("domain");
        if (!TextUtils.isEmpty(strOptString14)) {
            bVar.setDomain(strOptString14);
        }
        bVar.setDuration((float) jSONObject.optDouble("duration", bVar.getDuration()));
        if (jSONObject.has("rating")) {
            fOptDouble = (float) jSONObject.optDouble("rating", -1.0d);
            d = fOptDouble;
            if (d <= 5.0d) {
                b("Bad value", "unable to parse rating " + fOptDouble);
            } else {
                b("Bad value", "unable to parse rating " + fOptDouble);
            }
        }
        bVar.setCtaText(jSONObject.optString("ctaText", bVar.getCtaText()));
        strOptString15 = jSONObject.optString("iconLink");
        iOptInt = jSONObject.optInt("iconWidth");
        iOptInt2 = jSONObject.optInt("iconHeight");
        if (!TextUtils.isEmpty(strOptString15)) {
            bVar.setIcon(ImageData.newImageData(strOptString15, iOptInt, iOptInt2));
        }
        strOptString16 = jSONObject.optString("imageLink");
        iOptInt3 = jSONObject.optInt("imageWidth");
        iOptInt4 = jSONObject.optInt("imageHeight");
        if (!TextUtils.isEmpty(strOptString16)) {
            bVar.setImage(ImageData.newImageData(strOptString16, iOptInt3, iOptInt4));
        }
        iN = this.f9987b.n();
        if (iN < 0) {
            t0VarA = t0.a(iN);
            bVar.setClickArea(t0VarA);
        } else if (jSONObject.has("clickArea")) {
            iN = jSONObject.optInt("clickArea");
            if (iN <= 0) {
                b("Bad value", "Bad ClickArea mask " + iN);
            } else {
                t0VarA = t0.a(iN);
                bVar.setClickArea(t0VarA);
            }
        } else if (jSONObject.has("extendedClickArea")) {
            if (jSONObject.optBoolean("extendedClickArea", true)) {
                t0VarA = t0.f9848p;
            } else {
                t0VarA = t0.f9849q;
            }
            bVar.setClickArea(t0VarA);
        }
        bVar.setAdvertisingLabel(jSONObject.optString(MyTargetNativeAdapter.EXTRA_KEY_ADVERTISING_LABEL, ""));
        cVarA = this.f9987b.a();
        if (cVarA == null) {
            cVarA = h.a().a(jSONObjectOptJSONObject2, this.f9989e, this.f9987b.f9563a, this.f9988c.getSlotId(), this.f9990f, this.f9986a);
        }
        bVar.setAdChoices(cVarA);
        jSONObjectOptJSONObject = jSONObject.optJSONObject("viewability");
        if (jSONObjectOptJSONObject != null) {
            viewability = bVar.getViewability();
            if (jSONObjectOptJSONObject.has("percent")) {
                iOptInt5 = jSONObjectOptJSONObject.optInt("percent");
                if (iOptInt5 >= 5) {
                    b("Bad value", "invalid viewability percent " + iOptInt5);
                } else {
                    b("Bad value", "invalid viewability percent " + iOptInt5);
                }
            }
            if (jSONObjectOptJSONObject.has("rate")) {
                dOptDouble = jSONObjectOptJSONObject.optDouble("rate");
                if (dOptDouble >= 0.5d) {
                    viewability.b((float) dOptDouble);
                } else {
                    b("Bad value", "invalid viewability rate " + dOptDouble);
                }
            }
            viewability.a((float) jSONObjectOptJSONObject.optDouble("duration", viewability.a()));
        }
        bVar.setAppInWhiteList(jSONObject.optBoolean("isAppInWhitelist", bVar.isAppInWhiteList()));
        bVar.setOmData(a(this.f9987b.v(), jSONObject.optJSONObject("omdata")));
        this.d.a(bVar.getStatHolder(), jSONObject, this.f9989e, bVar.getDuration());
    }

    public final void b(String str, String str2) {
        if (this.f9990f) {
            String str3 = this.f9987b.f9563a;
            i4 i4VarC = i4.a(str).e(str2).a(this.f9988c.getSlotId()).c(this.f9989e);
            if (str3 == null) {
                str3 = this.f9987b.f9564b;
            }
            i4VarC.b(str3).b(this.f9986a);
        }
    }
}
