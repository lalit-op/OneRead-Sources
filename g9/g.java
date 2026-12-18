package g9;

import alldocumentreader.office.viewer.filereader.utils.o;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.google.android.exoplayer2.j0;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import ka.q;
import ka.z;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import y8.y;

/* JADX INFO: loaded from: classes.dex */
public final class g extends h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final byte[] f11588n = {Field.AUTOTEXT, 112, 117, 115, Field.NOTEREF, 101, 97, 100};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final byte[] f11589o = {Field.AUTOTEXT, 112, 117, 115, Field.ADVANCE, 97, 103, 115};

    public static boolean e(q qVar, byte[] bArr) {
        int i10 = qVar.f13438c;
        int i11 = qVar.f13437b;
        if (i10 - i11 < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        qVar.b(0, bArr.length, bArr2);
        qVar.B(i11);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // g9.h
    public final long b(q qVar) {
        int i10;
        int i11;
        byte[] bArr = qVar.f13436a;
        int i12 = bArr[0] & 255;
        int i13 = i12 & 3;
        if (i13 != 0) {
            i10 = 2;
            if (i13 != 1 && i13 != 2) {
                i10 = bArr[1] & Field.BARCODE;
            }
        } else {
            i10 = 1;
        }
        int i14 = i12 >> 3;
        int i15 = i14 & 3;
        if (i14 >= 16) {
            i11 = 2500 << i15;
        } else if (i14 >= 12) {
            i11 = Constants.CP_MAC_ROMAN << (i15 & 1);
        } else {
            i11 = i15 == 3 ? 60000 : Constants.CP_MAC_ROMAN << i15;
        }
        return (((long) this.f11597i) * (((long) i10) * ((long) i11))) / 1000000;
    }

    @Override // g9.h
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    public final boolean c(q qVar, long j10, h.a aVar) {
        j0 j0Var;
        if (e(qVar, f11588n)) {
            byte[] bArrCopyOf = Arrays.copyOf(qVar.f13436a, qVar.f13438c);
            int i10 = bArrCopyOf[9] & 255;
            ArrayList arrayListD = o.d(bArrCopyOf);
            ka.a.e(aVar.f11602a == null);
            j0.a aVar2 = new j0.a();
            aVar2.f6205k = "audio/opus";
            aVar2.x = i10;
            aVar2.f6217y = 48000;
            aVar2.f6207m = arrayListD;
            j0Var = new j0(aVar2);
        } else {
            if (!e(qVar, f11589o)) {
                ka.a.f(aVar.f11602a);
                return false;
            }
            ka.a.f(aVar.f11602a);
            qVar.C(8);
            k9.a aVarA = y.a(ImmutableList.copyOf(y.b(qVar, false, false).f19039a));
            if (aVarA == null) {
                return true;
            }
            j0 j0Var2 = aVar.f11602a;
            j0Var2.getClass();
            j0.a aVar3 = new j0.a(j0Var2);
            k9.a aVar4 = aVar.f11602a.f6181j;
            if (aVar4 != null) {
                k9.a.b[] bVarArr = aVar4.f13366a;
                if (bVarArr.length != 0) {
                    int i11 = z.f13456a;
                    k9.a.b[] bVarArr2 = aVarA.f13366a;
                    Object[] objArrCopyOf = Arrays.copyOf(bVarArr2, bVarArr2.length + bVarArr.length);
                    System.arraycopy(bVarArr, 0, objArrCopyOf, bVarArr2.length, bVarArr.length);
                    aVarA = new k9.a((k9.a.b[]) objArrCopyOf);
                }
            }
            aVar3.f6203i = aVarA;
            j0Var = new j0(aVar3);
        }
        aVar.f11602a = j0Var;
        return true;
    }
}
