package l6;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class x implements d0<j6.g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f13788a = new x();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JsonReader.a f13789b = JsonReader.a.a("c", "v", "i", "o");

    @Override // l6.d0
    public final j6.g j(JsonReader jsonReader, float f10) {
        if (jsonReader.J() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.a();
        }
        jsonReader.b();
        ArrayList arrayListC = null;
        ArrayList arrayListC2 = null;
        ArrayList arrayListC3 = null;
        boolean zU = false;
        while (jsonReader.r()) {
            int iN = jsonReader.N(f13789b);
            if (iN == 0) {
                zU = jsonReader.u();
            } else if (iN == 1) {
                arrayListC = m.c(jsonReader, f10);
            } else if (iN == 2) {
                arrayListC2 = m.c(jsonReader, f10);
            } else if (iN != 3) {
                jsonReader.P();
                jsonReader.R();
            } else {
                arrayListC3 = m.c(jsonReader, f10);
            }
        }
        jsonReader.m();
        if (jsonReader.J() == JsonReader.Token.END_ARRAY) {
            jsonReader.h();
        }
        if (arrayListC == null || arrayListC2 == null || arrayListC3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (arrayListC.isEmpty()) {
            return new j6.g(new PointF(), false, Collections.emptyList());
        }
        int size = arrayListC.size();
        PointF pointF = (PointF) arrayListC.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 1; i10 < size; i10++) {
            PointF pointF2 = (PointF) arrayListC.get(i10);
            int i11 = i10 - 1;
            arrayList.add(new h6.a(m6.f.a((PointF) arrayListC.get(i11), (PointF) arrayListC3.get(i11)), m6.f.a(pointF2, (PointF) arrayListC2.get(i10)), pointF2));
        }
        if (zU) {
            PointF pointF3 = (PointF) arrayListC.get(0);
            int i12 = size - 1;
            arrayList.add(new h6.a(m6.f.a((PointF) arrayListC.get(i12), (PointF) arrayListC3.get(i12)), m6.f.a(pointF3, (PointF) arrayListC2.get(0)), pointF3));
        }
        return new j6.g(pointF, zU, arrayList);
    }
}
