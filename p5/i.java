package p5;

import androidx.work.ListenableWorker;
import androidx.work.OverwritingInputMerger;

/* JADX INFO: loaded from: classes.dex */
public final class i extends m {

    public static final class a extends m.a<a, i> {
        public a(Class<? extends ListenableWorker> cls) {
            super(cls);
            this.f15217b.d = OverwritingInputMerger.class.getName();
        }
    }

    public i(a aVar) {
        super(aVar.f15216a, aVar.f15217b, aVar.f15218c);
    }
}
