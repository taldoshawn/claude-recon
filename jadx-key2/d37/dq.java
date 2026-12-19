package d37;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Rect;
import android.os.Trace;
import d54.ss;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class dq {
    public static final AtomicBoolean B = new AtomicBoolean();

    public static final void B(Canvas canvas) {
        canvas.translate(1.0f, 1.0f);
        canvas.drawBitmap(Bitmap.createBitmap(new int[]{C().getColor()}, 1, 1, Bitmap.Config.ARGB_8888), (Rect) null, new Rect(0, 0, 128, 128), C());
        Paint paintC = C();
        paintC.setAlpha(128);
        canvas.drawRoundRect(0.0f, 0.0f, 128.0f, 128.0f, 24.0f, 24.0f, paintC);
        Paint paintC2 = C();
        paintC2.setAlpha(128);
        canvas.drawRect(0.0f, 0.0f, 128.0f, 128.0f, paintC2);
        Paint paintC3 = C();
        paintC3.setTextSize(24.0f);
        canvas.drawText("a", 24.0f, 24.0f, paintC3);
        Paint paintC4 = C();
        paintC4.setStyle(Paint.Style.STROKE);
        paintC4.setStrokeWidth(1.0f);
        canvas.drawRoundRect(0.0f, 0.0f, 128.0f, 128.0f, 24.0f, 24.0f, paintC4);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(64, 64, Bitmap.Config.ALPHA_8);
        bitmapCreateBitmap.getClass();
        Paint paintC5 = C();
        k3.b.G();
        int color = C().getColor();
        BlendMode.SRC_IN;
        BlendMode blendMode = BlendMode.SRC_IN;
        paintC5.setColorFilter(b61.q.D(color));
        canvas.drawBitmap(bitmapCreateBitmap, 0.5f, 0.5f, paintC5);
    }

    public static final Paint C() {
        return new Paint(7);
    }

    public static Object D(Context context, p90.b4 b4Var, d47.dj djVar, c62.bf bfVar) {
        Object lVar;
        File file;
        Object obj = bfVar.CG;
        boolean z = bfVar.CH;
        p51.b2 b2Var = p51.b2.B;
        try {
            if (!z) {
                p51.j.F(obj);
                if (B.compareAndSet(false, true) && ((Boolean) djVar.invoke()).booleanValue()) {
                    try {
                        File noBackupFilesDir = context.getNoBackupFilesDir();
                        File parentFile = new File(context.getPackageCodePath()).getParentFile();
                        File file2 = new File(noBackupFilesDir, "gpu-warmup-" + (parentFile != null ? parentFile.getName() : null));
                        if (!file2.createNewFile()) {
                            g59.b1 b1Var = g59.b1.B;
                            g59.b1.B("stopped", "gpu_warmup");
                            return b2Var;
                        }
                        i36.z zVar = i36.z.B;
                        zVar.L("gpu_warmup", "begun");
                        g45.b9.F("app.warmup/gpu");
                        try {
                            Picture picture = new Picture();
                            Canvas canvasBeginRecording = picture.beginRecording(128, 128);
                            canvasBeginRecording.getClass();
                            B(canvasBeginRecording);
                            Bitmap.Config config = Bitmap.Config.HARDWARE;
                            Bitmap.createBitmap(picture, 128, 128, Bitmap.Config.HARDWARE).recycle();
                            Trace.endSection();
                            zVar.L("gpu_warmup", "done");
                            lVar = file2;
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        lVar = new p51.l(th2);
                    }
                    Throwable thB = p51.m.B(lVar);
                    if (thB != null) {
                        i36.z.B.L("gpu_warmup", "failed");
                        f04.dp.C8(p52.v.S("gpu_warmup_failed"), g59.z.CG, ss.N("Couldn't set up the GPU in the background at start-up (", i3.b.B4(thB), "). The first frame sets it up instead. Nothing to do unless this is frequent."), thB, false, null, null, 232);
                    }
                    boolean z8 = lVar instanceof p51.l;
                    Object obj2 = lVar;
                    if (z8) {
                        obj2 = null;
                    }
                    file = (File) obj2;
                    if (file != null) {
                        d27.w wVar = new d27.w((byte) 2);
                        bfVar.CJ = file;
                        bfVar.CH = true;
                        Object objBX = p90.b9.BX(b4Var, wVar, bfVar);
                        p59.b bVar = p59.b.CF;
                        if (objBX == bVar) {
                            return bVar;
                        }
                    }
                }
                return b2Var;
            }
            file = (File) bfVar.CJ;
            p51.j.F(obj);
            file.delete();
            return b2Var;
        } catch (Throwable th3) {
            file.delete();
            throw th3;
        }
    }
}
