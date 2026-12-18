package b9;

import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ka.q;
import y8.g;

/* JADX INFO: loaded from: classes.dex */
public final class b extends TagPayloadReader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f4745c;
    public long[] d;

    public b() {
        super(new g());
        this.f4744b = -9223372036854775807L;
        this.f4745c = new long[0];
        this.d = new long[0];
    }

    public static Serializable c(int i10, q qVar) {
        if (i10 == 0) {
            return Double.valueOf(Double.longBitsToDouble(qVar.k()));
        }
        if (i10 == 1) {
            return Boolean.valueOf(qVar.r() == 1);
        }
        if (i10 == 2) {
            return e(qVar);
        }
        if (i10 != 3) {
            if (i10 == 8) {
                return d(qVar);
            }
            if (i10 != 10) {
                if (i10 != 11) {
                    return null;
                }
                Date date = new Date((long) Double.valueOf(Double.longBitsToDouble(qVar.k())).doubleValue());
                qVar.C(2);
                return date;
            }
            int iU = qVar.u();
            ArrayList arrayList = new ArrayList(iU);
            for (int i11 = 0; i11 < iU; i11++) {
                Serializable serializableC = c(qVar.r(), qVar);
                if (serializableC != null) {
                    arrayList.add(serializableC);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strE = e(qVar);
            int iR = qVar.r();
            if (iR == 9) {
                return map;
            }
            Serializable serializableC2 = c(iR, qVar);
            if (serializableC2 != null) {
                map.put(strE, serializableC2);
            }
        }
    }

    public static HashMap<String, Object> d(q qVar) {
        int iU = qVar.u();
        HashMap<String, Object> map = new HashMap<>(iU);
        for (int i10 = 0; i10 < iU; i10++) {
            String strE = e(qVar);
            Serializable serializableC = c(qVar.r(), qVar);
            if (serializableC != null) {
                map.put(strE, serializableC);
            }
        }
        return map;
    }

    public static String e(q qVar) {
        int iW = qVar.w();
        int i10 = qVar.f13437b;
        qVar.C(iW);
        return new String(qVar.f13436a, i10, iW);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public final boolean a(q qVar) {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public final boolean b(long j10, q qVar) {
        if (qVar.r() != 2 || !"onMetaData".equals(e(qVar)) || qVar.f13438c - qVar.f13437b == 0 || qVar.r() != 8) {
            return false;
        }
        HashMap<String, Object> mapD = d(qVar);
        Object obj = mapD.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f4744b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapD.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f4745c = new long[size];
                this.d = new long[size];
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj5 = list.get(i10);
                    Object obj6 = list2.get(i10);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f4745c = new long[0];
                        this.d = new long[0];
                        break;
                    }
                    this.f4745c[i10] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.d[i10] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }
}
