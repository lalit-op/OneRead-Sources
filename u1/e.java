package u1;

import android.graphics.Bitmap;
import androidx.appcompat.widget.wps.fc.hslf.usermodel.PictureData;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.system.g;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f16399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final LinkedHashMap f16400g = new LinkedHashMap(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16401a;
    public g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f16404e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f16403c = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f16402b = new HashMap();

    public e(g gVar) {
        this.d = gVar;
        File fileE = (gVar == null || gVar.i() == null) ? null : ((alldocumentreader.office.viewer.filereader.viewer.wps.g) gVar.i()).e();
        if (fileE == null) {
            if (gVar == null || gVar.c() == null || gVar.c().c() == null) {
                return;
            }
            gVar.c().c().a(false, new Throwable("SD Card Error"));
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(fileE.getAbsolutePath());
        String str = File.separator;
        String strE = alldocumentreader.office.viewer.filereader.utils.d.e(sb2, str, "tempPic");
        this.f16401a = strE;
        File file = new File(strE);
        if (!file.exists()) {
            file.mkdir();
        }
        String str2 = file.getAbsolutePath() + str + System.currentTimeMillis();
        this.f16401a = str2;
        File file2 = new File(str2);
        if (file2.exists()) {
            return;
        }
        file2.mkdir();
    }

    public final synchronized void a(String str, Bitmap bitmap) {
        if (f16399f > 8388608) {
            LinkedHashMap linkedHashMap = f16400g;
            String str2 = (String) ((Map.Entry) linkedHashMap.entrySet().iterator().next()).getKey();
            Bitmap bitmap2 = (Bitmap) linkedHashMap.get(str2);
            f16399f -= bitmap2.getWidth() * bitmap2.getHeight();
            ((Bitmap) linkedHashMap.remove(str2)).recycle();
        }
        f16399f = (bitmap.getHeight() * bitmap.getHeight()) + f16399f;
        f16400g.put(str, bitmap);
    }

    public final int b(PictureData pictureData) {
        HashMap map = this.f16402b;
        Integer num = (Integer) map.get(pictureData.getTempFilePath());
        if (num != null) {
            return num.intValue();
        }
        a aVar = new a();
        aVar.f16388c = pictureData.getTempFilePath();
        aVar.f16386a = (byte) pictureData.getType();
        ArrayList arrayList = this.f16403c;
        int size = arrayList.size();
        arrayList.add(aVar);
        map.put(pictureData.getTempFilePath(), Integer.valueOf(size));
        return size;
    }

    public final int c(PackagePart packagePart) {
        String absolutePath;
        String name = packagePart.getPartName().getName();
        HashMap map = this.f16402b;
        Integer num = (Integer) map.get(name);
        if (num != null) {
            return num.intValue();
        }
        a aVar = new a();
        try {
            File file = new File(this.f16401a + File.separator + (String.valueOf(System.currentTimeMillis()) + ".tmp"));
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            InputStream inputStream = packagePart.getInputStream();
            byte[] bArr = new byte[8192];
            while (true) {
                int i10 = inputStream.read(bArr, 0, 8192);
                if (i10 == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i10);
            }
            inputStream.close();
            fileOutputStream.close();
            absolutePath = file.getAbsolutePath();
        } catch (Exception e4) {
            g gVar = this.d;
            if (gVar != null && gVar.c() != null && this.d.c().c() != null) {
                this.d.c().c().a(false, e4);
            }
            absolutePath = null;
        }
        aVar.f16388c = absolutePath;
        aVar.a(packagePart.getPartName().getExtension());
        ArrayList arrayList = this.f16403c;
        int size = arrayList.size();
        arrayList.add(aVar);
        map.put(name, Integer.valueOf(size));
        return size;
    }

    public final int d(a aVar) {
        String strK;
        String str = aVar.f16388c;
        if (str == null) {
            byte[] bArr = aVar.f16387b;
            try {
                strK = k(bArr, 0, bArr.length);
            } catch (Exception e4) {
                this.d.c().c().a(false, e4);
                strK = null;
            }
            aVar.f16388c = strK;
            aVar.f16387b = null;
        } else {
            int iJ = j(str);
            if (iJ >= 0) {
                return iJ;
            }
        }
        ArrayList arrayList = this.f16403c;
        int size = arrayList.size();
        arrayList.add(aVar);
        this.f16402b.put(aVar.f16388c, Integer.valueOf(size));
        return size;
    }

    public final void e(int i10, String str) {
        f();
        b bVar = this.f16404e;
        if (bVar != null) {
            synchronized (bVar.f16389a) {
                if (bVar.c(str)) {
                    ((List) bVar.d.get(str)).add(Integer.valueOf(i10));
                    if (bVar.f16392e.get(Integer.valueOf(i10)) == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(str);
                        bVar.f16392e.put(Integer.valueOf(i10), arrayList);
                    } else {
                        ((List) bVar.f16392e.get(Integer.valueOf(i10))).add(str);
                    }
                }
            }
        }
    }

    public final void f() {
        b bVar = this.f16404e;
        if (bVar == null) {
            this.f16404e = new b(this.d);
        } else {
            bVar.f16389a = this.d;
        }
    }

    public final synchronized void g() {
        Iterator it = f16400g.values().iterator();
        while (it.hasNext()) {
            ((Bitmap) it.next()).recycle();
        }
        f16400g.clear();
        f16399f = 0;
    }

    public final String h(int i10, byte b10, String str, int i11, int i12, boolean z10) {
        String str2 = str.substring(0, str.length() - 4) + "converted.tmp";
        f();
        b bVar = this.f16404e;
        synchronized (bVar) {
            bVar.f16389a.h(26, Boolean.TRUE);
            if (z10) {
                bVar.a(b10, str, str2, i11, i12, true);
            } else {
                f fVar = new f(bVar, b10, str, str2, i11, i12);
                bVar.f16390b.add(fVar);
                bVar.f16391c.put(str2, fVar);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(i10));
                bVar.d.put(str2, arrayList);
                if (bVar.f16392e.get(Integer.valueOf(i10)) == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(str2);
                    bVar.f16392e.put(Integer.valueOf(i10), arrayList2);
                } else {
                    ((List) bVar.f16392e.get(Integer.valueOf(i10))).add(str2);
                }
                if (bVar.f16390b.size() == 1) {
                    ((Thread) bVar.f16390b.get(0)).start();
                }
            }
        }
        return str2;
    }

    public final a i(int i10) {
        if (i10 < 0) {
            return null;
        }
        ArrayList arrayList = this.f16403c;
        if (i10 >= arrayList.size()) {
            return null;
        }
        return (a) arrayList.get(i10);
    }

    public final int j(String str) {
        Integer num = (Integer) this.f16402b.get(str);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public final String k(byte[] bArr, int i10, int i11) {
        String str = String.valueOf(System.currentTimeMillis()) + ".tmp";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f16401a);
        File file = new File(alldocumentreader.office.viewer.filereader.utils.d.e(sb2, File.separator, str));
        try {
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(bArr, i10, i11);
            fileOutputStream.close();
        } catch (Exception e4) {
            this.d.c().c().a(false, e4);
        }
        return file.getAbsolutePath();
    }
}
