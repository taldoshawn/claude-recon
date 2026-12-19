package k08;

import d98.bd0;
import f34.cx;
import p93.cg;

/* JADX INFO: loaded from: classes2.dex */
public final class bh extends g51.l implements p69.j {
    public boolean CF;
    public final /* synthetic */ bk CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ int CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh(bk bkVar, boolean z, int i, p58.f fVar) {
        super(2, fVar);
        this.CG = bkVar;
        this.CH = z;
        this.CJ = i;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        return new bh(this.CG, this.CH, this.CJ, fVar);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (!this.CF) {
            cx cxVar = bk.P;
            bk bkVar = this.CG;
            bkVar.L.setValue(z.B(bkVar.Q(), null, bkVar.Q().C() ? 4 : 2, 1));
            v vVar = bkVar.D;
            s sVar = (s) bkVar.C;
            cg cgVar = new cg(new g63.d(vVar, p93.v.BB(p93.v.H(p93.v.M(new r(sVar, bkVar.B, this.CH, null)), 0), sVar.F.getDefault()), null, (byte) 25));
            int i = this.CJ;
            p93.b3 b3Var = new p93.b3(cgVar, new bg(bkVar, i, null), (byte) 0);
            bd0 bd0Var = new bd0(bkVar, i, (byte) 1);
            this.CF = true;
            Object objB = b3Var.B(bd0Var, this);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
