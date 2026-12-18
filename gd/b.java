package gd;

import com.google.firebase.abt.AbtException;
import java.text.ParseException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final me.b<jd.a> f11634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11635b = "frc";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f11636c = null;

    public b(me.b bVar) {
        this.f11634a = bVar;
    }

    public static boolean a(ArrayList arrayList, a aVar) {
        String str = aVar.f11629a;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar2 = (a) it.next();
            if (aVar2.f11629a.equals(str) && aVar2.f11630b.equals(aVar.f11630b)) {
                return true;
            }
        }
        return false;
    }

    public final List<jd.a.b> b() {
        return this.f11634a.get().g(this.f11635b);
    }

    public final void c(ArrayList arrayList) {
        String str;
        d();
        ArrayList<a> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                boolean zIsEmpty = arrayList2.isEmpty();
                me.b<jd.a> bVar = this.f11634a;
                if (zIsEmpty) {
                    d();
                    Iterator<jd.a.b> it2 = b().iterator();
                    while (it2.hasNext()) {
                        bVar.get().e(it2.next().f13153b);
                    }
                    return;
                }
                d();
                List<jd.a.b> listB = b();
                ArrayList arrayList3 = new ArrayList();
                for (Iterator<jd.a.b> it3 = listB.iterator(); it3.hasNext(); it3 = it3) {
                    jd.a.b next = it3.next();
                    String[] strArr = a.f11627g;
                    String str2 = next.d;
                    arrayList3.add(new a(next.f13153b, String.valueOf(next.f13154c), str2 != null ? str2 : "", new Date(next.f13163m), next.f13155e, next.f13160j));
                    bVar = bVar;
                }
                me.b<jd.a> bVar2 = bVar;
                ArrayList arrayList4 = new ArrayList();
                Iterator it4 = arrayList3.iterator();
                while (true) {
                    boolean zHasNext = it4.hasNext();
                    str = this.f11635b;
                    if (!zHasNext) {
                        break;
                    }
                    a aVar = (a) it4.next();
                    if (!a(arrayList2, aVar)) {
                        arrayList4.add(aVar.a(str));
                    }
                }
                Iterator it5 = arrayList4.iterator();
                while (it5.hasNext()) {
                    bVar2.get().e(((jd.a.b) it5.next()).f13153b);
                }
                ArrayList<a> arrayList5 = new ArrayList();
                for (a aVar2 : arrayList2) {
                    if (!a(arrayList3, aVar2)) {
                        arrayList5.add(aVar2);
                    }
                }
                ArrayDeque arrayDeque = new ArrayDeque(b());
                if (this.f11636c == null) {
                    this.f11636c = Integer.valueOf(bVar2.get().d(str));
                }
                int iIntValue = this.f11636c.intValue();
                for (a aVar3 : arrayList5) {
                    while (arrayDeque.size() >= iIntValue) {
                        bVar2.get().e(((jd.a.b) arrayDeque.pollFirst()).f13153b);
                    }
                    jd.a.b bVarA = aVar3.a(str);
                    bVar2.get().a(bVarA);
                    arrayDeque.offer(bVarA);
                }
                return;
            }
            Map map = (Map) it.next();
            String[] strArr2 = a.f11627g;
            ArrayList arrayList6 = new ArrayList();
            String[] strArr3 = a.f11627g;
            for (int i10 = 0; i10 < 5; i10++) {
                String str3 = strArr3[i10];
                if (!map.containsKey(str3)) {
                    arrayList6.add(str3);
                }
            }
            if (!arrayList6.isEmpty()) {
                throw new AbtException(String.format("The following keys are missing from the experiment info map: %s", arrayList6));
            }
            try {
                arrayList2.add(new a((String) map.get("experimentId"), (String) map.get("variantId"), map.containsKey("triggerEvent") ? (String) map.get("triggerEvent") : "", a.f11628h.parse((String) map.get("experimentStartTime")), Long.parseLong((String) map.get("triggerTimeoutMillis")), Long.parseLong((String) map.get("timeToLiveMillis"))));
            } catch (NumberFormatException e4) {
                throw new AbtException("Could not process experiment: one of the durations could not be converted into a long.", e4);
            } catch (ParseException e10) {
                throw new AbtException("Could not process experiment: parsing experiment start time failed.", e10);
            }
        }
    }

    public final void d() throws AbtException {
        if (this.f11634a.get() == null) {
            throw new AbtException("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
        }
    }
}
