package d37;

import c70.m2;
import d54.b66;
import d72.nx;
import d98.bz0;
import d98.cc1;
import d98.cc2;
import d98.cc3;
import d98.d03;
import d98.dm4;
import d98.lf;
import d98.t0;
import d98.t2;
import d98.t9;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gp implements p93.q, p70.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;

    public /* synthetic */ gp(Object obj, byte b) {
        this.CF = b;
        this.CG = obj;
    }

    @Override // p70.k
    public final p51.d F() {
        byte b = this.CF;
        Object obj = this.CG;
        switch (b) {
            case 0:
                return new p70.b(2, 4, (i67.x) obj, "c1c3b7668081");
            case 1:
                return new p70.b(2, 4, (g41.g) obj, "fe35f700def4");
            case 2:
                return new p70.b(2, 4, (o98.d) obj, "15c73b564643");
            case 3:
                return new p70.n(2, (i32.c) obj, null, "", "d5c54f9c6335", 0);
            case 4:
                return new p70.b(2, 4, (j07.c5) obj, "629708af5559");
            case 5:
                return new p70.b(2, 4, (e21.t) obj, "edcf3a9e9c38");
            case 6:
                return new p70.b(2, 4, (e92.z) obj, "69c9393f3470");
            case 7:
                return new p70.n(2, (cc3) obj, null, "", "f4923a22a315", 0);
            case 8:
                return new p70.b(2, 4, (c63.d) obj, "6610821607dd");
            case 9:
                return new p70.b(2, 12, (p92.k) obj, "01d307bdafc2");
            case 10:
                return new p70.b(2, 4, (dm4) obj, "60c23f3935db");
            case 11:
                return new p70.n(2, (d98.kr) obj, null, "", "ebfd219dc87a", 0);
            case 12:
                return new p70.b(2, 12, (j4.b4) obj, "32fab5e8ce31");
            case 13:
                return new p70.n(2, (p92.b0) obj, null, "", "71027c42ee9e", 0);
            default:
                return new p70.n(2, (j86.p) obj, null, "", "5b57303b4fbd", 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x02c2  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        boolean z;
        f88.g8 g8Var;
        byte b = this.CF;
        p59.b bVar = p59.b.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CG;
        byte b44 = 2;
        p58.f fVar2 = null;
        switch (b) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                i67.x xVar = (i67.x) obj2;
                g12.z zVar = xVar.M;
                g12.j jVar = xVar.N;
                if (iIntValue > xVar.X) {
                    xVar.X = iIntValue;
                    p90.cx cxVar = xVar.B0;
                    byte b56 = 1;
                    if (cxVar != null && cxVar.F() && !xVar.B4) {
                        xVar.B4 = true;
                        p90.b9.BF(zVar, null, 0, new i67.q(xVar, b44), 3);
                    }
                    p90.cx cxVar2 = xVar.Z;
                    if (cxVar2 != null) {
                        cxVar2.J(null);
                    }
                    boolean z8 = xVar.L() != 0;
                    if (z8) {
                        z = xVar.J();
                    }
                    Integer numValueOf = null;
                    if (!(xVar.B3 instanceof i67.h) && z8 && !xVar.K() && !((Boolean) xVar.S.invoke()).booleanValue() && !z) {
                        int i = xVar.B2 + 1;
                        xVar.B2 = i;
                        xVar.N(new i67.j(i));
                        p90.b9.BF(zVar, jVar.B(), 0, new i67.n(xVar, i, b56), 2);
                        numValueOf = Integer.valueOf(i);
                    }
                    xVar.Z = p90.b9.BF(zVar, jVar.B(), 0, new b66((Object) numValueOf, (Object) xVar, z, (p58.f) null, (byte) 13), 2);
                }
                return b2Var;
            case 1:
                g41.c cVar = (g41.c) ((g41.g) obj2);
                p90.b9.BF(cVar.C, cVar.D.C(), 0, new g41.b(cVar, ((k32.bp) obj).B, fVar2, null == true ? 1 : 0), 2);
                return b2Var;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                i58.q qVar = (i58.q) ((o98.d) obj2).CF;
                if (zBooleanValue != qVar.B.getBoolean("interface_font_next_launch", false)) {
                    b5.B0(qVar, "interface_font_next_launch", zBooleanValue);
                }
                return b2Var;
            case 3:
                i32.c cVar2 = (i32.c) obj2;
                Object objBX = p90.b9.BX(cVar2.C, new d48.b2(cVar2, ((Boolean) obj).booleanValue(), null), fVar);
                if (objBX != bVar) {
                    objBX = b2Var;
                }
                return objBX == bVar ? objBX : b2Var;
            case 4:
                ((j07.c5) obj2).getClass();
                i36.z.B.L("store_country_code", (String) obj);
                return b2Var;
            case 5:
                f88.g8 g8Var2 = (f88.g8) obj;
                e21.t tVar = (e21.t) obj2;
                e21.r rVar = null;
                if (g8Var2 != null) {
                    tVar.getClass();
                    rVar = new e21.r(g8Var2.B, g8Var2.C);
                }
                h9.cj cjVar = tVar.D;
                h9.cj cjVar2 = tVar.H;
                h9.cj cjVar3 = tVar.G;
                h9.cj cjVar4 = tVar.F;
                p51.k kVar = (p51.k) cjVar.getValue();
                if (!p70.q.H(kVar != null ? (f88.g8) kVar.CF : null, g8Var2 != null ? nx.BP(g8Var2) : null)) {
                    tVar.D.setValue(null);
                }
                e21.s sVar = (e21.s) cjVar4.getValue();
                e21.r rVar2 = null;
                if (sVar != null && (g8Var = sVar.B) != null) {
                    rVar2 = new e21.r(g8Var.B, g8Var.C);
                }
                if (!p70.q.H(rVar2, rVar)) {
                    cjVar4.setValue(null);
                }
                e21.q qVar2 = (e21.q) cjVar3.getValue();
                if (!p70.q.H(qVar2 != null ? qVar2.B : null, rVar)) {
                    cjVar3.setValue(null);
                }
                p51.k kVar2 = (p51.k) cjVar2.getValue();
                if (!p70.q.H(kVar2 != null ? (f88.g8) kVar2.CF : null, g8Var2 != null ? nx.BP(g8Var2) : null)) {
                    cjVar2.setValue(null);
                    tVar.J.setValue(0);
                }
                return b2Var;
            case 6:
                e92.z zVar2 = (e92.z) obj2;
                zVar2.B4.setValue(p52.bk.BJ((Map) zVar2.B4.getValue(), p52.bk.BD((Map) obj, zVar2.B5)));
                d98.c4 c4VarG = zVar2.G();
                List list = c4VarG != null ? c4VarG.C : null;
                if (list == null) {
                    list = p52.b9.CF;
                }
                ArrayList arrayListV = zVar2.V(list);
                int size = arrayListV.size();
                int i24 = 0;
                while (i24 < size) {
                    Object obj3 = arrayListV.get(i24);
                    i24++;
                    zVar2.L.B(7, ((d03) p52.b2.C1((List) obj3)).B);
                }
                zVar2.W(zVar2.F());
                return b2Var;
            case 7:
                cc3 cc3Var = (cc3) obj2;
                cc3Var.getClass();
                Object objB = cc3Var.B((cc1) obj, new cc2(cc3Var, fVar, (byte) 0));
                return objB == bVar ? objB : b2Var;
            case 8:
                e75.b0 b0Var = (e75.b0) ((c63.d) obj2).CF;
                if (e75.b0.B((c92.b7) obj)) {
                    b0Var.D.setValue(Boolean.FALSE);
                }
                return b2Var;
            case 9:
                ((p92.k) obj2).G((f60.dk) obj);
                return b2Var;
            case 10:
                bz0 bz0Var = (bz0) obj;
                dm4 dm4Var = (dm4) obj2;
                t9 t9Var = dm4Var.D;
                g29.d dVar = t9Var.C;
                int i39 = d2.fn.X(bz0Var.G()) == 0 ? 2 : 3;
                m2 m2Var = dm4Var.L;
                c70.gn gnVarB = bz0Var.B();
                String str = (String) dm4Var.B.CM;
                k32.d7 d7Var = (k32.d7) dm4Var.J.invoke();
                String str2 = d7Var != null ? d7Var.B : null;
                String strD = bz0Var.D();
                List listH = bz0Var.H();
                lf lfVar = new lf((Object) dm4Var, (Object) bz0Var, (byte) 10);
                int iC = bz0Var.C();
                t0 t0Var = t9Var.W;
                if (t0Var != null) {
                    t9Var.W = null;
                    t9Var.L(null);
                    Integer num = t9Var.Z;
                    boolean z10 = !dVar.D().B;
                    g45.b0 b0Var2 = t9Var.G;
                    g45.w wVarG = ((g45.k) b0Var2).G(d98.dv.B);
                    if (wVarG != null) {
                        int i100 = ((g45.k) b0Var2).B1;
                        Integer numValueOf2 = Integer.valueOf(i100);
                        if (i100 <= 0) {
                            numValueOf2 = null;
                        }
                        double dF = t9Var.F();
                        if (dF > 0.0d && p74.f.CG.D() < dF) {
                            p90.b9.BF(t9Var.J, t9Var.H.getDefault(), 0, new t2(listH, lfVar, t9Var, str, str2, t9Var.D.D() - t0Var.B39(), dVar.D().F(dVar.CF.D()) - t0Var.B38(), wVarG, strD, i39, z10, iC, m2Var, gnVarB, numValueOf2, num), 2);
                        }
                    }
                }
                return b2Var;
            case 11:
                ((d98.kr) obj2).invoke(new k32.d5(((k32.d5) obj).B));
                return b2Var;
            case 12:
                ((j4.b4) obj2).addAll((Collection) obj);
                return b2Var;
            case 13:
                Object objN = ((p92.z) ((p92.b0) obj2)).CK.N(obj, fVar);
                return objN == bVar ? objN : b2Var;
            default:
                j86.p pVar = (j86.p) obj2;
                Object objK = pVar.K(((Boolean) obj).booleanValue(), new h81.r(pVar, fVar, (byte) 2));
                return objK == bVar ? objK : b2Var;
        }
    }

    public final boolean equals(Object obj) {
        switch (this.CF) {
            case 0:
                if ((obj instanceof p93.q) && (obj instanceof p70.k)) {
                    return p70.q.H(F(), ((p70.k) obj).F());
                }
                return false;
            case 1:
                if ((obj instanceof p93.q) && (obj instanceof p70.k)) {
                    return p70.q.H(F(), ((p70.k) obj).F());
                }
                return false;
            case 2:
                if ((obj instanceof p93.q) && (obj instanceof p70.k)) {
                    return p70.q.H(F(), ((p70.k) obj).F());
                }
                return false;
            case 3:
                if ((obj instanceof p93.q) && (obj instanceof p70.k)) {
                    return p70.q.H(F(), ((p70.k) obj).F());
                }
                return false;
            case 4:
                if ((obj instanceof p93.q) && (obj instanceof p70.k)) {
                    return p70.q.H(F(), ((p70.k) obj).F());
                }
                return false;
            case 5:
                if ((obj instanceof p93.q) && (obj instanceof p70.k)) {
                    return p70.q.H(F(), ((p70.k) obj).F());
                }
                return false;
            case 6:
                if ((obj instanceof p93.q) && (obj instanceof p70.k)) {
                    return p70.q.H(F(), ((p70.k) obj).F());
                }
                return false;
            case 7:
                if ((obj instanceof p93.q) && (obj instanceof p70.k)) {
                    return p70.q.H(F(), ((p70.k) obj).F());
                }
                return false;
            case 8:
                if ((obj instanceof p93.q) && (obj instanceof p70.k)) {
                    return p70.q.H(F(), ((p70.k) obj).F());
                }
                return false;
            case 9:
                if ((obj instanceof p93.q) && (obj instanceof p70.k)) {
                    return p70.q.H(F(), ((p70.k) obj).F());
                }
                return false;
            case 10:
                if ((obj instanceof p93.q) && (obj instanceof p70.k)) {
                    return p70.q.H(F(), ((p70.k) obj).F());
                }
                return false;
            case 11:
                if ((obj instanceof p93.q) && (obj instanceof p70.k)) {
                    return p70.q.H(F(), ((p70.k) obj).F());
                }
                return false;
            case 12:
                if ((obj instanceof p93.q) && (obj instanceof p70.k)) {
                    return p70.q.H(F(), ((p70.k) obj).F());
                }
                return false;
            case 13:
                if ((obj instanceof p93.q) && (obj instanceof p70.k)) {
                    return p70.q.H(F(), ((p70.k) obj).F());
                }
                return false;
            default:
                if ((obj instanceof p93.q) && (obj instanceof p70.k)) {
                    return p70.q.H(F(), ((p70.k) obj).F());
                }
                return false;
        }
    }

    public final int hashCode() {
        switch (this.CF) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
        }
        return F().hashCode();
    }
}
