package yd;

import com.google.auto.value.AutoValue;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f19426a = Charset.forName("UTF-8");

    @AutoValue
    public static abstract class a {

        /* JADX INFO: renamed from: yd.b0$a$a, reason: collision with other inner class name */
        @AutoValue
        public static abstract class AbstractC0225a {
            public abstract String a();

            public abstract String b();

            public abstract String c();
        }

        @AutoValue.Builder
        public static abstract class b {
        }

        public abstract c0<AbstractC0225a> a();

        public abstract int b();

        public abstract int c();

        public abstract String d();

        public abstract long e();

        public abstract int f();

        public abstract long g();

        public abstract long h();

        public abstract String i();
    }

    @AutoValue.Builder
    public static abstract class b {
    }

    @AutoValue
    public static abstract class c {
        public abstract String a();

        public abstract String b();
    }

    @AutoValue
    public static abstract class d {

        @AutoValue
        public static abstract class a {
            public abstract byte[] a();

            public abstract String b();
        }

        public abstract c0<a> a();

        public abstract String b();
    }

    @AutoValue
    public static abstract class e {

        @AutoValue
        public static abstract class a {

            /* JADX INFO: renamed from: yd.b0$e$a$a, reason: collision with other inner class name */
            @AutoValue
            public static abstract class AbstractC0226a {
                public abstract void a();
            }

            public abstract String a();

            public abstract String b();

            public abstract String c();

            public abstract String d();

            public abstract String e();

            public abstract AbstractC0226a f();

            public abstract String g();
        }

        @AutoValue.Builder
        public static abstract class b {
        }

        @AutoValue
        public static abstract class c {

            @AutoValue.Builder
            public static abstract class a {
            }

            public abstract int a();

            public abstract int b();

            public abstract long c();

            public abstract String d();

            public abstract String e();

            public abstract String f();

            public abstract long g();

            public abstract int h();

            public abstract boolean i();
        }

        @AutoValue
        public static abstract class d {

            @AutoValue
            public static abstract class a {

                /* JADX INFO: renamed from: yd.b0$e$d$a$a, reason: collision with other inner class name */
                @AutoValue.Builder
                public static abstract class AbstractC0227a {
                }

                @AutoValue
                public static abstract class b {

                    /* JADX INFO: renamed from: yd.b0$e$d$a$b$a, reason: collision with other inner class name */
                    @AutoValue
                    public static abstract class AbstractC0228a {

                        /* JADX INFO: renamed from: yd.b0$e$d$a$b$a$a, reason: collision with other inner class name */
                        @AutoValue.Builder
                        public static abstract class AbstractC0229a {
                        }

                        public abstract long a();

                        public abstract String b();

                        public abstract long c();

                        public abstract String d();
                    }

                    /* JADX INFO: renamed from: yd.b0$e$d$a$b$b, reason: collision with other inner class name */
                    @AutoValue
                    public static abstract class AbstractC0230b {
                        public abstract AbstractC0230b a();

                        public abstract c0<AbstractC0231d.AbstractC0232a> b();

                        public abstract int c();

                        public abstract String d();

                        public abstract String e();
                    }

                    @AutoValue
                    public static abstract class c {
                        public abstract long a();

                        public abstract String b();

                        public abstract String c();
                    }

                    /* JADX INFO: renamed from: yd.b0$e$d$a$b$d, reason: collision with other inner class name */
                    @AutoValue
                    public static abstract class AbstractC0231d {

                        /* JADX INFO: renamed from: yd.b0$e$d$a$b$d$a, reason: collision with other inner class name */
                        @AutoValue
                        public static abstract class AbstractC0232a {

                            /* JADX INFO: renamed from: yd.b0$e$d$a$b$d$a$a, reason: collision with other inner class name */
                            @AutoValue.Builder
                            public static abstract class AbstractC0233a {
                            }

                            public abstract String a();

                            public abstract int b();

                            public abstract long c();

                            public abstract long d();

                            public abstract String e();
                        }

                        public abstract c0<AbstractC0232a> a();

                        public abstract int b();

                        public abstract String c();
                    }

                    public abstract a a();

                    public abstract c0<AbstractC0228a> b();

                    public abstract AbstractC0230b c();

                    public abstract c d();

                    public abstract c0<AbstractC0231d> e();
                }

                public abstract Boolean a();

                public abstract c0<c> b();

                public abstract b c();

                public abstract c0<c> d();

                public abstract int e();

                public abstract m.a f();
            }

            @AutoValue.Builder
            public static abstract class b {
            }

            @AutoValue
            public static abstract class c {

                @AutoValue.Builder
                public static abstract class a {
                }

                public abstract Double a();

                public abstract int b();

                public abstract long c();

                public abstract int d();

                public abstract long e();

                public abstract boolean f();
            }

            /* JADX INFO: renamed from: yd.b0$e$d$d, reason: collision with other inner class name */
            @AutoValue
            public static abstract class AbstractC0234d {
                public abstract String a();
            }

            public abstract a a();

            public abstract c b();

            public abstract AbstractC0234d c();

            public abstract long d();

            public abstract String e();
        }

        /* JADX INFO: renamed from: yd.b0$e$e, reason: collision with other inner class name */
        @AutoValue
        public static abstract class AbstractC0235e {

            /* JADX INFO: renamed from: yd.b0$e$e$a */
            @AutoValue.Builder
            public static abstract class a {
            }

            public abstract String a();

            public abstract int b();

            public abstract String c();

            public abstract boolean d();
        }

        @AutoValue
        public static abstract class f {
            public abstract String a();
        }

        public abstract a a();

        public abstract c b();

        public abstract Long c();

        public abstract c0<d> d();

        public abstract String e();

        public abstract int f();

        public abstract String g();

        public abstract AbstractC0235e h();

        public abstract long i();

        public abstract f j();

        public abstract boolean k();

        public abstract h.a l();
    }

    public abstract a a();

    public abstract String b();

    public abstract String c();

    public abstract String d();

    public abstract String e();

    public abstract d f();

    public abstract int g();

    public abstract String h();

    public abstract e i();

    public final yd.b j(long j10, String str, boolean z10) {
        yd.b bVar = (yd.b) this;
        yd.b.a aVar = new yd.b.a(bVar);
        e eVar = bVar.f19415h;
        if (eVar != null) {
            h.a aVarL = eVar.l();
            aVarL.d = Long.valueOf(j10);
            aVarL.f19466e = Boolean.valueOf(z10);
            if (str != null) {
                aVarL.f19468g = new w(str);
            }
            aVar.f19423g = aVarL.a();
        }
        return aVar.a();
    }
}
