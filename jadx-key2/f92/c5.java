package f92;

import c61.ch6;
import c70.nf;
import c70.ps;
import d54.br3;
import f34.hq;
import h0.j9;
import h34.j0;
import h34.jl;
import h34.kq;
import h34.m9;
import h34.mb;
import h34.mf;
import h34.mg;
import h34.mh;
import h34.mj;
import h34.mk;
import h34.ml;
import i02.hj;
import i02.hl;
import i02.hm;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes5.dex */
public final class c5 extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ;
    public boolean CK;
    public Object CL;
    public final /* synthetic */ Object CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c5(Object obj, Object obj2, byte b) {
        super(2, null);
        this.CJ = b;
        this.CL = obj;
        this.CM = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x040d  */
    /* JADX WARN: Code duplicated, block: B:158:0x04a4  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Set setC;
        i34.d dVar;
        g53.f fVar;
        Object lVar;
        ps psVar;
        c72.c2 bvVar;
        boolean z;
        d06.b3.b bVar;
        k42.t tVarH;
        Object objP3;
        File file;
        Object objW;
        byte b = 6;
        k42.b0 b0Var = null;
        boolean z8 = false;
        boolean z10 = false;
        boolean z11 = false;
        byte b44 = 13;
        byte b56 = 12;
        byte b78 = 14;
        byte b88 = 1;
        byte b100 = 0;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        boolean z16 = false;
        boolean z17 = false;
        boolean z18 = false;
        boolean z19 = false;
        boolean z20 = false;
        boolean z21 = false;
        byte b101 = 2;
        switch (this.CJ) {
            case 0:
                ch6 ch6Var = (ch6) this.CH;
                p59.b bVar2 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                d85.d dVar2 = (d85.d) ((c6) this.CL).CK.getValue();
                Map mapBQ = p52.bk.BQ(((g5) this.CM).D);
                this.CH = null;
                this.CK = true;
                Object objN = dVar2.N(ch6Var, mapBQ, this);
                return objN == bVar2 ? bVar2 : objN;
            case 1:
                h9.cf cfVar = ((g36.h) this.CM).C;
                p90.b8 b8Var = (p90.b8) this.CH;
                p59.b bVar3 = p59.b.CF;
                try {
                    if (this.CK) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        p90.b9.BF(b8Var, null, 0, new d27.w(b56, b101, z12 ? 1 : 0), 3);
                        p69.g gVar = (p69.g) this.CL;
                        this.CH = null;
                        this.CK = true;
                        if (gVar.invoke(this) == bVar3) {
                            return bVar3;
                        }
                    }
                    cfVar.P(cfVar.N() - 1);
                    return p51.b2.B;
                } catch (Throwable th) {
                    cfVar.P(cfVar.N() - 1);
                    throw th;
                }
            case 2:
                p90.b8 b8Var2 = (p90.b8) this.CH;
                p59.b bVar4 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    setC = (Set) this.CL;
                } else {
                    g67.bc_ bc_Var = (g67.bc_) this.CM;
                    if (bc_Var.X == null && (dVar = bc_Var.P) != null) {
                        String str = bc_Var.B;
                        long jB = dVar.B.B();
                        Long l = (Long) dVar.C.get(new k32.c(str));
                        if (jB >= (l != null ? l.longValue() : 0L)) {
                            g53.m mVar = dVar.D;
                            g16.b bVar5 = g16.b.H;
                            bVar5.getClass();
                            String strConcat = "AccountScope:".concat(str);
                            synchronized (mVar.V) {
                                g16.b4 b4VarN = mVar.B.N(bVar5, strConcat);
                                if (b4VarN == null) {
                                    b4VarN = null;
                                }
                                fVar = b4VarN != null ? new g53.f(b4VarN) : null;
                                break;
                            }
                            g16.b2 b2Var = fVar != null ? fVar.B : null;
                            if (b2Var != null) {
                                d38.g gVar2 = dVar.F;
                                g23.m mVar2 = (g23.m) b2Var.L(g23.m.class, null);
                                if (mVar2 != null) {
                                    g67.h hVar = (g67.h) b2Var.L(g67.h.class, null);
                                    List list = null;
                                    if (hVar != null) {
                                        if (!hVar.Q()) {
                                            hVar = null;
                                        }
                                        if (hVar != null) {
                                            list = (List) hVar.V.getValue();
                                        }
                                    }
                                    if (list == null) {
                                        list = p52.b9.CF;
                                    }
                                    if (!list.isEmpty()) {
                                        Iterator it = list.iterator();
                                        while (it.hasNext()) {
                                            if (p70.q.H(d38.c1.H(mVar2.B(((c78.ds) it.next()).B), gVar2), Boolean.TRUE)) {
                                                try {
                                                    f89.t.X(dVar.G, str);
                                                    lVar = p51.b2.B;
                                                } catch (Throwable th2) {
                                                    lVar = new p51.l(th2);
                                                }
                                                LinkedHashMap linkedHashMap = dVar.C;
                                                if (!(lVar instanceof p51.l)) {
                                                    linkedHashMap.put(new k32.c(str), Long.valueOf(p80.j.P(i34.f.B) + jB));
                                                }
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    g67.bc_ bc_Var2 = (g67.bc_) this.CM;
                    bc_Var2.B1 = true;
                    p90.c7 c7Var = bc_Var2.B0;
                    if (c7Var != null && c7Var.F()) {
                        return p51.b2.B;
                    }
                    ((g67.bc_) this.CM).B0 = p90.b9.B5(b8Var2.CG());
                    setC = ((g67.bc_) this.CM).D.C();
                }
                while (p70.q.H(((g67.bc_) this.CM).X, Boolean.TRUE)) {
                    g67.bc_ bc_Var3 = (g67.bc_) this.CM;
                    if (!bc_Var3.B1 || !p70.q.H(bc_Var3.D.C(), setC)) {
                        return p51.b2.B;
                    }
                    g67.bc_ bc_Var4 = (g67.bc_) this.CM;
                    bc_Var4.B1 = false;
                    bc_Var4.J(null, bc_Var4.C());
                    long j = g67.bd.B;
                    this.CH = null;
                    this.CL = setC;
                    this.CK = true;
                    if (p90.b9.W(j, this) == bVar4) {
                        return bVar4;
                    }
                }
                return p51.b2.B;
            case 3:
                g90.fx fxVar = (g90.fx) this.CL;
                h9.cq cqVar = (h9.cq) this.CH;
                p59.b bVar6 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    this.CH = cqVar;
                    this.CK = true;
                    if (fxVar.C(new g06.b(fxVar, this, b)) == bVar6) {
                        return bVar6;
                    }
                }
                cqVar.setValue(fxVar.B((String) this.CM));
                return p51.b2.B;
            case 4:
                h9.cq cqVar2 = (h9.cq) this.CH;
                p59.b bVar7 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    cqVar2 = (h9.cq) this.CL;
                } else {
                    g98.k kVar = g98.k.B;
                    p69.b bVar8 = (p69.b) this.CM;
                    this.CH = null;
                    this.CL = cqVar2;
                    this.CK = true;
                    obj = g98.k.B(bVar8, new hq(this, b78));
                    if (obj == bVar7) {
                        return bVar7;
                    }
                }
                cqVar2.setValue(obj);
                return p51.b2.B;
            case 5:
                p90.b8 b8Var3 = (p90.b8) this.CH;
                p59.b bVar9 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    p93.cg cgVarBX = h9.j.BX(new g95.l((h9.c6) this.CL, (byte) 7));
                    g8.bt btVar = new g8.bt(b8Var3, (d3.g) this.CM);
                    this.CH = null;
                    this.CK = true;
                    if (cgVarBX.B(btVar, this) == bVar9) {
                        return bVar9;
                    }
                }
                return p51.b2.B;
            case 6:
                k42.t tVar = (k42.t) this.CH;
                p59.b bVar10 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    ((p69.b) ((h9.c6) this.CM).getValue()).invoke();
                    p69.b bVar11 = (p69.b) this.CL;
                    h16.b4 b4Var = new h16.b4(tVar, (j9) (z13 ? 1 : 0), (int) b);
                    this.CH = null;
                    this.CK = true;
                    if (f89.p.CT(bVar11, b4Var, this) == bVar10) {
                        return bVar10;
                    }
                }
                return p51.b2.B;
            case 7:
                h34.gh ghVar = (h34.gh) this.CM;
                h34.gg ggVar = (h34.gg) this.CL;
                long j30 = ggVar.F;
                p90.b8 b8Var4 = (p90.b8) this.CH;
                p59.b bVar12 = p59.b.CF;
                try {
                    if (this.CK) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        p90.c7 c7VarB5 = p90.b9.B5(b8Var4.CG());
                        this.CH = null;
                        this.CK = true;
                        if (ggVar.Q(c7VarB5, new hq(ggVar, this, (byte) 17)) == bVar12) {
                            return bVar12;
                        }
                    }
                    ghVar.Z.P(j30);
                    return p51.b2.B;
                } catch (Throwable th3) {
                    ghVar.Z.P(j30);
                    throw th3;
                }
            case 8:
                h34.q qVar = (h34.q) this.CH;
                p59.b bVar13 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    Long l52 = (Long) this.CL;
                    if (l52 != null && qVar.D(l52.longValue())) {
                        return new h34.dp(h34.bn.JX, z14 ? 1 : 0, b78);
                    }
                    p69.j jVar = (p69.j) this.CM;
                    this.CH = null;
                    this.CK = true;
                    obj = jVar.invoke(qVar, this);
                    if (obj == bVar13) {
                        return bVar13;
                    }
                }
                return (h34.dp) obj;
            case 9:
                h34.q qVar2 = (h34.q) this.CH;
                p59.b bVar14 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                kq kqVar = (kq) this.CL;
                h34.cr crVar = (h34.cr) this.CM;
                this.CH = null;
                this.CK = true;
                Object objL = kqVar.L(crVar, qVar2, new jl(kqVar, this, b101));
                return objL == bVar14 ? bVar14 : objL;
            case 10:
                m9 m9Var = (m9) this.CH;
                p59.b bVar15 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    com.anthropic.claude.filedownload.h hVar2 = (com.anthropic.claude.filedownload.h) this.CL;
                    String str2 = m9Var.C;
                    String strD = g25.bg.D(m9Var.B.C, "text/plain");
                    if (p79.b5.C5(strD, "video/", false) || p79.b5.C5(strD, "audio/", false)) {
                        strD = null;
                    }
                    String str3 = strD != null ? strD : "text/plain";
                    this.CH = null;
                    this.CK = true;
                    obj = hVar2.D(str2, str3, new b7.m((byte) 27), new f67.x(hVar2, this, (byte) 9));
                    if (obj == bVar15) {
                        return bVar15;
                    }
                }
                ((c72.bf) this.CM).C(c72.c1.CH);
                return obj;
            case 11:
                mg mgVar = mg.CH;
                ml mlVar = (ml) this.CL;
                mk mkVar = (mk) this.CH;
                p59.b bVar16 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    psVar = (ps) obj;
                } else if (mkVar instanceof mf) {
                    this.CH = mkVar;
                    this.CK = true;
                    obj = mlVar.B((mf) mkVar, new mb(mlVar, this, b88));
                    if (obj == bVar16) {
                        return bVar16;
                    }
                    psVar = (ps) obj;
                } else if ((mkVar instanceof mh) || (mkVar instanceof mj)) {
                    psVar = ps.FAILED;
                } else {
                    if (!p70.q.H(mkVar, mgVar)) {
                        o80.k.X();
                        return null;
                    }
                    psVar = ps.UNSUPPORTED_PAYLOAD;
                }
                c72.bf bfVar = (c72.bf) this.CM;
                if (mkVar instanceof mf) {
                    bvVar = psVar == ps.SUCCESS ? c72.c1.CH : new c72.bt("came_back_too_late");
                } else if (mkVar instanceof mh) {
                    bvVar = h34.f9.H(h34.bn.CH, Integer.valueOf(((mh) mkVar).CF));
                } else if (mkVar instanceof mj) {
                    bvVar = h34.f9.H(((mj) mkVar).CF, null);
                } else {
                    if (!p70.q.H(mkVar, mgVar)) {
                        o80.k.X();
                        return null;
                    }
                    bvVar = new c72.bv(b56, "api_error", z15 ? 1 : 0, "not_an_image");
                }
                bfVar.C(bvVar);
                return psVar;
            case 12:
                f0.b8 b8Var5 = (f0.b8) this.CL;
                h9.cq cqVar3 = (h9.cq) this.CH;
                p59.b bVar17 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    p93.cg cgVarBX2 = h9.j.BX(new d72.bs(b8Var5, b44));
                    d71.gr grVar = new d71.gr((Object) b8Var5, (Object) cqVar3, this.CM, (p58.f) (z8 ? 1 : 0), (byte) 6);
                    this.CH = null;
                    this.CK = true;
                    if (p93.v.P(cgVarBX2, grVar, this) == bVar17) {
                        return bVar17;
                    }
                }
                return p51.b2.B;
            case 13:
                h52.s sVar = (h52.s) this.CH;
                p59.b bVar18 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                h76.bm bmVar = (h76.bm) this.CL;
                String strB = g18.g.B("send_magic_link/v1:" + bmVar.C + ":" + bmVar.D + ":" + bmVar.B);
                h76.bp bpVar = (h76.bp) this.CM;
                h76.bh bhVar = bpVar.C;
                f65.l lVar2 = new f65.l(bpVar, strB, sVar, b78);
                this.CH = null;
                this.CK = true;
                Object objC6 = h01.bb.C6(bhVar.B, new j0(bhVar, lVar2, b56), this);
                return objC6 == bVar18 ? bVar18 : objC6;
            case 14:
                d11.b bVar19 = (d11.b) this.CH;
                p59.b bVar20 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    d06.b1 b1Var = (d06.b1) this.CL;
                    this.CH = null;
                    this.CK = true;
                    i22.k kVar2 = ((d11.c) bVar19).B;
                    i22.m mVar3 = new i22.m(i22.bh.CG, "auth/mfa/challenge/verify_key");
                    mVar3.P = true;
                    mVar3.K(b1Var, g51.p.B(d06.b1.class));
                    i22.n nVarC = mVar3.C();
                    obj = kVar2.H(nVarC, g51.p.B(d06.b3.class), new i22.f(kVar2, nVarC, g51.p.B(d06.bz.class), z16 ? 1 : 0), new c62.b2(kVar2, this, (byte) 26));
                    if (obj == bVar20) {
                        return bVar20;
                    }
                }
                p70.b2 b2Var2 = (p70.b2) this.CM;
                d27.p pVar = (d27.p) obj;
                d06.b3 b3Var = (d06.b3) pVar.C;
                if (b3Var != null) {
                    d06.b3.c cVar = b3Var.B;
                    boolean zH = false;
                    if (cVar != null && (bVar = cVar.B) != null) {
                        zH = p70.q.H(bVar.B, Boolean.TRUE);
                    }
                    z = zH;
                }
                b2Var2.CF = z;
                return pVar.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p51.b2 b2Var3 = p51.b2.B;
                d27.d dVar3 = (d27.d) this.CH;
                p59.b bVar21 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return b2Var3;
                }
                h77.bf bfVar2 = (h77.bf) this.CL;
                boolean z22 = ((p70.b2) this.CM).CF;
                this.CH = null;
                this.CK = true;
                int iB = d11.d.B(dVar3);
                if (iB == 2) {
                    objP3 = bfVar2.P4(dVar3, this);
                    if (objP3 != bVar21) {
                        objP3 = b2Var3;
                    }
                } else {
                    if (z22) {
                        bfVar2.K4.G(com.anthropic.claude.ui.components.error.b.H(dVar3));
                        objP3 = bfVar2.P3(h77.b0.CG, 5, dVar3, this);
                        if (objP3 != bVar21) {
                        }
                    } else {
                        k42.p pVar2 = null;
                        p69.b bVar22 = null;
                        int i = 0;
                        int i24 = 30;
                        if (iB == 1) {
                            bfVar2.PJ(8, dVar3);
                            bfVar2.P1(new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f1414ff), pVar2, bVar22, b0Var, i, i24));
                        } else {
                            bfVar2.PJ(5, dVar3);
                            if (iB == 0) {
                                tVarH = com.anthropic.claude.ui.components.error.b.H(dVar3);
                            } else {
                                int iX = d2.fn.X(iB);
                                if (iX == 4 || iX == 5) {
                                    tVarH = new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f141508), pVar2, bVar22, z10 ? 1 : 0, i, i24);
                                } else if (iX != 6) {
                                    tVarH = com.anthropic.claude.ui.components.error.b.H(dVar3);
                                } else {
                                    tVarH = new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f141501), pVar2, bVar22, z11 ? 1 : 0, i, i24);
                                }
                            }
                            bfVar2.P1(tVarH);
                        }
                    }
                    objP3 = b2Var3;
                }
                return objP3 == bVar21 ? bVar21 : b2Var3;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                nf nfVar = nf.MAKE_FAILED;
                p51.b2 b2Var4 = p51.b2.B;
                h80.cl clVar = (h80.cl) this.CM;
                p90.b8 b8Var6 = (p90.b8) this.CH;
                p59.b bVar23 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    file = (File) this.CL;
                } else {
                    file = new File(clVar.B.getNoBackupFilesDir(), "restore-key");
                    long jD = clVar.F.D() - file.lastModified();
                    p80.h hVar3 = p80.j.CG;
                    if (jD < p80.j.P(p80.l.W(30, p80.m.DAYS))) {
                        return b2Var4;
                    }
                    byte b102 = 10;
                    d44.h7 h7Var = new d44.h7(clVar, b102);
                    this.CH = b8Var6;
                    this.CL = file;
                    this.CK = true;
                    obj = clVar.B(nfVar, h7Var, new mb(clVar, this, b102));
                    if (obj == bVar23) {
                        return bVar23;
                    }
                }
                if (((nf) obj) == nfVar) {
                    return b2Var4;
                }
                try {
                    p65.n.R(file, "", p79.c.B);
                    return b2Var4;
                } catch (Throwable unused) {
                    return b2Var4;
                }
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p90.b8 b8Var7 = (p90.b8) this.CH;
                p59.b bVar24 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    List list2 = (List) this.CL;
                    int size = (list2.size() + 1) / 2;
                    ArrayList arrayListF0 = p52.b2.F0(list2, size, size, true);
                    p69.g gVar3 = (p69.g) this.CM;
                    ArrayList arrayList = new ArrayList(p52.b3.B5(arrayListF0, 10));
                    int size2 = arrayListF0.size();
                    int i39 = 0;
                    while (i39 < size2) {
                        Object obj2 = arrayListF0.get(i39);
                        i39++;
                        arrayList.add(p90.b9.M(b8Var7, null, 0, new h82.br((List) obj2, gVar3, z17 ? 1 : 0), 3));
                    }
                    this.CH = null;
                    this.CK = true;
                    obj = l58.b.D(arrayList, this);
                    if (obj == bVar24) {
                        return bVar24;
                    }
                }
                return p52.b3.B6((Iterable) obj);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                h88.ds dsVar = (h88.ds) this.CH;
                p59.b bVar25 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                h82.dl dlVar = (h82.dl) this.CL;
                int i100 = dlVar.B;
                h88.d3 d3Var = dlVar.C;
                h88.cf cfVar2 = new h88.cf(z7.d.R("drawing-", i100), new h88.s(d3Var.B, d3Var.G), g51.p.B(h82.dq.class), true);
                h39.l lVar3 = new h39.l((h82.h) this.CM, (byte) 27);
                this.CH = null;
                this.CK = true;
                Object objC1 = ((h90.s) dsVar).C1(cfVar2, lVar3, this);
                return objC1 == bVar25 ? bVar25 : objC1;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p51.b2 b2Var5 = p51.b2.B;
                h88.ds dsVar2 = (h88.ds) this.CH;
                p59.b bVar26 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return b2Var5;
                }
                h88.cf cfVar3 = (h88.cf) this.CL;
                Object obj3 = this.CM;
                this.CH = null;
                this.CK = true;
                h90.s sVar2 = (h90.s) dsVar2;
                sVar2.getClass();
                Object objT = sVar2.T(cfVar3.C, new d39.l(obj3, (Object) sVar2, (Object) cfVar3, (byte) 22), this);
                if (objT != bVar26) {
                    objT = b2Var5;
                }
                return objT == bVar26 ? bVar26 : b2Var5;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                h88.ds dsVar3 = (h88.ds) this.CH;
                p59.b bVar27 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    h88.cf cfVar4 = h91.f9.JX;
                    h83.l lVar4 = new h83.l((String) this.CL, (LinkedHashMap) this.CM);
                    this.CH = null;
                    this.CK = true;
                    if (((h90.s) dsVar3).C1(cfVar4, lVar4, this) == bVar27) {
                        return bVar27;
                    }
                }
                return p51.b2.B;
            case 21:
                h88.ds dsVar4 = (h88.ds) this.CH;
                p59.b bVar28 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                h88.cf cfVar5 = ((h83.ct) this.CL).H;
                p69.g gVar4 = (p69.g) this.CM;
                this.CH = null;
                this.CK = true;
                Object objC2 = ((h90.s) dsVar4).C1(cfVar5, gVar4, this);
                return objC2 == bVar28 ? bVar28 : objC2;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                h88.ds dsVar5 = (h88.ds) this.CH;
                p59.b bVar29 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                h88.cf cfVar6 = h91.f9.JX;
                d64.c5 c5Var = new d64.c5((String) this.CL, (Map) this.CM);
                this.CH = null;
                this.CK = true;
                Object objC3 = ((h90.s) dsVar5).C1(cfVar6, c5Var, this);
                return objC3 == bVar29 ? bVar29 : objC3;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                h88.ds dsVar6 = (h88.ds) this.CH;
                p59.b bVar30 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                h91.dc dcVar = (h91.dc) this.CL;
                h88.cf cfVar7 = dcVar.H;
                h83.cv cvVar = new h83.cv((p69.g) this.CM, dcVar, b56);
                this.CH = null;
                this.CK = true;
                Object objC4 = ((h90.s) dsVar6).C1(cfVar7, cvVar, this);
                return objC4 == bVar30 ? bVar30 : objC4;
            case 24:
                h92.c1 c1Var = (h92.c1) this.CL;
                h88.d3 d3Var2 = (h88.d3) this.CH;
                p59.b bVar31 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    h88.bv bvVar2 = (h88.bv) this.CM;
                    this.CH = null;
                    this.CK = true;
                    obj = h92.c1.B0(c1Var, bvVar2, d3Var2, this);
                    if (obj == bVar31) {
                        return bVar31;
                    }
                }
                if (obj == null) {
                    h92.m mVar4 = ((h92.b3) c1Var.B).B;
                    p90.b9.BF(mVar4.B, mVar4.C.C(), 0, new h92.l(mVar4, b88), 2);
                }
                return h88.l.CF;
            case 25:
                i02.ft ftVar = (i02.ft) this.CL;
                p90.b8 b8Var8 = (p90.b8) this.CH;
                p59.b bVar32 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    p90.bf bfVarM = p90.b9.M(b8Var8, null, 0, new i02.f7(ftVar, z19 ? 1 : 0), 3);
                    p90.bf bfVarM2 = p90.b9.M(b8Var8, null, 0, new g12.x(ftVar, (g62.c) this.CM, b44), 3);
                    p90.bf bfVarM3 = p90.b9.M(b8Var8, null, 0, new i02.f7(ftVar, b88), 3);
                    p58.k kVar3 = this.CG;
                    kVar3.getClass();
                    p99.h hVar4 = new p99.h(kVar3);
                    hVar4.J(bfVarM.BL(), new i02.f6(bfVarM2, bfVarM3, z18 ? 1 : 0));
                    hVar4.J(bfVarM2.BL(), new i02.f6(bfVarM, bfVarM3, b88));
                    hVar4.J(bfVarM3.BL(), new i02.f6(bfVarM, bfVarM2, b101));
                    this.CH = null;
                    this.CK = true;
                    if (p99.h.F(hVar4, this) == bVar32) {
                        return bVar32;
                    }
                }
                return p51.b2.B;
            case 26:
                byte[] bArr = (byte[]) this.CH;
                p59.b bVar33 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                i02.c2 c2Var = (i02.c2) this.CL;
                i02.dp dpVar = (i02.dp) this.CM;
                String str4 = dpVar.F;
                String str5 = null;
                if (str4 != null) {
                    k32.cz czVar = new k32.cz(str4);
                    if (!dpVar.G) {
                        czVar = null;
                    }
                    if (czVar != null) {
                        str5 = czVar.B;
                    }
                }
                String str6 = dpVar.B;
                this.CH = null;
                this.CK = true;
                c2Var.getClass();
                Object objC = c2Var.C(bArr, str5, str6, new h83.c5(c2Var, this, (byte) 23));
                return objC == bVar33 ? bVar33 : objC;
            case 27:
                h34.bj bjVar = (h34.bj) this.CL;
                p90.b8 b8Var9 = (p90.b8) this.CH;
                p59.b bVar34 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                p90.bf bfVarM4 = p90.b9.M(b8Var9, null, 0, new i02.fn(bjVar, (c22.c) this.CM, z21 ? 1 : 0), 3);
                p58.k kVar4 = this.CG;
                kVar4.getClass();
                p99.h hVar5 = new p99.h(kVar4);
                hVar5.J(bfVarM4.BL(), new g82.b1((byte) 9, b101, z20 ? 1 : 0));
                hVar5.J(((p90.b0) bjVar.H).BL(), new br3(bfVarM4, b88));
                this.CH = null;
                this.CK = true;
                Object objF = p99.h.F(hVar5, this);
                return objF == bVar34 ? bVar34 : objF;
            case 28:
                e62.f fVar2 = (e62.f) this.CM;
                p90.b8 b8Var10 = (p90.b8) this.CH;
                p59.b bVar35 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    p69.g gVar5 = (p69.g) this.CL;
                    this.CH = b8Var10;
                    this.CK = true;
                    obj = gVar5.invoke(this);
                    if (obj == bVar35) {
                        return bVar35;
                    }
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                p90.b9.Z(b8Var10);
                hl hlVar = (hl) ((hm) fVar2.W);
                fVar2.W = hj.CH;
                if (zBooleanValue) {
                    e62.f.L(fVar2, hlVar.CG, false, 2);
                }
                return p51.b2.B;
            default:
                p69.b bVar36 = (p69.b) this.CH;
                p59.b bVar37 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    g53.f fVar3 = (g53.f) obj;
                    objW = null;
                    if (fVar3 != null) {
                        objW = fVar3.B;
                    }
                } else {
                    d38.gv gvVar = d38.gv.B;
                    g53.m mVar5 = (g53.m) this.CL;
                    i34.k kVar5 = (i34.k) this.CM;
                    String str7 = kVar5.C;
                    String str8 = kVar5.D;
                    this.CH = null;
                    this.CK = true;
                    objW = gvVar.W(mVar5, str7, str8, "HubPermissionActionWorker", bVar36, new d38.gt(gvVar, this, b100));
                    if (objW == bVar37) {
                        return bVar37;
                    }
                }
                g16.b2 b2Var6 = (g16.b2) objW;
                if (b2Var6 != null) {
                    return new g53.f(b2Var6);
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c5(Object obj, byte b) {
        super(2, null);
        this.CJ = b;
        this.CM = obj;
    }
}
