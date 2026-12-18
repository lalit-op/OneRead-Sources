package j;

import alldocumentreader.office.viewer.filereader.utils.debug.j;
import android.content.Context;
import android.util.Log;
import fd.b;
import kotlin.jvm.internal.f;
import org.json.JSONObject;
import r6.c;
import tg.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static volatile a t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12650a = b.t("MQ==", "GWV671Ir");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12651b = b.t("QDA=", "SxRFyag1");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12652c = "";
    public String d = b.t("VTV9MA==", "BhboPFTZ");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f12653e = b.t("QzFeMDA=", "OVLYZ01l");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f12654f = b.t("ZDBAMDA=", "qmRpr6wn");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f12655g = b.t("HyI+ZkY6fX0=", "Yw3uMDnE");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f12656h = b.t("MQ==", "q3yTDzzH");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public JSONObject f12657i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f12641k = b.t("AWgBdzpyO3Rl", "hQ99S9CU");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f12642l = b.t("AXISZjttLHhvcyR6ZQ==", "DLTWimK1");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f12643m = b.t("F3IxZjp1Kl8gYQxo", "rHkDt8Pa");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f12644n = b.t("BWQSYztqcw==", "Uy88frdo");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f12645o = b.t("FHUCbDphPl85dHQ=", "azYSSPOr");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f12646p = b.t("AXACYRZoBXM4bwp0DHQBbWU=", "tsdxeaJF");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f12647q = b.t("F3AhYRdoEmxfbipfIGknZQ==", "UoiZOLCU");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f12648r = b.t("E3U8bxFuBXZZZyt0Nl9BYT1lKGMfblBpZw==", "zHrHNddN");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f12649s = b.t("A2Y=", "bppHT8YN");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0135a f12640j = new C0135a();

    /* JADX INFO: renamed from: j.a$a, reason: collision with other inner class name */
    public static final class C0135a {
        public final a a() {
            a aVar = a.t;
            if (aVar == null) {
                synchronized (this) {
                    aVar = a.t;
                    if (aVar == null) {
                        aVar = new a();
                        a.t = aVar;
                    }
                }
            }
            return aVar;
        }
    }

    public final int a() {
        try {
            j.f998e.getClass();
            j jVar = j.f1006m;
            if (this.f12656h.length() == 0) {
                return 1;
            }
            return Integer.parseInt(this.f12656h);
        } catch (Exception unused) {
            return 1;
        }
    }

    public final long b() {
        try {
            j.f998e.getClass();
            j jVar = j.f1006m;
            if (this.f12654f.length() == 0) {
                return 60000L;
            }
            return Long.parseLong(this.f12654f);
        } catch (Exception unused) {
            return 60000L;
        }
    }

    public final void c(Context context) {
        f.f(context, b.t("B28jdAF4dA==", "jxYgr2ce"));
        String strT = b.t("MQ==", "FeBTtljP");
        b.t("B28jdAF4dA==", "UVRgNxFX");
        String strT2 = b.t("GWV5", "5EpF8oGN");
        String str = f12641k;
        f.f(str, strT2);
        b.t("AGUrYRFsOVZRbDhl", "ysUsYA1L");
        String strC = e.c(context, null, str, strT);
        f.e(strC, b.t("A2U5QwttIG9eUihtO3QvQwluMGklUwdyl4D3bhBlHnRIICZlHSxtZFVmLHU4dBxhCnUzKQ==", "upFduQdf"));
        this.f12650a = strC;
        this.f12651b = wc.a.a(context, f12642l, b.t("VjA=", "JTl4wyLV"));
        this.f12652c = wc.a.a(context, f12643m, "");
        this.d = wc.a.a(context, f12646p, b.t("VTV9MA==", "Fcf8K64B"));
        this.f12653e = wc.a.a(context, f12647q, b.t("VTF9MDA=", "UnBxQpOm"));
        this.f12654f = wc.a.a(context, f12645o, b.t("RDBeMDA=", "TSjROmFQ"));
        this.f12656h = wc.a.a(context, f12648r, b.t("MQ==", "lVd7sC1E"));
        String strA = wc.a.a(context, f12644n, "");
        boolean z10 = false;
        try {
            j.f998e.a(context);
            if ((strA.length() > 0) && !f.a(strA, this.f12655g)) {
                this.f12655g = strA;
                this.f12657i = new JSONObject(this.f12655g);
            }
            if (this.f12657i == null) {
                this.f12657i = new JSONObject(this.f12655g);
            }
        } catch (Throwable th2) {
            b.P(b.t("F2Q/dQ==", "PmRRCw2g"), th2);
        }
        c cVarA = c.f15755h.a();
        JSONObject jSONObject = this.f12657i;
        if (jSONObject != null && jSONObject.optInt(f12649s) == 0) {
            z10 = true;
        }
        cVarA.f16011a = !z10;
        r6.a.f15750c.a().f15752a = b();
        Log.e(b.t("dGUEYRthZw==", "ob6pOE9v"), b.t("FmE5ZT0=", "i1VjfKtV") + this.f12650a + b.t("UnUebAphPk0xeD5pP2U9", "WJSA52f1") + this.f12651b + b.t("bHUGbA1hF0ZZbC9QMnRZPQ==", "q1LvbsxQ") + this.f12652c + b.t("RGY4bAhBKUledChyImEmVA9tMz0=", "xKLAIjjc") + this.f12654f + b.t("R3MfbxV0PQ==", "3QgwgM9X") + this.d + b.t("UmwBbgI9", "iolZFY5E") + this.f12653e + b.t("UmEKPQ==", "r8Yw4Xa6") + strA);
        j.f998e.a(context);
    }
}
