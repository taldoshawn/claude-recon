package d98;

import com.anthropic.claude.core.telemetry.SilentException;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public final class mm extends g06.t {
    public final e89.rs B00;
    public final e89.b9 B01;
    public final e89.b8 B02;
    public final e89.jz B03;
    public final e89.h0 B04;
    public final e89.xb B05;
    public final e89.sk B06;
    public final e89.ck B07;
    public final h9.b3 B08;
    public final h9.b3 B09;
    public final e89.q5 B10;
    public final e89.r6 B11;
    public final e89.lz B12;
    public final e89.lv B13;
    public final e89.j0 B14;
    public final h9.cj B15;
    public final e89.z2 B16;
    public final e89.n7 B17;
    public final e89.p5 B18;
    public final boolean B19;
    public final e89.hd B20;
    public String B21;
    public final e89.dl B22;
    public final p51.p B23;
    public final e89.df B24;
    public final h9.b3 B25;
    public final h9.b3 B26;
    public final h9.cj B27;
    public final g12.s B28;
    public final h9.b3 B29;
    public final h9.b3 B30;
    public final g10.d B31;
    public final e92.hb B32;
    public p90.cx B33;
    public p90.cx B34;
    public final h9.cj B35;
    public final k16.r B36;
    public final h9.cj B37;
    public final d22 B38;
    public final cc3 B39;
    public final g10.d B40;
    public final p51.p B41;
    public final h9.b3 B42;
    public final h9.cj B43;
    public final g10.d B44;
    public final g10.d B45;
    public boolean B46;
    public final h9.b3 B47;
    public final h9.b3 B48;
    public final h9.cj B49;
    public p90.cx B50;
    public p90.cx B51;
    public long B52;
    public final e92.fz B53;
    public final bd1 B54;
    public final bc1 B55;
    public final LinkedHashSet B56;
    public final cv B57;
    public final g10.d B58;
    public final h9.b3 B59;
    public final h9.cj B60;
    public final h9.cf B61;
    public final h9.cj B62;
    public Set B63;
    public final h9.cf B64;
    public boolean B65;
    public boolean B66;
    public boolean B67;
    public final h9.cj B68;
    public boolean B69;
    public final e88.m B70;
    public final e92.cg B71;
    public final b76.v B72;
    public final b83.c B73;
    public final e92.k7 B74;
    public final e71.dr B75;
    public final b64.q B76;
    public final m06.d B77;
    public final e92.kl B78;
    public final e92.m6 B79;
    public final e92.dj B80;
    public final e32.mz B81;
    public final e92.cc B82;
    public final e92.ch B83;
    public boolean B84;
    public final cc9 B85;
    public boolean B86;
    public boolean B87;
    public final LinkedHashSet B88;
    public final e57.k B89;
    public final l2 B90;
    public final h9.cj B91;
    public final e89.gh B92;
    public final b04.f B93;
    public String B94;
    public final h9.cj B95;
    public final p51.p B96;
    public String B97;
    public final h9.cj B98;
    public final ks B99;
    public final e92.dp BB0;
    public final e92.fb BB1;
    public boolean BB2;
    public final e92.jx BB3;
    public final e92.kd BB4;
    public final e92.dn BB5;
    public final e92.kx BB6;
    public final dq5 BB7;
    public final h9.cj BB8;
    public final e25.m BB9;
    public final h9.cj BC0;
    public final h9.b3 BC1;
    public final h9.b3 BC2;
    public final h9.b3 BC3;
    public final lr BC4;
    public final p51.p BC5;
    public Boolean BC6;
    public Boolean BC7;
    public Boolean BC8;
    public final h9.b3 BC9;
    public final p51.h BD0;
    public final p51.h BD1;
    public final g10.d BD2;
    public boolean BD3;
    public boolean BD4;
    public final m06.d BD5;
    public final d54.r3 BD6;
    public final e92.jt BD7;
    public final e92.bq BD8;
    public final g10.d BD9;
    public final h9.b3 BF0;
    public final e89.vz BF1;
    public final g10.d BF2;
    public final h9.cf BF3;
    public final h9.cj BF4;
    public final h9.cj BF5;
    public final h9.cj BF6;
    public final h9.cj BF7;
    public p90.b0 BF8;
    public int BF9;
    public final h9.cj BG0;
    public final h9.cj BG1;
    public final h9.cj BG2;
    public final h9.cj BG3;
    public final h9.cj BG4;
    public final e92.bj BG5;
    public final d00.b5 BG6;
    public final e57.k BG7;
    public final e92.ll BG8;
    public final e92.j0 BG9;
    public final b04.f BH0;
    public final e92.m1 BH1;
    public final kz BH2;
    public final l0 BH3;
    public final kx BH4;
    public final e36.bc_ BH5;
    public String BH6;
    public boolean BH7;
    public cv0 BH8;
    public f60.jb BH9;
    public final k8 BJ0;
    public final e92.v BJ1;
    public final c09.b6 BJ2;
    public final e92.f BJ3;
    public boolean BJ4;
    public final h9.cj BJ5;
    public final cs5 CG;
    public final g74.b0 CH;
    public final boolean CJ;
    public final g66.bg CK;
    public final g67.h CL;
    public final i33.bx CM;
    public final e75.t CN;
    public final e75.g CP;
    public final e75.b0 JX;
    public final g66.b2 JZ;
    public final g62.c K0;
    public final g73.b K1;
    public final c84.c K2;
    public final c84.bj K3;
    public final j04.k K4;
    public final e67.s K5;
    public final h95.n K6;
    public final h95.bv K7;
    public final e81.f7 K8;
    public final e81.ks K9;
    public final e93.b0 KB;
    public final e62.p KC;
    public final h68.b KD;
    public final g64.k KF;
    public final f04.bl KG;
    public final g12.z KH;
    public final d89.h5 KJ;
    public final g21.k KK;
    public final c68.b1 KL;
    public final c72.bb KM;
    public final i33.b1 KN;
    public final i33.z KP;
    public final c72.f KQ;
    public final g45.b0 KR;
    public final j73.bg KS;
    public final h32.f KT;
    public final f62.h2 KV;
    public final f86.k KW;
    public final s0 KX;
    public final d89.d0 KZ;
    public final j16.q L0;
    public final k12.v L1;
    public final e41.c L2;
    public final k08.bk L3;
    public final g29.d L4;
    public final g39.b7 L5;
    public final h56.c L6;
    public final k40.z L7;
    public final g69.b L8;
    public final g68.b L9;
    public final i08.c LB;
    public final g20.b LC;
    public final bq3 LD;
    public final h29.b7 LF;
    public final e81.c2 LG;
    public final k09.p6 LH;
    public final k09.br LJ;
    public final List LK;
    public final cb LL;
    public final c68.cq LM;
    public final g39.g LN;
    public final i71.f LP;
    public final e37.bb LQ;
    public final e73.b2 LR;
    public final e59.h LS;
    public final ct8 LT;
    public final g74.n LV;
    public final cq8 LW;
    public final h70.s LX;
    public final cq3 LZ;
    public final fw M0;
    public final e32.m3 M1;
    public final e92.lp M2;
    public final g12.j M3;
    public final g36.r M4;
    public final i63.f1 M5;
    public final e75.h M6;
    public final bn1 M7;
    public final e81.kq M8;
    public final dg3 M9;
    public final d68.dm MB;
    public final f60.fx MC;
    public final e36.bl MD;
    public final i09.b MF;
    public final e75.n MG;
    public final p51.p MH;
    public final d39.j MJ;
    public final dg7 MK;
    public final e92.cr ML;
    public final e92.cj MM;
    public final p51.p MN;
    public final e32.k6 MP;
    public final nv MQ;
    public final h69.l MR;
    public final g41.g MS;
    public final g42.bk MT;
    public final i66.k MV;
    public final h93.bs MW;
    public final e78.b0 MX;
    public final dn3 MZ;
    public final cw7 N0;
    public final bj0 N1;
    public final g35.j N2;
    public final k64.n N3;
    public final d54.m1 N4;
    public final d54.b8 N5;
    public final p93.cf N6;
    public final e92.lw N7;
    public final e52.fk N8;
    public final j20.bl N9;
    public final e92.kh NB;
    public final e92.kh NC;
    public final p51.p ND;
    public final p51.p NF;
    public final p51.p NG;
    public final b50 NH;
    public final p93.cf NJ;
    public final long NK;
    public final boolean NL;
    public final HashMap NM;
    public final e76.z NN;
    public final e92.lh NP;
    public final h9.cj NQ;
    public final p90.cx NR;
    public final e33.j NS;
    public final h9.cj NT;
    public final h9.cj NV;
    public final h9.cj NW;
    public final h9.cj NX;
    public final h9.cj NZ;
    public final h9.cj P0;
    public final h9.b3 P1;
    public final h9.b3 P2;
    public final h9.cj P3;
    public final h9.cj P4;
    public final h9.cj P5;
    public final p51.p P6;
    public boolean P7;
    public boolean P8;
    public final p51.p P9;
    public final p96.f PB;
    public final g12.s PC;
    public final g12.s PD;
    public final pl PF;
    public final h9.cj PG;
    public final List PH;
    public final List PJ;
    public final h9.cj PK;
    public final h9.cj PL;
    public final h9.cj PM;
    public boolean PN;
    public final k26.b PP;
    public final boolean PQ;
    public final ArrayList PR;
    public final h9.cj PS;
    public final h9.cj PT;
    public final e92.bk PV;
    public final e92.br PW;
    public final c09.b6 PX;
    public final e92.f8 PZ;
    public final d38.gg Q0;
    public final b89.b Q1;
    public final e92.dl Q2;
    public final c09.b6 Q3;
    public final c26.t Q4;
    public final h7 Q5;
    public e21.k Q6;
    public final e92.gn Q7;
    public final d54.r3 Q8;
    public final b04.f Q9;
    public final boolean QB;
    public p90.cx QC;
    public final e56.p QD;
    public final e56.bc_ QF;
    public final e62.f QG;
    public final e62.r QH;
    public final String QJ;
    public final e62.m QK;
    public final e93.k QL;
    public final e93.b1 QM;
    public final e73.r QN;
    public final t9 QP;
    public final g45.m QQ;
    public final p92.k QR;
    public final hs QS;
    public final p92.k QT;
    public final p92.k QV;
    public final p92.k QW;
    public final d54.c1 QX;
    public final h9.cf QZ;
    public final e48.c1 R0;
    public final d54.w5 R1;
    public final d94.c3 R2;
    public final e47.f R3;
    public final e92.h0 R4;
    public final e92.hm R5;
    public final e64.w R6;
    public final p51.h R7;
    public final p51.h R8;
    public final p51.h R9;
    public final p51.h RB;
    public final h9.cj RC;
    public boolean RD;
    public final dh6 RF;
    public final LinkedHashSet RG;
    public final LinkedHashSet RH;
    public final LinkedHashSet RJ;
    public final h9.cj RK;
    public final e92.gv RL;
    public final h9.cj RM;
    public final e92.x RN;
    public final String RP;
    public final String RQ;
    public final p51.h RR;
    public final int RS;
    public final g10.d RT;
    public final h9.b3 RV;
    public final h9.b3 RW;
    public final h9.b3 RX;
    public final h9.b3 RZ;
    public final c09.b6 S0;
    public final h9.b3 S1;
    public final h9.b3 S2;
    public final h9.b3 S3;
    public final boolean S4;
    public final e98.x S5;
    public final h9.b3 S6;
    public final boolean S7;
    public final j4.x S8;
    public final j4.x S9;
    public final j4.x SB;
    public final h9.cj SC;
    public final h9.cj SD;
    public final h9.cj SF;
    public final h9.cj SG;
    public final h9.cj SH;
    public f88.pg SJ;
    public Map SK;
    public final j4.x SL;
    public final p51.p SM;
    public final p51.p SN;
    public final h9.b3 SP;
    public final h9.b3 SQ;
    public p51.k SR;
    public final p51.p SS;
    public final h9.b3 ST;
    public final h9.b3 SV;
    public final h9.cj SW;
    public final h9.cj SX;
    public Long SZ;
    public final p92.k T0;
    public final p92.k T1;
    public final b64.q T2;
    public final h9.b3 T3;
    public final e92.j6 T4;
    public final h9.cj T5;
    public final boolean T6;
    public final p51.p T7;
    public final h9.b3 T8;
    public final h9.cj T9;
    public final h9.cj TB;
    public final h9.b3 TC;
    public final h9.b3 TD;
    public final h9.b3 TF;
    public final h9.b3 TG;
    public final h9.b3 TH;
    public final h9.b3 TJ;
    public final g10.d TK;
    public final g10.d TL;
    public final g10.d TM;
    public final e36.c4 TN;
    public final e36.c4 TP;
    public final e36.c4 TQ;
    public final e36.c4 TR;
    public boolean TS;
    public boolean TT;
    public final e36.c4 TV;
    public final h9.cf TW;
    public final h9.cj TX;
    public final h9.cj TZ;
    public final h9.cj V0;
    public final g10.d V1;
    public final g10.d V2;
    public final h9.cj V3;
    public final h9.b3 V4;
    public final h9.b3 V5;
    public final h9.b3 V6;
    public final h9.b3 V7;
    public final h9.b3 V8;
    public final h9.b3 V9;
    public final h9.b3 VB;
    public final h9.b3 VC;
    public final h9.b3 VD;
    public final h9.b3 VF;
    public final h9.b3 VG;
    public final h9.cj VH;
    public final ht VJ;
    public final ht VK;
    public final h9.b3 VL;
    public final b64.q VM;
    public final h9.b3 VN;
    public final h9.b3 VP;
    public final h9.cf VQ;
    public final h9.b3 VR;
    public final h9.b3 VS;
    public final h9.b3 VT;
    public final h9.b3 VV;
    public final h9.b3 VW;
    public final h9.b3 VX;
    public final h9.b3 VZ;
    public final g10.d W0;
    public final e92.jc W1;
    public final b04.f W2;
    public final h9.b3 W3;
    public final h9.b3 W4;
    public final h9.b3 W5;
    public final e92.l4 W6;
    public final h9.cj W7;
    public final h9.cj W8;
    public boolean W9;
    public final h9.cf WB;
    public final h9.cj WC;
    public boolean WD;
    public boolean WF;
    public final p51.p WG;
    public final boolean WH;
    public boolean WJ;
    public final d56 WK;
    public boolean WL;
    public final bg6 WM;
    public final e57.k WN;
    public final h9.b3 WP;
    public final e85.b6 WQ;
    public final e85.v WR;
    public final e85.g WS;
    public final h9.cj WT;
    public final e60.g WV;
    public final e92.bz WW;
    public final f86.b WX;
    public IdentityHashMap WZ;
    public cm4 X0;
    public final d78 X1;
    public final m06.d X2;
    public final bh9 X3;
    public final boolean X4;
    public final e92.z X5;
    public final h9.cj X6;
    public final e89.ht X7;
    public final e89.wh X8;
    public final e89.m8 X9;
    public final e89.gj XB;
    public final h9.b3 XC;
    public final h9.b3 XD;
    public final h9.b3 XF;
    public final LinkedHashMap XG;
    public final m6 XH;
    public final e89.tk XJ;
    public final e89.z3 XK;
    public final jp XL;
    public final h9.b3 XM;
    public final b76.v XN;
    public final e92.dx XP;
    public final mh XQ;
    public final h9.b3 XR;
    public final e92.hk XS;
    public final j6 XT;
    public final h9.cj XV;
    public final h9.b3 XW;
    public final b64.q XX;
    public final e89.dt XZ;
    public final jz Z0;
    public final e92.b6 Z1;
    public final e92.hz Z2;
    public c30 Z3;
    public final boolean Z4;
    public c30 Z5;
    public boolean Z6;
    public final e89.qn Z7;
    public final h9.b3 Z8;
    public final h9.b3 Z9;
    public final h9.b3 ZB;
    public final h9.b3 ZC;
    public final km ZD;
    public final hl ZF;
    public final hl ZG;
    public final d45.bx ZH;
    public final h9.b3 ZJ;
    public final h9.b3 ZK;
    public final h9.b3 ZL;
    public final h9.b3 ZM;
    public final m06.d ZN;
    public final d37.bp ZP;
    public final d45.bx ZQ;
    public final e89.x ZR;
    public final ks ZS;
    public final e92.jw ZT;
    public final g10.d ZV;
    public final p51.h ZW;
    public final b64.q ZX;
    public final b76.v ZZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:126:0x1252  */
    /* JADX WARN: Code duplicated, block: B:224:0x1ac0  */
    /* JADX WARN: Code duplicated, block: B:270:0x1c8b  */
    /* JADX WARN: Code duplicated, block: B:276:0x1cb0  */
    /* JADX WARN: Code duplicated, block: B:284:0x1ed4  */
    /* JADX WARN: Code duplicated, block: B:289:0x1eee  */
    /* JADX WARN: Code duplicated, block: B:52:0x0618  */
    /* JADX WARN: Code duplicated, block: B:85:0x09fb  */
    /* JADX WARN: Code duplicated, block: B:96:0x0e3e  */
    /* JADX WARN: Code duplicated, block: B:9:0x01f3  */
    /* JADX WARN: Multi-variable type inference failed */
    public mm(b50 b50Var, cs5 cs5Var, l58.n nVar, cq5 cq5Var, g74.b0 b0Var, boolean z, g66.bg bgVar, g67.h hVar, f fVar, i33.bx bxVar, g67.bv bvVar, e75.t tVar, e75.g gVar, e75.b0 b0Var2, e89.c1 c1Var, g66.b2 b2Var, g62.c cVar, g73.b bVar, c84.c cVar2, c84.bj bjVar, j04.k kVar, e67.s sVar, h95.n nVar2, h95.bv bvVar2, zt ztVar, e81.f7 f7Var, e81.ks ksVar, e62.g gVar2, e93.d dVar, e93.b0 b0Var3, e62.p pVar, h68.b bVar2, g64.k kVar2, f04.bl blVar, d39.bm bmVar, d54.m2 m2Var, g12.z zVar, d89.h5 h5Var, g21.k kVar3, c68.b1 b1Var, c72.bb bbVar, i33.b1 b1Var2, i33.z zVar2, c72.f fVar2, g45.b0 b0Var4, g48.k kVar4, j73.bg bgVar2, h32.f fVar3, f62.h2 h2Var, f86.k kVar5, s0 s0Var, d89.d0 d0Var, j16.q qVar, e64.f fVar4, k12.v vVar, e41.c cVar3, k08.bk bkVar, g29.d dVar2, g39.b7 b7Var, h56.c cVar4, e81.bk bkVar2, k40.z zVar3, g69.b bVar3, c97 c97Var, br6 br6Var, e60.h hVar2, cc7 cc7Var, g68.b bVar4, i08.c cVar5, g20.b bVar5, bq3 bq3Var, e56.q qVar2, h29.b7 b7Var2, e81.c2 c2Var, f02.b1 b1Var3, bg9 bg9Var, k09.p6 p6Var, k09.br brVar, List list, cb cbVar, c68.cq cqVar, g67.b6 b6Var, f02.b bVar6, g39.g gVar3, i71.f fVar5, e37.bb bbVar2, e73.b2 b2Var2, e59.h hVar3, ct8 ct8Var, g74.n nVar3, cq8 cq8Var, h70.s sVar2, cq3 cq3Var, fw fwVar, e32.m3 m3Var, e92.lp lpVar, g12.j jVar, e48.b5 b5Var, g36.r rVar, i63.f1 f1Var, e75.h hVar4, bn1 bn1Var, e81.kq kqVar, dg3 dg3Var, d68.dm dmVar, f60.fx fxVar, e36.bl blVar2, i09.b bVar7, e75.n nVar4, p51.p pVar2, d39.j jVar2, dg7 dg7Var, e92.cr crVar, e92.cj cjVar, p51.p pVar3, e32.k6 k6Var, e92.fl flVar, p51.p pVar4, nv nvVar, k07.dw dwVar, h69.l lVar, e92.j4 j4Var, g66.l lVar2, g41.g gVar4, g42.bk bkVar3, i66.k kVar6, h93.bs bsVar, e78.b0 b0Var5, dn3 dn3Var, e85.b2 b2Var3, e85.l lVar3, p51.p pVar5, e76.b1 b1Var4, cw7 cw7Var, e92.hw hwVar, bj0 bj0Var, g35.j jVar3, k64.n nVar5, d54.m1 m1Var, d54.b8 b8Var, p93.cf cfVar, e92.lw lwVar, e52.fk fkVar, j20.bl blVar3, e92.kh khVar, e92.kh khVar2, p51.p pVar6, m2 m2Var2, p51.p pVar7, p51.p pVar8) {
        boolean z8;
        Object next;
        k26.b bVar8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        cc9 cc9Var;
        boolean z15;
        boolean zBooleanValue;
        boolean z16;
        boolean z17;
        e89.g4 g4Var;
        boolean z18;
        e89.z3 z3VarG6;
        super(jVar);
        h9.bs bsVar2 = h9.bs.CL;
        this.CG = cs5Var;
        this.CH = b0Var;
        this.CJ = z;
        this.CK = bgVar;
        this.CL = hVar;
        this.CM = bxVar;
        this.CN = tVar;
        this.CP = gVar;
        this.JX = b0Var2;
        this.JZ = b2Var;
        this.K0 = cVar;
        this.K1 = bVar;
        this.K2 = cVar2;
        this.K3 = bjVar;
        this.K4 = kVar;
        this.K5 = sVar;
        this.K6 = nVar2;
        this.K7 = bvVar2;
        this.K8 = f7Var;
        this.K9 = ksVar;
        this.KB = b0Var3;
        this.KC = pVar;
        this.KD = bVar2;
        this.KF = kVar2;
        this.KG = blVar;
        this.KH = zVar;
        this.KJ = h5Var;
        this.KK = kVar3;
        this.KL = b1Var;
        this.KM = bbVar;
        this.KN = b1Var2;
        this.KP = zVar2;
        this.KQ = fVar2;
        this.KR = b0Var4;
        this.KS = bgVar2;
        this.KT = fVar3;
        this.KV = h2Var;
        this.KW = kVar5;
        this.KX = s0Var;
        this.KZ = d0Var;
        this.L0 = qVar;
        this.L1 = vVar;
        this.L2 = cVar3;
        this.L3 = bkVar;
        this.L4 = dVar2;
        this.L5 = b7Var;
        this.L6 = cVar4;
        this.L7 = zVar3;
        this.L8 = bVar3;
        this.L9 = bVar4;
        this.LB = cVar5;
        this.LC = bVar5;
        this.LD = bq3Var;
        this.LF = b7Var2;
        this.LG = c2Var;
        this.LH = p6Var;
        this.LJ = brVar;
        this.LK = list;
        this.LL = cbVar;
        this.LM = cqVar;
        this.LN = gVar3;
        this.LP = fVar5;
        this.LQ = bbVar2;
        this.LR = b2Var2;
        this.LS = hVar3;
        this.LT = ct8Var;
        this.LV = nVar3;
        this.LW = cq8Var;
        this.LX = sVar2;
        this.LZ = cq3Var;
        this.M0 = fwVar;
        this.M1 = m3Var;
        this.M2 = lpVar;
        this.M3 = jVar;
        this.M4 = rVar;
        this.M5 = f1Var;
        this.M6 = hVar4;
        this.M7 = bn1Var;
        this.M8 = kqVar;
        this.M9 = dg3Var;
        this.MB = dmVar;
        this.MC = fxVar;
        this.MD = blVar2;
        this.MF = bVar7;
        this.MG = nVar4;
        this.MH = pVar2;
        this.MJ = jVar2;
        this.MK = dg7Var;
        this.ML = crVar;
        this.MM = cjVar;
        this.MN = pVar3;
        this.MP = k6Var;
        this.MQ = nvVar;
        this.MR = lVar;
        this.MS = gVar4;
        this.MT = bkVar3;
        this.MV = kVar6;
        this.MW = bsVar;
        this.MX = b0Var5;
        this.MZ = dn3Var;
        this.N0 = cw7Var;
        this.N1 = bj0Var;
        this.N2 = jVar3;
        this.N3 = nVar5;
        this.N4 = m1Var;
        this.N5 = b8Var;
        this.N6 = cfVar;
        this.N7 = lwVar;
        this.N8 = fkVar;
        this.N9 = blVar3;
        this.NB = khVar;
        this.NC = khVar2;
        this.ND = pVar6;
        this.NF = pVar7;
        this.NG = pVar8;
        b50 b50VarBD = cz.BD(b50Var);
        this.NH = b50VarBD;
        this.NJ = b50VarBD.BS ? bvVar.D : null;
        this.NK = this.K0.B();
        if (b50Var.B instanceof k26.d) {
            z8 = b50Var.F();
        }
        this.NL = z8;
        HashMap map = new HashMap();
        this.NM = map;
        byte b = 27;
        byte b44 = 5;
        byte b56 = 28;
        this.NN = b1Var4.B(new kr(map, (byte) 27), new j3(this, (byte) 22), new hh(this, (byte) 7), new hp(this, (byte) 24), new hr(this, (byte) 25), new hs(this, b44), new kr(this, (byte) 28), new hs(this, (byte) 17), new lj(this, (byte) 9), new kr(this, (byte) 25), new kr(this, (byte) 26), new hs(this, b56), new ht(this, (byte) 10), new d55.k9(lVar2, (byte) 1));
        byte b78 = 23;
        this.NP = new e92.lh(new d93.b6((Object) this.K0, b56, (byte) 0), new ht(this, b78), new hv(this, b44), new hm(this, (byte) 21), new d94.c3(this.KV, (byte) 7), new d93.b6(this, (byte) 29), new hr(this, (byte) 3), new hv(this, b78));
        Boolean bool = Boolean.FALSE;
        this.NQ = h9.j.BH(bool);
        Object[] objArr = 0;
        byte b88 = 2;
        this.NR = p90.b9.BF(this.CF, null, 2, new jr(this, null, (byte) 16), 1);
        this.NS = new e33.j();
        this.NT = h9.j.BH(bool);
        this.NV = h9.j.BH(null);
        byte b100 = 26;
        this.NW = h9.j.BH(new d37.db(b100));
        this.NX = h9.j.BH(new d37.db(b100));
        this.NZ = h9.j.BH(new d37.db(b100));
        byte b101 = 25;
        this.P0 = h9.j.BH(new d68.hd(b101));
        this.P1 = h9.dl.B(bsVar2, new jf(this, (byte) 19));
        this.P2 = h9.dl.B(bsVar2, new jf(this, b));
        this.P3 = h9.j.BH(bool);
        this.P4 = h9.j.BH(bool);
        p52.bc_ bc_Var = p52.bc_.CF;
        this.P5 = h9.j.BH(bc_Var);
        this.P6 = p51.j.D(new hh(this, (byte) 6));
        this.P9 = p51.j.D(new hh(this, (byte) 15));
        p96.f fVarB = g12.f.B(this.M3);
        this.PB = fVarB;
        this.PC = new g12.s(fVarB, this.M3.D(), new fs((byte) 24));
        this.PD = new g12.s(this.CF, new fs(b101), b88);
        p93.v.BF(p93.v.BG(this.M5.F, new jw(this, 0 == true ? 1 : 0)), this.CF);
        p93.v.BF(p93.v.BG(this.M5.H, new jw(this, (byte) 1)), this.CF);
        p93.v.BF(p93.v.BG(this.M6.C, new jw(this, b88)), this.CF);
        pl plVarZC = ZC(nVar);
        this.PF = plVarZC;
        String strR = plVarZC.R();
        this.PG = h9.j.BH((strR == null || !((g69.k) this.L8).B()) ? null : strR);
        List listF = this.NH.BL;
        listF = listF.isEmpty() ? plVarZC.F() : listF;
        this.PH = listF;
        List listD = this.NH.D();
        listF = listD.isEmpty() ? listF : listD;
        this.PJ = listF;
        this.PK = h9.j.BH(this.NH.BM);
        this.PL = h9.j.BH(this.NH.BN);
        this.PM = h9.j.BH(this.NH.BN);
        String str = (String) plVarZC.W("startedFrom");
        if (str == null) {
            bVar8 = this.NH.CH;
        } else {
            p52.d dVar3 = new p52.d(k26.b.CK, objArr == true ? 1 : 0);
            do {
                next = null;
                if (!dVar3.hasNext()) {
                    break;
                } else {
                    next = dVar3.next();
                }
            } while (!p70.q.H(((k26.b) next).name(), str));
            bVar8 = (k26.b) next;
        }
        this.PP = bVar8;
        this.PQ = plVarZC.G();
        this.PR = plVarZC.C();
        int i = bVar8 != null ? k9.B[bVar8.ordinal()] : -1;
        if (i != -1) {
            z10 = true;
            if (i != 1) {
                if (i != 2 && i != 3) {
                    o80.k.X();
                    throw null;
                }
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (!listF.isEmpty() || z10) {
            this.N1.B(this.NH.C());
        }
        this.PS = h9.j.BH(bool);
        this.PT = h9.j.BH(bool);
        e92.bk bkVar4 = new e92.bk(this.NH, plVarZC.L(), this.M1, this.LS, this.KL);
        this.PV = bkVar4;
        b50 b50Var2 = this.NH;
        Boolean boolK = plVarZC.K();
        Boolean bool2 = Boolean.TRUE;
        e92.br brVar2 = new e92.br(b50Var2, p70.q.H(boolK, bool2), p70.q.H(plVarZC.J(), bool2), this.M9, bkVar4, this.LS, new hm(this, (byte) 25));
        this.PW = brVar2;
        c09.b6 b6Var2 = new c09.b6(this.NH, this.M7, this.CF, brVar2, new m2(this, (byte) 2), new m2(this, (byte) 3));
        this.PX = b6Var2;
        byte b102 = 7;
        e92.f8 f8Var = new e92.f8(this.NH, b6Var2, new hn(this, b102), new hn(this, (byte) 18));
        this.PZ = f8Var;
        flVar.D(new k1(this));
        byte b103 = 23;
        byte b104 = 15;
        this.Q0 = new d38.gg(this.CG, f8Var, this.CF, this.M3, this.K5, this.K6, this.K1, new hp(this, (byte) 0), this.K0, new hp(this, (byte) 11), this.KX.H(), new hp(this, b103), new hq(this, (byte) 4), new hq(this, b104), new hq(this, (byte) 26), new hr(this, b102), new hr(this, b104));
        this.Q1 = new b89.b(new kl(this, (byte) 2), new hr(this, (byte) 20));
        this.Q2 = new e92.dl(f8Var, brVar2, this.M4, new hr(this, (byte) 21), new hr(this, (byte) 22), new hr(this, b103));
        c09.b6 b6Var3 = new c09.b6(this.NH, this.CK, bkVar4, brVar2, b6Var2, f8Var);
        this.Q3 = b6Var3;
        this.Q4 = new c26.t(b6Var3, new d93.b6(this.L4, (byte) 22));
        this.Q5 = Z3();
        this.Q7 = ZB();
        this.Q8 = new d54.r3(this.PF.D(), this.PF.B());
        this.Q9 = new b04.f((byte) 18);
        if (this.NH.T) {
            z11 = true;
        } else {
            z11 = false;
            if (this.PW.C() && this.PF.B7) {
                z11 = true;
            }
        }
        this.QB = z11;
        e56.p pVarZ6 = Z6(qVar2);
        this.QD = pVarZ6;
        this.QF = qVar2.C(pVarZ6, new hr(this, (byte) 24), new hr(this, (byte) 26), new hr(this, b), new hr(this, (byte) 28), this.CF);
        ph phVarM = this.PF.M();
        String str2 = phVarM != null ? phVarM.B : this.NH.C;
        k32.dn dnVarB = str2 != null ? k32.dn.B(str2) : null;
        byte b105 = 8;
        byte b106 = 1;
        this.QG = gVar2.B(b6Var3, dnVarB != null ? dnVarB.B : null, new lj(this, b105), new hr(this, (byte) 29), new hs(this, b106), new hj(this, (byte) 14), this.CF);
        this.QH = new e62.r(this.KL);
        String strB = cq5Var.B(this.NH.C());
        this.QJ = strB;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        this.QK = new e62.m(b6Var3, strB, new hs(this, (byte) 2), new m7(this, null, b106), this.L1, this.CF, new hs(this, (byte) 3), new hs(this, (byte) 4));
        e93.k kVar7 = new e93.k(this.KK);
        this.QL = kVar7;
        e93.b1 b1VarPD = PD();
        byte b107 = 6;
        b1VarPD = b1VarPD == null ? new c63.d(b6Var3, new d94.c3(kVar7, (byte) 6), new m7(this, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0)) : b1VarPD;
        this.QM = b1VarPD;
        this.QN = new e73.r(b1VarPD, dVar, this.CF);
        this.QP = tc.B(this.KL, this.L4, this.K0, this.KK, this.KR, kVar4, this.M3, this.CF, b97.BL(VS()), new kr(pVarZ6, (byte) 4), bkVar2.C(this.NH.C()), this.PW.C() ? bkVar2.D(this.NH.C()) : null, new d68.k1((Object) this, (Object) m2Var2, (byte) 9), new hs(this, b107), this.KX.F());
        this.QQ = new g45.m("chatScreenNetworkApply");
        this.QR = i3.b.J();
        this.QS = new hs(this, b102);
        p92.k kVarJ = i3.b.J();
        this.QT = kVarJ;
        this.QV = i3.b.J();
        this.QW = i3.b.J();
        this.QX = new d54.c1((byte) 1);
        this.QZ = h9.j.B1(0);
        this.R0 = b5Var.B(this.NH.C(), new hs(this, b105), this.CF, 1, i02.fg.G(), new hs(this, (byte) 10));
        this.R1 = new d54.w5();
        this.R2 = new d94.c3(g10.b.B(new hs(this, (byte) 11)), (byte) 4);
        this.R3 = new e47.f(this.L3, this.CF, new d54.b32(this, (byte) 22));
        e92.h0 h0Var = new e92.h0();
        h0Var.C(this.PF.P());
        this.R4 = h0Var;
        this.R5 = new e92.hm(this.NH.C());
        this.R6 = Z7(fVar4);
        byte b108 = 12;
        this.R7 = p51.j.C(3, new hs(this, b108));
        this.R8 = p51.j.C(3, new hs(this, (byte) 13));
        this.R9 = p51.j.C(3, new hs(this, (byte) 14));
        this.RB = p51.j.C(3, new hs(this, (byte) 15));
        g62.c cVar6 = this.K0;
        p80.n nVarF = cVar6.F();
        p80.h hVar5 = p80.j.CG;
        this.RC = h9.j.BH(m90.kb.BD(nVarF.J(p80.l.W(cVar6.C(), p80.m.MINUTES)), q02.b3.C));
        this.RF = new dh6(new hs(this, (byte) 16), new hs(this, (byte) 18));
        this.RG = new LinkedHashSet();
        this.RH = new LinkedHashSet();
        this.RJ = new LinkedHashSet();
        this.RK = h9.j.BH(bool);
        this.PV.C();
        pd.BN(this);
        c97Var.B();
        this.RL = new e92.gv(bVar6, b6Var, this.NH.C(), this.KH, kVarJ, new hs(this, (byte) 19), new hs(this, (byte) 21), new lj(this, (byte) 4));
        this.RM = h9.j.BH(null);
        byte b109 = 23;
        this.RN = new e92.x(this.Q3, new d48.ct(bVar6, (byte) 2), new d54.bf2(bVar6, b109), new d93.b6(bVar6, (byte) 5), this.CL, this.KJ, b1Var3, new hs(this, (byte) 22), new hs(this, b109), new hs(this, (byte) 24), new hs(this, (byte) 25));
        this.RP = this.NH.C();
        k26.g gVar5 = this.NH.B;
        k26.c cVar7 = gVar5 instanceof k26.c ? (k26.c) gVar5 : null;
        this.RQ = cVar7 != null ? k26.h.B2(cVar7) : null;
        byte b110 = 26;
        this.RR = p51.j.C(3, new hs(this, b110));
        this.RS = fVar.B();
        byte b111 = 27;
        this.RT = g10.b.C(new hs(this, b111));
        byte b112 = 29;
        this.RV = h9.dl.C(new hs(this, b112));
        this.RW = h9.dl.B(bsVar2, new ht(this, (byte) 1));
        this.RX = h9.dl.C(new ht(this, (byte) 2));
        this.RZ = h9.dl.B(bsVar2, new ht(this, (byte) 3));
        this.S0 = this.NH.C2;
        byte b113 = 4;
        this.S1 = h9.dl.B(bsVar2, new kl(this, b113));
        this.S2 = h9.dl.B(bsVar2, new ht(this, b113));
        this.S3 = h9.dl.C(new ht(this, (byte) 5));
        g21.k kVar8 = this.KX.B;
        b64.C.getClass();
        boolean zN = g21.p.N(kVar8, b64.CL());
        this.S4 = zN;
        e98.x xVarZG = null;
        if (zN && !this.PZ.F().LX) {
            xVarZG = ZG();
        }
        this.S5 = xVarZG;
        this.S6 = h9.dl.B(bsVar2, new ht(this, (byte) 6));
        if (!this.KX.D()) {
            z12 = xVarZG != null;
        }
        this.S7 = z12;
        j4.x xVarBF = h9.j.BF();
        this.S8 = xVarBF;
        xVarBF = z12 ? h9.j.BF() : xVarBF;
        this.S9 = xVarBF;
        this.SB = xVarZG != null ? h9.j.BF() : xVarBF;
        this.SC = h9.j.BH(bool);
        this.SD = h9.j.BH(null);
        this.SF = h9.j.BH(null);
        this.SG = h9.j.BH(null);
        this.SH = h9.j.BH(p52.b9.CF);
        this.SJ = f88.pg.D;
        this.SK = p52.bb.CF;
        this.SL = h9.j.BF();
        this.SM = p51.j.D(new ht(this, (byte) 7));
        this.SN = p51.j.D(new ht(this, (byte) 8));
        this.SP = h9.dl.C(new ht(this, (byte) 9));
        this.SQ = h9.dl.C(new ht(this, b108));
        this.SS = p51.j.D(new ht(this, (byte) 13));
        this.ST = h9.dl.B(bsVar2, new ht(this, (byte) 14));
        this.SV = h9.dl.C(new ht(this, (byte) 15));
        this.PW.L();
        this.SW = h9.j.BH(bool);
        this.SX = h9.j.BH(null);
        this.T0 = i3.b.J();
        this.T1 = i3.b.J();
        byte b114 = 17;
        this.T2 = new b64.q(this.RP, this.KL, new lj(this, b114), new ht(this, (byte) 16), new m2(this, (byte) 7));
        this.T3 = h9.dl.C(new ht(this, b114));
        byte b115 = 20;
        this.T4 = new e92.j6(this.Q3, new ht(this, (byte) 18), new ht(this, (byte) 19), new ht(this, b115), new ht(this, (byte) 21), new ht(this, (byte) 24), new ht(this, (byte) 25), new ht(this, b110), new ht(this, b111), new ht(this, (byte) 28), new ht(this, b112), new hv(this, (byte) 0), new hv(this, (byte) 1), new hv(this, (byte) 2));
        this.T5 = h9.j.BH(bool);
        this.T6 = this.K8.C2(this.RP);
        this.T7 = p51.j.D(new hv(this, (byte) 4));
        this.T8 = h9.dl.C(new j8(this, (byte) 18));
        this.T9 = h9.j.BH(null);
        this.TB = h9.j.BH(bool);
        this.TC = h9.dl.B(bsVar2, new jf(this, (byte) 3));
        byte b116 = 11;
        this.TD = h9.dl.B(bsVar2, new jf(this, b116));
        byte b117 = 21;
        this.TF = h9.dl.C(new jf(this, b117));
        byte b118 = 28;
        this.TG = h9.dl.C(new jf(this, b118));
        byte b119 = 6;
        this.TH = h9.dl.B(bsVar2, new kl(this, b119));
        byte b120 = 2;
        this.TJ = h9.dl.B(bsVar2, new lj(this, b120));
        this.TK = g10.b.B(new hh(this, (byte) 5));
        byte b121 = 12;
        this.TL = g10.b.B(new hh(this, b121));
        this.TM = g10.b.B(new hh(this, b115));
        byte b122 = 0;
        this.TN = new e36.c4(new hm(this, b122), 3);
        byte b123 = 10;
        this.TP = new e36.c4(new hm(this, b123), 2);
        this.TQ = new e36.c4(new hn(this, b122), 1);
        this.TR = new e36.c4(true, true, new hn(this, b123));
        byte b124 = 26;
        this.TV = new e36.c4(new d37.db(b124), 2);
        this.TW = h9.j.B1(0);
        this.TX = h9.j.BH(null);
        this.TZ = h9.j.BH(bool);
        this.V0 = h9.j.BH(null);
        this.V1 = g10.b.B(new hn(this, b117));
        this.V2 = g10.b.B(new hp(this, b120));
        this.V3 = h9.j.BH(bool);
        this.V4 = h9.dl.B(bsVar2, new lj(this, (byte) 5));
        this.V5 = h9.dl.B(bsVar2, new hp(this, b121));
        byte b125 = 22;
        this.V6 = h9.dl.B(bsVar2, new hp(this, b125));
        this.V7 = h9.dl.C(new hq(this, b120));
        this.V8 = h9.dl.C(new hq(this, b121));
        this.V9 = h9.dl.C(new hq(this, b125));
        this.VB = h9.dl.C(new hr(this, b121));
        byte b126 = 19;
        this.VC = h9.dl.B(bsVar2, new hr(this, b126));
        this.VD = h9.dl.B(bsVar2, new hs(this, b122));
        byte b127 = 9;
        this.VF = h9.dl.B(bsVar2, new hs(this, b127));
        this.VG = h9.dl.B(bsVar2, new hs(this, b115));
        this.VH = h9.j.BH(null);
        this.VJ = new ht(this, b122);
        this.VK = new ht(this, b116);
        this.VL = h9.dl.B(bsVar2, new ht(this, b125));
        byte b128 = 3;
        byte b129 = 13;
        this.VM = new b64.q(this.CF, new d93.b6(this.K0, (byte) 9), new hv(this, b128), new hv(this, b129));
        this.VN = h9.dl.B(bsVar2, new hw(this, b128));
        this.VP = h9.dl.B(bsVar2, new hw(this, b129));
        this.VQ = h9.j.B1(0);
        byte b130 = 22;
        this.VR = h9.dl.B(bsVar2, new hw(this, b130));
        byte b131 = 7;
        this.VS = h9.dl.C(new kl(this, b131));
        this.VT = h9.dl.C(new hx(this, (byte) 1));
        byte b132 = 11;
        this.VV = h9.dl.C(new hx(this, b132));
        this.VW = h9.dl.B(bsVar2, new hx(this, b130));
        this.VX = h9.dl.B(bsVar2, new hx(this, b118));
        this.VZ = h9.dl.B(bsVar2, new j2(this, b127));
        this.W0 = g10.b.B(new j2(this, b126));
        this.W1 = new e92.jc(this.RP, ztVar, new j2(this, (byte) 27), new j3(this, b119), new j3(this, b129), new j3(this, (byte) 21), new lj(this, b132));
        this.W2 = new b04.f((byte) 16);
        this.W3 = h9.dl.C(new j3(this, (byte) 23));
        this.W4 = h9.dl.B(bsVar2, new j5(this, b122));
        this.W5 = h9.dl.C(new j5(this, b123));
        this.CN.H();
        this.CN.X();
        this.W6 = ZH();
        this.W7 = h9.j.BH(new f60.g6(null, 0, false, null, 15));
        this.W8 = h9.j.BH(null);
        this.WB = h9.j.B1(0);
        this.WC = h9.j.BH(null);
        this.WG = p51.j.D(new j5(this, (byte) 17));
        if (h95.cr.B) {
            z13 = g21.p.N(this.KX.B, b64.C4());
        }
        this.WH = z13;
        this.WK = new d56(this.CF, new j5(this, b124), new j6(this, (byte) 4));
        this.WM = ZJ(br6Var);
        byte b133 = 25;
        this.WN = new e57.k(this.Q3, bmVar, this.CF, this.KH, this.QT, new kc(this, b131), this.K8.B5, n2.M(this.KZ, this.K8, this.L0, this.M7, this.RP), this.T0, new d54.n7(m2Var, b133), new j7(this, b133), new j8(this, (byte) 6));
        this.WP = h9.dl.C(new j8(this, (byte) 17));
        j8 j8Var = new j8(this, (byte) 29);
        lj ljVar = new lj(this, b129);
        byte b134 = 10;
        byte b135 = 21;
        byte b136 = 2;
        e85.b6 b6Var4 = new e85.b6(j8Var, b2Var3, ljVar, new j9(this, b134), new j9(this, b135), new jb(this, b136), this.CF);
        this.WQ = b6Var4;
        this.WR = new e85.v(new lj(this, (byte) 7), new jb(this, (byte) 11), new jb(this, (byte) 18), lVar3, new jb(this, b135), new kt(this, (byte) 1), new jz(this, (byte) 4), this.CF);
        byte b137 = 27;
        this.WS = new e85.g(this.RP, new kl(this, (byte) 5), new jb(this, (byte) 25), new jb(this, b137), new jf(this, b136), new jf(this, (byte) 6), b6Var4.F, new kt(this, (byte) 0), new kr(this, 0 == true ? 1 : 0, (byte) 3), new d37.bp(pVar5, this, b137), this.CF);
        this.WT = h9.j.BH(null);
        kl klVar = new kl(this, (byte) 0);
        kl klVar2 = new kl(this, (byte) 1);
        byte b138 = 7;
        jf jfVar = new jf(this, b138);
        j6 j6Var = new j6(this, b138);
        byte b139 = 8;
        byte b140 = 9;
        e60.g gVarB = hVar2.B(klVar, klVar2, jfVar, j6Var, new jf(this, b139), new j6(this, b139), new j6(this, b140), this.CF, this.KH);
        this.WV = gVarB;
        this.WW = new e92.bz(this.Q3, this.PX, this.CF, new lj(this, (byte) 3), this.CN, new jf(this, b140), this.CP, this.JX, this.MD, new jf(this, b134), gVarB, new jf(this, (byte) 12), this.MG, new jf(this, (byte) 13), new jf(this, (byte) 14), new d93.b6(this, (byte) 23));
        this.WX = this.KW.B();
        this.WZ = k28.b.B4();
        this.X0 = cm4.G;
        this.X1 = new d78(this.CF);
        this.X2 = new m06.d(this.Q3, this.K2, this.CF, new m0(this, (byte) 0), new kn(this, (byte) 4), new jf(this, (byte) 15));
        this.X3 = ZK(bg9Var);
        boolean z19 = this.PZ.F().JZ;
        this.X4 = z19;
        this.X5 = Z2();
        this.X6 = h9.j.BH(z19 ? new k6(this.S7) : null);
        e89.ht htVar = (e89.ht) e89.bz.D(pVar4, QT(), e89.ht.FG);
        this.X7 = htVar == null ? (e89.ht) c1Var.B.invoke(this.KG) : htVar;
        f60.h4 h4Var = QT().CM;
        this.X8 = h4Var == null ? c1Var.C : (e89.wh) ((e89.r1) pVar4.getValue()).B(e89.wh.HQ, h4Var);
        this.X9 = QT().CM == null ? g1.CF : (e89.m8) e89.bz.D(pVar4, QT(), e89.m8.G0);
        e89.gj gjVar = new e89.gj(pVar4, QT());
        this.XB = gjVar;
        this.XC = h9.dl.B(bsVar2, new jf(this, (byte) 16));
        this.XD = h9.dl.B(bsVar2, new jf(this, (byte) 17));
        this.XF = h9.dl.B(bsVar2, new jf(this, (byte) 18));
        this.XG = new LinkedHashMap();
        this.XH = new m6(this);
        e89.tk tkVar = (e89.tk) e89.bz.D(pVar4, QT(), e89.tk.H7);
        this.XJ = tkVar;
        this.XK = (tkVar == null || (z3VarG6 = tkVar.G6()) == null) ? e89.z3.CF : z3VarG6;
        this.XL = tkVar != null ? new jp(tkVar, this, tkVar.K2(), tkVar.S(), (byte) 0) : null;
        this.XM = h9.dl.B(bsVar2, new jf(this, (byte) 20));
        e89.l9 l9Var = gjVar.B3;
        byte b141 = 10;
        this.XN = l9Var != null ? new b76.v(new dl(l9Var, (byte) 10), new d48.v((Object) l9Var, (byte) 7)) : null;
        this.XP = new e92.dx(this.Q3, this.NH.BT, this.CF, new jf(this, (byte) 22), new lp(this), new jf(this, (byte) 23));
        this.XQ = new mh(this);
        this.XR = h9.dl.B(bsVar2, new jf(this, (byte) 24));
        e92.hk hkVar = new e92.hk((e89.n2) e89.bz.D(pVar4, QT(), e89.n2.G2), F3(), new jf(this, (byte) 25), new d68.k1(this, m2Var, b141), new j6(this, b141), new jf(this, (byte) 26));
        this.XS = hkVar;
        byte b142 = 11;
        this.XT = new j6(this, b142);
        this.XV = h9.j.BH(bool);
        byte b143 = 0;
        this.XW = h9.dl.B(bsVar2, new hh(this, b143));
        this.XX = new b64.q((e89.f) e89.bz.D(pVar4, QT(), e89.f.DF), new km(this), hkVar);
        this.XZ = (e89.dt) e89.bz.D(pVar4, QT(), e89.dt.DX);
        byte b144 = 3;
        this.Z0 = new jz(this, b144);
        byte b145 = 1;
        this.Z1 = new e92.b6(this.MN, this.LC, this.KL, new hh(this, b145), this.CF);
        byte b146 = 2;
        byte b147 = 4;
        byte b148 = 0;
        this.Z2 = new e92.hz(this.LZ, this.NH.C(), new hh(this, b146), new hj(this, b143), new hh(this, b144), new hh(this, b147), new hj(this, b145), new kt(this, b146), new kc(this, (byte) 29), new l4(this, b146), new hj(this, b146), new hj(this, b144), new hj(this, b147), new lz(this), new hk(this, b148));
        String str3 = this.NH.B1;
        if (str3 != null) {
            z14 = this.LZ.B(str3);
        }
        this.Z4 = z14;
        this.Z7 = (e89.qn) e89.bz.D(pVar4, QT(), e89.qn.GP);
        this.Z8 = h9.dl.B(bsVar2, new hh(this, (byte) 8));
        byte b149 = 9;
        this.Z9 = h9.dl.B(bsVar2, new hh(this, b149));
        this.ZB = h9.dl.C(new lj(this, (byte) 15));
        this.ZC = h9.dl.C(new hh(this, (byte) 10));
        e89.dz dzVar = (e89.dz) e89.bz.D(pVar4, QT(), e89.dz.F0);
        this.ZD = new km(this);
        this.ZF = dzVar != null ? new hl(dzVar, this, b148) : null;
        this.ZG = dzVar != null ? new hl(dzVar, this, b145) : null;
        this.ZH = dzVar != null ? new d45.bx(dzVar, this) : null;
        this.ZJ = h9.dl.B(bsVar2, new hh(this, b142));
        this.ZK = h9.dl.C(new hh(this, (byte) 13));
        this.ZL = h9.dl.C(new hh(this, (byte) 14));
        byte b150 = 16;
        this.ZM = h9.dl.C(new hh(this, b150));
        this.ZN = new m06.d(this);
        e89.r4 r4Var = (e89.r4) e89.bz.D(pVar4, QT(), e89.r4.GS);
        byte b151 = 25;
        this.ZP = r4Var != null ? new d37.bp(r4Var, this, b151) : null;
        e89.qv qvVar = (e89.qv) e89.bz.D(pVar4, QT(), e89.qv.GR);
        this.ZQ = qvVar != null ? new d45.bx(qvVar, b150) : null;
        this.ZR = (e89.x) e89.bz.D(pVar4, QT(), e89.x.DJ);
        this.ZS = new ks(this);
        e89.pc pcVar = (e89.pc) e89.bz.D(pVar4, QT(), e89.pc.GF);
        e92.jw jwVar = null;
        byte b152 = 26;
        if (pcVar != null) {
            pcVar = pcVar.JR() ? pcVar : null;
            if (pcVar != null) {
                jwVar = new e92.jw(new d37.bp(pcVar, this, b152), new hh(this, (byte) 17), new lx(this, b145), new hh(this, (byte) 18));
            }
        }
        this.ZT = jwVar;
        this.ZV = g10.b.C(new hh(this, (byte) 19));
        byte b153 = 3;
        this.ZW = p51.j.C(3, new hh(this, (byte) 21));
        this.ZX = new b64.q(new hh(this, (byte) 22), new hh(this, (byte) 23));
        this.ZZ = new b76.v((e89.mn) e89.bz.D(pVar4, QT(), e89.mn.G1));
        e89.s0 s0Var2 = (e89.s0) e89.bz.D(pVar4, QT(), e89.s0.GZ);
        this.B00 = s0Var2 != null ? s0Var2.D() : null;
        e89.bf bfVar = (e89.bf) e89.bz.D(pVar4, QT(), e89.bf.DM);
        this.B01 = bfVar != null ? bfVar.D() : null;
        this.B02 = (e89.b8) e89.bz.D(pVar4, QT(), e89.b8.DL);
        this.B03 = (e89.jz) e89.bz.D(pVar4, QT(), e89.jz.FM);
        e89.h5 h5Var2 = (e89.h5) e89.bz.D(pVar4, QT(), e89.h5.FB);
        this.B04 = h5Var2 != null ? h5Var2.K() : null;
        e89.xh xhVar = (e89.xh) e89.bz.D(pVar4, QT(), e89.xh.J0);
        this.B05 = xhVar != null ? xhVar.K() : null;
        e89.sq sqVar = (e89.sq) e89.bz.D(pVar4, QT(), e89.sq.H3);
        this.B06 = sqVar != null ? sqVar.D() : null;
        this.B07 = (e89.ck) e89.bz.D(pVar4, QT(), e89.ck.DQ);
        this.B08 = h9.dl.B(bsVar2, new hh(this, (byte) 24));
        this.B09 = h9.dl.B(bsVar2, new hh(this, b151));
        e89.q9 q9Var = (e89.q9) e89.bz.D(pVar4, QT(), e89.q9.GM);
        this.B10 = q9Var != null ? q9Var.FS() : null;
        e89.vf vfVar = (e89.vf) e89.bz.D(pVar4, QT(), e89.vf.HD);
        if (vfVar != null) {
            ((e89.vc) vfVar).F();
        }
        e89.r9 r9Var = (e89.r9) e89.bz.D(pVar4, QT(), e89.r9.GT);
        this.B11 = r9Var != null ? r9Var.LF() : null;
        this.B12 = (e89.lz) e89.bz.D(pVar4, QT(), e89.lz.FW);
        this.B13 = (e89.lv) e89.bz.D(pVar4, QT(), e89.lv.FV);
        this.B14 = (e89.j0) e89.bz.D(pVar4, QT(), e89.j0.FJ);
        this.B15 = h9.j.BH(null);
        e89.xn xnVar = (e89.xn) e89.bz.D(pVar4, QT(), e89.xn.J2);
        if (xnVar != null) {
            ((e89.xl) xnVar).F();
        }
        e89.z2 z2Var = (e89.z2) e89.bz.D(pVar4, QT(), e89.z2.J5);
        this.B16 = (z2Var == null || this.B01 == null) ? null : z2Var;
        e89.xr xrVar = (e89.xr) e89.bz.D(pVar4, QT(), e89.xr.J3);
        this.B17 = xrVar != null ? xrVar.KJ(mp.J(this)) : null;
        e89.p8 p8Var = (e89.p8) e89.bz.D(pVar4, QT(), e89.p8.GD);
        this.B18 = p8Var != null ? p8Var.BN() : null;
        this.B19 = this.XB.K();
        this.B20 = (e89.hd) e89.bz.D(pVar4, QT(), e89.hd.FC);
        this.B21 = this.NH.BJ;
        this.B22 = (e89.dl) e89.bz.D(pVar4, QT(), e89.dl.DV);
        this.B23 = p51.j.D(new hh(this, b152));
        this.B24 = this.B00 != null ? (e89.df) e89.bz.D(pVar4, QT(), e89.df.DT) : null;
        this.B25 = h9.dl.C(new kl(this, b149));
        this.B26 = h9.dl.B(bsVar2, new lj(this, (byte) 12));
        this.B27 = h9.j.BH(bool);
        byte b154 = 1;
        this.B28 = new g12.s(this.CF, new d45.bg(this, b154));
        this.B29 = h9.dl.B(bsVar2, new hh(this, (byte) 27));
        this.B30 = h9.dl.B(bsVar2, new hh(this, (byte) 28));
        this.B31 = g10.b.B(new hh(this, (byte) 29));
        byte b155 = 6;
        this.B32 = new e92.hb(new hm(this, b154), new hm(this, (byte) 2), new hm(this, b153), new hm(this, (byte) 4), new hm(this, (byte) 5), new hm(this, b155), new b70.b6(this, (byte) 25), new kr(this, (byte) 24), new hm(this, (byte) 7), new hm(this, (byte) 8), new hm(this, (byte) 9), new lj(this, b155), new d93.b6((Object) this.K0, (byte) 24, (byte) 0), hwVar);
        this.B35 = h9.j.BH(bc_Var);
        this.B36 = new k16.r((byte) 0);
        this.B37 = h9.j.BH(null);
        this.B38 = new d22(this.NH, this.LS, this.M9, new hm(this, b142), new hm(this, (byte) 12), new hm(this, (byte) 13));
        this.B39 = new cc3(cc7Var, this.RP, new hm(this, (byte) 14));
        this.B40 = g10.b.C(new hm(this, (byte) 15));
        this.B41 = p51.j.D(new hm(this, (byte) 16));
        this.B42 = h9.dl.C(new hm(this, (byte) 17));
        this.B43 = h9.j.BH(bool);
        this.B44 = g10.b.C(new kl(this, b142));
        this.B45 = g10.b.B(new hm(this, (byte) 18));
        this.B47 = h9.dl.B(bsVar2, new hm(this, (byte) 19));
        this.B48 = h9.dl.B(bsVar2, new hm(this, (byte) 20));
        this.B49 = h9.j.BH(null);
        this.B53 = new e92.fz();
        this.B54 = ZD();
        this.B55 = new bc1(this.CF, this.MJ.F(b97.BK(VS())), this.MK.D(b97.BK(VS())), new hm(this, (byte) 22), new hk(this, b154), new hm(this, (byte) 23));
        this.B56 = new LinkedHashSet();
        byte b156 = 2;
        this.B57 = new cv(this.KL, this.Q3, new hm(this, (byte) 24), new hk(this, b156), new hm(this, (byte) 26), new hm(this, (byte) 27), new hm(this, (byte) 28), new hm(this, (byte) 29), new hn(this, b154), this.LR, new hn(this, b156), (e89.p1) e89.bz.D(pVar4, QT(), e89.p1.GB));
        this.B58 = g10.b.C(new hn(this, (byte) 3));
        this.B59 = h9.dl.B(bsVar2, new hn(this, (byte) 4));
        this.B60 = h9.j.BH(null);
        this.B61 = h9.j.B1(0);
        this.B62 = h9.j.BH(null);
        this.B63 = bc_Var;
        this.B64 = h9.j.B1(0);
        this.B68 = h9.j.BH(bool);
        this.B70 = new e88.m(this.K9, this.CF, new hn(this, (byte) 5));
        this.B71 = new e92.cg(new hn(this, (byte) 6), new hn(this, (byte) 8), new hn(this, (byte) 9), new m0(this, b154), new hk(this, (byte) 3));
        this.B72 = new b76.v(new hn(this, b142), new hn(this, (byte) 12));
        e89.vr vrVar = (e89.vr) e89.bz.D(pVar4, QT(), e89.vr.HJ);
        b83.c cVar8 = vrVar != null ? new b83.c(vrVar, this.CF, this.M3.D(), new hn(this, (byte) 13), new hn(this, (byte) 14)) : null;
        this.B73 = cVar8;
        this.B74 = new e92.k7(new hn(this, (byte) 15), new hn(this, (byte) 16), new m2(this.B71, (byte) 4), new d93.b6((Object) this.K0, (byte) 27, (byte) 0), cVar8);
        this.B75 = new e71.dr(new hn(this, (byte) 17));
        f60.b8 b8VarCG = QT().CG();
        b64.q qVar3 = null;
        if (b8VarCG != null) {
            b8VarCG = this.B01 != null ? null : b8VarCG;
            if (b8VarCG != null) {
                qVar3 = new b64.q(this.CF, b8VarCG, new hn(this, (byte) 19), new hn(this, (byte) 20));
            }
        }
        this.B76 = qVar3;
        byte b157 = 29;
        byte b158 = 0;
        byte b159 = 1;
        this.B77 = new m06.d(new d48.ct(this.B57.W, (byte) 3), new d54.b32(this.B57.W, (byte) 28), new d54.b32(this.B57.W, (byte) 29), new kr(this.B57.W, (byte) 0), new kr(this.B57.W, (byte) 1), new kr(this.B57.W, (byte) 2));
        this.B78 = new e92.kl(this.Q3, this.S9, this.SL, this.Q0, this.WX == f86.b.BARD_HUB, new lj(this, (byte) 14));
        this.B79 = new e92.m6(this.PZ, this.Q0, this.X3, this.SB, this.SL, new lj(this, (byte) 19), new hn(this, (byte) 22), new hn(this, (byte) 23), new hn(this, (byte) 24), this.M4, this.L4, new hn(this, (byte) 25), new hn(this, (byte) 26), new hn(this, (byte) 27), new hn(this, (byte) 28), new hn(this, b157), new hp(this, b159));
        byte b160 = 4;
        this.B80 = new e92.dj(new d93.b6((Object) this.K0, (byte) 8, b158), new hk(this, b160));
        this.B81 = new e32.mz(this.PX, this.Q0, this.K0, new hp(this, (byte) 3));
        this.B82 = Z8();
        byte b161 = 5;
        this.B83 = new e92.ch(this.Q3, this.CF, this.S8, this.XP, new hp(this, b160), new hp(this, b161), this.K2, new l4(this, b161));
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object[] objArr9 = 0;
        Object[] objArr10 = 0;
        Object[] objArr11 = 0;
        Object[] objArr12 = 0;
        Object[] objArr13 = 0;
        Object[] objArr14 = 0;
        Object[] objArr15 = 0;
        Object[] objArr16 = 0;
        Object[] objArr17 = 0;
        byte b162 = 2;
        p90.b9.BF(this.CF, this.M3.D(), 0, new jr(this, null, b142), 2);
        byte b163 = 3;
        p90.b9.BF(this.CF, null, 0, new jr(this, 0 == true ? 1 : 0, (byte) 12), 3);
        XL(new jr(this, 0 == true ? 1 : 0, (byte) 13));
        byte b164 = 14;
        XL(new jr(this, 0 == true ? 1 : 0, b164));
        byte b165 = 6;
        byte b166 = 7;
        if ((VS() instanceof k26.c) && !this.NH.CP && !this.M9.D(VS()) && p70.q.H(b97.CQ(this.WX, VS(), this.M9), df9.CH)) {
            this.R0.B3(new hp(this, b165), new hp(this, b166));
        }
        p90.b9.BF(this.CF, null, 0, new c69.c(this, objArr17 == true ? 1 : 0, b162), 3);
        p90.b9.BF(this.CF, null, 0, new jr(this, objArr16 == true ? 1 : 0, objArr15 == true ? 1 : 0), 3);
        byte b167 = 1;
        XL(new jr(this, objArr14 == true ? 1 : 0, b167));
        if (this.NH.D) {
            p90.b9.BF(this.CF, null, 0, new jr(this, objArr13 == true ? 1 : 0, b162), 3);
        }
        XL(new jr(this, objArr12 == true ? 1 : 0, b163));
        XL(new jr(this, objArr11 == true ? 1 : 0, (byte) 4));
        p90.b9.BF(this.CF, null, 4, new jr(this, objArr10 == true ? 1 : 0, (byte) 5), 1);
        p90.b9.BF(this.CF, null, 4, new jr(this, objArr9 == true ? 1 : 0, b165), 1);
        XL(new jr(this, objArr8 == true ? 1 : 0, b166));
        byte b168 = 8;
        p90.b9.BF(this.CF, this.M3.D(), 0, new jr(this, objArr7 == true ? 1 : 0, b168), 2);
        e92.z zVar4 = this.X5;
        if (zVar4 != null) {
            p90.b9.BF(this.CF, null, 0, new d54.nh((Object) zVar4, (Object) this, (p58.f) (objArr6 == true ? 1 : 0), (byte) 24), 3);
        }
        p90.b9.BF(this.CF, null, 0, new jr(this, objArr5 == true ? 1 : 0, (byte) 9), 3);
        b50 b50Var3 = this.NH;
        if (b50Var3.CR) {
            if (pd.BL(this)) {
                z18 = pd.BF(this) ? false : true;
            }
            cc9Var = new cc9(z18, new d92.c5(this.M7, (byte) 15));
        } else {
            l04.bf bfVar2 = b50Var3.CQ;
            cc9Var = null;
            if (bfVar2 != null) {
                cc9Var = new cc9();
                if (cc9Var.D()) {
                    ((p69.b) cc9Var.D).invoke();
                }
                ((h9.cj) cc9Var.G).setValue(bool);
            }
        }
        this.B85 = cc9Var;
        this.B88 = new LinkedHashSet();
        this.B89 = new e57.k(this.CF, this.KL, this.RP, new hp(this, b168), new ln(this, (p58.f) (objArr4 == true ? 1 : 0), b167), new hp(this, (byte) 9), new hp(this, (byte) 10), new hp(this, (byte) 13), new hp(this, b164), new hp(this, (byte) 15), new hp(this, (byte) 16), new d93.b6((Object) this, false, (byte) 25), new ls(this));
        e48.c1 c1Var2 = this.R0;
        hp hpVar = new hp(this, (byte) 17);
        hp hpVar2 = new hp(this, (byte) 18);
        hp hpVar3 = new hp(this, (byte) 19);
        jx jxVar = jx.CF;
        e48.c1.B2(c1Var2, hpVar, hpVar2, hpVar3, new c13.n(this, null), new jz(this, (byte) 0), new hk(this, (byte) 5));
        this.B90 = Z4();
        this.B91 = h9.j.BH(bool);
        this.B92 = (e89.gh) e89.bz.D(pVar4, QT(), e89.gh.F8);
        e89.fs fsVar = (e89.fs) e89.bz.D(pVar4, QT(), e89.fs.F4);
        this.B93 = fsVar != null ? new b04.f(fsVar, new hp(this, (byte) 20), new hp(this, (byte) 21)) : null;
        j4.l lVarB = j4.k.B();
        p69.g gVarG = lVarB != null ? lVarB.G() : null;
        j4.l lVarC = j4.k.C(lVarB);
        try {
            String strRB = RB();
            String str4 = null;
            if (strRB != null) {
                c84.m mVarBJ = this.K8.BJ(k32.bp.B(strRB).B);
                if (mVarBJ != null) {
                    mVarBJ = p70.q.H(mVarBJ.S, bool2) ? mVarBJ : null;
                    if (mVarBJ != null) {
                        str4 = mVarBJ.N;
                    }
                }
            }
            k32.d5 d5VarB = str4 != null ? k32.d5.B(str4) : null;
            j4.k.F(lVarB, lVarC, gVarG);
            this.B94 = d5VarB != null ? d5VarB.B : null;
            this.B95 = h9.j.BH(p88.c.CJ);
            this.B96 = p51.j.D(new hp(this, (byte) 25));
            this.B98 = h9.j.BH(bool);
            this.B99 = new ks(this);
            this.QP.B9 = this.B99;
            e92.dp dpVar = null;
            if (!this.NH.CP && (g4Var = (e89.g4) e89.bz.D(pVar4, QT(), e89.g4.F7)) != null) {
                dpVar = new e92.dp(g4Var, this.CF, new hp(this, (byte) 26), this.S5 != null, !this.NH.C1);
            }
            this.BB0 = dpVar;
            e89.gr grVar = (e89.gr) e89.bz.D(pVar4, QT(), e89.gr.F9);
            e92.fb fbVar = null;
            if (grVar != null) {
                p90.b8 b8Var2 = this.CF;
                p90.b4 b4VarD = this.M3.D();
                f60.db dbVarF = QT().F();
                if (!this.NH.C1) {
                    z17 = this.NH.CP ? false : true;
                }
                fbVar = new e92.fb(grVar, b8Var2, b4VarD, dbVarF, z17, new hp(this, (byte) 27), new d92.c5(this.L4, (byte) 21));
            }
            this.BB1 = fbVar;
            if (this.NH.C1) {
                z15 = this.NH.CQ == null;
            }
            this.BB2 = z15;
            this.BB3 = new e92.jx(this.Q3, this.KL, new hp(this, (byte) 28), p70.q.H(this.PF.Q(), Boolean.TRUE));
            this.BB4 = new e92.kd(this.Q3, this.KL, new c68.b9(this.CK.D), this.M3, this.CF, this.L4.K1, new hp(this, (byte) 29), new m2(this.W1, (byte) 5), new b70.b6(this, (byte) 27), new hq(this, (byte) 0), new hq(this, (byte) 1));
            this.BB5 = new e92.dn(new k07.x(dwVar.B, dwVar.C, new hj(this, (byte) 5)), c68.m.C(this.KL, this.CK.D, TG()), new hq(this, (byte) 3), new hj(this, (byte) 6));
            this.BB6 = ZF();
            this.BB7 = new dq5(this.KL, new c68.b9(this.CK.D), new m2(this, (byte) 6));
            this.BB8 = h9.j.BH(bool);
            p90.b9.BF(this.CF, null, 0, new d54.nh((Object) this, (p58.f) null, (byte) 25), 3);
            this.BB9 = new e25.m(this.Q3, this.CF, this.KL, this.KM, this.KT, this.CK, this.QT, new hq(this, (byte) 5), new hq(this, (byte) 6), new d94.c3(this.KX, (byte) 1), new d94.c3(this.KX, (byte) 2), new d94.c3(this.KX, (byte) 3));
            this.BC0 = h9.j.BH(null);
            byte b169 = 7;
            this.BC1 = h9.dl.B(bsVar2, new hq(this, b169));
            this.BC2 = h9.dl.C(new hq(this, (byte) 8));
            this.BC3 = h9.dl.C(new hq(this, (byte) 9));
            this.BC4 = new lr(this);
            this.BC5 = p51.j.D(new hq(this, (byte) 10));
            this.BC9 = h9.dl.C(new hq(this, (byte) 11));
            this.BD0 = p51.j.C(3, new hq(this, (byte) 13));
            this.BD1 = p51.j.C(3, new hq(this, (byte) 14));
            this.BD2 = g10.b.B(new hq(this, (byte) 16));
            byte b170 = 26;
            this.BD5 = new m06.d(new m2(this.M7, (byte) 0), new hj(this, b169), new l4(this, (byte) 3), new m2(this.M4, (byte) 1), new b70.b6(this.M8, (byte) 26), new l4(this, (byte) 4));
            this.BD6 = new d54.r3(this.CF, new hq(this, (byte) 17), new hq(this, (byte) 18));
            this.BD7 = Z9();
            c09.b6 b6Var5 = this.Q3;
            hq hqVar = new hq(this, (byte) 19);
            hq hqVar2 = new hq(this, (byte) 20);
            kl klVar3 = new kl(this, (byte) 8);
            hq hqVar3 = new hq(this, (byte) 21);
            hq hqVar4 = new hq(this, (byte) 23);
            hq hqVar5 = new hq(this, (byte) 24);
            hq hqVar6 = new hq(this, (byte) 25);
            Boolean boolH = this.PF.H();
            if (boolH != null) {
                zBooleanValue = boolH.booleanValue();
            } else if (this.NH.B3) {
                zBooleanValue = true;
                if (!this.KX.G()) {
                    zBooleanValue = false;
                }
            } else {
                zBooleanValue = false;
            }
            boolean zC = this.PW.C();
            if (this.NH.G()) {
                z16 = this.NH.S == e37.bc_.CG;
            }
            this.BD8 = new e92.bq(b6Var5, hqVar, hqVar2, klVar3, hqVar3, hqVar4, hqVar5, hqVar6, zBooleanValue, zC, z16);
            this.BD9 = g10.b.C(new hq(this, (byte) 27));
            this.BF0 = h9.dl.B(bsVar2, new hq(this, (byte) 28));
            this.BF1 = (e89.vz) e89.bz.D(pVar4, QT(), e89.vz.HK);
            this.BF2 = g10.b.C(new hq(this, (byte) 29));
            this.BF3 = this.LS.F(this.CF);
            this.BF4 = h9.j.BH(this.N6.getValue());
            this.BF5 = h9.j.BH(this.N6.getValue());
            Object[] objArr18 = 0;
            Object[] objArr19 = 0;
            this.LS.BM(this.RP, this, new hr(this, (byte) 0));
            if (TT()) {
                this.LS.B7 = false;
            }
            byte b171 = 10;
            p90.b9.BF(this.CF, null, 0, new jr(this, objArr19 == true ? 1 : 0, b171), 3);
            this.BF6 = h9.j.BH(null);
            this.BF7 = h9.j.BH(this.NH.C4 ? p80.v.J(p80.s.C()) : null);
            this.BG0 = h9.j.BH(null);
            this.BG1 = h9.j.BH(bool);
            this.BG2 = h9.j.BH(null);
            this.BG3 = h9.j.BH(bool);
            this.BG4 = h9.j.BH(bool);
            this.BG5 = Z5();
            this.BG6 = new d00.b5();
            byte b172 = 2;
            this.BG7 = new e57.k(j4Var, this.KL, new d93.b6((Object) this.K0, b170, (byte) (objArr18 == true ? 1 : 0)), this.CF, this.CK.F, this.RP, new lj(this, b171), new hr(this, (byte) 1), new d55.k9(lVar2, b172), new hr(this, b172), new hr(this, (byte) 4), new hr(this, (byte) 5));
            byte b173 = 16;
            byte b174 = 8;
            this.BG8 = new e92.ll(this.LF, this.KH, this.CF, new hr(this, (byte) 6), new lj(this, b173), new m0(this, (byte) 2), new hj(this, b174), new hr(this, b174));
            Object[] objArr20 = 0;
            Object[] objArr21 = 0;
            Object[] objArr22 = 0;
            Object[] objArr23 = 0;
            byte b175 = 9;
            byte b176 = 10;
            byte b177 = 11;
            this.BG9 = new e92.j0(new kr(this, false, (byte) 29), this.RP, new hr(this, b175), new hr(this, b176), new hr(this, b177), new hj(this, b175));
            byte b178 = 13;
            this.BH0 = new b04.f((Object) this.KJ, (Object) this.LF, (Object) new hr(this, b178), (Object) new hr(this, (byte) 14));
            byte b179 = 3;
            this.BH1 = new e92.m1(this.KJ, this.RP, new hj(this, b176), new kt(this, b179), new hj(this, b177), pVar5, new hj(this, (byte) 12));
            this.BH2 = new kz(this, 0 == true ? 1 : 0);
            this.BH3 = new l0(this);
            this.BH4 = new kx(this);
            this.BH5 = qVar2.B(this.QD, new hr(this, b173));
            f60.db dbVarF2 = QT().F();
            j4.l lVarB1 = j4.s.K().B1(null);
            try {
                j4.l lVarN = lVarB1.N();
                try {
                    k8 k8Var = new k8(dbVarF2.B2().JX, dbVarF2.B2().JZ);
                    j4.l.W(lVarN);
                    lVarB1.D();
                    this.BJ0 = k8Var;
                    this.BJ1 = Z1();
                    this.BJ2 = new c09.b6(this, new hr(this, (byte) 17), new ln(this, (p58.f) (objArr23 == true ? 1 : 0), (byte) (objArr22 == true ? 1 : 0)));
                    this.BJ3 = new e92.f(this.NH.B9, new hr(this, (byte) 18), new d93.b6((Object) this, (boolean) (objArr21 == true ? 1 : 0), b179), new d93.b6(this, (byte) 4), new jz(this, (byte) 1), new kc(this, objArr20 == true ? 1 : 0), new hj(this, b178));
                    if (!this.NH.CP) {
                        this.BJ1.F();
                    }
                    n6.V(this);
                    cz.BB(this);
                    mp.H(this);
                    this.BJ5 = h9.j.BH(bool);
                    if (this.NH.C1) {
                        B23();
                    }
                } catch (Throwable th) {
                    j4.l.W(lVarN);
                    throw th;
                }
            } catch (Throwable th2) {
                lVarB1.D();
                throw th2;
            }
        } catch (Throwable th3) {
            j4.k.F(lVarB, lVarC, gVarG);
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x017d  */
    /* JADX WARN: Code duplicated, block: B:121:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:135:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:151:0x0232  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:93:0x0148  */
    public static void B15(mm mmVar, String str, List list, List list2, dc7 dc7Var, boolean z, String str2, long j, Set set, String str3, f88.l lVar, f88.k8 k8Var, List list3, Boolean bool, boolean z8, List list4, f60.fb fbVar, f88.m2 m2Var, k26.b9 b9Var, int i) {
        boolean z10;
        cv cvVar;
        e65.bn bnVarD;
        String str4;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean zEquals;
        d14.h hVar;
        if ((i & 16) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            str2 = null;
        }
        if ((i & 64) != 0) {
            j = mmVar.K0.B();
        }
        int i24 = i & 128;
        p52.bc_ bc_Var = p52.bc_.CF;
        if (i24 != 0) {
            set = bc_Var;
        }
        if ((i & 256) != 0) {
            str3 = null;
        }
        if ((i & 512) != 0) {
            lVar = null;
        }
        if ((i & 1024) != 0) {
            k8Var = null;
        }
        boolean z15 = (i & 2048) == 0;
        int i39 = i & 4096;
        List list5 = p52.b9.CF;
        if (i39 != 0) {
            list3 = list5;
        }
        if ((i & 16384) != 0) {
            z8 = false;
        }
        if ((32768 & i) == 0) {
            list5 = list4;
        }
        if ((65536 & i) != 0) {
            fbVar = null;
        }
        if ((131072 & i) != 0) {
            m2Var = null;
        }
        if ((262144 & i) != 0) {
            b9Var = null;
        }
        e92.cc ccVar = mmVar.B82;
        e92.f8 f8Var = mmVar.PZ;
        if (cz.BH(mmVar)) {
            g59.b1 b1Var = g59.b1.B;
            g59.b1.C("sendMessage: skipped, inputSession active", new g59.b2[0], "Log");
            return;
        }
        f04.b0 b0VarH = mmVar.X3.H();
        if (b0VarH == null) {
            b0VarH = null;
        }
        if (b0VarH != null) {
            b0VarH.D(true);
        }
        if (mmVar.RZ().WJ() && mmVar.RZ().ZD() && !z15) {
            g59.b1 b1Var2 = g59.b1.B;
            g59.b1.C("sendMessage: skipped, waiting for a call to let go of the chat's staging", new g59.b2[0], "Log");
            return;
        }
        String str5 = str2;
        if (d72.pf.BZ(list3, f8Var.C().L1)) {
            mmVar.QT.G(new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f141b3d), k42.p.CH, null, null, 0, 28));
            if (str2 != null) {
                pd.C4(mmVar, new e92.jg(str5, false, true, 1));
                return;
            }
            return;
        }
        boolean z16 = dc7Var instanceof dc6;
        if (!z16) {
            e85.g gVar = mmVar.WS;
            k32.d5 d5Var = (k32.d5) gVar.W.getValue();
            String str6 = d5Var != null ? d5Var.B : null;
            if (str6 == null) {
                zEquals = true;
                if (str2 != null) {
                    zEquals = false;
                }
            } else if (str2 != null) {
                zEquals = str6.equals(str5);
            } else {
                zEquals = false;
            }
            if (!zEquals) {
                gVar.N();
            }
            e92.bz bzVar = mmVar.WW;
            e36.bl blVar = (e36.bl) bzVar.L;
            c92.b9 b9VarB = bzVar.B();
            blVar.getClass();
            if ((b9VarB instanceof c92.b8) && (hVar = ((c92.b8) b9VarB).B) != null && c92.bb.J(b9VarB)) {
                blVar.B.add(hVar.C());
            }
        }
        boolean z17 = dc7Var instanceof dc4;
        if (z17 && mmVar.Q0.J().C()) {
            z10 = f8Var.C().KD;
        }
        if (!z10) {
            PP(mmVar, null, 3);
        }
        if (dc7Var instanceof dc5) {
            bool = Boolean.FALSE;
        }
        if (!z16) {
            if (z17 && ((dc4) dc7Var).CF() == c84.cd.CG) {
                if (p70.q.H(bool, Boolean.TRUE) && z8 && list.isEmpty()) {
                    z11 = list2.isEmpty();
                }
            }
            if (z17 && ((dc4) dc7Var).CF() == c84.cd.CJ && str3 == null && !z && !z15 && !z10 && str2 != null) {
                z12 = mmVar.B88.add(new k32.d5(str5));
            }
            e92.bj bjVar = mmVar.BG5;
            Integer numValueOf = Integer.valueOf(p79.x.FG(str).toString().length());
            if (!z11) {
                numValueOf = null;
            }
            Long lValueOf = Long.valueOf(j);
            if (!z12) {
                lValueOf = null;
            }
            bjVar.G(bjVar.BX);
            bjVar.G(bjVar.C1);
            e32.lb lbVar = bjVar.BW;
            if (!bjVar.B4.B4()) {
                numValueOf = null;
            }
            h9.cj cjVar = lbVar.C;
            Boolean bool2 = Boolean.FALSE;
            cjVar.setValue(bool2);
            if (numValueOf != null) {
                z13 = numValueOf.intValue() >= 200;
            }
            lbVar.B.setValue(Boolean.valueOf(z13));
            c63.d dVar = bjVar.BZ;
            if (lValueOf == null || !bjVar.B8.B4()) {
                lValueOf = null;
            }
            ((h9.cj) dVar.CH).setValue(bool2);
            if (lValueOf != null) {
                long jLongValue = lValueOf.longValue();
                p52.s sVar = (p52.s) dVar.CF;
                while (true) {
                    Long l = (Long) sVar.J();
                    if (l == null || jLongValue - l.longValue() <= 900000) {
                        break;
                    } else {
                        sVar.removeFirst();
                    }
                }
                sVar.addLast(lValueOf);
                z14 = sVar.CH >= 3;
            }
            ((h9.cj) dVar.CG).setValue(Boolean.valueOf(z14));
        }
        e64.w wVar = mmVar.R6;
        c09.b6 b6Var = wVar.CF;
        d77.dt dtVar = wVar.K9;
        Set linkedHashSet = bc_Var;
        if (z17) {
            Set setDZ = p52.b2.DZ(dtVar.Z);
            linkedHashSet = new LinkedHashSet();
            for (Object obj : setDZ) {
                if (p70.q.H(((d73.h) obj).S(), (String) b6Var.CM)) {
                    linkedHashSet.add(obj);
                }
            }
        }
        dtVar.P((String) b6Var.CM, linkedHashSet);
        if (!linkedHashSet.isEmpty()) {
            d2.fn.Q(1, (h9.cf) wVar.LD.CL);
        }
        mmVar.W6.BS.setValue(null);
        ccVar.BV.setValue(bc_Var);
        ccVar.BM.setValue(null);
        if (str2 != null && !z16) {
            mmVar.XX(str5);
        }
        if (!z16 && !z15) {
            e92.lh lhVar = mmVar.NP;
            lhVar.L.Q(null);
            lhVar.C();
        }
        if (z17 && (bnVarD = (cvVar = mmVar.B57).D()) != null && (str4 = bnVarD.CP) != null) {
            k32.fm fmVarB = k32.fm.B(str4);
            if (!cvVar.P.add(k32.fm.B(fmVarB.G()))) {
                fmVarB = null;
            }
            String strG = fmVarB != null ? fmVarB.G() : null;
            if (strG != null) {
                cvVar.K.BG(strG, str3 != null ? k32.fm.C(str3, strG) : false ? c70.d1.CARD : c70.d1.COMPOSER);
            }
        }
        pd.C0(mmVar, str, list, list2, dc7Var, z, str2, j, set, lVar, k8Var, list3, bool, list5, fbVar, m2Var, b9Var);
        if (!f8Var.C().LX || !z17 || str2 == null || mmVar.TS()) {
            return;
        }
        ccVar.Z(d69.CF);
    }

    public static final String B41(f89.w wVar, String str) {
        Object next;
        k32.d5 d5Var;
        if (str == null) {
            return null;
        }
        Iterator it = wVar.H.entrySet().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!g04.b8.BL(wVar.B, (f88.tp) ((Map.Entry) next).getValue()).contains(new k32.d5(str)));
        Map.Entry entry = (Map.Entry) next;
        String str2 = null;
        if (entry != null && (d5Var = (k32.d5) entry.getKey()) != null) {
            str2 = d5Var.B;
        }
        k32.d5 d5Var2 = str2 != null ? new k32.d5(str2) : null;
        if (d5Var2 != null) {
            return d5Var2.B;
        }
        return null;
    }

    public static /* synthetic */ void PP(mm mmVar, e6.b8 b8Var, int i) {
        if ((i & 1) != 0) {
            b8Var = null;
        }
        mmVar.PN(b8Var, d55.CJ);
    }

    public static boolean W3(f60.fv fvVar) {
        if (!p70.q.H(fvVar, f60.ft.CH)) {
            if ((fvVar instanceof f60.fs) || (fvVar instanceof f60.fq)) {
                return true;
            }
            if (!(fvVar instanceof f60.fr)) {
                o80.k.X();
                return false;
            }
            if (((f60.fr) fvVar).CF != null) {
                return true;
            }
        }
        return false;
    }

    public static e65.bq XK(List list) {
        Object objPrevious;
        ListIterator listIterator = list.listIterator(list.size());
        do {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
        } while (!(((e65.c5) objPrevious) instanceof e65.bq));
        if (objPrevious instanceof e65.bq) {
            return (e65.bq) objPrevious;
        }
        return null;
    }

    public static void XP(mm mmVar) {
        f60.d2.BW(mmVar.PX.Q(), null, 1);
    }

    public static void Z0(mm mmVar, f04.f7 f7Var, f04.dt dtVar, h70.b6 b6Var) {
        if (!f7Var.CJ) {
            mmVar.getClass();
            return;
        }
        mmVar.T2.B2(dtVar, b6Var, true);
        if (f7Var == f04.f7.Continuation || f7Var == f04.f7.OpenedForMove) {
            mmVar.B00();
        }
    }

    public final void B00() {
        this.PW.S = true;
        if (this.NH.B instanceof k26.f) {
            return;
        }
        boolean zDT = cz.DT(this, new g59.m("carried-on read"));
        f60.fm fmVar = f60.fm.CH;
        if (zDT) {
            B02(fmVar);
        } else {
            this.PX.Q().Z(fmVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
    
        if (k08.bk.B2(r3, r7) == r4) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B01(d98.lt r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r7.CG
            p51.j.F(r0)
            byte r0 = r7.CJ
            k08.bk r3 = r6.L3
            p59.b r4 = p59.b.CF
            r2 = 1
            if (r0 == 0) goto L11
            if (r0 == r2) goto L3f
            goto L49
        L11:
            d98.b50 r0 = r6.NH
            k26.g r0 = r0.B
            boolean r0 = r0 instanceof k26.c
            if (r0 == 0) goto L1f
            boolean r0 = r6.QB()
            if (r0 == 0) goto L3f
        L1f:
            boolean r0 = r3.M()
            if (r0 == 0) goto L3f
            boolean r0 = r3.N()
            if (r0 != 0) goto L3f
            g12.j r0 = r6.M3
            p90.b4 r0 = r0.D()
            d98.kf r1 = new d98.kf
            r5 = 7
            r1.<init>(r6, r5)
            r7.CJ = r2
            java.lang.Object r0 = p90.b9.BX(r0, r1, r7)
            if (r0 == r4) goto L48
        L3f:
            r0 = 2
            r7.CJ = r0
            java.lang.Object r0 = k08.bk.B2(r3, r7)
            if (r0 != r4) goto L49
        L48:
            return r4
        L49:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d98.mm.B01(d98.lt):java.lang.Object");
    }

    public final void B02(f60.fp fpVar) {
        p90.cx cxVar = this.B51;
        if (cxVar != null && cxVar.F()) {
            if (!fpVar.equals(f60.fm.CH)) {
                return;
            }
            p90.cx cxVar2 = this.B51;
            if (cxVar2 != null) {
                cxVar2.J(null);
            }
        }
        this.B51 = p90.b9.BF(this.CF, null, 0, new d77.fr(this, fpVar, (byte) 25), 3);
    }

    public final void B03() {
        e92.cc ccVar = this.B82;
        ccVar.B0 = true;
        ccVar.X(cv8.CH);
        ccVar.Z(null);
    }

    public final p90.cx B04(p69.b bVar, p69.b bVar2) {
        return p90.b9.BF(this.CF, null, 0, new d50.bj((Object) this, (Object) bVar, (Object) bVar2, (p58.f) null, (byte) 7), 3);
    }

    public final void B05(p69.g gVar) {
        String str;
        if (SQ()) {
            h29.g gVarB5 = this.BG5.B5();
            h29.b7 b7Var = this.LF;
            b7Var.getClass();
            g12.z zVar = b7Var.N;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (true) {
                d00.b5 b5VarS = h29.b7.S(b7Var, b7Var.BF, gVarB5, false, null, null, null, 60);
                if (b5VarS != null) {
                    boolean zQ = c00.h.Q(b5VarS);
                    str = b5VarS.B;
                    if (!zQ) {
                        break;
                    } else if (linkedHashSet.add(str)) {
                        p90.b9.BF(zVar, null, 4, new h14.gs((Object) b7Var, (Object) b5VarS, (byte) 3), 1);
                    }
                }
                str = null;
                break;
            }
            if (str != null) {
                p90.b9.BF(zVar, null, 4, new e30.n(b7Var, str, (byte) 2), 1);
                gVar.invoke(new h9(this, (byte) 28));
            }
        }
    }

    public final boolean B06(int i, long j) {
        p58.f fVar = null;
        if (this.T4.Q(i == 3)) {
            return false;
        }
        e57.k kVar = this.WN;
        d39.bm bmVar = (d39.bm) kVar.F;
        p90.b9.BF(bmVar.C ? (g12.z) kVar.G : kVar.B, null, 0, new c73.k(bmVar, fVar, (byte) 16), 3);
        boolean zB = this.PZ.B(f88.dz.CG);
        if (!zB || f60.gz.N(QR())) {
            g59.b1 b1Var = g59.b1.B;
            g59.b1.C("retry: sending \"Try again\" as a new message", new g59.b2[]{new g59.b2("server_re_runs_replies", Boolean.valueOf(zB))}, "Log");
            return e57.k.Q(this.B89, ((g35.b) this.N2).C(R.string._0_resource_name_obfuscated_res_0x7f141301), zB ? c84.cd.CG : c84.cd.JX, null, null, 12);
        }
        p51.p pVar = pd.B;
        f60.h2 h2VarBZ = pd.BZ(this, QR());
        j4.x xVar = this.S8;
        if (h2VarBZ == null) {
            SilentException.B(new SilentException(e8.l.P(xVar.size(), "Retry Error: Cannot find human message (size=", ")")), null, null, 7);
            return false;
        }
        Object objCF = p52.b2.CF(xVar);
        d03 d03Var = objCF instanceof d03 ? (d03) objCF : null;
        String str = null;
        if (d03Var != null) {
            if (d03Var.H) {
                d03Var = null;
            }
            if (d03Var != null) {
                str = d03Var.B;
            }
        }
        dc6 dc6Var = new dc6(i, str);
        p52.b9 b9Var = p52.b9.CF;
        B15(this, "", b9Var, b9Var, dc6Var, false, null, j, null, null, null, null, null, null, false, null, null, null, null, 516016);
        return true;
    }

    public final boolean B07() {
        h3 h3VarJ = this.Q0.J();
        if ((h3VarJ instanceof gx) || p70.q.H(h3VarJ, gv.B)) {
            if (!cz.BN(this) && B06(4, this.K0.B())) {
                return true;
            }
        } else if (!(h3VarJ instanceof gz) && !p70.q.H(h3VarJ, h2.B) && !p70.q.H(h3VarJ, h0.B) && !(h3VarJ instanceof h1) && !(h3VarJ instanceof gw)) {
            o80.k.X();
            return false;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0048 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0046 -> B:5:0x000f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final void B08(d98.lt r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r8.CG
            p51.j.F(r0)
            byte r0 = r8.CJ
            p59.b r3 = p59.b.CF
            r2 = 1
            r5 = 2
            if (r0 == 0) goto Lf
            if (r0 == r2) goto L2a
        Lf:
            d98.jb r0 = new d98.jb
            r1 = 23
            r0.<init>(r7, r1)
            d54.d1 r0 = g10.b.F(r0)
            c69.b r1 = new c69.b
            r4 = 19
            r6 = 0
            r1.<init>(r4, r5, r6)
            r8.CJ = r2
            java.lang.Object r0 = p93.v.B7(r0, r1, r8)
            if (r0 == r3) goto L48
        L2a:
            p90.b0 r4 = p90.b9.C()
            p58.k r0 = r8.getContext()
            p90.c7 r0 = p90.b9.B5(r0)
            d89.g5 r1 = new d89.g5
            r1.<init>(r0, r7, r4, r5)
            g12.s r0 = r7.PD
            r0.BN(r1)
            r8.CJ = r5
            java.lang.Object r0 = r4.V(r8)
            if (r0 != r3) goto Lf
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d98.mm.B08(d98.lt):void");
    }

    public final Set B09() {
        e89.qn qnVar = this.Z7;
        Set setJM = null;
        if (qnVar != null) {
            j4.x xVarSD = SD();
            xVarSD.getClass();
            i5.c cVar = j4.z.G(xVarSD).D;
            ArrayList arrayList = new ArrayList(p52.b3.B5(cVar, 10));
            ListIterator listIterator = cVar.listIterator(0);
            while (listIterator.hasNext()) {
                d54.ss.Z(((d07) listIterator.next()).CK(), arrayList);
            }
            setJM = qnVar.JM(arrayList);
        }
        return setJM == null ? p52.bc_.CF : setJM;
    }

    public final boolean B1() {
        return this.PZ.B(f88.dz.K8);
    }

    public final List B10() {
        j4.x xVarSD = SD();
        xVarSD.getClass();
        i5.c cVar = j4.z.G(xVarSD).D;
        Set setB09 = B09();
        if (setB09.isEmpty()) {
            return cVar;
        }
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = cVar.listIterator(0);
        while (listIterator.hasNext()) {
            Object next = listIterator.next();
            if (!d54.ss.B8(((d07) next).CK(), setB09)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final void B11(cv0 cv0Var) {
        c84.d9 d9VarV;
        Object next;
        k32.d5 d5Var;
        if (p70.q.H(cv0Var, this.BH8)) {
            return;
        }
        this.BH7 = true;
        if (SM()) {
            this.BH8 = cv0Var;
            this.BH9 = this.PZ.D().BJ();
            if (cv0Var != null) {
                String strB38 = cv0Var.B38();
                Iterator it = this.W1.B().J.entrySet().iterator();
                do {
                    next = null;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                } while (!((List) ((Map.Entry) next).getValue()).contains(k32.fm.B(cv0Var.B38())));
                Map.Entry entry = (Map.Entry) next;
                String str = null;
                if (entry != null && (d5Var = (k32.d5) entry.getKey()) != null) {
                    str = d5Var.B;
                }
                d9VarV = i13.t.V(strB38, str, cv0Var.B39());
            } else {
                d9VarV = c84.d9.JX;
            }
            p90.b9.BF(this.KH, null, 0, new d77.fr(this, d9VarV, (byte) 26), 3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
    
        if (r3 != r5) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B12(java.lang.String r9, f60.fz r10, d98.m1 r11) {
        /*
            r8 = this;
            java.lang.Object r3 = r11.CG
            p51.j.F(r3)
            byte r0 = r11.CH
            r2 = 1
            if (r0 == 0) goto L12
            if (r0 == r2) goto L11
            java.lang.Object r4 = r11.CJ
            p90.cx r4 = (p90.cx) r4
            goto L69
        L11:
            return r3
        L12:
            p90.cx r0 = r8.QC
            if (r0 == 0) goto L1a
            r1 = 0
            r0.J(r1)
        L1a:
            f60.fz r0 = f60.fz.CF
            c09.b6 r3 = r8.PX
            p59.b r5 = p59.b.CF
            r6 = 22
            if (r10 != r0) goto L73
            boolean r0 = d98.pz.R(r8)
            if (r0 == 0) goto L73
            e56.p r0 = r8.QD
            d12.x r0 = r0.D(r9)
            if (r0 == 0) goto L73
            java.lang.String r0 = r0.N
            java.lang.String r1 = "usage_credits"
            boolean r0 = p70.q.H(r0, r1)
            if (r0 != r2) goto L73
            g12.j r0 = r8.M3
            p90.b4 r0 = r0.D()
            d37.c0 r1 = new d37.c0
            r2 = 15
            r1.<init>(r8, r9, r2)
            p90.b8 r2 = r8.CF
            r7 = 2
            p90.cx r4 = p90.b9.BD(r2, r0, r7, r1)
            r8.QC = r4
            d98.ct4 r3 = r3.Q()
            r11.CJ = r4
            r11.CH = r7
            java.util.List r0 = f60.b1.B
            d98.n9 r0 = new d98.n9
            r0.<init>(r11, r6)
            f60.fz r1 = f60.fz.CG
            java.lang.Object r3 = f60.b1.G(r3, r9, r1, r0)
            if (r3 == r5) goto L86
        L69:
            r0 = r3
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r0.getClass()
            r4.C4()
            return r3
        L73:
            d98.ct4 r0 = r3.Q()
            r11.CH = r2
            java.util.List r1 = f60.b1.B
            d98.n9 r1 = new d98.n9
            r1.<init>(r11, r6)
            java.lang.Object r0 = f60.b1.G(r0, r9, r10, r1)
            if (r0 != r5) goto L87
        L86:
            return r5
        L87:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d98.mm.B12(java.lang.String, f60.fz, d98.m1):java.lang.Object");
    }

    public final boolean B13(String str, int i) {
        e57.k kVar = this.B89;
        c68.m.H((c68.b1) kVar.D, new c70.f5((String) kVar.F, i, (Boolean) ((hp) kVar.G).invoke(), (byte) 0));
        return e57.k.Q(kVar, str, c84.cd.CG, null, null, 12);
    }

    public final boolean B14(e92.jr jrVar) {
        e92.jt jtVar = this.BD7;
        if (jtVar.B(jrVar) && jtVar.H().isEmpty() && !this.BD4) {
            p51.p pVar = pd.B;
            if (!this.PW.J() && RZ().SM() && pd.BW(this).B39() && XT(XW(null))) {
                RZ().PC.B3();
                RZ().ZW();
                c30 c30VarXW = XW(null);
                this.Z3 = c30VarXW;
                e92.hh hhVarTJ = TJ();
                if ((hhVarTJ != null ? hhVarTJ.B38() : null) == f88.kx.CG) {
                    this.XV.setValue(Boolean.TRUE);
                }
                XT(c30VarXW);
                this.BD4 = true;
                g59.b1 b1Var = g59.b1.B;
                g59.b1.C("new chat gives way at Send, with nothing sent", new g59.b2[]{g04.b.BF("to", jrVar)}, "Log");
                jtVar.BF.setValue(jrVar);
                return true;
            }
        }
        return false;
    }

    public final void B16(b1 b1Var) {
        this.B62.setValue(b1Var);
    }

    public final void B17(boolean z, boolean z8) {
        e32.h2 h2VarS6;
        e32.h2 h2VarS7;
        e92.bk bkVar = this.PV;
        boolean z10 = z != bkVar.B();
        bkVar.H.setValue(Boolean.valueOf(z));
        if (z) {
            bkVar.J.setValue(Boolean.TRUE);
        }
        if (!bkVar.K) {
            bkVar.C.BL(bkVar, bkVar.F, z);
        }
        if (z10 && this.P6.C()) {
            e32.k0 k0VarRZ = RZ();
            e37.cc ccVar = k0VarRZ.KG;
            h9.cj cjVar = k0VarRZ.L8;
            e37.c0 c0Var = k0VarRZ.RX;
            k0VarRZ.B27();
            if (!z && (h2VarS7 = k0VarRZ.S6()) != null) {
                h2VarS7.K.setValue(Boolean.TRUE);
            }
            boolean z11 = false;
            if (!z && z8 && k0VarRZ.SW()) {
                z11 = true;
            }
            if (z) {
                k0VarRZ.RD.setValue(null);
                e32.h2 h2VarS8 = k0VarRZ.S6();
                if (h2VarS8 != null) {
                    h2VarS8.L = false;
                }
                c0Var.K(null);
                k0VarRZ.R2 = null;
                k0VarRZ.B89(null);
                if (k0VarRZ.S0().B != null || ccVar.D(k0VarRZ.TQ())) {
                    cjVar.setValue(Boolean.TRUE);
                }
            } else {
                k0VarRZ.Q0();
                k0VarRZ.PC.S();
                dj9 dj9Var = k0VarRZ.PP;
                if (dj9Var != null) {
                    dj9Var.invoke();
                }
                if (((Boolean) cjVar.getValue()).booleanValue()) {
                    return;
                }
                if (ccVar.D(k0VarRZ.TQ())) {
                    cjVar.setValue(Boolean.TRUE);
                    return;
                }
                boolean z12 = false;
                if (!z8 && k0VarRZ.RH()) {
                    z12 = true;
                }
                if (!z11) {
                    boolean z13 = false;
                    if (!z8 && k0VarRZ.XM()) {
                        z13 = true;
                    }
                    c0Var.B++;
                    c0Var.K(new e37.bz((e37.h) ((e32.fm) c0Var.F).invoke(), z13, z12, c0Var.C > 0));
                    ((e32.fm) c0Var.D).invoke();
                }
                k0VarRZ.B89(z8 ? null : k0VarRZ.N3.G().CH.toString());
                if (!z8 && (h2VarS6 = k0VarRZ.S6()) != null) {
                    h2VarS6.L = true;
                }
            }
            p90.b9.BF(k0VarRZ.CF, null, 0, new e32.jk(k0VarRZ, z, z11), 3);
        }
    }

    public final void B18(boolean z) {
        this.B91.setValue(Boolean.valueOf(z));
    }

    public final void B19(cn2 cn2Var) {
        this.SX.setValue(cn2Var);
    }

    public final void B20(p80.v vVar) {
        p90.b0 b0Var;
        this.BF7.setValue(vVar);
        if (vVar != null || (b0Var = this.BF8) == null) {
            return;
        }
        b0Var.C5(p51.b2.B);
    }

    public final void B21(String str) {
        this.WT.setValue(str);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0290  */
    /* JADX WARN: Code duplicated, block: B:127:0x0301  */
    /* JADX WARN: Code duplicated, block: B:136:0x034c  */
    /* JADX WARN: Code duplicated, block: B:140:0x0353  */
    /* JADX WARN: Code duplicated, block: B:150:0x0381  */
    /* JADX WARN: Code duplicated, block: B:174:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:177:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:179:0x0406 A[LOOP:18: B:175:0x03f8->B:179:0x0406, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:17:0x007a  */
    /* JADX WARN: Code duplicated, block: B:184:0x0426 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:199:0x0479  */
    /* JADX WARN: Code duplicated, block: B:200:0x047b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:201:0x047d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x047f  */
    /* JADX WARN: Code duplicated, block: B:204:0x0486  */
    /* JADX WARN: Code duplicated, block: B:206:0x0491  */
    /* JADX WARN: Code duplicated, block: B:208:0x049d  */
    /* JADX WARN: Code duplicated, block: B:211:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:213:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:215:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:220:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:223:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:227:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:228:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:231:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:236:0x0510 A[LOOP:21: B:234:0x050a->B:236:0x0510, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:238:0x051e  */
    /* JADX WARN: Code duplicated, block: B:240:0x0522 A[EDGE_INSN: B:240:0x0522->B:247:0x0542 BREAK  A[LOOP:26: B:242:0x0529->B:246:0x053f]] */
    /* JADX WARN: Code duplicated, block: B:241:0x0524  */
    /* JADX WARN: Code duplicated, block: B:244:0x052f  */
    /* JADX WARN: Code duplicated, block: B:246:0x053f A[LOOP:26: B:242:0x0529->B:246:0x053f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:250:0x054c  */
    /* JADX WARN: Code duplicated, block: B:254:0x0566  */
    /* JADX WARN: Code duplicated, block: B:257:0x0571  */
    /* JADX WARN: Code duplicated, block: B:259:0x057b  */
    /* JADX WARN: Code duplicated, block: B:283:0x060a A[EDGE_INSN: B:283:0x060a->B:297:0x064c BREAK  A[LOOP:22: B:248:0x0546->B:542:?]] */
    /* JADX WARN: Code duplicated, block: B:284:0x0615  */
    /* JADX WARN: Code duplicated, block: B:286:0x061b  */
    /* JADX WARN: Code duplicated, block: B:296:0x064b A[EDGE_INSN: B:296:0x064b->B:297:0x064c BREAK  A[LOOP:22: B:248:0x0546->B:542:?]] */
    /* JADX WARN: Code duplicated, block: B:336:0x0705  */
    /* JADX WARN: Code duplicated, block: B:337:0x0708  */
    /* JADX WARN: Code duplicated, block: B:340:0x070c  */
    /* JADX WARN: Code duplicated, block: B:343:0x0711  */
    /* JADX WARN: Code duplicated, block: B:349:0x0723 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:350:0x0725  */
    /* JADX WARN: Code duplicated, block: B:351:0x072d  */
    /* JADX WARN: Code duplicated, block: B:353:0x0749  */
    /* JADX WARN: Code duplicated, block: B:388:0x0837  */
    /* JADX WARN: Code duplicated, block: B:398:0x0872  */
    /* JADX WARN: Code duplicated, block: B:425:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:462:0x09c0  */
    /* JADX WARN: Code duplicated, block: B:465:0x09d3  */
    /* JADX WARN: Code duplicated, block: B:467:0x09e7 A[LOOP:10: B:463:0x09cd->B:467:0x09e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:470:0x09f7  */
    /* JADX WARN: Code duplicated, block: B:472:0x0a0d  */
    /* JADX WARN: Code duplicated, block: B:484:0x074e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:485:? A[LOOP:1: B:322:0x06d0->B:485:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:506:0x09eb A[EDGE_INSN: B:506:0x09eb->B:468:0x09eb BREAK  A[LOOP:10: B:463:0x09cd->B:467:0x09e7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:509:0x0a0f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:529:0x0416 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:537:0x04ed A[EDGE_INSN: B:537:0x04ed->B:225:0x04ed BREAK  A[LOOP:20: B:221:0x04cd->B:538:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:540:0x056f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:541:0x055e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:542:? A[LOOP:22: B:248:0x0546->B:542:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:550:0x0522 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:551:0x0542 A[EDGE_INSN: B:551:0x0542->B:247:0x0542 BREAK  A[LOOP:26: B:242:0x0529->B:246:0x053f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x01b9 A[EDGE_INSN: B:67:0x01b9->B:85:0x021d BREAK  A[LOOP:27: B:69:0x01c4->B:555:0x01c4, LOOP_LABEL: LOOP:27: B:69:0x01c4->B:555:0x01c4]] */
    /* JADX WARN: Instruction removed from duplicated block: B:211:0x04a4, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v102, types: [d98.d07] */
    /* JADX WARN: Type inference failed for: r0v103, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v113, types: [d98.d03] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v77, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v79, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v80, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v81 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v28, types: [h9.cj] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v8, types: [p76.l] */
    public final void B22(f89.s sVar, List list, List list2) {
        d98 d98VarBK;
        boolean z;
        d98 d98Var;
        boolean z8;
        boolean z10;
        boolean z11;
        Object next;
        e6.n nVar;
        HashMap map;
        int i;
        Integer num;
        ListIterator listIterator;
        j4.b6 b6Var;
        Object next2;
        d03 d03Var;
        ?? arrayList;
        Iterator it;
        int i24;
        Iterator it2;
        List list3;
        e6.n nVar2;
        Integer num2;
        List list4;
        Iterator it3;
        boolean z12;
        Object next3;
        int i39;
        e6.n nVar3;
        ?? DT;
        String strC4;
        ArrayList arrayList2;
        List arrayList3;
        int size;
        int i100;
        List list5;
        f88.k3 k3Var;
        boolean z13;
        List list6;
        ?? R;
        e92.cc ccVar;
        d05 d05Var;
        String str;
        boolean z14;
        e92.f8 f8Var = this.PZ;
        f8Var.C().getClass();
        int iS6 = S6();
        f89.w wVar = sVar.B;
        f60.g6 g6Var = wVar.V;
        e92.dx dxVar = this.XP;
        k26.s sVar2 = dxVar.J;
        f60.g8 g8Var = g6Var.B;
        f89.b bVar = (f89.b) p52.b2.C3(wVar.D.B);
        this.W7.setValue(f60.g6.B(g6Var, b97.C0(sVar2, g8Var, bVar != null ? bVar.C() : null), 0, 14));
        List listC1 = list;
        if (this.X4) {
            f88.pg pgVar = wVar.Z;
            if (pgVar != this.SJ) {
                this.SJ = pgVar;
                this.SK = d75.B3(pgVar);
            }
            listC1 = d75.C1(list, this.SK, list2, wVar.Z.C);
        }
        bh9 bh9Var = this.X3;
        e92.z zVar = this.X5;
        List listP = listC1;
        if (zVar != null) {
            h9.cj cjVar = zVar.B8;
            boolean zV = this.B79.V();
            if (!q33.k.BB(wVar.L)) {
                z14 = wVar.R;
            }
            Map mapG = bh9Var.CC.G();
            Map map2 = (Map) cjVar.getValue();
            listP = e92.z.P(listC1, zV, z14, zVar, mapG);
            if (!p70.q.H((Map) cjVar.getValue(), map2)) {
                listP = e92.z.P(listC1, zV, z14, zVar, mapG);
            }
        }
        d07 d07Var = (d05) p52.b2.CF(list2);
        if (d07Var == null) {
            Integer numBK = d75.BK(listP);
            d07Var = null;
            if (numBK != null) {
                d07Var = (d07) listP.get(numBK.intValue());
            }
        }
        PK(d07Var, sVar);
        boolean z15 = this.B67;
        p51.p pVar = this.P6;
        j4.x xVar = this.SL;
        List listCB = p52.b9.CF;
        e98.x xVar2 = this.S5;
        if (z15) {
            int iS7 = ((S6() + listP.size()) + list2.size()) - ((iS6 + SC().size()) + xVar.size());
            e6.s sVarZ = SF().Z();
            SF().B(iS7 + (sVarZ.C() - 1), -k67.bc_.G(sVarZ));
        } else if (xVar2 == null) {
            if (d2.fn.X(f8Var.C().M1) == 0) {
                d98VarBK = null;
                break;
            }
            e6.b8 b8VarSF = SF();
            j4.x xVarSC = SC();
            int iS8 = S6();
            if (b8VarSF.P() && !d75.B2(b8VarSF) && (nVar3 = (e6.n) p52.b2.C3(d75.B8(b8VarSF.Z().M()))) != null) {
                ListIterator listIterator2 = xVarSC.listIterator();
                int i101 = 0;
                while (true) {
                    j4.b6 b6Var2 = (j4.b6) listIterator2;
                    if (!b6Var2.hasNext()) {
                        i101 = -1;
                        break;
                    } else if (d75.BN((d07) b6Var2.next()).equals(nVar3.getKey())) {
                        break;
                    } else {
                        i101++;
                    }
                }
                if (i101 >= 0 && iS6 + i101 == nVar3.getIndex()) {
                    Object obj = xVarSC.get(i101);
                    d03 d03Var2 = obj instanceof d03 ? (d03) obj : null;
                    if (d03Var2 == null) {
                        d98VarBK = null;
                        break;
                    }
                    Iterator it4 = listP.iterator();
                    int i102 = 0;
                    while (true) {
                        if (!it4.hasNext()) {
                            i102 = -1;
                            break;
                        } else if (d75.BN((d07) it4.next()).equals(nVar3.getKey())) {
                            break;
                        } else {
                            i102++;
                        }
                    }
                    Object objC4 = p52.b2.C4(listP, i102);
                    d03 d03Var3 = objC4 instanceof d03 ? (d03) objC4 : null;
                    if (d03Var3 == null) {
                        d98VarBK = null;
                        break;
                    }
                    List listSubList = listP.subList(0, i102);
                    if (listSubList.isEmpty()) {
                        DT = listCB;
                        break loop27;
                    }
                    ListIterator listIterator3 = listSubList.listIterator(listSubList.size());
                    loop27: while (true) {
                        if (!listIterator3.hasPrevious()) {
                            DT = p52.b2.DT(listSubList);
                            break;
                        }
                        d07 d07Var2 = (d07) listIterator3.previous();
                        if (!xVarSC.isEmpty()) {
                            ListIterator listIterator4 = xVarSC.listIterator();
                            while (true) {
                                j4.b6 b6Var3 = (j4.b6) listIterator4;
                                if (b6Var3.hasNext()) {
                                    if (d75.BN((d07) b6Var3.next()).equals(d75.BN(d07Var2))) {
                                        listIterator3.next();
                                        int size2 = listSubList.size() - listIterator3.nextIndex();
                                        if (size2 == 0) {
                                            DT = listCB;
                                            break loop27;
                                        }
                                        DT = new ArrayList(size2);
                                        while (listIterator3.hasNext()) {
                                            DT.add(listIterator3.next());
                                        }
                                        break loop27;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                    if (!DT.isEmpty()) {
                        String strC5 = c39.C4(d03Var2);
                        String strC6 = c39.C4(d03Var3);
                        ArrayList arrayList4 = new ArrayList(p52.b3.B5(DT, 10));
                        Iterator it5 = DT.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                if (!arrayList4.isEmpty()) {
                                    int size3 = arrayList4.size();
                                    int i103 = 0;
                                    while (true) {
                                        if (i103 < size3) {
                                            Object obj2 = arrayList4.get(i103);
                                            i103++;
                                            String str2 = (String) obj2;
                                            if (str2.length() == 0 || !p79.x.CF(strC5, str2, false) || p79.x.CF(strC6, str2, false)) {
                                            }
                                        }
                                    }
                                }
                                d98VarBK = d82.BK((iS8 + i102) - DT.size(), nVar3);
                                break;
                            }
                            d07 d07Var3 = (d07) it5.next();
                            d03 d03Var4 = d07Var3 instanceof d03 ? (d03) d07Var3 : null;
                            if (d03Var4 != null && (strC4 = c39.C4(d03Var4)) != null) {
                                arrayList4.add(strC4);
                            }
                            d98VarBK = null;
                            break;
                        }
                    }
                    d98VarBK = null;
                    break;
                }
                d98VarBK = null;
                break;
            }
            d98VarBK = null;
            break;
            d98 d98Var2 = null;
            if (d98VarBK == null && ((!pVar.C() || !RZ().XR()) && pz.T(this) == null && !SF().M.G())) {
                d98Var2 = new d98(((h9.cf) SF().G.C).N(), ((h9.cf) SF().G.D).N());
            }
            e6.b8 b8VarSF2 = SF();
            j4.x xVarSC2 = SC();
            int iS9 = S6();
            if (b97.CS(dxVar.J, f8Var.C().M2) != 1) {
                z = SF().M.G() ? false : true;
            }
            List listM = b8VarSF2.Z().M();
            boolean zB2 = d75.B2(b8VarSF2);
            d07 d07Var4 = (d07) p52.b2.C3(xVarSC2);
            if (d07Var4 == null) {
                d98Var = null;
                break;
            }
            String strBN = d75.BN(d07Var4);
            d07 d07Var5 = (d07) p52.b2.C3(listP);
            if (d07Var5 == null) {
                d98Var = null;
                break;
            }
            String strBN2 = d75.BN(d07Var5);
            boolean zEquals = strBN2.equals(strBN);
            if (Math.abs(listP.size() - xVarSC2.size()) > 64) {
                z8 = Math.abs(d75.C0(listP) - d75.C0(xVarSC2)) > 64;
            }
            if (zEquals) {
                z10 = z8 ? false : true;
            }
            if (d98Var2 != null) {
                d07 d07Var6 = (d07) p52.b2.C4(xVarSC2, d98Var2.B - iS6);
                String strBN3 = d07Var6 != null ? d75.BN(d07Var6) : null;
                d07 d07Var7 = (d07) p52.b2.C4(listP, d98Var2.B - iS9);
                z11 = p70.q.H(strBN3, d07Var7 != null ? d75.BN(d07Var7) : null) ? false : true;
            }
            if (z10 && !z11 && (!z || iS6 == iS9)) {
                d98Var = null;
                break;
            }
            List listB8 = d75.B8(listM);
            Iterator it6 = listB8.iterator();
            do {
                next = null;
                if (!it6.hasNext()) {
                    break;
                } else {
                    next = it6.next();
                }
            } while (((e6.n) next).getKey() instanceof f4);
            e6.n nVar4 = (e6.n) next;
            if (nVar4 == null) {
                d98Var = null;
                break;
            }
            if (!list2.isEmpty()) {
                Iterator it7 = list2.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        nVar = (e6.n) p52.b2.C1(listB8);
                        if ((nVar.getKey() instanceof f4) || nVar.getKey() == f4.CF) {
                            map = new HashMap(listP.size());
                            i = 0;
                            for (Object obj3 : listP) {
                                i39 = i + 1;
                                if (i < 0) {
                                    p52.v.B3();
                                    throw null;
                                }
                                map.put(d75.BN((d07) obj3), Integer.valueOf(i));
                                i = i39;
                            }
                            num = (Integer) map.get(nVar4.getKey());
                            if (!z && ((!zEquals || iS6 != iS9) && num != null && p70.q.H(nVar4.getKey(), strBN))) {
                                Iterator it8 = listB8.iterator();
                                while (true) {
                                    next3 = null;
                                    if (!it8.hasNext()) {
                                        break;
                                    }
                                    next3 = it8.next();
                                    e6.n nVar5 = (e6.n) next3;
                                    if (nVar5.getIndex() > nVar4.getIndex() && map.containsKey(nVar5.getKey())) {
                                        break;
                                    }
                                }
                                e6.n nVar6 = (e6.n) next3;
                                if (nVar6 != null) {
                                    d98Var = d82.BK(((Number) p52.bk.B9(map, nVar6.getKey())).intValue() + iS9, nVar6);
                                } else if (z10) {
                                    if (num != null) {
                                        int iIntValue = iS9 + num.intValue();
                                        if (z10) {
                                            z12 = true;
                                        } else {
                                            z12 = false;
                                            if (nVar.getIndex() == nVar4.getIndex()) {
                                                z12 = true;
                                            }
                                        }
                                        d98Var = d82.BK(iIntValue, nVar4);
                                        if (z12) {
                                            Integer numBF = d82.BF(xVarSC2, iS6, nVar4.getKey());
                                            if (numBF != null) {
                                            }
                                            if (d98Var2 != null) {
                                            }
                                        }
                                    } else {
                                        listIterator = xVarSC2.listIterator();
                                        do {
                                            b6Var = (j4.b6) listIterator;
                                            next2 = null;
                                            if (!b6Var.hasNext()) {
                                                break;
                                                break;
                                            }
                                            next2 = b6Var.next();
                                        } while (!d75.BN((d07) next2).equals(nVar4.getKey()));
                                        if (next2 instanceof d03) {
                                            d03Var = (d03) next2;
                                        } else {
                                            d03Var = null;
                                        }
                                        arrayList = 0;
                                        arrayList = 0;
                                        if (d03Var != null) {
                                            arrayList = new ArrayList(p52.b3.B5(list4, 10));
                                            it3 = list4.iterator();
                                            while (it3.hasNext()) {
                                                arrayList.add(((k32.d5) it3.next()).B);
                                            }
                                        }
                                        if (arrayList == 0) {
                                            arrayList = listCB;
                                        }
                                        if (d03Var == null) {
                                            i24 = -1;
                                            break;
                                        }
                                        it = listP.iterator();
                                        i24 = 0;
                                        while (true) {
                                            if (!it.hasNext()) {
                                                i24 = -1;
                                                break;
                                            } else {
                                                if (d82.BB((d07) it.next(), d75.BN(d03Var), arrayList)) {
                                                    break;
                                                    break;
                                                }
                                                i24++;
                                            }
                                        }
                                        it2 = listB8.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                nVar2 = (e6.n) it2.next();
                                                num2 = (Integer) map.get(nVar2.getKey());
                                                if (num2 != null) {
                                                    d98Var = d82.C0(iS6, iS9, nVar, nVar2, num2.intValue() + iS9, i24 >= 0);
                                                    break;
                                                }
                                            } else {
                                                if (i24 >= 0) {
                                                    if (!p70.q.H(nVar4.getKey(), strBN)) {
                                                        d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                                        break;
                                                    } else {
                                                        d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                                        break;
                                                    }
                                                }
                                                if (strBN2.equals(strBN)) {
                                                }
                                            }
                                        }
                                    }
                                } else if (num != null) {
                                    int iIntValue2 = iS9 + num.intValue();
                                    if (z10) {
                                        z12 = false;
                                        if (nVar.getIndex() == nVar4.getIndex()) {
                                            z12 = true;
                                        }
                                    } else {
                                        z12 = true;
                                    }
                                    d98Var = d82.BK(iIntValue2, nVar4);
                                    if (z12) {
                                        Integer numBF2 = d82.BF(xVarSC2, iS6, nVar4.getKey());
                                        if (numBF2 != null) {
                                        }
                                        if (d98Var2 != null) {
                                        }
                                    }
                                } else {
                                    listIterator = xVarSC2.listIterator();
                                    do {
                                        b6Var = (j4.b6) listIterator;
                                        next2 = null;
                                        if (!b6Var.hasNext()) {
                                            break;
                                            break;
                                        }
                                        next2 = b6Var.next();
                                    } while (!d75.BN((d07) next2).equals(nVar4.getKey()));
                                    if (next2 instanceof d03) {
                                        d03Var = (d03) next2;
                                    } else {
                                        d03Var = null;
                                    }
                                    arrayList = 0;
                                    arrayList = 0;
                                    if (d03Var != null) {
                                        arrayList = new ArrayList(p52.b3.B5(list4, 10));
                                        it3 = list4.iterator();
                                        while (it3.hasNext()) {
                                            arrayList.add(((k32.d5) it3.next()).B);
                                        }
                                    }
                                    if (arrayList == 0) {
                                        arrayList = listCB;
                                    }
                                    if (d03Var == null) {
                                        i24 = -1;
                                        break;
                                    }
                                    it = listP.iterator();
                                    i24 = 0;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            i24 = -1;
                                            break;
                                        } else {
                                            if (d82.BB((d07) it.next(), d75.BN(d03Var), arrayList)) {
                                                break;
                                                break;
                                            }
                                            i24++;
                                        }
                                    }
                                    it2 = listB8.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            nVar2 = (e6.n) it2.next();
                                            num2 = (Integer) map.get(nVar2.getKey());
                                            if (num2 != null) {
                                                d98Var = d82.C0(iS6, iS9, nVar, nVar2, num2.intValue() + iS9, i24 >= 0);
                                                break;
                                            }
                                        } else {
                                            if (i24 >= 0) {
                                                if (!p70.q.H(nVar4.getKey(), strBN)) {
                                                    d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                                    break;
                                                } else {
                                                    d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                                    break;
                                                }
                                            }
                                            if (strBN2.equals(strBN)) {
                                            }
                                        }
                                    }
                                }
                            } else if (z10 || z11) {
                                if (num != null) {
                                    int iIntValue3 = iS9 + num.intValue();
                                    if (z10) {
                                        z12 = false;
                                        if (nVar.getIndex() == nVar4.getIndex() && Math.abs(iIntValue3 - nVar4.getIndex()) <= 64) {
                                            z12 = true;
                                        }
                                    } else {
                                        z12 = true;
                                    }
                                    d98Var = d82.BK(iIntValue3, nVar4);
                                    if (z12) {
                                        Integer numBF3 = d82.BF(xVarSC2, iS6, nVar4.getKey());
                                        d98 d98VarBK2 = numBF3 != null ? d82.BK(numBF3.intValue(), nVar4) : null;
                                        if (d98Var2 != null || !d98Var2.equals(d98VarBK2) || d98Var2.equals(d98Var)) {
                                        }
                                    }
                                } else {
                                    listIterator = xVarSC2.listIterator();
                                    do {
                                        b6Var = (j4.b6) listIterator;
                                        next2 = null;
                                        if (!b6Var.hasNext()) {
                                            break;
                                        } else {
                                            next2 = b6Var.next();
                                        }
                                    } while (!d75.BN((d07) next2).equals(nVar4.getKey()));
                                    if (next2 instanceof d03) {
                                        d03Var = (d03) next2;
                                    } else {
                                        d03Var = null;
                                    }
                                    arrayList = 0;
                                    arrayList = 0;
                                    if (d03Var != null && (list4 = d03Var.B4) != null) {
                                        arrayList = new ArrayList(p52.b3.B5(list4, 10));
                                        it3 = list4.iterator();
                                        while (it3.hasNext()) {
                                            arrayList.add(((k32.d5) it3.next()).B);
                                        }
                                    }
                                    if (arrayList == 0) {
                                        arrayList = listCB;
                                    }
                                    if (d03Var == null) {
                                        i24 = -1;
                                        break;
                                    }
                                    it = listP.iterator();
                                    i24 = 0;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            i24 = -1;
                                            break;
                                        } else if (d82.BB((d07) it.next(), d75.BN(d03Var), arrayList)) {
                                            break;
                                        } else {
                                            i24++;
                                        }
                                    }
                                    it2 = listB8.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            nVar2 = (e6.n) it2.next();
                                            num2 = (Integer) map.get(nVar2.getKey());
                                            if (num2 != null) {
                                                d98Var = d82.C0(iS6, iS9, nVar, nVar2, num2.intValue() + iS9, i24 >= 0);
                                                break;
                                            }
                                        } else {
                                            if (i24 >= 0) {
                                                if (!p70.q.H(nVar4.getKey(), strBN) && nVar4.getIndex() == iS6) {
                                                    d07 d07Var8 = (d07) listP.get(i24);
                                                    d03 d03Var5 = d07Var8 instanceof d03 ? (d03) d07Var8 : null;
                                                    if (d03Var5 != null && (list3 = d03Var5.B4) != null) {
                                                        ArrayList arrayList5 = new ArrayList(p52.b3.B5(list3, 10));
                                                        Iterator it9 = list3.iterator();
                                                        while (it9.hasNext()) {
                                                            arrayList5.add(((k32.d5) it9.next()).B);
                                                        }
                                                        ?? nVar7 = new p76.n(1, arrayList5.size() - arrayList.size(), 1);
                                                        if (!(nVar7 instanceof Collection) || !((Collection) nVar7).isEmpty()) {
                                                            Iterator it10 = nVar7.iterator();
                                                            while (true) {
                                                                if (((p76.m) it10).CH) {
                                                                    int iNextInt = ((p52.bh) it10).nextInt();
                                                                    if (p70.q.H(arrayList5.subList(iNextInt, arrayList.size() + iNextInt), arrayList)) {
                                                                        if (!zB2) {
                                                                            d98Var = new d98(iS9 + i24 + 1, -(nVar4.getOffset() + nVar4.C()));
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                                d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                                                break;
                                                            }
                                                        }
                                                        d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                                        break;
                                                    }
                                                    d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                                    break;
                                                }
                                                d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                                break;
                                            }
                                            if (!strBN2.equals(strBN) || map.containsKey(strBN) || xVarSC2.isEmpty()) {
                                                break;
                                            }
                                            ListIterator listIterator5 = xVarSC2.listIterator();
                                            while (true) {
                                                j4.b6 b6Var4 = (j4.b6) listIterator5;
                                                if (b6Var4.hasNext()) {
                                                    if (d75.BN((d07) b6Var4.next()).equals(strBN2)) {
                                                        d98Var = new d98(0, 0);
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d75.BN((d07) it7.next()).equals(nVar4.getKey())) {
                    }
                    d98Var = null;
                    break;
                }
            }
            nVar = (e6.n) p52.b2.C1(listB8);
            if (nVar.getKey() instanceof f4) {
                map = new HashMap(listP.size());
                i = 0;
                while (r17.hasNext()) {
                    i39 = i + 1;
                    if (i < 0) {
                        p52.v.B3();
                        throw null;
                    }
                    map.put(d75.BN((d07) obj3), Integer.valueOf(i));
                    i = i39;
                }
                num = (Integer) map.get(nVar4.getKey());
                if (!z) {
                    if (z10) {
                        if (num != null) {
                            int iIntValue4 = iS9 + num.intValue();
                            if (z10) {
                                z12 = false;
                                if (nVar.getIndex() == nVar4.getIndex()) {
                                    z12 = true;
                                }
                            } else {
                                z12 = true;
                            }
                            d98Var = d82.BK(iIntValue4, nVar4);
                            if (z12) {
                                Integer numBF4 = d82.BF(xVarSC2, iS6, nVar4.getKey());
                                if (numBF4 != null) {
                                }
                                if (d98Var2 != null) {
                                    d98Var = null;
                                    break;
                                } else {
                                    d98Var = null;
                                    break;
                                }
                            }
                        } else {
                            listIterator = xVarSC2.listIterator();
                            do {
                                b6Var = (j4.b6) listIterator;
                                next2 = null;
                                if (!b6Var.hasNext()) {
                                    break;
                                    break;
                                }
                                next2 = b6Var.next();
                            } while (!d75.BN((d07) next2).equals(nVar4.getKey()));
                            if (next2 instanceof d03) {
                                d03Var = (d03) next2;
                            } else {
                                d03Var = null;
                            }
                            arrayList = 0;
                            arrayList = 0;
                            if (d03Var != null) {
                                arrayList = new ArrayList(p52.b3.B5(list4, 10));
                                it3 = list4.iterator();
                                while (it3.hasNext()) {
                                    arrayList.add(((k32.d5) it3.next()).B);
                                }
                            }
                            if (arrayList == 0) {
                                arrayList = listCB;
                            }
                            if (d03Var == null) {
                                i24 = -1;
                                break;
                            }
                            it = listP.iterator();
                            i24 = 0;
                            while (true) {
                                if (!it.hasNext()) {
                                    i24 = -1;
                                    break;
                                } else {
                                    if (d82.BB((d07) it.next(), d75.BN(d03Var), arrayList)) {
                                        break;
                                        break;
                                    }
                                    i24++;
                                }
                            }
                            it2 = listB8.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (i24 >= 0) {
                                        if (strBN2.equals(strBN)) {
                                            d98Var = null;
                                            break;
                                        } else {
                                            d98Var = null;
                                            break;
                                        }
                                    }
                                    if (!p70.q.H(nVar4.getKey(), strBN)) {
                                        d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                        break;
                                    } else {
                                        d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                        break;
                                    }
                                }
                                nVar2 = (e6.n) it2.next();
                                num2 = (Integer) map.get(nVar2.getKey());
                                if (num2 != null) {
                                    d98Var = d82.C0(iS6, iS9, nVar, nVar2, num2.intValue() + iS9, i24 >= 0);
                                    break;
                                }
                            }
                        }
                    } else if (num != null) {
                        int iIntValue5 = iS9 + num.intValue();
                        if (z10) {
                            z12 = false;
                            if (nVar.getIndex() == nVar4.getIndex()) {
                                z12 = true;
                            }
                        } else {
                            z12 = true;
                        }
                        d98Var = d82.BK(iIntValue5, nVar4);
                        if (z12) {
                            Integer numBF5 = d82.BF(xVarSC2, iS6, nVar4.getKey());
                            if (numBF5 != null) {
                            }
                            if (d98Var2 != null) {
                                d98Var = null;
                                break;
                            } else {
                                d98Var = null;
                                break;
                            }
                        }
                    } else {
                        listIterator = xVarSC2.listIterator();
                        do {
                            b6Var = (j4.b6) listIterator;
                            next2 = null;
                            if (!b6Var.hasNext()) {
                                break;
                                break;
                            }
                            next2 = b6Var.next();
                        } while (!d75.BN((d07) next2).equals(nVar4.getKey()));
                        if (next2 instanceof d03) {
                            d03Var = (d03) next2;
                        } else {
                            d03Var = null;
                        }
                        arrayList = 0;
                        arrayList = 0;
                        if (d03Var != null) {
                            arrayList = new ArrayList(p52.b3.B5(list4, 10));
                            it3 = list4.iterator();
                            while (it3.hasNext()) {
                                arrayList.add(((k32.d5) it3.next()).B);
                            }
                        }
                        if (arrayList == 0) {
                            arrayList = listCB;
                        }
                        if (d03Var == null) {
                            i24 = -1;
                            break;
                        }
                        it = listP.iterator();
                        i24 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i24 = -1;
                                break;
                            } else {
                                if (d82.BB((d07) it.next(), d75.BN(d03Var), arrayList)) {
                                    break;
                                    break;
                                }
                                i24++;
                            }
                        }
                        it2 = listB8.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (i24 >= 0) {
                                    if (strBN2.equals(strBN)) {
                                        d98Var = null;
                                        break;
                                    } else {
                                        d98Var = null;
                                        break;
                                    }
                                }
                                if (!p70.q.H(nVar4.getKey(), strBN)) {
                                    d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                    break;
                                } else {
                                    d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                    break;
                                }
                            }
                            nVar2 = (e6.n) it2.next();
                            num2 = (Integer) map.get(nVar2.getKey());
                            if (num2 != null) {
                                d98Var = d82.C0(iS6, iS9, nVar, nVar2, num2.intValue() + iS9, i24 >= 0);
                                break;
                            }
                        }
                    }
                } else if (z10) {
                    if (num != null) {
                        int iIntValue6 = iS9 + num.intValue();
                        if (z10) {
                            z12 = false;
                            if (nVar.getIndex() == nVar4.getIndex()) {
                                z12 = true;
                            }
                        } else {
                            z12 = true;
                        }
                        d98Var = d82.BK(iIntValue6, nVar4);
                        if (z12) {
                            Integer numBF6 = d82.BF(xVarSC2, iS6, nVar4.getKey());
                            if (numBF6 != null) {
                            }
                            if (d98Var2 != null) {
                                d98Var = null;
                                break;
                            } else {
                                d98Var = null;
                                break;
                            }
                        }
                    } else {
                        listIterator = xVarSC2.listIterator();
                        do {
                            b6Var = (j4.b6) listIterator;
                            next2 = null;
                            if (!b6Var.hasNext()) {
                                break;
                                break;
                            }
                            next2 = b6Var.next();
                        } while (!d75.BN((d07) next2).equals(nVar4.getKey()));
                        if (next2 instanceof d03) {
                            d03Var = (d03) next2;
                        } else {
                            d03Var = null;
                        }
                        arrayList = 0;
                        arrayList = 0;
                        if (d03Var != null) {
                            arrayList = new ArrayList(p52.b3.B5(list4, 10));
                            it3 = list4.iterator();
                            while (it3.hasNext()) {
                                arrayList.add(((k32.d5) it3.next()).B);
                            }
                        }
                        if (arrayList == 0) {
                            arrayList = listCB;
                        }
                        if (d03Var == null) {
                            i24 = -1;
                            break;
                        }
                        it = listP.iterator();
                        i24 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i24 = -1;
                                break;
                            } else {
                                if (d82.BB((d07) it.next(), d75.BN(d03Var), arrayList)) {
                                    break;
                                    break;
                                }
                                i24++;
                            }
                        }
                        it2 = listB8.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (i24 >= 0) {
                                    if (strBN2.equals(strBN)) {
                                        d98Var = null;
                                        break;
                                    } else {
                                        d98Var = null;
                                        break;
                                    }
                                }
                                if (!p70.q.H(nVar4.getKey(), strBN)) {
                                    d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                    break;
                                } else {
                                    d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                    break;
                                }
                            }
                            nVar2 = (e6.n) it2.next();
                            num2 = (Integer) map.get(nVar2.getKey());
                            if (num2 != null) {
                                d98Var = d82.C0(iS6, iS9, nVar, nVar2, num2.intValue() + iS9, i24 >= 0);
                                break;
                            }
                        }
                    }
                } else if (num != null) {
                    int iIntValue7 = iS9 + num.intValue();
                    if (z10) {
                        z12 = false;
                        if (nVar.getIndex() == nVar4.getIndex()) {
                            z12 = true;
                        }
                    } else {
                        z12 = true;
                    }
                    d98Var = d82.BK(iIntValue7, nVar4);
                    if (z12) {
                        Integer numBF7 = d82.BF(xVarSC2, iS6, nVar4.getKey());
                        if (numBF7 != null) {
                        }
                        if (d98Var2 != null) {
                            d98Var = null;
                            break;
                        } else {
                            d98Var = null;
                            break;
                        }
                    }
                } else {
                    listIterator = xVarSC2.listIterator();
                    do {
                        b6Var = (j4.b6) listIterator;
                        next2 = null;
                        if (!b6Var.hasNext()) {
                            break;
                            break;
                        }
                        next2 = b6Var.next();
                    } while (!d75.BN((d07) next2).equals(nVar4.getKey()));
                    if (next2 instanceof d03) {
                        d03Var = (d03) next2;
                    } else {
                        d03Var = null;
                    }
                    arrayList = 0;
                    arrayList = 0;
                    if (d03Var != null) {
                        arrayList = new ArrayList(p52.b3.B5(list4, 10));
                        it3 = list4.iterator();
                        while (it3.hasNext()) {
                            arrayList.add(((k32.d5) it3.next()).B);
                        }
                    }
                    if (arrayList == 0) {
                        arrayList = listCB;
                    }
                    if (d03Var == null) {
                        i24 = -1;
                        break;
                    }
                    it = listP.iterator();
                    i24 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i24 = -1;
                            break;
                        } else {
                            if (d82.BB((d07) it.next(), d75.BN(d03Var), arrayList)) {
                                break;
                                break;
                            }
                            i24++;
                        }
                    }
                    it2 = listB8.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (i24 >= 0) {
                                if (strBN2.equals(strBN)) {
                                    d98Var = null;
                                    break;
                                } else {
                                    d98Var = null;
                                    break;
                                }
                            }
                            if (!p70.q.H(nVar4.getKey(), strBN)) {
                                d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                break;
                            } else {
                                d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                break;
                            }
                        }
                        nVar2 = (e6.n) it2.next();
                        num2 = (Integer) map.get(nVar2.getKey());
                        if (num2 != null) {
                            d98Var = d82.C0(iS6, iS9, nVar, nVar2, num2.intValue() + iS9, i24 >= 0);
                            break;
                        }
                    }
                }
            } else {
                map = new HashMap(listP.size());
                i = 0;
                while (r17.hasNext()) {
                    i39 = i + 1;
                    if (i < 0) {
                        p52.v.B3();
                        throw null;
                    }
                    map.put(d75.BN((d07) obj3), Integer.valueOf(i));
                    i = i39;
                }
                num = (Integer) map.get(nVar4.getKey());
                if (!z) {
                    if (z10) {
                        if (num != null) {
                            int iIntValue8 = iS9 + num.intValue();
                            if (z10) {
                                z12 = false;
                                if (nVar.getIndex() == nVar4.getIndex()) {
                                    z12 = true;
                                }
                            } else {
                                z12 = true;
                            }
                            d98Var = d82.BK(iIntValue8, nVar4);
                            if (z12) {
                                Integer numBF8 = d82.BF(xVarSC2, iS6, nVar4.getKey());
                                if (numBF8 != null) {
                                }
                                if (d98Var2 != null) {
                                    d98Var = null;
                                    break;
                                } else {
                                    d98Var = null;
                                    break;
                                }
                            }
                        } else {
                            listIterator = xVarSC2.listIterator();
                            do {
                                b6Var = (j4.b6) listIterator;
                                next2 = null;
                                if (!b6Var.hasNext()) {
                                    break;
                                    break;
                                }
                                next2 = b6Var.next();
                            } while (!d75.BN((d07) next2).equals(nVar4.getKey()));
                            if (next2 instanceof d03) {
                                d03Var = (d03) next2;
                            } else {
                                d03Var = null;
                            }
                            arrayList = 0;
                            arrayList = 0;
                            if (d03Var != null) {
                                arrayList = new ArrayList(p52.b3.B5(list4, 10));
                                it3 = list4.iterator();
                                while (it3.hasNext()) {
                                    arrayList.add(((k32.d5) it3.next()).B);
                                }
                            }
                            if (arrayList == 0) {
                                arrayList = listCB;
                            }
                            if (d03Var == null) {
                                i24 = -1;
                                break;
                            }
                            it = listP.iterator();
                            i24 = 0;
                            while (true) {
                                if (!it.hasNext()) {
                                    i24 = -1;
                                    break;
                                } else {
                                    if (d82.BB((d07) it.next(), d75.BN(d03Var), arrayList)) {
                                        break;
                                        break;
                                    }
                                    i24++;
                                }
                            }
                            it2 = listB8.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (i24 >= 0) {
                                        if (strBN2.equals(strBN)) {
                                            d98Var = null;
                                            break;
                                        } else {
                                            d98Var = null;
                                            break;
                                        }
                                    }
                                    if (!p70.q.H(nVar4.getKey(), strBN)) {
                                        d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                        break;
                                    } else {
                                        d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                        break;
                                    }
                                }
                                nVar2 = (e6.n) it2.next();
                                num2 = (Integer) map.get(nVar2.getKey());
                                if (num2 != null) {
                                    d98Var = d82.C0(iS6, iS9, nVar, nVar2, num2.intValue() + iS9, i24 >= 0);
                                    break;
                                }
                            }
                        }
                    } else if (num != null) {
                        int iIntValue9 = iS9 + num.intValue();
                        if (z10) {
                            z12 = false;
                            if (nVar.getIndex() == nVar4.getIndex()) {
                                z12 = true;
                            }
                        } else {
                            z12 = true;
                        }
                        d98Var = d82.BK(iIntValue9, nVar4);
                        if (z12) {
                            Integer numBF9 = d82.BF(xVarSC2, iS6, nVar4.getKey());
                            if (numBF9 != null) {
                            }
                            if (d98Var2 != null) {
                                d98Var = null;
                                break;
                            } else {
                                d98Var = null;
                                break;
                            }
                        }
                    } else {
                        listIterator = xVarSC2.listIterator();
                        do {
                            b6Var = (j4.b6) listIterator;
                            next2 = null;
                            if (!b6Var.hasNext()) {
                                break;
                                break;
                            }
                            next2 = b6Var.next();
                        } while (!d75.BN((d07) next2).equals(nVar4.getKey()));
                        if (next2 instanceof d03) {
                            d03Var = (d03) next2;
                        } else {
                            d03Var = null;
                        }
                        arrayList = 0;
                        arrayList = 0;
                        if (d03Var != null) {
                            arrayList = new ArrayList(p52.b3.B5(list4, 10));
                            it3 = list4.iterator();
                            while (it3.hasNext()) {
                                arrayList.add(((k32.d5) it3.next()).B);
                            }
                        }
                        if (arrayList == 0) {
                            arrayList = listCB;
                        }
                        if (d03Var == null) {
                            i24 = -1;
                            break;
                        }
                        it = listP.iterator();
                        i24 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i24 = -1;
                                break;
                            } else {
                                if (d82.BB((d07) it.next(), d75.BN(d03Var), arrayList)) {
                                    break;
                                    break;
                                }
                                i24++;
                            }
                        }
                        it2 = listB8.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (i24 >= 0) {
                                    if (strBN2.equals(strBN)) {
                                        d98Var = null;
                                        break;
                                    } else {
                                        d98Var = null;
                                        break;
                                    }
                                }
                                if (!p70.q.H(nVar4.getKey(), strBN)) {
                                    d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                    break;
                                } else {
                                    d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                    break;
                                }
                            }
                            nVar2 = (e6.n) it2.next();
                            num2 = (Integer) map.get(nVar2.getKey());
                            if (num2 != null) {
                                d98Var = d82.C0(iS6, iS9, nVar, nVar2, num2.intValue() + iS9, i24 >= 0);
                                break;
                            }
                        }
                    }
                } else if (z10) {
                    if (num != null) {
                        int iIntValue10 = iS9 + num.intValue();
                        if (z10) {
                            z12 = false;
                            if (nVar.getIndex() == nVar4.getIndex()) {
                                z12 = true;
                            }
                        } else {
                            z12 = true;
                        }
                        d98Var = d82.BK(iIntValue10, nVar4);
                        if (z12) {
                            Integer numBF10 = d82.BF(xVarSC2, iS6, nVar4.getKey());
                            if (numBF10 != null) {
                            }
                            if (d98Var2 != null) {
                                d98Var = null;
                                break;
                            } else {
                                d98Var = null;
                                break;
                            }
                        }
                    } else {
                        listIterator = xVarSC2.listIterator();
                        do {
                            b6Var = (j4.b6) listIterator;
                            next2 = null;
                            if (!b6Var.hasNext()) {
                                break;
                                break;
                            }
                            next2 = b6Var.next();
                        } while (!d75.BN((d07) next2).equals(nVar4.getKey()));
                        if (next2 instanceof d03) {
                            d03Var = (d03) next2;
                        } else {
                            d03Var = null;
                        }
                        arrayList = 0;
                        arrayList = 0;
                        if (d03Var != null) {
                            arrayList = new ArrayList(p52.b3.B5(list4, 10));
                            it3 = list4.iterator();
                            while (it3.hasNext()) {
                                arrayList.add(((k32.d5) it3.next()).B);
                            }
                        }
                        if (arrayList == 0) {
                            arrayList = listCB;
                        }
                        if (d03Var == null) {
                            i24 = -1;
                            break;
                        }
                        it = listP.iterator();
                        i24 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i24 = -1;
                                break;
                            } else {
                                if (d82.BB((d07) it.next(), d75.BN(d03Var), arrayList)) {
                                    break;
                                    break;
                                }
                                i24++;
                            }
                        }
                        it2 = listB8.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (i24 >= 0) {
                                    if (strBN2.equals(strBN)) {
                                        d98Var = null;
                                        break;
                                    } else {
                                        d98Var = null;
                                        break;
                                    }
                                }
                                if (!p70.q.H(nVar4.getKey(), strBN)) {
                                    d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                    break;
                                } else {
                                    d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                    break;
                                }
                            }
                            nVar2 = (e6.n) it2.next();
                            num2 = (Integer) map.get(nVar2.getKey());
                            if (num2 != null) {
                                d98Var = d82.C0(iS6, iS9, nVar, nVar2, num2.intValue() + iS9, i24 >= 0);
                                break;
                            }
                        }
                    }
                } else if (num != null) {
                    int iIntValue11 = iS9 + num.intValue();
                    if (z10) {
                        z12 = false;
                        if (nVar.getIndex() == nVar4.getIndex()) {
                            z12 = true;
                        }
                    } else {
                        z12 = true;
                    }
                    d98Var = d82.BK(iIntValue11, nVar4);
                    if (z12) {
                        Integer numBF11 = d82.BF(xVarSC2, iS6, nVar4.getKey());
                        if (numBF11 != null) {
                        }
                        if (d98Var2 != null) {
                            d98Var = null;
                            break;
                        } else {
                            d98Var = null;
                            break;
                        }
                    }
                } else {
                    listIterator = xVarSC2.listIterator();
                    do {
                        b6Var = (j4.b6) listIterator;
                        next2 = null;
                        if (!b6Var.hasNext()) {
                            break;
                            break;
                        }
                        next2 = b6Var.next();
                    } while (!d75.BN((d07) next2).equals(nVar4.getKey()));
                    if (next2 instanceof d03) {
                        d03Var = (d03) next2;
                    } else {
                        d03Var = null;
                    }
                    arrayList = 0;
                    arrayList = 0;
                    if (d03Var != null) {
                        arrayList = new ArrayList(p52.b3.B5(list4, 10));
                        it3 = list4.iterator();
                        while (it3.hasNext()) {
                            arrayList.add(((k32.d5) it3.next()).B);
                        }
                    }
                    if (arrayList == 0) {
                        arrayList = listCB;
                    }
                    if (d03Var == null) {
                        i24 = -1;
                        break;
                    }
                    it = listP.iterator();
                    i24 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i24 = -1;
                            break;
                        } else {
                            if (d82.BB((d07) it.next(), d75.BN(d03Var), arrayList)) {
                                break;
                                break;
                            }
                            i24++;
                        }
                    }
                    it2 = listB8.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (i24 >= 0) {
                                if (strBN2.equals(strBN)) {
                                    d98Var = null;
                                    break;
                                } else {
                                    d98Var = null;
                                    break;
                                }
                            }
                            if (!p70.q.H(nVar4.getKey(), strBN)) {
                                d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                break;
                            } else {
                                d98Var = d82.C0(iS6, iS9, nVar, nVar4, iS9 + i24, false);
                                break;
                            }
                        }
                        nVar2 = (e6.n) it2.next();
                        num2 = (Integer) map.get(nVar2.getKey());
                        if (num2 != null) {
                            d98Var = d82.C0(iS6, iS9, nVar, nVar2, num2.intValue() + iS9, i24 >= 0);
                            break;
                        }
                    }
                }
            }
            if (d98Var == null) {
                d98Var = d98VarBK;
            }
            if (d98Var != null) {
                SF().B(d98Var.B, d98Var.C);
            }
        }
        this.B67 = false;
        if (S6() > 0 && ((!pVar.C() || !RZ().XR()) && pz.T(this) == null)) {
            j4.x xVarSC3 = SC();
            if (!xVarSC3.isEmpty() && !listP.isEmpty() && !d75.BN((d07) p52.b2.C1(xVarSC3)).equals(d75.BN((d07) p52.b2.C1(listP)))) {
                HashSet hashSet = new HashSet();
                ListIterator listIterator6 = xVarSC3.listIterator();
                while (true) {
                    j4.b6 b6Var5 = (j4.b6) listIterator6;
                    if (!b6Var5.hasNext()) {
                        break;
                    } else {
                        p52.b7.BB(hashSet, d75.B9((d07) b6Var5.next()));
                    }
                }
                if (!listP.isEmpty()) {
                    Iterator it11 = listP.iterator();
                    while (true) {
                        if (it11.hasNext()) {
                            d07 d07Var9 = (d07) it11.next();
                            List listB9 = d75.B9(d07Var9);
                            if (listB9 == null || !listB9.isEmpty()) {
                                Iterator it12 = listB9.iterator();
                                while (true) {
                                    if (!it12.hasNext()) {
                                        if (d07Var9 instanceof d05) {
                                            d05Var = (d05) d07Var9;
                                        } else {
                                            d05Var = null;
                                        }
                                        str = d05Var != null ? d05Var.Z : null;
                                        if (p52.b2.BQ(hashSet, str != null ? new k32.d5(str) : null)) {
                                        }
                                    } else if (d54.ss.B7(((k32.d5) it12.next()).B, hashSet)) {
                                    }
                                }
                            } else {
                                if (d07Var9 instanceof d05) {
                                    d05Var = (d05) d07Var9;
                                } else {
                                    d05Var = null;
                                }
                                if (d05Var != null) {
                                }
                                if (p52.b2.BQ(hashSet, str != null ? new k32.d5(str) : null)) {
                                }
                            }
                        } else if (!bh9Var.M()) {
                            if (xVar2 != null) {
                                xVar2.P(f91.cj.CH);
                            } else {
                                int iS10 = S6() + p52.v.R(listP);
                                ccVar = this.B82;
                                e6.b8 b8VarC = ccVar.S.C();
                                j3.n nVar8 = e6.b8.B5;
                                b8VarC.B(iS10, 0);
                                if (ccVar.L() == null) {
                                    ccVar.Z(d69.CF);
                                }
                            }
                        }
                    }
                } else if (!bh9Var.M()) {
                    if (xVar2 != null) {
                        xVar2.P(f91.cj.CH);
                    } else {
                        int iS11 = S6() + p52.v.R(listP);
                        ccVar = this.B82;
                        e6.b8 b8VarC2 = ccVar.S.C();
                        j3.n nVar9 = e6.b8.B5;
                        b8VarC2.B(iS11, 0);
                        if (ccVar.L() == null) {
                            ccVar.Z(d69.CF);
                        }
                    }
                }
            }
        }
        j4.x xVar3 = this.SB;
        xVar3.getClass();
        i5.c cVar = j4.z.G(xVar3).D;
        int iBV = d75.BV(this.S8, 0, list);
        List<d07> listSubList2 = list.subList(iBV, list.size());
        boolean z16 = this.S7;
        ?? arrayList6 = listCB;
        if (z16) {
            arrayList6 = new ArrayList(p52.b3.B5(listSubList2, 10));
            Iterator it13 = listSubList2.iterator();
            while (it13.hasNext()) {
                arrayList6.add(d08.R((d07) it13.next()));
            }
        }
        if (z16) {
            d75.BV(this.S9, iBV, arrayList6);
        }
        if (xVar2 != null) {
            ArrayList arrayList7 = new ArrayList(p52.b3.B5(listSubList2, 10));
            for (d07 d07Var10 : listSubList2) {
                if (d07Var10 instanceof d03) {
                    e65.c0 c0Var = d08.B;
                    d03 d03Var6 = (d03) d07Var10;
                    List list7 = d03Var6.J;
                    if (d03Var6.Q || d03Var6.B1 || d03Var6.G() != null) {
                        R = d08.R(d07Var10);
                    } else {
                        ArrayList arrayList8 = new ArrayList();
                        for (Object obj4 : list7) {
                            if (!d08.H((e65.c5) obj4)) {
                                arrayList8.add(obj4);
                            }
                        }
                        ArrayList arrayList9 = new ArrayList(p52.b3.B5(arrayList8, 10));
                        int size4 = arrayList8.size();
                        int i104 = 0;
                        while (i104 < size4) {
                            Object obj5 = arrayList8.get(i104);
                            i104++;
                            arrayList9.add(d08.Q((e65.c5) obj5));
                        }
                        if (arrayList9.size() != list7.size()) {
                            arrayList9 = p52.b2.D0(arrayList9, d08.B);
                        }
                        R = d03.B(d03Var6, arrayList9, null, false, null, "", false, -134217793, 1);
                    }
                } else {
                    R = d08.R(d07Var10);
                }
                arrayList7.add(R);
            }
            d75.BV(xVar3, iBV, arrayList7);
        }
        i5.c cVar2 = j4.z.G(xVar3).D;
        this.SC.setValue(Boolean.valueOf(!cVar2.isEmpty()));
        Object objCF = p52.b2.CF(cVar2);
        d03 d03Var7 = objCF instanceof d03 ? (d03) objCF : null;
        if (d03Var7 != null) {
            Set set = c84.g4.B;
            if (!c84.g4.B(d03Var7.G())) {
                d03Var7 = null;
            }
        } else {
            d03Var7 = null;
        }
        this.SD.setValue(d03Var7);
        d03 d03VarG = n2.G(cVar2);
        if (d03VarG == null || ((list6 = d03VarG.J) != null && list6.isEmpty())) {
            d03VarG = null;
            break;
        }
        Iterator it14 = list6.iterator();
        do {
            if (!it14.hasNext()) {
                d03VarG = null;
                break;
            }
        } while (!cx.B9((e65.c5) it14.next()));
        this.SG.setValue(d03VarG);
        if (cVar2 != cVar) {
            this.SH.setValue(dg5.C(cVar2));
        }
        ?? r6 = this.X6;
        k6 k6Var = (k6) r6.getValue();
        if (k6Var == null) {
            k6Var = null;
            if (listP != list) {
                k6Var = new k6(z16);
                r6.setValue(k6Var);
            }
        }
        if (k6Var != null) {
            int iBV2 = d75.BV(k6Var.B(), 0, listP);
            if (listP == list) {
                z13 = iBV2 == iBV;
            }
            if (z16) {
                j4.x xVarC = k6Var.C();
                if (!z13) {
                    List listSubList3 = listP.subList(iBV2, listP.size());
                    arrayList6 = new ArrayList(p52.b3.B5(listSubList3, 10));
                    Iterator it15 = listSubList3.iterator();
                    while (it15.hasNext()) {
                        arrayList6.add(d08.R((d07) it15.next()));
                    }
                }
                d75.BV(xVarC, iBV2, arrayList6);
            }
        }
        this.SF.setValue(f81.b9.B8(wVar.B));
        d75.BV(xVar, 0, list2);
        d07 d07Var11 = (d07) p52.b2.C3(list);
        String str3 = null;
        if (d07Var11 != null && (k3Var = (f88.k3) fq.H(wVar.B.B, d07Var11.CK())) != null) {
            str3 = k3Var.C;
        }
        p78.b6 b6Var6 = new p78.b6(new p52.b0(list, (byte) 1), m5.CG);
        boolean z17 = TC().B != f60.g8.CF;
        LinkedHashMap linkedHashMap = this.W1.B().H;
        b04.f fVar = this.W2;
        fVar.getClass();
        h9.cj cjVar2 = (h9.cj) fVar.CJ;
        if (b6Var6.B.iterator().hasNext()) {
            boolean zIsEmpty = ((List) fVar.CF).isEmpty();
            Set setB6 = p52.bc_.CF;
            Set hashSet2 = setB6;
            if (!zIsEmpty) {
                hashSet2 = new HashSet();
                p78.t.C9(b6Var6, hashSet2);
            }
            if (str3 != null) {
                String str4 = (String) fVar.CG;
                if (str4 != null ? str3.equals(str4) : false) {
                    List list8 = (List) fVar.CF;
                    if (!list8.isEmpty()) {
                        Iterator it16 = list8.iterator();
                        while (true) {
                            if (it16.hasNext()) {
                                if (hashSet2.contains(new k32.d5(((k32.d5) it16.next()).B))) {
                                    List list9 = (List) fVar.CF;
                                    arrayList2 = new ArrayList();
                                    for (Object obj6 : list9) {
                                        if (hashSet2.contains(new k32.d5(((k32.d5) obj6).B))) {
                                            break;
                                        } else {
                                            arrayList2.add(obj6);
                                        }
                                    }
                                    arrayList3 = new ArrayList();
                                    size = arrayList2.size();
                                    i100 = 0;
                                    while (i100 < size) {
                                        Object obj7 = arrayList2.get(i100);
                                        i100++;
                                        list5 = (List) d54.ss.B9(((k32.d5) obj7).B, (Map) fVar.CH);
                                        if (list5 == null) {
                                            list5 = listCB;
                                        }
                                        p52.b7.BB(arrayList3, list5);
                                    }
                                }
                            }
                        }
                    }
                    arrayList3 = listCB;
                } else {
                    List list10 = (List) fVar.CF;
                    arrayList2 = new ArrayList();
                    while (r16.hasNext()) {
                        if (hashSet2.contains(new k32.d5(((k32.d5) obj6).B))) {
                            break;
                            break;
                        }
                        arrayList2.add(obj6);
                    }
                    arrayList3 = new ArrayList();
                    size = arrayList2.size();
                    i100 = 0;
                    while (i100 < size) {
                        Object obj8 = arrayList2.get(i100);
                        i100++;
                        list5 = (List) d54.ss.B9(((k32.d5) obj8).B, (Map) fVar.CH);
                        if (list5 == null) {
                            list5 = listCB;
                        }
                        p52.b7.BB(arrayList3, list5);
                    }
                }
            } else {
                List list11 = (List) fVar.CF;
                arrayList2 = new ArrayList();
                while (r16.hasNext()) {
                    if (hashSet2.contains(new k32.d5(((k32.d5) obj6).B))) {
                        break;
                        break;
                    }
                    arrayList2.add(obj6);
                }
                arrayList3 = new ArrayList();
                size = arrayList2.size();
                i100 = 0;
                while (i100 < size) {
                    Object obj9 = arrayList2.get(i100);
                    i100++;
                    list5 = (List) d54.ss.B9(((k32.d5) obj9).B, (Map) fVar.CH);
                    if (list5 == null) {
                        list5 = listCB;
                    }
                    p52.b7.BB(arrayList3, list5);
                }
            }
            if (z17) {
                setB6 = p52.bs.B6(p52.bs.B8((Set) cjVar2.getValue(), arrayList3), p52.b2.DZ(p52.b3.B6(linkedHashMap.values())));
            }
            cjVar2.setValue(setB6);
            if (!linkedHashMap.isEmpty()) {
                listCB = p78.t.CB(b6Var6);
            }
            fVar.CF = listCB;
            fVar.CG = str3;
            fVar.CH = linkedHashMap;
        }
    }

    public final void B23() {
        j4.f fVarB9;
        d38.gg ggVar = this.Q0;
        f89.m mVarH = ggVar.H();
        if (mVarH.B0 != null) {
            p99.d.Q("a pass asked for after the processor started");
            return;
        }
        f89.w wVarR = mVarH.R();
        f89.q qVar = wVarR.D;
        p83.j<f89.b> jVar = qVar.B;
        c84.d0 d0Var = c84.d0.CF;
        if (jVar == null || !jVar.isEmpty()) {
            for (f89.b bVar : jVar) {
                if (bVar.F() != d0Var && !bVar.B().isEmpty()) {
                    return;
                }
            }
        }
        p83.j jVar2 = qVar.B;
        ArrayList arrayList = new ArrayList();
        for (Object obj : jVar2) {
            if (((f89.b) obj).F() == d0Var) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(f89.m.L(mVarH, (f89.b) obj2));
        }
        p83.j jVar3 = qVar.C;
        ArrayList arrayList3 = new ArrayList(p52.b3.B5(jVar3, 10));
        Iterator<E> it = jVar3.iterator();
        while (it.hasNext()) {
            arrayList3.add(f89.m.L(mVarH, (f89.b) it.next()));
        }
        f89.s sVar = new f89.s(wVarR, arrayList2, null, arrayList3, wVarR.B.F().J, null);
        mVarH.Z(sVar, f89.t.BF(sVar));
        this.BJ4 = ggVar.J() instanceof gz;
        j4.l lVarK = j4.s.K();
        j4.f fVar = lVarK instanceof j4.f ? (j4.f) lVarK : null;
        if (fVar == null || (fVarB9 = fVar.B9(null, null)) == null) {
            p99.d.Q("Cannot create a mutable snapshot of a read-only snapshot");
            return;
        }
        try {
            j4.l lVarN = fVarB9.N();
            try {
                cz.R(this, ggVar.H().F());
                ZX(ggVar.H().F(), cm4.G);
                j4.l.W(lVarN);
                fq.Z(fVarB9);
                e98.x xVar = this.S5;
                if (xVar == null) {
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                ListIterator listIterator = this.S8.listIterator();
                while (true) {
                    j4.b6 b6Var = (j4.b6) listIterator;
                    if (!b6Var.hasNext()) {
                        ArrayList arrayListCZ = p52.b2.CZ(arrayList4, this.SL);
                        f07.bt btVar = (f07.bt) this.B79.BC.getValue();
                        xVar.X.setValue(arrayListCZ);
                        xVar.H().R(btVar);
                        xVar.H().S(arrayListCZ, p52.bc_.CF);
                        return;
                    }
                    Object next = b6Var.next();
                    if (next instanceof d05) {
                        arrayList4.add(next);
                    }
                }
            } catch (Throwable th) {
                j4.l.W(lVarN);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                fVarB9.D();
                throw th3;
            }
        }
    }

    public final Object B24(kg kgVar) {
        Object obj = kgVar.CG;
        boolean z = kgVar.CJ;
        p51.b2 b2Var = p51.b2.B;
        try {
            if (z) {
                p51.j.F(obj);
            } else {
                p51.j.F(obj);
                if (this.BF9 == 0) {
                    return b2Var;
                }
                p90.b0 b0VarC = p90.b9.C();
                this.BF8 = b0VarC;
                B20(new p80.v(p80.s.C()));
                kgVar.CJ = true;
                Object objV = b0VarC.V(kgVar);
                p59.b bVar = p59.b.CF;
                if (objV == bVar) {
                    return bVar;
                }
            }
            B20(null);
            return b2Var;
        } catch (Throwable th) {
            B20(null);
            throw th;
        }
    }

    public final void B25() {
        this.Z3 = null;
        e32.mz mzVar = this.B81;
        c09.b6 b6Var = (c09.b6) mzVar.C;
        d38.gg ggVar = (d38.gg) mzVar.D;
        if (!((Boolean) ((g10.d) ggVar.R).getValue()).booleanValue() && !mzVar.B) {
            Long l = (Long) mzVar.H;
            Long lValueOf = null;
            if (l != null) {
                lValueOf = Long.valueOf(((g62.c) mzVar.F).B() - l.longValue());
            }
            if (lValueOf == null || lValueOf.longValue() >= 1000) {
                mzVar.B = true;
                g59.b1.M(g59.b1.B, new SilentException("Stop tapped with no response in flight"), null, g59.z.CG, p52.bk.BC(new p51.k("responseState", cz.BV(ggVar.J())), new p51.k("secondsSinceNothingToStop", lValueOf != null ? Long.valueOf(lValueOf.longValue() / 1000) : null), new p51.k("engine", b6Var.Q().CK.CF)), null, 50);
            }
        }
        b6Var.Q().BB((k26.s) ((hp) mzVar.G).invoke());
    }

    public final void B26() {
        if (Q7() == null) {
            return;
        }
        this.PK.setValue(null);
        String strC = this.NH.C();
        e59.h hVar = this.LS;
        hVar.BT(hVar.B2, strC, true, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
    
        if (p93.v.B7(r0, r1, r8) == r4) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B27(d98.kh r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r8.CH
            p51.j.F(r0)
            byte r0 = r8.CK
            p51.b2 r5 = p51.b2.B
            p59.b r4 = p59.b.CF
            r1 = 1
            r6 = 0
            if (r0 == 0) goto L14
            java.lang.String r3 = r8.CG
            if (r0 == r1) goto L27
            goto L45
        L14:
            java.lang.String r3 = r7.B21
            if (r3 == 0) goto L9e
            r8.CG = r3
            r8.CK = r1
            d98.kg r0 = new d98.kg
            r0.<init>(r7, r8, r6)
            java.lang.Object r0 = r7.P5(r0)
            if (r0 == r4) goto L44
        L27:
            d98.jb r0 = new d98.jb
            r1 = 20
            r0.<init>(r7, r1)
            d54.d1 r0 = g10.b.F(r0)
            d89.mj r1 = new d89.mj
            r2 = 18
            r1.<init>(r2)
            r8.CG = r3
            r2 = 2
            r8.CK = r2
            java.lang.Object r8 = p93.v.B7(r0, r1, r8)
            if (r8 != r4) goto L45
        L44:
            return r4
        L45:
            r7.B21 = r6
            boolean r0 = d98.cz.BQ(r7)
            if (r0 != 0) goto L9e
            boolean r0 = r7.RR()
            if (r0 != 0) goto L9e
            boolean r0 = r7.Q9()
            if (r0 != 0) goto L9e
            d98.dn3 r0 = r7.MZ
            h9.cj r0 = r0.C
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L9e
            e32.k0 r0 = r7.RZ()
            boolean r0 = r0.RZ()
            if (r0 == 0) goto L9e
            e32.k0 r0 = r7.RZ()
            boolean r0 = r0.Z6()
            if (r0 == 0) goto L9e
            boolean r0 = d98.ms.G(r7)
            if (r0 == 0) goto L9e
            boolean r0 = r7.QP()
            if (r0 == 0) goto L9e
            boolean r0 = r7.X6()
            if (r0 != 0) goto L9e
            boolean r0 = r7.XG()
            if (r0 != 0) goto L9e
            e32.k0 r7 = r7.RZ()
            r0 = 10
            e32.k0.R7(r7, r3, r6, r0)
        L9e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: d98.mm.B27(d98.kh):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[PHI: r3
      0x0059: PHI (r3v3 java.lang.String) = (r3v1 java.lang.String), (r3v6 java.lang.String) binds: [B:16:0x0039, B:22:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0080  */
    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:34:0x0088  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        if (r4 != r5) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B28(d98.lt r9) {
        /*
            r8 = this;
            java.lang.Object r4 = r9.CG
            p51.j.F(r4)
            byte r0 = r9.CJ
            p51.b2 r6 = p51.b2.B
            p59.b r5 = p59.b.CF
            r2 = 1
            r7 = 0
            if (r0 == 0) goto L12
            if (r0 == r2) goto L4e
            return r6
        L12:
            d98.b50 r4 = r8.NH
            java.lang.String r0 = r4.L
            r3 = 0
            if (r0 == 0) goto L1d
            java.lang.String r3 = l60.d.J(r0)
        L1d:
            k26.g r0 = r4.B
            boolean r0 = r0 instanceof k26.f
            if (r0 != 0) goto L25
            if (r3 == 0) goto Lac
        L25:
            k26.s r0 = r4.BT
            k26.r r1 = k26.r.INSTANCE
            boolean r0 = p70.q.H(r0, r1)
            if (r0 == 0) goto Lac
            e32.k0 r0 = r8.RZ()
            boolean r0 = r0.SR()
            if (r0 != 0) goto Lac
            if (r3 != 0) goto L59
            g12.j r0 = r8.M3
            p90.b4 r0 = r0.C()
            d98.m8 r1 = new d98.m8
            r1.<init>(r8, r7)
            r9.CJ = r2
            java.lang.Object r4 = p90.b9.BX(r0, r1, r9)
            if (r4 == r5) goto Lab
        L4e:
            k26.g r4 = (k26.g) r4
            r3 = 0
            if (r4 == 0) goto L57
            java.lang.String r3 = d98.cz.BK(r4)
        L57:
            if (r3 == 0) goto Lac
        L59:
            e32.k0 r0 = r8.RZ()
            boolean r0 = r0.SR()
            if (r0 != 0) goto Lac
            e32.k0 r0 = r8.RZ()
            java.lang.CharSequence r0 = r0.TX()
            int r0 = r0.length()
            if (r0 > 0) goto Lac
            k32.bp r4 = new k32.bp
            r4.<init>(r3)
            d98.ct8 r0 = r8.LT
            java.lang.String r1 = r4.B
            boolean r0 = r0.D(r1)
            if (r0 != 0) goto L81
            r4 = 0
        L81:
            r0 = 0
            if (r4 == 0) goto L86
            java.lang.String r0 = r4.B
        L86:
            if (r0 == 0) goto Lac
            e37.bp r3 = new e37.bp
            k26.r r1 = k26.r.INSTANCE
            r3.<init>(r0, r1, r7)
            e37.bp r4 = new e37.bp
            java.lang.String r0 = r8.RP
            r4.<init>(r0, r1, r7)
            r0 = 2
            r9.CJ = r0
            e37.bb r8 = r8.LQ
            r8.getClass()
            c67.bg r0 = new c67.bg
            r1 = 24
            r0.<init>(r8, r9, r1)
            java.lang.Object r0 = r8.CF(r3, r4, r0)
            if (r0 != r5) goto Lac
        Lab:
            return r5
        Lac:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: d98.mm.B28(d98.lt):java.lang.Object");
    }

    public final boolean B29(boolean z) {
        if (!this.KG.B() || !PW()) {
            return false;
        }
        if (!z && Q8()) {
            return false;
        }
        e92.f8 f8Var = this.PZ;
        int iX = d2.fn.X(f8Var.C().M0);
        boolean zPQ = false;
        if (iX != 0) {
            if (iX == 1) {
                zPQ = PQ();
            } else if (this.NH.P() != null && (z || (f8Var.C().JZ && PQ() && !this.PX.Q().CF.F().BG()))) {
                zPQ = true;
            }
        }
        return zPQ;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x022c  */
    /* JADX WARN: Code duplicated, block: B:135:0x027f  */
    /* JADX WARN: Code duplicated, block: B:153:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:245:0x0449  */
    /* JADX WARN: Code duplicated, block: B:280:0x04b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:291:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:292:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:330:0x04b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void B30() throws Exception {
        boolean zIsEmpty;
        f04.bs bsVar;
        boolean z;
        g74.b1 b1Var;
        g74.b1 b1Var2;
        ct4 ct4VarK;
        String strF;
        b09.t tVar;
        Object objPrevious;
        c37 c37VarJ;
        f60.db dbVarD;
        e56.h hVar;
        e92.dd ddVarQN;
        e92.d7 d7Var;
        String strB2;
        e89.gq gqVarD;
        d27.d dVarD;
        boolean z8;
        e48.c1 c1Var = this.R0;
        e92.bj bjVar = this.BG5;
        p96.f fVar = this.PB;
        g12.s sVar = this.PC;
        g59.z zVar = g59.z.CH;
        e92.gn gnVar = this.Q7;
        h7 h7Var = this.Q5;
        this.BJ5.setValue(Boolean.TRUE);
        c09.b6 b6Var = this.PX;
        c63.d dVar = (c63.d) b6Var.CG;
        c63.d dVar2 = (c63.d) b6Var.CG;
        bp5 bp5Var = (bp5) dVar.CH;
        byte b = 0;
        if (bp5Var != null) {
            bp5Var.G--;
            zIsEmpty = false;
        } else {
            bp5 bp5Var2 = (bp5) dVar.CG;
            if (bp5Var2 == null) {
                p70.q.M("screens");
                throw null;
            }
            bp4 bp4Var = (bp4) dVar.CF;
            j4.x xVar = bp5Var2.B;
            xVar.remove(bp4Var);
            Iterator it = bp5Var2.C.values().iterator();
            while (it.hasNext()) {
                if (((bp4) it.next()) == bp4Var) {
                    it.remove();
                }
            }
            zIsEmpty = xVar.isEmpty();
        }
        e92.bk bkVar = this.PV;
        bkVar.K = true;
        e59.h hVar2 = bkVar.C;
        String str = bkVar.F;
        hVar2.getClass();
        hVar2.B(str, new d44.t(bkVar, (byte) 2));
        e59.h hVar3 = this.LS;
        AtomicReference atomicReference = hVar3.Z;
        String str2 = this.RP;
        e59.c.C(atomicReference, new k32.bp(str2), this, false);
        ZN(false);
        LinkedHashMap linkedHashMap = hVar3.B5;
        Map map = (Map) fq.D(str2, linkedHashMap);
        if (map == null) {
            map = p52.bb.CF;
        }
        Map mapBF = p52.bk.BF(map, this);
        if (mapBF.isEmpty()) {
            linkedHashMap.remove(new k32.bp(str2));
        } else {
            linkedHashMap.put(new k32.bp(str2), mapBF);
        }
        boolean zTT = TT();
        e92.br brVar = this.PW;
        p51.p pVar = this.P6;
        if (zTT) {
            p51.p pVar2 = pd.B;
            if (!brVar.J() && this.BD8.B() && pVar.C()) {
                z8 = RZ().SW();
            }
            hVar3.B7 = z8;
        }
        cc3 cc3Var = this.B39;
        cc5 cc5Var = cc3Var.G;
        if (cc5Var != null) {
            cc3Var.B.B(cc3Var.C, cc5Var);
        }
        e92.fb fbVar = this.BB1;
        if (fbVar != null) {
            f60.db dbVar = fbVar.C;
            j4.l lVarB1 = j4.s.K().B1(null);
            try {
                j4.l lVarN = lVarB1.N();
                try {
                    try {
                        e92.f9 f9VarF = fbVar.F(dbVar);
                        f60.fv fvVarCP = dbVar.CP();
                        j4.l.W(lVarN);
                        lVarB1.D();
                        f60.fv fvVar = fvVarCP;
                        fbVar.C(f9VarF);
                        fbVar.K = true;
                        if (fvVar instanceof f60.fq) {
                            int iOrdinal = ((f60.fq) fvVar).JX.ordinal();
                            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                                f60.g0 g0Var = fbVar.Q;
                                String strP = null;
                                if (g0Var != null && (dVarD = g0Var.D()) != null) {
                                    strP = d89.cn.P(dVarD);
                                }
                                gqVarD = new e89.gp(1, strP);
                            } else {
                                gqVarD = iOrdinal != 4 ? fbVar.R : e92.fb.D(fbVar, 2);
                            }
                        } else if (fvVar instanceof f60.fr) {
                            gqVarD = e92.fb.D(fbVar, dbVar.B4() ? 5 : 4);
                        } else {
                            if (!(fvVar instanceof f60.fs) && !p70.q.H(fvVar, f60.ft.CH)) {
                                o80.k.X();
                                return;
                            }
                            gqVarD = e92.fb.D(fbVar, 5);
                        }
                        fbVar.B(gqVarD);
                    } catch (Throwable th) {
                        th = th;
                        lVarB1.D();
                        throw th;
                    }
                } catch (Throwable th2) {
                    j4.l.W(lVarN);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        b83.c cVar = this.B73;
        if (cVar != null) {
            cVar.B(3);
            cVar.D = true;
        }
        e92.m1 m1Var = this.BH1;
        e92.m0 m0Var = (e92.m0) m1Var.K.getValue();
        if (m0Var != null) {
            m1Var.B(m0Var, 3);
        }
        PP(this, null, 3);
        b50 b50Var = this.NH;
        if (!b50Var.CP) {
            e92.v vVar = this.BJ1;
            k26.g gVar = vVar.B;
            if (gVar != null && (strB2 = k26.h.B2(gVar)) != null) {
                vVar.C.B(strB2, vVar.BL);
            }
            d68.q qVar = vVar.W;
            vVar.W = null;
            boolean z10 = qVar != null;
            if (z10) {
                g59.b1 b1Var3 = g59.b1.B;
                g59.b1.C("artifact comment turn: not posted, the screen opened to post it closed first", new g59.b2[0], "Log");
            }
            if (z10 || vVar.BN) {
                vVar.BN = false;
                vVar.B5.invoke(Boolean.FALSE);
            }
        }
        boolean zB = bkVar.B();
        bn1 bn1Var = this.M7;
        if (zB && !b50Var.CP) {
            bn1Var.P.remove(new k32.bp(str2));
        }
        if (this.P9.C() && (d7Var = (ddVarQN = QN()).BG) != null) {
            ddVarQN.C(d7Var, 4);
        }
        g12.z zVar2 = this.KH;
        e92.hz hzVar = this.Z2;
        if (zIsEmpty && pVar.C()) {
            e32.k0 k0VarRZ = RZ();
            e37.c6 c6Var = k0VarRZ.KZ;
            e37.bw bwVar = k0VarRZ.KF;
            if (k0VarRZ.XG()) {
                tVar = null;
            } else {
                e37.br brVarR = c6Var.R();
                String strTQ = k0VarRZ.TQ();
                e37.bb bbVar = bwVar.B;
                if (bbVar != null) {
                    e37.cv cvVar = (e37.cv) ((Map) bbVar.L.B.get()).get(brVarR);
                    List listC = cvVar != null ? cvVar.C() : null;
                    if (listC == null) {
                        listC = p52.b9.CF;
                    }
                    ListIterator listIterator = listC.listIterator(listC.size());
                    do {
                        objPrevious = null;
                        if (!listIterator.hasPrevious()) {
                            break;
                        } else {
                            objPrevious = listIterator.previous();
                        }
                    } while (!p70.q.H(((e37.cw) objPrevious).B(), strTQ));
                    e37.cw cwVar = (e37.cw) objPrevious;
                    if (cwVar != null) {
                        strF = cwVar.F();
                    } else {
                        strF = null;
                    }
                } else {
                    strF = null;
                }
                if (strF != null) {
                    tVar = new b09.t(new e32.hn(k0VarRZ.TQ(), strF), c6Var.R(), bwVar, k0VarRZ.K4);
                } else {
                    tVar = null;
                }
            }
            if (tVar != null && (c37VarJ = bn1Var.J(str2)) != null && (dbVarD = c37VarJ.D()) != null) {
                cc9 cc9Var = this.B85;
                if (cc9Var == null || (hVar = (e56.h) cc9Var.J) == null) {
                    hVar = null;
                } else {
                    j4.l lVarB2 = j4.s.K().B1(null);
                    try {
                        j4.l lVarN2 = lVarB2.N();
                        try {
                            boolean zB5 = q33.k.B5(dbVarD);
                            j4.l.W(lVarN2);
                            lVarB2.D();
                            if (!zB5) {
                                hVar = null;
                            }
                        } catch (Throwable th4) {
                            j4.l.W(lVarN2);
                            throw th4;
                        }
                    } catch (Throwable th5) {
                        lVarB2.D();
                        throw th5;
                    }
                }
                p90.b9.BF(zVar2, null, 0, new d51.b9(dbVarD, tVar, Q6(), hVar != null ? new e82.l((Object) hzVar.B, hzVar.C, (Object) cq4.B38((cq4) hzVar.D.invoke()), (byte) 20) : null, hVar), 3);
            }
        }
        if (zIsEmpty && (ct4VarK = bn1Var.K(str2)) != null) {
            if (!ct4VarK.CF.C().KD) {
                ct4VarK = null;
            }
            if (ct4VarK != null) {
                p90.b9.BF(zVar2, null, 0, new d38.c(this.LQ, new e37.bp(str2, k26.r.INSTANCE, 0), ct4VarK, (byte) 6), 3);
            }
        }
        try {
            bh9 bh9Var = this.X3;
            try {
                bh9Var.CL = null;
                b04.f fVar2 = bh9Var.CK;
                j19.p pVarS = fVar2.S();
                if (pVarS != null) {
                    try {
                        pVarS.L(j19.k.K0, null);
                    } catch (Throwable th6) {
                        th = th6;
                        if (pVar.C()) {
                            if (gnVar != null) {
                                try {
                                    gnVar.Q();
                                } catch (Exception e) {
                                    try {
                                        g59.b1 b1Var4 = g59.b1.B;
                                        g59.b1.P(zVar, "new session: handing on the words typed after the Send threw as the page closed, so those words may be lost", new g59.b2[0], p52.v.T("new_session_creation", "page_closing_threw"), e, 32);
                                    } catch (Throwable unused) {
                                    }
                                } finally {
                                    this.P8 = RZ().B34(h7Var);
                                }
                            }
                        }
                        if (this.P8) {
                            sVar.BN(new m9(this, b));
                        } else {
                            p90.b9.Q(fVar, null);
                        }
                        try {
                            bjVar.B3();
                            throw th;
                        } catch (Throwable unused2) {
                            throw th;
                        }
                    }
                }
                try {
                    ((h9.cj) fVar2.CH).setValue(null);
                    p90.cx cxVar = (p90.cx) fVar2.CJ;
                    if (cxVar != null) {
                        cxVar.J(null);
                    }
                    p51.k kVar = (p51.k) bh9Var.CQ.getValue();
                    if (!bh9Var.T() || kVar == null) {
                        f04.b0 b0VarH = bh9Var.H();
                        if (b0VarH == null) {
                            b0VarH = null;
                        }
                        if (b0VarH != null && (bsVar = b0VarH.B) != null) {
                            bsVar.S();
                        }
                    } else {
                        ((f04.f) kVar.CF).T((f04.ct) kVar.CG);
                    }
                    bh9Var.CV.C();
                    try {
                        cz.CT(this, zIsEmpty);
                        if (pVar.C()) {
                            if (gnVar != null) {
                                try {
                                    gnVar.Q();
                                } catch (Exception e14) {
                                    try {
                                        g59.b1 b1Var5 = g59.b1.B;
                                        g59.b1.P(zVar, "new session: handing on the words typed after the Send threw as the page closed, so those words may be lost", new g59.b2[0], p52.v.T("new_session_creation", "page_closing_threw"), e14, 32);
                                    } catch (Throwable unused3) {
                                    }
                                } finally {
                                    this.P8 = RZ().B34(h7Var);
                                }
                            }
                        }
                        if (this.P8) {
                            sVar.BN(new m9(this, b));
                        } else {
                            p90.b9.Q(fVar, null);
                        }
                        try {
                            bjVar.B3();
                        } catch (Throwable unused4) {
                        }
                        try {
                            super.onDestroy();
                            c1Var.B();
                            e64.w wVar = this.R6;
                            d89.h5 h5Var = this.KJ;
                            if (!zIsEmpty) {
                                if (dVar2.B1()) {
                                    wVar.F();
                                }
                                d89.lq lqVarF = h5Var.F();
                                String str3 = lqVarF != null ? lqVarF.C : null;
                                if (!(str3 != null ? str3.equals(str2) : false) || (b1Var = (g74.b1) this.RM.getValue()) == null) {
                                    return;
                                }
                                int i = b1Var.B;
                                d54.c1 c1Var2 = h5Var.D;
                                Object value = c1Var2.B.getValue();
                                if (value == null || (b1Var2 = ((d89.h4) value).C) == null || b1Var2.B != i) {
                                    value = null;
                                }
                                d89.h4 h4Var = (d89.h4) value;
                                if (h4Var != null) {
                                    c1Var2.B(new d89.h4(h4Var.B, null, h4Var.D));
                                    return;
                                }
                                return;
                            }
                            boolean zBG = pd.BG(this);
                            p pVar3 = b50Var.BM;
                            if (pVar3 == null) {
                                pVar3 = (p) this.PK.getValue();
                            }
                            if (pVar3 != null && !brVar.J()) {
                                z = b50Var.BW == e32.rs.CG;
                            }
                            p90.b9.BF(zVar2, null, 0, new mc(this, zBG, z, null), 3);
                            p90.b9.BF(zVar2, this.M3.B(), 0, new md(this, zBG, (p58.f) null), 2);
                            if (dVar2.B1()) {
                                wVar.F();
                            }
                            d89.lq lqVarF2 = h5Var.F();
                            String str4 = lqVarF2 != null ? lqVarF2.C : null;
                            if (str4 != null ? str4.equals(str2) : false) {
                                this.RN.H.C(null);
                            }
                            String str5 = this.QJ;
                            if (str5 == null && hzVar.V) {
                                return;
                            }
                            ((p69.g) this.L1.B2.N).invoke(str5 != null ? new k32.bp(str5) : null);
                        } catch (Throwable th7) {
                            c1Var.B();
                            throw th7;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        if (pVar.C()) {
                            if (gnVar != null) {
                                gnVar.Q();
                            }
                        }
                        if (this.P8) {
                            sVar.BN(new m9(this, b));
                        } else {
                            p90.b9.Q(fVar, null);
                        }
                        bjVar.B3();
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                }
            } catch (Throwable th10) {
                th = th10;
            }
        } catch (Throwable th11) {
            th = th11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    public final void B31(boolean z) {
        int i;
        List listTG = RZ().TG();
        ArrayList arrayList = new ArrayList();
        Iterator it = listTG.iterator();
        while (it.hasNext()) {
            e38.bq bqVarB38 = ((e32.bn) it.next()).B38();
            e38.bj bjVar = bqVarB38 instanceof e38.bj ? (e38.bj) bqVarB38 : null;
            if (bjVar != null) {
                arrayList.add(bjVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i24 = 0;
        while (i24 < size) {
            Object obj = arrayList.get(i24);
            i24++;
            if (((e38.bj) obj).BN() != null) {
                arrayList2.add(obj);
            }
        }
        boolean z8 = true;
        if (!arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            int i39 = 0;
            while (i39 < size2) {
                Object obj2 = arrayList2.get(i39);
                i39++;
                if (!d75.j.BH((e38.bj) obj2)) {
                    z8 = false;
                    break;
                }
            }
        }
        if (z) {
            i = R.string._0_resource_name_obfuscated_res_0x7f14222a;
            if (!z8) {
                i = R.string._0_resource_name_obfuscated_res_0x7f142229;
                if (z) {
                    i = R.string._0_resource_name_obfuscated_res_0x7f142228;
                }
            }
        } else {
            i = R.string._0_resource_name_obfuscated_res_0x7f142229;
            if (z) {
                i = R.string._0_resource_name_obfuscated_res_0x7f142228;
            }
        }
        cz.CR(this, i);
    }

    public final Boolean B32(boolean z) {
        if (TZ() || RN()) {
            return Boolean.TRUE;
        }
        if (z) {
            return null;
        }
        if (this.M9.D(this.NH.B)) {
            return null;
        }
        Boolean boolBP = this.PX.Q().CF.F().BP();
        if (boolBP == null) {
            boolBP = XB();
            if (QW()) {
                boolBP = null;
            }
            if (boolBP == null) {
                c84.m mVarBS = this.K8.V.BS(this.RP);
                if (mVarBS != null) {
                    return f60.dc.V(Boolean.valueOf(mVarBS.M), mVarBS.N != null);
                }
                return null;
            }
        }
        return boolBP;
    }

    public final Map B33(boolean z) {
        k26.s sVar = this.XP.J;
        e92.f8 f8Var = this.PZ;
        int iCS = b97.CS(sVar, f8Var.C().M2);
        byte b = 1;
        if (iCS == 1) {
            return p52.bb.CF;
        }
        f60.db dbVarD = f8Var.D();
        p83.l lVar = dbVarD.BL().B;
        byte b44 = 0;
        return d74.x.BW(B10(), new dl(dbVarD.BC().values(), (byte) 14, b44), S6() > 0, new mf(lVar, b44), f04.fh.CD(this.K0), iCS, new mf(lVar, b), z);
    }

    public final void B34() {
        c84.j jVarQH = QH();
        if (jVarQH != null) {
            p90.b9.BF(this.CF, null, 0, new mg((byte) 0, this, !jVarQH.B40()), 3);
        }
    }

    public final void B35(c70.mj mjVar) {
        g21.k kVar = this.KX.B;
        b64.C.getClass();
        g21.m mVarP = g21.p.P(kVar, b64.C6());
        if (mVarP == null || mVarP.D || !mVarP.D() || mVarP.C() == null) {
            return;
        }
        h9 h9Var = new h9(this, (byte) 27);
        W8(g66.d.CG, h9Var, new d71.ql(this, h9Var, mjVar, (byte) 24));
    }

    public final void B36(c70.mj mjVar) {
        this.KP.B(g66.d.CF, new jg(this, mjVar, (byte) 0));
    }

    public final void B37(int i) {
        e62.f fVar = this.QG;
        String strH = fVar.H();
        if (strH == null) {
            strH = null;
        }
        String str = null;
        if (!T1() && !fVar.F()) {
            str = strH;
        }
        c68.m.H(this.KL, new c70.d(i, str, (byte) 2));
    }

    @NeverInline
    public final void B38(final e65.bd bdVar, final c70.mj mjVar) {
        final byte b = 0;
        final byte b44 = 1;
        W8(g66.d.CF, new p69.b(this) { // from class: d98.jl
            public final /* synthetic */ mm CG;

            {
                this.CG = this;
            }

            /* JADX WARN: Code duplicated, block: B:13:0x0052  */
            @Override // p69.b
            public final Object invoke() {
                boolean z;
                byte b56 = b;
                c70.mj mjVar2 = mjVar;
                e65.bd bdVar2 = bdVar;
                mm mmVar = this.CG;
                switch (b56) {
                    case 0:
                        if (mmVar.X4()) {
                            z = mmVar.RF.F.contains(new p51.k(e65.c7.B(bdVar2), mjVar2.B())) ? false : true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        if (mmVar.RF.F.add(new p51.k(e65.c7.B(bdVar2), mjVar2.B()))) {
                            mmVar.KL.L(mjVar2, new c68.b9(mmVar.CK.D, null));
                        }
                        return p51.b2.B;
                }
            }
        }, new p69.b(this) { // from class: d98.jl
            public final /* synthetic */ mm CG;

            {
                this.CG = this;
            }

            /* JADX WARN: Code duplicated, block: B:13:0x0052  */
            @Override // p69.b
            public final Object invoke() {
                boolean z;
                byte b56 = b44;
                c70.mj mjVar2 = mjVar;
                e65.bd bdVar2 = bdVar;
                mm mmVar = this.CG;
                switch (b56) {
                    case 0:
                        if (mmVar.X4()) {
                            z = mmVar.RF.F.contains(new p51.k(e65.c7.B(bdVar2), mjVar2.B())) ? false : true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        if (mmVar.RF.F.add(new p51.k(e65.c7.B(bdVar2), mjVar2.B()))) {
                            mmVar.KL.L(mjVar2, new c68.b9(mmVar.CK.D, null));
                        }
                        return p51.b2.B;
                }
            }
        });
    }

    public final void B39(c70.p pVar) {
        hz hzVar = new hz(this, pVar, (byte) 1);
        W8(g66.d.CF, new h9(this, (byte) 17), hzVar);
    }

    public final String B40() {
        Object next;
        k32.d5 d5Var;
        d38.gg ggVar = this.Q0;
        if (!n2.D(ggVar.H().H())) {
            return null;
        }
        f89.s sVarF = ggVar.H().F();
        f89.w wVar = sVarF.B;
        f89.z zVar = sVarF.D;
        String strB41 = B41(wVar, zVar != null ? zVar.B : null);
        if (strB41 != null || (strB41 = B41(wVar, wVar.C)) != null) {
            return strB41;
        }
        Iterator it = wVar.H.entrySet().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (((f88.tp) ((Map.Entry) next).getValue()).J());
        Map.Entry entry = (Map.Entry) next;
        if (entry == null || (d5Var = (k32.d5) entry.getKey()) == null) {
            return null;
        }
        return d5Var.B;
    }

    public final boolean B42(boolean z) {
        g59.m mVar;
        boolean z8 = false;
        if (!z && QD()) {
            z8 = true;
        }
        if (B29(z)) {
            return z8 || (!z && this.QF.D());
        }
        if (this.KG.B()) {
            e92.f8 f8Var = this.PZ;
            if (f8Var.C().M0 == 1) {
                mVar = new g59.m("the serving store takes no voice session");
            } else if (!PW()) {
                mVar = new g59.m("the account is blocked from sending");
            } else if (!z && Q8()) {
                mVar = new g59.m("the server has not described this chat yet");
            } else if (cz.BJ(this) && this.NH.P() == null) {
                mVar = new g59.m("a call with the session needs the page of the whole session");
            } else if (!cz.BJ(this) || f8Var.C().JZ) {
                mVar = (cz.BJ(this) && this.PX.Q().CF.F().BG()) ? new g59.m("the server has not answered a pick of a permission mode yet") : new g59.m("the server lists voice as unsupported in this conversation");
            } else {
                mVar = new g59.m("the saved talk of a call with the session is not drawn");
            }
        } else {
            mVar = new g59.m("this host has no voice engine");
        }
        g59.b1 b1Var = g59.b1.B;
        g59.b1.C("voice entry refused", new g59.b2[]{g04.b.BC("reason", mVar)}, "Log");
        return true;
    }

    public final void B43(f04.f7 f7Var, f04.f6 f6Var, h70.b6 b6Var) {
        int iOrdinal = f6Var.ordinal();
        if (iOrdinal == 0) {
            Z0(this, f7Var, f04.dt.ChatLoading, b6Var);
            return;
        }
        if (iOrdinal == 1) {
            Z0(this, f7Var, f04.dt.Replying, b6Var);
            return;
        }
        if (iOrdinal == 2) {
            Z0(this, f7Var, f04.dt.EditOrUpload, b6Var);
            return;
        }
        boolean z = f7Var.CJ;
        if (iOrdinal != 3) {
            if (z) {
                Z0(this, f7Var, f04.dt.Other, b6Var);
                return;
            } else {
                this.QR.G(rj.CH);
                return;
            }
        }
        if (z) {
            this.T2.V(b6Var);
        }
        if (f7Var == f04.f7.Continuation || f7Var == f04.f7.OpenedForMove) {
            B00();
        }
    }

    public final Object B44(p70.s sVar, kg kgVar) {
        p51.j.F(kgVar.CG);
        boolean z = kgVar.CJ;
        p51.b2 b2Var = p51.b2.B;
        if (!z && R3() && ((Boolean) this.NN.G.G.getValue()).booleanValue()) {
            if (sVar != null && sVar.get() == null) {
                sVar.F(new Long(this.K0.B()));
            }
            p80.h hVar = p80.j.CG;
            long jW = p80.l.W(2, p80.m.SECONDS);
            kf kfVar = new kf(this, (byte) 8);
            kgVar.CJ = true;
            Object objC2 = p90.b9.C2(jW, kfVar, kgVar);
            p59.b bVar = p59.b.CF;
            if (objC2 == bVar) {
                return bVar;
            }
        }
        return b2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
    
        if (p90.b9.T(r0, r10) == r3) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B45(boolean r9, d98.mj r10) {
        /*
            r8 = this;
            java.lang.Object r0 = r10.CH
            p51.j.F(r0)
            byte r0 = r10.CJ
            p59.b r3 = p59.b.CF
            r2 = 1
            r6 = 0
            if (r0 == 0) goto L12
            boolean r9 = r10.CG
            if (r0 == r2) goto L3f
            goto L6b
        L12:
            h9.cj r0 = r8.B27
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r9)
            r0.setValue(r1)
            c09.b6 r0 = r8.PX
            d98.ct4 r0 = r0.Q()
            f60.d2 r0 = r0.CF
            f60.bn r0 = r0.B9()
            if (r0 == 0) goto L2c
            r0.CD()
        L2c:
            d98.cc9 r0 = r8.B85
            if (r0 == 0) goto L3f
            r10.CG = r9
            r10.CJ = r2
            d98.cc8 r1 = new d98.cc8
            r1.<init>(r0, r10, r6)
            java.lang.Object r0 = r0.B(r1)
            if (r0 == r3) goto L6a
        L3f:
            java.lang.String r4 = r8.B97
            if (r4 == 0) goto L5a
            r8.B97 = r6
            g39.g r0 = r8.LN
            g12.b r1 = r0.B
            g12.j r2 = r0.C
            p90.b4 r2 = r2.C()
            e77.t r5 = new e77.t
            r7 = 26
            r5.<init>(r0, r4, r6, r7)
            r0 = 4
            p90.b9.BD(r1, r2, r0, r5)
        L5a:
            d54.b66 r0 = new d54.b66
            r1 = 2
            r0.<init>(r8, r9, r6, r1)
            r10.CG = r9
            r10.CJ = r1
            java.lang.Object r0 = p90.b9.T(r0, r10)
            if (r0 != r3) goto L6b
        L6a:
            return r3
        L6b:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d98.mm.B45(boolean, d98.mj):java.lang.Object");
    }

    public final Object B46(int i, l1 l1Var) {
        p51.j.F(l1Var.CG);
        if (l1Var.CJ) {
            o80.k.N();
            return null;
        }
        String strB2 = k26.h.B2(this.NH.B);
        if (strB2 == null) {
            return p51.b2.B;
        }
        l1Var.CJ = true;
        g39.b7 b7Var = this.L5;
        b7Var.getClass();
        b7Var.F(strB2, i, new d38.fk(b7Var, l1Var, (byte) 1));
        return p59.b.CF;
    }

    public final i9.d B47(p69.b bVar, p69.g gVar, boolean z) {
        e89.z2 z2Var = this.B16;
        if (z2Var != null) {
            return new i9.d(106649360, new ml(this, z, z2Var, bVar, gVar), true);
        }
        return null;
    }

    public final boolean F3() {
        return k26.h.B1(this.NH.B) != null;
    }

    public final e89.z3 G6() {
        return this.B79.D() ? e89.z3.CG : this.XK;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002d  */
    public final boolean NZ(boolean z, boolean z8) {
        boolean z10;
        boolean zRJ = RJ();
        j4.x xVar = this.S9;
        xVar.getClass();
        if (cx.P(j4.z.G(xVar).D)) {
            z10 = true;
        } else {
            z10 = false;
            if (this.X4) {
                j4.x xVarSD = SD();
                xVarSD.getClass();
                if (cx.P(j4.z.G(xVarSD).D)) {
                    z10 = true;
                }
            }
        }
        boolean zR = cx.R(this.PX.Q().CF.F());
        boolean z11 = true;
        if (z8 && !cx.BZ(j4.z.G(xVar).D)) {
            z11 = false;
        }
        return cx.Q(z, zRJ, z10, zR, z11);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0038  */
    public final cx6 P0(boolean z, boolean z8) {
        boolean z10;
        bd1 bd1Var = this.B54;
        String strL = bd1Var.L();
        h9.b3 b3Var = bd1Var.BL;
        f88.hn hnVarT = null;
        if (strL != null) {
            k32.cj cjVar = new k32.cj(strL);
            if (!z) {
                cjVar = null;
            }
            String str = cjVar != null ? cjVar.B : null;
            if (str != null) {
                hnVarT = bd1Var.T(str);
            }
        }
        f88.hq hqVar = (f88.hq) b3Var.getValue();
        if (hqVar == null || !z8) {
            hqVar = null;
        }
        if (bd1Var.L() == null) {
            z10 = ((f88.hq) b3Var.getValue()) != null;
        }
        bl blVarD = this.B55.D();
        bk bkVar = blVarD instanceof bk ? (bk) blVarD : null;
        if (bkVar == null || !bkVar.B.K5 || !pz.L(this) || ms.F(this)) {
            bkVar = null;
        }
        cw9 cw9Var = (cw9) this.B58.getValue();
        if (cw9Var == null || !pz.L(this) || ms.F(this)) {
            cw9Var = null;
        }
        e56.b9 b9VarV = pz.V(this);
        cx4 cx4Var = b9VarV != null ? new cx4(b9VarV) : null;
        e73.b1 b1VarF = this.B57.F();
        cx5 cx5Var = (cx5) this.B59.getValue();
        if (RZ().XQ()) {
            return cx4Var;
        }
        if (hnVarT != null) {
            if (cw9Var != null) {
                if (!p70.q.H(cw9Var.B, hnVarT.B)) {
                    cw9Var = null;
                }
                if (cw9Var != null) {
                    return cw9Var;
                }
            }
            return new cx2(hnVarT);
        }
        if (hqVar != null) {
            return new cx0(hqVar);
        }
        if (bkVar != null && !z10) {
            return new cx3(bkVar);
        }
        if (cw9Var != null && !z10) {
            return cw9Var;
        }
        if (cx4Var != null) {
            return cx4Var;
        }
        return b1VarF != null ? new cx1(b1VarF) : cx5Var;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x01bb */
    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void P1() {
        /*
            Method dump skipped, instruction units count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d98.mm.P1():void");
    }

    public final Object P2(p58.f fVar) {
        String str = this.CK.F;
        i22.k kVar = ((c84.bk) this.K3).B;
        i22.m mVar = new i22.m(i22.bh.CF, "organizations/{organization}/chat_conversations/{chat}");
        mVar.N("organization", str);
        mVar.N("chat", this.RP);
        mVar.R = true;
        mVar.H("Cache-Control", "no-cache, no-store");
        mVar.S("rendering_mode", c84.f5.RAW.B());
        mVar.S("bodies", "window");
        mVar.P(new Integer(1), "bodies_limit");
        mVar.R("render_all_tools", Boolean.TRUE);
        mVar.R("include_extracted_content", Boolean.FALSE);
        mVar.Q(new Long(2097152L), "max_response_bytes");
        return kVar.C(mVar.C(), k92.b8.BL(), fVar);
    }

    public final b1 P3() {
        b1 b1VarP4 = P4(false);
        if (b1VarP4 != null) {
            g21.k kVar = this.KX.B;
            b64.C.getClass();
            if (g21.p.N(kVar, b64.Q()) && pz.L(this) && !ms.F(this)) {
                return b1VarP4;
            }
        }
        return null;
    }

    public final b1 P4(boolean z) {
        cx6 cx6VarP0 = P0(true, true);
        if (cx6VarP0 != null && !(cx6VarP0 instanceof cx2) && !(cx6VarP0 instanceof cx0) && !(cx6VarP0 instanceof cx4)) {
            if (cx6VarP0 instanceof cx3) {
                cx3 cx3Var = (cx3) cx6VarP0;
                f88.fm fmVar = cx3Var.B.B;
                int i = n2.F;
                return new b1(new bl3(fmVar.FN(), fmVar.L5()), cx3Var.B.C instanceof bd);
            }
            if (cx6VarP0 instanceof cw9) {
                cw9 cw9Var = (cw9) cx6VarP0;
                bl3 bl3Var = new bl3(cw9Var.B, cw9Var.C);
                cv cvVar = this.B57;
                cvVar.H.invoke();
                e21.b0 b0Var = (e21.b0) cvVar.W.K.getValue();
                return new b1(bl3Var, (b0Var != null ? b0Var.D : null) instanceof e21.v);
            }
            if (cx6VarP0 instanceof cx1) {
                cx1 cx1Var = (cx1) cx6VarP0;
                f88.gl glVarBC = cx1Var.B38().BC();
                int i24 = n2.F;
                bl3 bl3Var2 = new bl3(glVarBC.FN(), glVarBC.L5());
                e73.b1 b1VarB38 = cx1Var.B38();
                e73.z zVar = b1VarB38 instanceof e73.z ? (e73.z) b1VarB38 : null;
                b1 b1Var = new b1(bl3Var2, (zVar != null ? zVar.B38() : null) instanceof e73.s);
                if (z || !(cx1Var.B38() instanceof e73.x)) {
                    return b1Var;
                }
            } else {
                cx5 cx5Var = (cx5) cx6VarP0;
                b1 b1Var2 = new b1(new bl4(cx5Var.B), false);
                if ((z || !cx5Var.C) && RZ().TJ()) {
                    return b1Var2;
                }
            }
        }
        return null;
    }

    public final Object P5(kg kgVar) {
        p51.j.F(kgVar.CG);
        if (!kgVar.CJ) {
            d54.d1 d1VarF = g10.b.F(new h9(this, (byte) 16));
            d89.mj mjVar = new d89.mj((byte) 9);
            kgVar.CJ = true;
            Object objB7 = p93.v.B7(d1VarF, mjVar, kgVar);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public final boolean P6() {
        b50 b50Var = this.NH;
        return b50Var.S != e37.bc_.CG && (b50Var.F == null || !this.LS.Q()) && P7(false);
    }

    public final boolean P7(boolean z) {
        if (!this.NH.BW.B()) {
            return false;
        }
        p51.p pVar = pd.B;
        if (this.PW.J() || ((p) this.PK.getValue()) != null) {
            return false;
        }
        if ((!this.QG.F() || RZ().TX().length() == 0) && W7(z)) {
            return RZ().TN() == null || RZ().N3.G().CH.length() == 0;
        }
        return false;
    }

    public final boolean P8(h70.p pVar, Long l, Long l52) {
        if (PJ()) {
            return false;
        }
        if (h01.bq.BR(l, this.K0.B())) {
            return !PH();
        }
        i33.bx bxVar = this.CM;
        k64.n nVar = this.N3;
        if (l52 == null || !h01.bq.BR(l, l52.longValue())) {
            boolean z = true;
            if (!((Boolean) WB().invoke()).booleanValue() && !bxVar.P()) {
                z = false;
            }
            c39.BV(this.KM, pVar, nVar, z);
            return false;
        }
        boolean z8 = true;
        if (!((Boolean) WB().invoke()).booleanValue() && !bxVar.P()) {
            z8 = false;
        }
        c39.C0(nVar, pVar, z8);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object P9(d45.cb cbVar, p69.b bVar, c62.b2 b2Var) {
        p51.j.F(b2Var.CG);
        int i = 2;
        p58.f fVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (b2Var.CH) {
            bVar = (p69.b) b2Var.CJ;
        } else {
            d54.d1 d1VarF = g10.b.F(new c13.g(cbVar, (byte) 7));
            c69.b bVar2 = new c69.b((byte) 17, i, objArr == true ? 1 : 0);
            b2Var.CJ = bVar;
            b2Var.CH = true;
            Object objB7 = p93.v.B7(d1VarF, bVar2, b2Var);
            p59.b bVar3 = p59.b.CF;
            if (objB7 == bVar3) {
                return bVar3;
            }
        }
        if (!((Boolean) bVar.invoke()).booleanValue()) {
            g41.c cVar = (g41.c) this.MS;
            p90.b9.BF(cVar.C, cVar.D.C(), 0, new g41.b(cVar, this.RP, fVar, objArr2 == true ? 1 : 0), 2);
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035 A[PHI: r3
      0x0035: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v2 java.lang.String) binds: [B:10:0x0033, B:5:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0049, code lost:
    
        if (r6.M(r3, new e81.cp(r6, r7, r2)) == r4) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object PB(d98.kh r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r7.CH
            p51.j.F(r0)
            byte r0 = r7.CK
            p59.b r4 = p59.b.CF
            r2 = 1
            if (r0 == 0) goto L11
            java.lang.String r3 = r7.CG
            if (r0 == r2) goto L35
            goto L4c
        L11:
            e92.br r0 = r6.PW
            java.lang.String r3 = r0.D()
            if (r3 == 0) goto L4c
            d98.jb r0 = new d98.jb
            r1 = 24
            r0.<init>(r6, r1)
            d54.d1 r0 = g10.b.F(r0)
            d89.mj r1 = new d89.mj
            r5 = 10
            r1.<init>(r5)
            r7.CG = r3
            r7.CK = r2
            java.lang.Object r0 = p93.v.B7(r0, r1, r7)
            if (r0 == r4) goto L4b
        L35:
            r0 = 0
            r7.CG = r0
            r0 = 2
            r7.CK = r0
            e81.f7 r6 = r6.K8
            r6.getClass()
            e81.cp r0 = new e81.cp
            r0.<init>(r6, r7, r2)
            java.lang.Object r0 = r6.M(r3, r0)
            if (r0 != r4) goto L4c
        L4b:
            return r4
        L4c:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d98.mm.PB(d98.kh):java.lang.Object");
    }

    public final void PC() {
        f60.jb jbVarBJ = this.PZ.D().BJ();
        if (jbVarBJ != null) {
            if (jbVarBJ == this.BH9) {
                jbVarBJ = null;
            }
            if (jbVarBJ != null) {
                g21.k kVar = this.KX.B;
                b64.C.getClass();
                if (g21.p.N(kVar, b64.BS()) && this.R0.T() == null) {
                    String strB38 = jbVarBJ.B38();
                    if (strB38 == null && (strB38 = jbVarBJ.B39()) == null) {
                        return;
                    }
                    this.BH8 = new cv0(strB38, jbVarBJ.B38() == null);
                    B11(null);
                }
            }
        }
    }

    public final e93.b1 PD() {
        d2.cn cnVar;
        k26.g gVar = (k26.g) this.Q3.CN;
        boolean z = gVar instanceof k26.f;
        e93.b0 b0Var = this.KB;
        if (z) {
            k26.f fVar = (k26.f) gVar;
            if (fVar.B == k26.bk.CG) {
                if (b0Var != null) {
                    return ((f16.zf) b0Var).D(fVar.C);
                }
                return null;
            }
        }
        if (b0Var == null || (cnVar = ((f16.zf) b0Var).K) == null || this.CG == null) {
            return null;
        }
        return cnVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void PF() {
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        p90.b9.BF(this.CF, null, 0, new c62.b9(this, null, (byte) 9), 3);
        f61.q qVar = this.PX.Q().CH;
        n00.d dVar = QS().M;
        qVar.BB = dVar;
        if (qVar.BC || qVar.BD) {
            qVar.BD = false;
            dm4 dm4Var = (dm4) dVar.CG;
            p90.b9.BF(dm4Var.K, null, 0, new dm3(dm4Var, objArr3 == true ? 1 : 0, (byte) 1), 3);
            if (qVar.BC) {
                return;
            }
            dm4 dm4Var2 = (dm4) dVar.CG;
            p90.b9.BF(dm4Var2.K, null, 0, new dm3(dm4Var2, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0), 3);
        }
    }

    public final k47.c0 PG(boolean z) {
        s0 s0Var = this.KX;
        return (!(z && ((Boolean) s0Var.V.getValue()).booleanValue()) && ((Boolean) s0Var.S.getValue()).booleanValue()) ? k47.c0.CG : k47.c0.CF;
    }

    public final boolean PH() {
        return PJ() || R3();
    }

    public final boolean PJ() {
        p93.cf cfVar = this.NJ;
        if (cfVar == null || !((Boolean) cfVar.CF.getValue()).booleanValue()) {
            return false;
        }
        g59.b1 b1Var = g59.b1.B;
        g59.b1.C("voice or dictation start dropped: the app is asking the person to sign in again", new g59.b2[0], "Log");
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:32:0x0075  */
    /* JADX WARN: Code duplicated, block: B:34:0x007a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0080  */
    /* JADX WARN: Code duplicated, block: B:38:0x0091  */
    /* JADX WARN: Code duplicated, block: B:41:0x0096  */
    /* JADX WARN: Code duplicated, block: B:43:0x009c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00af A[DONT_INVERT, PHI: r5
      0x00af: PHI (r5v2 java.lang.String) = 
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v4 java.lang.String)
      (r5v0 java.lang.String)
     binds: [B:19:0x0041, B:31:0x0073, B:35:0x007e, B:43:0x009c, B:28:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x0075, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x0080, please report this as an issue */
    public final void PK(d07 d07Var, f89.s sVar) {
        boolean z;
        c84.g3 g3Var;
        String strB40;
        String str;
        b64.q qVar = this.QD.L8;
        if (!q33.k.BB(sVar.B.L) && sVar.D == null) {
            z = sVar.B.R;
        }
        e56.b0 b0Var = (e56.b0) ((h9.cj) qVar.CJ).getValue();
        String str2 = null;
        if (b0Var != null) {
            if (d07Var == null || !p70.q.H(d07Var.CK(), b0Var.B41())) {
                d07Var = null;
            }
            d03 d03Var = d07Var instanceof d03 ? (d03) d07Var : null;
            if (d03Var == null) {
                if (str2 == null) {
                    ((h9.cj) qVar.CJ).setValue(null);
                }
            } else if (!((Boolean) ((h9.cj) qVar.CK).getValue()).booleanValue()) {
                k32.d7 d7Var = (k32.d7) ((e56.l) qVar.CG).invoke();
                String str3 = d7Var != null ? d7Var.B : null;
                if (str3 != null ? str3.equals(b0Var.B40()) : false) {
                    if (!z) {
                        if (!d03Var.B1) {
                            g3Var = d03Var.Z;
                            if ((g3Var != null ? g3Var.L2() : null) == null) {
                                strB40 = b0Var.B40();
                                k32.d7 d7Var2 = (k32.d7) ((kl) qVar.CH).invoke();
                                str = d7Var2 != null ? d7Var2.B : null;
                                if (!(str != null ? p70.q.H(strB40, str) : false)) {
                                    str2 = (String) ((c09.bh) qVar.CF).invoke(new k32.d7(b0Var.B40()));
                                    if (str2 == null) {
                                        ((h9.cj) qVar.CJ).setValue(null);
                                    }
                                }
                            } else if (str2 == null) {
                                ((h9.cj) qVar.CJ).setValue(null);
                            }
                        } else if (str2 == null) {
                            ((h9.cj) qVar.CJ).setValue(null);
                        }
                    }
                } else if (str2 == null) {
                    ((h9.cj) qVar.CJ).setValue(null);
                }
            } else if (!z) {
                if (!d03Var.B1) {
                    g3Var = d03Var.Z;
                    if ((g3Var != null ? g3Var.L2() : null) == null) {
                        strB40 = b0Var.B40();
                        k32.d7 d7Var3 = (k32.d7) ((kl) qVar.CH).invoke();
                        if (d7Var3 != null) {
                        }
                        if (!(str != null ? p70.q.H(strB40, str) : false)) {
                            str2 = (String) ((c09.bh) qVar.CF).invoke(new k32.d7(b0Var.B40()));
                            if (str2 == null) {
                                ((h9.cj) qVar.CJ).setValue(null);
                            }
                        }
                    } else if (str2 == null) {
                        ((h9.cj) qVar.CJ).setValue(null);
                    }
                } else if (str2 == null) {
                    ((h9.cj) qVar.CJ).setValue(null);
                }
            }
        }
        this.B15.setValue(str2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:32:0x007a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    public final int PL(String str) {
        boolean zEquals;
        int i;
        e92.j6 j6Var = this.T4;
        d05 d05VarB = j6Var.B(str);
        c09.b6 b6Var = j6Var.B;
        if (d05VarB == null || WL(str) || QC()) {
            return 1;
        }
        ht htVar = j6Var.G;
        c84.cd cdVar = d05VarB.D;
        if (j6Var.N(d05VarB) && !(d05VarB.H && ((e92.f8) b6Var.CL).C().KD)) {
            boolean zBooleanValue = ((Boolean) j6Var.M.invoke()).booleanValue();
            c84.cd cdVar2 = c84.cd.CL;
            if (zBooleanValue && ((Boolean) j6Var.C.invoke()).booleanValue() && d05VarB.B5 && !p79.x.D1(d05VarB.J) && cdVar != cdVar2 && (d05VarB.B7 != null || (!e92.j7.B(d05VarB) && d05VarB.B4 == null))) {
                i = 3;
                if (((Boolean) htVar.invoke()).booleanValue()) {
                    if (d05VarB.B3) {
                        i = 1;
                    } else {
                        i = 1;
                    }
                }
            } else if (d05VarB.B3 || cdVar == cdVar2) {
                i = 1;
            } else {
                String str2 = d05VarB.B;
                if (j6Var.G() && !j6Var.K(j6Var.C(str2))) {
                    zEquals = true;
                    if (!((e92.f8) b6Var.CL).B(f88.dz.JX)) {
                        d05 d05VarL = j6Var.L();
                        d05 d05VarB2 = d05VarL != null ? j6Var.B(d05VarL.B) : null;
                        String str3 = d05VarB2 != null ? d05VarB2.B : null;
                        if (str3 != null) {
                            zEquals = str3.equals(str2);
                        } else {
                            zEquals = false;
                        }
                    }
                } else {
                    zEquals = false;
                }
                if (!zEquals || ((Boolean) htVar.invoke()).booleanValue()) {
                    i = 1;
                } else {
                    i = 2;
                    if (((Boolean) j6Var.K.invoke()).booleanValue()) {
                        i = 1;
                    }
                }
            }
        } else {
            i = 1;
        }
        if (i == 2 && c92.bb.F(this.WW.B())) {
            i = 0;
        }
        if (i != 0) {
            return i;
        }
        return 1;
    }

    public final int PM(String str) {
        int iPL = PL(str);
        if (iPL == 2 && (this.PX.Q().CF.F().C4() || (this.QF.D() && !e32.k7.V(this.W6.F())))) {
            iPL = 0;
        }
        if (iPL == 0) {
            return 1;
        }
        return iPL;
    }

    public final void PN(e6.b8 b8Var, d55 d55Var) {
        e98.x xVar = this.S5;
        if (xVar != null) {
            e98.bt btVarF = xVar.F();
            if (btVarF != null) {
                ((e98.r) btVarF).C.N.D5(4);
                return;
            }
            return;
        }
        d56 d56Var = this.WK;
        if (b8Var == null || ((e6.b8) d56Var.G.getValue()) == b8Var) {
            d56Var.G.setValue(null);
        }
        if (b8Var == null || ((e6.b8) d56Var.K.getValue()) == b8Var) {
            d56Var.K.setValue(null);
        }
        if (b8Var == null || d56Var.F() == b8Var) {
            p90.cx cxVar = d56Var.L;
            if (cxVar != null) {
                cxVar.J(null);
            }
            d56Var.B(d55Var);
        }
    }

    public final boolean PQ() {
        f88.m8 m8VarVL = VL();
        if (m8VarVL instanceof f88.m7) {
            j19.b1 b1Var = (j19.b1) this.ML.C.invoke();
            return b1Var != null && ((Boolean) b1Var.B.invoke()).booleanValue() && (cz.BJ(this) || this.KG.L());
        }
        if ((m8VarVL instanceof f88.m5) || p70.q.H(m8VarVL, f88.m6.CH) || m8VarVL == null) {
            return this.PZ.B(f88.dz.CP);
        }
        o80.k.X();
        return false;
    }

    public final boolean PR() {
        e92.gn gnVar = this.Q7;
        return ((gnVar == null || !((Boolean) gnVar.B8.getValue()).booleanValue()) && ((p80.t) this.BF7.getValue()) == null && this.X3.CK.S() == null) ? false : true;
    }

    public final boolean PS() {
        cs5 cs5Var;
        e92.gn gnVar = this.Q7;
        return (gnVar == null || !p70.q.H(gnVar.K(), e92.g9.CH) || gnVar == null || ((Boolean) gnVar.B9.getValue()).booleanValue() || (cs5Var = this.CG) == null || !((Boolean) cs5Var.X.invoke()).booleanValue() || cs5Var.B() || !this.KG.B() || !PW() || this.QF.D()) ? false : true;
    }

    public final boolean PT() {
        f04.bs bsVar;
        e73.b1 b1VarF;
        if (cz.BH(this)) {
            f04.b0 b0VarH = this.X3.H();
            if (b0VarH == null) {
                b0VarH = null;
            }
            if (b0VarH != null && (bsVar = b0VarH.B) != null && bsVar.M() && (b1VarF = this.B57.F()) != null) {
                if (b1VarF instanceof e73.x) {
                    e73.x xVar = (e73.x) b1VarF;
                    if (!xVar.B38() && !xVar.B.B40()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final c78.d PV() {
        g21.k kVar = this.KX.B;
        d1.C.getClass();
        if (g21.p.N(kVar, d1.J())) {
            return this.CK.G().W;
        }
        return null;
    }

    public final boolean PW() {
        return PV() == null;
    }

    public final boolean PX() {
        return (!this.X3.CC.P() && this.RN.D() == null && !VF() && this.R3.D() == null && pz.S(this) == null) ? false : true;
    }

    public final List PZ() {
        ArrayList arrayList = null;
        if (VM() != null) {
            arrayList = new ArrayList();
            Iterator it = this.LK.iterator();
            if (it.hasNext()) {
                j7.b.B1(it.next());
                throw null;
            }
        }
        return arrayList == null ? p52.b9.CF : arrayList;
    }

    public final boolean Q0() {
        e33.j jVar = this.NS;
        return jVar.G() || jVar.B.M() || ((Boolean) this.NT.getValue()).booleanValue();
    }

    public final e92.hg Q1() {
        f88.l1 l1VarD3;
        b64.q qVar = this.XX;
        e89.f fVar = (e89.f) qVar.CF;
        e92.hl hlVar = null;
        if (fVar != null && (l1VarD3 = fVar.D3((km) qVar.CG)) != null) {
            hlVar = new e92.hl(l1VarD3.B39(), l1VarD3.B38(), (e92.hn) qVar.CK);
        }
        if (hlVar != null) {
            return hlVar;
        }
        if (this.PW.H) {
            return null;
        }
        return TN();
    }

    public final boolean Q2() {
        f88.m3 m3Var;
        f60.db dbVarF = this.PX.Q().CF.F();
        f88.f1 f1VarM = dbVarF.M();
        if (f1VarM == null || (m3Var = f1VarM.B2) == null || !m3Var.Q() || dbVarF.C2() || V4()) {
            return false;
        }
        e92.dl dlVar = this.Q2;
        boolean z = false;
        if (dlVar.C() && ((this.PW.G() || dlVar.L()) && this.LF.J(this.BG6))) {
            z = true;
        }
        return !NZ(z, true);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00f6  */
    public final boolean Q3() {
        boolean z;
        c09.b6 b6Var = this.PX;
        f88.f1 f1VarM = b6Var.Q().CF.F().M();
        boolean zH = p70.q.H(f1VarM != null ? f1VarM.X : null, f88.l2.CH);
        if (WW() && ((!V5() || (!X8() && X7() && !zH)) && this.QG.H() == null && this.PJ.isEmpty() && XF() && this.KG.Q() && !this.X3.M() && !((Boolean) this.BF4.getValue()).booleanValue() && !RZ().XQ() && !ms.F(this) && P0(true, true) == null && ((p52.b) b6Var.Q().CF.F().C5()).isEmpty() && !this.WQ.C() && !this.WR.C())) {
            k32.d5 d5Var = (k32.d5) this.WS.W.getValue();
            if ((d5Var != null ? d5Var.B : null) == null && !T6() && !SZ() && !this.BG5.B0() && !V4()) {
                e92.dl dlVar = this.Q2;
                if (dlVar.C() && (this.PW.G() || dlVar.L())) {
                    z = this.LF.J(this.BG6);
                }
                if (!NZ(z, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final e89.cg Q4() {
        return this.PZ.C().L1 == f60.b3.CG ? this.B72 : e89.cf.B;
    }

    public final e73.x Q5() {
        e73.b1 b1VarF = this.B57.F();
        e73.x xVar = b1VarF instanceof e73.x ? (e73.x) b1VarF : null;
        if (xVar == null || !xVar.B38() || RZ().XQ()) {
            return null;
        }
        return xVar;
    }

    public final p Q6() {
        p pVar = (p) this.PK.getValue();
        if (pVar == null || this.PV.B()) {
            return null;
        }
        return pVar;
    }

    public final p Q7() {
        p pVarQ6 = Q6();
        if (pVarQ6 == null) {
            return null;
        }
        e92.br brVar = this.PW;
        if (!brVar.H()) {
            return null;
        }
        p51.p pVar = pd.B;
        if ((brVar.J() && !pd.R(this)) || pd.T(this) || RZ().Z8()) {
            return null;
        }
        return pVarQ6;
    }

    public final boolean Q8() {
        if (!f60.gz.H(this.RP) || SN()) {
            return false;
        }
        f88.f1 f1VarM = this.PX.Q().CF.F().M();
        return (f1VarM != null ? f1VarM.X : null) == null;
    }

    public final boolean Q9() {
        return f60.dc.H(this.PX.Q().CF.F());
    }

    public final boolean QB() {
        return ((Boolean) this.RV.getValue()).booleanValue();
    }

    public final boolean QC() {
        return this.P6.C() && RZ().XX(this.Q5);
    }

    public final boolean QD() {
        if (!this.N1.B.contains(new k32.bp(this.NH.C()))) {
            return false;
        }
        g21.k kVar = this.KX.D.B;
        bg7.C.getClass();
        return !g21.p.N(kVar, bg7.K());
    }

    public final boolean QF() {
        return cz.BH(this) || RZ().WJ();
    }

    public final f60.b4 QG() {
        return this.PZ.C();
    }

    public final c84.j QH() {
        return (c84.j) this.RX.getValue();
    }

    public final boolean QJ() {
        return cx.B8(RW(), X4(), this.PX.Q().CF.F());
    }

    public final boolean QK() {
        return WC() || X6() || this.PX.Q().CF.F().C4();
    }

    public final Boolean QL() {
        if (!((Boolean) this.P4.getValue()).booleanValue()) {
            return null;
        }
        if (RZ().Z8() || RZ().T8()) {
            return Boolean.TRUE;
        }
        Boolean boolXT = RZ().XT();
        if (boolXT != null) {
            return Boolean.valueOf(!boolXT.booleanValue());
        }
        return null;
    }

    public final e92.d3 QM() {
        return (e92.d3) this.SM.getValue();
    }

    public final e92.dd QN() {
        return (e92.dd) this.P9.getValue();
    }

    public final boolean QP() {
        return (!this.B71.B() || ms.F(this) || S9() || WS() || this.B54.N() || RQ() != 0 || !RZ().TG().isEmpty()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0073  */
    /* JADX WARN: Code duplicated, block: B:24:0x0087  */
    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX WARN: Code duplicated, block: B:27:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x008f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0092  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[LOOP:0: B:33:0x00b7->B:54:?, LOOP_END, SYNTHETIC] */
    public final String QQ() {
        Object objInvoke;
        k26.q qVar;
        List listBT;
        boolean z;
        k32.c7 c7Var;
        Iterator it;
        f11.b3 b3Var;
        String strH;
        this.BF3.N();
        d22 d22Var = this.B38;
        k26.g gVar = d22Var.B;
        String str = d22Var.C;
        hm hmVar = (hm) d22Var.J;
        String strB2 = null;
        if (!((Boolean) ((hm) d22Var.L).invoke()).booleanValue() && !((e59.h) d22Var.G).R(((b50) d22Var.F).C()) && ((f60.db) hmVar.invoke()).B5()) {
            if (str != null) {
                c45 c45VarB = ((dg3) d22Var.H).B(str);
                if (c45VarB != null && (strH = (b3Var = (f11.b3) c45VarB).H(str)) != null) {
                    if (((Boolean) b3Var.J.invoke(new k32.f2(strH))).booleanValue()) {
                        if (!d22Var.D && !(gVar instanceof k26.d)) {
                            objInvoke = ((hm) d22Var.K).invoke();
                            if (objInvoke instanceof k26.q) {
                                qVar = (k26.q) objInvoke;
                            } else {
                                qVar = null;
                            }
                            if (qVar == null) {
                                strB2 = k26.h.B2(gVar);
                            } else {
                                if (str == null) {
                                    qVar = null;
                                }
                                if (qVar != null) {
                                    listBT = b0.c.BT(qVar, p52.b2.DT(((f60.db) hmVar.invoke()).BL().B.values()));
                                    z = false;
                                    if (!listBT.isEmpty()) {
                                        it = listBT.iterator();
                                        while (it.hasNext()) {
                                            if (!((f88.k3) it.next()).M) {
                                                z = true;
                                                break;
                                            }
                                        }
                                    }
                                    c7Var = new k32.c7(qVar.B38());
                                    if (!z) {
                                        c7Var = null;
                                    }
                                    if (c7Var != null) {
                                        strB2 = c7Var.B;
                                    }
                                } else {
                                    strB2 = k26.h.B2(gVar);
                                }
                            }
                        }
                    }
                }
            } else if (((f60.db) hmVar.invoke()).F8() != null) {
                if (!d22Var.D) {
                    objInvoke = ((hm) d22Var.K).invoke();
                    if (objInvoke instanceof k26.q) {
                        qVar = (k26.q) objInvoke;
                    } else {
                        qVar = null;
                    }
                    if (qVar == null) {
                        strB2 = k26.h.B2(gVar);
                    } else {
                        if (str == null) {
                            qVar = null;
                        }
                        if (qVar != null) {
                            listBT = b0.c.BT(qVar, p52.b2.DT(((f60.db) hmVar.invoke()).BL().B.values()));
                            z = false;
                            if (!listBT.isEmpty()) {
                                it = listBT.iterator();
                                while (it.hasNext()) {
                                    if (!((f88.k3) it.next()).M) {
                                        z = true;
                                        break;
                                    }
                                }
                            }
                            c7Var = new k32.c7(qVar.B38());
                            if (!z) {
                                c7Var = null;
                            }
                            if (c7Var != null) {
                                strB2 = c7Var.B;
                            }
                        } else {
                            strB2 = k26.h.B2(gVar);
                        }
                    }
                }
            }
        }
        k32.c7 c7Var2 = strB2 != null ? new k32.c7(strB2) : null;
        if (c7Var2 != null) {
            return c7Var2.B;
        }
        return null;
    }

    public final f88.dx QR() {
        return this.PZ.D().BL();
    }

    public final dm4 QS() {
        return (dm4) this.B41.getValue();
    }

    public final ct4 QT() {
        return this.PX.Q();
    }

    public final String QV() {
        k32.d7 d7Var = (k32.d7) this.S1.getValue();
        if (d7Var != null) {
            return d7Var.B;
        }
        return null;
    }

    public final boolean QW() {
        p83.c cVar = (p83.c) this.PX.Q().CF.F().BC().values();
        if (cVar != null && cVar.isEmpty()) {
            return false;
        }
        Iterator<E> it = cVar.iterator();
        while (it.hasNext()) {
            f88.k7 k7VarF = ((f88.tp) it.next()).F();
            if (k7VarF != null && k7VarF.B40()) {
                if (!cVar.isEmpty()) {
                    Iterator<E> it2 = cVar.iterator();
                    while (it2.hasNext()) {
                        if (((f88.tp) it2.next()).L != null) {
                            return false;
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final br3 QX() {
        return (br3) this.W8.getValue();
    }

    public final e92.b6 QZ() {
        if (this.PZ.C().KC) {
            return this.Z1;
        }
        return null;
    }

    public final boolean R0() {
        if (!Q2() || !this.PJ.isEmpty()) {
            return false;
        }
        c09.b6 b6Var = this.PX;
        if (p70.q.H(b6Var.Q().CF.F().F8(), Boolean.TRUE) || V5()) {
            return false;
        }
        return (this.M9.D(this.NH.B) || cz.BR(this) || n6.N(this) || bs0.B(b6Var.Q().CF.F()) || !QJ()) ? false : true;
    }

    public final f07.bt R1() {
        int iOrdinal = G6().ordinal();
        e92.m6 m6Var = this.B79;
        if (iOrdinal == 0) {
            return (f07.bt) m6Var.BC.getValue();
        }
        f07.bt btVar = (f07.bt) m6Var.BC.getValue();
        if (btVar == null || p70.q.H(m6Var.T(), e29.cf.CH) || this.Q0.H().H().H) {
            return null;
        }
        return btVar;
    }

    public final boolean R2() {
        return ((Boolean) this.BC3.getValue()).booleanValue();
    }

    public final boolean R3() {
        g21.k kVar = this.KX.B;
        b64.C.getClass();
        return g21.p.N(kVar, b64.B5()) && ((Boolean) WB().invoke()).booleanValue();
    }

    public final boolean R4() {
        return R5() == null && RQ() > 0 && !e32.k7.W(this.W6.F());
    }

    public final dg4 R5() {
        e89.rs rsVar = this.B00;
        e89.s5 s5VarC1 = rsVar != null ? rsVar.C1() : null;
        if (s5VarC1 == null || s5VarC1.equals(e89.s1.CH)) {
            return (dg4) ((h9.b3) this.ZX.CH).getValue();
        }
        if (!s5VarC1.equals(e89.s3.CH) && !s5VarC1.equals(e89.s2.CH)) {
            if (s5VarC1 instanceof e89.s4) {
                e89.s4 s4Var = (e89.s4) s5VarC1;
                return new dg4(s4Var.B38(), s4Var.B39(), 0);
            }
            o80.k.X();
        }
        return null;
    }

    public final boolean R6() {
        if (this.PW.C()) {
            return true;
        }
        return p70.q.H(this.XP.J, k26.r.INSTANCE) && this.PZ.F().L5;
    }

    public final boolean R7() {
        return this.Q2.M() != null;
    }

    public final boolean R8() {
        e92.j6 j6Var = this.T4;
        return (e92.j6.P(j6Var, false, j6Var.H, 3) != null || this.PZ.J() || cz.BN(this)) ? false : true;
    }

    public final boolean R9() {
        return ((Boolean) this.VD.getValue()).booleanValue();
    }

    public final String RB() {
        return this.PW.D();
    }

    public final f60.fq RC() {
        return this.Q2.B();
    }

    public final boolean RD() {
        return this.X3.H() == null && this.WK.D();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00de  */
    /* JADX WARN: Code duplicated, block: B:54:0x0109  */
    /* JADX WARN: Code duplicated, block: B:58:0x0117  */
    /* JADX WARN: Code duplicated, block: B:62:0x0128  */
    /* JADX WARN: Code duplicated, block: B:65:0x0130  */
    /* JADX WARN: Code duplicated, block: B:67:0x0133  */
    /* JADX WARN: Code duplicated, block: B:68:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0137  */
    /* JADX WARN: Code duplicated, block: B:73:0x0143  */
    /* JADX WARN: Code duplicated, block: B:77:0x014d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0155  */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x013b, code lost:
    
        if (r1 != false) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean RF() {
        /*
            Method dump skipped, instruction units count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d98.mm.RF():boolean");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    public final String RG() {
        boolean z;
        b50 b50Var = this.NH;
        k26.g gVar = b50Var.B;
        k26.c cVar = gVar instanceof k26.c ? (k26.c) gVar : null;
        if (cVar == null) {
            return null;
        }
        k32.bp bpVar = new k32.bp(cVar.B);
        boolean zVK = VK();
        if (X5()) {
            z = SK() ? false : true;
        }
        boolean zQW = QW();
        boolean zD = this.M9.D(b50Var.B);
        if (zVK || !z || zQW || zD) {
            bpVar = null;
        }
        if (bpVar != null) {
            return bpVar.B;
        }
        return null;
    }

    public final boolean RH() {
        if (((Boolean) this.XV.getValue()).booleanValue()) {
            return true;
        }
        return S8() && p70.q.H(this.PX.Q().CF.F().CX(), new f88.l3(f88.kx.CG));
    }

    public final boolean RJ() {
        return ((f60.jh) this.PZ.G.getValue()) != f60.jh.CF || this.MZ.C(RV());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    public final boolean RK() {
        f60.gq gqVarDR;
        boolean zEquals;
        if (!cz.CC(this) || !pd.BD(this) || (gqVarDR = this.PX.Q().CF.F().DR()) == null) {
            return false;
        }
        String strB38 = gqVarDR.B38();
        String strH = this.QG.H();
        if (strB38 == null) {
            zEquals = true;
            if (strH != null) {
                zEquals = false;
            }
        } else if (strH != null) {
            zEquals = strB38.equals(strH);
        } else {
            zEquals = false;
        }
        return zEquals ^ true;
    }

    public final boolean RL() {
        return ((Boolean) this.SQ.getValue()).booleanValue();
    }

    public final boolean RM() {
        return ((Boolean) this.S3.getValue()).booleanValue();
    }

    @NeverInline
    public final boolean RN() {
        return ((Boolean) this.PV.J.getValue()).booleanValue() || this.LS.BW(this.RP);
    }

    public final boolean RP() {
        return ((Boolean) ((g10.d) this.Q0.R).getValue()).booleanValue() && TB();
    }

    public final int RQ() {
        e89.dl dlVar = this.B22;
        if (dlVar != null) {
            return dlVar.CP();
        }
        return 0;
    }

    public final boolean RR() {
        return this.PX.Q().CF.F().C2() || V4() || NZ(true, false);
    }

    public final boolean RS() {
        return ((Boolean) this.MZ.C.getValue()).booleanValue() || Q9() || V7() || ((c92.b5) ((g10.d) ((c26.t) this.WW.S).CN).getValue()) != null;
    }

    public final boolean RT() {
        if (RZ().SW() || RZ().XD() || RZ().XQ() || RZ().XH() || RZ().PC.X() || pd.V(this) || this.Q0.N()) {
            return true;
        }
        if (RZ().Z5() && !RZ().W3()) {
            return true;
        }
        List list = this.PZ.D().BL().F;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!b0.c.BJ((f88.k3) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final List RV() {
        return (List) this.RT.getValue();
    }

    public final boolean RW() {
        if (!this.NH.D) {
            return false;
        }
        e92.br brVar = this.PW;
        if (!brVar.H()) {
            return false;
        }
        p51.p pVar = pd.B;
        if (brVar.J() || this.LS.K.contains(new k32.bp(this.RP)) || pd.T(this) || RZ().Z8() || ((Boolean) this.PT.getValue()).booleanValue()) {
            return false;
        }
        e32.k0 k0VarRZ = RZ();
        if (!k0VarRZ.SR() && k0VarRZ.S5().DD()) {
            e37.bw bwVar = k0VarRZ.KF;
            String strTQ = k0VarRZ.TQ();
            e37.bb bbVar = bwVar.B;
            if (bbVar != null && bbVar.B9(strTQ)) {
                return false;
            }
        }
        return true;
    }

    public final boolean RX() {
        return ((Boolean) this.Q2.B.Z.getValue()).booleanValue();
    }

    @NeverInline
    public final e32.k0 RZ() {
        return (e32.k0) this.P6.getValue();
    }

    public final f88.c8 S0() {
        f88.c8 c8Var = this.PZ.D().B7().G;
        if (SR()) {
            return c8Var;
        }
        return null;
    }

    public final boolean S1() {
        e32.m7 m7VarW1;
        return (!pd.L(this) || ((m7VarW1 = RZ().W1()) != null && m7VarW1.D)) && this.PZ.C().K3;
    }

    public final d03 S2() {
        return (d03) this.TF.getValue();
    }

    public final String S3() {
        k32.d5 d5Var = (k32.d5) this.TH.getValue();
        if (d5Var != null) {
            return d5Var.B;
        }
        return null;
    }

    public final cn3 S4() {
        return (cn3) this.WC.getValue();
    }

    public final HashSet S5() {
        List list = (List) ((g10.d) this.Q0.J).getValue();
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strB40 = ((f88.jt) it.next()).B40();
            k32.fm fmVarB = strB40 != null ? k32.fm.B(strB40) : null;
            if (fmVarB != null) {
                hashSet.add(fmVarB);
            }
        }
        return hashSet;
    }

    public final int S6() {
        return TC().B != f60.g8.CF ? 1 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c A[RETURN] */
    public final boolean S7() {
        String strJ;
        if (SN() && !WH()) {
            fw fwVar = this.M0;
            if (fwVar.B() && !WN() && (((strJ = this.QD.J()) == null || !p52.b2.BT(fwVar.B.J(), 1).contains(strJ)) && ((this.QG.H() == null || fwVar.B.D()) && Q6() == null && RZ().TH() != c84.cd.JZ))) {
                if (RK()) {
                    return false;
                }
            }
        } else if (RK()) {
            return false;
        }
        return true;
    }

    public final boolean S8() {
        return f60.gz.H(this.RP) || this.BD7.K() != null;
    }

    public final boolean S9() {
        return c92.bb.F(this.WW.B()) && this.PZ.F().LJ && !((Boolean) this.W5.getValue()).booleanValue();
    }

    public final cc1 SB() {
        return (cc1) this.B29.getValue();
    }

    public final j4.x SC() {
        k6 k6Var = (k6) this.X6.getValue();
        return k6Var != null ? k6Var.B() : this.S8;
    }

    public final j4.x SD() {
        k6 k6Var = (k6) this.X6.getValue();
        return k6Var != null ? k6Var.C() : this.S9;
    }

    public final e6.b8 SF() {
        return this.B82.S.C();
    }

    public final p83.f SG() {
        return (p83.f) this.XC.getValue();
    }

    public final p83.f SH() {
        return (p83.f) this.B08.getValue();
    }

    public final boolean SJ() {
        Boolean boolWV = WV();
        if (boolWV != null) {
            return boolWV.booleanValue();
        }
        if (X8()) {
            return false;
        }
        return !this.M9.D(this.NH.B);
    }

    public final boolean SK() {
        return TZ() || !p70.q.H(this.PX.Q().CF.F().BP(), Boolean.FALSE);
    }

    public final boolean SL() {
        return (!X5() || this.M9.D(this.NH.B) || this.X3.M()) ? false : true;
    }

    public final boolean SM() {
        if (VR() != c70.m2.HUB) {
            return false;
        }
        Boolean boolB32 = B32(X9());
        Boolean bool = Boolean.FALSE;
        return p70.q.H(boolB32, bool) && p70.q.H(this.PZ.D().BW(), bool);
    }

    public final boolean SN() {
        e92.br brVar = this.PW;
        return brVar.C() && f60.gz.H(this.RP) && pd.BD(this) && !brVar.J();
    }

    public final boolean SP() {
        if (T5()) {
            Boolean bool = (Boolean) this.B37.getValue();
            Boolean bool2 = Boolean.FALSE;
            if (p70.q.H(bool, bool2)) {
                return true;
            }
            if (cx.B8(RW(), X4(), this.PX.Q().CF.F()) && p70.q.H(B32(false), bool2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean SQ() {
        if (!WD() || this.WR.C()) {
            return false;
        }
        k32.d5 d5Var = (k32.d5) this.WS.W.getValue();
        return (d5Var != null ? d5Var.B : null) == null;
    }

    public final boolean SR() {
        return this.PX.Q().CF.C().K1 && p70.q.H(this.XP.J, k26.r.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [p52.bc_] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashSet] */
    public final cm4 SS() {
        f88.f1 f1VarM;
        f88.m3 m3Var;
        p83.l lVarF = p83.b.F(this.X3.CC.J());
        p83.n nVar = (p83.n) this.B95.getValue();
        boolean zH = p70.q.H(XB(), Boolean.TRUE);
        h9.b3 b3Var = this.XD;
        boolean zIsEmpty = ((p52.b) ((p83.f) b3Var.getValue())).isEmpty();
        ?? hashSet = p52.bc_.CF;
        ?? hashSet2 = hashSet;
        if (!zIsEmpty && (!(this.NH.B instanceof k26.c) || ((f1VarM = this.PX.Q().CF.F().M()) != null && (m3Var = f1VarM.B2) != null && m3Var.BJ()))) {
            p83.f fVar = (p83.f) b3Var.getValue();
            hashSet2 = new HashSet();
            Iterator it = fVar.iterator();
            while (it.hasNext()) {
                String strB40 = ((f88.jt) it.next()).B40();
                k32.fm fmVarB = strB40 != null ? k32.fm.B(strB40) : null;
                if (fmVarB != null) {
                    hashSet2.add(fmVarB);
                }
            }
        }
        if (!((p52.b) ((p83.f) b3Var.getValue())).isEmpty() && this.B16 != null) {
            p83.f<f88.jt> fVar2 = (p83.f) b3Var.getValue();
            hashSet = new HashSet();
            for (f88.jt jtVar : fVar2) {
                String strB41 = jtVar.B40();
                k32.fm fmVarB2 = strB41 != null ? k32.fm.B(strB41) : null;
                if (jtVar.B43() == null) {
                    fmVarB2 = null;
                }
                String strG = fmVarB2 != null ? fmVarB2.G() : null;
                k32.fm fmVarB3 = strG != null ? k32.fm.B(strG) : null;
                if (fmVarB3 != null) {
                    hashSet.add(fmVarB3);
                }
            }
        }
        LinkedHashSet linkedHashSetB8 = p52.bs.B8(hashSet, S5());
        boolean z = false;
        if (this.B10 != null && this.B00 != null && R5() != null) {
            z = true;
        }
        return new cm4(lVarF, nVar, zH, new d83(hashSet2, linkedHashSetB8, z, this.B19));
    }

    public final e52.dw ST() {
        e52.dw dwVarVX = (e52.dw) this.BC0.getValue();
        if (dwVarVX == null) {
            dwVarVX = VX();
        }
        return (((Boolean) this.BC1.getValue()).booleanValue() && dwVarVX.ordinal() == 2) ? e52.dw.CF : dwVarVX;
    }

    public final boolean SV() {
        if (this.PV.B()) {
            return false;
        }
        b76.bg bgVar = n6.B;
        return !this.LS.P();
    }

    public final boolean SW() {
        return ((Boolean) this.BF0.getValue()).booleanValue();
    }

    public final String SX() {
        return ((d12.b2) this.B25.getValue()).B;
    }

    public final boolean SZ() {
        cn3 cn3VarS4 = S4();
        if (cn3VarS4 != null) {
            return this.MF.C.P(i09.b.B(cn3VarS4.B, cn3VarS4.D)) ^ true;
        }
        return false;
    }

    public final boolean T0() {
        if (!pd.BK(this)) {
            return false;
        }
        if (!RZ().XD()) {
            List listTG = RZ().TG();
            if (listTG != null && listTG.isEmpty()) {
                return false;
            }
            Iterator it = listTG.iterator();
            while (it.hasNext()) {
                e38.bq bqVarB38 = ((e32.bn) it.next()).B38();
                e38.bj bjVar = bqVarB38 instanceof e38.bj ? (e38.bj) bqVarB38 : null;
                if (bjVar == null || !bjVar.T3() || bjVar.Q6()) {
                }
            }
            return false;
        }
        return WH() && RF();
    }

    public final boolean T1() {
        f60.fk fkVarF = this.Q2.F();
        if (fkVarF == null) {
            return false;
        }
        int iOrdinal = fkVarF.ordinal();
        return iOrdinal == 1 || iOrdinal == 2;
    }

    public final String T2() {
        k32.dn dnVar = (k32.dn) this.B44.getValue();
        if (dnVar != null) {
            return dnVar.B;
        }
        return null;
    }

    public final d05 T3() {
        Object objPrevious;
        j4.x xVar = this.S9;
        xVar.getClass();
        i5.c cVar = j4.z.G(xVar).D;
        ListIterator listIterator = cVar.listIterator(cVar.B());
        do {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
        } while (!(((d07) objPrevious) instanceof d05));
        if (objPrevious instanceof d05) {
            return (d05) objPrevious;
        }
        return null;
    }

    public final String T4() {
        Object objPrevious;
        List listC = this.PX.Q().CF.F().BL().C();
        ListIterator listIterator = listC.listIterator(listC.size());
        do {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
        } while (((f88.k3) objPrevious).M);
        f88.k3 k3Var = (f88.k3) objPrevious;
        if (k3Var != null) {
            return k3Var.B;
        }
        return null;
    }

    public final boolean T5() {
        Boolean boolB32 = B32(false);
        Boolean bool = Boolean.TRUE;
        if (!p70.q.H(boolB32, bool) && !p70.q.H((Boolean) this.B37.getValue(), bool)) {
            if (!this.M9.D(this.NH.B) && !this.LS.C0(this.RP)) {
                return true;
            }
        }
        return false;
    }

    public final boolean T6() {
        k32.d5 d5Var = (k32.d5) this.RL.M.getValue();
        String str = d5Var != null ? d5Var.B : null;
        if (str == null) {
            return false;
        }
        d05 d05VarT3 = T3();
        Boolean boolValueOf = null;
        if (d05VarT3 != null) {
            boolean z = true;
            if (!p70.q.H(d05VarT3.B, str)) {
                String str2 = d05VarT3.Z;
                if (!(str2 != null ? str2.equals(str) : false)) {
                    z = false;
                }
            }
            boolValueOf = Boolean.valueOf(z);
        }
        return p70.q.H(boolValueOf, Boolean.TRUE);
    }

    public final boolean T7() {
        return this.PZ.C().K3 && pd.L(this) && !RZ().WJ();
    }

    public final boolean T8() {
        g21.k kVar = this.KX.B;
        b64.C.getClass();
        return g21.p.N(kVar, b64.B9()) && ((Boolean) this.B45.getValue()).booleanValue();
    }

    public final boolean T9() {
        if (!this.PZ.C().L3 || QF()) {
            return false;
        }
        e32.m7 m7VarW1 = RZ().W1();
        return m7VarW1 == null || !m7VarW1.D;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    public final boolean TB() {
        boolean z;
        e89.q4 q4Var = this.XB.BM;
        if (q4Var != null) {
            z = q4Var.C() ? false : true;
        }
        return !z;
    }

    public final f60.g6 TC() {
        return (f60.g6) this.W7.getValue();
    }

    public final String TD() {
        k32.d5 d5Var = (k32.d5) this.V4.getValue();
        if (d5Var != null) {
            return d5Var.B;
        }
        return null;
    }

    public final g74.b1 TF() {
        return (g74.b1) this.RM.getValue();
    }

    public final String TG() {
        return this.CK.F;
    }

    public final int TH() {
        return ((Number) this.VX.getValue()).intValue();
    }

    public final e92.hh TJ() {
        e92.hg hgVarTN = TN();
        if (hgVarTN instanceof e92.hh) {
            return (e92.hh) hgVarTN;
        }
        return null;
    }

    public final c84.c8 TK() {
        return (c84.c8) this.VB.getValue();
    }

    public final String TL() {
        return (String) this.VF.getValue();
    }

    public final e32.pp TM() {
        return (e32.pp) this.SP.getValue();
    }

    public final e92.hg TN() {
        return (e92.hg) this.XW.getValue();
    }

    public final boolean TP() {
        if (this.NH.L() != null) {
            return false;
        }
        d37.h1 h1Var = this.KX.P;
        if (!h1Var.C()) {
            g21.k kVar = h1Var.B;
            d1.C.getClass();
            if (!g21.p.N(kVar, d1.T())) {
                return false;
            }
        }
        return VX() == e52.dw.CF;
    }

    public final int TQ() {
        return ((Number) this.VZ.getValue()).intValue();
    }

    public final String TR() {
        Object next;
        cc9 cc9Var = this.B85;
        if (cc9Var != null && cc9Var.B && ((Boolean) this.RL.L.getValue()).booleanValue()) {
            j4.x xVar = this.SB;
            xVar.getClass();
            ListIterator listIterator = j4.z.G(xVar).D.listIterator(0);
            do {
                next = null;
                if (!listIterator.hasNext()) {
                    break;
                }
                next = listIterator.next();
            } while (!(((d07) next) instanceof d05));
            d07 d07Var = (d07) next;
            if (d07Var != null) {
                return d07Var.CK();
            }
        }
        return null;
    }

    public final boolean TS() {
        j20.bl blVar = this.N9;
        if (blVar == null || blVar.B()) {
            return false;
        }
        e98.x xVar = this.S5;
        return xVar != null ? xVar.M() : zv.Q(this.B82.S.C().Z());
    }

    public final boolean TT() {
        if (!this.PW.C()) {
            return false;
        }
        b50 b50Var = this.NH;
        if (b50Var.C != null) {
            return false;
        }
        int iOrdinal = b50Var.BW.ordinal();
        if (iOrdinal != 0) {
            return iOrdinal == 2 && this.LS.Q() && !b50Var.BX;
        }
        return true;
    }

    public final c84.c8 TV() {
        return (c84.c8) this.V6.getValue();
    }

    public final d50 TW() {
        return (d50) this.T9.getValue();
    }

    public final String TX() {
        if (n2.D(this.Q0.H().H())) {
            return null;
        }
        return this.PX.Q().CF.F().BL().C;
    }

    public final boolean TZ() {
        f88.f1 f1VarM;
        if (!pd.BG(this) && !this.LS.BX(this.RP)) {
            c09.b6 b6Var = this.PX;
            if (!b6Var.Q().CF.F().D3() && ((f1VarM = b6Var.Q().CF.F().M()) == null || !f1VarM.B)) {
                return false;
            }
        }
        return true;
    }

    public final e89.j4 V0() {
        if (!this.B54.N()) {
            f60.db dbVarG = ((e92.f8) this.Q3.CL).G();
            j4.l lVarB1 = j4.s.K().B1(null);
            try {
                j4.l lVarN = lVarB1.N();
                try {
                    boolean zQ = f60.dc.Q(dbVarG);
                    j4.l.W(lVarN);
                    lVarB1.D();
                    if (zQ) {
                        return V1();
                    }
                } catch (Throwable th) {
                    j4.l.W(lVarN);
                    throw th;
                }
            } catch (Throwable th2) {
                lVarB1.D();
                throw th2;
            }
        }
        return e89.j3.CF;
    }

    public final e89.j4 V1() {
        return (!p70.q.H(this.XP.J, k26.r.INSTANCE) || WS()) ? e89.j3.CF : (e92.hp) this.B89.T;
    }

    public final boolean V2() {
        return VR() == c70.m2.HUB;
    }

    public final boolean V3() {
        return this.Q2.D() && f60.d9.F(this.PZ.D());
    }

    public final boolean V4() {
        f88.m3 m3Var;
        f88.f1 f1VarM = this.PX.Q().CF.F().M();
        Iterable iterableH = null;
        if (f1VarM != null && (m3Var = f1VarM.B2) != null) {
            iterableH = m3Var.H();
        }
        if (iterableH == null) {
            iterableH = p52.bc_.CF;
        }
        Iterable iterable = iterableH;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (((c89.cd) it.next()).C()) {
                return true;
            }
        }
        return false;
    }

    public final boolean V5() {
        f88.m3 m3Var;
        if (V6()) {
            return true;
        }
        e92.b6 b6VarQZ = QZ();
        if ((b6VarQZ != null ? b6VarQZ.D() : null) != null) {
            return true;
        }
        c09.b6 b6Var = this.PX;
        f88.f1 f1VarM = b6Var.Q().CF.F().M();
        f88.d2 d2VarG = null;
        if (f1VarM != null && (m3Var = f1VarM.B2) != null) {
            d2VarG = m3Var.G();
        }
        return (d2VarG instanceof f88.cz) || b6Var.Q().CF.F().C4();
    }

    public final boolean V6() {
        f88.f1 f1VarM;
        f88.m3 m3Var;
        return X8() || !((f1VarM = this.PX.Q().CF.F().M()) == null || (m3Var = f1VarM.B2) == null || !m3Var.M());
    }

    public final boolean V7() {
        return (this.RN.D() == null && f60.dc.J(this.PX.Q().CF.F()).isEmpty() && !RZ().XQ() && this.X3.H() == null) ? false : true;
    }

    public final String V8() {
        List list;
        k32.d5 d5Var;
        p51.p pVar = pd.B;
        if (this.Q0.R() || !this.SL.isEmpty() || TM() != null) {
            return null;
        }
        j4.x xVar = this.S9;
        xVar.getClass();
        d07 d07VarM = d08.M(j4.z.G(xVar).D);
        d03 d03Var = d07VarM instanceof d03 ? (d03) d07VarM : null;
        if (d03Var == null) {
            return null;
        }
        if (d03Var.H) {
            d03Var = null;
        }
        if (d03Var == null || (list = d03Var.B4) == null || (d5Var = (k32.d5) p52.b2.CC(list)) == null) {
            return null;
        }
        return d5Var.B;
    }

    public final boolean V9() {
        return ((Boolean) this.SN.getValue()).booleanValue();
    }

    public final boolean VB() {
        return ((Boolean) this.BD9.getValue()).booleanValue();
    }

    public final boolean VC() {
        return (this.PW.C() || this.PV.B()) && this.QG.H() == null;
    }

    public final boolean VD() {
        if (this.X9 == null || this.NH.BV) {
            return false;
        }
        e92.br brVar = this.PW;
        if (!brVar.H() || pd.N(this)) {
            return true;
        }
        if ((brVar.J() || ((Boolean) brVar.T.getValue()).booleanValue()) && this.X3.H() == null && this.Q4.K() == null && !this.Q0.J().C()) {
            return !brVar.B() || ((Boolean) this.SW.getValue()).booleanValue();
        }
        return false;
    }

    public final boolean VF() {
        return ((Boolean) this.V7.getValue()).booleanValue();
    }

    public final String VG() {
        return (String) this.RZ.getValue();
    }

    public final boolean VH() {
        e81.f7 f7Var = this.K8;
        String str = this.RP;
        if (!f7Var.C0(str) && !WJ() && (!f7Var.C2(str) || this.T6)) {
            return false;
        }
        p51.p pVar = this.T7;
        return (pVar.C() || XB() != null) && ((Boolean) pVar.getValue()).booleanValue();
    }

    public final boolean VJ() {
        e92.dl dlVar = this.Q2;
        if (dlVar.N() && !dlVar.J() && dlVar.H() == null) {
            return true;
        }
        return ((Boolean) dlVar.L.getValue()).booleanValue() && !dlVar.C() && dlVar.B() == null && !dlVar.G();
    }

    public final boolean VK() {
        return this.NH.M() != null;
    }

    public final f88.m8 VL() {
        f88.m3 m3Var;
        f88.f1 f1VarM = this.PX.Q().CF.F().M();
        if (f1VarM == null || (m3Var = f1VarM.B2) == null) {
            return null;
        }
        return m3Var.B1();
    }

    public final e89.sw VM() {
        return (e89.sw) this.RR.getValue();
    }

    public final k26.b VN() {
        return this.P6.C() ? RZ().W2() : this.PP;
    }

    public final boolean VP() {
        e92.br brVar = this.PW;
        return brVar.M && !brVar.G() && ((Boolean) f60.dc.S(this.PX.Q().CF.F(), new d92.bt(this))).booleanValue();
    }

    public final boolean VQ() {
        long j = this.PX.Q().CF.F().B2().JX;
        k8 k8Var = this.BJ0;
        return k8Var.C || j > k8Var.B;
    }

    public final c70.m2 VR() {
        return this.PX.Q().CK;
    }

    public final k26.g VS() {
        return this.NH.B;
    }

    public final boolean VT() {
        e92.br brVar = this.PW;
        if (!brVar.H()) {
            return false;
        }
        p51.p pVar = pd.B;
        return (brVar.J() || pd.V(this) || this.PV.B()) ? false : true;
    }

    public final boolean VV() {
        return !this.KL.F(this.CK.F) && ((Boolean) this.N4.invoke()).booleanValue();
    }

    public final Map VW() {
        return ((Boolean) this.B91.getValue()).booleanValue() ? (Map) this.Z9.getValue() : (Map) this.Z8.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    public final e52.dw VX() {
        boolean zC;
        e89.qd qdVar;
        e92.f8 f8Var = this.PZ;
        if (f8Var.C().M1 != 1) {
            zC = false;
        } else {
            d37.h1 h1Var = this.KX.P;
            b50 b50Var = this.NH;
            k26.g gVar = b50Var.B;
            if (gVar == null) {
                o80.k.X();
                return null;
            }
            if (gVar instanceof k26.c) {
                if (b50Var.L() == null) {
                    zC = h1Var.C();
                } else if (!h1Var.D() || (qdVar = this.XB.BN) == null) {
                    zC = false;
                } else {
                    boolean zLZ = qdVar.LZ();
                    zC = true;
                    if (!zLZ) {
                        zC = false;
                    }
                }
            } else if ((gVar instanceof k26.f) && ((k26.f) gVar).B.ordinal() == 0) {
                zC = h1Var.C();
            } else {
                zC = false;
            }
        }
        if (zC) {
            return e52.dw.CH;
        }
        return d2.fn.X(f8Var.C().M1) != 0 ? e52.dw.CG : e52.dw.CF;
    }

    public final String VZ() {
        String str;
        f88.k3 k3Var;
        List list;
        e92.f8 f8Var = this.PZ;
        f88.f1 f1VarM = f8Var.D().M();
        if (f1VarM == null || (str = f1VarM.T) == null || (k3Var = (f88.k3) fq.H(f8Var.D().BL().B, str)) == null) {
            return null;
        }
        j4.x xVar = this.S9;
        xVar.getClass();
        i5.c cVar = j4.z.G(xVar).D;
        if (k3Var.G) {
            Set set = c84.g4.B;
            if (c84.g4.B(k3Var.C())) {
                return null;
            }
        }
        if (((d03) this.V5.getValue()) != null || dv3.F(cVar) != null) {
            return null;
        }
        k32.d5 d5Var = new k32.d5(k3Var.B);
        String str2 = d5Var.B;
        d07 d07VarM = d08.M(cVar);
        d03 d03Var = d07VarM instanceof d03 ? (d03) d07VarM : null;
        if (d03Var == null || (list = d03Var.B4) == null || !d54.ss.B3(str2, list)) {
            d5Var = null;
        }
        if (d5Var != null) {
            return d5Var.B;
        }
        return null;
    }

    public final boolean W0() {
        if (WR()) {
            return true;
        }
        e92.dl dlVar = this.Q2;
        if (dlVar.C()) {
            return (this.PW.G() || dlVar.L()) ? false : true;
        }
        return true;
    }

    public final List W1() {
        return this.SL.isEmpty() ? p52.b9.CF : (List) this.ST.getValue();
    }

    public final String W2() {
        String strT = f60.dc.T(this.PX.Q().CF.F(), f88.dz.CP);
        if (strT == null || !this.KG.B() || !PW() || this.PZ.C().M0 != 2 || QD() || this.QF.D()) {
            return null;
        }
        return strT;
    }

    public final i9.d W4(e89.dc dcVar) {
        e89.df dfVar = this.B24;
        if (dfVar != null) {
            return new i9.d(238207852, new d72.n3(dfVar, dcVar, (byte) 19), true);
        }
        return null;
    }

    public final i9.d W5(e89.dc dcVar, h9.m mVar) {
        e89.df dfVar = this.B24;
        h9.bf bfVar = (h9.bf) mVar;
        if (dfVar == null) {
            bfVar.CD(1505216389);
            bfVar.Z(false);
            return null;
        }
        bfVar.CD(741292028);
        i9.d dVarG = ((f41.bf) dfVar).G(dcVar, bfVar);
        bfVar.Z(false);
        return dVarG;
    }

    public final String W6(String str) {
        Object next;
        Object next2;
        boolean zEquals;
        List listJ = this.B90.C.J();
        Iterator it = listJ.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!p70.q.H(((e89.g7) next).JR(), str));
        e89.g7 g7Var = (e89.g7) next;
        if (g7Var == null) {
            Iterator it2 = listJ.iterator();
            do {
                next2 = null;
                if (!it2.hasNext()) {
                    break;
                }
                next2 = it2.next();
                String strB38 = ((e89.g7) next2).B38();
                zEquals = false;
                if (strB38 != null) {
                    zEquals = strB38.equals(str);
                }
            } while (!zEquals);
            g7Var = (e89.g7) next2;
        }
        String strJR = g7Var != null ? g7Var.JR() : null;
        k32.d5 d5Var = strJR != null ? new k32.d5(strJR) : null;
        if (d5Var != null) {
            return d5Var.B;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    public final boolean W7(boolean z) {
        boolean zEquals;
        e32.k0 k0VarRZ;
        b50 b50Var = this.NH;
        if (b50Var.B6 != null || RZ().SN() != null || !this.PW.C() || !pd.BD(this) || (b50Var.BW == e32.rs.CF && this.LS.Q())) {
            return false;
        }
        String strH = this.QG.H();
        String str = b50Var.C;
        if (strH == null) {
            zEquals = true;
            if (str != null) {
                zEquals = false;
            }
        } else if (str != null) {
            zEquals = strH.equals(str);
        } else {
            zEquals = false;
        }
        if (zEquals && !this.PV.B()) {
            if (z) {
                k0VarRZ = RZ();
                if (k0VarRZ.RN().X()) {
                }
            } else {
                String strC = this.BD8.C();
                if (!(strC != null ? k32.bs.C(strC, "disabled") : false)) {
                    k0VarRZ = RZ();
                    if (k0VarRZ.RN().X() && !k0VarRZ.XQ() && !k0VarRZ.XH() && !k0VarRZ.WN() && !RZ().XD() && !RZ().Z5() && this.Q4.K() == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void W8(g66.d dVar, p69.b bVar, p69.b bVar2) {
        jc jcVar = new jc(bVar, this, (byte) 0);
        if (((Boolean) jcVar.invoke()).booleanValue()) {
            this.KP.B(dVar, new d89.c1(jcVar, bVar2, (byte) 21));
        }
    }

    public final boolean W9(c84.cd cdVar) {
        if (cdVar != c84.cd.CL) {
            return cdVar == c84.cd.CN && b0.c.BZ(this.KX.B);
        }
        return true;
    }

    public final p69.b WB() {
        return (p69.b) this.NX.getValue();
    }

    public final boolean WC() {
        p51.p pVar = pd.B;
        return this.Q0.R() || this.PZ.H() || pz.H(this) || P0(true, true) != null;
    }

    public final boolean WD() {
        boolean z = false;
        if ((this.NH.B instanceof k26.c) && X4() && this.PJ.isEmpty() && !p70.q.H(this.PX.Q().CF.F().F8(), Boolean.TRUE)) {
            z = true;
        }
        p51.p pVar = pd.B;
        boolean z8 = false;
        if (!this.Q0.R() && !((Boolean) this.N6.CF.getValue()).booleanValue() && !ms.F(this) && this.BG5.CB.N() == 0 && !this.WQ.C() && !SZ() && Q2() && ((c92.b5) ((g10.d) ((c26.t) this.WW.S).CN).getValue()) == null) {
            z8 = true;
        }
        return z && z8;
    }

    public final boolean WF() {
        if (pd.BG(this)) {
            return false;
        }
        f88.f1 f1VarM = this.PX.Q().CF.F().M();
        return f1VarM != null ? f1VarM.B ^ true : this.NH.D;
    }

    public final boolean WG() {
        return ((Boolean) this.S2.getValue()).booleanValue();
    }

    public final boolean WH() {
        return this.M0.B.G();
    }

    public final boolean WJ() {
        return ((Boolean) this.T5.getValue()).booleanValue();
    }

    public final boolean WK() {
        k26.g gVar = this.NH.B;
        k26.f fVar = gVar instanceof k26.f ? (k26.f) gVar : null;
        return (fVar != null ? fVar.B : null) == k26.bk.CG || this.CG != null;
    }

    public final boolean WL(String str) {
        e92.f8 f8Var = this.PZ;
        f88.k3 k3Var = (f88.k3) fq.H(f8Var.D().BL().B, str);
        if (k3Var != null) {
            if (W9(k3Var.P)) {
                return true;
            }
            if (k3Var.T != null && (k3Var.M || b0.c.BZ(this.KX.B))) {
                return true;
            }
        }
        return f60.gz.B2(f8Var.D(), str);
    }

    public final boolean WM() {
        return ((Boolean) this.P4.getValue()).booleanValue() && this.P6.C();
    }

    public final boolean WN() {
        boolean zH;
        f60.g1 g1VarD = bq0.D(this.PX.Q().CF.F());
        e92.hh hhVarTJ = TJ();
        if (hhVarTJ != null) {
            zH = false;
            if (hhVarTJ.B38() == f88.kx.CG) {
                zH = true;
            }
        } else {
            zH = p70.q.H(g1VarD != null ? g1VarD.CF : null, new f88.l3(f88.kx.CG));
        }
        if (zH) {
            return g1VarD == null || !g1VarD.CN;
        }
        return false;
    }

    public final boolean WP() {
        Boolean boolWV = WV();
        if (boolWV != null) {
            return !boolWV.booleanValue();
        }
        return (SJ() || f60.gz.K(this.PX.Q().CF.F())) ? false : true;
    }

    public final boolean WQ() {
        if (XC()) {
            return this.NH.D || p70.q.H(this.PX.Q().CF.F().F8(), Boolean.FALSE);
        }
        return false;
    }

    public final boolean WR() {
        return ((Boolean) this.B42.getValue()).booleanValue();
    }

    public final boolean WS() {
        bd1 bd1Var = this.B54;
        if (bd1Var.L() == null && ((f88.hq) bd1Var.BL.getValue()) == null) {
            cx6 cx6VarP0 = P0(true, true);
            cx3 cx3Var = cx6VarP0 instanceof cx3 ? (cx3) cx6VarP0 : null;
            if ((cx3Var != null ? cx3Var.B : null) == null) {
                cv cvVar = this.B57;
                if (cvVar.D() == null) {
                    e73.b1 b1VarF = cvVar.F();
                    int iN = d79.c6.N(b1VarF);
                    boolean zB38 = false;
                    if (iN != -1) {
                        zB38 = true;
                        if (iN != 0 && iN != 1) {
                            zB38 = ((e73.x) b1VarF).B38();
                        }
                    }
                    if (!zB38) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final boolean WT() {
        e92.dl dlVar = this.Q2;
        f60.fk fkVarF = dlVar.F();
        if (fkVarF == null) {
            f60.fq fqVarH = dlVar.H();
            fkVarF = null;
            if (fqVarH != null) {
                fkVarF = fqVarH.JX;
            }
        }
        if (fkVarF == null) {
            return false;
        }
        int iOrdinal = fkVarF.ordinal();
        return iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3;
    }

    public final Boolean WV() {
        return B32(X9());
    }

    public final boolean WW() {
        k26.g gVar = this.NH.B;
        if (!(gVar instanceof k26.c) || this.M9.D(gVar) || SJ()) {
            return false;
        }
        f60.db dbVarF = this.PX.Q().CF.F();
        return !p70.q.H(dbVarF.BW(), Boolean.TRUE) && p70.q.H(dbVarF.F8(), Boolean.FALSE);
    }

    public final boolean WX() {
        k26.g gVar = this.NH.B;
        return (gVar instanceof k26.c) && !this.M9.D(gVar) && !SJ() && p70.q.H(this.PX.Q().CF.F().BW(), Boolean.FALSE);
    }

    public final boolean WZ() {
        return pd.BL(this) && !this.PV.B() && X0() && this.QG.H() == null;
    }

    public final boolean X0() {
        return VN() == null && Q6() == null && this.PJ.isEmpty();
    }

    public final boolean X1(c92.b9 b9Var) {
        boolean z;
        e75.t tVar = this.CN;
        synchronized (tVar.N) {
            try {
                Collection collectionValues = tVar.R.values();
                z = false;
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    Iterator it = collectionValues.iterator();
                    while (it.hasNext()) {
                        if (((c92.b7) it.next()) == b9Var) {
                            z = true;
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final boolean X2() {
        if (!this.Q0.P() && ((Boolean) this.T3.getValue()).booleanValue()) {
            j4.x xVar = this.SB;
            xVar.getClass();
            d07 d07VarM = d08.M(j4.z.G(xVar).D);
            d03 d03Var = d07VarM instanceof d03 ? (d03) d07VarM : null;
            e92.f8 f8Var = this.PZ;
            if ((d03Var == null || d03Var.Q || f8Var.D().CJ() == null) && !f8Var.J()) {
                e92.j6 j6Var = this.T4;
                if (e92.j6.P(j6Var, false, j6Var.H, 3) == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean X3() {
        f60.cc ccVarC4 = this.PX.Q().CF.C4();
        return ccVarC4 != null && ccVarC4.H();
    }

    public final boolean X4() {
        return !RN() && X5();
    }

    public final boolean X5() {
        return ((Boolean) this.B31.getValue()).booleanValue();
    }

    public final boolean X6() {
        e32.pp ppVarVB;
        return ((Boolean) RZ().LQ.getValue()).booleanValue() || ((ppVarVB = RZ().VB()) != null && ((ppVarVB.C() instanceof e32.pl) ^ true)) || this.Q4.Q() || this.Q0.L() || f60.dc.K(this.PZ.D());
    }

    public final boolean X7() {
        f88.f1 f1VarM;
        e92.b6 b6VarQZ = QZ();
        if ((b6VarQZ != null ? b6VarQZ.D() : null) != null) {
            return false;
        }
        c09.b6 b6Var = this.PX;
        if (b6Var.Q().CF.F().C4() || (f1VarM = b6Var.Q().CF.F().M()) == null) {
            return false;
        }
        f88.m3 m3Var = f1VarM.B2;
        return (m3Var.Z() == null || m3Var.BB() == f88.vv.CF || !(m3Var.G() instanceof f88.d0)) ? false : true;
    }

    public final boolean X8() {
        f88.f1 f1VarM;
        f88.m3 m3Var;
        if ((this.NH.B instanceof k26.c) && !VK() && ((f1VarM = this.PX.Q().CF.F().M()) == null || (m3Var = f1VarM.B2) == null || !m3Var.BJ())) {
            c84.m mVarBS = this.K8.V.BS(this.RP);
            if ((mVarBS != null ? mVarBS.T : null) == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    public final boolean X9() {
        c84.m mVarBS;
        if ((this.NH.B instanceof k26.c) && !VK()) {
            f88.f1 f1VarM = this.PX.Q().CF.F().M();
            if (f1VarM == null) {
                mVarBS = this.K8.V.BS(this.RP);
                return mVarBS != null ? false : false;
            }
            f88.m3 m3Var = f1VarM.B2;
            if (!m3Var.BJ() || m3Var.BG()) {
                mVarBS = this.K8.V.BS(this.RP);
                if (mVarBS != null || !c84.g.B(mVarBS)) {
                }
            }
        }
        return true;
    }

    public final Boolean XB() {
        if (this.PV.B()) {
            return Boolean.TRUE;
        }
        f88.f1 f1VarM = this.PX.Q().CF.F().M();
        if (f1VarM != null) {
            return Boolean.valueOf(f1VarM.B);
        }
        return null;
    }

    public final boolean XC() {
        b50 b50Var = this.NH;
        k26.g gVar = b50Var.B;
        if (!(gVar instanceof k26.c) || this.M9.D(gVar) || this.PV.B()) {
            return false;
        }
        f60.db dbVarF = this.PX.Q().CF.F();
        if (SJ() && ((WV() != null || !b50Var.D) && (!b50Var.D || TZ() || p70.q.H(dbVarF.BP(), Boolean.TRUE)))) {
            return false;
        }
        Boolean boolBW = dbVarF.BW();
        Boolean bool = Boolean.TRUE;
        return (p70.q.H(boolBW, bool) || p70.q.H(dbVarF.F8(), bool)) ? false : true;
    }

    public final boolean XD() {
        if (!XG()) {
            return false;
        }
        if (this.PZ.D().J() == f60.dd.CG) {
            bd1 bd1Var = this.B54;
            k32.cj cjVar = (k32.cj) bd1Var.BG.getValue();
            if ((cjVar != null ? cjVar.B : null) == null && ((List) bd1Var.B5.getValue()).isEmpty()) {
                return false;
            }
        }
        return !this.B79.V();
    }

    public final boolean XF() {
        return Q7() == null && !QD() && !this.QF.D() && B29(false);
    }

    public final boolean XG() {
        this.B53.B.N();
        return ((Boolean) this.ZC.getValue()).booleanValue();
    }

    public final boolean XH() {
        return ((Boolean) this.VT.getValue()).booleanValue();
    }

    public final List XJ() {
        j4.x xVar = this.SB;
        xVar.getClass();
        d07 d07VarM = d08.M(j4.z.G(xVar).D);
        d03 d03Var = d07VarM instanceof d03 ? (d03) d07VarM : null;
        List list = d03Var != null ? d03Var.J : null;
        return list == null ? p52.b9.CF : list;
    }

    public final void XL(p69.j jVar) {
        p90.b9.BF(this.CF, null, 0, new c62.b9(jVar, null, (byte) 10), 3);
    }

    public final Object XM(l1 l1Var) {
        p51.j.F(l1Var.CG);
        boolean z = l1Var.CJ;
        h9.cj cjVar = this.PG;
        p51.b2 b2Var = p51.b2.B;
        if (!z) {
            if (((String) cjVar.getValue()) == null) {
                return b2Var;
            }
            d54.d1 d1VarF = g10.b.F(new jf(this, (byte) 1));
            d89.mj mjVar = new d89.mj((byte) 11);
            l1Var.CJ = true;
            Object objB7 = p93.v.B7(d1VarF, mjVar, l1Var);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        cjVar.setValue(null);
        return b2Var;
    }

    public final Integer XN(String str) {
        int i;
        j4.x xVarSC = SC();
        int size = xVarSC.size() - 1;
        i5.c cVar = j4.z.G(xVarSC).D;
        int iJ = j4.z.J(xVarSC);
        while (true) {
            i = -1;
            if (!(size >= 0)) {
                break;
            }
            if (j4.z.J(xVarSC) != iJ) {
                f62.bs.M();
                return null;
            }
            j4.z.M(size, cVar.B());
            Object obj = cVar.get(size);
            size--;
            if (p70.q.H(((d07) obj).CK(), str)) {
                i = size + 1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (i < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return Integer.valueOf(numValueOf.intValue() + S6());
        }
        return null;
    }

    public final void XQ(String str) {
        if (this.L4.D().B) {
            String strB2 = k26.h.B2(this.NH.B);
            boolean z = false;
            if (strB2 != null) {
                g21.k kVar = this.KX.B;
                g39.w.C.getClass();
                boolean zN = g21.p.N(kVar, g39.w.K());
                g39.b7 b7Var = this.L5;
                if (zN) {
                    z = !b7Var.D(strB2);
                } else if (b7Var.C(strB2) || (!b7Var.D(strB2) && ((Map) b7Var.B.Q.getValue()).isEmpty())) {
                    z = true;
                }
            }
            if (z) {
                this.B97 = str;
            } else {
                g39.g gVar = this.LN;
                p90.b9.BD(gVar.B, gVar.C.C(), 4, new e77.t(gVar, str, null, (byte) 26));
            }
        }
    }

    public final Object XR(kh khVar) {
        String strD;
        String str;
        p51.j.F(khVar.CH);
        byte b = khVar.CK;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        byte b44 = 0;
        if (b == 0) {
            strD = this.PW.D();
            if (strD != null && (str = this.B94) != null) {
                d54.d1 d1VarF = g10.b.F(new jd(this, str, b44));
                d89.mj mjVar = new d89.mj((byte) 12);
                khVar.CG = strD;
                khVar.CK = (byte) 1;
                if (p93.v.B7(d1VarF, mjVar, khVar) != bVar) {
                }
                return bVar;
            }
            return b2Var;
        }
        strD = khVar.CG;
        if (b != 1) {
            return b2Var;
        }
        if (this.B94 != null) {
            this.B94 = null;
            khVar.CG = null;
            khVar.CK = (byte) 2;
            e81.f7 f7Var = this.K8;
            Object objC6 = p90.b9.BF(f7Var.X, null, 0, new d58.v((Object) f7Var, (Object) strD, (byte) 9), 3).C6(khVar);
            if (objC6 != bVar) {
                objC6 = b2Var;
            }
            if (objC6 == bVar) {
                return bVar;
            }
        }
        return b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    public final boolean XS(d89.lq lqVar) {
        boolean zB39 = lqVar.B39();
        h32.f fVar = this.KT;
        if (zB39 && (fVar.C.C(d01.c.CLAUDE_AI_PRODUCT_FEEDBACK) != c78.ch.AVAILABLE || !fVar.D())) {
            return false;
        }
        boolean z = true;
        if (!lqVar.M) {
            boolean zX5 = X5();
            String str = this.RP;
            e59.h hVar = this.LS;
            if (!zX5 || SJ() || hVar.R(str)) {
                e92.br brVar = this.PW;
                if (brVar.C() && !brVar.M && !QW() && d54.ss.B4(str, (Set) hVar.R.get()) && !hVar.R(str) && !p70.q.H(WV(), Boolean.TRUE)) {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        return fVar.D() && !z;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ce  */
    public final boolean XT(c30 c30Var) {
        boolean zEquals;
        if (this.K0.B() - c30Var.B() >= p80.j.P(n2.D) || !p70.q.H(RZ().TX().toString(), c30Var.D()) || !RZ().R3().equals(c30Var.C())) {
            return false;
        }
        List listTG = RZ().TG();
        if (listTG == null || !listTG.isEmpty()) {
            Iterator it = listTG.iterator();
            while (it.hasNext()) {
                if (((e32.bn) it.next()).B38() instanceof e38.bj) {
                    return false;
                }
            }
        }
        e32.k0 k0VarRZ = RZ();
        if (k0VarRZ.TG().size() > k0VarRZ.RN().B7(k0VarRZ.S0().C) || RZ().XD() || RZ().RJ.N() > 0 || RZ().XQ() || RZ().XM() || this.PV.B() != c30Var.F()) {
            return false;
        }
        String strC = this.Z1.C();
        e92.b6 b6VarQZ = QZ();
        String strD = b6VarQZ != null ? b6VarQZ.D() : null;
        if (strC == null) {
            zEquals = true;
            if (strD != null) {
                zEquals = false;
            }
        } else if (strD != null) {
            zEquals = strC.equals(strD);
        } else {
            zEquals = false;
        }
        return zEquals;
    }

    public final void XV() {
        long jD = this.K0.D();
        long j = ((long) cz.BT(this).F) * 1000;
        long j30 = jD - this.B52;
        if ((0 > j30 || j30 >= j) && !cz.DT(this, new g59.m("refreshOnResume"))) {
            f60.db dbVarD = this.PZ.D();
            if (p70.q.H(q33.k.B7(dbVarD), f60.ft.CH)) {
                return;
            }
            if (this.PW.F() || W3(dbVarD.CP()) || !dbVarD.BL().C().isEmpty()) {
                this.B52 = jD;
                this.PX.Q().Z(f60.fn.CH);
            }
        }
    }

    public final c30 XW(Long l) {
        return new c30(RZ().TX().toString(), RZ().R3(), l != null ? l.longValue() : this.K0.B(), this.PV.B());
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000b  */
    public final void XX(String str) {
        boolean z;
        e98.bt btVarF;
        j20.bl blVar = this.N9;
        if (blVar != null) {
            z = blVar.B() ? false : true;
        }
        this.B82.T(str, z);
        boolean zTS = TS();
        e98.x xVar = this.S5;
        if (!zTS) {
            if (xVar != null) {
                xVar.P(new f91.ch(str));
            }
        } else {
            if (xVar == null || (btVarF = xVar.F()) == null) {
                return;
            }
            ((e98.r) btVarF).C.N.CS(false);
        }
    }

    public final List XZ() {
        Object next;
        e98.x xVar = this.S5;
        if (xVar != null) {
            return xVar.G();
        }
        e6.s sVarZ = SF().Z();
        List listB8 = d75.B8(sVarZ.M());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB8) {
            if (((e6.n) obj).getOffset() < k67.bc_.G(sVarZ)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            e6.n nVar = (e6.n) obj2;
            ListIterator listIterator = SC().listIterator();
            do {
                j4.b6 b6Var = (j4.b6) listIterator;
                next = null;
                if (!b6Var.hasNext()) {
                    break;
                }
                next = b6Var.next();
            } while (!d75.BN((d07) next).equals(nVar.getKey()));
            d07 d07Var = (d07) next;
            String strCK = d07Var != null ? d07Var.CK() : null;
            k32.d5 d5Var = null;
            if (strCK != null) {
                d5Var = new k32.d5(strCK);
            }
            arrayList2.add(d5Var);
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0077  */
    public final e92.v Z1() {
        d68.q qVar;
        b50 b50Var = this.NH;
        k26.g gVar = b50Var.B;
        k26.g gVar2 = (k26.h.B1(gVar) != null || ((gVar instanceof k26.c) && p70.q.H(this.XP.J, k26.r.INSTANCE))) ? gVar : null;
        j4.b1 b1Var = this.M7.P;
        int i = 1;
        Class cls = null;
        d93.b6 b6Var = new d93.b6(0, this, cls, "", "2454e51da3c6", i, (byte) 10);
        int i24 = 1;
        kr krVar = new kr(i24, this, cls, "", "dafaecfec664", i, (byte) 5);
        kr krVar2 = new kr(i24, this, cls, "", "f542f62775af", i, (byte) 6);
        kr krVar3 = new kr(i24, this, cls, "", "b4d4ed71146b", i, (byte) 7);
        k kVar = b50Var.B9;
        if (kVar != null && (kVar instanceof h)) {
            d68.q qVar2 = new d68.q(((h) kVar).getText(), null);
            if (b50Var.D) {
                qVar = null;
            } else {
                qVar = qVar2;
            }
        } else {
            qVar = null;
        }
        Long l = b50Var.BG;
        byte b = 9;
        return new e92.v(gVar2, this.MB, b1Var, new hx(this, b), new hx(this, (byte) 15), b6Var, new hx(this, (byte) 16), new hx(this, (byte) 17), new hx(this, (byte) 18), new hx(this, (byte) 19), krVar, new kc(this, (byte) 8), krVar2, new hx(this, (byte) 20), new kc(this, b), krVar3, new hx(this, (byte) 21), qVar, l != null ? l.longValue() : this.NK, new hx(this, (byte) 23), new hw(this, (byte) 29), new hx(this, (byte) 0), new d93.b6(0, this.K0, null, "", "7470168de58f", 0, (byte) 11), new hx(this, (byte) 2), new hx(this, (byte) 3), new hj(this, (byte) 19), new hx(this, (byte) 4), new hx(this, (byte) 5), new hx(this, (byte) 6), new hx(this, (byte) 7), new kl(this, (byte) 10), new hx(this, (byte) 8), new hx(this, (byte) 10), new hx(this, (byte) 12), new b70.b6(2, this, null, "", "a52a3cc075b5", 1, (byte) 23), new hx(this, (byte) 13), new hx(this, (byte) 14));
    }

    public final e92.z Z2() {
        g21.k kVar = this.KX.B;
        b64.C.getClass();
        byte b = 0;
        if (!g21.p.N(kVar, b64.W()) || (!(this.NH.B instanceof k26.c) && !F3())) {
            return null;
        }
        int i = F3() ? 3 : 2;
        return new e92.z(new d44.b((Object) this, i, (byte) 5), new j0(this, i, b), new hx(this, (byte) 25), new hx(this, (byte) 26), new d93.b6(b, this, null, "", "3c2122c8bdd2", 0, (byte) 12), new hx(this, (byte) 27), new j1(this, i, b), g62.f.B(this.K0), F3());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final h7 Z3() {
        boolean zC = this.PW.C();
        boolean zH = p70.q.H(this.PV.B, Boolean.TRUE);
        d93.b6 b6Var = new d93.b6(0, this, null, "", "ad5749098e90", 0, (byte) 13);
        byte b = 1;
        kr krVar = new kr(b, this, 0 == true ? 1 : 0, "", "124607272292", 0, (byte) 8);
        byte b44 = 6;
        hv hvVar = new hv(this, b44);
        hv hvVar2 = new hv(this, (byte) 17);
        byte b56 = 12;
        kl klVar = new kl(this, b56);
        hv hvVar3 = new hv(this, (byte) 29);
        hw hwVar = new hw(this, b);
        hw hwVar2 = new hw(this, (byte) 2);
        hw hwVar3 = new hw(this, (byte) 4);
        hw hwVar4 = new hw(this, (byte) 5);
        hw hwVar5 = new hw(this, b44);
        byte b78 = 7;
        hw hwVar6 = new hw(this, b78);
        byte b88 = 8;
        hw hwVar7 = new hw(this, b88);
        hv hvVar4 = new hv(this, b78);
        hv hvVar5 = new hv(this, b88);
        hv hvVar6 = new hv(this, (byte) 9);
        byte b100 = 10;
        hv hvVar7 = new hv(this, b100);
        byte b101 = 11;
        hv hvVar8 = new hv(this, b101);
        hv hvVar9 = new hv(this, b56);
        hk hkVar = new hk(this, b44);
        byte b102 = 15;
        return new h7(this.NH, this.Q3, this.Q2, this.Q0, this.PZ, this.KL, this.L4, zC, this.PP, zH, this.PR, hvVar, hvVar2, klVar, hvVar3, hwVar, hwVar2, hwVar3, hwVar4, hwVar5, hwVar6, hwVar7, hvVar4, hvVar5, hvVar6, hvVar7, hvVar8, hvVar9, hkVar, new hv(this, (byte) 14), new hv(this, b102), b6Var, new hv(this, (byte) 16), new hv(this, (byte) 18), new hv(this, (byte) 19), new hv(this, (byte) 20), new hv(this, (byte) 21), new hv(this, (byte) 22), this.CG, new kc(this, b100), new hv(this, (byte) 24), krVar, new hv(this, (byte) 25), new hv(this, (byte) 26), new hv(this, (byte) 27), new hv(this, (byte) 28), new hj(this, b102), new kc(this, b101), new kc(this, b56), new hw(this, (byte) 0));
    }

    public final l2 Z4() {
        return new l2(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e92.bj Z5() {
        Object[] objArr = 0;
        d93.b6 b6Var = new d93.b6(0, this, null, "", "5d04fe2797aa", 0, (byte) 14);
        g21.k kVar = this.KK;
        e92.lv lvVar = new e92.lv(kVar);
        b50 b50Var = this.NH;
        boolean z = b50Var.BW == e32.rs.CG;
        boolean z8 = b50Var.B6 != null;
        dd ddVar = dd.C;
        ddVar.getClass();
        byte b = 0;
        c63.d dVar = new c63.d(kVar, dd.J(), objArr == true ? 1 : 0);
        ddVar.getClass();
        c63.d dVar2 = new c63.d(kVar, dd.L(), "android-voice-mode-tip-after-dictation");
        byte b44 = 25;
        byte b56 = 26;
        byte b78 = 27;
        byte b88 = 28;
        return new e92.bj(this.Q3, this.LF, this.CF, this.KH, new j9(this, b44), new j9(this, b56), new j9(this, b78), new j9(this, b88), new j9(this, (byte) 29), new jb(this, b), new jb(this, (byte) 1), new j8(this, b44), new j8(this, b56), new j8(this, b78), new j8(this, b88), new j9(this, b), new j9(this, (byte) 1), b6Var, lvVar, this.N7, new j9(this, (byte) 2), new j9(this, (byte) 3), new j9(this, (byte) 4), new j9(this, (byte) 5), z, z8, this.N5, this.N6, new j9(this, (byte) 7), new j9(this, (byte) 8), new j9(this, (byte) 9), new j9(this, (byte) 11), new j9(this, (byte) 12), new j9(this, (byte) 13), new j9(this, (byte) 14), new j9(this, (byte) 15), new j9(this, (byte) 16), F3() ? new b04.f((Object) this.CF, (Object) new j8(this, (byte) 24), (Object) new j9(this, (byte) 6), (Object) new j9(this, (byte) 18)) : null, dVar, this.NB, new j9(this, (byte) 17), new j9(this, (byte) 19), new j9(this, (byte) 20), dVar2, this.NC, new j9(this, (byte) 22), new j9(this, (byte) 23), new j9(this, (byte) 24));
    }

    public final e56.p Z6(e56.q qVar) {
        d48.ct ctVar = new d48.ct(3, this, null, "", "2c07ea0ba764", 0, (byte) 4);
        c09.b6 b6Var = this.NH.C2;
        f88.n7 n7Var = b6Var != null ? (f88.n7) b6Var.CN : null;
        hw hwVar = new hw(this, (byte) 11);
        byte b = 15;
        kl klVar = new kl(this, b);
        byte b44 = 16;
        kl klVar2 = new kl(this, b44);
        hw hwVar2 = new hw(this, (byte) 12);
        byte b56 = 14;
        hw hwVar3 = new hw(this, b56);
        hw hwVar4 = new hw(this, b);
        l3 l3Var = new l3(this, null);
        l4 l4Var = new l4(this, (byte) 0);
        byte b78 = 13;
        kc kcVar = new kc(this, b78);
        return new e56.p(this.Q3, hwVar, klVar, klVar2, hwVar2, hwVar4, l3Var, l4Var, ctVar, qVar.B, qVar.D, this.CF, qVar.F, qVar.G, hwVar3, new kn(this, (byte) 2), kcVar, new hw(this, b44), new hj(this, b44), new kl(this, b78), new kl(this, b56), new hw(this, (byte) 17), new hw(this, (byte) 18), new hw(this, (byte) 19), n7Var);
    }

    public final e64.w Z7(e64.f fVar) {
        jb jbVar = new jb(this, (byte) 3);
        byte b = 8;
        jb jbVar2 = new jb(this, b);
        jb jbVar3 = new jb(this, (byte) 9);
        jb jbVar4 = new jb(this, (byte) 10);
        jb jbVar5 = new jb(this, (byte) 12);
        jb jbVar6 = new jb(this, (byte) 13);
        jb jbVar7 = new jb(this, (byte) 14);
        byte b44 = 17;
        kl klVar = new kl(this, b44);
        jb jbVar8 = new jb(this, (byte) 15);
        jb jbVar9 = new jb(this, (byte) 16);
        jb jbVar10 = new jb(this, b44);
        hk hkVar = new hk(this, b);
        byte b56 = 6;
        return new e64.w(fVar, this.Q3, this.CF, this.QT, jbVar, jbVar2, jbVar3, jbVar4, jbVar5, jbVar6, jbVar7, klVar, jbVar8, jbVar9, jbVar10, hkVar, new jb(this, (byte) 4), new j6(this, b56), new jb(this, (byte) 5), new jb(this, b56), new jb(this, (byte) 7));
    }

    public final e92.cc Z8() {
        Object lVar;
        Object lVar2;
        kl klVar = new kl(this, (byte) 18);
        hw hwVar = new hw(this, (byte) 9);
        e92.f8 f8Var = this.PZ;
        boolean z = f8Var.F().L0;
        boolean z8 = f8Var.F().KM;
        f60.b4 b4VarF = f8Var.F();
        boolean z10 = false;
        if (b4VarF.KN && b4VarF.KP) {
            z10 = true;
        }
        boolean z11 = f8Var.F().LX;
        boolean z12 = f8Var.F().LS;
        b70.b6 b6Var = new b70.b6(2, this.WK, null, "", "450f37ee9ca7", 0, (byte) 24);
        kr krVar = new kr(1, this, null, "", "1acee758ee02", 0, (byte) 9);
        pl plVar = this.PF;
        plVar.getClass();
        try {
            lVar = (List) plVar.W("placeLeftOn");
        } catch (Throwable th) {
            lVar = new p51.l(th);
        }
        Throwable thB = p51.m.B(lVar);
        g59.z zVar = g59.z.CG;
        if (thB != null) {
            g59.b1 b1Var = g59.b1.B;
            g59.b1.P(zVar, "A saved place left on didn't decode", new g59.b2[0], p52.v.T("ChatScreenDataStateKeeper", "placeLeftOn"), thB, 32);
        }
        if (lVar instanceof p51.l) {
            lVar = null;
        }
        List<pj> list = (List) lVar;
        byte b = 10;
        ArrayList arrayList = null;
        if (list != null) {
            arrayList = new ArrayList(p52.b3.B5(list, 10));
            for (pj pjVar : list) {
                arrayList.add(new k67.c9(pjVar.B, pjVar.C));
            }
        }
        boolean z13 = this.CJ;
        if (!z13) {
            arrayList = null;
        }
        hw hwVar2 = new hw(this, b);
        try {
            lVar2 = (pk) plVar.W("bottomSpacerLeft");
        } catch (Throwable th2) {
            lVar2 = new p51.l(th2);
        }
        Throwable thB2 = p51.m.B(lVar2);
        if (thB2 != null) {
            g59.b1 b1Var2 = g59.b1.B;
            g59.b1.P(zVar, "A saved bottom spacer didn't decode", new g59.b2[0], p52.v.T("ChatScreenDataStateKeeper", "bottomSpacerLeft"), thB2, 32);
        }
        if (lVar2 instanceof p51.l) {
            lVar2 = null;
        }
        pk pkVar = (pk) lVar2;
        f3 f3Var = pkVar != null ? new f3(pkVar.B, o6.p.D(pkVar.C + 0.0f, pkVar.D + 0.0f), pkVar.F + 0.0f) : null;
        if (!z13) {
            f3Var = null;
        }
        return new e92.cc(this.Q3, this.CF, this.NH, this.S9, klVar, hwVar, z, z8, z10, z11, z12, this.Q0, b6Var, this.PW, krVar, this.KX, arrayList, hwVar2, f3Var);
    }

    public final e92.jt Z9() {
        byte b = 0;
        byte b44 = 2;
        byte b56 = 1;
        return new e92.jt(this.Q3, this.KL, this.CF, this.KW, this.KD, this.M9, new hx(this, (byte) 29), new j2(this, (byte) 6), new j2(this, (byte) 7), new j2(this, (byte) 8), new j2(this, (byte) 10), new j2(this, (byte) 11), new d54.j(1, this.W6, "494d1f6d9d60", b, b44), new j2(this, (byte) 12), new j2(this, (byte) 13), new j2(this, (byte) 14), new j2(this, (byte) 15), new j2(this, b), new j2(this, b56), new j2(this, b44), new j2(this, (byte) 3), new j2(this, (byte) 4), new l4(this, b56), new j2(this, (byte) 5));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Multi-variable type inference failed */
    public final e92.gn ZB() {
        cs5 cs5Var = this.CG;
        byte b = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        if (cs5Var == null) {
            return null;
        }
        String str = (String) this.PF.W("createdSession");
        if (str == null) {
            str = null;
        } else {
            if (str.length() <= 0) {
                str = null;
            }
            if (str == null) {
                str = null;
            }
        }
        if (str == null) {
            k32.f5 f5Var = (k32.f5) cs5Var.L.invoke();
            str = null;
            if (f5Var != null) {
                str = f5Var.B;
            }
        }
        byte b44 = 1;
        return new e92.gn(cs5Var, str, this.CF, this.KH, new hw(this, (byte) 20), new hw(this, (byte) 21), new hw(this, (byte) 23), new hw(this, (byte) 24), new d44.h7(this, (byte) 2), new hw(this, (byte) 25), new ld(this, b), new l5(this, objArr6 == true ? 1 : 0, b44), new hj(this, (byte) 17), new hj(this, (byte) 18), new l5(this, objArr5 == true ? 1 : 0, objArr4 == true ? 1 : 0), new l6(this, objArr3 == true ? 1 : 0), new dl(this.MM, (byte) 11), new d65.p((Object) this, (p58.f) (objArr2 == true ? 1 : 0), b44), new hw(this, (byte) 26), new hw(this, (byte) 27), new d69.fn(this, (byte) 2), new l6(this, b44), new l9(this, objArr == true ? 1 : 0), new hw(this, (byte) 28), new l9(this, b44), new lc(this, null), new d48.bw((byte) 6));
    }

    public final pl ZC(l58.n nVar) {
        b50 b50Var = this.NH;
        byte b = 19;
        byte b44 = 20;
        return new pl(b50Var.C(), b50Var.CG, nVar, new j7(this, (byte) 29), new kl(this, (byte) 21), new j8(this, (byte) 11), new j8(this, (byte) 12), new kl(this, (byte) 22), new j8(this, (byte) 13), new j8(this, (byte) 14), new j8(this, (byte) 15), new j8(this, (byte) 16), new j8(this, b), new kl(this, b), new kl(this, b44), new j8(this, b44), new j8(this, (byte) 21), new j8(this, (byte) 0), new j8(this, (byte) 1), new j8(this, (byte) 2), new j8(this, (byte) 3), new j8(this, (byte) 4), new j8(this, (byte) 5), new j8(this, (byte) 7), new j8(this, (byte) 8), new j8(this, (byte) 9), new j8(this, (byte) 10));
    }

    public final bd1 ZD() {
        return new bd1(this.Q3, this.CF, this.KL, this.K2, this.L3, new j2(this, (byte) 16), this.LH, this.LM, this.QT, new j2(this, (byte) 17), new hk(this, (byte) 7), new kr(1, this.XS, null, "", "e8112010beda", 0, (byte) 10), new j2(this, (byte) 18), new j2(this, (byte) 20), new j2(this, (byte) 21), new j2(this, (byte) 22), new j2(this, (byte) 23), new j2(this, (byte) 24), new d93.b6(0, this.B53, null, "", "7e8e93eee1d7", 0, (byte) 15), new kc(this, (byte) 14), this.N2, this.MX, new kl(this, (byte) 23));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e92.kx ZF() {
        kr krVar = new kr(1, this, null, "", "54a34a04b828", 0, (byte) 11);
        kr krVar2 = new kr(1, this, 0 == true ? 1 : 0, "", "13097bf5fa6a", 0, (byte) 12);
        byte b = 24;
        b04.f fVar = new b04.f((Object) this.M2, (Object) new kl(this, b), (Object) new j2(this, (byte) 25), (p69.b) new j3(this, (byte) 2));
        kr krVar3 = new kr(1, this.T4, 0 == true ? 1 : 0, "", "e90783646761", 0, (byte) 13);
        e89.dl dlVar = this.B22;
        byte b44 = 20;
        d71.kg kgVar = dlVar != null ? new d71.kg(dlVar, (byte) 20) : null;
        kc kcVar = new kc(this, (byte) 26);
        kc kcVar2 = new kc(this, (byte) 27);
        kc kcVar3 = new kc(this, (byte) 15);
        j3 j3Var = new j3(this, (byte) 3);
        j3 j3Var2 = new j3(this, (byte) 4);
        j3 j3Var3 = new j3(this, (byte) 5);
        j3 j3Var4 = new j3(this, (byte) 7);
        hj hjVar = new hj(this, b);
        j3 j3Var5 = new j3(this, (byte) 8);
        kc kcVar4 = new kc(this, (byte) 16);
        j3 j3Var6 = new j3(this, (byte) 9);
        j3 j3Var7 = new j3(this, (byte) 10);
        hj hjVar2 = new hj(this, b44);
        hj hjVar3 = new hj(this, (byte) 21);
        kc kcVar5 = new kc(this, (byte) 17);
        j2 j2Var = new j2(this, (byte) 26);
        hj hjVar4 = new hj(this, (byte) 22);
        kc kcVar6 = new kc(this, (byte) 18);
        byte b56 = 0;
        lh lhVar = new lh(this, b56);
        kc kcVar7 = new kc(this, (byte) 19);
        kn knVar = new kn(this, (byte) 3);
        kc kcVar8 = new kc(this, b44);
        byte b78 = 23;
        return new e92.kx(krVar, kcVar, kcVar2, krVar2, kcVar3, j3Var, j3Var2, j3Var3, j3Var4, hjVar, fVar, j3Var5, kcVar4, j3Var6, j3Var7, hjVar2, hjVar3, krVar3, kcVar5, j2Var, hjVar4, kcVar6, lhVar, kcVar7, knVar, kcVar8, new kc(this, (byte) 21), new kc(this, (byte) 22), kgVar, new kc(this, b78), new kc(this, b), new j2(this, (byte) 28), new j2(this, (byte) 29), new j3(this, b56), new kc(this, (byte) 25), new hj(this, b78), new j3(this, (byte) 1));
    }

    public final e98.x ZG() {
        j4 j4Var = new j4(this, (byte) 0);
        String str = (String) this.PF.W("transcriptPlace");
        if (!this.CJ) {
            str = null;
        }
        return new e98.x(this.ND, j4Var, this.CF, str, this.PZ, new h9(this, (byte) 8), g62.f.B(this.K0), new h9(this, (byte) 9), new h9(this, (byte) 10), new h9(this, (byte) 11), new d92.c5(this, (byte) 17), new h9(this, (byte) 12), new h9(this, (byte) 13), new l6(this, (byte) 2), new d38.dk(this, (byte) 7), new d92.c5(this, (byte) 16), new d71.kg(this, (byte) 21), new d54.b49(this, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e92.l4 ZH() {
        kr krVar = new kr(1, this, null, "", "1175a241bd69", 0, (byte) 15);
        j7 j7Var = new j7(this, (byte) 6);
        j7 j7Var2 = new j7(this, (byte) 17);
        j7 j7Var3 = new j7(this, (byte) 20);
        j7 j7Var4 = new j7(this, (byte) 21);
        j7 j7Var5 = new j7(this, (byte) 22);
        kr krVar2 = new kr(1, this, 0 == true ? 1 : 0, "", "7140c24de140", 0, (byte) 17);
        j7 j7Var6 = new j7(this, (byte) 23);
        j7 j7Var7 = new j7(this, (byte) 24);
        j7 j7Var8 = new j7(this, (byte) 26);
        j7 j7Var9 = new j7(this, (byte) 27);
        byte b = 28;
        j7 j7Var10 = new j7(this, b);
        j7 j7Var11 = new j7(this, (byte) 7);
        kr krVar3 = new kr(1, this, 0 == true ? 1 : 0, "", "ab58d61622e0", 0, (byte) 14);
        j7 j7Var12 = new j7(this, (byte) 8);
        j7 j7Var13 = new j7(this, (byte) 9);
        j7 j7Var14 = new j7(this, (byte) 10);
        kc kcVar = new kc(this, b);
        kl klVar = new kl(this, (byte) 25);
        kr krVar4 = new kr(1, this.QD, null, "", "72bbf832008e", 0, (byte) 16);
        j7 j7Var15 = new j7(this, (byte) 11);
        j7 j7Var16 = new j7(this, (byte) 12);
        c70.sm smVarBL = b97.BL(this.NH.B);
        j7 j7Var17 = new j7(this, (byte) 13);
        j7 j7Var18 = new j7(this, (byte) 14);
        j7 j7Var19 = new j7(this, (byte) 15);
        j7 j7Var20 = new j7(this, (byte) 16);
        d93.b6 b6Var = new d93.b6(0, this, 0 == true ? 1 : 0, "", "b7ebb3bf51aa", 1, (byte) 16);
        j7 j7Var21 = new j7(this, (byte) 18);
        Object[] objArr = 0 == true ? 1 : 0;
        return new e92.l4(this.KL, krVar, this.QT, this.T0, j7Var, this.T4, j7Var2, j7Var3, j7Var4, j7Var5, krVar2, j7Var6, j7Var7, j7Var8, j7Var9, j7Var10, j7Var11, krVar3, j7Var12, j7Var13, j7Var14, kcVar, klVar, krVar4, j7Var15, j7Var16, smVarBL, j7Var17, j7Var18, j7Var19, j7Var20, b6Var, j7Var21, new d93.b6(objArr, this, null, "", "8cf42c9c2f5c", 0, (byte) 17), new j7(this, (byte) 19));
    }

    public final bg6 ZJ(br6 br6Var) {
        b50 b50Var = this.NH;
        k26.s sVar = b50Var.BT;
        bg5 bg5Var = new bg5(this.KK, this.L8, this.KX.C);
        boolean zF3 = F3();
        c70.sm smVarBK = b97.BK(b50Var.B);
        d94.c3 c3Var = new d94.c3(this.KX, s0.class, "artifactWebViewBuild", "getArtifactWebViewBuild()Lcom/anthropic/claude/chat/ArtifactWebViewBuild;", 0, (byte) 5);
        byte b = 26;
        kl klVar = new kl(this, b);
        j3 j3Var = new j3(this, (byte) 24);
        j3 j3Var2 = new j3(this, (byte) 25);
        j3 j3Var3 = new j3(this, b);
        byte b44 = 27;
        kl klVar2 = new kl(this, b44);
        j3 j3Var4 = new j3(this, b44);
        j3 j3Var5 = new j3(this, (byte) 28);
        j3 j3Var6 = new j3(this, (byte) 29);
        j5 j5Var = new j5(this, (byte) 1);
        j5 j5Var2 = new j5(this, (byte) 2);
        kr krVar = new kr(1, this.W1, null, "", "a9916ec1cc50", 0, (byte) 18);
        j5 j5Var3 = new j5(this, (byte) 3);
        d93.b6 b6Var = new d93.b6(0, br6Var, null, "", "35e6f2b87ccf", 0, (byte) 18);
        int i = n2.F;
        return new bg6(this.Q3, sVar, this.R6, this.QT, bg5Var, zF3, smVarBK, c3Var, klVar, j3Var, j3Var2, j3Var3, klVar2, j3Var4, j3Var5, j3Var6, j5Var, j5Var2, krVar, j5Var3, b6Var, new ll((Object) this.K8, (Object) this.L0, this.RP, (byte) 1));
    }

    public final bh9 ZK(bg9 bg9Var) {
        byte b = 1;
        byte b44 = 0;
        boolean z = this.CG != null;
        int i = 0;
        kr krVar = new kr(1, this, null, "", "39f7efe65332", i, (byte) 20);
        c09.b6 b6Var = this.PX;
        dm9 dm9Var = b6Var.Q().CJ;
        ct4 ct4VarQ = b6Var.Q();
        b50 b50Var = this.NH;
        k26.g gVar = b50Var.B;
        k26.g gVar2 = b50Var.B;
        d54.vp vpVar = new d54.vp((Object) ct4VarQ, (Object) gVar, (Object) this.K8, (byte) 13);
        d54.bf2 bf2Var = new d54.bf2(b6Var.Q(), (byte) 24);
        k32.bp bpVar = new k32.bp(this.RP);
        ll llVar = new ll(this.M7, bpVar.B, b6Var.Q(), b44);
        int i24 = 1;
        Class cls = null;
        kr krVar2 = new kr(i24, this, cls, "", "e3a9eba0c075", i, (byte) 21);
        int i39 = 1;
        kr krVar3 = new kr(i24, this, cls, "", "eaf91b823fdd", i39, (byte) 22);
        kr krVar4 = new kr(i24, this, cls, "", "048bac205893", i39, (byte) 23);
        int i100 = 0;
        d93.b6 b6Var2 = new d93.b6(i100, this, cls, "", "451be469c145", i39, (byte) 20);
        int i101 = 0;
        d93.b6 b6Var3 = new d93.b6(i100, this, cls, "", "edc5a67dfe8f", i101, (byte) 21);
        d93.b6 b6Var4 = new d93.b6(i100, this, cls, "", "8ebb18692c57", i101, (byte) 19);
        d48.ct ctVar = new d48.ct(3, this, cls, "", "4d0bb04107b7", i101, (byte) 5);
        dg7 dg7VarD = this.MK.D(b97.BK(gVar2));
        if (!b50Var.BS) {
            dg7VarD = null;
        }
        dg7 dg7Var = dg7VarD;
        d39.j jVarF = this.MJ.F(b97.BK(gVar2));
        kr krVar5 = new kr(1, this, null, "", "41d859fef571", 0, (byte) 19);
        byte b56 = 28;
        kl klVar = new kl(this, b56);
        j5 j5Var = new j5(this, (byte) 21);
        j5 j5Var2 = new j5(this, b56);
        byte b78 = 29;
        kl klVar2 = new kl(this, b78);
        j5 j5Var3 = new j5(this, b78);
        j7 j7Var = new j7(this, b44);
        byte b88 = 4;
        return new bh9(this.CF, this.KH, this.M3, this.KL, bg9Var, this.KG, this.KJ, this.QD, this.K1, this.QT, this.RP, klVar, z, j5Var, krVar, j5Var2, klVar2, dm9Var, vpVar, bf2Var, llVar, j5Var3, krVar2, j7Var, new j7(this, b), krVar3, krVar4, b6Var2, new j7(this, (byte) 2), new j7(this, (byte) 3), new j7(this, b88), new j5(this, b88), new lj(this, (byte) 0), new lj(this, (byte) 1), new j5(this, (byte) 5), new j5(this, (byte) 6), new j5(this, (byte) 7), new j5(this, (byte) 8), new j5(this, (byte) 9), new j5(this, (byte) 11), new hj(this, (byte) 29), b6Var3, new j5(this, (byte) 12), new j5(this, (byte) 13), new j6(this, (byte) 0), new j5(this, (byte) 14), new j6(this, (byte) 1), b6Var4, new j5(this, (byte) 15), new j5(this, (byte) 16), ctVar, new j6(this, (byte) 2), new j6(this, (byte) 3), new j5(this, (byte) 18), new j5(this, (byte) 19), new j5(this, (byte) 20), dg7Var, jVarF, krVar5, new j5(this, (byte) 22), new j5(this, (byte) 23), new j5(this, (byte) 24), new j5(this, (byte) 25), new j5(this, (byte) 27));
    }

    public final f88.td ZL(String str) {
        f88.k3 k3Var = (f88.k3) fq.H(this.PZ.D().BL().B, str);
        if (k3Var != null) {
            return b0.c.B8(k3Var);
        }
        return null;
    }

    public final void ZM() {
        Object value;
        Object obj;
        if (WF()) {
            this.NR.C4();
        }
        e92.lh lhVar = this.NP;
        if (((Boolean) lhVar.D.invoke()).booleanValue()) {
            return;
        }
        lhVar.M = ((Number) lhVar.B.invoke()).longValue();
        p93.d1 d1Var = lhVar.L;
        do {
            value = d1Var.getValue();
            obj = (e92.l8) value;
            if (obj == null) {
                obj = e92.l6.CH;
            }
        } while (!d1Var.P(value, obj));
        if (lhVar.M >= lhVar.Q) {
            lhVar.C();
        }
    }

    public final void ZN(boolean z) {
        boolean z8 = false;
        if (z && p90.b9.BC(this.CF)) {
            z8 = true;
        }
        e59.c.C(this.LS.X, new k32.bp(this.RP), this, z8);
    }

    public final void ZP() {
        RZ().B01();
        e59.c.C(this.LS.Z, new k32.bp(this.RP), this, false);
        this.NT.setValue(Boolean.FALSE);
    }

    public final void ZQ(int i) {
        c68.m.H(this.KL, new c70.d7(Boolean.valueOf(this.PV.B()), i, this.NS.G() ? 3 : 0));
        Boolean boolValueOf = Boolean.valueOf(i == 2);
        h9.cj cjVar = this.P3;
        cjVar.setValue(boolValueOf);
        if (!((Boolean) cjVar.getValue()).booleanValue() || X6() || VR() != c70.m2.HUB || this.PW.H) {
            return;
        }
        ZM();
    }

    public final void ZR(String str, Boolean bool, c70.bt btVar, long j) {
        g21.k kVar = this.KX.B;
        b64.C.getClass();
        if (g21.p.N(kVar, b64.K())) {
            if (this.RJ.contains(new p51.k(k32.c2.B(str), btVar))) {
                return;
            }
            String strK = i13.t.K(str);
            k26.g gVar = this.NH.B;
            c09.b6 b6Var = this.PX;
            d71.rk rkVar = new d71.rk(this, str, btVar, new c70.bs(strK, btVar, j, bool, b97.B7(gVar, b6Var.Q().CF.F(), b6Var.Q().CF.C()), (byte) 0), (byte) 12);
            W8(g66.d.CF, new h9(this, (byte) 17), rkVar);
        }
    }

    public final void ZS() {
        Boolean bool = Boolean.TRUE;
        this.T5.setValue(bool);
        if (this.P6.C()) {
            RZ().PZ.setValue(bool);
        }
    }

    public final void ZT(String str, boolean z) {
        if (g65.m.X(str, "https", true) || g65.m.X(str, "http", true)) {
            k16.s sVar = k16.s.LINK_PREVIEW;
            s0 s0Var = this.KX;
            if (sVar.B(s0Var.B) || !s0Var.B().isEmpty()) {
                B39(new c70.dv(this.Q3.M(), (byte) 2));
                if (z) {
                    B39(new c70.sz((byte) 5));
                }
            }
        }
    }

    public final void ZV(h64.l lVar) {
        this.QR.G(new r3(lVar));
    }

    public final void ZW() {
        e98.x xVar = this.S5;
        if (xVar != null) {
            xVar.P(new f91.cm(false, false, false));
        } else {
            this.B82.Z(d69.CF);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0190  */
    /* JADX WARN: Code duplicated, block: B:103:0x0193  */
    /* JADX WARN: Code duplicated, block: B:85:0x0161  */
    /* JADX WARN: Code duplicated, block: B:87:0x016a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x016c  */
    /* JADX WARN: Code duplicated, block: B:90:0x016f  */
    public final void ZX(f89.s sVar, cm4 cm4Var) {
        e65.c0 c0Var;
        int iNextIndex;
        boolean zB;
        k7 k7Var;
        List list;
        List<d05> list2 = sVar.F;
        List list3 = sVar.C;
        j92.j jVar = sVar.H;
        if (jVar == null) {
            c0Var = null;
            break;
        }
        Iterator itS = c68.p.S(list3);
        do {
            ListIterator listIterator = ((p52.bm) itS).CG;
            if (!listIterator.hasPrevious()) {
                c0Var = null;
                break;
            }
            d07 d07Var = (d07) listIterator.previous();
            d03 d03Var = d07Var instanceof d03 ? (d03) d07Var : null;
            e65.c5 c5Var = null;
            if (d03Var != null && (list = d03Var.J) != null) {
                c5Var = (e65.c5) p52.b2.CF(list);
            }
            c0Var = c5Var instanceof e65.c0 ? (e65.c0) c5Var : null;
            if (c0Var == null || c0Var.CJ) {
                c0Var = null;
            }
        } while (c0Var == null);
        j92.k kVar = this.Q0.H().X;
        p24.b0 b0Var = c0Var != null ? c0Var.CG : null;
        p52.s sVar2 = kVar.F;
        kVar.D = jVar;
        if (jVar != null) {
            sVar2.addLast(new p51.k(b0Var, jVar));
        }
        if (sVar2.CH > 4) {
            sVar2.removeFirst();
        }
        IdentityHashMap identityHashMap = this.WZ;
        IdentityHashMap identityHashMap2 = new IdentityHashMap(list3.size() + list2.size());
        e65.ck ckVarC = this.KX.F.C();
        f89.w wVar = sVar.B;
        String str = wVar.C;
        f89.z zVar = sVar.D;
        String str2 = zVar != null ? zVar.B : null;
        boolean zBB = q33.k.BB(wVar.L);
        Object objCF = p52.b2.CF(list3);
        d03 d03Var2 = objCF instanceof d03 ? (d03) objCF : null;
        dn8 dn8Var = new dn8(str, str2, d03Var2 != null ? d03Var2.B : null, zBB);
        ArrayList arrayList = new ArrayList(p52.b3.B5(list2, 10));
        for (d05 d05Var : list2) {
            k7 k7Var2 = (k7) identityHashMap.get(d05Var);
            d07 d07VarB = k7Var2 != null ? k7Var2.B() : null;
            d05 d05VarB = d07VarB instanceof d05 ? (d05) d07VarB : null;
            if (d05VarB == null) {
                d05VarB = cl1.B(d05Var);
            }
            identityHashMap2.put(d05Var, new k7(d05VarB));
            arrayList.add(d05VarB);
        }
        ListIterator listIterator2 = list3.listIterator(list3.size());
        while (true) {
            iNextIndex = -1;
            if (!listIterator2.hasPrevious()) {
                break;
            }
            d07 d07Var2 = (d07) listIterator2.previous();
            if ((d07Var2 instanceof d05) && !((d05) d07Var2).F.C()) {
                iNextIndex = listIterator2.nextIndex();
                break;
            }
        }
        if (!cm4Var.equals(this.X0)) {
            this.X0 = cm4Var;
        }
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(list3, 10));
        Iterator it = list3.iterator();
        int i = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            d78 d78Var = this.X1;
            if (!zHasNext) {
                this.WZ = identityHashMap2;
                if (!list3.isEmpty()) {
                    d78Var.J = true;
                }
                B22(sVar, arrayList2, arrayList);
                return;
            }
            Object next = it.next();
            int i24 = i + 1;
            if (i < 0) {
                p52.v.B3();
                throw null;
            }
            d07 d07Var3 = (d07) next;
            k7 k7Var3 = (k7) identityHashMap.get(d07Var3);
            d07 d07VarB2 = k7Var3 != null ? k7Var3.B() : null;
            if (d07VarB2 != null) {
                d03 d03Var3 = d07VarB2 instanceof d03 ? (d03) d07VarB2 : null;
                if (d03Var3 != null && d03Var3.B8) {
                    zB = d78Var.B(d07Var3, dn8Var, false);
                    d07VarB2 = (d03) d07VarB2;
                    if (d07VarB2 == null) {
                        d07VarB2 = cl1.C(d07Var3, ckVarC, zB);
                    } else {
                        if (!zB) {
                            d07VarB2 = null;
                        }
                        if (d07VarB2 == null) {
                            d07VarB2 = cl1.C(d07Var3, ckVarC, zB);
                        }
                    }
                }
            } else {
                zB = d78Var.B(d07Var3, dn8Var, false);
                d07VarB2 = (d03) d07VarB2;
                if (d07VarB2 == null) {
                    d07VarB2 = cl1.C(d07Var3, ckVarC, zB);
                } else {
                    if (!zB) {
                        d07VarB2 = null;
                    }
                    if (d07VarB2 == null) {
                        d07VarB2 = cl1.C(d07Var3, ckVarC, zB);
                    }
                }
            }
            boolean z = i < iNextIndex;
            if (k7Var3 == null) {
                k7Var = new k7(d07VarB2, this.X0, z, k7Var3);
            } else {
                if (k7Var3.B() == d07VarB2 && k7Var3.D() == this.X0) {
                    k7Var = k7Var3;
                    if (k7Var3.F() != z) {
                        k7Var = null;
                    }
                } else {
                    k7Var = null;
                }
                if (k7Var == null) {
                    k7Var = new k7(d07VarB2, this.X0, z, k7Var3);
                }
            }
            identityHashMap2.put(d07Var3, k7Var);
            arrayList2.add(k7Var.C());
            i = i24;
        }
    }

    public final void ZZ(boolean z) {
        boolean zB0 = ((c63.d) this.PX.CG).B0();
        h9.cj cjVar = this.TB;
        boolean z8 = false;
        if (zB0 && VR() != c70.m2.UNSPECIFIED && (((Boolean) cjVar.getValue()).booleanValue() || z)) {
            z8 = true;
        }
        cjVar.setValue(Boolean.valueOf(z8));
    }

    @Override // g06.t, l55.c
    public final void onDestroy() {
        nv nvVar = this.MQ;
        try {
            B30();
        } finally {
            nvVar.invoke();
        }
    }
}
