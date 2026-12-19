package com.anthropic.claude.code.remote.state;

import d54.vc;
import e81.cz;
import f16.c01;
import f16.c4;
import f16.gk;
import f19.c3;
import f29.g;
import f33.c0;
import f33.cg;
import f33.ch;
import f33.cj;
import f33.cl;
import f33.cm;
import f33.cn;
import f33.cp;
import g12.j;
import g25.bd;
import g33.n;
import h34.jd;
import j18.dq;
import java.io.Serializable;
import java.util.LinkedHashSet;
import p70.q;
import p90.b4;
import p90.b9;
import p90.cr;
import q00.d;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final c0 B;
    public final jd C;
    public final vc D;
    public final j F;
    public final n G;
    public final LinkedHashSet H = new LinkedHashSet();
    public final d J = new d();

    public b(c0 c0Var, jd jdVar, vc vcVar, j jVar, n nVar) {
        this.B = c0Var;
        this.C = jdVar;
        this.D = vcVar;
        this.F = jVar;
        this.G = nVar;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [byte[], java.io.Serializable] */
    public final Serializable B(c4 c4Var, cg cgVar, f14.c0 c0Var) {
        Object objC = c0Var.CG;
        p51.j.F(objC);
        if (c0Var.CH) {
            cgVar = (cg) c0Var.CJ;
        } else {
            c0Var.CJ = cgVar;
            c0Var.CH = true;
            c0 c0Var2 = this.B;
            objC = c0Var2.C(c4Var, new c3(c0Var2, c0Var, (byte) 27));
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        dq dqVar = (dq) objC;
        if (dqVar == null) {
            return null;
        }
        if (!q.H(bd.C(dqVar.C()), cgVar.B()) || !c01.B(dqVar.B(), cgVar.B())) {
            dqVar = null;
        }
        if (dqVar != null) {
            return dqVar.B();
        }
        return null;
    }

    public final Object C(c4 c4Var, String str, f14.c0 c0Var) {
        String strD;
        Object objC = c0Var.CG;
        p51.j.F(objC);
        if (c0Var.CH) {
            str = (String) c0Var.CJ;
        } else {
            c0Var.CJ = str;
            c0Var.CH = true;
            c0 c0Var2 = this.B;
            objC = c0Var2.C(c4Var, new c3(c0Var2, c0Var, (byte) 27));
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        dq dqVar = (dq) objC;
        if (dqVar == null) {
            return cj.CH;
        }
        String strC = bd.C(dqVar.C());
        return (strC == null || !c01.B(dqVar.B(), strC) || (strD = c01.D(str, strC)) == null) ? ch.CH : new cg(strD, strC);
    }

    public final void D() {
        n nVar = this.G;
        if (nVar.D()) {
            if (!nVar.C() || !nVar.D()) {
                throw new Exception() { // from class: com.anthropic.claude.code.remote.state.ChannelPictureSaves$SignOutOfAnotherSession
                };
            }
            m00.d.J("This account's sign-out has begun");
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0079 A[Catch: all -> 0x0029, TRY_LEAVE, TryCatch #1 {all -> 0x0029, blocks: (B:12:0x0025, B:26:0x0075, B:28:0x0079, B:24:0x0060), top: B:41:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0090 A[RETURN] */
    public final Object F(c4 c4Var, String str, cz czVar) throws Throwable {
        q00.b bVar;
        Object obj;
        cr crVar;
        g gVar;
        Object objG = czVar.CM;
        byte b = czVar.CL;
        p59.b bVar2 = p59.b.CF;
        try {
            try {
                if (b == 0) {
                    p51.j.F(objG);
                    czVar.CH = c4Var;
                    czVar.CG = str;
                    bVar = this.J;
                    czVar.CJ = bVar;
                    czVar.CL = (byte) 1;
                    if (bVar.B(null, czVar) != bVar2) {
                    }
                    return bVar2;
                }
                if (b == 1) {
                    bVar = (q00.b) czVar.CJ;
                    str = (String) czVar.CG;
                    c4Var = (c4) czVar.CH;
                    p51.j.F(objG);
                } else {
                    if (b != 2) {
                        Object obj2 = czVar.CJ;
                        if (b == 3) {
                            cp cpVar = (cp) obj2;
                            p51.j.F(objG);
                            return cpVar;
                        }
                        Throwable th = (Throwable) obj2;
                        p51.j.F(objG);
                        throw th;
                    }
                    c4Var = (c4) czVar.CH;
                    p51.j.F(objG);
                }
                obj = (cn) objG;
                if (obj == null) {
                    obj = cm.CH;
                }
                crVar = cr.CG;
                gVar = new g(this, c4Var);
                czVar.CH = null;
                czVar.CG = null;
                czVar.CJ = obj;
                czVar.CL = (byte) 3;
                if (b9.BX(crVar, gVar, czVar) != bVar2) {
                    return obj;
                }
                return bVar2;
                boolean zAdd = this.H.add(c4Var.BM());
                bVar.S(null);
                if (!zAdd) {
                    return cl.CH;
                }
                czVar.CH = c4Var;
                czVar.CG = null;
                czVar.CJ = null;
                czVar.CL = (byte) 2;
                objG = G(c4Var, str, new gk(this, czVar, (byte) 9));
                if (objG != bVar2) {
                    obj = (cn) objG;
                    if (obj == null) {
                        obj = cm.CH;
                    }
                    crVar = cr.CG;
                    gVar = new g(this, c4Var);
                    czVar.CH = null;
                    czVar.CG = null;
                    czVar.CJ = obj;
                    czVar.CL = (byte) 3;
                    if (b9.BX(crVar, gVar, czVar) != bVar2) {
                        return obj;
                    }
                }
                return bVar2;
            } catch (Throwable th2) {
                bVar.S(null);
                throw th2;
            }
        } catch (Throwable th3) {
            cr crVar2 = cr.CG;
            g gVar2 = new g(this, c4Var);
            czVar.CH = null;
            czVar.CG = null;
            czVar.CJ = th3;
            czVar.CL = (byte) 4;
            if (b9.BX(crVar2, gVar2, czVar) != bVar2) {
                throw th3;
            }
        }
    }

    public final Object G(c4 c4Var, String str, gk gkVar) {
        jd jdVar;
        String strC;
        Object objC = gkVar.CG;
        p51.j.F(objC);
        byte b = gkVar.CH;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            jdVar = this.C;
            if (jdVar != null) {
                gkVar.CJ = str;
                gkVar.CK = jdVar;
                gkVar.CH = (byte) 1;
                c0 c0Var = this.B;
                objC = c0Var.C(c4Var, new c3(c0Var, gkVar, (byte) 27));
                if (objC != bVar) {
                }
            }
            return null;
        }
        jdVar = (jd) gkVar.CK;
        if (b != 1) {
            return objC;
        }
        str = (String) gkVar.CJ;
        dq dqVar = (dq) objC;
        if (dqVar != null && c01.B(dqVar.B(), dqVar.C()) && (strC = c01.C(str, dqVar.C())) != null) {
            b4 b4VarC = this.F.C();
            d76.d dVar = new d76.d(this, jdVar, strC, dqVar, (byte) 4);
            gkVar.CJ = null;
            gkVar.CK = null;
            gkVar.CH = (byte) 2;
            Object objBX = b9.BX(b4VarC, dVar, gkVar);
            return objBX == bVar ? bVar : objBX;
        }
        return null;
    }
}
