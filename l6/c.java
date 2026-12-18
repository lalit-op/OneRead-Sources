package l6;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonEncodingException;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.google.ads.ADRequestList;
import java.io.EOFException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonReader.a f13752a = JsonReader.a.a("a", "p", ADRequestList.SELF, "rz", ADRequestList.ORDER_R, "o", "so", "eo", "sk", "sa");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JsonReader.a f13753b = JsonReader.a.a("k");

    /* JADX WARN: Code duplicated, block: B:114:0x0220  */
    /* JADX WARN: Code duplicated, block: B:115:0x0223  */
    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    /* JADX WARN: Code duplicated, block: B:23:0x009f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c8  */
    /* JADX WARN: Multi-variable type inference failed */
    public static i6.i a(com.airbnb.lottie.parser.moshi.a aVar, c6.e eVar) throws JsonEncodingException, EOFException {
        boolean z10;
        i6.b bVar;
        boolean z11;
        i6.b bVar2;
        i6.f fVar;
        i6.b bVar3;
        i6.j jVar;
        i6.b bVarY;
        i6.b bVar4;
        boolean z12 = false;
        boolean z13 = aVar.J() == JsonReader.Token.BEGIN_OBJECT;
        if (z13) {
            aVar.b();
        }
        i6.b bVar5 = null;
        i6.f fVar2 = null;
        i6.j jVarB = null;
        i6.b bVarY2 = null;
        i6.b bVarY3 = null;
        aa.c cVarA = null;
        i6.d dVarZ = null;
        i6.b bVarY4 = null;
        i6.b bVarY5 = null;
        while (aVar.r()) {
            switch (aVar.N(f13752a)) {
                case 0:
                    fVar = fVar2;
                    bVar3 = bVarY2;
                    jVar = jVarB;
                    aVar.b();
                    while (aVar.r()) {
                        if (aVar.N(f13753b) != 0) {
                            aVar.P();
                            aVar.R();
                        } else {
                            cVarA = a.a(aVar, eVar);
                        }
                    }
                    aVar.m();
                    fVar2 = fVar;
                    jVarB = jVar;
                    bVarY2 = bVar3;
                    z12 = false;
                    break;
                case 1:
                    bVar3 = bVarY2;
                    jVarB = a.b(aVar, eVar);
                    bVarY2 = bVar3;
                    z12 = false;
                    break;
                case 2:
                    bVar3 = bVarY2;
                    jVar = jVarB;
                    fVar2 = new i6.f(o.a(1.0f, eVar, w.f13787a, aVar));
                    jVarB = jVar;
                    bVarY2 = bVar3;
                    z12 = false;
                    break;
                case 3:
                    eVar.a("Lottie doesn't support 3D layers.");
                    bVarY = rb.a.Y(aVar, eVar, z12);
                    if (((List) bVarY.f12388b).isEmpty()) {
                        bVar4 = bVarY;
                        fVar = fVar2;
                        bVar3 = bVarY2;
                        jVar = jVarB;
                        ((List) bVarY.f12388b).add(new n6.a(eVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(eVar.f4912l)));
                    } else {
                        bVar4 = bVarY;
                        fVar = fVar2;
                        bVar3 = bVarY2;
                        jVar = jVarB;
                        if (((n6.a) ((List) bVar4.f12388b).get(0)).f14781b == 0) {
                            ((List) bVar4.f12388b).set(0, new n6.a(eVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(eVar.f4912l)));
                        }
                    }
                    bVar5 = bVar4;
                    fVar2 = fVar;
                    jVarB = jVar;
                    bVarY2 = bVar3;
                    z12 = false;
                    break;
                case 4:
                    bVarY = rb.a.Y(aVar, eVar, z12);
                    if (((List) bVarY.f12388b).isEmpty()) {
                        bVar4 = bVarY;
                        fVar = fVar2;
                        bVar3 = bVarY2;
                        jVar = jVarB;
                        ((List) bVarY.f12388b).add(new n6.a(eVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(eVar.f4912l)));
                    } else {
                        bVar4 = bVarY;
                        fVar = fVar2;
                        bVar3 = bVarY2;
                        jVar = jVarB;
                        if (((n6.a) ((List) bVar4.f12388b).get(0)).f14781b == 0) {
                            ((List) bVar4.f12388b).set(0, new n6.a(eVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(eVar.f4912l)));
                        }
                    }
                    bVar5 = bVar4;
                    fVar2 = fVar;
                    jVarB = jVar;
                    bVarY2 = bVar3;
                    z12 = false;
                    break;
                case 5:
                    dVarZ = rb.a.Z(aVar, eVar);
                    break;
                case 6:
                    bVarY4 = rb.a.Y(aVar, eVar, z12);
                    break;
                case 7:
                    bVarY5 = rb.a.Y(aVar, eVar, z12);
                    break;
                case 8:
                    bVarY3 = rb.a.Y(aVar, eVar, z12);
                    break;
                case 9:
                    bVarY2 = rb.a.Y(aVar, eVar, z12);
                    break;
                default:
                    bVar3 = bVarY2;
                    aVar.P();
                    aVar.R();
                    bVarY2 = bVar3;
                    z12 = false;
                    break;
            }
        }
        i6.f fVar3 = fVar2;
        i6.b bVar6 = bVarY2;
        i6.j jVar2 = jVarB;
        if (z13) {
            aVar.m();
        }
        if (cVarA == null || (cVarA.g() && ((PointF) ((n6.a) cVarA.f255a.get(0)).f14781b).equals(0.0f, 0.0f))) {
            cVarA = null;
        }
        i6.j jVar3 = jVar2 == null || (!(jVar2 instanceof i6.g) && jVar2.g() && ((PointF) ((n6.a) jVar2.f().get(0)).f14781b).equals(0.0f, 0.0f)) ? null : jVar2;
        if (bVar5 == null || (bVar5.g() && ((Float) ((n6.a) ((List) bVar5.f12388b).get(0)).f14781b).floatValue() == 0.0f)) {
            bVar5 = null;
        }
        if (fVar3 != null) {
            if (fVar3.g()) {
                n6.d dVar = (n6.d) ((n6.a) ((List) fVar3.f12388b).get(0)).f14781b;
                z10 = (dVar.f14798a > 1.0f ? 1 : (dVar.f14798a == 1.0f ? 0 : -1)) == 0 && (dVar.f14799b > 1.0f ? 1 : (dVar.f14799b == 1.0f ? 0 : -1)) == 0;
            }
        }
        i6.f fVar4 = z10 ? null : fVar3;
        if (bVarY3 == null || (bVarY3.g() && ((Float) ((n6.a) ((List) bVarY3.f12388b).get(0)).f14781b).floatValue() == 0.0f)) {
            bVarY3 = null;
        }
        if (bVar6 != null) {
            bVar = bVar6;
            z11 = bVar6.g() && ((Float) ((n6.a) ((List) bVar.f12388b).get(0)).f14781b).floatValue() == 0.0f;
            if (z11) {
                bVar2 = null;
            } else {
                bVar2 = bVar;
            }
            return new i6.i(cVarA, jVar3, fVar4, bVar5, dVarZ, bVarY4, bVarY5, bVarY3, bVar2);
        }
        bVar = bVar6;
        if (z11) {
            bVar2 = null;
        } else {
            bVar2 = bVar;
        }
        return new i6.i(cVarA, jVar3, fVar4, bVar5, dVarZ, bVarY4, bVarY5, bVarY3, bVar2);
    }
}
