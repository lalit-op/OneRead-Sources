package fi;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.progress.ProgressMonitor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d<T> extends g<T> {
    public d(g.a aVar) {
        super(aVar);
    }

    public static void f(File file, File file2, boolean z10) throws ZipException {
        if (!z10) {
            if (!file2.delete()) {
                throw new ZipException("Could not delete temporary file");
            }
        } else {
            if (!file.delete()) {
                throw new ZipException("cannot delete old zip file");
            }
            if (!file2.renameTo(file)) {
                throw new ZipException("cannot rename modified zip file");
            }
        }
    }

    public static void g(RandomAccessFile randomAccessFile, di.h hVar, long j10, long j11, ProgressMonitor progressMonitor, int i10) throws ZipException {
        long j12 = j11 + j10;
        long j13 = 0;
        if (j10 < 0 || j12 < 0 || j10 > j12) {
            throw new ZipException("invalid offsets");
        }
        if (j10 == j12) {
            return;
        }
        try {
            randomAccessFile.seek(j10);
            long j14 = j12 - j10;
            byte[] bArr = j14 < ((long) i10) ? new byte[(int) j14] : new byte[i10];
            while (true) {
                int i11 = randomAccessFile.read(bArr);
                if (i11 == -1) {
                    return;
                }
                hVar.write(bArr, 0, i11);
                long j15 = i11;
                progressMonitor.a(j15);
                j13 += j15;
                if (j13 == j14) {
                    return;
                }
                if (((long) bArr.length) + j13 > j14) {
                    bArr = new byte[(int) (j14 - j13)];
                }
            }
        } catch (IOException e4) {
            throw new ZipException(e4);
        }
    }

    public static int h(ArrayList arrayList, ei.f fVar) throws ZipException {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (((ei.f) arrayList.get(i10)).equals(fVar)) {
                return i10;
            }
        }
        throw new ZipException("Could not find file header in list of central directory file headers");
    }
}
