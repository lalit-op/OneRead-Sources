package wb;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class f3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17972c;
    public final /* synthetic */ Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f17973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i3 f17974f;

    public f3(i3 i3Var, int i10, String str, Object obj, Object obj2, Object obj3) {
        this.f17974f = i3Var;
        this.f17970a = i10;
        this.f17971b = str;
        this.f17972c = obj;
        this.d = obj2;
        this.f17973e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SharedPreferences.Editor editorEdit;
        i3 i3Var;
        char c4;
        w3 w3Var = this.f17974f.f18367a.f18130h;
        l4.e(w3Var);
        if (!w3Var.f18439b) {
            Log.println(6, this.f17974f.p(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        i3 i3Var2 = this.f17974f;
        if (i3Var2.f18033c == 0) {
            f fVar = i3Var2.f18367a.f18129g;
            if (fVar.d == null) {
                synchronized (fVar) {
                    if (fVar.d == null) {
                        ApplicationInfo applicationInfo = fVar.f18367a.f18124a.getApplicationInfo();
                        String strA = qb.j.a();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            fVar.d = Boolean.valueOf(str != null && str.equals(strA));
                        }
                        if (fVar.d == null) {
                            fVar.d = Boolean.TRUE;
                            i3 i3Var3 = fVar.f18367a.f18131i;
                            l4.g(i3Var3);
                            i3Var3.f18035f.a("My process not in the list of running processes");
                        }
                    }
                }
            }
            if (fVar.d.booleanValue()) {
                i3Var = this.f17974f;
                i3Var.f18367a.getClass();
                c4 = 'C';
            } else {
                i3Var = this.f17974f;
                i3Var.f18367a.getClass();
                c4 = 'c';
            }
            i3Var.f18033c = c4;
        }
        i3 i3Var4 = this.f17974f;
        if (i3Var4.d < 0) {
            i3Var4.f18367a.f18129g.g();
            i3Var4.d = 77000L;
        }
        char cCharAt = "01VDIWEA?".charAt(this.f17970a);
        i3 i3Var5 = this.f17974f;
        char c10 = i3Var5.f18033c;
        long j10 = i3Var5.d;
        String strM = i3.m(true, this.f17971b, this.f17972c, this.d, this.f17973e);
        StringBuilder sb2 = new StringBuilder("2");
        sb2.append(cCharAt);
        sb2.append(c10);
        sb2.append(j10);
        String strE = alldocumentreader.office.viewer.filereader.utils.d.e(sb2, ":", strM);
        if (strE.length() > 1024) {
            strE = this.f17971b.substring(0, 1024);
        }
        u3 u3Var = w3Var.d;
        if (u3Var != null) {
            w3 w3Var2 = u3Var.f18344e;
            w3Var2.b();
            if (u3Var.f18344e.g().getLong(u3Var.f18341a, 0L) == 0) {
                u3Var.a();
            }
            if (strE == null) {
                strE = "";
            }
            SharedPreferences sharedPreferencesG = w3Var2.g();
            String str2 = u3Var.f18342b;
            long j11 = sharedPreferencesG.getLong(str2, 0L);
            String str3 = u3Var.f18343c;
            if (j11 <= 0) {
                editorEdit = w3Var2.g().edit();
                editorEdit.putString(str3, strE);
                editorEdit.putLong(str2, 1L);
            } else {
                k7 k7Var = w3Var2.f18367a.f18134l;
                l4.e(k7Var);
                long jNextLong = k7Var.l().nextLong() & Long.MAX_VALUE;
                long j12 = j11 + 1;
                long j13 = Long.MAX_VALUE / j12;
                editorEdit = w3Var2.g().edit();
                if (jNextLong < j13) {
                    editorEdit.putString(str3, strE);
                }
                editorEdit.putLong(str2, j12);
            }
            editorEdit.apply();
        }
    }
}
