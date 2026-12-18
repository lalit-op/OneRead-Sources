package kh;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.io.FileAlreadyExistsException;
import kotlin.io.FileSystemException;
import kotlin.io.NoSuchFileException;
import kotlin.jvm.internal.f;
import kotlin.text.j;

/* JADX INFO: loaded from: classes2.dex */
public class b extends fd.b {
    public static void Y(File file, File file2) throws IOException {
        if (!file.exists()) {
            throw new NoSuchFileException(file, null, "The source file doesn't exist.", 2, null);
        }
        if (file2.exists() && !file2.delete()) {
            throw new FileAlreadyExistsException(file, file2, "Tried to overwrite the destination, but failed to delete it.");
        }
        if (file.isDirectory()) {
            if (!file2.mkdirs()) {
                throw new FileSystemException(file, file2, "Failed to create target directory.");
            }
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i10 = fileInputStream.read(bArr);
                    if (i10 < 0) {
                        a0.a.o(fileOutputStream, null);
                        a0.a.o(fileInputStream, null);
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i10);
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        a0.a.o(fileInputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    a0.a.o(fileOutputStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            throw th5;
        }
    }

    public static final String Z(File file) {
        String name = file.getName();
        f.e(name, "name");
        return j.o0(name, "");
    }

    public static final String a0(File file) {
        String name = file.getName();
        f.e(name, "name");
        int iJ0 = j.j0(name, ".", 6);
        if (iJ0 == -1) {
            return name;
        }
        String strSubstring = name.substring(0, iJ0);
        f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
