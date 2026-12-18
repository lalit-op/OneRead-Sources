package alldocumentreader.office.viewer.filereader.main;

import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import alldocumentreader.office.viewer.filereader.pages.AllFeedbackActivity;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.drojian.pdfscanner.baselib.data.LanCode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public final class n extends m0.c implements alldocumentreader.office.viewer.filereader.main.setting.b.a {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final /* synthetic */ int f489m0 = 0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public AppCompatTextView f490g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public AppCompatTextView f491h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public AppCompatImageView f492i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public AppCompatTextView f493j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public AppCompatTextView f494k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final LinkedHashMap f495l0 = new LinkedHashMap();

    public static final class a {
        public static void a(Activity activity, int i10) {
            kotlin.jvm.internal.f.f(activity, fd.b.t("BWM5aRJpOXk=", "BiieOczJ"));
            String strT = fd.b.t("E2wCcgBhPmUiZh1lN2IJY1hAVW0iaSEuM29t", "PMUjOC07");
            String str = activity.getApplicationInfo().packageName + fd.b.t("ZnAKbxVpFmVy", "qJHxcrMi");
            ArrayList<String> arrayListR = fd.b.r(activity.getString(R.string.reason1), activity.getString(R.string.reason2), activity.getString(R.string.docx_file_open_failed), activity.getString(R.string.all_reader1_display_error_gpt), activity.getString(R.string.something_else));
            k.a.d.a(activity);
            boolean zB = k.a.b(activity);
            AllFeedbackActivity.G.getClass();
            fd.b.t("BWM5aRJpOXk=", "VLKhUQAZ");
            fd.b.t("FGULZAdhOWsVbRlpbA==", "DQP0yGK4");
            kotlin.jvm.internal.f.f(str, fd.b.t("FHIidg1kKHJxdTloO3IjdHk=", "ZXJmYNit"));
            fd.b.t("FmUscwtuAWlDdA==", "IZNQpGIQ");
            Intent intent = new Intent(activity, (Class<?>) AllFeedbackActivity.class);
            intent.putExtra(fd.b.t("AXMSZmU=", "huCznXlO"), strT);
            intent.putExtra(fd.b.t("AXMScGE=", "WWWikgdM"), str);
            intent.putStringArrayListExtra(fd.b.t("F3MCX3I=", "Jqw3siSk"), arrayListR);
            intent.putExtra(fd.b.t("F3MxZnI=", "reESQuMf"), i10);
            intent.putExtra(fd.b.t("AWISZmQ=", "m6glTOjj"), zB);
            intent.putExtra(fd.b.t("F2kxZghwcw==", "AfnhLBL5"), 4);
            intent.putExtra(fd.b.t("JmkockRj", "WVCw73Mh"), 0);
            activity.startActivityForResult(intent, 3245);
        }
    }

    @Override // m0.e
    public final void G() {
        if (a.m.f23f && (A() instanceof MainActivity)) {
            androidx.fragment.app.e eVarA = A();
            if (eVarA == null) {
                throw new NullPointerException(fd.b.t("CnUhbERjLG5ebzkgNmVqYwdzIiA2b1NuNW5mbgZsCSAQeT1lRGEhbFRvLnU5ZSR0FGU3ZCdyXW88ZiJjFi4TaQF3KHJKZiRsVXIoYTBlOC4rYT9uA2MHaSxpP3k=", "PT6tZKse"));
            }
            ((MainActivity) eVarA).S();
        }
    }

    @Override // m0.c, androidx.fragment.app.Fragment
    public final /* synthetic */ void T() {
        super.T();
        r0();
    }

    @Override // m0.e
    public final void g() {
    }

    @Override // alldocumentreader.office.viewer.filereader.main.setting.b.a
    public final void q(int i10) {
        Resources resources;
        int i11;
        AppCompatTextView appCompatTextView = this.f490g0;
        if (appCompatTextView == null) {
            return;
        }
        if (i10 == 1) {
            Context contextK = K();
            kotlin.jvm.internal.f.c(contextK);
            resources = contextK.getResources();
            i11 = R.string.mode_light;
        } else if (i10 != 2) {
            Context contextK2 = K();
            kotlin.jvm.internal.f.c(contextK2);
            resources = contextK2.getResources();
            i11 = R.string.system_default;
        } else {
            Context contextK3 = K();
            kotlin.jvm.internal.f.c(contextK3);
            resources = contextK3.getResources();
            i11 = R.string.mode_dark;
        }
        appCompatTextView.setText(resources.getString(i11));
    }

    @Override // m0.c
    public final void r0() {
        this.f495l0.clear();
    }

    @Override // m0.c
    public final int t0() {
        return R.layout.fragment_settings;
    }

    @Override // m0.c
    public final void u0(androidx.fragment.app.e eVar) {
        AppCompatImageView appCompatImageView;
        int i10;
        fd.b.t("EW8AdAB4dA==", "BiutT0s4");
        androidx.fragment.app.e eVarA = A();
        if (eVarA != null) {
            m0.e.a.f(this, eVarA);
        }
        LoadFileRepo.a aVar = LoadFileRepo.f404m;
        androidx.fragment.app.e eVarA2 = A();
        if (eVarA2 == null) {
            throw new NullPointerException(fd.b.t("HHUCbEVjO24+bwwgMWVIY1JzRiA3b21uDG5AbjhsWiAGeR5lRWE2bDRvG3U+ZQZ0QWVTZCZyY28FZgRjKC5AaRd3C3JLZjNsNXIdYTdlGi5+YVtuAmM5aRVpGXk=", "cmM6M0FT"));
        }
        if (kotlin.jvm.internal.f.a(aVar.a((MainActivity) eVarA2).f409k, Boolean.FALSE) && (A() instanceof MainActivity)) {
            androidx.fragment.app.e eVarA3 = A();
            if (eVarA3 == null) {
                throw new NullPointerException(fd.b.t("CnUhbERjLG5ebzkgNmVqYwdzIiA2b1NuHG5Zbi1sXSAQeT1lRGEhbFRvLnU5ZSR0FGU3ZCdyXW8VZh1jPS5HaQF3KHJKZiRsVXIoYTBlOC4rYT9uA2MHaQVpAHk=", "Anf2stX1"));
            }
            ((MainActivity) eVarA3).S();
        }
        if (!a0.b.n(eVar)) {
            if (l.c.f13678s.a(eVar).o()) {
                appCompatImageView = this.f492i0;
                if (appCompatImageView == null) {
                    return;
                }
            } else {
                appCompatImageView = this.f492i0;
                if (appCompatImageView == null) {
                    return;
                } else {
                    i10 = 0;
                }
            }
            appCompatImageView.setVisibility(i10);
        }
        appCompatImageView = this.f492i0;
        if (appCompatImageView == null) {
            return;
        }
        i10 = 8;
        appCompatImageView.setVisibility(i10);
    }

    @Override // m0.c
    public final void v0(androidx.fragment.app.e eVar) {
        fd.b.t("Im8KdC54dA==", "mqAdKMWd");
    }

    @Override // m0.c
    public final void w0(androidx.fragment.app.e eVar) {
        int i10;
        fd.b.t("B28jdAF4dA==", "M4QOzhjQ");
        final int i11 = 0;
        s0(R.id.cl_share_app).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.main.j

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f481b;

            {
                this.f481b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = i11;
                n nVar = this.f481b;
                switch (i12) {
                    case 0:
                        kotlin.jvm.internal.f.f(nVar, fd.b.t("BmgHc0Ew", "xTsW3gat"));
                        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("F2V0", "yBEI6Fri"), fd.b.t("AWUadAxuPXMPcxBhIWUJcENfUWwqY2s=", "zcjQSrWa"));
                        try {
                            androidx.fragment.app.e eVarA = nVar.A();
                            if (eVarA != null) {
                                String strM = nVar.M(R.string.all_documents_reader_share_text, nVar.L(R.string.one_read), fd.b.t("DHQ5cBc6Yi9DdGNzPW06bANoM2EudBsuAnRWL0ZBAGoddQ==", "o8FDn23J"));
                                kotlin.jvm.internal.f.e(strM, fd.b.t("A2U5UxByJG5XKB8uJ3Q4aQhneGEubCxkkoD+cD5hLWEnbyNzEGEjdB5BHVALRxpfM1IaKQ==", "pUXTpXzY"));
                                alldocumentreader.office.viewer.filereader.utils.o.q(eVarA, strM);
                            }
                            androidx.fragment.app.e eVarA2 = nVar.A();
                            if (eVarA2 != null) {
                                l.c.f13678s.a(eVarA2).c();
                            }
                        } catch (Exception e4) {
                            fd.b.P(fd.b.t("AWYdYQ==", "1113YiSL"), e4);
                        }
                        break;
                    default:
                        kotlin.jvm.internal.f.f(nVar, fd.b.t("EGgkc0Aw", "ebGXQxBh"));
                        fd.b.t("CGk+dAFuKHI=", "AZOmmldG");
                        alldocumentreader.office.viewer.filereader.main.setting.b bVar = new alldocumentreader.office.viewer.filereader.main.setting.b();
                        bVar.f504l0 = nVar;
                        androidx.fragment.app.j jVarJ = nVar.J();
                        kotlin.jvm.internal.f.e(jVarJ, fd.b.t("B2gkbABGP2FXbShuIE0rbgdnM3I=", "KxNmeBu2"));
                        bVar.y0(jVarJ);
                        break;
                }
            }
        });
        s0(R.id.cl_file_manage).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.main.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f483b;

            {
                this.f483b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = i11;
                n nVar = this.f483b;
                switch (i12) {
                    case 0:
                        kotlin.jvm.internal.f.f(nVar, fd.b.t("EGgkc0Aw", "Cku3rQ1y"));
                        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("F2V0", "6FiT6OGh"), fd.b.t("B2UBdAZuU3NvZiNsNm1QbjtnEnIvY1ppJWs=", "7Gtuo4xw"));
                        if (nVar.A() instanceof MainActivity) {
                            androidx.fragment.app.e eVarA = nVar.A();
                            if (eVarA == null) {
                                throw new NullPointerException(fd.b.t("HHUCbEVjO24+bwwgMWVIY1JzRiA3b21uKG5Xbh9sOiAGeR5lRWE2bDRvG3U+ZQZ0QWVTZCZyY28hZhNjDy4gaRd3C3JLZjNsNXIdYTdlGi5+YVtuAmM5aTFpDnk=", "GzjVrV5T"));
                            }
                            ((MainActivity) eVarA).W();
                            return;
                        }
                        return;
                    default:
                        kotlin.jvm.internal.f.f(nVar, fd.b.t("EGgkc0Aw", "RDJZyTgC"));
                        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("AWV0", "eHjb55FE"), fd.b.t("AWUadAxuPXMPZh1lN2IJY1hfUWwqY2s=", "ewFH02J7"));
                        androidx.fragment.app.e eVarA2 = nVar.A();
                        if (eVarA2 == null) {
                            return;
                        }
                        int i13 = n.f489m0;
                        n.a.a(eVarA2, 2);
                        return;
                }
            }
        });
        AppCompatImageView appCompatImageView = (AppCompatImageView) s0(R.id.switch_screen);
        androidx.fragment.app.e eVarA = A();
        if (eVarA != null) {
            alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
            fd.b.t("E2N0", "i2IM03FZ");
            appCompatImageView.setImageResource(aVar.a(eVarA).g() ? R.drawable.ic_switch_open : R.drawable.ic_switch_close);
        }
        appCompatImageView.setOnClickListener(new a.f(this, 3));
        final int i12 = 1;
        s0(R.id.cl_language_options).setOnClickListener(new a.g(this, i12));
        s0(R.id.cl_apptheme_options).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.main.j

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f481b;

            {
                this.f481b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i13 = i12;
                n nVar = this.f481b;
                switch (i13) {
                    case 0:
                        kotlin.jvm.internal.f.f(nVar, fd.b.t("BmgHc0Ew", "xTsW3gat"));
                        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("F2V0", "yBEI6Fri"), fd.b.t("AWUadAxuPXMPcxBhIWUJcENfUWwqY2s=", "zcjQSrWa"));
                        try {
                            androidx.fragment.app.e eVarA2 = nVar.A();
                            if (eVarA2 != null) {
                                String strM = nVar.M(R.string.all_documents_reader_share_text, nVar.L(R.string.one_read), fd.b.t("DHQ5cBc6Yi9DdGNzPW06bANoM2EudBsuAnRWL0ZBAGoddQ==", "o8FDn23J"));
                                kotlin.jvm.internal.f.e(strM, fd.b.t("A2U5UxByJG5XKB8uJ3Q4aQhneGEubCxkkoD+cD5hLWEnbyNzEGEjdB5BHVALRxpfM1IaKQ==", "pUXTpXzY"));
                                alldocumentreader.office.viewer.filereader.utils.o.q(eVarA2, strM);
                            }
                            androidx.fragment.app.e eVarA3 = nVar.A();
                            if (eVarA3 != null) {
                                l.c.f13678s.a(eVarA3).c();
                            }
                        } catch (Exception e4) {
                            fd.b.P(fd.b.t("AWYdYQ==", "1113YiSL"), e4);
                        }
                        break;
                    default:
                        kotlin.jvm.internal.f.f(nVar, fd.b.t("EGgkc0Aw", "ebGXQxBh"));
                        fd.b.t("CGk+dAFuKHI=", "AZOmmldG");
                        alldocumentreader.office.viewer.filereader.main.setting.b bVar = new alldocumentreader.office.viewer.filereader.main.setting.b();
                        bVar.f504l0 = nVar;
                        androidx.fragment.app.j jVarJ = nVar.J();
                        kotlin.jvm.internal.f.e(jVarJ, fd.b.t("B2gkbABGP2FXbShuIE0rbgdnM3I=", "KxNmeBu2"));
                        bVar.y0(jVarJ);
                        break;
                }
            }
        });
        this.f494k0 = (AppCompatTextView) s0(R.id.tv_faq_new_tag);
        s0(R.id.cl_faq).setOnClickListener(new l(this, i11));
        this.f493j0 = (AppCompatTextView) s0(R.id.tv_feature_new_tag);
        s0(R.id.cl_request).setOnClickListener(new f(this, i12));
        s0(R.id.cl_feedback).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.main.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f483b;

            {
                this.f483b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i13 = i12;
                n nVar = this.f483b;
                switch (i13) {
                    case 0:
                        kotlin.jvm.internal.f.f(nVar, fd.b.t("EGgkc0Aw", "Cku3rQ1y"));
                        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("F2V0", "6FiT6OGh"), fd.b.t("B2UBdAZuU3NvZiNsNm1QbjtnEnIvY1ppJWs=", "7Gtuo4xw"));
                        if (nVar.A() instanceof MainActivity) {
                            androidx.fragment.app.e eVarA2 = nVar.A();
                            if (eVarA2 == null) {
                                throw new NullPointerException(fd.b.t("HHUCbEVjO24+bwwgMWVIY1JzRiA3b21uKG5Xbh9sOiAGeR5lRWE2bDRvG3U+ZQZ0QWVTZCZyY28hZhNjDy4gaRd3C3JLZjNsNXIdYTdlGi5+YVtuAmM5aTFpDnk=", "GzjVrV5T"));
                            }
                            ((MainActivity) eVarA2).W();
                            return;
                        }
                        return;
                    default:
                        kotlin.jvm.internal.f.f(nVar, fd.b.t("EGgkc0Aw", "RDJZyTgC"));
                        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("AWV0", "eHjb55FE"), fd.b.t("AWUadAxuPXMPZh1lN2IJY1hfUWwqY2s=", "ewFH02J7"));
                        androidx.fragment.app.e eVarA3 = nVar.A();
                        if (eVarA3 == null) {
                            return;
                        }
                        int i14 = n.f489m0;
                        n.a.a(eVarA3, 2);
                        return;
                }
            }
        });
        s0(R.id.cl_privacy_policy).setOnClickListener(new m(i11, this, eVar));
        s0(R.id.cl_version).setOnClickListener(new c(eVar, i12));
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) s0(R.id.iv_rate);
        this.f492i0 = appCompatImageView2;
        appCompatImageView2.setOnClickListener(new e(i12, this, eVar));
        this.f490g0 = (AppCompatTextView) s0(R.id.tv_apptheme_hint);
        AppCompatTextView appCompatTextView = (AppCompatTextView) s0(R.id.tv_language_hint);
        LanCode lanCodeL = a0.b.l(eVar);
        if (eVar.getApplicationContext() instanceof c8.a) {
            Context applicationContext = eVar.getApplicationContext();
            if (applicationContext == null) {
                throw new NullPointerException(fd.b.t("CnUhbERjLG5ebzkgNmVqYwdzIiA2b1NuA25CbhBsJiAQeT1lRGMibR5kP28+aStuSHAyZjFjEm4CZR0uB2E5ZQhpLy4mYT5lcXA9bD1jK3QPb24=", "2Y4wloeJ"));
            }
            if (!((c8.a) applicationContext).a().contains(lanCodeL)) {
                lanCodeL = LanCode.EN;
            }
        }
        appCompatTextView.setText(lanCodeL.getLocalName());
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) s0(R.id.tv_version);
        String str = "";
        fd.b.t("EW8AdAB4dA==", "o5HD9tZK");
        try {
            Properties properties = new Properties();
            properties.load(eVar.getAssets().open(fd.b.t("B28jZg1nY3BCbz1lJnQjZXM=", "G2op2neZ")));
            str = eVar.getPackageManager().getPackageInfo(eVar.getPackageName(), 0).versionName + (properties.containsKey(fd.b.t("BGUccwxvbg==", "EKViGBF5")) ? properties.getProperty(fd.b.t("BGUccwxvbg==", "MdyySd6a")) : "");
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        appCompatTextView2.setText(str);
        AppCompatTextView appCompatTextView3 = this.f490g0;
        if (appCompatTextView3 != null) {
            int iA = k.a.d.a(eVar).a();
            Resources resources = eVar.getResources();
            if (iA != 1) {
                i10 = iA != 2 ? R.string.system_default : R.string.mode_dark;
            } else {
                i10 = R.string.mode_light;
            }
            appCompatTextView3.setText(resources.getString(i10));
        }
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) s0(R.id.tv_request);
        this.f491h0 = appCompatTextView4;
        appCompatTextView4.post(new a.d(this, i12));
        y0();
    }

    public final void x0() {
        v6.a aVar = v6.a.f17007a;
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, fd.b.t("AWV0", "v5qy5ndb"), fd.b.t("AWUadAxuPXMPcxBvdw==", "Hf5delZp"));
        AppCompatImageView appCompatImageView = this.f492i0;
        if (appCompatImageView == null || appCompatImageView.getVisibility() != 0) {
            return;
        }
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, fd.b.t("AWV0", "fVIGnSkd"), fd.b.t("AWUadAxuPXMPchl0Nl8baFx3", "rcf3Hv0P"));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0045 A[PHI: r12
  0x0045: PHI (r12v1 java.lang.Boolean) = (r12v0 java.lang.Boolean), (r12v5 java.lang.Boolean) binds: [B:13:0x002e, B:16:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b0  */
    public final void y0() {
        boolean zBooleanValue;
        long longVersionCode;
        boolean z10;
        boolean z11;
        boolean zBooleanValue2;
        androidx.fragment.app.e eVarA = A();
        if (eVarA == null) {
            return;
        }
        alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
        long jB = aVar.a(eVarA).b();
        AppCompatTextView appCompatTextView = this.f493j0;
        com.drojian.pdfscanner.baselib.utils.d.a aVar2 = com.drojian.pdfscanner.baselib.utils.d.f5680b;
        if (appCompatTextView != null) {
            if (jB == 0 || jB >= 22) {
                z11 = false;
            } else {
                alldocumentreader.office.viewer.filereader.data.b bVarA = aVar.a(eVarA);
                Boolean boolValueOf = bVarA.t;
                if (boolValueOf != null) {
                    zBooleanValue2 = boolValueOf.booleanValue();
                } else {
                    boolValueOf = Boolean.valueOf(aVar2.a(bVarA.f380a).a(alldocumentreader.office.viewer.filereader.data.b.Y, false));
                    bVarA.t = boolValueOf;
                    if (boolValueOf != null) {
                        zBooleanValue2 = boolValueOf.booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                }
                if (zBooleanValue2) {
                    z11 = false;
                } else {
                    z11 = true;
                }
            }
            appCompatTextView.setVisibility(z11 ? 0 : 8);
        }
        AppCompatTextView appCompatTextView2 = this.f494k0;
        if (appCompatTextView2 == null) {
            return;
        }
        alldocumentreader.office.viewer.filereader.data.b bVarA2 = aVar.a(eVarA);
        Boolean bool = bVarA2.f399v;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Boolean boolValueOf2 = Boolean.valueOf(aVar2.a(bVarA2.f380a).a(alldocumentreader.office.viewer.filereader.data.b.f376a0, false));
            bVarA2.f399v = boolValueOf2;
            zBooleanValue = boolValueOf2 != null ? boolValueOf2.booleanValue() : false;
        }
        if (!zBooleanValue) {
            try {
                PackageInfo packageInfo = eVarA.getPackageManager().getPackageInfo(eVarA.getPackageName(), 0);
                longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
            } catch (Throwable th2) {
                th2.printStackTrace();
                longVersionCode = 0;
            }
            z10 = (jB == longVersionCode || jB == 0) ? false : true;
        }
        appCompatTextView2.setVisibility(z10 ? 0 : 8);
    }
}
