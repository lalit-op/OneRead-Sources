package alldocumentreader.office.viewer.filereader.base;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.base.DebugAdActivity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import b0.g;
import fd.b;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.f;
import kotlin.text.j;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class DebugAdActivity extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AppCompatTextView f349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AppCompatTextView f350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AppCompatTextView f351c;
    public AppCompatTextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AppCompatTextView f352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Switch f353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Switch f354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AppCompatEditText f355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AppCompatEditText f356i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public AppCompatEditText f357j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AppCompatEditText f358k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AppCompatEditText f359l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f338n = b.t("NHUCbEVDNW42aWc=", "kq0AQaEl");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f339o = b.t("JmEjbgFybUNfbitpZw==", "E3YtWhmi");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f340p = b.t("KmE5aRJlbUJRbiNlJiAJbwhmP2c=", "QylAsRrF");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f341q = b.t("dGEBZBdDNm5WaWc=", "fz7s7YPF");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f342r = b.t("NmU6YRZkbVZZZChvdEMlbgBpZw==", "DzQk3sKo");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f337m = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static String f343s = b.t("KV0=", "q1jZOBaS");
    public static final String[] t = {b.t("JWQgb2I=", "3yublWLy"), b.t("NGFu", "3FaBkVT2"), b.t("Mks=", "vmhYXeGm")};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String[] f344u = {b.t("UGFDaUhoeCxyYVVpfnIi", "kNSnBUlr"), b.t("eGZIaVhoIg==", "WPZeuBKH"), b.t("UHYFIg==", "bv6r0Dpq")};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final boolean[] f345v = {false, false, false};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static String f346w = b.t("KV0=", "FtSJPGBr");
    public static final String[] x = {b.t("M2QmcBFlFCBxZCdvYg==", "7jrGefLB"), b.t("JWQscBBlPyB2YW4=", "1zyxXdLk")};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String[] f347y = {b.t("RmFgYklobywSYWBieXIi", "EkXzTPGI"), b.t("TWZuYlVoIg==", "YpoCxqji")};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final boolean[] f348z = {false, false};
    public static String A = b.t("P10=", "lPQpzRrc");
    public static final String[] B = {b.t("M2QDb2I=", "ACUeSIsp"), b.t("C2Fu", "7RMgQZrj"), b.t("E0s=", "8uEd7KHU")};
    public static final String[] C = {b.t("UGFDbkhoeCxyYVVufnIi", "ta5DzPZm"), b.t("R2Z7bhRoIg==", "yfeV94rX"), b.t("U3YAIg==", "bbqkKCTj")};
    public static final boolean[] D = {false, false, false};
    public static String E = b.t("PV0=", "WLf8kHs7");
    public static final String[] F = {b.t("M2QDb2I=", "XSjtgfcb"), b.t("FGFu", "hlRLqrmG"), b.t("JEs=", "4Ype9GyS")};
    public static final String[] G = {b.t("UGFDbkhoeCxyYVVufnIi", "547QqhIV"), b.t("emZobhloIg==", "BJXE4rHv"), b.t("RnYmIg==", "tkgiBIPy")};
    public static final boolean[] H = {false, false, false};
    public static String I = b.t("AV0=", "tqZMojjD");
    public static final String[] J = {b.t("M2QDb2I=", "iSnReeS1"), b.t("AmFu", "AAD2RqFM"), b.t("Eks=", "xyDo7iMf")};
    public static final String[] K = {b.t("RmFgdklobywSYWB2eXIi", "OTBdAOj1"), b.t("RmZgdkloIg==", "YeXJwssJ"), b.t("G3YhIg==", "1i9J6xiP")};
    public static final boolean[] L = {false, false, false};
    public static final String[] M = {b.t("BV87X3ZMGkJxTA==", "VqGu1Uwj"), b.t("YF96X39PAUU=", "wy247LIt"), b.t("LV8KTCtCDEw=", "w1RN8MnQ"), b.t("Al8nUDtBIEg=", "9lKtwsjp"), b.t("Nl8bXzFOAU9zSw==", "DjffJfvD"), b.t("Al83QXBLMUFgUA==", "93Mu3nvF")};
    public static String N = b.t("P10=", "bir1KkNV");
    public static final boolean[] O = {false, false, false, false, false, false};

    public static final class a {
    }

    public DebugAdActivity() {
        new LinkedHashMap();
    }

    public static String I(String[] strArr, boolean[] zArr) {
        StringBuilder sb2 = new StringBuilder();
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (zArr[i10]) {
                sb2.append(strArr[i10]);
                sb2.append(b.t("LA==", "CsTETXId"));
            }
        }
        if ((sb2.length() > 0) && sb2.charAt(sb2.length() - 1) == ',') {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        String string = sb2.toString();
        f.e(string, b.t("JW8oZhhnRHRfUz5yOm5WKCk=", "ceFFqjjQ"));
        return string;
    }

    public final void J() {
        t6.a.C0201a c0201a = t6.a.f16262c;
        c0201a.a(this);
        t6.a.a();
        f343s = "";
        c0201a.a(this);
        t6.a.a();
        f346w = "";
        c0201a.a(this);
        t6.a.a();
        A = "";
        c0201a.a(this);
        t6.a.a();
        E = "";
        c0201a.a(this);
        t6.a.a();
        I = "";
        c0201a.a(this);
        t6.a.a();
        N = "";
        String[] strArr = f344u;
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            f345v[i10] = j.c0(f343s, strArr[i10]);
        }
        String[] strArr2 = f347y;
        int length2 = strArr2.length;
        for (int i11 = 0; i11 < length2; i11++) {
            f348z[i11] = j.c0(f346w, strArr2[i11]);
        }
        String[] strArr3 = C;
        int length3 = strArr3.length;
        for (int i12 = 0; i12 < length3; i12++) {
            D[i12] = j.c0(A, strArr3[i12]);
        }
        String[] strArr4 = G;
        int length4 = strArr4.length;
        for (int i13 = 0; i13 < length4; i13++) {
            H[i13] = j.c0(E, strArr4[i13]);
        }
        String[] strArr5 = K;
        int length5 = strArr5.length;
        for (int i14 = 0; i14 < length5; i14++) {
            L[i14] = j.c0(I, strArr5[i14]);
        }
        String[] strArr6 = M;
        int length6 = strArr6.length;
        for (int i15 = 0; i15 < length6; i15++) {
            O[i15] = j.c0(N, strArr6[i15]);
        }
    }

    public final void K(LinearLayout linearLayout) {
        linearLayout.removeAllViews();
        String[] strArr = M;
        int length = strArr.length;
        for (final int i10 = 0; i10 < length; i10++) {
            LinearLayout linearLayout2 = new LinearLayout(this);
            int i11 = (int) (((double) (getResources().getDisplayMetrics().density * 15.0f)) + 0.5d);
            linearLayout2.setPadding(0, i11, 0, i11);
            TextView textView = new TextView(this);
            textView.setText(strArr[i10]);
            textView.setTextColor(-16777216);
            textView.setTextSize(2, 20.0f);
            textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            linearLayout2.addView(textView);
            Switch r10 = new Switch(this);
            r10.setChecked(O[i10]);
            setTheme(R.style.CustomAdSwitch);
            r10.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: b.j
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    DebugAdActivity.a aVar = DebugAdActivity.f337m;
                    String strT = fd.b.t("EGgkc0Aw", "4VB4oxEc");
                    DebugAdActivity debugAdActivity = this;
                    kotlin.jvm.internal.f.f(debugAdActivity, strT);
                    boolean[] zArr = DebugAdActivity.O;
                    zArr[i10] = z10;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(fd.b.t("Ww==", "C7uTnDHj"));
                    String[] strArr2 = DebugAdActivity.M;
                    int length2 = strArr2.length;
                    for (int i12 = 0; i12 < length2; i12++) {
                        if (zArr[i12]) {
                            sb2.append(strArr2[i12]);
                            sb2.append(fd.b.t("LA==", "yxBYIbnL"));
                        }
                    }
                    if ((sb2.length() > 0) && sb2.charAt(sb2.length() - 1) == ',') {
                        sb2.deleteCharAt(sb2.length() - 1);
                    }
                    sb2.append(fd.b.t("XQ==", "WnyVpYAd"));
                    String string = sb2.toString();
                    kotlin.jvm.internal.f.e(string, fd.b.t("Fy45bzd0P2leZ2Up", "ewWbgLI6"));
                    DebugAdActivity.N = string;
                    t6.a.f16262c.a(debugAdActivity);
                    String str = DebugAdActivity.N;
                    fd.b.t("EW8AdAB4dA==", "jcJxm4aR");
                    kotlin.jvm.internal.f.f(str, fd.b.t("E2Q+bARjP201bgxDPG4OaWc=", "S3LoyspG"));
                    com.drojian.pdfscanner.baselib.utils.d.h(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(debugAdActivity), t6.a.f16269k, str);
                }
            });
            linearLayout2.addView(r10);
            linearLayout.addView(linearLayout2);
        }
    }

    public final void L() {
        AppCompatTextView appCompatTextView = this.f349a;
        if (appCompatTextView != null) {
            appCompatTextView.setText(I(t, f345v));
        }
        AppCompatTextView appCompatTextView2 = this.f350b;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(I(x, f348z));
        }
        AppCompatTextView appCompatTextView3 = this.f351c;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(I(B, D));
        }
        AppCompatTextView appCompatTextView4 = this.d;
        if (appCompatTextView4 != null) {
            appCompatTextView4.setText(I(F, H));
        }
        AppCompatTextView appCompatTextView5 = this.f352e;
        if (appCompatTextView5 == null) {
            return;
        }
        appCompatTextView5.setText(I(J, L));
    }

    public final void M() {
        Switch r0 = this.f353f;
        if (r0 != null) {
            t6.a.f16262c.a(this);
            t6.a.a();
            r0.setChecked(false);
        }
        AppCompatEditText appCompatEditText = this.f355h;
        if (appCompatEditText != null) {
            t6.a.f16262c.a(this);
            t6.a.a();
            appCompatEditText.setText("null");
        }
        AppCompatEditText appCompatEditText2 = this.f356i;
        if (appCompatEditText2 != null) {
            t6.a.f16262c.a(this);
            t6.a.a();
            appCompatEditText2.setText("null");
        }
        AppCompatEditText appCompatEditText3 = this.f357j;
        if (appCompatEditText3 != null) {
            t6.a.f16262c.a(this);
            t6.a.a();
            appCompatEditText3.setText("null");
        }
        AppCompatEditText appCompatEditText4 = this.f358k;
        if (appCompatEditText4 != null) {
            t6.a.f16262c.a(this);
            t6.a.a();
            appCompatEditText4.setText("null");
        }
        AppCompatEditText appCompatEditText5 = this.f359l;
        if (appCompatEditText5 != null) {
            t6.a.f16262c.a(this);
            t6.a.a();
            appCompatEditText5.setText("null");
        }
        Switch r3 = this.f354g;
        if (r3 == null) {
            return;
        }
        t6.a.f16262c.a(this);
        t6.a.a();
        r3.setChecked(false);
    }

    public final void N(final String str, String[] strArr, final boolean[] zArr, final String[] strArr2) {
        androidx.appcompat.app.b bVarA = new androidx.appcompat.app.b.a(this).a();
        b.t("GnUMbBVlAyhTbyR0NnhFKXRjBWURdFMoKQ==", "EAXeqquL");
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        double d = 0.5d;
        int i10 = (int) (((double) (getResources().getDisplayMetrics().density * 10.0f)) + 0.5d);
        linearLayout.setPadding(i10, i10, i10, i10);
        int length = strArr.length;
        int i11 = 0;
        while (i11 < length) {
            LinearLayout linearLayout2 = new LinearLayout(this);
            int i12 = (int) (((double) (getResources().getDisplayMetrics().density * 12.0f)) + d);
            linearLayout2.setPadding(i12, i12, i12, i12);
            linearLayout2.setOrientation(0);
            TextView textView = new TextView(this);
            textView.setText(strArr[i11]);
            textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            linearLayout2.addView(textView);
            Switch r10 = new Switch(this);
            r10.setChecked(zArr[i11]);
            setTheme(R.style.CustomAdSwitch);
            final int i13 = i11;
            r10.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: b.i
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    DebugAdActivity.a aVar = DebugAdActivity.f337m;
                    String strT = fd.b.t("VmEKcyZoP2M7ZWQ=", "A3hx09be");
                    boolean[] zArr2 = zArr;
                    kotlin.jvm.internal.f.f(zArr2, strT);
                    String strT2 = fd.b.t("VmEKczNhNnVl", "RENr0XGG");
                    String[] strArr3 = strArr2;
                    kotlin.jvm.internal.f.f(strArr3, strT2);
                    String strT3 = fd.b.t("VmEKcyZvNGY5ZzZhPmU=", "K7apvQlm");
                    String str2 = str;
                    kotlin.jvm.internal.f.f(str2, strT3);
                    String strT4 = fd.b.t("AWgHc1Ew", "HvunuolN");
                    DebugAdActivity debugAdActivity = this;
                    kotlin.jvm.internal.f.f(debugAdActivity, strT4);
                    zArr2[i13] = z10;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(fd.b.t("Ww==", "OlzEAxRM"));
                    int length2 = strArr3.length;
                    for (int i14 = 0; i14 < length2; i14++) {
                        if (zArr2[i14]) {
                            sb2.append(strArr3[i14]);
                            sb2.append(fd.b.t("LA==", "JZIVgjGW"));
                        }
                    }
                    if ((sb2.length() > 0) && sb2.charAt(sb2.length() - 1) == ',') {
                        sb2.deleteCharAt(sb2.length() - 1);
                    }
                    sb2.append(fd.b.t("XQ==", "6tTQtOFe"));
                    switch (str2.hashCode()) {
                        case -2117623155:
                            if (str2.equals(DebugAdActivity.f340p)) {
                                String string = sb2.toString();
                                kotlin.jvm.internal.f.e(string, fd.b.t("AmJNdARTQ3JZbi0oKQ==", "YMqck7Up"));
                                DebugAdActivity.A = string;
                            }
                            break;
                        case -782029325:
                            if (str2.equals(DebugAdActivity.f338n)) {
                                String string2 = sb2.toString();
                                kotlin.jvm.internal.f.e(string2, fd.b.t("J2IZdD5TPnJZbi0oKQ==", "HAT7QJph"));
                                DebugAdActivity.f343s = string2;
                            }
                            break;
                        case 659477496:
                            if (str2.equals(DebugAdActivity.f342r)) {
                                String string3 = sb2.toString();
                                kotlin.jvm.internal.f.e(string3, fd.b.t("AWJAdApTLnI5bh8oKQ==", "1wbJUKz5"));
                                DebugAdActivity.I = string3;
                            }
                            break;
                        case 815554230:
                            if (str2.equals(DebugAdActivity.f339o)) {
                                String string4 = sb2.toString();
                                kotlin.jvm.internal.f.e(string4, fd.b.t("AWJAdApTLnI5bh8oKQ==", "fqjifa6B"));
                                DebugAdActivity.f346w = string4;
                            }
                            break;
                        case 931754578:
                            if (str2.equals(DebugAdActivity.f341q)) {
                                String string5 = sb2.toString();
                                kotlin.jvm.internal.f.e(string5, fd.b.t("AWJAdApTLnI5bh8oKQ==", "t34mBp0l"));
                                DebugAdActivity.E = string5;
                            }
                            break;
                    }
                    debugAdActivity.L();
                    t6.a.f16262c.a(debugAdActivity);
                    String str3 = DebugAdActivity.f343s;
                    String str4 = DebugAdActivity.f346w;
                    String str5 = DebugAdActivity.A;
                    String str6 = DebugAdActivity.E;
                    String str7 = DebugAdActivity.I;
                    fd.b.t("B28jdAF4dA==", "kVjFhYdF");
                    kotlin.jvm.internal.f.f(str3, fd.b.t("FHUCbCRkGW8+ZhFn", "Iu2H9U7S"));
                    kotlin.jvm.internal.f.f(str4, fd.b.t("EGEAbgByG2QTbxZmOmc=", "tmr9r5VB"));
                    kotlin.jvm.internal.f.f(str5, fd.b.t("WWEjaSdlMGFebi9yEmRybzRmHmc=", "pO7WQrzN"));
                    kotlin.jvm.internal.f.f(str6, fd.b.t("EWEcZCRkGW8+ZhFn", "caHXIz02"));
                    kotlin.jvm.internal.f.f(str7, fd.b.t("FmU6YRZkG2lUZSJBMEMlbgBpZw==", "jzVwEg8s"));
                    com.drojian.pdfscanner.baselib.utils.d.a aVar2 = com.drojian.pdfscanner.baselib.utils.d.f5680b;
                    com.drojian.pdfscanner.baselib.utils.d.h(aVar2.a(debugAdActivity), t6.a.f16263e, str3);
                    com.drojian.pdfscanner.baselib.utils.d.h(aVar2.a(debugAdActivity), t6.a.f16264f, str4);
                    com.drojian.pdfscanner.baselib.utils.d.h(aVar2.a(debugAdActivity), t6.a.f16265g, str5);
                    com.drojian.pdfscanner.baselib.utils.d.h(aVar2.a(debugAdActivity), t6.a.f16266h, str6);
                    com.drojian.pdfscanner.baselib.utils.d.h(aVar2.a(debugAdActivity), t6.a.f16267i, str7);
                }
            });
            linearLayout2.addView(r10);
            linearLayout.addView(linearLayout2);
            i11++;
            d = 0.5d;
        }
        AlertController alertController = bVarA.f1651c;
        alertController.f1613h = linearLayout;
        alertController.f1614i = 0;
        alertController.f1615j = false;
        bVarA.show();
    }

    @Override // b0.g, androidx.fragment.app.e, androidx.activity.ComponentActivity, d4.g, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_debug_ad);
        J();
        this.f349a = (AppCompatTextView) findViewById(R.id.tv_config_full);
        this.f350b = (AppCompatTextView) findViewById(R.id.tv_config_banner);
        this.f351c = (AppCompatTextView) findViewById(R.id.tv_config_native_banner);
        this.d = (AppCompatTextView) findViewById(R.id.tv_config_card);
        this.f352e = (AppCompatTextView) findViewById(R.id.tv_config_reward_video);
        Switch r10 = (Switch) findViewById(R.id.sw_is_open_ad_debug);
        final View viewFindViewById = findViewById(R.id.ll_ad_config);
        final LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ll_ad_placement);
        t6.a.C0201a c0201a = t6.a.f16262c;
        c0201a.a(this);
        t6.a.a();
        viewFindViewById.setVisibility(8);
        c0201a.a(this);
        t6.a.a();
        final int i10 = 0;
        r10.setChecked(false);
        r10.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: b.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                DebugAdActivity.a aVar = DebugAdActivity.f337m;
                String strT = fd.b.t("BmgHc0Ew", "i5umjoNV");
                DebugAdActivity debugAdActivity = this.f4513a;
                kotlin.jvm.internal.f.f(debugAdActivity, strT);
                com.drojian.pdfscanner.baselib.utils.d.e(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(t6.a.f16262c.a(debugAdActivity).f16278a), t6.a.d, z10);
                viewFindViewById.setVisibility(z10 ? 0 : 8);
                debugAdActivity.J();
                if (z10) {
                    debugAdActivity.M();
                }
                if (z10) {
                    String strT2 = fd.b.t("BWQdbAVjKG1VbjlMTA==", "pBFwloWv");
                    LinearLayout linearLayout2 = linearLayout;
                    kotlin.jvm.internal.f.e(linearLayout2, strT2);
                    debugAdActivity.K(linearLayout2);
                }
                debugAdActivity.L();
            }
        });
        Switch r11 = (Switch) findViewById(R.id.sw_show_full_screen_loading);
        this.f353f = r11;
        if (r11 != null) {
            r11.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: b.g
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    com.drojian.pdfscanner.baselib.utils.d.a aVar = com.drojian.pdfscanner.baselib.utils.d.f5680b;
                    int i11 = i10;
                    DebugAdActivity debugAdActivity = this;
                    switch (i11) {
                        case 0:
                            DebugAdActivity.a aVar2 = DebugAdActivity.f337m;
                            kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("EGgkc0Aw", "luRyjWQw"));
                            com.drojian.pdfscanner.baselib.utils.d.e(aVar.a(t6.a.f16262c.a(debugAdActivity).f16278a), t6.a.f16268j, z10);
                            break;
                        default:
                            DebugAdActivity.a aVar3 = DebugAdActivity.f337m;
                            kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("BmgHc0Ew", "aEIjPO2g"));
                            t6.a aVarA = t6.a.f16262c.a(debugAdActivity);
                            try {
                                JSONObject jSONObject = aVarA.f16279b;
                                int i12 = 1;
                                Context context = aVarA.f16278a;
                                if (jSONObject == null) {
                                    String strD = aVar.a(context).d(t6.a.f16272n, "");
                                    if (strD.length() == 0) {
                                        strD = fd.b.t("MCIAZmQ6Bn0=", "HkKsF6H3");
                                    }
                                    try {
                                        JSONObject jSONObject2 = new JSONObject(strD);
                                        aVarA.f16279b = jSONObject2;
                                        jSONObject = jSONObject2;
                                    } catch (Throwable unused) {
                                        jSONObject = new JSONObject();
                                    }
                                }
                                String str = t6.a.f16276r;
                                if (!z10) {
                                    i12 = 0;
                                }
                                jSONObject.put(str, i12);
                                com.drojian.pdfscanner.baselib.utils.d dVarA = aVar.a(context);
                                String str2 = t6.a.f16272n;
                                String string = jSONObject.toString();
                                kotlin.jvm.internal.f.e(string, fd.b.t("GHMBbipiMGUzdFZ0PFMcclpuVSgp", "XS3LYoFI"));
                                com.drojian.pdfscanner.baselib.utils.d.h(dVarA, str2, string);
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                                return;
                            }
                            break;
                    }
                }
            });
        }
        this.f355h = (AppCompatEditText) findViewById(R.id.et_ad_load_expired_time);
        ((AppCompatButton) findViewById(R.id.bt_ad_load_expired_time)).setOnClickListener(new View.OnClickListener() { // from class: b.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                DebugAdActivity debugAdActivity = this;
                switch (i11) {
                    case 0:
                        DebugAdActivity.a aVar = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("BmgHc0Ew", "59dsiEo5"));
                        AppCompatEditText appCompatEditText = debugAdActivity.f355h;
                        Long lV = kotlin.text.h.V(String.valueOf(appCompatEditText != null ? appCompatEditText.getText() : null));
                        if (lV != null) {
                            com.drojian.pdfscanner.baselib.utils.d.g(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(t6.a.f16262c.a(debugAdActivity).f16278a), t6.a.f16270l, lV.longValue());
                            Toast.makeText(debugAdActivity, fd.b.t("IWUaIDZ1OWM1cwsgIQ==", "gHfufSqv"), 0).show();
                        }
                        break;
                    default:
                        DebugAdActivity.a aVar2 = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("BmgHc0Ew", "a4N4TY7e"));
                        Toast.makeText(debugAdActivity, fd.b.t("EGgkc0R3LHMQYyFvJ2UuIQ==", "YvITK82w"), 0).show();
                        break;
                }
            }
        });
        this.f356i = (AppCompatEditText) findViewById(R.id.et_ad_show_expired_time);
        final int i11 = 1;
        ((AppCompatButton) findViewById(R.id.bt_ad_show_expired_time)).setOnClickListener(new View.OnClickListener() { // from class: b.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = i11;
                DebugAdActivity debugAdActivity = this;
                switch (i12) {
                    case 0:
                        DebugAdActivity.a aVar = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("Mmg7c1Yw", "ywFRrWYH"));
                        debugAdActivity.N(DebugAdActivity.f339o, DebugAdActivity.x, DebugAdActivity.f348z, DebugAdActivity.f347y);
                        break;
                    case 1:
                        DebugAdActivity.a aVar2 = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("BmgHc0Ew", "1HSdAQci"));
                        AppCompatEditText appCompatEditText = debugAdActivity.f356i;
                        Long lV = kotlin.text.h.V(String.valueOf(appCompatEditText != null ? appCompatEditText.getText() : null));
                        if (lV != null) {
                            com.drojian.pdfscanner.baselib.utils.d.g(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(t6.a.f16262c.a(debugAdActivity).f16278a), t6.a.f16271m, lV.longValue());
                            Toast.makeText(debugAdActivity, fd.b.t("N2U5IDd1LmNVcz4gIQ==", "fIPYJpwr"), 0).show();
                        }
                        break;
                    default:
                        DebugAdActivity.a aVar3 = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("EGgkc0Aw", "zdvkklww"));
                        debugAdActivity.N(DebugAdActivity.f338n, DebugAdActivity.t, DebugAdActivity.f345v, DebugAdActivity.f344u);
                        break;
                }
            }
        });
        this.f357j = (AppCompatEditText) findViewById(R.id.et_splash_min_time);
        ((AppCompatButton) findViewById(R.id.bt_splash_min_time)).setOnClickListener(new View.OnClickListener() { // from class: b.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = i11;
                DebugAdActivity debugAdActivity = this;
                switch (i12) {
                    case 0:
                        DebugAdActivity.a aVar = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("EGgkc0Aw", "myzJ3icK"));
                        debugAdActivity.N(DebugAdActivity.f340p, DebugAdActivity.B, DebugAdActivity.D, DebugAdActivity.C);
                        break;
                    default:
                        DebugAdActivity.a aVar2 = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("BWg/cxIw", "QxqV6Nxv"));
                        AppCompatEditText appCompatEditText = debugAdActivity.f357j;
                        Long lV = kotlin.text.h.V(String.valueOf(appCompatEditText != null ? appCompatEditText.getText() : null));
                        if (lV != null) {
                            t6.a aVarA = t6.a.f16262c.a(debugAdActivity);
                            String string = lV.toString();
                            kotlin.jvm.internal.f.f(string, fd.b.t("BGECdWU=", "0Zz2Gbgq"));
                            com.drojian.pdfscanner.baselib.utils.d.h(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(aVarA.f16278a), t6.a.f16273o, string);
                            Toast.makeText(debugAdActivity, fd.b.t("amUXIGV1VWNVczkgIQ==", "O79c66Dx"), 0).show();
                        }
                        break;
                }
            }
        });
        this.f358k = (AppCompatEditText) findViewById(R.id.et_splash_max_time);
        ((AppCompatButton) findViewById(R.id.bt_splash_max_time)).setOnClickListener(new View.OnClickListener() { // from class: b.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = i11;
                DebugAdActivity debugAdActivity = this;
                switch (i12) {
                    case 0:
                        DebugAdActivity.a aVar = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("EGgkc0Aw", "8fiBMsux"));
                        debugAdActivity.N(DebugAdActivity.f341q, DebugAdActivity.F, DebugAdActivity.H, DebugAdActivity.G);
                        break;
                    default:
                        DebugAdActivity.a aVar2 = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("HWgLc34w", "F7ibZ2Lf"));
                        AppCompatEditText appCompatEditText = debugAdActivity.f358k;
                        Long lV = kotlin.text.h.V(String.valueOf(appCompatEditText != null ? appCompatEditText.getText() : null));
                        if (lV != null) {
                            t6.a aVarA = t6.a.f16262c.a(debugAdActivity);
                            String string = lV.toString();
                            kotlin.jvm.internal.f.f(string, fd.b.t("BGECdWU=", "f8z0MkPZ"));
                            com.drojian.pdfscanner.baselib.utils.d.h(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(aVarA.f16278a), t6.a.f16274p, string);
                            Toast.makeText(debugAdActivity, fd.b.t("IWUaIDZ1OWM1cwsgIQ==", "fnmeSi2t"), 0).show();
                        }
                        break;
                }
            }
        });
        this.f359l = (AppCompatEditText) findViewById(R.id.et_ad_show_interval_time);
        ((AppCompatButton) findViewById(R.id.bt_ad_show_interval_time)).setOnClickListener(new View.OnClickListener() { // from class: b.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = i11;
                DebugAdActivity debugAdActivity = this;
                switch (i12) {
                    case 0:
                        DebugAdActivity.a aVar = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("EGgkc0Aw", "QNjh6zNU"));
                        debugAdActivity.N(DebugAdActivity.f342r, DebugAdActivity.J, DebugAdActivity.L, DebugAdActivity.K);
                        break;
                    default:
                        DebugAdActivity.a aVar2 = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("Pmg+c34w", "9TJWZ9I9"));
                        AppCompatEditText appCompatEditText = debugAdActivity.f359l;
                        Long lV = kotlin.text.h.V(String.valueOf(appCompatEditText != null ? appCompatEditText.getText() : null));
                        if (lV != null) {
                            com.drojian.pdfscanner.baselib.utils.d.g(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(t6.a.f16262c.a(debugAdActivity).f16278a), t6.a.f16275q, lV.longValue());
                            Toast.makeText(debugAdActivity, fd.b.t("NmVDICR1F2NVczkgIQ==", "s8e7wtXW"), 0).show();
                        }
                        break;
                }
            }
        });
        Switch r12 = (Switch) findViewById(R.id.splashFullAdSwitch);
        this.f354g = r12;
        if (r12 != null) {
            r12.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: b.g
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    com.drojian.pdfscanner.baselib.utils.d.a aVar = com.drojian.pdfscanner.baselib.utils.d.f5680b;
                    int i12 = i11;
                    DebugAdActivity debugAdActivity = this;
                    switch (i12) {
                        case 0:
                            DebugAdActivity.a aVar2 = DebugAdActivity.f337m;
                            kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("EGgkc0Aw", "luRyjWQw"));
                            com.drojian.pdfscanner.baselib.utils.d.e(aVar.a(t6.a.f16262c.a(debugAdActivity).f16278a), t6.a.f16268j, z10);
                            break;
                        default:
                            DebugAdActivity.a aVar3 = DebugAdActivity.f337m;
                            kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("BmgHc0Ew", "aEIjPO2g"));
                            t6.a aVarA = t6.a.f16262c.a(debugAdActivity);
                            try {
                                JSONObject jSONObject = aVarA.f16279b;
                                int i13 = 1;
                                Context context = aVarA.f16278a;
                                if (jSONObject == null) {
                                    String strD = aVar.a(context).d(t6.a.f16272n, "");
                                    if (strD.length() == 0) {
                                        strD = fd.b.t("MCIAZmQ6Bn0=", "HkKsF6H3");
                                    }
                                    try {
                                        JSONObject jSONObject2 = new JSONObject(strD);
                                        aVarA.f16279b = jSONObject2;
                                        jSONObject = jSONObject2;
                                    } catch (Throwable unused) {
                                        jSONObject = new JSONObject();
                                    }
                                }
                                String str = t6.a.f16276r;
                                if (!z10) {
                                    i13 = 0;
                                }
                                jSONObject.put(str, i13);
                                com.drojian.pdfscanner.baselib.utils.d dVarA = aVar.a(context);
                                String str2 = t6.a.f16272n;
                                String string = jSONObject.toString();
                                kotlin.jvm.internal.f.e(string, fd.b.t("GHMBbipiMGUzdFZ0PFMcclpuVSgp", "XS3LYoFI"));
                                com.drojian.pdfscanner.baselib.utils.d.h(dVarA, str2, string);
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                                return;
                            }
                            break;
                    }
                }
            });
        }
        findViewById(R.id.testSuitLayout).setOnClickListener(new View.OnClickListener() { // from class: b.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = i11;
                DebugAdActivity debugAdActivity = this;
                switch (i12) {
                    case 0:
                        DebugAdActivity.a aVar = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("BmgHc0Ew", "59dsiEo5"));
                        AppCompatEditText appCompatEditText = debugAdActivity.f355h;
                        Long lV = kotlin.text.h.V(String.valueOf(appCompatEditText != null ? appCompatEditText.getText() : null));
                        if (lV != null) {
                            com.drojian.pdfscanner.baselib.utils.d.g(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(t6.a.f16262c.a(debugAdActivity).f16278a), t6.a.f16270l, lV.longValue());
                            Toast.makeText(debugAdActivity, fd.b.t("IWUaIDZ1OWM1cwsgIQ==", "gHfufSqv"), 0).show();
                        }
                        break;
                    default:
                        DebugAdActivity.a aVar2 = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("BmgHc0Ew", "a4N4TY7e"));
                        Toast.makeText(debugAdActivity, fd.b.t("EGgkc0R3LHMQYyFvJ2UuIQ==", "YvITK82w"), 0).show();
                        break;
                }
            }
        });
        final int i12 = 2;
        findViewById(R.id.ll_full).setOnClickListener(new View.OnClickListener() { // from class: b.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i13 = i12;
                DebugAdActivity debugAdActivity = this;
                switch (i13) {
                    case 0:
                        DebugAdActivity.a aVar = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("Mmg7c1Yw", "ywFRrWYH"));
                        debugAdActivity.N(DebugAdActivity.f339o, DebugAdActivity.x, DebugAdActivity.f348z, DebugAdActivity.f347y);
                        break;
                    case 1:
                        DebugAdActivity.a aVar2 = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("BmgHc0Ew", "1HSdAQci"));
                        AppCompatEditText appCompatEditText = debugAdActivity.f356i;
                        Long lV = kotlin.text.h.V(String.valueOf(appCompatEditText != null ? appCompatEditText.getText() : null));
                        if (lV != null) {
                            com.drojian.pdfscanner.baselib.utils.d.g(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(t6.a.f16262c.a(debugAdActivity).f16278a), t6.a.f16271m, lV.longValue());
                            Toast.makeText(debugAdActivity, fd.b.t("N2U5IDd1LmNVcz4gIQ==", "fIPYJpwr"), 0).show();
                        }
                        break;
                    default:
                        DebugAdActivity.a aVar3 = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("EGgkc0Aw", "zdvkklww"));
                        debugAdActivity.N(DebugAdActivity.f338n, DebugAdActivity.t, DebugAdActivity.f345v, DebugAdActivity.f344u);
                        break;
                }
            }
        });
        findViewById(R.id.ll_banner).setOnClickListener(new View.OnClickListener() { // from class: b.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i13 = i10;
                DebugAdActivity debugAdActivity = this;
                switch (i13) {
                    case 0:
                        DebugAdActivity.a aVar = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("Mmg7c1Yw", "ywFRrWYH"));
                        debugAdActivity.N(DebugAdActivity.f339o, DebugAdActivity.x, DebugAdActivity.f348z, DebugAdActivity.f347y);
                        break;
                    case 1:
                        DebugAdActivity.a aVar2 = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("BmgHc0Ew", "1HSdAQci"));
                        AppCompatEditText appCompatEditText = debugAdActivity.f356i;
                        Long lV = kotlin.text.h.V(String.valueOf(appCompatEditText != null ? appCompatEditText.getText() : null));
                        if (lV != null) {
                            com.drojian.pdfscanner.baselib.utils.d.g(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(t6.a.f16262c.a(debugAdActivity).f16278a), t6.a.f16271m, lV.longValue());
                            Toast.makeText(debugAdActivity, fd.b.t("N2U5IDd1LmNVcz4gIQ==", "fIPYJpwr"), 0).show();
                        }
                        break;
                    default:
                        DebugAdActivity.a aVar3 = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("EGgkc0Aw", "zdvkklww"));
                        debugAdActivity.N(DebugAdActivity.f338n, DebugAdActivity.t, DebugAdActivity.f345v, DebugAdActivity.f344u);
                        break;
                }
            }
        });
        findViewById(R.id.ll_native_banner).setOnClickListener(new View.OnClickListener() { // from class: b.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i13 = i10;
                DebugAdActivity debugAdActivity = this;
                switch (i13) {
                    case 0:
                        DebugAdActivity.a aVar = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("EGgkc0Aw", "myzJ3icK"));
                        debugAdActivity.N(DebugAdActivity.f340p, DebugAdActivity.B, DebugAdActivity.D, DebugAdActivity.C);
                        break;
                    default:
                        DebugAdActivity.a aVar2 = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("BWg/cxIw", "QxqV6Nxv"));
                        AppCompatEditText appCompatEditText = debugAdActivity.f357j;
                        Long lV = kotlin.text.h.V(String.valueOf(appCompatEditText != null ? appCompatEditText.getText() : null));
                        if (lV != null) {
                            t6.a aVarA = t6.a.f16262c.a(debugAdActivity);
                            String string = lV.toString();
                            kotlin.jvm.internal.f.f(string, fd.b.t("BGECdWU=", "0Zz2Gbgq"));
                            com.drojian.pdfscanner.baselib.utils.d.h(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(aVarA.f16278a), t6.a.f16273o, string);
                            Toast.makeText(debugAdActivity, fd.b.t("amUXIGV1VWNVczkgIQ==", "O79c66Dx"), 0).show();
                        }
                        break;
                }
            }
        });
        findViewById(R.id.ll_card).setOnClickListener(new View.OnClickListener() { // from class: b.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i13 = i10;
                DebugAdActivity debugAdActivity = this;
                switch (i13) {
                    case 0:
                        DebugAdActivity.a aVar = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("EGgkc0Aw", "8fiBMsux"));
                        debugAdActivity.N(DebugAdActivity.f341q, DebugAdActivity.F, DebugAdActivity.H, DebugAdActivity.G);
                        break;
                    default:
                        DebugAdActivity.a aVar2 = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("HWgLc34w", "F7ibZ2Lf"));
                        AppCompatEditText appCompatEditText = debugAdActivity.f358k;
                        Long lV = kotlin.text.h.V(String.valueOf(appCompatEditText != null ? appCompatEditText.getText() : null));
                        if (lV != null) {
                            t6.a aVarA = t6.a.f16262c.a(debugAdActivity);
                            String string = lV.toString();
                            kotlin.jvm.internal.f.f(string, fd.b.t("BGECdWU=", "f8z0MkPZ"));
                            com.drojian.pdfscanner.baselib.utils.d.h(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(aVarA.f16278a), t6.a.f16274p, string);
                            Toast.makeText(debugAdActivity, fd.b.t("IWUaIDZ1OWM1cwsgIQ==", "fnmeSi2t"), 0).show();
                        }
                        break;
                }
            }
        });
        findViewById(R.id.ll_reward_video).setOnClickListener(new View.OnClickListener() { // from class: b.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i13 = i10;
                DebugAdActivity debugAdActivity = this;
                switch (i13) {
                    case 0:
                        DebugAdActivity.a aVar = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("EGgkc0Aw", "QNjh6zNU"));
                        debugAdActivity.N(DebugAdActivity.f342r, DebugAdActivity.J, DebugAdActivity.L, DebugAdActivity.K);
                        break;
                    default:
                        DebugAdActivity.a aVar2 = DebugAdActivity.f337m;
                        kotlin.jvm.internal.f.f(debugAdActivity, fd.b.t("Pmg+c34w", "9TJWZ9I9"));
                        AppCompatEditText appCompatEditText = debugAdActivity.f359l;
                        Long lV = kotlin.text.h.V(String.valueOf(appCompatEditText != null ? appCompatEditText.getText() : null));
                        if (lV != null) {
                            com.drojian.pdfscanner.baselib.utils.d.g(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(t6.a.f16262c.a(debugAdActivity).f16278a), t6.a.f16275q, lV.longValue());
                            Toast.makeText(debugAdActivity, fd.b.t("NmVDICR1F2NVczkgIQ==", "s8e7wtXW"), 0).show();
                        }
                        break;
                }
            }
        });
        M();
        f.e(linearLayout, b.t("E2Q+bARjP201bgxMTA==", "N2dkwBQS"));
        K(linearLayout);
        L();
    }
}
