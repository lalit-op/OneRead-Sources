package h;

import android.text.TextPaint;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11658c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b(Object obj, int i10, int i11, Object obj2) {
        this.f11656a = i11;
        this.f11658c = obj;
        this.f11657b = i10;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ef  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        int i10;
        int i11 = this.f11656a;
        int i12 = this.f11657b;
        Object obj = this.d;
        Object obj2 = this.f11658c;
        switch (i11) {
            case 0:
                d dVar = (d) obj2;
                RecyclerView.d0 d0Var = (RecyclerView.d0) obj;
                kotlin.jvm.internal.f.f(dVar, fd.b.t("PGhec10w", "pKH7yElZ"));
                kotlin.jvm.internal.f.f(d0Var, fd.b.t("VmgBbAFlcg==", "31oAZaZD"));
                if (dVar.f11667l[i12] != 0 && !dVar.f11666k) {
                    AppCompatTextView appCompatTextView = ((d.a) d0Var).f11669e;
                    TextPaint paint = appCompatTextView.getPaint();
                    CharSequence text = appCompatTextView.getText();
                    String string = text.toString();
                    try {
                        int width = (appCompatTextView.getWidth() - appCompatTextView.getPaddingLeft()) - appCompatTextView.getPaddingRight();
                        if (width > 0) {
                            fd.b.t("BmUWdA==", "cmnItUSH");
                            List<String> listM0 = kotlin.text.j.m0(text, new String[]{" "});
                            StringBuilder sb2 = new StringBuilder();
                            for (String str : listM0) {
                                float f10 = width;
                                if (paint.measureText(str) <= f10) {
                                    sb2.append(str);
                                } else {
                                    StringBuilder sb3 = new StringBuilder();
                                    int i13 = 0;
                                    float fMeasureText = 0.0f;
                                    while (i13 < str.length()) {
                                        char cCharAt = str.charAt(i13);
                                        if (paint.measureText(String.valueOf(cCharAt)) + fMeasureText <= f10) {
                                            sb3.append(cCharAt);
                                            fMeasureText += paint.measureText(String.valueOf(cCharAt));
                                            i10 = 1;
                                        } else {
                                            i13--;
                                            do {
                                                StringBuilder sb4 = new StringBuilder();
                                                sb4.append((Object) sb3);
                                                sb4.append('-');
                                                if (paint.measureText(sb4.toString()) > f10) {
                                                    sb3.deleteCharAt(kotlin.text.j.d0(sb3));
                                                    i13--;
                                                    if (!(sb3.length() == 0)) {
                                                    }
                                                }
                                                if (sb3.length() == 0) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                if (!z10 && i13 != 0) {
                                                    sb2.append((CharSequence) sb3);
                                                    sb2.append(fd.b.t("SSA=", "Y3GECZvz"));
                                                    sb3.setLength(0);
                                                    i10 = 1;
                                                    fMeasureText = 0.0f;
                                                }
                                                sb3.setLength(0);
                                                sb3.append(str);
                                                sb2.append((CharSequence) sb3);
                                            } while (i13 != 0);
                                            if (sb3.length() == 0) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            if (!z10) {
                                                sb2.append((CharSequence) sb3);
                                                sb2.append(fd.b.t("SSA=", "Y3GECZvz"));
                                                sb3.setLength(0);
                                                i10 = 1;
                                                fMeasureText = 0.0f;
                                            }
                                            sb3.setLength(0);
                                            sb3.append(str);
                                            sb2.append((CharSequence) sb3);
                                        }
                                        i13 += i10;
                                    }
                                    sb2.append((CharSequence) sb3);
                                }
                                sb2.append(" ");
                            }
                            String string2 = sb2.toString();
                            kotlin.jvm.internal.f.e(string2, fd.b.t("IGU4VA14TS5Ebxl0IWlfZ3Ip", "j7NOh94d"));
                            string = kotlin.text.j.q0(kotlin.text.j.r0(string2).toString()).toString();
                            break;
                        }
                    } catch (Throwable th2) {
                        fd.b.P(fd.b.t("AmwsYRd0", "3wF81gx3"), th2);
                    }
                    appCompatTextView.setText(string);
                    break;
                }
                break;
            default:
                ka.l.a aVar = (ka.l.a) obj;
                for (ka.l.c cVar : (CopyOnWriteArraySet) obj2) {
                    if (!cVar.d) {
                        if (i12 != -1) {
                            cVar.f13401b.a(i12);
                        }
                        cVar.f13402c = true;
                        aVar.invoke(cVar.f13400a);
                    }
                }
                break;
        }
    }
}
