package e32;

import c70.sm;
import c70.tl;
import com.anthropic.claude.core.telemetry.SilentException;
import d54.b08;
import d54.ss;
import d98.b26;
import d98.bk3;
import d98.bn5;
import d98.ch4;
import d98.cq8;
import d98.dj9;
import d98.dq3;
import d98.sj;
import d98.xj;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends g06.t {
    public final nb CG;
    public final j73.bg CH;
    public final m3 CJ;
    public final g66.bg CK;
    public final g66.b2 CL;
    public final h70.x CM;
    public final h70.b CN;
    public final c68.b1 CP;
    public final e81.ks JX;
    public final k3 JZ;
    public final i63.dx K0;
    public final d08.bb K1;
    public final j73.j K2;
    public final g62.c K3;
    public final cq8 K4;
    public final h70.f K5;
    public final h9.cj K6;
    public final h9.cj K7;
    public p69.b K8;
    public final p51.p K9;
    public boolean KB;
    public final h9.cf KC;
    public String KD;
    public final e37.bw KF;
    public final e37.cc KG;
    public final e37.d5 KH;
    public final p90.b4 KJ;
    public final p90.b4 KK;
    public final m1 KL;
    public final p92.k KM;
    public final h9.cj KN;
    public final j4.b4 KP;
    public final h9.cj KQ;
    public final h9.b3 KR;
    public final h9.cj KS;
    public volatile e37.j KT;
    public pp KV;
    public final h9.cj KW;
    public final h9.cj KX;
    public final e37.c6 KZ;
    public final h9.cj L0;
    public mr L1;
    public final h9.cj L2;
    public final h9.cj L3;
    public final h9.cj L4;
    public final mz L5;
    public final h9.cj L6;
    public final h9.b3 L7;
    public final h9.cj L8;
    public final h9.cj L9;
    public final h9.cj LB;
    public final h9.cj LC;
    public final h9.cj LD;
    public final h9.cj LF;
    public final h9.cj LG;
    public boolean LH;
    public final h9.cf LJ;
    public final h9.cj LK;
    public final h9.cj LL;
    public final h9.cj LM;
    public final h9.cj LN;
    public final h9.cj LP;
    public final h9.cj LQ;
    public final h9.cj LR;
    public final h9.cj LS;
    public String LT;
    public final h9.cj LV;
    public final h9.cj LW;
    public p90.cx LX;
    public e37.j LZ;
    public e37.j M0;
    public Long M1;
    public final h9.cj M2;
    public final h9.cj M3;
    public boolean M4;
    public hb M5;
    public String M6;
    public boolean M7;
    public final h9.cj M8;
    public boolean M9;
    public final h9.cj MB;
    public final h9.cj MC;
    public final h9.cj MD;
    public hn MF;
    public boolean MG;
    public final p93.d1 MH;
    public Long MJ;
    public final e37.cq MK;
    public e37.j ML;
    public final h9.cj MM;
    public final h9.cj MN;
    public boolean MP;
    public final h9.cj MQ;
    public final h9.cj MR;
    public boolean MS;
    public h3 MT;
    public boolean MV;
    public int MW;
    public h3 MX;
    public m7 MZ;
    public final h9.cf N0;
    public final lw N1;
    public boolean N2;
    public final g3.w N3;
    public final c63.d N4;
    public final h9.b3 N5;
    public final h9.cj N6;
    public String N7;
    public boolean N8;
    public d08.bf N9;
    public final h9.cf NB;
    public final h9.cj NC;
    public final h9.cj ND;
    public int NF;
    public final h9.cj NG;
    public final h9.cj NH;
    public final h9.b3 NJ;
    public final lb NK;
    public final d54.n9 NL;
    public final g3.b NM;
    public final h9.cj NN;
    public final h9.cf NP;
    public final h9.cj NQ;
    public final h9.cj NR;
    public final h9.b3 NS;
    public final m06.d NT;
    public final h9.b3 NV;
    public final h9.cj NW;
    public String NX;
    public final h9.cj NZ;
    public final c63.d P0;
    public boolean P1;
    public j77.ff P2;
    public boolean P3;
    public final j77.q P4;
    public final p92.k P5;
    public boolean P6;
    public p69.b P7;
    public gz P8;
    public d37.cw P9;
    public final j7 PB;
    public final j77.c3 PC;
    public p69.k PD;
    public final h9.cj PF;
    public final h9.cj PG;
    public final h9.cj PH;
    public final h9.cj PJ;
    public final h9.cj PK;
    public final h9.cj PL;
    public dj9 PM;
    public dj9 PN;
    public dj9 PP;
    public p69.b PQ;
    public fm PR;
    public p69.b PS;
    public p69.b PT;
    public p69.b PV;
    public j77.dl PW;
    public fm PX;
    public final h9.cj PZ;
    public final h9.b3 Q0;
    public final h9.cj Q1;
    public Boolean Q2;
    public final h9.cj Q3;
    public final g12.s Q4;
    public final gc Q5;
    public final gc Q6;
    public final gc Q7;
    public boolean Q8;
    public String Q9;
    public boolean QB;
    public e37.j QC;
    public String QD;
    public e37.j QF;
    public final p51.p QG;
    public final h9.b3 QH;
    public final h9.b3 QJ;
    public final h9.b3 QK;
    public final h9.b3 QL;
    public final h9.b3 QM;
    public final h9.b3 QN;
    public final h9.b3 QP;
    public final g10.d QQ;
    public final g10.d QR;
    public final h9.b3 QS;
    public final g10.d QT;
    public final g10.d QV;
    public final g10.d QW;
    public final g10.d QX;
    public final g10.d QZ;
    public final h9.cj R0;
    public final p92.k R1;
    public b09.t R2;
    public final h9.b3 R3;
    public final Object R4;
    public final h9.b3 R5;
    public final h9.b3 R6;
    public final h9.b3 R7;
    public final g10.d R8;
    public final g10.d R9;
    public ArrayList RB;
    public final h9.cf RC;
    public final h9.cj RD;
    public final h9.b3 RF;
    public final h9.b3 RG;
    public p69.g RH;
    public final h9.cf RJ;
    public final j63.c0 RK;
    public final p5 RL;
    public volatile boolean RM;
    public h70.z RN;
    public String RP;
    public boolean RQ;
    public boolean RR;
    public p90.c8 RS;
    public String RT;
    public p90.cx RV;
    public boolean RW;
    public final e37.c0 RX;
    public Set RZ;
    public p51.k S0;
    public String S1;
    public final h9.b3 S2;
    public final h9.cj S3;

    /* JADX WARN: Code duplicated, block: B:62:0x02da  */
    /* JADX WARN: Code duplicated, block: B:66:0x02e2  */
    /* JADX WARN: Multi-variable type inference failed */
    public k0(ks ksVar, j73.bg bgVar, e37.bb bbVar, e59.h hVar, m3 m3Var, g66.bg bgVar2, g66.b2 b2Var, h70.x xVar, g74.b0 b0Var, c68.b1 b1Var, e81.ks ksVar2, k3 k3Var, i63.dx dxVar, d08.bb bbVar2, j73.j jVar, g62.c cVar, g12.j jVar2, h70.b bVar, e37.d5 d5Var, cq8 cq8Var, h70.f fVar, j77.c9 c9Var) {
        hr hrVar;
        boolean z;
        boolean z8;
        String str;
        nb nbVar = new nb(ksVar, b0Var, k3Var.C());
        boolean zBV = ksVar.BV();
        e37.bw bwVar = new e37.bw(zBV ? bbVar : null);
        hVar = zBV ? hVar : null;
        e37.cc ccVar = new e37.cc(hVar);
        d5Var = zBV ? d5Var : e37.d4.B;
        super(jVar2);
        this.CG = nbVar;
        this.CH = bgVar;
        this.CJ = m3Var;
        this.CK = bgVar2;
        this.CL = b2Var;
        this.CM = xVar;
        this.CN = bVar;
        this.CP = b1Var;
        this.JX = ksVar2;
        this.JZ = k3Var;
        this.K0 = dxVar;
        this.K1 = bbVar2;
        this.K2 = jVar;
        this.K3 = cVar;
        this.K4 = cq8Var;
        this.K5 = fVar;
        this.K6 = h9.j.BH(null);
        this.K7 = h9.j.BH(null);
        this.K8 = new e22.k((byte) 17);
        this.K9 = p51.j.D(new gc(this, (byte) 0));
        this.KC = new h9.cf(0);
        this.KF = bwVar;
        this.KG = ccVar;
        this.KH = d5Var;
        this.KJ = jVar2.C();
        this.KK = jVar2.D();
        this.KL = m3Var.B(TQ(), V4(), 1);
        this.KM = i3.b.J();
        this.KN = h9.j.BH(null);
        this.KP = new j4.b4();
        p52.bc_ bc_Var = p52.bc_.CF;
        this.KQ = h9.j.BH(bc_Var);
        this.KR = h9.dl.C(new gc(this, (byte) 8));
        this.KS = h9.j.BH(null);
        this.KV = VB();
        this.KW = h9.j.BH(Boolean.valueOf(!nbVar.J));
        Boolean bool = Boolean.FALSE;
        this.KX = h9.j.BH(bool);
        e37.c6 c6Var = new e37.c6(nbVar, bwVar, ccVar, new gc(this, (byte) 18), new gc(this, (byte) 29), new gd(this, (byte) 10));
        this.KZ = c6Var;
        String strG = ((e37.c8) c6Var.K).G();
        this.L0 = h9.j.BH(strG != null ? new k32.dn(strG) : null);
        this.L2 = h9.j.BH(null);
        this.L3 = h9.j.BH(bool);
        this.L4 = h9.j.BH(bool);
        this.L5 = new mz(k3Var, RN());
        this.L6 = h9.j.BH(S5().D9());
        this.L7 = h9.dl.C(new gd(this, (byte) 21));
        boolean z10 = true;
        if (!XG() || !S5().CM()) {
            if (!(hVar != null ? hVar.B3(TQ()) : false)) {
                z10 = false;
            }
        }
        this.L8 = h9.j.BH(Boolean.valueOf(z10));
        this.L9 = h9.j.BH(bool);
        this.LB = h9.j.BH(bool);
        this.LC = h9.j.BH(bool);
        this.LD = h9.j.BH(bool);
        this.LF = h9.j.BH(bool);
        this.LG = h9.j.BH(bool);
        this.LJ = new h9.cf(0);
        this.LK = h9.j.BH(Boolean.valueOf(VB() != null));
        this.LL = h9.j.BH(bool);
        this.LM = h9.j.BH(bool);
        this.LN = h9.j.BH(bool);
        this.LP = h9.j.BH(bool);
        this.LQ = h9.j.BH(bool);
        this.LR = h9.j.BH(bool);
        this.LS = h9.j.BH(bool);
        this.LV = h9.j.BH(null);
        this.LW = h9.j.BH(bool);
        this.M2 = h9.j.BH(bool);
        pp ppVarVB = VB();
        pn pnVarC = ppVarVB != null ? ppVarVB.C() : null;
        pk pkVar = pnVarC instanceof pk ? (pk) pnVarC : null;
        String str2 = pkVar != null ? pkVar.B : null;
        this.M3 = h9.j.BH(str2 != null ? new k32.d5(str2) : null);
        this.M8 = h9.j.BH(bool);
        this.MB = h9.j.BH(null);
        this.MC = h9.j.BH(null);
        this.MD = h9.j.BH(null);
        this.MH = p93.v.D(0);
        g21.k kVar = k3Var.B;
        k2.C.getClass();
        this.MK = new e37.cq(g21.p.N(kVar, k2.L()));
        this.MM = h9.j.BH(null);
        this.MN = h9.j.BH(bool);
        this.MQ = h9.j.BH(null);
        this.MR = h9.j.BH(null);
        this.N0 = new h9.cf(0);
        lw lwVar = (lw) m3Var.L.remove(new lz(TQ(), V4()));
        this.N1 = lwVar;
        this.N2 = lwVar != null;
        pp ppVarVB2 = VB();
        if (ppVarVB2 == null || (str = ppVarVB2.Q) == null) {
            String str3 = lwVar != null ? lwVar.B : null;
            str3 = str3 == null ? "" : str3;
            String str4 = lwVar != null ? lwVar.D : null;
            q1 q1Var = lwVar != null ? lwVar.F : null;
            if (lwVar != null) {
                z = lwVar.G;
            }
            if (lwVar != null) {
                z8 = lwVar.H;
            }
            hrVar = new hr(str3, str4, q1Var, z, z8, lwVar != null ? lwVar.J : null);
        } else {
            hrVar = new hr(str, ppVarVB2.R, ppVarVB2.S, ppVarVB2.T, ppVarVB2.V, ppVarVB2.W);
            ppVarVB2.Q = null;
            ppVarVB2.R = null;
            ppVarVB2.S = null;
            ppVarVB2.T = false;
            ppVarVB2.V = false;
            ppVarVB2.W = null;
        }
        String str5 = hrVar.B;
        this.N3 = new g3.w(str5, 2);
        gg ggVar = new gg(this, (byte) 2);
        gg ggVar2 = new gg(this, (byte) 5);
        c63.d dVar = new c63.d();
        dVar.CF = ggVar;
        dVar.CG = ggVar2;
        dVar.CH = new ArrayList();
        this.N4 = dVar;
        this.N5 = h9.dl.C(new gg(this, (byte) 6));
        this.N6 = h9.j.BH((q1) hrVar.G);
        this.N8 = hrVar.D;
        byte b = 0;
        this.NB = new h9.cf(0);
        this.NC = h9.j.BH(null);
        this.ND = h9.j.BH(null);
        this.NG = h9.j.BH(bool);
        this.NH = h9.j.BH(null);
        this.NJ = h9.dl.C(new gg(this, (byte) 7));
        lb lbVar = new lb(hrVar.F);
        this.NK = lbVar;
        d54.n9 n9Var = new d54.n9(p79.x.D1(str5) ? Boolean.TRUE : (Boolean) hrVar.H, !p79.x.D1(str5));
        this.NL = n9Var;
        byte b44 = 3;
        this.NM = new g3.b(new lc(lbVar, n9Var, b), new d2(this, b44));
        this.NN = h9.j.BH(null);
        this.NP = new h9.cf(0);
        this.NQ = h9.j.BH(null);
        this.NR = h9.j.BH(bool);
        this.NS = h9.dl.C(new sj(this, (byte) 25));
        byte b56 = 26;
        int i = 0;
        this.NT = new m06.d(new sj(this, b56), new fm(b, cVar, null, "", "7470168de58f", i, (byte) 2), new fn(jVar, j73.j.class, "peekFadesDictatedWordsQuickly", "getPeekFadesDictatedWordsQuickly()Z", i, (byte) 4));
        this.NV = h9.dl.C(new sj(this, (byte) 27));
        this.NW = h9.j.BH(null);
        this.NX = hrVar.C;
        this.NZ = h9.j.BH(S5().CJ());
        this.P0 = new c63.d(nbVar, k3Var, new sj(this, (byte) 28));
        this.P4 = new j77.q();
        this.P5 = f89.p.L(3);
        byte b78 = 13;
        this.P7 = new c26.b5(b78);
        j7 j7Var = new j7(this);
        this.PB = j7Var;
        this.PC = new j77.c3(j7Var, this.CF, jVar, c9Var, new o98.d(this));
        this.PD = jg.CF;
        this.PF = h9.j.BH(bool);
        this.PG = h9.j.BH(j77.f9.Elsewhere);
        this.PH = h9.j.BH(bool);
        this.PJ = h9.j.BH(bool);
        this.PK = h9.j.BH(null);
        this.PL = h9.j.BH(new e22.k((byte) 16));
        this.PQ = new d37.db(b56);
        ccVar.G(TQ(), this, new sj(this, (byte) 29));
        this.PS = new d37.db(b56);
        this.PT = new d37.db(b56);
        this.PV = new d37.db(b56);
        this.PZ = h9.j.BH(bool);
        h9.bs bsVar = h9.bs.CL;
        byte b88 = 1;
        this.Q0 = new h9.b3(bsVar, new gc(this, b88));
        this.Q1 = h9.j.BH(null);
        this.Q2 = bool;
        this.Q3 = h9.j.BH(Boolean.valueOf(S5().D3()));
        byte b100 = 6;
        this.Q4 = new g12.s(this.CF, (d98.fs) null, b100);
        gc gcVar = new gc(this, (byte) 2);
        this.Q5 = gcVar;
        gc gcVar2 = new gc(this, b44);
        this.Q6 = gcVar2;
        gc gcVar3 = new gc(this, (byte) 4);
        this.Q7 = gcVar3;
        ((e38.cm) RN().B).BW = gcVar;
        RN().B2 = gcVar2;
        ((e38.cm) RN().B).BX = gcVar3;
        byte b101 = 2;
        p90.b9.BF(this.CF, null, 0, new f6(this, null == true ? 1 : 0, b101), 3);
        p90.b9.BF(this.CF, null, 0, new gr(this, null), 3);
        byte b102 = 5;
        byte b103 = 7;
        p93.v.BF(new p93.b5(h9.j.BX(new gc(this, b102)), new f6(this, null == true ? 1 : 0, b103), b44), this.CF);
        p93.v.BF(new p93.b5(new f9(h9.j.BX(new gc(this, b100)), this, b88), new gh(this, (byte) 8), b44), this.CF);
        p93.v.BF(new p93.b5(new d45.cc(h9.j.BX(new gc(this, b103)), b101), new gh(this, null == true ? 1 : 0), b44), this.CF);
        RN().getClass();
        p90.b9.BF(this.CF, null, 0, new gk(this, null == true ? 1 : 0, null == true ? 1 : 0), 3);
        byte b104 = 9;
        byte b105 = 12;
        p93.v.BF(new p93.b5(new d50.bm(g10.b.F(new gc(this, b104)), b105), new gl(this, null == true ? 1 : 0), b44), this.CF);
        byte b106 = 10;
        p93.v.BF(new p93.b5(new d47.d9(p93.v.B2(g10.b.F(new gc(this, b106)), 1), b44), new gh(this, b88), b44), this.CF);
        byte b107 = 11;
        p93.v.BF(new p93.b5(p93.v.B2(g10.b.F(new gc(this, b107)), 1), new gh(this, b101), b44), this.CF);
        byte b108 = 4;
        p93.v.BF(new p93.b5(new d47.d9(p93.v.B2(h9.j.BX(new gc(this, b105)), 1), b108), new gh(this, b44), b44), this.CF);
        byte b109 = 17;
        p93.v.BF(new p93.b5(new i33.b5(g10.b.F(new gc(this, b78)), (byte) 17), new gh(this, b108), b44), p90.b9.BH(this.CF, jVar2.D()));
        p93.v.BF(new p93.b5(new i33.b5(h9.j.BX(new gc(this, (byte) 14)), (byte) 17), new gh(this, b102), b44), p90.b9.BH(this.CF, jVar2.D()));
        byte b110 = 15;
        p93.v.BF(new p93.b5(new d50.bm(g10.b.F(new gc(this, b110)), b78), new gn(this, null == true ? 1 : 0, null == true ? 1 : 0), b44), this.CF);
        if (S5().D3()) {
            p90.b9.BF(this.CF, null, 0, new d98.rr(this, b88), 3);
        }
        p93.v.BF(new p93.b5(new d50.bm(g10.b.F(new gc(this, (byte) 16)), (byte) 14), new gn(this, null == true ? 1 : 0, b88), b44), this.CF);
        p93.v.BF(new p93.b5(new d50.bm(g10.b.F(new gc(this, b109)), b110), new gn(this, null == true ? 1 : 0, (byte) 2), b44), this.CF);
        p93.v.BF(new p93.b5(new jt(p93.v.B2(g10.b.F(new gc(this, (byte) 19)), 1), this, null == true ? 1 : 0), new gn(this, null == true ? 1 : 0, b44), b44), this.CF);
        k26.b bVarW2 = W2();
        if (bVarW2 != null && WS(bVarW2)) {
            e37.cc ccVar2 = this.KG;
            String strTQ = TQ();
            e59.h hVar2 = ccVar2.B;
            if (hVar2 != null) {
                hVar2.BT(hVar2.V, strTQ, true, false);
            }
        }
        String strV3 = V3();
        if (strV3 != null) {
            p93.v.BF(new p93.b5(new i33.b5(g10.b.F(new gc(this, (byte) 20)), (byte) 17), new gq(this, strV3, null == true ? 1 : 0, null == true ? 1 : 0), b44), this.CF);
            p93.v.BF(new p93.b5(new i33.b5(g10.b.F(new gc(this, (byte) 21)), (byte) 17), new gq(this, strV3, null == true ? 1 : 0, b88), b44), this.CF);
        }
        ZZ(true);
        if (this.CG.J) {
            p93.v.BF(new p93.b5(g10.b.F(new gc(this, (byte) 22)), new f6(this, null == true ? 1 : 0, b44), b44), this.CF);
        }
        this.KZ.BF();
        nb nbVar2 = this.CG;
        if (nbVar2.J && nbVar2.K == rs.CF) {
            p90.b9.BF(this.CF, null, 0, new c69.c(this, null == true ? 1 : 0, b44), 3);
        }
        if (this.CG.J) {
            p93.v.BF(new p93.b5(new i33.b5(g10.b.F(new gc(this, (byte) 23)), (byte) 17), new f6(this, null == true ? 1 : 0, b108), b44), this.CF);
        }
        if (this.CG.J) {
            p93.v.BF(new p93.b5(new i33.b5(g10.b.F(new gc(this, (byte) 24)), (byte) 17), new f6(this, null == true ? 1 : 0, (byte) 5), b44), this.CF);
        }
        int i24 = 2;
        p93.v.BF(new p93.b5(new p93.b5(new d50.bm(g10.b.F(new gc(this, (byte) 25)), (byte) 8), new f6(this, null == true ? 1 : 0, b100), b44), new bk3(b106, i24, null == true ? 1 : 0)), this.CF);
        p93.v.BF(new p93.b5(new p93.b5(new d50.bm(g10.b.F(new gc(this, (byte) 26)), b104), new gl(this, b88), b44), new bk3(b107, i24, null == true ? 1 : 0)), this.CF);
        p93.v.BF(new p93.b5(new p93.b5(p93.v.B0(new i33.b5(h9.j.BX(new gc(this, (byte) 27)), (byte) 17)), new bk3((byte) 12, i24, null == true ? 1 : 0), b88), new gh(this, b100), b44), this.CF);
        p70.b7 b7Var = new p70.b7();
        p70.b2 b2Var2 = new p70.b2();
        byte b111 = 7;
        p93.v.BF(new p93.b5(new c13.p(new jt(p93.v.B2(new d54.d1(new p93.b5(g10.b.F(new gc(this, (byte) 28)), new d48.cq((Object) b2Var2, (Object) this, (Object) b7Var, (p58.f) null, (byte) 3), b44), this, b104), 1), this, b88), b111), new bn5(this, b2Var2, null == true ? 1 : 0, b106), b44), this.CF);
        byte b112 = 8;
        p93.v.BF(new p93.b5(new d50.bm(g10.b.F(new gd(this, null == true ? 1 : 0)), b106), new f6(this, null == true ? 1 : 0, b112), b44), this.CF);
        p90.b9.BF(this.CF, null, 0, new gk(this, null == true ? 1 : 0, b88), 3);
        p93.v.BF(new p93.b5(new d50.bm(g10.b.F(new gd(this, b88)), b107), new gh(this, b111), b44), this.CF);
        this.QG = p51.j.D(new gd(this, (byte) 2));
        this.QH = new h9.b3(bsVar, new gd(this, b44));
        this.QJ = new h9.b3(bsVar, new gd(this, (byte) 4));
        this.QK = new h9.b3(bsVar, new gd(this, (byte) 5));
        this.QL = new h9.b3(bsVar, new gd(this, b100));
        this.QM = new h9.b3(bsVar, new gd(this, b111));
        this.QN = new h9.b3(bsVar, new gd(this, b112));
        this.QP = new h9.b3(bsVar, new gd(this, b104));
        this.QQ = g10.b.B(new gd(this, b107));
        this.QR = g10.b.B(new gd(this, (byte) 12));
        this.QS = new h9.b3(bsVar, new gd(this, (byte) 13));
        this.QT = g10.b.C(new gd(this, (byte) 14));
        byte b113 = 15;
        this.QV = g10.b.B(new gd(this, b113));
        this.QW = g10.b.C(new gd(this, (byte) 16));
        this.QX = g10.b.B(new gd(this, b109));
        this.QZ = g10.b.B(new gd(this, (byte) 18));
        this.R0 = h9.j.BH(null);
        this.R1 = m90.jm.B(-1, 0, null, 6);
        this.R3 = new h9.b3(bsVar, new gd(this, (byte) 19));
        p93.v.BF(new p93.b5(g10.b.F(new gd(this, (byte) 20)), new f6(this, null == true ? 1 : 0, b104), b44), this.CF);
        p93.v.BF(new p93.b5(g10.b.F(new gd(this, (byte) 22)), new f6(this, null == true ? 1 : 0, b106), b44), this.CF);
        this.R4 = new Object();
        p93.v.BF(new p93.b5(g10.b.F(new gd(this, (byte) 23)), new f6(this, null == true ? 1 : 0, b107), b44), p90.b9.BH(this.CF, jVar2.D()));
        this.R5 = new h9.b3(bsVar, new gd(this, (byte) 24));
        this.R6 = new h9.b3(bsVar, new gd(this, (byte) 25));
        this.R7 = h9.dl.C(new gd(this, (byte) 26));
        this.R8 = g10.b.B(new gd(this, (byte) 27));
        this.R9 = g10.b.B(new gd(this, (byte) 28));
        this.RC = new h9.cf(0);
        this.RD = h9.j.BH(null);
        this.RF = new h9.b3(bsVar, new gd(this, (byte) 29));
        this.RG = new h9.b3(bsVar, new gg(this, null == true ? 1 : 0));
        this.RH = jr.CG;
        this.RJ = new h9.cf(0);
        if (!SJ().isEmpty()) {
            p90.b9.BF(this.CF, null, 0, new gj(this, b88), 3);
        }
        this.RK = S5().X();
        this.RL = new p5(new n00.d(this, b113), this.CF, jVar2, this.CJ.D(TQ(), V4()));
        lw lwVar2 = this.N1;
        this.RT = lwVar2 != null ? lwVar2.C : null;
        fm fmVar = new fm(null == true ? 1 : 0, this, null, "", "4bf389922753", i, (byte) 3);
        fm fmVar2 = new fm(null == true ? 1 : 0, this, null, "", "b25f6ffa34f1", 0, (byte) 4);
        e37.c0 c0Var = new e37.c0();
        c0Var.D = fmVar;
        c0Var.F = fmVar2;
        c0Var.G = h9.j.BH(null);
        this.RX = c0Var;
        p93.v.BF(new p93.b5(g10.b.F(new gg(this, (byte) 1)), new f6(this, null == true ? 1 : 0, (byte) 12), b44), this.CF);
        this.RZ = bc_Var;
        byte b114 = 4;
        p93.v.BF(new p93.b5(g10.b.F(new gg(this, b44)), new gn(this, null == true ? 1 : 0, b114), b44), this.CF);
        this.S2 = new h9.b3(bsVar, new gg(this, b114));
        this.S3 = h9.j.BH(bool);
    }

    public static /* synthetic */ void B07(k0 k0Var, d98.h7 h7Var, int i) {
        if ((i & 2) != 0) {
            h7Var = null;
        }
        k0Var.B06(h7Var, false);
    }

    public static e37.br B10(k0 k0Var) {
        String strV1 = k0Var.S0().B;
        if (strV1 == null) {
            strV1 = k0Var.V1();
        }
        return k0Var.B09(strV1);
    }

    public static void B24(k0 k0Var, e37.j jVar) {
        PB(k0Var, false, new d38.x((Object) k0Var, (Object) jVar, k0Var.XP(), (byte) 22), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r3 == r4) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object B29(boolean r6, e32.k0 r7, e37.bt r8, e37.j r9, c67.s r10) {
        /*
            java.lang.Object r3 = r10.CG
            p51.j.F(r3)
            byte r0 = r10.CH
            r2 = 1
            if (r0 == 0) goto L11
            java.lang.Object r9 = r10.CJ
            e37.j r9 = (e37.j) r9
            if (r0 != r2) goto L37
            return r3
        L11:
            p59.b r4 = p59.b.CF
            if (r6 == 0) goto L29
            p90.b4 r0 = r7.KJ
            d38.p r1 = new d38.p
            r3 = 0
            r5 = 6
            r1.<init>(r7, r8, r3, r5)
            r10.CJ = r3
            r10.CH = r2
            java.lang.Object r10 = p90.b9.BX(r0, r1, r10)
            if (r10 == r4) goto L36
            return r10
        L29:
            e37.bw r7 = r7.KF
            r10.CJ = r9
            r0 = 2
            r10.CH = r0
            java.lang.Object r3 = r7.T(r8, r10)
            if (r3 != r4) goto L37
        L36:
            return r4
        L37:
            e37.j r3 = (e37.j) r3
            if (r3 == 0) goto L3c
            r9 = r3
        L3c:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            p51.k r1 = new p51.k
            r1.<init>(r9, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.B29(boolean, e32.k0, e37.bt, e37.j, c67.s):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:102:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:106:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:109:0x02f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:112:0x0300  */
    /* JADX WARN: Code duplicated, block: B:114:0x0306  */
    /* JADX WARN: Code duplicated, block: B:121:0x0316  */
    /* JADX WARN: Code duplicated, block: B:126:0x0322 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x0334  */
    /* JADX WARN: Code duplicated, block: B:135:0x0338  */
    /* JADX WARN: Code duplicated, block: B:138:0x033e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:150:0x035c  */
    /* JADX WARN: Code duplicated, block: B:153:0x036a  */
    /* JADX WARN: Code duplicated, block: B:173:0x0413 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:176:0x0419  */
    /* JADX WARN: Code duplicated, block: B:180:0x0429  */
    /* JADX WARN: Code duplicated, block: B:182:0x042d  */
    /* JADX WARN: Code duplicated, block: B:185:0x0446  */
    /* JADX WARN: Code duplicated, block: B:189:0x0462  */
    /* JADX WARN: Code duplicated, block: B:192:0x046a  */
    /* JADX WARN: Code duplicated, block: B:195:0x0471 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:199:0x049e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:201:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:204:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:205:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:207:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:209:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:213:0x04df  */
    /* JADX WARN: Code duplicated, block: B:219:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:220:0x0504  */
    /* JADX WARN: Code duplicated, block: B:223:0x050b  */
    /* JADX WARN: Code duplicated, block: B:224:0x0513  */
    /* JADX WARN: Code duplicated, block: B:227:0x051a  */
    /* JADX WARN: Code duplicated, block: B:233:0x0530 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x0532  */
    /* JADX WARN: Code duplicated, block: B:236:0x0536  */
    /* JADX WARN: Code duplicated, block: B:247:0x0571 A[LOOP:1: B:245:0x056b->B:247:0x0571, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:251:0x058d  */
    /* JADX WARN: Code duplicated, block: B:256:0x05a7 A[LOOP:3: B:255:0x05a5->B:256:0x05a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:258:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:260:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:262:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:264:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:266:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:271:0x05de  */
    /* JADX WARN: Code duplicated, block: B:274:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:276:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:286:0x0617 A[EDGE_INSN: B:286:0x0617->B:287:0x0619 BREAK  A[LOOP:4: B:281:0x05fe->B:511:?]] */
    /* JADX WARN: Code duplicated, block: B:290:0x062a  */
    /* JADX WARN: Code duplicated, block: B:295:0x0661  */
    /* JADX WARN: Code duplicated, block: B:302:0x0676  */
    /* JADX WARN: Code duplicated, block: B:303:0x0680  */
    /* JADX WARN: Code duplicated, block: B:306:0x068b  */
    /* JADX WARN: Code duplicated, block: B:308:0x0695  */
    /* JADX WARN: Code duplicated, block: B:310:0x069b  */
    /* JADX WARN: Code duplicated, block: B:313:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:318:0x06be  */
    /* JADX WARN: Code duplicated, block: B:320:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:323:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:326:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:329:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:332:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:335:0x0701 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:337:0x0705  */
    /* JADX WARN: Code duplicated, block: B:341:0x0740  */
    /* JADX WARN: Code duplicated, block: B:344:0x0750 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:345:0x0752  */
    /* JADX WARN: Code duplicated, block: B:348:0x075c  */
    /* JADX WARN: Code duplicated, block: B:350:0x0766  */
    /* JADX WARN: Code duplicated, block: B:353:0x076a  */
    /* JADX WARN: Code duplicated, block: B:355:0x076e  */
    /* JADX WARN: Code duplicated, block: B:357:0x0779  */
    /* JADX WARN: Code duplicated, block: B:360:0x0780  */
    /* JADX WARN: Code duplicated, block: B:362:0x0784  */
    /* JADX WARN: Code duplicated, block: B:365:0x078d  */
    /* JADX WARN: Code duplicated, block: B:367:0x0791 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:368:0x0793  */
    /* JADX WARN: Code duplicated, block: B:372:0x079c  */
    /* JADX WARN: Code duplicated, block: B:374:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:377:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:380:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:385:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:388:0x07c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:392:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:394:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:397:0x07db  */
    /* JADX WARN: Code duplicated, block: B:400:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:404:0x07ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:408:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:411:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:413:0x0805 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:414:0x0807 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:419:0x0810  */
    /* JADX WARN: Code duplicated, block: B:421:0x0816  */
    /* JADX WARN: Code duplicated, block: B:423:0x081d  */
    /* JADX WARN: Code duplicated, block: B:425:0x0858  */
    /* JADX WARN: Code duplicated, block: B:427:0x085c  */
    /* JADX WARN: Code duplicated, block: B:428:0x085f  */
    /* JADX WARN: Code duplicated, block: B:431:0x0869  */
    /* JADX WARN: Code duplicated, block: B:433:0x0870  */
    /* JADX WARN: Code duplicated, block: B:438:0x087a  */
    /* JADX WARN: Code duplicated, block: B:440:0x087d  */
    /* JADX WARN: Code duplicated, block: B:441:0x087f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:442:0x0881  */
    /* JADX WARN: Code duplicated, block: B:444:0x0887  */
    /* JADX WARN: Code duplicated, block: B:447:0x088f  */
    /* JADX WARN: Code duplicated, block: B:449:0x0895  */
    /* JADX WARN: Code duplicated, block: B:453:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:455:0x08a7  */
    /* JADX WARN: Code duplicated, block: B:457:0x08ab  */
    /* JADX WARN: Code duplicated, block: B:460:0x08c6  */
    /* JADX WARN: Code duplicated, block: B:462:0x08d2  */
    /* JADX WARN: Code duplicated, block: B:466:0x08e4  */
    /* JADX WARN: Code duplicated, block: B:473:0x099a A[PHI: r6 r7 r9 r10 r12 r13 r14 r15 r39 r40 r42 r43 r44 r45 r46 r47 r48 r49 r50 r51 r52 r53 r54 r55 r57 r58 r59 r60 r61
      0x099a: PHI (r6v3 boolean) = (r6v1 boolean), (r6v4 boolean) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r7v3 boolean) = (r7v1 boolean), (r7v4 boolean) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r9v3 e37.j) = (r9v1 e37.j), (r9v4 e37.j) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r10v3 e32.k0) = (r10v1 e32.k0), (r10v4 e32.k0) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r12v6 int) = (r12v3 int), (r12v7 int) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r13v3 e37.j) = (r13v1 e37.j), (r13v4 e37.j) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r14v3 boolean) = (r14v1 boolean), (r14v4 boolean) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r15v3 boolean) = (r15v1 boolean), (r15v4 boolean) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r39v3 e37.j) = (r39v1 e37.j), (r39v4 e37.j) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r40v3 int) = (r40v1 int), (r40v4 int) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r42v4 ??) = (r42v2 ??), (r42v5 ??) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r43v3 int) = (r43v1 int), (r43v4 int) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r44v3 int) = (r44v1 int), (r44v4 int) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r45v3 int) = (r45v1 int), (r45v4 int) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r46v3 int) = (r46v1 int), (r46v4 int) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r47v3 int) = (r47v1 int), (r47v4 int) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r48v3 int) = (r48v1 int), (r48v4 int) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r49v3 int) = (r49v1 int), (r49v4 int) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r50v1 boolean) = (r50v0 boolean), (r50v2 boolean) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r51v3 int) = (r51v1 int), (r51v4 int) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r52v3 int) = (r52v1 int), (r52v4 int) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r53v3 int) = (r53v1 int), (r53v4 int) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r54v3 int) = (r54v1 int), (r54v4 int) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r55v3 int) = (r55v1 int), (r55v4 int) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r57v3 int) = (r57v1 int), (r57v4 int) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r58v3 boolean) = (r58v1 boolean), (r58v4 boolean) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r59v3 boolean) = (r59v1 boolean), (r59v4 boolean) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r60v3 boolean) = (r60v1 boolean), (r60v4 boolean) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r61v3 boolean) = (r61v1 boolean), (r61v4 boolean) binds: [B:459:0x08c4, B:472:0x0992] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:475:0x09a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:478:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:480:0x09ac A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:491:0x09c4  */
    /* JADX WARN: Code duplicated, block: B:498:0x0453 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:500:0x0440 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:504:0x0597 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:506:0x0589 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:513:0x0639 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:515:0x0624 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:517:0x06b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:518:0x06be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:519:? A[LOOP:6: B:311:0x069f->B:519:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0270  */
    /* JADX WARN: Code duplicated, block: B:72:0x028b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0292  */
    /* JADX WARN: Code duplicated, block: B:76:0x0298  */
    /* JADX WARN: Code duplicated, block: B:80:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:83:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:87:0x02b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x02be  */
    /* JADX WARN: Code duplicated, block: B:92:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:95:0x02d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:98:0x02de  */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x03ed, code lost:
    
        if (B53(r10, r17, null, false, null, null, 0, r87, 126) == r56) goto L493;
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x097c, code lost:
    
        if (r0 != r56) goto L469;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x0a5e, code lost:
    
        if (B53(r10, r17, null, false, null, null, 0, r87, 126) == r56) goto L493;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0203, code lost:
    
        if (r0 != r56) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x025e, code lost:
    
        if (r0 == r56) goto L493;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:100:0x02e4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:133:0x0334, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:355:0x076e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:392:0x07cf, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:421:0x0816, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x028b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v238 */
    /* JADX WARN: Type inference failed for: r18v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r21v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r42v0 */
    /* JADX WARN: Type inference failed for: r42v1 */
    /* JADX WARN: Type inference failed for: r42v10 */
    /* JADX WARN: Type inference failed for: r42v2 */
    /* JADX WARN: Type inference failed for: r42v4 */
    /* JADX WARN: Type inference failed for: r42v5 */
    /* JADX WARN: Type inference failed for: r42v6 */
    /* JADX WARN: Type inference failed for: r42v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object B30(e37.j r62, e32.k0 r63, p69.g r64, p51.k r65, c70.fb r66, java.lang.String r67, boolean r68, boolean r69, e37.j r70, e37.j r71, e37.j r72, boolean r73, p70.b2 r74, p70.b6 r75, e37.j r76, java.util.List r77, boolean r78, e37.bt r79, boolean r80, boolean r81, boolean r82, e37.j r83, boolean r84, p70.b2 r85, p69.g r86, e32.jn r87) {
        /*
            Method dump skipped, instruction units count: 2661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.B30(e37.j, e32.k0, p69.g, p51.k, c70.fb, java.lang.String, boolean, boolean, e37.j, e37.j, e37.j, boolean, p70.b2, p70.b6, e37.j, java.util.List, boolean, e37.bt, boolean, boolean, boolean, e37.j, boolean, p70.b2, p69.g, e32.jn):java.lang.Object");
    }

    public static final Object B31(e37.j jVar, k0 k0Var, p69.g gVar, p51.k kVar, c70.fb fbVar, String str, boolean z, boolean z8, e37.j jVar2, e37.j jVar3, e37.j jVar4, boolean z10, p70.b2 b2Var, p70.b6 b6Var, e37.j jVar5, List list, boolean z11, e37.bt btVar, boolean z12, boolean z13, boolean z14, e37.j jVar6, boolean z15, p70.b2 b2Var2, p69.g gVar2, p58.f fVar) {
        return B30(jVar, k0Var, gVar, kVar, fbVar, str, z, z8, jVar2, jVar3, jVar4, z10, b2Var, b6Var, jVar5, list, z11, btVar, z12, z13, z14, jVar6, z15, b2Var2, gVar2, new jn(fVar));
    }

    public static final boolean B38(k0 k0Var) {
        return (k0Var.PC.X() || k0Var.Z0() || k0Var.Z5() || k0Var.M5 != null || k0Var.XH() || k0Var.WD() || ((Number) k0Var.MH.getValue()).intValue() != 0 || k0Var.XD() || !((Boolean) k0Var.RN().T.getValue()).booleanValue() || !p70.q.H(PN(k0Var, null, 3), k0Var.ML)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0075  */
    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    /* JADX WARN: Code duplicated, block: B:34:0x008f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00df  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:63:0x0102  */
    /* JADX WARN: Code duplicated, block: B:67:0x0117  */
    /* JADX WARN: Code duplicated, block: B:70:0x011b  */
    /* JADX WARN: Code duplicated, block: B:72:0x011f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0134  */
    /* JADX WARN: Code duplicated, block: B:84:0x015c A[Catch: all -> 0x001e, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x001e, blocks: (B:8:0x0019, B:84:0x015c), top: B:105:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0161 A[Catch: all -> 0x0187, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0187, blocks: (B:82:0x0155, B:86:0x0161), top: B:102:0x0155 }] */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x017b, code lost:
    
        if (ZN(r14, r1, r2, null, null, false, false, null, r15, 124) == r10) goto L90;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object B39(e32.k0 r14, d98.m1 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.B39(e32.k0, d98.m1):java.lang.Object");
    }

    public static /* synthetic */ void B43(k0 k0Var, pp ppVar, int i, Long l, int i24) {
        if ((i24 & 4) != 0) {
            l = null;
        }
        k0Var.B42(ppVar, i, l, null);
    }

    public static Object B53(k0 k0Var, e37.j jVar, String str, boolean z, e37.br brVar, c84.d dVar, long j, p58.f fVar, int i) {
        if ((i & 2) != 0) {
            str = k0Var.S9();
        }
        if ((i & 4) != 0) {
            z = false;
        }
        boolean z8 = (i & 8) == 0;
        if ((i & 16) != 0) {
            brVar = null;
        }
        if ((i & 32) != 0) {
            dVar = null;
        }
        if ((i & 64) != 0) {
            j = k0Var.MK.G;
        }
        k0Var.getClass();
        long j30 = j;
        c84.d dVar2 = dVar;
        return k0Var.B52(jVar, str, z, z8, brVar, dVar2, j30, new j2(k0Var, fVar, (byte) 5));
    }

    public static q1 BB0(ht htVar, hq hqVar) {
        c84.cd cdVarC = null;
        if (hqVar != null) {
            if (p79.x.D1(hqVar.D())) {
                hqVar = null;
            }
            if (hqVar != null) {
                cdVarC = hqVar.C();
            }
        }
        if (cdVarC == c84.cd.CM && !(htVar.C() instanceof px)) {
            return q0.CH;
        }
        q1 q1VarC = htVar.C();
        if (q1VarC != null) {
            return q1VarC;
        }
        if (cdVarC == c84.cd.K0) {
            return pz.CH;
        }
        return null;
    }

    public static final boolean BB8(k0 k0Var) {
        return (!k0Var.SR() || k0Var.Z0() || k0Var.Z5() || k0Var.Z8() || k0Var.M5 != null || k0Var.VB() != null || k0Var.PC.X() || k0Var.XH() || k0Var.SQ() || k0Var.S3() != null || ((Number) k0Var.MH.getValue()).intValue() != 0 || k0Var.XD()) ? false : true;
    }

    public static String BC5(pp ppVar, String str) {
        if (ppVar.H()) {
            return str;
        }
        List listT = p52.v.T(ppVar.B, str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listT) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return p52.b2.C9(arrayList, "\n\n", null, null, null, 62);
    }

    public static String BD5(String str, String str2) {
        return !p79.x.D1(str) ? e8.l.X(p79.x.FJ(str).toString(), "\n\n", str2) : str2;
    }

    public static p90.cx P1(k0 k0Var, q41.bf bfVar, c70.df dfVar, String str, boolean z, e19.c5 c5Var, int i) {
        bq bqVar = new bq((byte) 8);
        if ((i & 32) != 0) {
            z = false;
        }
        p69.b bqVar2 = c5Var;
        if ((i & 64) != 0) {
            bqVar2 = new bq((byte) 9);
        }
        k0Var.RX.K(null);
        return p90.b9.BF(k0Var.CF, null, 0, new d68.kc(k0Var, bfVar, dfVar, bqVar, str, z, bqVar2), 3);
    }

    public static void P5(k0 k0Var, String str, boolean z, int i) {
        boolean z8 = (i & 2) == 0;
        if ((i & 4) != 0) {
            z = false;
        }
        k0Var.getClass();
        k0Var.RX.D(new d52.cn((Object) k0Var, (Object) new d38.x(z, (Object) k0Var, (Object) str, (byte) 23), (Object) new e29.w(str, (byte) 6), z8, (byte) 21));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    public static void P9(k0 k0Var, String str, String str2, List list, d98.h9 h9Var, String str3, d08.bf bfVar, int i) {
        d08.bf bfVar2;
        boolean z;
        boolean z8 = (i & 8) == 0;
        Object c3Var = h9Var;
        if ((i & 16) != 0) {
            c3Var = new c72.c3((byte) 16);
        }
        k0Var.getClass();
        h9.cf cfVar = k0Var.NB;
        if (!p79.x.D1(str)) {
            if (k0Var.SS()) {
                z = k0Var.VD() == null;
            }
            k0Var.QB = z;
            try {
                k0Var.RX.D(new g9(k0Var, str, (byte) 2));
                k0Var.QB = false;
                k0Var.N7 = p79.x.FG(str).toString();
                k0Var.NK.B();
                k0Var.NL.F(str);
            } catch (Throwable th) {
                k0Var.QB = false;
                throw th;
            }
        }
        boolean zH = p70.q.H(k0Var.VD(), new px(str2));
        if (!zH || (bfVar2 = k0Var.N9) == null) {
            k0Var.N9 = bfVar;
            bfVar2 = bfVar;
        }
        if (!zH) {
            k0Var.BC8(2, bfVar2);
        }
        k0Var.B82(new px(str2));
        k0Var.N8 = false;
        b01.c cVar = new b01.c(k0Var, str2, str3, bfVar);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            q41.bf bfVar3 = (q41.bf) it.next();
            cfVar.P(cfVar.N() + 1);
            p90.b9.BF(k0Var.CF, null, 0, new d54.mm((Object) k0Var, (Object) bfVar3, z8, c3Var, (Object) cVar, (byte) 3), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:17:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    public static Object PB(k0 k0Var, boolean z, p69.b bVar, int i) {
        h6 h6VarB41;
        Object objInvoke;
        n4.br brVar;
        h6 h6VarF;
        int i24;
        String str;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z8 = (i & 2) == 0;
        m06.d dVar = k0Var.NT;
        g3.w wVar = k0Var.N3;
        boolean zQ5 = k0Var.Q5();
        j77.ff ffVarWQ = k0Var.WQ();
        if (ffVarWQ == null) {
            h6VarB41 = k0Var.B41();
            if (h6VarB41 == null) {
                objInvoke = bVar.invoke();
            } else {
                try {
                    objInvoke = bVar.invoke();
                    if (k0Var.XM()) {
                        String string = wVar.G().CH.toString();
                        String strVZ = k0Var.VZ();
                        brVar = new n4.br(wVar.G().CJ);
                        if (!z8) {
                            brVar = null;
                        }
                        h6VarF = h6VarB41.F(string, strVZ, z, brVar);
                        i24 = h6VarF.L;
                        str = h6VarF.F;
                        if (str.length() == 0) {
                            k0Var.B77(h6VarF);
                        } else {
                            k0Var.BD8(h6VarF, str, i24, true);
                        }
                        if (str.length() > 0 && h6VarF.K) {
                            dVar.C9(i24, h6VarF.M.F());
                        }
                    }
                } catch (Throwable th) {
                    if (k0Var.XM()) {
                        String string2 = wVar.G().CH.toString();
                        String strVZ2 = k0Var.VZ();
                        n4.br brVar2 = new n4.br(wVar.G().CJ);
                        if (!z8) {
                            brVar2 = null;
                        }
                        h6 h6VarF2 = h6VarB41.F(string2, strVZ2, z, brVar2);
                        int i39 = h6VarF2.L;
                        String str2 = h6VarF2.F;
                        if (str2.length() == 0) {
                            k0Var.B77(h6VarF2);
                        } else {
                            k0Var.BD8(h6VarF2, str2, i39, true);
                        }
                        if (str2.length() > 0 && h6VarF2.K) {
                            dVar.C9(i39, h6VarF2.M.F());
                        }
                    }
                    throw th;
                }
            }
        } else {
            if (z8) {
                ffVarWQ = null;
            }
            if (ffVarWQ != null) {
                ffVarWQ.F();
                String str3 = ffVarWQ.L;
                ffVarWQ.P();
                objInvoke = bVar.invoke();
                ffVarWQ.F();
                ffVarWQ.M(str3);
            } else {
                h6VarB41 = k0Var.B41();
                if (h6VarB41 == null) {
                    objInvoke = bVar.invoke();
                } else {
                    objInvoke = bVar.invoke();
                    if (k0Var.XM()) {
                        String string3 = wVar.G().CH.toString();
                        String strVZ3 = k0Var.VZ();
                        brVar = new n4.br(wVar.G().CJ);
                        if (!z8) {
                            brVar = null;
                        }
                        h6VarF = h6VarB41.F(string3, strVZ3, z, brVar);
                        i24 = h6VarF.L;
                        str = h6VarF.F;
                        if (str.length() == 0) {
                            k0Var.B77(h6VarF);
                        } else {
                            k0Var.BD8(h6VarF, str, i24, true);
                        }
                        if (str.length() > 0) {
                            dVar.C9(i24, h6VarF.M.F());
                        }
                    }
                }
            }
        }
        if (zQ5) {
            String string4 = p79.x.FG(k0Var.BC6()).toString();
            if (string4.length() <= 0) {
                string4 = null;
            }
            k0Var.NX = string4;
        }
        return objInvoke;
    }

    /* JADX WARN: Code duplicated, block: B:146:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:158:0x021f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0264  */
    /* JADX WARN: Code duplicated, block: B:183:0x0274  */
    /* JADX WARN: Code duplicated, block: B:84:0x0147  */
    public static e37.j PN(k0 k0Var, pp ppVar, int i) {
        c84.cd cdVar;
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        c84.cd cdVar2;
        pp ppVar2 = ppVar;
        if ((i & 1) != 0) {
            ppVar2 = null;
        }
        boolean z12 = (i & 2) == 0;
        d54.n9 n9Var = k0Var.NL;
        h9.b3 b3Var = k0Var.NJ;
        g3.w wVar = k0Var.N3;
        String string = z12 ? wVar.G().CH.toString() : k0Var.BC6();
        String string2 = p79.x.FG(string).toString();
        if (ppVar2 != null && k0Var.B96(ppVar2)) {
            string2 = null;
        }
        String str = "";
        if (string2 == null) {
            string2 = "";
        }
        String strBC5 = string2;
        if (ppVar2 != null) {
            strBC5 = BC5(ppVar2, string2);
        }
        ArrayList arrayListQ4 = ppVar2 == null ? k0Var.Q4() : null;
        ArrayList arrayListBF = arrayListQ4;
        if (arrayListQ4 == null) {
            arrayListBF = ((e38.cm) k0Var.RN().B).BF();
        }
        ArrayList arrayList = new ArrayList();
        int size = arrayListBF.size();
        int i24 = 0;
        while (i24 < size) {
            Object obj = arrayListBF.get(i24);
            i24++;
            c84.cq cqVarD = e38.b3.D((e38.bq) obj);
            if (cqVarD != null) {
                arrayList.add(cqVarD);
            }
        }
        ArrayList arrayListB = arrayListQ4 != null ? e38.b3.B(arrayListQ4) : e38.b3.B(((e38.cm) k0Var.RN().B).BF());
        hm hmVarVV = k0Var.VV();
        e37.j jVar = null;
        if (hmVarVV != null) {
            if (!k0Var.B95(hmVarVV) || (z12 && !string2.equals(p79.x.FG(hmVarVV.B.D).toString()))) {
                hmVarVV = null;
            }
            if (hmVarVV != null) {
                jVar = hmVarVV.B;
            }
        }
        List listDC = (!k0Var.TM() || k0Var.XS() || k0Var.WK() || jVar != null) ? p52.b9.CF : p52.b2.DC(p52.bs.B8(k0Var.RN().B1(), k0Var.L5.D()));
        if ((strBC5.length() == 0 && arrayList.isEmpty() && arrayListB.isEmpty() && listDC.isEmpty()) || k0Var.X7()) {
            return null;
        }
        String str2 = k0Var.S0().B;
        String strVG = k0Var.VG();
        if (z12) {
            cdVar = (c84.cd) b3Var.getValue();
        } else {
            cdVar = c84.cd.CG;
            if (ppVar2 == null) {
                h6 h6VarTP = k0Var.TP();
                if (h6VarTP == null) {
                    cdVar = (c84.cd) b3Var.getValue();
                } else {
                    if (!p70.q.H(h6VarTP.G, wVar.G().CH.toString())) {
                        h6VarTP = null;
                    }
                    if (h6VarTP != null) {
                        String str3 = h6VarTP.J;
                        if (str3 != null && str3.equals(h6VarTP.B)) {
                            cdVar = c84.cd.CJ;
                        }
                    } else {
                        cdVar = (c84.cd) b3Var.getValue();
                    }
                }
            } else if (ppVar2.H() || string2.length() == 0) {
                cdVar = ppVar2.C;
            }
        }
        m7 m7VarW1 = k0Var.W1();
        String str4 = m7VarW1 != null ? m7VarW1.B : null;
        k32.d5 d5Var = str4 != null ? new k32.d5(str4) : null;
        if (ppVar2 != null) {
            d5Var = null;
        }
        String str5 = d5Var != null ? d5Var.B : null;
        m7 m7VarW2 = k0Var.W1();
        String str6 = m7VarW2 != null ? m7VarW2.C : null;
        k32.d5 d5Var2 = str6 != null ? new k32.d5(str6) : null;
        if (ppVar2 != null) {
            d5Var2 = null;
        }
        String str7 = d5Var2 != null ? d5Var2.B : null;
        m7 m7VarW3 = k0Var.W1();
        String str8 = m7VarW3 != null ? m7VarW3.F : null;
        k32.d5 d5Var3 = str8 != null ? new k32.d5(str8) : null;
        if (ppVar2 != null) {
            d5Var3 = null;
        }
        String str9 = d5Var3 != null ? d5Var3.B : null;
        String strBD = d72.nw.BD(k0Var.BB1(ppVar2 != null ? ppVar2.G : null));
        boolean zH = p70.q.H(k0Var.BB1(ppVar2 != null ? ppVar2.G : null), pz.CH);
        boolean zH2 = p70.q.H(k0Var.BB1(ppVar2 != null ? ppVar2.G : null), q0.CH);
        List listDT = arrayListQ4 != null ? p52.b2.DT(e38.b3.F(arrayListQ4)) : k0Var.RN().B2();
        String str10 = jVar != null ? jVar.N : null;
        String str11 = jVar != null ? jVar.P : null;
        if (jVar != null) {
            z = jVar.B5;
        }
        String str12 = jVar != null ? jVar.B3 : null;
        boolean zQ5 = k0Var.Q5();
        if (k0Var.NK.C()) {
            z8 = true;
        } else {
            z8 = false;
            if (ppVar2 != null && (cdVar2 = ppVar2.C) != null && c00.h.R(cdVar2)) {
                z8 = true;
            }
        }
        Boolean boolD = null;
        if (!p79.x.D1(strBC5)) {
            if (ppVar2 == null || ppVar2.H()) {
                boolD = n9Var.D();
            } else if (string2.length() == 0) {
                boolD = ppVar2.H;
            } else {
                boolD = ppVar2.B.length() == 0 ? n9Var.D() : Boolean.FALSE;
            }
        }
        if (k0Var.S5().D6()) {
            z10 = true;
        } else {
            z10 = false;
            if (ppVar2 != null && ppVar2.B()) {
                z10 = true;
            }
        }
        if (!k0Var.XG()) {
            z11 = k0Var.X8(strBC5);
        }
        boolean zDB = k0Var.S5().DB();
        boolean zBM = k0Var.S5().BM();
        String strBP = k0Var.S5().BP();
        if (string2.length() != 0) {
            for (int iCQ = p79.x.CQ(string); -1 < iCQ; iCQ--) {
                if (!m90.l2.B4(string.charAt(iCQ))) {
                    string = string.substring(iCQ + 1);
                    break;
                }
            }
            str = string;
        }
        return new e37.j(str2, strVG, strBC5, arrayList, arrayListB, cdVar, str5, str7, strBD, listDT, str10, str11, zQ5, z8, zH, listDC, boolD, z10, zH2, zDB, strBP, str, str12, str9, z, z11, zBM, 268439552);
    }

    public static /* synthetic */ e37.bt QP(k0 k0Var) {
        return k0Var.QN(k0Var.S9());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    public static boolean R7(k0 k0Var, String str, p69.b bVar, int i) {
        boolean z = (i & 2) == 0;
        boolean z8 = (i & 4) == 0;
        if ((i & 8) != 0) {
            bVar = new c72.c3((byte) 16);
        }
        if (!k0Var.RF() || ((Boolean) bVar.invoke()).booleanValue()) {
            return false;
        }
        if (z && !k0Var.S5().BN()) {
            return false;
        }
        boolean z10 = true;
        if (!z) {
            if (z8) {
                g21.k kVar = k0Var.JZ.B;
                k2.C.getClass();
                if (!g21.p.N(kVar, k2.BF())) {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
        }
        P5(k0Var, str, z10, 2);
        return true;
    }

    public static boolean WS(k26.b bVar) {
        int iOrdinal = bVar.ordinal();
        return iOrdinal == 0 || iOrdinal == 2;
    }

    public static Object ZN(k0 k0Var, c70.fb fbVar, p69.g gVar, String str, e37.bc_ bc_Var, boolean z, boolean z8, d2.br brVar, p58.f fVar, int i) {
        if ((i & 2) != 0) {
            gVar = c3.CK;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            bc_Var = e37.bc_.CF;
        }
        if ((i & 16) != 0) {
            z = true;
        }
        if ((i & 32) != 0) {
            z8 = false;
        }
        p69.g xjVar = brVar;
        if ((i & 64) != 0) {
            xjVar = new xj(gVar, (byte) 4);
        }
        k0Var.getClass();
        return k0Var.ZM(fbVar, gVar, str, bc_Var, z, z8, xjVar, new jd(k0Var, fVar));
    }

    public static /* synthetic */ void ZR(k0 k0Var) {
        hb hbVar = k0Var.M5;
        k0Var.ZQ(hbVar != null ? hbVar.B41() : null);
    }

    public static boolean ZX(e37.j jVar, e38.bq bqVar) {
        int iB6 = e19.cr.B6(bqVar);
        if (iB6 == 0) {
            return jVar.G.contains(((e38.b7) bqVar).B38());
        }
        if (iB6 != 1 && iB6 != 2) {
            o80.k.X();
            return false;
        }
        List list = jVar.F;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strMB = ((c84.cq) it.next()).MB();
                c84.cq cqVarD = e38.b3.D(bqVar);
                String strMB2 = cqVarD != null ? cqVarD.MB() : null;
                boolean zC = false;
                if (strMB2 != null) {
                    zC = k32.cp.C(strMB, strMB2);
                }
                if (zC) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void B00() {
        boolean zXM = XM();
        if (zXM) {
            this.PH.setValue(Boolean.TRUE);
        }
        Boolean bool = this.Q2;
        if (bool == null || zXM == bool.booleanValue() || !this.CG.J) {
            return;
        }
        this.Q2 = Boolean.valueOf(zXM);
        if (!zXM) {
            B01();
        }
        String strTQ = TQ();
        e59.h hVar = this.KG.B;
        if (hVar != null) {
            e59.c.C(hVar.B0, new k32.bp(strTQ), this, zXM);
        }
    }

    public final void B01() {
        Boolean boolRR;
        if (p90.b9.BC(this.CF) && this.CG.J && (boolRR = RR()) != null) {
            this.KG.H(this, TQ(), boolRR.booleanValue());
        }
    }

    public final void B02() {
        this.CM.W(this.CK.D, TQ());
    }

    public final e37.bp B03(e37.bt btVar) {
        e37.bp bpVar = btVar instanceof e37.bp ? (e37.bp) btVar : null;
        if (bpVar == null) {
            return null;
        }
        String strB = bpVar.B();
        String str = S0().B;
        if (str != null ? p70.q.H(strB, str) : false) {
            return bpVar;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        if (((e32.r4) r5.RG.getValue()) == null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List B04(java.util.List r6) {
        /*
            r5 = this;
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L90
            java.util.Set r0 = r5.WC()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L90
            java.lang.String r4 = r5.B18()
            if (r4 != 0) goto L35
            java.util.Set r0 = r5.WC()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            h9.b3 r1 = r5.RF
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = p52.b2.BQ(r0, r1)
            if (r0 == 0) goto L90
            h9.b3 r5 = r5.RG
            java.lang.Object r0 = r5.getValue()
            e32.r4 r0 = (e32.r4) r0
            if (r0 != 0) goto L90
            goto L66
        L35:
            java.util.Set r3 = r5.WC()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r0 = r3 instanceof java.util.Collection
            if (r0 == 0) goto L48
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L69
        L48:
            java.util.Iterator r3 = r3.iterator()
        L4c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L69
            java.lang.Object r0 = r3.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = k28.b.BC(r0)
            java.lang.String r1 = k28.b.BC(r4)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L4c
        L66:
            p52.b9 r0 = p52.b9.CF
            return r0
        L69:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r6 = r6.iterator()
        L72:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L8f
            java.lang.Object r0 = r6.next()
            r1 = r0
            e32.r4 r1 = (e32.r4) r1
            java.util.Set r2 = r5.WC()
            java.lang.String r1 = r1.B
            boolean r1 = r2.contains(r1)
            if (r1 != 0) goto L72
            r3.add(r0)
            goto L72
        L8f:
            return r3
        L90:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.B04(java.util.List):java.util.List");
    }

    public final void B05() {
        g31.c cVar = g31.c.CG;
        c48.m mVar = g31.l.B;
        if (mVar != null && mVar.H(cVar)) {
            mVar.J(cVar, "Claude", "Device audio permission denied");
        }
        p90.b9.BF(this.CF, null, 0, new d98.rr(this, (byte) 5), 3);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0087  */
    public final void B06(ks ksVar, boolean z) {
        boolean z8;
        String strVZ;
        if (ksVar != null) {
            WX(ksVar, true);
        }
        this.K7.setValue(ksVar);
        boolean z10 = false;
        this.P6 = false;
        d98.hc hcVar = new d98.hc(this, (byte) 9);
        e37.c0 c0Var = this.RX;
        e37.bz bzVarF = c0Var.F();
        if (bzVarF == null || !bzVarF.C) {
            hcVar.invoke();
        } else {
            c0Var.D(hcVar);
        }
        B27();
        j77.ff ffVarWQ = WQ();
        if (ffVarWQ != null) {
            ffVarWQ.N();
        }
        this.NN.setValue(null);
        this.NT.BB();
        j77.c3 c3Var = this.PC;
        if (!c3Var.X()) {
            this.P1 = false;
        }
        c3Var.G();
        h1 h1VarQ3 = Q3();
        g3.w wVar = this.N3;
        this.NW.setValue(new h2(h1VarQ3, wVar.G().CJ, Q5(), S5().W(), XQ()));
        j73.j jVar = this.K2;
        if (!z) {
            g21.k kVar = jVar.B;
            j73.bh.C.getClass();
            z8 = g21.p.C(kVar, j73.bh.B5());
        }
        Boolean boolValueOf = Boolean.valueOf(z8);
        h9.cj cjVar = this.NR;
        cjVar.setValue(boolValueOf);
        if (!((Boolean) cjVar.getValue()).booleanValue()) {
            g21.k kVar2 = jVar.B;
            j73.bh bhVar = j73.bh.C;
            bhVar.getClass();
            if (g21.p.C(kVar2, j73.bh.L())) {
                String string = wVar.G().CH.toString();
                long j = wVar.G().CJ;
                long jB = j;
                if (p79.x.D1(string)) {
                    jB = n4.bg.B(0, string.length());
                }
                if ((n4.br.J(jB) == 0 && n4.br.H(jB) == string.length()) || ((strVZ = VZ()) != null && strVZ.contentEquals(string))) {
                    z10 = true;
                }
                String strVZ2 = VZ();
                g21.k kVar3 = jVar.B;
                bhVar.getClass();
                B77(new h6(string, jB, j, "", string, z10, strVZ2, g21.p.C(kVar3, j73.bh.Q()), 0));
                Q0();
            }
        }
        S5().CS();
    }

    public final boolean B08(j77.dx dxVar, m5 m5Var, p69.b bVar) {
        Object objInvoke;
        e37.j jVarPN;
        e37.c0 c0Var = this.RX;
        e37.bz bzVarF = c0Var.F();
        boolean z = false;
        if (bzVarF != null && bzVarF.C) {
            z = true;
        }
        e00.gd gdVar = new e00.gd(this, dxVar, m5Var, bVar, (byte) 18);
        e37.bz bzVarF2 = c0Var.F();
        if (bzVarF2 == null || !bzVarF2.C) {
            objInvoke = gdVar.invoke();
        } else {
            try {
                objInvoke = c0Var.D(gdVar);
                e37.bz bzVarF3 = c0Var.F();
                c0Var.K(bzVarF3 != null ? e37.bz.B38(bzVarF3, null, false, 13) : null);
            } catch (Throwable th) {
                e37.bz bzVarF4 = c0Var.F();
                c0Var.K(bzVarF4 != null ? e37.bz.B38(bzVarF4, null, false, 13) : null);
                throw th;
            }
        }
        boolean zBooleanValue = ((Boolean) objInvoke).booleanValue();
        this.P3 = false;
        if (!zBooleanValue && z && !c0Var.G() && !this.KZ.T() && (jVarPN = PN(this, V6(), 2)) != null) {
            PH(jVarPN);
        }
        return zBooleanValue;
    }

    public final e37.br B09(String str) {
        return str != null ? new e37.bp(str, V4(), 0) : this.KZ.R();
    }

    public final void B11(CharSequence charSequence) {
        if (p79.x.D1(charSequence)) {
            return;
        }
        S5().CS();
    }

    public final void B12(CharSequence charSequence) {
        ArrayList arrayList = (ArrayList) this.N4.CH;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b bVar = (b) obj;
            if (!p79.b5.BP(charSequence, bVar.C())) {
                bVar.F();
            }
        }
        if (W1() == null) {
            h9.cf cfVar = this.NP;
            cfVar.P(cfVar.N() + 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    public final void B13(String str) {
        boolean z;
        m7 m7VarW1;
        e37.j jVar = this.LZ;
        String str2 = jVar != null ? jVar.N : null;
        if (str2 != null ? str2.equals(str) : false) {
            this.LZ = null;
        }
        h3 h3VarWT = WT(str);
        if (h3VarWT != null) {
            this.MX = h3VarWT;
        }
        String strSF = SF();
        if (strSF != null ? strSF.equals(str) : false) {
            B73(null);
        }
        lw lwVar = this.N1;
        byte b = 6;
        if (lwVar != null) {
            if (!lwVar.K || !p70.q.H(lwVar.C, str)) {
                lwVar = null;
            }
            if (lwVar != null && this.N2 && VB() == null && !Z5() && W1() == null) {
                this.Q4.BN(new d39.l((Object) this, S9(), (Object) lwVar, b));
            }
        }
        e37.j jVar2 = this.M0;
        if (jVar2 != null) {
            String str3 = jVar2.N;
            if (!(str3 != null ? str3.equals(str) : false)) {
                jVar2 = null;
            }
            if (jVar2 != null) {
                this.M0 = null;
            } else {
                jVar2 = null;
            }
        } else {
            jVar2 = null;
        }
        if (jVar2 != null) {
            this.Q4.BN(new d44.h7(this, (byte) 4));
        }
        if (!W3()) {
            z = Z3() ? false : true;
        }
        if (!Z5()) {
            String strV0 = V0();
            if ((strV0 != null ? strV0.equals(str) : false) && VM()) {
                Q8(new c68.cj(str, b));
            }
        }
        if (Z5() && !z && VB() == null) {
            e37.j jVarPN = PN(this, null, 3);
            if (jVarPN == null || ((m7VarW1 = W1()) != null && m7VarW1.D)) {
                jVarPN = null;
            }
            this.Q4.BN(new jh(this, str, S9(), jVarPN, this.MK.G, null));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x007b, code lost:
    
        if (ZN(r15, r1, r2, null, null, false, false, null, r17, 108) != r11) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B14(boolean r16, e32.jl r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.B14(boolean, e32.jl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:27:0x0089  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0090 A[RETURN] */
    public final Object B15(hz hzVar) {
        e38.h0 h0VarWF;
        j0 j0Var;
        mz mzVar;
        e37.bb bbVar;
        Object objBX;
        p51.j.F(hzVar.CG);
        byte b = hzVar.CJ;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        byte b44 = 4;
        byte b56 = 3;
        byte b78 = 1;
        if (b == 0) {
            if (XS()) {
                hzVar.CJ = (byte) 1;
                if (ZV(new j2(this, hzVar, b44)) != bVar) {
                    if (S0().B == null) {
                        hzVar.CJ = (byte) 2;
                        if (B48(hzVar) != bVar) {
                            hzVar.CJ = (byte) 3;
                            if (QB(new d98.m1(this, hzVar, (byte) 11)) != bVar) {
                                h0VarWF = WF();
                                j0Var = new j0(this, b56);
                                hzVar.CJ = (byte) 4;
                                mzVar = this.L5;
                                mzVar.getClass();
                                if (mzVar.C(h0VarWF, j0Var, new d98.m1(mzVar, hzVar, (byte) 15)) != bVar) {
                                    hzVar.CJ = (byte) 5;
                                    bbVar = this.KF.B;
                                    if (bbVar == null) {
                                        objBX = b2Var;
                                    } else {
                                        objBX = p90.b9.BX(bbVar.C.C(), new e37.b2(bbVar, b78), hzVar);
                                        if (objBX != bVar) {
                                            objBX = b2Var;
                                        }
                                        if (objBX != bVar) {
                                            objBX = b2Var;
                                        }
                                    }
                                    if (objBX != bVar) {
                                    }
                                }
                            }
                        }
                    }
                }
                return bVar;
            }
            return b2Var;
        }
        if (b != 1) {
            if (b == 2) {
                hzVar.CJ = (byte) 3;
                if (QB(new d98.m1(this, hzVar, (byte) 11)) != bVar) {
                }
                return bVar;
            }
            if (b != 3) {
                if (b == 4) {
                }
                return b2Var;
            }
            hzVar.CJ = (byte) 5;
            bbVar = this.KF.B;
            if (bbVar == null) {
                objBX = b2Var;
            } else {
                objBX = p90.b9.BX(bbVar.C.C(), new e37.b2(bbVar, b78), hzVar);
                if (objBX != bVar) {
                    objBX = b2Var;
                }
                if (objBX != bVar) {
                    objBX = b2Var;
                }
            }
            if (objBX != bVar) {
                return bVar;
            }
            return b2Var;
            h0VarWF = WF();
            j0Var = new j0(this, b56);
            hzVar.CJ = (byte) 4;
            mzVar = this.L5;
            mzVar.getClass();
            if (mzVar.C(h0VarWF, j0Var, new d98.m1(mzVar, hzVar, (byte) 15)) != bVar) {
                hzVar.CJ = (byte) 5;
                bbVar = this.KF.B;
                if (bbVar == null) {
                    objBX = b2Var;
                } else {
                    objBX = p90.b9.BX(bbVar.C.C(), new e37.b2(bbVar, b78), hzVar);
                    if (objBX != bVar) {
                        objBX = b2Var;
                    }
                    if (objBX != bVar) {
                        objBX = b2Var;
                    }
                }
                if (objBX != bVar) {
                    return b2Var;
                }
            }
            return bVar;
        }
        if (S0().B == null && !Z5()) {
            hzVar.CJ = (byte) 2;
            if (B48(hzVar) != bVar) {
                hzVar.CJ = (byte) 3;
                if (QB(new d98.m1(this, hzVar, (byte) 11)) != bVar) {
                    h0VarWF = WF();
                    j0Var = new j0(this, b56);
                    hzVar.CJ = (byte) 4;
                    mzVar = this.L5;
                    mzVar.getClass();
                    if (mzVar.C(h0VarWF, j0Var, new d98.m1(mzVar, hzVar, (byte) 15)) != bVar) {
                        hzVar.CJ = (byte) 5;
                        bbVar = this.KF.B;
                        if (bbVar == null) {
                            objBX = b2Var;
                        } else {
                            objBX = p90.b9.BX(bbVar.C.C(), new e37.b2(bbVar, b78), hzVar);
                            if (objBX != bVar) {
                                objBX = b2Var;
                            }
                            if (objBX != bVar) {
                                objBX = b2Var;
                            }
                        }
                        if (objBX != bVar) {
                        }
                    }
                }
            }
            return bVar;
        }
        return b2Var;
    }

    public final void B16(hn hnVar, hf hfVar, boolean z) {
        boolean zEquals = hnVar.equals((hn) this.MC.getValue());
        g12.s sVar = this.Q4;
        if (zEquals && (hfVar == hf.CF || !z)) {
            sVar.BN(new b08(this, S9(), hfVar, hnVar, (byte) 3));
        }
        hm hmVarVV = VV();
        if (hmVarVV != null) {
            hm hmVarVV2 = VV();
            if (!p70.q.H(hmVarVV2 != null ? PC(hmVarVV2) : null, hnVar)) {
                hmVarVV = null;
            }
            if (hmVarVV != null) {
                B84(new hm(hmVarVV.B, new hh(hfVar)));
                if (hfVar == hf.CG) {
                    sVar.BN(new d37.km(this, hnVar, S9(), (byte) 26));
                }
            }
        }
    }

    public final boolean B17() {
        h2 h2VarS6 = S6();
        if (p70.q.H(h2VarS6 != null ? h2VarS6.B : null, Q3())) {
            return true;
        }
        h2 h2VarS7 = S6();
        return p70.q.H(h2VarS7 != null ? h2VarS7.H : null, Q3());
    }

    public final String B18() {
        CharSequence charSequence;
        int i;
        p76.n nVarK;
        g3.w wVar = this.N3;
        long j = wVar.G().CJ;
        if (!n4.br.F(j) || (nVarK = k30.b.K((charSequence = wVar.G().CH), (i = (int) (j >> 32)), '/')) == null || !((Boolean) this.QL.getValue()).booleanValue()) {
            return null;
        }
        while (i < charSequence.length() && !m90.l2.B4(charSequence.charAt(i))) {
            i++;
        }
        return charSequence.subSequence(nVarK.CF + 1, i).toString();
    }

    public final boolean B19(String str) {
        String str2 = this.CK.D;
        h70.x xVar = this.CM;
        xVar.getClass();
        String string = p79.x.FM(str).toString();
        Iterable iterable = (Set) z7.d.H(str2, (Map) xVar.G.getValue());
        if (iterable == null) {
            iterable = p52.bc_.CF;
        }
        Iterable iterable2 = iterable;
        if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
            Iterator it = iterable2.iterator();
            while (it.hasNext()) {
                if (p79.b5.C5(string, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void B20(p69.g gVar) {
        p90.b9.BF(this.CF, null, 4, new c86.s(gVar, (byte) 18), 1);
    }

    public final ArrayList B21(pp ppVar) {
        List listW = RN().W();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listW) {
            if (ppVar.D.contains(((bn) obj).B17())) {
                arrayList.add(obj);
            }
        }
        return e38.b3.C(arrayList);
    }

    public final void B22(e37.j jVar, boolean z) {
        c84.cd cdVar;
        if (jVar.S) {
            cdVar = c84.cd.JZ;
        } else {
            cdVar = jVar.H;
            if (cdVar == null) {
                cdVar = c84.cd.CG;
            }
        }
        Set setDZ = p52.b2.DZ(jVar.M);
        if (SW()) {
            PB(this, false, new g6(this, jVar.D, (m7) null, jVar.G, jVar.F, cdVar, setDZ, jVar.W), 3);
            return;
        }
        if (z) {
            j77.c3 c3Var = this.PC;
            boolean z8 = c3Var.X;
            c3Var.X = true;
            try {
                B72(jVar.C(), cdVar, jVar.W);
                c3Var.X = z8;
                c3Var.B5();
            } catch (Throwable th) {
                c3Var.X = z8;
                throw th;
            }
        } else {
            B72(jVar.C(), cdVar, jVar.W);
        }
        if (jVar.R) {
            this.NX = jVar.D;
        }
        c9.B(RN(), jVar.F, jVar.G, setDZ, false, null, 24);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0012  */
    public final void B23(String str) {
        e37.j jVar = this.M0;
        if (jVar != null) {
            String str2 = jVar.N;
            if (!(str2 != null ? str2.equals(str) : false)) {
                jVar = null;
            }
            if (jVar == null) {
                jVar = null;
            } else {
                this.M0 = null;
            }
        } else {
            jVar = null;
        }
        if (jVar == null) {
            return;
        }
        this.Q4.BN(new j1(this, jVar, (byte) 2));
    }

    public final void B25(h3 h3Var) {
        e37.j jVarC = h3Var.C();
        if (jVarC != null) {
            B24(this, jVarC);
        }
        h7 h7VarF = h3Var.F();
        if (h7VarF != null) {
            if (!p70.q.H(VD(), new px(h7VarF.Z()))) {
                h7VarF = null;
            }
            if (h7VarF != null) {
                this.N9 = h7VarF.B40();
                this.N8 = false;
            }
        }
        h3 h3Var2 = this.MT;
        if (h3Var2 != null) {
            h3Var2.N(p52.bs.B8(h3Var2.J(), h3Var.J()));
        } else {
            RN().M(h3Var.J());
        }
    }

    public final void B26(String str) {
        if (P6(str)) {
            str = "";
        }
        boolean zB65 = B65();
        PM(2);
        g3.w wVar = this.N3;
        j77.ck.D1(wVar, str);
        this.PC.B(2);
        d54.n9 n9Var = this.NL;
        if (zB65 || p79.x.D1(wVar.G().CH)) {
            boolean zH = p70.q.H(n9Var.D(), Boolean.TRUE);
            this.NK.B();
            n9Var.C();
            if (!zH) {
                Q0();
            }
        }
        n9Var.getClass();
        if (!p79.x.D1(str)) {
            n9Var.K(true);
        }
        B11(str);
    }

    public final void B27() {
        j77.ff ffVar = this.P2;
        if (ffVar != null) {
            ffVar.D();
        }
        this.P2 = null;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0599  */
    /* JADX WARN: Code duplicated, block: B:112:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:121:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:159:0x065b A[Catch: all -> 0x0044, PHI: r10 r12 r13 r14 r15 r21 r40 r66 r67 r68 r74 r77
      0x065b: PHI (r10v1 c70.fb) = (r10v0 c70.fb), (r10v0 c70.fb), (r10v2 c70.fb) binds: [B:156:0x062d, B:158:0x0659, B:55:0x04e8] A[DONT_GENERATE, DONT_INLINE]
      0x065b: PHI (r12v1 java.lang.String) = (r12v0 java.lang.String), (r12v0 java.lang.String), (r12v2 java.lang.String) binds: [B:156:0x062d, B:158:0x0659, B:55:0x04e8] A[DONT_GENERATE, DONT_INLINE]
      0x065b: PHI (r13v1 e37.bc_) = (r13v0 e37.bc_), (r13v0 e37.bc_), (r13v2 e37.bc_) binds: [B:156:0x062d, B:158:0x0659, B:55:0x04e8] A[DONT_GENERATE, DONT_INLINE]
      0x065b: PHI (r14v1 boolean) = (r14v0 boolean), (r14v0 boolean), (r14v2 boolean) binds: [B:156:0x062d, B:158:0x0659, B:55:0x04e8] A[DONT_GENERATE, DONT_INLINE]
      0x065b: PHI (r15v1 boolean) = (r15v0 boolean), (r15v0 boolean), (r15v2 boolean) binds: [B:156:0x062d, B:158:0x0659, B:55:0x04e8] A[DONT_GENERATE, DONT_INLINE]
      0x065b: PHI (r21v3 e37.j) = (r21v2 e37.j), (r21v2 e37.j), (r21v4 e37.j) binds: [B:156:0x062d, B:158:0x0659, B:55:0x04e8] A[DONT_GENERATE, DONT_INLINE]
      0x065b: PHI (r40v5 java.lang.String) = (r40v1 java.lang.String), (r40v1 java.lang.String), (r40v6 java.lang.String) binds: [B:156:0x062d, B:158:0x0659, B:55:0x04e8] A[DONT_GENERATE, DONT_INLINE]
      0x065b: PHI (r66v1 p69.g) = (r66v0 p69.g), (r66v0 p69.g), (r66v2 p69.g) binds: [B:156:0x062d, B:158:0x0659, B:55:0x04e8] A[DONT_GENERATE, DONT_INLINE]
      0x065b: PHI (r67v1 int) = (r67v0 int), (r67v0 int), (r67v2 int) binds: [B:156:0x062d, B:158:0x0659, B:55:0x04e8] A[DONT_GENERATE, DONT_INLINE]
      0x065b: PHI (r68v1 int) = (r68v0 int), (r68v0 int), (r68v2 int) binds: [B:156:0x062d, B:158:0x0659, B:55:0x04e8] A[DONT_GENERATE, DONT_INLINE]
      0x065b: PHI (r74v6 e37.j) = (r74v4 e37.j), (r74v4 e37.j), (r74v7 e37.j) binds: [B:156:0x062d, B:158:0x0659, B:55:0x04e8] A[DONT_GENERATE, DONT_INLINE]
      0x065b: PHI (r77v1 p69.g) = (r77v0 p69.g), (r77v0 p69.g), (r77v2 p69.g) binds: [B:156:0x062d, B:158:0x0659, B:55:0x04e8] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0044, blocks: (B:5:0x003f, B:615:0x1149, B:617:0x115a, B:620:0x1160, B:621:0x116d, B:623:0x1174, B:10:0x00a7, B:604:0x10a7, B:606:0x10ab, B:610:0x10b6, B:611:0x10b9, B:13:0x0112, B:588:0x0fe7, B:599:0x1019, B:601:0x101d, B:592:0x0ff1, B:594:0x1008, B:597:0x100e, B:16:0x01a5, B:586:0x0fdf, B:19:0x020a, B:22:0x0265, B:25:0x02be, B:330:0x0af3, B:28:0x0307, B:328:0x0ae8, B:31:0x034c, B:34:0x0391, B:37:0x03ca, B:40:0x0403, B:215:0x07ec, B:218:0x07f2, B:43:0x043c, B:213:0x07e3, B:46:0x0467, B:49:0x0492, B:169:0x06cd, B:170:0x06d5, B:52:0x04bd, B:163:0x068e, B:165:0x0694, B:55:0x04e8, B:159:0x065b, B:161:0x065f, B:155:0x0629, B:157:0x062f), top: B:635:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x065f A[Catch: all -> 0x0044, TryCatch #2 {all -> 0x0044, blocks: (B:5:0x003f, B:615:0x1149, B:617:0x115a, B:620:0x1160, B:621:0x116d, B:623:0x1174, B:10:0x00a7, B:604:0x10a7, B:606:0x10ab, B:610:0x10b6, B:611:0x10b9, B:13:0x0112, B:588:0x0fe7, B:599:0x1019, B:601:0x101d, B:592:0x0ff1, B:594:0x1008, B:597:0x100e, B:16:0x01a5, B:586:0x0fdf, B:19:0x020a, B:22:0x0265, B:25:0x02be, B:330:0x0af3, B:28:0x0307, B:328:0x0ae8, B:31:0x034c, B:34:0x0391, B:37:0x03ca, B:40:0x0403, B:215:0x07ec, B:218:0x07f2, B:43:0x043c, B:213:0x07e3, B:46:0x0467, B:49:0x0492, B:169:0x06cd, B:170:0x06d5, B:52:0x04bd, B:163:0x068e, B:165:0x0694, B:55:0x04e8, B:159:0x065b, B:161:0x065f, B:155:0x0629, B:157:0x062f), top: B:635:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x068e A[Catch: all -> 0x0044, PHI: r10 r12 r13 r14 r15 r21 r40 r66 r67 r68 r74 r77
      0x068e: PHI (r10v3 c70.fb) = (r10v1 c70.fb), (r10v1 c70.fb), (r10v4 c70.fb) binds: [B:160:0x065d, B:162:0x068c, B:52:0x04bd] A[DONT_GENERATE, DONT_INLINE]
      0x068e: PHI (r12v3 java.lang.String) = (r12v1 java.lang.String), (r12v1 java.lang.String), (r12v4 java.lang.String) binds: [B:160:0x065d, B:162:0x068c, B:52:0x04bd] A[DONT_GENERATE, DONT_INLINE]
      0x068e: PHI (r13v3 e37.bc_) = (r13v1 e37.bc_), (r13v1 e37.bc_), (r13v4 e37.bc_) binds: [B:160:0x065d, B:162:0x068c, B:52:0x04bd] A[DONT_GENERATE, DONT_INLINE]
      0x068e: PHI (r14v3 boolean) = (r14v1 boolean), (r14v1 boolean), (r14v4 boolean) binds: [B:160:0x065d, B:162:0x068c, B:52:0x04bd] A[DONT_GENERATE, DONT_INLINE]
      0x068e: PHI (r15v3 boolean) = (r15v1 boolean), (r15v1 boolean), (r15v4 boolean) binds: [B:160:0x065d, B:162:0x068c, B:52:0x04bd] A[DONT_GENERATE, DONT_INLINE]
      0x068e: PHI (r21v5 e37.j) = (r21v3 e37.j), (r21v3 e37.j), (r21v6 e37.j) binds: [B:160:0x065d, B:162:0x068c, B:52:0x04bd] A[DONT_GENERATE, DONT_INLINE]
      0x068e: PHI (r40v7 java.lang.String) = (r40v5 java.lang.String), (r40v5 java.lang.String), (r40v8 java.lang.String) binds: [B:160:0x065d, B:162:0x068c, B:52:0x04bd] A[DONT_GENERATE, DONT_INLINE]
      0x068e: PHI (r66v3 p69.g) = (r66v1 p69.g), (r66v1 p69.g), (r66v4 p69.g) binds: [B:160:0x065d, B:162:0x068c, B:52:0x04bd] A[DONT_GENERATE, DONT_INLINE]
      0x068e: PHI (r67v3 int) = (r67v1 int), (r67v1 int), (r67v4 int) binds: [B:160:0x065d, B:162:0x068c, B:52:0x04bd] A[DONT_GENERATE, DONT_INLINE]
      0x068e: PHI (r68v3 int) = (r68v1 int), (r68v1 int), (r68v4 int) binds: [B:160:0x065d, B:162:0x068c, B:52:0x04bd] A[DONT_GENERATE, DONT_INLINE]
      0x068e: PHI (r74v8 e37.j) = (r74v6 e37.j), (r74v6 e37.j), (r74v9 e37.j) binds: [B:160:0x065d, B:162:0x068c, B:52:0x04bd] A[DONT_GENERATE, DONT_INLINE]
      0x068e: PHI (r77v3 p69.g) = (r77v1 p69.g), (r77v1 p69.g), (r77v4 p69.g) binds: [B:160:0x065d, B:162:0x068c, B:52:0x04bd] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0044, blocks: (B:5:0x003f, B:615:0x1149, B:617:0x115a, B:620:0x1160, B:621:0x116d, B:623:0x1174, B:10:0x00a7, B:604:0x10a7, B:606:0x10ab, B:610:0x10b6, B:611:0x10b9, B:13:0x0112, B:588:0x0fe7, B:599:0x1019, B:601:0x101d, B:592:0x0ff1, B:594:0x1008, B:597:0x100e, B:16:0x01a5, B:586:0x0fdf, B:19:0x020a, B:22:0x0265, B:25:0x02be, B:330:0x0af3, B:28:0x0307, B:328:0x0ae8, B:31:0x034c, B:34:0x0391, B:37:0x03ca, B:40:0x0403, B:215:0x07ec, B:218:0x07f2, B:43:0x043c, B:213:0x07e3, B:46:0x0467, B:49:0x0492, B:169:0x06cd, B:170:0x06d5, B:52:0x04bd, B:163:0x068e, B:165:0x0694, B:55:0x04e8, B:159:0x065b, B:161:0x065f, B:155:0x0629, B:157:0x062f), top: B:635:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0694 A[Catch: all -> 0x0044, TryCatch #2 {all -> 0x0044, blocks: (B:5:0x003f, B:615:0x1149, B:617:0x115a, B:620:0x1160, B:621:0x116d, B:623:0x1174, B:10:0x00a7, B:604:0x10a7, B:606:0x10ab, B:610:0x10b6, B:611:0x10b9, B:13:0x0112, B:588:0x0fe7, B:599:0x1019, B:601:0x101d, B:592:0x0ff1, B:594:0x1008, B:597:0x100e, B:16:0x01a5, B:586:0x0fdf, B:19:0x020a, B:22:0x0265, B:25:0x02be, B:330:0x0af3, B:28:0x0307, B:328:0x0ae8, B:31:0x034c, B:34:0x0391, B:37:0x03ca, B:40:0x0403, B:215:0x07ec, B:218:0x07f2, B:43:0x043c, B:213:0x07e3, B:46:0x0467, B:49:0x0492, B:169:0x06cd, B:170:0x06d5, B:52:0x04bd, B:163:0x068e, B:165:0x0694, B:55:0x04e8, B:159:0x065b, B:161:0x065f, B:155:0x0629, B:157:0x062f), top: B:635:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x06cd A[Catch: all -> 0x0044, TryCatch #2 {all -> 0x0044, blocks: (B:5:0x003f, B:615:0x1149, B:617:0x115a, B:620:0x1160, B:621:0x116d, B:623:0x1174, B:10:0x00a7, B:604:0x10a7, B:606:0x10ab, B:610:0x10b6, B:611:0x10b9, B:13:0x0112, B:588:0x0fe7, B:599:0x1019, B:601:0x101d, B:592:0x0ff1, B:594:0x1008, B:597:0x100e, B:16:0x01a5, B:586:0x0fdf, B:19:0x020a, B:22:0x0265, B:25:0x02be, B:330:0x0af3, B:28:0x0307, B:328:0x0ae8, B:31:0x034c, B:34:0x0391, B:37:0x03ca, B:40:0x0403, B:215:0x07ec, B:218:0x07f2, B:43:0x043c, B:213:0x07e3, B:46:0x0467, B:49:0x0492, B:169:0x06cd, B:170:0x06d5, B:52:0x04bd, B:163:0x068e, B:165:0x0694, B:55:0x04e8, B:159:0x065b, B:161:0x065f, B:155:0x0629, B:157:0x062f), top: B:635:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x06e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:185:0x0726 A[Catch: all -> 0x071f, TryCatch #14 {all -> 0x071f, blocks: (B:360:0x0c0f, B:363:0x0c19, B:367:0x0c23, B:339:0x0b71, B:342:0x0b7b, B:347:0x0b86, B:350:0x0b8c, B:354:0x0b95, B:358:0x0b9d, B:333:0x0af9, B:335:0x0afd, B:337:0x0b03, B:316:0x0a6a, B:318:0x0a7b, B:321:0x0a81, B:227:0x0856, B:229:0x085f, B:231:0x0871, B:233:0x0877, B:240:0x088b, B:242:0x0891, B:220:0x07fe, B:222:0x0806, B:225:0x0810, B:228:0x0859, B:185:0x0726, B:187:0x072f, B:186:0x072b, B:172:0x06db, B:176:0x06e7), top: B:658:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:186:0x072b A[Catch: all -> 0x071f, TryCatch #14 {all -> 0x071f, blocks: (B:360:0x0c0f, B:363:0x0c19, B:367:0x0c23, B:339:0x0b71, B:342:0x0b7b, B:347:0x0b86, B:350:0x0b8c, B:354:0x0b95, B:358:0x0b9d, B:333:0x0af9, B:335:0x0afd, B:337:0x0b03, B:316:0x0a6a, B:318:0x0a7b, B:321:0x0a81, B:227:0x0856, B:229:0x085f, B:231:0x0871, B:233:0x0877, B:240:0x088b, B:242:0x0891, B:220:0x07fe, B:222:0x0806, B:225:0x0810, B:228:0x0859, B:185:0x0726, B:187:0x072f, B:186:0x072b, B:172:0x06db, B:176:0x06e7), top: B:658:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:194:0x073d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:203:0x075d  */
    /* JADX WARN: Code duplicated, block: B:205:0x0761 A[Catch: all -> 0x0738, TryCatch #11 {all -> 0x0738, blocks: (B:190:0x0735, B:195:0x073f, B:197:0x0745, B:199:0x074b, B:201:0x0751, B:205:0x0761, B:208:0x0769), top: B:652:0x0735 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x07aa A[Catch: all -> 0x07ef, TRY_LEAVE, TryCatch #6 {all -> 0x07ef, blocks: (B:327:0x0a8e, B:210:0x07a6, B:212:0x07aa), top: B:642:0x07a6 }] */
    /* JADX WARN: Code duplicated, block: B:218:0x07f2 A[Catch: all -> 0x0044, PHI: r10 r11 r12 r13 r14 r15 r21 r40 r47 r48 r49 r66 r67 r68 r74 r77
      0x07f2: PHI (r10v13 c70.fb) = (r10v8 c70.fb), (r10v8 c70.fb), (r10v8 c70.fb), (r10v11 c70.fb), (r10v14 c70.fb) binds: [B:204:0x075f, B:206:0x0765, B:207:0x0767, B:211:0x07a8, B:215:0x07ec] A[DONT_GENERATE, DONT_INLINE]
      0x07f2: PHI (r11v9 e37.bt) = (r11v5 e37.bt), (r11v5 e37.bt), (r11v5 e37.bt), (r11v7 e37.bt), (r11v10 e37.bt) binds: [B:204:0x075f, B:206:0x0765, B:207:0x0767, B:211:0x07a8, B:215:0x07ec] A[DONT_GENERATE, DONT_INLINE]
      0x07f2: PHI (r12v13 java.lang.String) = 
      (r12v8 java.lang.String)
      (r12v8 java.lang.String)
      (r12v8 java.lang.String)
      (r12v11 java.lang.String)
      (r12v14 java.lang.String)
     binds: [B:204:0x075f, B:206:0x0765, B:207:0x0767, B:211:0x07a8, B:215:0x07ec] A[DONT_GENERATE, DONT_INLINE]
      0x07f2: PHI (r13v13 e37.bc_) = (r13v8 e37.bc_), (r13v8 e37.bc_), (r13v8 e37.bc_), (r13v11 e37.bc_), (r13v14 e37.bc_) binds: [B:204:0x075f, B:206:0x0765, B:207:0x0767, B:211:0x07a8, B:215:0x07ec] A[DONT_GENERATE, DONT_INLINE]
      0x07f2: PHI (r14v13 boolean) = (r14v8 boolean), (r14v8 boolean), (r14v8 boolean), (r14v11 boolean), (r14v14 boolean) binds: [B:204:0x075f, B:206:0x0765, B:207:0x0767, B:211:0x07a8, B:215:0x07ec] A[DONT_GENERATE, DONT_INLINE]
      0x07f2: PHI (r15v13 boolean) = (r15v8 boolean), (r15v8 boolean), (r15v8 boolean), (r15v11 boolean), (r15v14 boolean) binds: [B:204:0x075f, B:206:0x0765, B:207:0x0767, B:211:0x07a8, B:215:0x07ec] A[DONT_GENERATE, DONT_INLINE]
      0x07f2: PHI (r21v15 e37.j) = (r21v10 e37.j), (r21v10 e37.j), (r21v10 e37.j), (r21v13 e37.j), (r21v16 e37.j) binds: [B:204:0x075f, B:206:0x0765, B:207:0x0767, B:211:0x07a8, B:215:0x07ec] A[DONT_GENERATE, DONT_INLINE]
      0x07f2: PHI (r40v17 java.lang.String) = 
      (r40v12 java.lang.String)
      (r40v12 java.lang.String)
      (r40v12 java.lang.String)
      (r40v15 java.lang.String)
      (r40v18 java.lang.String)
     binds: [B:204:0x075f, B:206:0x0765, B:207:0x0767, B:211:0x07a8, B:215:0x07ec] A[DONT_GENERATE, DONT_INLINE]
      0x07f2: PHI (r47v3 int) = (r47v0 int), (r47v0 int), (r47v0 int), (r47v1 int), (r47v4 int) binds: [B:204:0x075f, B:206:0x0765, B:207:0x0767, B:211:0x07a8, B:215:0x07ec] A[DONT_GENERATE, DONT_INLINE]
      0x07f2: PHI (r48v5 int) = (r48v1 int), (r48v1 int), (r48v1 int), (r48v3 int), (r48v6 int) binds: [B:204:0x075f, B:206:0x0765, B:207:0x0767, B:211:0x07a8, B:215:0x07ec] A[DONT_GENERATE, DONT_INLINE]
      0x07f2: PHI (r49v5 int) = (r49v1 int), (r49v1 int), (r49v1 int), (r49v3 int), (r49v6 int) binds: [B:204:0x075f, B:206:0x0765, B:207:0x0767, B:211:0x07a8, B:215:0x07ec] A[DONT_GENERATE, DONT_INLINE]
      0x07f2: PHI (r66v13 p69.g) = (r66v8 p69.g), (r66v8 p69.g), (r66v8 p69.g), (r66v11 p69.g), (r66v14 p69.g) binds: [B:204:0x075f, B:206:0x0765, B:207:0x0767, B:211:0x07a8, B:215:0x07ec] A[DONT_GENERATE, DONT_INLINE]
      0x07f2: PHI (r67v13 int) = (r67v8 int), (r67v8 int), (r67v8 int), (r67v11 int), (r67v14 int) binds: [B:204:0x075f, B:206:0x0765, B:207:0x0767, B:211:0x07a8, B:215:0x07ec] A[DONT_GENERATE, DONT_INLINE]
      0x07f2: PHI (r68v13 int) = (r68v8 int), (r68v8 int), (r68v8 int), (r68v11 int), (r68v14 int) binds: [B:204:0x075f, B:206:0x0765, B:207:0x0767, B:211:0x07a8, B:215:0x07ec] A[DONT_GENERATE, DONT_INLINE]
      0x07f2: PHI (r74v18 e37.j) = (r74v13 e37.j), (r74v13 e37.j), (r74v13 e37.j), (r74v16 e37.j), (r74v19 e37.j) binds: [B:204:0x075f, B:206:0x0765, B:207:0x0767, B:211:0x07a8, B:215:0x07ec] A[DONT_GENERATE, DONT_INLINE]
      0x07f2: PHI (r77v13 p69.g) = (r77v8 p69.g), (r77v8 p69.g), (r77v8 p69.g), (r77v11 p69.g), (r77v14 p69.g) binds: [B:204:0x075f, B:206:0x0765, B:207:0x0767, B:211:0x07a8, B:215:0x07ec] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {all -> 0x0044, blocks: (B:5:0x003f, B:615:0x1149, B:617:0x115a, B:620:0x1160, B:621:0x116d, B:623:0x1174, B:10:0x00a7, B:604:0x10a7, B:606:0x10ab, B:610:0x10b6, B:611:0x10b9, B:13:0x0112, B:588:0x0fe7, B:599:0x1019, B:601:0x101d, B:592:0x0ff1, B:594:0x1008, B:597:0x100e, B:16:0x01a5, B:586:0x0fdf, B:19:0x020a, B:22:0x0265, B:25:0x02be, B:330:0x0af3, B:28:0x0307, B:328:0x0ae8, B:31:0x034c, B:34:0x0391, B:37:0x03ca, B:40:0x0403, B:215:0x07ec, B:218:0x07f2, B:43:0x043c, B:213:0x07e3, B:46:0x0467, B:49:0x0492, B:169:0x06cd, B:170:0x06d5, B:52:0x04bd, B:163:0x068e, B:165:0x0694, B:55:0x04e8, B:159:0x065b, B:161:0x065f, B:155:0x0629, B:157:0x062f), top: B:635:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:220:0x07fe A[Catch: all -> 0x071f, TRY_ENTER, TryCatch #14 {all -> 0x071f, blocks: (B:360:0x0c0f, B:363:0x0c19, B:367:0x0c23, B:339:0x0b71, B:342:0x0b7b, B:347:0x0b86, B:350:0x0b8c, B:354:0x0b95, B:358:0x0b9d, B:333:0x0af9, B:335:0x0afd, B:337:0x0b03, B:316:0x0a6a, B:318:0x0a7b, B:321:0x0a81, B:227:0x0856, B:229:0x085f, B:231:0x0871, B:233:0x0877, B:240:0x088b, B:242:0x0891, B:220:0x07fe, B:222:0x0806, B:225:0x0810, B:228:0x0859, B:185:0x0726, B:187:0x072f, B:186:0x072b, B:172:0x06db, B:176:0x06e7), top: B:658:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:231:0x0871 A[Catch: all -> 0x071f, TryCatch #14 {all -> 0x071f, blocks: (B:360:0x0c0f, B:363:0x0c19, B:367:0x0c23, B:339:0x0b71, B:342:0x0b7b, B:347:0x0b86, B:350:0x0b8c, B:354:0x0b95, B:358:0x0b9d, B:333:0x0af9, B:335:0x0afd, B:337:0x0b03, B:316:0x0a6a, B:318:0x0a7b, B:321:0x0a81, B:227:0x0856, B:229:0x085f, B:231:0x0871, B:233:0x0877, B:240:0x088b, B:242:0x0891, B:220:0x07fe, B:222:0x0806, B:225:0x0810, B:228:0x0859, B:185:0x0726, B:187:0x072f, B:186:0x072b, B:172:0x06db, B:176:0x06e7), top: B:658:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:233:0x0877 A[Catch: all -> 0x071f, TryCatch #14 {all -> 0x071f, blocks: (B:360:0x0c0f, B:363:0x0c19, B:367:0x0c23, B:339:0x0b71, B:342:0x0b7b, B:347:0x0b86, B:350:0x0b8c, B:354:0x0b95, B:358:0x0b9d, B:333:0x0af9, B:335:0x0afd, B:337:0x0b03, B:316:0x0a6a, B:318:0x0a7b, B:321:0x0a81, B:227:0x0856, B:229:0x085f, B:231:0x0871, B:233:0x0877, B:240:0x088b, B:242:0x0891, B:220:0x07fe, B:222:0x0806, B:225:0x0810, B:228:0x0859, B:185:0x0726, B:187:0x072f, B:186:0x072b, B:172:0x06db, B:176:0x06e7), top: B:658:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:236:0x0883  */
    /* JADX WARN: Code duplicated, block: B:238:0x0887 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:256:0x0910 A[Catch: all -> 0x08f8, TryCatch #12 {all -> 0x08f8, blocks: (B:298:0x0a2c, B:299:0x0a30, B:301:0x0a44, B:303:0x0a4a, B:305:0x0a4e, B:307:0x0a58, B:270:0x0984, B:275:0x098d, B:277:0x0993, B:279:0x0999, B:283:0x09ad, B:285:0x09b5, B:287:0x09bd, B:288:0x09c1, B:296:0x09d5, B:250:0x08f5, B:254:0x08fd, B:256:0x0910, B:258:0x0916, B:260:0x091c, B:262:0x0922, B:268:0x092d, B:246:0x089d, B:248:0x08a3), top: B:654:0x089d }] */
    /* JADX WARN: Code duplicated, block: B:258:0x0916 A[Catch: all -> 0x08f8, TryCatch #12 {all -> 0x08f8, blocks: (B:298:0x0a2c, B:299:0x0a30, B:301:0x0a44, B:303:0x0a4a, B:305:0x0a4e, B:307:0x0a58, B:270:0x0984, B:275:0x098d, B:277:0x0993, B:279:0x0999, B:283:0x09ad, B:285:0x09b5, B:287:0x09bd, B:288:0x09c1, B:296:0x09d5, B:250:0x08f5, B:254:0x08fd, B:256:0x0910, B:258:0x0916, B:260:0x091c, B:262:0x0922, B:268:0x092d, B:246:0x089d, B:248:0x08a3), top: B:654:0x089d }] */
    /* JADX WARN: Code duplicated, block: B:264:0x0927  */
    /* JADX WARN: Code duplicated, block: B:267:0x092c  */
    /* JADX WARN: Code duplicated, block: B:275:0x098d A[Catch: all -> 0x08f8, TryCatch #12 {all -> 0x08f8, blocks: (B:298:0x0a2c, B:299:0x0a30, B:301:0x0a44, B:303:0x0a4a, B:305:0x0a4e, B:307:0x0a58, B:270:0x0984, B:275:0x098d, B:277:0x0993, B:279:0x0999, B:283:0x09ad, B:285:0x09b5, B:287:0x09bd, B:288:0x09c1, B:296:0x09d5, B:250:0x08f5, B:254:0x08fd, B:256:0x0910, B:258:0x0916, B:260:0x091c, B:262:0x0922, B:268:0x092d, B:246:0x089d, B:248:0x08a3), top: B:654:0x089d }] */
    /* JADX WARN: Code duplicated, block: B:282:0x09ab  */
    /* JADX WARN: Code duplicated, block: B:285:0x09b5 A[Catch: all -> 0x08f8, TryCatch #12 {all -> 0x08f8, blocks: (B:298:0x0a2c, B:299:0x0a30, B:301:0x0a44, B:303:0x0a4a, B:305:0x0a4e, B:307:0x0a58, B:270:0x0984, B:275:0x098d, B:277:0x0993, B:279:0x0999, B:283:0x09ad, B:285:0x09b5, B:287:0x09bd, B:288:0x09c1, B:296:0x09d5, B:250:0x08f5, B:254:0x08fd, B:256:0x0910, B:258:0x0916, B:260:0x091c, B:262:0x0922, B:268:0x092d, B:246:0x089d, B:248:0x08a3), top: B:654:0x089d }] */
    /* JADX WARN: Code duplicated, block: B:287:0x09bd A[Catch: all -> 0x08f8, TryCatch #12 {all -> 0x08f8, blocks: (B:298:0x0a2c, B:299:0x0a30, B:301:0x0a44, B:303:0x0a4a, B:305:0x0a4e, B:307:0x0a58, B:270:0x0984, B:275:0x098d, B:277:0x0993, B:279:0x0999, B:283:0x09ad, B:285:0x09b5, B:287:0x09bd, B:288:0x09c1, B:296:0x09d5, B:250:0x08f5, B:254:0x08fd, B:256:0x0910, B:258:0x0916, B:260:0x091c, B:262:0x0922, B:268:0x092d, B:246:0x089d, B:248:0x08a3), top: B:654:0x089d }] */
    /* JADX WARN: Code duplicated, block: B:290:0x09cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:291:0x09cd  */
    /* JADX WARN: Code duplicated, block: B:295:0x09d4  */
    /* JADX WARN: Code duplicated, block: B:299:0x0a30 A[Catch: all -> 0x08f8, PHI: r10 r11 r12 r13 r14 r15 r17 r21 r40 r43 r47 r48 r49 r51 r52 r53 r66 r67 r68 r74 r77
      0x0a30: PHI (r10v25 c70.fb) = (r10v22 c70.fb), (r10v26 c70.fb) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r11v21 e37.bt) = (r11v18 e37.bt), (r11v22 e37.bt) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r12v25 java.lang.String) = (r12v22 java.lang.String), (r12v26 java.lang.String) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r13v25 e37.bc_) = (r13v22 e37.bc_), (r13v26 e37.bc_) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r14v25 boolean) = (r14v22 boolean), (r14v26 boolean) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r15v25 boolean) = (r15v22 boolean), (r15v26 boolean) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r17v11 p51.k) = (r17v7 p51.k), (r17v13 p51.k) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r21v27 e37.j) = (r21v24 e37.j), (r21v28 e37.j) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r40v29 java.lang.String) = (r40v26 java.lang.String), (r40v30 java.lang.String) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r43v3 p51.k) = (r43v1 p51.k), (r43v4 p51.k) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r47v15 int) = (r47v12 int), (r47v16 int) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r48v17 int) = (r48v14 int), (r48v18 int) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r49v17 int) = (r49v14 int), (r49v18 int) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r51v9 int) = (r51v6 int), (r51v10 int) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r52v7 boolean) = (r52v4 boolean), (r52v8 boolean) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r53v3 int) = (r53v1 int), (r53v4 int) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r66v25 p69.g) = (r66v22 p69.g), (r66v26 p69.g) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r67v25 int) = (r67v22 int), (r67v26 int) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r68v25 int) = (r68v22 int), (r68v26 int) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r74v30 e37.j) = (r74v27 e37.j), (r74v31 e37.j) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x0a30: PHI (r77v25 p69.g) = (r77v22 p69.g), (r77v26 p69.g) binds: [B:292:0x09cf, B:298:0x0a2c] A[DONT_GENERATE, DONT_INLINE], TryCatch #12 {all -> 0x08f8, blocks: (B:298:0x0a2c, B:299:0x0a30, B:301:0x0a44, B:303:0x0a4a, B:305:0x0a4e, B:307:0x0a58, B:270:0x0984, B:275:0x098d, B:277:0x0993, B:279:0x0999, B:283:0x09ad, B:285:0x09b5, B:287:0x09bd, B:288:0x09c1, B:296:0x09d5, B:250:0x08f5, B:254:0x08fd, B:256:0x0910, B:258:0x0916, B:260:0x091c, B:262:0x0922, B:268:0x092d, B:246:0x089d, B:248:0x08a3), top: B:654:0x089d }] */
    /* JADX WARN: Code duplicated, block: B:301:0x0a44 A[Catch: all -> 0x08f8, TryCatch #12 {all -> 0x08f8, blocks: (B:298:0x0a2c, B:299:0x0a30, B:301:0x0a44, B:303:0x0a4a, B:305:0x0a4e, B:307:0x0a58, B:270:0x0984, B:275:0x098d, B:277:0x0993, B:279:0x0999, B:283:0x09ad, B:285:0x09b5, B:287:0x09bd, B:288:0x09c1, B:296:0x09d5, B:250:0x08f5, B:254:0x08fd, B:256:0x0910, B:258:0x0916, B:260:0x091c, B:262:0x0922, B:268:0x092d, B:246:0x089d, B:248:0x08a3), top: B:654:0x089d }] */
    /* JADX WARN: Code duplicated, block: B:303:0x0a4a A[Catch: all -> 0x08f8, TryCatch #12 {all -> 0x08f8, blocks: (B:298:0x0a2c, B:299:0x0a30, B:301:0x0a44, B:303:0x0a4a, B:305:0x0a4e, B:307:0x0a58, B:270:0x0984, B:275:0x098d, B:277:0x0993, B:279:0x0999, B:283:0x09ad, B:285:0x09b5, B:287:0x09bd, B:288:0x09c1, B:296:0x09d5, B:250:0x08f5, B:254:0x08fd, B:256:0x0910, B:258:0x0916, B:260:0x091c, B:262:0x0922, B:268:0x092d, B:246:0x089d, B:248:0x08a3), top: B:654:0x089d }] */
    /* JADX WARN: Code duplicated, block: B:310:0x0a5f  */
    /* JADX WARN: Code duplicated, block: B:313:0x0a64  */
    /* JADX WARN: Code duplicated, block: B:316:0x0a6a A[Catch: all -> 0x071f, TRY_ENTER, TryCatch #14 {all -> 0x071f, blocks: (B:360:0x0c0f, B:363:0x0c19, B:367:0x0c23, B:339:0x0b71, B:342:0x0b7b, B:347:0x0b86, B:350:0x0b8c, B:354:0x0b95, B:358:0x0b9d, B:333:0x0af9, B:335:0x0afd, B:337:0x0b03, B:316:0x0a6a, B:318:0x0a7b, B:321:0x0a81, B:227:0x0856, B:229:0x085f, B:231:0x0871, B:233:0x0877, B:240:0x088b, B:242:0x0891, B:220:0x07fe, B:222:0x0806, B:225:0x0810, B:228:0x0859, B:185:0x0726, B:187:0x072f, B:186:0x072b, B:172:0x06db, B:176:0x06e7), top: B:658:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:318:0x0a7b A[Catch: all -> 0x071f, TryCatch #14 {all -> 0x071f, blocks: (B:360:0x0c0f, B:363:0x0c19, B:367:0x0c23, B:339:0x0b71, B:342:0x0b7b, B:347:0x0b86, B:350:0x0b8c, B:354:0x0b95, B:358:0x0b9d, B:333:0x0af9, B:335:0x0afd, B:337:0x0b03, B:316:0x0a6a, B:318:0x0a7b, B:321:0x0a81, B:227:0x0856, B:229:0x085f, B:231:0x0871, B:233:0x0877, B:240:0x088b, B:242:0x0891, B:220:0x07fe, B:222:0x0806, B:225:0x0810, B:228:0x0859, B:185:0x0726, B:187:0x072f, B:186:0x072b, B:172:0x06db, B:176:0x06e7), top: B:658:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:320:0x0a7f  */
    /* JADX WARN: Code duplicated, block: B:324:0x0a89  */
    /* JADX WARN: Code duplicated, block: B:327:0x0a8e A[Catch: all -> 0x07ef, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x07ef, blocks: (B:327:0x0a8e, B:210:0x07a6, B:212:0x07aa), top: B:642:0x07a6 }] */
    /* JADX WARN: Code duplicated, block: B:331:0x0af6 A[PHI: r4 r10 r11 r12 r13 r14 r15 r21 r40 r41 r43 r47 r48 r49 r50 r51 r52 r53 r54 r55 r66 r67 r68 r74 r77
      0x0af6: PHI (r4v18 e37.j) = (r4v14 e37.j), (r4v20 e37.j) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r10v28 c70.fb) = (r10v25 c70.fb), (r10v29 c70.fb) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r11v24 e37.bt) = (r11v21 e37.bt), (r11v25 e37.bt) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r12v28 java.lang.String) = (r12v25 java.lang.String), (r12v29 java.lang.String) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r13v28 e37.bc_) = (r13v25 e37.bc_), (r13v29 e37.bc_) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r14v28 boolean) = (r14v25 boolean), (r14v29 boolean) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r15v28 boolean) = (r15v25 boolean), (r15v29 boolean) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r21v30 e37.j) = (r21v27 e37.j), (r21v31 e37.j) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r40v32 java.lang.String) = (r40v29 java.lang.String), (r40v33 java.lang.String) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r41v3 p51.k) = (r41v1 p51.k), (r41v4 p51.k) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r43v6 p51.k) = (r43v3 p51.k), (r43v7 p51.k) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r47v18 int) = (r47v15 int), (r47v19 int) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r48v20 int) = (r48v17 int), (r48v21 int) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r49v20 int) = (r49v17 int), (r49v21 int) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r50v2 e37.j) = (r50v1 e37.j), (r50v3 e37.j) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r51v12 int) = (r51v9 int), (r51v13 int) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r52v10 boolean) = (r52v7 boolean), (r52v11 boolean) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r53v6 int) = (r53v3 int), (r53v7 int) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r54v1 boolean) = (r54v0 boolean), (r54v2 boolean) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r55v3 int) = (r55v1 int), (r55v4 int) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r66v28 p69.g) = (r66v25 p69.g), (r66v29 p69.g) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r67v28 int) = (r67v25 int), (r67v29 int) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r68v28 int) = (r68v25 int), (r68v29 int) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r74v33 e37.j) = (r74v30 e37.j), (r74v34 e37.j) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]
      0x0af6: PHI (r77v28 p69.g) = (r77v25 p69.g), (r77v29 p69.g) binds: [B:326:0x0a8c, B:330:0x0af3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:333:0x0af9 A[Catch: all -> 0x071f, TRY_ENTER, TryCatch #14 {all -> 0x071f, blocks: (B:360:0x0c0f, B:363:0x0c19, B:367:0x0c23, B:339:0x0b71, B:342:0x0b7b, B:347:0x0b86, B:350:0x0b8c, B:354:0x0b95, B:358:0x0b9d, B:333:0x0af9, B:335:0x0afd, B:337:0x0b03, B:316:0x0a6a, B:318:0x0a7b, B:321:0x0a81, B:227:0x0856, B:229:0x085f, B:231:0x0871, B:233:0x0877, B:240:0x088b, B:242:0x0891, B:220:0x07fe, B:222:0x0806, B:225:0x0810, B:228:0x0859, B:185:0x0726, B:187:0x072f, B:186:0x072b, B:172:0x06db, B:176:0x06e7), top: B:658:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:335:0x0afd A[Catch: all -> 0x071f, TryCatch #14 {all -> 0x071f, blocks: (B:360:0x0c0f, B:363:0x0c19, B:367:0x0c23, B:339:0x0b71, B:342:0x0b7b, B:347:0x0b86, B:350:0x0b8c, B:354:0x0b95, B:358:0x0b9d, B:333:0x0af9, B:335:0x0afd, B:337:0x0b03, B:316:0x0a6a, B:318:0x0a7b, B:321:0x0a81, B:227:0x0856, B:229:0x085f, B:231:0x0871, B:233:0x0877, B:240:0x088b, B:242:0x0891, B:220:0x07fe, B:222:0x0806, B:225:0x0810, B:228:0x0859, B:185:0x0726, B:187:0x072f, B:186:0x072b, B:172:0x06db, B:176:0x06e7), top: B:658:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:342:0x0b7b A[Catch: all -> 0x071f, TryCatch #14 {all -> 0x071f, blocks: (B:360:0x0c0f, B:363:0x0c19, B:367:0x0c23, B:339:0x0b71, B:342:0x0b7b, B:347:0x0b86, B:350:0x0b8c, B:354:0x0b95, B:358:0x0b9d, B:333:0x0af9, B:335:0x0afd, B:337:0x0b03, B:316:0x0a6a, B:318:0x0a7b, B:321:0x0a81, B:227:0x0856, B:229:0x085f, B:231:0x0871, B:233:0x0877, B:240:0x088b, B:242:0x0891, B:220:0x07fe, B:222:0x0806, B:225:0x0810, B:228:0x0859, B:185:0x0726, B:187:0x072f, B:186:0x072b, B:172:0x06db, B:176:0x06e7), top: B:658:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:344:0x0b81  */
    /* JADX WARN: Code duplicated, block: B:347:0x0b86 A[Catch: all -> 0x071f, TryCatch #14 {all -> 0x071f, blocks: (B:360:0x0c0f, B:363:0x0c19, B:367:0x0c23, B:339:0x0b71, B:342:0x0b7b, B:347:0x0b86, B:350:0x0b8c, B:354:0x0b95, B:358:0x0b9d, B:333:0x0af9, B:335:0x0afd, B:337:0x0b03, B:316:0x0a6a, B:318:0x0a7b, B:321:0x0a81, B:227:0x0856, B:229:0x085f, B:231:0x0871, B:233:0x0877, B:240:0x088b, B:242:0x0891, B:220:0x07fe, B:222:0x0806, B:225:0x0810, B:228:0x0859, B:185:0x0726, B:187:0x072f, B:186:0x072b, B:172:0x06db, B:176:0x06e7), top: B:658:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:349:0x0b8a  */
    /* JADX WARN: Code duplicated, block: B:352:0x0b92  */
    /* JADX WARN: Code duplicated, block: B:354:0x0b95 A[Catch: all -> 0x071f, TRY_LEAVE, TryCatch #14 {all -> 0x071f, blocks: (B:360:0x0c0f, B:363:0x0c19, B:367:0x0c23, B:339:0x0b71, B:342:0x0b7b, B:347:0x0b86, B:350:0x0b8c, B:354:0x0b95, B:358:0x0b9d, B:333:0x0af9, B:335:0x0afd, B:337:0x0b03, B:316:0x0a6a, B:318:0x0a7b, B:321:0x0a81, B:227:0x0856, B:229:0x085f, B:231:0x0871, B:233:0x0877, B:240:0x088b, B:242:0x0891, B:220:0x07fe, B:222:0x0806, B:225:0x0810, B:228:0x0859, B:185:0x0726, B:187:0x072f, B:186:0x072b, B:172:0x06db, B:176:0x06e7), top: B:658:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:356:0x0b99  */
    /* JADX WARN: Code duplicated, block: B:360:0x0c0f A[Catch: all -> 0x071f, PHI: r2 r4 r10 r11 r12 r13 r14 r15 r16 r21 r40 r41 r43 r45 r47 r48 r49 r50 r51 r52 r53 r54 r55 r66 r67 r68 r74 r77
      0x0c0f: PHI (r2v37 java.lang.Object) = (r2v35 java.lang.Object), (r2v0 java.lang.Object) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r4v24 e37.j) = (r4v21 e37.j), (r4v32 e37.j) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r10v34 c70.fb) = (r10v31 c70.fb), (r10v35 c70.fb) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r11v30 e37.bt) = (r11v27 e37.bt), (r11v31 e37.bt) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r12v34 java.lang.String) = (r12v31 java.lang.String), (r12v35 java.lang.String) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r13v34 e37.bc_) = (r13v31 e37.bc_), (r13v35 e37.bc_) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r14v34 boolean) = (r14v31 boolean), (r14v35 boolean) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r15v34 boolean) = (r15v31 boolean), (r15v35 boolean) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r16v12 java.util.Set) = (r16v7 java.util.Set), (r16v22 java.util.Set) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r21v36 e37.j) = (r21v33 e37.j), (r21v39 e37.j) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r40v38 java.lang.String) = (r40v35 java.lang.String), (r40v39 java.lang.String) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r41v9 p51.k) = (r41v6 p51.k), (r41v10 p51.k) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r43v12 p51.k) = (r43v9 p51.k), (r43v13 p51.k) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r45v5 java.util.List) = (r45v2 java.util.List), (r45v6 java.util.List) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r47v24 int) = (r47v21 int), (r47v25 int) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r48v26 int) = (r48v23 int), (r48v27 int) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r49v26 int) = (r49v23 int), (r49v27 int) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r50v8 e37.j) = (r50v5 e37.j), (r50v9 e37.j) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r51v18 int) = (r51v15 int), (r51v19 int) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r52v16 boolean) = (r52v13 boolean), (r52v17 boolean) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r53v12 int) = (r53v9 int), (r53v13 int) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r54v7 boolean) = (r54v4 boolean), (r54v8 boolean) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r55v9 int) = (r55v6 int), (r55v10 int) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r66v34 p69.g) = (r66v31 p69.g), (r66v35 p69.g) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r67v34 int) = (r67v31 int), (r67v35 int) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r68v34 int) = (r68v31 int), (r68v35 int) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r74v39 e37.j) = (r74v36 e37.j), (r74v40 e37.j) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r77v34 p69.g) = (r77v31 p69.g), (r77v35 p69.g) binds: [B:359:0x0c0d, B:19:0x020a] A[DONT_GENERATE, DONT_INLINE], TryCatch #14 {all -> 0x071f, blocks: (B:360:0x0c0f, B:363:0x0c19, B:367:0x0c23, B:339:0x0b71, B:342:0x0b7b, B:347:0x0b86, B:350:0x0b8c, B:354:0x0b95, B:358:0x0b9d, B:333:0x0af9, B:335:0x0afd, B:337:0x0b03, B:316:0x0a6a, B:318:0x0a7b, B:321:0x0a81, B:227:0x0856, B:229:0x085f, B:231:0x0871, B:233:0x0877, B:240:0x088b, B:242:0x0891, B:220:0x07fe, B:222:0x0806, B:225:0x0810, B:228:0x0859, B:185:0x0726, B:187:0x072f, B:186:0x072b, B:172:0x06db, B:176:0x06e7), top: B:658:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:362:0x0c17 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:363:0x0c19 A[Catch: all -> 0x071f, TryCatch #14 {all -> 0x071f, blocks: (B:360:0x0c0f, B:363:0x0c19, B:367:0x0c23, B:339:0x0b71, B:342:0x0b7b, B:347:0x0b86, B:350:0x0b8c, B:354:0x0b95, B:358:0x0b9d, B:333:0x0af9, B:335:0x0afd, B:337:0x0b03, B:316:0x0a6a, B:318:0x0a7b, B:321:0x0a81, B:227:0x0856, B:229:0x085f, B:231:0x0871, B:233:0x0877, B:240:0x088b, B:242:0x0891, B:220:0x07fe, B:222:0x0806, B:225:0x0810, B:228:0x0859, B:185:0x0726, B:187:0x072f, B:186:0x072b, B:172:0x06db, B:176:0x06e7), top: B:658:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:364:0x0c1e  */
    /* JADX WARN: Code duplicated, block: B:367:0x0c23 A[Catch: all -> 0x071f, TRY_LEAVE, TryCatch #14 {all -> 0x071f, blocks: (B:360:0x0c0f, B:363:0x0c19, B:367:0x0c23, B:339:0x0b71, B:342:0x0b7b, B:347:0x0b86, B:350:0x0b8c, B:354:0x0b95, B:358:0x0b9d, B:333:0x0af9, B:335:0x0afd, B:337:0x0b03, B:316:0x0a6a, B:318:0x0a7b, B:321:0x0a81, B:227:0x0856, B:229:0x085f, B:231:0x0871, B:233:0x0877, B:240:0x088b, B:242:0x0891, B:220:0x07fe, B:222:0x0806, B:225:0x0810, B:228:0x0859, B:185:0x0726, B:187:0x072f, B:186:0x072b, B:172:0x06db, B:176:0x06e7), top: B:658:0x06db }] */
    /* JADX WARN: Code duplicated, block: B:371:0x0c35 A[Catch: all -> 0x0c56, TryCatch #10 {all -> 0x0c56, blocks: (B:369:0x0c2b, B:371:0x0c35, B:373:0x0c3f), top: B:650:0x0c2b }] */
    /* JADX WARN: Code duplicated, block: B:386:0x0c60 A[Catch: all -> 0x0c4e, TryCatch #5 {all -> 0x0c4e, blocks: (B:375:0x0c45, B:380:0x0c51, B:386:0x0c60, B:388:0x0c66, B:409:0x0cb0, B:418:0x0cc4, B:426:0x0ce7, B:431:0x0cf0, B:438:0x0cfe, B:440:0x0d07, B:444:0x0d11, B:446:0x0d16, B:460:0x0d60, B:463:0x0d65, B:467:0x0d70, B:470:0x0d75, B:473:0x0d7c, B:476:0x0d82, B:484:0x0d98, B:494:0x0daf, B:498:0x0db8, B:500:0x0dbc, B:508:0x0dd2, B:454:0x0d28, B:395:0x0c76, B:401:0x0c9a, B:398:0x0c82, B:400:0x0c86, B:404:0x0ca7, B:357:0x0b9b), top: B:641:0x0b9b, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:388:0x0c66 A[Catch: all -> 0x0c4e, TRY_LEAVE, TryCatch #5 {all -> 0x0c4e, blocks: (B:375:0x0c45, B:380:0x0c51, B:386:0x0c60, B:388:0x0c66, B:409:0x0cb0, B:418:0x0cc4, B:426:0x0ce7, B:431:0x0cf0, B:438:0x0cfe, B:440:0x0d07, B:444:0x0d11, B:446:0x0d16, B:460:0x0d60, B:463:0x0d65, B:467:0x0d70, B:470:0x0d75, B:473:0x0d7c, B:476:0x0d82, B:484:0x0d98, B:494:0x0daf, B:498:0x0db8, B:500:0x0dbc, B:508:0x0dd2, B:454:0x0d28, B:395:0x0c76, B:401:0x0c9a, B:398:0x0c82, B:400:0x0c86, B:404:0x0ca7, B:357:0x0b9b), top: B:641:0x0b9b, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:392:0x0c70  */
    /* JADX WARN: Code duplicated, block: B:394:0x0c74 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:403:0x0ca4  */
    /* JADX WARN: Code duplicated, block: B:407:0x0cac  */
    /* JADX WARN: Code duplicated, block: B:411:0x0cb4  */
    /* JADX WARN: Code duplicated, block: B:413:0x0cb8  */
    /* JADX WARN: Code duplicated, block: B:416:0x0cc0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:420:0x0cdb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:424:0x0ce3  */
    /* JADX WARN: Code duplicated, block: B:426:0x0ce7 A[Catch: all -> 0x0c4e, TryCatch #5 {all -> 0x0c4e, blocks: (B:375:0x0c45, B:380:0x0c51, B:386:0x0c60, B:388:0x0c66, B:409:0x0cb0, B:418:0x0cc4, B:426:0x0ce7, B:431:0x0cf0, B:438:0x0cfe, B:440:0x0d07, B:444:0x0d11, B:446:0x0d16, B:460:0x0d60, B:463:0x0d65, B:467:0x0d70, B:470:0x0d75, B:473:0x0d7c, B:476:0x0d82, B:484:0x0d98, B:494:0x0daf, B:498:0x0db8, B:500:0x0dbc, B:508:0x0dd2, B:454:0x0d28, B:395:0x0c76, B:401:0x0c9a, B:398:0x0c82, B:400:0x0c86, B:404:0x0ca7, B:357:0x0b9b), top: B:641:0x0b9b, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:428:0x0cec  */
    /* JADX WARN: Code duplicated, block: B:431:0x0cf0 A[Catch: all -> 0x0c4e, TryCatch #5 {all -> 0x0c4e, blocks: (B:375:0x0c45, B:380:0x0c51, B:386:0x0c60, B:388:0x0c66, B:409:0x0cb0, B:418:0x0cc4, B:426:0x0ce7, B:431:0x0cf0, B:438:0x0cfe, B:440:0x0d07, B:444:0x0d11, B:446:0x0d16, B:460:0x0d60, B:463:0x0d65, B:467:0x0d70, B:470:0x0d75, B:473:0x0d7c, B:476:0x0d82, B:484:0x0d98, B:494:0x0daf, B:498:0x0db8, B:500:0x0dbc, B:508:0x0dd2, B:454:0x0d28, B:395:0x0c76, B:401:0x0c9a, B:398:0x0c82, B:400:0x0c86, B:404:0x0ca7, B:357:0x0b9b), top: B:641:0x0b9b, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:433:0x0cf4  */
    /* JADX WARN: Code duplicated, block: B:435:0x0cf8  */
    /* JADX WARN: Code duplicated, block: B:437:0x0cfc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:448:0x0d1c  */
    /* JADX WARN: Code duplicated, block: B:450:0x0d20  */
    /* JADX WARN: Code duplicated, block: B:452:0x0d24  */
    /* JADX WARN: Code duplicated, block: B:454:0x0d28 A[Catch: all -> 0x0c4e, TryCatch #5 {all -> 0x0c4e, blocks: (B:375:0x0c45, B:380:0x0c51, B:386:0x0c60, B:388:0x0c66, B:409:0x0cb0, B:418:0x0cc4, B:426:0x0ce7, B:431:0x0cf0, B:438:0x0cfe, B:440:0x0d07, B:444:0x0d11, B:446:0x0d16, B:460:0x0d60, B:463:0x0d65, B:467:0x0d70, B:470:0x0d75, B:473:0x0d7c, B:476:0x0d82, B:484:0x0d98, B:494:0x0daf, B:498:0x0db8, B:500:0x0dbc, B:508:0x0dd2, B:454:0x0d28, B:395:0x0c76, B:401:0x0c9a, B:398:0x0c82, B:400:0x0c86, B:404:0x0ca7, B:357:0x0b9b), top: B:641:0x0b9b, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:457:0x0d5b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:478:0x0d8c  */
    /* JADX WARN: Code duplicated, block: B:481:0x0d92 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:484:0x0d98 A[Catch: all -> 0x0c4e, TryCatch #5 {all -> 0x0c4e, blocks: (B:375:0x0c45, B:380:0x0c51, B:386:0x0c60, B:388:0x0c66, B:409:0x0cb0, B:418:0x0cc4, B:426:0x0ce7, B:431:0x0cf0, B:438:0x0cfe, B:440:0x0d07, B:444:0x0d11, B:446:0x0d16, B:460:0x0d60, B:463:0x0d65, B:467:0x0d70, B:470:0x0d75, B:473:0x0d7c, B:476:0x0d82, B:484:0x0d98, B:494:0x0daf, B:498:0x0db8, B:500:0x0dbc, B:508:0x0dd2, B:454:0x0d28, B:395:0x0c76, B:401:0x0c9a, B:398:0x0c82, B:400:0x0c86, B:404:0x0ca7, B:357:0x0b9b), top: B:641:0x0b9b, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:487:0x0da2  */
    /* JADX WARN: Code duplicated, block: B:489:0x0da6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:494:0x0daf A[Catch: all -> 0x0c4e, TryCatch #5 {all -> 0x0c4e, blocks: (B:375:0x0c45, B:380:0x0c51, B:386:0x0c60, B:388:0x0c66, B:409:0x0cb0, B:418:0x0cc4, B:426:0x0ce7, B:431:0x0cf0, B:438:0x0cfe, B:440:0x0d07, B:444:0x0d11, B:446:0x0d16, B:460:0x0d60, B:463:0x0d65, B:467:0x0d70, B:470:0x0d75, B:473:0x0d7c, B:476:0x0d82, B:484:0x0d98, B:494:0x0daf, B:498:0x0db8, B:500:0x0dbc, B:508:0x0dd2, B:454:0x0d28, B:395:0x0c76, B:401:0x0c9a, B:398:0x0c82, B:400:0x0c86, B:404:0x0ca7, B:357:0x0b9b), top: B:641:0x0b9b, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:496:0x0db3  */
    /* JADX WARN: Code duplicated, block: B:498:0x0db8 A[Catch: all -> 0x0c4e, TryCatch #5 {all -> 0x0c4e, blocks: (B:375:0x0c45, B:380:0x0c51, B:386:0x0c60, B:388:0x0c66, B:409:0x0cb0, B:418:0x0cc4, B:426:0x0ce7, B:431:0x0cf0, B:438:0x0cfe, B:440:0x0d07, B:444:0x0d11, B:446:0x0d16, B:460:0x0d60, B:463:0x0d65, B:467:0x0d70, B:470:0x0d75, B:473:0x0d7c, B:476:0x0d82, B:484:0x0d98, B:494:0x0daf, B:498:0x0db8, B:500:0x0dbc, B:508:0x0dd2, B:454:0x0d28, B:395:0x0c76, B:401:0x0c9a, B:398:0x0c82, B:400:0x0c86, B:404:0x0ca7, B:357:0x0b9b), top: B:641:0x0b9b, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:500:0x0dbc A[Catch: all -> 0x0c4e, TRY_LEAVE, TryCatch #5 {all -> 0x0c4e, blocks: (B:375:0x0c45, B:380:0x0c51, B:386:0x0c60, B:388:0x0c66, B:409:0x0cb0, B:418:0x0cc4, B:426:0x0ce7, B:431:0x0cf0, B:438:0x0cfe, B:440:0x0d07, B:444:0x0d11, B:446:0x0d16, B:460:0x0d60, B:463:0x0d65, B:467:0x0d70, B:470:0x0d75, B:473:0x0d7c, B:476:0x0d82, B:484:0x0d98, B:494:0x0daf, B:498:0x0db8, B:500:0x0dbc, B:508:0x0dd2, B:454:0x0d28, B:395:0x0c76, B:401:0x0c9a, B:398:0x0c82, B:400:0x0c86, B:404:0x0ca7, B:357:0x0b9b), top: B:641:0x0b9b, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:504:0x0dca A[Catch: all -> 0x0e96, TRY_LEAVE, TryCatch #9 {all -> 0x0e96, blocks: (B:502:0x0dc2, B:504:0x0dca, B:510:0x0dd6), top: B:648:0x0dc2 }] */
    /* JADX WARN: Code duplicated, block: B:507:0x0dd0  */
    /* JADX WARN: Code duplicated, block: B:510:0x0dd6 A[Catch: all -> 0x0e96, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x0e96, blocks: (B:502:0x0dc2, B:504:0x0dca, B:510:0x0dd6), top: B:648:0x0dc2 }] */
    /* JADX WARN: Code duplicated, block: B:527:0x0e9d A[Catch: all -> 0x0e90, TRY_LEAVE, TryCatch #7 {all -> 0x0e90, blocks: (B:518:0x0e8c, B:527:0x0e9d, B:531:0x0ead, B:533:0x0ec1, B:535:0x0ec5, B:537:0x0ec9, B:539:0x0ed1, B:544:0x0ee0, B:545:0x0ee2, B:547:0x0ee8, B:549:0x0eee, B:551:0x0ef5, B:557:0x0f00, B:560:0x0f08, B:562:0x0f0c), top: B:644:0x0e8c }] */
    /* JADX WARN: Code duplicated, block: B:533:0x0ec1 A[Catch: all -> 0x0e90, TryCatch #7 {all -> 0x0e90, blocks: (B:518:0x0e8c, B:527:0x0e9d, B:531:0x0ead, B:533:0x0ec1, B:535:0x0ec5, B:537:0x0ec9, B:539:0x0ed1, B:544:0x0ee0, B:545:0x0ee2, B:547:0x0ee8, B:549:0x0eee, B:551:0x0ef5, B:557:0x0f00, B:560:0x0f08, B:562:0x0f0c), top: B:644:0x0e8c }] */
    /* JADX WARN: Code duplicated, block: B:539:0x0ed1 A[Catch: all -> 0x0e90, TryCatch #7 {all -> 0x0e90, blocks: (B:518:0x0e8c, B:527:0x0e9d, B:531:0x0ead, B:533:0x0ec1, B:535:0x0ec5, B:537:0x0ec9, B:539:0x0ed1, B:544:0x0ee0, B:545:0x0ee2, B:547:0x0ee8, B:549:0x0eee, B:551:0x0ef5, B:557:0x0f00, B:560:0x0f08, B:562:0x0f0c), top: B:644:0x0e8c }] */
    /* JADX WARN: Code duplicated, block: B:547:0x0ee8 A[Catch: all -> 0x0e90, TryCatch #7 {all -> 0x0e90, blocks: (B:518:0x0e8c, B:527:0x0e9d, B:531:0x0ead, B:533:0x0ec1, B:535:0x0ec5, B:537:0x0ec9, B:539:0x0ed1, B:544:0x0ee0, B:545:0x0ee2, B:547:0x0ee8, B:549:0x0eee, B:551:0x0ef5, B:557:0x0f00, B:560:0x0f08, B:562:0x0f0c), top: B:644:0x0e8c }] */
    /* JADX WARN: Code duplicated, block: B:549:0x0eee A[Catch: all -> 0x0e90, TryCatch #7 {all -> 0x0e90, blocks: (B:518:0x0e8c, B:527:0x0e9d, B:531:0x0ead, B:533:0x0ec1, B:535:0x0ec5, B:537:0x0ec9, B:539:0x0ed1, B:544:0x0ee0, B:545:0x0ee2, B:547:0x0ee8, B:549:0x0eee, B:551:0x0ef5, B:557:0x0f00, B:560:0x0f08, B:562:0x0f0c), top: B:644:0x0e8c }] */
    /* JADX WARN: Code duplicated, block: B:551:0x0ef5 A[Catch: all -> 0x0e90, TryCatch #7 {all -> 0x0e90, blocks: (B:518:0x0e8c, B:527:0x0e9d, B:531:0x0ead, B:533:0x0ec1, B:535:0x0ec5, B:537:0x0ec9, B:539:0x0ed1, B:544:0x0ee0, B:545:0x0ee2, B:547:0x0ee8, B:549:0x0eee, B:551:0x0ef5, B:557:0x0f00, B:560:0x0f08, B:562:0x0f0c), top: B:644:0x0e8c }] */
    /* JADX WARN: Code duplicated, block: B:553:0x0ef9  */
    /* JADX WARN: Code duplicated, block: B:555:0x0efc  */
    /* JADX WARN: Code duplicated, block: B:556:0x0efe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:557:0x0f00 A[Catch: all -> 0x0e90, TryCatch #7 {all -> 0x0e90, blocks: (B:518:0x0e8c, B:527:0x0e9d, B:531:0x0ead, B:533:0x0ec1, B:535:0x0ec5, B:537:0x0ec9, B:539:0x0ed1, B:544:0x0ee0, B:545:0x0ee2, B:547:0x0ee8, B:549:0x0eee, B:551:0x0ef5, B:557:0x0f00, B:560:0x0f08, B:562:0x0f0c), top: B:644:0x0e8c }] */
    /* JADX WARN: Code duplicated, block: B:559:0x0f06  */
    /* JADX WARN: Code duplicated, block: B:560:0x0f08 A[Catch: all -> 0x0e90, TryCatch #7 {all -> 0x0e90, blocks: (B:518:0x0e8c, B:527:0x0e9d, B:531:0x0ead, B:533:0x0ec1, B:535:0x0ec5, B:537:0x0ec9, B:539:0x0ed1, B:544:0x0ee0, B:545:0x0ee2, B:547:0x0ee8, B:549:0x0eee, B:551:0x0ef5, B:557:0x0f00, B:560:0x0f08, B:562:0x0f0c), top: B:644:0x0e8c }] */
    /* JADX WARN: Code duplicated, block: B:565:0x0f15  */
    /* JADX WARN: Code duplicated, block: B:568:0x0f1b  */
    /* JADX WARN: Code duplicated, block: B:571:0x0f21  */
    /* JADX WARN: Code duplicated, block: B:574:0x0f27  */
    /* JADX WARN: Code duplicated, block: B:577:0x0f2d  */
    /* JADX WARN: Code duplicated, block: B:580:0x0f33  */
    /* JADX WARN: Code duplicated, block: B:583:0x0f39  */
    /* JADX WARN: Code duplicated, block: B:588:0x0fe7 A[Catch: all -> 0x0044, PHI: r1 r4 r11 r13 r14 r15 r29 r43 r47 r48 r49 r50 r51 r52 r53 r54 r55 r57 r58 r59 r60 r61 r62 r63 r64 r67 r68
      0x0fe7: PHI (r1v70 p70.b2) = (r1v66 p70.b2), (r1v71 p70.b2) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r4v36 int) = (r4v33 int), (r4v37 int) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r11v35 e37.bt) = (r11v32 e37.bt), (r11v36 e37.bt) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r13v39 e37.bc_) = (r13v36 e37.bc_), (r13v40 e37.bc_) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r14v39 boolean) = (r14v36 boolean), (r14v40 boolean) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r15v39 boolean) = (r15v36 boolean), (r15v40 boolean) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r29v2 p70.b6) = (r29v1 p70.b6), (r29v4 p70.b6) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r43v17 p51.k) = (r43v14 p51.k), (r43v19 p51.k) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r47v29 int) = (r47v26 int), (r47v30 int) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r48v31 int) = (r48v28 int), (r48v32 int) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r49v31 int) = (r49v28 int), (r49v32 int) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r50v13 e37.j) = (r50v10 e37.j), (r50v14 e37.j) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r51v23 int) = (r51v20 int), (r51v24 int) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r52v21 boolean) = (r52v18 boolean), (r52v22 boolean) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r53v17 int) = (r53v14 int), (r53v18 int) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r54v12 boolean) = (r54v9 boolean), (r54v13 boolean) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r55v14 int) = (r55v11 int), (r55v15 int) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r57v6 int) = (r57v3 int), (r57v7 int) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r58v6 int) = (r58v3 int), (r58v7 int) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r59v7 int) = (r59v4 int), (r59v8 int) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r60v6 int) = (r60v3 int), (r60v7 int) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r61v6 int) = (r61v3 int), (r61v7 int) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r62v4 boolean) = (r62v1 boolean), (r62v5 boolean) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r63v6 int) = (r63v3 int), (r63v7 int) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r64v1 p70.b2) = (r64v0 p70.b2), (r64v2 p70.b2) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r67v39 int) = (r67v36 int), (r67v40 int) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0fe7: PHI (r68v39 int) = (r68v36 int), (r68v40 int) binds: [B:587:0x0fe5, B:13:0x0112] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0044, blocks: (B:5:0x003f, B:615:0x1149, B:617:0x115a, B:620:0x1160, B:621:0x116d, B:623:0x1174, B:10:0x00a7, B:604:0x10a7, B:606:0x10ab, B:610:0x10b6, B:611:0x10b9, B:13:0x0112, B:588:0x0fe7, B:599:0x1019, B:601:0x101d, B:592:0x0ff1, B:594:0x1008, B:597:0x100e, B:16:0x01a5, B:586:0x0fdf, B:19:0x020a, B:22:0x0265, B:25:0x02be, B:330:0x0af3, B:28:0x0307, B:328:0x0ae8, B:31:0x034c, B:34:0x0391, B:37:0x03ca, B:40:0x0403, B:215:0x07ec, B:218:0x07f2, B:43:0x043c, B:213:0x07e3, B:46:0x0467, B:49:0x0492, B:169:0x06cd, B:170:0x06d5, B:52:0x04bd, B:163:0x068e, B:165:0x0694, B:55:0x04e8, B:159:0x065b, B:161:0x065f, B:155:0x0629, B:157:0x062f), top: B:635:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:590:0x0fed A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:591:0x0fef A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:594:0x1008 A[Catch: all -> 0x0044, TryCatch #2 {all -> 0x0044, blocks: (B:5:0x003f, B:615:0x1149, B:617:0x115a, B:620:0x1160, B:621:0x116d, B:623:0x1174, B:10:0x00a7, B:604:0x10a7, B:606:0x10ab, B:610:0x10b6, B:611:0x10b9, B:13:0x0112, B:588:0x0fe7, B:599:0x1019, B:601:0x101d, B:592:0x0ff1, B:594:0x1008, B:597:0x100e, B:16:0x01a5, B:586:0x0fdf, B:19:0x020a, B:22:0x0265, B:25:0x02be, B:330:0x0af3, B:28:0x0307, B:328:0x0ae8, B:31:0x034c, B:34:0x0391, B:37:0x03ca, B:40:0x0403, B:215:0x07ec, B:218:0x07f2, B:43:0x043c, B:213:0x07e3, B:46:0x0467, B:49:0x0492, B:169:0x06cd, B:170:0x06d5, B:52:0x04bd, B:163:0x068e, B:165:0x0694, B:55:0x04e8, B:159:0x065b, B:161:0x065f, B:155:0x0629, B:157:0x062f), top: B:635:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:596:0x100c  */
    /* JADX WARN: Code duplicated, block: B:599:0x1019 A[Catch: all -> 0x0044, TryCatch #2 {all -> 0x0044, blocks: (B:5:0x003f, B:615:0x1149, B:617:0x115a, B:620:0x1160, B:621:0x116d, B:623:0x1174, B:10:0x00a7, B:604:0x10a7, B:606:0x10ab, B:610:0x10b6, B:611:0x10b9, B:13:0x0112, B:588:0x0fe7, B:599:0x1019, B:601:0x101d, B:592:0x0ff1, B:594:0x1008, B:597:0x100e, B:16:0x01a5, B:586:0x0fdf, B:19:0x020a, B:22:0x0265, B:25:0x02be, B:330:0x0af3, B:28:0x0307, B:328:0x0ae8, B:31:0x034c, B:34:0x0391, B:37:0x03ca, B:40:0x0403, B:215:0x07ec, B:218:0x07f2, B:43:0x043c, B:213:0x07e3, B:46:0x0467, B:49:0x0492, B:169:0x06cd, B:170:0x06d5, B:52:0x04bd, B:163:0x068e, B:165:0x0694, B:55:0x04e8, B:159:0x065b, B:161:0x065f, B:155:0x0629, B:157:0x062f), top: B:635:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:603:0x10a5 A[PHI: r1 r4 r11 r13 r14 r15 r47 r48 r49 r50 r51 r52 r53 r54 r55 r57 r58 r59 r60 r61 r62 r63 r64 r67 r68
      0x10a5: PHI (r1v72 p70.b2) = (r1v70 p70.b2), (r1v70 p70.b2), (r1v70 p70.b2), (r1v73 p70.b2) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r4v38 int) = (r4v36 int), (r4v36 int), (r4v36 int), (r4v39 int) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r11v37 e37.bt) = (r11v35 e37.bt), (r11v35 e37.bt), (r11v35 e37.bt), (r11v38 e37.bt) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r13v41 e37.bc_) = (r13v39 e37.bc_), (r13v39 e37.bc_), (r13v39 e37.bc_), (r13v42 e37.bc_) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r14v41 boolean) = (r14v39 boolean), (r14v39 boolean), (r14v39 boolean), (r14v42 boolean) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r15v41 boolean) = (r15v39 boolean), (r15v39 boolean), (r15v39 boolean), (r15v42 boolean) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r47v31 int) = (r47v29 int), (r47v29 int), (r47v29 int), (r47v32 int) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r48v33 int) = (r48v31 int), (r48v31 int), (r48v31 int), (r48v34 int) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r49v33 int) = (r49v31 int), (r49v31 int), (r49v31 int), (r49v34 int) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r50v15 e37.j) = (r50v13 e37.j), (r50v13 e37.j), (r50v13 e37.j), (r50v16 e37.j) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r51v25 int) = (r51v23 int), (r51v23 int), (r51v23 int), (r51v26 int) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r52v23 boolean) = (r52v21 boolean), (r52v21 boolean), (r52v21 boolean), (r52v24 boolean) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r53v19 int) = (r53v17 int), (r53v17 int), (r53v17 int), (r53v20 int) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r54v14 boolean) = (r54v12 boolean), (r54v12 boolean), (r54v12 boolean), (r54v15 boolean) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r55v16 int) = (r55v14 int), (r55v14 int), (r55v14 int), (r55v17 int) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r57v8 int) = (r57v6 int), (r57v6 int), (r57v6 int), (r57v9 int) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r58v8 int) = (r58v6 int), (r58v6 int), (r58v6 int), (r58v9 int) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r59v9 int) = (r59v7 int), (r59v7 int), (r59v7 int), (r59v10 int) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r60v8 int) = (r60v6 int), (r60v6 int), (r60v6 int), (r60v9 int) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r61v8 int) = (r61v6 int), (r61v6 int), (r61v6 int), (r61v9 int) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r62v6 boolean) = (r62v4 boolean), (r62v4 boolean), (r62v4 boolean), (r62v7 boolean) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r63v8 int) = (r63v6 int), (r63v6 int), (r63v6 int), (r63v9 int) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r64v3 p70.b2) = (r64v1 p70.b2), (r64v1 p70.b2), (r64v1 p70.b2), (r64v4 p70.b2) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r67v41 int) = (r67v39 int), (r67v39 int), (r67v39 int), (r67v42 int) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x10a5: PHI (r68v41 int) = (r68v39 int), (r68v39 int), (r68v39 int), (r68v42 int) binds: [B:598:0x1017, B:600:0x101b, B:602:0x10a3, B:10:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:604:0x10a7 A[Catch: all -> 0x0044, TryCatch #2 {all -> 0x0044, blocks: (B:5:0x003f, B:615:0x1149, B:617:0x115a, B:620:0x1160, B:621:0x116d, B:623:0x1174, B:10:0x00a7, B:604:0x10a7, B:606:0x10ab, B:610:0x10b6, B:611:0x10b9, B:13:0x0112, B:588:0x0fe7, B:599:0x1019, B:601:0x101d, B:592:0x0ff1, B:594:0x1008, B:597:0x100e, B:16:0x01a5, B:586:0x0fdf, B:19:0x020a, B:22:0x0265, B:25:0x02be, B:330:0x0af3, B:28:0x0307, B:328:0x0ae8, B:31:0x034c, B:34:0x0391, B:37:0x03ca, B:40:0x0403, B:215:0x07ec, B:218:0x07f2, B:43:0x043c, B:213:0x07e3, B:46:0x0467, B:49:0x0492, B:169:0x06cd, B:170:0x06d5, B:52:0x04bd, B:163:0x068e, B:165:0x0694, B:55:0x04e8, B:159:0x065b, B:161:0x065f, B:155:0x0629, B:157:0x062f), top: B:635:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:608:0x10b2  */
    /* JADX WARN: Code duplicated, block: B:633:0x0ea6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:650:0x0c2b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:652:0x0735 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:656:0x0c76 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:658:0x06db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0718, code lost:
    
        if (r2 != r56) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x07ea, code lost:
    
        if (r2 != r56) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0854, code lost:
    
        if (r2 != r56) goto L227;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x08f3, code lost:
    
        if (r2 != r56) goto L250;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0982, code lost:
    
        if (r2 != r56) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0a2a, code lost:
    
        if (r2 != r56) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x0af1, code lost:
    
        if (r2 != r56) goto L330;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x0b6f, code lost:
    
        if (r2 != r56) goto L339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:513:0x0e7e, code lost:
    
        if (r2 != r56) goto L514;
     */
    /* JADX WARN: Code restructure failed: missing block: B:613:0x1146, code lost:
    
        if (r2 == r56) goto L614;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:285:0x09b5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:316:0x0a6a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:331:0x0af6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:352:0x0b92, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:411:0x0cb4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:426:0x0ce7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:433:0x0cf4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:496:0x0db3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:549:0x0eee, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B28(c70.fb r71, p69.g r72, java.lang.String r73, e37.bc_ r74, boolean r75, boolean r76, p69.g r77, e32.jm r78) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 4526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.B28(c70.fb, p69.g, java.lang.String, e37.bc_, boolean, boolean, p69.g, e32.jm):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    public final void B32(String str, boolean z) {
        boolean z8;
        boolean z10;
        h2 h2VarS6;
        r1 r1Var;
        String str2;
        if (VK()) {
            return;
        }
        if (!z) {
            hb hbVar = this.M5;
            this.M5 = hbVar != null ? hb.B38(hbVar, 31) : null;
        }
        if (z && XM()) {
            z8 = B17();
        }
        d54.n9 n9Var = this.NL;
        g3.w wVar = this.N3;
        if (z && n4.br.J(wVar.G().CJ) > 0 && (r1Var = (r1) n9Var.D.getValue()) != null && (str2 = r1Var.B) != null) {
            z10 = str2.contentEquals(wVar.G().CH);
        }
        if (XP()) {
            PB(this, false, new g9(this, str, (byte) 0), 1);
        } else {
            B26(str);
        }
        if (z10) {
            CharSequence charSequence = wVar.G().CH;
            n9Var.getClass();
            if (d54.n9.L(charSequence)) {
                n9Var.D.setValue(new r1(charSequence.toString(), true));
            }
        }
        if (!z8 || (h2VarS6 = S6()) == null) {
            return;
        }
        h2VarS6.H = Q3();
    }

    public final void B33(boolean z) {
        this.LL.setValue(Boolean.valueOf(z));
        if (this.CG.J) {
            String strTQ = TQ();
            e59.h hVar = this.KG.B;
            if (hVar != null) {
                if (!z || hVar.BK(strTQ) == e59.l.CF) {
                    e59.c.B(hVar.B8, new k32.bp(strTQ), this, z);
                }
            }
        }
    }

    public final boolean B34(d98.h7 h7Var) {
        e37.j jVar;
        e37.j jVarPN;
        boolean zQG = QG(h7Var);
        boolean zPD = PD(h7Var);
        if (((ks) this.K6.getValue()) == h7Var) {
            ks ksVarC = this.CG.C(h7Var);
            if (ksVarC == h7Var) {
                ksVarC = null;
            }
            this.K6.setValue(ksVarC);
        }
        if (SS() && (jVar = this.KT) != null) {
            e37.bw bwVar = this.KF;
            e37.br brVarB10 = B10(this);
            e37.bb bbVar = bwVar.B;
            if (bbVar != null) {
                e37.s sVarCG = bbVar.CG(brVarB10);
                if ((sVarCG != null ? sVarCG.B() : null) == jVar && (jVarPN = PN(this, V6(), 2)) != null) {
                    PH(jVarPN);
                }
            }
        }
        nb nbVar = this.CG;
        ArrayList arrayList = nbVar.C;
        p52.b7.BG(arrayList, new e31.n(h7Var, (byte) 5), true);
        n9 n9Var = (n9) p52.b2.CF(arrayList);
        if (n9Var == null) {
            onDestroy();
            return false;
        }
        nbVar.F.setValue(n9Var);
        nbVar.H.P(nbVar.H.N() + 1);
        ZF(h7Var);
        this.RH = c3.CM;
        if (((ks) this.K7.getValue()) == h7Var) {
            this.K7.setValue(null);
        }
        if (zPD) {
            QJ();
        }
        if (zQG) {
            if (XM()) {
                ZG();
                B41();
                PP();
            }
            this.P8 = null;
            this.PW = null;
            this.PM = null;
            this.PN = null;
            this.PP = null;
            this.PX = null;
            this.PR = null;
            byte b = 16;
            this.PV = new c72.c3(b);
            this.PS = new c72.c3(b);
            this.PT = new c72.c3(b);
            this.PQ = new c72.c3(b);
            this.PL.setValue(new bq((byte) 10));
            this.P7 = new c72.c3(b);
            this.PD = fv.CH;
        }
        return true;
    }

    public final void B35() {
        hb hbVar = this.M5;
        if (hbVar != null) {
            c9 c9VarRN = RN();
            ((e38.cm) c9VarRN.B).BD.removeAll(hbVar.B39());
        }
        this.M5 = null;
    }

    public final void B36() {
        Object next;
        e38.cm cmVar = (e38.cm) RN().B;
        for (p51.k kVar : p52.bk.BP(cmVar.BJ)) {
            p82.c cVar = (p82.c) kVar.CF;
            p58.k kVar2 = (p90.z) kVar.CG;
            if (!((p90.cm) kVar2).S() && !cmVar.BG().contains(cVar)) {
                ListIterator listIterator = cmVar.BF.listIterator();
                do {
                    j4.b6 b6Var = (j4.b6) listIterator;
                    next = null;
                    if (!b6Var.hasNext()) {
                        break;
                    } else {
                        next = b6Var.next();
                    }
                } while (!p70.q.H(((e38.bq) next).B17(), cVar));
                e38.bj bjVar = next instanceof e38.bj ? (e38.bj) next : null;
                if (bjVar == null || bjVar.BN() != null) {
                    ((p90.cm) kVar2).J(null);
                } else {
                    bjVar.Q4(false);
                    bjVar.R3(true);
                    ((p90.b0) kVar2).C5(p51.b2.B);
                }
            }
        }
    }

    public final void B37() {
        if (!this.MG || S9() != null) {
            BB7();
        } else if (SR()) {
            h9.cf cfVar = this.LJ;
            cfVar.P(cfVar.N() + 1);
            this.Q4.BN(new d55.br(this, null, (byte) 3));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0050, code lost:
    
        if (PG(r0, false, new e32.hz(r6, r7, (byte) 0)) == r4) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B40(e32.jp r7) {
        /*
            r6 = this;
            java.lang.Object r3 = r7.CG
            p51.j.F(r3)
            byte r0 = r7.CJ
            p59.b r4 = p59.b.CF
            r2 = 0
            r5 = 1
            if (r0 == 0) goto L10
            if (r0 == r5) goto L34
            goto L53
        L10:
            h9.cf r0 = r6.RC
            int r1 = r0.N()
            int r1 = r1 + r5
            r0.P(r1)
            c67.m r3 = new c67.m
            r0 = 9
            r3.<init>(r6, r2, r0)
            r7.CJ = r5
            e37.c0 r0 = r6.RX
            r0.getClass()
            c62.b2 r1 = new c62.b2
            r5 = 6
            r1.<init>(r0, r7, r5)
            java.lang.Object r3 = r0.C(r3, r1)
            if (r3 == r4) goto L52
        L34:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            if (r0 == 0) goto L53
            e32.pp r0 = r6.V6()
            r1 = 2
            e37.j r0 = PN(r6, r0, r1)
            r7.CJ = r1
            e32.hz r1 = new e32.hz
            r1.<init>(r6, r7, r2)
            java.lang.Object r0 = r6.PG(r0, r2, r1)
            if (r0 != r4) goto L53
        L52:
            return r4
        L53:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.B40(e32.jp):java.lang.Object");
    }

    public final h6 B41() {
        h6 h6VarTP = TP();
        if (h6VarTP == null) {
            return null;
        }
        g3.w wVar = this.N3;
        h6 h6VarD = h6VarTP.D(wVar.G().CH.toString());
        B77(null);
        PM(1);
        this.P4.B(wVar, new gf(this, h6VarD, (byte) 1));
        if (p79.x.D1(h6VarD.B)) {
            this.NK.B();
            this.NL.C();
        }
        B85(h6VarD.J);
        Q0();
        return h6VarD;
    }

    public final void B42(pp ppVar, int i, Long l, String str) {
        b21.j jVar = ppVar.X;
        if (ppVar.Z || jVar.J() <= 0) {
            jVar = null;
        }
        ppVar.Z = true;
        if (jVar == null) {
            return;
        }
        long jLongValue = (l != null ? l.longValue() : this.K3.B()) - jVar.H();
        ks ksVarS5 = S5();
        if (jLongValue < 0) {
            jLongValue = 0;
        }
        ksVarS5.B4(i, jLongValue, jVar.J(), str, null);
    }

    public final void B44(pp ppVar) {
        if (this.KV == ppVar) {
            this.KV = null;
        }
        String strTQ = TQ();
        k26.s sVarV4 = V4();
        m3 m3Var = this.CJ;
        m3Var.getClass();
        lz lzVar = new lz(strTQ, sVarV4);
        j4.b1 b1Var = m3Var.J;
        p51.k kVar = (p51.k) b1Var.get(lzVar);
        if (kVar != null) {
            if (kVar.CF != ppVar) {
                kVar = null;
            }
            if (kVar != null) {
                b1Var.remove(lzVar);
                ((m1) kVar.CG).F();
            }
        }
    }

    public final void B45(pp ppVar) {
        PB(this, false, new g7(this, ppVar, (byte) 1), 3);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008b  */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x016f, code lost:
    
        if (B53(r34, null, null, false, null, null, 0, r36, 126) != r12) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B46(java.lang.String r35, e32.hz r36) {
        /*
            Method dump skipped, instruction units count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.B46(java.lang.String, e32.hz):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        if (B62(new e32.hz(r12, r13, (byte) 8)) == r10) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B47(e32.hz r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r13.CG
            p51.j.F(r0)
            byte r0 = r13.CJ
            p59.b r10 = p59.b.CF
            r1 = 1
            r2 = 2
            r11 = 3
            if (r0 == 0) goto L13
            if (r0 == r1) goto L41
            if (r0 == r2) goto L41
            goto L5b
        L13:
            r3 = 0
            r12.B90(r3)
            e32.pp r0 = r12.VB()
            if (r0 == 0) goto L2c
            r13.CJ = r1
            e32.j2 r0 = new e32.j2
            r1 = 6
            r0.<init>(r12, r13, r1)
            java.lang.Object r0 = r12.B54(r0)
            if (r0 != r10) goto L41
            goto L5a
        L2c:
            e37.j r1 = PN(r12, r3, r11)
            r13.CJ = r2
            r0 = r12
            r8 = r13
            r2 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r9 = 126(0x7e, float:1.77E-43)
            java.lang.Object r0 = B53(r0, r1, r2, r3, r4, r5, r6, r8, r9)
            if (r0 == r10) goto L5a
        L41:
            boolean r0 = r12.SS()
            if (r0 == 0) goto L5b
            e37.j r0 = r12.QC
            if (r0 == 0) goto L5b
            r13.CJ = r11
            e32.hz r0 = new e32.hz
            r1 = 8
            r0.<init>(r12, r13, r1)
            java.lang.Object r0 = r12.B62(r0)
            if (r0 != r10) goto L5b
        L5a:
            return r10
        L5b:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.B47(e32.hz):java.lang.Object");
    }

    public final Object B48(p58.f fVar) {
        return B47(new hz(this, fVar, (byte) 5));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    public final Object B49(g51.l lVar) {
        boolean z;
        Object objPG;
        e37.j jVar;
        hn hnVar;
        p59.b bVar = p59.b.CF;
        p51.b2 b2Var = p51.b2.B;
        if (SR()) {
            if (SW()) {
                Object objB48 = B48(lVar);
                if (objB48 == bVar) {
                    return objB48;
                }
            } else {
                if (!Z5() && (hnVar = this.MF) != null) {
                    String strB39 = hnVar.B39();
                    e37.j jVar2 = this.KT;
                    String str = jVar2 != null ? jVar2.N : null;
                    z = str != null ? p70.q.H(strB39, str) : false;
                }
                if (SS() && (((!XS() && (jVar = this.KT) != null && jVar.N == null) || z) && B68(S9()) != null && (objPG = PG(PN(this, V6(), 2), !z, new hz(this, lVar, (byte) 0))) == bVar)) {
                    return objPG;
                }
            }
        }
        return b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:25:0x0083  */
    /* JADX WARN: Code duplicated, block: B:27:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:71:0x012a  */
    /* JADX WARN: Code duplicated, block: B:73:0x012d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0166  */
    /* JADX WARN: Code duplicated, block: B:79:0x0179  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:86:0x01aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:89:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a2 A[SYNTHETIC] */
    public final Object B50(d46.b bVar) {
        String strSK;
        String strSF;
        e37.bp bpVarB68;
        Set setB1;
        m7 m7VarW1;
        hm hmVarVV;
        int i;
        e37.j jVarPN;
        e37.j jVarBD4;
        e37.j jVarBD6;
        p70.b2 b2Var;
        Iterator it;
        e37.j jVarB;
        List list;
        String str;
        String strV0;
        e37.j jVarPN2;
        e37.br brVar;
        e00.cj cjVar;
        p51.j.F(bVar.CJ);
        byte b = bVar.CK;
        p51.b2 b2Var2 = p51.b2.B;
        p59.b bVar2 = p59.b.CF;
        if (b == 0) {
            bVar.CK = (byte) 1;
            if (p90.b9.C3(bVar) != bVar2) {
            }
            return bVar2;
        }
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    return b2Var2;
                }
                i = bVar.CH;
                if (b != 4) {
                    return b2Var2;
                }
                it = (Iterator) bVar.JX;
                b2Var = (p70.b2) bVar.CP;
                jVarBD6 = (e37.j) bVar.CN;
                jVarBD4 = (e37.j) bVar.CL;
                strSF = (String) bVar.CM;
                strSK = (String) bVar.CG;
            }
            do {
                str = strSK;
                if (!it.hasNext()) {
                    if (jVarBD4 != null) {
                        this.N2 = false;
                    }
                    if (!b2Var.CF && strSK != null) {
                        strV0 = V0();
                        if (strV0 != null ? strV0.equals(str) : false) {
                            B80(null);
                            jVarPN2 = PN(this, null, 3);
                            bVar.CG = null;
                            bVar.CM = null;
                            bVar.CL = null;
                            bVar.CN = null;
                            bVar.CP = null;
                            bVar.JX = null;
                            bVar.CH = i;
                            bVar.CK = (byte) 5;
                            if (PG(jVarPN2, false, new hz(this, bVar, (byte) 0)) == bVar2) {
                                break;
                            }
                        }
                    }
                    return b2Var2;
                }
                brVar = (e37.br) it.next();
                cjVar = new e00.cj((Object) jVarBD6, (Object) strSF, (Object) str, (Object) b2Var, (byte) 19);
                bVar.CG = str;
                bVar.CM = strSF;
                bVar.CL = jVarBD4;
                bVar.CN = jVarBD6;
                bVar.CP = b2Var;
                bVar.JX = it;
                bVar.CH = i;
                bVar.CK = (byte) 4;
            } while (this.KF.B(brVar, cjVar, bVar) != bVar2);
            return bVar2;
        }
        strSK = SK();
        strSF = strSK;
        if (strSK == null || (strSF = SF()) != null) {
            if (strSK == null) {
                setB1 = p52.t.D9(new e37.br[]{B09(V1()), B09(TQ())});
            } else {
                bpVarB68 = B68(S9());
                if (bpVarB68 != null) {
                    setB1 = p52.v.B1(bpVarB68);
                }
            }
            if ((strSK == null || VL()) && VB() == null && (((m7VarW1 = W1()) == null || !m7VarW1.D) && (((hmVarVV = VV()) == null || !BB4(hmVarVV)) && !this.RX.H()))) {
                i = 0;
                if ((VD() instanceof px) && B94(BC6())) {
                    i = 1;
                }
                jVarPN = PN(this, null, 3);
                if (XQ() || i != 0) {
                    jVarPN = null;
                }
                jVarBD4 = BD4(jVarPN, S7(), true);
                if (jVarBD4 != null) {
                    BD7(jVarBD4);
                } else {
                    jVarBD4 = null;
                }
                if (strSK != null || !X7()) {
                    if (strSK != null || Z5() || jVarBD4 == null || (list = jVarBD4.V) == null || !(!list.isEmpty())) {
                        if (jVarBD4 != null) {
                            jVarB = jVarBD4;
                            if (strSK != null) {
                                jVarB = e37.j.B(jVarBD4, null, null, null, null, null, null, null, null, null, TQ(), false, false, false, null, null, false, false, null, null, false, null, 536868863);
                            }
                            jVarBD6 = BD6(jVarB);
                        } else {
                            jVarBD6 = this.QF;
                        }
                        b2Var = new p70.b2();
                        it = setB1.iterator();
                        do {
                            str = strSK;
                            if (!it.hasNext()) {
                                if (jVarBD4 != null) {
                                    this.N2 = false;
                                }
                                if (!b2Var.CF) {
                                    strV0 = V0();
                                    if (strV0 != null ? strV0.equals(str) : false) {
                                        B80(null);
                                        jVarPN2 = PN(this, null, 3);
                                        bVar.CG = null;
                                        bVar.CM = null;
                                        bVar.CL = null;
                                        bVar.CN = null;
                                        bVar.CP = null;
                                        bVar.JX = null;
                                        bVar.CH = i;
                                        bVar.CK = (byte) 5;
                                        if (PG(jVarPN2, false, new hz(this, bVar, (byte) 0)) == bVar2) {
                                            break;
                                        }
                                    }
                                }
                            } else {
                                brVar = (e37.br) it.next();
                                cjVar = new e00.cj((Object) jVarBD6, (Object) strSF, (Object) str, (Object) b2Var, (byte) 19);
                                bVar.CG = str;
                                bVar.CM = strSF;
                                bVar.CL = jVarBD4;
                                bVar.CN = jVarBD6;
                                bVar.CP = b2Var;
                                bVar.JX = it;
                                bVar.CH = i;
                                bVar.CK = (byte) 4;
                            }
                        } while (this.KF.B(brVar, cjVar, bVar) != bVar2);
                        return bVar2;
                    }
                    bVar.CG = null;
                    bVar.CM = null;
                    bVar.CL = null;
                    bVar.CN = null;
                    bVar.CH = i;
                    bVar.CK = (byte) 3;
                    if (B53(this, jVarBD4, null, false, null, null, 0L, bVar, 126) == bVar2) {
                        return bVar2;
                    }
                }
            }
        }
        return b2Var2;
        p90.cx cxVar = this.RV;
        if (cxVar != null) {
            bVar.CK = (byte) 2;
            if (cxVar.C6(bVar) != bVar2) {
            }
            return bVar2;
        }
        strSK = SK();
        strSF = strSK;
        if (strSK == null) {
        }
        if (strSK == null) {
            bpVarB68 = B68(S9());
            if (bpVarB68 != null) {
                setB1 = p52.v.B1(bpVarB68);
            }
            return b2Var2;
        }
        setB1 = p52.t.D9(new e37.br[]{B09(V1()), B09(TQ())});
        if (strSK == null) {
        }
        i = 0;
        if (VD() instanceof px) {
            i = 1;
        }
        jVarPN = PN(this, null, 3);
        if (XQ()) {
            jVarPN = null;
        } else {
            jVarPN = null;
        }
        jVarBD4 = BD4(jVarPN, S7(), true);
        if (jVarBD4 != null) {
            BD7(jVarBD4);
        } else {
            jVarBD4 = null;
        }
        if (strSK != null) {
        }
        if (strSK != null) {
        }
        if (jVarBD4 != null) {
            jVarB = jVarBD4;
            if (strSK != null) {
                jVarB = e37.j.B(jVarBD4, null, null, null, null, null, null, null, null, null, TQ(), false, false, false, null, null, false, false, null, null, false, null, 536868863);
            }
            jVarBD6 = BD6(jVarB);
        } else {
            jVarBD6 = this.QF;
        }
        b2Var = new p70.b2();
        it = setB1.iterator();
        do {
            str = strSK;
            if (!it.hasNext()) {
                if (jVarBD4 != null) {
                    this.N2 = false;
                }
                if (!b2Var.CF) {
                    strV0 = V0();
                    if (strV0 != null ? strV0.equals(str) : false) {
                        B80(null);
                        jVarPN2 = PN(this, null, 3);
                        bVar.CG = null;
                        bVar.CM = null;
                        bVar.CL = null;
                        bVar.CN = null;
                        bVar.CP = null;
                        bVar.JX = null;
                        bVar.CH = i;
                        bVar.CK = (byte) 5;
                        if (PG(jVarPN2, false, new hz(this, bVar, (byte) 0)) == bVar2) {
                            break;
                        }
                    }
                }
                return b2Var2;
            }
            brVar = (e37.br) it.next();
            cjVar = new e00.cj((Object) jVarBD6, (Object) strSF, (Object) str, (Object) b2Var, (byte) 19);
            bVar.CG = str;
            bVar.CM = strSF;
            bVar.CL = jVarBD4;
            bVar.CN = jVarBD6;
            bVar.CP = b2Var;
            bVar.JX = it;
            bVar.CH = i;
            bVar.CK = (byte) 4;
        } while (this.KF.B(brVar, cjVar, bVar) != bVar2);
        return bVar2;
    }

    public final Object B51(e37.j jVar, c78.f1 f1Var) {
        e37.bt btVarQN;
        p70.b7 b7Var;
        Object objB53 = f1Var.CK;
        p51.j.F(objB53);
        boolean z = f1Var.CL;
        e37.bw bwVar = this.KF;
        if (z) {
            b7Var = (p70.b7) f1Var.CJ;
            btVarQN = (e37.bt) f1Var.CH;
            jVar = (e37.j) f1Var.CG;
        } else {
            btVarQN = QN(S9());
            if (S9() != null) {
                btVarQN = null;
            }
            if (btVarQN != null) {
                bwVar.B1(btVarQN, TQ(), jVar);
            }
            B73(jVar.N);
            this.M4 = false;
            b7Var = new p70.b7();
            c84.d dVar = new c84.d(b7Var, (byte) 6);
            f1Var.CG = jVar;
            f1Var.CH = btVarQN;
            f1Var.CJ = b7Var;
            f1Var.CL = true;
            objB53 = B53(this, jVar, null, false, null, dVar, 0L, f1Var, 94);
            p59.b bVar = p59.b.CF;
            if (objB53 == bVar) {
                return bVar;
            }
        }
        e37.bm bmVar = (e37.bm) objB53;
        e37.br brVar = (e37.br) b7Var.CF;
        if (brVar != null) {
            if (btVarQN == null || brVar.equals(btVarQN)) {
                brVar = null;
            }
            if (brVar != null) {
                bwVar.B1(brVar, TQ(), jVar);
            }
        }
        if (!d72.nx.BW(bmVar)) {
            String strSF = SF();
            String str = jVar.N;
            boolean zEquals = false;
            if (strSF == null) {
                if (str == null) {
                    zEquals = true;
                }
            } else if (str != null) {
                zEquals = strSF.equals(str);
            }
            if (zEquals) {
                B73(null);
            }
        }
        B80(jVar.N);
        return Boolean.valueOf(d72.nx.BV(bmVar));
    }

    public final Object B52(e37.j jVar, String str, boolean z, boolean z8, e37.bt btVar, p69.g gVar, long j, j2 j2Var) {
        Object value;
        m7 m7VarW1;
        e37.j jVarBD6;
        Object value2;
        Object value3;
        Object objBF0 = j2Var.CG;
        boolean z10 = j2Var.CJ;
        p93.d1 d1Var = this.MH;
        try {
            if (!z10) {
                p51.j.F(objBF0);
                if ((!this.RQ || z8) && ((m7VarW1 = W1()) == null || !m7VarW1.D)) {
                    if (!z8) {
                        jVar = BD4(jVar, S7(), true);
                    }
                    if (jVar != null) {
                        BD7(jVar);
                        jVarBD6 = BD6(jVar);
                    } else {
                        jVarBD6 = null;
                    }
                    if (!WJ() || jVarBD6 == null || jVarBD6.N != null) {
                        do {
                            value2 = d1Var.getValue();
                        } while (!z7.d.B4(((Number) value2).intValue() + 1, d1Var, value2));
                        j2Var.CJ = true;
                        objBF0 = BF0(jVarBD6, str, z, btVar, gVar, j, new jz(this, j2Var));
                        p59.b bVar = p59.b.CF;
                        if (objBF0 == bVar) {
                            return bVar;
                        }
                    }
                }
                return e37.bl.B;
            }
            p51.j.F(objBF0);
            do {
                value3 = d1Var.getValue();
            } while (!z7.d.B4(((Number) value3).intValue() - 1, d1Var, value3));
            return objBF0;
        } catch (Throwable th) {
            do {
                value = d1Var.getValue();
            } while (!z7.d.B4(((Number) value).intValue() - 1, d1Var, value));
            throw th;
        }
    }

    public final Object B54(j2 j2Var) {
        pp ppVarV6;
        e37.j jVarPN;
        p51.j.F(j2Var.CG);
        boolean z = j2Var.CJ;
        p51.b2 b2Var = p51.b2.B;
        if (!z && (ppVarV6 = V6()) != null) {
            if (XF()) {
                ppVarV6 = null;
            }
            if (ppVarV6 != null && (jVarPN = PN(this, ppVarV6, 2)) != null) {
                j2Var.CJ = true;
                Object objB53 = B53(this, jVarPN, null, true, null, null, 0L, j2Var, 122);
                p59.b bVar = p59.b.CF;
                if (objB53 == bVar) {
                    return bVar;
                }
            }
        }
        return b2Var;
    }

    public final Object B55(String str, g51.f fVar) {
        String strSF = SF();
        if ((strSF != null ? strSF.equals(str) : false) && SR() && !Z0() && !R4(S9())) {
            B73(null);
            Object objB48 = B48(fVar);
            if (objB48 == p59.b.CF) {
                return objB48;
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:123:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:19:0x0052  */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:34:0x007d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0081  */
    /* JADX WARN: Code duplicated, block: B:38:0x0086  */
    /* JADX WARN: Code duplicated, block: B:41:0x008b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0091  */
    /* JADX WARN: Code duplicated, block: B:45:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:71:0x0107  */
    /* JADX WARN: Code duplicated, block: B:74:0x010b  */
    /* JADX WARN: Code duplicated, block: B:76:0x010f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0127 A[PHI: r10 r12 r13 r14
      0x0127: PHI (r10v3 java.lang.String) = (r10v1 java.lang.String), (r10v5 java.lang.String) binds: [B:77:0x0125, B:10:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0127: PHI (r12v5 java.lang.String) = (r12v2 java.lang.String), (r12v7 java.lang.String) binds: [B:77:0x0125, B:10:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0127: PHI (r13v5 java.lang.Long) = (r13v0 java.lang.Long), (r13v7 java.lang.Long) binds: [B:77:0x0125, B:10:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0127: PHI (r14v6 java.lang.Object) = (r14v1 java.lang.Object), (r14v0 java.lang.Object) binds: [B:77:0x0125, B:10:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:80:0x012b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0130  */
    /* JADX WARN: Code duplicated, block: B:84:0x0136  */
    /* JADX WARN: Code duplicated, block: B:86:0x013b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0141  */
    /* JADX WARN: Code duplicated, block: B:90:0x0147  */
    /* JADX WARN: Code duplicated, block: B:92:0x014a  */
    /* JADX WARN: Code duplicated, block: B:94:0x017d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0183  */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01b8, code lost:
    
        if ((r0 != null ? r0.C() : null) != null) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01d2, code lost:
    
        if (B53(r38, r16, r12, false, null, null, 0, r39, 124) == r11) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00da, code lost:
    
        if (r14 != r11) goto L60;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:110:0x01ad, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x0081, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x00b6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x012b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x0136, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x014a, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B56(c67.bg r39) {
        /*
            Method dump skipped, instruction units count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.B56(c67.bg):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:19:0x00bb  */
    public final Object B57(pp ppVar, String str, c78.f1 f1Var) {
        ArrayList arrayListB21;
        boolean z;
        boolean z8;
        pp ppVar2 = ppVar;
        p51.j.F(f1Var.CK);
        if (f1Var.CL) {
            arrayListB21 = (ArrayList) f1Var.CH;
            str = (String) f1Var.CG;
            ppVar2 = (pp) f1Var.CJ;
        } else {
            this.MM.setValue(null);
            this.Q1.setValue(null);
            B90(false);
            h7 h7VarW9 = W9();
            if (h7VarW9 == null || !new px(h7VarW9.Z()).equals(ppVar2.G)) {
                h7VarW9 = null;
            }
            NZ(h7VarW9);
            B84(null);
            arrayListB21 = B21(ppVar);
            String str2 = S0().B;
            String strVG = VG();
            String str3 = ppVar2.B;
            q1 q1Var = ppVar2.G;
            ArrayList arrayListJ = e38.b3.J(arrayListB21);
            ArrayList arrayListB = e38.b3.B(arrayListB21);
            c84.cd cdVar = ppVar2.C;
            String strBD = d72.nw.BD(q1Var);
            boolean zH = p70.q.H(q1Var, pz.CH);
            boolean zH2 = p70.q.H(q1Var, q0.CH);
            List listDT = p52.b2.DT(e38.b3.F(arrayListB21));
            String strS1 = S1();
            boolean zR = c00.h.R(ppVar2.C);
            Boolean bool = ppVar2.H;
            if (!S5().D6()) {
                z = ppVar2.B();
            }
            boolean zBM = S5().BM();
            if (!XG()) {
                z8 = X8(ppVar2.B);
            }
            e37.j jVar = new e37.j(str2, strVG, str3, arrayListJ, arrayListB, cdVar, null, null, strBD, listDT, str, strS1, false, zR, zH, null, bool, z, zH2, false, null, null, null, null, false, z8, zBM, 334573568);
            if (ppVar2.B()) {
                S5().D4();
            }
            String str4 = ppVar2.B;
            List list = jVar.F;
            HashSet hashSet = new HashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hashSet.add(k32.cp.B(((c84.cq) it.next()).MB()));
            }
            ArrayList arrayList = new ArrayList();
            int size = arrayListB21.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListB21.get(i);
                i++;
                if (obj instanceof e38.b7) {
                    arrayList.add(obj);
                }
            }
            HashSet hashSet2 = new HashSet();
            int size2 = arrayList.size();
            int i24 = 0;
            while (i24 < size2) {
                Object obj2 = arrayList.get(i24);
                i24++;
                hashSet2.add(((e38.b7) obj2).B17().D());
            }
            hb hbVar = new hb(str, str4, hashSet, hashSet2, null);
            B35();
            this.M5 = hbVar;
            ((e38.cm) RN().B).BD.addAll(hbVar.B39());
            f1Var.CJ = ppVar2;
            f1Var.CG = str;
            f1Var.CH = arrayListB21;
            f1Var.CL = true;
            Object objB51 = B51(jVar, new c78.f1(this, f1Var, (byte) 11));
            p59.b bVar = p59.b.CF;
            if (objB51 == bVar) {
                return bVar;
            }
        }
        String str5 = str;
        this.RT = str5;
        ArrayList arrayList2 = new ArrayList();
        int size3 = arrayListB21.size();
        int i39 = 0;
        while (i39 < size3) {
            Object obj3 = arrayListB21.get(i39);
            i39++;
            if (obj3 instanceof e38.bg) {
                arrayList2.add(obj3);
            }
        }
        int size4 = arrayList2.size();
        int i100 = 0;
        while (i100 < size4) {
            Object obj4 = arrayList2.get(i100);
            i100++;
            e38.bg bgVar = (e38.bg) obj4;
            AtomicReference atomicReference = qm.B;
            qm.F(bgVar.B39().B, bgVar.BM());
        }
        ppVar2.J(new pk(str5));
        return p51.b2.B;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
    
        if (r3 == r10) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B58(e32.hz r13) {
        /*
            r12 = this;
            java.lang.Object r3 = r13.CG
            p51.j.F(r3)
            byte r0 = r13.CJ
            p51.b2 r11 = p51.b2.B
            r1 = 1
            if (r0 == 0) goto Lf
            if (r0 == r1) goto L4a
            goto L48
        Lf:
            java.lang.String r0 = r12.SF()
            if (r0 != 0) goto L4a
            e32.pp r0 = r12.VB()
            p59.b r10 = p59.b.CF
            if (r0 == 0) goto L2c
            r13.CJ = r1
            e32.j2 r0 = new e32.j2
            r1 = 6
            r0.<init>(r12, r13, r1)
            java.lang.Object r12 = r12.B54(r0)
            if (r12 != r10) goto L4a
            goto L47
        L2c:
            r0 = 0
            r1 = 3
            e37.j r1 = PN(r12, r0, r1)
            if (r1 == 0) goto L4a
            r0 = 2
            r13.CJ = r0
            r0 = r12
            r8 = r13
            r2 = 0
            r3 = 1
            r4 = 0
            r5 = 0
            r6 = 0
            r9 = 122(0x7a, float:1.71E-43)
            java.lang.Object r3 = B53(r0, r1, r2, r3, r4, r5, r6, r8, r9)
            if (r3 != r10) goto L48
        L47:
            return r10
        L48:
            e37.bm r3 = (e37.bm) r3
        L4a:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.B58(e32.hz):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021 A[DONT_INVERT, PHI: r3
      0x0021: PHI (r3v2 java.lang.Object) = (r3v1 java.lang.Object), (r3v0 java.lang.Object) binds: [B:9:0x001f, B:4:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
    
        if (B48(r7) == r4) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B59(e37.bt r6, e32.jp r7) {
        /*
            r5 = this;
            java.lang.Object r3 = r7.CG
            p51.j.F(r3)
            byte r0 = r7.CJ
            p59.b r4 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto Lf
            if (r0 == r1) goto L21
            goto L2d
        Lf:
            r0 = 0
            r2 = 3
            e37.j r0 = PN(r5, r0, r2)
            if (r0 == 0) goto L2d
            r7.CJ = r1
            e37.bw r0 = r5.KF
            java.lang.Object r3 = r0.N(r6, r7)
            if (r3 == r4) goto L2c
        L21:
            if (r3 != 0) goto L2d
            r0 = 2
            r7.CJ = r0
            java.lang.Object r0 = r5.B48(r7)
            if (r0 != r4) goto L2d
        L2c:
            return r4
        L2d:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.B59(e37.bt, e32.jp):java.lang.Object");
    }

    public final Object B60(e37.bt btVar, p58.f fVar) {
        return B59(btVar, new jp(this, fVar, (byte) 1));
    }

    public final Object B61(hz hzVar) {
        e37.j jVarPN;
        Object objT = hzVar.CG;
        p51.j.F(objT);
        byte b = hzVar.CJ;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            e37.bt btVarQN = QN(S9());
            hzVar.CJ = (byte) 1;
            objT = this.KF.T(btVarQN, hzVar);
            if (objT != bVar) {
            }
            return bVar;
        }
        if (b != 1) {
            return b2Var;
        }
        e37.j jVar = (e37.j) objT;
        if ((jVar == null || !d72.rz.BQ(jVar)) && VB() == null && !Z8() && ((jVarPN = PN(this, null, 3)) == null || !d72.rz.BQ(jVarPN))) {
            hzVar.CJ = (byte) 2;
            if (B53(this, jVarPN, null, true, null, null, 0L, hzVar, 122) == bVar) {
                return bVar;
            }
        }
        return b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042 A[PHI: r3
      0x0042: PHI (r3v3 java.lang.Object) = (r3v2 java.lang.Object), (r3v0 java.lang.Object) binds: [B:17:0x0040, B:4:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:0x006d A[PHI: r3
      0x006d: PHI (r3v6 java.lang.Object) = (r3v5 java.lang.Object), (r3v0 java.lang.Object) binds: [B:23:0x006b, B:6:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[LOOP:0: B:39:0x00b3->B:54:?, LOOP_END, SYNTHETIC] */
    public final Object B62(hz hzVar) {
        String strSK;
        p90.cr crVar;
        d98.rr rrVar;
        e37.j jVar;
        e37.j jVarPN;
        p90.cr crVar2;
        ch4 ch4Var;
        ArrayList arrayList;
        int size;
        int i;
        Object obj;
        Object objB63 = hzVar.CG;
        p51.j.F(objB63);
        byte b = hzVar.CJ;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        return b2Var;
                    }
                }
                jVar = (e37.j) objB63;
                if (VN() && SR() && !Z0() && VB() == null && !XF()) {
                    if (jVar == null) {
                        jVarPN = PN(this, null, 1);
                        if (jVarPN != null) {
                            break;
                        }
                        if (jVarPN.equals(jVar)) {
                            jVarPN = null;
                        }
                        if (jVarPN != null) {
                            break;
                        }
                        crVar2 = p90.cr.CG;
                        ch4Var = new ch4((Object) jVar, (Object) this, (Object) jVarPN, (byte) 17);
                        hzVar.CJ = (byte) 4;
                        if (p90.b9.BX(crVar2, ch4Var, hzVar) == bVar) {
                        }
                    } else {
                        arrayList = (ArrayList) p52.t.C0(new e37.j[]{this.QC, BD4(PN(this, null, 3), S7(), true)});
                        if (!arrayList.isEmpty()) {
                            size = arrayList.size();
                            i = 0;
                            while (i < size) {
                                obj = arrayList.get(i);
                                i++;
                                if (d72.rt.BF((e37.j) obj, jVar)) {
                                    jVarPN = PN(this, null, 1);
                                    if (jVarPN != null) {
                                        break;
                                    }
                                    if (jVarPN.equals(jVar)) {
                                        jVarPN = null;
                                    }
                                    if (jVarPN != null) {
                                        break;
                                    }
                                    crVar2 = p90.cr.CG;
                                    ch4Var = new ch4((Object) jVar, (Object) this, (Object) jVarPN, (byte) 17);
                                    hzVar.CJ = (byte) 4;
                                    if (p90.b9.BX(crVar2, ch4Var, hzVar) == bVar) {
                                    }
                                }
                            }
                        }
                    }
                }
                return b2Var;
            }
            if (((Boolean) objB63).booleanValue()) {
                crVar = p90.cr.CG;
                rrVar = new d98.rr(this, (byte) 8);
                hzVar.CJ = (byte) 2;
                if (p90.b9.BX(crVar, rrVar, hzVar) != bVar) {
                }
            }
            e37.bt btVarQN = QN(S9());
            hzVar.CJ = (byte) 3;
            objB63 = this.KF.T(btVarQN, hzVar);
            if (objB63 != bVar) {
                jVar = (e37.j) objB63;
                if (VN()) {
                    if (jVar == null) {
                        jVarPN = PN(this, null, 1);
                        if (jVarPN != null) {
                            break;
                        }
                        if (jVarPN.equals(jVar)) {
                            jVarPN = null;
                        }
                        if (jVarPN != null) {
                            break;
                        }
                        crVar2 = p90.cr.CG;
                        ch4Var = new ch4((Object) jVar, (Object) this, (Object) jVarPN, (byte) 17);
                        hzVar.CJ = (byte) 4;
                        if (p90.b9.BX(crVar2, ch4Var, hzVar) == bVar) {
                        }
                    } else {
                        arrayList = (ArrayList) p52.t.C0(new e37.j[]{this.QC, BD4(PN(this, null, 3), S7(), true)});
                        if (!arrayList.isEmpty()) {
                            size = arrayList.size();
                            i = 0;
                            while (i < size) {
                                obj = arrayList.get(i);
                                i++;
                                if (d72.rt.BF((e37.j) obj, jVar)) {
                                    jVarPN = PN(this, null, 1);
                                    if (jVarPN != null) {
                                        break;
                                    }
                                    if (jVarPN.equals(jVar)) {
                                        jVarPN = null;
                                    }
                                    if (jVarPN != null) {
                                        break;
                                    }
                                    crVar2 = p90.cr.CG;
                                    ch4Var = new ch4((Object) jVar, (Object) this, (Object) jVarPN, (byte) 17);
                                    hzVar.CJ = (byte) 4;
                                    if (p90.b9.BX(crVar2, ch4Var, hzVar) == bVar) {
                                    }
                                }
                            }
                        }
                    }
                }
                return b2Var;
            }
        } else if (!VN() || Z5() || VB() != null || (strSK = SK()) == null) {
            e37.bt btVarQN2 = QN(S9());
            hzVar.CJ = (byte) 3;
            objB63 = this.KF.T(btVarQN2, hzVar);
            if (objB63 != bVar) {
                jVar = (e37.j) objB63;
                if (VN()) {
                    if (jVar == null) {
                        jVarPN = PN(this, null, 1);
                        if (jVarPN != null) {
                            break;
                        }
                        if (jVarPN.equals(jVar)) {
                            jVarPN = null;
                        }
                        if (jVarPN != null) {
                            break;
                        }
                        crVar2 = p90.cr.CG;
                        ch4Var = new ch4((Object) jVar, (Object) this, (Object) jVarPN, (byte) 17);
                        hzVar.CJ = (byte) 4;
                        if (p90.b9.BX(crVar2, ch4Var, hzVar) == bVar) {
                        }
                    } else {
                        arrayList = (ArrayList) p52.t.C0(new e37.j[]{this.QC, BD4(PN(this, null, 3), S7(), true)});
                        if (!arrayList.isEmpty()) {
                            size = arrayList.size();
                            i = 0;
                            while (i < size) {
                                obj = arrayList.get(i);
                                i++;
                                if (d72.rt.BF((e37.j) obj, jVar)) {
                                    jVarPN = PN(this, null, 1);
                                    if (jVarPN != null) {
                                        break;
                                    }
                                    if (jVarPN.equals(jVar)) {
                                        jVarPN = null;
                                    }
                                    if (jVarPN != null) {
                                        break;
                                    }
                                    crVar2 = p90.cr.CG;
                                    ch4Var = new ch4((Object) jVar, (Object) this, (Object) jVarPN, (byte) 17);
                                    hzVar.CJ = (byte) 4;
                                    if (p90.b9.BX(crVar2, ch4Var, hzVar) == bVar) {
                                    }
                                }
                            }
                        }
                    }
                }
                return b2Var;
            }
        } else {
            String strS9 = S9();
            hzVar.CJ = (byte) 1;
            objB63 = B63(strSK, strS9, new dq3(this, hzVar, (byte) 12));
            if (objB63 != bVar) {
                if (((Boolean) objB63).booleanValue()) {
                    crVar = p90.cr.CG;
                    rrVar = new d98.rr(this, (byte) 8);
                    hzVar.CJ = (byte) 2;
                    if (p90.b9.BX(crVar, rrVar, hzVar) != bVar) {
                        e37.bt btVarQN3 = QN(S9());
                        hzVar.CJ = (byte) 3;
                        objB63 = this.KF.T(btVarQN3, hzVar);
                        if (objB63 != bVar) {
                            jVar = (e37.j) objB63;
                            if (VN()) {
                                if (jVar == null) {
                                    jVarPN = PN(this, null, 1);
                                    if (jVarPN != null) {
                                        break;
                                    }
                                    if (jVarPN.equals(jVar)) {
                                        jVarPN = null;
                                    }
                                    if (jVarPN != null) {
                                        break;
                                    }
                                    crVar2 = p90.cr.CG;
                                    ch4Var = new ch4((Object) jVar, (Object) this, (Object) jVarPN, (byte) 17);
                                    hzVar.CJ = (byte) 4;
                                    if (p90.b9.BX(crVar2, ch4Var, hzVar) == bVar) {
                                    }
                                } else {
                                    arrayList = (ArrayList) p52.t.C0(new e37.j[]{this.QC, BD4(PN(this, null, 3), S7(), true)});
                                    if (!arrayList.isEmpty()) {
                                        size = arrayList.size();
                                        i = 0;
                                        while (i < size) {
                                            obj = arrayList.get(i);
                                            i++;
                                            if (d72.rt.BF((e37.j) obj, jVar)) {
                                                jVarPN = PN(this, null, 1);
                                                if (jVarPN != null) {
                                                    break;
                                                }
                                                if (jVarPN.equals(jVar)) {
                                                    jVarPN = null;
                                                }
                                                if (jVarPN != null) {
                                                    break;
                                                }
                                                crVar2 = p90.cr.CG;
                                                ch4Var = new ch4((Object) jVar, (Object) this, (Object) jVarPN, (byte) 17);
                                                hzVar.CJ = (byte) 4;
                                                if (p90.b9.BX(crVar2, ch4Var, hzVar) == bVar) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return b2Var;
                        }
                    }
                } else {
                    e37.bt btVarQN4 = QN(S9());
                    hzVar.CJ = (byte) 3;
                    objB63 = this.KF.T(btVarQN4, hzVar);
                    if (objB63 != bVar) {
                        jVar = (e37.j) objB63;
                        if (VN()) {
                            if (jVar == null) {
                                jVarPN = PN(this, null, 1);
                                if (jVarPN != null) {
                                    break;
                                }
                                if (jVarPN.equals(jVar)) {
                                    jVarPN = null;
                                }
                                if (jVarPN != null) {
                                    break;
                                }
                                crVar2 = p90.cr.CG;
                                ch4Var = new ch4((Object) jVar, (Object) this, (Object) jVarPN, (byte) 17);
                                hzVar.CJ = (byte) 4;
                                if (p90.b9.BX(crVar2, ch4Var, hzVar) == bVar) {
                                }
                            } else {
                                arrayList = (ArrayList) p52.t.C0(new e37.j[]{this.QC, BD4(PN(this, null, 3), S7(), true)});
                                if (!arrayList.isEmpty()) {
                                    size = arrayList.size();
                                    i = 0;
                                    while (i < size) {
                                        obj = arrayList.get(i);
                                        i++;
                                        if (d72.rt.BF((e37.j) obj, jVar)) {
                                            jVarPN = PN(this, null, 1);
                                            if (jVarPN != null) {
                                                break;
                                            }
                                            if (jVarPN.equals(jVar)) {
                                                jVarPN = null;
                                            }
                                            if (jVarPN != null) {
                                                break;
                                            }
                                            crVar2 = p90.cr.CG;
                                            ch4Var = new ch4((Object) jVar, (Object) this, (Object) jVarPN, (byte) 17);
                                            hzVar.CJ = (byte) 4;
                                            if (p90.b9.BX(crVar2, ch4Var, hzVar) == bVar) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return b2Var;
                    }
                }
            }
        }
        return bVar;
    }

    public final Object B63(String str, String str2, dq3 dq3Var) {
        Object objT = dq3Var.CG;
        p51.j.F(objT);
        if (dq3Var.CH) {
            str = (String) dq3Var.CJ;
        } else {
            e37.bt btVarQN = QN(str2);
            dq3Var.CJ = str;
            dq3Var.CH = true;
            objT = this.KF.T(btVarQN, dq3Var);
            p59.b bVar = p59.b.CF;
            if (objT == bVar) {
                return bVar;
            }
        }
        e37.j jVar = (e37.j) objT;
        String str3 = jVar != null ? jVar.N : null;
        return Boolean.valueOf(str3 != null ? str3.equals(str) : false);
    }

    public final void B64(String str) {
        this.Q1.setValue(str);
        PM(3);
        g3.l.Q(this.N3, str);
        this.PC.B(3);
    }

    public final boolean B65() {
        g3.w wVar = this.N3;
        long j = wVar.G().CJ;
        return !n4.br.F(j) && n4.br.J(j) == 0 && n4.br.H(j) == wVar.G().CH.length();
    }

    public final boolean B66(boolean z, boolean z8) {
        if (!BC2(z)) {
            return false;
        }
        if (z8) {
            return true;
        }
        if (z) {
            return false;
        }
        return RN().B0() || TC();
    }

    public final boolean B67(hm hmVar) {
        String str = hmVar.B.N;
        if (str == null) {
            return false;
        }
        if (!S5().B7() || d98.fq.F(str, VW()) != hp.CF) {
            return true;
        }
        String strC = hmVar.C();
        if (strC == null) {
            return false;
        }
        if (hmVar.B() == hf.CF) {
            return true;
        }
        if (((Boolean) this.LW.getValue()).booleanValue()) {
            return false;
        }
        return strC.equals(TQ()) || hmVar.B() == null;
    }

    public final e37.bp B68(String str) {
        return B03(QN(str));
    }

    public final void B69(String str) {
        this.MR.setValue(str != null ? new k32.d5(str) : null);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    public final void B70(e37.j jVar) {
        String str;
        if (S9() == null) {
            m7 m7VarW1 = W1();
            if (m7VarW1 != null && (str = m7VarW1.C) != null) {
                Q8(new c68.cj(str, (byte) 7));
            }
            String strV0 = V0();
            hn hnVar = null;
            if (strV0 != null) {
                k32.d5 d5Var = new k32.d5(strV0);
                String str2 = d5Var.B;
                if (!W3() || d98.fq.F(str2, VW()) != hp.CG) {
                    d5Var = null;
                }
                String str3 = d5Var != null ? d5Var.B : null;
                if (str3 != null) {
                    hnVar = new hn(TQ(), str3);
                }
            }
            hn hnVar2 = (hn) this.MC.getValue();
            if (hnVar2 == null) {
                hnVar2 = hnVar;
            }
            if (hnVar2 != null) {
                String strB39 = hnVar2.B39();
                String str4 = jVar != null ? jVar.N : null;
                if (str4 != null ? p70.q.H(strB39, str4) : false) {
                    hnVar2 = null;
                } else {
                    String strB310 = hnVar2.B39();
                    hn hnVar3 = this.MF;
                    String strB311 = hnVar3 != null ? hnVar3.B39() : null;
                    if (strB311 != null ? p70.q.H(strB310, strB311) : false) {
                        hnVar2 = null;
                    }
                }
                if (hnVar2 != null) {
                    B80(null);
                    if (hnVar2.equals(hnVar) && (this.KB || VM())) {
                        B20(new j4(this, hnVar, (byte) 1));
                    }
                    B20(new j4(this, hnVar2, (byte) 2));
                }
            }
        }
    }

    public final void B71(m7 m7Var) {
        this.MQ.setValue(m7Var);
        if (m7Var != null) {
            B69(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    public final void B72(String str, c84.cd cdVar, Boolean bool) {
        boolean z;
        g3.w wVar = this.N3;
        String string = wVar.G().CH.toString();
        PM(3);
        g3.l.Q(wVar, str);
        this.PC.B(3);
        RC(str, string);
        if (cdVar == c84.cd.CJ) {
            B85(p79.x.D1(str) ? null : str);
        }
        boolean zR = c00.h.R(cdVar);
        lb lbVar = this.NK;
        if (zR) {
            lbVar.getClass();
            z = p79.x.D1(str) ? false : true;
        }
        lbVar.B.setValue(Boolean.valueOf(z));
        lbVar.C.setValue(null);
        if (cdVar == c84.cd.K0) {
            BD2(true);
        }
        BD3(str, cdVar);
        d54.n9 n9Var = this.NL;
        Boolean boolD = n9Var.D();
        Boolean bool2 = Boolean.TRUE;
        boolean zH = p70.q.H(boolD, bool2);
        n9Var.H(str, bool);
        if (zH || !p70.q.H(n9Var.D(), bool2)) {
            return;
        }
        Q0();
    }

    public final void B73(String str) {
        this.M3.setValue(str != null ? new k32.d5(str) : null);
    }

    public final void B74(boolean z) {
        this.L9.setValue(Boolean.valueOf(z));
    }

    public final void B75(j77.c0 c0Var) {
        this.PK.setValue(c0Var);
        B00();
    }

    public final void B76(e37.j jVar) {
        this.KT = jVar;
        if (jVar == null || (jVar.N == null && jVar.F.isEmpty() && jVar.G.isEmpty())) {
            jVar = null;
        }
        this.KS.setValue(jVar);
    }

    public final void B77(h6 h6Var) {
        this.NQ.setValue(h6Var);
    }

    public final void B78(boolean z) {
        this.LF.setValue(Boolean.valueOf(z));
    }

    public final void B79(boolean z) {
        this.L4.setValue(Boolean.valueOf(z));
    }

    public final void B80(String str) {
        this.MD.setValue(str != null ? new k32.d5(str) : null);
    }

    public final void B81(h9 h9Var) {
        this.NC.setValue(h9Var);
    }

    public final void B82(q1 q1Var) {
        this.N6.setValue(q1Var);
    }

    public final void B83(boolean z) {
        this.LK.setValue(Boolean.valueOf(z));
    }

    public final void B84(hm hmVar) {
        this.LV.setValue(hmVar);
    }

    public final void B85(String str) {
        this.NH.setValue(str);
    }

    public final void B86(boolean z) {
        this.PJ.setValue(Boolean.valueOf(z));
        if (z) {
            this.PH.setValue(Boolean.TRUE);
        }
    }

    public final void B87(boolean z) {
        this.PF.setValue(Boolean.valueOf(z));
        B00();
    }

    public final void B88(j77.f9 f9Var) {
        this.PG.setValue(f9Var);
    }

    public final void B89(String str) {
        this.L2.setValue(str);
    }

    public final void B90(boolean z) {
        this.M2.setValue(Boolean.valueOf(z));
    }

    public final void B91(boolean z) {
        this.M8.setValue(Boolean.valueOf(z));
    }

    public final void B92(boolean z) {
        this.LS.setValue(Boolean.valueOf(z));
    }

    public final void B93(String str, String str2, Boolean bool, long j) {
        B27();
        if (this.MK.G != j || XH() || XQ()) {
            return;
        }
        h3 h3VarS7 = S7();
        if ((h3VarS7 != null ? h3VarS7.C() : null) != null || Z8() || Z0() || SQ() || this.PC.X() || this.M5 != null || VB() != null || S3() != null) {
            return;
        }
        String string = this.N3.G().CH.toString();
        String strBV = d72.pf.BV(str, str2, string, this.MK.B);
        long j30 = this.N3.G().CJ;
        n4.br brVar = new n4.br(j30);
        if (!n4.br.F(j30) || !this.MK.B) {
            brVar = null;
        }
        p76.n nVar = null;
        if (brVar != null) {
            long j60 = brVar.B;
            nVar = new p76.n(n4.br.J(j60), n4.br.H(j60), 1);
        }
        c51.f fVar = new c51.f(string, strBV, nVar);
        PM(3);
        g3.w wVar = this.N3;
        g3.k kVarL = wVar.L();
        try {
            long j68 = kVarL.CM;
            kVarL.G(fVar.C(), fVar.B(), fVar.D());
            if (fVar.C() >= n4.br.H(j68)) {
                kVarL.P(j68);
            }
            wVar.B(kVarL);
            wVar.D();
            this.PC.B(3);
            d54.n9 n9Var = this.NL;
            String strD = fVar.D();
            if (!p79.x.D1(string)) {
                bool = d72.nr.C5(this.NL.D(), bool);
            }
            n9Var.G(strD, bool, !strBV.equals(str2));
            RC(str2, string);
            this.MK.K(str2);
        } catch (Throwable th) {
            wVar.D();
            throw th;
        }
    }

    public final boolean B94(String str) {
        e37.j jVar;
        String string = p79.x.FG(str).toString();
        if (string.length() == 0 || string.equals(TF())) {
            return true;
        }
        if ((VD() instanceof px) && string.equals(this.N7)) {
            return true;
        }
        if (VV() == null && (jVar = this.ML) != null && this.MG && S9() == null && p70.q.H(PN(this, null, 3), jVar)) {
            if (this.KF.B9(QN(S9()), TQ(), jVar)) {
                return true;
            }
        }
        return false;
    }

    public final boolean B95(hm hmVar) {
        boolean zEquals = hmVar.C.equals(hk.CH);
        e37.j jVar = hmVar.B;
        return zEquals ? Q7(jVar.D) : Q6(jVar);
    }

    public final boolean B96(pp ppVar) {
        if (this.KV == ppVar) {
            return false;
        }
        boolean zH = ppVar.H();
        String str = ppVar.B;
        return (zH || p79.x.D1(str) || !Q7(str)) ? false : true;
    }

    public final e37.bt B97() {
        if (XS()) {
            return QN(S9());
        }
        if (S5().B6()) {
            return e37.cb.CH;
        }
        if (this.CG.K != rs.CH || S0().B != null || !this.KG.C()) {
            return B10(this);
        }
        e37.c6 c6Var = this.KZ;
        c6Var.getClass();
        String str = ((nb) c6Var.C).L;
        return str != null ? new e37.bs(str) : e37.bn.CH;
    }

    public final void B98(r4 r4Var) {
        String str = r4Var.B;
        int i = 0;
        while (true) {
            int length = str.length();
            d54.n9 n9Var = this.NL;
            if (i >= length) {
                n9Var.B.setValue(Boolean.FALSE);
                n9Var.J(null);
                break;
            } else {
                char cCharAt = str.charAt(i);
                if ('!' > cCharAt || cCharAt >= 127) {
                    n9Var.F(this.N3.G().CH);
                    break;
                }
                i++;
            }
        }
        String str2 = r4Var.F;
        if (str2 == null) {
            return;
        }
        c68.m.H(this.CP, new c70.r((Object) c70.g5.AUTOCOMPLETE, (Object) Boolean.valueOf(S5().CM()), (Object) str2, (byte) 4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List, p52.b9] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    public final List B99(boolean z) {
        ArrayList arrayListCZ;
        Object next;
        boolean zW6 = W6();
        ?? arrayList = p52.b9.CF;
        if (!zW6) {
            return arrayList;
        }
        r9 r9VarD2 = S5().D2();
        if (!p70.q.H(r9VarD2, r8.CH)) {
            int i = 0;
            if (!(r9VarD2 instanceof r7)) {
                o80.k.X();
                return null;
            }
            List list = (List) this.QK.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (((r6) obj).B41()) {
                    arrayList2.add(obj);
                }
            }
            if (z) {
                ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayList2, 10));
                int size = arrayList2.size();
                int i24 = 0;
                while (i24 < size) {
                    Object obj2 = arrayList2.get(i24);
                    i24++;
                    r6 r6Var = (r6) obj2;
                    String description = r6Var.getDescription();
                    if (description == null) {
                        Iterator it = ((r7) r9VarD2).C.iterator();
                        do {
                            next = null;
                            if (!it.hasNext()) {
                                break;
                            }
                            next = it.next();
                        } while (!p70.q.H(((r6) next).getName(), r6Var.getName()));
                        r6 r6Var2 = (r6) next;
                        description = null;
                        if (r6Var2 != null) {
                            description = r6Var2.getDescription();
                        }
                    }
                    arrayList3.add(r6.B38(r6Var, description, null, 29));
                }
                arrayListCZ = p52.b2.CZ(arrayList3, ((r7) r9VarD2).C);
            } else {
                List list2 = ((r7) r9VarD2).C;
                ArrayList arrayList4 = new ArrayList(p52.b3.B5(arrayList2, 10));
                int size2 = arrayList2.size();
                int i39 = 0;
                while (i39 < size2) {
                    Object obj3 = arrayList2.get(i39);
                    i39++;
                    arrayList4.add(r6.B38((r6) obj3, null, null, 29));
                }
                arrayListCZ = p52.b2.CZ(list2, arrayList4);
            }
            arrayList = new ArrayList(p52.b3.B5(arrayListCZ, 10));
            int size3 = arrayListCZ.size();
            while (i < size3) {
                Object obj4 = arrayListCZ.get(i);
                i++;
                r6 r6Var3 = (r6) obj4;
                arrayList.add(new r4(r6Var3.getName(), null, r6Var3.getDescription(), null, r6Var3.B40(), r6Var3.B39(), 10));
            }
        } else if (this.JZ.D()) {
            List listD = this.JX.D();
            ?? r10 = arrayList;
            if (listD != null) {
                r10 = listD;
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it2 = r10.iterator();
            while (true) {
                arrayList = arrayList5;
                if (!it2.hasNext()) {
                    break;
                }
                d29.n nVar = (d29.n) it2.next();
                String str = nVar.C;
                r4 r4Var = str != null ? new r4(str, nVar.D, nVar.F, nVar.B, false, null, 48) : null;
                if (r4Var != null) {
                    arrayList5.add(r4Var);
                }
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList6 = new ArrayList();
        for (Object obj5 : arrayList) {
            if (hashSet.add(((r4) obj5).B)) {
                arrayList6.add(obj5);
            }
        }
        return arrayList6;
    }

    public final q1 BB1(q1 q1Var) {
        q1 q1VarVD = VD();
        if (!(q1VarVD instanceof px)) {
            q0 q0Var = q0.CH;
            boolean zH = p70.q.H(q1VarVD, q0Var);
            pz pzVar = pz.CH;
            if (!zH) {
                if (p70.q.H(q1VarVD, pzVar)) {
                    if (!(q1Var instanceof px) && !p70.q.H(q1Var, q0Var)) {
                        if (!p70.q.H(q1Var, pzVar) && q1Var != null) {
                            o80.k.X();
                            return null;
                        }
                    }
                } else if (q1VarVD != null) {
                    o80.k.X();
                    return null;
                }
                return q1Var;
            }
            if (q1Var instanceof px) {
                return q1Var;
            }
            if (!p70.q.H(q1Var, q0Var) && !p70.q.H(q1Var, pzVar) && q1Var != null) {
                o80.k.X();
                return null;
            }
        }
        return q1VarVD;
    }

    public final boolean BB2(String str) {
        if (W1() != null) {
            return false;
        }
        String strRK = RK();
        if (!(strRK != null ? strRK.equals(str) : false)) {
            this.MS = false;
        }
        B69(str);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0083, code lost:
    
        if (PK(new d37.hj(r6, r13, 2)) == r3) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BB3(e32.m7 r7, java.lang.String r8, java.util.List r9, java.util.List r10, boolean r11, java.lang.Integer r12, d54.f0 r13) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.BB3(e32.m7, java.lang.String, java.util.List, java.util.List, boolean, java.lang.Integer, d54.f0):java.lang.Object");
    }

    public final boolean BB4(hm hmVar) {
        return XL(hmVar) ? Q7(hmVar.B.D) : B95(hmVar);
    }

    public final Object BB5(String str, j2 j2Var) {
        Object objB53 = j2Var.CG;
        p51.j.F(objB53);
        if (!j2Var.CJ) {
            String string = p79.x.FG(str).toString();
            p52.b9 b9Var = p52.b9.CF;
            PB(this, false, new g6(this, string, (m7) null, b9Var, b9Var, c84.cd.CG, p52.bc_.CF, (Boolean) null), 3);
            e37.j jVarPN = PN(this, null, 3);
            boolean zW8 = W8();
            j2Var.CJ = true;
            objB53 = B53(this, jVarPN, null, zW8, null, null, 0L, j2Var, 122);
            p59.b bVar = p59.b.CF;
            if (objB53 == bVar) {
                return bVar;
            }
        }
        return Boolean.valueOf(objB53 instanceof e37.bh);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0023  */
    /* JADX WARN: Code duplicated, block: B:34:0x0075  */
    public final h3 BB6(String str) {
        h3 h3Var = this.MX;
        if (h3Var != null) {
            if (str != null) {
                e37.j jVarG = h3Var.G();
                String str2 = jVarG != null ? jVarG.N : null;
                if (!(str2 != null ? str2.equals(str) : false) || W1() != null || this.MT != null) {
                    h3Var = null;
                }
            } else {
                h3Var = null;
            }
            if (h3Var != null) {
                LinkedHashSet linkedHashSetBN = RN().BN(h3Var.J());
                e37.j jVarPN = PN(this, null, 3);
                if (h3Var.C() != null ? !(jVarPN == null || !d72.rt.BF(jVarPN, h3Var.C())) : jVarPN == null) {
                    this.MX = null;
                    h3Var.N(p52.bs.B8(h3Var.J(), linkedHashSetBN));
                    e37.j jVarC = h3Var.C();
                    h7 h7VarW9 = W9();
                    if (h7VarW9 != null) {
                        if (!p70.q.H(h7VarW9.Z(), jVarC != null ? jVarC.L : null)) {
                            h7VarW9 = null;
                        }
                        if (h7VarW9 == null) {
                            h7VarW9 = null;
                        } else {
                            this.N8 = true;
                        }
                    } else {
                        h7VarW9 = null;
                    }
                    h3Var.K(h7VarW9);
                    PQ();
                    this.MT = h3Var;
                    return h3Var;
                }
                RN().M(linkedHashSetBN);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    public final void BB7() {
        boolean z;
        m7 m7VarW1;
        e37.bp bpVarB68 = B68(S9());
        if (bpVarB68 == null || !BB8(this)) {
            return;
        }
        e37.cq cqVar = this.MK;
        if (cqVar.B || (W1() == null && VD() == null && RN().W().isEmpty())) {
            String string = this.N3.G().CH.toString();
            if (W1() == null) {
                z = VD() != null;
            }
            boolean z8 = true;
            if (!z && (!cqVar.B || !this.NK.C() || (((m7VarW1 = W1()) != null && m7VarW1.D) || RK() != null || this.MT != null))) {
                z8 = false;
            }
            this.Q4.BN(new jv(this, bpVarB68, string, z8, z, null));
        }
    }

    public final boolean BB9(h70.d dVar) {
        h70.f fVar = this.K5;
        if (fVar != null) {
            d54.c1 c1Var = fVar.B;
            Object value = c1Var.B.getValue();
            if (value == null || ((h70.d) value) != dVar) {
                value = null;
            }
            if (value == null) {
                value = null;
            } else {
                c1Var.B(null);
            }
            if (value != null) {
                return true;
            }
        }
        return false;
    }

    public final e37.j BC0() throws Exception {
        e37.d1 d1VarJ;
        try {
            d1VarJ = this.KH.J(B97());
        } catch (Exception e) {
            if (e instanceof CancellationException) {
                throw e;
            }
            SilentException.B(new SilentException("sign-out text: putting back kept text failed: ".concat(i3.b.B4(e))), null, null, 7);
            d1VarJ = null;
        }
        if (d1VarJ == null) {
            return null;
        }
        return e37.j.B(BC4(d1VarJ.J(), d1VarJ.F(), d1VarJ.C(), d1VarJ.D(), d1VarJ.K(), d1VarJ.B()), null, null, null, null, null, null, null, null, null, null, false, false, d1VarJ.L(), null, null, false, d1VarJ.H(), null, null, false, null, 535789567);
    }

    public final Object BC1(g51.l lVar) {
        p51.b2 b2Var = p51.b2.B;
        if (this.QC != null || ((Number) this.MH.getValue()).intValue() != 0) {
            Object objBX = p90.b9.BX(p90.cr.CG, new jx(this, PN(this, V6(), 2), this.MK.G), lVar);
            if (objBX == p59.b.CF) {
                return objBX;
            }
        }
        return b2Var;
    }

    public final boolean BC2(boolean z) {
        if (!SP()) {
            if (!S5().CT() || !S5().BW() || RN().B0()) {
                return false;
            }
            hm hmVarVV = VV();
            if ((hmVarVV != null ? hmVarVV.C : null) instanceof hh) {
                return false;
            }
        }
        if (z) {
            return (Z4() || S5().BS()) ? false : true;
        }
        if (!VR() || ((Boolean) this.QT.getValue()).booleanValue()) {
            return false;
        }
        return (S5().CT() && d74.bm.BV(RN().B)) ? false : true;
    }

    public final Object BC3(k42.t tVar, p58.f fVar) {
        if (S5().CT() && ((tVar instanceof k42.c) || (tVar instanceof k42.r))) {
            ArrayList arrayListC = e38.b3.C(RN().W());
            if (!arrayListC.isEmpty()) {
                int size = arrayListC.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListC.get(i);
                    i++;
                    e38.bq bqVar = (e38.bq) obj;
                    e38.bj bjVar = bqVar instanceof e38.bj ? (e38.bj) bqVar : null;
                    e38.bn bnVarBN = bjVar != null ? bjVar.BN() : null;
                    e38.bm bmVar = bnVarBN instanceof e38.bm ? (e38.bm) bnVarBN : null;
                    if (p70.q.H(bmVar != null ? bmVar.R() : null, tVar)) {
                        tVar = new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140ba0), null, null, null, 0, 30);
                        break;
                    }
                }
            }
        }
        Object objN = this.KM.N(tVar, fVar);
        return objN == p59.b.CF ? objN : p51.b2.B;
    }

    public final e37.j BC4(String str, String str2, boolean z, boolean z8, Boolean bool, boolean z10) {
        String str3 = S0().B;
        String strVG = VG();
        p52.b9 b9Var = p52.b9.CF;
        return new e37.j(str3, strVG, str, b9Var, b9Var, null, null, null, null, null, str2, null, z, z8, false, null, bool, z10, false, false, null, null, null, null, false, false, false, 536451968);
    }

    public final String BC6() {
        String string = this.N3.G().CH.toString();
        j77.ff ffVarWQ = WQ();
        if (ffVarWQ != null) {
            String strL = string;
            if (string.equals(ffVarWQ.H)) {
                strL = ffVarWQ.L();
            }
            if (strL != null) {
                return strL;
            }
        }
        h6 h6VarTP = TP();
        if (h6VarTP != null) {
            if (!p70.q.H(h6VarTP.G, string)) {
                h6VarTP = null;
            }
            if (h6VarTP != null) {
                return h6VarTP.B;
            }
        }
        return string;
    }

    public final void BC7(p82.c cVar) {
        Object next;
        c9 c9VarRN = RN();
        sm smVarB0 = S5().B0();
        c70.dj djVar = c70.dj.TRANSCRIPT;
        c70.dj djVar2 = c70.dj.STAGED;
        byte b = 1;
        char c = 1;
        char c3 = 1;
        if (cVar != null) {
            e38.cm cmVar = (e38.cm) c9VarRN.B;
            ListIterator listIterator = cmVar.BF.listIterator();
            do {
                j4.b6 b6Var = (j4.b6) listIterator;
                next = null;
                if (!b6Var.hasNext()) {
                    break;
                } else {
                    next = b6Var.next();
                }
            } while (!p70.q.H(((e38.bq) next).B17(), cVar));
            e38.bq bqVar = (e38.bq) next;
            if (bqVar != null) {
                c68.m.H(cmVar.C, new c70.dp(bqVar instanceof e38.bg, djVar2, smVarB0, b));
            }
        } else {
            c68.m.H(c9VarRN.D, new c70.dp(c3 == true ? 1 : 0, djVar, smVarB0, c == true ? 1 : 0));
        }
        ks ksVarS5 = S5();
        if (cVar != null) {
            djVar = djVar2;
        }
        ksVarS5.P(djVar);
    }

    public final void BC8(int i, d08.bf bfVar) {
        String str;
        String str2;
        k26.b5 b5VarBD;
        if (p70.q.H(S5().BD(), Boolean.TRUE)) {
            return;
        }
        if (bfVar == null || (str = bfVar.JX) == null) {
            str = null;
        }
        if (bfVar == null || (str2 = bfVar.JZ) == null) {
            str2 = "third_party";
        }
        if (bfVar == null || (b5VarBD = bfVar.K0) == null) {
            b5VarBD = io.sentry.config.b.BD(null, null);
        }
        c68.m.H(this.CP, new c70.jq(str, str2, i, 2, c68.bk.B(b5VarBD), (byte) 3));
    }

    public final boolean BC9(String str) {
        B27();
        if (Z8() || this.RR || !(str == null || VR())) {
            return false;
        }
        B33(true);
        this.LM.setValue(Boolean.FALSE);
        if (str != null) {
            j77.c3 c3Var = this.PC;
            c3Var.B2();
            P8();
            PM(3);
            g3.l.Q(this.N3, str);
            c3Var.B(3);
            PT(false);
            this.NL.F(str);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
    public final e37.j BD0(ht htVar, hq hqVar) {
        String string;
        boolean z;
        String strD;
        if (hqVar == null || (strD = hqVar.D()) == null || (string = p79.x.FG(strD).toString()) == null || string.length() <= 0) {
            string = null;
        }
        q1 q1VarBB0 = BB0(htVar, hqVar);
        String str = S0().B;
        String strVG = VG();
        String string2 = p79.x.FG(htVar.D()).toString();
        if (string != null) {
            string2 = ss.N(string, "\n\n", string2);
        }
        String strBD = d72.nw.BD(q1VarBB0);
        boolean zH = p70.q.H(q1VarBB0, pz.CH);
        boolean zH2 = p70.q.H(q1VarBB0, q0.CH);
        if (htVar.B()) {
            z = true;
        } else {
            z = false;
            if (string != null && c00.h.R(hqVar.C())) {
                z = true;
            }
        }
        Boolean boolF = string != null ? Boolean.FALSE : htVar.F();
        boolean zDB = S5().DB();
        String strBP = S5().BP();
        p52.b9 b9Var = p52.b9.CF;
        return new e37.j(str, strVG, string2, b9Var, b9Var, c84.cd.CG, null, null, strBD, null, null, null, false, z, zH, null, boolF, false, zH2, zDB, strBP, null, null, null, false, false, false, 533020288);
    }

    public final void BD1() {
        if (!WR()) {
            String strTQ = TQ();
            e37.bb bbVar = this.KF.B;
            if (bbVar == null || !bbVar.B9(strTQ)) {
                return;
            }
        }
        p90.b9.BF(this.CF, null, 0, new gj(this, (byte) 3), 3);
    }

    public final void BD2(boolean z) {
        pz pzVar = pz.CH;
        if (!z) {
            if (p70.q.H(VD(), pzVar)) {
                PV();
            }
        } else {
            if (VD() != null || TX().length() <= 0) {
                return;
            }
            B82(pzVar);
        }
    }

    public final void BD3(String str, c84.cd cdVar) {
        if (cdVar != c84.cd.CM || p79.x.D1(str) || (VD() instanceof px)) {
            return;
        }
        B82(q0.CH);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0191  */
    /* JADX WARN: Code duplicated, block: B:88:0x016d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0177  */
    public final e37.j BD4(e37.j jVar, h3 h3Var, boolean z) {
        e37.j jVarC;
        boolean z8;
        boolean z10;
        boolean z11;
        String str;
        e37.j jVarC6 = jVar;
        e37.j jVarH = h3Var != null ? h3Var.H() : null;
        if (h3Var == null || (jVarC = h3Var.C()) == null) {
            return jVarC6;
        }
        if (jVar != null && ((jVarC6.J != null || !XQ()) && jVarC6.N == null && this.KL.C())) {
            jVarC6 = d72.rt.C6(jVarC6, jVarC, jVarH);
        }
        if (jVarC6 == null || this.MV) {
            return jVarC;
        }
        if (SS() && XQ() && (str = jVarC6.N) != null) {
            e37.j jVarG = h3Var.G();
            String str2 = jVarG == null ? null : jVarG.N;
            if (str2 == null ? false : str.equals(str2)) {
                BD7(jVarC);
                return e37.j.B(jVarC6, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, null, false, jVarC, 268435455);
            }
        }
        if ((jVarC6.J == null && XQ()) || jVarC6.N != null) {
            return jVarC6;
        }
        if (XQ() && jVarH != null && d72.rt.BF(jVarH, jVarC6)) {
            return jVarC;
        }
        if (z && (jVarC.N != null || jVarC.L != null)) {
            BD7(jVarC);
            return e37.j.B(jVarC6, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, null, false, jVarC, 268435455);
        }
        List listT = p52.v.T(jVarC.D, jVarC6.D);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listT) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        String strC9 = p52.b2.C9(arrayList, "\n\n", null, null, null, 62);
        ArrayList arrayListCZ = p52.b2.CZ(jVarC.F, jVarC6.F);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayListCZ.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayListCZ.get(i);
            i++;
            if (hashSet.add(k32.cp.B(((c84.cq) obj2).MB()))) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayListCZ2 = p52.b2.CZ(jVarC.G, jVarC6.G);
        c84.cd cdVar = jVarC6.D.length() == 0 ? jVarC.H : jVarC.D.length() == 0 ? jVarC6.H : c84.cd.CG;
        Boolean bool = jVarC6.D.length() == 0 ? jVarC.W : jVarC.D.length() == 0 ? jVarC6.W : Boolean.FALSE;
        ArrayList arrayListCZ3 = p52.b2.CZ(jVarC.M, jVarC6.M);
        if (!jVarC.R) {
            z8 = jVarC6.R;
        }
        if (!jVarC.S) {
            z10 = jVarC6.S;
        }
        String str3 = jVarC6.L;
        if (str3 == null) {
            str3 = jVarC.L;
        }
        boolean z12 = jVarC.T || jVarC6.T;
        if (!jVarC.Z) {
            z11 = jVarC6.Z;
        }
        return e37.j.B(jVarC6, null, null, strC9, arrayList2, arrayListCZ2, cdVar, str3, arrayListCZ3, null, null, z8, z10, z12, null, bool, z11, false, null, null, false, null, 519379971);
    }

    public final e37.j BD6(e37.j jVar) {
        e37.j jVar2 = jVar.B8;
        e37.j jVarB = this.QF;
        if (jVar2 != null) {
            jVarB = e37.j.B(jVar2, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, null, false, jVarB, 268435455);
        }
        return e37.j.B(jVar, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, null, false, jVarB, 268435455);
    }

    public final void BD7(e37.j jVar) {
        if (jVar.N != null || jVar.G.isEmpty()) {
            return;
        }
        c9 c9VarRN = RN();
        TQ();
        c9VarRN.getClass();
    }

    public final h6 BD8(h6 h6Var, String str, int i, boolean z) {
        String str2 = h6Var.B;
        long j = h6Var.C;
        g65.k kVarB = k47.cd.B(str2, j, str, false);
        String string = p79.x.DK(str2, n4.br.J(j), n4.br.H(j), kVarB.D()).toString();
        h6 h6Var2 = new h6(h6Var.B, h6Var.C, h6Var.D, str, string, h6Var.H, h6Var.J, h6Var.K, i);
        PM(1);
        if (z) {
            B77(h6Var2);
        }
        this.P4.B(this.N3, new e00.gd(this, string, h6Var, kVarB, (byte) 19));
        if (!h6Var.H) {
            string = null;
        }
        B85(string);
        Q0();
        return h6Var2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (r3 != r7) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d7, code lost:
    
        if (r3 != r7) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ef, code lost:
    
        if (r3 == r7) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BD9(e37.j r9, boolean r10, boolean r11, p69.g r12, long r13, e32.jc r15) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.BD9(e37.j, boolean, boolean, p69.g, long, e32.jc):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x023b  */
    /* JADX WARN: Code duplicated, block: B:103:0x023d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x023f  */
    /* JADX WARN: Code duplicated, block: B:113:0x026c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0288  */
    /* JADX WARN: Code duplicated, block: B:117:0x028b  */
    /* JADX WARN: Code duplicated, block: B:118:0x028f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0297  */
    /* JADX WARN: Code duplicated, block: B:123:0x029b  */
    /* JADX WARN: Code duplicated, block: B:127:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:130:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:132:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:134:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:136:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:140:0x02cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:145:0x02d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:150:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:153:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:45:0x0102  */
    /* JADX WARN: Code duplicated, block: B:65:0x0157  */
    /* JADX WARN: Code duplicated, block: B:67:0x015d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0165  */
    /* JADX WARN: Code duplicated, block: B:72:0x016c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0180  */
    /* JADX WARN: Code duplicated, block: B:83:0x0186  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f1  */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0324, code lost:
    
        if (r3 == r26) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0146, code lost:
    
        if (r3 != r26) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01b4, code lost:
    
        if (r3 != r26) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01e4, code lost:
    
        if (r3.J(r31, r35) != r26) goto L88;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x015d, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v53 */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r0v63 */
    /* JADX WARN: Type inference failed for: r0v68, types: [e32.k0] */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r0v87 */
    /* JADX WARN: Type inference failed for: r18v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v0, types: [e32.k0, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BF0(e37.j r28, java.lang.String r29, boolean r30, e37.bt r31, p69.g r32, long r33, e32.jz r35) {
        /*
            Method dump skipped, instruction units count: 817
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.BF0(e37.j, java.lang.String, boolean, e37.bt, p69.g, long, e32.jz):java.lang.Object");
    }

    public final void NZ(h7 h7Var) {
        if (h7Var == null) {
            return;
        }
        String strB38 = h7Var.B38();
        BC8(3, h7Var.B39());
        if (p70.q.H(VD(), new px(strB38))) {
            this.N8 = true;
        }
        QR(strB38);
    }

    public final void P0(List list) {
        m7 m7VarW1 = W1();
        if (m7VarW1 == null || !m7VarW1.D) {
            this.RX.K(null);
            p90.b9.BF(this.CF, null, 0, new e28.w((Object) this, (Object) list, (byte) 3), 3);
        }
    }

    public final void P2(List list, c70.df dfVar) {
        m7 m7VarW1 = W1();
        if (m7VarW1 == null || !m7VarW1.D) {
            this.RX.K(null);
        }
        p90.b9.BF(this.CF, null, 0, new b26((Object) this, (Object) list, (Object) dfVar, (Object) (dfVar == c70.df.PASTE ? this.N4.S() : null), (byte) 15), 3);
    }

    public final Object P3(byte[] bArr, String str, String str2, c70.dj djVar, boolean z, d55.cq cqVar) {
        Object objBS = cqVar.CJ;
        p51.j.F(objBS);
        if (cqVar.CK) {
            z = cqVar.CH;
            djVar = (c70.dj) cqVar.CL;
            str2 = (String) cqVar.CG;
        } else {
            c9 c9VarRN = RN();
            String str3 = S0().C;
            cqVar.CG = str2;
            cqVar.CL = djVar;
            cqVar.CH = z;
            cqVar.CK = true;
            c9VarRN.getClass();
            objBS = c9VarRN.BS(bArr, str, str3, new c0(c9VarRN, cqVar, (byte) 2));
            p59.b bVar = p59.b.CF;
            if (objBS == bVar) {
                return bVar;
            }
        }
        n2 n2Var = (n2) objBS;
        int iB2 = e19.cr.B2(n2Var);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return ((n0) n2Var).B38();
        }
        q41.bf bfVarB38 = ((n1) n2Var).B38();
        P1(this, bfVarB38, c70.df.MARKUP, e39.f.H(str2, g25.b4.B(bfVarB38.D()), "-markup"), z, new e19.c5((Object) this, (Object) djVar, (byte) 28), 12);
        return n4.CH;
    }

    public final void P4(String str, List list, List list2, c6.k kVar, boolean z, Integer num) {
        boolean z8;
        c9 c9VarRN = RN();
        String str2 = S0().C;
        c9VarRN.getClass();
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (true) {
            z8 = false;
            if (!it.hasNext()) {
                break;
            } else {
                arrayList.add(b4.b.BM((c84.cq) it.next(), false));
            }
        }
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(c84.g6.B38((c84.g6) it2.next(), null, null, null, null, false, 63));
        }
        HashSet hashSet = new HashSet();
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            hashSet.add(k32.cp.B(((c84.cq) it3.next()).MB()));
        }
        e19.c5 c5Var = new e19.c5((Object) this, (Object) num, (byte) 26);
        if (XS() || z) {
            c9.B(RN(), arrayList, arrayList2, hashSet, false, c5Var, 8);
            return;
        }
        c9 c9VarRN2 = RN();
        p52.b9 b9Var = p52.b9.CF;
        c9.B(c9VarRN2, arrayList, b9Var, hashSet, false, c5Var, 8);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        p70.b7 b7Var = new p70.b7();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        c9 c9VarRN3 = RN();
        String str3 = S0().C;
        e00.dz dzVar = new e00.dz(this.KM, z8, (byte) 15);
        e19.c5 c5Var2 = kVar != null ? new e19.c5((Object) this, (Object) kVar, (byte) 27) : null;
        d50.ds dsVar = new d50.ds(kVar, this, linkedHashMap2, b7Var, linkedHashMap, str, z, num);
        e38.bt btVar = c9VarRN3.B;
        AtomicInteger atomicInteger = c9VarRN3.Q;
        e38.hf hfVarD3 = ((e38.cm) btVar).D3(str3);
        if (hfVarD3.B43() || !(hfVarD3.B39() == 4 || hfVarD3.B39() == 5)) {
            c9.B(c9VarRN3, b9Var, arrayList2, p52.bc_.CF, false, c5Var, 8);
            return;
        }
        p52.x xVarF1 = p52.b2.F1(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = xVarF1.iterator();
        while (true) {
            p52.bg bgVar = (p52.bg) it4;
            if (!bgVar.CH.hasNext()) {
                break;
            }
            Object next = bgVar.next();
            if (((c84.g6) ((p52.bf) next).C).G.length() != 0) {
                arrayList3.add(next);
            }
        }
        int iB8 = c9VarRN3.B8(str3) - atomicInteger.get();
        if (iB8 < 0) {
            iB8 = 0;
        }
        List listDJ = p52.b2.DJ(arrayList3, iB8);
        atomicInteger.addAndGet(listDJ.size());
        d2.fn.Q(1, c9VarRN3.R);
        p90.b9.BF(c9VarRN3.J, null, 4, new bx(listDJ, arrayList3, dzVar, c9VarRN3, str3, c5Var2, c5Var, dsVar), 1);
    }

    public final boolean P6(String str) {
        m7 m7VarW1;
        boolean z;
        if (S5().CZ() || ((m7VarW1 = W1()) != null && m7VarW1.D)) {
            return false;
        }
        m7 m7VarW2 = W1();
        if (m7VarW2 == null || !m7VarW2.D) {
            c9 c9VarRN = RN();
            String str2 = S0().C;
            c9VarRN.getClass();
        }
        e04.q qVarS = this.N4.S();
        c9 c9VarRN2 = RN();
        String str3 = S0().C;
        e38.bt btVar = c9VarRN2.B;
        e38.bt btVar2 = c9VarRN2.B;
        int length = p79.b5.BT(str).length;
        int i = d72.nh.BD(c9VarRN2.H).B;
        c70.df dfVar = c70.df.PASTE;
        if (length >= i && c9VarRN2.B8(str3) > 0 && ((e38.cm) btVar2).D3(str3).B39() != 1) {
            ((e38.cm) btVar2).G(p52.b9.CF, p52.v.S(new c84.g6("", length, "text/plain", str, null, 97)), p52.bc_.CF, false);
            e38.cm cmVar = (e38.cm) btVar;
            e38.hf hfVarD3 = cmVar.D3(str3);
            c68.m.H(c9VarRN2.D, new c70.dh(hfVarD3.B47(str3), "text/plain", dfVar, tl.CHAT_SCREEN, Boolean.valueOf(hfVarD3.B45()), null, cmVar.CH(str3)));
            z = true;
        } else {
            z = false;
        }
        if (z) {
            qVarS.invoke();
            this.RX.K(null);
            S5().CH(1, dfVar);
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009a, code lost:
    
        if (p90.b9.BX(r6.KK, r0, r9) == r4) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object P7(e32.k0 r7, d98.lw r8, c67.bp r9) {
        /*
            r6 = this;
            java.lang.Object r0 = r9.CG
            p51.j.F(r0)
            byte r0 = r9.CJ
            p59.b r4 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L17
            java.lang.Object r3 = r9.CL
            java.lang.String r3 = (java.lang.String) r3
            if (r0 != r1) goto L9d
            java.lang.Object r7 = r9.CK
            e32.k0 r7 = (e32.k0) r7
            goto L2f
        L17:
            g3.w r0 = r6.N3
            g3.m r0 = r0.G()
            java.lang.CharSequence r0 = r0.CH
            java.lang.String r3 = r0.toString()
            r9.CK = r7
            r9.CL = r3
            r9.CJ = r1
            java.lang.Object r8 = r8.invoke(r9)
            if (r8 == r4) goto L9c
        L2f:
            g3.w r0 = r7.N3
            g3.m r0 = r0.G()
            java.lang.CharSequence r0 = r0.CH
            java.lang.String r0 = r0.toString()
            java.lang.CharSequence r0 = p79.x.FM(r0)
            java.lang.String r0 = r0.toString()
            r2 = 0
            boolean r1 = p79.b5.C5(r0, r3, r2)
            if (r1 != 0) goto L4d
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L4d:
            int r1 = r3.length()
            java.lang.String r5 = p79.x.CH(r0, r1)
            boolean r0 = p79.x.D1(r5)
            if (r0 == 0) goto L6c
            p51.k r0 = r7.R3()
            p51.k r6 = r6.R3()
            boolean r0 = r0.equals(r6)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L6c:
            d54.n9 r0 = r7.NL
            java.lang.Boolean r0 = r0.D()
            d54.n9 r1 = r6.NL
            java.lang.Boolean r1 = r1.D()
            boolean r0 = p70.q.H(r0, r1)
            if (r0 == 0) goto L9d
            e37.c0 r0 = r7.RX
            boolean r0 = r0.J()
            if (r0 != 0) goto L9d
            c76.f r0 = new c76.f
            r1 = 23
            r0.<init>(r6, r3, r5, r1)
            r9.CK = r2
            r9.CL = r2
            r1 = 2
            r9.CJ = r1
            p90.b4 r6 = r6.KK
            java.lang.Object r0 = p90.b9.BX(r6, r0, r9)
            if (r0 != r4) goto L9d
        L9c:
            return r4
        L9d:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.P7(e32.k0, d98.lw, c67.bp):java.lang.Object");
    }

    public final void P8() {
        if (B68(S9()) == null || p79.x.D1(this.N3.G().CH)) {
            return;
        }
        e37.cq cqVar = this.MK;
        synchronized (cqVar.C) {
            p52.s sVar = cqVar.F;
            cqVar.G++;
            sVar.addLast(new p51.k(Long.valueOf(cqVar.G), e37.cn.CH));
        }
    }

    public final hn PC(hm hmVar) {
        e37.j jVar;
        String str;
        String strC = hmVar.C();
        if (strC == null) {
            return null;
        }
        k32.bp bpVar = new k32.bp(strC);
        if (p70.q.H(bpVar.B, TQ())) {
            bpVar = null;
        }
        String str2 = bpVar != null ? bpVar.B : null;
        if (str2 == null || (str = (jVar = hmVar.B).N) == null) {
            return null;
        }
        return new hn(0, str2, jVar.B5, str);
    }

    public final boolean PD(ks ksVar) {
        ks ksVarS5;
        ks ksVar2 = (ks) this.K6.getValue();
        if (ksVar2 == null || (ksVarS5 = this.CG.C(ksVar2)) == null) {
            ksVarS5 = S5();
        }
        return ksVar == ksVarS5;
    }

    public final void PF(String str, String str2, Map map) {
        ks ksVarS5 = S5();
        if (V8() == null && V7() == null) {
            this.K6.setValue(ksVarS5);
        }
        String str3 = this.CK.F;
        c68.m.H(this.CP, new c70.n2(map.size(), (byte) 6));
        e37.c0 c0Var = this.RX;
        ZH(new hx(str, str2, map, this, str3, W1(), XS(), c0Var.F() != null ? Integer.valueOf(c0Var.B) : null));
    }

    /* JADX WARN: Code duplicated, block: B:92:0x0142 A[RETURN] */
    public final Object PG(e37.j jVar, boolean z, hz hzVar) {
        e37.j jVar2;
        g12.s sVar = this.Q4;
        p51.b2 b2Var = p51.b2.B;
        Object obj = hzVar.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj);
        if (hzVar.CJ == 0 && SR() && !Z0() && !this.Q8 && !this.QB) {
            if (VB() != null) {
                hzVar.CJ = (byte) 1;
                if (B54(new j2(this, hzVar, (byte) 6)) == bVar) {
                    return bVar;
                }
            } else if (VL() || SK() != null) {
                p90.cr crVar = p90.cr.CG;
                d98.rr rrVar = new d98.rr(this, (byte) 3);
                hzVar.CJ = (byte) 2;
                if (p90.b9.BX(crVar, rrVar, hzVar) == bVar) {
                    return bVar;
                }
            } else {
                byte b = 0;
                if (!Z5()) {
                    boolean z8 = false;
                    if (ZB() && !W3()) {
                        z8 = true;
                    }
                    B90(z8);
                    boolean z10 = true;
                    if (!z && !W8()) {
                        z10 = false;
                    }
                    hzVar.CJ = (byte) 3;
                    if (B53(this, jVar, null, z10, null, null, 0L, hzVar, 122) == bVar) {
                        return bVar;
                    }
                } else {
                    if (XF() && SG()) {
                        sVar.BN(new j0(this, b));
                        return b2Var;
                    }
                    if (jVar == null) {
                        g21.k kVar = this.JZ.B;
                        k2.C.getClass();
                        g21.m mVarP = g21.p.P(kVar, k2.R());
                        if ((mVarP != null ? mVarP.C.C() : false) && !XF() && this.MW == 0 && ((!XS() && (jVar2 = this.KT) != null && jVar2.N == null) || SD())) {
                            boolean z11 = !SD();
                            hzVar.CJ = (byte) 4;
                            if (B53(this, null, null, z11, null, null, 0L, hzVar, 122) == bVar) {
                                return bVar;
                            }
                        }
                    } else if (!XF()) {
                        boolean z12 = true;
                        if (ZB()) {
                            B90(true);
                        }
                        if (W8() && SH()) {
                            this.M4 = true;
                        }
                        if (!z && (!W8() || this.M4 || SD())) {
                            z12 = false;
                        }
                        hzVar.CJ = (byte) 5;
                        if (B53(this, jVar, null, z12, null, null, 0L, hzVar, 122) == bVar) {
                            return bVar;
                        }
                    } else if (W3() && SF() == null) {
                        sVar.BN(new j0(this, (byte) 5));
                        return b2Var;
                    }
                }
            }
        }
        return b2Var;
    }

    public final void PH(e37.j jVar) {
        B20(new j1(this, jVar, (byte) 0));
    }

    public final Object PJ(j2 j2Var) {
        p51.j.F(j2Var.CG);
        if (!j2Var.CJ) {
            p80.h hVar = p80.j.CG;
            long jW = p80.l.W(10, p80.m.SECONDS);
            gj gjVar = new gj(this, (byte) 2);
            j2Var.CJ = true;
            Object objC2 = p90.b9.C2(jW, gjVar, j2Var);
            p59.b bVar = p59.b.CF;
            if (objC2 == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
    
        if (p90.b9.C3(r7) == r4) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object PK(d37.hj r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r7.CH
            p51.j.F(r0)
            byte r0 = r7.CJ
            p59.b r4 = p59.b.CF
            r2 = 1
            if (r0 == 0) goto L11
            boolean r3 = r7.CG
            if (r0 == r2) goto L31
            goto L45
        L11:
            boolean r3 = r6.Z8()
            d98.hc r0 = new d98.hc
            r1 = 11
            r0.<init>(r6, r1)
            d54.d1 r0 = g10.b.F(r0)
            e32.j r1 = new e32.j
            r5 = 14
            r1.<init>(r5)
            r7.CG = r3
            r7.CJ = r2
            java.lang.Object r0 = p93.v.B7(r0, r1, r7)
            if (r0 == r4) goto L44
        L31:
            if (r3 == 0) goto L45
            boolean r6 = r6.SS()
            if (r6 == 0) goto L45
            r7.CG = r3
            r0 = 2
            r7.CJ = r0
            java.lang.Object r0 = p90.b9.C3(r7)
            if (r0 != r4) goto L45
        L44:
            return r4
        L45:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.PK(d37.hj):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003e, code lost:
    
        if (p93.v.B7(r0, r1, r9) == r3) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object PL(e32.pp r8, d98.m1 r9) {
        /*
            r7 = this;
            java.lang.Object r0 = r9.CG
            p51.j.F(r0)
            byte r0 = r9.CH
            p59.b r3 = p59.b.CF
            r1 = 1
            r6 = 0
            if (r0 == 0) goto L14
            java.lang.Object r8 = r9.CJ
            e32.pp r8 = (e32.pp) r8
            if (r0 == r1) goto L25
            goto L41
        L14:
            d38.l r0 = new d38.l
            r2 = 11
            r0.<init>(r7, r8, r2)
            r9.CJ = r8
            r9.CH = r1
            java.lang.Object r0 = p90.b9.T(r0, r9)
            if (r0 == r3) goto L40
        L25:
            e32.g7 r0 = new e32.g7
            r0.<init>(r7, r8, r6)
            d54.d1 r0 = g10.b.F(r0)
            e32.j r1 = new e32.j
            r2 = 15
            r1.<init>(r2)
            r9.CJ = r8
            r2 = 2
            r9.CH = r2
            java.lang.Object r9 = p93.v.B7(r0, r1, r9)
            if (r9 != r3) goto L41
        L40:
            return r3
        L41:
            java.util.ArrayList r9 = r7.B21(r8)
            java.util.Set r0 = r8.D
            int r3 = r0.size()
            int r0 = r9.size()
            int r3 = r3 - r0
            if (r3 == 0) goto L6d
            com.anthropic.claude.core.telemetry.SilentException r4 = new com.anthropic.claude.core.telemetry.SilentException
            java.util.Set r0 = r8.D
            int r0 = r0.size()
            int r1 = r9.size()
            java.lang.String r2 = "Pending upload-send lost attachments before dispatch: expected="
            java.lang.String r5 = " remaining="
            java.lang.String r0 = e8.l.Q(r0, r2, r5, r1)
            r4.<init>(r0)
            r0 = 7
            com.anthropic.claude.core.telemetry.SilentException.B(r4, r6, r6, r0)
        L6d:
            if (r3 != 0) goto L88
            boolean r0 = r9.isEmpty()
            if (r0 != 0) goto L8b
            int r4 = r9.size()
            r3 = 0
        L7a:
            if (r3 >= r4) goto L8b
            java.lang.Object r0 = r9.get(r3)
            int r3 = r3 + 1
            e38.bq r0 = (e38.bq) r0
            boolean r0 = r0 instanceof e38.bj
            if (r0 == 0) goto L7a
        L88:
            r7.QZ(r8)
        L8b:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.PL(e32.pp, d98.m1):java.lang.Object");
    }

    public final void PM(int i) {
        if (i != 1) {
            B27();
        }
        this.PC.C(i);
        this.NL.D.setValue(null);
    }

    public final void PP() {
        dj9 dj9Var;
        if (XM() && (dj9Var = this.PM) != null) {
            dj9Var.invoke();
        }
        B77(null);
        j77.ff ffVarWQ = WQ();
        if (ffVarWQ != null) {
            ffVarWQ.N();
        }
        this.NN.setValue(null);
        this.NT.BB();
        B87(false);
        B75(null);
    }

    public final void PQ() {
        PM(3);
        g3.l.D(this.N3);
        this.PC.B(3);
        PT(false);
        this.NL.C();
        Q0();
    }

    public final void PR(pp ppVar) {
        if (VB() != ppVar) {
            return;
        }
        PM(2);
        g3.l.D(this.N3);
        this.PC.B(2);
        this.NK.B();
        this.NL.C();
        this.NX = null;
        ppVar.N.setValue(Boolean.FALSE);
        Q0();
        PP();
        B85(null);
        B92(false);
        this.LT = null;
    }

    public final void PS(boolean z) {
        h3 h3VarWT;
        hm hmVarVV = VV();
        if (hmVarVV != null) {
            hl hlVar = hmVarVV.C;
            e37.j jVar = hmVarVV.B;
            if (XH()) {
                return;
            }
            if (z && hlVar.equals(hj.CH)) {
                return;
            }
            B84(null);
            if (B95(hmVarVV)) {
                B69(null);
                boolean zEquals = hlVar.equals(hk.CH);
                e37.cq cqVar = this.MK;
                if (zEquals) {
                    this.M7 = true;
                    if (XS()) {
                        this.M9 = true;
                    } else {
                        B91(true);
                    }
                    this.N8 = true;
                    QV();
                    String str = jVar.N;
                    if (str != null) {
                        k32.d5 d5Var = new k32.d5(str);
                        if (z) {
                            d5Var = null;
                        }
                        String str2 = d5Var != null ? d5Var.B : null;
                        if (str2 != null) {
                            Q9(str2, new c72.w((byte) 9));
                        }
                    }
                    if (cqVar.B) {
                        BB7();
                        return;
                    }
                    return;
                }
                if (z) {
                    if (XS()) {
                        this.M9 = true;
                    } else {
                        B91(true);
                    }
                    B80(jVar.N);
                    this.MF = null;
                }
                this.N8 = true;
                if (cqVar.B) {
                    P8();
                }
                String str3 = jVar.N;
                String str4 = null;
                if (str3 != null) {
                    k32.d5 d5Var2 = new k32.d5(str3);
                    if (z || PC(hmVarVV) != null) {
                        d5Var2 = null;
                    }
                    if (d5Var2 != null) {
                        str4 = d5Var2.B;
                    }
                }
                if (str4 == null) {
                    PQ();
                    B71(null);
                    this.S0 = null;
                } else {
                    this.KL.B(new m2(str4, jVar.D), true, new d98.hc(this, (byte) 6), null);
                }
                B35();
                if (!SS() || str4 == null || (h3VarWT = WT(str4)) == null) {
                    return;
                }
                this.MX = h3VarWT;
            }
        }
    }

    public final void PT(boolean z) {
        if (!z) {
            this.KL.B(null, true, new d98.hc(this, (byte) 4), null);
        }
        this.KQ.setValue(p52.bc_.CF);
        PP();
        B85(null);
        this.NK.B();
        PV();
        QJ();
        B92(false);
        this.LT = null;
        B84(null);
    }

    public final void PV() {
        h7 h7VarW9 = W9();
        if (h7VarW9 != null) {
            BC8(4, h7VarW9.B40());
            QR(h7VarW9.Z());
        }
        if (VD() != null) {
            Q0();
        }
        B82(null);
        this.N9 = null;
        this.N8 = false;
    }

    public final void PW() {
        hb hbVar = this.M5;
        boolean z = false;
        if (hbVar != null && Q7(hbVar.getText())) {
            z = true;
        }
        PP();
        if (hbVar == null) {
            this.PC.B7();
            if (Z5()) {
                g59.b1 b1Var = g59.b1.B;
                g59.b1.K(g59.z.CH, "clearSentInput without a paired saveAheadOfSend", new g59.b2[0], null, null, 56);
                return;
            }
            return;
        }
        NZ(hbVar.B42());
        this.Q8 = true;
        try {
            QT(hbVar, z);
            this.Q8 = false;
            this.KQ.setValue(p52.bc_.CF);
            B35();
            B85(null);
            B92(false);
            this.LT = null;
            B84(null);
        } catch (Throwable th) {
            this.Q8 = false;
            throw th;
        }
    }

    public final void PX() {
        PM(3);
        g3.l.D(this.N3);
        this.PC.B(3);
        this.NK.B();
        this.NL.C();
        Q0();
        PP();
        B85(null);
        B92(false);
        this.LT = null;
        p90.b9.BF(this.CF, null, 0, new d98.rr(this, (byte) 4), 3);
    }

    public final void PZ(String str) {
        if (XM() || this.PC.X() || !p79.b5.BP(p79.x.FG(this.N3.G().CH), str)) {
            return;
        }
        PX();
    }

    public final void Q0() {
        this.N3.J.B();
        ((ArrayList) this.N4.CH).clear();
    }

    public final p76.n Q1() {
        int i;
        p76.n nVarF;
        g3.w wVar = this.N3;
        long j = wVar.G().CJ;
        if (!n4.br.F(j)) {
            return null;
        }
        CharSequence charSequence = wVar.G().CH;
        if (!p79.x.CG(charSequence, '/') || (nVarF = k47.h.F(charSequence, (i = (int) (j >> 32)), (Set) this.QP.getValue())) == null) {
            return null;
        }
        int i24 = nVarF.CG;
        if (i <= nVarF.CF) {
            return null;
        }
        if (charSequence.charAt(i24) != ' ') {
            i24++;
        }
        if (i < i24) {
            return nVarF;
        }
        return null;
    }

    public final void Q2(pp ppVar) {
        if (VB() == ppVar) {
            ArrayList arrayListB21 = B21(ppVar);
            String strF = ppVar.F();
            m2 m2Var = strF != null ? new m2(strF, ppVar.B) : null;
            e19.c5 c5Var = new e19.c5((Object) this, (Object) arrayListB21, (byte) 24);
            m2 m2Var2 = null;
            if (m2Var != null && this.KV != ppVar) {
                m2Var2 = m2Var;
            }
            m1 m1Var = this.KL;
            if (m2Var2 == null) {
                m1Var.B(m2Var, true, c5Var, null);
            } else {
                m1Var.getClass();
                m1Var.B(m2Var2, false, c5Var, null);
            }
            this.KQ.setValue(p52.bc_.CF);
            B35();
            B84(null);
            B44(ppVar);
            if (m2Var2 != null) {
                ZS(m2Var2);
            }
        }
    }

    public final h1 Q3() {
        String strBC6;
        j77.ff ffVarWQ = WQ();
        if (ffVarWQ != null) {
            ffVarWQ.F();
            strBC6 = ffVarWQ.K();
        } else {
            strBC6 = BC6();
        }
        return new h1(strBC6, TG().size(), VD());
    }

    public final ArrayList Q4() {
        pp ppVarVB = VB();
        if (ppVarVB == null) {
            return null;
        }
        Set set = ppVarVB.D;
        List listW = RN().W();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listW) {
            if (!set.contains(((bn) obj).B17())) {
                arrayList.add(obj);
            }
        }
        return e38.b3.C(arrayList);
    }

    public final boolean Q5() {
        return p70.q.H(p79.x.FG(BC6()).toString(), this.NX);
    }

    public final boolean Q6(e37.j jVar) {
        if (!Q7(jVar.D)) {
            return false;
        }
        ArrayList arrayListQ4 = Q4();
        if (arrayListQ4 == null) {
            arrayListQ4 = ((e38.cm) RN().B).BF();
        }
        ArrayList arrayList = new ArrayList();
        int size = arrayListQ4.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListQ4.get(i);
            i++;
            c84.cq cqVarD = e38.b3.D((e38.bq) obj);
            if (cqVarD != null) {
                arrayList.add(cqVarD);
            }
        }
        if (!arrayList.equals(jVar.F) || !VF().equals(jVar.G)) {
            return false;
        }
        List listQ4 = Q4();
        if (listQ4 == null) {
            listQ4 = RN().W();
        }
        return listQ4.size() == jVar.F.size() + jVar.G.size() && p70.q.H(VD(), jVar.D());
    }

    public final boolean Q7(String str) {
        return d98.fq.B3(str, p79.x.FG(BC6()).toString());
    }

    public final void Q8(p69.g gVar) {
        String strV0 = V0();
        if (strV0 != null) {
            k32.d5 d5Var = new k32.d5(strV0);
            if (!((Boolean) d98.fq.F(d5Var.B, gVar)).booleanValue() || (!this.KB && !VM())) {
                d5Var = null;
            }
            String str = d5Var != null ? d5Var.B : null;
            if (str != null) {
                this.Q4.BN(new c62.b1(this, str, (byte) 12));
            }
        }
        String strV1 = V0();
        String str2 = null;
        if (strV1 != null) {
            k32.d5 d5Var2 = new k32.d5(strV1);
            if (((Boolean) gVar.invoke(d5Var2)).booleanValue()) {
                d5Var2 = null;
            }
            if (d5Var2 != null) {
                str2 = d5Var2.B;
            }
        }
        B80(str2);
        B20(new d98.lf((Object) this, (Object) gVar, (byte) 18));
    }

    public final void Q9(String str, p69.g gVar) {
        h3 h3Var;
        e37.j jVar = this.LZ;
        String str2 = jVar != null ? jVar.N : null;
        byte b = 0;
        if (str2 != null ? str2.equals(str) : false) {
            this.LZ = null;
        }
        String strSF = SF();
        if (strSF != null ? strSF.equals(str) : false) {
            B73(null);
        }
        Q8(new c68.cj(str, (byte) 4));
        if (!R4(S9()) && (h3Var = this.MT) != null) {
            e37.j jVarG = h3Var.G();
            String str3 = jVarG != null ? jVarG.N : null;
            if (!(str3 != null ? str3.equals(str) : false)) {
                h3Var = null;
            }
            if (h3Var != null) {
                if (XH() || this.PC.X()) {
                    p90.b9.BF(this.CF, this.KK, 0, new j8(this, h3Var, b), 2);
                } else {
                    this.MT = null;
                    WV(h3Var);
                }
            }
        }
        this.Q4.BN(new j3(this, S9(), str, gVar));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0088, code lost:
    
        if (B48(r12) == r5) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object QB(d98.m1 r12) {
        /*
            r11 = this;
            p51.b2 r6 = p51.b2.B
            java.lang.Object r4 = r12.CG
            p59.b r5 = p59.b.CF
            p51.j.F(r4)
            byte r0 = r12.CH
            r7 = 3
            r8 = 0
            r9 = 2
            r10 = 1
            if (r0 == 0) goto L1b
            if (r0 == r10) goto L16
            if (r0 == r9) goto L80
            goto L8b
        L16:
            java.lang.Object r3 = r12.CJ
            p70.b2 r3 = (p70.b2) r3
            goto L42
        L1b:
            e37.j r4 = r11.KT
            if (r4 == 0) goto L93
            boolean r0 = r11.WD()
            if (r0 == 0) goto L26
            r4 = 0
        L26:
            if (r4 == 0) goto L93
            p70.b2 r3 = new p70.b2
            r3.<init>()
            e37.bw r0 = r11.KF
            e37.br r1 = B10(r11)
            e32.b7 r2 = new e32.b7
            r2.<init>(r4, r3, r7)
            r12.CJ = r3
            r12.CH = r10
            java.lang.Object r4 = r0.L(r1, r2, r12)
            if (r4 == r5) goto L8a
        L42:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r0 = r4.booleanValue()
            if (r0 == 0) goto L93
            boolean r0 = r3.CF
            if (r0 == 0) goto L93
            g59.b1 r0 = g59.b1.B
            g59.b2[] r0 = new g59.b2[r8]
            java.lang.String r1 = "Log"
            java.lang.String r2 = "incognito turned on: deleted the composer's draft file"
            g59.b1.C(r2, r0, r1)
            r11.B76(r8)
            e37.j r0 = r11.QF
            e37.j r3 = e32.k1.B(r0)
            if (r3 == 0) goto L8b
            e37.c6 r0 = r11.KZ
            boolean r0 = r0.T()
            if (r0 == 0) goto L6d
            r3 = 0
        L6d:
            if (r3 == 0) goto L8b
            p90.cr r0 = p90.cr.CG
            e32.j5 r1 = new e32.j5
            r1.<init>(r11, r3, r8)
            r12.CJ = r8
            r12.CH = r9
            java.lang.Object r0 = p90.b9.BX(r0, r1, r12)
            if (r0 == r5) goto L8a
        L80:
            r12.CJ = r8
            r12.CH = r7
            java.lang.Object r12 = r11.B48(r12)
            if (r12 != r5) goto L8b
        L8a:
            return r5
        L8b:
            e37.c6 r0 = r11.KZ
            r0.K()
            r11.BD1()
        L93:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.QB(d98.m1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003d A[RETURN] */
    public final Object QC(String str, hz hzVar) {
        p51.j.F(hzVar.CG);
        byte b = hzVar.CJ;
        p51.b2 b2Var = p51.b2.B;
        if (b != 0) {
            return b2Var;
        }
        boolean zR4 = R4(str);
        p59.b bVar = p59.b.CF;
        e37.bw bwVar = this.KF;
        if (!zR4) {
            e37.bt btVarQN = QN(str);
            hzVar.CJ = (byte) 2;
            if (bwVar.J(btVarQN, hzVar) == bVar) {
                return bVar;
            }
            return b2Var;
        }
        e37.c8 c8Var = (e37.c8) this.KZ.K;
        hzVar.CJ = (byte) 1;
        bwVar.getClass();
        if (bwVar.M(c8Var, new e37.bv(bwVar, hzVar, (byte) 5)) == bVar) {
            return bVar;
        }
        return b2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (QC(r10, new e32.hz(r9, r14, (byte) 1)) != r7) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        if (r0.L(r9, r1, r14) != r7) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
    
        if (r3 == r7) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object QD(java.lang.String r10, long r11, boolean r13, d98.c68 r14) {
        /*
            r9 = this;
            java.lang.Object r3 = r14.CH
            p51.j.F(r3)
            byte r0 = r14.CJ
            r2 = 2
            r4 = 1
            r8 = 0
            if (r0 == 0) goto L18
            if (r0 == r4) goto L36
            if (r0 == r2) goto L13
            long r11 = r14.CG
            goto L73
        L13:
            java.lang.Object r3 = r14.CK
            p70.b2 r3 = (p70.b2) r3
            goto L53
        L18:
            e37.bp r1 = r9.B68(r10)
            e37.bw r0 = r9.KF
            p59.b r7 = p59.b.CF
            if (r1 != 0) goto L5b
            if (r13 != 0) goto L39
            r9.B70(r8)
            r14.CG = r11
            r14.CJ = r4
            e32.hz r0 = new e32.hz
            r0.<init>(r9, r14, r4)
            java.lang.Object r9 = r9.QC(r10, r0)
            if (r9 == r7) goto L72
        L36:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L39:
            p70.b2 r3 = new p70.b2
            r3.<init>()
            e37.br r9 = r9.B09(r10)
            d09.d2 r1 = new d09.d2
            r1.<init>(r3, r2)
            r14.CK = r3
            r14.CG = r11
            r14.CJ = r2
            java.lang.Object r14 = r0.L(r9, r1, r14)
            if (r14 == r7) goto L72
        L53:
            boolean r0 = r3.CF
            r0 = r0 ^ r4
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L5b:
            r14.CG = r11
            r3 = 3
            r14.CJ = r3
            r0.getClass()
            e37.bv r6 = new e37.bv
            r6.<init>(r0, r14, r2)
            e37.cq r2 = r9.MK
            r3 = r11
            r5 = r13
            java.lang.Object r3 = r0.F(r1, r2, r3, r5, r6)
            if (r3 != r7) goto L73
        L72:
            return r7
        L73:
            e37.f r3 = (e37.f) r3
            e37.b r0 = e37.b.CH
            boolean r0 = p70.q.H(r3, r0)
            r6 = 1
            if (r0 != 0) goto La2
            e37.d r0 = e37.d.CH
            boolean r0 = p70.q.H(r3, r0)
            r6 = 0
            if (r0 != 0) goto La2
            boolean r0 = r3 instanceof e37.c
            if (r0 == 0) goto La7
            boolean r0 = r9.Z5()
            if (r0 != 0) goto La2
            e37.c r3 = (e37.c) r3
            java.lang.String r2 = r3.getText()
            java.lang.Boolean r3 = r3.B38()
            java.lang.String r1 = ""
            r0 = r9
            r4 = r11
            r0.B93(r1, r2, r3, r4)
        La2:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            return r0
        La7:
            o80.k.X()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.QD(java.lang.String, long, boolean, d98.c68):java.lang.Object");
    }

    public final void QF(List list) {
        RN().Q(list);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    public final boolean QG(ks ksVar) {
        if (ksVar == null) {
            return true;
        }
        ks ksVarS5 = (ks) this.K7.getValue();
        if (ksVarS5 == null) {
            ksVarS5 = S5();
        } else {
            if (!XM()) {
                ksVarS5 = null;
            }
            if (ksVarS5 == null) {
                ksVarS5 = S5();
            }
        }
        return ksVar == ksVarS5;
    }

    public final boolean QH() {
        h2 h2VarS6;
        String string = this.N3.G().CH.toString();
        h6 h6VarTP = TP();
        h6 h6VarD = h6VarTP != null ? h6VarTP.D(string) : null;
        if (h6VarD != null) {
            return (p79.x.D1(h6VarD.B) || n4.br.F(h6VarD.C)) ? false : true;
        }
        if (p79.x.D1(string) || (h2VarS6 = S6()) == null) {
            return false;
        }
        if (!p70.q.H(h2VarS6.B.getText(), string)) {
            h2VarS6 = null;
        }
        return (h2VarS6 == null || n4.br.F(h2VarS6.C)) ? false : true;
    }

    public final void QJ() {
        h9 h9VarV8 = V8();
        if (h9VarV8 != null) {
            QF(h9VarV8.D);
        }
        B81(null);
        this.ND.setValue(null);
    }

    public final void QK(pp ppVar) {
        if (VB() != ppVar) {
            return;
        }
        RN().S(ppVar.G() ? e38.b3.F(B21(ppVar)) : p52.bc_.CF);
        List listW = RN().W();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listW) {
            if (ppVar.D.contains(((bn) obj).B17())) {
                arrayList.add(obj);
            }
        }
        B44(ppVar);
        B83(false);
        ZR(this);
        String strF = ppVar.F();
        if (strF == null) {
            strF = ppVar.B0;
        }
        if (strF != null) {
            Q8(new c68.cj(strF, (byte) 5));
        }
        p90.b9.BF(this.CF, null, 0, new d38.c(arrayList, this, (byte) 7), 3);
    }

    public final void QL() {
        dj9 dj9Var;
        j77.c3.H(this.PC.R(), j77.cd.PERSON_ENDED, j77.cg.CF, 7);
        if (XM() && (dj9Var = this.PN) != null) {
            dj9Var.invoke();
        }
        if (TV()) {
            c9.R(RN(), S0().C, null, null, 6);
        }
        h3 h3VarS8 = S8();
        this.MT = null;
        PQ();
        B71(null);
        this.S0 = null;
        if (h3VarS8 != null) {
            WV(h3VarS8);
        }
    }

    public final pp QM(String str) {
        pp ppVarVB = VB();
        if (ppVarVB == null) {
            return null;
        }
        pn pnVarC = ppVarVB.C();
        if (W3() || !(pnVarC instanceof pk)) {
            return null;
        }
        if (str == null || str.equals(((pk) pnVarC).B)) {
            return ppVarVB;
        }
        return null;
    }

    @NeverInline
    public final e37.bt QN(String str) {
        if (!XS()) {
            return B09(str);
        }
        if (str == null) {
            str = TQ();
        }
        return new e37.bq(str, V4());
    }

    public final void QQ(String str) {
        if (SJ().contains(new g25.v(str))) {
            this.L6.setValue(p52.b2.CW(SJ(), new g25.v(str)));
        }
    }

    public final void QR(String str) {
        hb hbVar = this.M5;
        if (hbVar != null) {
            h7 h7VarB42 = hbVar.B42();
            if (!p70.q.H(h7VarB42 != null ? h7VarB42.Z() : null, str)) {
                hbVar = null;
            }
            if (hbVar != null) {
                this.M5 = hb.B38(hbVar, 47);
            }
        }
    }

    public final boolean QS(j77.dx dxVar) {
        h2 h2VarS6;
        if (!(dxVar instanceof j77.dw) || !((j77.dw) dxVar).NF() || (h2VarS6 = S6()) == null || !h2VarS6.L) {
            return false;
        }
        h2 h2VarS7 = S6();
        return p70.q.H(h2VarS7 != null ? h2VarS7.B : null, Q3());
    }

    public final void QT(hb hbVar, boolean z) {
        j77.c3 c3Var = this.PC;
        g3.w wVar = this.N3;
        if (z) {
            int length = wVar.G().CH.length();
            d98.hc hcVar = new d98.hc(this, (byte) 10);
            boolean z8 = c3Var.X;
            c3Var.X = true;
            try {
                hcVar.invoke();
                c3Var.X = z8;
                int length2 = wVar.G().CH.length() - length;
                Iterator it = c3Var.R().iterator();
                while (it.hasNext()) {
                    ((j77.cj) it.next()).B4(length2, 0);
                }
                this.NK.B();
                this.NL.C();
            } catch (Throwable th) {
                c3Var.X = z8;
                throw th;
            }
        } else if (hbVar.getText().length() > 0 && !p79.x.D1(wVar.G().CH) && W1() == null) {
            this.QD = hbVar.B41();
        }
        c3Var.B7();
        Q0();
        this.KL.B(new m2(hbVar.B41(), hbVar.getText()), true, new e19.c5((Object) this, (Object) hbVar, (byte) 29), null);
    }

    public final void QV() {
        P8();
        PM(3);
        g3.l.D(this.N3);
        this.PC.B(3);
        this.NK.B();
        this.NL.C();
        Q0();
        B71(null);
        B85(null);
        B92(false);
        this.LT = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        if (r9.L(r10) == r3) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object QW(e32.hz r10) {
        /*
            r9 = this;
            java.lang.Object r4 = r10.CG
            byte r0 = r10.CJ
            p51.b2 r7 = p51.b2.B
            h9.cj r5 = r9.LQ
            h9.cj r6 = r9.LR
            p59.b r3 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L1b
            if (r0 == r1) goto L17
            p51.j.F(r4)     // Catch: java.lang.Throwable -> L15
            goto L60
        L15:
            r0 = move-exception
            goto L69
        L17:
            p51.j.F(r4)     // Catch: java.lang.Throwable -> L15
            goto L43
        L1b:
            p51.j.F(r4)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r6.setValue(r0)
            e32.c9 r4 = r9.RN()     // Catch: java.lang.Throwable -> L15
            e32.h0 r0 = r9.S0()     // Catch: java.lang.Throwable -> L15
            java.lang.String r8 = r0.C     // Catch: java.lang.Throwable -> L15
            r10.CJ = r1     // Catch: java.lang.Throwable -> L15
            r4.getClass()     // Catch: java.lang.Throwable -> L15
            c62.bl r0 = new c62.bl     // Catch: java.lang.Throwable -> L15
            r1 = 0
            r2 = 8
            r0.<init>(r4, r8, r1, r2)     // Catch: java.lang.Throwable -> L15
            java.lang.Object r0 = p90.b9.T(r0, r10)     // Catch: java.lang.Throwable -> L15
            if (r0 == r3) goto L41
            r0 = r7
        L41:
            if (r0 == r3) goto L5f
        L43:
            e32.c9 r0 = r9.RN()     // Catch: java.lang.Throwable -> L15
            boolean r0 = r0.V()     // Catch: java.lang.Throwable -> L15
            if (r0 != 0) goto L60
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L15
            r5.setValue(r0)     // Catch: java.lang.Throwable -> L15
            e32.c9 r9 = r9.RN()     // Catch: java.lang.Throwable -> L15
            r0 = 2
            r10.CJ = r0     // Catch: java.lang.Throwable -> L15
            java.lang.Object r10 = r9.L(r10)     // Catch: java.lang.Throwable -> L15
            if (r10 != r3) goto L60
        L5f:
            return r3
        L60:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r5.setValue(r0)
            r6.setValue(r0)
            return r7
        L69:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r5.setValue(r1)
            r6.setValue(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.QW(e32.hz):java.lang.Object");
    }

    public final void QX() {
        h3 h3VarS8 = S8();
        B71(null);
        if (h3VarS8 == null) {
            return;
        }
        this.MT = null;
        WV(h3VarS8);
    }

    public final void QZ(pp ppVar) {
        ppVar.J(new pl(null, 3));
        ArrayList arrayListB21 = B21(ppVar);
        if (!arrayListB21.isEmpty()) {
            int size = arrayListB21.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListB21.get(i);
                i++;
                if (((e38.bq) obj) instanceof e38.bj) {
                    B43(this, ppVar, 6, null, 12);
                    return;
                }
            }
        }
        B43(this, ppVar, 3, RN().BP(ppVar.D).B38(), 8);
    }

    public final void R0(pp ppVar) {
        pn pnVarC = ppVar.C();
        pk pkVar = pnVarC instanceof pk ? (pk) pnVarC : null;
        if (pkVar == null || VB() != ppVar) {
            return;
        }
        this.M5 = null;
        ppVar.J(new pl(pkVar.B, 2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0088, code lost:
    
        if (r3 != r4) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x009a, code lost:
    
        if (r3 == r4) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x009c, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object R1(java.lang.String r35, boolean r36, d98.m1 r37) {
        /*
            r34 = this;
            r6 = r37
            java.lang.Object r3 = r6.CG
            p51.j.F(r3)
            byte r0 = r6.CH
            p51.b2 r33 = p51.b2.B
            r9 = r34
            r2 = 0
            if (r0 == 0) goto L15
            java.lang.Object r7 = r6.CJ
            e37.j r7 = (e37.j) r7
            goto L8a
        L15:
            e37.j r0 = r9.QF
            e37.j r7 = e32.k1.B(r0)
            if (r7 == 0) goto La2
            java.lang.String r0 = r7.N
            if (r0 == 0) goto L22
            r7 = 0
        L22:
            if (r7 == 0) goto La2
            if (r35 == 0) goto La2
            java.lang.String r0 = r34.TQ()
            r5 = r35
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto La2
            r9.QF = r2
            p59.b r4 = p59.b.CF
            e37.bw r8 = r9.KF
            if (r36 == 0) goto L91
            e37.c9 r3 = new e37.c9
            r3.<init>(r5)
            e37.c6 r0 = r9.KZ
            java.lang.Object r0 = r0.K
            e37.c8 r0 = (e37.c8) r0
            java.lang.String r12 = r0.G()
            r10 = r7
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 536868861(0x1ffff7fd, float:1.0840696E-19)
            e37.j r0 = e37.j.B(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            r6.CJ = r7
            r1 = 1
            r6.CH = r1
            r8.getClass()
            e37.bv r1 = new e37.bv
            r5 = 13
            r1.<init>(r8, r6, r5)
            java.lang.Object r3 = r8.B7(r3, r0, r1)
            if (r3 == r4) goto L9c
        L8a:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            goto L9d
        L91:
            r6.CJ = r7
            r0 = 2
            r6.CH = r0
            java.lang.Object r3 = r8.P(r5, r7, r6)
            if (r3 != r4) goto L8a
        L9c:
            return r4
        L9d:
            if (r0 != 0) goto La2
            r9.WW(r7, r2)
        La2:
            return r33
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.R1(java.lang.String, boolean, d98.m1):java.lang.Object");
    }

    public final Object R2(String str, String str2, j2 j2Var) {
        p51.j.F(j2Var.CG);
        boolean z = j2Var.CJ;
        p51.b2 b2Var = p51.b2.B;
        if (z) {
            return b2Var;
        }
        lw lwVar = (lw) this.CJ.L.get(new lz(str, V4()));
        if (lwVar != null) {
            if (!lwVar.K || !p70.q.H(lwVar.C, str2)) {
                lwVar = null;
            }
            if (lwVar != null) {
                q1 q1Var = lwVar.F;
                e37.bp bpVar = new e37.bp(str, V4(), 0);
                String strVG = VG();
                String string = p79.x.FG(lwVar.B).toString();
                String strBD = d72.nw.BD(q1Var);
                boolean zH = p70.q.H(q1Var, pz.CH);
                boolean zH2 = p70.q.H(q1Var, q0.CH);
                boolean z8 = lwVar.D != null;
                boolean z10 = lwVar.H;
                Boolean bool = lwVar.J;
                p52.b9 b9Var = p52.b9.CF;
                e37.j jVar = new e37.j(str, strVG, string, b9Var, b9Var, c84.cd.CG, null, null, strBD, null, null, null, z8, z10, zH, null, bool, false, zH2, false, null, null, null, null, false, false, false, 536157824);
                j2Var.CJ = true;
                e37.bw bwVar = this.KF;
                bwVar.getClass();
                Object objB7 = bwVar.B7(bpVar, jVar, new e37.bv(bwVar, j2Var, (byte) 13));
                p59.b bVar = p59.b.CF;
                if (objB7 == bVar) {
                    return bVar;
                }
            }
        }
        return b2Var;
    }

    public final p51.k R3() {
        ArrayList arrayListWG = WG();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayListWG.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListWG.get(i);
            i++;
            linkedHashSet.add(k32.cp.B(((c84.cq) obj).MB()));
        }
        return new p51.k(linkedHashSet, VF());
    }

    public final boolean R4(String str) {
        return (str != null || XS() || this.CG.K == rs.CH) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a6  */
    public final List R5() {
        Set setDZ;
        Set setDZ2;
        String str;
        String strD6;
        Set setKeySet;
        if (XS() || this.RX.J()) {
            return p52.b9.CF;
        }
        List listSJ = SJ();
        c9 c9VarRN = RN();
        synchronized (c9VarRN.B0) {
            try {
                HashMap map = c9VarRN.Z;
                setDZ = null;
                if (map != null && (setKeySet = map.keySet()) != null) {
                    setDZ = p52.b2.DZ(setKeySet);
                }
                if (setDZ == null) {
                    setDZ = p52.bc_.CF;
                }
                setDZ2 = p52.b2.DZ(c9VarRN.B1);
            } catch (Throwable th) {
                throw th;
            }
        }
        Set set = setDZ;
        Set set2 = setDZ2;
        i5.c cVarBC = ((e38.cm) c9VarRN.B).BC();
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = cVarBC.listIterator(0);
        while (listIterator.hasNext()) {
            e38.bq bqVar = (e38.bq) listIterator.next();
            if (bqVar instanceof e38.bj) {
                e38.bj bjVar = (e38.bj) bqVar;
                if (bjVar.Q6() && bjVar.BN() == null && !set.contains(bqVar.B17())) {
                    Set set3 = set2;
                    String strD7 = bjVar.D6();
                    if (p52.b2.BQ(set3, strD7 != null ? new g25.v(strD7) : null) || (strD6 = bjVar.D6()) == null) {
                        str = null;
                    } else {
                        g25.v vVar = new g25.v(strD6);
                        if (strD6.length() > 2048) {
                            vVar = null;
                        }
                        if (vVar != null) {
                            str = vVar.B;
                        } else {
                            str = null;
                        }
                    }
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
            g25.v vVar2 = str != null ? new g25.v(str) : null;
            if (vVar2 != null) {
                arrayList.add(vVar2);
            }
        }
        return p52.b2.BS(p52.b2.CZ(listSJ, arrayList));
    }

    public final void R6(String str, boolean z) {
        this.MP = false;
        this.MM.setValue(p79.x.FG(str).toString());
        this.MN.setValue(Boolean.valueOf(z));
        B91(true);
        if (XS()) {
            this.M9 = true;
        }
        if (this.MK.B) {
            P8();
        }
        B64(str);
        this.NK.B();
        this.NL.F(str);
        B11(str);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    public final Object R8(String str, boolean z, dq3 dq3Var) throws Throwable {
        p90.c8 c8VarG;
        Object obj = dq3Var.CG;
        boolean z8 = dq3Var.CH;
        h9.cj cjVar = this.L0;
        e37.c6 c6Var = this.KZ;
        if (z8) {
            c8VarG = (p90.c8) dq3Var.CJ;
            try {
                p51.j.F(obj);
                c8VarG.CP();
                this.RS = null;
                String strG = ((e37.c8) c6Var.K).G();
                cjVar.setValue(strG != null ? new k32.dn(strG) : null);
                return p51.b2.B;
            } catch (Throwable th) {
                th = th;
                c8VarG.CP();
                this.RS = null;
                String strG2 = ((e37.c8) c6Var.K).G();
                cjVar.setValue(strG2 != null ? new k32.dn(strG2) : null);
                throw th;
            }
        }
        p51.j.F(obj);
        c8VarG = p90.b9.G();
        try {
            if (!this.RR && !WD() && !XS()) {
                this.RS = c8VarG;
                cg cgVar = new cg(this, (byte) 2);
                dq3Var.CJ = c8VarG;
                dq3Var.CH = true;
                Object objM = c6Var.M(str, z, cgVar, dq3Var);
                p59.b bVar = p59.b.CF;
                if (objM == bVar) {
                    return bVar;
                }
            }
            c8VarG.CP();
            this.RS = null;
            String strG3 = ((e37.c8) c6Var.K).G();
            cjVar.setValue(strG3 != null ? new k32.dn(strG3) : null);
            return p51.b2.B;
        } catch (Throwable th2) {
            th = th2;
            c8VarG.CP();
            this.RS = null;
            String strG4 = ((e37.c8) c6Var.K).G();
            cjVar.setValue(strG4 != null ? new k32.dn(strG4) : null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r6.L(r3, r0, r9) == r4) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object R9(java.lang.String r8, c67.bp r9) {
        /*
            r7 = this;
            java.lang.Object r0 = r9.CG
            p51.j.F(r0)
            byte r5 = r9.CJ
            e37.bw r6 = r7.KF
            p59.b r4 = p59.b.CF
            r1 = 1
            if (r5 == 0) goto L19
            java.lang.Object r3 = r9.CL
            e37.br r3 = (e37.br) r3
            java.lang.Object r8 = r9.CK
            java.lang.String r8 = (java.lang.String) r8
            if (r5 == r1) goto L2f
            goto L44
        L19:
            e37.br r3 = B10(r7)
            e29.w r0 = new e29.w
            r2 = 4
            r0.<init>(r8, r2)
            r9.CK = r8
            r9.CL = r3
            r9.CJ = r1
            java.lang.Object r0 = r6.B(r3, r0, r9)
            if (r0 == r4) goto L43
        L2f:
            e29.w r0 = new e29.w
            r1 = 5
            r0.<init>(r8, r1)
            r1 = 0
            r9.CK = r1
            r9.CL = r1
            r1 = 2
            r9.CJ = r1
            java.lang.Object r0 = r6.L(r3, r0, r9)
            if (r0 != r4) goto L44
        L43:
            return r4
        L44:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.R9(java.lang.String, c67.bp):java.lang.Object");
    }

    public final void RB() {
        k26.b bVarW2 = W2();
        if (bVarW2 == null || !WS(bVarW2)) {
            return;
        }
        this.NZ.setValue(null);
        String strTQ = TQ();
        e59.h hVar = this.KG.B;
        if (hVar != null) {
            hVar.BT(hVar.V, strTQ, false, false);
        }
    }

    public final void RC(String str, String str2) {
        if (p79.x.D1(str) || d98.fq.B3(str2, d55.fc.L(this.N3.G().CH))) {
            return;
        }
        Q0();
    }

    public final boolean RD() {
        return ((Boolean) this.R8.getValue()).booleanValue();
    }

    public final boolean RF() {
        return (XH() || XQ() || Z8() || RQ()) ? false : true;
    }

    public final boolean RG() {
        return S5().BG();
    }

    public final boolean RH() {
        return XD() || this.NF > 0 || this.NB.N() > 0 || X3() || this.RJ.N() > 0 || V7() != null || V8() != null;
    }

    public final gx RJ() {
        return (gx) this.MB.getValue();
    }

    public final String RK() {
        k32.d5 d5Var = (k32.d5) this.MR.getValue();
        if (d5Var != null) {
            return d5Var.B;
        }
        return null;
    }

    public final boolean RL() {
        return d74.bm.BW(RN().B);
    }

    public final String RM() {
        h70.z zVar = this.RN;
        if (zVar == null) {
            return null;
        }
        h70.r rVar = zVar.C;
        g66.bg bgVar = this.CK;
        if (!p70.q.H(rVar, new h70.r(bgVar.D, bgVar.F))) {
            zVar = null;
        }
        if (zVar != null) {
            return zVar.B;
        }
        return null;
    }

    public final c9 RN() {
        return this.KL.G.B;
    }

    public final boolean RP() {
        return (!Z5() || Z8() || SF() == null || Z3() || W8() || W3() || VB() != null) ? false : true;
    }

    public final boolean RQ() {
        return !W3() && S5().BH() && VB() == null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    public final Boolean RR() {
        boolean z;
        if (!SR()) {
            return null;
        }
        if (!SW() && !RN().Z() && SJ().isEmpty()) {
            z = X4();
        }
        return Boolean.valueOf(z);
    }

    public final boolean RS() {
        return ((Boolean) this.S3.getValue()).booleanValue();
    }

    public final m7 RT() {
        m7 m7VarW1 = W1();
        if (m7VarW1 == null || m7VarW1.D) {
            return null;
        }
        return m7VarW1;
    }

    public final boolean RV() {
        return ((Boolean) this.R7.getValue()).booleanValue();
    }

    public final boolean RW() throws Exception {
        Boolean boolValueOf;
        if (S9() != null && !XS() && !SR() && !Z0() && p79.x.D1(this.N3.G().CH) && !T4() && VB() == null) {
            try {
                boolValueOf = Boolean.valueOf(this.KH.K(B97()));
            } catch (Exception e) {
                if (e instanceof CancellationException) {
                    throw e;
                }
                SilentException silentException = new SilentException("sign-out text: asking whether text is kept failed: ".concat(i3.b.B4(e)));
                boolValueOf = null;
                SilentException.B(silentException, null, null, 7);
            }
            if (p70.q.H(boolValueOf, Boolean.FALSE)) {
                return true;
            }
        }
        return false;
    }

    public final boolean RX() {
        return ((Boolean) this.R9.getValue()).booleanValue();
    }

    public final boolean RZ() {
        return (((Boolean) this.PZ.getValue()).booleanValue() || !p70.q.H(XT(), Boolean.TRUE) || ((h5) this.R0.getValue()) != null || WD() || Z0() || Z8() || XF() || ZB()) ? false : true;
    }

    public final h0 S0() {
        return (h0) this.L7.getValue();
    }

    public final String S1() {
        k32.bp bpVar = new k32.bp(TQ());
        if (S9() != null || S5().CM()) {
            bpVar = null;
        }
        if (bpVar != null) {
            return bpVar.B;
        }
        return null;
    }

    public final boolean S2() {
        return ZD() || WJ();
    }

    public final String S3() {
        hm hmVarVV = VV();
        if (hmVarVV == null) {
            return null;
        }
        if (!B95(hmVarVV)) {
            hmVarVV = null;
        }
        if (hmVarVV != null) {
            return X9(hmVarVV);
        }
        return null;
    }

    public final String S4() {
        hm hmVarVV = VV();
        if (hmVarVV == null) {
            return null;
        }
        if (this.PC.X() || hmVarVV.B() != hf.CF || !BB4(hmVarVV)) {
            hmVarVV = null;
        }
        if (hmVarVV != null) {
            return X9(hmVarVV);
        }
        return null;
    }

    public final ks S5() {
        return this.CG.B().B;
    }

    public final h2 S6() {
        return (h2) this.NW.getValue();
    }

    public final h3 S7() {
        if (W1() != null) {
            return S8();
        }
        h3 h3Var = this.MT;
        if (h3Var == null || h3Var.G() == null || !XG()) {
            return null;
        }
        return h3Var;
    }

    public final h3 S8() {
        h3 h3Var = this.MT;
        if (h3Var == null || !p70.q.H(h3Var.D(), W1())) {
            return null;
        }
        return h3Var;
    }

    public final String S9() {
        String strV1 = S0().B;
        if (strV1 == null && (strV1 = V1()) == null) {
            k32.bp bpVar = new k32.bp(TQ());
            if (!XS()) {
                bpVar = null;
            }
            strV1 = null;
            if (bpVar != null) {
                return bpVar.B;
            }
        }
        return strV1;
    }

    public final String SB() {
        String string = this.N3.G().CH.toString();
        if (SR() && Z6() && RF() && !XM()) {
            return string;
        }
        return null;
    }

    public final Long SC() {
        e37.bp bpVarB68 = B68(S9());
        if (bpVarB68 == null) {
            return null;
        }
        e37.bb bbVar = this.KF.B;
        return Long.valueOf(bbVar != null ? bbVar.D(bpVarB68) : 0L);
    }

    public final boolean SD() {
        String str = this.Q9;
        if (str == null) {
            return false;
        }
        e37.j jVar = this.KT;
        String str2 = jVar != null ? jVar.N : null;
        if (!(str2 != null ? str.equals(str2) : false)) {
            return false;
        }
        String strSF = SF();
        return !(strSF != null ? str.equals(strSF) : false);
    }

    public final String SF() {
        k32.d5 d5Var = (k32.d5) this.M3.getValue();
        if (d5Var != null) {
            return d5Var.B;
        }
        return null;
    }

    public final boolean SG() {
        String strSF = SF();
        return strSF != null && S5().CX(strSF);
    }

    public final boolean SH() {
        String strSF = SF();
        return strSF != null && S5().C1(strSF);
    }

    public final List SJ() {
        return (List) this.L6.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    public final String SK() {
        String strV0 = V0();
        if (strV0 == null) {
            return null;
        }
        k32.d5 d5Var = new k32.d5(strV0);
        String str = d5Var.B;
        if (!VM() || Z8() || this.KL.C() || this.RQ) {
            d5Var = null;
        } else {
            String str2 = this.QD;
            if ((str2 != null ? str2.equals(str) : false) || ((!Z5() && (XQ() || this.KZ.T())) || d98.fq.F(str, VW()) != hp.CG)) {
                d5Var = null;
            }
        }
        if (d5Var != null) {
            return d5Var.B;
        }
        return null;
    }

    public final boolean SL() {
        return (VD() == null || p70.q.H(VD(), q0.CH) || WM() || (SS() && PN(this, null, 3) != null)) && (VV() == null || T2()) && VB() == null && !this.RX.J();
    }

    public final boolean SM() {
        ArrayList arrayListBF = ((e38.cm) RN().B).BF();
        if (!arrayListBF.isEmpty()) {
            int size = arrayListBF.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListBF.get(i);
                i++;
                e38.bq bqVar = (e38.bq) obj;
                if ((bqVar instanceof e38.bj) && !((e38.bj) bqVar).T3()) {
                    return false;
                }
            }
        }
        return RJ() == null && !this.RX.J();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    public final h70.d SN() {
        h70.f fVar = this.K5;
        if (fVar == null) {
            return null;
        }
        String strTQ = TQ();
        g74.b0 b0VarVJ = VJ();
        Object value = fVar.B.B.getValue();
        if (value != null) {
            h70.d dVar = (h70.d) value;
            if (!dVar.C.equals(strTQ) || !g74.q.C(b0VarVJ, dVar.D)) {
                value = null;
            }
        } else {
            value = null;
        }
        return (h70.d) value;
    }

    public final boolean SP() {
        return S5().CP();
    }

    public final boolean SQ() {
        return (TP() == null && WQ() == null) ? false : true;
    }

    @NeverInline
    public final boolean SR() {
        return ((Boolean) this.L9.getValue()).booleanValue();
    }

    public final boolean SS() {
        return this.CG.B && S5().B0() == null && S5().H() != c70.m2.UNSPECIFIED;
    }

    public final boolean ST() {
        return ((Boolean) this.LC.getValue()).booleanValue();
    }

    public final boolean SV() {
        pp ppVarVB = VB();
        return ppVarVB != null && ((ppVarVB.C() instanceof pk) ^ true);
    }

    public final boolean SW() {
        return ((Boolean) this.Q0.getValue()).booleanValue();
    }

    public final boolean SX() {
        CharSequence charSequence = this.N3.G().CH;
        return (p79.x.D1(charSequence) || p79.b5.BP(charSequence, (String) this.Q1.getValue())) ? false : true;
    }

    public final j77.c0 SZ() {
        return (j77.c0) this.PK.getValue();
    }

    public final boolean T0() {
        e37.j jVar;
        p51.k kVar = this.S0;
        if (kVar != null) {
            if (!p70.q.H(kVar.CF, W1())) {
                kVar = null;
            }
            if (kVar != null && (jVar = (e37.j) kVar.CG) != null) {
                if (this.KL.C()) {
                    return !Q7(jVar.D);
                }
                return !Q6(jVar);
            }
        }
        return W1() != null;
    }

    public final boolean T1() {
        m7 m7VarW1 = W1();
        if (m7VarW1 != null && m7VarW1.D) {
            return false;
        }
        pp ppVarVB = VB();
        Set set = ppVarVB != null ? ppVarVB.D : null;
        if (set == null) {
            set = p52.bc_.CF;
        }
        h3 h3VarS8 = S8();
        e37.j jVarH = null;
        if (h3VarS8 != null) {
            if (!h3VarS8.B()) {
                h3VarS8 = null;
            }
            if (h3VarS8 != null) {
                jVarH = h3VarS8.H();
            }
        }
        if (!XD()) {
            ArrayList arrayListBF = ((e38.cm) RN().B).BF();
            if (arrayListBF.isEmpty()) {
                return false;
            }
            int size = arrayListBF.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListBF.get(i);
                i++;
                e38.bq bqVar = (e38.bq) obj;
                if (!set.contains(bqVar.B17())) {
                    if (bqVar instanceof e38.bj) {
                        e38.bj bjVar = (e38.bj) bqVar;
                        if (bjVar.BN() == null || d75.j.B5(bjVar)) {
                        }
                    } else {
                        if (!(bqVar instanceof e38.bk) && !(bqVar instanceof e38.b7)) {
                            o80.k.X();
                            return false;
                        }
                        e37.j jVar = (e37.j) this.KS.getValue();
                        if (jVar == null || !ZX(jVar, bqVar)) {
                            if (jVarH == null || !ZX(jVarH, bqVar)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean T2() {
        hm hmVarVV;
        if (!SS() || (hmVarVV = VV()) == null) {
            return false;
        }
        hl hlVar = hmVarVV.C;
        if (!hlVar.equals(hj.CH) && (!(hlVar instanceof hh) || hmVarVV.C() != null)) {
            return false;
        }
        String str = hmVarVV.B.N;
        return (str != null ? (hp) VW().invoke(new k32.d5(str)) : null) == hp.CF;
    }

    public final boolean T3() {
        e37.j jVar;
        p51.k kVar = this.S0;
        if (kVar == null) {
            return false;
        }
        if (kVar.CF != W1()) {
            kVar = null;
        }
        return (kVar == null || (jVar = (e37.j) kVar.CG) == null || Z8() || XD() || this.NF != 0 || XM() || this.PC.X() || !Q6(jVar)) ? false : true;
    }

    public final boolean T4() {
        return RN().X();
    }

    public final boolean T5() {
        e37.j jVar;
        hm hmVarVV = VV();
        String str = null;
        if (hmVarVV != null) {
            if (!B95(hmVarVV)) {
                hmVarVV = null;
            }
            if (hmVarVV != null && (jVar = hmVarVV.B) != null) {
                str = jVar.N;
            }
        }
        return str != null;
    }

    public final boolean T6() {
        d54.n9 n9Var = this.NL;
        if (!p70.q.H(n9Var.D(), Boolean.TRUE) || ((Boolean) n9Var.C.getValue()).booleanValue() || VD() != null || this.NK.C() || WB() != null || W1() != null || T5() || XM()) {
            return false;
        }
        ArrayList arrayListC = e38.b3.C(RN().W());
        if (arrayListC.isEmpty()) {
            return true;
        }
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            if (((e38.bq) obj) instanceof e38.b7) {
                return false;
            }
        }
        return true;
    }

    public final boolean T7() {
        return SW() || XM() || this.PC.X() || RH();
    }

    public final boolean T8() {
        return ((Boolean) this.LD.getValue()).booleanValue();
    }

    public final boolean T9() {
        if (SW()) {
            return WB() == null || !((Boolean) this.MN.getValue()).booleanValue() || RN().X() || XM();
        }
        return false;
    }

    public final boolean TB() {
        hm hmVarVV = VV();
        if (hmVarVV == null || hmVarVV.C() == null || !BB4(hmVarVV)) {
            return false;
        }
        if (hmVarVV.B() != hf.CF) {
            return !((Boolean) this.LW.getValue()).booleanValue() && B67(hmVarVV);
        }
        return true;
    }

    public final boolean TC() {
        return S5().C4() && !XQ();
    }

    public final boolean TD() {
        j75.m mVarB;
        if (XS()) {
            return this.P1 || (mVarB = this.K2.B()) == null || !mVarB.B38();
        }
        return false;
    }

    public final String TF() {
        return (String) this.MM.getValue();
    }

    public final List TG() {
        return (List) this.R3.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0014  */
    public final c84.cd TH() {
        c84.cd cdVar;
        lb lbVar = this.NK;
        boolean zC = lbVar.C();
        c84.cd cdVar2 = c84.cd.JZ;
        if (zC && S5().BN()) {
            cdVar = cdVar2;
        } else if (WN() && !p70.q.H(this.NL.D(), Boolean.TRUE)) {
            cdVar = c84.cd.CM;
        } else if (lbVar.C() || VT()) {
            cdVar = cdVar2;
        } else {
            cdVar = (c84.cd) this.NJ.getValue();
        }
        return (cdVar == cdVar2 && WM()) ? c84.cd.K0 : cdVar;
    }

    public final boolean TJ() {
        return (Z3() || XF() || !VR()) ? false : true;
    }

    public final boolean TK() {
        return (XS() || XJ() || !TL()) ? false : true;
    }

    public final boolean TL() throws Exception {
        h2 h2VarS6;
        Boolean boolValueOf;
        if (!this.RX.J() && (((h2VarS6 = S6()) == null || !((Boolean) h2VarS6.K.getValue()).booleanValue()) && !((Boolean) this.PZ.getValue()).booleanValue() && !this.KZ.T() && !QH())) {
            try {
                boolValueOf = Boolean.valueOf(this.KH.B());
            } catch (Exception e) {
                if (e instanceof CancellationException) {
                    throw e;
                }
                SilentException silentException = new SilentException("sign-out text: reading the sign-out state failed: ".concat(i3.b.B4(e)));
                boolValueOf = null;
                SilentException.B(silentException, null, null, 7);
            }
            if (!p70.q.H(boolValueOf, Boolean.TRUE)) {
                return true;
            }
        }
        return false;
    }

    public final boolean TM() {
        g21.k kVar = this.JZ.B;
        k2.C.getClass();
        return g21.p.N(kVar, k2.BC()) && ((Boolean) this.L4.getValue()).booleanValue() && this.KZ.B1(rs.CH) && this.KG.C();
    }

    public final String TN() {
        gx gxVarRJ = RJ();
        gw gwVar = gxVarRJ instanceof gw ? (gw) gxVarRJ : null;
        if (gwVar != null) {
            return gwVar.B38();
        }
        return null;
    }

    public final h6 TP() {
        return (h6) this.NQ.getValue();
    }

    public final String TQ() {
        return S5().S();
    }

    public final mr TR() {
        mr mnVar;
        if (XG() || S5().BK() != null) {
            mnVar = mq.CH;
        } else if (TM()) {
            mnVar = mp.CH;
        } else {
            e38.h0 h0VarWF = WF();
            mnVar = null;
            if (h0VarWF != null) {
                mnVar = new mn(h0VarWF);
            }
        }
        if (mnVar == null || !S5().CP() || XS() || XJ() || WK()) {
            return null;
        }
        return mnVar;
    }

    public final boolean TS() {
        g21.k kVar = this.JZ.B;
        k2.C.getClass();
        return g21.p.N(kVar, k2.BF()) || S5().D1();
    }

    public final boolean TT() {
        return XS() || S5().CG();
    }

    public final boolean TV() {
        boolean z;
        if (W1() == null || Z8() || VB() != null || this.KL.C()) {
            return false;
        }
        m1 m1Var = this.KL;
        synchronized (m1Var.B.C) {
            z = m1Var.G.H;
        }
        return (z || S0().B == null || Z0() || Z5()) ? false : true;
    }

    public final boolean TW() {
        if (SR() || this.KF.B == null) {
            return false;
        }
        g21.k kVar = this.JZ.B;
        k2.C.getClass();
        return g21.p.N(kVar, k2.B2());
    }

    public final CharSequence TX() {
        return (CharSequence) this.N5.getValue();
    }

    public final boolean TZ() {
        Long l = this.M1;
        if (l == null) {
            return false;
        }
        long jLongValue = l.longValue();
        Long lSC = SC();
        return lSC != null && jLongValue == lSC.longValue();
    }

    public final String V0() {
        k32.d5 d5Var = (k32.d5) this.MD.getValue();
        if (d5Var != null) {
            return d5Var.B;
        }
        return null;
    }

    public final String V1() {
        k32.bp bpVar = new k32.bp(TQ());
        if (this.CG.K != rs.CG) {
            bpVar = null;
        }
        if (bpVar != null) {
            return bpVar.B;
        }
        return null;
    }

    public final Set V2() {
        ArrayList arrayListQ4 = Q4();
        return arrayListQ4 != null ? e38.b3.F(arrayListQ4) : p52.b2.DZ(RN().B2());
    }

    public final String V3() {
        k32.bp bpVar = new k32.bp(TQ());
        rs rsVar = this.CG.K;
        rsVar.getClass();
        if (rsVar == rs.CF) {
            bpVar = null;
        }
        if (bpVar != null) {
            return bpVar.B;
        }
        return null;
    }

    public final k26.s V4() {
        return S5().B();
    }

    public final boolean V5() {
        g21.k kVar = this.JZ.B;
        k2.C.getClass();
        return g21.p.N(kVar, k2.J());
    }

    public final pp V6() {
        pp ppVarVB = VB();
        if (ppVarVB == null || ppVarVB.G()) {
            return null;
        }
        return ppVarVB;
    }

    public final h8 V7() {
        return (h8) this.ND.getValue();
    }

    public final h9 V8() {
        return (h9) this.NC.getValue();
    }

    public final h70.b2 V9() {
        return (h70.b2) this.CM.N(VJ());
    }

    public final pp VB() {
        return (pp) this.KR.getValue();
    }

    public final boolean VC() {
        int iX = d2.fn.X(((e38.cm) RN().B).D3(S0().C).B39());
        return (iX == 0 || iX == 1 || iX == 4) ? false : true;
    }

    public final q1 VD() {
        return (q1) this.N6.getValue();
    }

    public final ArrayList VF() {
        ArrayList arrayListQ4 = Q4();
        return arrayListQ4 != null ? e38.b3.B(arrayListQ4) : e38.b3.B(((e38.cm) RN().B).BF());
    }

    public final String VG() {
        return S5().C2();
    }

    public final g66.b7 VH() {
        c78.ds dsVarG = this.CK.G();
        g66.b2 b2Var = this.CL;
        return g66.b3.D(dsVarG, b2Var.D(), b2Var.B());
    }

    public final g74.b0 VJ() {
        return this.CG.B().C;
    }

    public final boolean VK() {
        if ((RQ() || RP()) && !W4()) {
            return true;
        }
        return Z0() && SR();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    public final boolean VL() {
        boolean zEquals;
        boolean zEquals2;
        if (SF() == null || Z8() || !XG() || !SS()) {
            return false;
        }
        e37.j jVar = (e37.j) this.KS.getValue();
        String str = jVar != null ? jVar.N : null;
        String strSF = SF();
        if (str == null) {
            zEquals = true;
            if (strSF != null) {
                zEquals = false;
            }
        } else if (strSF != null) {
            zEquals = str.equals(strSF);
        } else {
            zEquals = false;
        }
        if (!zEquals) {
            return false;
        }
        String str2 = this.QD;
        String strSF2 = SF();
        if (str2 == null) {
            zEquals2 = true;
            if (strSF2 != null) {
                zEquals2 = false;
            }
        } else if (strSF2 != null) {
            zEquals2 = str2.equals(strSF2);
        } else {
            zEquals2 = false;
        }
        if (zEquals2) {
            return false;
        }
        if (!W3()) {
            if (XF()) {
                return true;
            }
            if (Z5() && !Z3()) {
                return true;
            }
        }
        return W8() && Z5() && !this.M4 && !SH();
    }

    public final boolean VM() {
        if (SS() && W3() && this.CG.J && !XS()) {
            return this.KB || ((Boolean) this.K9.getValue()).booleanValue();
        }
        return false;
    }

    public final boolean VN() {
        if (!XP()) {
            return false;
        }
        g21.k kVar = this.JZ.B;
        k2.C.getClass();
        if (!g21.p.N(kVar, k2.B5()) || !TK() || TT()) {
            return false;
        }
        String strTQ = TQ();
        e59.h hVar = this.KG.B;
        if (hVar != null ? hVar.B1(strTQ) : false) {
            return false;
        }
        if (VV() != null) {
            return S5().B7() && T2();
        }
        return true;
    }

    public final boolean VP() {
        return ((Boolean) this.QS.getValue()).booleanValue();
    }

    public final boolean VQ() {
        return ((Boolean) this.QW.getValue()).booleanValue();
    }

    public final boolean VR() {
        return ((Boolean) this.QV.getValue()).booleanValue();
    }

    public final boolean VS() {
        return ((Boolean) this.QQ.getValue()).booleanValue();
    }

    public final boolean VT() {
        String strWB;
        if (VD() == null || p70.q.H(this.NL.D(), Boolean.TRUE) || !TS()) {
            return false;
        }
        return (p70.q.H(VD(), pz.CH) && (strWB = WB()) != null && ((h70.c) this.CN).B(strWB)) ? false : true;
    }

    public final hm VV() {
        return (hm) this.LV.getValue();
    }

    public final p69.g VW() {
        return this.CG.G ? new fd(S5(), (byte) 3) : this.RH;
    }

    public final r1 VX() {
        r1 r1Var = (r1) this.NL.D.getValue();
        if (r1Var != null && r1Var.B.contentEquals(this.N3.G().CH) && W1() == null && TG().isEmpty() && !S5().V() && S5().B2()) {
            return r1Var;
        }
        return null;
    }

    public final String VZ() {
        return (String) this.NH.getValue();
    }

    public final boolean W0() {
        return ((Boolean) this.PF.getValue()).booleanValue();
    }

    @NeverInline
    public final m7 W1() {
        return (m7) this.MQ.getValue();
    }

    public final k26.b W2() {
        return (k26.b) this.NZ.getValue();
    }

    public final boolean W3() {
        return S5().DC();
    }

    public final boolean W4() {
        return S5().BC() && ((Boolean) this.LN.getValue()).booleanValue() && !((Boolean) this.LP.getValue()).booleanValue();
    }

    public final String W5() {
        return (String) this.L2.getValue();
    }

    public final boolean W6() {
        return (this.NK.C() || VT()) ? false : true;
    }

    public final boolean W7() {
        return S5().B5();
    }

    public final boolean W8() {
        return ((Boolean) this.M2.getValue()).booleanValue();
    }

    public final h7 W9() {
        q1 q1VarVD = VD();
        px pxVar = q1VarVD instanceof px ? (px) q1VarVD : null;
        if (pxVar == null) {
            return null;
        }
        if (this.N8) {
            pxVar = null;
        }
        if (pxVar != null) {
            return new h7(pxVar.B, this.N9);
        }
        return null;
    }

    public final String WB() {
        String strTF = TF();
        if (strTF == null || !X7()) {
            return null;
        }
        return strTF;
    }

    public final Set WC() {
        return (Set) this.QM.getValue();
    }

    public final boolean WD() {
        return ((Boolean) this.M8.getValue()).booleanValue();
    }

    public final e38.h0 WF() {
        k32.dn dnVar = (k32.dn) this.L0.getValue();
        e38.h0 h0Var = new e38.h0(dnVar != null ? dnVar.B : null);
        g21.k kVar = this.JZ.B;
        k2.C.getClass();
        if (g21.p.N(kVar, k2.BC()) && ((Boolean) this.L4.getValue()).booleanValue() && this.KZ.B1(rs.CF)) {
            return h0Var;
        }
        return null;
    }

    public final ArrayList WG() {
        ArrayList arrayListQ4 = Q4();
        return arrayListQ4 != null ? e38.b3.J(arrayListQ4) : e38.b3.J(((e38.cm) RN().B).BF());
    }

    public final int WH() {
        ArrayList arrayListBF = ((e38.cm) RN().B).BF();
        if (arrayListBF.isEmpty()) {
            return 0;
        }
        int size = arrayListBF.size();
        int i = 0;
        int i24 = 0;
        while (i24 < size) {
            Object obj = arrayListBF.get(i24);
            i24++;
            e38.bq bqVar = (e38.bq) obj;
            if ((bqVar instanceof e38.bj) && ((e38.bj) bqVar).T3() && (i = i + 1) < 0) {
                p52.v.B2();
                throw null;
            }
        }
        return i;
    }

    @NeverInline
    public final boolean WJ() {
        return ((Boolean) this.LG.getValue()).booleanValue();
    }

    public final boolean WK() {
        if (W5() == null) {
            return false;
        }
        g21.k kVar = this.JZ.B;
        k2.C.getClass();
        if (g21.p.N(kVar, k2.BC())) {
            return ((Boolean) this.L3.getValue()).booleanValue() || p70.q.H(W5(), this.N3.G().CH.toString()) || this.RX.G();
        }
        return false;
    }

    public final boolean WL() {
        if (((Boolean) this.QT.getValue()).booleanValue() && SP() && VR()) {
            return TX().length() > 0 || RN().B0() || TC();
        }
        return false;
    }

    public final boolean WM() {
        return p70.q.H(VD(), pz.CH) && S5().B0() == sm.CODE;
    }

    public final boolean WN() {
        q1 q1VarVD = VD();
        if ((q1VarVD instanceof px) || p70.q.H(q1VarVD, q0.CH)) {
            return true;
        }
        if (p70.q.H(q1VarVD, pz.CH) || q1VarVD == null) {
            return false;
        }
        o80.k.X();
        return false;
    }

    public final boolean WP() {
        return this.KL.C();
    }

    public final j77.ff WQ() {
        return (j77.ff) this.NN.getValue();
    }

    public final boolean WR() {
        if (!XS() || !this.CG.J) {
            return false;
        }
        g21.k kVar = this.JZ.B;
        k2.C.getClass();
        return g21.p.N(kVar, k2.T());
    }

    public final h3 WT(String str) {
        h3 h3Var = this.MT;
        if (h3Var != null) {
            e37.j jVarG = h3Var.G();
            String str2 = jVarG != null ? jVarG.N : null;
            if (!(str2 != null ? str2.equals(str) : false) || (SS() && XQ())) {
                h3Var = null;
            }
            if (h3Var != null) {
                this.MT = null;
                WV(h3Var);
                return h3Var;
            }
        }
        return null;
    }

    public final void WV(h3 h3Var) {
        if (h3Var.C() != null && B68(S9()) != null) {
            this.MK.K(h3Var.C().D);
        }
        if (!Z8()) {
            B25(h3Var);
            return;
        }
        this.MW++;
        p90.b9.BF(this.CF, this.KK, 0, new j8(this, h3Var, (byte) 1), 2);
    }

    public final void WW(e37.j jVar, String str) {
        this.QF = jVar;
        if (k1.F(jVar) != null) {
            this.KB = true;
        }
        p90.b9.BF(this.CF, this.KK, 0, new d38.g4(this, jVar, str, (byte) 21), 2);
    }

    public final void WX(ks ksVar, boolean z) {
        Object obj;
        nb nbVar = this.CG;
        ArrayList arrayList = nbVar.C;
        int size = arrayList.size();
        int i = 0;
        do {
            obj = null;
            if (i >= size) {
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (((n9) obj).B != ksVar);
        n9 n9Var = (n9) obj;
        if (n9Var != null) {
            if (!z) {
                g74.b0 b0Var = n9Var.C;
                g74.b1 b1Var = b0Var != null ? new g74.b1(b0Var.B) : null;
                g74.b0 b0Var2 = nbVar.B().C;
                if (!p70.q.H(b1Var, b0Var2 != null ? new g74.b1(b0Var2.B) : null)) {
                    return;
                }
            }
            arrayList.remove(n9Var);
            arrayList.add(n9Var);
            nbVar.F.setValue(n9Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x026b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00db  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:86:0x01be  */
    /* JADX WARN: Code duplicated, block: B:92:0x0215 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0160, code lost:
    
        if (r6 != r13) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0177, code lost:
    
        if (r6 != null) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0213, code lost:
    
        if (r6 == r13) goto L92;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object WZ(boolean r41, p69.b r42, e32.j9 r43) {
        /*
            Method dump skipped, instruction units count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.WZ(boolean, p69.b, e32.j9):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
    
        if (WZ(r5, r6, new e32.j9(r4, r7, 0)) == r3) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object X0(boolean r5, p69.b r6, e32.jb r7) {
        /*
            r4 = this;
            java.lang.Object r0 = r7.CH
            p51.j.F(r0)
            byte r0 = r7.CJ
            p59.b r3 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L15
            boolean r5 = r7.CG
            java.lang.Object r6 = r7.CK
            p69.b r6 = (p69.b) r6
            if (r0 == r1) goto L2c
            goto L40
        L15:
            r4.RR = r1
            j77.c3 r0 = r4.PC
            r0.S()
            p90.c8 r0 = r4.RS
            if (r0 == 0) goto L2c
            r7.CK = r6
            r7.CG = r5
            r7.CJ = r1
            java.lang.Object r0 = r0.C6(r7)
            if (r0 == r3) goto L3f
        L2c:
            r2 = 0
            r7.CK = r2
            r7.CG = r5
            r0 = 2
            r7.CJ = r0
            e32.j9 r0 = new e32.j9
            r0.<init>(r4, r7, r2)
            java.lang.Object r0 = r4.WZ(r5, r6, r0)
            if (r0 != r3) goto L40
        L3f:
            return r3
        L40:
            r4.RQ = r1
            e37.c6 r4 = r4.KZ
            r4.BF()
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.X0(boolean, p69.b, e32.jb):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0069  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005e, code lost:
    
        if (r3 == r4) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object X1(java.lang.String r8, d98.m1 r9) {
        /*
            r7 = this;
            java.lang.Object r3 = r9.CG
            p51.j.F(r3)
            byte r0 = r9.CH
            p59.b r4 = p59.b.CF
            r2 = 1
            r5 = 2
            r6 = 3
            if (r0 == 0) goto L17
            java.lang.Object r8 = r9.CJ
            java.lang.String r8 = (java.lang.String) r8
            if (r0 == r2) goto L29
            if (r0 == r5) goto L38
            goto L61
        L17:
            d98.lv r0 = new d98.lv
            r1 = 6
            r0.<init>(r1)
            r9.CJ = r8
            r9.CH = r2
            p93.d1 r1 = r7.MH
            java.lang.Object r0 = p93.v.B7(r1, r0, r9)
            if (r0 == r4) goto L60
        L29:
            r9.CJ = r8
            r9.CH = r5
            e32.hz r0 = new e32.hz
            r0.<init>(r7, r9, r6)
            java.lang.Object r0 = r7.B15(r0)
            if (r0 == r4) goto L60
        L38:
            r0 = 0
            e37.j r3 = PN(r7, r0, r6)
            if (r3 == 0) goto L63
            e37.bq r5 = new e37.bq
            k26.s r0 = r7.V4()
            r5.<init>(r8, r0)
            r9.CJ = r8
            r9.CH = r6
            int r0 = e37.bw.C
            e37.bw r0 = r7.KF
            r0.getClass()
            e37.bv r1 = new e37.bv
            r6 = 11
            r1.<init>(r0, r9, r6)
            java.lang.Object r3 = r0.B5(r5, r3, r2, r1)
            if (r3 != r4) goto L61
        L60:
            return r4
        L61:
            e37.bm r3 = (e37.bm) r3
        L63:
            e37.cc r0 = r7.KG
            e59.h r0 = r0.B
            if (r0 == 0) goto L6e
            e59.f r1 = e59.f.B
            r0.BL(r1, r8, r2)
        L6e:
            r7.RP = r8
            e32.m1 r7 = r7.KL
            r7.D(r8)
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.k0.X1(java.lang.String, d98.m1):java.lang.Object");
    }

    public final Object X2(String str, j2 j2Var) {
        e37.j jVarPN;
        e37.j jVarC6;
        e37.j jVarC8;
        p51.j.F(j2Var.CG);
        boolean z = j2Var.CJ;
        p51.b2 b2Var = p51.b2.B;
        if (!z && (jVarPN = PN(this, V6(), 2)) != null && (jVarC6 = d72.rt.C6(jVarPN, jVarPN, null)) != null && (jVarC8 = d72.rt.C8(jVarC6)) != null) {
            e37.bp bpVar = new e37.bp(str, V4(), 0);
            e37.j jVarB = e37.j.B(jVarC8, str, null, null, null, null, null, null, p52.b9.CF, null, null, false, false, false, null, null, false, false, null, null, false, null, 536870396);
            j2Var.CJ = true;
            int i = e37.bw.C;
            e37.bw bwVar = this.KF;
            bwVar.getClass();
            Object objB5 = bwVar.B5(bpVar, jVarB, true, new e37.bv(bwVar, j2Var, (byte) 11));
            p59.b bVar = p59.b.CF;
            if (objB5 == bVar) {
                return bVar;
            }
        }
        return b2Var;
    }

    public final boolean X3() {
        c9 c9VarRN = RN();
        return c9VarRN.C.Q(VJ(), this.RK, true);
    }

    public final boolean X4() {
        c9 c9VarRN = RN();
        return c9VarRN.C.Q(VJ(), this.RK, S5().BZ());
    }

    public final Object X5(int i, p69.b bVar, dq3 dq3Var) {
        h1 h1VarB38;
        Object objB7 = dq3Var.CG;
        try {
            if (dq3Var.CH) {
                h1VarB38 = (h1) dq3Var.CJ;
                p51.j.F(objB7);
            } else {
                p51.j.F(objB7);
                h1 h1VarQ3 = Q3();
                byte b = 5;
                h1VarB38 = h1.B38(h1VarQ3, null, h1VarQ3.B39() + i, 5);
                bVar.invoke();
                if (!BC2(false) || !BC9(null)) {
                    return Boolean.FALSE;
                }
                d54.d1 d1VarF = g10.b.F(new d98.hc(this, b));
                j jVar = new j((byte) 18);
                dq3Var.CJ = h1VarB38;
                dq3Var.CH = true;
                objB7 = p93.v.B7(d1VarF, jVar, dq3Var);
                p59.b bVar2 = p59.b.CF;
                if (objB7 == bVar2) {
                    return bVar2;
                }
            }
            ((Boolean) objB7).getClass();
            B33(false);
            return Boolean.valueOf(Q3().equals(h1VarB38));
        } catch (Throwable th) {
            B33(false);
            throw th;
        }
    }

    public final boolean X6() {
        return this.N3.G().CH.length() == 0 && TG().isEmpty() && !X3();
    }

    public final boolean X7() {
        return TF() != null && p70.q.H(p79.x.FG(BC6()).toString(), TF()) && WG().isEmpty() && VF().isEmpty();
    }

    public final boolean X8(String str) {
        String str2 = this.CK.D;
        String strTQ = TQ();
        h70.x xVar = this.CM;
        if (!xVar.B2(str2, strTQ)) {
            Iterable iterable = (Set) z7.d.H(str2, (Map) xVar.J.getValue());
            if (iterable == null) {
                iterable = p52.bc_.CF;
            }
            Iterable iterable2 = iterable;
            if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                return false;
            }
            Iterator it = iterable2.iterator();
            while (it.hasNext()) {
                if (p79.x.CF(str, (String) it.next(), true)) {
                }
            }
            return false;
        }
        return true;
    }

    public final String X9(hm hmVar) {
        String str = hmVar.B.N;
        if (str == null) {
            return null;
        }
        k32.d5 d5Var = new k32.d5(str);
        if (!SR() || Z0() || Z5() || XH()) {
            d5Var = null;
        }
        if (d5Var != null) {
            return d5Var.B;
        }
        return null;
    }

    public final long XB() {
        String string = this.N3.G().CH.toString();
        h2 h2VarS6 = S6();
        if (p79.x.D1(string)) {
            return n4.bg.B(0, string.length());
        }
        if (h2VarS6 != null && p70.q.H(h2VarS6.B.getText(), string)) {
            return h2VarS6.C;
        }
        int length = string.length();
        return n4.bg.B(length, length);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ea  */
    public final f44.b7 XC(String str) {
        boolean z;
        boolean z8;
        String string = p79.x.FG(str).toString();
        j77.ff ffVarWQ = WQ();
        if (ffVarWQ != null) {
            this.NN.setValue(null);
            this.P2 = ffVarWQ;
            return ffVarWQ.C(string, this.P3);
        }
        int length = string.length();
        g3.w wVar = this.N3;
        if (length == 0) {
            h6 h6VarTP = TP();
            int iJ = n4.br.J(h6VarTP != null ? h6VarTP.D(wVar.G().CH.toString()).C : XB());
            B41();
            return new f44.b7(wVar.G().CH.toString(), n4.bg.B(iJ, iJ), n4.bg.B(iJ, iJ), 0);
        }
        h6 h6VarTP2 = TP();
        h6 h6VarD = h6VarTP2 != null ? h6VarTP2.D(wVar.G().CH.toString()) : null;
        B77(null);
        lb lbVar = this.NK;
        d54.n9 n9Var = this.NL;
        if (h6VarD != null) {
            long j = h6VarD.C;
            h6 h6VarBD8 = BD8(h6VarD, string, string.length(), false);
            if (n4.br.J(j) == 0 && n4.br.H(j) == h6VarD.B.length()) {
                lbVar.B();
                n9Var.C();
            }
            if (h6VarBD8.K) {
                this.NT.C8(h6VarBD8.N, h6VarBD8.G);
            }
            return new f44.b7(h6VarD.B, h6VarD.C, h6VarBD8.N, 0);
        }
        String string2 = wVar.G().CH.toString();
        long jXB = XB();
        if (n4.br.J(jXB) == 0) {
            z = n4.br.H(jXB) == string2.length();
        }
        if (z) {
            z8 = true;
        } else {
            String strVZ = VZ();
            z8 = false;
            if (strVZ != null && strVZ.contentEquals(string2)) {
                z8 = true;
            }
        }
        PM(1);
        this.P4.B(wVar, new j6(this, jXB, string, (byte) 1));
        this.PC.getClass();
        if (z) {
            boolean zH = p70.q.H(n9Var.D(), Boolean.TRUE);
            lbVar.B();
            n9Var.C();
            if (!zH) {
                Q0();
            }
        }
        String string3 = wVar.G().CH.toString();
        if (!z8) {
            string3 = null;
        }
        B85(string3);
        return new f44.b7(string2, jXB, k47.cd.B(string2, jXB, string, false).G(n4.br.J(jXB)), 0);
    }

    public final boolean XD() {
        return RN().Z();
    }

    public final boolean XF() {
        return S5().C7();
    }

    public final boolean XG() {
        return ((Boolean) this.KW.getValue()).booleanValue();
    }

    @NeverInline
    public final boolean XH() {
        return V8() != null || V7() != null || ZD() || XM();
    }

    public final boolean XJ() {
        return S5().BJ();
    }

    public final boolean XK() {
        m7 m7VarW1;
        return ZD() || Z8() || !Z6() || ((Boolean) this.Q3.getValue()).booleanValue() || ((m7VarW1 = W1()) != null && m7VarW1.D);
    }

    public final boolean XL(hm hmVar) {
        hn hnVarPC = PC(hmVar);
        e37.j jVar = hmVar.B;
        if (hnVarPC == null || hmVar.B() == hf.CG) {
            return false;
        }
        if (!jVar.F.isEmpty()) {
            if (p79.x.D1(jVar.D)) {
                return false;
            }
            nb nbVar = this.CG;
            if (!nbVar.M) {
                g21.k kVar = this.JZ.B;
                k2.C.getClass();
                if (!g21.p.N(kVar, k2.B7()) && nbVar.K != rs.CH) {
                    return false;
                }
            }
        }
        return jVar.G.isEmpty() && jVar.D() == null;
    }

    @NeverInline
    public final boolean XM() {
        return SZ() != null || W0();
    }

    public final boolean XN() {
        return this.PC.X();
    }

    public final boolean XP() {
        return XM() && ((Boolean) this.NS.getValue()).booleanValue();
    }

    @NeverInline
    public final boolean XQ() {
        return W1() != null;
    }

    public final boolean XR() {
        return RT() != null;
    }

    @NeverInline
    public final boolean XS() {
        return S5().CM() || ((Boolean) this.L8.getValue()).booleanValue();
    }

    public final Boolean XT() {
        Boolean boolXV = XV();
        if (p70.q.H(boolXV, Boolean.TRUE) && WD()) {
            return null;
        }
        return boolXV;
    }

    public final Boolean XV() {
        if (SR() && S5().CP()) {
            mr mrVarTR = TR();
            mz mzVar = this.L5;
            if (mrVarTR != null && ((ms) ((h9.cj) mzVar.F).getValue()) != ms.CJ) {
                return null;
            }
            if (XZ() && VB() == null) {
                if (this.PC.X()) {
                    g21.k kVar = this.JZ.B;
                    k2.C.getClass();
                    if (!g21.p.N(kVar, k2.W())) {
                    }
                }
                if (mzVar.D().isEmpty()) {
                    if (!RN().Z() && this.NB.N() <= 0 && !X3() && V9() == null && !((Boolean) this.Q3.getValue()).booleanValue() && SJ().isEmpty()) {
                        return Boolean.TRUE;
                    }
                }
            }
            return Boolean.FALSE;
        }
        return null;
    }

    public final boolean XW() {
        return XP() || VK();
    }

    public final boolean XX(ks ksVar) {
        return XM() && !QG(ksVar);
    }

    public final boolean XZ() {
        return (SW() || XQ() || XH() || VD() != null || TC()) ? false : true;
    }

    public final boolean Z0() {
        return ((Boolean) this.LF.getValue()).booleanValue();
    }

    public final boolean Z1(ks ksVar) {
        return XG() && ksVar.B0() == null && ksVar.BV() && ksVar.H() != c70.m2.UNSPECIFIED && !XM() && !this.KL.C();
    }

    public final boolean Z2() {
        return !SR() || Z0() || this.LJ.N() > 0;
    }

    public final boolean Z3() {
        return S5().B8();
    }

    public final boolean Z4() {
        return S5().CN();
    }

    public final boolean Z5() {
        return ((Boolean) this.LK.getValue()).booleanValue();
    }

    public final boolean Z6() {
        if (this.LJ.N() != 0 || !SR() || Z0()) {
            return false;
        }
        hm hmVarVV = VV();
        return hmVarVV == null || !B67(hmVarVV);
    }

    public final boolean Z7(m7 m7Var) {
        m7 m7VarW1 = W1();
        return (m7VarW1 == null || m7Var == null) ? p70.q.H(m7VarW1, m7Var) : m7VarW1.B38(m7Var);
    }

    @NeverInline
    public final boolean Z8() {
        return ((Boolean) this.LL.getValue()).booleanValue();
    }

    public final boolean Z9() {
        return VX() != null;
    }

    public final boolean ZB() {
        return S5().CC();
    }

    public final boolean ZC() {
        return (S0().B != null || Z8() || Z5() || VB() != null || ZD()) ? false : true;
    }

    public final boolean ZD() {
        Integer num = (Integer) this.CJ.K.get(new lz(TQ(), V4()));
        return (num != null ? num.intValue() : 0) > 0;
    }

    public final p51.b2 ZF(ks ksVar) throws Exception {
        try {
            this.KH.L(B97(), new gf(this, ksVar, (byte) 0));
            return p51.b2.B;
        } catch (Exception e) {
            if (e instanceof CancellationException) {
                throw e;
            }
            SilentException.B(new SilentException("sign-out text: keeping the message box's text failed: ".concat(i3.b.B4(e))), null, null, 7);
            return null;
        }
    }

    public final void ZG() {
        fm fmVar = this.PR;
        String str = null;
        if (fmVar != null) {
            if (!TK()) {
                fmVar = null;
            }
            if (fmVar != null) {
                str = (String) fmVar.invoke();
            }
        }
        p58.f fVar = null;
        if (str == null) {
            p90.b9.BF(this.CF, null, 4, new c73.k(this, fVar, (byte) 15), 1);
            return;
        }
        boolean zQ5 = Q5();
        XC(str);
        if (zQ5) {
            String string = p79.x.FG(BC6()).toString();
            if (string.length() <= 0) {
                string = null;
            }
            this.NX = string;
        }
        B87(false);
        PH(PN(this, V6(), 2));
    }

    public final void ZH(p69.g gVar) {
        this.NF++;
        p90.b9.BF(this.CF, null, 0, new e28.w((Object) gVar, (Object) this, (byte) 4), 3);
    }

    public final Object ZJ(e37.bt btVar, e37.j jVar, jc jcVar) {
        Object obj = jcVar.CH;
        p51.j.F(obj);
        byte b = jcVar.CK;
        Object obj2 = p59.b.CF;
        byte b44 = 0;
        if (b == 0) {
            if (jVar.V.isEmpty()) {
                return jVar;
            }
            if (!TM()) {
                return d72.rt.C8(jVar);
            }
            c9 c9VarRN = RN();
            jcVar.CL = btVar;
            jcVar.CG = jVar;
            jcVar.CK = (byte) 1;
            obj = (Serializable) ((e38.cm) c9VarRN.B).M.H(jcVar);
            if (obj != obj2) {
            }
            return obj2;
        }
        jVar = (e37.j) jcVar.CG;
        if (b != 1) {
            return null;
        }
        btVar = (e37.bt) jcVar.CL;
        Set set = (Set) obj;
        if (set == null) {
            return jVar;
        }
        e37.j jVarC4 = d72.rt.C4(jVar, set);
        if (jVarC4 != null) {
            return jVarC4;
        }
        if (btVar instanceof e37.br) {
            g8 g8Var = new g8(jVar, b44);
            jcVar.CL = null;
            jcVar.CG = null;
            jcVar.CK = (byte) 2;
            if (this.KF.L((e37.br) btVar, g8Var, jcVar) == obj2) {
                return obj2;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    /* JADX WARN: Code duplicated, block: B:147:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:8:0x0010  */
    public final void ZK(m7 m7Var, String str, List list, List list2, c84.cd cdVar, Set set, Boolean bool, boolean z) {
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        e37.j jVarC;
        e37.j jVarC2;
        e37.j jVarC3;
        e37.j jVarPN;
        boolean zEquals;
        fm fmVar;
        String str2;
        m7 m7Var2 = m7Var;
        B27();
        if ((m7Var != null ? m7Var2.C : null) != null) {
            z8 = z ? false : true;
        }
        if (z8) {
            z10 = Z8() ? false : true;
        }
        if (m7Var == null || !((W1() == null || z10) && XM() && SL() && TL() && (fmVar = this.PX) != null && (str2 = (String) fmVar.invoke()) != null)) {
            z11 = false;
        } else {
            boolean zQ5 = Q5();
            XC(str2);
            if (zQ5) {
                String string = p79.x.FG(BC6()).toString();
                if (string.length() <= 0) {
                    string = null;
                }
                this.NX = string;
            }
            z11 = true;
        }
        this.PC.B2();
        boolean zSS = SS();
        h9.cf cfVar = this.N0;
        if (zSS && z10 && !m7Var2.D) {
            m7 m7VarW1 = W1();
            String str3 = m7VarW1 != null ? m7VarW1.C : null;
            String str4 = m7Var2.C;
            if (str3 == null) {
                zEquals = true;
                if (str4 != null) {
                    zEquals = false;
                }
            } else if (str4 != null) {
                zEquals = str3.equals(str4);
            } else {
                zEquals = false;
            }
            if (zEquals && T0() && SW()) {
                PP();
                if (z11) {
                    PH(PN(this, null, 3));
                }
                this.MZ = null;
                cfVar.P(cfVar.N() + 1);
                return;
            }
        }
        if (z10 && SL()) {
            z12 = T0();
        }
        h3 h3Var = this.MT;
        if (m7Var == null) {
            jVarC = null;
        } else if (z12) {
            if (h3Var != null) {
                h3Var.M(null);
            }
            if (h3Var != null && (jVarC3 = h3Var.C()) != null && B68(S9()) != null) {
                this.MK.K(jVarC3.D);
            }
            e37.j jVarPN2 = PN(this, null, 3);
            if (jVarPN2 != null) {
                if ((h3Var != null ? h3Var.C() : null) != null) {
                    jVarPN2 = e37.j.B(jVarPN2, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, null, false, null, 536869887);
                }
            } else {
                jVarPN2 = null;
            }
            e37.j jVarBD4 = BD4(jVarPN2, h3Var, false);
            if (jVarBD4 != null) {
                jVarC = e37.j.B(jVarBD4, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, null, false, null, 520093503);
            } else {
                jVarC = null;
            }
        } else if (W1() == null) {
            this.MT = null;
            if (h3Var != null && (jVarC2 = h3Var.C()) != null) {
                B24(this, jVarC2);
            }
            jVarC = PN(this, null, 3);
            if (!SL()) {
                jVarC = null;
            }
            if (jVarC == null) {
                if (h3Var != null) {
                    jVarC = h3Var.C();
                } else {
                    jVarC = null;
                }
            }
        } else if (h3Var != null) {
            jVarC = h3Var.C();
        } else {
            jVarC = null;
        }
        if (z11) {
            PH(PN(this, null, 3));
        }
        if (jVarC == null || jVarC.D.length() == 0 || (m7Var != null && m7Var2.D)) {
            P8();
        }
        Set setJ = h3Var != null ? h3Var.J() : null;
        Set setBN = p52.bc_.CF;
        if (setJ == null) {
            setJ = setBN;
        }
        if (m7Var != null && ((W1() == null || z12) && SL())) {
            setBN = RN().BN(setBN);
        }
        LinkedHashSet linkedHashSetB8 = p52.bs.B8(setJ, setBN);
        if (z12) {
            m7 m7VarW2 = W1();
            this.MT = m7VarW2 != null ? new h3(m7VarW2, jVarC, linkedHashSetB8, true) : null;
            this.MV = true;
        } else if (TV()) {
            c9.R(RN(), S0().C, null, null, 6);
        }
        h7 h7VarW9 = W9();
        if (h7VarW9 != null) {
            if (!p70.q.H(h7VarW9.Z(), jVarC != null ? jVarC.L : null)) {
                h7VarW9 = null;
            }
            if (h7VarW9 != null) {
                this.N8 = true;
            } else {
                h7VarW9 = null;
            }
        } else {
            h7VarW9 = null;
        }
        if (h7VarW9 == null) {
            h7VarW9 = null;
            if (h3Var != null) {
                h7VarW9 = h3Var.F();
            }
        }
        PQ();
        B71(m7Var);
        this.MZ = null;
        cfVar.P(cfVar.N() + 1);
        boolean z13 = z8;
        this.MV = z13;
        h3 h3Var2 = null;
        if (m7Var != null && (jVarC != null || !linkedHashSetB8.isEmpty())) {
            h3Var2 = new h3(m7Var2, jVarC, linkedHashSetB8, z13);
        }
        this.MT = h3Var2;
        if (h3Var2 != null) {
            h3Var2.K(h7VarW9);
        }
        if (m7Var2 == null) {
            RN().M(linkedHashSetB8);
        }
        if (m7Var2 != null) {
            bool = Boolean.FALSE;
        }
        B72(str, cdVar, bool);
        c9.B(RN(), list2, list, set, false, null, 24);
        p51.k kVar = null;
        if (m7Var2 != null) {
            if (!z8) {
                m7Var2 = null;
            }
            if (m7Var2 != null && (jVarPN = PN(this, null, 3)) != null) {
                kVar = new p51.k(m7Var2, jVarPN);
            }
        }
        this.S0 = kVar;
        h3 h3Var3 = this.MT;
        if (h3Var3 != null) {
            e37.j jVarH = null;
            if (z8) {
                if (kVar != null) {
                    jVarH = (e37.j) kVar.CG;
                }
            } else if (h3Var != null) {
                if (!h3Var.D().B38(h3Var3.D())) {
                    h3Var = null;
                }
                if (h3Var != null) {
                    jVarH = h3Var.H();
                }
            }
            h3Var3.M(jVarH);
        }
        this.MV = false;
        B74(true);
    }

    public final Object ZM(c70.fb fbVar, p69.g gVar, String str, e37.bc_ bc_Var, boolean z, boolean z8, p69.g gVar2, jd jdVar) throws Exception {
        int i;
        e37.j jVarPN;
        Object objBX;
        Object objB28 = jdVar.CJ;
        p51.j.F(objB28);
        byte b = jdVar.CL;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            i = 0;
            if (this.LH && !SR() && !WJ()) {
                i = 1;
            }
            jdVar.CF = z;
            jdVar.CG = z8;
            jdVar.CH = i;
            jdVar.CL = (byte) 1;
            objB28 = B28(fbVar, gVar, str, bc_Var, z, z8, gVar2, new jm(this, jdVar));
            if (objB28 != bVar) {
            }
            return bVar;
        }
        i = jdVar.CH;
        if (b != 1) {
            return b2Var;
        }
        z8 = jdVar.CG;
        z = jdVar.CF;
        h4 h4Var = (h4) objB28;
        if (i != 0 && h4Var != null && !h4Var.B()) {
            jdVar.CF = z;
            jdVar.CG = z8;
            jdVar.CH = i;
            byte b44 = 2;
            jdVar.CL = (byte) 2;
            if (TG().isEmpty() || (jVarPN = PN(this, V6(), 2)) == null || (objBX = p90.b9.BX(p90.cr.CG, new j5(this, jVarPN, b44), jdVar)) != bVar) {
                objBX = b2Var;
            }
            if (objBX == bVar) {
                return bVar;
            }
        }
        return b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    public final void ZP() throws Exception {
        Boolean boolValueOf;
        e37.br brVarB10;
        p58.f fVar = null;
        try {
            boolValueOf = Boolean.valueOf(this.KH.K(B97()));
        } catch (Exception e) {
            if (e instanceof CancellationException) {
                throw e;
            }
            SilentException.B(new SilentException("sign-out text: asking whether text is kept failed: ".concat(i3.b.B4(e))), null, null, 7);
            boolValueOf = null;
        }
        if (p70.q.H(boolValueOf, Boolean.FALSE)) {
            nb nbVar = this.CG;
            if (nbVar.J || !XS()) {
                String strVG = VG();
                if (nbVar.J) {
                    brVarB10 = V1() != null ? B10(this) : null;
                }
                p90.b9.BF(this.CF, this.KJ.FJ(1, null), 0, new d37.cc((Object) this, (Object) brVarB10, strVG, fVar, (byte) 22), 2);
            }
        }
    }

    public final void ZQ(String str) {
        B84(null);
        String strSF = SF();
        boolean zEquals = false;
        if (strSF == null) {
            if (str == null) {
                zEquals = true;
            }
        } else if (str != null) {
            zEquals = strSF.equals(str);
        }
        if (zEquals) {
            B73(null);
        }
        B35();
        if (S9() != null || str == null) {
            return;
        }
        this.KF.B2(QN(S9()), TQ(), str);
    }

    public final void ZS(m2 m2Var) {
        e37.j jVarPN;
        if (p79.x.D1(m2Var.getText()) || !Q7(m2Var.getText()) || (jVarPN = PN(this, null, 3)) == null) {
            return;
        }
        B84(new hm(e37.j.B(jVarPN, null, null, null, null, null, null, null, null, m2Var.B38(), null, false, false, false, null, null, false, false, null, null, false, null, 536869887), hk.CH));
    }

    public final Object ZT(p82.c cVar, j2 j2Var) {
        Object objB6;
        Object obj = j2Var.CG;
        p51.j.F(obj);
        if (j2Var.CJ) {
            g25.v vVar = (g25.v) obj;
            objB6 = null;
            if (vVar != null) {
                objB6 = vVar.B;
            }
        } else {
            c9 c9VarRN = RN();
            j2Var.CJ = true;
            c9VarRN.getClass();
            objB6 = c9VarRN.B6(cVar, new c0(c9VarRN, j2Var, (byte) 1));
            p59.b bVar = p59.b.CF;
            if (objB6 == bVar) {
                return bVar;
            }
        }
        return (String) objB6;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0044  */
    public final Object ZV(j2 j2Var) {
        p51.j.F(j2Var.CG);
        boolean z = j2Var.CJ;
        p51.b2 b2Var = p51.b2.B;
        if (!z) {
            String str = S0().B;
            if (str != null) {
                e37.bp bpVar = new e37.bp(str, V4(), 0);
                e37.bq bqVar = new e37.bq(str, V4());
                j2Var.CJ = true;
                e37.bw bwVar = this.KF;
                bwVar.getClass();
                Object objW = bwVar.W(bpVar, bqVar, new e37.bv(bwVar, j2Var, (byte) 8));
                p59.b bVar = p59.b.CF;
                if (objW == bVar) {
                    return bVar;
                }
                if (WD()) {
                    this.M9 = true;
                }
            }
        } else if (WD()) {
            this.M9 = true;
        }
        return b2Var;
    }

    public final void ZW() {
        String strConcat;
        h9.cj cjVar = this.RD;
        pr prVar = (pr) cjVar.getValue();
        if (prVar == null || (strConcat = prVar.B) == null) {
            return;
        }
        cjVar.setValue(null);
        PM(2);
        g3.w wVar = this.N3;
        g3.k kVarL = wVar.L();
        try {
            if (kVarL.CH.length() != 0) {
                strConcat = "\n\n".concat(strConcat);
            }
            kVarL.append(strConcat);
            wVar.B(kVarL);
            wVar.D();
            this.NL.F(wVar.G().CH);
            B11(wVar.G().CH);
        } catch (Throwable th) {
            wVar.D();
            throw th;
        }
    }

    public final void ZZ(boolean z) {
        if (this.CG.J) {
            String strTQ = TQ();
            e59.h hVar = this.KG.B;
            if (hVar != null) {
                e59.c.C(hVar.BC, new k32.bp(strTQ), this, z);
                hVar.BT(hVar.BD, strTQ, false, false);
            }
        }
    }

    @Override // g06.t, l55.c
    public final void onDestroy() {
        Object objB68;
        Object obj;
        Object obj2;
        Map map;
        Map mapBF;
        List listTG;
        this.K8.invoke();
        j77.ff ffVar = this.P2;
        if (ffVar != null && ffVar.T) {
            B27();
            e37.j jVarPN = PN(this, V6(), 2);
            if (jVarPN != null) {
                PH(jVarPN);
            }
        }
        this.KG.G(TQ(), this, null);
        this.PC.D();
        byte b = 16;
        if (((e38.cm) RN().B).BW == this.Q5) {
            ((e38.cm) RN().B).BW = new c72.c3(b);
        }
        if (RN().B2 == this.Q6) {
            RN().B2 = new c72.c3(b);
        }
        if (((e38.cm) RN().B).BX == this.Q7) {
            ((e38.cm) RN().B).BX = new c72.c3(b);
        }
        ZF(S5());
        ZG();
        e37.bp bpVarB68 = B68(S0().B);
        if (bpVarB68 != null) {
            g21.k kVar = this.JZ.B;
            k2.C.getClass();
            if (!g21.p.N(kVar, k2.B8())) {
                bpVarB68 = null;
            }
            if (bpVarB68 != null && SR() && W1() == null && !TT() && TX().length() > 0) {
                CharSequence charSequenceTX = TX();
                String str = this.LT;
                if (!p79.b5.BP(charSequenceTX, str != null ? p79.x.FG(str).toString() : null)) {
                    this.KH.D(bpVarB68);
                }
            }
        }
        if (k1.F(this.QF) != null) {
            objB68 = B10(this);
            if (XS() || this.RQ) {
                objB68 = null;
            }
        } else {
            objB68 = B68(S9());
        }
        e37.j jVar = this.QF;
        if (jVar != null && objB68 != null) {
            B20(new d37.km(this, objB68, jVar, (byte) 24));
        }
        this.Q2 = null;
        if (this.CG.J) {
            e37.cc ccVar = this.KG;
            String strTQ = TQ();
            e59.h hVar = ccVar.B;
            if (hVar != null) {
                e59.c.C(hVar.B0, new k32.bp(strTQ), this, false);
            }
        }
        this.NT.BB();
        QJ();
        boolean z = false;
        if (XG() && !S5().CM()) {
            z = true;
        }
        String str2 = this.NX;
        if (str2 == null || !Q5()) {
            str2 = null;
        }
        q1 q1VarVD = VD();
        boolean z8 = this.N8;
        pp ppVarVB = VB();
        if (ppVarVB != null) {
            pn pnVarC = ppVarVB.C();
            String strBC6 = BC6();
            if (p79.x.D1(strBC6) || B96(ppVarVB)) {
                strBC6 = null;
            }
            if (pnVarC instanceof pk) {
                if (z && strBC6 != null) {
                    this.CJ.L.put(new lz(TQ(), V4()), new lw(strBC6, ((pk) pnVarC).B, str2, q1VarVD, z8, this.NK.C(), this.NL.D(), false));
                }
            } else if (!z) {
                B45(ppVarVB);
            } else if (strBC6 != null) {
                ppVarVB.Q = strBC6;
                ppVarVB.R = str2;
                ppVarVB.S = q1VarVD;
                ppVarVB.T = z8;
                ppVarVB.V = this.NK.C();
                ppVarVB.W = this.NL.D();
            }
        }
        lw lwVar = this.N1;
        if (lwVar != null) {
            if (!this.N2 || VB() != null || !z) {
                lwVar = null;
            }
            if (lwVar != null) {
                String strBC7 = BC6();
                if (p79.x.D1(strBC7)) {
                    strBC7 = null;
                }
                if (strBC7 != null) {
                    this.CJ.L.put(new lz(TQ(), V4()), new lw(strBC7, lwVar.C, str2, q1VarVD, z8, this.NK.C(), this.NL.D(), lwVar.K));
                }
            }
        }
        h3 h3VarS8 = S8();
        byte b44 = 1;
        if (h3VarS8 != null) {
            if (h3VarS8.G() != null || !TV()) {
                h3VarS8 = null;
            }
            if (h3VarS8 != null) {
                c9 c9VarRN = RN();
                Set setJ = h3VarS8.J();
                i5.c cVarBC = ((e38.cm) c9VarRN.B).BC();
                ArrayList arrayList = new ArrayList();
                ListIterator listIterator = cVarBC.listIterator(0);
                while (listIterator.hasNext()) {
                    Object next = listIterator.next();
                    e38.bq bqVar = (e38.bq) next;
                    if (setJ.contains(bqVar.B17()) && !(bqVar instanceof e38.bj)) {
                        arrayList.add(next);
                    }
                }
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = (ArrayList) p52.t.C0(new h3[]{h3VarS8, this.MX});
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList2.get(i);
                        i++;
                        h3 h3Var = (h3) obj3;
                        Set setJ2 = h3Var.J();
                        ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayList, 10));
                        int size2 = arrayList.size();
                        int i24 = 0;
                        while (i24 < size2) {
                            Object obj4 = arrayList.get(i24);
                            i24++;
                            arrayList3.add(((e38.bq) obj4).B17());
                        }
                        h3Var.N(p52.bs.B6(setJ2, p52.b2.DZ(arrayList3)));
                    }
                    p90.cx cxVarBF = p90.b9.BF(this.CF, null, 4, new jq(this, h3VarS8, arrayList, b44), 1);
                    if (!cxVarBF.S()) {
                        this.CJ.D = cxVarBF;
                    }
                }
            }
        }
        ArrayList arrayList4 = (ArrayList) p52.t.C0(new h3[]{this.MT, this.MX});
        int size3 = arrayList4.size();
        int i39 = 0;
        while (i39 < size3) {
            Object obj5 = arrayList4.get(i39);
            i39++;
            RN().M(((h3) obj5).J());
        }
        this.RL.D();
        if (XG() && !XS() && W1() == null && VD() == null) {
            e37.j jVar2 = this.KT;
            if ((jVar2 != null ? jVar2.N : null) == null && ((listTG = TG()) == null || !listTG.isEmpty())) {
                Iterator it = listTG.iterator();
                while (it.hasNext()) {
                    if (((e38.cm) RN().B).BH.containsKey(((bn) it.next()).B17())) {
                        g21.k kVar2 = this.JZ.B;
                        k2.C.getClass();
                        if (!g21.p.C(kVar2, k2.BD())) {
                            break;
                        }
                        m3 m3Var = this.CJ;
                        String strTQ2 = TQ();
                        k26.s sVarV4 = V4();
                        synchronized (m3Var.C) {
                            if (!m3Var.P.contains(new k32.bp(strTQ2))) {
                                lz lzVar = new lz(strTQ2, sVarV4);
                                lx lxVar = (lx) m3Var.H.get(lzVar);
                                if (lxVar != null && lxVar.D <= 1 && !m3Var.N.containsKey(lzVar)) {
                                    m3Var.N.put(lzVar, m3Var.B(strTQ2, sVarV4, 4));
                                }
                            }
                            break;
                        }
                    }
                }
            }
        }
        this.KL.F();
        if (this.CG.J) {
            e37.cc ccVar2 = this.KG;
            String strTQ3 = TQ();
            e59.h hVar2 = ccVar2.B;
            if (hVar2 != null) {
                e59.c.B(hVar2.B4, new k32.bp(strTQ3), this, false);
            }
            e37.cc ccVar3 = this.KG;
            String strTQ4 = TQ();
            e59.h hVar3 = ccVar3.B;
            if (hVar3 != null) {
                e59.c.B(hVar3.B8, new k32.bp(strTQ4), this, false);
            }
        }
        ZZ(false);
        this.KG.F(this, TQ(), false);
        e37.cc ccVar4 = this.KG;
        String strTQ5 = TQ();
        e59.h hVar4 = ccVar4.B;
        if (hVar4 != null) {
            e59.c.C(hVar4.BK, new k32.bp(strTQ5), this, false);
        }
        e37.cc ccVar5 = this.KG;
        String strTQ6 = TQ();
        e59.h hVar5 = ccVar5.B;
        if (hVar5 != null) {
            e59.c.C(hVar5.BL, new k32.bp(strTQ6), this, false);
        }
        this.KG.F(this.R4, TQ(), false);
        if (this.CG.J) {
            e37.cc ccVar6 = this.KG;
            String strTQ7 = TQ();
            e59.h hVar6 = ccVar6.B;
            if (hVar6 != null) {
                AtomicReference atomicReference = hVar6.B3;
                do {
                    obj2 = atomicReference.get();
                    map = (Map) obj2;
                    Map map2 = (Map) ss.B6(strTQ7, map);
                    if (map2 == null) {
                        map2 = p52.bb.CF;
                    }
                    mapBF = p52.bk.BF(map2, this);
                } while (!e19.cr.T(atomicReference, obj2, mapBF.isEmpty() ? p52.bk.BF(map, new k32.bp(strTQ7)) : p52.bk.BL(map, new p51.k(new k32.bp(strTQ7), mapBF))));
            }
        }
        e37.c6 c6Var = this.KZ;
        e37.j jVar3 = this.KT;
        if (this.RQ) {
            jVar3 = null;
        }
        e37.c8 c8Var = (e37.c8) c6Var.K;
        c6Var.B = true;
        e37.cc ccVar7 = (e37.cc) c6Var.F;
        e59.h hVar7 = ccVar7.B;
        if (hVar7 != null) {
            AtomicReference atomicReference2 = hVar7.H;
            do {
                obj = atomicReference2.get();
            } while (!e19.cr.T(atomicReference2, obj, p52.bk.BF((Map) obj, c6Var)));
        }
        if (c6Var.Z() && !((Boolean) ((gc) c6Var.G).invoke()).booleanValue()) {
            String strK = ccVar7.K(c8Var.G());
            k32.bp bpVar = strK != null ? new k32.bp(strK) : null;
            String str3 = bpVar != null ? bpVar.B : null;
            if (str3 == null || str3.equals(c6Var.N().S())) {
                c6Var.B4(c8Var.G(), jVar3);
            }
        }
        if (!ccVar7.D(c6Var.N().S())) {
            ccVar7.B(c6Var.N().S());
        }
        RN().T(this, false);
        super.onDestroy();
    }
}
