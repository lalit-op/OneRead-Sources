package alldocumentreader.office.viewer.filereader.main;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.splash.SplashActivity;
import alldocumentreader.office.viewer.filereader.utils.debug.DebugActivity;
import alldocumentreader.office.viewer.filereader.utils.debug.DebugBusinessActivity;
import alldocumentreader.office.viewer.filereader.viewer.common.PolicyOverloadActivity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.SwitchCompat;
import com.drojian.pdfscanner.baselib.data.LanCode;
import h.p;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f488c;

    public /* synthetic */ m(int i10, Object obj, Object obj2) {
        this.f486a = i10;
        this.f488c = obj;
        this.f487b = obj2;
    }

    public /* synthetic */ m(androidx.fragment.app.e eVar, p pVar) {
        this.f486a = 1;
        this.f487b = eVar;
        this.f488c = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String strName;
        int i10 = this.f486a;
        String str = "";
        Object obj = this.f487b;
        Object obj2 = this.f488c;
        switch (i10) {
            case 0:
                n nVar = (n) obj2;
                Context context = (Context) obj;
                kotlin.jvm.internal.f.f(nVar, fd.b.t("BmgHc0Ew", "ZYVS2EgP"));
                kotlin.jvm.internal.f.f(context, fd.b.t("QGMibhBlNXQ=", "oOjXpGbB"));
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("AWV0", "OhaeuNzt"), fd.b.t("AWVGdAJuFHNvcCVsOmNIXzlsHmNr", "xtr2ksqz"));
                androidx.fragment.app.e eVarA = nVar.A();
                if (eVarA == null) {
                    return;
                }
                String string = context.getString(R.string.ad_privacy_policy);
                int iB = androidx.core.content.a.b(context, R.color.colorPolicyToolBar);
                String strT = fd.b.t("BWIkcwxrJmleZw1nOWEjbEhjOW0=", "VmICYnm1");
                k.a.d.a(context);
                boolean zB = k.a.b(eVarA);
                Intent intent = new Intent(context, (Class<?>) PolicyOverloadActivity.class);
                fd.b.t("B28jdAF4dA==", "bBwIQibs");
                fd.b.t("G24aZQt0", "x5LZNt1u");
                kotlin.jvm.internal.f.f(string, fd.b.t("EGk5bGU=", "6myPrAeF"));
                fd.b.t("SW8OaVJ5DWVdYSNs", "xi9b1RCX");
                String strT2 = fd.b.t("B3Js", "U5xSmNXx");
                StringBuilder sb2 = new StringBuilder("https://simpledesign.ltd/privacypolicy.html");
                Locale locale = context.getResources().getConfiguration().locale;
                if (locale != null) {
                    String language = locale.getLanguage();
                    if (!TextUtils.isEmpty(language)) {
                        String country = locale.getCountry();
                        if (!TextUtils.isEmpty(country)) {
                            language = language + '_' + country;
                        }
                        str = fd.b.t("DWxWbj49", "hc27YPKH") + language;
                    }
                }
                sb2.append(str);
                intent.putExtra(strT2, sb2.toString());
                intent.putExtra(fd.b.t("B28hb3I=", "3h8bc32N"), iB);
                intent.putExtra(fd.b.t("F20PaWw=", "e3Cuj5Ce"), strT);
                intent.putExtra(fd.b.t("JGlDbGU=", "yFP7uqvI"), string);
                intent.putExtra(fd.b.t("FmEcaw==", "V9EAoSNY"), zB);
                context.startActivity(intent);
                fd.b bVarC = fd.b.C();
                String strT3 = fd.b.t("J28jcwFuOToQbz1lOiAabwppNXliQRB0L3YCdHk=", "2ULMFk6R");
                bVarC.getClass();
                fd.b.O(strT3);
                return;
            case 1:
                Context context2 = (Context) obj;
                p pVar = (p) obj2;
                int i11 = p.f11716n0;
                com.drojian.pdfscanner.baselib.utils.d.a aVar = com.drojian.pdfscanner.baselib.utils.d.f5680b;
                kotlin.jvm.internal.f.f(context2, fd.b.t("QGMibhBlNXQ=", "FKcoP28N"));
                kotlin.jvm.internal.f.f(pVar, fd.b.t("BmgHc0Ew", "sm8iHzu5"));
                LanCode lanCodeL = a0.b.l(context2);
                h.h hVar = pVar.f11717l0;
                LanCode lanCode = hVar != null ? hVar.f11681j : null;
                if (lanCodeL == null || lanCode == null || lanCodeL != lanCode) {
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("RWV0", "176gvkBQ"), fd.b.t("O2UWdCZuPXNvbCtuNHVQZz9fFGgRblFl", "xNHbOZZ3"));
                }
                h.h hVar2 = pVar.f11717l0;
                LanCode lanCode2 = hVar2 != null ? hVar2.f11681j : null;
                try {
                    a0.b.D = lanCode2;
                    SharedPreferences.Editor editorEdit = aVar.a(context2).f5682a.edit();
                    if (lanCode2 != null && (strName = lanCode2.name()) != null) {
                        str = strName;
                    }
                    editorEdit.putString("ps_lc_code", str);
                    editorEdit.commit();
                    a0.b.v(context2);
                    break;
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                pVar.u0();
                alldocumentreader.office.viewer.filereader.data.b.a aVar2 = alldocumentreader.office.viewer.filereader.data.b.x;
                int iE = aVar2.a(context2).e();
                if (iE > 0) {
                    alldocumentreader.office.viewer.filereader.data.b bVarA = aVar2.a(context2);
                    int i12 = iE - 1;
                    bVarA.f397s = Integer.valueOf(i12);
                    aVar.a(bVarA.f380a).f5682a.edit().putInt(alldocumentreader.office.viewer.filereader.data.b.X, i12).commit();
                }
                context2.startActivity(new Intent(context2, (Class<?>) SplashActivity.class));
                Process.killProcess(Process.myPid());
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            case 2:
                SwitchCompat switchCompat = (SwitchCompat) obj2;
                DebugActivity debugActivity = (DebugActivity) obj;
                int i13 = DebugActivity.f959c;
                kotlin.jvm.internal.f.f(debugActivity, fd.b.t("BmgHc0Ew", "axYRFKCr"));
                if ((switchCompat == null || switchCompat.isChecked()) ? false : true) {
                    Toast.makeText(debugActivity.getApplicationContext(), a.i.j("KWwWYUdla29AZSQgN2VTdWc=", "vOYs4Kf9", "d3QZaQk+", "RzKqzPLD", "H3Nn", "lMPIaU4v"), 0).show();
                    return;
                } else {
                    fd.b.t("EW8AdAB4dA==", "f0m51rAy");
                    debugActivity.startActivity(new Intent(debugActivity, (Class<?>) DebugBusinessActivity.class));
                    return;
                }
            default:
                j0.a aVar3 = (j0.a) obj2;
                com.google.android.material.bottomsheet.a bottomSheetDialog = (com.google.android.material.bottomsheet.a) obj;
                kotlin.jvm.internal.f.f(bottomSheetDialog, "$bottomSheetDialog");
                if (aVar3 != null) {
                    aVar3.a();
                }
                bottomSheetDialog.dismiss();
                return;
        }
    }
}
