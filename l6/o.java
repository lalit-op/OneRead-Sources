package l6;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonReader.a f13774a = JsonReader.a.a("k");

    public static ArrayList a(float f10, c6.e eVar, d0 d0Var, JsonReader jsonReader) {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.J() == JsonReader.Token.STRING) {
            eVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.b();
        while (jsonReader.r()) {
            if (jsonReader.N(f13774a) != 0) {
                jsonReader.R();
            } else if (jsonReader.J() == JsonReader.Token.BEGIN_ARRAY) {
                jsonReader.a();
                if (jsonReader.J() == JsonReader.Token.NUMBER) {
                    arrayList.add(n.a(jsonReader, eVar, f10, d0Var, false));
                } else {
                    while (jsonReader.r()) {
                        arrayList.add(n.a(jsonReader, eVar, f10, d0Var, true));
                    }
                }
                jsonReader.h();
            } else {
                arrayList.add(n.a(jsonReader, eVar, f10, d0Var, false));
            }
        }
        jsonReader.m();
        b(arrayList);
        return arrayList;
    }

    public static void b(ArrayList arrayList) {
        int i10;
        T t;
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            n6.a aVar = (n6.a) arrayList.get(i11);
            i11++;
            n6.a aVar2 = (n6.a) arrayList.get(i11);
            aVar.f14784f = Float.valueOf(aVar2.f14783e);
            if (aVar.f14782c == 0 && (t = aVar2.f14781b) != 0) {
                aVar.f14782c = t;
                if (aVar instanceof f6.h) {
                    ((f6.h) aVar).d();
                }
            }
        }
        n6.a aVar3 = (n6.a) arrayList.get(i10);
        if ((aVar3.f14781b == 0 || aVar3.f14782c == 0) && arrayList.size() > 1) {
            arrayList.remove(aVar3);
        }
    }
}
