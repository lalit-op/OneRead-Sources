package l6;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonReader.a f13746a = JsonReader.a.a("k", "x", "y");

    public static aa.c a(com.airbnb.lottie.parser.moshi.a aVar, c6.e eVar) {
        ArrayList arrayList = new ArrayList();
        if (aVar.J() == JsonReader.Token.BEGIN_ARRAY) {
            aVar.a();
            while (aVar.r()) {
                arrayList.add(new f6.h(eVar, n.a(aVar, eVar, m6.g.c(), a0.b.J, aVar.J() == JsonReader.Token.BEGIN_OBJECT)));
            }
            aVar.h();
            o.b(arrayList);
        } else {
            arrayList.add(new n6.a(m.b(aVar, m6.g.c())));
        }
        return new aa.c(arrayList);
    }

    public static i6.j b(com.airbnb.lottie.parser.moshi.a aVar, c6.e eVar) {
        aVar.b();
        aa.c cVarA = null;
        i6.b bVarY = null;
        i6.b bVarY2 = null;
        boolean z10 = false;
        while (aVar.J() != JsonReader.Token.END_OBJECT) {
            int iN = aVar.N(f13746a);
            if (iN == 0) {
                cVarA = a(aVar, eVar);
            } else if (iN != 1) {
                if (iN != 2) {
                    aVar.P();
                    aVar.R();
                } else if (aVar.J() == JsonReader.Token.STRING) {
                    aVar.R();
                    z10 = true;
                } else {
                    bVarY2 = rb.a.Y(aVar, eVar, true);
                }
            } else if (aVar.J() == JsonReader.Token.STRING) {
                aVar.R();
                z10 = true;
            } else {
                bVarY = rb.a.Y(aVar, eVar, true);
            }
        }
        aVar.m();
        if (z10) {
            eVar.a("Lottie doesn't support expressions.");
        }
        return cVarA != null ? cVarA : new i6.g(bVarY, bVarY2);
    }
}
