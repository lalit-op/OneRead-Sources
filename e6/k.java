package e6;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.graphics.Path;
import com.airbnb.lottie.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(19)
public final class k implements l, i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f10649a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f10650b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f10651c = new Path();
    public final ArrayList d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MergePaths f10652e;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10653a;

        static {
            int[] iArr = new int[MergePaths.MergePathsMode.values().length];
            f10653a = iArr;
            try {
                iArr[MergePaths.MergePathsMode.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10653a[MergePaths.MergePathsMode.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10653a[MergePaths.MergePathsMode.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10653a[MergePaths.MergePathsMode.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10653a[MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public k(MergePaths mergePaths) {
        mergePaths.getClass();
        this.f10652e = mergePaths;
    }

    @TargetApi(19)
    public final void a(Path.Op op) {
        Matrix matrixD;
        Matrix matrixD2;
        Path path = this.f10650b;
        path.reset();
        Path path2 = this.f10649a;
        path2.reset();
        ArrayList arrayList = this.d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            l lVar = (l) arrayList.get(size);
            if (lVar instanceof c) {
                c cVar = (c) lVar;
                ArrayList arrayList2 = (ArrayList) cVar.d();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path path3 = ((l) arrayList2.get(size2)).getPath();
                    f6.o oVar = cVar.f10606k;
                    if (oVar != null) {
                        matrixD2 = oVar.d();
                    } else {
                        matrixD2 = cVar.f10599c;
                        matrixD2.reset();
                    }
                    path3.transform(matrixD2);
                    path.addPath(path3);
                }
            } else {
                path.addPath(lVar.getPath());
            }
        }
        int i10 = 0;
        l lVar2 = (l) arrayList.get(0);
        if (lVar2 instanceof c) {
            c cVar2 = (c) lVar2;
            List<l> listD = cVar2.d();
            while (true) {
                ArrayList arrayList3 = (ArrayList) listD;
                if (i10 >= arrayList3.size()) {
                    break;
                }
                Path path4 = ((l) arrayList3.get(i10)).getPath();
                f6.o oVar2 = cVar2.f10606k;
                if (oVar2 != null) {
                    matrixD = oVar2.d();
                } else {
                    matrixD = cVar2.f10599c;
                    matrixD.reset();
                }
                path4.transform(matrixD);
                path2.addPath(path4);
                i10++;
            }
        } else {
            path2.set(lVar2.getPath());
        }
        this.f10651c.op(path2, path, op);
    }

    @Override // e6.b
    public final void b(List<b> list, List<b> list2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((l) arrayList.get(i10)).b(list, list2);
            i10++;
        }
    }

    @Override // e6.i
    public final void d(ListIterator<b> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            b bVarPrevious = listIterator.previous();
            if (bVarPrevious instanceof l) {
                this.d.add((l) bVarPrevious);
                listIterator.remove();
            }
        }
    }

    @Override // e6.l
    public final Path getPath() {
        Path.Op op;
        Path path = this.f10651c;
        path.reset();
        MergePaths mergePaths = this.f10652e;
        if (mergePaths.f5223b) {
            return path;
        }
        int i10 = a.f10653a[mergePaths.f5222a.ordinal()];
        if (i10 == 1) {
            int i11 = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i11 >= arrayList.size()) {
                    break;
                }
                path.addPath(((l) arrayList.get(i11)).getPath());
                i11++;
            }
        } else {
            if (i10 == 2) {
                op = Path.Op.UNION;
            } else if (i10 == 3) {
                op = Path.Op.REVERSE_DIFFERENCE;
            } else if (i10 == 4) {
                op = Path.Op.INTERSECT;
            } else if (i10 == 5) {
                op = Path.Op.XOR;
            }
            a(op);
        }
        return path;
    }
}
