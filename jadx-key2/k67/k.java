package k67;

import d54.bc7;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements e4.cz {
    public final e4.cz CF;
    public final float CG;
    public float CH = 0.0f;
    public boolean CJ;
    public boolean CK;
    public float CL;
    public final LinkedHashSet CM;
    public final j6.w CN;

    public k(e4.cz czVar, float f, k kVar) {
        this.CF = czVar;
        this.CG = f;
        this.CL = kVar != null ? kVar.CL : 0.0f;
        this.CM = new LinkedHashSet();
        j6.w wVarP = m1.x.P(j6.s.CF, new k58.dz(this, (byte) 2));
        m1.d4 d4Var = d8.B;
        this.CN = wVarP.TS(new bp(f, czVar));
    }

    public final float B(h9.bf bfVar) {
        gl glVar = new gl(h9.j.B5(bfVar));
        float f = this.CL;
        boolean zL = bfVar.L(this) | bfVar.N(glVar) | bfVar.H(f);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new bc7((Object) this, (Object) glVar, f, (byte) 17);
            bfVar.CQ(objBV);
        }
        h9.j.H(this, glVar, (p69.g) objBV, bfVar);
        return f;
    }

    public final float C(float f, float f22) {
        float f59 = (((this.CH - f) + 0.0f) - f22) + 0.0f;
        float fJ = p76.v.J(f59, 0.0f, this.CG);
        if (this.CK && !o6.h.F(fJ, this.CL)) {
            this.CL = fJ;
            Iterator it = this.CM.iterator();
            while (it.hasNext()) {
                ((gl) it.next()).B().C();
            }
        }
        float fB = d54.dz.B(f59, fJ, 0.0f, 2.0f, 0.0f);
        if (fB < 0.0f) {
            return 0.0f;
        }
        return fB;
    }

    @Override // e4.cz
    public final float G3(o6.r rVar) {
        e4.cz czVar = this.CF;
        float fG3 = czVar.G3(rVar);
        return C(czVar.JP(rVar), fG3) + fG3 + 0.0f;
    }

    @Override // e4.cz
    public final float GT() {
        return this.CF.GT();
    }

    @Override // e4.cz
    public final float JP(o6.r rVar) {
        e4.cz czVar = this.CF;
        float fJP = czVar.JP(rVar);
        return C(fJP, czVar.G3(rVar)) + fJP + 0.0f;
    }

    @Override // e4.cz
    public final float X6() {
        return this.CF.X6();
    }
}
