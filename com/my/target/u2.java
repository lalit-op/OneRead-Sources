package com.my.target;

/* JADX INFO: loaded from: classes2.dex */
public class u2 extends l<w2> {

    public static class a implements l.a<w2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9916a;

        public a(int i10) {
            this.f9916a = i10;
        }

        @Override // com.my.target.l.a
        public q a() {
            return x2.a(this.f9916a);
        }

        @Override // com.my.target.l.a
        public boolean b() {
            return false;
        }

        @Override // com.my.target.l.a
        public n<w2> c() {
            return null;
        }

        @Override // com.my.target.l.a
        public m<w2> d() {
            return v2.a(this.f9916a);
        }
    }

    public interface b extends l.b<w2> {
    }

    public u2(j jVar, int i10, y4.a aVar) {
        super(new a(i10), jVar, aVar);
    }

    public static l<w2> a(j jVar, y4.a aVar, int i10) {
        return new u2(jVar, i10, aVar);
    }
}
