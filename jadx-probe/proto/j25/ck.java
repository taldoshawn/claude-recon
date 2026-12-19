package j25;

import android.content.ComponentName;
import android.content.Context;
import d37.hj;
import d54.kh;
import d54.r3;
import h0.jh;
import h34.gf;
import i97.vh;
import j49.g0;
import j49.gd;
import j81.mg;
import j81.nv;
import j81.q3;
import j81.q4;
import j81.q7;
import j83.hv;
import j83.vm;
import j84.b75;
import j84.c21;
import j84.h4;
import java.util.concurrent.CancellationException;
import k51.gk;
import k88.gl;
import k88.km;
import k88.kq;

/* JADX INFO: loaded from: classes6.dex */
public final class ck extends g51.f implements p69.g {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck(c68.b1 b1Var, boolean z, g64.z zVar, p69.b bVar) {
        super(1, null);
        this.CH = (byte) 16;
        this.CK = b1Var;
        this.CJ = z;
        this.CL = zVar;
        this.CM = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:175:0x0382  */
    /* JADX WARN: Code duplicated, block: B:67:0x0145 A[LOOP:1: B:62:0x0133->B:67:0x0145, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [p58.f] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Exception {
        h9.c6 c6Var;
        Object objT;
        p70.b2 b2Var;
        Object objB;
        d25.b8 b8Var;
        String str;
        Object objB4;
        p70.b2 b2Var2;
        Object objBS;
        Object value;
        p70.b7 b7Var;
        Object objB2;
        byte b = this.CH;
        byte b44 = 21;
        byte b56 = 5;
        String str2 = 0;
        j75.m mVar = null;
        str2 = 0;
        str2 = 0;
        str2 = 0;
        boolean z = false;
        p51.b2 b2Var3 = p51.b2.B;
        p59.b bVar = p59.b.CF;
        Object obj2 = this.CM;
        Object obj3 = this.CL;
        boolean z8 = true;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                d9 d9Var = ((cl) this.CK).D;
                this.CJ = true;
                ct ctVar = (ct) d9Var;
                gf gfVar = new gf((byte) 19, ctVar.F, new ch(1, ctVar, null, "", "6b490ecb7a7b", 0, (byte) 3));
                d10.l lVar = ctVar.B;
                String str3 = ctVar.C.F;
                d10.z zVar = new d10.z((String) obj2, (String) obj3);
                i22.c5 c5Var = ((d10.m) lVar).C;
                i22.m mVar2 = new i22.m(i22.bh.CG, "organizations/{organization_uuid}/melange/edit");
                mVar2.N("organization_uuid", str3);
                mVar2.H("Accept", "text/event-stream");
                mVar2.K(zVar, g51.p.B(d10.z.class));
                Object objBX = p90.b9.BX(ctVar.G.C(), new j11.cq((Object) i22.c5.B(c5Var, mVar2.C(), null, 6), (Object) gfVar, (byte) 15), this);
                return objBX == bVar ? bVar : objBX;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var3;
                }
                f7 f7Var = (f7) this.CK;
                i55.m mVar3 = new i55.m((p90.b8) obj3, (p69.b) obj2, (byte) 12);
                this.CJ = true;
                f7Var.getClass();
                return f7Var.PB(mVar3, new vh(f7Var, this, (byte) 11)) == bVar ? bVar : b2Var3;
            case 2:
                p51.j.F(obj);
                if (this.CJ) {
                    c6Var = (h9.c6) this.CK;
                    objT = obj;
                } else {
                    c6Var = (h9.c6) obj2;
                    this.CK = c6Var;
                    this.CJ = true;
                    g64.w wVar = (g64.w) ((g64.k) obj3);
                    wVar.getClass();
                    objT = wVar.T(new g64.t(wVar, this, (byte) 2));
                    if (objT == bVar) {
                        return bVar;
                    }
                }
                c6Var.setValue((g64.b7) objT);
                return b2Var3;
            case 3:
                j34.k kVar = (j34.k) this.CK;
                try {
                    if (this.CJ) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        kVar.P1(null);
                        this.CJ = true;
                        if (kVar.CH.B3(kVar.CG, (q14.n) obj2, this) == bVar) {
                            return bVar;
                        }
                    }
                    kVar.CP.setValue(Boolean.TRUE);
                    kVar.P1(null);
                    return b2Var3;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e14) {
                    String message = e14.getMessage();
                    if (message == null) {
                        message = (String) obj3;
                    }
                    kVar.P1(message);
                    return b2Var3;
                }
            case 4:
                p51.j.F(obj);
                if (this.CJ) {
                    b2Var = (p70.b2) this.CK;
                    objB = obj;
                } else {
                    b2Var = (p70.b2) obj3;
                    j10.d1 d1Var = ((j47.n) obj2).CG;
                    this.CK = b2Var;
                    this.CJ = true;
                    j10.d4 d4Var = (j10.d4) d1Var;
                    objB = d4Var.B(new j10.d2(d4Var, this, (byte) 0));
                    if (objB == bVar) {
                        return bVar;
                    }
                }
                b2Var.CF = ((Boolean) objB).booleanValue();
                return b2Var3;
            case 5:
                p51.j.F(obj);
                if (!this.CJ) {
                    p90.z zVar2 = (p90.z) this.CK;
                    this.CJ = true;
                    if (((p90.b0) zVar2).V(this) == bVar) {
                        return bVar;
                    }
                }
                gd gdVar = (gd) obj3;
                j49.cd cdVarPL = gdVar.PL();
                if (cdVarPL != null && (b8Var = cdVarPL.K0) != null) {
                    if (!b8Var.D || p70.q.H(b8Var.B, gdVar.K8)) {
                        b8Var = null;
                    }
                    if (b8Var != null && (str = b8Var.B) != null) {
                        gdVar.K8 = str;
                        str2 = str;
                    }
                }
                if (str2 == 0) {
                    return b2Var3;
                }
                ((k61.cc) obj2).B6(str2);
                return b2Var3;
            case 6:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var3;
                }
                gd gdVar2 = (gd) this.CK;
                this.CJ = true;
                gdVar2.getClass();
                return gdVar2.P1((String) obj3, (j49.c9) obj2, new h91.cl(gdVar2, this, (byte) 17)) == bVar ? bVar : b2Var3;
            case 7:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var3;
                }
                j73.b4 b4Var = (j73.b4) this.CK;
                j73.h hVar = (j73.h) obj3;
                this.CJ = true;
                j73.s sVar = b4Var.C;
                h9.cj cjVar = b4Var.M;
                j73.z zVar3 = b4Var.B;
                b4Var.T = null;
                if (b4Var.S()) {
                    objB4 = ((j73.b5) cjVar.getValue()).V(hVar, obj2, this);
                    if (objB4 != bVar) {
                        objB4 = b2Var3;
                    }
                } else {
                    zVar3.D();
                    if (b4Var.G.D().LB() || !((Boolean) b4Var.D.invoke()).booleanValue()) {
                        if (hVar.F) {
                            mVar = (j75.m) b4Var.J.invoke();
                        } else if (hVar.G) {
                            mVar = (j75.m) b4Var.K.invoke(Boolean.valueOf((hVar.H || hVar.D) ? false : true));
                        }
                        cjVar.setValue(zVar3);
                        if (mVar == null) {
                            objB4 = zVar3.V(hVar, obj2, this);
                            if (objB4 != bVar) {
                                objB4 = b2Var3;
                            }
                        } else {
                            Object[] objArr = hVar.H || hVar.B == null;
                            if (!hVar.C && (objArr == false || !mVar.B38())) {
                                z8 = false;
                            }
                            objB4 = zVar3.B4(j73.h.B38(hVar, z8, false, false, 125), obj2, mVar, new j47.b6(zVar3, this, b56));
                            if (objB4 != bVar) {
                                objB4 = b2Var3;
                            }
                            if (objB4 != bVar) {
                                objB4 = b2Var3;
                            }
                        }
                    } else {
                        cjVar.setValue(sVar);
                        objB4 = sVar.V(hVar, obj2, this);
                        if (objB4 != bVar) {
                            objB4 = b2Var3;
                        }
                    }
                }
                return objB4 == bVar ? bVar : b2Var3;
            case 8:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                nv nvVar = (nv) this.CK;
                j81.b1 b1Var = (j81.b1) ((j83.s) obj3).T.getValue();
                if (b1Var == null) {
                    b1Var = (j81.b1) obj2;
                }
                this.CJ = true;
                Object objInvoke = nvVar.invoke(b1Var, this);
                return objInvoke == bVar ? bVar : objInvoke;
            case 9:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                q4 q4Var = (q4) ((j08.q) this.CK).D;
                q7 q7Var = ((vm) obj2).CG;
                this.CJ = true;
                mg mgVar = (mg) q4Var;
                mgVar.getClass();
                Object objB3 = mgVar.B((q3) obj3, q7Var, new i82.z(mgVar, this, (byte) 26));
                return objB3 == bVar ? bVar : objB3;
            case 10:
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    if (p90.b9.V(150L, this) == bVar) {
                        return bVar;
                    }
                }
                if (!((z9.x) this.CK).C().B(z9.w.CK)) {
                    return b2Var3;
                }
                ((k61.h) obj2).B6((String) obj3);
                return b2Var3;
            case 11:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var3;
                }
                j83.dg dgVar = (j83.dg) this.CK;
                h29.bv bvVar = dgVar.B;
                d00.b5 b5Var = dgVar.C;
                b75 b75Var = new b75(b44, (h9.c6) obj2, (h4) obj3);
                this.CJ = true;
                bvVar.getClass();
                return bvVar.B(b5Var, b75Var, new f98.j(bvVar, this, (byte) 18)) == bVar ? bVar : b2Var3;
            case 12:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var3;
                }
                hv hvVar = (hv) this.CK;
                c21 c21Var = new c21((jh) obj3, (h9.c6) obj2, z ? (byte) 1 : (byte) 0);
                this.CJ = true;
                Object objB5 = hvVar.B(new g0((byte) 5, 1, null), c21Var, new vh(hvVar, this, (byte) 24));
                if (objB5 != bVar) {
                    objB5 = b2Var3;
                }
                return objB5 == bVar ? bVar : b2Var3;
            case 13:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var3;
                }
                j86.v vVar = ((j86.p) this.CK).M;
                String str4 = ((j86.b4) obj2).F;
                this.CJ = true;
                Object objB6 = vVar.B(new ck((Object) vVar, (Object) str4, obj3, (byte) 14), new j86.r(vVar, this, (byte) 0));
                if (objB6 != bVar) {
                    objB6 = b2Var3;
                }
                return objB6 == bVar ? bVar : b2Var3;
            case 14:
                j86.v vVar2 = (j86.v) this.CK;
                p51.j.F(obj);
                if (!this.CJ) {
                    vVar2.M((String) obj3);
                    l27.q qVarH = vVar2.H();
                    this.CJ = true;
                    Object objBX2 = p90.b9.BX(qVarH.D, new kh((Object) qVarH, (Object) "c", obj2, (byte) 28), this);
                    if (objBX2 != bVar) {
                        objBX2 = b2Var3;
                    }
                    if (objBX2 == bVar) {
                        return bVar;
                    }
                }
                try {
                    vVar2.L(vVar2.G().L("1"), new byte[0]);
                    return b2Var3;
                } catch (CancellationException e97) {
                    throw e97;
                } catch (Throwable unused) {
                    return b2Var3;
                }
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var3;
                }
                k51.f8 f8Var = new k51.f8((gk) this.CK, (k51.fb) obj3, (p69.b) obj2, z ? (byte) 1 : (byte) 0);
                this.CJ = true;
                return p90.b9.C1(1000L, f8Var, this) == bVar ? bVar : b2Var3;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p51.j.F(obj);
                c68.m.H((c68.b1) this.CK, new c70.cv(this.CJ, Boolean.valueOf(((g64.w) ((g64.z) obj3)).W.CF.getValue() != null), Boolean.valueOf(((p69.b) obj2) != null)));
                return b2Var3;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p51.j.F(obj);
                if (this.CJ) {
                    b2Var2 = (p70.b2) this.CK;
                    objBS = obj;
                } else {
                    b2Var2 = (p70.b2) obj3;
                    this.CK = b2Var2;
                    this.CJ = true;
                    objBS = ((h43.bj) obj2).BS(this);
                    if (objBS == bVar) {
                        return bVar;
                    }
                }
                b2Var2.CF = ((Boolean) objBS).booleanValue();
                return b2Var3;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                k84.d dVar = (k84.d) this.CK;
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                p90.b4 b4VarC = dVar.F.C();
                k73.j jVar = new k73.j((Object) dVar, obj3, obj2, (byte) 7);
                this.CJ = true;
                Object objBX3 = p90.b9.BX(b4VarC, new b72.bg(jVar, str2, b56), this);
                return objBX3 == bVar ? bVar : objBX3;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                h9.cf cfVar = (h9.cf) obj3;
                p51.j.F(obj);
                if (this.CJ) {
                    h9.cf cfVar2 = (h9.cf) obj2;
                    cfVar2.P((cfVar2.N() + 1) % ((k87.f) this.CK).L.size());
                    d37.b5.X(-1, cfVar);
                } else {
                    h9.cf cfVar3 = (h9.cf) obj2;
                    cfVar3.P((cfVar3.N() + 1) % ((k87.f) this.CK).L.size());
                    d37.b5.X(-1, cfVar);
                }
                while (cfVar.N() > 0) {
                    long j = k87.bw.T;
                    this.CJ = true;
                    if (p90.b9.W(j, this) == bVar) {
                        return bVar;
                    }
                    h9.cf cfVar4 = (h9.cf) obj2;
                    cfVar4.P((cfVar4.N() + 1) % ((k87.f) this.CK).L.size());
                    d37.b5.X(-1, cfVar);
                }
                return b2Var3;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var3;
                }
                p69.j jVar2 = (p69.j) this.CK;
                gl glVar = kq.D;
                u6.m mVarC = new u6.c6((Context) obj3).C(((km) obj2).C);
                this.CJ = true;
                return jVar2.invoke(mVarC, this) == bVar ? bVar : b2Var3;
            case 21:
                p70.b2 b2Var4 = (p70.b2) obj3;
                k92.c cVar = (k92.c) this.CK;
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var3;
                }
                r3 r3Var = cVar.G;
                boolean zM = k88.c4.M((Context) r3Var.CG, (ComponentName) r3Var.CH);
                boolean zBooleanValue = ((Boolean) ((p69.b) obj2).invoke()).booleanValue();
                b2Var4.CF = zBooleanValue;
                if (zM || zBooleanValue) {
                    p93.d1 d1Var2 = cVar.C.B;
                    do {
                        value = d1Var2.getValue();
                    } while (!d37.b5.B4((Number) value, 1, d1Var2, value));
                }
                if (!zM) {
                    return b2Var3;
                }
                k92.k kVar2 = new k92.k();
                Context context = cVar.B;
                this.CJ = true;
                return u6.b6.BG(kVar2, context, this) == bVar ? bVar : b2Var3;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                l02.cz czVar = (l02.cz) this.CK;
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var3;
                }
                l02.cw cwVarJ = czVar.J();
                if ((cwVarJ != null ? cwVarJ.JZ : false) || czVar.G != null || !p70.q.H(czVar.H(), (String) obj3) || ((Boolean) czVar.K.invoke()).booleanValue()) {
                    return b2Var3;
                }
                l02.dl dlVar = (l02.dl) obj2;
                this.CJ = true;
                return dlVar.Z(l02.cq.ListFloor, czVar, "to the list floor on a pick", new k01.t(dlVar, this, (byte) 9)) == bVar ? bVar : b2Var3;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                l21.b4 b4Var2 = (l21.b4) this.CK;
                this.CJ = true;
                Object objS = b4Var2.S((l21.n) obj3, (p69.b) obj2, new j97.bd(b4Var2, this, (byte) 23));
                return objS == bVar ? bVar : objS;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    b7Var = (p70.b7) this.CK;
                    objB2 = obj;
                } else {
                    b7Var = (p70.b7) obj3;
                    com.anthropic.voice.internal.readaloud.h hVar2 = (com.anthropic.voice.internal.readaloud.h) obj2;
                    this.CK = b7Var;
                    this.CJ = true;
                    hVar2.getClass();
                    objB2 = hVar2.B2(true, new hj(hVar2, this, b44));
                    if (objB2 == bVar) {
                        return bVar;
                    }
                }
                b7Var.CF = objB2;
                return b2Var3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ck(Object obj, Object obj2, Object obj3, byte b) {
        super(1, null);
        this.CH = b;
        this.CK = obj;
        this.CL = obj2;
        this.CM = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ck(Object obj, Object obj2, String str, byte b) {
        super(1, null);
        this.CH = b;
        this.CK = obj;
        this.CM = obj2;
        this.CL = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ck(Object obj, Object obj2, byte b) {
        super(1, null);
        this.CH = b;
        this.CL = obj;
        this.CM = obj2;
    }
}
