package f94;

import c70.mp;
import f60.hd;
import f60.hf;

/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public int B = 0;
    public int C = 0;
    public boolean D = false;
    public boolean F = false;
    public mp G = null;
    public int H = 1;

    public final boolean B(hf hfVar) {
        return (this.B <= 0 || (hfVar instanceof hd) || D()) ? false : true;
    }

    public final int C() {
        return this.B;
    }

    public final boolean D() {
        return this.H != 1;
    }

    public final boolean F() {
        return this.D;
    }

    public final int G() {
        return this.C;
    }

    public final void H(int i) {
        this.B = i;
    }

    public final void J() {
        this.H = 2;
    }

    public final void K() {
        this.D = true;
    }

    public final void L(int i) {
        this.C = i;
    }
}
