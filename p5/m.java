package p5;

import android.os.Build;
import androidx.work.ListenableWorker;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import y5.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f15213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f15214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<String> f15215c;

    public static abstract class a<B extends a<?, ?>, W extends m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public UUID f15216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p f15217b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashSet f15218c;

        public a(Class<? extends ListenableWorker> cls) {
            HashSet hashSet = new HashSet();
            this.f15218c = hashSet;
            this.f15216a = UUID.randomUUID();
            this.f15217b = new p(this.f15216a.toString(), cls.getName());
            hashSet.add(cls.getName());
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0023  */
        public final i a() {
            i iVar = new i((i.a) this);
            b bVar = this.f15217b.f18902j;
            int i10 = Build.VERSION.SDK_INT;
            boolean z10 = true;
            if (i10 >= 24) {
                if (!(bVar.f15197h.f15201a.size() > 0)) {
                    if (!bVar.d) {
                        z10 = false;
                    }
                }
            } else if (!bVar.d && !bVar.f15192b && (i10 < 23 || !bVar.f15193c)) {
                z10 = false;
            }
            if (this.f15217b.f18909q && z10) {
                throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
            }
            this.f15216a = UUID.randomUUID();
            p pVar = new p(this.f15217b);
            this.f15217b = pVar;
            pVar.f18894a = this.f15216a.toString();
            return iVar;
        }
    }

    public m(UUID uuid, p pVar, HashSet hashSet) {
        this.f15213a = uuid;
        this.f15214b = pVar;
        this.f15215c = hashSet;
    }
}
