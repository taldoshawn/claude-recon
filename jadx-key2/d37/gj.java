package d37;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Picture;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.io.IOException;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class gj extends Drawable {
    public final View B;
    public final int C;
    public final b72.h D;
    public final b63.b F;
    public final LinkedHashMap G = new LinkedHashMap();
    public p51.k H = new p51.k(0, 0);
    public boolean J;

    public gj(View view, int i, b72.h hVar, b63.b bVar) {
        this.B = view;
        this.C = i;
        this.D = hVar;
        this.F = bVar;
    }

    public final void B(Object obj, long j, int i, int i24, p69.g gVar) {
        Picture picture = new Picture();
        Canvas canvasBeginRecording = picture.beginRecording(i, i24);
        canvasBeginRecording.getClass();
        ((d2.ct) gVar).invoke(k3.d.C(canvasBeginRecording));
        picture.endRecording();
        this.G.put(obj, new gh(j, picture));
        View view = this.B;
        this.H = new p51.k(Integer.valueOf(view.getWidth()), Integer.valueOf(view.getHeight()));
        invalidateSelf();
    }

    public final View C() {
        return this.B;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) throws IOException {
        canvas.drawColor(this.C);
        if (((Boolean) this.D.invoke()).booleanValue()) {
            p51.k kVar = this.H;
            View view = this.B;
            if (kVar.equals(new p51.k(Integer.valueOf(view.getWidth()), Integer.valueOf(view.getHeight())))) {
                for (Object obj : this.G.values()) {
                    obj.getClass();
                    gh ghVar = (gh) obj;
                    long j = ghVar.B;
                    int iSave = canvas.save();
                    canvas.translate((int) (j >> 32), (int) (j & 4294967295L));
                    try {
                        canvas.drawPicture(ghVar.C);
                        canvas.restoreToCount(iSave);
                    } catch (Throwable th) {
                        canvas.restoreToCount(iSave);
                        throw th;
                    }
                }
            }
        }
        if (this.J) {
            return;
        }
        this.J = true;
        this.F.invoke(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
