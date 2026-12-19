package f92;

import d98.d22;
import d98.d29;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b2 implements b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;

    public /* synthetic */ b2(Object obj, byte b) {
        this.CF = b;
        this.CG = obj;
    }

    @Override // f92.b
    public final void run() {
        byte b = this.CF;
        Object obj = this.CG;
        switch (b) {
            case 0:
                ((cj) ((b14.k) obj).CH).H.BJ.invoke();
                break;
            case 1:
                ((d2) obj).B.C5(Boolean.TRUE);
                break;
            case 2:
                f60.b1.D("hub connection trouble", g04.b.BC("step", g04.b.B1((f60.w) obj)));
                break;
            default:
                d22 d22Var = (d22) ((cj) ((f3) obj).CF).G.F;
                ((d29) d22Var.J).C.BC.C(new k32.bp(d22Var.C));
                break;
        }
    }
}
