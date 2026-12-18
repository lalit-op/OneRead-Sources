package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.res.AssetFileDescriptor;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.MediaController;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.settings.AdInternalSettings;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ig, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@TargetApi(14)
public final class TextureViewSurfaceTextureListenerC0683Ig extends TextureView implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnSeekCompleteListener, TextureView.SurfaceTextureListener, Q5 {
    public static byte[] A0N;
    public static String[] A0O = {"w6W1Pn4pGSy1veXw7fNic4Q20vJelJ2", "acNB2lhq8cVPZLtYghlcj8euurSBcqdx", "I2BPPFoGG3lXsTKKPy2FKKasdsM", "uMMu8699SI696vicAGdUyhB1Kjcnsg5D", "S7aPtd9QGtmzyQ9VrNW20IwmaDF5p1Ml", "zS648UlhjTBJXulz7NmFsyAIwaw2iCpI", "ZyXsHo9oibpczWLkt42IpHWLTZevRgPI", "euMEykkwaXnS"};
    public static final String A0P;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;

    @Nullable
    public MediaPlayer A06;
    public Uri A07;
    public Surface A08;
    public View A09;

    @Nullable
    public MediaController A0A;
    public PK A0B;
    public Q7 A0C;
    public Q7 A0D;

    @Nullable
    public Q8 A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public final long A0K;
    public final MediaController.MediaPlayerControl A0L;
    public final C1059Xc A0M;

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0N, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.ACCENT_BORDER_CALLOUT_1);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A0N = new byte[]{Field.AUTOTEXTLIST, Field.CONTROL, Field.HTMLCONTROL, Field.AUTOTEXTLIST, 30, 3, 15, 9, 26, Field.AUTOTEXTLIST, Field.HTMLCONTROL, Field.SECTION, Field.HTMLCONTROL, Field.AUTOTEXTLIST, Field.SYMBOL, 102, 105, Field.MERGESEQ, Field.INCLUDETEXT, Field.INCLUDETEXT, Field.FILESIZE, Field.GREETINGLINE, 10, Field.LISTNUM, Field.HYPERLINK, Field.AUTOTEXT, Field.LISTNUM, Field.MERGESEQ, Field.HYPERLINK, Field.AUTOTEXT, 10, Field.FORMCHECKBOX, Field.AUTOTEXT, 78, Field.INCLUDEPICTURE, Field.MERGESEQ, 10, Field.LISTNUM, Field.FORMTEXT, Field.MERGESEQ, Field.FORMDROPDOWN, Field.AUTOTEXT, Field.HYPERLINK, 10, Field.ADDRESSBLOCK, Field.INCLUDEPICTURE, Field.GREETINGLINE, Field.SECTIONPAGES, 10, 121, Field.SHAPE, Field.HYPERLINK, 76, Field.MERGESEQ, Field.TOA, Field.AUTOTEXT, 126, Field.AUTOTEXT, 82, Field.GREETINGLINE, Field.SHAPE, Field.HYPERLINK, Field.AUTOTEXT, 16, 10, Field.DDE, 1, Field.NUMWORDS, 2, 10, 0, Field.TOA, 26, 78, Field.NUMCHARS, 11, 26, Field.NUMCHARS, 7, 11, 24, 11, 78, 24, 7, 10, 11, 1, 78, 7, 0, 8, 1, Field.NUMCHARS, 3, 15, 26, 7, 1, 0, Field.ADDRESSBLOCK, 122, 114, 119, 126, 127, 59, 111, 116, 59, 116, 107, 126, 117, 59, 122, 104, 104, 126, 111, 104, 59, 15, Field.FILLIN, Field.FILLIN, Field.GLOSSARY, 36, Field.DDE, 104, 41, 36, Field.BARCODE, 41, Field.EQ, 59, 104, 60, 32, 58, Field.FILLIN, Field.BARCODE, 104, 41, Field.ASK, 104, Field.DDE, 48, 43, Field.DDE, 56, 60, 33, Field.FILLIN, Field.ASK, 104, Field.BARCODE, 33, 60, 32, 104, 59, Field.DDE, 60, 10, 41, 43, Field.QUOTE, Field.GLOSSARY, 58, Field.FILLIN, 61, Field.ASK, 44, 12, 58, 41, Field.BARCODE, 41, 42, 36, Field.DDE, 104, Field.FILLIN, Field.ASK, 104, 6, Field.FILLIN, 61, Field.GLOSSARY, 41, 60, 104, 41, 42, Field.FILLIN, Field.USERADDRESS, Field.DDE, 102, 104, 59, Field.FILLIN, 104, Field.BARCODE, Field.DDE, 104, 59, 33, 36, Field.DDE, Field.ASK, 60, 36, Field.EQ, 104, 33, Field.GLOSSARY, Field.ASK, Field.FILLIN, 58, Field.DDE, 104, 33, 60, 102, Field.GOTOBUTTON, 26, 26, 18, 25, 16, Field.DOCPROPERTY, 20, 25, 2, 20, 12, 6, Field.DOCPROPERTY, 1, 29, 7, 26, 2, Field.DOCPROPERTY, 20, Field.NUMWORDS, Field.DOCPROPERTY, 16, 13, 22, 16, 5, 1, Field.NUMCHARS, 26, Field.NUMWORDS, Field.DOCPROPERTY, 2, Field.NUMCHARS, 1, 29, Field.DOCPROPERTY, 6, 16, 1, Field.MACROBUTTON, 26, 7, 16, 18, 7, 26, 0, Field.NUMWORDS, 17, Field.DOCPROPERTY, 26, Field.NUMWORDS, Field.DOCPROPERTY, 59, 26, 0, 18, 20, 1, Field.DOCPROPERTY, 20, 23, 26, 3, 16, Field.HTMLCONTROL, Field.DOCPROPERTY, 6, 26, Field.DOCPROPERTY, 2, 16, Field.DOCPROPERTY, 6, Field.NUMCHARS, 25, 16, Field.NUMWORDS, 1, 25, 12, Field.DOCPROPERTY, Field.NUMCHARS, 18, Field.NUMWORDS, 26, 7, 16, Field.DOCPROPERTY, Field.NUMCHARS, 1, Field.HTMLCONTROL, 2, Field.SYMBOL, Field.AUTONUM, Field.AUTONUMLGL, 59, Field.GOTOBUTTON, 119, Field.QUOTE, 56, 119, Field.AUTONUMOUT, 59, 56, 36, Field.GOTOBUTTON, 21, 42, Field.FILLIN, Field.ASK, 44, 99, 48, Field.IMPORT, 34, Field.IMPORT, Field.ASK, 99, 32, 43, 34, Field.DDE, 36, Field.ASK, Field.FILLIN, 99, Field.IMPORT, 44, 99, 2, 16, 16, 6, 23, 112, 108, 97, 121, 101, 114, Field.HYPERLINK, 1, Field.ADVANCE, Field.MERGESEQ, Field.SECTIONPAGES, Field.CONTROL, 1, 3, 25, 3, 1};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        if (IK.A1R(this.A0M) && this.A06 != null) {
            boolean zA06 = A06();
            if (A0O[1].charAt(7) != 'q') {
                throw new RuntimeException();
            }
            A0O[5] = "zsAx7U2aKSd2GPuux6v5Um4uWviEPJCj";
            if (zA06) {
                long currentPosition = getCurrentPosition();
                long currentPosition2 = getCurrentPosition();
                long jCurrentTimeMillis = System.currentTimeMillis();
                float volume = getVolume();
                Q8 q10 = this.A0E;
                if (q10 != null) {
                    q10.AB3(currentPosition, currentPosition2, jCurrentTimeMillis, volume);
                }
            }
        }
    }

    static {
        A04();
        A0P = TextureViewSurfaceTextureListenerC0683Ig.class.getSimpleName();
    }

    public TextureViewSurfaceTextureListenerC0683Ig(C1059Xc c1059Xc) {
        super(c1059Xc);
        this.A0C = Q7.A04;
        this.A0D = Q7.A04;
        this.A0I = false;
        this.A03 = 0;
        this.A05 = 0;
        this.A04 = 0;
        this.A00 = 1.0f;
        this.A0H = false;
        this.A01 = 3;
        this.A0F = false;
        this.A0J = false;
        this.A02 = 0;
        this.A0G = false;
        this.A0B = PK.A03;
        this.A0L = new Q2(this);
        this.A0M = c1059Xc;
    }

    public TextureViewSurfaceTextureListenerC0683Ig(C1059Xc c1059Xc, AttributeSet attributeSet) {
        super(c1059Xc, attributeSet);
        this.A0C = Q7.A04;
        this.A0D = Q7.A04;
        this.A0I = false;
        this.A03 = 0;
        this.A05 = 0;
        this.A04 = 0;
        this.A00 = 1.0f;
        this.A0H = false;
        this.A01 = 3;
        this.A0F = false;
        this.A0J = false;
        this.A02 = 0;
        this.A0G = false;
        this.A0B = PK.A03;
        this.A0L = new Q2(this);
        this.A0M = c1059Xc;
    }

    public TextureViewSurfaceTextureListenerC0683Ig(C1059Xc c1059Xc, AttributeSet attributeSet, int i10) {
        super(c1059Xc, attributeSet, i10);
        this.A0C = Q7.A04;
        this.A0D = Q7.A04;
        this.A0I = false;
        this.A03 = 0;
        this.A05 = 0;
        this.A04 = 0;
        this.A00 = 1.0f;
        this.A0H = false;
        this.A01 = 3;
        this.A0F = false;
        this.A0J = false;
        this.A02 = 0;
        this.A0G = false;
        this.A0B = PK.A03;
        this.A0L = new Q2(this);
        this.A0M = c1059Xc;
    }

    private boolean A05() {
        return (this.A0C == Q7.A08 || this.A0C == Q7.A07) ? false : true;
    }

    private boolean A06() {
        return this.A0C == Q7.A07 || this.A0C == Q7.A0A || this.A0C == Q7.A05 || this.A0C == Q7.A06;
    }

    private boolean A07() {
        return (this.A0C == Q7.A08 || this.A0C == Q7.A07) ? false : true;
    }

    private boolean A08() {
        MediaPlayer mediaPlayer = this.A06;
        if (mediaPlayer == null) {
            return false;
        }
        try {
            mediaPlayer.reset();
            return true;
        } catch (IllegalStateException e4) {
            this.A0M.A07().A9C(A03(361, 6, ShapeTypes.ACCENT_BORDER_CALLOUT_1), C04347s.A2G, new C04357t(e4));
            return false;
        }
    }

    private boolean A09(@Nullable Surface surface) {
        MediaPlayer mediaPlayer = this.A06;
        if (mediaPlayer == null) {
            return false;
        }
        try {
            mediaPlayer.setSurface(surface);
            return true;
        } catch (IllegalStateException e4) {
            this.A0M.A07().A9C(A03(361, 6, ShapeTypes.ACCENT_BORDER_CALLOUT_1), C04347s.A2H, new C04357t(e4));
            return false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void A87() {
        if (!this.A0F) {
            ADO(false, 3);
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    @SuppressLint({"NewApi"})
    public final boolean A8I() {
        if (this.A06 == null || Build.VERSION.SDK_INT < 16) {
            return false;
        }
        try {
            for (MediaPlayer.TrackInfo trackInfo : this.A06.getTrackInfo()) {
                int trackType = trackInfo.getTrackType();
                String[] strArr = A0O;
                if (strArr[3].charAt(29) != strArr[6].charAt(29)) {
                    throw new RuntimeException();
                }
                A0O[5] = "iSqF26gJBktCMb0RObgKl91oEThpz7Z0";
                if (trackType == 2) {
                    return true;
                }
            }
            return false;
        } catch (RuntimeException e4) {
            Log.e(A0P, A03(65, 35, 28), e4);
            return true;
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final boolean A8J() {
        return this.A0J;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final boolean A8q() {
        return this.A0I;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void ADO(boolean z10, int i10) {
        this.A0M.A0E().A2s(i10);
        this.A0D = Q7.A05;
        if (this.A06 != null) {
            if (!A05()) {
                return;
            }
            this.A0I = z10;
            this.A06.pause();
            if (this.A0C != Q7.A06) {
                setVideoState(Q7.A05);
                return;
            }
            return;
        }
        setVideoState(Q7.A04);
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void AFH(int i10) {
        this.A0M.A0E().A9p(i10);
        setVideoState(Q7.A09);
        AFT(5);
        this.A03 = 0;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0043  */
    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    /* JADX WARN: Code duplicated, block: B:24:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    @Override // com.facebook.ads.redexgen.X.Q5
    public final void AFM(PK pk, int i10) {
        MediaPlayer mediaPlayer;
        int i11;
        this.A0M.A0E().A33(i10);
        this.A0I = false;
        this.A0D = Q7.A0A;
        this.A0B = pk;
        if (this.A0C == Q7.A0A || this.A0C == Q7.A07) {
            mediaPlayer = this.A06;
            if (mediaPlayer == null) {
                setup(this.A07);
            } else {
                i11 = this.A03;
                if (i11 > 0) {
                    mediaPlayer.seekTo(i11);
                }
                this.A06.start();
                if (this.A0C == Q7.A07 || this.A0J) {
                    setVideoState(Q7.A0A);
                }
            }
        } else {
            Q7 q10 = this.A0C;
            if (A0O[7].length() == 4) {
                throw new RuntimeException();
            }
            A0O[4] = "NTKGPTGyq7PSuZ6pDxSrkOD3BAS3oRMw";
            if (q10 == Q7.A04 || this.A0C == Q7.A05 || this.A0C == Q7.A06) {
                mediaPlayer = this.A06;
                if (mediaPlayer == null) {
                    setup(this.A07);
                } else {
                    i11 = this.A03;
                    if (i11 > 0) {
                        mediaPlayer.seekTo(i11);
                    }
                    this.A06.start();
                    if (this.A0C == Q7.A07) {
                        setVideoState(Q7.A0A);
                    } else {
                        setVideoState(Q7.A0A);
                    }
                }
            }
        }
        if (isAvailable()) {
            SurfaceTexture surfaceTexture = getSurfaceTexture();
            if (A0O[1].charAt(7) != 'q') {
                A0O[4] = "Wn6W9Nu3dNfA4pP49CdphRQGwehyl3Rd";
                onSurfaceTextureAvailable(surfaceTexture, 0, 0);
            } else {
                A0O[7] = "pXleF17jKjib";
                onSurfaceTextureAvailable(surfaceTexture, 0, 0);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void AFT(int i10) {
        this.A0M.A0E().A35(i10);
        this.A0D = Q7.A04;
        MediaPlayer mediaPlayer = this.A06;
        if (mediaPlayer != null) {
            int currentPosition = mediaPlayer.getCurrentPosition();
            if (currentPosition > 0) {
                this.A03 = currentPosition;
            }
            this.A06.stop();
            if (A0O[4].charAt(14) == '3') {
                throw new RuntimeException();
            }
            A0O[5] = "KulxFUFqA4xnUTvaQLfyg7cstmOjzycv";
            A08();
            this.A06.release();
            this.A06 = null;
            MediaController mediaController = this.A0A;
            if (mediaController != null) {
                mediaController.hide();
                this.A0A.setEnabled(false);
            }
        }
        setVideoState(Q7.A04);
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void destroy() {
        if (this.A06 != null) {
            A09(null);
            this.A06.setOnBufferingUpdateListener(null);
            this.A06.setOnCompletionListener(null);
            this.A06.setOnErrorListener(null);
            this.A06.setOnInfoListener(null);
            this.A06.setOnPreparedListener(null);
            this.A06.setOnVideoSizeChangedListener(null);
            this.A06.setOnSeekCompleteListener(null);
            A08();
            this.A06 = null;
            setVideoState(Q7.A04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public int getCurrentPosition() {
        if (this.A06 == null || !A06()) {
            return 0;
        }
        return this.A06.getCurrentPosition();
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public int getDuration() {
        if (this.A06 == null) {
            return 0;
        }
        boolean zA06 = A06();
        String[] strArr = A0O;
        if (strArr[3].charAt(29) != strArr[6].charAt(29)) {
            throw new RuntimeException();
        }
        A0O[1] = "tqb6wmVqQGZxPylUtz2fkCIx7Bf2WilJ";
        if (!zA06) {
            return 0;
        }
        return this.A06.getDuration();
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public long getInitialBufferTime() {
        return this.A0K;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public PK getStartReason() {
        return this.A0B;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public Q7 getState() {
        return this.A0C;
    }

    public Q7 getTargetState() {
        return this.A0D;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public int getVideoHeight() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public int getVideoWidth() {
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public View getView() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public float getVolume() {
        return this.A00;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isHardwareAccelerated()) {
            setVideoState(Q7.A03);
            this.A0M.A0E().A2w(5);
            AFT(8);
        }
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i10) {
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        MediaPlayer mediaPlayer2 = this.A06;
        if (mediaPlayer2 != null) {
            mediaPlayer2.pause();
        }
        setVideoState(Q7.A06);
        seekTo(0);
        this.A03 = 0;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
        this.A0M.A0E().A9o(A03(367, 11, 81) + i10 + A03(0, 14, 9) + i11 + A03(14, 2, 105));
        if (this.A01 > 0 && getState() == Q7.A0A) {
            this.A01--;
            AFT(6);
            AFM(this.A0B, 10);
        } else {
            setVideoState(Q7.A03);
            this.A0M.A0E().A2w(1);
            AFT(7);
        }
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i10, int i11) {
        if (i10 == 3) {
            this.A0J = true;
            if (this.A0D == Q7.A0A) {
                setVideoState(Q7.A0A);
            }
            return true;
        }
        if (i10 != 701) {
            if (i10 == 702 && A07()) {
                setVideoState(Q7.A0A);
            }
        } else {
            Q7 q10 = Q7.A02;
            if (A0O[4].charAt(14) != '3') {
                String[] strArr = A0O;
                strArr[3] = "iL0L5EQxu2M5tvy2sZDjl5tOkB9wsg4Q";
                strArr[6] = "qEr4cYtmjtQdjlZthk5xBRgssZbq5gW6";
                setVideoState(q10);
            } else {
                setVideoState(q10);
            }
        }
        String[] strArr2 = A0O;
        if (strArr2[3].charAt(29) != strArr2[6].charAt(29)) {
            throw new RuntimeException();
        }
        String[] strArr3 = A0O;
        strArr3[3] = "BctcOQJYgBcKf8RdBMRoW9O8jkER1gO3";
        strArr3[6] = "NFF5b4NOHp1wMQpQtAU8ibXMpYWuxgZg";
        return false;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        setVideoState(Q7.A07);
        if (this.A0H && !this.A0G) {
            Activity activityA0D = this.A0M.A0D();
            if (activityA0D != null) {
                this.A0A = new MediaController(activityA0D);
                MediaController mediaController = this.A0A;
                View view = this.A09;
                if (view == null) {
                    view = this;
                }
                mediaController.setAnchorView(view);
                MediaController mediaController2 = this.A0A;
                MediaController.MediaPlayerControl mediaPlayerControl = this.A0L;
                if (A0O[1].charAt(7) != 'q') {
                    throw new RuntimeException();
                }
                String[] strArr = A0O;
                strArr[3] = "fPjFRSSzuUrY85KdwEQXHAUI7gq3zgJX";
                strArr[6] = "QlnNj2Zi0n3XZkktRetea07zoE6PUgNL";
                mediaController2.setMediaPlayer(mediaPlayerControl);
                this.A0A.setEnabled(true);
            } else {
                this.A0A = null;
            }
        }
        setRequestedVolume(this.A00);
        this.A05 = mediaPlayer.getVideoWidth();
        this.A04 = mediaPlayer.getVideoHeight();
        int i10 = this.A03;
        if (i10 > 0) {
            if (i10 >= this.A06.getDuration()) {
                this.A03 = 0;
            }
            this.A06.seekTo(this.A03);
            this.A03 = 0;
        }
        Q7 q10 = this.A0D;
        Q7 q11 = Q7.A0A;
        String[] strArr2 = A0O;
        if (strArr2[2].length() == strArr2[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr3 = A0O;
        strArr3[3] = "i4HMjCzdRtS7Zf5jyUfqsJgJBFC3Hgk3";
        strArr3[6] = "nPyigXhxANl12gOwrMulZJ84NGYQcgH1";
        if (q10 == q11) {
            AFM(this.A0B, 8);
        }
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer mediaPlayer) {
        Q8 q10 = this.A0E;
        if (q10 == null) {
            return;
        }
        q10.ACV(this.A02, this.A03);
        this.A03 = 0;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        if (this.A08 == null) {
            this.A08 = new Surface(surfaceTexture);
        }
        if (!A09(this.A08)) {
            setVideoState(Q7.A03);
            this.A0M.A0E().A2w(4);
            destroy();
        } else if (this.A0C == Q7.A05 && !this.A0I) {
            AFM(this.A0B, 7);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        A09(null);
        Surface surface = this.A08;
        if (surface != null) {
            surface.release();
            this.A08 = null;
        }
        if (this.A0C != Q7.A05) {
            ADO(false, 5);
        }
        if (A0O[1].charAt(7) != 'q') {
            throw new RuntimeException();
        }
        A0O[5] = "wJEag4Up5dB02EoPbWjrYUJlPYnnpJPt";
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i10, int i11) {
        this.A05 = mediaPlayer.getVideoWidth();
        this.A04 = mediaPlayer.getVideoHeight();
        if (this.A05 != 0 && this.A04 != 0) {
            requestLayout();
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        if (this.A06 == null) {
            return;
        }
        MediaController mediaController = this.A0A;
        if (mediaController != null && mediaController.isShowing()) {
            return;
        }
        if (!z10) {
            if (this.A0C != Q7.A05) {
                A87();
            }
        } else {
            if (this.A0C != Q7.A05 || this.A0I) {
                return;
            }
            AFM(this.A0B, 9);
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void seekTo(int i10) {
        if (this.A06 != null && A06()) {
            if (i10 < getDuration() && i10 > 0) {
                this.A02 = getCurrentPosition();
                this.A03 = i10;
                this.A06.seekTo(i10);
                return;
            }
            return;
        }
        this.A03 = i10;
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 24) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (!AdInternalSettings.isDebugBuild()) {
                return;
            }
            Log.w(A0P, A03(ShapeTypes.RIBBON, 102, 58));
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setBackgroundPlaybackEnabled(boolean z10) {
        this.A0F = z10;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setControlsAnchorView(View view) {
        this.A09 = view;
        view.setOnTouchListener(new Q4(this));
    }

    @Override // android.view.TextureView, android.view.View
    public void setForeground(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 24) {
            super.setForeground(drawable);
        } else {
            if (!AdInternalSettings.isDebugBuild()) {
                return;
            }
            Log.w(A0P, A03(224, 94, 7));
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setFullScreen(boolean z10) {
        this.A0H = z10;
        if (this.A0H && !this.A0G) {
            setOnTouchListener(new Q3(this));
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setRequestedVolume(float f10) {
        this.A00 = f10;
        if (this.A06 != null && this.A0C != Q7.A08 && this.A0C != Q7.A04) {
            this.A06.setVolume(f10, f10);
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setVideoMPD(@Nullable String str) {
    }

    private void setVideoState(Q7 q10) {
        if (q10 != this.A0C) {
            if (this.A0M.A04().A8f()) {
                String str = A03(333, 23, 49) + q10;
            }
            this.A0C = q10;
            Q8 q11 = this.A0E;
            if (q11 != null) {
                q11.ADB(q10);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setVideoStateChangeListener(@Nullable Q8 q10) {
        this.A0E = q10;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.facebook.ads.redexgen.X.Q5
    public void setup(Uri uri) {
        MediaPlayer mediaPlayer;
        String[] strArr;
        String strA03 = A03(318, 15, 37);
        this.A0M.A0E().A2v();
        this.A0J = false;
        this.A07 = uri;
        if (this.A06 != null) {
            A08();
            A09(null);
            mediaPlayer = this.A06;
            setVideoState(Q7.A04);
        } else {
            mediaPlayer = new MediaPlayer();
        }
        try {
            if (uri.getScheme().equals(A03(356, 5, 17))) {
                AssetFileDescriptor assetFileDescriptorOpenFd = null;
                try {
                    try {
                        assetFileDescriptorOpenFd = getContext().getAssets().openFd(uri.getPath().substring(1));
                        try {
                            mediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                            try {
                                assetFileDescriptorOpenFd.close();
                            } catch (IOException e4) {
                                Log.w(A0P, strA03 + e4);
                            }
                        } catch (IOException e10) {
                            e = e10;
                            strArr = A0O;
                            if (strArr[3].charAt(29) != strArr[6].charAt(29)) {
                                throw new RuntimeException();
                            }
                            A0O[4] = "vDexTJGknhfX1yfKKY4uPeWNY7BUXXsv";
                            Log.w(A0P, A03(100, 22, 105) + e);
                            setVideoState(Q7.A03);
                            this.A0M.A0E().A2w(2);
                            if (assetFileDescriptorOpenFd != null) {
                                try {
                                    assetFileDescriptorOpenFd.close();
                                } catch (IOException e11) {
                                    Log.w(A0P, strA03 + e11);
                                }
                            }
                        } catch (SecurityException e12) {
                            e = e12;
                            strArr = A0O;
                            if (strArr[3].charAt(29) != strArr[6].charAt(29)) {
                                throw new RuntimeException();
                            }
                            A0O[4] = "vDexTJGknhfX1yfKKY4uPeWNY7BUXXsv";
                            Log.w(A0P, A03(100, 22, 105) + e);
                            setVideoState(Q7.A03);
                            this.A0M.A0E().A2w(2);
                            if (assetFileDescriptorOpenFd != null) {
                                assetFileDescriptorOpenFd.close();
                            }
                        } catch (Throwable th2) {
                            e = th2;
                            String[] strArr2 = A0O;
                            if (strArr2[3].charAt(29) != strArr2[6].charAt(29)) {
                                throw new RuntimeException();
                            }
                            A0O[7] = "jmeNgRjQ2jv";
                            if (assetFileDescriptorOpenFd != null) {
                                try {
                                    assetFileDescriptorOpenFd.close();
                                } catch (IOException e13) {
                                    Log.w(A0P, strA03 + e13);
                                }
                            }
                            throw e;
                        }
                    } catch (IOException e14) {
                        e = e14;
                    } catch (SecurityException e15) {
                        e = e15;
                    }
                } catch (Throwable th3) {
                    e = th3;
                }
            } else {
                mediaPlayer.setDataSource(uri.toString());
            }
            mediaPlayer.setLooping(false);
            mediaPlayer.setOnBufferingUpdateListener(this);
            mediaPlayer.setOnCompletionListener(this);
            mediaPlayer.setOnErrorListener(this);
            mediaPlayer.setOnInfoListener(this);
            mediaPlayer.setOnPreparedListener(this);
            mediaPlayer.setOnVideoSizeChangedListener(this);
            mediaPlayer.setOnSeekCompleteListener(this);
            mediaPlayer.prepareAsync();
            this.A06 = mediaPlayer;
            setVideoState(Q7.A08);
        } catch (Exception e16) {
            setVideoState(Q7.A03);
            this.A0M.A0E().A2w(3);
            mediaPlayer.release();
            Log.e(A0P, A03(16, 49, 88) + e16);
        }
        setSurfaceTextureListener(this);
        if (isAvailable()) {
            onSurfaceTextureAvailable(getSurfaceTexture(), 0, 0);
        }
    }
}
