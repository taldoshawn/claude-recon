package d37;

import d89.md;
import d89.mf;
import f16.vx;

/* JADX INFO: loaded from: classes3.dex */
public final class fg implements p93.p {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p93.cf CG;

    public /* synthetic */ fg(p93.cf cfVar, byte b) {
        this.CF = b;
        this.CG = cfVar;
    }

    @Override // p93.p
    public final Object B(p93.q qVar, p58.f fVar) {
        switch (this.CF) {
            case 0:
                return J(qVar, new bh(this, fVar, (byte) 5));
            case 1:
                return M(qVar, new bh(this, fVar, (byte) 7));
            case 2:
                return K(qVar, new md(this, fVar, (byte) 8));
            case 3:
                return L(qVar, new f52.c1(this, fVar, (byte) 4));
            default:
                return N(qVar, new f52.c1(this, fVar, (byte) 6));
        }
    }

    public Object J(p93.q qVar, bh bhVar) {
        p51.j.F(bhVar.CG);
        if (!bhVar.CH) {
            c17.b3 b3Var = new c17.b3(qVar, (byte) 4);
            bhVar.CH = true;
            Object objB = this.CG.CF.B(b3Var, bhVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object K(p93.q qVar, md mdVar) {
        p51.j.F(mdVar.CG);
        if (!mdVar.CH) {
            mf mfVar = new mf(qVar, (byte) 2);
            mdVar.CH = true;
            Object objB = this.CG.CF.B(mfVar, mdVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object L(p93.q qVar, f52.c1 c1Var) {
        p51.j.F(c1Var.CG);
        if (!c1Var.CH) {
            vx vxVar = new vx(qVar, (byte) 28);
            c1Var.CH = true;
            Object objB = this.CG.CF.B(vxVar, c1Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object M(p93.q qVar, bh bhVar) {
        p51.j.F(bhVar.CG);
        if (!bhVar.CH) {
            c17.b3 b3Var = new c17.b3(qVar, (byte) 5);
            bhVar.CH = true;
            Object objB = this.CG.CF.B(b3Var, bhVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object N(p93.q qVar, f52.c1 c1Var) {
        p51.j.F(c1Var.CG);
        if (!c1Var.CH) {
            vx vxVar = new vx(qVar, (byte) 29);
            c1Var.CH = true;
            Object objB = this.CG.CF.B(vxVar, c1Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
