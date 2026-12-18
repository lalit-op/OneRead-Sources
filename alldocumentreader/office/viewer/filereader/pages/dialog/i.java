package alldocumentreader.office.viewer.filereader.pages.dialog;

import alldocumentreader.office.viewer.filereader.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.d.BaseSdPermissionActivity2;
import androidx.appcompat.widget.AppCompatTextView;
import com.drojian.pdfedit.relation.ui.base.PdfSdPermissionActivity;
import com.drojian.pdfscanner.baselib.data.LanCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes.dex */
public final class i extends f8.b {
    public static final /* synthetic */ int q0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public List<e0.d> f663l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public m f664m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f665n0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final LinkedHashMap f667p0 = new LinkedHashMap();

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final a8.d f666o0 = new a8.d();

    public static final class a {
        public static i a(ArrayList arrayList, m mVar) {
            fd.b.t("FGkCZShvPmU8TBFzdA==", "c5bMBfLO");
            kotlin.jvm.internal.f.f(mVar, fd.b.t("CGkJdCpuFHI=", "7cdzOqQ2"));
            i iVar = new i();
            iVar.f663l0 = arrayList;
            iVar.f664m0 = mVar;
            return iVar;
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f668a;

        static {
            int[] iArr = new int[LanCode.values().length];
            iArr[LanCode.DE.ordinal()] = 1;
            iArr[LanCode.MS.ordinal()] = 2;
            iArr[LanCode.ES.ordinal()] = 3;
            iArr[LanCode.IN.ordinal()] = 4;
            iArr[LanCode.FR.ordinal()] = 5;
            iArr[LanCode.TR.ordinal()] = 6;
            f668a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0092 A[PHI: r10
  0x0092: PHI (r10v5 android.app.Dialog) = (r10v3 android.app.Dialog), (r10v6 android.app.Dialog) binds: [B:33:0x0090, B:20:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void C0(i iVar, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, View view, View view2, Context context) {
        Dialog dialog;
        int i10 = iVar.f665n0;
        if (i10 == 0) {
            if (appCompatTextView != null) {
                String strL = iVar.L(R.string.all_reader1_move_to_recycle_bin);
                kotlin.jvm.internal.f.e(strL, fd.b.t("A2U5UxByJG5XKB8uJ3Q4aQhneGEubCxyhYDDZB9yfV8JbztlO3QiX0JlLnk3bC9fBGk4KQ==", "dEQngezL"));
                D0(context, appCompatTextView, strL);
                appCompatTextView.setVisibility(0);
                appCompatTextView.setEnabled(true);
                appCompatTextView.setAlpha(1.0f);
            }
            if (appCompatTextView2 != null) {
                String strL2 = iVar.L(R.string.delete);
                kotlin.jvm.internal.f.e(strL2, fd.b.t("A2U5UxByJG5XKB8uJ3Q4aQhneGQnbBZ0Eik=", "AsJEwDdJ"));
                D0(context, appCompatTextView2, strL2);
                appCompatTextView2.setVisibility(0);
                appCompatTextView2.setEnabled(true);
                appCompatTextView2.setAlpha(1.0f);
            }
            if (view != null) {
                view.setVisibility(8);
            }
            if (view2 != null) {
                view2.setVisibility(8);
            }
            Dialog dialog2 = iVar.f3693g0;
            if (dialog2 != null) {
                dialog2.setCanceledOnTouchOutside(true);
            }
            iVar.A0(true);
            return;
        }
        if (i10 == 1) {
            if (appCompatTextView != null) {
                appCompatTextView.setText("");
                appCompatTextView.setVisibility(0);
                appCompatTextView.setEnabled(false);
                appCompatTextView.setAlpha(1.0f);
            }
            if (appCompatTextView2 != null) {
                String strL3 = iVar.L(R.string.delete);
                kotlin.jvm.internal.f.e(strL3, fd.b.t("FWUaUxFyM243KCouIHQaaV1nHGQmbCh0USk=", "4w5b4hYc"));
                D0(context, appCompatTextView2, strL3);
                appCompatTextView2.setVisibility(0);
                appCompatTextView2.setEnabled(false);
                appCompatTextView2.setAlpha(0.5f);
            }
            if (view != null) {
                view.setVisibility(0);
            }
            if (view2 != null) {
                view2.setVisibility(8);
            }
            dialog = iVar.f3693g0;
            if (dialog != null) {
                dialog.setCanceledOnTouchOutside(false);
            }
        } else {
            if (i10 != 2) {
                return;
            }
            if (appCompatTextView != null) {
                String strL4 = iVar.L(R.string.all_reader1_move_to_recycle_bin);
                kotlin.jvm.internal.f.e(strL4, fd.b.t("JGUFUxxyXW5XKBguIHRDaTRnWWEcbGlypIDNZCNySV8ubwdlN3RbX0JlKXkwbFRfOGkZKQ==", "4NCqh4Kx"));
                D0(context, appCompatTextView, strL4);
                appCompatTextView.setVisibility(0);
                appCompatTextView.setEnabled(false);
                appCompatTextView.setAlpha(0.5f);
            }
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText("");
                appCompatTextView2.setVisibility(0);
                appCompatTextView2.setEnabled(false);
                appCompatTextView2.setAlpha(1.0f);
            }
            if (view != null) {
                view.setVisibility(8);
            }
            if (view2 != null) {
                view2.setVisibility(0);
            }
            dialog = iVar.f3693g0;
            if (dialog != null) {
                dialog.setCanceledOnTouchOutside(false);
            }
        }
        iVar.A0(false);
    }

    public static final void D0(Context context, AppCompatTextView appCompatTextView, String str) {
        Resources resources;
        int i10;
        switch (b.f668a[a0.b.l(context).ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                appCompatTextView.setText(str);
                resources = context.getResources();
                i10 = R.dimen.cm_sp_15;
                break;
            default:
                Locale locale = Locale.getDefault();
                kotlin.jvm.internal.f.e(locale, fd.b.t("A2U5RAFmLHVcdGUp", "FxeZOIW2"));
                String upperCase = str.toUpperCase(locale);
                kotlin.jvm.internal.f.e(upperCase, fd.b.t("EGgkc0RhPiBaYTthemwrbgEuBXQwaR1nfC4abwFwNmUWQyxzASghb1NhIWUp", "YkdIUnTF"));
                appCompatTextView.setText(upperCase);
                resources = context.getResources();
                i10 = R.dimen.cm_sp_18;
                break;
        }
        appCompatTextView.setTextSize(0, resources.getDimension(i10));
    }

    public final void A0(final boolean z10) {
        Dialog dialog = this.f3693g0;
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: alldocumentreader.office.viewer.filereader.pages.dialog.h
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                    return !z10 && i10 == 4;
                }
            });
        }
    }

