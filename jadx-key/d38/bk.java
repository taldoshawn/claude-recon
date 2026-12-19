package d38;

import android.app.Activity;
import android.content.Context;
import com.anthropic.claude.networking.sse.SseStreamException;
import d37.jb;
import d44.hc;
import d54.jt;
import d54.jx;
import d54.lp;
import d54.nh;
import d54.v5;
import d54.vp;
import d98.b14;
import d98.b15;
import d98.b79;
import d98.js;
import d98.ll;
import d98.mm;
import e92.hm;
import h75.k5;
import h75.kz;
import h75.l4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import k59.hx;
import kotlin.KotlinNothingValueException;
import m90.jm;

/* JADX INFO: loaded from: classes.dex */
public final class bk extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public final /* synthetic */ Object CH;
    public Object CJ;
    public Object CK;
    public /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(l4 l4Var, boolean z, String str, k61.cc ccVar, h9.c6 c6Var, h9.c6 c6Var2, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 12;
        this.CJ = l4Var;
        this.CG = z;
        this.CH = str;
        this.CK = ccVar;
        this.CL = c6Var;
        this.CM = c6Var2;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        Object obj2 = this.CM;
        Object obj3 = this.CH;
        switch (b) {
            case 0:
                return new bk(this.CJ, this.CK, this.CL, obj3, obj2, fVar, (byte) 0);
            case 1:
                return new bk((d44.bg) this.CJ, this.CG, (d44.g2) this.CK, (String) obj3, (hc) this.CL, (String) obj2, fVar);
            case 2:
                return new bk((g12.j) this.CJ, (Context) this.CK, (String) obj3, (g53.m) this.CL, (g33.m) obj2, fVar);
            case 3:
                return new bk(this.CL, obj3, obj2, fVar, (byte) 3);
            case 4:
                return new bk(this.CJ, this.CK, this.CL, obj3, obj2, fVar, (byte) 4);
            case 5:
                bk bkVar = new bk((p90.c7) this.CK, (g12.j) this.CL, (g16.m) obj3, this.CG, (g12.b) obj2, fVar);
                bkVar.CJ = obj;
                return bkVar;
            case 6:
                return new bk(this.CJ, this.CK, this.CL, obj3, obj2, fVar, (byte) 6);
            case 7:
                bk bkVar2 = new bk(this.CK, this.CL, obj3, obj2, fVar, (byte) 7);
                bkVar2.CJ = obj;
                return bkVar2;
            case 8:
                return new bk(this.CJ, this.CK, this.CL, obj3, obj2, fVar, (byte) 8);
            case 9:
                bk bkVar3 = new bk(this.CK, this.CL, obj3, obj2, fVar, (byte) 9);
                bkVar3.CJ = obj;
                return bkVar3;
            case 10:
                bk bkVar4 = new bk((String) obj3, (Map) this.CK, (LinkedHashMap) this.CL, (q41.p) obj2, fVar);
                bkVar4.CJ = obj;
                return bkVar4;
            case 11:
                return new bk(this.CJ, this.CK, this.CL, obj3, obj2, fVar, (byte) 11);
            case 12:
                return new bk((l4) this.CJ, this.CG, (String) obj3, (k61.cc) this.CK, (h9.c6) this.CL, (h9.c6) obj2, fVar);
            case 13:
                bk bkVar5 = new bk((i22.c5) this.CL, (i22.n) obj3, (p69.g) this.CJ, (p69.b) obj2, fVar, (byte) 13);
                bkVar5.CK = obj;
                return bkVar5;
            case 14:
                bk bkVar6 = new bk((i22.c5) this.CL, (i22.n) obj3, (p69.g) this.CJ, (p69.b) obj2, fVar, (byte) 14);
                bkVar6.CK = obj;
                return bkVar6;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                bk bkVar7 = new bk(this.CL, obj3, obj2, fVar, (byte) 15);
                bkVar7.CK = obj;
                return bkVar7;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                bk bkVar8 = new bk((j11.cs) obj3, (j11.bm) obj2, fVar);
                bkVar8.CL = obj;
                return bkVar8;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                bk bkVar9 = new bk(this.CK, this.CL, obj3, obj2, fVar, (byte) 17);
                bkVar9.CJ = obj;
                return bkVar9;
            default:
                return new bk(this.CJ, this.CK, this.CL, obj3, obj2, fVar, (byte) 18);
        }
    }

    /* JADX WARN: Code duplicated, block: B:178:0x0595  */
    /* JADX WARN: Code duplicated, block: B:183:0x059e  */
    /* JADX WARN: Code duplicated, block: B:189:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:194:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:244:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0100  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v42, types: [java.lang.AutoCloseable, java.lang.Object, p90.b8] */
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
        p70.b7 b7VarT;
        p70.b2 b2Var;
        j07.c2 c2Var;
        j07.c2 c2Var2;
        q00.d dVar;
        j11.bm bmVar;
        boolean z;
        boolean z8;
        byte b = 5;
        String str = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b44 = 4;
        byte b56 = 8;
        byte b78 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        switch (this.CF) {
            case 0:
                c78.ds dsVar = (c78.ds) this.CM;
                p59.b bVar = p59.b.CF;
                p51.j.F(obj);
                if (!this.CG) {
                    p69.g gVar = (p69.g) this.CJ;
                    this.CG = true;
                    obj = gVar.invoke(this);
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                if (((Boolean) obj).booleanValue()) {
                    c68.b1 b1Var = ((br) this.CK).F;
                    c78.j jVar = ((c78.bj) this.CL).B;
                    String str2 = jVar.B;
                    String str3 = (String) this.CH;
                    String str4 = jVar.C;
                    c78.g1 g1VarG = dsVar != null ? c78.cf.G(dsVar) : null;
                    if (dsVar != null) {
                        List list = c78.cf.B;
                        str = dsVar.L;
                        if (str == null) {
                            str = "unknown";
                        }
                    }
                    b1Var.K(str2, str3, str4, g1VarG, str);
                }
                return p51.b2.B;
            case 1:
                String str5 = (String) this.CH;
                p51.j.F(obj);
                d44.bg bgVar = (d44.bg) this.CJ;
                if (bgVar != null && this.CG) {
                    if (p70.q.H(((d44.g2) this.CK).V(), new p51.k(bgVar, str5 != null ? new k32.c(str5) : null))) {
                        hc hcVar = (hc) this.CL;
                        if (str5 == null) {
                            str5 = (String) this.CM;
                        }
                        hcVar.getClass();
                        hcVar.F.G(new c62.b6((Object) hcVar, (Object) d44.ct.B0(bgVar, str5), (byte) 7));
                    }
                }
                return p51.b2.B;
            case 2:
                p59.b bVar2 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CG) {
                    p90.b4 b4VarC = ((g12.j) this.CJ).C();
                    d48.cl clVar = new d48.cl((Context) this.CK, (String) this.CH, (g53.m) this.CL, (g33.m) this.CM, null);
                    this.CG = true;
                    if (p90.b9.BX(b4VarC, clVar, this) == bVar2) {
                        return bVar2;
                    }
                }
                return p51.b2.B;
            case 3:
                j07.c2 c2Var3 = j07.c2.CLOSED;
                Activity activity = (Activity) this.CL;
                jx jxVar = (jx) this.CH;
                p59.b bVar3 = p59.b.CF;
                if (this.CG) {
                    b2Var = (p70.b2) this.CK;
                    b7VarT = (p70.b7) this.CJ;
                    try {
                        p51.j.F(obj);
                        c2Var2 = (j07.c2) b7VarT.CF;
                        if (c2Var2 != null) {
                            if (c2Var2 == c2Var3 && !b2Var.CF) {
                                c2Var2 = null;
                            }
                            if (c2Var2 != null) {
                                jxVar.B(c2Var2);
                            }
                        }
                        return p51.b2.B;
                    } catch (Throwable th) {
                        th = th;
                        c2Var = (j07.c2) b7VarT.CF;
                        if (c2Var != null) {
                            if (c2Var == c2Var3) {
                                c2Var = null;
                            }
                            if (c2Var != null) {
                                jxVar.B(c2Var);
                            }
                        }
                        throw th;
                    }
                }
                b7VarT = d98.fq.T(obj);
                b2Var = new p70.b2();
                try {
                    c02.k.CW.getClass();
                    p93.d dVarJ = p93.v.J(new b00.f((Object) c02.j.B(activity), (Object) activity, (p58.f) (objArr5 == true ? 1 : 0), b));
                    p98.f fVar = p90.bm.B;
                    c13.p pVarX = p93.v.X(new p93.b5(new lp(p93.v.BB(dVarJ, p96.q.B), h9.j.BX(new d37.r((h9.c6) this.CM, (byte) 18)), jt.CM, (byte) 3), new c72.l(b7VarT, b2Var, objArr4 == true ? 1 : 0, (byte) 4), (byte) 3), new p93.x(new d54.b9((byte) 28), objArr3 == true ? 1 : 0));
                    d37.f fVar2 = new d37.f(jxVar, (byte) 15);
                    this.CJ = b7VarT;
                    this.CK = b2Var;
                    this.CG = true;
                    if (pVarX.B(fVar2, this) == bVar3) {
                        return bVar3;
                    }
                    c2Var2 = (j07.c2) b7VarT.CF;
                    if (c2Var2 != null) {
                        if (c2Var2 == c2Var3) {
                            c2Var2 = null;
                        }
                        if (c2Var2 != null) {
                            jxVar.B(c2Var2);
                        }
                    }
                    return p51.b2.B;
                } catch (Throwable th2) {
                    th = th2;
                    c2Var = (j07.c2) b7VarT.CF;
                    if (c2Var != null) {
                        if (c2Var == c2Var3 && !b2Var.CF) {
                            c2Var = null;
                        }
                        if (c2Var != null) {
                            jxVar.B(c2Var);
                        }
                    }
                    throw th;
                }
            case 4:
                p51.b2 b2Var2 = p51.b2.B;
                p59.b bVar4 = p59.b.CF;
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var2;
                }
                ck ckVar = new ck(((z9.x) this.CJ).D(), (byte) 12);
                d54.d1 d1VarF = g10.b.F(new vp((d44.h4) this.CK, (g74.b1) this.CL, (h9.c6) this.CH, b56));
                jb jbVar = new jb((byte) 2, 3, null);
                d37.f fVar3 = new d37.f((g82.fq) this.CM, (byte) 19);
                this.CG = true;
                Object objB = p94.c.B(fVar3, new p93.p[]{d1VarF, ckVar}, p93.c9.CF, new p93.bq(jbVar, (p58.f) null, (byte) 3), this);
                if (objB != bVar4) {
                    objB = b2Var2;
                }
                return objB == bVar4 ? bVar4 : b2Var2;
            case 5:
                p90.b8 b8Var = (p90.b8) this.CJ;
                p51.j.F(obj);
                g16.m mVar = (g16.m) this.CH;
                p90.c7 c7Var = (p90.c7) this.CK;
                p90.b9.BF(b8Var, null, 0, new d58.x(mVar, c7Var, (p58.f) null), 3);
                g12.j jVar2 = (g12.j) this.CL;
                p90.b4 b4VarC2 = jVar2.C();
                if (c7Var != null) {
                    b4VarC2 = b4VarC2.FJ(1, null);
                }
                p90.b9.BF(b8Var, b4VarC2, 0, new d58.x(c7Var, mVar, (p58.f) null), 2);
                p90.b9.BF(b8Var, jVar2.C(), 0, new nh(mVar, this.CG, (g12.b) this.CM, (p58.f) null), 2);
                return p51.b2.B;
            case 6:
                p59.b bVar5 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CG) {
                    d54.d1 d1VarF2 = g10.b.F(new b15((f60.fj) this.CJ, b56));
                    b70.bp bpVar = new b70.bp((o88.f) this.CK, (p70.b7) this.CL, (ll) this.CH, (HashMap) this.CM, false, (byte) 4);
                    this.CG = true;
                    if (d1VarF2.B(bpVar, this) == bVar5) {
                        return bVar5;
                    }
                }
                return p51.b2.B;
            case 7:
                mm mmVar = (mm) this.CK;
                p90.b8 b8Var2 = (p90.b8) this.CJ;
                p59.b bVar6 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CG) {
                    p90.b9.BF(b8Var2, null, 0, new bg((mm) this.CK, (p69.b) this.CL, (p69.b) this.CH, (k61.c) this.CM, objArr == true ? 1 : 0, b44), 3);
                    d54.d1 d1VarF3 = g10.b.F(new b14(mmVar, (byte) 14));
                    js jsVar = new js(mmVar, (byte) 24);
                    this.CJ = null;
                    this.CG = true;
                    if (d1VarF3.B(jsVar, this) == bVar6) {
                        return bVar6;
                    }
                }
                return p51.b2.B;
            case 8:
                p59.b bVar7 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CG) {
                    k58.bd bdVarB2 = p93.v.B2(g10.b.F((p69.b) this.CJ), 1);
                    b79 b79Var = (b79) this.CK;
                    d54.d1 d1Var = new d54.d1(bdVarB2, b79Var, (byte) 8);
                    b70.bp bpVar2 = new b70.bp(b79Var, (l4.c) this.CL, (k61.h) this.CH, (p69.b) this.CM, (byte) 5);
                    this.CG = true;
                    if (d1Var.B(bpVar2, this) == bVar7) {
                        return bVar7;
                    }
                }
                return p51.b2.B;
            case 9:
                e81.h7 h7Var = (e81.h7) this.CJ;
                p59.b bVar8 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CG) {
                    g80.z zVar = (g80.z) this.CK;
                    List list2 = (List) this.CL;
                    Set set = (Set) this.CH;
                    e81.h2 h2Var = (e81.h2) this.CM;
                    this.CJ = null;
                    this.CG = true;
                    if (e81.fh.N(h7Var, zVar, list2, set, h2Var, false, this, 16) == bVar8) {
                        return bVar8;
                    }
                }
                return p51.b2.B;
            case 10:
                g78.k kVar = (g78.k) this.CJ;
                p59.b bVar9 = p59.b.CF;
                p51.j.F(obj);
                if (this.CG) {
                    return obj;
                }
                String str6 = (String) this.CH;
                Map map = (Map) this.CK;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.CL;
                q41.p pVar = (q41.p) this.CM;
                this.CJ = null;
                this.CG = true;
                i22.bf bfVar = (i22.bf) kVar.B6.getValue();
                i22.m mVar2 = new i22.m(i22.bh.CG, str6);
                for (Map.Entry entry : map.entrySet()) {
                    mVar2.H((String) entry.getKey(), (String) entry.getValue());
                }
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    mVar2.S((String) entry2.getKey(), (String) entry2.getValue());
                }
                mVar2.D("text/plain;charset=UTF-8", "gzip", pVar);
                p80.h hVar = p80.j.CG;
                p80.m mVar3 = p80.m.SECONDS;
                mVar2.G(p80.l.W(45, mVar3));
                mVar2.J(p80.l.W(30, mVar3));
                mVar2.B0 = true;
                Object objB2 = bfVar.B(new i22.bz(q14.c.F, "https://browser-intake-us5-datadoghq.com/").B(mVar2.C()), new g78.l(b78), this);
                return objB2 == bVar9 ? bVar9 : objB2;
            case 11:
                p59.b bVar10 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CG) {
                    p93.cg cgVarBX = h9.j.BX((h75.bh) this.CJ);
                    v5 v5Var = new v5(this.CK, this.CL, this.CH, this.CM, (p58.f) (objArr2 == true ? 1 : 0), (byte) 12);
                    this.CG = true;
                    if (p93.v.P(cgVarBX, v5Var, this) == bVar10) {
                        return bVar10;
                    }
                }
                return p51.b2.B;
            case 12:
                h9.c6 c6Var = (h9.c6) this.CL;
                h9.c6 c6Var2 = (h9.c6) this.CM;
                p51.b2 b2Var3 = p51.b2.B;
                p51.j.F(obj);
                l4 l4Var = (l4) this.CJ;
                if (l4Var != null) {
                    h9.b7 b7Var = kz.B;
                    if (l4Var.equals((l4) c6Var.getValue())) {
                        c6Var2.setValue(Boolean.FALSE);
                    } else if (this.CG) {
                        String str7 = (String) this.CH;
                        if (str7 != null) {
                            ((k61.cc) this.CK).B6(str7);
                        }
                        c6Var.setValue(l4Var);
                        c6Var2.setValue(Boolean.FALSE);
                    } else {
                        c6Var2.setValue(Boolean.TRUE);
                    }
                }
                return b2Var3;
            case 13:
                p92.b0 b0Var = (p92.b0) this.CK;
                p59.b bVar11 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CG) {
                    i22.l lVar = (i22.l) this.CL;
                    i22.k kVar2 = lVar.B;
                    i22.n nVar = (i22.n) this.CH;
                    long j = lVar.C;
                    f62.b8 b8Var3 = new f62.b8((p69.g) this.CJ, lVar, b0Var, (p69.b) this.CM);
                    this.CK = b0Var;
                    this.CG = true;
                    obj = kVar2.N(0, nVar, new g32.g(kVar2, b8Var3, j, null), this);
                    if (obj == bVar11) {
                        return bVar11;
                    }
                }
                d27.g gVar2 = (d27.g) obj;
                if (gVar2 instanceof d27.d) {
                    ((p92.z) b0Var).M(new SseStreamException((d27.d) gVar2));
                }
                return p51.b2.B;
            case 14:
                i29.d dVar2 = (i29.d) this.CL;
                p93.q qVar = (p93.q) this.CK;
                p59.b bVar12 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CG) {
                    p93.p pVarC = ((i22.c5) (((Boolean) dVar2.B.invoke()).booleanValue() ? dVar2.C : dVar2.D).getValue()).C((i22.n) this.CH, (p69.g) this.CJ, (p69.b) this.CM);
                    this.CK = null;
                    this.CG = true;
                    if (p93.v.B4(qVar, pVarC, this) == bVar12) {
                        return bVar12;
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ?? r6 = (p90.b8) this.CK;
                p59.b bVar13 = p59.b.CF;
                try {
                    if (this.CG) {
                        p51.j.F(obj);
                        throw new KotlinNothingValueException();
                    }
                    p51.j.F(obj);
                    hm hmVar = (hm) this.CL;
                    k5 k5Var = new k5((Object) r6, (i36.j) this.CH, (g32.j) this.CM, b);
                    hmVar.CH = k5Var;
                    ArrayList arrayList = (ArrayList) hmVar.CG;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        k5Var.invoke(obj2);
                    }
                    arrayList.clear();
                    d08.bn bnVar = new d08.bn(hmVar, k5Var, (byte) 3);
                    this.CK = null;
                    this.CJ = bnVar;
                    this.CG = true;
                    p90.b9.N(this);
                    return bVar13;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        jm.H(r6, th3);
                        throw th4;
                    }
                }
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p90.b8 b8Var4 = (p90.b8) this.CL;
                p59.b bVar14 = p59.b.CF;
                p51.j.F(obj);
                if (this.CG) {
                    bmVar = (j11.bm) this.CK;
                    dVar = (q00.d) this.CJ;
                } else {
                    dVar = ((j11.cs) this.CH).Z;
                    bmVar = (j11.bm) this.CM;
                    this.CL = b8Var4;
                    this.CJ = dVar;
                    this.CK = bmVar;
                    this.CG = true;
                    if (dVar.B(null, this) == bVar14) {
                        return bVar14;
                    }
                }
                try {
                    bmVar.B();
                    dVar.S(null);
                    try {
                        try {
                            j11.ct ctVar = ((j11.cs) this.CH).D;
                            j11.b bVar15 = (j11.b) ctVar.B;
                            if (!bVar15.B(ctVar.J)) {
                                z8 = bVar15.B(ctVar.K);
                            }
                            if (!z8) {
                                ((j11.cs) this.CH).H.B.N("__Host-ant_trusted_device");
                            } else if ((((j11.cs) this.CH).D.J() != null) && ((j11.cs) this.CH).D.L() == null) {
                                try {
                                    ((j11.cs) this.CH).H.B.N("__Host-ant_trusted_device");
                                } catch (Exception e) {
                                    e = e;
                                    z = true;
                                    String str8 = z ? "Trusted-device cookie drop faulted at store build; the unusable cookie is retained" : "Trusted-device row read faulted at store build; keeping the cookie";
                                    g31.j jVar3 = g31.j.CG;
                                    c48.m mVar4 = g31.l.B;
                                    if (mVar4 != null && mVar4.H(jVar3)) {
                                        mVar4.J(jVar3, "Claude", j7.b.V(str8, " (", c68.p.N(e), ")"));
                                    }
                                    g59.b1.M(g59.b1.B, e, str8, g59.z.CG, null, null, 56);
                                }
                            }
                            break;
                        } catch (Exception e14) {
                            e = e14;
                            z = false;
                        }
                        return p51.b2.B;
                    } catch (CancellationException e97) {
                        throw e97;
                    }
                } catch (Throwable th5) {
                    dVar.S(null);
                    throw th5;
                }
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                k51.bk bkVar = (k51.bk) this.CK;
                h9.c6 c6Var3 = (h9.c6) this.CL;
                p90.b8 b8Var5 = (p90.b8) this.CJ;
                p59.b bVar16 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CG) {
                    p70.b2 b2Var4 = new p70.b2();
                    b2Var4.CF = ((Boolean) ((p69.b) c6Var3.getValue()).invoke()).booleanValue();
                    p70.b7 b7Var2 = new p70.b7();
                    p70.b7 b7Var3 = new p70.b7();
                    p70.b7 b7Var4 = new p70.b7();
                    p70.b5 b5Var = new p70.b5();
                    b5Var.CF = bkVar.C.N();
                    d54.d1 d1VarF4 = g10.b.F(new j93.bt(bkVar, c6Var3, (byte) 11));
                    e32.fb fbVar = new e32.fb(b2Var4, b5Var, b7Var2, b7Var4, (k51.bk) this.CK, b8Var5, b7Var3, (l4.c) this.CH, (h9.c6) this.CM);
                    this.CJ = null;
                    this.CG = true;
                    if (d1VarF4.B(fbVar, this) == bVar16) {
                        return bVar16;
                    }
                }
                return p51.b2.B;
            default:
                p59.b bVar17 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CG) {
                    p70.b7 b7Var5 = new p70.b7();
                    p93.p pVar2 = (p93.p) this.CJ;
                    d54.cw cwVar = new d54.cw(b7Var5, (hx) this.CK, (h9.c6) this.CL, (h9.c6) this.CH, (h9.c6) this.CM);
                    this.CG = true;
                    if (pVar2.B(cwVar, this) == bVar17) {
                        return bVar17;
                    }
                }
                return p51.b2.B;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(d44.bg bgVar, boolean z, d44.g2 g2Var, String str, hc hcVar, String str2, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 1;
        this.CJ = bgVar;
        this.CG = z;
        this.CK = g2Var;
        this.CH = str;
        this.CL = hcVar;
        this.CM = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(p90.c7 c7Var, g12.j jVar, g16.m mVar, boolean z, g12.b bVar, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 5;
        this.CK = c7Var;
        this.CL = jVar;
        this.CH = mVar;
        this.CG = z;
        this.CM = bVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(g12.j jVar, Context context, String str, g53.m mVar, g33.m mVar2, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 2;
        this.CJ = jVar;
        this.CK = context;
        this.CH = str;
        this.CL = mVar;
        this.CM = mVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bk(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CJ = obj;
        this.CK = obj2;
        this.CL = obj3;
        this.CH = obj4;
        this.CM = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(String str, Map map, LinkedHashMap linkedHashMap, q41.p pVar, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 10;
        this.CH = str;
        this.CK = map;
        this.CL = linkedHashMap;
        this.CM = pVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bk(i22.c5 c5Var, i22.n nVar, p69.g gVar, p69.b bVar, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CL = c5Var;
        this.CH = nVar;
        this.CJ = gVar;
        this.CM = bVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bk(Object obj, Object obj2, Object obj3, Object obj4, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CK = obj;
        this.CL = obj2;
        this.CH = obj3;
        this.CM = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(j11.cs csVar, j11.bm bmVar, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 16;
        this.CH = csVar;
        this.CM = bmVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bk(Object obj, Object obj2, Object obj3, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CL = obj;
        this.CH = obj2;
        this.CM = obj3;
    }
}
