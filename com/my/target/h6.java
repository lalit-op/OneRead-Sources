package com.my.target;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class h6 extends l<k6> {

    public static class b implements l.a<k6> {
        public b() {
        }

        @Override // com.my.target.l.a
        public q a() {
            return q.a();
        }

        @Override // com.my.target.l.a
        public boolean b() {
            return false;
        }

        @Override // com.my.target.l.a
        public n<k6> c() {
            return j6.a();
        }

        @Override // com.my.target.l.a
        public m<k6> d() {
            return i6.a();
        }
    }

    public interface c extends l.b<k6> {
    }

    public h6(j jVar, y4.a aVar) {
        super(new b(), jVar, aVar);
    }

    public static l<k6> a(j jVar, y4.a aVar) {
        return new h6(jVar, aVar);
    }

    @Override // com.my.target.l
    public String a(p pVar, q1 q1Var, Map<String, String> map, Context context) {
        if (this.f9378b.getCachePeriod() > 0) {
            c9.a("NativeAppwallAdFactory: Check cached data");
            e1 e1VarA = e1.a(context);
            String strA = e1VarA != null ? e1VarA.a(this.f9378b.getSlotId(), this.f9378b.getCachePeriod()) : null;
            if (strA != null) {
                c9.a("NativeAppwallAdFactory: Cached data loaded successfully");
                pVar.a(true);
                return strA;
            }
            c9.a("NativeAppwallAdFactory: No cached data");
        }
        return super.a(pVar, q1Var, map, context);
    }
}
