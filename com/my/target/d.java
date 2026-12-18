package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.my.target.common.menu.MenuFactory;
import com.my.target.common.models.ImageData;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f8927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f8928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d2.a f8929c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View.OnClickListener f8930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference<i> f8931f;

    public interface a {
        void a(Context context);
    }

    public d(c cVar, MenuFactory menuFactory, d2.a aVar) {
        this.f8927a = cVar;
        this.f8929c = aVar;
        if (cVar == null) {
            this.f8928b = null;
            this.f8930e = null;
            this.d = null;
            return;
        }
        List<c.a> listA = cVar.a();
        if (listA == null || listA.isEmpty()) {
            this.f8928b = null;
        } else {
            this.f8928b = f.a(listA, menuFactory == null ? new b1() : menuFactory);
        }
        this.d = cVar.b();
        this.f8930e = new a.g(this, 24);
    }

    public static d a(c cVar) {
        return a(cVar, null, null);
    }

    public static d a(c cVar, MenuFactory menuFactory, d2.a aVar) {
        return new d(cVar, menuFactory, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        a(view.getContext());
    }

    public void a() {
        f fVar = this.f8928b;
        if (fVar != null) {
            fVar.a((a) null);
        }
        WeakReference<i> weakReference = this.f8931f;
        i iVar = weakReference != null ? weakReference.get() : null;
        if (iVar == null) {
            return;
        }
        c cVar = this.f8927a;
        if (cVar != null) {
            d2.a(cVar.c(), iVar);
        }
        a(iVar);
        this.f8931f.clear();
        this.f8931f = null;
    }

    public void a(Context context) {
        f fVar = this.f8928b;
        if (fVar != null) {
            if (fVar.b()) {
                return;
            }
            this.f8928b.a(context);
        } else {
            String str = this.d;
            if (str != null) {
                y2.a(str, context);
            }
        }
    }

    public void a(i iVar) {
        iVar.setImageBitmap(null);
        iVar.setImageDrawable(null);
        iVar.setVisibility(8);
        iVar.setOnClickListener(null);
    }

    public void a(i iVar, a aVar) {
        if (this.f8927a == null) {
            a(iVar);
            return;
        }
        f fVar = this.f8928b;
        if (fVar != null) {
            fVar.a(aVar);
        }
        this.f8931f = new WeakReference<>(iVar);
        iVar.setVisibility(0);
        iVar.setOnClickListener(this.f8930e);
        if (iVar.hasImage()) {
            return;
        }
        ImageData imageDataC = this.f8927a.c();
        Bitmap bitmap = imageDataC.getBitmap();
        if (bitmap != null) {
            iVar.setImageBitmap(bitmap);
        } else {
            d2.a(imageDataC, iVar, this.f8929c);
        }
    }
}
