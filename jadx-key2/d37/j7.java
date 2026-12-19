package d37;

import android.content.Context;
import android.os.Process;
import com.anthropic.claude.code.remote.notification.CCRPermissionActionWorker;
import d54.lp;
import d89.lg;
import d89.mg;
import d89.mk;
import d98.bb8;
import d98.bh9;
import d98.bv6;
import d98.m1;
import d98.w1;
import e89.qp;
import e92.lf;
import f16.bc8;
import f16.dc2;
import f16.df1;
import f16.rp;
import f16.z6;
import f16.zg;
import f33.wk;
import j18.w4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class j7 extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ;
    public boolean CK;
    public final /* synthetic */ Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j7(boolean z, Object obj, byte b) {
        super(2, null);
        this.CJ = b;
        this.CK = z;
        this.CL = obj;
    }

    /* JADX WARN: Code duplicated, block: B:140:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:169:0x04ca A[PHI: r15
      0x04ca: PHI (r15v9 java.lang.Object) = (r15v0 java.lang.Object), (r15v11 java.lang.Object) binds: [B:166:0x04b0, B:168:0x04c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:171:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:173:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:176:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:178:0x0505  */
    /* JADX WARN: Code duplicated, block: B:179:0x0507  */
    /* JADX WARN: Code duplicated, block: B:181:0x050b  */
    /* JADX WARN: Code duplicated, block: B:182:0x050f  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        long j;
        int i;
        f04.f8 f8Var;
        f04.cb cbVar;
        boolean z;
        Object lVar;
        byte b = 26;
        byte b44 = 17;
        byte b56 = 12;
        byte b78 = 19;
        byte b88 = 29;
        byte b100 = 4;
        byte b101 = 3;
        byte b102 = 1;
        byte b103 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        byte b104 = 2;
        byte b105 = 9;
        switch (this.CJ) {
            case 0:
                p93.p pVar = (p93.p) this.CH;
                p59.b bVar = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    j9 j9Var = (j9) this.CL;
                    c72.c6 c6Var = j9Var.D;
                    String strD = j9Var.H.B().D();
                    this.CH = null;
                    this.CK = true;
                    if (b4.b.W(c6Var, strD, pVar, this) == bVar) {
                        return bVar;
                    }
                }
                return p51.b2.B;
            case 1:
                Boolean bool = (Boolean) this.CH;
                p59.b bVar2 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK || bool == null) {
                    return p51.b2.B;
                }
                d39.bh bhVar = (d39.bh) this.CL;
                i23.b2 b2Var = bhVar.B;
                String str = bhVar.D.F;
                i23.v vVar = bhVar.Q;
                this.CH = null;
                this.CK = true;
                b2Var.K(str, vVar, new h91.dv(b2Var, this, b56));
                return bVar2;
            case 2:
                d50.bw bwVar = (d50.bw) this.CL;
                p90.b8 b8Var = (p90.b8) this.CH;
                p59.b bVar3 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    p90.b9.BF(b8Var, null, 4, new d50.bv(bwVar, objArr == true ? 1 : 0), 1);
                    l45.z zVar = bwVar.D;
                    this.CH = null;
                    this.CK = true;
                    if (zVar.F(this) == bVar3) {
                        return bVar3;
                    }
                }
                return p51.b2.B;
            case 3:
                p90.b8 b8Var2 = (p90.b8) this.CH;
                p59.b bVar4 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    d34.x xVar = ((d56.x) this.CL).JZ;
                    this.CH = b8Var2;
                    this.CK = true;
                    obj = ((d34.z) xVar).B(this);
                    if (obj == bVar4) {
                        return bVar4;
                    }
                }
                d27.g gVar = (d27.g) obj;
                d56.x xVar2 = (d56.x) this.CL;
                if (gVar == null) {
                    o80.k.X();
                    return null;
                }
                boolean z8 = gVar instanceof d27.f;
                if (z8) {
                    xVar2.K5.setValue(i13.t.B1((Map) ((d27.f) gVar).CG));
                }
                if (!z8) {
                    d27.d dVar = (d27.d) gVar;
                    g31.j jVar = g31.j.CG;
                    c48.m mVar = g31.l.B;
                    if (mVar != null && mVar.H(jVar)) {
                        mVar.J(jVar, "Claude", "GET supported_regions failed; the country picker lists every country: ".concat(d27.n.B(dVar)));
                    }
                }
                return p51.b2.B;
            case 4:
                d64.dz dzVar = (d64.dz) this.CL;
                p90.b8 b8Var3 = (p90.b8) this.CH;
                p59.b bVar5 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    p90.b9.BF(b8Var3, null, 0, new h4(dzVar, b88), 3);
                    p93.cg cgVarBX = h9.j.BX(new d64.dx(dzVar, objArr2 == true ? 1 : 0));
                    b70.b5 b5Var = new b70.b5(2, (d64.dz) this.CL, null, "", "085304f389e3", 0, (byte) 22);
                    this.CH = null;
                    this.CK = true;
                    if (p93.v.P(cgVarBX, b5Var, this) == bVar5) {
                        return bVar5;
                    }
                }
                return p51.b2.B;
            case 5:
                d70.c1 c1Var = (d70.c1) this.CL;
                t5.b bVar6 = (t5.b) this.CH;
                p51.j.F(obj);
                if (this.CK) {
                    t5.d dVar2 = d70.c1.Q;
                    g48.h hVar = c1Var.C;
                    bVar6.J(dVar2, new Integer(Process.myPid()));
                    b5.Z(c1Var.F.D(), bVar6, d70.c1.R);
                } else {
                    bVar6.H(d70.c1.R);
                }
                return p51.b2.B;
            case 6:
                h9.cq cqVar = (h9.cq) this.CH;
                p59.b bVar7 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    cqVar.setValue(Boolean.FALSE);
                    k65.w wVar = (k65.w) this.CL;
                    if (wVar.BG || wVar.B9) {
                        j = d71.k9.G;
                    } else {
                        j = wVar.N() ? d71.k9.F : d71.k9.D;
                    }
                    this.CH = cqVar;
                    this.CK = true;
                    if (p90.b9.W(j, this) == bVar7) {
                        return bVar7;
                    }
                }
                cqVar.setValue(Boolean.TRUE);
                return p51.b2.B;
            case 7:
                String str2 = (String) this.CH;
                p59.b bVar8 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                p90.cr crVar = p90.cr.CG;
                d77.fr frVar = new d77.fr((i22.b6) this.CL, str2, (byte) 11);
                this.CH = null;
                this.CK = true;
                Object objBX = p90.b9.BX(crVar, frVar, this);
                return objBX == bVar8 ? bVar8 : objBX;
            case 8:
                l10.d dVar3 = (l10.d) this.CH;
                p59.b bVar9 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                i55.m mVar2 = ((j19.c) this.CL).F;
                j19.b bVar10 = new j19.b(dVar3.B, dVar3.C, dVar3.D, dVar3.F, dVar3.G);
                this.CH = null;
                this.CK = true;
                Object objInvoke = mVar2.invoke(bVar10, this);
                return objInvoke == bVar9 ? bVar9 : objInvoke;
            case 9:
                p51.b2 b2Var2 = p51.b2.B;
                bh9 bh9Var = (bh9) this.CL;
                lg lgVar = (lg) this.CH;
                Object obj2 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    i = 2;
                    if (!((Boolean) obj).booleanValue()) {
                        i = 4;
                        if (((f60.db) bh9Var.X.invoke()).J().B()) {
                            i = 3;
                        }
                    }
                    c68.m.H(bh9Var.F, new c70.d(i, ((d92.br) lgVar).BV().C, (byte) 27));
                    obj2 = b2Var2;
                    if (i != 4) {
                        f8Var = bh9Var.CC;
                        if (f8Var instanceof f04.cb) {
                            cbVar = (f04.cb) f8Var;
                        } else {
                            cbVar = null;
                        }
                        if (cbVar != null) {
                            cbVar.S(false);
                        }
                    } else {
                        bh9Var.CJ.setValue(Boolean.TRUE);
                        bh9Var.S(((d92.br) lgVar).R());
                        bh9Var.F(mk.ENDED_BY_APP, false);
                    }
                } else {
                    i33.b5 b5Var2 = new i33.b5(g10.b.F(new d89.hp(lgVar, b101)), (byte) 17);
                    this.CH = lgVar;
                    this.CK = true;
                    obj = p93.v.B6(b5Var2, this);
                    if (obj != obj2) {
                        i = 2;
                        if (!((Boolean) obj).booleanValue()) {
                            i = 4;
                            if (((f60.db) bh9Var.X.invoke()).J().B()) {
                                i = 3;
                            }
                        }
                        c68.m.H(bh9Var.F, new c70.d(i, ((d92.br) lgVar).BV().C, (byte) 27));
                        obj2 = b2Var2;
                        if (i != 4) {
                            f8Var = bh9Var.CC;
                            if (f8Var instanceof f04.cb) {
                                cbVar = null;
                            } else {
                                cbVar = (f04.cb) f8Var;
                            }
                            if (cbVar != null) {
                                cbVar.S(false);
                            }
                        } else {
                            bh9Var.CJ.setValue(Boolean.TRUE);
                            bh9Var.S(((d92.br) lgVar).R());
                            bh9Var.F(mk.ENDED_BY_APP, false);
                        }
                    }
                }
                return obj2;
            case 10:
                bv6 bv6Var = (bv6) this.CL;
                f60.d2 d2Var = (f60.d2) this.CH;
                p59.b bVar11 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    bv6Var.S(new d93.l(d2Var, b78));
                    p93.p pVarB0 = p93.v.B0(new hx(bv6Var.CJ, b105));
                    j8 j8Var = new j8((Object) d2Var, (p58.f) (objArr3 == true ? 1 : 0), b100);
                    this.CH = null;
                    this.CK = true;
                    if (p93.v.P(pVarB0, j8Var, this) == bVar11) {
                        return bVar11;
                    }
                }
                return p51.b2.B;
            case 11:
                h9.cq cqVar2 = (h9.cq) this.CH;
                p59.b bVar12 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    d54.d1 d1VarF = g10.b.F(new e00.g6((e38.bf) this.CL, b44));
                    bb8 bb8Var = new bb8((Object) cqVar2, (byte) 13);
                    this.CH = null;
                    this.CK = true;
                    if (p93.v.P(d1VarF, bb8Var, this) == bVar12) {
                        return bVar12;
                    }
                }
                return p51.b2.B;
            case 12:
                e63.b1 b1Var = (e63.b1) this.CL;
                p90.b8 b8Var4 = (p90.b8) this.CH;
                p59.b bVar13 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    p93.cg cgVarBX2 = h9.j.BX(new e38.bx(b1Var, b));
                    p90.b9.BF(b8Var4, null, 0, new e52.f4(cgVarBX2, b1Var, b56), 3);
                    lp lpVar = new lp(p93.v.B0(new mg(h9.j.BX(b1Var.C), b1Var, new p70.b7(), new p70.b7(), (byte) 1)), cgVarBX2, e63.b0.CM, b101);
                    d06.w wVar2 = new d06.w(b1Var);
                    this.CH = null;
                    this.CK = true;
                    if (p93.v.P(lpVar, wVar2, this) == bVar13) {
                        return bVar13;
                    }
                }
                return p51.b2.B;
            case 13:
                p51.b2 b2Var3 = p51.b2.B;
                d89.fb fbVar = (d89.fb) this.CL;
                e77.b2 b2Var4 = (e77.b2) this.CH;
                p59.b bVar14 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    if (b2Var4 == null) {
                        return b2Var3;
                    }
                    long j30 = e77.b4.B;
                    bb8 bb8Var2 = new bb8((Object) fbVar, (byte) 28);
                    this.CH = b2Var4;
                    this.CK = true;
                    obj = p90.b9.C2(j30, bb8Var2, this);
                    if (obj == bVar14) {
                        return bVar14;
                    }
                }
                p51.k kVar = (p51.k) obj;
                if (kVar != null) {
                    boolean zBooleanValue = ((Boolean) kVar.CF).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) kVar.CG).booleanValue();
                    if (zBooleanValue) {
                        z = zBooleanValue2;
                    }
                }
                ((h9.cj) fbVar.CL).setValue(null);
                fbVar.JX = b2Var4.B;
                if (z && ((Boolean) ((e58.cr) fbVar.CH).invoke(b2Var4.C, b2Var4.D)).booleanValue()) {
                    return b2Var3;
                }
                fbVar.JX = null;
                fbVar.CB(new p51.k(b2Var4.B, e89.jk.CK));
                return b2Var3;
            case 14:
                e77.ct ctVar = (e77.ct) this.CL;
                p90.b8 b8Var5 = (p90.b8) this.CH;
                p59.b bVar15 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    o80.k.N();
                    return null;
                }
                ctVar.Q = b8Var5;
                ctVar.B();
                ctVar.H();
                this.CH = null;
                this.CK = true;
                p90.b9.N(this);
                return bVar15;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                c79.ct ctVar2 = (c79.ct) this.CH;
                p59.b bVar16 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                d28.z zVar2 = new d28.z(ctVar2.B, ctVar2.C, ctVar2.F, ctVar2.D);
                e86.cg cgVar = (e86.cg) this.CL;
                d28.t tVar = cgVar.D;
                String str3 = cgVar.C;
                String str4 = cgVar.B;
                this.CH = null;
                this.CK = true;
                i22.k kVar2 = ((d28.v) tVar).B;
                i22.m mVar3 = new i22.m(i22.bh.CG, "organizations/{organization}/chat_snapshots/{snapshot}/report");
                mVar3.N("organization", str3);
                mVar3.N("snapshot", str4);
                mVar3.K(zVar2, g51.p.B(d28.z.class));
                mVar3.R = true;
                Object objC = kVar2.C(mVar3.C(), q13.cm.C, this);
                return objC == bVar16 ? bVar16 : objC;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p51.q qVar = (p51.q) this.CH;
                p59.b bVar17 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    String str5 = (String) qVar.CF;
                    e87.b0 b0Var = (e87.b0) this.CL;
                    this.CH = null;
                    this.CK = true;
                    if (b0Var.M(str5, new m1(b0Var, this, b88)) == bVar17) {
                        return bVar17;
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                e90.bk bkVar = (e90.bk) this.CL;
                p90.b8 b8Var6 = (p90.b8) this.CH;
                p59.b bVar18 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    p90.b9.BF(b8Var6, null, 0, new e90.bj(bkVar, b103), 3);
                    d54.d1 d1VarF2 = g10.b.F(new e90.bf(bkVar, b102));
                    e90.bj bjVar = new e90.bj(bkVar, b102);
                    this.CH = null;
                    this.CK = true;
                    if (p93.v.P(d1VarF2, bjVar, this) == bVar18) {
                        return bVar18;
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                f04.bs bsVar = (f04.bs) this.CL;
                lg lgVar2 = (lg) this.CH;
                p59.b bVar19 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    if (bsVar.H() != null) {
                        bsVar.J.X();
                    }
                    bsVar.P.setValue(lgVar2);
                    bsVar.Z = true;
                    d38.l lVar2 = new d38.l(bsVar, lgVar2, b78);
                    this.CH = null;
                    this.CK = true;
                    if (p90.b9.T(lVar2, this) == bVar19) {
                        return bVar19;
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p90.b8 b8Var7 = (p90.b8) this.CH;
                p59.b bVar20 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    f15.dz dzVar2 = (f15.dz) this.CL;
                    this.CH = null;
                    this.CK = true;
                    if (dzVar2.invoke(b8Var7, this) == bVar20) {
                        return bVar20;
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                k42.t tVar2 = (k42.t) this.CH;
                p59.b bVar21 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    p92.k kVar3 = ((w1) ((qp) this.CL)).C;
                    this.CH = null;
                    this.CK = true;
                    if (kVar3.N(tVar2, this) == bVar21) {
                        return bVar21;
                    }
                }
                return p51.b2.B;
            case 21:
                k42.t tVar3 = (k42.t) this.CH;
                p59.b bVar22 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    f04.cx cxVar = (f04.cx) this.CL;
                    this.CH = null;
                    this.CK = true;
                    if (cxVar.B(tVar3, new lf(cxVar, this, (byte) 22)) == bVar22) {
                        return bVar22;
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                bc8 bc8Var = (bc8) this.CH;
                p59.b bVar23 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                f34.j1 j1Var = (f34.j1) this.CL;
                w4 w4Var = w4.CF;
                this.CH = null;
                this.CK = true;
                Object objC2 = j1Var.C(bc8Var, w4Var, this);
                return objC2 == bVar23 ? bVar23 : objC2;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                p69.g gVar2 = (p69.g) this.CH;
                p59.b bVar24 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                f34.d0 d0Var = (f34.d0) this.CL;
                c26.b5 b5Var3 = new c26.b5((byte) 13);
                this.CH = null;
                this.CK = true;
                j11.b0 b0Var2 = d0Var.M;
                Object objInvoke2 = b0Var2 == null ? gVar2.invoke(this) : b0Var2.B(new rp(new p70.b2(), b5Var3, gVar2), this);
                return objInvoke2 == bVar24 ? bVar24 : objInvoke2;
            case 24:
                df1 df1Var = (df1) this.CL;
                p90.b8 b8Var8 = (p90.b8) this.CH;
                p59.b bVar25 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    ArrayList arrayListCZ = p52.b2.CZ(p52.v.S(p90.b9.M(b8Var8, null, 0, new dc2(df1Var, (byte) 14), 3)), p52.t.C0(new p90.bd[]{p90.b9.M(b8Var8, null, 0, new dc2(df1Var, (byte) 8), 3), p90.b9.M(b8Var8, null, 0, new dc2(df1Var, b105), 3), df1Var.PD() == wk.CG ? p90.b9.M(b8Var8, null, 0, new dc2(df1Var, (byte) 10), 3) : null}));
                    this.CH = null;
                    this.CK = true;
                    obj = l58.b.D(arrayListCZ, this);
                    if (obj == bVar25) {
                        return bVar25;
                    }
                }
                Iterable iterable = (Iterable) obj;
                boolean z10 = true;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (!((Boolean) it.next()).booleanValue()) {
                            z10 = false;
                        }
                    }
                }
                return Boolean.valueOf(z10);
            case 25:
                f17.b bVar26 = (f17.b) this.CL;
                p90.b8 b8Var9 = (p90.b8) this.CH;
                p59.b bVar27 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    k58.bd bdVarB2 = p93.v.B2(p93.v.B0(new p93.b5(new i33.b5(h9.j.BX(new zg(bVar26, b104)), (byte) 17), new z6(bVar26, b102), b101)), 1);
                    e71.cm cmVar = new e71.cm(bVar26, b8Var9, b78);
                    this.CH = null;
                    this.CK = true;
                    if (bdVarB2.B(cmVar, this) == bVar27) {
                        return bVar27;
                    }
                }
                return p51.b2.B;
            case 26:
                p51.j.F(obj);
                if (this.CK) {
                    try {
                        ((k1.b2) this.CL).B(7);
                        break;
                    } catch (Throwable unused) {
                    }
                }
                return p51.b2.B;
            case 27:
                CCRPermissionActionWorker cCRPermissionActionWorker = (CCRPermissionActionWorker) this.CL;
                p90.b8 b8Var10 = (p90.b8) this.CH;
                p59.b bVar28 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    p80.h hVar2 = p80.j.CG;
                    long jW = p80.l.W(500, p80.m.MILLISECONDS);
                    this.CH = b8Var10;
                    this.CK = true;
                    if (p90.b9.W(jW, this) == bVar28) {
                        return bVar28;
                    }
                }
                try {
                    HashMap map = g42.bj.B;
                    Context context = cCRPermissionActionWorker.CF;
                    f24.l lVar3 = cCRPermissionActionWorker.CM;
                    String str6 = lVar3.F;
                    String str7 = lVar3.B;
                    String str8 = lVar3.C;
                    Object obj3 = g42.bd.B;
                    lVar = (g42.br) g42.bd.B8(new g41.d(context, str6, str7, str8));
                    break;
                } catch (Throwable th) {
                    lVar = new p51.l(th);
                }
                if (lVar instanceof p51.l) {
                    lVar = null;
                }
                g42.br brVar = (g42.br) lVar;
                if (brVar != null) {
                    j82.g.BW(cCRPermissionActionWorker.CP, brVar.B, brVar.C);
                }
                return p51.b2.B;
            case 28:
                p51.k kVar4 = (p51.k) this.CH;
                p59.b bVar29 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CK) {
                    String str9 = (String) kVar4.CF;
                    f33.c cVar = (f33.c) this.CL;
                    this.CH = null;
                    this.CK = true;
                    cVar.getClass();
                    if (cVar.C(str9, new e81.cz(cVar, this, (byte) 15)) == bVar29) {
                        return bVar29;
                    }
                }
                return p51.b2.B;
            default:
                String str10 = (String) this.CH;
                p59.b bVar30 = p59.b.CF;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                f33.bv bvVar = (f33.bv) this.CL;
                this.CH = null;
                this.CK = true;
                bvVar.getClass();
                Object objF = bvVar.F(str10, 50, new f19.c3(bvVar, this, b));
                return objF == bVar30 ? bVar30 : objF;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j7(Object obj, byte b) {
        super(2, null);
        this.CJ = b;
        this.CL = obj;
    }
}
