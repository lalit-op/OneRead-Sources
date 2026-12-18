package ye;

import android.content.Context;
import com.my.target.common.models.ImageData;
import com.my.target.d2;
import com.my.target.o;
import com.my.target.y4;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements d2.a, com.my.target.l.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f19574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19576c;

    public /* synthetic */ b(Object obj, Object obj2, Object obj3) {
        this.f19574a = obj;
        this.f19575b = obj2;
        this.f19576c = obj3;
    }

    @Override // com.my.target.l.b
    public final void a(o oVar, String str) {
        ((com.my.target.l) this.f19574a).a((y4) this.f19575b, (Context) this.f19576c, oVar, str);
    }

    @Override // com.my.target.d2.a
    public final void a(boolean z10) {
        d2.a((WeakReference) this.f19574a, (ImageData) this.f19575b, (d2.a) this.f19576c, z10);
    }
}
