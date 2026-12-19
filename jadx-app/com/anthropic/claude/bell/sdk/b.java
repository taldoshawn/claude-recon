package com.anthropic.claude.bell.sdk;

import b23.b3;
import b63.q;
import d2.fn;
import d37.b5;
import d37.hg;
import d89.fk;
import d89.g0;
import d89.jf;
import d89.n8;
import d89.x;
import d90.d;
import d92.b0;
import d92.b7;
import d92.b8;
import d92.bg;
import d92.br;
import d92.c4;
import d94.bh;
import f15.dh;
import f80.m;
import g59.b1;
import h43.bb;
import j19.p;
import k32.d7;
import k32.ff;
import k32.fh;
import l09.ck;
import l09.cn;
import l09.cx;
import l09.f1;
import l09.fz;
import l09.hq;
import l09.jb;
import l09.jm;
import l09.ln;
import l09.n;
import l13.t;
import l17.f;
import o80.k;
import p51.b2;
import p52.bs;
import p69.g;
import p80.j;
import p80.l;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements g {
    public final /* synthetic */ m CF;
    public final /* synthetic */ dh CG;
    public final /* synthetic */ fk CH;
    public final /* synthetic */ ck CJ;
    public final /* synthetic */ bg CK;
    public final /* synthetic */ br CL;

    public /* synthetic */ b(m mVar, dh dhVar, fk fkVar, ck ckVar, bg bgVar, br brVar) {
        this.CF = mVar;
        this.CG = dhVar;
        this.CH = fkVar;
        this.CJ = ckVar;
        this.CK = bgVar;
        this.CL = brVar;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x02a2  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean z;
        jf jfVar;
        jb jbVar;
        jm jmVar;
        m mVar = this.CF;
        dh dhVar = this.CG;
        fk fkVar = this.CH;
        ck ckVar = this.CJ;
        bg bgVar = this.CK;
        br brVar = this.CL;
        cx cxVar = (cx) obj;
        b2 b2Var = b2.B;
        p80.m mVar2 = p80.m.MILLISECONDS;
        cxVar.BN = mVar;
        cxVar.BL = dhVar;
        cxVar.BM = fkVar;
        cxVar.BC = ckVar;
        cxVar.BD = bgVar.C;
        cxVar.BF = new b7(brVar, (byte) 0);
        Long l = brVar.CL.DF;
        if (brVar.LQ) {
            l = null;
        }
        cxVar.BG = l;
        cxVar.BH = brVar.LP;
        cxVar.B1 = brVar.CL.DG;
        cxVar.BK = brVar.CF.C() != null;
        n8 n8Var = brVar.CF;
        if (n8Var == null) {
            k.X();
            return null;
        }
        byte b = 1;
        if (n8Var instanceof x) {
            g0 g0Var = brVar.CL.D2;
            fz fzVar = null;
            if (g0Var != null) {
                int iX = fn.X(g0Var.JX);
                if (iX != 0) {
                    jmVar = iX != 1 ? jm.CH : jm.CG;
                } else {
                    jmVar = jm.CF;
                }
                int i = g0Var.JZ;
                cn cnVar = null;
                if (i != 0) {
                    cnVar = fn.X(i) != 0 ? cn.CG : cn.CF;
                }
                fzVar = new fz(jmVar, cnVar);
            }
            cxVar.P = fzVar;
            b3 b3Var = br.P1;
            if (!brVar.L9) {
                b3Var = null;
            }
            cxVar.BJ = b3Var;
            cxVar.B = brVar.CF.B();
            cxVar.C = brVar.CL.B;
            String str = brVar.BL().B;
            if (str == null) {
                str = null;
            }
            cxVar.D = str;
            c4 c4Var = brVar.CL.D;
            String str2 = brVar.BL().B;
            d7 d7Var = str2 != null ? new d7(str2) : null;
            String str3 = brVar.BL().C;
            ff ffVar = str3 != null ? new ff(str3) : null;
            String str4 = brVar.BL().D;
            d dVar = (d) c4Var.invoke(d7Var, ffVar, str4 != null ? new fh(str4) : null);
            String strNR = dVar.NR();
            if (strNR == null) {
                strNR = null;
            }
            cxVar.F = strNR;
            String strG9 = dVar.G9();
            if (strG9 == null) {
                strG9 = null;
            }
            cxVar.G = strG9;
            x xVar = (x) brVar.CF;
            cxVar.N = xVar.D;
            cxVar.BP = brVar.CL.CQ ? 2 : 1;
            q qVar = bgVar.X;
            hg hgVar = qVar != null ? (hg) qVar.K : null;
            if (xVar.P != null) {
                hgVar = null;
            }
            cxVar.BR = hgVar;
        } else {
            q qVar2 = bgVar.X;
            cxVar.BR = qVar2 != null ? (hg) qVar2.K : null;
            String str5 = brVar.BL().B;
            if (str5 != null) {
                cxVar.D = str5;
                d dVar2 = (d) brVar.CL.D.invoke(new d7(str5), null, null);
                String strNR2 = dVar2.NR();
                if (strNR2 == null) {
                    strNR2 = null;
                }
                cxVar.F = strNR2;
                String strG10 = dVar2.G9();
                if (strG10 == null) {
                    strG10 = null;
                }
                cxVar.G = strG10;
            }
        }
        cxVar.J = (String) brVar.CL.L.invoke();
        cxVar.K = bgVar.D ? l09.b.CG : l09.b.CF;
        cxVar.L = brVar.C4() ? hq.CG : hq.CF;
        cxVar.M = ((Boolean) brVar.CL.R.invoke()).booleanValue();
        cxVar.S = ((j) brVar.CL.B1.invoke()).CF;
        p pVarD = brVar.CF.D();
        if (pVarD != null) {
            cxVar.H = pVarD.C;
        }
        cxVar.B3 = j.CH;
        cxVar.B4 = new j(0L);
        n8 n8Var2 = brVar.CF;
        if (n8Var2 == null) {
            k.X();
            return null;
        }
        if (n8Var2 instanceof x) {
            ln lnVarBC = brVar.BC();
            if (lnVarBC == null) {
                lnVarBC = (ln) brVar.LF.getValue();
            }
            if (lnVarBC != null) {
                cxVar.B8 = lnVarBC;
            }
        } else {
            ln lnVarBC2 = brVar.BC();
            if (lnVarBC2 == null) {
                throw new NoMediaLegForACodeSession();
            }
            cxVar.B8 = lnVarBC2;
        }
        if (brVar.CF.C() != null && brVar.BC() == null) {
            b1 b1Var = b1.B;
            b1.C("Voice SDK adapter: no call made: a call with a VoiceCallHost needs a media leg, and there is none to be had", new g59.b2[0], "Log");
            p99.d.Q("Voice SDK adapter: no call made: a call with a VoiceCallHost needs a media leg, and there is none to be had");
            return null;
        }
        if (!bgVar.D && brVar.BC() != null && (jfVar = (jf) ((p51.p) brVar.L5.CG).getValue()) != null) {
            if (brVar.X() && jfVar.K0 == 0 && brVar.CF.C() == null) {
                jfVar = null;
            }
            if (jfVar != null) {
                if (!brVar.X()) {
                    cxVar.V = l.W(jfVar.JX, mVar2);
                }
                Integer num = jfVar.JZ;
                if (num != null) {
                    cxVar.W = num.intValue() / 100.0f;
                }
                bb bbVar = (bb) mVar.CG;
                if (brVar.CF.C() != null) {
                    jbVar = new jb(l.W(jfVar.JX, mVar2), true, true);
                } else {
                    int i24 = jfVar.K0;
                    jbVar = null;
                    if (i24 != 0) {
                        int iX2 = fn.X(i24);
                        int i39 = jfVar.JX;
                        jbVar = iX2 != 0 ? new jb(l.W(i39, mVar2), 4) : new jb(((j) b5.B6(new j(l.W(i39, mVar2)), l.W(4, p80.m.SECONDS))).CF, 6);
                    }
                }
                bbVar.J = jbVar;
            }
        }
        n nVar = (l13.q) brVar.LG.getValue();
        if (nVar == null) {
            nVar = (t) brVar.LH.getValue();
        }
        if (nVar != null) {
            cxVar.B7 = nVar;
        }
        l15.d dVar3 = brVar.CL.C2;
        if (dVar3 != null) {
            cxVar.B6 = dVar3;
        }
        if (brVar.CF.C() != null) {
            z = brVar.CL.C2 == null;
        }
        cxVar.B2 = z;
        b0 b0Var = brVar.CL;
        Integer num2 = b0Var.C5;
        if (j.J(b0Var.C4, 0L) > 0 || num2 != null || brVar.CL.C6 != null) {
            bh bhVar = new bh();
            b0 b0Var2 = brVar.CL;
            bhVar.B = b0Var2.C4;
            bhVar.C = num2;
            bhVar.D = b0Var2.C6;
            bhVar.F = new b8(brVar, b);
            cxVar.B9 = new f(bhVar);
        }
        f1 f1Var = f1.CF;
        if (!brVar.L7) {
            f1Var = null;
        }
        f1 f1Var2 = f1.CG;
        b0 b0Var3 = brVar.CL;
        if (!b0Var3.Q) {
            f1Var2 = null;
        }
        f1 f1Var3 = f1.CH;
        if (!brVar.L8) {
            f1Var3 = null;
        }
        f1 f1Var4 = f1.CJ;
        if (!b0Var3.CR) {
            f1Var4 = null;
        }
        f1 f1Var5 = f1.CK;
        if (!brVar.L9) {
            f1Var5 = null;
        }
        f1 f1Var6 = f1.CM;
        if (!brVar.BF()) {
            f1Var6 = null;
        }
        f1 f1Var7 = f1.CL;
        if (bgVar.X == null || !brVar.L6) {
            f1Var7 = null;
        }
        cxVar.B5 = new l10.b(p52.b2.DZ(bs.BD(f1Var, f1Var2, f1Var3, f1Var4, f1Var5, f1Var6, f1Var7)));
        return b2Var;
    }
}
