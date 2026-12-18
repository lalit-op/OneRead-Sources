package h0;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.main.d;
import alldocumentreader.office.viewer.filereader.main.e;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.f.view.RoundRecImageView;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class a extends RecyclerView.g<b> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<String> f11719g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InterfaceC0126a f11720h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11721i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11722j;

    /* JADX INFO: renamed from: h0.a$a, reason: collision with other inner class name */
    public interface InterfaceC0126a {
        void l(int i10);

        void q();
    }

    public final class b extends RecyclerView.d0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f11723f = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final RoundRecImageView f11724c;
        public final ImageView d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ImageView f11725e;

        public b(a aVar, View view) {
            super(view);
            View viewFindViewById = view.findViewById(R.id.iv_photo);
            f.e(viewFindViewById, "view.findViewById(R.id.iv_photo)");
            this.f11724c = (RoundRecImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.iv_add_photo);
            f.e(viewFindViewById2, "view.findViewById(R.id.iv_add_photo)");
            ImageView imageView = (ImageView) viewFindViewById2;
            this.d = imageView;
            View viewFindViewById3 = view.findViewById(R.id.iv_delete);
            f.e(viewFindViewById3, "view.findViewById(R.id.iv_delete)");
            ImageView imageView2 = (ImageView) viewFindViewById3;
            this.f11725e = imageView2;
            imageView.setOnClickListener(new d(aVar, 20));
            imageView2.setOnClickListener(new e(3, aVar, this));
        }
    }

    public a(ArrayList data, InterfaceC0126a listener) {
        f.f(data, "data");
        f.f(listener, "listener");
        this.f11719g = data;
        this.f11720h = listener;
        this.f11721i = true;
        this.f11722j = R.layout.fb_item_rcv_photo;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemCount() {
        boolean z10 = this.f11721i;
        List<String> list = this.f11719g;
        return z10 ? list.size() + 1 : list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final void onBindViewHolder(RecyclerView.d0 d0Var, int i10) {
        int i11;
        Bitmap bitmapCreateBitmap;
        b holder = (b) d0Var;
        f.f(holder, "holder");
        List<String> list = this.f11719g;
        int size = list.size();
        ImageView imageView = holder.f11725e;
        RoundRecImageView roundRecImageView = holder.f11724c;
        ImageView imageView2 = holder.d;
        if (i10 == size) {
            imageView2.setImageResource(i10 > 0 ? R.drawable.fb_ic_feedback_add : R.drawable.fb_layerlist_svg_add_photo);
            imageView2.setVisibility(0);
            roundRecImageView.setVisibility(8);
            imageView.setVisibility(8);
            return;
        }
        String str = list.get(i10);
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            options.inJustDecodeBounds = false;
            int i12 = options.outHeight;
            int i13 = i12 > 200 ? i12 / 200 : 1;
            int i14 = options.outWidth;
            int i15 = i14 > 200 ? i14 / 200 : 1;
            if (i13 <= i15) {
                i13 = i15;
            }
            options.inSampleSize = i13;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
            if (bitmapDecodeFile != null) {
                try {
                    int attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 1);
                    if (attributeInt == 3) {
                        i11 = ShapeTypes.MATH_EQUAL;
                    } else if (attributeInt != 6) {
                        i11 = attributeInt != 8 ? 0 : 270;
                    } else {
                        i11 = 90;
                    }
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
                if (i11 != 0) {
                    Matrix matrix = new Matrix();
                    matrix.postRotate(i11);
                    try {
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
                    } catch (OutOfMemoryError e10) {
                        e10.printStackTrace();
                        bitmapCreateBitmap = null;
                    }
                    if (bitmapCreateBitmap == null) {
                        bitmapCreateBitmap = bitmapDecodeFile;
                    }
                    if (bitmapDecodeFile != bitmapCreateBitmap) {
                        bitmapDecodeFile.recycle();
                    }
                    bitmapDecodeFile = bitmapCreateBitmap;
                }
                roundRecImageView.setImageBitmap(bitmapDecodeFile);
            }
        } catch (Throwable th2) {
            try {
                roundRecImageView.setImageBitmap(BitmapFactory.decodeFile(str));
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
            th2.printStackTrace();
        }
        imageView2.setVisibility(8);
        roundRecImageView.setVisibility(0);
        imageView.setVisibility(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final RecyclerView.d0 onCreateViewHolder(ViewGroup parent, int i10) {
        f.f(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(this.f11722j, parent, false);
        f.e(viewInflate, "from(parent.context).inf…ayoutId(), parent, false)");
        return new b(this, viewInflate);
    }
}
