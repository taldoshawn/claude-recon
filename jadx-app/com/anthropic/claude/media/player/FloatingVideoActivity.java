package com.anthropic.claude.media.player;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import b6.s;
import c05.l;
import com.anthropic.claude.mainactivity.MainActivity;
import d47.v;
import f10.n;
import i05.br;
import i05.bx;
import p70.q;
import z9.w;

/* JADX INFO: loaded from: classes5.dex */
public final class FloatingVideoActivity extends s {
    public static bx CG;
    public n CF;

    @Override // b6.s, p4.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        bx bxVar;
        super.onCreate(bundle);
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 33 && (bxVar = CG) != null) {
            MainActivity mainActivity = bxVar.K;
            boolean zH = q.H(getIntent().getAction(), "com.anthropic.claude.media.player.FLOAT_AT_A_PRESS");
            if ((zH || (!((Boolean) bxVar.F.get()).booleanValue() && (mainActivity.getLifecycle().C() != w.CK || bxVar.R))) && bxVar.V()) {
                bxVar.S = this;
                getWindow().addFlags(8);
                View decorView = getWindow().getDecorView();
                decorView.getClass();
                bxVar.J(decorView, null);
                SurfaceView surfaceView = bxVar.N;
                if (surfaceView != null) {
                    if (surfaceView.getWidth() <= 0 || surfaceView.getHeight() <= 0) {
                        surfaceView = null;
                    }
                    if (surfaceView != null) {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(surfaceView.getWidth(), surfaceView.getHeight(), Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap.getClass();
                        PixelCopy.request(bxVar.M, bitmapCreateBitmap, new br(this, bitmapCreateBitmap, (byte) 0), new Handler(Looper.getMainLooper()));
                    }
                }
                byte b = 1;
                if (zH) {
                    mainActivity.moveTaskToBack(true);
                }
                this.CF = new n((Object) decorView, (Object) this, (Object) bxVar, zH, (byte) 23);
                addOnPictureInPictureModeChangedListener(new l(this, bxVar, b));
                getLifecycle().B(new v(bxVar, this, (byte) 3));
                z = true;
            }
        }
        CG = null;
        if (z) {
            return;
        }
        finishAndRemoveTask();
    }

    @Override // android.app.Activity
    public final void onEnterAnimationComplete() {
        super.onEnterAnimationComplete();
        n nVar = this.CF;
        if (nVar != null) {
            nVar.invoke();
        }
        this.CF = null;
    }
}
