package wb;

import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends z6 {
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashSet f17867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t3.b f17868f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Long f17869g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Long f17870h;

    public b(d7 d7Var) {
        super(d7Var);
    }

    @Override // wb.z6
    public final void f() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final p7 g(Integer num) {
        if (this.f17868f.containsKey(num)) {
            return (p7) this.f17868f.getOrDefault(num, null);
        }
        p7 p7Var = new p7(this, this.d);
        this.f17868f.put(num, p7Var);
        return p7Var;
    }
}
