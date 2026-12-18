package alldocumentreader.office.viewer.filereader.viewer.pdf;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.pages.FavoriteActivity;
import android.graphics.pdf.PdfRenderer;
import android.os.ParcelFileDescriptor;
import android.print.PrintAttributes;
import android.print.PrintManager;
import androidx.appcompat.app.b.DBDataRepo;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import lib.zj.pdfeditor.ZjPDFCore;

/* JADX INFO: loaded from: classes.dex */
public final class u implements s.l.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PDFPreviewActivity f1440a;

    public class a implements s.h.a {
        @Override // s.h.a
        public final void a() {
        }
    }

    public u(PDFPreviewActivity pDFPreviewActivity) {
        this.f1440a = pDFPreviewActivity;
    }

    @Override // s.l.b
    public final void a(e0.d dVar) {
        v6.a aVar = v6.a.f17007a;
        String strT = fd.b.t("VG8iZWdwAWVGaS93", "HX9P8sHX");
        String strT2 = fd.b.t("EmkodwlvP2VvZChsMXQvXwVsP2MpXw==", "cINYidpA");
        int i10 = c.b.f4816a;
        String strConcat = strT2.concat(fd.b.t("GGRm", "qJhbhvEc"));
        String strT3 = fd.b.t("FmUIYRBsdA==", "FSUKyRkS");
        aVar.getClass();
        v6.a.a(strT, strConcat, strT3);
        String strT4 = fd.b.t("FGkCZTpkP2w1dB1fIGgHd2x2W2U0bSJyZQ==", "R26SpYWG");
        fd.b.t("G3QLbSxk", "0lx9qZJL");
        String strT5 = fd.b.t("AmkhZURsJHN0", "pDzxhV3d");
        fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
        fd.b.t("G3QLbSxk", "LJW00fLs");
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, strT5, strT4);
        int i11 = alldocumentreader.office.viewer.filereader.pages.dialog.i.q0;
        ArrayList arrayList = new ArrayList(Arrays.asList(dVar));
        PDFPreviewActivity pDFPreviewActivity = this.f1440a;
        alldocumentreader.office.viewer.filereader.pages.dialog.i.a.a(arrayList, pDFPreviewActivity).y0(pDFPreviewActivity.getSupportFragmentManager());
    }

    @Override // s.l.b
    public final void b(e0.d dVar) {
        v6.a aVar = v6.a.f17007a;
        String strT = fd.b.t("NW8bZS1wMWVGaS93", "TEXirC7b");
        String strT2 = fd.b.t("BGkLdwhvKGUPch1uMm0NX1BsW2MoXw==", "S3xo5C0e");
        int i10 = c.b.f4816a;
        a.i.n("FmUIYRBsdA==", "r497X0Ik", aVar, strT, strT2.concat(fd.b.t("AmRm", "fiXk2Sjo")));
        int i11 = alldocumentreader.office.viewer.filereader.pages.dialog.r.f693v0;
        kotlin.jvm.internal.f.f(dVar, fd.b.t("FGkCZShvPmVs", "FAM1D6SD"));
        String strT3 = fd.b.t("CGk+dAFuKHI=", "zueAmjCU");
        PDFPreviewActivity pDFPreviewActivity = this.f1440a;
        kotlin.jvm.internal.f.f(pDFPreviewActivity, strT3);
        alldocumentreader.office.viewer.filereader.pages.dialog.r rVar = new alldocumentreader.office.viewer.filereader.pages.dialog.r();
        rVar.f698p0 = dVar;
        rVar.q0 = pDFPreviewActivity;
        rVar.y0(pDFPreviewActivity.getSupportFragmentManager());
    }

    @Override // s.l.b
    public final void c(e0.d dVar) {
        v6.a aVar = v6.a.f17007a;
        String strT = fd.b.t("CW8/ZTtwP2VGaSh3", "PDEcgZLP");
        String strT2 = fd.b.t("EmkodwlvP2VvaSNmO18pbA9jPV8=", "msXA44Am");
        int i10 = c.b.f4816a;
        a.i.n("FmUIYRBsdA==", "z0MM5YZE", aVar, strT, strT2.concat(fd.b.t("FGRm", "MQsDowsl")));
        String str = PDFPreviewActivity.f1235q1;
        PDFPreviewActivity pDFPreviewActivity = this.f1440a;
        pDFPreviewActivity.getClass();
        int i11 = alldocumentreader.office.viewer.filereader.pages.dialog.b.f644n0;
        alldocumentreader.office.viewer.filereader.pages.dialog.b.a.a(dVar).y0(pDFPreviewActivity.getSupportFragmentManager());
    }

    @Override // s.l.b
    public final void d(e0.d dVar) {
        ParcelFileDescriptor parcelFileDescriptorOpen;
        v6.a aVar = v6.a.f17007a;
        String strT = fd.b.t("CW8/ZTtwP2VGaSh3", "jsPTXFV6");
        String strT2 = fd.b.t("BGkLdwhvKGUPcAppPXQ3Y19pUWtf", "T31av0qz");
        int i10 = c.b.f4816a;
        a.i.n("AGUrYRFsdA==", "QsWhK4I1", aVar, strT, strT2.concat(fd.b.t("AmRm", "CCrfpvna")));
        PDFPreviewActivity pDFPreviewActivity = this.f1440a;
        ZjPDFCore zjPDFCore = pDFPreviewActivity.f1277x0;
        if (zjPDFCore != null && zjPDFCore.needsPassword()) {
            int i11 = s.h.f15920n0;
            a aVar2 = new a();
            fd.b.t("CGk+dAFuKHI=", "GjiTlUbP");
            s.h hVar = new s.h();
            hVar.f15921l0 = aVar2;
            hVar.y0(pDFPreviewActivity.getSupportFragmentManager());
            return;
        }
        String str = dVar.f10476g;
        String str2 = dVar.f10475f;
        try {
            parcelFileDescriptorOpen = ParcelFileDescriptor.open(new File(str), 268435456);
            try {
                new PdfRenderer(parcelFileDescriptorOpen).close();
                if (parcelFileDescriptorOpen != null) {
                    try {
                        parcelFileDescriptorOpen.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                try {
                    PrintManager printManager = (PrintManager) pDFPreviewActivity.f16798m.getSystemService(fd.b.t("AnIHbnQ=", "DoNapXTO"));
                    PrintAttributes.Builder builder = new PrintAttributes.Builder();
                    builder.setColorMode(2);
                    printManager.print(pDFPreviewActivity.getString(R.string.app_name) + fd.b.t("LQ==", "fwFnkArV") + str2, new q.a(str), builder.build());
                } catch (RuntimeException e10) {
                    e = e10;
                    e.printStackTrace();
                }
            } catch (Throwable unused) {
                try {
                    int i12 = s.d.f15912o0;
                    s.d.a.a(5, new v.b(pDFPreviewActivity, 5)).y0(pDFPreviewActivity.getSupportFragmentManager());
                    if (parcelFileDescriptorOpen != null) {
                        try {
                        } catch (IOException e11) {
                            e = e11;
                            e.printStackTrace();
                        }
                    }
                } finally {
                    if (parcelFileDescriptorOpen != null) {
                        try {
                            parcelFileDescriptorOpen.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
            parcelFileDescriptorOpen = null;
        }
    }

    @Override // s.l.b
    public final void e(e0.d dVar) {
        Boolean bool = Boolean.TRUE;
        String str = PDFPreviewActivity.f1235q1;
        this.f1440a.E0(bool);
    }

    @Override // s.l.b
    public final void f(e0.d dVar) {
        a0.a.c0 = true;
        a0.a.f47d0 = true;
        a0.a.f51f0 = true;
        a0.a.f65m0 = true;
        a0.a.f67n0 = true;
        boolean zE = dVar.e();
        DBDataRepo.a aVar = DBDataRepo.f1654l;
        v6.a aVar2 = v6.a.f17007a;
        PDFPreviewActivity pDFPreviewActivity = this.f1440a;
        if (!zE) {
            String strT = fd.b.t("H28cZTpwKGUmaR13", "69lLHxaw");
            String strT2 = fd.b.t("BGkLdwhvKGUPZhl2DGMEaVBrXw==", "0WEnhtMh");
            int i10 = c.b.f4816a;
            String strConcat = strT2.concat(fd.b.t("FGRm", "jpAGw41P"));
            String strT3 = fd.b.t("FmUIYRBsdA==", "hb7aiEWO");
            aVar2.getClass();
            v6.a.a(strT, strConcat, strT3);
            PDFPreviewActivity.Y(pDFPreviewActivity, true);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j10) {
                jCurrentTimeMillis = j10 + 1;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            dVar.f10472b = jCurrentTimeMillis;
            aVar.a(pDFPreviewActivity.getApplicationContext()).a(dVar);
            return;
        }
        int i11 = c.a.f4815a;
        String strT4 = fd.b.t("H28cZTpwKGUmaR13", "FLErSNKP");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(fd.b.t("EmkodwlvP2VvdSNmNXYVYwppNWs=", "PhcxpUkN"));
        sb2.append(fd.b.t("Xw==", "TuqKxHjq"));
        int i12 = c.b.f4816a;
        sb2.append(fd.b.t("AmRm", "nfrGKYa2"));
        String string = sb2.toString();
        String strT5 = fd.b.t("AGUrYRFsdA==", "stt8QyWO");
        aVar2.getClass();
        v6.a.a(strT4, string, strT5);
        PDFPreviewActivity.Y(pDFPreviewActivity, false);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j11 = rb.a.f15849z;
        if (jCurrentTimeMillis2 <= j11) {
            jCurrentTimeMillis2 = j11 + 1;
        }
        rb.a.f15849z = jCurrentTimeMillis2;
        dVar.f10472b = 0L;
        aVar.a(pDFPreviewActivity.getApplicationContext()).n(dVar);
        a0.a.f49e0 = true;
        FavoriteActivity.G = dVar;
    }

    @Override // s.l.b
    public final void g(e0.d dVar) {
        String str = PDFPreviewActivity.f1235q1;
        this.f1440a.a0();
    }
}
