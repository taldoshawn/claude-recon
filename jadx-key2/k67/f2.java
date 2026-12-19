package k67;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes6.dex */
public final class f2 extends j6.v implements k1.j, k1.b4, l6.k, m3.j {
    public Object K3;
    public f5 K4;
    public boolean K5;
    public boolean K6;

    @Override // l6.k
    public final boolean CH(KeyEvent keyEvent) {
        if (l6.g.R(keyEvent) != 2) {
            return false;
        }
        this.K6 = true;
        return false;
    }

    @Override // l6.k
    public final boolean CV(KeyEvent keyEvent) {
        return false;
    }

    @Override // k1.j
    public final void DZ(k1.b6 b6Var) {
        boolean zB = b6Var.B();
        this.K5 = zB;
        if (!zB) {
            this.K6 = false;
        }
        f5 f5Var = this.K4;
        Object obj = this.K3;
        f5Var.getClass();
        if (b6Var.B()) {
            f5Var.V = obj;
        } else if (p70.q.H(f5Var.V, obj)) {
            f5Var.V = null;
            f5Var.F();
        }
    }

    @Override // j6.v
    public final void FB() {
        this.K4.D.put(this.K3, this);
    }

    @Override // j6.v
    public final void FC() {
        this.K5 = false;
        this.K6 = false;
        this.K4.D(this);
    }
}
