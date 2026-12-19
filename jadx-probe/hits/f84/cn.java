package f84;

import f60.fk;
import f60.fq;
import f60.fr;
import f60.fs;
import f60.fv;

/* JADX INFO: loaded from: classes5.dex */
public final class cn implements f60.bd, f85.b, f60.ct {
    public final /* synthetic */ com.anthropic.claude.conversation.channel.f CF;

    public /* synthetic */ cn(com.anthropic.claude.conversation.channel.f fVar) {
        this.CF = fVar;
    }

    @Override // f60.ct
    public fv C(String str) {
        dl dlVarCN = this.CF.CN();
        p83.n nVar = dr.B;
        if (dlVarCN.FZ().B(str)) {
            return new fq(fk.CG, null, null, false, false, false, null, null, false, 510);
        }
        boolean zB4 = d98.fq.B4(dlVarCN.FR(), str);
        f60.x xVar = f60.x.CH;
        if (zB4) {
            return new fr(xVar, false);
        }
        c1 c1Var = (c1) d98.fq.H(dlVarCN.FX(), str);
        if (c1Var instanceof bw) {
            return ((bw) c1Var).B;
        }
        if (p70.q.H(c1Var, bz.CH)) {
            return new fs((fk) null, 3);
        }
        if ((c1Var instanceof bv) || p70.q.H(c1Var, bx.CH) || p70.q.H(c1Var, c0.CH) || c1Var == null) {
            return new fr(xVar, false);
        }
        o80.k.X();
        return null;
    }

    @Override // f60.ct
    public void D(String str) {
        this.CF.CN().K.invoke(new f53.d4(str, (byte) 9));
    }

    @Override // f60.bd
    public Object Q(String str, String str2, p58.f fVar) {
        com.anthropic.claude.conversation.channel.f fVar2 = this.CF;
        return f07.x.H5(fVar2.CP, "rows store edit in place", new d39.l(str2, (Object) fVar2, (Object) str, (byte) 14), fVar);
    }
}
