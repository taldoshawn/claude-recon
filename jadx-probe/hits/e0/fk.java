package e0;

import android.view.KeyEvent;
import d98.sz;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class fk extends cn implements l6.k, m3.cg {
    public final l7.f KV;
    public d45.bx KW;
    public c KX;
    public dl KZ;
    public gc L0;
    public final bm L1;
    public final fs L2;
    public final ff L3;
    public final k1.b8 L4;
    public final bg L5;

    public fk(d5.cz czVar, b7 b7Var, cz czVar2, ds dsVar, fl flVar, e2.s sVar, boolean z, boolean z8) {
        super(g.B, z, sVar, dsVar);
        this.KV = new l7.f();
        bm bmVar = new bm(new d3.b3(new n00.d(g.D)));
        this.L1 = bmVar;
        fs fsVar = new fs(flVar, czVar, czVar2 != null ? czVar2 : bmVar, dsVar, z8, this.KV, this, new fg(this, (byte) 0));
        this.L2 = fsVar;
        ff ffVar = new ff(fsVar, z);
        this.L3 = ffVar;
        k1.b8 b8VarB = k1.d.B(null, 2);
        FP(b8VarB);
        this.L4 = b8VarB;
        bg bgVar = new bg(dsVar, fsVar, z8, b7Var, new fg(this, (byte) 1));
        FP(bgVar);
        this.L5 = bgVar;
        l7.f fVar = this.KV;
        l01.bh bhVar = l7.m.B;
        FP(new l7.l(ffVar, fVar));
        f1.k kVar = new f1.k();
        kVar.K3 = bgVar;
        FP(kVar);
    }

    @Override // l6.k
    public final boolean CH(KeyEvent keyEvent) {
        return false;
    }

    @Override // l6.k
    public final boolean CV(KeyEvent keyEvent) {
        long jFloatToRawIntBits;
        int iFloatToRawIntBits;
        byte b = 0;
        if (!this.K7 || ((!l6.c.B(l6.g.Q(keyEvent), 399431958528L) && !l6.c.B(l6.g.Q(keyEvent), 395136991232L)) || !l6.f.M(l6.g.R(keyEvent), 2) || l6.g.V(keyEvent))) {
            return false;
        }
        boolean z = this.L2.F == ds.CF;
        bg bgVar = this.L5;
        if (z) {
            int iFR = (int) (bgVar.FR() & 4294967295L);
            float f = l6.c.B(l6.g.Q(keyEvent), 395136991232L) ? iFR : -iFR;
            jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
            iFloatToRawIntBits = Float.floatToRawIntBits(f);
        } else {
            int iFR2 = (int) (bgVar.FR() >> 32);
            jFloatToRawIntBits = Float.floatToRawIntBits(l6.c.B(l6.g.Q(keyEvent), 395136991232L) ? iFR2 : -iFR2);
            iFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
        }
        p90.b9.BF(F5(), null, 0, new fj(this, (jFloatToRawIntBits << 32) | (((long) iFloatToRawIntBits) & 4294967295L), null, b), 3);
        return true;
    }

    @Override // e0.cn, m3.cd
    public final void D5(l8.l lVar, l8.n nVar, long j) {
        int i;
        List list = lVar.B;
        int size = list.size();
        for (int i24 = 0; i24 < size; i24++) {
            if (((Boolean) this.K6.invoke(l8.b6.B(((l8.x) list.get(i24)).S()))).booleanValue()) {
                super.D5(lVar, nVar, j);
                break;
            }
        }
        if (this.K7) {
            if (this.KH == null) {
                d5.bv bvVarF = d5.x.F(this);
                FP(bvVarF);
                this.KH = bvVarF;
            }
            l8.n nVar2 = l8.n.CF;
            if (nVar == nVar2 && lVar.H == 6) {
                dl dlVarB = this.KZ;
                if (dlVarB == null) {
                    dlVarB = d2.B(this.L2, d2.B3(this), new d55.bn(this, (byte) 5), m3.d.W(this).KH);
                    this.KZ = dlVarB;
                }
                dlVarB.BH(F5());
            }
            dl dlVar = this.KZ;
            if (dlVar != null) {
                dlVar.R(lVar, nVar, j);
            }
            if (nVar == nVar2 && ((i = lVar.H) == 10 || i == 11 || i == 12)) {
                gc gcVarC = this.L0;
                if (gcVarC == null) {
                    gcVarC = d2.C(this.L2, new d55.bn(this, (byte) 6), m3.d.W(this).KH);
                    this.L0 = gcVarC;
                }
                gcVarC.BH(F5());
            }
            gc gcVar = this.L0;
            if (gcVar != null) {
                gcVar.R(lVar, nVar, j);
            }
        }
    }

    @Override // m3.cg
    public final void F(n1.b9 b9Var) {
        if (this.K7 && (this.KW == null || this.KX == null)) {
            this.KW = new d45.bx((Object) this, (byte) 22);
            this.KX = new c(this, null);
        }
        d45.bx bxVar = this.KW;
        if (bxVar != null) {
            n1.b6.X(b9Var, bxVar);
        }
        c cVar = this.KX;
        if (cVar != null) {
            p77.h[] hVarArr = n1.b6.B;
            b9Var.B(n1.t.G, cVar);
        }
    }

    @Override // j6.v
    public final boolean F6() {
        return false;
    }

    @Override // j6.v
    public final void FB() {
        dl dlVar = this.KZ;
        if (dlVar != null) {
            dlVar.BC(m3.d.W(this).KH);
        }
        gc gcVar = this.L0;
        if (gcVar != null) {
            gcVar.BC(m3.d.W(this).KH);
        }
        if (this.K2) {
            o6.d dVar = m3.d.W(this).KH;
            bm bmVar = this.L1;
            bmVar.getClass();
            bmVar.B = new d3.b3(new n00.d(dVar));
        }
    }

    @Override // e0.cn
    public final Object FT(p69.j jVar, p58.f fVar) {
        fs fsVar = this.L2;
        Object objJ = fsVar.J(d5.cp.CG, new b05.cw(jVar, fsVar, (p58.f) null), fVar);
        return objJ == p59.b.CF ? objJ : p51.b2.B;
    }

    @Override // m3.k, m3.cd
    public final void G() {
        CX();
        dl dlVar = this.KZ;
        if (dlVar != null) {
            dlVar.BC(m3.d.W(this).KH);
        }
        gc gcVar = this.L0;
        if (gcVar != null) {
            gcVar.BC(m3.d.W(this).KH);
        }
        CX();
        if (this.K2) {
            o6.d dVar = m3.d.W(this).KH;
            bm bmVar = this.L1;
            bmVar.getClass();
            bmVar.B = new d3.b3(new n00.d(dVar));
        }
    }

    @Override // e0.cn
    public final void G1(long j) {
    }

    @Override // e0.cn
    public final void G2(bz bzVar) {
        if (this.K2) {
            p90.b9.BF(this.KV.F(), null, 0, new b05.cr(bzVar, this, null, (byte) 15), 3);
        }
    }

    public final void GD(d5.cz czVar, b7 b7Var, cz czVar2, ds dsVar, fl flVar, e2.s sVar, boolean z, boolean z8) {
        boolean z10;
        if (this.K7 != z) {
            this.L3.CG = z;
            this.KW = null;
            this.KX = null;
            m3.d.W(this).BT();
        }
        if (czVar2 == null) {
            czVar2 = this.L1;
        }
        fs fsVar = this.L2;
        if (p70.q.H(fsVar.B, flVar)) {
            z10 = false;
        } else {
            fsVar.B = flVar;
            z10 = true;
        }
        fsVar.C = czVar;
        ds dsVar2 = fsVar.F;
        if (dsVar2 != dsVar) {
            fsVar.F = dsVar;
            dsVar2 = dsVar;
            z10 = true;
        }
        if (fsVar.G != z8) {
            fsVar.G = z8;
            z10 = true;
        }
        fsVar.D = czVar2;
        fsVar.H = this.KV;
        bg bgVar = this.L5;
        bgVar.K3 = dsVar;
        bgVar.K5 = z8;
        bgVar.K6 = b7Var;
        sz szVar = g.B;
        ds dsVar3 = ds.CF;
        if (dsVar2 != dsVar3) {
            dsVar3 = ds.CG;
        }
        GC(szVar, z, sVar, dsVar3, z10);
    }
}
