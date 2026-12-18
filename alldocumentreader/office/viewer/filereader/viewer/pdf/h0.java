package alldocumentreader.office.viewer.filereader.viewer.pdf;

import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import androidx.appcompat.app.b.DBDataRepo;
import com.drojian.pdfedit.relation.db.PdfPreviewEntity;
import com.drojian.pdfscanner.loglib.LogFileHelper;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.a1;
import com.google.android.exoplayer2.b1;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.l1;
import com.google.android.exoplayer2.x0;
import com.my.target.w1;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1379c;

    public /* synthetic */ h0(int i10, Object obj, Object obj2) {
        this.f1377a = i10;
        this.f1378b = obj;
        this.f1379c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        String strT;
        String str;
        int i10;
        long j10;
        boolean z10;
        boolean z11 = true;
        switch (this.f1377a) {
            case 0:
                i0 i0Var = (i0) this.f1378b;
                e0.d dVar = (e0.d) this.f1379c;
                i0Var.getClass();
                fd.b.f11340n = false;
                a0.a.f45b0 = true;
                a0.a.f51f0 = true;
                a0.a.f47d0 = true;
                a0.a.f65m0 = true;
                a0.a.f53g0 = true;
                a0.a.f55h0 = true;
                a0.a.f69o0 = true;
                PdfEditActivity pdfEditActivity = i0Var.f1382a;
                w.a aVar = pdfEditActivity.Y0;
                if (aVar != null && aVar.isShowing()) {
                    pdfEditActivity.Y0.cancel();
                }
                fd.b.t("E2MaaRNpLnk=", "wwUZRS6r");
                kotlin.jvm.internal.f.f(dVar, fd.b.t("FGkCZShvPmVs", "HSzSTG4Y"));
                int iG = ProcessFileUtil.g(dVar);
                if (iG != 0) {
                    if (iG == 1) {
                        i10 = R.string.file_empty;
                    } else if (iG != 2) {
                        if (iG == 3) {
                            i10 = R.string.file_not_exist;
                        }
                        z11 = false;
                    } else {
                        i10 = R.string.unknow_error;
                    }
                    n.l.g(pdfEditActivity, pdfEditActivity.getString(i10));
                    z11 = false;
                } else {
                    int i11 = dVar.f10471a;
                    if (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 7) {
                        a0.a.f45b0 = true;
                        a0.a.f47d0 = true;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j11 = rb.a.f15849z;
                        if (jCurrentTimeMillis <= j11) {
                            jCurrentTimeMillis = 1 + j11;
                        }
                        rb.a.f15849z = jCurrentTimeMillis;
                        dVar.f10473c = jCurrentTimeMillis;
                        DBDataRepo.f1654l.a(pdfEditActivity).b(dVar);
                    }
                    LogFileHelper.e(pdfEditActivity, fd.b.t("HXALbiA=", "5Pyr7fXP") + dVar.f10475f + ' ' + dVar.f10476g);
                }
                ProcessFileUtil.f(pdfEditActivity);
                if (z11) {
                    fd.b.t("AmkhZSlvKWVs", "iuUzdKMV");
                    PdfPreviewEntity pdfPreviewEntity = new PdfPreviewEntity();
                    pdfPreviewEntity.setDate(dVar.f10474e);
                    pdfPreviewEntity.setName(dVar.f10475f);
                    pdfPreviewEntity.setPath(dVar.f10476g);
                    pdfPreviewEntity.setSize(dVar.f10477h);
                    pdfPreviewEntity.setFavoriteDate(dVar.f10472b);
                    Intent intentZ = a.m.z(pdfEditActivity, dVar.f10476g, pdfPreviewEntity, pdfEditActivity.f16796k, pdfEditActivity.f1279y0, pdfEditActivity.f1270s0);
                    if (intentZ != null) {
                        pdfEditActivity.finish();
                        String str2 = pdfEditActivity.f16795j;
                        String str3 = "FHIBbTpyP2MpYxRl";
                        try {
                            if (fd.b.t("FHIBbTptO2lu", "euaOphPV").equals(str2)) {
                                intentZ.putExtra(fd.b.t("UXJbbRZwLmdVXz55cA==", "b274IO3g"), fd.b.t("FHIBbTptO2lu", "aoqPQyQv"));
                                ((MainActivity) pdfEditActivity).startActivityForResult(intentZ, 1000);
                                return;
                            }
                            if (fd.b.t("FHIBbTpyP2MpYxRl", "BOPn0jh7").equals(str2)) {
                                strT = fd.b.t("LnIsbWhwF2dVXz55cA==", "xbHC7vbb");
                                str = "2SUIQHCx";
                            } else {
                                strT = fd.b.t("AnIibTtwLGdVXzl5cA==", "f6RXuLEe");
                                str3 = "FHIBbTpvLmg1cg==";
                                str = "dV5Vsl86";
                            }
                            intentZ.putExtra(strT, fd.b.t(str3, str));
                            pdfEditActivity.startActivity(intentZ);
                            return;
                        } catch (Exception e4) {
                            e4.printStackTrace();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                com.google.android.exoplayer2.d0 d0Var = (com.google.android.exoplayer2.d0) this.f1378b;
                com.google.android.exoplayer2.h0.d dVar2 = (com.google.android.exoplayer2.h0.d) this.f1379c;
                int i12 = d0Var.D - dVar2.f6136c;
                d0Var.D = i12;
                if (dVar2.d) {
                    d0Var.E = dVar2.f6137e;
                    d0Var.F = true;
                }
                if (dVar2.f6138f) {
                    d0Var.G = dVar2.f6139g;
                }
                if (i12 == 0) {
                    l1 l1Var = dVar2.f6135b.f6903a;
                    if (!d0Var.f5961d0.f6903a.p() && l1Var.p()) {
                        d0Var.f5963e0 = -1;
                        d0Var.f5965f0 = 0L;
                    }
                    if (!l1Var.p()) {
                        List listAsList = Arrays.asList(((b1) l1Var).f5940j);
                        ka.a.e(listAsList.size() == d0Var.f5974o.size());
                        for (int i13 = 0; i13 < listAsList.size(); i13++) {
                            ((com.google.android.exoplayer2.d0.d) d0Var.f5974o.get(i13)).f5989b = (l1) listAsList.get(i13);
                        }
                    }
                    long j12 = -9223372036854775807L;
                    if (d0Var.F) {
                        if (dVar2.f6135b.f6904b.equals(d0Var.f5961d0.f6904b) && dVar2.f6135b.d == d0Var.f5961d0.f6920s) {
                            z11 = false;
                        }
                        if (z11) {
                            if (l1Var.p() || dVar2.f6135b.f6904b.a()) {
                                j12 = dVar2.f6135b.d;
                            } else {
                                x0 x0Var = dVar2.f6135b;
                                u9.n.b bVar = x0Var.f6904b;
                                long j13 = x0Var.d;
                                Object obj = bVar.f16603a;
                                l1.b bVar2 = d0Var.f5973n;
                                l1Var.g(obj, bVar2);
                                j12 = j13 + bVar2.f6249e;
                            }
                        }
                        z10 = z11;
                        j10 = j12;
                    } else {
                        j10 = -9223372036854775807L;
                        z10 = false;
                    }
                    d0Var.F = false;
                    d0Var.P(dVar2.f6135b, 1, d0Var.G, false, z10, d0Var.E, j10, -1);
                    return;
                }
                return;
            case 2:
                com.google.android.exoplayer2.h0 h0Var = (com.google.android.exoplayer2.h0) this.f1378b;
                a1 a1Var = (a1) this.f1379c;
                h0Var.getClass();
                try {
                    synchronized (a1Var) {
                    }
                    try {
                        a1Var.f5795a.r(a1Var.d, a1Var.f5798e);
                        return;
                    } finally {
                        a1Var.b(true);
                    }
                } catch (ExoPlaybackException e10) {
                    ka.a.g("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e10);
                    throw new RuntimeException(e10);
                }
            case 3:
                com.google.android.exoplayer2.audio.a.C0055a c0055a = (com.google.android.exoplayer2.audio.a.C0055a) this.f1378b;
                String str4 = (String) this.f1379c;
                c0055a.getClass();
                int i14 = ka.z.f13456a;
                c0055a.f5809b.e(str4);
                return;
            case 4:
                com.google.android.exoplayer2.audio.a.C0055a c0055a2 = (com.google.android.exoplayer2.audio.a.C0055a) this.f1378b;
                Exception exc = (Exception) this.f1379c;
                c0055a2.getClass();
                int i15 = ka.z.f13456a;
                c0055a2.f5809b.m(exc);
                return;
            case 5:
                DefaultDrmSessionManager.d dVar3 = (DefaultDrmSessionManager.d) this.f1378b;
                com.google.android.exoplayer2.j0 j0Var = (com.google.android.exoplayer2.j0) this.f1379c;
                DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
                if (defaultDrmSessionManager.f6036p == 0 || dVar3.f6048c) {
                    return;
                }
                Looper looper = defaultDrmSessionManager.t;
                looper.getClass();
                dVar3.f6047b = defaultDrmSessionManager.f(looper, dVar3.f6046a, j0Var, false);
                defaultDrmSessionManager.f6034n.add(dVar3);
                return;
            case 6:
                ((ke.b) ((Map.Entry) this.f1378b).getKey()).a((ke.a) this.f1379c);
                return;
            default:
                ((w1) this.f1378b).b((Context) this.f1379c);
                return;
        }
    }
}
