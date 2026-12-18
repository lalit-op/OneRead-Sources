package kh;

import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.io.FileWalkDirection;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements rh.c<File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f13481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FileWalkDirection f13482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13483c = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;

    /* JADX INFO: renamed from: kh.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0149a extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AbstractC0149a(File rootDir) {
            super(rootDir);
            f.f(rootDir, "rootDir");
        }
    }

    public final class b extends kotlin.collections.a<File> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayDeque<c> f13484c;

        /* JADX INFO: renamed from: kh.a$b$a, reason: collision with other inner class name */
        public final class C0150a extends AbstractC0149a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f13485b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public File[] f13486c;
            public int d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f13487e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ b f13488f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0150a(b bVar, File rootDir) {
                super(rootDir);
                f.f(rootDir, "rootDir");
                this.f13488f = bVar;
            }

            @Override // kh.a.c
            public final File a() {
                boolean z10 = this.f13487e;
                File file = this.f13494a;
                b bVar = this.f13488f;
                if (!z10 && this.f13486c == null) {
                    a.this.getClass();
                    File[] fileArrListFiles = file.listFiles();
                    this.f13486c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        a.this.getClass();
                        this.f13487e = true;
                    }
                }
                File[] fileArr = this.f13486c;
                if (fileArr != null) {
                    int i10 = this.d;
                    f.c(fileArr);
                    if (i10 < fileArr.length) {
                        File[] fileArr2 = this.f13486c;
                        f.c(fileArr2);
                        int i11 = this.d;
                        this.d = i11 + 1;
                        return fileArr2[i11];
                    }
                }
                if (this.f13485b) {
                    a.this.getClass();
                    return null;
                }
                this.f13485b = true;
                return file;
            }
        }

        /* JADX INFO: renamed from: kh.a$b$b, reason: collision with other inner class name */
        public final class C0151b extends c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f13489b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0151b(File rootFile) {
                super(rootFile);
                f.f(rootFile, "rootFile");
            }

            @Override // kh.a.c
            public final File a() {
                if (this.f13489b) {
                    return null;
                }
                this.f13489b = true;
                return this.f13494a;
            }
        }

        public final class c extends AbstractC0149a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f13490b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public File[] f13491c;
            public int d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ b f13492e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(b bVar, File rootDir) {
                super(rootDir);
                f.f(rootDir, "rootDir");
                this.f13492e = bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
            
                if (r0.length == 0) goto L22;
             */
            @Override // kh.a.c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.io.File a() {
                /*
                    r5 = this;
                    boolean r0 = r5.f13490b
                    java.io.File r1 = r5.f13494a
                    kh.a$b r2 = r5.f13492e
                    if (r0 != 0) goto L11
                    kh.a r0 = kh.a.this
                    r0.getClass()
                    r0 = 1
                    r5.f13490b = r0
                    return r1
                L11:
                    java.io.File[] r0 = r5.f13491c
                    r3 = 0
                    if (r0 == 0) goto L25
                    int r4 = r5.d
                    kotlin.jvm.internal.f.c(r0)
                    int r0 = r0.length
                    if (r4 >= r0) goto L1f
                    goto L25
                L1f:
                    kh.a r0 = kh.a.this
                    r0.getClass()
                    return r3
                L25:
                    java.io.File[] r0 = r5.f13491c
                    if (r0 != 0) goto L46
                    java.io.File[] r0 = r1.listFiles()
                    r5.f13491c = r0
                    if (r0 != 0) goto L36
                    kh.a r0 = kh.a.this
                    r0.getClass()
                L36:
                    java.io.File[] r0 = r5.f13491c
                    if (r0 == 0) goto L40
                    kotlin.jvm.internal.f.c(r0)
                    int r0 = r0.length
                    if (r0 != 0) goto L46
                L40:
                    kh.a r0 = kh.a.this
                    r0.getClass()
                    return r3
                L46:
                    java.io.File[] r0 = r5.f13491c
                    kotlin.jvm.internal.f.c(r0)
                    int r1 = r5.d
                    int r2 = r1 + 1
                    r5.d = r2
                    r0 = r0[r1]
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: kh.a.b.c.a():java.io.File");
            }
        }

        public /* synthetic */ class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f13493a;

            static {
                int[] iArr = new int[FileWalkDirection.values().length];
                iArr[FileWalkDirection.TOP_DOWN.ordinal()] = 1;
                iArr[FileWalkDirection.BOTTOM_UP.ordinal()] = 2;
                f13493a = iArr;
            }
        }

        public b() {
            ArrayDeque<c> arrayDeque = new ArrayDeque<>();
            this.f13484c = arrayDeque;
            boolean zIsDirectory = a.this.f13481a.isDirectory();
            File file = a.this.f13481a;
            if (zIsDirectory) {
                arrayDeque.push(c(file));
            } else if (file.isFile()) {
                arrayDeque.push(new C0151b(file));
            } else {
                a();
            }
        }

        public final AbstractC0149a c(File file) {
            int i10 = d.f13493a[a.this.f13482b.ordinal()];
            if (i10 == 1) {
                return new c(this, file);
            }
            if (i10 == 2) {
                return new C0150a(this, file);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File f13494a;

        public c(File root) {
            f.f(root, "root");
            this.f13494a = root;
        }

        public abstract File a();
    }

    public a(File file, FileWalkDirection fileWalkDirection) {
        this.f13481a = file;
        this.f13482b = fileWalkDirection;
    }

    @Override // rh.c
    public final Iterator<File> iterator() {
        return new b();
    }
}
