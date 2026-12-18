package a5;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.my.target.ads.MyTargetView;
import com.my.target.s8;
import com.my.target.y4;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements p3.a, r8.a.InterfaceC0188a, q8.p.a, ka.l.a, com.my.target.l.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f122c;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.f120a = i10;
        this.f121b = obj;
        this.f122c = obj2;
    }

    @Override // com.my.target.l.b
    public final void a(com.my.target.o oVar, String str) {
        ((MyTargetView) this.f121b).lambda$load$0((y4.a) this.f122c, (s8) oVar, str);
    }

    @Override // p3.a, q8.p.a
    public final Object apply(Object obj) {
        int i10 = this.f120a;
        Object obj2 = this.f122c;
        Object obj3 = this.f121b;
        switch (i10) {
            case 0:
                ((d5.a) obj).v((String) obj3, (Object[]) obj2);
                return null;
            default:
                q8.p pVar = (q8.p) obj3;
                g8.b bVar = q8.p.f15492f;
                pVar.getClass();
                Long lR = q8.p.r((SQLiteDatabase) obj, (j8.r) obj2);
                if (lR == null) {
                    return Boolean.FALSE;
                }
                Cursor cursorRawQuery = pVar.q().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lR.toString()});
                try {
                    return Boolean.valueOf(cursorRawQuery.moveToNext());
                } finally {
                    cursorRawQuery.close();
                }
        }
    }

    @Override // r8.a.InterfaceC0188a
    public final Object c() {
        p8.i iVar = (p8.i) this.f121b;
        iVar.f15276c.e((Iterable) this.f122c);
        return null;
    }

    @Override // ka.l.a
    public final void invoke(Object obj) {
        ((u8.b) obj).K();
    }
}
