package c7;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f5023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f5024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f5025c;

    public class a extends f {
        @Override // c7.f
        public final boolean a() {
            return true;
        }

        @Override // c7.f
        public final boolean b() {
            return true;
        }

        @Override // c7.f
        public final boolean c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // c7.f
        public final boolean d(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    public class b extends f {
        @Override // c7.f
        public final boolean a() {
            return false;
        }

        @Override // c7.f
        public final boolean b() {
            return false;
        }

        @Override // c7.f
        public final boolean c(DataSource dataSource) {
            return false;
        }

        @Override // c7.f
        public final boolean d(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    public class c extends f {
        @Override // c7.f
        public final boolean a() {
            return true;
        }

        @Override // c7.f
        public final boolean b() {
            return false;
        }

        @Override // c7.f
        public final boolean c(DataSource dataSource) {
            return (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }

        @Override // c7.f
        public final boolean d(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    public class d extends f {
        @Override // c7.f
        public final boolean a() {
            return false;
        }

        @Override // c7.f
        public final boolean b() {
            return true;
        }

        @Override // c7.f
        public final boolean c(DataSource dataSource) {
            return false;
        }

        @Override // c7.f
        public final boolean d(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    public class e extends f {
        @Override // c7.f
        public final boolean a() {
            return true;
        }

        @Override // c7.f
        public final boolean b() {
            return true;
        }

        @Override // c7.f
        public final boolean c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // c7.f
        public final boolean d(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return ((z10 && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategy == EncodeStrategy.TRANSFORMED;
        }
    }

    static {
        new a();
        f5023a = new b();
        f5024b = new c();
        new d();
        f5025c = new e();
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(DataSource dataSource);

    public abstract boolean d(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy);
}
