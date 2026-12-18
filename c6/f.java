package c6;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f4916a = new HashMap();

    public class a implements n<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f4917a;

        public a(String str) {
            this.f4917a = str;
        }

        @Override // c6.n
        public final void onResult(e eVar) {
            f.f4916a.remove(this.f4917a);
        }
    }

    public class b implements n<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f4918a;

        public b(String str) {
            this.f4918a = str;
        }

        @Override // c6.n
        public final void onResult(Throwable th2) {
            f.f4916a.remove(this.f4918a);
        }
    }

    public class c implements Callable<q<e>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f4919a;

        public c(e eVar) {
            this.f4919a = eVar;
        }

        @Override // java.util.concurrent.Callable
        public final q<e> call() {
            return new q<>(this.f4919a);
        }
    }

    public static s<e> a(String str, Callable<q<e>> callable) {
        e eVar = str == null ? null : h6.f.f11812b.f11813a.get(str);
        if (eVar != null) {
            return new s<>(new c(eVar), false);
        }
        HashMap map = f4916a;
        if (str != null && map.containsKey(str)) {
            return (s) map.get(str);
        }
        s<e> sVar = new s<>(callable, false);
        if (str != null) {
            a aVar = new a(str);
            synchronized (sVar) {
                if (sVar.d != null && sVar.d.f5001a != null) {
                    aVar.onResult(sVar.d.f5001a);
                }
                sVar.f5005a.add(aVar);
            }
            sVar.b(new b(str));
            map.put(str, sVar);
        }
        return sVar;
    }

    public static q<e> b(Context context, String str, String str2) {
        try {
            return str.endsWith(".zip") ? f(new ZipInputStream(context.getAssets().open(str)), str2) : c(context.getAssets().open(str), str2);
        } catch (IOException e4) {
            return new q<>(e4);
        }
    }

    public static q<e> c(InputStream inputStream, String str) {
        try {
            int i10 = okio.d.f15101a;
            a0.b bVar = new a0.b();
            if (inputStream == null) {
                throw new IllegalArgumentException("in == null");
            }
            okio.f fVar = new okio.f(new okio.c(inputStream, bVar));
            String[] strArr = JsonReader.f5314e;
            q<e> qVarD = d(new com.airbnb.lottie.parser.moshi.a(fVar), str, true);
            m6.g.b(inputStream);
            return qVarD;
        } catch (Throwable th2) {
            m6.g.b(inputStream);
            throw th2;
        }
    }

    public static q d(com.airbnb.lottie.parser.moshi.a aVar, String str, boolean z10) {
        try {
            e eVarA = l6.q.a(aVar);
            if (str != null) {
                h6.f.f11812b.f11813a.put(str, eVarA);
            }
            return new q(eVarA);
        } catch (Exception e4) {
            return new q(e4);
        } finally {
            if (z10) {
                m6.g.b(aVar);
            }
        }
    }

    public static q e(int i10, String str, Context context) {
        try {
            return c(context.getResources().openRawResource(i10), str);
        } catch (Resources.NotFoundException e4) {
            return new q(e4);
        }
    }

    public static q<e> f(ZipInputStream zipInputStream, String str) {
        try {
            return g(zipInputStream, str);
        } finally {
            m6.g.b(zipInputStream);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static q<e> g(ZipInputStream zipInputStream, String str) {
        m next;
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            e eVar = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (!name.contains("__MACOSX")) {
                    if (nextEntry.getName().contains(".json")) {
                        int i10 = okio.d.f15101a;
                        okio.f fVar = new okio.f(new okio.c(zipInputStream, new a0.b()));
                        String[] strArr = JsonReader.f5314e;
                        eVar = (e) d(new com.airbnb.lottie.parser.moshi.a(fVar), null, false).f5001a;
                    } else if (name.contains(".png") || name.contains(".webp")) {
                        String[] strArrSplit = name.split(PackagingURIHelper.FORWARD_SLASH_STRING);
                        map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                    }
                    nextEntry = zipInputStream.getNextEntry();
                }
                zipInputStream.closeEntry();
                nextEntry = zipInputStream.getNextEntry();
            }
            if (eVar == null) {
                return new q<>(new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                Iterator<m> it = eVar.d.values().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!next.f4977c.equals(str2));
                if (next != null) {
                    Bitmap bitmap = (Bitmap) entry.getValue();
                    m6.g.a aVar = m6.g.f14383a;
                    int width = bitmap.getWidth();
                    int i11 = next.f4975a;
                    int i12 = next.f4976b;
                    if (width != i11 || bitmap.getHeight() != i12) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i11, i12, true);
                        bitmap.recycle();
                        bitmap = bitmapCreateScaledBitmap;
                    }
                    next.d = bitmap;
                }
            }
            for (Map.Entry<String, m> entry2 : eVar.d.entrySet()) {
                if (entry2.getValue().d == null) {
                    return new q<>(new IllegalStateException("There is no image for " + entry2.getValue().f4977c));
                }
            }
            if (str != null) {
                h6.f.f11812b.f11813a.put(str, eVar);
            }
            return new q<>(eVar);
        } catch (IOException e4) {
            return new q<>(e4);
        }
    }

    public static String h(Context context, int i10) {
        StringBuilder sb2 = new StringBuilder("rawRes");
        sb2.append((context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_");
        sb2.append(i10);
        return sb2.toString();
    }
}
