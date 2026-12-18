package e;

import alldocumentreader.office.viewer.filereader.data.enumerate.SortContentType;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortOrderType;
import e0.d;
import java.io.File;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f10446b;

        static {
            int[] iArr = new int[SortOrderType.values().length];
            iArr[SortOrderType.ASCENDING.ordinal()] = 1;
            iArr[SortOrderType.DESCENDING.ordinal()] = 2;
            f10445a = iArr;
            int[] iArr2 = new int[SortContentType.values().length];
            iArr2[SortContentType.MODIFIED_DATE.ordinal()] = 1;
            iArr2[SortContentType.FILE_SIZE.ordinal()] = 2;
            iArr2[SortContentType.FILE_NAME.ordinal()] = 3;
            f10446b = iArr2;
        }
    }

    public static void a(d dVar, String newName) {
        f.f(dVar, "<this>");
        f.f(newName, "newName");
        File parentFile = dVar.i().getParentFile();
        if (parentFile == null) {
            return;
        }
        File file = new File(parentFile, newName);
        String name = file.getName();
        f.e(name, "renameFile.name");
        dVar.f10475f = name;
        String path = file.getPath();
        f.e(path, "renameFile.path");
        dVar.f10476g = path;
        dVar.f10474e = file.lastModified();
    }
}
