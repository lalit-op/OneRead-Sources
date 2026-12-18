package p5;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: classes.dex */
public interface j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"SyntheticAccessor"})
    public static final a.c f15210a = new a.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"SyntheticAccessor"})
    public static final a.b f15211b = new a.b();

    public static abstract class a {

        /* JADX INFO: renamed from: p5.j$a$a, reason: collision with other inner class name */
        public static final class C0177a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Throwable f15212a;

            public C0177a(Throwable th2) {
                this.f15212a = th2;
            }

            public final String toString() {
                return String.format("FAILURE (%s)", this.f15212a.getMessage());
            }
        }

        public static final class b extends a {
            public final String toString() {
                return "IN_PROGRESS";
            }
        }

        public static final class c extends a {
            public final String toString() {
                return "SUCCESS";
            }
        }
    }
}
