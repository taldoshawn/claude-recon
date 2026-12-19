package f92;

import f16.db4;
import f36.xz;
import f88.jh;
import f88.lp;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class d8 extends q {
    public jh CH;
    public final g4 CJ;
    public final db4 CK;
    public final d54.q CL;
    public boolean CM;
    public long CN;
    public f88.dx CP;
    public final HashSet JX;
    public boolean JZ;

    public d8(cj cjVar) {
        super(cjVar);
        g4 g4Var = new g4(cjVar);
        this.CJ = g4Var;
        db4 db4Var = new db4();
        db4Var.CF = cjVar;
        db4Var.CG = g4Var;
        db4Var.CH = new c48.d((String) cjVar.G.J, true);
        this.CK = db4Var;
        this.CL = f62.c3.F(cjVar.F) ? new d54.q(cjVar) : null;
        this.JX = new HashSet();
    }

    @Override // f92.q
    public final void B() {
        db4 db4Var = this.CK;
        c48.d dVar = (c48.d) db4Var.CH;
        cj cjVar = (cj) db4Var.CF;
        if (cjVar.B8.CJ.F != f60.x.CF && (dVar.H(cjVar.J()) || !((Map) dVar.D).isEmpty())) {
            dVar.C(cjVar.J(), cjVar.K().B, new xz(db4Var, (byte) 27));
        }
        g4 g4Var = this.CJ;
        g3 g3Var = g4Var.C;
        if (g3Var != null) {
            g4Var.C = null;
            g04.b8.D(g4Var.G, lp.CH, g4Var.B.K().B, g3Var.B);
        }
        g4Var.B(false);
    }

    @Override // f92.q
    public final void C() {
        this.CH = null;
        this.CP = ((gf) this.CG).B.C1();
        this.JZ = false;
    }

    @Override // f92.q
    public final void D() {
        this.CJ.C();
    }

    @Override // f92.q
    public final void Q() {
        cj cjVar = (cj) this.CF;
        cjVar.M(new s(0L, 90, m.B));
        byte[] bArr = new byte[128];
        bArr[0] = (byte) (this.CL != null ? 1 : 0);
        f88.g6.H(90, 4L, Arrays.copyOf(bArr, 1), cjVar);
        g4 g4Var = this.CJ;
        p90.b9.B5(g4Var.B.P.CF).BM(new f78.b7(g4Var, (byte) 11));
    }
}
