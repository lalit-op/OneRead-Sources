package w9;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public interface e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17633a = new a();

    public class a implements e {
        @Override // w9.e
        public final long a() {
            throw new NoSuchElementException();
        }

        @Override // w9.e
        public final long b() {
            throw new NoSuchElementException();
        }

        @Override // w9.e
        public final boolean next() {
            return false;
        }
    }

    long a();

    long b();

    boolean next();
}
