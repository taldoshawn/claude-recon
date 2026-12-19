package d37;

import c70.tt;
import d54.bd8;
import d54.v7;
import d98.dq3;
import d98.dq4;
import d98.w1;
import e89.qp;
import f15.r0;
import f16.cq1;
import f16.cr6;
import f16.df8;
import f16.dj0;
import f16.dj2;
import f16.zs;
import f33.bx6;
import f33.c91;
import f33.cj0;
import f33.tv;
import f33.v6;
import f34.nj;
import f36.b68;
import f36.b77;
import i97.ph;
import i97.vk;
import kotlin.NoWhenBranchMatchedException;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final class j0 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ boolean CK;
    public final /* synthetic */ Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(boolean z, boolean z8, j83.dv dvVar) {
        super(2, null);
        this.CH = (byte) 29;
        this.CJ = z;
        this.CK = z8;
        this.CL = dvVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    /* JADX WARN: Code duplicated, block: B:237:0x047e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:307:? A[RETURN, SYNTHETIC] */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objQ;
        Object objJ;
        Object rVar;
        Object value;
        Boolean bool;
        boolean z;
        Object objJ2 = obj;
        byte b = this.CH;
        p59.b bVar = p59.b.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CL;
        boolean z8 = this.CK;
        byte b44 = 24;
        byte b56 = 0;
        Class cls = null;
        byte b78 = 4;
        byte b88 = 1;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (!this.CJ) {
                    hk hkVar = (hk) obj2;
                    this.CJ = true;
                    if (hkVar.F(z8, new hh(hkVar, this, b56)) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 1:
                p51.j.F(obj);
                if (!this.CJ && z8) {
                    dq4 dq4Var = (dq4) obj2;
                    this.CJ = true;
                    dq4Var.getClass();
                    if (dq4Var.C(new dq3(dq4Var, this, b56)) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 2:
                p51.j.F(obj);
                d99.b0 b0Var = (d99.b0) obj2;
                boolean z10 = this.CJ;
                e89.jh jhVar = b0Var.D;
                if (z10) {
                    jhVar.R(null);
                } else if (z8 && ((Boolean) b0Var.J.getValue()).booleanValue()) {
                    jhVar.R(b0Var.B);
                }
                return b2Var;
            case 3:
                p51.j.F(obj);
                if (!this.CJ && z8) {
                    this.CJ = true;
                    if (((f1.d) obj2).B(null, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 4:
                e04.d dVar = (e04.d) obj2;
                p51.j.F(obj);
                if (!this.CJ) {
                    g67.v vVar = dVar.CG;
                    this.CJ = true;
                    vVar.getClass();
                    objJ2 = g67.v.J(vVar, "enabled_connector_suggestions", null, new tv(b44, z8), this, 6);
                    if (objJ2 == bVar) {
                        return bVar;
                    }
                }
                com.anthropic.claude.ui.components.snackbar.b.B((d27.g) objJ2, dVar.K2);
                return b2Var;
            case 5:
                p51.j.F(obj);
                if (!this.CJ && z8) {
                    nj njVar = (nj) obj2;
                    this.CJ = true;
                    njVar.getClass();
                    if (njVar.X("anthropics", "anthropic", new d70.v(njVar, this, (byte) 28)) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 6:
                p51.j.F(obj);
                if (!this.CJ && z8) {
                    bx6 bx6Var = (bx6) obj2;
                    this.CJ = true;
                    cq1 cq1VarJ = bx6Var.J();
                    if (cq1VarJ == null || !cq1VarJ.JZ) {
                        objQ = b2Var;
                    } else {
                        d44.w wVar = bx6Var.G;
                        objQ = wVar.Q(false, new d38.gr(wVar, this, (byte) 9));
                        if (objQ != bVar) {
                            objQ = b2Var;
                        }
                        if (objQ != bVar) {
                            objQ = b2Var;
                        }
                    }
                    if (objQ == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 7:
                p51.j.F(obj);
                if (!this.CJ) {
                    cr6 cr6Var = (cr6) obj2;
                    this.CJ = true;
                    if (cr6Var.PS(z8, new d20.k(cr6Var, this, (byte) 8)) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 8:
                p51.j.F(obj);
                if (!this.CJ) {
                    dj0 dj0Var = ((dj2) obj2).CF;
                    this.CJ = true;
                    if (z8) {
                        dj0Var.C.F(0.0f);
                    } else {
                        objJ = d3.h.J(dj0Var.C.C(), 0.0f, d3.h.B6(0.8f, 400.0f, null, 4), new r0(dj0Var, (byte) 17), this, 4);
                        if (objJ != bVar) {
                        }
                        if (objJ == bVar) {
                            return bVar;
                        }
                    }
                    objJ = b2Var;
                    if (objJ == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 9:
                v7 v7Var = (v7) obj2;
                h9.cj cjVar = (h9.cj) v7Var.CL;
                r0 r0Var = (r0) v7Var.CK;
                h9.cj cjVar2 = (h9.cj) v7Var.CM;
                try {
                    if (this.CJ) {
                        p51.j.F(objJ2);
                    } else {
                        p51.j.F(objJ2);
                        this.CJ = true;
                        objJ2 = v7Var.B(z8, new zs(v7Var, this, (byte) 29));
                        if (objJ2 == bVar) {
                            return bVar;
                        }
                    }
                    f60.dj djVar = (f60.dj) objJ2;
                    if (p70.q.H(djVar, f60.df.CH)) {
                        ((df8) v7Var.CJ).invoke(Boolean.valueOf(z8));
                    } else if (djVar instanceof f60.dg) {
                        d27.d dVar2 = ((f60.dg) djVar).B;
                        if (dVar2 != null) {
                            String strG = d27.n.G(dVar2);
                            rVar = strG != null ? new k42.m(strG, null, null, 0, null, 62) : j78.bx.D2(dVar2, new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f1412db), null, null, null, 0, 30));
                        } else {
                            rVar = new k42.r(3, false, false);
                        }
                        if (z8) {
                            cjVar2.setValue(rVar);
                        }
                        r0Var.invoke(Boolean.valueOf(z8), rVar);
                    } else {
                        if (!p70.q.H(djVar, f60.dh.CH)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        k42.r rVar2 = new k42.r(3, false, false);
                        if (z8) {
                            cjVar2.setValue(rVar2);
                        }
                        r0Var.invoke(Boolean.valueOf(z8), rVar2);
                    }
                    cjVar.setValue(null);
                    return b2Var;
                } catch (Throwable th) {
                    cjVar.setValue(null);
                    throw th;
                }
            case 10:
                p51.j.F(obj);
                if (!this.CJ) {
                    v6 v6Var = (v6) obj2;
                    d89.fb fbVar = v6Var.B4;
                    f31.h4 h4Var = new f31.h4(v6Var, b88);
                    this.CJ = true;
                    fbVar.getClass();
                    if (fbVar.C3(!z8, h4Var, new e64.p(fbVar, this, (byte) 2)) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 11:
                c91 c91Var = (c91) obj2;
                p51.j.F(obj);
                if (!this.CJ) {
                    f34.hs hsVarD = c91Var.D();
                    this.CJ = true;
                    if (((f34.hr) hsVarD).T(this) == bVar) {
                        return bVar;
                    }
                }
                c68.m.H(c91Var.C, new c70.kr(((f34.hr) c91Var.D()).N(), z8, b88));
                return b2Var;
            case 12:
                com.anthropic.claude.code.remote.stores.b bVar2 = (com.anthropic.claude.code.remote.stores.b) obj2;
                p51.j.F(obj);
                if (!this.CJ) {
                    bVar2.C5 = false;
                    bVar2.C9 = false;
                    f31.j8 j8Var = new f31.j8(1, bVar2, cls, "", "7abd408b2667", 0, (byte) 26);
                    bd8 bd8Var = new bd8((Object) bVar2, z8, (byte) 5);
                    this.CJ = true;
                    if (com.anthropic.claude.code.remote.stores.b.D8(j8Var, bd8Var, new cj0(bVar2, this, (byte) 12)) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 13:
                p51.j.F(obj);
                if (!this.CJ) {
                    d3.g gVar = ((b77) obj2).C;
                    Float f = new Float(z8 ? 1.0f : 0.0f);
                    d3.p pVar = z8 ? b68.L : j93.cp.C;
                    this.CJ = true;
                    if (d3.g.C(gVar, f, pVar, null, null, this, 12) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 14:
                p51.j.F(obj);
                if (!this.CJ && z8) {
                    k42.g gVar2 = new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140f46), k42.p.CH, null, null, 2, 12);
                    this.CJ = true;
                    if (((w1) ((qp) obj2)).H(gVar2, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p51.j.F(obj);
                if (!this.CJ) {
                    d3.g gVar3 = (d3.g) obj2;
                    Float f22 = new Float(z8 ? 1.0f : 0.0f);
                    d3.ck ckVarB6 = d3.h.B6(0.0f, 400.0f, null, 5);
                    this.CJ = true;
                    if (d3.g.C(gVar3, f22, ckVarB6, null, null, this, 12) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p51.j.F(obj);
                if (!this.CJ && z8) {
                    this.CJ = true;
                    if (((p69.g) obj2).invoke(this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                h80.bg bgVar = (h80.bg) obj2;
                g12.b0 b0Var2 = bgVar.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    if (b0Var2.B(new f72.x(b0Var2, this, (byte) 24)) == bVar) {
                        return bVar;
                    }
                }
                p93.d1 d1Var = b0Var2.C;
                do {
                    value = d1Var.getValue();
                    bool = (Boolean) value;
                    bool.getClass();
                } while (!d1Var.P(value, Boolean.FALSE));
                if (bool.booleanValue() && z8) {
                    j78.cf.CK(bgVar.CG.F(), R.string._0_resource_name_obfuscated_res_0x7f1423bd, null, k64.k.CG, null, false, 26);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                p51.j.F(obj);
                b14.bc_ bc_Var = (b14.bc_) obj2;
                boolean z11 = false;
                if (this.CJ && !z8) {
                    z11 = true;
                }
                bc_Var.BR(z11);
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                i75.c1 c1Var = (i75.c1) obj2;
                p51.j.F(obj);
                if (!this.CJ) {
                    i88.ck ckVar = c1Var.CP;
                    String str = c1Var.CG.B;
                    this.CJ = true;
                    objJ2 = ckVar.CF(str, z8, this);
                    if (objJ2 == bVar) {
                        return bVar;
                    }
                }
                com.anthropic.claude.ui.components.snackbar.b.B((d27.g) objJ2, c1Var.KN);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p51.j.F(obj);
                if (!this.CJ) {
                    i77.c cVar = (i77.c) obj2;
                    i88.ck ckVar2 = cVar.CG;
                    String str2 = cVar.CH;
                    this.CJ = true;
                    ckVar2.getClass();
                    if (ckVar2.C4(str2, z8, new i88.c6(ckVar2, this, (byte) 3)) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 21:
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    if (i82.b1.QS((i82.b1) obj2, null, z8, this, 1) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    if (((ph) obj2).S(z8, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                p51.j.F(obj);
                if (!this.CJ) {
                    j01.c cVar2 = (j01.c) obj2;
                    if (z8) {
                        while (!(cVar2.B.L() instanceof p92.s)) {
                        }
                        cVar2.C.setValue("");
                    } else {
                        this.CJ = true;
                        cVar2.getClass();
                        if (cVar2.B(new i97.k2(cVar2, this, (byte) 7)) == bVar) {
                            return bVar;
                        }
                    }
                }
                return b2Var;
            case 24:
                p51.j.F(obj);
                if (!this.CJ) {
                    j25.bz bzVar = (j25.bz) obj2;
                    j25.cl clVar = bzVar.CJ;
                    String str3 = bzVar.CG;
                    j25.bm bmVar = new j25.bm(bzVar, (byte) 2);
                    j25.bx bxVar = new j25.bx(bzVar, z8, b56);
                    this.CJ = true;
                    clVar.getClass();
                    if (clVar.F(str3, bmVar, bxVar, new vk(clVar, this, (byte) 27)) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 25:
                j25.f7 f7Var = (j25.f7) obj2;
                p51.j.F(obj);
                if (!this.CJ) {
                    h39.b0 b0Var3 = f7Var.K0.B;
                    d55.f2 f2Var = new d55.f2(f7Var, z8);
                    this.CJ = true;
                    ((h9.cj) b0Var3.CG).setValue(Boolean.valueOf(z8));
                    h39.b0 b0Var4 = (h39.b0) b0Var3.CF;
                    Object objBC = b0Var4.BC(new j25.f4(b0Var3, f2Var, b88), new d38.g1(b0Var4, this, (byte) 22));
                    if (objBC != bVar) {
                        objBC = b2Var;
                    }
                    if (objBC == bVar) {
                        return bVar;
                    }
                }
                c68.m.H(f7Var.CJ, new c70.ct(tt.MEMORY_SEARCH, z8, b78));
                return b2Var;
            case 26:
                j27.j jVar = (j27.j) obj2;
                p51.j.F(obj);
                if (!this.CJ) {
                    g67.v vVar2 = jVar.CK;
                    this.CJ = true;
                    vVar2.getClass();
                    objJ2 = g67.v.J(vVar2, "enabled_connector_suggestions", null, new tv(b44, z8), this, 6);
                    if (objJ2 == bVar) {
                        return bVar;
                    }
                }
                com.anthropic.claude.ui.components.snackbar.b.B((d27.g) objJ2, jVar.CM);
                return b2Var;
            case 27:
                p51.j.F(obj);
                if (!this.CJ) {
                    j37.f fVar = (j37.f) obj2;
                    this.CJ = true;
                    if (fVar.P6(z8, new j37.d(fVar, this, (byte) 4)) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 28:
                j41.d dVar3 = (j41.d) obj2;
                p51.j.F(obj);
                if (!this.CJ) {
                    k08.bk bkVar = dVar3.CL;
                    String str4 = dVar3.CG;
                    this.CJ = true;
                    bkVar.getClass();
                    objJ2 = bkVar.B0(str4, true, new d38.gr(bkVar, this, (byte) 28));
                    if (objJ2 == bVar) {
                        return bVar;
                    }
                }
                k08.bb bbVar = (k08.bb) objJ2;
                if (!z8) {
                    z = g36.s.H(dVar3.CM);
                }
                Object gVar4 = new j41.g(z);
                boolean z12 = bbVar instanceof k08.b7;
                j41.h hVar = j41.h.CH;
                if (z12) {
                    d08.c6 c6Var = ((k08.b7) bbVar).CF;
                    if (!c6Var.BK || !d08.bx.Q(c6Var).isEmpty()) {
                        gVar4 = hVar;
                    }
                } else if (bbVar instanceof k08.b8) {
                    if (((k08.b8) bbVar).CF.G != null) {
                        gVar4 = hVar;
                    }
                } else if (p70.q.H(bbVar, k08.b5.CH)) {
                    gVar4 = hVar;
                } else if (!p70.q.H(bbVar, k08.b9.CH) && !(bbVar instanceof k08.b6)) {
                    o80.k.X();
                    return null;
                }
                dVar3.JX.setValue(gVar4);
                return b2Var;
            default:
                p51.j.F(obj);
                if (this.CJ && z8) {
                    ((j83.dv) obj2).B();
                }
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j0(Object obj, boolean z, boolean z8, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = obj;
        this.CJ = z;
        this.CK = z8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j0(Object obj, boolean z, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = obj;
        this.CK = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j0(boolean z, Object obj, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = z;
        this.CL = obj;
    }
}
