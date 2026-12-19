package d37;

import com.anthropic.claude.app.main.loggedin.LoggedInScreens;
import d98.b79;
import d98.mm;
import e32.rr;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cw implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;

    public /* synthetic */ cw(h9.c6 c6Var, mm mmVar, k61.h hVar, e19.k kVar, p69.b bVar, e32.k0 k0Var, e19.dp dpVar) {
        this.CF = (byte) 2;
        this.CG = c6Var;
        this.CH = mmVar;
        this.CJ = hVar;
        this.CK = kVar;
        this.CN = bVar;
        this.CL = k0Var;
        this.CM = dpVar;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0213  */
    /* JADX WARN: Code duplicated, block: B:136:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:163:0x0314  */
    /* JADX WARN: Code duplicated, block: B:171:0x033c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0106  */
    /* JADX WARN: Code duplicated, block: B:52:0x0124  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        e33.bh bhVarK;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj = this.CM;
        Object obj2 = this.CL;
        Object obj3 = this.CK;
        Object obj4 = this.CJ;
        Object obj5 = this.CN;
        Object obj6 = this.CH;
        Object obj7 = this.CG;
        p58.f fVar = null;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                l04.f2 f2Var = (l04.f2) obj6;
                d44.h4 h4Var = (d44.h4) obj4;
                d44.fp fpVar = (d44.fp) obj3;
                b7.b0 b0Var = (b7.b0) obj2;
                cv cvVar = (cv) obj;
                p69.b bVar = (p69.b) obj5;
                if (((d44.bw) obj7).B() == null && f2Var.D == null && !h4Var.K(fpVar)) {
                    g74.b1 b1Var = new g74.b1(fpVar.B);
                    d44.b6 b6Var = h4Var.D;
                    if (b6Var == null) {
                        d44.h5 h5VarL = h4Var.L(b1Var);
                        b6Var = null;
                        if (h5VarL != null) {
                            b6Var = h5VarL.C;
                        }
                    }
                    z = (b6Var != null ? b6Var.C : null) != null;
                }
                if (((Boolean) b0Var.invoke()).booleanValue() && !((Boolean) cvVar.invoke()).booleanValue() && !z) {
                    z8 = p70.q.H(bVar.invoke(), Boolean.TRUE);
                }
                return Boolean.valueOf(z8);
            case 1:
                g21.k kVar = (g21.k) obj7;
                g66.bg bgVar = (g66.bg) obj6;
                d51.cz czVar = (d51.cz) obj3;
                p69.g gVar = (p69.g) obj2;
                p90.b8 b8Var = (p90.b8) obj;
                d51.h hVar = (d51.h) obj5;
                f9 f9Var = new f9(kVar);
                boolean zC = com.anthropic.claude.app.main.loggedin.n.C(bgVar, f9Var);
                boolean zF = ((c68.b1) obj4).F(bgVar.F);
                String str = czVar.read();
                if (str != null) {
                    czVar.C(null);
                    d51.bk bkVar = new d51.bk(kVar);
                    d51.bh bhVar = d51.bh.C;
                    bhVar.getClass();
                    g21.m mVarP = g21.p.P(kVar, d51.bh.T());
                    if (mVarP != null && mVarP.D()) {
                        gVar.invoke(new d51.cr(bkVar, (byte) 1));
                    }
                    bhVar.getClass();
                    d51.d2 d2VarX = i13.t.X((String) g21.p.Q(kVar, d51.bh.T(), q13.c5.B, null));
                    if (zC && d2VarX.B() && str.equals(d51.bn.B(d2VarX, true))) {
                        z10 = zF ? false : true;
                    }
                }
                if (new d51.bk(kVar).G() && (!zC || zF)) {
                    p90.b9.BF(b8Var, null, 0, new d48.ck(hVar, objArr == true ? 1 : 0), 3);
                }
                return p52.v.S(z10 ? LoggedInScreens.PlansAfterReturn.INSTANCE : com.anthropic.claude.app.main.loggedin.n.B(bgVar, f9Var));
            case 2:
                mm mmVar = (mm) obj6;
                k61.h hVar2 = (k61.h) obj4;
                e19.k kVar2 = (e19.k) obj3;
                p69.b bVar2 = (p69.b) obj5;
                e32.k0 k0Var = (e32.k0) obj2;
                e19.dp dpVar = (e19.dp) obj;
                if (((Boolean) ((h9.c6) obj7).getValue()).booleanValue()) {
                    z11 = true;
                } else {
                    z11 = false;
                    if (mmVar.NH.C3 && !hVar2.BD()) {
                        z11 = true;
                    }
                }
                boolean z14 = true;
                if (!((Boolean) kVar2.L.invoke()).booleanValue() && !((Boolean) bVar2.invoke()).booleanValue() && (!z11 || k0Var.ST() || dpVar.B())) {
                    z14 = false;
                }
                return Boolean.valueOf(z14);
            case 3:
                e32.k0 k0Var2 = (e32.k0) obj7;
                h9.c6 c6Var = (h9.c6) obj6;
                e32.ks ksVar = (e32.ks) obj4;
                h9.c6 c6Var2 = (h9.c6) obj3;
                h9.c6 c6Var3 = (h9.c6) obj2;
                h9.c6 c6Var4 = (h9.c6) obj;
                h9.c6 c6Var5 = (h9.c6) obj5;
                if (!k0Var2.T7() && !k0Var2.RS() && !((Boolean) c6Var.getValue()).booleanValue() && k0Var2.RK() == null && e32.ft.G(k0Var2, ksVar, c6Var, c6Var2, c6Var3, c6Var4)) {
                    ((p69.b) c6Var5.getValue()).invoke();
                }
                return b2Var;
            case 4:
                e32.k0 k0Var3 = (e32.k0) obj7;
                e33.bj bjVar = (e33.bj) obj6;
                h9.dq dqVar = (h9.dq) obj4;
                h9.dq dqVar2 = (h9.dq) obj3;
                h9.c6 c6Var6 = (h9.c6) obj2;
                h9.dq dqVar3 = (h9.dq) obj;
                h9.c6 c6Var7 = (h9.c6) obj5;
                if (k0Var3.TG().isEmpty()) {
                    z12 = false;
                    if (bjVar != null) {
                        int iG = 0;
                        if (bjVar.M() && (bhVarK = bjVar.K()) != null) {
                            iG = ((e39.p) bhVarK.B).G();
                        }
                        if (iG > 0) {
                            z12 = true;
                        }
                    }
                } else {
                    z12 = true;
                }
                boolean zTC = k0Var3.TC();
                if (k0Var3.S5().D7() && ((rr) dqVar.getValue()).B && !z12) {
                    z13 = zTC ? false : true;
                }
                if (!k0Var3.S5().Z() || (((!(k0Var3.Z3() || z13) || e32.ft.X(k0Var3, dqVar2, c6Var6, dqVar3)) && !k0Var3.Z4()) || (((Boolean) c6Var7.getValue()).booleanValue() && (((Boolean) dqVar2.getValue()).booleanValue() || (e32.ft.V(k0Var3, c6Var6) && ((Boolean) dqVar3.getValue()).booleanValue()))))) {
                    return (k0Var3.Z8() || (k0Var3.Z5() && k0Var3.S5().BH() && k0Var3.VB() == null && k0Var3.SP()) || !((rr) dqVar.getValue()).B || z12 || zTC || k0Var3.XQ()) ? k47.bv.CF : k47.bv.CH;
                }
                return k47.bv.CG;
            case 5:
                k61.h hVar3 = (k61.h) obj7;
                mm mmVar2 = (mm) obj6;
                b79 b79Var = (b79) obj4;
                k61.cp cpVar = (k61.cp) obj3;
                h9.c6 c6Var8 = (h9.c6) obj2;
                h9.c6 c6Var9 = (h9.c6) obj;
                ((p69.b) obj5).invoke();
                k61.cm cmVarBK = null;
                if (hVar3.BD() && mmVar2.S5 == null) {
                    cmVarBK = hVar3.BK();
                }
                if (cmVarBK != null) {
                    p90.b9.BF(b79Var.C, null, 0, new d47.cf((Object) hVar3, (Object) cpVar, (Object) cmVarBK, (Object) c6Var8, (Object) c6Var9, (byte) 27), 3);
                }
                return b2Var;
            case 6:
                g67.h hVar4 = (g67.h) obj4;
                g66.b6 b6Var2 = (g66.b6) obj3;
                g12.z zVar = (g12.z) obj2;
                d93.bc_ bc_Var = (d93.bc_) obj;
                d93.p pVar = (d93.p) obj5;
                ((h9.c6) obj7).setValue(Boolean.TRUE);
                if (((d89.g2) obj6).B() && hVar4.Q() && b6Var2.B()) {
                    p90.b9.BF(zVar, null, 0, new e89.bl(bc_Var, pVar, fVar, (byte) 8), 3);
                }
                return b2Var;
            default:
                j77.f8 f8Var = (j77.f8) obj7;
                k61.b8 b8Var2 = (k61.b8) obj6;
                p69.b bVar3 = (p69.b) obj5;
                h9.c6 c6Var10 = (h9.c6) obj4;
                h9.c6 c6Var11 = (h9.c6) obj3;
                h9.c6 c6Var12 = (h9.c6) obj2;
                p69.b bVar4 = (p69.b) obj;
                boolean zB = f8Var.B();
                n33.j jVar = f8Var.B;
                if (zB) {
                    b8Var2.D(k61.b7.CN);
                    bVar3.invoke();
                } else {
                    boolean zX = l51.h.X(jVar.J());
                    if (((Boolean) c6Var10.getValue()).booleanValue() && zX) {
                        Boolean bool = Boolean.FALSE;
                        c6Var11.setValue(bool);
                        c6Var10.setValue(bool);
                    }
                    if (!((Boolean) c6Var11.getValue()).booleanValue()) {
                        c6Var11.setValue(Boolean.TRUE);
                        c6Var12.setValue(Boolean.valueOf(zX));
                        if (bVar4 != null) {
                            bVar4.invoke();
                        }
                    }
                    jVar.B();
                }
                return b2Var;
        }
    }

    public /* synthetic */ cw(j77.f8 f8Var, k61.b8 b8Var, p69.b bVar, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3, p69.b bVar2) {
        this.CF = (byte) 7;
        this.CG = f8Var;
        this.CH = b8Var;
        this.CN = bVar;
        this.CJ = c6Var;
        this.CK = c6Var2;
        this.CL = c6Var3;
        this.CM = bVar2;
    }

    public /* synthetic */ cw(p69.b bVar, k61.h hVar, mm mmVar, b79 b79Var, k61.cp cpVar, h9.c6 c6Var, h9.c6 c6Var2) {
        this.CF = (byte) 5;
        this.CN = bVar;
        this.CG = hVar;
        this.CH = mmVar;
        this.CJ = b79Var;
        this.CK = cpVar;
        this.CL = c6Var;
        this.CM = c6Var2;
    }

    public /* synthetic */ cw(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CK = obj4;
        this.CL = obj5;
        this.CM = obj6;
        this.CN = obj7;
    }
}
