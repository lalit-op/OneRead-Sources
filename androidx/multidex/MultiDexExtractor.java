package androidx.multidex;

import a.a;
import alldocumentreader.office.viewer.filereader.utils.d;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.ads.ADRequestList;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import y4.b;
import y4.c;

/* JADX INFO: loaded from: classes.dex */
public final class MultiDexExtractor implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f3893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f3895c;
    public final RandomAccessFile d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FileChannel f3896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FileLock f3897f;

    public static class ExtractedDex extends File {
        public long crc;

        public ExtractedDex(File file, String str) {
            super(file, str);
            this.crc = -1L;
        }
    }

    public MultiDexExtractor(File file, File file2) {
        Log.i("MultiDex", "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.f3893a = file;
        this.f3895c = file2;
        this.f3894b = m(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.d = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.f3896e = channel;
            try {
                Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                this.f3897f = channel.lock();
                Log.i("MultiDex", file3.getPath() + " locked");
            } catch (IOException e4) {
                e = e4;
                a(this.f3896e);
                throw e;
            } catch (Error e10) {
                e = e10;
                a(this.f3896e);
                throw e;
            } catch (RuntimeException e11) {
                e = e11;
                a(this.f3896e);
                throw e;
            }
        } catch (IOException | Error | RuntimeException e12) {
            a(this.d);
            throw e12;
        }
    }

    public static void D(Context context, long j10, long j11, ArrayList arrayList) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("multidex.version", 4).edit();
        editorEdit.putLong("timestamp", j10);
        editorEdit.putLong("crc", j11);
        editorEdit.putInt("dex.number", arrayList.size() + 1);
        Iterator it = arrayList.iterator();
        int i10 = 2;
        while (it.hasNext()) {
            ExtractedDex extractedDex = (ExtractedDex) it.next();
            editorEdit.putLong(d.b("dex.crc.", i10), extractedDex.crc);
            editorEdit.putLong("dex.time." + i10, extractedDex.lastModified());
            i10++;
        }
        editorEdit.commit();
    }

    public static void a(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e4) {
            Log.w("MultiDex", "Failed to close resource", e4);
        }
    }

    public static void b(ZipFile zipFile, ZipEntry zipEntry, File file, String str) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File fileCreateTempFile = File.createTempFile(a.d("tmp-", str), ".zip", file.getParentFile());
        Log.i("MultiDex", "Extracting " + fileCreateTempFile.getPath());
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[16384];
                while (true) {
                    int i10 = inputStream.read(bArr);
                    if (i10 == -1) {
                        break;
                    } else {
                        zipOutputStream.write(bArr, 0, i10);
                    }
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (!fileCreateTempFile.setReadOnly()) {
                    throw new IOException("Failed to mark readonly \"" + fileCreateTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
                }
                Log.i("MultiDex", "Renaming to " + file.getPath());
                if (fileCreateTempFile.renameTo(file)) {
                    a(inputStream);
                    fileCreateTempFile.delete();
                    return;
                }
                throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            } catch (Throwable th2) {
                zipOutputStream.close();
                throw th2;
            }
        } catch (Throwable th3) {
            a(inputStream);
            fileCreateTempFile.delete();
            throw th3;
        }
    }

    public static long h(File file) {
        long jLastModified = file.lastModified();
        return jLastModified == -1 ? jLastModified - 1 : jLastModified;
    }

    public static long m(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, ADRequestList.ORDER_R);
        try {
            c.a aVarA = c.a(randomAccessFile);
            CRC32 crc32 = new CRC32();
            long j10 = aVarA.f18871b;
            randomAccessFile.seek(aVarA.f18870a);
            int iMin = (int) Math.min(16384L, j10);
            byte[] bArr = new byte[16384];
            while (true) {
                int i10 = randomAccessFile.read(bArr, 0, iMin);
                if (i10 == -1) {
                    break;
                }
                crc32.update(bArr, 0, i10);
                j10 -= (long) i10;
                if (j10 == 0) {
                    break;
                }
                iMin = (int) Math.min(16384L, j10);
            }
            long value = crc32.getValue();
            randomAccessFile.close();
            return value == -1 ? value - 1 : value;
        } catch (Throwable th2) {
            randomAccessFile.close();
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f3897f.release();
        this.f3896e.close();
        this.d.close();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    public final ArrayList q(Context context, boolean z10) throws Throwable {
        String str;
        ArrayList arrayListR;
        StringBuilder sb2 = new StringBuilder("MultiDexExtractor.load(");
        File file = this.f3893a;
        sb2.append(file.getPath());
        sb2.append(", ");
        sb2.append(z10);
        sb2.append(", )");
        Log.i("MultiDex", sb2.toString());
        if (!this.f3897f.isValid()) {
            throw new IllegalStateException("MultiDexExtractor was closed");
        }
        if (z10) {
            if (z10) {
                str = "Forced extraction must be performed.";
            } else {
                str = "Detected that extraction must be performed.";
            }
            Log.i("MultiDex", str);
            ArrayList arrayListU = u();
            D(context, h(file), this.f3894b, arrayListU);
            arrayListR = arrayListU;
        } else {
            SharedPreferences sharedPreferences = context.getSharedPreferences("multidex.version", 4);
            if ((sharedPreferences.getLong("timestamp", -1L) == h(file) && sharedPreferences.getLong("crc", -1L) == this.f3894b) ? false : true) {
                if (z10) {
                    str = "Forced extraction must be performed.";
                } else {
                    str = "Detected that extraction must be performed.";
                }
                Log.i("MultiDex", str);
            } else {
                try {
                    arrayListR = r(context);
                } catch (IOException e4) {
                    Log.w("MultiDex", "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e4);
                    ArrayList arrayListU2 = u();
                    D(context, h(file), this.f3894b, arrayListU2);
                    arrayListR = arrayListU2;
                }
            }
            ArrayList arrayListU3 = u();
            D(context, h(file), this.f3894b, arrayListU3);
            arrayListR = arrayListU3;
        }
        Log.i("MultiDex", "load found " + arrayListR.size() + " secondary dex files");
        return arrayListR;
    }

    public final ArrayList r(Context context) throws IOException {
        Log.i("MultiDex", "loading existing secondary dex files");
        String str = this.f3893a.getName() + ".classes";
        SharedPreferences sharedPreferences = context.getSharedPreferences("multidex.version", 4);
        int i10 = sharedPreferences.getInt("dex.number", 1);
        ArrayList arrayList = new ArrayList(i10 - 1);
        for (int i11 = 2; i11 <= i10; i11++) {
            ExtractedDex extractedDex = new ExtractedDex(this.f3895c, str + i11 + ".zip");
            if (!extractedDex.isFile()) {
                throw new IOException("Missing extracted secondary dex file '" + extractedDex.getPath() + "'");
            }
            extractedDex.crc = m(extractedDex);
            long j10 = sharedPreferences.getLong("dex.crc." + i11, -1L);
            long j11 = sharedPreferences.getLong("dex.time." + i11, -1L);
            long jLastModified = extractedDex.lastModified();
            if (j11 != jLastModified || j10 != extractedDex.crc) {
                throw new IOException("Invalid extracted dex: " + extractedDex + " (key \"\"), expected modification time: " + j11 + ", modification time: " + jLastModified + ", expected crc: " + j10 + ", file crc: " + extractedDex.crc);
            }
            arrayList.add(extractedDex);
        }
        return arrayList;
    }

    public final ArrayList u() throws Throwable {
        Throwable th2;
        boolean z10;
        StringBuilder sb2 = new StringBuilder();
        File file = this.f3893a;
        sb2.append(file.getName());
        sb2.append(".classes");
        String string = sb2.toString();
        b bVar = new b();
        File file2 = this.f3895c;
        File[] fileArrListFiles = file2.listFiles(bVar);
        String str = "MultiDex";
        if (fileArrListFiles == null) {
            Log.w("MultiDex", "Failed to list secondary dex dir content (" + file2.getPath() + ").");
        } else {
            for (File file3 : fileArrListFiles) {
                Log.i("MultiDex", "Trying to delete old file " + file3.getPath() + " of size " + file3.length());
                if (file3.delete()) {
                    Log.i("MultiDex", "Deleted old file " + file3.getPath());
                } else {
                    Log.w("MultiDex", "Failed to delete old file " + file3.getPath());
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(file);
        try {
            ZipEntry entry = zipFile.getEntry("classes2.dex");
            int i10 = 2;
            while (entry != null) {
                ExtractedDex extractedDex = new ExtractedDex(file2, string + i10 + ".zip");
                arrayList.add(extractedDex);
                Log.i(str, "Extraction is needed for file " + extractedDex);
                int i11 = 0;
                boolean z11 = false;
                while (i11 < 3 && !z11) {
                    int i12 = i11 + 1;
                    b(zipFile, entry, extractedDex, string);
                    String str2 = str;
                    try {
                        extractedDex.crc = m(extractedDex);
                        z10 = true;
                        str = str2;
                    } catch (IOException e4) {
                        try {
                            str = str2;
                            Log.w(str, "Failed to read crc from " + extractedDex.getAbsolutePath(), e4);
                            z10 = false;
                        } catch (Throwable th3) {
                            th = th3;
                            str = str2;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        str = str2;
                    }
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Extraction ");
                    sb3.append(z10 ? "succeeded" : "failed");
                    sb3.append(" '");
                    sb3.append(extractedDex.getAbsolutePath());
                    sb3.append("': length ");
                    ZipEntry zipEntry = entry;
                    String str3 = string;
                    sb3.append(extractedDex.length());
                    sb3.append(" - crc: ");
                    sb3.append(extractedDex.crc);
                    Log.i(str, sb3.toString());
                    if (!z10) {
                        extractedDex.delete();
                        if (extractedDex.exists()) {
                            Log.w(str, "Failed to delete corrupted secondary dex '" + extractedDex.getPath() + "'");
                        }
                    }
                    string = str3;
                    entry = zipEntry;
                    z11 = z10;
                    i11 = i12;
                }
                String str4 = string;
                if (!z11) {
                    throw new IOException("Could not create zip file " + extractedDex.getAbsolutePath() + " for secondary dex (" + i10 + ")");
                }
                i10++;
                entry = zipFile.getEntry("classes" + i10 + ".dex");
                string = str4;
                th2 = th;
                try {
                    zipFile.close();
                    throw th2;
                } catch (IOException e10) {
                    Log.w(str, "Failed to close resource", e10);
                    throw th2;
                }
            }
            try {
                zipFile.close();
            } catch (IOException e11) {
                Log.w(str, "Failed to close resource", e11);
            }
            return arrayList;
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