    public final String B0(long j10) {
        Context contextK = K();
        if (contextK != null) {
            String strL = a0.b.m(contextK) ? a.m.L(contextK, j10) : a.m.U(contextK, j10);
            if (strL != null) {
                return strL;
            }
        }
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    public final void E0(androidx.fragment.app.i iVar) {
        kotlin.jvm.internal.f.f(iVar, fd.b.t("FHIPZwhlNHQdYRZhNGVy", "RqII0nX8"));
        this.f665n0 = 2;
        y0(iVar);
        System.currentTimeMillis();
        m mVar = this.f664m0;
        if (mVar != null) {
            List<e0.d> list = this.f663l0;
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            mVar.i(this, list);
        }
        List<e0.d> list2 = this.f663l0;
        boolean z10 = false;
        if (list2 != null) {
            if (list2.size() > 50) {
                z10 = true;
            } else {
                Iterator<T> it = list2.iterator();
                long j10 = 0;
                while (it.hasNext()) {
                    j10 += ((e0.d) it.next()).f10477h;
                }
                if (j10 > 209715200) {
                    z10 = true;
                }
            }
        }
        if (z10) {
            return;
        }
        u0();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    public final void F0(androidx.fragment.app.i iVar) {
        kotlin.jvm.internal.f.f(iVar, fd.b.t("AnIsZwllI3R9YSNhM2Vy", "tiwuvOIy"));
        boolean z10 = true;
        this.f665n0 = 1;
        y0(iVar);
        System.currentTimeMillis();
        m mVar = this.f664m0;
        if (mVar != null) {
            List<e0.d> list = this.f663l0;
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            mVar.m(this, list);
        }
        List<e0.d> list2 = this.f663l0;
        if (list2 == null) {
            z10 = false;
        } else if (list2.size() <= 50) {
            Iterator<T> it = list2.iterator();
            long j10 = 0;
            while (it.hasNext()) {
                j10 += ((e0.d) it.next()).f10477h;
            }
            if (j10 <= 209715200) {
                z10 = false;
            }
        }
        if (z10) {
            return;
        }
        u0();
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        this.f667p0.clear();
    }

    @Override // f8.b
    public final int w0() {
        return R.layout.dialog_file_recycle_confirm;
    }

    @Override // f8.b
    public final void x0(final androidx.fragment.app.e eVar, View view) {
        fd.b.t("AG8BdA==", "NX5o16Yk");
        fd.b.t("DW8GdB94dA==", "RjnhzY7M");
        final AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(R.id.tv_bt_positive);
        final AppCompatTextView appCompatTextView2 = (AppCompatTextView) view.findViewById(R.id.tv_bt_negative);
        final View viewFindViewById = view.findViewById(R.id.positive_loading_view);
        final View viewFindViewById2 = view.findViewById(R.id.negative_loading_view);
        C0(this, appCompatTextView, appCompatTextView2, viewFindViewById, viewFindViewById2, eVar);
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: alldocumentreader.office.viewer.filereader.pages.dialog.f
                /* JADX WARN: Code duplicated, block: B:12:0x007d  */
                /* JADX WARN: Code duplicated, block: B:41:0x00dd  */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    Pair pair;
                    boolean z10;
                    AppCompatTextView appCompatTextView3 = appCompatTextView;
                    AppCompatTextView appCompatTextView4 = appCompatTextView2;
                    View view3 = viewFindViewById;
                    View view4 = viewFindViewById2;
                    String strT = fd.b.t("BmgHc0Ew", "xwIT80Xg");
                    i iVar = this.f652a;
                    kotlin.jvm.internal.f.f(iVar, strT);
                    String strT2 = fd.b.t("VmMBbhFlInQ=", "sBvKSK4u");
                    Context context = eVar;
                    kotlin.jvm.internal.f.f(context, strT2);
                    String strT3 = fd.b.t("AmkhZTtkKGxVdChfNmkkXwVsP2Nr", "6hn4jj6r");
                    fd.b.t("G3QLbSxk", "0lx9qZJL");
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.i.j("AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT3);
                    List<e0.d> list = iVar.f663l0;
                    long j10 = 0;
                    if (list == null) {
                        pair = null;
                    } else {
                        Iterator<T> it = list.iterator();
                        long j11 = 0;
                        while (it.hasNext()) {
                            j11 += ((e0.d) it.next()).f10477h;
                        }
                        iVar.f666o0.getClass();
                        long jA = a8.d.a();
                        if (jA < j11) {
                            pair = new Pair(iVar.B0(jA), iVar.B0(j11));
                        } else {
                            pair = null;
                        }
                    }
                    if (pair != null) {
                        m mVar = iVar.f664m0;
                        if (mVar != null) {
                            mVar.E(iVar, (String) pair.getFirst(), (String) pair.getSecond());
                            return;
                        }
                        return;
                    }
                    String strZ0 = iVar.z0();
                    if (strZ0 != null) {
                        m mVar2 = iVar.f664m0;
                        if (mVar2 != null) {
                            mVar2.e(iVar, true, strZ0);
                            return;
                        }
                        return;
                    }
                    m mVar3 = iVar.f664m0;
                    if (mVar3 != null) {
                        List<e0.d> list2 = iVar.f663l0;
                        if (list2 == null) {
                            list2 = EmptyList.INSTANCE;
                        }
                        mVar3.m(iVar, list2);
                    }
                    List<e0.d> list3 = iVar.f663l0;
                    if (list3 != null) {
                        if (list3.size() <= 50) {
                            Iterator<T> it2 = list3.iterator();
                            while (it2.hasNext()) {
                                j10 += ((e0.d) it2.next()).f10477h;
                            }
                            if (j10 <= 209715200) {
                                z10 = false;
                            }
                        }
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        iVar.u0();
                    } else {
                        iVar.f665n0 = 1;
                        i.C0(iVar, appCompatTextView3, appCompatTextView4, view3, view4, context);
                    }
                }
            });
        }
        if (appCompatTextView2 != null) {
            appCompatTextView2.setOnClickListener(new View.OnClickListener() { // from class: alldocumentreader.office.viewer.filereader.pages.dialog.g
                /* JADX WARN: Code duplicated, block: B:19:0x0080  */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AppCompatTextView appCompatTextView3 = appCompatTextView;
                    AppCompatTextView appCompatTextView4 = appCompatTextView2;
                    View view3 = viewFindViewById;
                    View view4 = viewFindViewById2;
                    String strT = fd.b.t("EGgkc0Aw", "xuWiFG1T");
                    i iVar = this.f657a;
                    kotlin.jvm.internal.f.f(iVar, strT);
                    String strT2 = fd.b.t("VmMBbhFlInQ=", "dMt2r55P");
                    Context context = eVar;
                    kotlin.jvm.internal.f.f(context, strT2);
                    String strT3 = fd.b.t("FGkCZTpkP2w1dB1fN2UEZUdlbWMvaS5r", "lPASsLBA");
                    fd.b.t("G3QLbSxk", "0lx9qZJL");
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.i.j("AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT3);
                    String strZ0 = iVar.z0();
                    boolean z10 = false;
                    if (strZ0 != null) {
                        m mVar = iVar.f664m0;
                        if (mVar != null) {
                            mVar.e(iVar, false, strZ0);
                            return;
                        }
                        return;
                    }
                    List<e0.d> list = iVar.f663l0;
                    if (list != null) {
                        if (list.size() > 50) {
                            z10 = true;
                        } else {
                            Iterator<T> it = list.iterator();
                            long j10 = 0;
                            while (it.hasNext()) {
                                j10 += ((e0.d) it.next()).f10477h;
                            }
                            if (j10 > 209715200) {
                                z10 = true;
                            }
                        }
                    }
                    if (z10) {
                        iVar.f665n0 = 2;
                        i.C0(iVar, appCompatTextView3, appCompatTextView4, view3, view4, context);
                    }
                    m mVar2 = iVar.f664m0;
                    if (mVar2 != null) {
                        List<e0.d> list2 = iVar.f663l0;
                        if (list2 == null) {
                            list2 = EmptyList.INSTANCE;
                        }
                        mVar2.i(iVar, list2);
                    }
                }
            });
        }
    }

