package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class e1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FilenameFilter f9015b = new FilenameFilter() { // from class: ye.c
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("mytrg_");
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FilenameFilter f9016c = new FilenameFilter() { // from class: ye.d
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.endsWith(".mp4");
        }
    };
    public static volatile e1 d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f9017a;

    public e1(File file) {
        this.f9017a = file;
    }

    public static e1 a(Context context) {
        e1 e1Var = d;
        if (e1Var == null) {
            synchronized (e1.class) {
                e1Var = d;
                if (e1Var == null) {
                    File cacheDir = context.getCacheDir();
                    boolean zMkdir = (cacheDir == null || cacheDir.exists()) ? true : cacheDir.mkdir();
                    if (!zMkdir) {
                        c9.c("DiskCache is unable to create cache dir");
                        return null;
                    }
                    File file = new File(cacheDir, "mytargetcache");
                    if (!file.exists()) {
                        zMkdir = file.mkdir();
                    }
                    if (!zMkdir) {
                        c9.c("DiskCache is unable to create cache dir");
                        return null;
                    }
                    if (file.isDirectory() && file.canWrite()) {
                        e1 e1Var2 = new e1(file);
                        d = e1Var2;
                        e1Var = e1Var2;
                    }
                }
            }
        }
        return e1Var;
    }

    public final int a(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[8192];
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 8192);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream, 8192);
        int i10 = 0;
        while (true) {
            try {
                int i11 = bufferedInputStream.read(bArr, 0, 8192);
                if (i11 == -1) {
                    break;
                }
                bufferedOutputStream.write(bArr, 0, i11);
                i10 += i11;
            } catch (Throwable th2) {
                try {
                    bufferedOutputStream.close();
                } catch (Throwable th3) {
                    a.j.n(th3, new StringBuilder("DiskCache: Error - "));
                }
                try {
                    bufferedInputStream.close();
                    throw th2;
                } catch (Throwable th4) {
                    a.j.n(th4, new StringBuilder("DiskCache: Error - "));
                    throw th2;
                }
            }
        }
        bufferedOutputStream.flush();
        try {
            bufferedOutputStream.close();
        } catch (Throwable th5) {
            a.j.n(th5, new StringBuilder("DiskCache: Error - "));
        }
        try {
            bufferedInputStream.close();
        } catch (Throwable th6) {
            a.j.n(th6, new StringBuilder("DiskCache: Error - "));
        }
        return i10;
    }

    public synchronized Bitmap a(String str) {
        String str2;
        a();
        File fileA = a(str, ".img");
        if (fileA.exists()) {
            c9.a("DiskCache: Get image - " + fileA.getPath());
            try {
                return BitmapFactory.decodeFile(fileA.getAbsolutePath());
            } catch (OutOfMemoryError e4) {
                System.gc();
                c9.c("DiskCache OOME, trying once again");
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = 2;
                    return BitmapFactory.decodeFile(fileA.getAbsolutePath(), options);
                } catch (OutOfMemoryError unused) {
                    str2 = "DiskCache OOME, called twice - " + e4;
                    c9.c(str2);
                    return null;
                }
            } catch (Throwable th2) {
                str2 = "DiskCache exception - " + th2;
                c9.c(str2);
                return null;
            }
        }
        return null;
    }

    public synchronized File a(int i10, String str, boolean z10) {
        OutputStreamWriter outputStreamWriter;
        a();
        File fileA = a(Integer.toString(i10), ".json");
        c9.a("DiskCache: Save text - " + fileA.getPath());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (fileA.exists() && z10) {
            jCurrentTimeMillis = fileA.lastModified();
        }
        try {
            outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileA), Charset.forName("UTF-8").newEncoder());
            try {
                outputStreamWriter.write(str);
                outputStreamWriter.close();
                if (!fileA.setLastModified(jCurrentTimeMillis)) {
                    c9.a("DiskCache: Unable to set last modified to file - " + fileA.getPath());
                }
                return fileA;
            } catch (Throwable th2) {
                th = th2;
                c9.c("DiskCache exception - " + th);
                if (outputStreamWriter != null) {
                    try {
                        outputStreamWriter.close();
                    } catch (Throwable unused) {
                    }
                }
                return null;
            }
        } catch (Throwable th3) {
            th = th3;
            outputStreamWriter = null;
        }
    }

    public synchronized File a(InputStream inputStream, String str) {
        FileOutputStream fileOutputStream;
        try {
            a();
            File fileA = a(str, ".img");
            c9.a("DiskCache: Save image - " + fileA.getPath());
            try {
                fileOutputStream = new FileOutputStream(fileA);
                try {
                    a(inputStream, fileOutputStream);
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        c9.c("DiskCache exception - " + th2);
                    }
                    return fileA;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        c9.c("DiskCache exception - " + th);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th4) {
                                c9.c("DiskCache exception - " + th4);
                            }
                        }
                        return null;
                    } catch (Throwable th5) {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th6) {
                                c9.c("DiskCache exception - " + th6);
                            }
                        }
                        throw th5;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                fileOutputStream = null;
            }
        } catch (Throwable th8) {
            throw th8;
        }
    }

    public synchronized String a(int i10, long j10) {
        FileInputStream fileInputStream;
        String str;
        try {
            a();
            File fileA = a(Integer.toString(i10), ".json");
            if (fileA.exists()) {
                if (fileA.isFile() && fileA.lastModified() + j10 < System.currentTimeMillis()) {
                    c9.a("DiskCache: Remove expired file - " + fileA.getPath());
                    if (!fileA.delete()) {
                        c9.a("DiskCache: Unable to delete file - " + fileA.getAbsolutePath());
                    }
                    return null;
                }
                c9.a("DiskCache: Get text - " + fileA.getPath());
                try {
                    fileInputStream = new FileInputStream(fileA);
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, "UTF-8"));
                        char[] cArr = new char[1024];
                        while (true) {
                            int i11 = bufferedReader.read(cArr);
                            if (i11 == -1) {
                                break;
                            }
                            sb2.append(new String(cArr, 0, i11));
                        }
                        if (sb2.length() != 0) {
                            String string = sb2.toString();
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                c9.c("DiskCache exception - " + th2);
                            }
                            return string;
                        }
                        c9.a("DiskCache: Error - cache file is empty");
                        try {
                            fileInputStream.close();
                        } catch (Throwable th3) {
                            str = "DiskCache exception - " + th3;
                            c9.c(str);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            c9.c("DiskCache exception - " + th);
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th5) {
                                    str = "DiskCache exception - " + th5;
                                    c9.c(str);
                                }
                            }
                            return null;
                        } catch (Throwable th6) {
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th7) {
                                    c9.c("DiskCache exception - " + th7);
                                }
                            }
                            throw th6;
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                    fileInputStream = null;
                }
                throw th;
            }
            return null;
        } catch (Throwable th9) {
            throw th9;
        }
    }

    public synchronized void a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (this.f9017a.lastModified() + 604800000 < jCurrentTimeMillis) {
                File[] fileArrListFiles = this.f9017a.listFiles(f9015b);
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        if (file.isFile() && file.lastModified() + 604800000 < jCurrentTimeMillis) {
                            c9.a("DiskCache: Remove expired file - " + file.getPath());
                            if (!file.delete()) {
                                c9.a("DiskCache: Unable to delete file - " + file.getAbsolutePath());
                            }
                        }
                    }
                }
                if (!this.f9017a.setLastModified(jCurrentTimeMillis)) {
                    c9.a("DiskCache: Unable to set last modified to dir - " + this.f9017a.getAbsolutePath());
                }
            }
            File[] fileArrListFiles2 = this.f9017a.listFiles(f9016c);
            if (fileArrListFiles2 != null && fileArrListFiles2.length > 10) {
                Arrays.sort(fileArrListFiles2, new ia.c(3));
                for (int length = fileArrListFiles2.length - 1; length >= 10; length--) {
                    String path = fileArrListFiles2[length].getPath();
                    c9.a("DiskCache: Remove redundant video - " + path);
                    if (!fileArrListFiles2[length].delete()) {
                        c9.a("DiskCache: Unable to remove file - " + path);
                    }
                }
            }
        } catch (Throwable th2) {
            c9.c("DiskCache exception - " + th2);
        }
    }

    public synchronized File b(InputStream inputStream, String str) {
        FileOutputStream fileOutputStream;
        try {
            a();
            File fileA = a(str, ".mp4");
            c9.a("DiskCache: Save video - " + fileA.getPath());
            try {
                fileOutputStream = new FileOutputStream(fileA);
                try {
                    a(inputStream, fileOutputStream);
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        c9.c("DiskCache exception - " + th2);
                    }
                    return fileA;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        c9.c("DiskCache exception - " + th);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th4) {
                                c9.c("DiskCache exception - " + th4);
                            }
                        }
                        return null;
                    } catch (Throwable th5) {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th6) {
                                c9.c("DiskCache exception - " + th6);
                            }
                        }
                        throw th5;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                fileOutputStream = null;
            }
        } catch (Throwable th8) {
            throw th8;
        }
    }

    public String b(String str) {
        return b(str, ".img");
    }

    public final synchronized String b(String str, String str2) {
        a();
        File fileA = a(str, str2);
        if (fileA.exists()) {
            c9.a("DiskCache: Get path - " + fileA.getPath());
            try {
                return fileA.getAbsolutePath();
            } catch (Throwable th2) {
                c9.c("DiskCache exception - " + th2);
                return null;
            }
        }
        return null;
    }

    public String c(String str) {
        return b(str, ".mp4");
    }

    public final File a(String str, String str2) {
        String str3 = "mytrg_" + f1.c(str) + str2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f9017a.getAbsolutePath());
        return new File(alldocumentreader.office.viewer.filereader.utils.d.e(sb2, File.separator, str3));
    }
}
