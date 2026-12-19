package f92;

import d54.wt;
import d98.l5;
import f36.k6;
import f41.kn;
import f60.hf;
import f88.hr;
import f88.j8;
import f88.pd;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class dk implements f62.gx {
    public final cj CF;
    public final p93.cd CG;
    public final f62.n CH;
    public final f60.b4 CJ;
    public final dg CK;
    public final dj CL;
    public final dg CM;
    public final dg CN;
    public final dg CP;
    public final dg JX;
    public final dg JZ;
    public final dg K0;
    public final df K1;
    public final dd K2;
    public final dg K3;
    public final dg K4;

    public dk(cj cjVar) {
        f62.n nVar = cjVar.F;
        boolean z = cjVar.K;
        this.CF = cjVar;
        this.CG = p93.v.F(cjVar.Q);
        this.CH = nVar;
        f62.j jVar = cjVar.N;
        k26.g gVar = cjVar.D;
        f62.h3 h3Var = cjVar.H;
        boolean z8 = cjVar.B7.CL != null;
        boolean z10 = false;
        if (z && ((Boolean) h3Var.B7.invoke()).booleanValue()) {
            z10 = true;
        }
        boolean z11 = false;
        if (z && ((Boolean) h3Var.B8.invoke()).booleanValue()) {
            z11 = true;
        }
        this.CJ = f62.c3.K(nVar, jVar, gVar, h3Var, z8, z10, z11, cjVar.M ? "f1257a5c-0005-" : null);
        this.CK = new dg(this);
        this.CL = new dj(cjVar.X);
        this.CM = new dg(this);
        this.CN = new dg(this);
        this.CP = new dg(this);
        this.JX = new dg(this);
        this.JZ = new dg(this);
        this.K0 = new dg(this);
        this.K1 = new df(this);
        this.K2 = nVar.DL() ? new dd(S()) : null;
        this.K3 = nVar.D6() ? new dg(this) : null;
        this.K4 = new dg(this);
    }

    @Override // f60.d2
    public final f60.bq B() {
        return this.CF.B9.JX;
    }

    @Override // f62.gx
    public final void B0() {
        S().N();
    }

    public final Object B2(String str, String str2, f44.dp dpVar) {
        p70.b7 b7Var;
        p51.j.F(dpVar.CG);
        if (dpVar.CH) {
            b7Var = (p70.b7) dpVar.CJ;
        } else {
            cj cjVar = this.CF;
            if (!cjVar.J().B.G.C().containsKey(new f88.dl(str))) {
                return null;
            }
            b7Var = new p70.b7();
            g04.b2 b2Var = cjVar.S;
            k6 k6Var = new k6((Object) this, (Object) str, (Object) str2, (Object) b7Var, (byte) 26);
            dpVar.CJ = b7Var;
            dpVar.CH = true;
            Object objB = b2Var.B(k6Var, dpVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return b7Var.CF;
    }

    public final void B3(dh dhVar) {
        p51.j.F(dhVar.CG);
        if (dhVar.CJ) {
            o80.k.N();
            return;
        }
        c2 c2Var = this.CF.B8.CH;
        dhVar.CJ = true;
        c2Var.getClass();
        c2Var.M(new c1(c2Var, dhVar, (byte) 1));
    }

    @Override // f60.d2
    public final f60.cv B4() {
        return (f34.g) this.CF.B4.CJ.CL;
    }

    @Override // f60.d2
    public final f60.bc_ B5() {
        return this.JX;
    }

    @Override // f60.d2
    public final void B6(String str, c89.cd cdVar) {
        this.CF.L(new c9(this, str, cdVar, (byte) 5));
    }

    @Override // f62.gx
    public final Map B7() {
        f88.cg cgVar = ((gf) this.CF.B7.CG).B.D8().F;
        f88.cf cfVar = cgVar instanceof f88.cf ? (f88.cf) cgVar : null;
        Map map = cfVar != null ? cfVar.K2 : null;
        return map == null ? p52.bb.CF : map;
    }

    public final void B8(dh dhVar) {
        p51.j.F(dhVar.CG);
        if (dhVar.CJ) {
            o80.k.N();
            return;
        }
        c2 c2Var = this.CF.B8.CH;
        dhVar.CJ = true;
        c2Var.getClass();
        c2Var.N(new c1(c2Var, dhVar, (byte) 2));
    }

    @Override // f60.d2
    public final f60.bn B9() {
        return this.JZ;
    }

    @Override // f60.d2
    public final void BB(k26.s sVar) {
        this.CF.L(new db(this, (byte) 0));
    }

    @Override // f60.d2
    public final f60.bz BC() {
        return this.CF.B6.K0;
    }

    @Override // f60.d2
    public final g04.h BF() {
        return this.CF.J();
    }

    @Override // f60.d2
    public final void BG(hf hfVar) {
        this.CF.L(new f91.bv(this, hfVar, (byte) 18));
    }

    @Override // f62.gx
    public final f67.d BJ() {
        return this.CF.B8.CH;
    }

    @Override // f60.d2
    public final f60.c0 BK() {
        return this.K0;
    }

    @Override // f62.gx
    public final f62.n BL() {
        return this.CH;
    }

    @Override // f60.d2
    public final void BM(hr hrVar, j8 j8Var) {
        this.CF.L(new c9(this, hrVar, j8Var, (byte) 8));
    }

    @Override // f60.d2
    public final f60.bl BN() {
        return this.CM;
    }

    @Override // f60.d2
    public final Object BP(l5 l5Var) {
        B3(new dh(this, l5Var, (byte) 0));
        return p59.b.CF;
    }

    @Override // f60.d2
    public final f60.bb BR() {
        return this.K3;
    }

    @Override // f60.d2
    public final void BT(boolean z) {
        this.CF.L(new dc(z, this));
    }

    @Override // f60.d2
    public final void BV(Integer num, String str) {
        this.CF.L(new c9(this, num, str, (byte) 7));
    }

    @Override // f60.d2
    public final void BX(String str) {
        this.CF.BG = str;
    }

    @Override // f60.d2
    public final f60.b4 C() {
        return this.CJ;
    }

    @Override // f62.gx
    public final boolean C3(String str) {
        Collection<List> collectionValues = this.CF.J().CN().B.values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        for (List list : collectionValues) {
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (p70.q.H(((pd) it.next()).B, str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // f60.d2
    public final f60.cc C4() {
        return this.CF.B6.K2;
    }

    @Override // f60.d2
    public final f60.b6 C5() {
        return this.K2;
    }

    @Override // f62.gx
    public final void C6(List list, Map map, boolean z, List list2) {
        d8 d8Var = this.CF.B7;
        ((cj) d8Var.CF).L(new wt((Object) d8Var, (Object) list, (Object) list2, (Object) map, z, (byte) 20));
    }

    @Override // f60.d2
    public final f60.d1 C7() {
        return this.CF.B6.JZ;
    }

    @Override // f62.gx
    public final void C8() {
        d8 d8Var = this.CF.B7;
        ((cj) d8Var.CF).L(new d7(d8Var, (byte) 0));
    }

    @Override // f60.d2
    public final f60.cd CB() {
        b9 b9Var = S().T;
        if (this.CF.K) {
            return b9Var;
        }
        return null;
    }

    @Override // f60.d2
    public final f60.b7 CC() {
        return this.CF.B6.JX;
    }

    @Override // f62.gx
    public final void CF(c17.b4 b4Var) {
        d8 d8Var = this.CF.B7;
        d8Var.getClass();
        p90.b9.M(((cj) d8Var.CF).P, null, 0, new kn(b4Var, d8Var, new d7(d8Var, (byte) 1), "voice connect carries auto pick"), 3);
    }

    @Override // f60.d2
    public final f60.b8 CG() {
        return this.CF.B6.CP;
    }

    @Override // f60.d2
    public final void CH(String str) {
        this.CF.L(new d9(this, str, (byte) 1));
    }

    @Override // f60.d2
    public final f60.cs CJ() {
        return this.CL;
    }

    @Override // f62.gx
    public final void D(String str, List list) {
        this.CF.L(new c9(this, str, list, (byte) 6));
    }

    @Override // f60.d2
    public final f60.db F() {
        return this.CF.J();
    }

    @Override // f60.d2
    public final f60.bg G() {
        return this.CN;
    }

    @Override // f60.d2
    public final p93.p H() {
        return this.CG;
    }

    @Override // f62.gx
    public final p90.bf J(p93.p pVar) {
        d8 d8Var = this.CF.B7;
        d8Var.getClass();
        return p90.b9.M(((cj) d8Var.CF).P, null, 0, new kn(pVar, d8Var, new f53.cz(0, d8Var, null, "", "d79ac5b04c8f", 0, (byte) 24), "launch timeline on proof"), 3);
    }

    @Override // f60.d2
    public final f60.b9 K() {
        return this.K1;
    }

    @Override // f60.d2
    public final f60.bp L() {
        return this.CK;
    }

    @Override // f60.d2
    public final void M(p69.g gVar) {
        this.CF.L(new f91.bv(this, gVar, (byte) 20));
    }

    @Override // f60.d2
    public final f60.bd N() {
        return this.CF.B9.JZ;
    }

    @Override // f62.gx
    public final void P() {
        this.CF.L(new db(this, (byte) 1));
    }

    @Override // f60.d2
    public final void Q(String str) {
        this.CF.L(new d9(this, str, (byte) 0));
    }

    @Override // f60.d2
    public final f60.cr R() {
        return this.CF.B6.K1;
    }

    public final bb S() {
        return this.CF.B4.CH;
    }

    @Override // f60.d2
    public final f60.bm T() {
        return this.CP;
    }

    @Override // f60.d2
    public final void V() {
        this.CF.L(new db(this, (byte) 2));
    }

    @Override // f60.d2
    public final Object W(p58.f fVar) {
        B8(new dh(this, fVar, (byte) 1));
        return p59.b.CF;
    }

    @Override // f60.d2
    public final f60.bh X() {
        return this.K4;
    }

    @Override // f60.d2
    public final void Z(f60.fp fpVar) {
        this.CF.L(new f91.bv(this, fpVar, (byte) 19));
    }

    @Override // f60.d2
    public final void close() {
        for (q qVar : this.CF.BB) {
            qVar.D();
        }
    }
}
