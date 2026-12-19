package d71;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class q5 implements View.OnTouchListener {
    public final int B;
    public final long C;
    public final hq D;
    public final p69.b F;
    public Long G;
    public float H;
    public float J;

    public q5(int i, long j, hq hqVar, p69.b bVar) {
        this.B = i;
        this.C = j;
        this.D = hqVar;
        this.F = bVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        hq hqVar = this.D;
        if (actionMasked == 0) {
            this.G = Long.valueOf(motionEvent.getEventTime());
            this.H = motionEvent.getX();
            this.J = motionEvent.getY();
            hqVar.invoke(Boolean.TRUE);
        } else if (actionMasked == 1) {
            Long l = this.G;
            if (l != null) {
                if (motionEvent.getEventTime() - l.longValue() <= this.C) {
                    this.F.invoke();
                }
            }
            this.G = null;
            hqVar.invoke(Boolean.FALSE);
        } else if (actionMasked != 2) {
            if (actionMasked != 3) {
                this.G = null;
            } else {
                this.G = null;
                hqVar.invoke(Boolean.FALSE);
            }
        } else if (((float) Math.hypot(motionEvent.getX() - this.H, motionEvent.getY() - this.J)) > this.B) {
            this.G = null;
        }
        return false;
    }
}
