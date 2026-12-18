package a5;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.Priority;
import com.google.android.exoplayer2.x0;
import com.google.android.exoplayer2.z0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import com.my.target.a6;
import com.my.target.ads.MyTargetView;
import com.my.target.f2;
import com.my.target.j2;
import com.my.target.m4;
import com.my.target.nativeads.NativeBannerAdLoader;
import com.my.target.s8;
import com.my.target.y4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.ListIterator;
import java.util.Set;
import u9.e0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements p3.a, r8.a.InterfaceC0188a, q8.p.a, ka.l.a, ia.d.g.a, com.my.target.l.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f125c;

    public /* synthetic */ g(int i10, Object obj, Object obj2) {
        this.f123a = i10;
        this.f124b = obj;
        this.f125c = obj2;
    }

    @Override // ia.d.g.a
    public ImmutableList a(int i10, e0 e0Var, int[] iArr) {
        ia.d.c cVar = (ia.d.c) this.f124b;
        String str = (String) this.f125c;
        Ordering<Integer> ordering = ia.d.d;
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (int i11 = 0; i11 < e0Var.f16567a; i11++) {
            aVarBuilder.c(new ia.d.f(i10, e0Var, i11, cVar, iArr[i11], str));
        }
        return aVarBuilder.f();
    }

    @Override // com.my.target.l.b
    public void a(com.my.target.o oVar, String str) {
        int i10 = this.f123a;
        Object obj = this.f125c;
        Object obj2 = this.f124b;
        switch (i10) {
            case 6:
                ((MyTargetView) obj2).lambda$handleSection$1((y4.a) obj, (s8) oVar, str);
                break;
            case 7:
                ((f2) obj2).b((m4) obj, (j2) oVar, str);
                break;
            default:
                ((NativeBannerAdLoader) obj2).lambda$load$0((com.my.target.l) obj, (a6) oVar, str);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006a  */
    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00eb A[LOOP:3: B:31:0x00e5->B:33:0x00eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0 A[SYNTHETIC] */
    @Override // p3.a, q8.p.a
    public Object apply(Object obj) {
        HashMap map;
        StringBuilder sb2;
        int i10;
        ListIterator listIterator;
        q8.i iVar;
        j8.h.a aVarI;
        int i11 = this.f123a;
        Object obj2 = this.f125c;
        Object obj3 = this.f124b;
        int i12 = 0;
        switch (i11) {
            case 0:
                f.b bVar = (f.b) obj3;
                bVar.getClass();
                ((d5.a) obj).l(null);
                bVar.getClass();
                throw null;
            default:
                q8.p pVar = (q8.p) obj3;
                j8.r rVar = (j8.r) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                q8.e eVar = pVar.d;
                ArrayList arrayListD = pVar.D(sQLiteDatabase, rVar, eVar.c());
                for (Priority priority : Priority.values()) {
                    if (priority != rVar.d()) {
                        int iC = eVar.c() - arrayListD.size();
                        if (iC <= 0) {
                            map = new HashMap();
                            sb2 = new StringBuilder("event_id IN (");
                            for (i10 = 0; i10 < arrayListD.size(); i10++) {
                                sb2.append(((q8.i) arrayListD.get(i10)).b());
                                if (i10 < arrayListD.size() - 1) {
                                    sb2.append(',');
                                }
                            }
                            sb2.append(')');
                            q8.p.J(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb2.toString(), null, null, null, null), new q8.m(map, i12));
                            listIterator = arrayListD.listIterator();
                            while (listIterator.hasNext()) {
                                iVar = (q8.i) listIterator.next();
                                if (!map.containsKey(Long.valueOf(iVar.b()))) {
                                    aVarI = iVar.a().i();
                                    for (q8.p.b bVar2 : (Set) map.get(Long.valueOf(iVar.b()))) {
                                        aVarI.a(bVar2.f15497a, bVar2.f15498b);
                                    }
                                    listIterator.set(new q8.b(iVar.b(), iVar.c(), aVarI.b()));
                                }
                            }
                            return arrayListD;
                        }
                        arrayListD.addAll(pVar.D(sQLiteDatabase, rVar.e(priority), iC));
                    }
                }
                map = new HashMap();
                sb2 = new StringBuilder("event_id IN (");
                while (i10 < arrayListD.size()) {
                    sb2.append(((q8.i) arrayListD.get(i10)).b());
                    if (i10 < arrayListD.size() - 1) {
                        sb2.append(',');
                    }
                }
                sb2.append(')');
                q8.p.J(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb2.toString(), null, null, null, null), new q8.m(map, i12));
                listIterator = arrayListD.listIterator();
                while (listIterator.hasNext()) {
                    iVar = (q8.i) listIterator.next();
                    if (!map.containsKey(Long.valueOf(iVar.b()))) {
                        aVarI = iVar.a().i();
                        while (r4.hasNext()) {
                            aVarI.a(bVar2.f15497a, bVar2.f15498b);
                        }
                        listIterator.set(new q8.b(iVar.b(), iVar.c(), aVarI.b()));
                    }
                }
                return arrayListD;
        }
    }

    @Override // r8.a.InterfaceC0188a
    public Object c() {
        p8.i iVar = (p8.i) this.f124b;
        return iVar.f15276c.p((j8.r) this.f125c);
    }

    @Override // ka.l.a
    public void invoke(Object obj) {
        switch (this.f123a) {
            case 0:
                x0 x0Var = (x0) this.f124b;
                ((z0.c) obj).onTracksChanged(x0Var.f6909h, (ia.j) this.f125c);
                break;
            case 1:
                ((u8.b) obj).q0();
                break;
            case 2:
                ((u8.b) obj).d0();
                break;
            case 3:
                u8.b bVar = (u8.b) obj;
                bVar.k();
                bVar.e();
                break;
            default:
                ((u8.b) obj).J();
                break;
        }
    }
}