    public final String z0() {
        Context contextK = K();
        BaseSdPermissionActivity2 baseSdPermissionActivity2 = contextK instanceof BaseSdPermissionActivity2 ? (BaseSdPermissionActivity2) contextK : null;
        if (baseSdPermissionActivity2 != null) {
            baseSdPermissionActivity2.N().getClass();
            if (!f0.a.f()) {
                return null;
            }
            String strA = baseSdPermissionActivity2.N().a();
            List<e0.d> list = this.f663l0;
            if (list != null) {
                for (e0.d dVar : list) {
                    f0.a aVarN = baseSdPermissionActivity2.N();
                    String str = dVar.f10476g;
                    aVarN.getClass();
                    if (f0.a.c(str, strA)) {
                        baseSdPermissionActivity2.N().getClass();
                        if (!f0.a.e(strA) && !baseSdPermissionActivity2.N().b()) {
                            return dVar.f10476g;
                        }
                    }
                }
            }
        }
        Context contextK2 = K();
        PdfSdPermissionActivity pdfSdPermissionActivity = contextK2 instanceof PdfSdPermissionActivity ? (PdfSdPermissionActivity) contextK2 : null;
        if (pdfSdPermissionActivity != null) {
            pdfSdPermissionActivity.J().getClass();
            if (!f0.a.f()) {
                return null;
            }
            String strA2 = pdfSdPermissionActivity.J().a();
            List<e0.d> list2 = this.f663l0;
            if (list2 != null) {
                for (e0.d dVar2 : list2) {
                    f0.a aVarJ = pdfSdPermissionActivity.J();
                    String str2 = dVar2.f10476g;
                    aVarJ.getClass();
                    if (f0.a.c(str2, strA2)) {
                        pdfSdPermissionActivity.J().getClass();
                        if (!f0.a.e(strA2) && !pdfSdPermissionActivity.J().b()) {
                            return dVar2.f10476g;
                        }
                    }
                }
            }
        }
        return null;
    }
}
