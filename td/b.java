package td;

import alldocumentreader.office.viewer.filereader.viewer.pdf.g0;
import android.util.Log;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import p8.f;
import qd.q;
import yd.b0;
import yd.d0;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements td.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f16300c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final me.a<td.a> f16301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<td.a> f16302b = new AtomicReference<>(null);

    public static final class a implements d {
        @Override // td.d
        public final File a() {
            return null;
        }

        @Override // td.d
        public final File b() {
            return null;
        }

        @Override // td.d
        public final File c() {
            return null;
        }

        @Override // td.d
        public final b0.a d() {
            return null;
        }

        @Override // td.d
        public final File e() {
            return null;
        }

        @Override // td.d
        public final File f() {
            return null;
        }

        @Override // td.d
        public final File g() {
            return null;
        }
    }

    public b(me.a<td.a> aVar) {
        this.f16301a = aVar;
        ((q) aVar).a(new g0(this, 7));
    }

    @Override // td.a
    public final void a(String str, String str2, long j10, d0 d0Var) {
        String strD = a.a.d("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", strD, null);
        }
        ((q) this.f16301a).a(new f(str, str2, j10, d0Var));
    }

    @Override // td.a
    public final d b(String str) {
        td.a aVar = this.f16302b.get();
        return aVar == null ? f16300c : aVar.b(str);
    }

    @Override // td.a
    public final boolean c() {
        td.a aVar = this.f16302b.get();
        return aVar != null && aVar.c();
    }

    @Override // td.a
    public final boolean d(String str) {
        td.a aVar = this.f16302b.get();
        return aVar != null && aVar.d(str);
    }
}
