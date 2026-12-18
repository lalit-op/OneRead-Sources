package v;

import a.i;
import a.m;
import alldocumentreader.office.viewer.filereader.pages.FileListActivity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import com.drojian.pdfedit.relation.ui.base.PdfSdPermissionActivity;
import java.util.Locale;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends PdfSdPermissionActivity {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f16797l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Context f16798m;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f16793h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f16794i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f16795j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f16796k = fd.b.t("AnIibTt0NHBVXyJ0PGVy", "F3OcrxTV");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f16799n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f16800o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f16801p = false;

    static {
        fd.b.t("JmE+ZSVjOWlGaTl5", "ktVxC4B6");
    }

    public static void P(Context context) {
        if (context != null) {
            int i10 = Build.VERSION.SDK_INT;
            Configuration configuration = context.getResources().getConfiguration();
            if (i10 >= 24) {
                configuration.getLocales().get(0);
            } else {
                Locale locale = configuration.locale;
            }
        }
    }

    public abstract void Q();

    public abstract void R();

    public abstract void S();

    public final void T() {
        if (fd.b.t("AnIibTt0NHBVXyJ1IHMjZANfN3Bw", "EFkC1Yzo").equals(this.f16796k)) {
            FileListActivity.O.getClass();
            fd.b.t("B28jdAF4dA==", "PrfW2JxW");
            FileListActivity.a.a(this, 1, false);
        }
    }

    public final void U() {
        if (this.f16797l) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j10) {
                jCurrentTimeMillis = 1 + j10;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            this.f16799n = jCurrentTimeMillis;
            a0.a.v(fd.b.t("EGkgZURzOWFCdA==", "GbjkCijp"));
        }
    }

    @Override // com.drojian.pdfedit.relation.ui.base.PdfSdPermissionActivity, b0.g, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        this.f16798m = context;
        super.attachBaseContext(context);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!fd.b.t("UXI4bSVtMGlu", "177WzQyu").equals(this.f16795j)) {
            r6.c.a aVar = r6.c.f15755h;
            if (aVar.a().i(this)) {
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("MGRz", "xVQcm6MH"), i.j("E2QxZhBsNl8jaBd3DHEdaXQ=", "145jZTXe", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"));
                aVar.a().j(this);
            }
        }
        T();
        super.onBackPressed();
    }

    @Override // b0.g, androidx.fragment.app.e, androidx.activity.ComponentActivity, d4.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        super.onCreate(bundle);
        this.f16795j = getIntent().getStringExtra(fd.b.t("IXI6bRJwEGdVXz55cA==", "hmGUMqG4"));
        m.z0(false, this);
        R();
        Q();
        S();
        if (alldocumentreader.office.viewer.filereader.data.a.f373f) {
            return;
        }
        alldocumentreader.office.viewer.filereader.data.a.f373f = true;
        String strT = fd.b.t("EW8cZQ==", "0SUuH6Hi");
        String strT2 = fd.b.t("FGkCZTp2M2UnXw==", "AaFoyaY7");
        if (alldocumentreader.office.viewer.filereader.data.a.f371c) {
            str = "CmV3";
            str2 = "zLBCmBkj";
        } else {
            str = "HWxk";
            str2 = "HXI05ae5";
        }
        String strConcat = strT2.concat(fd.b.t(str, str2));
        fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
        f.f(strConcat, fd.b.t("G3QLbSxk", "LJW00fLs"));
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT, strConcat);
    }

    @Override // b0.g, androidx.fragment.app.e, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        int i10 = 0;
        fd.b.f11340n = false;
        String strT = fd.b.t("SXIjdj5ldw==", "jq9FWbTv");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(fd.b.t("Emkodzt0JG1VXz1kMl8=", "8rjPFDgW"));
        long j10 = this.f16800o / ((long) 1000);
        if (j10 >= 30) {
            if (j10 <= 60) {
                i10 = 1;
            } else {
                long j11 = 60;
                long j12 = j10 % j11;
                long j13 = j10 / j11;
                if (j12 != 0) {
                    j13++;
                }
                i10 = (int) j13;
            }
        }
        sb2.append(i10);
        String string = sb2.toString();
        fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
        f.f(string, fd.b.t("G3QLbSxk", "LJW00fLs"));
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT, string);
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f16793h) {
            l.c.f13678s.a(this).b();
            this.f16793h = false;
        }
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // b0.g, androidx.fragment.app.e, android.app.Activity
    public void onStart() {
        super.onStart();
        U();
    }

    @Override // b0.g, androidx.fragment.app.e, android.app.Activity
    public void onStop() {
        super.onStop();
        if (this.f16797l) {
            long j10 = this.f16800o;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j11) {
                jCurrentTimeMillis = 1 + j11;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            this.f16800o = (jCurrentTimeMillis - this.f16799n) + j10;
            a0.a.v(fd.b.t("M2k3ZRZwMXVDZWYgJ29FYTYgBGgfdxZUL20OIHsg", "rDGZ6Psq") + this.f16800o);
        }
    }
}
