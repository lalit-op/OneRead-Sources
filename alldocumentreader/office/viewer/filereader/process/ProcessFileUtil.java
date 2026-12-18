package alldocumentreader.office.viewer.filereader.process;

import a.m;
import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.data.DbHelper;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity;
import alldocumentreader.office.viewer.filereader.pages.dialog.p;
import alldocumentreader.office.viewer.filereader.pages.dialog.u;
import alldocumentreader.office.viewer.filereader.utils.debug.j;
import alldocumentreader.office.viewer.filereader.utils.o;
import alldocumentreader.office.viewer.filereader.utils.r;
import alldocumentreader.office.viewer.filereader.utils.t;
import alldocumentreader.office.viewer.filereader.viewer.image.ImageViewerActivity;
import alldocumentreader.office.viewer.filereader.viewer.notsupport.NotSupportFileActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity;
import alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity;
import android.app.Activity;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.appcompat.app.b.DBDataRepo;
import androidx.appcompat.app.d.BaseSdPermissionActivity2;
import androidx.core.content.FileProvider;
import com.drojian.pdfedit.relation.db.PdfPreviewEntity;
import com.drojian.pdfedit.relation.ui.base.PdfSdPermissionActivity;
import com.drojian.pdfscanner.loglib.LogFileHelper;
import com.google.ads.ADRequestList;
import e0.d;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kh.a.b;
import kotlin.Result;
import kotlin.coroutines.c;
import kotlin.coroutines.e;
import kotlin.io.FileWalkDirection;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.internal.i;
import lh.l;
import lib.zj.pdfeditor.ZjPDFCore;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessFileUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ProcessFileUtil f922a = new ProcessFileUtil();

    /* JADX WARN: Code duplicated, block: B:18:0x0064 A[Catch: all -> 0x006e, TRY_LEAVE, TryCatch #0 {all -> 0x006e, blocks: (B:3:0x0009, B:5:0x001e, B:7:0x002b, B:10:0x0036, B:11:0x003a, B:13:0x0040, B:15:0x0055, B:18:0x0064), top: B:24:0x0009 }] */
    public static final Object a(BaseSdPermissionActivity2 baseSdPermissionActivity2, List list, c cVar) {
        boolean z10;
        final e eVar = new e(a0.a.E(cVar));
        try {
            String strA = baseSdPermissionActivity2.N().a();
            baseSdPermissionActivity2.N().getClass();
            if (f0.a.f()) {
                baseSdPermissionActivity2.N().getClass();
                if (f0.a.e(strA) || baseSdPermissionActivity2.N().b()) {
                    eVar.resumeWith(Result.m11constructorimpl(Boolean.TRUE));
                } else {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z10 = false;
                            break;
                        }
                        d dVar = (d) it.next();
                        f0.a aVarN = baseSdPermissionActivity2.N();
                        String str = dVar.f10476g;
                        aVarN.getClass();
                        if (f0.a.c(str, strA)) {
                            baseSdPermissionActivity2.P(dVar.f10476g, new l<Boolean, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.process.ProcessFileUtil$handleSAFDialog$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // lh.l
                                public /* bridge */ /* synthetic */ eh.d invoke(Boolean bool) {
                                    invoke(bool.booleanValue());
                                    return eh.d.f10775a;
                                }

                                public final void invoke(boolean z11) {
                                    c<Boolean> cVar2;
                                    Boolean bool;
                                    try {
                                        if (z11) {
                                            cVar2 = eVar;
                                            bool = Boolean.TRUE;
                                        } else {
                                            cVar2 = eVar;
                                            bool = Boolean.FALSE;
                                        }
                                        cVar2.resumeWith(Result.m11constructorimpl(bool));
                                    } catch (Throwable th2) {
                                        fd.b.P(fd.b.t("RmY9aBxkZw==", "pB6HoDjB"), th2);
                                    }
                                }
                            });
                            z10 = true;
                            break;
                        }
                    }
                    if (!z10) {
                        eVar.resumeWith(Result.m11constructorimpl(Boolean.TRUE));
                    }
                }
            } else {
                eVar.resumeWith(Result.m11constructorimpl(Boolean.TRUE));
            }
        } catch (Throwable th2) {
            eVar.resumeWith(Result.m11constructorimpl(Boolean.TRUE));
            fd.b.P(fd.b.t("AmYbaBZk", "SDzrVBjO"), th2);
        }
        return eVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0064 A[Catch: all -> 0x006e, TRY_LEAVE, TryCatch #0 {all -> 0x006e, blocks: (B:3:0x0009, B:5:0x001e, B:7:0x002b, B:10:0x0036, B:11:0x003a, B:13:0x0040, B:15:0x0055, B:18:0x0064), top: B:24:0x0009 }] */
    public static final Object b(v.c cVar, List list, c cVar2) {
        boolean z10;
        final e eVar = new e(a0.a.E(cVar2));
        try {
            String strA = cVar.J().a();
            cVar.J().getClass();
            if (f0.a.f()) {
                cVar.J().getClass();
                if (f0.a.e(strA) || cVar.J().b()) {
                    eVar.resumeWith(Result.m11constructorimpl(Boolean.TRUE));
                } else {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z10 = false;
                            break;
                        }
                        d dVar = (d) it.next();
                        f0.a aVarJ = cVar.J();
                        String str = dVar.f10476g;
                        aVarJ.getClass();
                        if (f0.a.c(str, strA)) {
                            cVar.L(dVar.f10476g, new l<Boolean, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.process.ProcessFileUtil$handleSAFDialog$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // lh.l
                                public /* bridge */ /* synthetic */ eh.d invoke(Boolean bool) {
                                    invoke(bool.booleanValue());
                                    return eh.d.f10775a;
                                }

                                public final void invoke(boolean z11) {
                                    c<Boolean> cVar3;
                                    Boolean bool;
                                    try {
                                        if (z11) {
                                            cVar3 = eVar;
                                            bool = Boolean.TRUE;
                                        } else {
                                            cVar3 = eVar;
                                            bool = Boolean.FALSE;
                                        }
                                        cVar3.resumeWith(Result.m11constructorimpl(bool));
                                    } catch (Throwable th2) {
                                        fd.b.P(fd.b.t("AmYbaBZkZw==", "TUHwyC0u"), th2);
                                    }
                                }
                            });
                            z10 = true;
                            break;
                        }
                    }
                    if (!z10) {
                        eVar.resumeWith(Result.m11constructorimpl(Boolean.TRUE));
                    }
                }
            } else {
                eVar.resumeWith(Result.m11constructorimpl(Boolean.TRUE));
            }
        } catch (Throwable th2) {
            eVar.resumeWith(Result.m11constructorimpl(Boolean.TRUE));
            fd.b.P(fd.b.t("FGY4aBdk", "MPxh6Cjn"), th2);
        }
        return eVar.a();
    }

    public static void c(f8.a aVar, List list, boolean z10, l lVar) {
        f.f(aVar, fd.b.t("BWM5aRJpOXk=", "4twGncXd"));
        f.f(list, fd.b.t("AmkhZSlvKWVcTCRzdA==", "bP83BKQv"));
        fd.b.t("B2EhbAZhLms=", "vt4228hr");
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        fd.b.L(aVar, i.f13595a, new ProcessFileUtil$afterDeleteFile$2(aVar, list, lVar, z10, null), 2);
    }

    public static void d(v.c cVar, List list, PDFPreviewActivity.h hVar) {
        f.f(cVar, fd.b.t("BWM5aRJpOXk=", "INVXKbUU"));
        f.f(list, fd.b.t("FGkCZShvPmU8TBFzdA==", "y5YKSJXa"));
        fd.b.t("EWECbAdhOWs=", "ugy2GE5t");
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        fd.b.L(cVar, i.f13595a, new ProcessFileUtil$afterDeleteFile$1(cVar, list, hVar, true, null), 2);
    }

    public static void e(final Activity activity, final d dVar, final String str, final l lVar) {
        f.f(activity, fd.b.t("BWM5aRJpOXk=", "RoiDsPop"));
        fd.b.t("FmUjYQllC2lcZQBvMGVs", "MTAslcD8");
        f.f(str, fd.b.t("CmU6TgVtZQ==", "uj2Uyhxx"));
        fd.b.t("B2EhbAZhLms=", "uwCiRcge");
        final d dVarE = LoadFileRepo.f404m.a(activity).E(dVar.f10476g);
        if (dVarE == null) {
            lVar.invoke(Boolean.FALSE);
            return;
        }
        a0.a.f49e0 = true;
        a0.a.f51f0 = true;
        a0.a.f47d0 = true;
        a0.a.f53g0 = true;
        a0.a.f55h0 = true;
        a0.a.f67n0 = true;
        final d dVarB = dVarE.b();
        l<Boolean, eh.d> lVar2 = new l<Boolean, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.process.ProcessFileUtil$afterRenameFile$handleSAFCallback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return eh.d.f10775a;
            }

            public final void invoke(boolean z10) {
                if (!z10) {
                    lVar.invoke(Boolean.FALSE);
                    return;
                }
                HashMap<String, Long> map = p0.a.f15133a;
                p0.a.a(dVar.f10475f);
                p0.a.a(str);
                boolean zN = a0.a.N(activity, str, dVarB.i());
                if (zN) {
                    e.c.a(dVarE, str);
                    if (!f.a(dVar, dVarE)) {
                        e.c.a(dVar, str);
                    }
                    DBDataRepo.f1654l.a(activity).s(dVarB, dVarE);
                    new DbHelper(activity).d(dVarB, dVarE);
                }
                lVar.invoke(Boolean.valueOf(zN));
            }
        };
        if (activity instanceof BaseSdPermissionActivity2) {
            ((BaseSdPermissionActivity2) activity).P(dVarB.f10476g, lVar2);
        } else if (activity instanceof PdfSdPermissionActivity) {
            ((PdfSdPermissionActivity) activity).L(dVarB.f10476g, lVar2);
        }
    }

    public static void f(Context context) {
        f.f(context, fd.b.t("B28jdAF4dA==", "LTLMyKiX"));
        try {
            File file = new File(context.getFilesDir() + fd.b.t("Z2M6cHk=", "RUHUIg9v"));
            FileWalkDirection direction = FileWalkDirection.BOTTOM_UP;
            f.f(direction, "direction");
            kh.a.b bVar = new kh.a(file, direction).new b();
            while (true) {
                boolean z10 = true;
                while (bVar.hasNext()) {
                    File next = bVar.next();
                    if (next.delete() || !next.exists()) {
                        if (z10) {
                        }
                    }
                    z10 = false;
                }
                return;
            }
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("FGEiZA==", "MvMXtVXd"), th2);
        }
    }

    public static int g(d dVar) {
        if (dVar.f10476g.length() == 0) {
            return 3;
        }
        try {
            if (new File(dVar.f10476g).exists()) {
                return dVar.f10477h <= 0 ? 1 : 0;
            }
            return 3;
        } catch (Exception unused) {
            return 2;
        }
    }

    public static boolean h(String str) {
        f.f(str, fd.b.t("X2k8ZQhhBmU=", "kM9PFkro"));
        String strG = m.G(str);
        Locale locale = Locale.ROOT;
        f.e(locale, fd.b.t("N08lVA==", "ueej4vHE"));
        String lowerCase = strG.toLowerCase(locale);
        f.e(lowerCase, fd.b.t("EGgkc0RhPiBaYTthemwrbgEuBXQwaR1nai4lbwNvNWUWQyxzASghb1NhIWUp", "cXw4CQOB"));
        return m.u(lowerCase, rb.a.f15841p) || m.u(lowerCase, rb.a.f15842q) || m.u(lowerCase, rb.a.f15843r) || m.u(lowerCase, rb.a.f15844s) || m.u(lowerCase, rb.a.t);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x01c3 A[PHI: r0
  0x01c3: PHI (r0v20 java.lang.StringBuilder) = (r0v9 java.lang.StringBuilder), (r0v21 java.lang.StringBuilder) binds: [B:72:0x01c0, B:44:0x0104] A[DONT_GENERATE, DONT_INLINE]] */
    public static void k(ProcessFileUtil processFileUtil, f8.a aVar, String str, String str2, String str3, String str4, d dVar, String str5, int i10) {
        Intent intent;
        String strT;
        String str6;
        String str7;
        StringBuilder sb2;
        String str8;
        String str9;
        boolean z10;
        String strT2;
        String str10;
        String str11;
        String str12 = (i10 & 8) != 0 ? null : str3;
        String str13 = (i10 & 16) != 0 ? null : str4;
        d dVar2 = (i10 & 32) != 0 ? null : dVar;
        String str14 = (i10 & 64) != 0 ? "" : str5;
        processFileUtil.getClass();
        String strG = m.G(str);
        Locale locale = Locale.ROOT;
        f.e(locale, fd.b.t("Nk8CVA==", "2cbET4eI"));
        String lowerCase = strG.toLowerCase(locale);
        f.e(lowerCase, fd.b.t("BmgHc0VhKSA6YQ5hfWwJblQuYXQxaSNnZi4NbwBvDWUAQw9zACg2bzNhFGUp", "OyLzNsW0"));
        if (m.u(lowerCase, rb.a.f15841p)) {
            if (str12 != null) {
                str9 = null;
                str8 = str12;
            } else if (str13 != null) {
                str8 = null;
                str9 = str13;
            } else {
                sb2 = new StringBuilder();
                sb2.append(fd.b.t("HXALbiA=", "I5ZS6Mkl"));
                sb2.append(str);
                sb2.append(' ');
                if (str13 != null) {
                    str12 = str13;
                }
            }
            String str15 = PDFPreviewActivity.f1235q1;
            String str16 = str8 != null ? str8 : null;
            if (str9 != null) {
                dVar2 = new d();
                dVar2.f10476g = str9;
                z10 = true;
            } else {
                str9 = str16;
                z10 = false;
            }
            f.f(dVar2, fd.b.t("AmkhZSlvKWVs", "iuUzdKMV"));
            PdfPreviewEntity pdfPreviewEntity = new PdfPreviewEntity();
            pdfPreviewEntity.setDate(dVar2.f10474e);
            pdfPreviewEntity.setName(dVar2.f10475f);
            pdfPreviewEntity.setPath(dVar2.f10476g);
            pdfPreviewEntity.setSize(dVar2.f10477h);
            pdfPreviewEntity.setFavoriteDate(dVar2.f10472b);
            Intent intentZ = m.z(aVar, str9, pdfPreviewEntity, str2, str14, z10);
            if (intentZ != null) {
                try {
                    if (aVar instanceof MainActivity) {
                        intentZ.putExtra(fd.b.t("LnImbQVwLmdVXz55cA==", "iUHIZOWX"), fd.b.t("FHIBbTptO2lu", "CasvDEyZ"));
                        ((MainActivity) aVar).startActivityForResult(intentZ, 1000);
                    } else {
                        if (aVar instanceof RecycleBinActivity) {
                            strT2 = fd.b.t("FHIBbTpwO2c1Xwx5cA==", "21VW4ca1");
                            str10 = "FHIBbTpyP2MpYxRl";
                            str11 = "qYE0V0TK";
                        } else {
                            strT2 = fd.b.t("FHIBbTpwO2c1Xwx5cA==", "PaGaC0iu");
                            str10 = "FHIBbTpvLmg1cg==";
                            str11 = "sEMuUBav";
                        }
                        intentZ.putExtra(strT2, fd.b.t(str10, str11));
                        aVar.startActivity(intentZ);
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            sb2 = new StringBuilder();
            sb2.append(fd.b.t("HXALbiA=", "I5ZS6Mkl"));
            sb2.append(str);
            sb2.append(' ');
            if (str13 != null) {
                str12 = str13;
            }
        } else {
            if (m.u(lowerCase, rb.a.f15842q) || m.u(lowerCase, rb.a.f15843r) || m.u(lowerCase, rb.a.f15844s)) {
                intent = new Intent(aVar, (Class<?>) WPSViewerActivity.class);
            } else {
                intent = m.u(lowerCase, rb.a.t) ? new Intent(aVar, (Class<?>) ImageViewerActivity.class) : new Intent(aVar, (Class<?>) NotSupportFileActivity.class);
            }
            intent.putExtra(fd.b.t("FHIBbTp0I3Bl", "EOJ5lJ56"), str2);
            if (str12 != null) {
                intent.putExtra(fd.b.t("PXMObFRw", "IHXQ2dZP"), str12);
            }
            if (str13 != null) {
                intent.putExtra(fd.b.t("AXMSdBRmOHM=", "jOCfc1dN"), str13);
                intent.addFlags(1);
            }
            if (aVar instanceof MainActivity) {
                intent.putExtra(fd.b.t("FHIBbTpwO2c1Xwx5cA==", "qZkCtSKW"), fd.b.t("AnIibTttLGlu", "MGlEcyr3"));
                aVar.startActivityForResult(intent, 1000);
            } else {
                if (aVar instanceof RecycleBinActivity) {
                    strT = fd.b.t("I3IXbTlwCGdVXz55cA==", "oBExfizq");
                    str6 = "CXICbQhyUmNJYyZl";
                    str7 = "wsomW77L";
                } else {
                    strT = fd.b.t("AnIibTtwLGdVXzl5cA==", "YigTdXtm");
                    str6 = "C3IebWxvHWhVcg==";
                    str7 = "eDmq3inx";
                }
                intent.putExtra(strT, fd.b.t(str6, str7));
                aVar.startActivity(intent);
            }
            sb2 = new StringBuilder();
            sb2.append(fd.b.t("C3AUbiA=", "8YdqnD3x"));
            sb2.append(str);
            sb2.append(' ');
            if (str13 != null) {
                str12 = str13;
            }
        }
        sb2.append(str12);
        LogFileHelper.e(aVar, sb2.toString());
    }

    public static void m(f8.a aVar, ArrayList arrayList, String str) {
        String str2;
        f.f(aVar, fd.b.t("BWM5aRJpOXk=", "ZWnYLCQj"));
        fd.b.t("XmlVZQhvVmVcTCNzdA==", "U689E2oT");
        fd.b.t("EW8AdABudA==", "plaF3hOb");
        try {
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(FileProvider.getUriForFile(aVar, aVar.getApplicationInfo().packageName + fd.b.t("SnA/bxJpKWVy", "tEORAbyI"), ((d) it.next()).i()));
            }
            Intent intent = new Intent();
            if (arrayList2.size() == 1) {
                intent.setAction(fd.b.t("E24KcgppPi45bgxlPXRGYVB0W28tLh5FOEQ=", "vUjaZKoT"));
                d dVar = (d) fh.f.a0(arrayList);
                f.f(dVar, "<this>");
                switch (dVar.f10471a) {
                    case 1:
                        str2 = "application/pdf";
                        break;
                    case 2:
                        str2 = "application/msword";
                        break;
                    case 3:
                        str2 = "application/vnd.ms-excel";
                        break;
                    case 4:
                        str2 = "application/vnd.ms-powerpoint";
                        break;
                    case 5:
                        str2 = "text/plain";
                        break;
                    case 6:
                        str2 = "image/*";
                        break;
                    case 7:
                        str2 = "application/rtf";
                        break;
                    default:
                        str2 = "*/*";
                        break;
                }
                intent.setType(str2);
                intent.putExtra(fd.b.t("E24KcgppPi45bgxlPXRGZUt0QGFtUxlSF0FN", "ReRLv5zo"), (Parcelable) fh.f.a0(arrayList2));
                intent.putExtra(fd.b.t("BW4pcgtpKS5ZbjllOnRkZR50JGFsUyZCG0U3VA==", "l6WXQt2z"), ((d) fh.f.a0(arrayList)).f10475f);
                intent.putExtra(fd.b.t("E24KcgppPi45bgxlPXRGZUt0QGFtVAhYVA==", "ASfJ05v2"), str);
            } else {
                Iterator<? extends Parcelable> it2 = arrayList2.iterator();
                long length = 0;
                while (it2.hasNext()) {
                    String string = ((Uri) it2.next()).toString();
                    f.e(string, fd.b.t("EXIkLhBvHnRCaSNnfCk=", "KOgmMUch"));
                    byte[] bytes = string.getBytes(kotlin.text.a.f13524a);
                    f.e(bytes, fd.b.t("Lmhbc3VhPyBaYTxhfWxQbj0uJHQCaVhnby4MZTJCAXQ/cxpjPWE+c1V0KQ==", "dgZ2ULHe"));
                    length += (long) bytes.length;
                }
                if (length > 72880) {
                    Toast.makeText(aVar, R.string.share_too_much_data, 1).show();
                    return;
                } else {
                    intent.setAction(fd.b.t("E24KcgppPi45bgxlPXRGYVB0W28tLh5FG0QXTRlMZEkiTEU=", "UHL0RMsx"));
                    intent.setType(fd.b.t("WC8q", "el5N2jk1"));
                    intent.putParcelableArrayListExtra(fd.b.t("FW4ccjlpCy5Zbj5lPXQfZSJ0BWFeU2JSA0FN", "6HtxVo8M"), arrayList2);
                }
            }
            intent.addFlags(1);
            intent.addFlags(268435456);
            aVar.startActivity(Intent.createChooser(intent, fd.b.t("IWgPcmU=", "vCsEeF0j")));
            l.c.f13678s.a(aVar).d();
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("GWYCcy5z", "qLiwHX2W"), th2);
        }
    }

    public static void n(f8.a aVar, ArrayList arrayList, p.a aVar2) {
        f.f(aVar, fd.b.t("E2MaaRNpLnk=", "5UP7EkMI"));
        fd.b.t("K2kWZSBvIWVcTCNzdA==", "9iMzmEMo");
        f.f(aVar2, fd.b.t("CGk+dAFuKHI=", "jgNObDsY"));
        int i10 = p.f681o0;
        fd.b.t("AmkhZSlvKWVcTCRzdA==", "kIFA6cAn");
        fd.b.t("CGk+dAFuKHI=", "oGy23EUX");
        p pVar = new p();
        pVar.f682l0 = arrayList;
        pVar.f683m0 = aVar2;
        androidx.fragment.app.i supportFragmentManager = aVar.getSupportFragmentManager();
        f.e(supportFragmentManager, fd.b.t("BWM5aRJpOXkeczhwJG84dCByN2cvZR10dWFaYQllcg==", "8B8n84nB"));
        pVar.y0(supportFragmentManager);
    }

    public static void o(f8.a aVar, d dVar, u.a aVar2) {
        f.f(aVar, fd.b.t("E2MaaRNpLnk=", "dRACu3W5"));
        f.f(dVar, fd.b.t("AmkhZSlvKWVs", "RldCpcxl"));
        f.f(aVar2, fd.b.t("HGk2dFJuHHI=", "DmpE7y8u"));
        int i10 = u.f706v0;
        fd.b.t("FGkCZShvPmVs", "9Kwu5g6P");
        fd.b.t("HmkddABuP3I=", "ThR7y0Fy");
        u uVar = new u();
        uVar.f711p0 = dVar;
        uVar.q0 = aVar2;
        androidx.fragment.app.i supportFragmentManager = aVar.getSupportFragmentManager();
        f.e(supportFragmentManager, fd.b.t("FmM6aTxpGXkecz9wI29DdBxyFmcdZVh0C2EFYSFlcg==", "q6wNJmVO"));
        uVar.y0(supportFragmentManager);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004c A[Catch: all -> 0x0065, TRY_LEAVE, TryCatch #1 {all -> 0x0065, blocks: (B:2:0x0000, B:13:0x004c, B:10:0x0046, B:4:0x0017, B:6:0x002d), top: B:20:0x0000, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    public static void p(f8.a context, Uri uri) {
        boolean z10;
        try {
            String string = uri.toString();
            f.e(string, fd.b.t("EXIkLhBvHnRCaSNnfCk=", "iELmpYeN"));
            f.f(context, "context");
            try {
                if (!kotlin.text.i.b0(string, "file://" + context.getFilesDir())) {
                    if (!kotlin.text.i.b0(string, "file://" + context.getExternalFilesDir(null))) {
                        z10 = false;
                    }
                    if (z10) {
                        String path = o.r(uri).getPath();
                        j.f998e.a(context);
                        fd.b.L(context, a0.f13540b, new ProcessFileUtil$tryDeleteCopyFile$1(context, path, null), 2);
                    }
                }
                z10 = true;
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            if (z10) {
                String path2 = o.r(uri).getPath();
                j.f998e.a(context);
                fd.b.L(context, a0.f13540b, new ProcessFileUtil$tryDeleteCopyFile$1(context, path2, null), 2);
            }
        } catch (Throwable th3) {
            fd.b.P(fd.b.t("FGY4dABjZg==", "JvsKN81v"), th3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027a A[Catch: all -> 0x0298, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:101:0x0280 A[Catch: all -> 0x0298, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0292 A[Catch: all -> 0x0298, TRY_LEAVE, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x029c  */
    /* JADX WARN: Code duplicated, block: B:126:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:131:0x030e A[Catch: all -> 0x03e9, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x03e9, blocks: (B:3:0x0021, B:5:0x002e, B:11:0x0041, B:14:0x004e, B:36:0x00c4, B:128:0x02fb, B:131:0x030e, B:141:0x0350, B:138:0x034a, B:146:0x0367, B:148:0x036b, B:158:0x03ad, B:155:0x03a7, B:161:0x03c1, B:163:0x03c6, B:166:0x03cc, B:106:0x0299, B:34:0x00bf, B:108:0x029e, B:110:0x02a8, B:116:0x02b4, B:123:0x02f2, B:6:0x0033, B:149:0x0378, B:151:0x038e, B:132:0x031b, B:134:0x0331, B:117:0x02c3, B:119:0x02d9, B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:204:0x0021, inners: #0, #2, #5, #8 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0331 A[Catch: all -> 0x0349, TRY_LEAVE, TryCatch #2 {all -> 0x0349, blocks: (B:132:0x031b, B:134:0x0331), top: B:202:0x031b, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x034d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0350 A[Catch: all -> 0x03e9, TryCatch #3 {all -> 0x03e9, blocks: (B:3:0x0021, B:5:0x002e, B:11:0x0041, B:14:0x004e, B:36:0x00c4, B:128:0x02fb, B:131:0x030e, B:141:0x0350, B:138:0x034a, B:146:0x0367, B:148:0x036b, B:158:0x03ad, B:155:0x03a7, B:161:0x03c1, B:163:0x03c6, B:166:0x03cc, B:106:0x0299, B:34:0x00bf, B:108:0x029e, B:110:0x02a8, B:116:0x02b4, B:123:0x02f2, B:6:0x0033, B:149:0x0378, B:151:0x038e, B:132:0x031b, B:134:0x0331, B:117:0x02c3, B:119:0x02d9, B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:204:0x0021, inners: #0, #2, #5, #8 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0367 A[Catch: all -> 0x03e9, TryCatch #3 {all -> 0x03e9, blocks: (B:3:0x0021, B:5:0x002e, B:11:0x0041, B:14:0x004e, B:36:0x00c4, B:128:0x02fb, B:131:0x030e, B:141:0x0350, B:138:0x034a, B:146:0x0367, B:148:0x036b, B:158:0x03ad, B:155:0x03a7, B:161:0x03c1, B:163:0x03c6, B:166:0x03cc, B:106:0x0299, B:34:0x00bf, B:108:0x029e, B:110:0x02a8, B:116:0x02b4, B:123:0x02f2, B:6:0x0033, B:149:0x0378, B:151:0x038e, B:132:0x031b, B:134:0x0331, B:117:0x02c3, B:119:0x02d9, B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:204:0x0021, inners: #0, #2, #5, #8 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x038e A[Catch: all -> 0x03a6, TRY_LEAVE, TryCatch #0 {all -> 0x03a6, blocks: (B:149:0x0378, B:151:0x038e), top: B:199:0x0378, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:158:0x03ad A[Catch: all -> 0x03e9, TryCatch #3 {all -> 0x03e9, blocks: (B:3:0x0021, B:5:0x002e, B:11:0x0041, B:14:0x004e, B:36:0x00c4, B:128:0x02fb, B:131:0x030e, B:141:0x0350, B:138:0x034a, B:146:0x0367, B:148:0x036b, B:158:0x03ad, B:155:0x03a7, B:161:0x03c1, B:163:0x03c6, B:166:0x03cc, B:106:0x0299, B:34:0x00bf, B:108:0x029e, B:110:0x02a8, B:116:0x02b4, B:123:0x02f2, B:6:0x0033, B:149:0x0378, B:151:0x038e, B:132:0x031b, B:134:0x0331, B:117:0x02c3, B:119:0x02d9, B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:204:0x0021, inners: #0, #2, #5, #8 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x03c6 A[Catch: all -> 0x03e9, TryCatch #3 {all -> 0x03e9, blocks: (B:3:0x0021, B:5:0x002e, B:11:0x0041, B:14:0x004e, B:36:0x00c4, B:128:0x02fb, B:131:0x030e, B:141:0x0350, B:138:0x034a, B:146:0x0367, B:148:0x036b, B:158:0x03ad, B:155:0x03a7, B:161:0x03c1, B:163:0x03c6, B:166:0x03cc, B:106:0x0299, B:34:0x00bf, B:108:0x029e, B:110:0x02a8, B:116:0x02b4, B:123:0x02f2, B:6:0x0033, B:149:0x0378, B:151:0x038e, B:132:0x031b, B:134:0x0331, B:117:0x02c3, B:119:0x02d9, B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:204:0x0021, inners: #0, #2, #5, #8 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x0420  */
    /* JADX WARN: Code duplicated, block: B:211:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x00d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:50:0x0108 A[Catch: all -> 0x0139, TRY_LEAVE, TryCatch #9 {all -> 0x0139, blocks: (B:48:0x0102, B:50:0x0108), top: B:214:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0134 A[Catch: all -> 0x0298, TRY_ENTER, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x013d A[Catch: all -> 0x0298, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x014a A[Catch: all -> 0x0298, TRY_LEAVE, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x019d A[Catch: all -> 0x0298, TRY_LEAVE, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01c1 A[Catch: all -> 0x0298, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01c8 A[Catch: all -> 0x0298, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01da A[Catch: all -> 0x0298, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01fa A[Catch: all -> 0x0298, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01fd A[Catch: all -> 0x0298, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x020b A[Catch: all -> 0x0298, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x020e A[Catch: all -> 0x0298, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x021c A[Catch: all -> 0x0298, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x021f A[Catch: all -> 0x0298, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x022d A[Catch: all -> 0x0298, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0236  */
    /* JADX WARN: Code duplicated, block: B:92:0x024b A[Catch: all -> 0x0298, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x025b A[Catch: all -> 0x0298, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x026d A[Catch: all -> 0x0298, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0273 A[Catch: all -> 0x0298, TryCatch #8 {all -> 0x0298, blocks: (B:42:0x00d0, B:52:0x0134, B:56:0x013d, B:57:0x0140, B:59:0x014a, B:60:0x0163, B:62:0x0178, B:66:0x0199, B:67:0x019c, B:68:0x019d, B:69:0x01a1, B:74:0x01c1, B:72:0x01bb, B:76:0x01c8, B:78:0x01da, B:80:0x01fa, B:91:0x0237, B:81:0x01fd, B:83:0x020b, B:84:0x020e, B:86:0x021c, B:87:0x021f, B:89:0x022d, B:92:0x024b, B:94:0x025b, B:96:0x026d, B:97:0x0273, B:100:0x027a, B:101:0x0280, B:103:0x0292), top: B:213:0x00d0, outer: #3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0279  */
    /* JADX WARN: Instruction removed from duplicated block: B:134:0x0331, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:151:0x038e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x0108, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v64 */
    /* JADX WARN: Type inference failed for: r6v66, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v70 */
    /* JADX WARN: Type inference failed for: r6v71 */
    /* JADX WARN: Type inference failed for: r6v74 */
    /* JADX WARN: Type inference failed for: r6v75 */
    /* JADX WARN: Type inference failed for: r6v76 */
    /* JADX WARN: Type inference failed for: r6v77 */
    public final void i(f8.a aVar, String str, Uri uri, Uri uri2) {
        boolean z10;
        boolean zB;
        boolean z11;
        boolean z12;
        ?? r10;
        d dVarD;
        String string;
        boolean z13;
        d dVarE;
        String string2;
        boolean z14;
        d dVarE2;
        boolean z15;
        int i10;
        String path;
        String str2;
        Uri contentUri;
        Cursor cursorQuery;
        String documentId;
        Uri uriWithAppendedId;
        f.f(aVar, fd.b.t("E2MaaRNpLnk=", "XK5q2QvH"));
        fd.b.t("FHIBbTF5KmU=", "K0F201Z3");
        fd.b.t("EXJp", "fMvEJwbz");
        try {
            fd.b.t("EW8AdAB4dA==", "H0SMxpEI");
            ?? path2 = 30;
            if (Build.VERSION.SDK_INT >= 30) {
                zB = Environment.isExternalStorageManager();
            } else {
                String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
                zB = com.drojian.pdfscanner.baselib.utils.c.b(aVar);
            }
            try {
                if (zB) {
                    Uri uri3 = uri2 == null ? uri : uri2;
                    if (kotlin.text.i.W(uri3.getScheme(), "content", false)) {
                        String str3 = r.f1050a;
                        String scheme = uri3.getScheme();
                        try {
                            try {
                                if (scheme == null) {
                                    String strDecode = Uri.decode(uri3.getPath());
                                    a0.a.v(fd.b.t("MXIkVAtQLHRYVTlpOGcvdDRlN2wEaR9lKmEmaHFzNmgBbSggWT1tbkVsISAwYT5hRj0g", "DmrNzRKU") + strDecode);
                                    path2 = strDecode;
                                } else {
                                    if (fd.b.t("AmkhZQ==", "VvIkLZYf").equals(scheme)) {
                                        a0.a.v(fd.b.t("J3IHVApQO3Q4VQxpP2cNdGFlU2wFaSFlZWE+aFkgOEM6RSNFOkYTTEU=", "5Jckm2aq"));
                                        path2 = Uri.decode(uri3.getPath());
                                    } else if (fd.b.t("EW8AdABudA==", "0T6NQJeZ").equals(scheme)) {
                                        a0.a.v(fd.b.t("MXIkVAtQLHRYVTlpOGcvdDRlN2wEaR9lAmERaF4gJEMsRQBFO0MCTmRFA1Q=", "ANyhRedw"));
                                        path2 = r.a(aVar, uri3);
                                    } else {
                                        path2 = 0;
                                    }
                                    if (path2 != 0 || path2.length() == 0) {
                                        z15 = true;
                                    } else {
                                        z15 = false;
                                    }
                                    if (z15) {
                                        try {
                                            i10 = Build.VERSION.SDK_INT;
                                            if (!fd.b.t("E289LlhuNHJfaS4uI3JedjNkEnIDLlJvMW4HbydkCy4UbzN1VGU+dHM=", "ZMpP9Piq").equals(uri3.getAuthority())) {
                                                if (fd.b.t("EW8DLgRuPnI/aRwuI3IHdlpkV3IwLiBlUGkALjJvUnUfZQB0cw==", "4aV1dm6j").equals(uri3.getAuthority())) {
                                                    String[] strArrSplit = DocumentsContract.getDocumentId(uri3).split(fd.b.t("Og==", "30KcfAlt"));
                                                    str2 = strArrSplit[0];
                                                    if (fd.b.t("G20PZ2U=", "YS1PRuKf").equals(str2)) {
                                                        contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                                                    } else if (fd.b.t("EmkpZW8=", "jTbdbkFU").equals(str2)) {
                                                        contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                                                    } else if (fd.b.t("E3UKaW8=", "9gE5YzrP").equals(str2)) {
                                                        contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                                                    } else if (fd.b.t("AG8udQllI3Q=", "QemlKjK2").equals(str2)) {
                                                        contentUri = MediaStore.Files.getContentUri(MediaStore.getVolumeName(uri3));
                                                    } else {
                                                        contentUri = null;
                                                    }
                                                    path = t.a(aVar, contentUri, fd.b.t("KmkSPT8=", "EVuvFdEq"), new String[]{strArrSplit[1]});
                                                } else if (fd.b.t("EW8AdABudA==", "0GCzrDMs").equalsIgnoreCase(uri3.getScheme())) {
                                                    if (fd.b.t("B28gLgNvImdcZWNhOmQ4bw9keGEycAAuCmgddB9zRWMLbjllCnQ=", "UiVhzrpk").equals(uri3.getAuthority())) {
                                                        path = uri3.getLastPathSegment();
                                                    } else if (Build.VERSION.SDK_INT >= 29) {
                                                        path2 = 0;
                                                    } else {
                                                        path = t.a(aVar, uri3, null, null);
                                                    }
                                                } else if (fd.b.t("FGkCZQ==", "odZQpSL9").equalsIgnoreCase(uri3.getScheme())) {
                                                    path = uri3.getPath();
                                                } else {
                                                    path2 = 0;
                                                }
                                                path2 = path;
                                            } else if (i10 >= 23) {
                                                try {
                                                    cursorQuery = aVar.getContentResolver().query(uri3, new String[]{fd.b.t("O2QkcxRsLHlvbixtZQ==", "ysbEttJ1")}, null, null, null);
                                                    if (cursorQuery == null) {
                                                        try {
                                                            if (cursorQuery.moveToFirst()) {
                                                                path = Environment.getExternalStorageDirectory().toString() + fd.b.t("aEQtdy1sP2FULw==", "ZsGBCPy7") + cursorQuery.getString(0);
                                                                if (TextUtils.isEmpty(path)) {
                                                                    if (cursorQuery != null) {
                                                                        cursorQuery.close();
                                                                    }
                                                                    documentId = DocumentsContract.getDocumentId(uri3);
                                                                    if (!TextUtils.isEmpty(documentId)) {
                                                                        try {
                                                                            path = t.a(aVar, ContentUris.withAppendedId(Uri.parse(new String[]{fd.b.t("B28jdAFuOTofLylvI24mbwdkJS8ydRFsWmMvZFd3IGwLYSlz", "ET223p8N"), fd.b.t("B28jdAFuOTofLylvI24mbwdkJS8veSxkKHchbBxhIHM=", "YLxiGOsD")}[0]), Long.valueOf(documentId).longValue()), null, null);
                                                                        } catch (NumberFormatException unused) {
                                                                            path = uri3.getPath().replaceFirst(fd.b.t("Oi8pbwd1IGVedGJyNXc6", "yIe8rL2F"), "").replaceFirst(fd.b.t("LHIPdzo=", "b776YuzS"), "");
                                                                        }
                                                                    } else if (fd.b.t("EW8DLgRuPnI/aRwuI3IHdlpkV3IwLiBlUGkALjJvUnUfZQB0cw==", "4aV1dm6j").equals(uri3.getAuthority())) {
                                                                        String[] strArrSplit2 = DocumentsContract.getDocumentId(uri3).split(fd.b.t("Og==", "30KcfAlt"));
                                                                        str2 = strArrSplit2[0];
                                                                        if (fd.b.t("G20PZ2U=", "YS1PRuKf").equals(str2)) {
                                                                            contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                                                                        } else if (fd.b.t("EmkpZW8=", "jTbdbkFU").equals(str2)) {
                                                                            contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                                                                        } else if (fd.b.t("E3UKaW8=", "9gE5YzrP").equals(str2)) {
                                                                            contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                                                                        } else if (fd.b.t("AG8udQllI3Q=", "QemlKjK2").equals(str2)) {
                                                                            contentUri = MediaStore.Files.getContentUri(MediaStore.getVolumeName(uri3));
                                                                        } else {
                                                                            contentUri = null;
                                                                        }
                                                                        path = t.a(aVar, contentUri, fd.b.t("KmkSPT8=", "EVuvFdEq"), new String[]{strArrSplit2[1]});
                                                                    } else if (fd.b.t("EW8AdABudA==", "0GCzrDMs").equalsIgnoreCase(uri3.getScheme())) {
                                                                        if (fd.b.t("B28gLgNvImdcZWNhOmQ4bw9keGEycAAuCmgddB9zRWMLbjllCnQ=", "UiVhzrpk").equals(uri3.getAuthority())) {
                                                                            path = uri3.getLastPathSegment();
                                                                        } else if (Build.VERSION.SDK_INT >= 29) {
                                                                            path2 = 0;
                                                                        } else {
                                                                            path = t.a(aVar, uri3, null, null);
                                                                        }
                                                                    } else if (fd.b.t("FGkCZQ==", "odZQpSL9").equalsIgnoreCase(uri3.getScheme())) {
                                                                        path = uri3.getPath();
                                                                    } else {
                                                                        path2 = 0;
                                                                    }
                                                                } else {
                                                                    cursorQuery.close();
                                                                }
                                                                path2 = path;
                                                            } else {
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                documentId = DocumentsContract.getDocumentId(uri3);
                                                                if (!TextUtils.isEmpty(documentId)) {
                                                                    path = t.a(aVar, ContentUris.withAppendedId(Uri.parse(new String[]{fd.b.t("B28jdAFuOTofLylvI24mbwdkJS8ydRFsWmMvZFd3IGwLYSlz", "ET223p8N"), fd.b.t("B28jdAFuOTofLylvI24mbwdkJS8veSxkKHchbBxhIHM=", "YLxiGOsD")}[0]), Long.valueOf(documentId).longValue()), null, null);
                                                                } else if (fd.b.t("EW8DLgRuPnI/aRwuI3IHdlpkV3IwLiBlUGkALjJvUnUfZQB0cw==", "4aV1dm6j").equals(uri3.getAuthority())) {
                                                                    String[] strArrSplit3 = DocumentsContract.getDocumentId(uri3).split(fd.b.t("Og==", "30KcfAlt"));
                                                                    str2 = strArrSplit3[0];
                                                                    if (fd.b.t("G20PZ2U=", "YS1PRuKf").equals(str2)) {
                                                                        contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                                                                    } else if (fd.b.t("EmkpZW8=", "jTbdbkFU").equals(str2)) {
                                                                        contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                                                                    } else if (fd.b.t("E3UKaW8=", "9gE5YzrP").equals(str2)) {
                                                                        contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                                                                    } else if (fd.b.t("AG8udQllI3Q=", "QemlKjK2").equals(str2)) {
                                                                        contentUri = MediaStore.Files.getContentUri(MediaStore.getVolumeName(uri3));
                                                                    } else {
                                                                        contentUri = null;
                                                                    }
                                                                    path = t.a(aVar, contentUri, fd.b.t("KmkSPT8=", "EVuvFdEq"), new String[]{strArrSplit3[1]});
                                                                } else if (fd.b.t("EW8AdABudA==", "0GCzrDMs").equalsIgnoreCase(uri3.getScheme())) {
                                                                    if (fd.b.t("B28gLgNvImdcZWNhOmQ4bw9keGEycAAuCmgddB9zRWMLbjllCnQ=", "UiVhzrpk").equals(uri3.getAuthority())) {
                                                                        path = uri3.getLastPathSegment();
                                                                    } else if (Build.VERSION.SDK_INT >= 29) {
                                                                        path2 = 0;
                                                                    } else {
                                                                        path = t.a(aVar, uri3, null, null);
                                                                    }
                                                                } else if (fd.b.t("FGkCZQ==", "odZQpSL9").equalsIgnoreCase(uri3.getScheme())) {
                                                                    path = uri3.getPath();
                                                                } else {
                                                                    path2 = 0;
                                                                }
                                                                path2 = path;
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            throw th;
                                                        }
                                                    } else {
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        documentId = DocumentsContract.getDocumentId(uri3);
                                                        if (!TextUtils.isEmpty(documentId)) {
                                                            path = t.a(aVar, ContentUris.withAppendedId(Uri.parse(new String[]{fd.b.t("B28jdAFuOTofLylvI24mbwdkJS8ydRFsWmMvZFd3IGwLYSlz", "ET223p8N"), fd.b.t("B28jdAFuOTofLylvI24mbwdkJS8veSxkKHchbBxhIHM=", "YLxiGOsD")}[0]), Long.valueOf(documentId).longValue()), null, null);
                                                        } else if (fd.b.t("EW8DLgRuPnI/aRwuI3IHdlpkV3IwLiBlUGkALjJvUnUfZQB0cw==", "4aV1dm6j").equals(uri3.getAuthority())) {
                                                            String[] strArrSplit4 = DocumentsContract.getDocumentId(uri3).split(fd.b.t("Og==", "30KcfAlt"));
                                                            str2 = strArrSplit4[0];
                                                            if (fd.b.t("G20PZ2U=", "YS1PRuKf").equals(str2)) {
                                                                contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                                                            } else if (fd.b.t("EmkpZW8=", "jTbdbkFU").equals(str2)) {
                                                                contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                                                            } else if (fd.b.t("E3UKaW8=", "9gE5YzrP").equals(str2)) {
                                                                contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                                                            } else if (fd.b.t("AG8udQllI3Q=", "QemlKjK2").equals(str2)) {
                                                                contentUri = MediaStore.Files.getContentUri(MediaStore.getVolumeName(uri3));
                                                            } else {
                                                                contentUri = null;
                                                            }
                                                            path = t.a(aVar, contentUri, fd.b.t("KmkSPT8=", "EVuvFdEq"), new String[]{strArrSplit4[1]});
                                                        } else if (fd.b.t("EW8AdABudA==", "0GCzrDMs").equalsIgnoreCase(uri3.getScheme())) {
                                                            if (fd.b.t("B28gLgNvImdcZWNhOmQ4bw9keGEycAAuCmgddB9zRWMLbjllCnQ=", "UiVhzrpk").equals(uri3.getAuthority())) {
                                                                path = uri3.getLastPathSegment();
                                                            } else if (Build.VERSION.SDK_INT >= 29) {
                                                                path2 = 0;
                                                            } else {
                                                                path = t.a(aVar, uri3, null, null);
                                                            }
                                                        } else if (fd.b.t("FGkCZQ==", "odZQpSL9").equalsIgnoreCase(uri3.getScheme())) {
                                                            path = uri3.getPath();
                                                        } else {
                                                            path2 = 0;
                                                        }
                                                        path2 = path;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    cursorQuery = null;
                                                }
                                            } else {
                                                try {
                                                    uriWithAppendedId = ContentUris.withAppendedId(Uri.parse(fd.b.t("EW8AdABuLjp/LxxvJG4Eb1JkQS8zdS9sIGMHZCB3I2wdYQpz", "IXOM5ooa")), Long.valueOf(DocumentsContract.getDocumentId(uri3)).longValue());
                                                } catch (NumberFormatException e4) {
                                                    e4.printStackTrace();
                                                    uriWithAppendedId = null;
                                                }
                                                if (uriWithAppendedId != null) {
                                                    path = t.a(aVar, uriWithAppendedId, null, null);
                                                } else if (fd.b.t("EW8DLgRuPnI/aRwuI3IHdlpkV3IwLiBlUGkALjJvUnUfZQB0cw==", "4aV1dm6j").equals(uri3.getAuthority())) {
                                                    String[] strArrSplit5 = DocumentsContract.getDocumentId(uri3).split(fd.b.t("Og==", "30KcfAlt"));
                                                    str2 = strArrSplit5[0];
                                                    if (fd.b.t("G20PZ2U=", "YS1PRuKf").equals(str2)) {
                                                        contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                                                    } else if (fd.b.t("EmkpZW8=", "jTbdbkFU").equals(str2)) {
                                                        contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                                                    } else if (fd.b.t("E3UKaW8=", "9gE5YzrP").equals(str2)) {
                                                        contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                                                    } else if (fd.b.t("AG8udQllI3Q=", "QemlKjK2").equals(str2)) {
                                                        contentUri = MediaStore.Files.getContentUri(MediaStore.getVolumeName(uri3));
                                                    } else {
                                                        contentUri = null;
                                                    }
                                                    path = t.a(aVar, contentUri, fd.b.t("KmkSPT8=", "EVuvFdEq"), new String[]{strArrSplit5[1]});
                                                } else if (fd.b.t("EW8AdABudA==", "0GCzrDMs").equalsIgnoreCase(uri3.getScheme())) {
                                                    if (fd.b.t("B28gLgNvImdcZWNhOmQ4bw9keGEycAAuCmgddB9zRWMLbjllCnQ=", "UiVhzrpk").equals(uri3.getAuthority())) {
                                                        path = uri3.getLastPathSegment();
                                                    } else if (Build.VERSION.SDK_INT >= 29) {
                                                        path2 = 0;
                                                    } else {
                                                        path = t.a(aVar, uri3, null, null);
                                                    }
                                                } else if (fd.b.t("FGkCZQ==", "odZQpSL9").equalsIgnoreCase(uri3.getScheme())) {
                                                    path = uri3.getPath();
                                                } else {
                                                    path2 = 0;
                                                }
                                                path2 = path;
                                            }
                                        } catch (Throwable th4) {
                                            th4.printStackTrace();
                                        }
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                path2 = 0;
                                th.printStackTrace();
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            th.printStackTrace();
                        }
                        if (path2 != 0) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        if (z15) {
                            i10 = Build.VERSION.SDK_INT;
                            if (!fd.b.t("E289LlhuNHJfaS4uI3JedjNkEnIDLlJvMW4HbydkCy4UbzN1VGU+dHM=", "ZMpP9Piq").equals(uri3.getAuthority())) {
                                if (fd.b.t("EW8DLgRuPnI/aRwuI3IHdlpkV3IwLiBlUGkALjJvUnUfZQB0cw==", "4aV1dm6j").equals(uri3.getAuthority())) {
                                    String[] strArrSplit6 = DocumentsContract.getDocumentId(uri3).split(fd.b.t("Og==", "30KcfAlt"));
                                    str2 = strArrSplit6[0];
                                    if (fd.b.t("G20PZ2U=", "YS1PRuKf").equals(str2)) {
                                        contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                                    } else if (fd.b.t("EmkpZW8=", "jTbdbkFU").equals(str2)) {
                                        contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                                    } else if (fd.b.t("E3UKaW8=", "9gE5YzrP").equals(str2)) {
                                        contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                                    } else if (fd.b.t("AG8udQllI3Q=", "QemlKjK2").equals(str2)) {
                                        contentUri = MediaStore.Files.getContentUri(MediaStore.getVolumeName(uri3));
                                    } else {
                                        contentUri = null;
                                    }
                                    path = t.a(aVar, contentUri, fd.b.t("KmkSPT8=", "EVuvFdEq"), new String[]{strArrSplit6[1]});
                                } else if (fd.b.t("EW8AdABudA==", "0GCzrDMs").equalsIgnoreCase(uri3.getScheme())) {
                                    if (fd.b.t("B28gLgNvImdcZWNhOmQ4bw9keGEycAAuCmgddB9zRWMLbjllCnQ=", "UiVhzrpk").equals(uri3.getAuthority())) {
                                        path = uri3.getLastPathSegment();
                                    } else if (Build.VERSION.SDK_INT >= 29) {
                                        path2 = 0;
                                    } else {
                                        path = t.a(aVar, uri3, null, null);
                                    }
                                } else if (fd.b.t("FGkCZQ==", "odZQpSL9").equalsIgnoreCase(uri3.getScheme())) {
                                    path = uri3.getPath();
                                } else {
                                    path2 = 0;
                                }
                                path2 = path;
                            } else if (i10 >= 23) {
                                cursorQuery = aVar.getContentResolver().query(uri3, new String[]{fd.b.t("O2QkcxRsLHlvbixtZQ==", "ysbEttJ1")}, null, null, null);
                                if (cursorQuery == null) {
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    documentId = DocumentsContract.getDocumentId(uri3);
                                    if (!TextUtils.isEmpty(documentId)) {
                                        path = t.a(aVar, ContentUris.withAppendedId(Uri.parse(new String[]{fd.b.t("B28jdAFuOTofLylvI24mbwdkJS8ydRFsWmMvZFd3IGwLYSlz", "ET223p8N"), fd.b.t("B28jdAFuOTofLylvI24mbwdkJS8veSxkKHchbBxhIHM=", "YLxiGOsD")}[0]), Long.valueOf(documentId).longValue()), null, null);
                                    } else if (fd.b.t("EW8DLgRuPnI/aRwuI3IHdlpkV3IwLiBlUGkALjJvUnUfZQB0cw==", "4aV1dm6j").equals(uri3.getAuthority())) {
                                        String[] strArrSplit7 = DocumentsContract.getDocumentId(uri3).split(fd.b.t("Og==", "30KcfAlt"));
                                        str2 = strArrSplit7[0];
                                        if (fd.b.t("G20PZ2U=", "YS1PRuKf").equals(str2)) {
                                            contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                                        } else if (fd.b.t("EmkpZW8=", "jTbdbkFU").equals(str2)) {
                                            contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                                        } else if (fd.b.t("E3UKaW8=", "9gE5YzrP").equals(str2)) {
                                            contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                                        } else if (fd.b.t("AG8udQllI3Q=", "QemlKjK2").equals(str2)) {
                                            contentUri = MediaStore.Files.getContentUri(MediaStore.getVolumeName(uri3));
                                        } else {
                                            contentUri = null;
                                        }
                                        path = t.a(aVar, contentUri, fd.b.t("KmkSPT8=", "EVuvFdEq"), new String[]{strArrSplit7[1]});
                                    } else if (fd.b.t("EW8AdABudA==", "0GCzrDMs").equalsIgnoreCase(uri3.getScheme())) {
                                        if (fd.b.t("B28gLgNvImdcZWNhOmQ4bw9keGEycAAuCmgddB9zRWMLbjllCnQ=", "UiVhzrpk").equals(uri3.getAuthority())) {
                                            path = uri3.getLastPathSegment();
                                        } else if (Build.VERSION.SDK_INT >= 29) {
                                            path2 = 0;
                                        } else {
                                            path = t.a(aVar, uri3, null, null);
                                        }
                                    } else if (fd.b.t("FGkCZQ==", "odZQpSL9").equalsIgnoreCase(uri3.getScheme())) {
                                        path = uri3.getPath();
                                    } else {
                                        path2 = 0;
                                    }
                                    path2 = path;
                                } else if (cursorQuery.moveToFirst()) {
                                    path = Environment.getExternalStorageDirectory().toString() + fd.b.t("aEQtdy1sP2FULw==", "ZsGBCPy7") + cursorQuery.getString(0);
                                    if (TextUtils.isEmpty(path)) {
                                        cursorQuery.close();
                                    } else {
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        documentId = DocumentsContract.getDocumentId(uri3);
                                        if (!TextUtils.isEmpty(documentId)) {
                                            path = t.a(aVar, ContentUris.withAppendedId(Uri.parse(new String[]{fd.b.t("B28jdAFuOTofLylvI24mbwdkJS8ydRFsWmMvZFd3IGwLYSlz", "ET223p8N"), fd.b.t("B28jdAFuOTofLylvI24mbwdkJS8veSxkKHchbBxhIHM=", "YLxiGOsD")}[0]), Long.valueOf(documentId).longValue()), null, null);
                                        } else if (fd.b.t("EW8DLgRuPnI/aRwuI3IHdlpkV3IwLiBlUGkALjJvUnUfZQB0cw==", "4aV1dm6j").equals(uri3.getAuthority())) {
                                            String[] strArrSplit8 = DocumentsContract.getDocumentId(uri3).split(fd.b.t("Og==", "30KcfAlt"));
                                            str2 = strArrSplit8[0];
                                            if (fd.b.t("G20PZ2U=", "YS1PRuKf").equals(str2)) {
                                                contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                                            } else if (fd.b.t("EmkpZW8=", "jTbdbkFU").equals(str2)) {
                                                contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                                            } else if (fd.b.t("E3UKaW8=", "9gE5YzrP").equals(str2)) {
                                                contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                                            } else if (fd.b.t("AG8udQllI3Q=", "QemlKjK2").equals(str2)) {
                                                contentUri = MediaStore.Files.getContentUri(MediaStore.getVolumeName(uri3));
                                            } else {
                                                contentUri = null;
                                            }
                                            path = t.a(aVar, contentUri, fd.b.t("KmkSPT8=", "EVuvFdEq"), new String[]{strArrSplit8[1]});
                                        } else if (fd.b.t("EW8AdABudA==", "0GCzrDMs").equalsIgnoreCase(uri3.getScheme())) {
                                            if (fd.b.t("B28gLgNvImdcZWNhOmQ4bw9keGEycAAuCmgddB9zRWMLbjllCnQ=", "UiVhzrpk").equals(uri3.getAuthority())) {
                                                path = uri3.getLastPathSegment();
                                            } else if (Build.VERSION.SDK_INT >= 29) {
                                                path2 = 0;
                                            } else {
                                                path = t.a(aVar, uri3, null, null);
                                            }
                                        } else if (fd.b.t("FGkCZQ==", "odZQpSL9").equalsIgnoreCase(uri3.getScheme())) {
                                            path = uri3.getPath();
                                        } else {
                                            path2 = 0;
                                        }
                                    }
                                    path2 = path;
                                } else {
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    documentId = DocumentsContract.getDocumentId(uri3);
                                    if (!TextUtils.isEmpty(documentId)) {
                                        path = t.a(aVar, ContentUris.withAppendedId(Uri.parse(new String[]{fd.b.t("B28jdAFuOTofLylvI24mbwdkJS8ydRFsWmMvZFd3IGwLYSlz", "ET223p8N"), fd.b.t("B28jdAFuOTofLylvI24mbwdkJS8veSxkKHchbBxhIHM=", "YLxiGOsD")}[0]), Long.valueOf(documentId).longValue()), null, null);
                                    } else if (fd.b.t("EW8DLgRuPnI/aRwuI3IHdlpkV3IwLiBlUGkALjJvUnUfZQB0cw==", "4aV1dm6j").equals(uri3.getAuthority())) {
                                        String[] strArrSplit9 = DocumentsContract.getDocumentId(uri3).split(fd.b.t("Og==", "30KcfAlt"));
                                        str2 = strArrSplit9[0];
                                        if (fd.b.t("G20PZ2U=", "YS1PRuKf").equals(str2)) {
                                            contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                                        } else if (fd.b.t("EmkpZW8=", "jTbdbkFU").equals(str2)) {
                                            contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                                        } else if (fd.b.t("E3UKaW8=", "9gE5YzrP").equals(str2)) {
                                            contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                                        } else if (fd.b.t("AG8udQllI3Q=", "QemlKjK2").equals(str2)) {
                                            contentUri = MediaStore.Files.getContentUri(MediaStore.getVolumeName(uri3));
                                        } else {
                                            contentUri = null;
                                        }
                                        path = t.a(aVar, contentUri, fd.b.t("KmkSPT8=", "EVuvFdEq"), new String[]{strArrSplit9[1]});
                                    } else if (fd.b.t("EW8AdABudA==", "0GCzrDMs").equalsIgnoreCase(uri3.getScheme())) {
                                        if (fd.b.t("B28gLgNvImdcZWNhOmQ4bw9keGEycAAuCmgddB9zRWMLbjllCnQ=", "UiVhzrpk").equals(uri3.getAuthority())) {
                                            path = uri3.getLastPathSegment();
                                        } else if (Build.VERSION.SDK_INT >= 29) {
                                            path2 = 0;
                                        } else {
                                            path = t.a(aVar, uri3, null, null);
                                        }
                                    } else if (fd.b.t("FGkCZQ==", "odZQpSL9").equalsIgnoreCase(uri3.getScheme())) {
                                        path = uri3.getPath();
                                    } else {
                                        path2 = 0;
                                    }
                                    path2 = path;
                                }
                            } else {
                                uriWithAppendedId = ContentUris.withAppendedId(Uri.parse(fd.b.t("EW8AdABuLjp/LxxvJG4Eb1JkQS8zdS9sIGMHZCB3I2wdYQpz", "IXOM5ooa")), Long.valueOf(DocumentsContract.getDocumentId(uri3)).longValue());
                                if (uriWithAppendedId != null) {
                                    path = t.a(aVar, uriWithAppendedId, null, null);
                                } else if (fd.b.t("EW8DLgRuPnI/aRwuI3IHdlpkV3IwLiBlUGkALjJvUnUfZQB0cw==", "4aV1dm6j").equals(uri3.getAuthority())) {
                                    String[] strArrSplit10 = DocumentsContract.getDocumentId(uri3).split(fd.b.t("Og==", "30KcfAlt"));
                                    str2 = strArrSplit10[0];
                                    if (fd.b.t("G20PZ2U=", "YS1PRuKf").equals(str2)) {
                                        contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                                    } else if (fd.b.t("EmkpZW8=", "jTbdbkFU").equals(str2)) {
                                        contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                                    } else if (fd.b.t("E3UKaW8=", "9gE5YzrP").equals(str2)) {
                                        contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                                    } else if (fd.b.t("AG8udQllI3Q=", "QemlKjK2").equals(str2)) {
                                        contentUri = MediaStore.Files.getContentUri(MediaStore.getVolumeName(uri3));
                                    } else {
                                        contentUri = null;
                                    }
                                    path = t.a(aVar, contentUri, fd.b.t("KmkSPT8=", "EVuvFdEq"), new String[]{strArrSplit10[1]});
                                } else if (fd.b.t("EW8AdABudA==", "0GCzrDMs").equalsIgnoreCase(uri3.getScheme())) {
                                    if (fd.b.t("B28gLgNvImdcZWNhOmQ4bw9keGEycAAuCmgddB9zRWMLbjllCnQ=", "UiVhzrpk").equals(uri3.getAuthority())) {
                                        path = uri3.getLastPathSegment();
                                    } else if (Build.VERSION.SDK_INT >= 29) {
                                        path2 = 0;
                                    } else {
                                        path = t.a(aVar, uri3, null, null);
                                    }
                                } else if (fd.b.t("FGkCZQ==", "odZQpSL9").equalsIgnoreCase(uri3.getScheme())) {
                                    path = uri3.getPath();
                                } else {
                                    path2 = 0;
                                }
                                path2 = path;
                            }
                        }
                    } else {
                        path2 = o.r(uri3).getPath();
                        if (!(path2 == 0 || path2.length() == 0)) {
                            String string3 = uri3.toString();
                            f.e(string3, fd.b.t("B3MLZDByMy4kbyt0IWkGZxsp", "Nona2cpn"));
                            try {
                                if (!kotlin.text.i.b0(string3, "file://" + aVar.getFilesDir())) {
                                    if (!kotlin.text.i.b0(string3, "file://" + aVar.getExternalFilesDir(null))) {
                                        z11 = false;
                                    }
                                    if (z11) {
                                        z12 = true;
                                        r10 = path2;
                                    }
                                    j.a aVar2 = j.f998e;
                                    aVar2.a(aVar);
                                    LoadFileRepo.a aVar3 = LoadFileRepo.f404m;
                                    dVarD = aVar3.a(aVar).D(aVar, r10, uri3);
                                    if (dVarD == null) {
                                        string2 = uri.toString();
                                        f.e(string2, fd.b.t("EXIkLhBvHnRCaSNnfCk=", "swuVoO1P"));
                                        try {
                                            if (!kotlin.text.i.b0(string2, "file://" + aVar.getFilesDir())) {
                                                if (!kotlin.text.i.b0(string2, "file://" + aVar.getExternalFilesDir(null))) {
                                                    z14 = false;
                                                }
                                                if (z14 && (dVarE2 = aVar3.a(aVar).E(o.r(uri).getPath())) != null) {
                                                    dVarD = dVarE2;
                                                    z12 = true;
                                                }
                                            }
                                            z14 = true;
                                        } catch (Throwable th7) {
                                            th7.printStackTrace();
                                        }
                                        if (z14) {
                                            dVarD = dVarE2;
                                            z12 = true;
                                        }
                                    }
                                    if (dVarD != null && dVarD.f10471a == -1) {
                                        string = uri.toString();
                                        f.e(string, fd.b.t("EXIkLhBvHnRCaSNnfCk=", "GVprQtGT"));
                                        try {
                                            if (!kotlin.text.i.b0(string, "file://" + aVar.getFilesDir())) {
                                                if (!kotlin.text.i.b0(string, "file://" + aVar.getExternalFilesDir(null))) {
                                                    z13 = false;
                                                }
                                                if (z13 && (dVarE = aVar3.a(aVar).E(o.r(uri).getPath())) != null) {
                                                    dVarD = dVarE;
                                                    z12 = true;
                                                }
                                            }
                                            z13 = true;
                                        } catch (Throwable th8) {
                                            th8.printStackTrace();
                                        }
                                        if (z13) {
                                            dVarD = dVarE;
                                            z12 = true;
                                        }
                                    }
                                    aVar2.a(aVar);
                                    if (dVarD == null && dVarD.f10471a != -1) {
                                        if (!z12) {
                                            p(aVar, uri);
                                        }
                                        j(aVar, str, dVarD, "");
                                        return;
                                    }
                                }
                                z11 = true;
                            } catch (Throwable th9) {
                                th9.printStackTrace();
                            }
                            if (z11) {
                                z12 = true;
                                r10 = path2;
                            }
                            j.a aVar4 = j.f998e;
                            aVar4.a(aVar);
                            LoadFileRepo.a aVar5 = LoadFileRepo.f404m;
                            dVarD = aVar5.a(aVar).D(aVar, r10, uri3);
                            if (dVarD == null) {
                                string2 = uri.toString();
                                f.e(string2, fd.b.t("EXIkLhBvHnRCaSNnfCk=", "swuVoO1P"));
                                if (!kotlin.text.i.b0(string2, "file://" + aVar.getFilesDir())) {
                                    if (!kotlin.text.i.b0(string2, "file://" + aVar.getExternalFilesDir(null))) {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        dVarD = dVarE2;
                                        z12 = true;
                                    }
                                }
                                z14 = true;
                                if (z14) {
                                    dVarD = dVarE2;
                                    z12 = true;
                                }
                            }
                            if (dVarD != null) {
                                string = uri.toString();
                                f.e(string, fd.b.t("EXIkLhBvHnRCaSNnfCk=", "GVprQtGT"));
                                if (!kotlin.text.i.b0(string, "file://" + aVar.getFilesDir())) {
                                    if (!kotlin.text.i.b0(string, "file://" + aVar.getExternalFilesDir(null))) {
                                        z13 = false;
                                    }
                                    if (z13) {
                                        dVarD = dVarE;
                                        z12 = true;
                                    }
                                }
                                z13 = true;
                                if (z13) {
                                    dVarD = dVarE;
                                    z12 = true;
                                }
                            }
                            aVar4.a(aVar);
                            if (dVarD == null) {
                            }
                        }
                    }
                    z12 = false;
                    r10 = path2;
                    j.a aVar6 = j.f998e;
                    aVar6.a(aVar);
                    LoadFileRepo.a aVar7 = LoadFileRepo.f404m;
                    dVarD = aVar7.a(aVar).D(aVar, r10, uri3);
                    if (dVarD == null) {
                        string2 = uri.toString();
                        f.e(string2, fd.b.t("EXIkLhBvHnRCaSNnfCk=", "swuVoO1P"));
                        if (!kotlin.text.i.b0(string2, "file://" + aVar.getFilesDir())) {
                            if (!kotlin.text.i.b0(string2, "file://" + aVar.getExternalFilesDir(null))) {
                                z14 = false;
                            }
                            if (z14) {
                                dVarD = dVarE2;
                                z12 = true;
                            }
                        }
                        z14 = true;
                        if (z14) {
                            dVarD = dVarE2;
                            z12 = true;
                        }
                    }
                    if (dVarD != null) {
                        string = uri.toString();
                        f.e(string, fd.b.t("EXIkLhBvHnRCaSNnfCk=", "GVprQtGT"));
                        if (!kotlin.text.i.b0(string, "file://" + aVar.getFilesDir())) {
                            if (!kotlin.text.i.b0(string, "file://" + aVar.getExternalFilesDir(null))) {
                                z13 = false;
                            }
                            if (z13) {
                                dVarD = dVarE;
                                z12 = true;
                            }
                        }
                        z13 = true;
                        if (z13) {
                            dVarD = dVarE;
                            z12 = true;
                        }
                    }
                    aVar6.a(aVar);
                    if (dVarD == null) {
                    }
                } else if (q(aVar, str, uri)) {
                    return;
                }
            } catch (Throwable th10) {
                th = th10;
                fd.b.P(fd.b.t("FGY4b2Y=", "UQEettBs"), th);
            }
        } catch (Throwable th11) {
            th = th11;
            fd.b.P(fd.b.t("FGY4b2Y=", "UQEettBs"), th);
        }
        if (kotlin.text.i.W(uri.getScheme(), "content", false)) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = aVar.getContentResolver().openFileDescriptor(uri, ADRequestList.ORDER_R);
                z10 = (parcelFileDescriptorOpenFileDescriptor == null ? 0L : parcelFileDescriptorOpenFileDescriptor.getStatSize()) <= 0;
            } catch (Throwable th12) {
                th12.printStackTrace();
            }
        }
        if (z10) {
            n.l.g(aVar, aVar.getString(R.string.file_empty));
        } else {
            String strA = com.drojian.pdfscanner.baselib.utils.a.a(aVar, uri);
            k(this, aVar, strA != null ? strA : "", str, null, uri.toString(), null, null, 104);
        }
    }

    public final void j(f8.a aVar, String str, d dVar, String str2) {
        int i10;
        int iG = g(dVar);
        if (iG != 0) {
            if (iG == 1) {
                i10 = R.string.file_empty;
            } else if (iG == 2) {
                i10 = R.string.unknow_error;
            } else if (iG == 3) {
                i10 = R.string.file_not_exist;
            }
            n.l.g(aVar, aVar.getString(i10));
        } else {
            int i11 = dVar.f10471a;
            if (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 7) {
                a0.a.f45b0 = true;
                a0.a.f47d0 = true;
                kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
                fd.b.L(aVar, i.f13595a, new ProcessFileUtil$openFile$1(dVar, aVar, null), 2);
            }
            k(this, aVar, dVar.f10475f, str, dVar.f10476g, null, dVar, str2, 16);
        }
        f(aVar);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, w.b] */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, lib.zj.pdfeditor.ZjPDFCore] */
    public final void l(final f8.a aVar, final d dVar) {
        f.f(aVar, fd.b.t("E2MaaRNpLnk=", "RVS1OCpS"));
        f.f(dVar, fd.b.t("AmkhZSlvKWVs", "jPVFJoR4"));
        if (dVar.f10471a != 1 || !dVar.d()) {
            j(aVar, fd.b.t("FHIBbTp0I3A1XxFuIGkMZQ==", "HOtEe0gC"), dVar, "");
            return;
        }
        b bVar = b.f926a;
        l<String, eh.d> lVar = new l<String, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.process.ProcessFileUtil$openFileWithCheckPwd$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(String str) {
                invoke2(str);
                return eh.d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                ProcessFileUtil processFileUtil = ProcessFileUtil.f922a;
                f8.a aVar2 = aVar;
                if (str == null) {
                    processFileUtil.j(aVar2, fd.b.t("FHIBbTp0I3A1XxFuIGkMZQ==", "Mo0sgegu"), dVar, "");
                } else {
                    processFileUtil.j(aVar2, fd.b.t("AnIibTt0NHBVXyRuJ2kuZQ==", "iOhXnNzR"), dVar, str);
                }
            }
        };
        bVar.getClass();
        fd.b.t("E2MaaRNpLnk=", "kIEuLyaj");
        fd.b.t("FGkCZShvPmVs", "CK0IbY6Y");
        fd.b.t("N2EGbFRhJWs=", "RfTj6F9f");
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        try {
            ?? zjPDFCore = new ZjPDFCore(aVar, dVar.f10476g);
            ref$ObjectRef.element = zjPDFCore;
            zjPDFCore.countPages();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (ref$ObjectRef.element == 0) {
            lVar.invoke(null);
            return;
        }
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        int i10 = w.b.f17327s0;
        a aVar2 = new a(ref$ObjectRef, ref$ObjectRef2, lVar);
        fd.b.t("CGk+dAFuKHI=", "hu1FhGmd");
        ?? bVar2 = new w.b();
        bVar2.f17332p0 = aVar2;
        bVar2.q0 = true;
        ref$ObjectRef2.element = bVar2;
        androidx.fragment.app.i supportFragmentManager = aVar.getSupportFragmentManager();
        f.e(supportFragmentManager, fd.b.t("BWM5aRJpOXkeczhwJG84dCByN2cvZR10C2E0YSllcg==", "pgrQFZNN"));
        bVar2.y0(supportFragmentManager);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004e A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:3:0x0001, B:14:0x004e, B:16:0x006a, B:18:0x006f, B:11:0x0048, B:5:0x0018, B:7:0x002e), top: B:23:0x0001, inners: #1 }] */
    public final boolean q(f8.a context, String str, Uri uri) {
        boolean z10;
        d dVarE;
        try {
            String string = uri.toString();
            f.e(string, fd.b.t("G3JfLhZvHXRCaSRneyk=", "kVn6bNsq"));
            f.f(context, "context");
            try {
                if (!kotlin.text.i.b0(string, "file://" + context.getFilesDir())) {
                    if (!kotlin.text.i.b0(string, "file://" + context.getExternalFilesDir(null))) {
                        z10 = false;
                    }
                    if (z10) {
                        String path = o.r(uri).getPath();
                        j.a aVar = j.f998e;
                        aVar.a(context);
                        dVarE = LoadFileRepo.f404m.a(context).E(path);
                        aVar.a(context);
                        if (dVarE != null && dVarE.f10471a != -1) {
                            j(context, str, dVarE, "");
                            return true;
                        }
                    }
                    return false;
                }
                z10 = true;
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            if (z10) {
                String path2 = o.r(uri).getPath();
                j.a aVar2 = j.f998e;
                aVar2.a(context);
                dVarE = LoadFileRepo.f404m.a(context).E(path2);
                aVar2.a(context);
                if (dVarE != null) {
                    j(context, str, dVarE, "");
                    return true;
                }
            }
        } catch (Throwable th3) {
            fd.b.P(fd.b.t("AmYbbwNwZg==", "tzLS44xo"), th3);
        }
        return false;
    }
}
