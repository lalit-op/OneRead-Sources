package alldocumentreader.office.viewer.filereader.base;

import a.m;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import alldocumentreader.office.viewer.filereader.utils.debug.j;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import b.o;
import c8.a;
import com.drojian.pdfscanner.baselib.data.LanCode;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.c;
import fd.b;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.jvm.internal.f;
import n.l;
import tg.d;

/* JADX INFO: loaded from: classes.dex */
public final class ProApplication extends a {
    @Override // c8.a
    public final ArrayList a() {
        return b.r(LanCode.EN, LanCode.AR, LanCode.DE, LanCode.ES, LanCode.FA, LanCode.FR, LanCode.IN, LanCode.IT, LanCode.JA, LanCode.KO, LanCode.MS, LanCode.PT_BR, LanCode.RU, LanCode.TR, LanCode.UK, LanCode.ZH_TW, LanCode.ZH_CN);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context base) {
        ApplicationInfo applicationInfo;
        String str;
        f.f(base, "base");
        super.attachBaseContext(base);
        HashSet hashSet = y4.a.f18868a;
        Log.i("MultiDex", "Installing application");
        try {
            if (y4.a.f18869b) {
                str = "VM has multidex support, MultiDex support library is disabled.";
            } else {
                try {
                    applicationInfo = getApplicationInfo();
                } catch (RuntimeException e4) {
                    Log.w("MultiDex", "Failure while trying to obtain ApplicationInfo from Context. Must be running in test mode. Skip patching.", e4);
                    applicationInfo = null;
                }
                if (applicationInfo == null) {
                    Log.i("MultiDex", "No ApplicationInfo available, i.e. running on a test Context: MultiDex support library is disabled.");
                    return;
                } else {
                    y4.a.b(this, new File(applicationInfo.sourceDir), new File(applicationInfo.dataDir));
                    str = "install done";
                }
            }
            Log.i("MultiDex", str);
        } catch (Exception e10) {
            Log.e("MultiDex", "MultiDex installation failure", e10);
            throw new RuntimeException("MultiDex installation failed (" + e10.getMessage() + ").");
        }
    }

    @Override // c8.a, android.app.Application
    public final void onCreate() {
        super.onCreate();
        j.a aVar = j.f998e;
        aVar.a(this);
        b.f11333g = this;
        a0.a.r0 = false;
        aVar.a(this);
        b.t("TnQGaRY+", "B5BJUbE1");
        tg.a.b().f16341f = true;
        m.f40y = d.a();
        v6.a.f17007a.getClass();
        b.t("NXAmbB9jE3RZbyRDPG5FZSJ0", "nqTVvr9j");
        v6.a.d = this;
        v6.a.f17010e = FirebaseAnalytics.getInstance(this);
        j.a.f12640j.a().c(this);
        Context applicationContext = getApplicationContext();
        f.e(applicationContext, "applicationContext");
        b.t("B28jdAF4dA==", "ElRT8bhu");
        l.f14646a = new Toast(applicationContext);
        l.f14647b = new Handler(Looper.getMainLooper());
        androidx.appcompat.app.lf.a aVarA = androidx.appcompat.app.lf.a.f1703b.a();
        LoadFileRepo.a aVar2 = LoadFileRepo.f404m;
        Context applicationContext2 = getApplicationContext();
        f.e(applicationContext2, "applicationContext");
        aVarA.f1705a = aVar2.a(applicationContext2);
        z0.d.a aVar3 = z0.d.f19629a;
        if (z0.d.f19630b == null) {
            synchronized (aVar3) {
                if (z0.d.f19630b == null) {
                    z0.d.f19630b = new z0.d();
                }
            }
        }
        x1.b.f18681g = -767951;
        x1.b.f18677b = -767951;
        x1.b.f18676a = -3091497;
        x1.b.f18678c = -767951;
        x1.b.d = -16009266;
        x1.b.f18679e = -1275836367;
        x1.b.f18680f = 1475627057;
        b.t("VG8+dAl4dA==", "UT7PlceU");
        x1.a.f18668c = (int) (((double) (getResources().getDisplayMetrics().density * 4.0f)) + 0.5d);
        x1.a.f18667b = 1;
        registerActivityLifecycleCallbacks(c.f4806a);
        o oVar = new o();
        ArrayList<c.a> arrayList = c.f4807b;
        if (arrayList.contains(oVar)) {
            return;
        }
        arrayList.add(oVar);
    }
}
