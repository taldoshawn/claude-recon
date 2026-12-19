package d37;

import android.content.Context;
import android.net.Uri;
import c61.br0;
import c70.sm;
import com.anthropic.claude.core.telemetry.SilentException;
import com.anthropic.claude.madewidget.ui.WidgetShareActivity;
import d89.l9;
import d98.b79;
import d98.b97;
import d98.dh2;
import d98.mm;
import f16.p6;
import f16.rh;
import f16.tx;
import f33.d01;
import f33.d03;
import f33.d04;
import f33.d06;
import f34.nj;
import f36.w8;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final class k5 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public Object CK;
    public Object CL;
    public Object CM;
    public Object CN;
    public Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(f33.jf jfVar, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3, k73.d6 d6Var, p69.g gVar, p90.b8 b8Var, boolean z) {
        super(2, null);
        this.CH = (byte) 15;
        this.CJ = z;
        this.CK = d6Var;
        this.CL = c6Var;
        this.CM = b8Var;
        this.CN = c6Var2;
        this.CP = gVar;
        this.JX = jfVar;
        this.JZ = c6Var3;
    }

    private final Object K(Object obj) {
        h88.d3 d3Var = (h88.d3) this.CM;
        h84.b0 b0Var = (h84.b0) this.CP;
        p51.j.F(obj);
        if (!this.CJ) {
            h88.dn dnVar = (h88.dn) this.CK;
            h88.bv bvVar = (h88.bv) this.CL;
            this.CJ = true;
            obj = ((h92.c1) dnVar).V(bvVar, d3Var, true, this);
            p59.b bVar = p59.b.CF;
            if (obj == bVar) {
                return bVar;
            }
        }
        if (((Boolean) obj).booleanValue()) {
            h84.v vVar = (h84.v) b0Var;
            if (((h88.d2) this.CN).C(vVar.B, d3Var.H)) {
                ((h9.c6) this.JZ).setValue(vVar.B);
            } else {
                ((k54.t) this.JX).C(vVar.B);
            }
        }
        return p51.b2.B;
    }

    private final Object L(Object obj) {
        h93.b6 b6Var;
        String str = (String) this.CM;
        h93.cg cgVar = (h93.cg) this.CL;
        try {
            if (this.CJ) {
                b6Var = (h93.b6) this.CK;
                p51.j.F(obj);
            } else {
                p51.j.F(obj);
                b6Var = h93.b6.CJ;
                c79.c cVar = cgVar.F;
                String str2 = (String) this.CN;
                c79.ct ctVar = new c79.ct(124, ((c79.cv) this.CP).name(), (String) this.JX, null, null);
                this.CK = b6Var;
                this.CJ = true;
                obj = ((c79.d) cVar).C(str, str2, ctVar, this);
                p59.b bVar = p59.b.CF;
                if (obj == bVar) {
                    return bVar;
                }
            }
            d27.d dVar = obj instanceof d27.d ? (d27.d) obj : null;
            if (dVar == null) {
                b6Var = h93.b6.CG;
            } else {
                p76.n nVar = new p76.n(400, 499, 1);
                Integer numD = d27.n.D(dVar);
                if (numD != null && nVar.J(numD.intValue())) {
                    b6Var = h93.b6.CH;
                }
            }
            if (dVar == null) {
                j77.z.BS(cgVar.G.F(), (String) this.JZ, false, 12);
            }
            cgVar.N.put(new k32.c2(str), b6Var);
            return p51.b2.B;
        } catch (Throwable th) {
            cgVar.N.put(new k32.c2(str), b6Var);
            throw th;
        }
    }

    private final Object M(Object obj) {
        WidgetShareActivity widgetShareActivity;
        String str;
        List listT;
        String str2;
        try {
            if (this.CJ) {
                str2 = (String) this.CN;
                listT = (List) this.CM;
                str = (String) this.CL;
                widgetShareActivity = (WidgetShareActivity) this.CK;
                try {
                    p51.j.F(obj);
                } catch (Exception e) {
                    e = e;
                    f04.dp.C8(listT, g59.z.CG, h0.ct.T(str2, " (", i3.b.B4(e), ")"), e, false, p52.bb.CF, null, 168);
                    return null;
                }
            } else {
                p51.j.F(obj);
                widgetShareActivity = (WidgetShareActivity) this.CP;
                h88.bv bvVar = (h88.bv) this.JX;
                str = (String) this.JZ;
                listT = p52.v.T("made_widget", "in_app");
                str2 = "A made widget's screen failed";
                try {
                    h82.fm fmVar = (h82.fm) g16.p.J().J().G(h82.fm.class, null);
                    this.CK = widgetShareActivity;
                    this.CL = str;
                    this.CM = listT;
                    this.CN = "A made widget's screen failed";
                    this.CJ = true;
                    obj = fmVar.R(bvVar, new d38.gt(fmVar, this, (byte) 14));
                    p59.b bVar = p59.b.CF;
                    if (obj == bVar) {
                        return bVar;
                    }
                } catch (Exception e14) {
                    e = e14;
                    f04.dp.C8(listT, g59.z.CG, h0.ct.T(str2, " (", i3.b.B4(e), ")"), e, false, p52.bb.CF, null, 168);
                    return null;
                }
            }
            String strF = null;
            if (str != null) {
                widgetShareActivity.getClass();
                strF = ((h82.dx) g16.p.J().J().G(h82.dx.class, null)).F(str);
            }
            return new p51.k(obj, strF);
        } catch (CancellationException e97) {
            throw e97;
        }
    }

    /* JADX WARN: Code duplicated, block: B:266:0x0725  */
    /* JADX WARN: Code duplicated, block: B:272:0x0735  */
    /* JADX WARN: Code duplicated, block: B:292:0x0801  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        j63.bb bbVar;
        j63.c0 c0Var;
        j63.b9 b9Var;
        d68.f2 f0Var;
        l9 l9Var;
        q00.d dVar;
        String str;
        p90.bd bdVar;
        boolean z;
        Object objC;
        e19.c5 c5Var;
        AtomicBoolean atomicBoolean;
        p90.c7 c7Var;
        f33.c0 c0Var2;
        q00.d dVar2;
        f33.bx bxVar;
        String str2;
        f33.c0 c0Var3;
        q00.d dVar3;
        f16.c6 c6Var;
        p70.b7 b7Var;
        p69.g gVar;
        p70.b2 b2Var;
        Object objInvoke = obj;
        boolean z8 = false;
        byte b = 14;
        byte b44 = 16;
        Object obj2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object obj3 = null;
        int i = 2;
        switch (this.CH) {
            case 0:
                p59.b bVar = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    b9Var = (j63.b9) this.CP;
                    c0Var = (j63.c0) this.CM;
                    bbVar = (j63.bb) this.CK;
                } else {
                    bbVar = (j63.bb) this.CL;
                    c0Var = (j63.c0) this.CN;
                    b9Var = (j63.b9) this.JX;
                    j63.k kVar = (j63.k) this.JZ;
                    this.CK = bbVar;
                    this.CM = c0Var;
                    this.CP = b9Var;
                    this.CJ = true;
                    kVar.getClass();
                    objInvoke = j63.g.B;
                    if (objInvoke == bVar) {
                        return bVar;
                    }
                }
                bbVar.BL(c0Var, b9Var, (j63.g) objInvoke);
                return p51.b2.B;
            case 1:
                d55.h2 h2Var = (d55.h2) this.JZ;
                d69.b0 b0Var = (d69.b0) this.JX;
                d69.j jVar = (d69.j) this.CM;
                d67.l lVar = (d67.l) this.CP;
                d69.h hVar = (d69.h) this.CN;
                d68.dz dzVar = d68.dz.SendRejected;
                c70.bw bwVar = (c70.bw) this.CL;
                p59.b bVar2 = p59.b.CF;
                try {
                    if (this.CJ) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        p69.g gVar2 = (p69.g) this.CK;
                        this.CJ = true;
                        objInvoke = gVar2.invoke(this);
                        if (objInvoke == bVar2) {
                            return bVar2;
                        }
                    }
                    f0Var = (d68.f2) objInvoke;
                    byte b56 = -1;
                    if (f0Var != null) {
                        b56 = 0;
                        if (!(f0Var instanceof d68.f1)) {
                            b56 = -2;
                            if (f0Var instanceof d68.f0) {
                                b56 = 1;
                            }
                        }
                    }
                    if (b56 == -1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (b56 == 0) {
                        f0Var = new d68.f1(null, bwVar, 1);
                    }
                    boolean z10 = false;
                    if (jVar.H != null && (f0Var instanceof d68.f0) && ((d68.f0) f0Var).JZ) {
                        z10 = true;
                    }
                    hVar.D = !z10;
                    if (z10 && jVar.F.invoke(b0Var) == null) {
                        f0Var = (d68.f2) lVar.invoke();
                    } else {
                        d69.j.B(jVar, b0Var, (c70.bw) this.CL, h2Var, f0Var, true);
                    }
                    hVar.C.C5(f0Var);
                    return p51.b2.B;
                } catch (CancellationException e) {
                    p58.k kVar2 = this.CG;
                    kVar2.getClass();
                    if (!p90.b9.BB(kVar2)) {
                        h2Var.invoke(new d68.f0(dzVar, false, 6));
                        throw e;
                    }
                    f0Var = new d68.f0(dzVar, false, 6);
                } catch (Exception e14) {
                    SilentException.B(new SilentException(d98.fq.B5("Artifact viewer: posting a Send to Claude to ", bwVar.CF, " threw (", i3.b.B4(e14), ")")), g59.z.CG, null, 6);
                    f0Var = new d68.f0(dzVar, false, 6);
                }
                break;
            case 2:
                p59.b bVar3 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    bdVar = (p90.bd) this.CN;
                    str = (String) this.CM;
                    l9Var = (l9) this.CL;
                    dVar = (q00.d) this.CK;
                } else {
                    l9Var = (l9) this.CP;
                    dVar = l9Var.G;
                    str = (String) this.JX;
                    bdVar = (p90.bd) this.JZ;
                    this.CK = dVar;
                    this.CL = l9Var;
                    this.CM = str;
                    this.CN = bdVar;
                    this.CJ = true;
                    if (dVar.B(null, this) == bVar3) {
                        return bVar3;
                    }
                }
                try {
                    if (l9Var.H.get(str) == bdVar) {
                        l9Var.H.remove(str);
                        break;
                    }
                    return p51.b2.B;
                } finally {
                    dVar.S(null);
                }
            case 3:
                e6.b8 b8Var = (e6.b8) this.CK;
                p51.b2 b2Var2 = p51.b2.B;
                p59.b bVar4 = p59.b.CF;
                p51.j.F(objInvoke);
                if (!this.CJ) {
                    if (((h9.cf) this.CM).N() == 0) {
                        return b2Var2;
                    }
                    d92.bt btVar = new d92.bt((byte) 22);
                    this.CJ = true;
                    p58.k kVar3 = this.CG;
                    kVar3.getClass();
                    if (h9.j.B7(kVar3).BT(btVar, this) == bVar4) {
                        return bVar4;
                    }
                }
                if (!((Boolean) ((h9.dq) this.CN).getValue()).booleanValue() || ((Boolean) ((h9.c6) this.CP).getValue()).booleanValue() || b8Var.M.V() || ((p69.b) this.CL).invoke() != f60.g8.CG) {
                    return b2Var2;
                }
                d98.cx.H(b8Var, (h9.c6) this.JX, (h9.c6) this.JZ);
                return b2Var2;
            case 4:
                z9.x xVar = (z9.x) this.CK;
                o6.d dVar4 = (o6.d) this.CM;
                e4.f2 f2Var = (e4.f2) this.CL;
                p59.b bVar5 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.k kVarC = p93.br.C(g10.b.F(new e00.gd(f2Var, dVar4, (e92.bj) this.CN, (Integer) this.CP, (byte) 7)), new hx(xVar.D(), (byte) 10));
                    dh2 dh2Var = new dh2((byte) 9, i, objArr == true ? 1 : 0);
                    this.CJ = true;
                    if (p93.v.B7(kVarC, dh2Var, this) == bVar5) {
                        return bVar5;
                    }
                }
                h9.c6 c6Var2 = (h9.c6) this.JX;
                if (f2Var.B(dVar4) <= 0) {
                    z = xVar.C().B(z9.w.CJ) ? false : true;
                }
                c6Var2.setValue(Boolean.valueOf(z));
                ((h9.c6) this.JZ).setValue(null);
                return p51.b2.B;
            case 5:
                p51.b2 b2Var3 = p51.b2.B;
                p59.b bVar6 = p59.b.CF;
                p51.j.F(objInvoke);
                if (this.CJ) {
                    return b2Var3;
                }
                k61.h hVar2 = (k61.h) this.CK;
                e00.ck ckVar = ((e19.k) this.CL).H;
                d77.bd bdVar2 = new d77.bd((m4.dt) this.CM, (b79) this.CN, (e32.k0) this.CP, (p69.b) this.JX, (h9.c6) this.JZ, (byte) 20);
                this.CJ = true;
                int i24 = e19.dj.D;
                if (!hVar2.BD() || (objC = k61.cj.C(hVar2, new e15.f(b44), new e19.c5((Object) hVar2.BK(), (Object) hVar2, (byte) 4), bdVar2, new e19.c5((Object) hVar2, (Object) ckVar, (byte) 5), new e00.g6(ckVar, (byte) 10), this)) != bVar6) {
                    objC = b2Var3;
                }
                return objC == bVar6 ? bVar6 : b2Var3;
            case 6:
                e04.q qVar = (e04.q) this.CP;
                p59.b bVar7 = p59.b.CF;
                if (this.CJ) {
                    atomicBoolean = (AtomicBoolean) this.CL;
                    c5Var = (e19.c5) this.CK;
                    try {
                        p51.j.F(obj);
                        c5Var.invoke();
                        if (atomicBoolean.compareAndSet(false, true)) {
                            qVar.invoke();
                        }
                        return p51.b2.B;
                    } catch (Throwable th) {
                        th = th;
                        c5Var.invoke();
                        if (atomicBoolean.compareAndSet(false, true)) {
                            qVar.invoke();
                        }
                        throw th;
                    }
                }
                p51.j.F(obj);
                byte b78 = 20;
                c5Var = new e19.c5(new AtomicBoolean(false), (e32.c9) this.JX, b78);
                atomicBoolean = new AtomicBoolean(false);
                try {
                    p69.l lVar2 = (p69.l) this.CM;
                    Object obj4 = this.CN;
                    e00.g6 g6Var = new e00.g6(c5Var, (byte) 19);
                    e04.q qVar2 = new e04.q((AtomicInteger) this.JZ, atomicBoolean, qVar, b78);
                    this.CK = c5Var;
                    this.CL = atomicBoolean;
                    this.CJ = true;
                    if (lVar2.invoke(obj4, g6Var, qVar2, this) == bVar7) {
                        return bVar7;
                    }
                    c5Var.invoke();
                    if (atomicBoolean.compareAndSet(false, true)) {
                        qVar.invoke();
                    }
                    return p51.b2.B;
                } catch (Throwable th2) {
                    th = th2;
                    c5Var.invoke();
                    if (atomicBoolean.compareAndSet(false, true)) {
                        qVar.invoke();
                    }
                    throw th;
                }
            case 7:
                e32.c9 c9Var = (e32.c9) this.CL;
                p59.b bVar8 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    String str3 = (String) this.CK;
                    e38.bt btVar2 = c9Var.B;
                    p82.c cVar = (p82.c) this.CM;
                    String str4 = (String) this.CN;
                    String str5 = (String) this.CP;
                    p69.b bVar9 = (p69.b) this.JX;
                    p69.j jVar2 = (p69.j) this.JZ;
                    this.CJ = true;
                    e38.cm cmVar = (e38.cm) btVar2;
                    if (cmVar.C4(cVar, str4, str5, str3, bVar9, jVar2, new e38.ck(cmVar, this)) == bVar8) {
                        return bVar8;
                    }
                }
                return p51.b2.B;
            case 8:
                p59.b bVar10 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return objInvoke;
                }
                e38.cm cmVar2 = (e38.cm) this.CK;
                e38.h7 h7Var = e38.h7.CH;
                e38.bj bjVar = (e38.bj) this.CL;
                String str6 = (String) this.CM;
                c70.dh dhVar = ((e38.g9) this.CN).JZ;
                c70.dg dgVar = (c70.dg) this.CP;
                e38.h2 h2Var2 = (e38.h2) this.JX;
                p69.j jVar3 = (p69.j) this.JZ;
                this.CJ = true;
                k42.g gVar3 = e38.cm.C2;
                Object objK = cmVar2.K(h7Var, bjVar, str6, dhVar, dgVar, h2Var2, jVar3, null, new d55.cq(cmVar2, this, (byte) 3));
                return objK == bVar10 ? bVar10 : objK;
            case 9:
                p59.b bVar11 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    mm mmVar = (mm) this.CK;
                    p92.k kVar4 = mmVar.QT;
                    m4.cg cgVar = (m4.cg) this.CL;
                    c68.b1 b1Var = (c68.b1) this.CM;
                    String str7 = mmVar.RP;
                    c70.gs gsVar = (c70.gs) this.CN;
                    String str8 = (String) this.CP;
                    String str9 = (String) this.JX;
                    sm smVarBL = b97.BL(mmVar.NH.B);
                    p69.g gVar4 = (p69.g) this.JZ;
                    this.CJ = true;
                    if (d98.cx.BG(kVar4, cgVar, b1Var, str7, gsVar, str8, str9, smVarBL, gVar4, new d38.d9(this, (byte) 4)) == bVar11) {
                        return bVar11;
                    }
                }
                return p51.b2.B;
            case 10:
                i02.bh bhVar = (i02.bh) this.CM;
                p59.b bVar12 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    e71.dh dhVar2 = new e71.dh((p69.b) this.CK, (p69.b) this.CL, (byte) 2);
                    d54.d1 d1VarF = g10.b.F(new e71.dh(bhVar, (String) this.CN, (byte) 3));
                    e71.b3 b3Var = new e71.b3(bhVar, (p69.b) this.CP, (o6.d) this.JX, dhVar2, (f1.d) this.JZ);
                    this.CJ = true;
                    if (p93.v.P(d1VarF, b3Var, this) == bVar12) {
                        return bVar12;
                    }
                }
                return p51.b2.B;
            case 11:
                p59.b bVar13 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.cg cgVarBX = h9.j.BX(new e73.k(this.CK, this.CL, this.CM, this.CN, this.CP, (byte) 5));
                    d06.w wVar = new d06.w((e99.t) this.CK, (g02.c6) this.JX, (e98.br) this.JZ, b44);
                    this.CJ = true;
                    if (p93.v.P(cgVarBX, wVar, this) == bVar13) {
                        return bVar13;
                    }
                }
                return p51.b2.B;
            case 12:
                p6 p6Var = (p6) this.CK;
                p59.b bVar14 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    k58.bd bdVarB2 = p93.v.B2(h9.j.BX(new tx(p6Var, (byte) 4)), 1);
                    d39.b4 b4Var = new d39.b4((k61.cc) this.CL, (p69.b) this.CM, (l4.c) this.CN, (k61.cp) this.CP, p6Var, (h9.c6) this.JX, (h9.c6) this.JZ, (byte) 13);
                    this.CJ = true;
                    if (p93.v.P(bdVarB2, b4Var, this) == bVar14) {
                        return bVar14;
                    }
                }
                return p51.b2.B;
            case 13:
                p59.b bVar15 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    p70.b7 b7Var2 = new p70.b7();
                    p93.cg cgVarBX2 = h9.j.BX(new f19.gv((g3.w) this.CK, (nj) this.CL, (h9.cf) this.CM, objArr2 == true ? 1 : 0));
                    d54.j5 j5Var = new d54.j5((nj) this.CL, b7Var2, (p92.p) this.CN, (h9.c6) this.CP, (h9.c6) this.JX, (h9.c6) this.JZ, (byte) 1);
                    this.CJ = true;
                    if (p93.v.P(cgVarBX2, j5Var, this) == bVar15) {
                        return bVar15;
                    }
                }
                return p51.b2.B;
            case 14:
                p59.b bVar16 = p59.b.CF;
                p51.j.F(objInvoke);
                if (this.CJ) {
                    return p51.b2.B;
                }
                k51.gp gpVar = (k51.gp) this.CK;
                k1.b2 b2Var4 = (k1.b2) this.CL;
                h9.c6 c6Var3 = (h9.c6) this.CM;
                h9.c6 c6Var4 = (h9.c6) this.CN;
                h9.dq dqVar = (h9.dq) this.CP;
                m4.dt dtVar = (m4.dt) this.JX;
                k51.bn bnVar = (k51.bn) this.JZ;
                this.CJ = true;
                k51.l.P(gpVar, b2Var4, c6Var3, c6Var4, dqVar, dtVar, new b7.m((byte) 27), bnVar, this);
                return bVar16;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p51.j.F(obj);
                if (this.CJ && (((c7Var = (p90.c7) ((h9.c6) this.CL).getValue()) == null || !c7Var.F()) && ((k73.d6) this.CK).C())) {
                    f07.bv.C1((f33.jf) this.JX, (h9.c6) this.CL, (h9.c6) this.CN, (h9.c6) this.JZ, (k73.d6) this.CK, (p69.g) this.CP, (p90.b8) this.CM, false);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                String str10 = (String) this.CM;
                f34.d0 d0Var = (f34.d0) this.CL;
                h9.c6 c6Var5 = (h9.c6) this.JX;
                p51.b2 b2Var5 = p51.b2.B;
                String str11 = (String) this.CK;
                p59.b bVar17 = p59.b.CF;
                p51.j.F(objInvoke);
                if (!this.CJ) {
                    if (str11 != null) {
                        c6Var5.setValue(Boolean.TRUE);
                    } else if (!((Boolean) c6Var5.getValue()).booleanValue()) {
                        return b2Var5;
                    }
                    p93.cg cgVarBX3 = h9.j.BX(new rh((h9.dq) this.JZ, (byte) 16));
                    f19.j9 j9Var = new f19.j9((byte) 3, 2, null);
                    this.CJ = true;
                    if (p93.v.B7(cgVarBX3, j9Var, this) == bVar17) {
                        return bVar17;
                    }
                }
                if (str11 == null) {
                    c6Var5.setValue(Boolean.FALSE);
                }
                if (((List) d0Var.B6.getValue()).contains(new k32.f2(str10))) {
                    return b2Var5;
                }
                if (str11 != null && (!e8.l.B7(str10, d0Var.B2()) || !d0Var.B7.add(new k32.f2(str10)))) {
                    return b2Var5;
                }
                k61.cc ccVar = (k61.cc) this.CN;
                if (str11 == null) {
                    str11 = (String) this.CP;
                }
                ccVar.B6(str11);
                return b2Var5;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p59.b bVar18 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    str2 = (String) this.CN;
                    c0Var2 = (f33.c0) this.CM;
                    bxVar = (f33.bx) this.CL;
                    dVar2 = (q00.d) this.CK;
                } else {
                    c0Var2 = (f33.c0) this.CP;
                    dVar2 = c0Var2.L;
                    bxVar = (f33.bx) this.JX;
                    str2 = (String) this.JZ;
                    this.CK = dVar2;
                    this.CL = bxVar;
                    this.CM = c0Var2;
                    this.CN = str2;
                    this.CJ = true;
                    if (dVar2.B(null, this) == bVar18) {
                        return bVar18;
                    }
                }
                try {
                    int i39 = bxVar.C - 1;
                    bxVar.C = i39;
                    if (i39 == 0 && !bxVar.D) {
                        bxVar.B.J(null);
                        if (c0Var2.K.get(str2) == bxVar) {
                            c0Var2.K.remove(str2);
                        }
                        break;
                    }
                    return p51.b2.B;
                } finally {
                    dVar2.S(null);
                }
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                p59.b bVar19 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    b7Var = (p70.b7) this.CN;
                    c6Var = (f16.c6) this.CM;
                    c0Var3 = (f33.c0) this.CL;
                    dVar3 = (q00.d) this.CK;
                } else {
                    c0Var3 = (f33.c0) this.CP;
                    dVar3 = c0Var3.L;
                    c6Var = (f16.c6) this.JX;
                    b7Var = (p70.b7) this.JZ;
                    this.CK = dVar3;
                    this.CL = c0Var3;
                    this.CM = c6Var;
                    this.CN = b7Var;
                    this.CJ = true;
                    if (dVar3.B(null, this) == bVar19) {
                        return bVar19;
                    }
                }
                try {
                    Object obj5 = c0Var3.K.get(c6Var.BM());
                    Object obj6 = b7Var.CF;
                    if (obj6 == null) {
                        p70.q.M("read");
                        throw null;
                    }
                    if (obj5 == ((f33.bx) obj6)) {
                        c0Var3.K.remove(c6Var.BM());
                    }
                    dVar3.S(null);
                    return p51.b2.B;
                } catch (Throwable th3) {
                    dVar3.S(null);
                    throw th3;
                }
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p59.b bVar20 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    d04 d04Var = (d04) this.CK;
                    String str12 = (String) this.CL;
                    d01 d01Var = (d01) this.CM;
                    p69.b bVar21 = (p69.b) this.CN;
                    p69.b bVar22 = (p69.b) this.CP;
                    p80.g gVar5 = (p80.g) this.JX;
                    this.CJ = true;
                    objInvoke = d04Var.C(str12, d01Var, bVar21, bVar22, gVar5, new d03(d04Var, this, objArr3 == true ? 1 : 0));
                    if (objInvoke == bVar20) {
                        return bVar20;
                    }
                }
                if (objInvoke == d06.CG) {
                    ((p69.b) this.JZ).invoke();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p69.b bVar23 = (p69.b) this.JZ;
                p92.p pVar = (p92.p) this.JX;
                f52.g gVar6 = (f52.g) this.CK;
                g74.b0 b0Var2 = gVar6.F;
                p92.p pVar2 = gVar6.C;
                p59.b bVar24 = p59.b.CF;
                p51.j.F(objInvoke);
                if (!this.CJ) {
                    com.anthropic.claude.connector.auth.c cVar2 = gVar6.B;
                    d08.x xVar2 = (d08.x) this.CL;
                    Context context = (Context) this.CM;
                    p69.b bVar25 = (p69.b) this.CN;
                    d55.jz jzVar = null;
                    if (bVar25 != null) {
                        p92.p pVar3 = pVar2;
                        if (pVar != null) {
                            pVar3 = pVar;
                        }
                        jzVar = new d55.jz((Object) gVar6, (Object) bVar25, z8, (Object) pVar3, (byte) 23);
                    }
                    p69.g gVar7 = (p69.g) this.CP;
                    e00.gb gbVar = gVar7 != null ? new e00.gb(bVar23, gVar7, (byte) 9) : null;
                    g74.b1 b1Var2 = b0Var2 != null ? new g74.b1(b0Var2.B) : null;
                    this.CJ = true;
                    objInvoke = com.anthropic.claude.connector.auth.c.L(cVar2, xVar2, context, null, jzVar, gbVar, b1Var2, this, 4);
                    if (objInvoke == bVar24) {
                        return bVar24;
                    }
                }
                d27.d dVar5 = (d27.d) objInvoke;
                if (dVar5 != null) {
                    if (pVar == null) {
                        pVar = pVar2;
                    }
                    d27.g gVarB = f52.g.B(dVar5, pVar);
                    if (gVarB != null && (gVarB instanceof d27.d)) {
                        gVar6.B.G(b0Var2 != null ? new g74.b1(b0Var2.B) : null);
                        bVar23.invoke();
                    }
                }
                return p51.b2.B;
            case 21:
                p93.d1 d1Var = (p93.d1) this.CN;
                Context context2 = (Context) this.JX;
                f52.g gVar8 = (f52.g) this.CP;
                f53.c8 c8Var = (f53.c8) this.CK;
                d08.x xVar3 = (d08.x) this.CL;
                p59.b bVar26 = p59.b.CF;
                try {
                    if (this.CJ) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        f54.d dVar6 = c8Var.KC;
                        k09.c4 c4Var = (k09.c4) this.CM;
                        f50.d dVar7 = new f50.d(xVar3, (byte) 2);
                        this.CJ = true;
                        dVar6.getClass();
                        objInvoke = dVar6.C(xVar3, c4Var, dVar7, new l28.h(dVar6, this));
                        if (objInvoke == bVar26) {
                            return bVar26;
                        }
                    }
                    k09.g gVar9 = (k09.g) objInvoke;
                    d1Var.P(new k32.cd(xVar3.B), null);
                    if (gVar9 == null) {
                        c8Var.P0(xVar3, gVar8, context2, (w8) this.JZ);
                    } else if (gVar9 instanceof k09.d) {
                        c8Var.PB(xVar3, ((k09.d) gVar9).JX, gVar8, context2);
                    } else if (gVar9 instanceof k09.f) {
                        c8Var.PB(xVar3, ((k09.f) gVar9).JX, gVar8, context2);
                    }
                    return p51.b2.B;
                } catch (Throwable th4) {
                    d1Var.P(new k32.cd(xVar3.B), null);
                    throw th4;
                }
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                g59.m mVar = (g59.m) this.CP;
                p59.b bVar27 = p59.b.CF;
                try {
                    if (this.CJ) {
                        gVar = (p69.g) this.CK;
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        gVar = (p69.g) this.CL;
                        d85.d dVar8 = (d85.d) ((p69.b) this.CM).invoke();
                        br0 br0Var = (br0) this.CN;
                        this.CK = gVar;
                        this.CJ = true;
                        objInvoke = dVar8.C(br0Var, this);
                        if (objInvoke == bVar27) {
                            return bVar27;
                        }
                    }
                    return gVar.invoke(objInvoke);
                } catch (CancellationException e97) {
                    throw e97;
                } catch (Exception e100) {
                    String strB4 = i3.b.B4(e100);
                    f60.b1.D("new conversation defaults read failed", g04.b.BC("read", mVar), g04.b.BH("error", e100));
                    Object objInvoke2 = ((p69.g) this.JX).invoke(e100);
                    if (objInvoke2 != null) {
                        return objInvoke2;
                    }
                    if (g59.q.J(e100)) {
                        return null;
                    }
                    g59.b1.M(g59.b1.B, new SilentException("hub " + mVar + " read failed: " + strB4), null, g59.z.CG, null, p52.v.T((String) this.JZ, strB4), 26);
                    return null;
                }
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                p59.b bVar28 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    f98.l lVar3 = (f98.l) this.CK;
                    String str13 = (String) this.CL;
                    String str14 = (String) this.CM;
                    String str15 = (String) this.CN;
                    String str16 = (String) this.CP;
                    f98.q qVar3 = (f98.q) this.JX;
                    String str17 = (String) this.JZ;
                    this.CJ = true;
                    if (f98.l.C(lVar3, str13, str14, str15, str16, qVar3, str17, this, 64) == bVar28) {
                        return bVar28;
                    }
                }
                return p51.b2.B;
            case 24:
                p59.b bVar29 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    b2Var = (p70.b2) this.CK;
                } else {
                    b2Var = (p70.b2) this.CL;
                    m4.cg cgVar2 = (m4.cg) this.CM;
                    Uri uri = (Uri) this.CN;
                    Context context3 = (Context) this.CP;
                    g16.b2 b2Var6 = (g16.b2) this.JX;
                    p69.b bVar30 = (p69.b) this.JZ;
                    this.CK = b2Var;
                    this.CJ = true;
                    objInvoke = h02.bk.C4(cgVar2, uri, context3, b2Var6, bVar30, new f66.b(this, b));
                    if (objInvoke == bVar29) {
                        return bVar29;
                    }
                }
                b2Var.CF = ((Boolean) objInvoke).booleanValue();
                return p51.b2.B;
            case 25:
                h34.kq kqVar = (h34.kq) this.CK;
                p51.b2 b2Var7 = p51.b2.B;
                p59.b bVar31 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ || kqVar.BL() || kqVar.R.D()) {
                    return b2Var7;
                }
                if (((p90.c7) this.CL).F()) {
                    return new p92.t(((p92.p) this.CM).G((k42.t) this.CN));
                }
                h34.bn bnVar2 = (h34.bn) this.CP;
                if (bnVar2 == null) {
                    j78.cf.CK(kqVar.P.C.F(), R.string._0_resource_name_obfuscated_res_0x7f1411a6, p52.v.S((String) this.JZ), null, null, false, 12);
                    return b2Var7;
                }
                String str18 = (String) this.JX;
                p92.p pVar4 = (p92.p) this.CM;
                this.CJ = true;
                return kqVar.BN(str18, bnVar2, true, pVar4, new d38.gw(kqVar, this, (byte) 23)) == bVar31 ? bVar31 : b2Var7;
            case 26:
                return K(obj);
            case 27:
                return L(obj);
            case 28:
                return M(obj);
            default:
                String str19 = (String) this.CN;
                k64.n nVar = (k64.n) this.CM;
                h14.g6 g6Var2 = (h14.g6) this.CP;
                h9.c6 c6Var6 = (h9.c6) this.JZ;
                p59.b bVar32 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    p69.j jVar4 = (p69.j) this.CK;
                    i01.f fVar = (i01.f) this.CL;
                    this.CJ = true;
                    objInvoke = jVar4.invoke(fVar, this);
                    if (objInvoke == bVar32) {
                        return bVar32;
                    }
                }
                d27.g gVar10 = (d27.g) objInvoke;
                if (gVar10 == null) {
                    j77.z.BS(nVar, str19, false, 14);
                    c6Var6.setValue(Boolean.TRUE);
                    g6Var2.D(true);
                } else if (gVar10 instanceof d27.d) {
                    j77.z.BS(nVar, str19, false, 14);
                    ((h9.c6) this.JX).setValue(Boolean.FALSE);
                } else {
                    c6Var6.setValue(Boolean.TRUE);
                    g6Var2.D(true);
                }
                return p51.b2.B;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = obj;
        this.CL = obj2;
        this.CM = obj3;
        this.CN = obj4;
        this.CP = obj5;
        this.JX = obj6;
        this.JZ = obj7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(p69.l lVar, Object obj, p69.b bVar, e32.c9 c9Var, AtomicInteger atomicInteger) {
        super(2, null);
        this.CH = (byte) 6;
        this.CM = lVar;
        this.CN = obj;
        this.CP = (e04.q) bVar;
        this.JX = c9Var;
        this.JZ = atomicInteger;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = obj;
        this.CM = obj2;
        this.CN = obj3;
        this.CP = obj4;
        this.JX = obj5;
        this.JZ = obj6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(j63.bb bbVar, j63.c0 c0Var, j63.b9 b9Var, j63.k kVar, ArrayList arrayList) {
        super(2, null);
        this.CH = (byte) 0;
        this.CL = bbVar;
        this.CN = c0Var;
        this.JX = b9Var;
        this.JZ = kVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k5(Object obj, Object obj2, Object obj3, byte b) {
        super(2, null);
        this.CH = b;
        this.CP = obj;
        this.JX = obj2;
        this.JZ = obj3;
    }
}
