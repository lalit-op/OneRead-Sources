package alldocumentreader.office.viewer.filereader.main;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.pages.FaqActivity;
import alldocumentreader.office.viewer.filereader.pages.FileListActivity;
import alldocumentreader.office.viewer.filereader.pages.FileSearchActivity;
import alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity;
import alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog;
import alldocumentreader.office.viewer.filereader.pages.dialog.r;
import alldocumentreader.office.viewer.filereader.test.TestFileUploadActivity;
import alldocumentreader.office.viewer.filereader.utils.debug.DebugActivity;
import alldocumentreader.office.viewer.filereader.utils.debug.DebugBusinessActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import com.my.target.h7;
import com.my.target.p7;
import com.my.target.r3;
import java.io.File;
import lib.zj.pdfeditor.SearchTask;
import net.lingala.zip4j.exception.ZipException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f485b;

    public /* synthetic */ l(Object obj, int i10) {
        this.f484a = i10;
        this.f485b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long j10;
        AppCompatEditText appCompatEditText;
        AppCompatEditText appCompatEditText2;
        Editable text;
        String string;
        String string2;
        com.drojian.pdfscanner.baselib.utils.d.a aVar = com.drojian.pdfscanner.baselib.utils.d.f5680b;
        int i10 = this.f484a;
        String str = "";
        int i11 = 1;
        Object obj = this.f485b;
        switch (i10) {
            case 0:
                n nVar = (n) obj;
                kotlin.jvm.internal.f.f(nVar, fd.b.t("BmgHc0Ew", "0lfauIgv"));
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("AWV0", "MZI0Jt6V"), fd.b.t("HGU+dAJuBXNvZitxDGNdaTlr", "xhoJkb7J"));
                androidx.fragment.app.e eVarA = nVar.A();
                if (eVarA == null) {
                    return;
                }
                alldocumentreader.office.viewer.filereader.data.b bVarA = alldocumentreader.office.viewer.filereader.data.b.x.a(eVarA);
                bVarA.f399v = Boolean.TRUE;
                com.drojian.pdfscanner.baselib.utils.d.e(aVar.a(bVarA.f380a), alldocumentreader.office.viewer.filereader.data.b.f376a0, true);
                nVar.y0();
                FaqActivity.f520q.getClass();
                FaqActivity.a.a(eVarA, 3, false);
                return;
            case 1:
                FaqActivity faqActivity = (FaqActivity) obj;
                FaqActivity.a aVar2 = FaqActivity.f520q;
                kotlin.jvm.internal.f.f(faqActivity, fd.b.t("H2g/cxMw", "u3kV7rQl"));
                faqActivity.onBackPressed();
                return;
            case 2:
                FileListActivity fileListActivity = (FileListActivity) obj;
                FileListActivity.a aVar3 = FileListActivity.O;
                kotlin.jvm.internal.f.f(fileListActivity, fd.b.t("I2g/c3Yw", "KdWVRbZ9"));
                FileSearchActivity.a aVar4 = FileSearchActivity.f563w;
                int i12 = fileListActivity.f560z;
                aVar4.getClass();
                FileSearchActivity.a.a(fileListActivity, i12);
                a.m.D(fileListActivity.f560z, 5, new e0.d());
                return;
            case 3:
                RecycleBinActivity recycleBinActivity = (RecycleBinActivity) obj;
                int i13 = RecycleBinActivity.f588z;
                kotlin.jvm.internal.f.f(recycleBinActivity, fd.b.t("BmgHc0Ew", "1ixRVAa5"));
                recycleBinActivity.onBackPressed();
                return;
            case 4:
                FileMoreBottomDialog fileMoreBottomDialog = (FileMoreBottomDialog) obj;
                int i14 = FileMoreBottomDialog.f635n;
                kotlin.jvm.internal.f.f(fileMoreBottomDialog, fd.b.t("EGgkc0Aw", "FpEJkX42"));
                fileMoreBottomDialog.f638m.a(fileMoreBottomDialog.f637l);
                fileMoreBottomDialog.dismiss();
                return;
            case 5:
                alldocumentreader.office.viewer.filereader.pages.dialog.k kVar = (alldocumentreader.office.viewer.filereader.pages.dialog.k) obj;
                int i15 = alldocumentreader.office.viewer.filereader.pages.dialog.k.r0;
                kotlin.jvm.internal.f.f(kVar, fd.b.t("BmgHc0Ew", "LQmWa5v7"));
                kVar.u0();
                return;
            case 6:
                r rVar = (r) obj;
                int i16 = r.f693v0;
                kotlin.jvm.internal.f.f(rVar, fd.b.t("BWg9c1Mw", "leqTwUH6"));
                AppCompatEditText appCompatEditText3 = rVar.f694l0;
                if (appCompatEditText3 != null) {
                    appCompatEditText3.setText("");
                    return;
                }
                return;
            case 7:
                alldocumentreader.office.viewer.filereader.permission.b bVar = (alldocumentreader.office.viewer.filereader.permission.b) obj;
                int i17 = alldocumentreader.office.viewer.filereader.permission.b.f916m;
                kotlin.jvm.internal.f.f(bVar, fd.b.t("BmgHc0Ew", "eyDk0XM4"));
                a.m.f21c = true;
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("Lm5VchNvDCABMGpwNnJcaSlzHm8eXzE=", "pqO1zhXx"), fd.b.t("AmUcbQxzKWk/bklfYjA3YV9sXXccYyFpDGs=", "oxaP2m0e"));
                bVar.f918l.a();
                bVar.dismiss();
                return;
            case 8:
                l.b bVar2 = (l.b) obj;
                int i18 = l.b.f13673o;
                kotlin.jvm.internal.f.f(bVar2, fd.b.t("BmgHc0Ew", "sGn5kan2"));
                String str2 = fd.b.t("E3MFXwtvLnI1YRRsKl8LbFpjWV8=", "Wwiwyn08") + bVar2.f13675l;
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("G3QLbSxk", "rct0rpJO", str2, "LW48dQ1yNCBAbz11cA==", "NWxYUX6D", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), str2);
                bVar2.f13676m.e(bVar2.f13674k);
                bVar2.f13677n = true;
                bVar2.dismiss();
                return;
            case 9:
                TestFileUploadActivity testFileUploadActivity = (TestFileUploadActivity) obj;
                int i19 = TestFileUploadActivity.f955b;
                kotlin.jvm.internal.f.f(testFileUploadActivity, fd.b.t("BmgHc0Ew", "SCV76qWQ"));
                File file = new File(fd.b.t("S3M5bxZhKmUfZSB1OGE+ZQIvZi8GbwRuLW8FZG4zBzFSNHUwXTZ8OAQ5fTkLdDplU250", "jUZ4AdAX"));
                String strA = p6.a.a(testFileUploadActivity);
                Log.e(fd.b.t("DGgpbAxkJXNo", "wmmwuK1A"), fd.b.t("TipnKk4qZyoaKmcqfipgKkwq", "GyEwYEdP") + file.exists() + fd.b.t("Ry0ZLS0=", "1qj49iec") + strA);
                ((AppCompatTextView) testFileUploadActivity.I(R.id.tv_file_path)).setText(strA);
                String strT = fd.b.t("S3M5bxZhKmUfZSB1OGE+ZQIvZi8GbwRuK28FZBczbDFSNHUwXTZ8OAQ5fTkLdDplU250", "uZCQGd83");
                Context applicationContext = testFileUploadActivity.getApplicationContext();
                kotlin.jvm.internal.f.e(applicationContext, fd.b.t("E3AebAxjO3Q5bxZDPG4cZUt0", "ruSfiSaP"));
                String strA2 = p6.a.a(applicationContext);
                File file2 = new File(strT);
                String strE = alldocumentreader.office.viewer.filereader.utils.d.e(a.a.h(file2.getParent()), File.separator, "unzip");
                new File(strE).mkdir();
                zh.a aVar5 = new zh.a(file2);
                try {
                    if (aVar5.m()) {
                        char[] charArray = strA2.toCharArray();
                        kotlin.jvm.internal.f.e(charArray, "this as java.lang.String).toCharArray()");
                        aVar5.f19970e = charArray;
                    }
                    aVar5.b(strE);
                    Log.e("hhdlhdhsh", "成功");
                    return;
                } catch (ZipException e4) {
                    Log.e("hhdlhdhsh", "失败：" + e4.getMessage());
                    return;
                }
            case 10:
                DebugActivity debugActivity = (DebugActivity) obj;
                int i20 = DebugActivity.f959c;
                kotlin.jvm.internal.f.f(debugActivity, fd.b.t("Q2ghc10w", "jv7HyyUi"));
                fd.b.t("EW8AdAB4dA==", "S1rwDHdf");
                debugActivity.startActivity(new Intent(debugActivity, (Class<?>) TestFileUploadActivity.class));
                return;
            case 11:
                DebugBusinessActivity debugBusinessActivity = (DebugBusinessActivity) obj;
                int i21 = DebugBusinessActivity.f960k;
                kotlin.jvm.internal.f.f(debugBusinessActivity, fd.b.t("BmgHc0Ew", "JVd6xS0B"));
                AppCompatEditText appCompatEditText4 = debugBusinessActivity.f966i;
                try {
                    j10 = Long.parseLong(String.valueOf(appCompatEditText4 != null ? appCompatEditText4.getText() : null));
                    break;
                } catch (Throwable unused) {
                    j10 = 200;
                }
                com.drojian.pdfscanner.baselib.utils.d.g(aVar.a(alldocumentreader.office.viewer.filereader.utils.debug.j.f998e.a(debugBusinessActivity).f1007a), alldocumentreader.office.viewer.filereader.utils.debug.j.f1004k, j10);
                Toast.makeText(debugBusinessActivity, fd.b.t("IWUaIDZ1OWM1cwsgIQ==", "csB0D8jP"), 0).show();
                return;
            case 12:
                s.b bVar3 = (s.b) obj;
                int i22 = s.b.f15902v0;
                kotlin.jvm.internal.f.f(bVar3, fd.b.t("EGgkc0Aw", "dRMxd3Q1"));
                AppCompatEditText appCompatEditText5 = bVar3.f15903l0;
                if (appCompatEditText5 != null && (text = appCompatEditText5.getText()) != null && (string = text.toString()) != null && (string2 = kotlin.text.j.p0(string).toString()) != null) {
                    str = string2;
                }
                if (str.length() > 0) {
                    try {
                        int i23 = str.length() > 6 ? com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER : Integer.parseInt(str);
                        if (i23 > bVar3.q0) {
                            androidx.fragment.app.e eVarA2 = bVar3.A();
                            if (eVarA2 != null && (appCompatEditText2 = bVar3.f15903l0) != null) {
                                try {
                                    appCompatEditText2.postDelayed(new h.l(appCompatEditText2, eVarA2, i11), 120L);
                                } catch (Exception e10) {
                                    e10.printStackTrace();
                                }
                                break;
                            }
                            View view2 = bVar3.f15905n0;
                            if (view2 != null) {
                                view2.setVisibility(0);
                            }
                            AppCompatTextView appCompatTextView = bVar3.f15906o0;
                            if (appCompatTextView != null) {
                                appCompatTextView.setText(bVar3.M(R.string.total_pages_are, String.valueOf(bVar3.q0)));
                            }
                            s.b.InterfaceC0192b interfaceC0192b = bVar3.r0;
                            if (interfaceC0192b != null) {
                                interfaceC0192b.i();
                                return;
                            }
                            return;
                        }
                        s.b.InterfaceC0192b interfaceC0192b2 = bVar3.r0;
                        if (interfaceC0192b2 != null) {
                            interfaceC0192b2.d(i23);
                        }
                        androidx.fragment.app.e eVarA3 = bVar3.A();
                        if (eVarA3 != null && (appCompatEditText = bVar3.f15903l0) != null) {
                            IBinder windowToken = appCompatEditText.getWindowToken();
                            kotlin.jvm.internal.f.e(windowToken, fd.b.t("DXRjdw1uKW9HVCJrMW4=", "Zb6t2Tcr"));
                            try {
                                Object systemService = eVarA3.getSystemService("input_method");
                                if (systemService == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                                }
                                ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 2);
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                        }
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                    th3.printStackTrace();
                }
                AppCompatEditText appCompatEditText6 = bVar3.f15903l0;
                if (appCompatEditText6 != null) {
                    appCompatEditText6.setText((CharSequence) null);
                }
                bVar3.u0();
                return;
            case 13:
                s.j jVar = (s.j) obj;
                int i24 = s.j.f15924o0;
                kotlin.jvm.internal.f.f(jVar, fd.b.t("Rmhac1Uw", "kv23qMIM"));
                jVar.u0();
                return;
            case 14:
                s.l lVar = (s.l) obj;
                int i25 = s.l.C;
                kotlin.jvm.internal.f.f(lVar, fd.b.t("EGgkc0Aw", "VzBcusG3"));
                lVar.f15936q.f(lVar.f15935p);
                lVar.l();
                lVar.dismiss();
                return;
            case 15:
                PDFPreviewActivity pDFPreviewActivity = (PDFPreviewActivity) obj;
                pDFPreviewActivity.f1257l0 = false;
                pDFPreviewActivity.f1259m0 = false;
                PDFPreviewActivity.r.f1307b = false;
                pDFPreviewActivity.f1253j0 = false;
                SearchTask searchTask = pDFPreviewActivity.f1251i0;
                if (searchTask != null) {
                    searchTask.h();
                }
                pDFPreviewActivity.g0(true);
                Runnable runnable = pDFPreviewActivity.f1266p1;
                if (runnable != null) {
                    pDFPreviewActivity.f1267q.removeCallbacks(runnable);
                    pDFPreviewActivity.f1266p1 = null;
                }
                if (TextUtils.isEmpty(pDFPreviewActivity.f1241d0.getText().toString())) {
                    return;
                }
                pDFPreviewActivity.f1255k0 = 0L;
                pDFPreviewActivity.f1241d0.setText("");
                return;
            case 16:
                ((h7) obj).a(view);
                return;
            case 17:
                ((p7) obj).a(view);
                return;
            default:
                ((r3) obj).a(view);
                return;
        }
    }
}
