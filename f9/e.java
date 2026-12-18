package f9;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.j0;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import ka.o;
import ka.q;
import ka.z;
import y8.t;
import y8.u;
import y8.w;

/* JADX INFO: loaded from: classes.dex */
public final class e implements y8.h {
    public static final byte[] G = {-94, Field.SYMBOL, Field.AUTOTEXT, 82, Field.LISTNUM, -101, Field.AUTOTEXT, 20, -94, Field.INCLUDETEXT, 108, Field.SECTIONPAGES, 124, 100, -115, -12};
    public static final j0 H;
    public int A;
    public boolean B;
    public y8.j C;
    public w[] D;
    public w[] E;
    public boolean F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<j0> f11137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray<b> f11138c;
    public final q d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f11139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f11140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f11141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q f11142h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ka.w f11143i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a5.l f11144j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q f11145k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayDeque<f9.a.C0114a> f11146l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayDeque<a> f11147m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11148n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11149o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f11150p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11151q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public q f11152r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f11153s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f11154u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f11155v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f11156w;
    public b x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f11157y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f11158z;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f11159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f11160b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11161c;

        public a(long j10, boolean z10, int i10) {
            this.f11159a = j10;
            this.f11160b = z10;
            this.f11161c = i10;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final w f11162a;
        public m d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f11165e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f11166f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f11167g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f11168h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f11169i;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f11172l;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l f11163b = new l();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final q f11164c = new q();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final q f11170j = new q(1);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final q f11171k = new q();

        public b(w wVar, m mVar, c cVar) {
            this.f11162a = wVar;
            this.d = mVar;
            this.f11165e = cVar;
            this.d = mVar;
            this.f11165e = cVar;
            wVar.d(mVar.f11238a.f11212f);
            d();
        }

        public final k a() {
            if (!this.f11172l) {
                return null;
            }
            l lVar = this.f11163b;
            c cVar = lVar.f11222a;
            int i10 = z.f13456a;
            int i11 = cVar.f11132a;
            k kVar = lVar.f11233m;
            if (kVar == null) {
                k[] kVarArr = this.d.f11238a.f11217k;
                kVar = kVarArr == null ? null : kVarArr[i11];
            }
            if (kVar == null || !kVar.f11218a) {
                return null;
            }
            return kVar;
        }

        public final boolean b() {
            this.f11166f++;
            if (!this.f11172l) {
                return false;
            }
            int i10 = this.f11167g + 1;
            this.f11167g = i10;
            int[] iArr = this.f11163b.f11227g;
            int i11 = this.f11168h;
            if (i10 != iArr[i11]) {
                return true;
            }
            this.f11168h = i11 + 1;
            this.f11167g = 0;
            return false;
        }

        public final int c(int i10, int i11) {
            q qVar;
            k kVarA = a();
            if (kVarA == null) {
                return 0;
            }
            l lVar = this.f11163b;
            int length = kVarA.d;
            if (length != 0) {
                qVar = lVar.f11234n;
            } else {
                int i12 = z.f13456a;
                byte[] bArr = kVarA.f11221e;
                int length2 = bArr.length;
                q qVar2 = this.f11171k;
                qVar2.z(length2, bArr);
                length = bArr.length;
                qVar = qVar2;
            }
            boolean z10 = lVar.f11231k && lVar.f11232l[this.f11166f];
            boolean z11 = z10 || i11 != 0;
            q qVar3 = this.f11170j;
            qVar3.f13436a[0] = (byte) ((z11 ? 128 : 0) | length);
            qVar3.B(0);
            w wVar = this.f11162a;
            wVar.e(qVar3, 1);
            wVar.e(qVar, length);
            if (!z11) {
                return length + 1;
            }
            q qVar4 = this.f11164c;
            if (!z10) {
                qVar4.y(8);
                byte[] bArr2 = qVar4.f13436a;
                bArr2[0] = 0;
                bArr2[1] = 1;
                bArr2[2] = (byte) ((i11 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                bArr2[3] = (byte) (i11 & FunctionEval.FunctionID.EXTERNAL_FUNC);
                bArr2[4] = (byte) ((i10 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                bArr2[5] = (byte) ((i10 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                bArr2[6] = (byte) ((i10 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                bArr2[7] = (byte) (i10 & FunctionEval.FunctionID.EXTERNAL_FUNC);
                wVar.e(qVar4, 8);
                return length + 1 + 8;
            }
            q qVar5 = lVar.f11234n;
            int iW = qVar5.w();
            qVar5.C(-2);
            int i13 = (iW * 6) + 2;
            if (i11 != 0) {
                qVar4.y(i13);
                byte[] bArr3 = qVar4.f13436a;
                qVar5.b(0, i13, bArr3);
                int i14 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i11;
                bArr3[2] = (byte) ((i14 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                bArr3[3] = (byte) (i14 & FunctionEval.FunctionID.EXTERNAL_FUNC);
            } else {
                qVar4 = qVar5;
            }
            wVar.e(qVar4, i13);
            return length + 1 + i13;
        }

        public final void d() {
            l lVar = this.f11163b;
            lVar.d = 0;
            lVar.f11236p = 0L;
            lVar.f11237q = false;
            lVar.f11231k = false;
            lVar.f11235o = false;
            lVar.f11233m = null;
            this.f11166f = 0;
            this.f11168h = 0;
            this.f11167g = 0;
            this.f11169i = 0;
            this.f11172l = false;
        }
    }

    static {
        j0.a aVar = new j0.a();
        aVar.f6205k = "application/x-emsg";
        H = aVar.a();
    }

    public e() {
        this(0, null, Collections.emptyList());
    }

    public static com.google.android.exoplayer2.drm.b a(ArrayList arrayList) {
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i10 = 0; i10 < size; i10++) {
            f9.a.b bVar = (f9.a.b) arrayList.get(i10);
            if (bVar.f11109a == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = bVar.f11112b.f13436a;
                h.a aVarB = h.b(bArr);
                UUID uuid = aVarB == null ? null : aVarB.f11199a;
                if (uuid == null) {
                    Log.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new com.google.android.exoplayer2.drm.b.C0058b(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new com.google.android.exoplayer2.drm.b(null, false, (com.google.android.exoplayer2.drm.b.C0058b[]) arrayList2.toArray(new com.google.android.exoplayer2.drm.b.C0058b[0]));
    }

    public static void c(q qVar, int i10, l lVar) throws ParserException {
        qVar.B(i10 + 8);
        int iC = qVar.c() & 16777215;
        if ((iC & 1) != 0) {
            throw ParserException.createForUnsupportedContainerFeature("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z10 = (iC & 2) != 0;
        int iU = qVar.u();
        if (iU == 0) {
            Arrays.fill(lVar.f11232l, 0, lVar.f11225e, false);
            return;
        }
        int i11 = lVar.f11225e;
        if (iU != i11) {
            StringBuilder sb2 = new StringBuilder(80);
            sb2.append("Senc sample count ");
            sb2.append(iU);
            sb2.append(" is different from fragment sample count");
            sb2.append(i11);
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }
        Arrays.fill(lVar.f11232l, 0, iU, z10);
        int i12 = qVar.f13438c - qVar.f13437b;
        q qVar2 = lVar.f11234n;
        qVar2.y(i12);
        lVar.f11231k = true;
        lVar.f11235o = true;
        qVar.b(0, qVar2.f13438c, qVar2.f13436a);
        qVar2.B(0);
        lVar.f11235o = false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:103:0x01e9 A[PHI: r18
  0x01e9: PHI (r18v12 ka.q) = (r18v10 ka.q), (r18v13 ka.q) binds: [B:102:0x01e7, B:96:0x01d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:106:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:112:0x020b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0213  */
    /* JADX WARN: Code duplicated, block: B:115:0x0243  */
    /* JADX WARN: Code duplicated, block: B:119:0x0261  */
    /* JADX WARN: Code duplicated, block: B:122:0x0269 A[LOOP:5: B:120:0x0263->B:122:0x0269, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:125:0x0279  */
    /* JADX WARN: Code duplicated, block: B:126:0x0282  */
    /* JADX WARN: Code duplicated, block: B:128:0x028a  */
    /* JADX WARN: Code duplicated, block: B:129:0x028c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0293  */
    /* JADX WARN: Code duplicated, block: B:135:0x029e  */
    /* JADX WARN: Code duplicated, block: B:136:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:140:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:142:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:145:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:148:0x02da A[LOOP:4: B:147:0x02d8->B:148:0x02da, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:237:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:238:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:240:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:247:0x061b  */
    /* JADX WARN: Code duplicated, block: B:251:0x062f  */
    /* JADX WARN: Code duplicated, block: B:253:0x0641 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:254:0x0643  */
    /* JADX WARN: Code duplicated, block: B:259:0x065a  */
    /* JADX WARN: Code duplicated, block: B:261:0x0661 A[LOOP:10: B:260:0x065f->B:261:0x0661, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:264:0x0677  */
    /* JADX WARN: Code duplicated, block: B:265:0x0681  */
    /* JADX WARN: Code duplicated, block: B:267:0x0687  */
    /* JADX WARN: Code duplicated, block: B:284:0x06af  */
    /* JADX WARN: Code duplicated, block: B:286:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:288:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:289:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:290:0x06db  */
    /* JADX WARN: Code duplicated, block: B:292:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:348:0x076a  */
    /* JADX WARN: Code duplicated, block: B:351:0x0770  */
    /* JADX WARN: Code duplicated, block: B:353:0x0776  */
    /* JADX WARN: Code duplicated, block: B:355:0x077c  */
    /* JADX WARN: Code duplicated, block: B:360:0x0799  */
    /* JADX WARN: Code duplicated, block: B:376:0x0203 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:380:0x07b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:381:0x0792 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:382:0x078b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:383:0x07ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:398:0x0275 A[EDGE_INSN: B:398:0x0275->B:123:0x0275 BREAK  A[LOOP:5: B:120:0x0263->B:122:0x0269], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00db  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:67:0x0104  */
    /* JADX WARN: Code duplicated, block: B:68:0x0109  */
    /* JADX WARN: Code duplicated, block: B:70:0x0112  */
    /* JADX WARN: Code duplicated, block: B:73:0x012b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0145  */
    /* JADX WARN: Code duplicated, block: B:76:0x0158  */
    /* JADX WARN: Code duplicated, block: B:78:0x0164  */
    /* JADX WARN: Code duplicated, block: B:79:0x016b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0173  */
    /* JADX WARN: Code duplicated, block: B:84:0x017b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0192  */
    /* JADX WARN: Code duplicated, block: B:89:0x019c  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d9  */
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
    @Override // y8.h
    public final int b(y8.i iVar, t tVar) throws ParserException {
        e eVar;
        long j10;
        long length;
        long position;
        long position2;
        int i10;
        int i11;
        q qVar;
        boolean z10;
        boolean z11;
        long j11;
        long position3;
        boolean z12;
        int size;
        int i12;
        y8.i iVar2;
        String strL;
        String strL2;
        long jE;
        long jS;
        long jA;
        a aVar;
        long jV;
        long jV2;
        m mVar;
        j jVar;
        w wVar;
        boolean z13;
        l lVar;
        long jA2;
        int i13;
        ka.w wVar2;
        int i14;
        int i15;
        int i16;
        k kVarA;
        w.a aVar2;
        a aVarRemoveFirst;
        boolean z14;
        long jA3;
        ka.w wVar3;
        int i17;
        q qVar2;
        byte[] bArr;
        int i18;
        int i19;
        int i20;
        j0 j0Var;
        q qVar3;
        int iA;
        int iC;
        String str;
        int i21;
        boolean z15;
        boolean z16;
        boolean z17;
        l lVar2;
        int i22;
        int i23;
        int iC2;
        k kVarA2;
        q qVar4;
        int i24;
        boolean z18;
        e eVar2 = this;
        y8.i iVar3 = iVar;
        while (true) {
            int i25 = eVar2.f11148n;
            ArrayDeque<f9.a.C0114a> arrayDeque = eVar2.f11146l;
            SparseArray<b> sparseArray = eVar2.f11138c;
            if (i25 != 0) {
                ArrayDeque<a> arrayDeque2 = eVar2.f11147m;
                ka.w wVar4 = eVar2.f11143i;
                if (i25 != 1) {
                    long j12 = Long.MAX_VALUE;
                    if (i25 != 2) {
                        b bVar = eVar2.x;
                        if (bVar == null) {
                            int size2 = sparseArray.size();
                            b bVar2 = null;
                            for (int i26 = 0; i26 < size2; i26++) {
                                b bVarValueAt = sparseArray.valueAt(i26);
                                boolean z19 = bVarValueAt.f11172l;
                                if (z19 || bVarValueAt.f11166f != bVarValueAt.d.f11239b) {
                                    l lVar3 = bVarValueAt.f11163b;
                                    if (!z19 || bVarValueAt.f11168h != lVar3.d) {
                                        long j13 = !z19 ? bVarValueAt.d.f11240c[bVarValueAt.f11166f] : lVar3.f11226f[bVarValueAt.f11168h];
                                        if (j13 < j12) {
                                            bVar2 = bVarValueAt;
                                            j12 = j13;
                                        }
                                    }
                                }
                            }
                            if (bVar2 == null) {
                                int position4 = (int) (eVar2.f11153s - iVar.getPosition());
                                if (position4 < 0) {
                                    throw ParserException.createForMalformedContainer("Offset to end of mdat was negative.", null);
                                }
                                iVar3.j(position4);
                                eVar2.f11148n = 0;
                                eVar2.f11151q = 0;
                                z16 = false;
                            } else {
                                int position5 = (int) ((!bVar2.f11172l ? bVar2.d.f11240c[bVar2.f11166f] : bVar2.f11163b.f11226f[bVar2.f11168h]) - iVar.getPosition());
                                if (position5 < 0) {
                                    Log.w("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                    position5 = 0;
                                }
                                iVar3.j(position5);
                                eVar2.x = bVar2;
                                bVar = bVar2;
                                if (eVar2.f11148n == 3) {
                                    z17 = bVar.f11172l;
                                    lVar2 = bVar.f11163b;
                                    if (z17) {
                                        i22 = lVar2.f11228h[bVar.f11166f];
                                    } else {
                                        i22 = bVar.d.d[bVar.f11166f];
                                    }
                                    eVar2.f11157y = i22;
                                    if (bVar.f11166f < bVar.f11169i) {
                                        iVar3.j(i22);
                                        kVarA2 = bVar.a();
                                        if (kVarA2 != null) {
                                            qVar4 = lVar2.f11234n;
                                            i24 = kVarA2.d;
                                            if (i24 != 0) {
                                                qVar4.C(i24);
                                            }
                                            int i27 = bVar.f11166f;
                                            if (lVar2.f11231k || !lVar2.f11232l[i27]) {
                                                z18 = false;
                                            } else {
                                                z18 = true;
                                            }
                                            if (z18) {
                                                qVar4.C(qVar4.w() * 6);
                                            }
                                        }
                                        if (!bVar.b()) {
                                            eVar2.x = null;
                                        }
                                    } else {
                                        if (bVar.d.f11238a.f11213g == 1) {
                                            eVar2.f11157y = i22 - 8;
                                            iVar3.j(8);
                                        }
                                        if ("audio/ac4".equals(bVar.d.f11238a.f11212f.f6183l)) {
                                            eVar2.f11158z = bVar.c(eVar2.f11157y, 7);
                                            int i28 = eVar2.f11157y;
                                            q qVar5 = eVar2.f11142h;
                                            v8.c.a(i28, qVar5);
                                            bVar.f11162a.b(7, qVar5);
                                            iC2 = eVar2.f11158z + 7;
                                            i23 = 0;
                                        } else {
                                            i23 = 0;
                                            iC2 = bVar.c(eVar2.f11157y, 0);
                                        }
                                        eVar2.f11158z = iC2;
                                        eVar2.f11157y += iC2;
                                        eVar2.f11148n = 4;
                                        eVar2.A = i23;
                                        mVar = bVar.d;
                                        jVar = mVar.f11238a;
                                        wVar = bVar.f11162a;
                                        z13 = bVar.f11172l;
                                        lVar = bVar.f11163b;
                                        if (z13) {
                                            jA2 = lVar.f11229i[bVar.f11166f];
                                        } else {
                                            jA2 = mVar.f11242f[bVar.f11166f];
                                        }
                                        if (wVar4 != null) {
                                            jA2 = wVar4.a(jA2);
                                        }
                                        i13 = jVar.f11216j;
                                        if (i13 != 0) {
                                            wVar2 = wVar4;
                                            while (true) {
                                                i14 = eVar2.f11158z;
                                                i15 = eVar2.f11157y;
                                                if (i14 < i15) {
                                                    break;
                                                }
                                                eVar2.f11158z += wVar.a(iVar3, i15 - i14, false);
                                            }
                                        } else {
                                            qVar2 = eVar2.f11139e;
                                            bArr = qVar2.f13436a;
                                            bArr[0] = 0;
                                            bArr[1] = 0;
                                            bArr[2] = 0;
                                            i18 = i13 + 1;
                                            i19 = 4 - i13;
                                            while (eVar2.f11158z < eVar2.f11157y) {
                                                i20 = eVar2.A;
                                                ka.w wVar5 = wVar4;
                                                j0Var = jVar.f11212f;
                                                if (i20 == 0) {
                                                    iVar3.readFully(bArr, i19, i18);
                                                    qVar2.B(0);
                                                    iC = qVar2.c();
                                                    if (iC >= 1) {
                                                        throw ParserException.createForMalformedContainer("Invalid NAL length", null);
                                                    }
                                                    eVar2.A = iC - 1;
                                                    q qVar6 = eVar2.d;
                                                    qVar6.B(0);
                                                    wVar.b(4, qVar6);
                                                    wVar.b(1, qVar2);
                                                    if (eVar2.E.length > 0) {
                                                        str = j0Var.f6183l;
                                                        i21 = bArr[4];
                                                        byte[] bArr2 = o.f13407a;
                                                        if ("video/avc".equals(str)) {
                                                            qVar3 = qVar2;
                                                            if ((i21 & 31) != 6) {
                                                                z15 = true;
                                                            }
                                                            boolean z20 = z15;
                                                            eVar2.B = z20;
                                                            eVar2.f11158z += 5;
                                                            eVar2.f11157y += i19;
                                                            i19 = i19;
                                                        } else {
                                                            qVar3 = qVar2;
                                                        }
                                                        if ("video/hevc".equals(str) || ((i21 & ShapeTypes.LEFT_RIGHT_RIBBON) >> 1) != 39) {
                                                            z15 = false;
                                                        } else {
                                                            z15 = true;
                                                        }
                                                        if (z15) {
                                                        }
                                                        eVar2.B = z20;
                                                        eVar2.f11158z += 5;
                                                        eVar2.f11157y += i19;
                                                        i19 = i19;
                                                    } else {
                                                        qVar3 = qVar2;
                                                    }
                                                    eVar2.B = z20;
                                                    eVar2.f11158z += 5;
                                                    eVar2.f11157y += i19;
                                                    i19 = i19;
                                                } else {
                                                    qVar3 = qVar2;
                                                    if (eVar2.B) {
                                                        q qVar7 = eVar2.f11140f;
                                                        qVar7.y(i20);
                                                        iVar3.readFully(qVar7.f13436a, 0, eVar2.A);
                                                        wVar.b(eVar2.A, qVar7);
                                                        iA = eVar2.A;
                                                        int iE = o.e(qVar7.f13438c, qVar7.f13436a);
                                                        qVar7.B("video/hevc".equals(j0Var.f6183l) ? 1 : 0);
                                                        qVar7.A(iE);
                                                        y8.b.a(jA2, qVar7, eVar2.E);
                                                    } else {
                                                        iA = wVar.a(iVar3, i20, false);
                                                    }
                                                    eVar2.f11158z += iA;
                                                    eVar2.A -= iA;
                                                }
                                                i19 = i19;
                                                wVar4 = wVar5;
                                                jVar = jVar;
                                                qVar2 = qVar3;
                                            }
                                            wVar2 = wVar4;
                                        }
                                        if (!bVar.f11172l) {
                                            i16 = bVar.d.f11243g[bVar.f11166f];
                                        } else if (lVar.f11230j[bVar.f11166f]) {
                                            i16 = 1;
                                        } else {
                                            i16 = 0;
                                        }
                                        if (bVar.a() != null) {
                                            i16 |= 1073741824;
                                        }
                                        int i29 = i16;
                                        kVarA = bVar.a();
                                        if (kVarA != null) {
                                            aVar2 = kVarA.f11220c;
                                        } else {
                                            aVar2 = null;
                                        }
                                        wVar.c(jA2, i29, eVar2.f11157y, 0, aVar2);
                                        while (!arrayDeque2.isEmpty()) {
                                            aVarRemoveFirst = arrayDeque2.removeFirst();
                                            eVar2.t -= aVarRemoveFirst.f11161c;
                                            z14 = aVarRemoveFirst.f11160b;
                                            jA3 = aVarRemoveFirst.f11159a;
                                            if (z14) {
                                                jA3 += jA2;
                                            }
                                            wVar3 = wVar2;
                                            if (wVar2 != null) {
                                                jA3 = wVar3.a(jA3);
                                            }
                                            for (w wVar6 : eVar2.D) {
                                                wVar6.c(jA3, 1, aVarRemoveFirst.f11161c, eVar2.t, null);
                                            }
                                            wVar2 = wVar3;
                                        }
                                        if (!bVar.b()) {
                                            eVar2.x = null;
                                        }
                                    }
                                } else {
                                    mVar = bVar.d;
                                    jVar = mVar.f11238a;
                                    wVar = bVar.f11162a;
                                    z13 = bVar.f11172l;
                                    lVar = bVar.f11163b;
                                    if (z13) {
                                        jA2 = mVar.f11242f[bVar.f11166f];
                                    } else {
                                        jA2 = lVar.f11229i[bVar.f11166f];
                                    }
                                    if (wVar4 != null) {
                                        jA2 = wVar4.a(jA2);
                                    }
                                    i13 = jVar.f11216j;
                                    if (i13 != 0) {
                                        wVar2 = wVar4;
                                        while (true) {
                                            i14 = eVar2.f11158z;
                                            i15 = eVar2.f11157y;
                                            if (i14 < i15) {
                                                break;
                                                break;
                                            }
                                            eVar2.f11158z += wVar.a(iVar3, i15 - i14, false);
                                        }
                                    } else {
                                        qVar2 = eVar2.f11139e;
                                        bArr = qVar2.f13436a;
                                        bArr[0] = 0;
                                        bArr[1] = 0;
                                        bArr[2] = 0;
                                        i18 = i13 + 1;
                                        i19 = 4 - i13;
                                        while (eVar2.f11158z < eVar2.f11157y) {
                                            i20 = eVar2.A;
                                            ka.w wVar7 = wVar4;
                                            j0Var = jVar.f11212f;
                                            if (i20 == 0) {
                                                iVar3.readFully(bArr, i19, i18);
                                                qVar2.B(0);
                                                iC = qVar2.c();
                                                if (iC >= 1) {
                                                    throw ParserException.createForMalformedContainer("Invalid NAL length", null);
                                                }
                                                eVar2.A = iC - 1;
                                                q qVar8 = eVar2.d;
                                                qVar8.B(0);
                                                wVar.b(4, qVar8);
                                                wVar.b(1, qVar2);
                                                if (eVar2.E.length > 0) {
                                                    str = j0Var.f6183l;
                                                    i21 = bArr[4];
                                                    byte[] bArr3 = o.f13407a;
                                                    if ("video/avc".equals(str)) {
                                                        qVar3 = qVar2;
                                                        if ((i21 & 31) != 6) {
                                                            z15 = true;
                                                        }
                                                        if (z15) {
                                                        }
                                                        eVar2.B = z20;
                                                        eVar2.f11158z += 5;
                                                        eVar2.f11157y += i19;
                                                        i19 = i19;
                                                    } else {
                                                        qVar3 = qVar2;
                                                    }
                                                    if ("video/hevc".equals(str)) {
                                                    }
                                                    z15 = false;
                                                    if (z15) {
                                                    }
                                                    eVar2.B = z20;
                                                    eVar2.f11158z += 5;
                                                    eVar2.f11157y += i19;
                                                    i19 = i19;
                                                } else {
                                                    qVar3 = qVar2;
                                                }
                                                eVar2.B = z20;
                                                eVar2.f11158z += 5;
                                                eVar2.f11157y += i19;
                                                i19 = i19;
                                            } else {
                                                qVar3 = qVar2;
                                                if (eVar2.B) {
                                                    q qVar9 = eVar2.f11140f;
                                                    qVar9.y(i20);
                                                    iVar3.readFully(qVar9.f13436a, 0, eVar2.A);
                                                    wVar.b(eVar2.A, qVar9);
                                                    iA = eVar2.A;
                                                    int iE2 = o.e(qVar9.f13438c, qVar9.f13436a);
                                                    qVar9.B("video/hevc".equals(j0Var.f6183l) ? 1 : 0);
                                                    qVar9.A(iE2);
                                                    y8.b.a(jA2, qVar9, eVar2.E);
                                                } else {
                                                    iA = wVar.a(iVar3, i20, false);
                                                }
                                                eVar2.f11158z += iA;
                                                eVar2.A -= iA;
                                            }
                                            i19 = i19;
                                            wVar4 = wVar7;
                                            jVar = jVar;
                                            qVar2 = qVar3;
                                        }
                                        wVar2 = wVar4;
                                    }
                                    if (!bVar.f11172l) {
                                        i16 = bVar.d.f11243g[bVar.f11166f];
                                    } else if (lVar.f11230j[bVar.f11166f]) {
                                        i16 = 1;
                                    } else {
                                        i16 = 0;
                                    }
                                    if (bVar.a() != null) {
                                        i16 |= 1073741824;
                                    }
                                    int i210 = i16;
                                    kVarA = bVar.a();
                                    if (kVarA != null) {
                                        aVar2 = kVarA.f11220c;
                                    } else {
                                        aVar2 = null;
                                    }
                                    wVar.c(jA2, i210, eVar2.f11157y, 0, aVar2);
                                    while (!arrayDeque2.isEmpty()) {
                                        aVarRemoveFirst = arrayDeque2.removeFirst();
                                        eVar2.t -= aVarRemoveFirst.f11161c;
                                        z14 = aVarRemoveFirst.f11160b;
                                        jA3 = aVarRemoveFirst.f11159a;
                                        if (z14) {
                                            jA3 += jA2;
                                        }
                                        wVar3 = wVar2;
                                        if (wVar2 != null) {
                                            jA3 = wVar3.a(jA3);
                                        }
                                        while (i17 < r10) {
                                            wVar6.c(jA3, 1, aVarRemoveFirst.f11161c, eVar2.t, null);
                                        }
                                        wVar2 = wVar3;
                                    }
                                    if (!bVar.b()) {
                                        eVar2.x = null;
                                    }
                                }
                                eVar2.f11148n = 3;
                                z16 = true;
                            }
                        } else {
                            if (eVar2.f11148n == 3) {
                                z17 = bVar.f11172l;
                                lVar2 = bVar.f11163b;
                                if (z17) {
                                    i22 = bVar.d.d[bVar.f11166f];
                                } else {
                                    i22 = lVar2.f11228h[bVar.f11166f];
                                }
                                eVar2.f11157y = i22;
                                if (bVar.f11166f < bVar.f11169i) {
                                    iVar3.j(i22);
                                    kVarA2 = bVar.a();
                                    if (kVarA2 != null) {
                                        qVar4 = lVar2.f11234n;
                                        i24 = kVarA2.d;
                                        if (i24 != 0) {
                                            qVar4.C(i24);
                                        }
                                        int i211 = bVar.f11166f;
                                        if (lVar2.f11231k) {
                                            z18 = false;
                                        } else {
                                            z18 = false;
                                        }
                                        if (z18) {
                                            qVar4.C(qVar4.w() * 6);
                                        }
                                    }
                                    if (!bVar.b()) {
                                        eVar2.x = null;
                                    }
                                } else {
                                    if (bVar.d.f11238a.f11213g == 1) {
                                        eVar2.f11157y = i22 - 8;
                                        iVar3.j(8);
                                    }
                                    if ("audio/ac4".equals(bVar.d.f11238a.f11212f.f6183l)) {
                                        eVar2.f11158z = bVar.c(eVar2.f11157y, 7);
                                        int i212 = eVar2.f11157y;
                                        q qVar10 = eVar2.f11142h;
                                        v8.c.a(i212, qVar10);
                                        bVar.f11162a.b(7, qVar10);
                                        iC2 = eVar2.f11158z + 7;
                                        i23 = 0;
                                    } else {
                                        i23 = 0;
                                        iC2 = bVar.c(eVar2.f11157y, 0);
                                    }
                                    eVar2.f11158z = iC2;
                                    eVar2.f11157y += iC2;
                                    eVar2.f11148n = 4;
                                    eVar2.A = i23;
                                    mVar = bVar.d;
                                    jVar = mVar.f11238a;
                                    wVar = bVar.f11162a;
                                    z13 = bVar.f11172l;
                                    lVar = bVar.f11163b;
                                    if (z13) {
                                        jA2 = mVar.f11242f[bVar.f11166f];
                                    } else {
                                        jA2 = lVar.f11229i[bVar.f11166f];
                                    }
                                    if (wVar4 != null) {
                                        jA2 = wVar4.a(jA2);
                                    }
                                    i13 = jVar.f11216j;
                                    if (i13 != 0) {
                                        wVar2 = wVar4;
                                        while (true) {
                                            i14 = eVar2.f11158z;
                                            i15 = eVar2.f11157y;
                                            if (i14 < i15) {
                                                break;
                                                break;
                                            }
                                            eVar2.f11158z += wVar.a(iVar3, i15 - i14, false);
                                        }
                                    } else {
                                        qVar2 = eVar2.f11139e;
                                        bArr = qVar2.f13436a;
                                        bArr[0] = 0;
                                        bArr[1] = 0;
                                        bArr[2] = 0;
                                        i18 = i13 + 1;
                                        i19 = 4 - i13;
                                        while (eVar2.f11158z < eVar2.f11157y) {
                                            i20 = eVar2.A;
                                            ka.w wVar8 = wVar4;
                                            j0Var = jVar.f11212f;
                                            if (i20 == 0) {
                                                iVar3.readFully(bArr, i19, i18);
                                                qVar2.B(0);
                                                iC = qVar2.c();
                                                if (iC >= 1) {
                                                    throw ParserException.createForMalformedContainer("Invalid NAL length", null);
                                                }
                                                eVar2.A = iC - 1;
                                                q qVar11 = eVar2.d;
                                                qVar11.B(0);
                                                wVar.b(4, qVar11);
                                                wVar.b(1, qVar2);
                                                if (eVar2.E.length > 0) {
                                                    str = j0Var.f6183l;
                                                    i21 = bArr[4];
                                                    byte[] bArr4 = o.f13407a;
                                                    if ("video/avc".equals(str)) {
                                                        qVar3 = qVar2;
                                                        if ((i21 & 31) != 6) {
                                                            z15 = true;
                                                        }
                                                        if (z15) {
                                                        }
                                                        eVar2.B = z20;
                                                        eVar2.f11158z += 5;
                                                        eVar2.f11157y += i19;
                                                        i19 = i19;
                                                    } else {
                                                        qVar3 = qVar2;
                                                    }
                                                    if ("video/hevc".equals(str)) {
                                                    }
                                                    z15 = false;
                                                    if (z15) {
                                                    }
                                                    eVar2.B = z20;
                                                    eVar2.f11158z += 5;
                                                    eVar2.f11157y += i19;
                                                    i19 = i19;
                                                } else {
                                                    qVar3 = qVar2;
                                                }
                                                eVar2.B = z20;
                                                eVar2.f11158z += 5;
                                                eVar2.f11157y += i19;
                                                i19 = i19;
                                            } else {
                                                qVar3 = qVar2;
                                                if (eVar2.B) {
                                                    q qVar12 = eVar2.f11140f;
                                                    qVar12.y(i20);
                                                    iVar3.readFully(qVar12.f13436a, 0, eVar2.A);
                                                    wVar.b(eVar2.A, qVar12);
                                                    iA = eVar2.A;
                                                    int iE3 = o.e(qVar12.f13438c, qVar12.f13436a);
                                                    qVar12.B("video/hevc".equals(j0Var.f6183l) ? 1 : 0);
                                                    qVar12.A(iE3);
                                                    y8.b.a(jA2, qVar12, eVar2.E);
                                                } else {
                                                    iA = wVar.a(iVar3, i20, false);
                                                }
                                                eVar2.f11158z += iA;
                                                eVar2.A -= iA;
                                            }
                                            i19 = i19;
                                            wVar4 = wVar8;
                                            jVar = jVar;
                                            qVar2 = qVar3;
                                        }
                                        wVar2 = wVar4;
                                    }
                                    if (!bVar.f11172l) {
                                        i16 = bVar.d.f11243g[bVar.f11166f];
                                    } else if (lVar.f11230j[bVar.f11166f]) {
                                        i16 = 1;
                                    } else {
                                        i16 = 0;
                                    }
                                    if (bVar.a() != null) {
                                        i16 |= 1073741824;
                                    }
                                    int i213 = i16;
                                    kVarA = bVar.a();
                                    if (kVarA != null) {
                                        aVar2 = kVarA.f11220c;
                                    } else {
                                        aVar2 = null;
                                    }
                                    wVar.c(jA2, i213, eVar2.f11157y, 0, aVar2);
                                    while (!arrayDeque2.isEmpty()) {
                                        aVarRemoveFirst = arrayDeque2.removeFirst();
                                        eVar2.t -= aVarRemoveFirst.f11161c;
                                        z14 = aVarRemoveFirst.f11160b;
                                        jA3 = aVarRemoveFirst.f11159a;
                                        if (z14) {
                                            jA3 += jA2;
                                        }
                                        wVar3 = wVar2;
                                        if (wVar2 != null) {
                                            jA3 = wVar3.a(jA3);
                                        }
                                        while (i17 < r10) {
                                            wVar6.c(jA3, 1, aVarRemoveFirst.f11161c, eVar2.t, null);
                                        }
                                        wVar2 = wVar3;
                                    }
                                    if (!bVar.b()) {
                                        eVar2.x = null;
                                    }
                                }
                            } else {
                                mVar = bVar.d;
                                jVar = mVar.f11238a;
                                wVar = bVar.f11162a;
                                z13 = bVar.f11172l;
                                lVar = bVar.f11163b;
                                if (z13) {
                                    jA2 = mVar.f11242f[bVar.f11166f];
                                } else {
                                    jA2 = lVar.f11229i[bVar.f11166f];
                                }
                                if (wVar4 != null) {
                                    jA2 = wVar4.a(jA2);
                                }
                                i13 = jVar.f11216j;
                                if (i13 != 0) {
                                    wVar2 = wVar4;
                                    while (true) {
                                        i14 = eVar2.f11158z;
                                        i15 = eVar2.f11157y;
                                        if (i14 < i15) {
                                            break;
                                            break;
                                        }
                                        eVar2.f11158z += wVar.a(iVar3, i15 - i14, false);
                                    }
                                } else {
                                    qVar2 = eVar2.f11139e;
                                    bArr = qVar2.f13436a;
                                    bArr[0] = 0;
                                    bArr[1] = 0;
                                    bArr[2] = 0;
                                    i18 = i13 + 1;
                                    i19 = 4 - i13;
                                    while (eVar2.f11158z < eVar2.f11157y) {
                                        i20 = eVar2.A;
                                        ka.w wVar9 = wVar4;
                                        j0Var = jVar.f11212f;
                                        if (i20 == 0) {
                                            iVar3.readFully(bArr, i19, i18);
                                            qVar2.B(0);
                                            iC = qVar2.c();
                                            if (iC >= 1) {
                                                throw ParserException.createForMalformedContainer("Invalid NAL length", null);
                                            }
                                            eVar2.A = iC - 1;
                                            q qVar13 = eVar2.d;
                                            qVar13.B(0);
                                            wVar.b(4, qVar13);
                                            wVar.b(1, qVar2);
                                            if (eVar2.E.length > 0) {
                                                str = j0Var.f6183l;
                                                i21 = bArr[4];
                                                byte[] bArr5 = o.f13407a;
                                                if ("video/avc".equals(str)) {
                                                    qVar3 = qVar2;
                                                    if ((i21 & 31) != 6) {
                                                        z15 = true;
                                                    }
                                                    if (z15) {
                                                    }
                                                    eVar2.B = z20;
                                                    eVar2.f11158z += 5;
                                                    eVar2.f11157y += i19;
                                                    i19 = i19;
                                                } else {
                                                    qVar3 = qVar2;
                                                }
                                                if ("video/hevc".equals(str)) {
                                                }
                                                z15 = false;
                                                if (z15) {
                                                }
                                                eVar2.B = z20;
                                                eVar2.f11158z += 5;
                                                eVar2.f11157y += i19;
                                                i19 = i19;
                                            } else {
                                                qVar3 = qVar2;
                                            }
                                            eVar2.B = z20;
                                            eVar2.f11158z += 5;
                                            eVar2.f11157y += i19;
                                            i19 = i19;
                                        } else {
                                            qVar3 = qVar2;
                                            if (eVar2.B) {
                                                q qVar14 = eVar2.f11140f;
                                                qVar14.y(i20);
                                                iVar3.readFully(qVar14.f13436a, 0, eVar2.A);
                                                wVar.b(eVar2.A, qVar14);
                                                iA = eVar2.A;
                                                int iE4 = o.e(qVar14.f13438c, qVar14.f13436a);
                                                qVar14.B("video/hevc".equals(j0Var.f6183l) ? 1 : 0);
                                                qVar14.A(iE4);
                                                y8.b.a(jA2, qVar14, eVar2.E);
                                            } else {
                                                iA = wVar.a(iVar3, i20, false);
                                            }
                                            eVar2.f11158z += iA;
                                            eVar2.A -= iA;
                                        }
                                        i19 = i19;
                                        wVar4 = wVar9;
                                        jVar = jVar;
                                        qVar2 = qVar3;
                                    }
                                    wVar2 = wVar4;
                                }
                                if (!bVar.f11172l) {
                                    i16 = bVar.d.f11243g[bVar.f11166f];
                                } else if (lVar.f11230j[bVar.f11166f]) {
                                    i16 = 1;
                                } else {
                                    i16 = 0;
                                }
                                if (bVar.a() != null) {
                                    i16 |= 1073741824;
                                }
                                int i214 = i16;
                                kVarA = bVar.a();
                                if (kVarA != null) {
                                    aVar2 = kVarA.f11220c;
                                } else {
                                    aVar2 = null;
                                }
                                wVar.c(jA2, i214, eVar2.f11157y, 0, aVar2);
                                while (!arrayDeque2.isEmpty()) {
                                    aVarRemoveFirst = arrayDeque2.removeFirst();
                                    eVar2.t -= aVarRemoveFirst.f11161c;
                                    z14 = aVarRemoveFirst.f11160b;
                                    jA3 = aVarRemoveFirst.f11159a;
                                    if (z14) {
                                        jA3 += jA2;
                                    }
                                    wVar3 = wVar2;
                                    if (wVar2 != null) {
                                        jA3 = wVar3.a(jA3);
                                    }
                                    while (i17 < r10) {
                                        wVar6.c(jA3, 1, aVarRemoveFirst.f11161c, eVar2.t, null);
                                    }
                                    wVar2 = wVar3;
                                }
                                if (!bVar.b()) {
                                    eVar2.x = null;
                                }
                            }
                            eVar2.f11148n = 3;
                            z16 = true;
                        }
                        if (z16) {
                            return 0;
                        }
                    } else {
                        int size3 = sparseArray.size();
                        b bVarValueAt2 = null;
                        for (int i30 = 0; i30 < size3; i30++) {
                            l lVar4 = sparseArray.valueAt(i30).f11163b;
                            if (lVar4.f11235o) {
                                long j14 = lVar4.f11224c;
                                if (j14 < j12) {
                                    bVarValueAt2 = sparseArray.valueAt(i30);
                                    j12 = j14;
                                }
                            }
                        }
                        if (bVarValueAt2 == null) {
                            eVar2.f11148n = 3;
                        } else {
                            int position6 = (int) (j12 - iVar.getPosition());
                            if (position6 < 0) {
                                throw ParserException.createForMalformedContainer("Offset to encryption data was negative.", null);
                            }
                            iVar3.j(position6);
                            l lVar5 = bVarValueAt2.f11163b;
                            q qVar15 = lVar5.f11234n;
                            iVar3.readFully(qVar15.f13436a, 0, qVar15.f13438c);
                            qVar15.B(0);
                            lVar5.f11235o = false;
                        }
                    }
                    eVar = eVar2;
                } else {
                    int i31 = ((int) eVar2.f11150p) - eVar2.f11151q;
                    q qVar16 = eVar2.f11152r;
                    if (qVar16 != null) {
                        iVar3.readFully(qVar16.f13436a, 8, i31);
                        int i32 = eVar2.f11149o;
                        f9.a.b bVar3 = new f9.a.b(i32, qVar16);
                        long position7 = iVar.getPosition();
                        if (arrayDeque.isEmpty()) {
                            if (i32 == 1936286840) {
                                qVar16.B(8);
                                int iC3 = (qVar16.c() >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                                qVar16.C(4);
                                long jS2 = qVar16.s();
                                if (iC3 == 0) {
                                    jV = qVar16.s();
                                    jV2 = qVar16.s();
                                } else {
                                    jV = qVar16.v();
                                    jV2 = qVar16.v();
                                }
                                long j15 = jV;
                                long j16 = position7 + jV2;
                                long jE2 = z.E(j15, 1000000L, jS2);
                                qVar16.C(2);
                                int iW = qVar16.w();
                                int[] iArr = new int[iW];
                                long[] jArr = new long[iW];
                                long[] jArr2 = new long[iW];
                                long[] jArr3 = new long[iW];
                                long j17 = j15;
                                long j18 = jE2;
                                int i33 = 0;
                                while (i33 < iW) {
                                    int iC4 = qVar16.c();
                                    if ((iC4 & Integer.MIN_VALUE) != 0) {
                                        throw ParserException.createForMalformedContainer("Unhandled indirect reference", null);
                                    }
                                    long jS3 = qVar16.s();
                                    iArr[i33] = iC4 & com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                                    jArr[i33] = j16;
                                    jArr3[i33] = j18;
                                    long j19 = j17 + jS3;
                                    int i34 = iW;
                                    long[] jArr4 = jArr3;
                                    long[] jArr5 = jArr2;
                                    long jE3 = z.E(j19, 1000000L, jS2);
                                    jArr5[i33] = jE3 - jArr4[i33];
                                    qVar16.C(4);
                                    j16 += (long) iArr[i33];
                                    i33++;
                                    jArr = jArr;
                                    jArr2 = jArr5;
                                    jArr3 = jArr4;
                                    iVar3 = iVar3;
                                    iW = i34;
                                    j17 = j19;
                                    j18 = jE3;
                                }
                                iVar2 = iVar3;
                                Pair pairCreate = Pair.create(Long.valueOf(jE2), new y8.c(iArr, jArr, jArr2, jArr3));
                                eVar = this;
                                eVar.f11156w = ((Long) pairCreate.first).longValue();
                                eVar.C.u((u) pairCreate.second);
                                eVar.F = true;
                            } else {
                                iVar2 = iVar3;
                                eVar = eVar2;
                                if (i32 == 1701671783) {
                                    if (eVar.D.length != 0) {
                                        qVar16.B(8);
                                        int iC5 = (qVar16.c() >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                                        long j20 = -9223372036854775807L;
                                        if (iC5 == 0) {
                                            strL = qVar16.l();
                                            strL.getClass();
                                            strL2 = qVar16.l();
                                            strL2.getClass();
                                            long jS4 = qVar16.s();
                                            long jE4 = z.E(qVar16.s(), 1000000L, jS4);
                                            long j21 = eVar.f11156w;
                                            j20 = j21 != -9223372036854775807L ? j21 + jE4 : -9223372036854775807L;
                                            jE = z.E(qVar16.s(), 1000L, jS4);
                                            jS = qVar16.s();
                                            jA = j20;
                                            j20 = jE4;
                                        } else if (iC5 != 1) {
                                            a.a.m(46, "Skipping unsupported emsg version: ", iC5, "FragmentedMp4Extractor");
                                        } else {
                                            long jS5 = qVar16.s();
                                            jA = z.E(qVar16.v(), 1000000L, jS5);
                                            jE = z.E(qVar16.s(), 1000L, jS5);
                                            jS = qVar16.s();
                                            strL = qVar16.l();
                                            strL.getClass();
                                            strL2 = qVar16.l();
                                            strL2.getClass();
                                        }
                                        int i35 = qVar16.f13438c - qVar16.f13437b;
                                        byte[] bArr6 = new byte[i35];
                                        qVar16.b(0, i35, bArr6);
                                        a5.l lVar6 = eVar.f11144j;
                                        ((ByteArrayOutputStream) lVar6.f128a).reset();
                                        try {
                                            DataOutputStream dataOutputStream = (DataOutputStream) lVar6.f129b;
                                            dataOutputStream.writeBytes(strL);
                                            dataOutputStream.writeByte(0);
                                            DataOutputStream dataOutputStream2 = (DataOutputStream) lVar6.f129b;
                                            dataOutputStream2.writeBytes(strL2);
                                            dataOutputStream2.writeByte(0);
                                            ((DataOutputStream) lVar6.f129b).writeLong(jE);
                                            ((DataOutputStream) lVar6.f129b).writeLong(jS);
                                            ((DataOutputStream) lVar6.f129b).write(bArr6);
                                            ((DataOutputStream) lVar6.f129b).flush();
                                            q qVar17 = new q(((ByteArrayOutputStream) lVar6.f128a).toByteArray());
                                            int i36 = qVar17.f13438c - qVar17.f13437b;
                                            for (w wVar10 : eVar.D) {
                                                qVar17.B(0);
                                                wVar10.b(i36, qVar17);
                                            }
                                            if (jA == -9223372036854775807L) {
                                                aVar = new a(j20, true, i36);
                                            } else if (arrayDeque2.isEmpty()) {
                                                if (wVar4 != null) {
                                                    jA = wVar4.a(jA);
                                                }
                                                for (w wVar11 : eVar.D) {
                                                    wVar11.c(jA, 1, i36, 0, null);
                                                }
                                            } else {
                                                aVar = new a(jA, false, i36);
                                            }
                                            arrayDeque2.addLast(aVar);
                                            eVar.t += i36;
                                        } catch (IOException e4) {
                                            throw new RuntimeException(e4);
                                        }
                                    }
                                }
                                iVar3 = iVar;
                            }
                            iVar3 = iVar2;
                        } else {
                            arrayDeque.peek().f11111c.add(bVar3);
                            eVar = eVar2;
                        }
                    } else {
                        eVar = eVar2;
                        iVar3.j(i31);
                    }
                    eVar.d(iVar.getPosition());
                }
            } else {
                eVar = eVar2;
                int i37 = 2;
                int i38 = eVar.f11151q;
                q qVar18 = eVar.f11145k;
                if (i38 != 0) {
                    j10 = eVar.f11150p;
                    if (j10 == 1) {
                        iVar3.readFully(qVar18.f13436a, 8, 8);
                        eVar.f11151q += 8;
                        position = qVar18.v();
                    } else {
                        if (j10 == 0) {
                            length = iVar.getLength();
                            if (length == -1 && !arrayDeque.isEmpty()) {
                                length = arrayDeque.peek().f11110b;
                            }
                            if (length != -1) {
                                position = (length - iVar.getPosition()) + ((long) eVar.f11151q);
                            }
                        }
                        if (eVar.f11150p >= eVar.f11151q) {
                            throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
                        }
                        position2 = iVar.getPosition() - ((long) eVar.f11151q);
                        i10 = eVar.f11149o;
                        if ((i10 != 1836019558 || i10 == 1835295092) && !eVar.F) {
                            eVar.C.u(new u.b(eVar.f11155v, position2));
                            eVar.F = true;
                        }
                        if (eVar.f11149o == 1836019558) {
                            size = sparseArray.size();
                            for (i12 = 0; i12 < size; i12++) {
                                l lVar7 = sparseArray.valueAt(i12).f11163b;
                                lVar7.getClass();
                                lVar7.f11224c = position2;
                                lVar7.f11223b = position2;
                            }
                        }
                        i11 = eVar.f11149o;
                        if (i11 == 1835295092) {
                            eVar.x = null;
                            eVar.f11153s = position2 + eVar.f11150p;
                        } else {
                            qVar = null;
                            if (i11 != 1836019574 || i11 == 1953653099 || i11 == 1835297121 || i11 == 1835626086 || i11 == 1937007212 || i11 == 1836019558 || i11 == 1953653094 || i11 == 1836475768 || i11 == 1701082227) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                position3 = (iVar.getPosition() + eVar.f11150p) - 8;
                                arrayDeque.push(new f9.a.C0114a(eVar.f11149o, position3));
                                if (eVar.f11150p == eVar.f11151q) {
                                    eVar.d(position3);
                                } else {
                                    eVar.f11148n = 0;
                                    eVar.f11151q = 0;
                                }
                            } else {
                                if (i11 != 1751411826 || i11 == 1835296868 || i11 == 1836476516 || i11 == 1936286840 || i11 == 1937011556 || i11 == 1937011827 || i11 == 1668576371 || i11 == 1937011555 || i11 == 1937011578 || i11 == 1937013298 || i11 == 1937007471 || i11 == 1668232756 || i11 == 1937011571 || i11 == 1952867444 || i11 == 1952868452 || i11 == 1953196132 || i11 == 1953654136 || i11 == 1953658222 || i11 == 1886614376 || i11 == 1935763834 || i11 == 1935763823 || i11 == 1936027235 || i11 == 1970628964 || i11 == 1935828848 || i11 == 1936158820 || i11 == 1701606260 || i11 == 1835362404 || i11 == 1701671783) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z11) {
                                    if (eVar.f11151q == 8) {
                                        throw ParserException.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
                                    }
                                    j11 = eVar.f11150p;
                                    if (j11 <= 2147483647L) {
                                        throw ParserException.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
                                    }
                                    qVar = new q((int) j11);
                                    System.arraycopy(qVar18.f13436a, 0, qVar.f13436a, 0, 8);
                                } else if (eVar.f11150p > 2147483647L) {
                                    throw ParserException.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
                                }
                                eVar.f11152r = qVar;
                                i37 = 1;
                            }
                            z12 = true;
                        }
                        eVar.f11148n = i37;
                        z12 = true;
                    }
                    eVar.f11150p = position;
                    if (eVar.f11150p >= eVar.f11151q) {
                        throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
                    }
                    position2 = iVar.getPosition() - ((long) eVar.f11151q);
                    i10 = eVar.f11149o;
                    if (i10 != 1836019558) {
                        eVar.C.u(new u.b(eVar.f11155v, position2));
                        eVar.F = true;
                    } else {
                        eVar.C.u(new u.b(eVar.f11155v, position2));
                        eVar.F = true;
                    }
                    if (eVar.f11149o == 1836019558) {
                        size = sparseArray.size();
                        while (i12 < size) {
                            l lVar8 = sparseArray.valueAt(i12).f11163b;
                            lVar8.getClass();
                            lVar8.f11224c = position2;
                            lVar8.f11223b = position2;
                        }
                    }
                    i11 = eVar.f11149o;
                    if (i11 == 1835295092) {
                        eVar.x = null;
                        eVar.f11153s = position2 + eVar.f11150p;
                    } else {
                        qVar = null;
                        if (i11 != 1836019574) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (z10) {
                            position3 = (iVar.getPosition() + eVar.f11150p) - 8;
                            arrayDeque.push(new f9.a.C0114a(eVar.f11149o, position3));
                            if (eVar.f11150p == eVar.f11151q) {
                                eVar.d(position3);
                            } else {
                                eVar.f11148n = 0;
                                eVar.f11151q = 0;
                            }
                        } else {
                            if (i11 != 1751411826) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            if (z11) {
                                if (eVar.f11151q == 8) {
                                    throw ParserException.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
                                }
                                j11 = eVar.f11150p;
                                if (j11 <= 2147483647L) {
                                    throw ParserException.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
                                }
                                qVar = new q((int) j11);
                                System.arraycopy(qVar18.f13436a, 0, qVar.f13436a, 0, 8);
                            } else if (eVar.f11150p > 2147483647L) {
                                throw ParserException.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
                            }
                            eVar.f11152r = qVar;
                            i37 = 1;
                        }
                        z12 = true;
                    }
                    eVar.f11148n = i37;
                    z12 = true;
                } else if (iVar3.c(qVar18.f13436a, 0, 8, true)) {
                    eVar.f11151q = 8;
                    qVar18.B(0);
                    eVar.f11150p = qVar18.s();
                    eVar.f11149o = qVar18.c();
                    j10 = eVar.f11150p;
                    if (j10 == 1) {
                        iVar3.readFully(qVar18.f13436a, 8, 8);
                        eVar.f11151q += 8;
                        position = qVar18.v();
                    } else {
                        if (j10 == 0) {
                            length = iVar.getLength();
                            if (length == -1) {
                                length = arrayDeque.peek().f11110b;
                            }
                            if (length != -1) {
                                position = (length - iVar.getPosition()) + ((long) eVar.f11151q);
                            }
                        }
                        if (eVar.f11150p >= eVar.f11151q) {
                            throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
                        }
                        position2 = iVar.getPosition() - ((long) eVar.f11151q);
                        i10 = eVar.f11149o;
                        if (i10 != 1836019558) {
                            eVar.C.u(new u.b(eVar.f11155v, position2));
                            eVar.F = true;
                        } else {
                            eVar.C.u(new u.b(eVar.f11155v, position2));
                            eVar.F = true;
                        }
                        if (eVar.f11149o == 1836019558) {
                            size = sparseArray.size();
                            while (i12 < size) {
                                l lVar9 = sparseArray.valueAt(i12).f11163b;
                                lVar9.getClass();
                                lVar9.f11224c = position2;
                                lVar9.f11223b = position2;
                            }
                        }
                        i11 = eVar.f11149o;
                        if (i11 == 1835295092) {
                            eVar.x = null;
                            eVar.f11153s = position2 + eVar.f11150p;
                        } else {
                            qVar = null;
                            if (i11 != 1836019574) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (z10) {
                                position3 = (iVar.getPosition() + eVar.f11150p) - 8;
                                arrayDeque.push(new f9.a.C0114a(eVar.f11149o, position3));
                                if (eVar.f11150p == eVar.f11151q) {
                                    eVar.d(position3);
                                } else {
                                    eVar.f11148n = 0;
                                    eVar.f11151q = 0;
                                }
                            } else {
                                if (i11 != 1751411826) {
                                    z11 = true;
                                } else {
                                    z11 = true;
                                }
                                if (z11) {
                                    if (eVar.f11151q == 8) {
                                        throw ParserException.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
                                    }
                                    j11 = eVar.f11150p;
                                    if (j11 <= 2147483647L) {
                                        throw ParserException.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
                                    }
                                    qVar = new q((int) j11);
                                    System.arraycopy(qVar18.f13436a, 0, qVar.f13436a, 0, 8);
                                } else if (eVar.f11150p > 2147483647L) {
                                    throw ParserException.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
                                }
                                eVar.f11152r = qVar;
                                i37 = 1;
                            }
                            z12 = true;
                        }
                        eVar.f11148n = i37;
                        z12 = true;
                    }
                    eVar.f11150p = position;
                    if (eVar.f11150p >= eVar.f11151q) {
                        throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
                    }
                    position2 = iVar.getPosition() - ((long) eVar.f11151q);
                    i10 = eVar.f11149o;
                    if (i10 != 1836019558) {
                        eVar.C.u(new u.b(eVar.f11155v, position2));
                        eVar.F = true;
                    } else {
                        eVar.C.u(new u.b(eVar.f11155v, position2));
                        eVar.F = true;
                    }
                    if (eVar.f11149o == 1836019558) {
                        size = sparseArray.size();
                        while (i12 < size) {
                            l lVar10 = sparseArray.valueAt(i12).f11163b;
                            lVar10.getClass();
                            lVar10.f11224c = position2;
                            lVar10.f11223b = position2;
                        }
                    }
                    i11 = eVar.f11149o;
                    if (i11 == 1835295092) {
                        eVar.x = null;
                        eVar.f11153s = position2 + eVar.f11150p;
                    } else {
                        qVar = null;
                        if (i11 != 1836019574) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (z10) {
                            position3 = (iVar.getPosition() + eVar.f11150p) - 8;
                            arrayDeque.push(new f9.a.C0114a(eVar.f11149o, position3));
                            if (eVar.f11150p == eVar.f11151q) {
                                eVar.d(position3);
                            } else {
                                eVar.f11148n = 0;
                                eVar.f11151q = 0;
                            }
                        } else {
                            if (i11 != 1751411826) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            if (z11) {
                                if (eVar.f11151q == 8) {
                                    throw ParserException.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
                                }
                                j11 = eVar.f11150p;
                                if (j11 <= 2147483647L) {
                                    throw ParserException.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
                                }
                                qVar = new q((int) j11);
                                System.arraycopy(qVar18.f13436a, 0, qVar.f13436a, 0, 8);
                            } else if (eVar.f11150p > 2147483647L) {
                                throw ParserException.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
                            }
                            eVar.f11152r = qVar;
                            i37 = 1;
                        }
                        z12 = true;
                    }
                    eVar.f11148n = i37;
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12) {
                    return -1;
                }
            }
            eVar2 = eVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:286:0x068f  */
    /* JADX WARN: Code duplicated, block: B:298:0x06d4  */
    public final void d(long j10) throws ParserException {
        e eVar;
        ArrayList arrayList;
        int i10;
        int i11;
        ArrayList arrayList2;
        SparseArray<b> sparseArray;
        e eVar2;
        int i12;
        boolean z10;
        int i13;
        int i14;
        ArrayList arrayList3;
        b bVar;
        l lVar;
        b bVar2;
        c cVar;
        c cVar2;
        ArrayList arrayList4;
        e eVar3 = this;
        final e eVar4 = eVar3;
        while (true) {
            ArrayDeque<f9.a.C0114a> arrayDeque = eVar4.f11146l;
            if (arrayDeque.isEmpty() || arrayDeque.peek().f11110b != j10) {
                break;
            }
            f9.a.C0114a c0114aPop = arrayDeque.pop();
            int i15 = c0114aPop.f11109a;
            SparseArray<b> sparseArray2 = eVar4.f11138c;
            ArrayList arrayList5 = c0114aPop.f11111c;
            int i16 = 12;
            if (i15 == 1836019574) {
                com.google.android.exoplayer2.drm.b bVarA = a(arrayList5);
                f9.a.C0114a c0114aB = c0114aPop.b(1836475768);
                c0114aB.getClass();
                SparseArray sparseArray3 = new SparseArray();
                ArrayList arrayList6 = c0114aB.f11111c;
                int size = arrayList6.size();
                int i17 = 0;
                long jS = -9223372036854775807L;
                while (i17 < size) {
                    f9.a.b bVar3 = (f9.a.b) arrayList6.get(i17);
                    int i18 = bVar3.f11109a;
                    q qVar = bVar3.f11112b;
                    if (i18 == 1953654136) {
                        qVar.B(i16);
                        arrayList4 = arrayList6;
                        Pair pairCreate = Pair.create(Integer.valueOf(qVar.c()), new c(qVar.c() - 1, qVar.c(), qVar.c(), qVar.c()));
                        sparseArray3.put(((Integer) pairCreate.first).intValue(), (c) pairCreate.second);
                    } else {
                        arrayList4 = arrayList6;
                        if (i18 == 1835362404) {
                            qVar.B(8);
                            jS = ((qVar.c() >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC) == 0 ? qVar.s() : qVar.v();
                        }
                    }
                    i17++;
                    arrayList6 = arrayList4;
                    i16 = 12;
                }
                ArrayList arrayListE = f9.b.e(c0114aPop, new y8.q(), jS, bVarA, (eVar4.f11136a & 16) != 0, false, new com.google.common.base.c() { // from class: f9.d
                    @Override // com.google.common.base.c
                    public final Object apply(Object obj) {
                        j jVar = (j) obj;
                        this.f11135a.getClass();
                        return jVar;
                    }
                });
                int size2 = arrayListE.size();
                if (sparseArray2.size() == 0) {
                    for (int i19 = 0; i19 < size2; i19++) {
                        m mVar = (m) arrayListE.get(i19);
                        j jVar = mVar.f11238a;
                        w wVarR = eVar4.C.r(i19, jVar.f11209b);
                        int size3 = sparseArray3.size();
                        int i20 = jVar.f11208a;
                        if (size3 == 1) {
                            cVar2 = (c) sparseArray3.valueAt(0);
                        } else {
                            cVar2 = (c) sparseArray3.get(i20);
                            cVar2.getClass();
                        }
                        sparseArray2.put(i20, new b(wVarR, mVar, cVar2));
                        eVar4.f11155v = Math.max(eVar4.f11155v, jVar.f11211e);
                    }
                    eVar4.C.m();
                } else {
                    ka.a.e(sparseArray2.size() == size2);
                    for (int i21 = 0; i21 < size2; i21++) {
                        m mVar2 = (m) arrayListE.get(i21);
                        j jVar2 = mVar2.f11238a;
                        b bVar4 = sparseArray2.get(jVar2.f11208a);
                        if (sparseArray3.size() == 1) {
                            cVar = (c) sparseArray3.valueAt(0);
                        } else {
                            cVar = (c) sparseArray3.get(jVar2.f11208a);
                            cVar.getClass();
                        }
                        bVar4.d = mVar2;
                        bVar4.f11165e = cVar;
                        bVar4.f11162a.d(mVar2.f11238a.f11212f);
                        bVar4.d();
                    }
                }
                eVar = eVar3;
            } else if (i15 == 1836019558) {
                ArrayList arrayList7 = c0114aPop.d;
                int size4 = arrayList7.size();
                e eVar5 = eVar4;
                int i22 = 0;
                while (i22 < size4) {
                    f9.a.C0114a c0114a = (f9.a.C0114a) arrayList7.get(i22);
                    if (c0114a.f11109a == 1953653094) {
                        f9.a.b bVarC = c0114a.c(1952868452);
                        bVarC.getClass();
                        q qVar2 = bVarC.f11112b;
                        qVar2.B(8);
                        int iC = qVar2.c() & 16777215;
                        b bVar5 = sparseArray2.get(qVar2.c());
                        if (bVar5 == null) {
                            c0114a = c0114a;
                            bVar5 = null;
                        } else {
                            int i23 = iC & 1;
                            l lVar2 = bVar5.f11163b;
                            if (i23 != 0) {
                                long jV = qVar2.v();
                                lVar2.f11223b = jV;
                                lVar2.f11224c = jV;
                            }
                            c cVar3 = bVar5.f11165e;
                            lVar2.f11222a = new c((iC & 2) != 0 ? qVar2.c() - 1 : cVar3.f11132a, (iC & 8) != 0 ? qVar2.c() : cVar3.f11133b, (iC & 16) != 0 ? qVar2.c() : cVar3.f11134c, (iC & 32) != 0 ? qVar2.c() : cVar3.d);
                        }
                        if (bVar5 != null) {
                            l lVar3 = bVar5.f11163b;
                            long jV2 = lVar3.f11236p;
                            boolean z11 = lVar3.f11237q;
                            bVar5.d();
                            bVar5.f11172l = true;
                            f9.a.C0114a c0114a2 = c0114a;
                            f9.a.b bVarC2 = c0114a2.c(1952867444);
                            int i24 = eVar5.f11136a;
                            if (bVarC2 != null && (i24 & 2) == 0) {
                                q qVar3 = bVarC2.f11112b;
                                qVar3.B(8);
                                jV2 = ((qVar3.c() >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC) == 1 ? qVar3.v() : qVar3.s();
                                z11 = true;
                            }
                            lVar3.f11236p = jV2;
                            lVar3.f11237q = z11;
                            ArrayList arrayList8 = c0114a2.f11111c;
                            int size5 = arrayList8.size();
                            int i25 = 0;
                            int i26 = 0;
                            int i27 = 0;
                            while (true) {
                                i12 = 1953658222;
                                if (i25 >= size5) {
                                    break;
                                }
                                ArrayList arrayList9 = arrayList7;
                                f9.a.b bVar6 = (f9.a.b) arrayList8.get(i25);
                                int i28 = size4;
                                if (bVar6.f11109a == 1953658222) {
                                    q qVar4 = bVar6.f11112b;
                                    qVar4.B(12);
                                    int iU = qVar4.u();
                                    if (iU > 0) {
                                        i27 += iU;
                                        i26++;
                                    }
                                }
                                i25++;
                                size4 = i28;
                                arrayList7 = arrayList9;
                            }
                            arrayList = arrayList7;
                            i10 = size4;
                            bVar5.f11168h = 0;
                            bVar5.f11167g = 0;
                            bVar5.f11166f = 0;
                            lVar3.d = i26;
                            lVar3.f11225e = i27;
                            if (lVar3.f11227g.length < i26) {
                                lVar3.f11226f = new long[i26];
                                lVar3.f11227g = new int[i26];
                            }
                            if (lVar3.f11228h.length < i27) {
                                int i29 = (i27 * ShapeTypes.ELLIPSE_RIBBON_2) / 100;
                                lVar3.f11228h = new int[i29];
                                lVar3.f11229i = new long[i29];
                                lVar3.f11230j = new boolean[i29];
                                lVar3.f11232l = new boolean[i29];
                            }
                            int i30 = 0;
                            int i31 = 0;
                            int i32 = 0;
                            while (true) {
                                long j11 = 0;
                                if (i30 >= size5) {
                                    l lVar4 = lVar3;
                                    i11 = i22;
                                    arrayList2 = arrayList5;
                                    ArrayList arrayList10 = arrayList8;
                                    f9.a.C0114a c0114a3 = c0114a2;
                                    sparseArray = sparseArray2;
                                    j jVar3 = bVar5.d.f11238a;
                                    c cVar4 = lVar4.f11222a;
                                    cVar4.getClass();
                                    k[] kVarArr = jVar3.f11217k;
                                    k kVar = kVarArr == null ? null : kVarArr[cVar4.f11132a];
                                    f9.a.b bVarC3 = c0114a3.c(1935763834);
                                    if (bVarC3 != null) {
                                        kVar.getClass();
                                        q qVar5 = bVarC3.f11112b;
                                        qVar5.B(8);
                                        if ((qVar5.c() & 16777215 & 1) == 1) {
                                            qVar5.C(8);
                                        }
                                        int iR = qVar5.r();
                                        int iU2 = qVar5.u();
                                        int i33 = lVar4.f11225e;
                                        if (iU2 > i33) {
                                            StringBuilder sb2 = new StringBuilder(78);
                                            sb2.append("Saiz sample count ");
                                            sb2.append(iU2);
                                            sb2.append(" is greater than fragment sample count");
                                            sb2.append(i33);
                                            throw ParserException.createForMalformedContainer(sb2.toString(), null);
                                        }
                                        int i34 = kVar.d;
                                        if (iR == 0) {
                                            boolean[] zArr = lVar4.f11232l;
                                            i13 = 0;
                                            for (int i35 = 0; i35 < iU2; i35++) {
                                                int iR2 = qVar5.r();
                                                i13 += iR2;
                                                zArr[i35] = iR2 > i34;
                                            }
                                            z10 = false;
                                        } else {
                                            boolean z12 = iR > i34;
                                            z10 = false;
                                            i13 = (iR * iU2) + 0;
                                            Arrays.fill(lVar4.f11232l, 0, iU2, z12);
                                        }
                                        Arrays.fill(lVar4.f11232l, iU2, lVar4.f11225e, z10);
                                        if (i13 > 0) {
                                            lVar4.f11234n.y(i13);
                                            lVar4.f11231k = true;
                                            lVar4.f11235o = true;
                                        }
                                    }
                                    f9.a.b bVarC4 = c0114a3.c(1935763823);
                                    if (bVarC4 != null) {
                                        q qVar6 = bVarC4.f11112b;
                                        qVar6.B(8);
                                        int iC2 = qVar6.c();
                                        if ((16777215 & iC2 & 1) == 1) {
                                            qVar6.C(8);
                                        }
                                        int iU3 = qVar6.u();
                                        if (iU3 != 1) {
                                            StringBuilder sb3 = new StringBuilder(40);
                                            sb3.append("Unexpected saio entry count: ");
                                            sb3.append(iU3);
                                            throw ParserException.createForMalformedContainer(sb3.toString(), null);
                                        }
                                        lVar4.f11224c += ((iC2 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC) == 0 ? qVar6.s() : qVar6.v();
                                    }
                                    byte[] bArr = null;
                                    f9.a.b bVarC5 = c0114a3.c(1936027235);
                                    if (bVarC5 != null) {
                                        c(bVarC5.f11112b, 0, lVar4);
                                    }
                                    String str = kVar != null ? kVar.f11219b : null;
                                    q qVar7 = null;
                                    q qVar8 = null;
                                    int i36 = 0;
                                    while (i36 < arrayList10.size()) {
                                        ArrayList arrayList11 = arrayList10;
                                        f9.a.b bVar7 = (f9.a.b) arrayList11.get(i36);
                                        q qVar9 = bVar7.f11112b;
                                        int i37 = bVar7.f11109a;
                                        if (i37 == 1935828848) {
                                            qVar9.B(12);
                                            if (qVar9.c() == 1936025959) {
                                                qVar7 = qVar9;
                                            }
                                        } else if (i37 == 1936158820) {
                                            qVar9.B(12);
                                            if (qVar9.c() == 1936025959) {
                                                qVar8 = qVar9;
                                            }
                                        }
                                        i36++;
                                        arrayList10 = arrayList11;
                                    }
                                    ArrayList arrayList12 = arrayList10;
                                    if (qVar7 != null && qVar8 != null) {
                                        qVar7.B(8);
                                        int iC3 = (qVar7.c() >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                                        qVar7.C(4);
                                        if (iC3 == 1) {
                                            qVar7.C(4);
                                        }
                                        if (qVar7.c() != 1) {
                                            throw ParserException.createForUnsupportedContainerFeature("Entry count in sbgp != 1 (unsupported).");
                                        }
                                        qVar8.B(8);
                                        int iC4 = (qVar8.c() >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                                        qVar8.C(4);
                                        if (iC4 == 1) {
                                            if (qVar8.s() == 0) {
                                                throw ParserException.createForUnsupportedContainerFeature("Variable length description in sgpd found (unsupported)");
                                            }
                                        } else if (iC4 >= 2) {
                                            qVar8.C(4);
                                        }
                                        if (qVar8.s() != 1) {
                                            throw ParserException.createForUnsupportedContainerFeature("Entry count in sgpd != 1 (unsupported).");
                                        }
                                        qVar8.C(1);
                                        int iR3 = qVar8.r();
                                        int i38 = (iR3 & 240) >> 4;
                                        int i39 = iR3 & 15;
                                        boolean z13 = qVar8.r() == 1;
                                        if (z13) {
                                            int iR4 = qVar8.r();
                                            byte[] bArr2 = new byte[16];
                                            qVar8.b(0, 16, bArr2);
                                            if (iR4 == 0) {
                                                int iR5 = qVar8.r();
                                                bArr = new byte[iR5];
                                                qVar8.b(0, iR5, bArr);
                                            }
                                            lVar4.f11231k = true;
                                            lVar4.f11233m = new k(z13, str, iR4, bArr2, i38, i39, bArr);
                                        }
                                    }
                                    int size6 = arrayList12.size();
                                    for (int i40 = 0; i40 < size6; i40++) {
                                        f9.a.b bVar8 = (f9.a.b) arrayList12.get(i40);
                                        if (bVar8.f11109a == 1970628964) {
                                            q qVar10 = bVar8.f11112b;
                                            qVar10.B(8);
                                            byte[] bArr3 = this.f11141g;
                                            qVar10.b(0, 16, bArr3);
                                            if (Arrays.equals(bArr3, G)) {
                                                c(qVar10, 16, lVar4);
                                            }
                                        }
                                    }
                                    eVar2 = this;
                                    eVar4 = eVar2;
                                    eVar5 = eVar4;
                                    break;
                                }
                                f9.a.b bVar9 = (f9.a.b) arrayList8.get(i30);
                                if (bVar9.f11109a == i12) {
                                    int i41 = i32 + 1;
                                    q qVar11 = bVar9.f11112b;
                                    qVar11.B(8);
                                    int iC5 = qVar11.c() & 16777215;
                                    j jVar4 = bVar5.d.f11238a;
                                    c cVar5 = lVar3.f11222a;
                                    int i42 = z.f13456a;
                                    lVar3.f11227g[i32] = qVar11.u();
                                    long[] jArr = lVar3.f11226f;
                                    long j12 = lVar3.f11223b;
                                    jArr[i32] = j12;
                                    if ((iC5 & 1) != 0) {
                                        jArr[i32] = j12 + ((long) qVar11.c());
                                    }
                                    boolean z14 = (iC5 & 4) != 0;
                                    int iC6 = cVar5.d;
                                    if (z14) {
                                        iC6 = qVar11.c();
                                    }
                                    boolean z15 = (iC5 & 256) != 0;
                                    boolean z16 = (iC5 & 512) != 0;
                                    boolean z17 = (iC5 & 1024) != 0;
                                    boolean z18 = (iC5 & 2048) != 0;
                                    long[] jArr2 = jVar4.f11214h;
                                    int i43 = iC6;
                                    if (jArr2 != null) {
                                        arrayList3 = arrayList8;
                                        if (jArr2.length == 1 && jArr2[0] == 0) {
                                            j11 = jVar4.f11215i[0];
                                        }
                                    } else {
                                        arrayList3 = arrayList8;
                                    }
                                    int[] iArr = lVar3.f11228h;
                                    long[] jArr3 = lVar3.f11229i;
                                    boolean[] zArr2 = lVar3.f11230j;
                                    boolean z19 = jVar4.f11209b == 2 && (i24 & 1) != 0;
                                    int i44 = lVar3.f11227g[i32] + i31;
                                    b bVar10 = bVar5;
                                    long j13 = jVar4.f11210c;
                                    lVar = lVar3;
                                    long j14 = lVar3.f11236p;
                                    int i45 = i31;
                                    while (i45 < i44) {
                                        int iC7 = z15 ? qVar11.c() : cVar5.f11133b;
                                        int i46 = i24;
                                        int i47 = i44;
                                        if (iC7 < 0) {
                                            StringBuilder sb4 = new StringBuilder(38);
                                            sb4.append("Unexpected negative value: ");
                                            sb4.append(iC7);
                                            throw ParserException.createForMalformedContainer(sb4.toString(), null);
                                        }
                                        int iC8 = z16 ? qVar11.c() : cVar5.f11134c;
                                        if (iC8 < 0) {
                                            StringBuilder sb5 = new StringBuilder(38);
                                            sb5.append("Unexpected negative value: ");
                                            sb5.append(iC8);
                                            throw ParserException.createForMalformedContainer(sb5.toString(), null);
                                        }
                                        int iC9 = z17 ? qVar11.c() : (i45 == 0 && z14) ? i43 : cVar5.d;
                                        long jE = z.E((((long) (z18 ? qVar11.c() : 0)) + j14) - j11, 1000000L, j13);
                                        jArr3[i45] = jE;
                                        q qVar12 = qVar11;
                                        if (lVar.f11237q) {
                                            bVar2 = bVar10;
                                        } else {
                                            bVar2 = bVar10;
                                            jArr3[i45] = jE + bVar2.d.f11244h;
                                        }
                                        iArr[i45] = iC8;
                                        zArr2[i45] = ((iC9 >> 16) & 1) == 0 && (!z19 || i45 == 0);
                                        j14 += (long) iC7;
                                        i45++;
                                        bVar10 = bVar2;
                                        qVar11 = qVar12;
                                        cVar5 = cVar5;
                                        z18 = z18;
                                        z15 = z15;
                                        i24 = i46;
                                        i44 = i47;
                                        z14 = z14;
                                        z16 = z16;
                                        z17 = z17;
                                    }
                                    i14 = i24;
                                    int i48 = i44;
                                    bVar = bVar10;
                                    lVar.f11236p = j14;
                                    i32 = i41;
                                    i31 = i48;
                                } else {
                                    i30 = i30;
                                    i14 = i24;
                                    arrayList3 = arrayList8;
                                    bVar = bVar5;
                                    lVar = lVar3;
                                }
                                i30++;
                                bVar5 = bVar;
                                lVar3 = lVar;
                                size5 = size5;
                                sparseArray2 = sparseArray2;
                                arrayList5 = arrayList5;
                                i22 = i22;
                                arrayList8 = arrayList3;
                                c0114a2 = c0114a2;
                                i24 = i14;
                                i12 = 1953658222;
                            }
                        } else {
                            arrayList = arrayList7;
                            i10 = size4;
                            i11 = i22;
                            arrayList2 = arrayList5;
                            sparseArray = sparseArray2;
                            eVar2 = eVar3;
                        }
                    } else {
                        arrayList = arrayList7;
                        i10 = size4;
                        i11 = i22;
                        arrayList2 = arrayList5;
                        sparseArray = sparseArray2;
                        eVar2 = eVar3;
                    }
                    i22 = i11 + 1;
                    eVar3 = eVar2;
                    size4 = i10;
                    arrayList7 = arrayList;
                    sparseArray2 = sparseArray;
                    arrayList5 = arrayList2;
                }
                ArrayList arrayList13 = arrayList5;
                SparseArray<b> sparseArray4 = sparseArray2;
                eVar = eVar3;
                com.google.android.exoplayer2.drm.b bVarA2 = a(arrayList13);
                if (bVarA2 != null) {
                    int size7 = sparseArray4.size();
                    int i49 = 0;
                    while (i49 < size7) {
                        SparseArray<b> sparseArray5 = sparseArray4;
                        b bVarValueAt = sparseArray5.valueAt(i49);
                        j jVar5 = bVarValueAt.d.f11238a;
                        c cVar6 = bVarValueAt.f11163b.f11222a;
                        int i50 = z.f13456a;
                        int i51 = cVar6.f11132a;
                        k[] kVarArr2 = jVar5.f11217k;
                        k kVar2 = kVarArr2 == null ? null : kVarArr2[i51];
                        com.google.android.exoplayer2.drm.b bVarL = bVarA2.l(kVar2 != null ? kVar2.f11219b : null);
                        j0 j0Var = bVarValueAt.d.f11238a.f11212f;
                        j0Var.getClass();
                        j0.a aVar = new j0.a(j0Var);
                        aVar.f6208n = bVarL;
                        bVarValueAt.f11162a.d(new j0(aVar));
                        i49++;
                        sparseArray4 = sparseArray5;
                    }
                }
                SparseArray<b> sparseArray6 = sparseArray4;
                if (eVar5.f11154u != -9223372036854775807L) {
                    int size8 = sparseArray6.size();
                    for (int i52 = 0; i52 < size8; i52++) {
                        b bVarValueAt2 = sparseArray6.valueAt(i52);
                        long j15 = eVar5.f11154u;
                        int i53 = bVarValueAt2.f11166f;
                        while (true) {
                            l lVar5 = bVarValueAt2.f11163b;
                            if (i53 >= lVar5.f11225e || lVar5.f11229i[i53] >= j15) {
                                break;
                            }
                            if (lVar5.f11230j[i53]) {
                                bVarValueAt2.f11169i = i53;
                            }
                            i53++;
                        }
                    }
                    eVar5.f11154u = -9223372036854775807L;
                }
            } else {
                eVar = eVar3;
                if (!arrayDeque.isEmpty()) {
                    arrayDeque.peek().d.add(c0114aPop);
                }
            }
            eVar3 = eVar;
        }
        e eVar6 = eVar3;
        eVar6.f11148n = 0;
        eVar6.f11151q = 0;
    }

    @Override // y8.h
    public final boolean e(y8.i iVar) {
        return a0.b.s(iVar, true, false);
    }

    @Override // y8.h
    public final void f(long j10, long j11) {
        SparseArray<b> sparseArray = this.f11138c;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            sparseArray.valueAt(i10).d();
        }
        this.f11147m.clear();
        this.t = 0;
        this.f11154u = j11;
        this.f11146l.clear();
        this.f11148n = 0;
        this.f11151q = 0;
    }

    @Override // y8.h
    public final void g(y8.j jVar) {
        int i10;
        this.C = jVar;
        int i11 = 0;
        this.f11148n = 0;
        this.f11151q = 0;
        w[] wVarArr = new w[2];
        this.D = wVarArr;
        int i12 = 100;
        if ((this.f11136a & 4) != 0) {
            wVarArr[0] = jVar.r(100, 5);
            i10 = 1;
            i12 = 101;
        } else {
            i10 = 0;
        }
        w[] wVarArr2 = (w[]) z.C(i10, this.D);
        this.D = wVarArr2;
        for (w wVar : wVarArr2) {
            wVar.d(H);
        }
        List<j0> list = this.f11137b;
        this.E = new w[list.size()];
        while (i11 < this.E.length) {
            w wVarR = this.C.r(i12, 3);
            wVarR.d(list.get(i11));
            this.E[i11] = wVarR;
            i11++;
            i12++;
        }
    }

    @Override // y8.h
    public final void release() {
    }

    public e(int i10, ka.w wVar, List list) {
        this.f11136a = i10;
        this.f11143i = wVar;
        this.f11137b = Collections.unmodifiableList(list);
        this.f11144j = new a5.l();
        this.f11145k = new q(16);
        this.d = new q(o.f13407a);
        this.f11139e = new q(5);
        this.f11140f = new q();
        byte[] bArr = new byte[16];
        this.f11141g = bArr;
        this.f11142h = new q(bArr);
        this.f11146l = new ArrayDeque<>();
        this.f11147m = new ArrayDeque<>();
        this.f11138c = new SparseArray<>();
        this.f11155v = -9223372036854775807L;
        this.f11154u = -9223372036854775807L;
        this.f11156w = -9223372036854775807L;
        this.C = y8.j.W;
        this.D = new w[0];
        this.E = new w[0];
    }
}
