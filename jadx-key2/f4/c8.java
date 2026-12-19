package f4;

import android.content.res.Resources;
import android.os.Trace;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import d37.f8;
import d5.dl;
import d54.bj5;
import e0.ds;
import e32.dn;
import e4.f7;
import e92.dr;
import e92.lx;
import f04.fh;
import f04.fx;
import f15.kf;
import f36.bj2;
import f36.tq;
import f36.xz;
import f36.z0;
import f84.dm;
import f92.fc;
import h9.dq;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import m4.dt;

/* JADX INFO: loaded from: classes.dex */
public abstract class c8 {
    public static final c7 B = new c7();
    public static final l8.b C = new l8.b(1022);

    /* JADX WARN: Code duplicated, block: B:97:0x011a  */
    public static final void B(final n4.l lVar, final j6.w wVar, final n4.bs bsVar, final p69.g gVar, final int i, final boolean z, final int i24, final int i39, final Map map, final cp cpVar, h9.m mVar, final int i100, final int i101, final int i102) {
        int i103;
        boolean z8;
        g7.l lVar2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1343466571);
        int i104 = i100;
        if ((i100 & 6) == 0) {
            i104 = (bfVar.L(lVar) ? 4 : 2) | i100;
        }
        int i105 = i102 & 2;
        if (i105 != 0) {
            i104 |= 48;
        } else if ((i100 & 48) == 0) {
            i104 |= bfVar.L(wVar) ? 32 : 16;
        }
        if ((i100 & 384) == 0) {
            i104 |= bfVar.L(bsVar) ? 256 : 128;
        }
        int i106 = i102 & 8;
        if (i106 != 0) {
            i104 |= 3072;
        } else if ((i100 & 3072) == 0) {
            i104 |= bfVar.N(gVar) ? 2048 : 1024;
        }
        int i107 = i102 & 16;
        if (i107 != 0) {
            i104 |= 24576;
        } else if ((i100 & 24576) == 0) {
            i104 |= bfVar.J(i) ? 16384 : 8192;
        }
        int i108 = i102 & 32;
        if (i108 != 0) {
            i104 |= 196608;
        } else if ((196608 & i100) == 0) {
            i104 |= bfVar.M(z) ? 131072 : 65536;
        }
        int i109 = i102 & 64;
        if (i109 != 0) {
            i104 |= 1572864;
        } else if ((1572864 & i100) == 0) {
            i104 |= bfVar.J(i24) ? 1048576 : 524288;
        }
        int i110 = i102 & 128;
        if (i110 != 0) {
            i104 |= 12582912;
        } else if ((i100 & 12582912) == 0) {
            i104 |= bfVar.J(i39) ? 8388608 : 4194304;
        }
        int i111 = i102 & 256;
        int i112 = 100663296;
        if (i111 != 0) {
            i104 |= i112;
        } else if ((i100 & 100663296) == 0) {
            i112 = 33554432;
            if ((i100 & 134217728) == 0 ? bfVar.L(map) : bfVar.N(map)) {
                i112 = 67108864;
            }
            i104 |= i112;
        }
        int i113 = 805306368 | i104;
        int i114 = i102 & 1024;
        if (i114 != 0) {
            i103 = i101 | 6;
        } else {
            i103 = i101;
            if ((i101 & 6) == 0) {
                i103 = i101 | ((i101 & 8) == 0 ? bfVar.L(cpVar) : bfVar.N(cpVar) ? 4 : 2);
            }
        }
        if ((306783379 & i113) == 306783378) {
            z8 = (i103 & 3) != 2;
        }
        if (bfVar.C1(z8, i113 & 1)) {
            if (i105 != 0) {
                wVar = j6.s.CF;
            }
            if (i106 != 0) {
                gVar = null;
            }
            if (i107 != 0) {
                i = 1;
            }
            if (i108 != 0) {
                z = true;
            }
            if (i109 != 0) {
                i24 = Integer.MAX_VALUE;
            }
            if (i110 != 0) {
                i39 = 1;
            }
            if (i111 != 0) {
                map = p52.bb.CF;
            }
            if (i114 != 0) {
                cpVar = null;
            }
            B1(i39, i24);
            g8.c1 c1Var = (g8.c1) bfVar.Q(g8.c3.B);
            h9.bs bsVar2 = h9.l.B;
            if (c1Var != null) {
                bfVar.CD(1588272647);
                long j = ((g8.cv) bfVar.Q(g8.cw.B)).C;
                Object[] objArr = {c1Var};
                j3.n nVar = new j3.n(new xz(c1Var, (byte) 3), new bj2((byte) 6));
                boolean zN = bfVar.N(c1Var);
                Object objBV = bfVar.BV();
                if (zN || objBV == bsVar2) {
                    objBV = new z(c1Var, (byte) 1);
                    bfVar.CQ(objBV);
                }
                long jLongValue = ((Number) j3.b.G(objArr, nVar, (p69.b) objBV, bfVar, 0)).longValue();
                boolean zK = bfVar.K(j) | bfVar.K(jLongValue) | bfVar.L(c1Var);
                Object objBV2 = bfVar.BV();
                if (zK || objBV2 == bsVar2) {
                    objBV2 = new g7.l(jLongValue, c1Var, j);
                    bfVar.CQ(objBV2);
                }
                lVar2 = (g7.l) objBV2;
                bfVar.Z(false);
            } else {
                bfVar.CD(1588900273);
                bfVar.Z(false);
                lVar2 = null;
            }
            p51.k kVar = c.B;
            boolean zJ = lVar.J("androidx.compose.foundation.text.inlineContent", lVar.CG.length());
            boolean zH = lVar.H(0, lVar.CG.length());
            n8.n nVar2 = (n8.n) bfVar.Q(m4.cm.K);
            o1.c cVar = (o1.c) bfVar.Q(m4.cm.P);
            if (zJ || zH) {
                bfVar.CD(1590336906);
                boolean z10 = (i113 & 14) == 4;
                Object objBV3 = bfVar.BV();
                if (z10 || objBV3 == bsVar2) {
                    objBV3 = h9.j.BH(lVar);
                    bfVar.CQ(objBV3);
                }
                h9.c6 c6Var = (h9.c6) objBV3;
                n4.l lVar3 = (n4.l) c6Var.getValue();
                boolean zL = bfVar.L(c6Var);
                Object objBV4 = bfVar.BV();
                if (zL || objBV4 == bsVar2) {
                    objBV4 = new e32.dc(c6Var, (byte) 13);
                    bfVar.CQ(objBV4);
                }
                int i115 = i113 << 6;
                P(wVar, lVar3, gVar, zJ, map, bsVar, i, z, i24, i39, nVar2, cVar, lVar2, (p69.g) objBV4, cpVar, bfVar, ((i113 >> 3) & 910) | ((i113 >> 12) & 57344) | ((i113 << 9) & 458752) | (3670016 & i115) | (29360128 & i115) | (234881024 & i115) | (i115 & 1879048192), ((i113 >> 18) & 7168) | 512 | ((i103 << 15) & 458752));
                bfVar.Z(false);
            } else {
                bfVar.CD(1589195765);
                boolean z11 = z;
                b8.B(lVar, bsVar, nVar2, cVar, null, z11, bfVar);
                j6.w wVarB0 = B0(wVar, lVar, bsVar, gVar, i, z11, i24, i39, nVar2, cVar, null, null, lVar2, null, null, cpVar);
                int iHashCode = Long.hashCode(bfVar.BV);
                j6.w wVarD = j6.b.D(bfVar, wVarB0);
                i9.j jVarS = bfVar.S();
                m3.h.JN.getClass();
                bfVar.CJ();
                if (bfVar.BT) {
                    bfVar.R(m3.b9.L4);
                } else {
                    bfVar.CT();
                }
                h9.j.BW(bfVar, bx.B, m3.g.G);
                h9.j.BW(bfVar, jVarS, m3.g.F);
                h9.j.BR(bfVar);
                h9.j.BW(bfVar, wVarD, m3.g.D);
                h9.j.BW(bfVar, Integer.valueOf(iHashCode), m3.g.H);
                bfVar.Z(true);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: f4.b4
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i100 | 1);
                    int iC3 = h9.j.C2(i101);
                    c8.B(lVar, wVar, bsVar, gVar, i, z, i24, i39, map, cpVar, (h9.m) obj, iC2, iC3, i102);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final j6.w B0(j6.w wVar, n4.l lVar, n4.bs bsVar, p69.g gVar, int i, boolean z, int i24, int i39, n8.n nVar, o1.c cVar, List list, p69.g gVar2, g7.l lVar2, k3.b4 b4Var, p69.g gVar3, cp cpVar) {
        if (lVar2 == null) {
            return wVar.TS(j6.s.CF).TS(new g7.t(lVar, bsVar, nVar, cVar, gVar, i, z, i24, i39, list, gVar2, b4Var, cpVar, gVar3));
        }
        return wVar.TS(lVar2.J).TS(new g7.h(lVar, bsVar, nVar, cVar, gVar, i, z, i24, i39, list, gVar2, lVar2, b4Var, cpVar));
    }

    public static final void B1(int i, int i24) {
        boolean z = false;
        if (i > 0 && i24 > 0) {
            z = true;
        }
        if (!z) {
            e3.c.B("both minLines " + i + " and maxLines " + i24 + " must be greater than zero");
        }
        if (i <= i24) {
            return;
        }
        e3.c.B("minLines " + i + " must be less than or equal to maxLines " + i24);
    }

    public static final void C(final String str, final j6.w wVar, final n4.bs bsVar, final p69.g gVar, final int i, final boolean z, final int i24, final int i39, final k3.b4 b4Var, final cp cpVar, h9.m mVar, final int i100, final int i101) {
        g7.l lVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1040751001);
        int i102 = i100;
        if ((i100 & 6) == 0) {
            i102 = (bfVar.L(str) ? 4 : 2) | i100;
        }
        int i103 = i101 & 2;
        if (i103 != 0) {
            i102 |= 48;
        } else if ((i100 & 48) == 0) {
            i102 |= bfVar.L(wVar) ? 32 : 16;
        }
        int i104 = i101 & 4;
        if (i104 != 0) {
            i102 |= 384;
        } else if ((i100 & 384) == 0) {
            i102 |= bfVar.L(bsVar) ? 256 : 128;
        }
        int i105 = i101 & 8;
        if (i105 != 0) {
            i102 |= 3072;
        } else if ((i100 & 3072) == 0) {
            i102 |= bfVar.N(gVar) ? 2048 : 1024;
        }
        int i106 = i101 & 16;
        if (i106 != 0) {
            i102 |= 24576;
        } else if ((i100 & 24576) == 0) {
            i102 |= bfVar.J(i) ? 16384 : 8192;
        }
        int i107 = i101 & 32;
        if (i107 != 0) {
            i102 |= 196608;
        } else if ((196608 & i100) == 0) {
            i102 |= bfVar.M(z) ? 131072 : 65536;
        }
        int i108 = i101 & 64;
        if (i108 != 0) {
            i102 |= 1572864;
        } else if ((1572864 & i100) == 0) {
            i102 |= bfVar.J(i24) ? 1048576 : 524288;
        }
        int i109 = i101 & 128;
        if (i109 != 0) {
            i102 |= 12582912;
        } else if ((i100 & 12582912) == 0) {
            i102 |= bfVar.J(i39) ? 8388608 : 4194304;
        }
        int i110 = i101 & 256;
        int i111 = 100663296;
        if (i110 != 0) {
            i102 |= i111;
        } else if ((i100 & 100663296) == 0) {
            i111 = 33554432;
            if ((i100 & 134217728) == 0 ? bfVar.L(b4Var) : bfVar.N(b4Var)) {
                i111 = 67108864;
            }
            i102 |= i111;
        }
        int i112 = i101 & 512;
        int i113 = 805306368;
        if (i112 != 0) {
            i102 |= i113;
        } else if ((i100 & 805306368) == 0) {
            i113 = 268435456;
            if ((i100 & 1073741824) == 0 ? bfVar.L(cpVar) : bfVar.N(cpVar)) {
                i113 = 536870912;
            }
            i102 |= i113;
        }
        if (bfVar.C1((306783379 & i102) != 306783378, i102 & 1)) {
            if (i103 != 0) {
                wVar = j6.s.CF;
            }
            if (i104 != 0) {
                bsVar = n4.bs.F;
            }
            if (i105 != 0) {
                gVar = null;
            }
            if (i106 != 0) {
                i = 1;
            }
            if (i107 != 0) {
                z = true;
            }
            if (i108 != 0) {
                i24 = Integer.MAX_VALUE;
            }
            if (i109 != 0) {
                i39 = 1;
            }
            if (i110 != 0) {
                b4Var = null;
            }
            if (i112 != 0) {
                cpVar = null;
            }
            B1(i39, i24);
            g8.c1 c1Var = (g8.c1) bfVar.Q(g8.c3.B);
            if (c1Var != null) {
                bfVar.CD(356427477);
                long j = ((g8.cv) bfVar.Q(g8.cw.B)).C;
                Object[] objArr = {c1Var};
                j3.n nVar = new j3.n(new xz(c1Var, (byte) 3), new bj2((byte) 6));
                boolean zN = bfVar.N(c1Var);
                Object objBV = bfVar.BV();
                h9.bs bsVar2 = h9.l.B;
                if (zN || objBV == bsVar2) {
                    objBV = new z(c1Var, (byte) 0);
                    bfVar.CQ(objBV);
                }
                long jLongValue = ((Number) j3.b.G(objArr, nVar, (p69.b) objBV, bfVar, 0)).longValue();
                boolean zK = bfVar.K(j) | bfVar.K(jLongValue) | bfVar.L(c1Var);
                Object objBV2 = bfVar.BV();
                if (zK || objBV2 == bsVar2) {
                    objBV2 = new g7.l(jLongValue, c1Var, j);
                    bfVar.CQ(objBV2);
                }
                lVar = (g7.l) objBV2;
                bfVar.Z(false);
            } else {
                bfVar.CD(357055103);
                bfVar.Z(false);
                lVar = null;
            }
            final n8.n nVar2 = (n8.n) bfVar.Q(m4.cm.K);
            final o1.c cVar = (o1.c) bfVar.Q(m4.cm.P);
            Executor executor = (Executor) bfVar.Q(b8.B);
            if (executor == null || !b8.C(str.length())) {
                bfVar.CD(-2125363537);
                bfVar.Z(false);
            } else {
                bfVar.CD(-2126998198);
                final o6.r rVar = (o6.r) bfVar.Q(m4.cm.N);
                final o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
                try {
                    final n4.bs bsVar3 = bsVar;
                    final boolean z8 = z;
                    executor.execute(new Runnable() { // from class: f4.b6
                        @Override // java.lang.Runnable
                        public final void run() {
                            j4.f fVarB9;
                            n4.bs bsVar4 = bsVar3;
                            o6.r rVar2 = rVar;
                            String str2 = str;
                            o6.d dVar2 = dVar;
                            n8.n nVar3 = nVar2;
                            boolean z10 = z8;
                            o1.c cVar2 = cVar;
                            Trace.beginSection("BackgroundTextMeasurement");
                            try {
                                j4.l lVarK = j4.s.K();
                                j4.f fVar = lVarK instanceof j4.f ? (j4.f) lVarK : null;
                                if (fVar == null || (fVarB9 = fVar.B9(null, null)) == null) {
                                    throw new IllegalStateException("Cannot create a mutable snapshot of a read-only snapshot");
                                }
                                try {
                                    j4.l lVarN = fVarB9.N();
                                    try {
                                        n4.bs bsVarN = n4.bg.N(bsVar4, rVar2);
                                        p52.b9 b9Var = p52.b9.CF;
                                        new n4.c(str2, bsVarN, b9Var, b9Var, nVar3, cVar2, dVar2, z10).F();
                                        AtomicBoolean atomicBoolean = b8.C;
                                        if (!atomicBoolean.get() && atomicBoolean.compareAndSet(false, true)) {
                                            BreakIterator.getLineInstance();
                                        }
                                        j4.l.W(lVarN);
                                        fVarB9.B3().F();
                                        fVarB9.D();
                                        Trace.endSection();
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
                            } catch (Throwable th4) {
                                Trace.endSection();
                                throw th4;
                            }
                        }
                    });
                } catch (RejectedExecutionException unused) {
                }
                bfVar.Z(false);
            }
            k3.b4 b4Var2 = b4Var;
            j6.w wVarTS = (lVar == null && gVar == null && cpVar == null) ? wVar.TS(new g7.z(str, bsVar, nVar2, cVar, i, z, i24, i39, b4Var2)) : B0(wVar, new n4.l(str), bsVar, gVar, i, z, i24, i39, nVar2, cVar, null, null, lVar, b4Var2, null, cpVar);
            int iHashCode = Long.hashCode(bfVar.BV);
            j6.w wVarD = j6.b.D(bfVar, wVarTS);
            i9.j jVarS = bfVar.S();
            m3.h.JN.getClass();
            bfVar.CJ();
            if (bfVar.BT) {
                bfVar.R(m3.b9.L4);
            } else {
                bfVar.CT();
            }
            h9.j.BW(bfVar, bx.B, m3.g.G);
            h9.j.BW(bfVar, jVarS, m3.g.F);
            h9.j.BR(bfVar);
            h9.j.BW(bfVar, wVarD, m3.g.D);
            h9.j.BW(bfVar, Integer.valueOf(iHashCode), m3.g.H);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: f4.b3
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i100 | 1);
                    c8.C(str, wVar, bsVar, gVar, i, z, i24, i39, b4Var, cpVar, (h9.m) obj, iC2, i101);
                    return p51.b2.B;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0146  */
    /* JADX WARN: Code duplicated, block: B:197:0x035a  */
    /* JADX WARN: Code duplicated, block: B:206:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:211:0x03b0  */
    public static final void D(g3.w wVar, j6.w wVar2, final boolean z, final boolean z8, g3.d dVar, final n4.bs bsVar, cd cdVar, g3.f fVar, final g3.s sVar, final p69.j jVar, e2.s sVar2, final k3.x xVar, g3.j jVar2, final g3.n nVar, final dl dlVar, h9.m mVar, int i, int i24) {
        boolean z10;
        e2.s sVar3;
        g8.q qVarC;
        boolean z11;
        boolean z12;
        boolean z13;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(965149429);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.L(wVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.L(wVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.M(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i39 |= bfVar.M(z8) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i39 |= bfVar.L(dVar) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i39 |= bfVar.L(bsVar) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i39 |= bfVar.L(cdVar) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i39 |= bfVar.L(fVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i39 |= bfVar.L(sVar) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i39 |= bfVar.N(jVar) ? 536870912 : 268435456;
        }
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = i24 | (bfVar.L(sVar2) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i100 |= bfVar.L(xVar) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i100 |= bfVar.L(null) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i100 |= bfVar.L(jVar2) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i100 |= (32768 & i24) == 0 ? bfVar.L(nVar) : bfVar.N(nVar) ? 16384 : 8192;
        }
        if ((i24 & 196608) == 0) {
            i100 |= bfVar.L(dlVar) ? 131072 : 65536;
        }
        int i101 = i100 | 1572864;
        if ((306783379 & i39) == 306783378) {
            z10 = (599187 & i101) != 599186;
        }
        if (bfVar.C1(z10, i39 & 1)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            o6.d dVar2 = (o6.d) bfVar.Q(m4.cm.H);
            o6.r rVar = (o6.r) bfVar.Q(m4.cm.N);
            final boolean zH = p70.q.H(sVar, g3.r.C);
            h9.bs bsVar2 = h9.l.B;
            if (sVar2 == null) {
                bfVar.CD(-2038132442);
                Object objBV = bfVar.BV();
                if (objBV == bsVar2) {
                    objBV = d37.b5.D(bfVar);
                }
                sVar3 = (e2.s) objBV;
                bfVar.Z(false);
            } else {
                bfVar.CD(-204294191);
                bfVar.Z(false);
                sVar3 = sVar2;
            }
            ds dsVar = ds.CF;
            ds dsVar2 = dsVar;
            if (zH) {
                dsVar2 = ds.CG;
            }
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar2) {
                objBV2 = p93.v.C(1, 0, 3, 2);
                bfVar.CQ(objBV2);
            }
            p93.cb cbVar = (p93.cb) objBV2;
            boolean z14 = ((i39 & 14) == 4) | ((i101 & 896) == 256) | ((i101 & 7168) == 2048);
            Object objBV3 = bfVar.BV();
            if (z14 || objBV3 == bsVar2) {
                objBV3 = new g4.d1(wVar, dVar, zH ? g4.bw.CG : null, jVar2);
                bfVar.CQ(objBV3);
            }
            final g4.d1 d1Var = (g4.d1) objBV3;
            boolean zL = bfVar.L(d1Var);
            Object objBV4 = bfVar.BV();
            if (zL || objBV4 == bsVar2) {
                objBV4 = new g4.cv();
                bfVar.CQ(objBV4);
            }
            final g4.cv cvVar = (g4.cv) objBV4;
            final cd cdVarC = cdVar.C(dVar != null ? dVar.H() : null);
            Object objBV5 = bfVar.BV();
            if (objBV5 == bsVar2) {
                objBV5 = h9.j.B0(bfVar);
                bfVar.CQ(objBV5);
            }
            p90.b8 b8Var = (p90.b8) objBV5;
            if (d5.t.D) {
                bfVar.CD(-2036249781);
                o1.c cVar = bsVar.B.P;
                if (cVar == null) {
                    bfVar.CD(-204230468);
                    cVar = (o1.c) bfVar.Q(m4.cm.P);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-204231708);
                    bfVar.Z(false);
                }
                qVarC = g8.x.C(g8.b1.CF, cVar, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-2036056527);
                bfVar.Z(false);
                qVarC = null;
            }
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar2) {
                objBV6 = new g0.q();
                bfVar.CQ(objBV6);
            }
            final g0.q qVar = (g0.q) objBV6;
            m4.cg cgVar = (m4.cg) bfVar.Q(m4.cm.F);
            boolean zL2 = bfVar.L(d1Var);
            Object objBV7 = bfVar.BV();
            if (zL2 || objBV7 == bsVar2) {
                objBV7 = new g5.b7(d1Var, cvVar, dVar2, z, z8, qVar, b8Var, qVarC, cgVar);
                bfVar.CQ(objBV7);
            }
            final g5.b7 b7Var = (g5.b7) objBV7;
            l3.b bVar = (l3.b) bfVar.Q(m4.cm.L);
            m4.dl dlVar2 = (m4.dl) bfVar.Q(m4.cm.T);
            boolean zL3 = bfVar.L(b8Var) | bfVar.L(dlVar2);
            Object objBV8 = bfVar.BV();
            if (zL3 || objBV8 == bsVar2) {
                objBV8 = new t(dlVar2, b8Var);
                bfVar.CQ(objBV8);
            }
            t tVar = (t) objBV8;
            boolean zL4 = bfVar.L(d1Var) | ((57344 & i39) == 16384) | bfVar.N(b7Var) | bfVar.N(bVar) | bfVar.N(cgVar) | bfVar.L(tVar) | bfVar.L(dVar2) | ((i39 & 896) == 256) | ((i39 & 7168) == 2048) | ((i101 & 3670016) == 1048576);
            Object objBV9 = bfVar.BV();
            if (zL4 || objBV9 == bsVar2) {
                objBV9 = new e19.ck(d1Var, dVar, b7Var, bVar, cgVar, tVar, dVar2, z, z8);
                bfVar.CQ(objBV9);
            }
            h9.j.R((p69.b) objBV9, bfVar);
            boolean zN = bfVar.N(b7Var);
            Object objBV10 = bfVar.BV();
            if (zN || objBV10 == bsVar2) {
                objBV10 = new dr(b7Var, (byte) 6);
                bfVar.CQ(objBV10);
            }
            h9.j.J(b7Var, (p69.g) objBV10, bfVar);
            int i102 = cdVar.D;
            if (i102 != 7) {
                z11 = i102 != 8;
            }
            final g5.p pVar = (g5.p) b7Var.X.getValue();
            boolean zM = bfVar.M(z11) | bfVar.N(cbVar);
            Object objBV11 = bfVar.BV();
            if (zM || objBV11 == bsVar2) {
                objBV11 = new d38.bc_(z11, (Object) cbVar, (byte) 14);
                bfVar.CQ(objBV11);
            }
            j6.w wVarTS = g2.c.B(wVar2, z, z11, (p69.b) objBV11).TS(new g4.c7(d1Var, cvVar, b7Var, dVar, z, z8, cdVarC, fVar, zH, sVar3, cbVar));
            if (z) {
                z12 = pVar == g5.p.CF;
            }
            if (rVar == o6.r.CG) {
                z13 = dsVar2 == dsVar;
            }
            j6.w wVarQ = e0.t.Q(wVarTS, dlVar, dsVar2, z12, z13, null, sVar3, 160);
            l8.t.B.getClass();
            j6.w wVarB = l8.v.B(wVarQ, l8.v.C, false);
            if (d5.t.C) {
                wVarB = fx.B0(wVarB, b7Var, b8Var);
            }
            m1.c7 c7VarD = e4.z.D(j6.c.CF, true);
            int iHashCode = Long.hashCode(bfVar.BV);
            i9.j jVarS = bfVar.S();
            j6.w wVarD = j6.b.D(bfVar, wVarB);
            m3.h.JN.getClass();
            bfVar.CJ();
            if (bfVar.BT) {
                bfVar.R(m3.b9.L4);
            } else {
                bfVar.CT();
            }
            h9.j.BW(bfVar, c7VarD, m3.g.G);
            h9.j.BW(bfVar, jVarS, m3.g.F);
            h9.j.BW(bfVar, Integer.valueOf(iHashCode), m3.g.H);
            h9.j.BR(bfVar);
            h9.j.BW(bfVar, wVarD, m3.g.D);
            final ds dsVar3 = dsVar2;
            final g8.q qVar2 = qVarC;
            final e2.s sVar4 = sVar3;
            L(b7Var, z, i9.k.G(-673241599, new p69.j() { // from class: f4.m
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    h9.m mVar2 = (h9.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    h9.bf bfVar2 = (h9.bf) mVar2;
                    if (bfVar2.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                        g3.n nVar2 = nVar;
                        g3.n nVar3 = nVar2;
                        if (nVar2 == null) {
                            nVar3 = v.B;
                        }
                        final e2.s sVar5 = sVar4;
                        final g3.s sVar6 = sVar;
                        final n4.bs bsVar3 = bsVar;
                        final g4.cv cvVar2 = cvVar;
                        final boolean z15 = zH;
                        final g5.p pVar2 = pVar;
                        final g4.d1 d1Var2 = d1Var;
                        final g5.b7 b7Var2 = b7Var;
                        final k3.x xVar2 = xVar;
                        final boolean z16 = z;
                        final boolean z17 = z8;
                        final dl dlVar3 = dlVar;
                        final ds dsVar4 = dsVar3;
                        final g0.q qVar3 = qVar;
                        final g8.q qVar4 = qVar2;
                        final p69.j jVar3 = jVar;
                        final cd cdVar2 = cdVarC;
                        nVar3.B(i9.k.G(1969169726, new p69.j() { // from class: f4.n
                            @Override // p69.j
                            public final Object invoke(Object obj3, Object obj4) {
                                h9.m mVar3 = (h9.m) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                h9.bf bfVar3 = (h9.bf) mVar3;
                                if (bfVar3.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                                    e2.s sVar7 = sVar5;
                                    h9.c6 c6VarBN = h47.d.BN(sVar7, bfVar3, 0);
                                    Object objBV12 = bfVar3.BV();
                                    h9.bs bsVar4 = h9.l.B;
                                    if (objBV12 == bsVar4) {
                                        objBV12 = h9.j.BH(Boolean.FALSE);
                                        bfVar3.CQ(objBV12);
                                    }
                                    h9.c6 c6Var = (h9.c6) objBV12;
                                    boolean zL5 = bfVar3.L(sVar7);
                                    Object objBV13 = bfVar3.BV();
                                    if (zL5 || objBV13 == bsVar4) {
                                        objBV13 = new e2.h(sVar7, c6Var, null, (byte) 3);
                                        bfVar3.CQ(objBV13);
                                    }
                                    h9.j.L(bfVar3, sVar7, (p69.j) objBV13);
                                    dt dtVar = (dt) bfVar3.Q(m4.cm.X);
                                    boolean zL6 = bfVar3.L(sVar7) | bfVar3.L(dtVar);
                                    Object objBV14 = bfVar3.BV();
                                    if (zL6 || objBV14 == bsVar4) {
                                        objBV14 = h9.dl.C(new lx(dtVar, c6VarBN, (byte) 14));
                                        bfVar3.CQ(objBV14);
                                    }
                                    dq dqVar = (dq) objBV14;
                                    ((Boolean) c6VarBN.getValue()).getClass();
                                    g3.s sVar8 = sVar6;
                                    int i103 = 1;
                                    int i104 = 1;
                                    if (sVar8 instanceof g3.q) {
                                        g3.q qVar5 = (g3.q) sVar8;
                                        i103 = qVar5.C;
                                        i104 = qVar5.D;
                                    }
                                    c8.B1(i103, i104);
                                    n4.bs bsVar5 = bsVar3;
                                    boolean z18 = z15;
                                    g4.cv cvVar3 = cvVar2;
                                    j6.w wVarF = k0.l.F(new d4(bsVar5, i103, i104, z18, z18, cvVar3));
                                    boolean zBooleanValue = ((Boolean) dqVar.getValue()).booleanValue();
                                    boolean zBooleanValue2 = ((Boolean) c6Var.getValue()).booleanValue();
                                    boolean z19 = pVar2 == g5.p.CG;
                                    boolean z20 = z16;
                                    boolean z21 = z17;
                                    boolean z22 = false;
                                    if (z20 && !z21) {
                                        z22 = true;
                                    }
                                    g4.d1 d1Var3 = d1Var2;
                                    g5.b7 b7Var3 = b7Var2;
                                    j6.w wVarTS2 = wVarF.TS(new g4.c0(zBooleanValue, zBooleanValue2, z19, cvVar3, d1Var3, b7Var3, xVar2, z22, dlVar3, dsVar4, qVar3, qVar4));
                                    m1.c7 c7VarD2 = e4.z.D(j6.c.CF, true);
                                    int iHashCode2 = Long.hashCode(bfVar3.BV);
                                    i9.j jVarS2 = bfVar3.S();
                                    j6.w wVarD2 = j6.b.D(bfVar3, wVarTS2);
                                    m3.h.JN.getClass();
                                    bfVar3.CJ();
                                    if (bfVar3.BT) {
                                        bfVar3.R(m3.b9.L4);
                                    } else {
                                        bfVar3.CT();
                                    }
                                    h9.j.BW(bfVar3, c7VarD2, m3.g.G);
                                    h9.j.BW(bfVar3, jVarS2, m3.g.F);
                                    h9.j.BW(bfVar3, Integer.valueOf(iHashCode2), m3.g.H);
                                    h9.j.BR(bfVar3);
                                    h9.j.BW(bfVar3, wVarD2, m3.g.D);
                                    e4.z.B(new g4.cs(cvVar3, d1Var3, bsVar5, z18, jVar3, cdVar2), bfVar3, 0);
                                    if (z20 && ((Boolean) dqVar.getValue()).booleanValue() && ((Boolean) b7Var3.Q.getValue()).booleanValue()) {
                                        bfVar3.CD(-810643092);
                                        c8.R(b7Var3, bfVar3, 8);
                                        if (z21) {
                                            bfVar3.CD(-810401602);
                                            bfVar3.Z(false);
                                        } else {
                                            bfVar3.CD(-810515961);
                                            c8.Q(b7Var3, bfVar3, 8);
                                            bfVar3.Z(false);
                                        }
                                        bfVar3.Z(false);
                                    } else {
                                        bfVar3.CD(-810379778);
                                        bfVar3.Z(false);
                                    }
                                    bfVar3.Z(true);
                                } else {
                                    bfVar3.C4();
                                }
                                return p51.b2.B;
                            }
                        }, bfVar2), bfVar2, 6);
                    } else {
                        bfVar2.C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, ((i39 >> 3) & 112) | 392);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e32.cw(wVar, wVar2, z, z8, dVar, bsVar, cdVar, fVar, sVar, jVar, sVar2, xVar, jVar2, nVar, dlVar, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x013c  */
    public static final void F(g3.w wVar, j6.w wVar2, boolean z, boolean z8, g3.d dVar, n4.bs bsVar, cd cdVar, g3.f fVar, g3.s sVar, p69.j jVar, e2.s sVar2, k3.x xVar, g3.j jVar2, g3.n nVar, dl dlVar, h9.m mVar, int i, int i24, int i39) {
        boolean z10;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(469439921);
        int i100 = i;
        if ((i & 6) == 0) {
            i100 = (bfVar.L(wVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i100 |= bfVar.L(wVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i100 |= bfVar.M(z) ? 256 : 128;
        }
        int i101 = i39 & 8;
        if (i101 != 0) {
            i100 |= 3072;
        } else if ((i & 3072) == 0) {
            i100 |= bfVar.M(z8) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i100 |= bfVar.L(dVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i100 |= bfVar.L(bsVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i100 |= bfVar.L(cdVar) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i100 |= bfVar.L(fVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i100 |= bfVar.L(sVar) ? 67108864 : 33554432;
        }
        int i102 = i39 & 512;
        if (i102 != 0) {
            i100 |= 805306368;
        } else if ((805306368 & i) == 0) {
            i100 |= bfVar.N(jVar) ? 536870912 : 268435456;
        }
        int i103 = i24;
        if ((i24 & 6) == 0) {
            i103 = i24 | (bfVar.L(sVar2) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i103 |= bfVar.L(xVar) ? 32 : 16;
        }
        int i104 = i39 & 4096;
        if (i104 != 0) {
            i103 |= 384;
        } else if ((i24 & 384) == 0) {
            i103 |= bfVar.L(jVar2) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i103 |= (i24 & 4096) == 0 ? bfVar.L(nVar) : bfVar.N(nVar) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            int i105 = 8192;
            if ((i39 & 16384) == 0 && bfVar.L(dlVar)) {
                i105 = 16384;
            }
            i103 |= i105;
        }
        if ((306783379 & i100) == 306783378) {
            z10 = (i103 & 9363) != 9362;
        }
        if (bfVar.C1(z10, i100 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if (i101 != 0) {
                    z8 = false;
                }
                if (i102 != 0) {
                    jVar = null;
                }
                if (i104 != 0) {
                    jVar2 = null;
                }
                if ((i39 & 16384) != 0) {
                    dlVar = d5.t.B0(0, bfVar, 0, 1);
                    i103 &= -57345;
                }
            } else {
                bfVar.C4();
                if ((i39 & 16384) != 0) {
                    i103 &= -57345;
                }
            }
            bfVar.B0();
            int i106 = i103 << 3;
            D(wVar, wVar2, z, z8, dVar, bsVar, cdVar, fVar, sVar, jVar, sVar2, xVar, jVar2, nVar, dlVar, bfVar, i100 & 2147483646, (i103 & 14) | 384 | (i103 & 112) | (i106 & 7168) | (57344 & i106) | (i106 & 458752));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h(wVar, wVar2, z, z8, dVar, bsVar, cdVar, fVar, sVar, jVar, sVar2, xVar, jVar2, nVar, dlVar, i, i24, i39);
        }
    }

    /* JADX WARN: Code duplicated, block: B:87:0x010f  */
    public static final void G(n9.b4 b4Var, p69.g gVar, j6.w wVar, boolean z, n4.bs bsVar, cd cdVar, cc ccVar, boolean z8, int i, int i24, n9.bd bdVar, p69.g gVar2, e2.s sVar, k3.x xVar, p69.k kVar, h9.m mVar, int i39, int i100) {
        boolean z10;
        int i101;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-971111025);
        int i102 = i39;
        if ((i39 & 6) == 0) {
            i102 = (bfVar.L(b4Var) ? 4 : 2) | i39;
        }
        if ((i39 & 48) == 0) {
            i102 |= bfVar.N(gVar) ? 32 : 16;
        }
        if ((i39 & 384) == 0) {
            i102 |= bfVar.L(wVar) ? 256 : 128;
        }
        if ((i39 & 3072) == 0) {
            i102 |= bfVar.M(z) ? 2048 : 1024;
        }
        if ((i39 & 24576) == 0) {
            i102 |= bfVar.M(false) ? 16384 : 8192;
        }
        if ((i39 & 196608) == 0) {
            i102 |= bfVar.L(bsVar) ? 131072 : 65536;
        }
        if ((1572864 & i39) == 0) {
            i102 |= bfVar.L(cdVar) ? 1048576 : 524288;
        }
        if ((12582912 & i39) == 0) {
            i102 |= bfVar.L(ccVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i39) == 0) {
            i102 |= bfVar.M(z8) ? 67108864 : 33554432;
        }
        if ((805306368 & i39) == 0) {
            i102 |= 268435456;
        }
        int i103 = i100 | 6;
        if ((i100 & 48) == 0) {
            i103 |= bfVar.L(bdVar) ? 32 : 16;
        }
        int i104 = i103 | 384;
        if ((i100 & 3072) == 0) {
            i104 |= bfVar.L(sVar) ? 2048 : 1024;
        }
        if ((i100 & 24576) == 0) {
            i104 |= bfVar.L(xVar) ? 16384 : 8192;
        }
        if ((i100 & 196608) == 0) {
            i104 |= bfVar.N(kVar) ? 131072 : 65536;
        }
        if ((306783379 & i102) == 306783378) {
            z10 = (74899 & i104) != 74898;
        }
        if (bfVar.C1(z10, i102 & 1)) {
            bfVar.C6();
            int i105 = i39 & 1;
            h9.bs bsVar2 = h9.l.B;
            if (i105 == 0 || bfVar.BC()) {
                i = z8 ? 1 : Integer.MAX_VALUE;
                i101 = i102 & (-1879048193);
                Object objBV = bfVar.BV();
                if (objBV == bsVar2) {
                    objBV = new bj2((byte) 5);
                    bfVar.CQ(objBV);
                }
                gVar2 = (p69.g) objBV;
                i24 = 1;
            } else {
                bfVar.C4();
                i101 = i102 & (-1879048193);
            }
            bfVar.B0();
            n9.n nVarG = cdVar.G(z8);
            boolean z11 = !z8;
            int i106 = i24;
            if (z8) {
                i106 = 1;
            }
            int i107 = i;
            if (z8) {
                i107 = 1;
            }
            boolean z12 = ((i101 & 14) == 4) | ((i101 & 112) == 32);
            Object objBV2 = bfVar.BV();
            if (z12 || objBV2 == bsVar2) {
                objBV2 = new tq(b4Var, gVar, (byte) 28);
                bfVar.CQ(objBV2);
            }
            int i108 = i104 << 9;
            c6.B(b4Var, (p69.g) objBV2, wVar, bsVar, bdVar, gVar2, sVar, xVar, z11, i107, i106, nVarG, ccVar, z, kVar, bfVar, (i101 & 910) | ((i101 >> 6) & 7168) | (i108 & 57344) | (i108 & 458752) | (3670016 & i108) | (i108 & 29360128), ((i101 >> 15) & 896) | (i101 & 7168) | (i101 & 57344) | (i104 & 458752));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new l(b4Var, gVar, wVar, z, bsVar, cdVar, ccVar, z8, i, i24, bdVar, gVar2, sVar, (k3.c3) xVar, (i9.d) kVar, i39, i100);
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0127  */
    public static final void H(g5.b7 b7Var, boolean z, p69.j jVar, h9.m mVar, int i) {
        boolean z8;
        j6.w wVarD;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1442752422);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(b7Var) : bfVar.N(b7Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.M(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(jVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            boolean z10 = d5.t.C;
            h9.bs bsVar = h9.l.B;
            p58.f fVar = null;
            boolean z11 = false;
            if (z10) {
                bfVar.CD(-1299459355);
                if (z) {
                    bfVar.CD(-1299415211);
                    boolean z12 = true;
                    if ((i24 & 14) != 4 && ((i24 & 8) == 0 || !bfVar.N(b7Var))) {
                        z12 = false;
                    }
                    Object objBV = bfVar.BV();
                    Object obj = objBV;
                    if (z12 || objBV == bsVar) {
                        bf bfVar2 = new bf(b7Var, fVar, z11 ? 1 : 0);
                        bfVar.CQ(bfVar2);
                        obj = bfVar2;
                    }
                    wVarD = g0.m.D((p69.j) obj);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1298836224);
                    bfVar.Z(false);
                    wVarD = j6.s.CF;
                }
                f9.l.C((i24 >> 3) & 112, bfVar, wVarD, jVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1298667367);
                Object objBV2 = bfVar.BV();
                Object obj2 = objBV2;
                if (objBV2 == bsVar) {
                    d8.p pVar = new d8.p();
                    bfVar.CQ(pVar);
                    obj2 = pVar;
                }
                d8.p pVar2 = (d8.p) obj2;
                Object objBV3 = bfVar.BV();
                Object obj3 = objBV3;
                if (objBV3 == bsVar) {
                    p90.b8 b8VarB0 = h9.j.B0(bfVar);
                    bfVar.CQ(b8VarB0);
                    obj3 = b8VarB0;
                }
                p90.b8 b8Var = (p90.b8) obj3;
                Object objBV4 = bfVar.BV();
                Object obj4 = objBV4;
                if (objBV4 == bsVar) {
                    h9.cj cjVarBH = h9.j.BH(new cm(0));
                    bfVar.CQ(cjVarBH);
                    obj4 = cjVarBH;
                }
                h9.c6 c6Var = (h9.c6) obj4;
                boolean zN = bfVar.N(b8Var);
                Object objBV5 = bfVar.BV();
                Object obj5 = objBV5;
                if (zN || objBV5 == bsVar) {
                    f7 f7Var = new f7(b8Var, (byte) 7);
                    bfVar.CQ(f7Var);
                    obj5 = f7Var;
                }
                e54.cm cmVar = new e54.cm(c6Var, pVar2, (p69.j) obj5, b7Var, (byte) 9);
                boolean zN2 = bfVar.N(pVar2);
                Object objBV6 = bfVar.BV();
                Object obj6 = objBV6;
                if (zN2 || objBV6 == bsVar) {
                    e92.bl blVar = new e92.bl(pVar2, (byte) 24);
                    bfVar.CQ(blVar);
                    obj6 = blVar;
                }
                p69.b bVar = (p69.b) obj6;
                boolean zN3 = bfVar.N(b8Var);
                if ((i24 & 14) != 4) {
                    z8 = false;
                    if ((i24 & 8) != 0 && bfVar.N(b7Var)) {
                        z8 = true;
                    }
                } else {
                    z8 = true;
                }
                boolean z13 = zN3 | z8;
                Object objBV7 = bfVar.BV();
                Object obj7 = objBV7;
                if (z13 || objBV7 == bsVar) {
                    kf kfVar = new kf(b8Var, c6Var, b7Var, (byte) 1);
                    bfVar.CQ(kfVar);
                    obj7 = kfVar;
                }
                p6.f.F(pVar2, bVar, cmVar, null, z, (p69.b) obj7, jVar, bfVar, ((i24 << 9) & 57344) | ((i24 << 12) & 3670016), 8);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b9(b7Var, z, (i9.d) jVar, i, (byte) 0);
        }
    }

    public static final void J(g8.bx bxVar, p69.j jVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-614342087);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(bxVar) : bfVar.N(bxVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(jVar) ? 32 : 16;
        }
        byte b = 0;
        if (!bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            bfVar.C4();
        } else if (d5.t.C) {
            bfVar.CD(-1009319487);
            f9.l.C(i24 & 112, bfVar, bxVar.H(), jVar);
            bfVar.Z(false);
        } else {
            bfVar.CD(-1009204043);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = new d8.p();
                bfVar.CQ(objBV);
            }
            d8.p pVar = (d8.p) objBV;
            boolean zN = bfVar.N(pVar);
            Object objBV2 = bfVar.BV();
            if (zN || objBV2 == bsVar) {
                objBV2 = new bb(pVar, (byte) 0);
                bfVar.CQ(objBV2);
            }
            p6.f.F(pVar, (p69.b) objBV2, new fc((Object) bxVar, (Object) pVar, (byte) 28), null, false, null, jVar, bfVar, (i24 << 15) & 3670016, 56);
            bfVar.Z(false);
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bc_(bxVar, (i9.d) jVar, i, b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c5  */
    public static final void K(g8.cq cqVar, p69.j jVar, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1533506138);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(cqVar) : bfVar.N(cqVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(jVar) ? 32 : 16;
        }
        byte b = 0;
        if (!bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            bfVar.C4();
        } else if (d5.t.C) {
            bfVar.CD(-885604480);
            f9.l.C(i24 & 112, bfVar, cqVar.P(), jVar);
            bfVar.Z(false);
        } else {
            bfVar.CD(-885475365);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = new d8.p();
                bfVar.CQ(objBV);
            }
            d8.p pVar = (d8.p) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.B0(bfVar);
                bfVar.CQ(objBV2);
            }
            p90.b8 b8Var = (p90.b8) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h9.j.BH(new cm(0));
                bfVar.CQ(objBV3);
            }
            h9.c6 c6Var = (h9.c6) objBV3;
            boolean zN = bfVar.N(pVar);
            Object objBV4 = bfVar.BV();
            if (zN || objBV4 == bsVar) {
                objBV4 = new bb(pVar, (byte) 1);
                bfVar.CQ(objBV4);
            }
            p69.b bVar = (p69.b) objBV4;
            dm dmVarBW = f07.bb.BW(cqVar, pVar, c6Var);
            boolean zT = cqVar.T();
            boolean zN2 = bfVar.N(b8Var);
            if ((i24 & 14) != 4) {
                z = false;
                if ((i24 & 8) != 0 && bfVar.N(cqVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean z8 = z | zN2;
            Object objBV5 = bfVar.BV();
            if (z8 || objBV5 == bsVar) {
                objBV5 = new z0((Object) b8Var, (Object) c6Var, (Object) cqVar, (byte) 19);
                bfVar.CQ(objBV5);
            }
            p6.f.F(pVar, bVar, dmVarBW, null, zT, (p69.b) objBV5, jVar, bfVar, (i24 << 15) & 3670016, 8);
            bfVar.Z(false);
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bd(cqVar, (i9.d) jVar, i, b);
        }
    }

    public static final void L(g5.b7 b7Var, boolean z, p69.j jVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-579239002);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(b7Var) : bfVar.N(b7Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.M(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(jVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            H(b7Var, z, jVar, bfVar, (i24 & 14) | 8 | (i24 & 112) | (i24 & 896));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b9(b7Var, z, (i9.d) jVar, i, (byte) 1);
        }
    }

    public static final void M(g8.bx bxVar, p69.j jVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-954926513);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(bxVar) : bfVar.N(bxVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(jVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            J(bxVar, jVar, bfVar, (i24 & 14) | 8 | (i24 & 112));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bc_(bxVar, (i9.d) jVar, i, (byte) 1);
        }
    }

    public static final void N(g8.cq cqVar, p69.j jVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2080741862);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(cqVar) : bfVar.N(cqVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(jVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            K(cqVar, jVar, bfVar, (i24 & 14) | 8 | (i24 & 112));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bd(cqVar, (i9.d) jVar, i, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0168  */
    /* JADX WARN: Code duplicated, block: B:165:0x0263  */
    public static final void P(final j6.w wVar, final n4.l lVar, final p69.g gVar, final boolean z, final Map map, final n4.bs bsVar, final int i, final boolean z8, final int i24, final int i39, final n8.n nVar, final o1.c cVar, final g7.l lVar2, final p69.g gVar2, final cp cpVar, h9.m mVar, final int i100, final int i101) {
        boolean z10;
        d9 d9Var;
        p69.b bVar;
        p51.k kVar;
        h9.c6 c6Var;
        p69.g gVar3;
        Object bj5Var;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-467347399);
        int i102 = i100;
        if ((i100 & 6) == 0) {
            i102 = (bfVar.L(wVar) ? 4 : 2) | i100;
        }
        if ((i100 & 48) == 0) {
            i102 |= bfVar.L(lVar) ? 32 : 16;
        }
        if ((i100 & 384) == 0) {
            i102 |= bfVar.N(gVar) ? 256 : 128;
        }
        if ((i100 & 3072) == 0) {
            i102 |= bfVar.M(z) ? 2048 : 1024;
        }
        if ((i100 & 24576) == 0) {
            i102 |= (32768 & i100) == 0 ? bfVar.L(map) : bfVar.N(map) ? 16384 : 8192;
        }
        if ((i100 & 196608) == 0) {
            i102 |= bfVar.L(bsVar) ? 131072 : 65536;
        }
        if ((1572864 & i100) == 0) {
            i102 |= bfVar.J(i) ? 1048576 : 524288;
        }
        if ((12582912 & i100) == 0) {
            i102 |= bfVar.M(z8) ? 8388608 : 4194304;
        }
        if ((100663296 & i100) == 0) {
            i102 |= bfVar.J(i24) ? 67108864 : 33554432;
        }
        if ((805306368 & i100) == 0) {
            i102 |= bfVar.J(i39) ? 536870912 : 268435456;
        }
        int i103 = i101;
        if ((i101 & 6) == 0) {
            i103 = i101 | ((i101 & 8) == 0 ? bfVar.L(nVar) : bfVar.N(nVar) ? 4 : 2);
        }
        if ((i101 & 48) == 0) {
            i103 |= bfVar.L(cVar) ? 32 : 16;
        }
        if ((i101 & 384) == 0) {
            i103 |= (i101 & 512) == 0 ? bfVar.L(lVar2) : bfVar.N(lVar2) ? 256 : 128;
        }
        byte b = 0;
        if ((i101 & 3072) == 0) {
            i103 |= (i101 & 4096) == 0 ? bfVar.L(null) : bfVar.N(null) ? 2048 : 1024;
        }
        if ((i101 & 24576) == 0) {
            i103 |= bfVar.N(gVar2) ? 16384 : 8192;
        }
        if ((i101 & 196608) == 0) {
            i103 |= (262144 & i101) == 0 ? bfVar.L(cpVar) : bfVar.N(cpVar) ? 131072 : 65536;
        }
        if ((306783379 & i102) == 306783378) {
            z10 = (i103 & 74899) != 74898;
        }
        if (bfVar.C1(z10, i102 & 1)) {
            String str = lVar.CG;
            String str2 = lVar.CG;
            boolean zH = lVar.H(0, str.length());
            Object obj = h9.l.B;
            if (zH) {
                bfVar.CD(1538266667);
                boolean z11 = (i102 & 112) == 32;
                Object objBV = bfVar.BV();
                if (z11 || objBV == obj) {
                    objBV = new d9(lVar);
                    bfVar.CQ(objBV);
                }
                bfVar.Z(false);
                d9Var = (d9) objBV;
            } else {
                bfVar.CD(1538332324);
                bfVar.Z(false);
                d9Var = null;
            }
            if (lVar.H(0, str2.length())) {
                bfVar.CD(1538530539);
                boolean zL = bfVar.L(d9Var) | ((i102 & 112) == 32);
                Object objBV2 = bfVar.BV();
                if (zL || objBV2 == obj) {
                    objBV2 = new lx((Object) d9Var, (Object) lVar, (byte) 15);
                    bfVar.CQ(objBV2);
                }
                bVar = (p69.b) objBV2;
                bfVar.Z(false);
            } else {
                bfVar.CD(1538627817);
                boolean z12 = (i102 & 112) == 32;
                Object objBV3 = bfVar.BV();
                if (z12 || objBV3 == obj) {
                    objBV3 = new e92.bl(lVar, (byte) 23);
                    bfVar.CQ(objBV3);
                }
                bVar = (p69.b) objBV3;
                bfVar.Z(false);
            }
            if (!z) {
                kVar = new p51.k(null, null);
            } else if (map != null) {
                p51.k kVar2 = c.B;
                if (map.isEmpty()) {
                    kVar = c.B;
                } else {
                    List listG = lVar.G("androidx.compose.foundation.text.inlineContent", 0, str2.length());
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = listG.size();
                    for (int i104 = 0; i104 < size; i104++) {
                        n4.j jVar = (n4.j) listG.get(i104);
                        Object obj2 = jVar.B;
                        int i105 = jVar.D;
                        int i106 = jVar.C;
                        c2 c2Var = (c2) map.get(obj2);
                        if (c2Var != null) {
                            arrayList.add(new n4.j(c2Var.C(), i106, i105));
                            arrayList2.add(new n4.j(c2Var.B(), i106, i105));
                        }
                    }
                    kVar = new p51.k(arrayList, arrayList2);
                }
            } else {
                kVar = c.B;
            }
            List list = (List) kVar.CF;
            List list2 = (List) kVar.CG;
            if (z) {
                bfVar.CD(1538943924);
                Object objBV4 = bfVar.BV();
                if (objBV4 == obj) {
                    objBV4 = h9.j.BH(null);
                    bfVar.CQ(objBV4);
                }
                c6Var = (h9.c6) objBV4;
                bfVar.Z(false);
            } else {
                bfVar.CD(1539031684);
                bfVar.Z(false);
                c6Var = null;
            }
            if (z) {
                bfVar.CD(1539124933);
                boolean zL2 = bfVar.L(c6Var);
                Object objBV5 = bfVar.BV();
                if (zL2 || objBV5 == obj) {
                    objBV5 = new e32.dc(c6Var, (byte) 14);
                    bfVar.CQ(objBV5);
                }
                gVar3 = (p69.g) objBV5;
                bfVar.Z(false);
            } else {
                bfVar.CD(1539196356);
                bfVar.Z(false);
                gVar3 = null;
            }
            int i107 = (i102 >> 3) & 14;
            b8.B(lVar, bsVar, nVar, cVar, list, z8, bfVar);
            n4.l lVar3 = (n4.l) bVar.invoke();
            boolean zN = bfVar.N(d9Var) | ((i102 & 896) == 256);
            Object objBV6 = bfVar.BV();
            if (zN || objBV6 == obj) {
                objBV6 = new b0(d9Var, gVar, b);
                bfVar.CQ(objBV6);
            }
            j6.w wVarB0 = B0(wVar, lVar3, bsVar, (p69.g) objBV6, i, z8, i24, i39, nVar, cVar, list, gVar3, lVar2, null, gVar2, cpVar);
            byte b44 = 1;
            if (z) {
                bfVar.CD(1540682745);
                boolean zN2 = bfVar.N(d9Var);
                Object objBV7 = bfVar.BV();
                if (zN2 || objBV7 == obj) {
                    objBV7 = new b1(d9Var, b44);
                    bfVar.CQ(objBV7);
                }
                p69.b bVar2 = (p69.b) objBV7;
                boolean zL3 = bfVar.L(c6Var);
                Object objBV8 = bfVar.BV();
                if (zL3 || objBV8 == obj) {
                    objBV8 = new dn(c6Var, (byte) 29);
                    bfVar.CQ(objBV8);
                }
                bj5Var = new bj5(bVar2, (p69.b) objBV8);
                bfVar.Z(false);
            } else {
                bfVar.CD(1540505983);
                boolean zN3 = bfVar.N(d9Var);
                Object objBV9 = bfVar.BV();
                if (zN3 || objBV9 == obj) {
                    objBV9 = new b1(d9Var, b);
                    bfVar.CQ(objBV9);
                }
                bj5Var = new ch((p69.b) objBV9);
                bfVar.Z(false);
            }
            int iHashCode = Long.hashCode(bfVar.BV);
            i9.j jVarS = bfVar.S();
            j6.w wVarD = j6.b.D(bfVar, wVarB0);
            m3.h.JN.getClass();
            bfVar.CJ();
            if (bfVar.BT) {
                bfVar.R(m3.b9.L4);
            } else {
                bfVar.CT();
            }
            h9.j.BW(bfVar, bj5Var, m3.g.G);
            h9.j.BW(bfVar, jVarS, m3.g.F);
            h9.j.BW(bfVar, Integer.valueOf(iHashCode), m3.g.H);
            h9.j.BR(bfVar);
            h9.j.BW(bfVar, wVarD, m3.g.D);
            if (d9Var == null) {
                bfVar.CD(-267395923);
            } else {
                bfVar.CD(-1117004332);
                d9Var.B(bfVar, 8);
            }
            bfVar.Z(false);
            if (list2 == null) {
                bfVar.CD(-267345145);
            } else {
                bfVar.CD(-267345144);
                c.B(lVar, list2, bfVar, i107);
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: f4.b2
                @Override // p69.j
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iC2 = h9.j.C2(i100 | 1);
                    int iC3 = h9.j.C2(i101);
                    c8.P(wVar, lVar, gVar, z, map, bsVar, i, z8, i24, i39, nVar, cVar, lVar2, gVar2, cpVar, (h9.m) obj3, iC2, iC3);
                    return p51.b2.B;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    public static final void Q(g5.b7 b7Var, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        boolean z10;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1991581797);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(b7Var) : bfVar.N(b7Var) ? 4 : 2) | i;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            int i39 = i24 & 14;
            if (i39 != 4) {
                z = false;
                if ((i24 & 8) != 0 && bfVar.L(b7Var)) {
                    z = true;
                }
            } else {
                z = true;
            }
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            byte b = 0;
            if (z || objBV == bsVar) {
                objBV = h9.dl.C(new k(b7Var, b));
                bfVar.CQ(objBV);
            }
            if (((Boolean) ((dq) objBV).getValue()).booleanValue()) {
                bfVar.CD(535437134);
                if (i39 != 4) {
                    z8 = false;
                    if ((i24 & 8) != 0 && bfVar.N(b7Var)) {
                        z8 = true;
                    }
                } else {
                    z8 = true;
                }
                Object objBV2 = bfVar.BV();
                if (z8 || objBV2 == bsVar) {
                    objBV2 = new w(b7Var, b);
                    bfVar.CQ(objBV2);
                }
                g8.p pVar = (g8.p) objBV2;
                if (i39 != 4) {
                    z10 = false;
                    if ((i24 & 8) != 0 && bfVar.N(b7Var)) {
                        z10 = true;
                    }
                } else {
                    z10 = true;
                }
                Object objBV3 = bfVar.BV();
                if (z10 || objBV3 == bsVar) {
                    objBV3 = new x(b7Var, b);
                    bfVar.CQ(objBV3);
                }
                c6.D(pVar, l8.bd.C(j6.s.CF, b7Var, (PointerInputEventHandler) objBV3), o6.p.D(40.0f, 40.0f), bfVar, 0, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(535820573);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j(b7Var, i, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    /* JADX WARN: Code duplicated, block: B:36:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:73:0x0115  */
    public static final void R(g5.b7 b7Var, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2025287684);
        if ((i & 6) == 0) {
            i = ((i & 8) == 0 ? bfVar.L(b7Var) : bfVar.N(b7Var) ? 4 : 2) | i;
        }
        byte b = 0;
        if (bfVar.C1((i & 3) != 2, i & 1)) {
            int i24 = i & 14;
            if (i24 != 4) {
                z = false;
                if ((i & 8) != 0 && bfVar.L(b7Var)) {
                    z = true;
                }
            } else {
                z = true;
            }
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            byte b44 = 1;
            if (z || objBV == bsVar) {
                objBV = h9.dl.C(new k(b7Var, b44));
                bfVar.CQ(objBV);
            }
            g5.g gVar = (g5.g) ((dq) objBV).getValue();
            boolean z13 = gVar.B;
            j6.s sVar = j6.s.CF;
            if (z13) {
                bfVar.CD(-354609545);
                if (i24 != 4) {
                    z11 = false;
                    if ((i & 8) != 0 && bfVar.N(b7Var)) {
                        z11 = true;
                    }
                } else {
                    z11 = true;
                }
                Object objBV2 = bfVar.BV();
                if (z11 || objBV2 == bsVar) {
                    objBV2 = new w(b7Var, b44);
                    bfVar.CQ(objBV2);
                }
                g8.p pVar = (g8.p) objBV2;
                int i39 = gVar.F;
                boolean z14 = gVar.G;
                if (i24 != 4) {
                    z12 = false;
                    if ((i & 8) != 0 && bfVar.N(b7Var)) {
                        z12 = true;
                    }
                } else {
                    z12 = true;
                }
                Object objBV3 = bfVar.BV();
                if (z12 || objBV3 == bsVar) {
                    objBV3 = new x(b7Var, b44);
                    bfVar.CQ(objBV3);
                }
                fh.M(pVar, true, i39, z14, o6.p.D(40.0f, 40.0f), gVar.D, l8.bd.C(sVar, b7Var, (PointerInputEventHandler) objBV3), bfVar, 48, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(-353981826);
                bfVar.Z(false);
            }
            if (i24 != 4) {
                z8 = false;
                if ((i & 8) != 0 && bfVar.L(b7Var)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            Object objBV4 = bfVar.BV();
            byte b56 = 2;
            if (z8 || objBV4 == bsVar) {
                objBV4 = h9.dl.C(new k(b7Var, b56));
                bfVar.CQ(objBV4);
            }
            g5.g gVar2 = (g5.g) ((dq) objBV4).getValue();
            if (gVar2.B) {
                bfVar.CD(-353488678);
                if (i24 != 4) {
                    z10 = false;
                    if ((i & 8) != 0 && bfVar.N(b7Var)) {
                        z10 = true;
                    }
                } else {
                    z10 = true;
                }
                Object objBV5 = bfVar.BV();
                if (z10 || objBV5 == bsVar) {
                    objBV5 = new w(b7Var, b56);
                    bfVar.CQ(objBV5);
                }
                g8.p pVar2 = (g8.p) objBV5;
                int i100 = gVar2.F;
                boolean z15 = gVar2.G;
                boolean z16 = true;
                if (i24 != 4 && ((i & 8) == 0 || !bfVar.N(b7Var))) {
                    z16 = false;
                }
                Object objBV6 = bfVar.BV();
                if (z16 || objBV6 == bsVar) {
                    objBV6 = new x(b7Var, b56);
                    bfVar.CQ(objBV6);
                }
                fh.M(pVar2, false, i100, z15, o6.p.D(40.0f, 40.0f), gVar2.D, l8.bd.C(sVar, b7Var, (PointerInputEventHandler) objBV6), bfVar, 48, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(-352863842);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j(b7Var, i, b);
        }
    }

    public static final int S(float f) {
        return Math.round((float) Math.ceil(f));
    }

    public static final int T(float f, float f22, float f59, int i) {
        if (i == 1) {
            return S((f + f59) - f22);
        }
        if (i == Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        int i24 = i - 2;
        if (i24 < 0) {
            i24 = 0;
        }
        float f83 = f + (i24 * f22);
        int i39 = i - 1;
        if (i39 > 1) {
            i39 = 1;
        }
        return S((i39 * f59) + f83);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object V(g5.b7 b7Var, p58.f fVar) {
        bh bhVar;
        if (fVar instanceof bh) {
            bhVar = (bh) fVar;
            int i = bhVar.CH;
            if ((i & Integer.MIN_VALUE) != 0) {
                bhVar.CH = i - Integer.MIN_VALUE;
            } else {
                bhVar = new bh(fVar);
            }
        } else {
            bhVar = new bh(fVar);
        }
        Object obj = bhVar.CG;
        int i24 = bhVar.CH;
        if (i24 == 0) {
            p51.j.F(obj);
            bhVar.CF = b7Var;
            bhVar.CH = 1;
            b7Var.BG();
            p51.b2 b2Var = p51.b2.B;
            p59.b bVar = p59.b.CF;
            if (b2Var == bVar) {
                return bVar;
            }
        } else {
            if (i24 != 1) {
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b7Var = bhVar.CF;
            p51.j.F(obj);
        }
        return new cm(cm.B(b7Var.D(), b7Var.G(), b7Var.F(), b7Var.H(), b7Var.C()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object W(g8.cq cqVar, p58.f fVar) {
        bj bjVar;
        if (fVar instanceof bj) {
            bjVar = (bj) fVar;
            int i = bjVar.CH;
            if ((i & Integer.MIN_VALUE) != 0) {
                bjVar.CH = i - Integer.MIN_VALUE;
            } else {
                bjVar = new bj(fVar);
            }
        } else {
            bjVar = new bj(fVar);
        }
        Object obj = bjVar.CG;
        int i24 = bjVar.CH;
        if (i24 == 0) {
            p51.j.F(obj);
            bjVar.CF = cqVar;
            bjVar.CH = 1;
            Object objB7 = cqVar.B7(bjVar);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        } else {
            if (i24 != 1) {
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cqVar = bjVar.CF;
            p51.j.F(obj);
        }
        return new cm(cm.B(cqVar.C(), cqVar.F(), cqVar.D(), cqVar.G(), cqVar.B()));
    }

    public static final ArrayList X(List list, p69.b bVar) {
        db dbVar;
        if (!((Boolean) bVar.invoke()).booleanValue()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            m1.c6 c6Var = (m1.c6) list.get(i);
            Object objW = c6Var.W();
            objW.getClass();
            d7 d7Var = ((dc) objW).CF;
            d9 d9Var = (d9) d7Var.CG;
            n4.j jVar = (n4.j) d7Var.CH;
            n4.bn bnVar = (n4.bn) d9Var.B.getValue();
            if (bnVar == null) {
                dbVar = new db(0, 0, new b5((byte) 1));
            } else {
                n4.j jVarD = d9.D(jVar, bnVar);
                if (jVarD == null) {
                    dbVar = new db(0, 0, new b5((byte) 2));
                } else {
                    o6.n nVarB0 = o6.p.B0(f8.C(bnVar, jVarD.C, jVarD.D).K());
                    dbVar = new db(nVarB0.H(), nVarB0.D(), new e92.bl(nVarB0, (byte) 25));
                }
            }
            int i24 = dbVar.B;
            int i39 = dbVar.C;
            arrayList.add(new p51.k(c6Var.BM(o6.p.L(i24, i24, i39, i39)), (p69.b) dbVar.D));
        }
        return arrayList;
    }

    public static final void Z(f6.b bVar, Resources resources, cq cqVar, boolean z, p69.g gVar) {
        if (z) {
            fh.BK(bVar, cqVar.D(), resources.getString(cqVar.F()), cqVar.B(), gVar);
        }
    }
}
