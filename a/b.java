package a;

import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.pages.FileListActivity;
import alldocumentreader.office.viewer.filereader.utils.debug.TestDialogActivity;
import android.app.Activity;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ProgressBar;
import androidx.concurrent.futures.AbstractResolvableFuture;
import com.my.target.d5;
import com.my.target.s5;
import java.util.concurrent.Callable;
import ka.z;
import la.o;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4c;

    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        this.f2a = i10;
        this.f3b = obj;
        this.f4c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2a) {
            case 0:
                alldocumentreader.office.viewer.filereader.main.home.d dVar = (alldocumentreader.office.viewer.filereader.main.home.d) this.f3b;
                MainActivity mainActivity = (MainActivity) this.f4c;
                MainActivity.a aVar = MainActivity.L;
                kotlin.jvm.internal.f.f(dVar, fd.b.t("Vml0", "ztPy5i8J"));
                kotlin.jvm.internal.f.f(mainActivity, fd.b.t("BmgHc0Ew", "TaAABLgt"));
                dVar.z0();
                mainActivity.I = null;
                m.f23f = false;
                break;
            case 1:
                alldocumentreader.office.viewer.filereader.main.home.d dVar2 = (alldocumentreader.office.viewer.filereader.main.home.d) this.f3b;
                FileListActivity fileListActivity = (FileListActivity) this.f4c;
                FileListActivity.a aVar2 = FileListActivity.O;
                kotlin.jvm.internal.f.f(dVar2, fd.b.t("Vml0", "0rj3sVbL"));
                kotlin.jvm.internal.f.f(fileListActivity, fd.b.t("EGgkc0Aw", "uTNbT1Be"));
                dVar2.z0();
                fileListActivity.E = null;
                break;
            case 2:
                View view = (View) this.f3b;
                View view2 = (View) this.f4c;
                int i10 = TestDialogActivity.f972i;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (view2 != null) {
                    view2.setVisibility(8);
                    break;
                }
                break;
            case 3:
                Activity activity = (Activity) this.f3b;
                View view3 = (View) this.f4c;
                kotlin.jvm.internal.f.f(activity, fd.b.t("VmENdAx2M3R5", "yYct0zMn"));
                kotlin.jvm.internal.f.f(view3, fd.b.t("QHQiYRd0G2lVdw==", "jtMuETU3"));
                try {
                    if (!activity.isDestroyed() && !activity.isFinishing()) {
                        ViewParent parent = view3.getParent();
                        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                        if (viewGroup != null) {
                            viewGroup.removeView(view3);
                        }
                        break;
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    return;
                }
                break;
            case 4:
                com.google.android.exoplayer2.drm.c.a aVar3 = (com.google.android.exoplayer2.drm.c.a) this.f3b;
                ((com.google.android.exoplayer2.drm.c) this.f4c).E(aVar3.f6062a, aVar3.f6063b);
                break;
            case 5:
                com.google.android.exoplayer2.source.hls.playlist.a.b bVar = (com.google.android.exoplayer2.source.hls.playlist.a.b) this.f3b;
                Uri uri = (Uri) this.f4c;
                bVar.f6702i = false;
                bVar.b(uri);
                break;
            case 6:
                o.a aVar4 = (o.a) this.f3b;
                w8.e eVar = (w8.e) this.f4c;
                aVar4.getClass();
                synchronized (eVar) {
                }
                o oVar = aVar4.f13899b;
                int i11 = z.f13456a;
                oVar.f(eVar);
                break;
            case 7:
                o.a aVar5 = (o.a) this.f3b;
                Exception exc = (Exception) this.f4c;
                aVar5.getClass();
                int i12 = z.f13456a;
                aVar5.f13899b.n(exc);
                break;
            case 8:
                Callable callable = (Callable) this.f3b;
                rd.h.b bVar2 = (rd.h.b) this.f4c;
                try {
                    Object objCall = callable.call();
                    rd.h hVar = rd.h.this;
                    hVar.getClass();
                    if (objCall == null) {
                        objCall = AbstractResolvableFuture.f2957g;
                    }
                    if (AbstractResolvableFuture.f2956f.b(hVar, null, objCall)) {
                        AbstractResolvableFuture.d(hVar);
                    }
                } catch (Exception e4) {
                    ((rd.h.a) bVar2).a(e4);
                    return;
                }
                break;
            case 9:
                ((d5.d) this.f3b).a((String) this.f4c);
                break;
            default:
                ((s5) this.f3b).a((ProgressBar) this.f4c);
                break;
        }
    }
}
