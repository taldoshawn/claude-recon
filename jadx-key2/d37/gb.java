package d37;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import com.anthropic.claude.bell.VoiceModeService;
import com.anthropic.claude.connector.auth.McpAuthException;
import d54.bj8;
import d54.bj9;
import d54.v7;
import d71.px;
import d98.cq2;
import f33.cz1;
import f33.cz5;
import f33.cz7;
import f33.d11;
import f33.df9;
import f36.w3;
import j78.m3;
import j83.nf;
import j83.qr;
import j83.wj;
import j83.wm;
import j84.b49;
import j84.b79;
import j84.b83;
import j84.bn0;
import j84.c61;
import j84.c77;
import j84.nm;
import j84.rd;
import j84.x1;
import j84.x3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final class gb extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;
    public final /* synthetic */ Object K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(i99.bt btVar, boolean z, h9.cf cfVar, h9.c6 c6Var, k1.p pVar, m4.dh dhVar, h9.c6 c6Var2, h9.c6 c6Var3, h9.c6 c6Var4, h9.c6 c6Var5) {
        super(2, null);
        this.CH = (byte) 9;
        this.CM = btVar;
        this.CJ = z;
        this.CN = cfVar;
        this.CK = c6Var;
        this.CP = pVar;
        this.JX = dhVar;
        this.CL = c6Var2;
        this.JZ = c6Var3;
        this.K0 = c6Var4;
        this.K1 = c6Var5;
    }

    private final Object K(Object obj) {
        h9.c6 c6Var = (h9.c6) this.CK;
        p51.j.F(obj);
        if (!this.CJ) {
            HashMap map = new HashMap();
            p70.b7 b7Var = new p70.b7();
            b7Var.CF = ((k59.b) c6Var.getValue()).B;
            d54.d1 d1VarF = g10.b.F(new k51.fd(c6Var, (byte) 28));
            k59.bv bvVar = new k59.bv(b7Var, (k51.fb) this.CM, (p69.g) this.CN, map, (k51.bk) this.CP, (l4.c) this.JX, (k61.cc) this.JZ, (k56.h5) this.K0, (k59.fq) this.K1, (h9.c6) this.CL);
            this.CJ = true;
            Object objP = p93.v.P(d1VarF, bvVar, this);
            p59.b bVar = p59.b.CF;
            if (objP == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:164:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:272:0x0699  */
    /* JADX WARN: Code duplicated, block: B:387:0x0221 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:69:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:71:0x0204  */
    /* JADX WARN: Code duplicated, block: B:73:0x0208  */
    /* JADX WARN: Code duplicated, block: B:74:0x0213  */
    /* JADX WARN: Code duplicated, block: B:80:0x022d  */
    /* JADX WARN: Code duplicated, block: B:82:0x023b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0245 A[LOOP:1: B:83:0x023f->B:85:0x0245, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x0269  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        f52.d dVar;
        p70.b2 b2Var;
        Object objF;
        Object cz7Var;
        boolean z;
        d27.g gVarB;
        j20.q qVar;
        h0.j8 j8VarP;
        boolean z8;
        ArrayList arrayListB;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList;
        int size;
        int i;
        k61.cc ccVar;
        h9.c6 c6Var;
        Iterator it;
        Object next;
        j78.dr drVar;
        Object objB9;
        p70.b7 b7Var;
        k61.cm cmVar;
        Object objBX = obj;
        byte b = this.CH;
        Object obj2 = this.JZ;
        p59.b bVar = p59.b.CF;
        p51.b2 b2Var2 = p51.b2.B;
        Object obj3 = this.K1;
        Object obj4 = this.JX;
        Object obj5 = this.K0;
        Object obj6 = this.CK;
        Object obj7 = this.CP;
        Object obj8 = this.CL;
        Object obj9 = this.CN;
        byte b44 = 1;
        switch (b) {
            case 0:
                h9.c6 c6Var2 = (h9.c6) obj5;
                h70.x xVar = (h70.x) this.CM;
                j63.bb bbVar = (j63.bb) obj7;
                g74.b0 b0Var = (g74.b0) obj9;
                p51.j.F(obj);
                if (!this.CJ) {
                    g4 g4Var = new g4((h9.c6) obj6, b44);
                    b61.b bVar2 = new b61.b((h9.c6) obj8, (byte) 3);
                    this.CJ = true;
                    int i24 = dl.C;
                    if (dl.B(g4Var, bVar2, new c67.bq(this, (byte) 5)) == bVar) {
                        return bVar;
                    }
                }
                h70.b2 b2Var3 = (h70.b2) xVar.N(b0Var);
                bbVar.L(b0Var);
                j63.c0 c0VarX = gm.X(bbVar, (cq2) obj3, bbVar.B9(b0Var));
                g35.h hVarD = dl.D((g20.b) obj4);
                if (hVarD != null) {
                    gm.W(xVar, (g74.b0) obj9, bbVar, (h9.c6) obj2, c6Var2, hVarD.B, c0VarX);
                } else if (b2Var3 != null || bbVar.R(b0Var)) {
                    gm.V(bbVar, (g74.b0) obj9, c6Var2, xVar, b2Var3, c0VarX);
                }
                return b2Var2;
            case 1:
                d71.q qVar2 = (d71.q) obj4;
                d69.b3 b3Var = (d69.b3) obj9;
                p51.j.F(obj);
                if (this.CJ) {
                    str = (String) objBX;
                } else {
                    Uri uri = (Uri) this.CM;
                    str = null;
                    if (uri != null) {
                        p90.b4 b4VarC = ((g12.j) obj5).C();
                        c67.t tVar = new c67.t((ContentResolver) obj3, uri, (byte) 27);
                        this.CJ = true;
                        objBX = p90.b9.BX(b4VarC, tVar, this);
                        if (objBX == bVar) {
                            return bVar;
                        }
                        str = (String) objBX;
                    }
                }
                ((h9.c6) obj6).setValue(null);
                if (b3Var != null && str != null && !((Boolean) ((p69.b) obj7).invoke()).booleanValue()) {
                    d69.f0 f0Var = qVar2.F;
                    if (p70.q.H(f0Var.L5, b3Var) && ((Boolean) f0Var.CF.invoke()).booleanValue() && !f0Var.B5()) {
                        d69.g1 g1Var = qVar2.B;
                        String str2 = ((d68.fc) obj2).C.JX;
                        Object value = g1Var.K3.getValue();
                        if (value != null) {
                            p69.j jVar = g1Var.CM;
                            Set set = d69.g2.B;
                            String str3 = b3Var.B;
                            String strBB = f04.f1.BB(str);
                            StringBuilder sbP = d2.fn.P("window.postMessage({ __frame_chrome: true, cmd: \"contact_picked\", uuid: \"", str2, "\", id: \"", str3, "\", email: ");
                            sbP.append(strBB);
                            sbP.append(" }, location.origin)");
                            jVar.invoke(value, sbP.toString());
                        }
                        ((p69.g) ((h9.c6) obj8).getValue()).invoke(d69.c9.CG);
                    }
                }
                return b2Var2;
            case 2:
                d69.g1 g1Var2 = (d69.g1) this.CM;
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.cg cgVarBX = h9.j.BX(new d68.ch(g1Var2, (byte) 19));
                    px pxVar = new px((d68.bm) obj5, g1Var2, (d71.q) obj4, (h9.c6) obj6, (h9.dq) obj7, (h9.c6) obj8, this.CN, this.JZ, (p69.j) obj3);
                    this.CJ = true;
                    if (p93.v.P(cgVarBX, pxVar, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var2;
            case 3:
                p51.j.F(obj);
                if (!this.CJ) {
                    d54.d1 d1VarF = g10.b.F(new d44.cz(obj7, obj4, obj9, obj6, obj8, obj2, obj5, obj3, (byte) 3));
                    d71.k3 k3Var = new d71.k3((byte) 28, 2, null);
                    this.CJ = true;
                    if (p93.v.B7(d1VarF, k3Var, this) == bVar) {
                        return bVar;
                    }
                }
                g59.b1 b1Var = g59.b1.B;
                g59.b1.C("Bell Mode: the app left the call's account or organization, ending the call", new g59.b2[0], "Log");
                int i39 = VoiceModeService.KR;
                ((VoiceModeService) this.CM).H((String) obj9);
                return b2Var2;
            case 4:
                com.anthropic.claude.connector.auth.c cVar = (com.anthropic.claude.connector.auth.c) this.CM;
                j4.b1 b1Var2 = (j4.b1) obj6;
                p92.b2 b2Var4 = (p92.b2) obj5;
                d08.c6 c6Var3 = (d08.c6) obj9;
                try {
                    if (this.CJ) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        com.anthropic.claude.connector.auth.c cVar2 = (com.anthropic.claude.connector.auth.c) this.CM;
                        try {
                            String str4 = c6Var3.B;
                            Context context = (Context) obj7;
                            z9.x xVar2 = (z9.x) obj4;
                            f52.b8 b8Var = f52.b8.CodeReconnect;
                            this.CJ = true;
                            try {
                                if (com.anthropic.claude.connector.auth.c.C(cVar2, str4, context, xVar2, b8Var, null, null, true, null, null, this, 944) == bVar) {
                                    return bVar;
                                }
                            } catch (McpAuthException e) {
                                e = e;
                                b1Var2.remove(new k32.cz(c6Var3.B));
                                String strG = d08.bx.G(d08.bx.BJ(c6Var3));
                                k42.t tVarC = f49.n.C(e, strG);
                                if (tVarC != null) {
                                    b2Var4.G(tVarC);
                                }
                                McpAuthException.ExchangeFailed exchangeFailed = e instanceof McpAuthException.ExchangeFailed ? (McpAuthException.ExchangeFailed) e : null;
                                f52.d dVar2 = exchangeFailed != null ? exchangeFailed.CG : null;
                                f52.b bVar3 = dVar2 instanceof f52.b ? (f52.b) dVar2 : null;
                                if ((bVar3 != null ? bVar3.C : null) != null && (dVar = (f52.d) p92.t.C(cVar.B1.L())) != null) {
                                    b2Var4.G(f04.ds.DT(dVar));
                                }
                                cVar.B7(e, c6Var3.B, strG, new jr(1, b2Var4, "e942c3feb76d", 8, (byte) 22));
                            }
                        } catch (McpAuthException e14) {
                            e = e14;
                        }
                    }
                    b1Var2.put(new k32.cz(c6Var3.B), w3.CG);
                    df9 df9Var = (df9) obj8;
                    if (df9Var != null) {
                        p90.b9.BF((g12.z) obj2, null, 0, new f34.cr(obj3, (Object) df9Var, (Object) c6Var3, (byte) 19), 3);
                    } else {
                        k42.t tVarB = f49.n.B(f52.bf.CH, d08.bx.G(d08.bx.BJ(c6Var3)), false);
                        if (tVarB != null) {
                            b2Var4.G(tVarB);
                        }
                    }
                } catch (McpAuthException e97) {
                    e = e97;
                }
                return b2Var2;
            case 5:
                j16.x xVar3 = (j16.x) obj7;
                String str5 = xVar3.C;
                p51.j.F(obj);
                if (this.CJ) {
                    b2Var = (p70.b2) this.CM;
                    g25.v vVar = (g25.v) objBX;
                    objF = null;
                    if (vVar != null) {
                        objF = vVar.B;
                    }
                } else {
                    ((h9.cg) obj8).P(0L);
                    b2Var = new p70.b2();
                    b2Var.CF = true;
                    h34.dx dxVar = (h34.dx) obj9;
                    String str6 = xVar3.D;
                    String str7 = xVar3.C;
                    d25.q qVar3 = new d25.q(obj2, (Object) xVar3, obj5, obj3, (Object) dxVar, (Object) b2Var, obj8, (byte) 4);
                    this.CM = b2Var;
                    this.CJ = true;
                    h34.f6 f6Var = (h34.f6) dxVar;
                    f6Var.getClass();
                    objF = f6Var.F(str6, str7, qVar3, new f44.jz(f6Var, this, (byte) 15));
                    if (objF == bVar) {
                        return bVar;
                    }
                }
                String str8 = (String) objF;
                h9.c6 c6Var4 = (h9.c6) obj6;
                if (str8 != null) {
                    LinkedHashSet linkedHashSet = h34.hr.B;
                    String strG2 = g25.bg.G(g25.b4.B(str5));
                    if (!h34.hr.B(str5)) {
                        strG2 = null;
                    }
                    if (!g25.b4.K(str5)) {
                        z = g25.bh.B.contains(g25.b4.B(str5));
                    }
                    cz7Var = new cz5(str8, strG2, z);
                } else {
                    d11 d11VarD = cz1.D();
                    String str9 = (String) obj4;
                    if (b2Var.CF) {
                        str9 = null;
                    }
                    cz7Var = new cz7(new d11(d11VarD.B, str9), null);
                }
                c6Var4.setValue(cz7Var);
                return b2Var2;
            case 6:
                p69.b bVar4 = (p69.b) obj5;
                f52.g gVar = (f52.g) this.CM;
                g74.b0 b0Var2 = gVar.F;
                com.anthropic.claude.connector.auth.c cVar3 = gVar.B;
                p51.j.F(obj);
                if (!this.CJ) {
                    String str10 = (String) obj9;
                    String str11 = (String) obj7;
                    String str12 = (String) obj4;
                    String str13 = (String) obj6;
                    Context context2 = (Context) obj8;
                    g74.b1 b1Var3 = b0Var2 != null ? new g74.b1(b0Var2.B) : null;
                    e00.gb gbVar = new e00.gb(bVar4, (p69.g) obj3, (byte) 10);
                    this.CJ = true;
                    cVar3.getClass();
                    objBX = cVar3.N(str10, str11, str12, str13, context2, b1Var3, (f52.c5) obj2, gbVar, new f52.w(cVar3, this, (byte) 1));
                    if (objBX == bVar) {
                        return bVar;
                    }
                }
                d27.d dVar3 = (d27.d) objBX;
                if (dVar3 != null && (gVarB = f52.g.B(dVar3, gVar.C)) != null && (gVarB instanceof d27.d)) {
                    cVar3.G(b0Var2 != null ? new g74.b1(b0Var2.B) : null);
                    bVar4.invoke();
                }
                return b2Var2;
            case 7:
                p92.p pVar = (p92.p) obj5;
                f52.g gVar2 = (f52.g) this.CM;
                p92.p pVar2 = gVar2.C;
                p51.j.F(obj);
                if (!this.CJ) {
                    com.anthropic.claude.connector.auth.c cVar4 = gVar2.B;
                    String str14 = (String) obj9;
                    String str15 = (String) obj7;
                    Context context3 = (Context) obj4;
                    f52.b8 b8Var2 = (f52.b8) obj6;
                    d08.bv bvVar = (d08.bv) obj8;
                    p69.b bVar5 = (p69.b) obj2;
                    d55.jz jzVar = null;
                    if (bVar5 != null) {
                        boolean zF = f52.b3.F(bvVar);
                        p92.p pVar3 = pVar2;
                        if (pVar != null) {
                            pVar3 = pVar;
                        }
                        jzVar = new d55.jz((Object) gVar2, (Object) bVar5, zF, (Object) pVar3, (byte) 23);
                    }
                    g74.b0 b0Var3 = gVar2.F;
                    g74.b1 b1Var4 = b0Var3 != null ? new g74.b1(b0Var3.B) : null;
                    this.CJ = true;
                    cVar4.getClass();
                    objBX = cVar4.P(str14, str15, context3, b8Var2, bvVar, jzVar, b1Var4, new f52.x(cVar4, this));
                    if (objBX == bVar) {
                        return bVar;
                    }
                }
                f52.bz bzVar = (f52.bz) objBX;
                d27.d dVarM1 = bzVar.M1();
                if (dVarM1 != null) {
                    if (pVar == null) {
                        pVar = pVar2;
                    }
                    f52.g.B(dVarM1, pVar);
                }
                ((p69.g) obj3).invoke(bzVar);
                return b2Var2;
            case 8:
                h9.c6 c6Var5 = (h9.c6) obj2;
                h9.c6 c6Var6 = (h9.c6) obj8;
                try {
                    if (this.CJ) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        h29.bq bqVar = (h29.bq) this.CM;
                        d00.b5 b5Var = (d00.b5) obj9;
                        String str16 = b5Var.B;
                        String str17 = b5Var.C;
                        d00.c8 c8Var = (d00.c8) obj7;
                        d00.bq bqVar2 = (d00.bq) obj4;
                        h29.h hVar = (h29.h) obj5;
                        p69.g gVar3 = (p69.g) obj3;
                        this.CJ = true;
                        try {
                            objBX = bqVar.B(str16, str17, c8Var, bqVar2, hVar, gVar3, this);
                            if (objBX == bVar) {
                                return bVar;
                            }
                        } catch (Throwable th) {
                            th = th;
                            c6Var6.setValue(Boolean.FALSE);
                            ((p69.g) c6Var5.getValue()).invoke(null);
                            throw th;
                        }
                    }
                    if (((Boolean) objBX).booleanValue()) {
                        ((p69.b) ((h9.c6) obj6).getValue()).invoke();
                        break;
                    }
                    c6Var6.setValue(Boolean.FALSE);
                    ((p69.g) c6Var5.getValue()).invoke(null);
                    return b2Var2;
                } catch (Throwable th2) {
                    th = th2;
                }
                break;
            case 9:
                h9.c6 c6Var7 = (h9.c6) obj8;
                h9.cf cfVar = (h9.cf) obj9;
                p51.j.F(obj);
                i99.bt btVar = (i99.bt) this.CM;
                h9.cf cfVar2 = btVar.CW;
                if (!btVar.B7()) {
                    if (cfVar2.N() != cfVar.N()) {
                        if (((Boolean) ((h9.c6) obj6).getValue()).booleanValue()) {
                            m4.dh dhVar = (m4.dh) obj4;
                            ((k1.p) obj7).C(false);
                            if (dhVar != null) {
                                dhVar.FK();
                            }
                        } else if (((j01.c9) c6Var7.getValue()) != null && !this.CJ) {
                            i94.cs.D((h9.c6) obj2, (h9.c6) obj5, (h9.c6) obj3, c6Var7);
                        }
                    }
                    cfVar.P(cfVar2.N());
                }
                return b2Var2;
            case 10:
                m3.cf cfVar3 = (m3.cf) obj9;
                l01.bd bdVar = (l01.bd) obj4;
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var2;
                }
                m3.cf cfVar4 = (m3.cf) this.CM;
                j20.q qVar4 = (j20.q) cfVar4.B;
                cfVar4.B = null;
                if (qVar4 == null || qVar4.B != bdVar) {
                    qVar4 = null;
                }
                j20.q qVar5 = (j20.q) cfVar3.B;
                if (qVar5 == null || p52.b2.BQ((List) obj6, qVar5.B)) {
                    qVar5 = null;
                }
                if (qVar5 != null || (qVar4 != null && qVar4.C)) {
                    if (qVar4 != null) {
                        qVar = qVar4;
                        if (!qVar4.C) {
                            qVar = null;
                        }
                    } else {
                        qVar = null;
                    }
                    cfVar3.B = qVar;
                }
                j20.q qVar6 = qVar4;
                if (qVar4 == null) {
                    qVar6 = null;
                    if (qVar5 != null) {
                        j20.q qVar7 = qVar5;
                        if (bdVar == null) {
                            qVar7 = null;
                        }
                        if (qVar7 != null) {
                            k61.cc ccVar2 = (k61.cc) obj7;
                            qVar6 = new j20.q(bdVar, false, ccVar2.BK(), ccVar2.B3());
                        }
                    }
                    if (qVar6 == null) {
                        return b2Var2;
                    }
                }
                k61.cc ccVar3 = (k61.cc) obj7;
                i79.b4 b4Var = new i79.b4(qVar4, (k61.cp) obj8, qVar5, (byte) 25);
                j03.n nVar = new j03.n((Object) qVar6, (Object) ccVar3, (byte) 11);
                h34.kg kgVar = new h34.kg((Object) qVar6, (Object) ccVar3, obj2, obj5, obj3, (byte) 10);
                j18.hj hjVar = new j18.hj((byte) 15);
                db dbVar = new db((byte) 26);
                this.CJ = true;
                return k61.cj.C(ccVar3, b4Var, nVar, kgVar, hjVar, dbVar, this) == bVar ? bVar : b2Var2;
            case 11:
                p51.j.F(obj);
                if (!this.CJ && !((h43.bv) this.CM).B4().isEmpty()) {
                    bj9 bj9Var = new bj9(obj6, this.CM, obj7, obj8, obj2, obj4, obj5, obj3, (byte) 15);
                    this.CJ = true;
                    if (z9.c0.L((z9.x) obj9, z9.w.CK, bj9Var, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var2;
            case 12:
                qr qrVar = (qr) obj9;
                x3 x3Var = (x3) this.CM;
                p51.j.F(obj);
                if (!this.CJ) {
                    if ((qrVar != ((qr) x3Var.P.getValue())) && (j8VarP = x3Var.P()) != null && x1.P(j8VarP) == null) {
                        ((k61.cc) obj7).B6((String) obj4);
                    }
                    nm.BR(x3Var.B);
                    x3Var.S();
                    x3Var.P.setValue(qrVar);
                    k42.b bVar6 = (k42.b) obj6;
                    boolean z10 = false;
                    if (((rd) obj8) == null && ((Boolean) ((p69.b) obj2).invoke()).booleanValue()) {
                        z10 = true;
                    }
                    this.CJ = true;
                    if (x1.S(x3Var, bVar6, z10, (p69.g) obj5, this) == bVar) {
                        return bVar;
                    }
                }
                wm wmVar = ((m3) obj3).TR;
                if (wmVar.B() == qrVar) {
                    wmVar.C(new wj(qrVar, false));
                }
                return b2Var2;
            case 13:
                m3 m3Var = (m3) obj5;
                String str18 = (String) obj4;
                p69.b bVar7 = (p69.b) obj7;
                j78.l2 l2Var = (j78.l2) obj9;
                x3 x3Var2 = (x3) this.CM;
                p51.j.F(obj);
                if (!this.CJ) {
                    x3Var2.B8 = false;
                    if (l2Var.G != null && ((Boolean) x3Var2.BF.invoke()).booleanValue() && ((Boolean) bVar7.invoke()).booleanValue() && str18.length() <= 30) {
                        ((k61.cc) obj8).B6(str18);
                    }
                    l2Var.G = null;
                    j84.d dVar4 = new j84.d(obj3, obj6, (Object) l2Var, (byte) 20);
                    this.CJ = true;
                    if (h16.b6.D(x3Var2.C, (k42.b) obj2, h0.j9.CH, dVar4, false, null, this, 52) == bVar) {
                        return bVar;
                    }
                }
                if (((Boolean) bVar7.invoke()).booleanValue()) {
                    z8 = false;
                    if (m3Var.TR.B() == null && !m3Var.QF() && !l2Var.D.D()) {
                        z8 = true;
                    }
                } else {
                    z8 = true;
                }
                x3Var2.B8 = z8;
                return b2Var2;
            case 14:
                boolean[] zArr = (boolean[]) this.CM;
                p51.j.F(obj);
                if (this.CJ) {
                    zArr[0] = true;
                    if (!((Boolean) ((p69.b) ((h9.c6) obj8).getValue()).invoke()).booleanValue()) {
                        j78.ds dsVar = (j78.ds) obj9;
                        List list = (List) obj7;
                        arrayListB = dsVar.B(list);
                        dsVar.B = list;
                        dsVar.C = p52.b9.CF;
                        linkedHashMap = (LinkedHashMap) obj5;
                        linkedHashMap2 = (LinkedHashMap) obj3;
                        arrayList = new ArrayList(p52.b3.B5(arrayListB, 10));
                        size = arrayListB.size();
                        i = 0;
                        while (i < size) {
                            Object obj10 = arrayListB.get(i);
                            i++;
                            drVar = (j78.dr) obj10;
                            if (drVar != null) {
                                o80.k.X();
                                return null;
                            }
                            if (drVar instanceof j78.dq) {
                                objB9 = p52.bk.B9(linkedHashMap, ((j78.dq) drVar).B);
                            } else {
                                objB9 = p52.bk.B9(linkedHashMap2, ((j78.dp) drVar).B);
                            }
                            arrayList.add((String) objB9);
                        }
                        if (!arrayList.isEmpty()) {
                            ccVar = (k61.cc) obj4;
                            c6Var = (h9.c6) obj2;
                            it = arrayList.iterator();
                            if (it.hasNext()) {
                                o80.k.K("Empty collection can't be reduced.");
                                return null;
                            }
                            next = it.next();
                            while (it.hasNext()) {
                                next = ((g35.b) ((g35.j) c6Var.getValue())).D(R.string._0_resource_name_obfuscated_res_0x7f142573, (String) next, (String) it.next());
                            }
                            ccVar.B6((String) next);
                        }
                    }
                } else if (((Boolean) ((h9.c6) obj6).getValue()).booleanValue()) {
                    if (zArr[0]) {
                        this.CJ = true;
                        if (p90.b9.V(800L, this) == bVar) {
                            return bVar;
                        }
                    }
                    zArr[0] = true;
                    if (!((Boolean) ((p69.b) ((h9.c6) obj8).getValue()).invoke()).booleanValue()) {
                        j78.ds dsVar2 = (j78.ds) obj9;
                        List list2 = (List) obj7;
                        arrayListB = dsVar2.B(list2);
                        dsVar2.B = list2;
                        dsVar2.C = p52.b9.CF;
                        linkedHashMap = (LinkedHashMap) obj5;
                        linkedHashMap2 = (LinkedHashMap) obj3;
                        arrayList = new ArrayList(p52.b3.B5(arrayListB, 10));
                        size = arrayListB.size();
                        i = 0;
                        while (i < size) {
                            Object obj11 = arrayListB.get(i);
                            i++;
                            drVar = (j78.dr) obj11;
                            if (drVar != null) {
                                o80.k.X();
                                return null;
                            }
                            if (drVar instanceof j78.dq) {
                                objB9 = p52.bk.B9(linkedHashMap, ((j78.dq) drVar).B);
                            } else {
                                objB9 = p52.bk.B9(linkedHashMap2, ((j78.dp) drVar).B);
                            }
                            arrayList.add((String) objB9);
                        }
                        if (!arrayList.isEmpty()) {
                            ccVar = (k61.cc) obj4;
                            c6Var = (h9.c6) obj2;
                            it = arrayList.iterator();
                            if (it.hasNext()) {
                                o80.k.K("Empty collection can't be reduced.");
                                return null;
                            }
                            next = it.next();
                            while (it.hasNext()) {
                                next = ((g35.b) ((g35.j) c6Var.getValue())).D(R.string._0_resource_name_obfuscated_res_0x7f142573, (String) next, (String) it.next());
                            }
                            ccVar.B6((String) next);
                        }
                    }
                }
                return b2Var2;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                b49 b49Var = (b49) obj9;
                p69.b bVar8 = (p69.b) obj5;
                k61.cc ccVar4 = (k61.cc) obj7;
                try {
                    if (this.CJ) {
                        b7Var = (p70.b7) this.CM;
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        b7Var = new p70.b7();
                        j84.dp dpVar = new j84.dp((Object) b7Var, (Object) b49Var, (Object) ccVar4, obj3, (byte) 10);
                        this.CM = b7Var;
                        this.CJ = true;
                        if (p90.b9.C1(800L, dpVar, this) == bVar) {
                            return bVar;
                        }
                    }
                    if (b49Var.B() && !ccVar4.F() && ((m4.dt) obj4).C() && ((l4.c) obj6).B() == 1 && ((int[]) obj8)[0] == ((p70.b5) obj2).CF && (cmVar = (k61.cm) b7Var.CF) != null) {
                        ccVar4.L(cmVar);
                        break;
                    }
                    bVar8.invoke();
                    return b2Var2;
                } catch (Throwable th3) {
                    bVar8.invoke();
                    throw th3;
                }
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    int i100 = b79.C;
                    if (b79.B((bn0) this.CM, (k61.cc) obj9, new c77(obj2, obj5, (String) obj3, (byte) 2), (List) obj7, (p69.g) obj4, (p69.b) obj6, (c61) obj8, new d47.w((p58.f) this, (byte) 15)) == bVar) {
                        return bVar;
                    }
                }
                return b2Var2;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                nf nfVar = (nf) this.CM;
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.cg cgVarBX2 = h9.j.BX(new b83((byte) 23, (h9.c6) obj6, (h9.c6) obj8, (Object) nfVar, obj9, obj2));
                    bj8 bj8Var = new bj8(nfVar, (j85.l) obj9, (h14.h3) obj7, (k61.cc) obj4, (v7) obj5, (p69.b) obj3, (byte) 11);
                    this.CJ = true;
                    if (cgVarBX2.B(bj8Var, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var2;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.cl clVar = ((k58.cr) this.CM).B;
                    k59.s sVar = new k59.s((h9.c6) obj6, (h9.c6) obj8, (k59.hx) obj9, (h9.c6) obj2, (h9.c6) obj5, (h9.c6) obj7, (h9.c6) obj4, (h9.c6) obj3, null);
                    this.CJ = true;
                    if (p93.v.P(clVar, sVar, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var2;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return K(obj);
            default:
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.cg cgVarBX3 = h9.j.BX(new k59.gj((h9.c6) obj6, (byte) 29));
                    d93.bq bqVar3 = new d93.bq((d3.g) this.CM, (h9.c6) obj8, (h9.c6) obj2, (h9.c6) obj5, (h9.c6) obj9, (k87.d2) obj7, (h9.c6) obj4, (h9.c6) obj3);
                    this.CJ = true;
                    if (cgVarBX3.B(bqVar3, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(d68.bm bmVar, d69.g1 g1Var, d71.q qVar, h9.c6 c6Var, h9.dq dqVar, h9.dq dqVar2, Object obj, Object obj2, p69.j jVar) {
        super(2, null);
        this.CH = (byte) 2;
        this.CM = g1Var;
        this.CN = obj;
        this.CP = dqVar;
        this.JX = qVar;
        this.JZ = obj2;
        this.K0 = bmVar;
        this.CK = c6Var;
        this.K1 = jVar;
        this.CL = (h9.c6) dqVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(h29.bq bqVar, d00.b5 b5Var, d00.c8 c8Var, d00.bq bqVar2, h29.h hVar, p69.g gVar, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3) {
        super(2, null);
        this.CH = (byte) 8;
        this.CM = bqVar;
        this.CN = b5Var;
        this.CP = c8Var;
        this.JX = bqVar2;
        this.K0 = hVar;
        this.K1 = gVar;
        this.CK = c6Var;
        this.CL = c6Var2;
        this.JZ = c6Var3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(h43.bv bvVar, z9.x xVar, h9.c6 c6Var, k61.h hVar, h9.c6 c6Var2, h9.c6 c6Var3, LinkedHashMap linkedHashMap, h9.c6 c6Var4, h9.c6 c6Var5) {
        super(2, null);
        this.CH = (byte) 11;
        this.CM = bvVar;
        this.CN = xVar;
        this.CK = c6Var;
        this.CP = hVar;
        this.CL = c6Var2;
        this.JZ = c6Var3;
        this.JX = linkedHashMap;
        this.K0 = c6Var4;
        this.K1 = c6Var5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(h9.c6 c6Var, d3.g gVar, h9.c6 c6Var2, h9.c6 c6Var3, h9.c6 c6Var4, h9.c6 c6Var5, k87.d2 d2Var, h9.c6 c6Var6, h9.c6 c6Var7) {
        super(2, null);
        this.CH = (byte) 20;
        this.CK = c6Var;
        this.CM = gVar;
        this.CL = c6Var2;
        this.JZ = c6Var3;
        this.K0 = c6Var4;
        this.CN = c6Var5;
        this.CP = d2Var;
        this.JX = c6Var6;
        this.K1 = c6Var7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(h9.c6 c6Var, j78.l2 l2Var, m3 m3Var, x3 x3Var, String str, String str2, k42.b bVar, k61.cc ccVar, p69.b bVar2) {
        super(2, null);
        this.CH = (byte) 13;
        this.CM = x3Var;
        this.CN = l2Var;
        this.CP = bVar2;
        this.JX = str;
        this.CL = ccVar;
        this.JZ = bVar;
        this.K0 = m3Var;
        this.K1 = str2;
        this.CK = c6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(h9.c6 c6Var, k51.fb fbVar, p69.g gVar, k51.bk bkVar, l4.c cVar, k61.h hVar, k56.h5 h5Var, k59.fq fqVar, h9.c6 c6Var2) {
        super(2, null);
        this.CH = (byte) 19;
        this.CK = c6Var;
        this.CM = fbVar;
        this.CN = gVar;
        this.CP = bkVar;
        this.JX = cVar;
        this.JZ = hVar;
        this.K0 = h5Var;
        this.K1 = fqVar;
        this.CL = c6Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(nf nfVar, j85.l lVar, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3, h14.h3 h3Var, k61.h hVar, v7 v7Var, p69.b bVar) {
        super(2, null);
        this.CH = (byte) 17;
        this.CM = nfVar;
        this.CN = lVar;
        this.CK = c6Var;
        this.CL = c6Var2;
        this.JZ = c6Var3;
        this.CP = h3Var;
        this.JX = hVar;
        this.K0 = v7Var;
        this.K1 = bVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(k58.cr crVar, h9.c6 c6Var, h9.c6 c6Var2, k59.hx hxVar, h9.c6 c6Var3, h9.c6 c6Var4, h9.c6 c6Var5, h9.c6 c6Var6, h9.c6 c6Var7) {
        super(2, null);
        this.CH = (byte) 18;
        this.CM = crVar;
        this.CK = c6Var;
        this.CL = c6Var2;
        this.CN = hxVar;
        this.JZ = c6Var3;
        this.K0 = c6Var4;
        this.CP = c6Var5;
        this.JX = c6Var6;
        this.K1 = c6Var7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(boolean[] zArr, j78.ds dsVar, List list, k61.h hVar, h9.c6 c6Var, h9.c6 c6Var2, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, h9.c6 c6Var3) {
        super(2, null);
        this.CH = (byte) 14;
        this.CM = zArr;
        this.CN = dsVar;
        this.CP = list;
        this.JX = hVar;
        this.CK = c6Var;
        this.CL = c6Var2;
        this.K0 = linkedHashMap;
        this.K1 = linkedHashMap2;
        this.JZ = c6Var3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(Uri uri, d69.b3 b3Var, p69.b bVar, d71.q qVar, d68.fc fcVar, g12.j jVar, ContentResolver contentResolver, h9.c6 c6Var, h9.c6 c6Var2) {
        super(2, null);
        this.CH = (byte) 1;
        this.CM = uri;
        this.CN = b3Var;
        this.CP = bVar;
        this.JX = qVar;
        this.JZ = fcVar;
        this.K0 = jVar;
        this.K1 = contentResolver;
        this.CK = c6Var;
        this.CL = c6Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(h70.x xVar, g74.b0 b0Var, j63.bb bbVar, g20.b bVar, h9.c6 c6Var, h9.c6 c6Var2, cq2 cq2Var, h9.c6 c6Var3, h9.c6 c6Var4) {
        super(2, null);
        this.CH = (byte) 0;
        this.CM = xVar;
        this.CN = b0Var;
        this.CP = bbVar;
        this.JX = bVar;
        this.CK = c6Var;
        this.CL = c6Var2;
        this.K1 = cq2Var;
        this.JZ = c6Var3;
        this.K0 = c6Var4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(b49 b49Var, k61.cc ccVar, m4.dt dtVar, l4.c cVar, int[] iArr, p70.b5 b5Var, p69.b bVar, m1.bh[] bhVarArr) {
        super(2, null);
        this.CH = (byte) 15;
        this.CN = b49Var;
        this.CP = ccVar;
        this.JX = dtVar;
        this.CK = cVar;
        this.CL = iArr;
        this.JZ = b5Var;
        this.K0 = bVar;
        this.K1 = bhVarArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gb(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, byte b) {
        super(2, null);
        this.CH = b;
        this.CM = obj;
        this.CN = obj2;
        this.CP = obj3;
        this.JX = obj4;
        this.CK = obj5;
        this.CL = obj6;
        this.JZ = obj7;
        this.K0 = obj8;
        this.K1 = obj9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(h34.dx dxVar, j16.x xVar, String str, h9.cg cgVar, j16.w wVar, g12.j jVar, h9.cg cgVar2, h9.c6 c6Var) {
        super(2, null);
        this.CH = (byte) 5;
        this.CN = dxVar;
        this.CP = xVar;
        this.JX = str;
        this.CL = cgVar;
        this.JZ = wVar;
        this.K0 = jVar;
        this.K1 = cgVar2;
        this.CK = c6Var;
    }
}
