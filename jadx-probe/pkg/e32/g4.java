package e32;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import d54.b20;
import d54.bn1;
import d54.ss;
import d98.b01;
import d98.b15;
import d98.bs7;
import d98.c32;
import d98.tq;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class g4 {
    public static final float B;
    public static final float C;
    public static final float D;
    public static final float F;
    public static final float G;
    public static final d3.ck H;
    public static final d3.ck J;
    public static final long K;
    public static final float L;
    public static final float M;
    public static final d2.cc N;
    public static final d2.cc P;
    public static final d2.cc Q;
    public static final d2.cd R;
    public static final h9.b7 S;
    public static final float T;
    public static final float V;

    static {
        float f = k47.b0.B;
        B = 36.0f;
        C = 40.0f;
        D = 200.0f;
        float f22 = k47.b1.B;
        F = 13.0f;
        G = (13.0f - k47.b0.B) + 0.0f;
        H = d3.h.B6(0.0f, 400.0f, new o6.q(9223372032559808513L), 1);
        J = d3.h.B6(0.0f, 2500.0f, new o6.q(9223372032559808513L), 1);
        p80.h hVar = p80.j.CG;
        K = p80.l.W(2, p80.m.SECONDS);
        float fB = ss.B(lv.G, 2.0f, 0.0f, 16.0f, 0.0f);
        L = fB;
        M = (((320.0f - fB) + 0.0f) - 1.0f) + 0.0f;
        N = d2.c5.J(null, 0.01f, 1).B(d2.c5.G(null, null, false, null, 15));
        d3.b1 b1Var = j93.cp.R;
        P = d2.c5.G(d3.h.B7(200, 0, b1Var, 2), null, false, null, 14);
        byte b = j93.cp.M;
        Q = d2.c5.H(new d3.d9(200, b, b1Var), 0.01f);
        d3.b1 b1Var2 = j93.cp.T;
        R = d2.c5.K(d3.h.B7(b, 0, b1Var2, 2), 0.0f, 2).B(d2.c5.R(new d3.d9(200, j93.cp.L, b1Var2), null, false, null, 14));
        S = new h9.b7(new e22.k((byte) 9), (byte) 0);
        T = 56.0f;
        V = 280.0f;
    }

    public static final void B(p69.j jVar, boolean z, k61.cp cpVar, List list, d2.cc ccVar, d2.cd cdVar, d2.cc ccVar2, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-554913345);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.N(jVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.M(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            int i100 = 128;
            if ((i24 & 4) == 0) {
                if ((i & 512) == 0 ? bfVar.L(cpVar) : bfVar.N(cpVar)) {
                    i100 = 256;
                }
            }
            i39 |= i100;
        }
        int i101 = i24 & 8;
        if (i101 != 0) {
            i39 |= 3072;
        } else if ((i & 3072) == 0) {
            i39 |= (i & 4096) == 0 ? bfVar.L(list) : bfVar.N(list) ? 2048 : 1024;
        }
        int i102 = i24 & 16;
        if (i102 != 0) {
            i39 |= 24576;
        } else if ((i & 24576) == 0) {
            i39 |= bfVar.L(ccVar) ? 16384 : 8192;
        }
        int i103 = i24 & 32;
        if (i103 != 0) {
            i39 |= 196608;
        } else if ((i & 196608) == 0) {
            i39 |= bfVar.L(cdVar) ? 131072 : 65536;
        }
        int i104 = i24 & 64;
        if (i104 != 0) {
            i39 |= 1572864;
        } else if ((1572864 & i) == 0) {
            i39 |= bfVar.L(ccVar2) ? 1048576 : 524288;
        }
        if (bfVar.C1((599187 & i39) != 599186, i39 & 1)) {
            bfVar.C6();
            byte b = 3;
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 4) != 0) {
                    Object objBV = bfVar.BV();
                    if (objBV == h9.l.B) {
                        objBV = ss.R(bfVar);
                    }
                    cpVar = (k61.cp) objBV;
                    i39 &= -897;
                }
                if (i101 != 0) {
                    list = p52.b9.CF;
                }
                if (i102 != 0) {
                    ccVar = N;
                }
                if (i103 != 0) {
                    cdVar = d2.c5.K(null, 0.0f, 3).B(d2.c5.R(null, null, false, null, 15));
                }
                if (i104 != 0) {
                    ccVar2 = null;
                }
            } else {
                bfVar.C4();
                if ((i24 & 4) != 0) {
                    i39 &= -897;
                }
            }
            bfVar.B0();
            int i105 = i39 >> 3;
            k61.cp cpVar2 = cpVar;
            k28.b.G(jVar != null, cpVar2, list, null, null, null, bfVar, (i105 & 112) | 64 | (i105 & 896), 56);
            boolean z8 = false;
            if (jVar != null && !z) {
                z8 = true;
            }
            int i106 = i39 >> 9;
            k26.b4.J((i106 & 896) | (i106 & 112) | 196608, 24, ccVar, cdVar, bfVar, null, null, i9.k.G(149543922, new tq(ccVar2, jVar, cpVar2, b), bfVar), z8);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d2.b8(jVar, z, cpVar, list, ccVar, cdVar, ccVar2, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:96:0x0127  */
    public static final void C(k47.bv bvVar, l8 l8Var, boolean z, j6.w wVar, i9.d dVar, i9.d dVar2, p69.j jVar, boolean z8, p69.j jVar2, p69.j jVar3, p69.b bVar, p69.b bVar2, p69.j jVar4, String str, p69.k kVar, h9.m mVar, int i, int i24) {
        boolean z10;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(249702387);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.J(bvVar.ordinal()) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.L(l8Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.M(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i39 |= bfVar.L(wVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i39 |= bfVar.N(dVar) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i39 |= bfVar.N(dVar2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i39 |= bfVar.N(jVar) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i39 |= bfVar.M(z8) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i39 |= bfVar.N(jVar2) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i39 |= bfVar.N(jVar3) ? 536870912 : 268435456;
        }
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = i24 | (bfVar.N(bVar) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i100 |= bfVar.N(bVar2) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i100 |= bfVar.N(jVar4) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i100 |= bfVar.L(str) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i100 |= bfVar.N(kVar) ? 16384 : 8192;
        }
        if ((306783379 & i39) == 306783378) {
            z10 = (i100 & 9363) != 9362;
        }
        if (bfVar.C1(z10, i39 & 1)) {
            int i101 = i39 >> 6;
            k28.b.C(bvVar, z, dVar, dVar2, jVar, i9.k.G(-1496268001, new cv(wVar, jVar4, kVar, str, bVar2, l8Var, z, bVar), bfVar), null, z8, bVar, jVar2, jVar3, bfVar, (i39 & 14) | 196608 | ((i39 >> 3) & 112) | (i101 & 896) | (i101 & 7168) | (i101 & 57344) | (29360128 & i39) | ((i100 << 24) & 234881024) | ((i39 << 3) & 1879048192), (i39 >> 27) & 14, 64);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cw(bvVar, l8Var, z, wVar, dVar, dVar2, jVar, z8, jVar2, jVar3, bVar, bVar2, jVar4, str, kVar, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:249:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:261:0x031d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c4  */
    public static final void D(final o6.h hVar, final p69.b bVar, final boolean z, final p69.b bVar2, final i9.d dVar, final i9.d dVar2, final i9.d dVar3, final i9.d dVar4, final j6.w wVar, final d5.b5 b5Var, final p69.j jVar, final p69.j jVar2, final p69.j jVar3, final p69.j jVar4, final j6.w wVar2, final boolean z8, final boolean z10, final p69.g gVar, final p69.b bVar3, final j6.w wVar3, final j6.w wVar4, final boolean z11, final boolean z12, final k61.cp cpVar, final p69.b bVar4, h9.m mVar, final int i, final int i24, final int i39, final int i100) {
        int i101;
        d5.b5 b5Var2;
        int i102;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(372107617);
        int i103 = i;
        if ((i & 6) == 0) {
            i103 = (bfVar.L(hVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i103 |= bfVar.N(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i103 |= bfVar.M(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i103 |= bfVar.N(bVar2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i103 |= bfVar.N(dVar) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i103 |= bfVar.N(dVar2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i103 |= bfVar.N(dVar3) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i103 |= bfVar.N(dVar4) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i103 |= bfVar.L(wVar) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            if ((i100 & 512) == 0) {
                i102 = bfVar.L(b5Var) ? 536870912 : 268435456;
            }
            i103 |= i102;
        }
        int i104 = i24;
        if ((i24 & 6) == 0) {
            i104 = i24 | (bfVar.N(jVar) ? 4 : 2);
        }
        int i105 = i100 & 2048;
        if (i105 != 0) {
            i104 |= 48;
        } else if ((i24 & 48) == 0) {
            i104 |= bfVar.N(jVar2) ? 32 : 16;
        }
        int i106 = i100 & 4096;
        if (i106 != 0) {
            i104 |= 384;
        } else if ((i24 & 384) == 0) {
            i104 |= bfVar.N(jVar3) ? 256 : 128;
        }
        int i107 = i100 & 8192;
        if (i107 != 0) {
            i104 |= 3072;
        } else if ((i24 & 3072) == 0) {
            i104 |= bfVar.N(jVar4) ? 2048 : 1024;
        }
        int i108 = i100 & 16384;
        if (i108 != 0) {
            i104 |= 24576;
        } else if ((i24 & 24576) == 0) {
            i104 |= bfVar.L(wVar2) ? 16384 : 8192;
        }
        if ((i24 & 196608) == 0) {
            i104 |= bfVar.M(z8) ? 131072 : 65536;
        }
        int i109 = 65536 & i100;
        if (i109 != 0) {
            i104 |= 1572864;
        } else if ((i24 & 1572864) == 0) {
            i104 |= bfVar.M(z10) ? 1048576 : 524288;
        }
        int i110 = 131072 & i100;
        if (i110 != 0) {
            i104 |= 12582912;
        } else if ((i24 & 12582912) == 0) {
            i104 |= bfVar.N(gVar) ? 8388608 : 4194304;
        }
        int i111 = i100 & 262144;
        if (i111 != 0) {
            i104 |= 100663296;
        } else if ((i24 & 100663296) == 0) {
            i104 |= bfVar.N(bVar3) ? 67108864 : 33554432;
        }
        int i112 = 524288 & i100;
        if (i112 != 0) {
            i104 |= 805306368;
        } else if ((i24 & 805306368) == 0) {
            i104 |= bfVar.L(wVar3) ? 536870912 : 268435456;
        }
        int i113 = i100 & 1048576;
        if (i113 != 0) {
            i101 = i39 | 6;
        } else {
            i101 = i39;
            if ((i39 & 6) == 0) {
                i101 = i39 | (bfVar.L(wVar4) ? 4 : 2);
            }
        }
        int i114 = i100 & 2097152;
        if (i114 != 0) {
            i101 |= 48;
        } else if ((i39 & 48) == 0) {
            i101 |= bfVar.M(z11) ? 32 : 16;
        }
        int i115 = i100 & 4194304;
        if (i115 != 0) {
            i101 |= 384;
        } else if ((i39 & 384) == 0) {
            i101 |= !bfVar.M(z12) ? 128 : 256;
        }
        int i116 = i100 & 8388608;
        if (i116 != 0) {
            i101 |= 3072;
        } else if ((i39 & 3072) == 0) {
            i101 |= !((i39 & 4096) == 0 ? bfVar.L(cpVar) : bfVar.N(cpVar)) ? 1024 : 2048;
        }
        int i117 = i100 & 16777216;
        if (i117 != 0) {
            i101 |= 24576;
        } else if ((i39 & 24576) == 0) {
            i101 |= !bfVar.N(bVar4) ? 8192 : 16384;
        }
        if (bfVar.C1(((i103 & 306783379) == 306783378 && (i104 & 306783379) == 306783378 && (i101 & 9363) == 9362) ? false : true, i103 & 1)) {
            bfVar.C6();
            int i118 = i & 1;
            j6.w wVarC = j6.s.CF;
            if (i118 == 0 || bfVar.BC()) {
                if ((i100 & 512) != 0) {
                    b5Var = g87.h.B(bfVar);
                    i103 &= -1879048193;
                }
                if (i105 != 0) {
                    jVar2 = d74.bm.C1();
                }
                if (i106 != 0) {
                    jVar3 = null;
                }
                if (i107 != 0) {
                    jVar4 = null;
                }
                if (i108 != 0) {
                    wVar2 = wVarC;
                }
                if (i109 != 0) {
                    z10 = false;
                }
                if (i110 != 0) {
                    gVar = null;
                }
                if (i111 != 0) {
                    bVar3 = null;
                }
                if (i112 != 0) {
                    wVar3 = wVarC;
                }
                if (i113 != 0) {
                    wVar4 = wVarC;
                }
                if (i114 != 0) {
                    z11 = false;
                }
                if (i115 != 0) {
                    z12 = false;
                }
                if (i116 != 0) {
                    cpVar = null;
                }
                if (i117 != 0) {
                    bVar4 = null;
                }
            } else {
                bfVar.C4();
                if ((i100 & 512) != 0) {
                    i103 &= -1879048193;
                }
            }
            bfVar.B0();
            f3.c cVar = ((k47.bs) bfVar.Q(k47.bt.B)).CG;
            boolean zBooleanValue = ((Boolean) bfVar.Q(lv.D)).booleanValue();
            j6.w wVarB = s4.B(z, z11, cVar, bfVar, ((i103 >> 6) & 14) | (i101 & 112));
            boolean zBooleanValue2 = ((Boolean) bfVar.Q(lv.F)).booleanValue();
            if (wVarB == null) {
                b5Var2 = b5Var;
                if (zBooleanValue) {
                    b5Var2 = null;
                }
            } else {
                b5Var2 = null;
            }
            l0.h hVar2 = null;
            if (!zBooleanValue) {
                j93.b4.F.getClass();
                hVar2 = j93.b2.F;
            }
            float f = hVar != null ? hVar.CF : Float.NaN;
            j93.b3 b3Var = j93.b4.B;
            long jDR = j93.b4.B(bfVar).B.DR();
            if (wVarB == null) {
                wVarB = wVarC;
            } else {
                if (zBooleanValue) {
                    wVarB = null;
                }
                if (wVarB == null) {
                    wVarB = wVarC;
                }
            }
            j6.w wVarD = wVarC;
            if (z12) {
                wVarD = e4.dn.D(wVarC, 1.0f);
            }
            j6.w wVarTS = wVarB.TS(wVarD);
            j6.w wVarTS2 = wVar4.TS(z10 ? k47.c.C : k47.c.B);
            o6.h hVar3 = (o6.h) bVar.invoke();
            float f22 = hVar3.CF;
            j6.w wVarH = e4.dn.H(e4.dn.B4(wVar, 0.0f, d98.fq.B((Number) bfVar.Q(j93.d2.B), 768.0f, 0.0f), 1), 1.0f);
            if (zBooleanValue2) {
                bfVar.CD(151044339);
                Object objBV = bfVar.BV();
                if (objBV == h9.l.B) {
                    objBV = new e22.c((byte) 21);
                    bfVar.CQ(objBV);
                }
                wVarC = n1.x.C(wVarC, false, (p69.g) objBV);
                bfVar.Z(false);
            } else {
                bfVar.CD(151218993);
                bfVar.Z(false);
            }
            int i119 = i104 << 18;
            int i120 = ((i103 >> 9) & 65534) | (i119 & 3670016) | (29360128 & i119) | (i119 & 234881024);
            int i121 = i104 >> 9;
            int i122 = i104 << 15;
            int i123 = i101 << 6;
            k47.b9.C(bVar2, dVar, dVar2, dVar3, dVar4, wVarH.TS(wVarC), jVar, jVar2, jVar3, false, cVar, b5Var2, hVar2, f, jDR, wVarTS2, wVar3, wVarTS, jVar4, wVar2, hVar3, z8, z10, bVar3, gVar, cpVar, bVar4, bfVar, i120, (i121 & 3670016) | (234881024 & i122) | (i122 & 1879048192), ((i104 >> 12) & 1008) | ((i104 >> 15) & 7168) | (i121 & 57344) | 262144 | (458752 & i123) | (i123 & 3670016), 512);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: e32.cx
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    int iC4 = h9.j.C2(i39);
                    g4.D(hVar, bVar, z, bVar2, dVar, dVar2, dVar3, dVar4, wVar, b5Var, jVar, jVar2, jVar3, jVar4, wVar2, z8, z10, gVar, bVar3, wVar3, wVar4, z11, z12, cpVar, bVar4, (h9.m) obj, iC2, iC3, iC4, i100);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void G(i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(492885302);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(dVar) ? 4 : 2) | i;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            dVar.invoke(bfVar, Integer.valueOf(i24 & 14));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d2.f1(dVar, i, (byte) 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:546:0x078e  */
    /* JADX WARN: Code duplicated, block: B:586:0x088a  */
    /* JADX WARN: Code duplicated, block: B:595:0x08b9  */
    /* JADX WARN: Code duplicated, block: B:601:0x08cc  */
    /* JADX WARN: Code duplicated, block: B:644:0x09e1  */
    /* JADX WARN: Code duplicated, block: B:693:0x0ae2  */
    public static final void J(final g3.w wVar, final String str, final p69.g gVar, final p69.g gVar2, final p69.b bVar, final k1.b2 b2Var, final boolean z, final j6.w wVar2, final p69.g gVar3, final j6.w wVar3, final p69.b bVar2, final p69.b bVar3, final Set set, final p69.g gVar4, final j6.w wVar4, final p69.b bVar4, final g3.d dVar, final boolean z8, final String str2, final p69.g gVar5, final p69.g gVar6, final boolean z10, final p69.b bVar5, final p69.b bVar6, final boolean z11, final n4.bs bsVar, final h0.kl klVar, final int i, final String str3, final String str4, final boolean z12, final k47.c8 c8Var, final String str5, final p69.g gVar7, final p69.b bVar7, final d5.dl dlVar, final p69.g gVar8, k67.bg bgVar, final l2 l2Var, final m06.d dVar2, final boolean z13, final p69.b bVar8, final p69.j jVar, final int i24, final boolean z14, final boolean z15, h9.m mVar, final int i39, final int i100, final int i101, final int i102, final int i103, final int i104, final int i105) {
        int i106;
        int i107;
        int i108;
        int i109;
        g3.d dVarB1;
        g3.d dVar3;
        g3.j rmVar;
        boolean z16;
        g3.j rmVar2;
        g3.j jVarBF;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        k67.bg bgVar2 = bgVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1185021650);
        int i110 = i39;
        if ((i39 & 6) == 0) {
            i110 = i39 | (bfVar.L(wVar) ? 4 : 2);
        }
        if ((i39 & 48) == 0) {
            i110 |= bfVar.L(str) ? 32 : 16;
        }
        if ((i39 & 384) == 0) {
            i110 |= bfVar.N(gVar) ? 256 : 128;
        }
        if ((i39 & 3072) == 0) {
            i110 |= bfVar.N(gVar2) ? 2048 : 1024;
        }
        if ((i39 & 24576) == 0) {
            i110 |= bfVar.N(bVar) ? 16384 : 8192;
        }
        if ((i39 & 196608) == 0) {
            i110 |= bfVar.L(b2Var) ? 131072 : 65536;
        }
        if ((i39 & 1572864) == 0) {
            i110 |= bfVar.M(z) ? 1048576 : 524288;
        }
        if ((i39 & 12582912) == 0) {
            i110 |= bfVar.L(wVar2) ? 8388608 : 4194304;
        }
        if ((i39 & 100663296) == 0) {
            i110 |= bfVar.N(gVar3) ? 67108864 : 33554432;
        }
        int i111 = i104 & 512;
        if (i111 != 0) {
            i110 |= 805306368;
        } else if ((i39 & 805306368) == 0) {
            i110 |= bfVar.L(wVar3) ? 536870912 : 268435456;
        }
        int i112 = i104 & 1024;
        if (i112 != 0) {
            i106 = i100 | 6;
        } else {
            i106 = i100;
            if ((i100 & 6) == 0) {
                i106 = i100 | (bfVar.N(bVar2) ? 4 : 2);
            }
        }
        int i113 = i104 & 2048;
        if (i113 != 0) {
            i106 |= 48;
        } else if ((i100 & 48) == 0) {
            i106 |= bfVar.N(bVar3) ? 32 : 16;
        }
        int i114 = i104 & 4096;
        if (i114 != 0) {
            i106 |= 384;
        } else if ((i100 & 384) == 0) {
            i106 |= (i100 & 512) == 0 ? bfVar.L(set) : bfVar.N(set) ? 256 : 128;
        }
        if ((i100 & 3072) == 0) {
            i106 |= bfVar.N(gVar4) ? 2048 : 1024;
        }
        int i115 = i104 & 16384;
        if (i115 != 0) {
            i106 |= 24576;
        } else if ((i100 & 24576) == 0) {
            i106 |= bfVar.L(wVar4) ? 16384 : 8192;
        }
        if ((i100 & 196608) == 0) {
            i106 |= bfVar.N(bVar4) ? 131072 : 65536;
        }
        if ((i100 & 1572864) == 0) {
            i106 |= bfVar.L(dVar) ? 1048576 : 524288;
        }
        int i116 = i104 & 131072;
        if (i116 != 0) {
            i106 |= 12582912;
        } else if ((i100 & 12582912) == 0) {
            i106 |= bfVar.M(z8) ? 8388608 : 4194304;
        }
        if ((i100 & 100663296) == 0) {
            int i117 = 33554432;
            if ((i104 & 262144) == 0 && bfVar.L(str2)) {
                i117 = 67108864;
            }
            i106 |= i117;
        }
        int i118 = i104 & 524288;
        if (i118 != 0) {
            i106 |= 805306368;
        } else if ((i100 & 805306368) == 0) {
            i106 |= bfVar.N(gVar5) ? 536870912 : 268435456;
        }
        int i119 = i101;
        if ((i101 & 6) == 0) {
            i119 = i101 | (bfVar.N(gVar6) ? 4 : 2);
        }
        int i120 = i104 & 2097152;
        if (i120 != 0) {
            i119 |= 48;
        } else if ((i101 & 48) == 0) {
            i119 |= bfVar.M(z10) ? 32 : 16;
        }
        int i121 = i104 & 4194304;
        if (i121 != 0) {
            i119 |= 384;
        } else if ((i101 & 384) == 0) {
            i119 |= bfVar.N(bVar5) ? 256 : 128;
        }
        int i122 = i104 & 8388608;
        if (i122 != 0) {
            i119 |= 3072;
        } else if ((i101 & 3072) == 0) {
            i119 |= bfVar.N(bVar6) ? 2048 : 1024;
        }
        int i123 = i104 & 16777216;
        if (i123 != 0) {
            i119 |= 24576;
        } else if ((i101 & 24576) == 0) {
            i119 |= bfVar.M(z11) ? 16384 : 8192;
        }
        if ((i101 & 196608) == 0) {
            i119 |= 65536;
        }
        if ((i101 & 1572864) == 0) {
            i119 |= 524288;
        }
        int i124 = i104 & 134217728;
        if (i124 != 0) {
            i119 |= 12582912;
        } else if ((i101 & 12582912) == 0) {
            i119 |= bfVar.J(i) ? 8388608 : 4194304;
        }
        int i125 = i104 & 268435456;
        if (i125 != 0) {
            i119 |= 100663296;
        } else if ((i101 & 100663296) == 0) {
            i119 |= bfVar.L(str3) ? 67108864 : 33554432;
        }
        int i126 = i104 & 536870912;
        if (i126 != 0) {
            i119 |= 805306368;
        } else if ((i101 & 805306368) == 0) {
            i119 |= bfVar.L(str4) ? 536870912 : 268435456;
        }
        int i127 = i104 & 1073741824;
        if (i127 != 0) {
            i107 = i102 | 6;
        } else {
            i107 = i102;
            if ((i102 & 6) == 0) {
                i107 = i102 | (bfVar.M(z12) ? 4 : 2);
            }
        }
        if ((i102 & 48) == 0) {
            int i128 = 16;
            if ((i105 & 1) == 0 && bfVar.L(c8Var)) {
                i128 = 32;
            }
            i107 |= i128;
        }
        int i129 = i105 & 2;
        if (i129 != 0) {
            i107 |= 384;
        } else if ((i102 & 384) == 0) {
            i107 |= bfVar.L(str5) ? 256 : 128;
        }
        int i130 = i105 & 4;
        if (i130 != 0) {
            i107 |= 3072;
        } else if ((i102 & 3072) == 0) {
            i107 |= bfVar.N(gVar7) ? 2048 : 1024;
        }
        int i131 = i105 & 8;
        if (i131 != 0) {
            i107 |= 24576;
        } else if ((i102 & 24576) == 0) {
            i107 |= bfVar.N(bVar7) ? 16384 : 8192;
        }
        if ((i102 & 196608) == 0) {
            int i132 = 65536;
            if ((i105 & 16) == 0 && bfVar.L(dlVar)) {
                i132 = 131072;
            }
            i107 |= i132;
        }
        int i133 = i105 & 32;
        if (i133 != 0) {
            i107 |= 1572864;
        } else if ((i102 & 1572864) == 0) {
            i107 |= bfVar.N(gVar8) ? 1048576 : 524288;
        }
        int i134 = i105 & 64;
        if (i134 != 0) {
            i107 |= 12582912;
        } else if ((i102 & 12582912) == 0) {
            i107 |= (i102 & 16777216) == 0 ? bfVar.L(bgVar2) : bfVar.N(bgVar2) ? 8388608 : 4194304;
        }
        int i135 = i105 & 128;
        if (i135 != 0) {
            i107 |= 100663296;
        } else if ((i102 & 100663296) == 0) {
            i107 |= bfVar.L(l2Var) ? 67108864 : 33554432;
        }
        int i136 = i105 & 256;
        if (i136 != 0) {
            i107 |= 805306368;
        } else if ((i102 & 805306368) == 0) {
            i107 |= bfVar.L(dVar2) ? 536870912 : 268435456;
        }
        int i137 = i105 & 512;
        if (i137 != 0) {
            i108 = i103 | 6;
        } else {
            i108 = i103;
            if ((i103 & 6) == 0) {
                i108 = i103 | (bfVar.M(z13) ? 4 : 2);
            }
        }
        int i138 = i105 & 1024;
        if (i138 != 0) {
            i108 |= 48;
        } else if ((i103 & 48) == 0) {
            i108 |= !bfVar.N(bVar8) ? 16 : 32;
        }
        int i139 = i105 & 2048;
        if (i139 != 0) {
            i108 |= 384;
        } else if ((i103 & 384) == 0) {
            i108 |= !bfVar.N(jVar) ? 128 : 256;
        }
        int i140 = i105 & 4096;
        if (i140 != 0) {
            i108 |= 3072;
        } else if ((i103 & 3072) == 0) {
            i108 |= !bfVar.J(i24) ? 1024 : 2048;
        }
        int i141 = i105 & 8192;
        if (i141 != 0) {
            i108 |= 24576;
        } else if ((i103 & 24576) == 0) {
            i108 |= !bfVar.M(z14) ? 8192 : 16384;
        }
        if ((i103 & 196608) == 0) {
            i108 |= !bfVar.M(z15) ? 65536 : 131072;
        }
        if (bfVar.C1(((i110 & 306783379) == 306783378 && (i106 & 306783379) == 306783378 && (i119 & 306783379) == 306783378 && (i107 & 306783379) == 306783378 && (74899 & i108) == 74898) ? false : true, i110 & 1)) {
            bfVar.C6();
            int i142 = i39 & 1;
            j6.w wVarH = j6.s.CF;
            h9.bs bsVar2 = h9.l.B;
            if (i142 == 0 || bfVar.BC()) {
                if (i111 != 0) {
                    wVar3 = wVarH;
                }
                byte b = 26;
                if (i112 != 0) {
                    Object objBV = bfVar.BV();
                    if (objBV == bsVar2) {
                        objBV = new d37.db(b);
                        bfVar.CQ(objBV);
                    }
                    bVar2 = (p69.b) objBV;
                }
                if (i113 != 0) {
                    Object objBV2 = bfVar.BV();
                    if (objBV2 == bsVar2) {
                        objBV2 = new d37.db(b);
                        bfVar.CQ(objBV2);
                    }
                    bVar3 = (p69.b) objBV2;
                }
                if (i114 != 0) {
                    set = null;
                }
                if (i115 != 0) {
                    wVar4 = wVarH;
                }
                if (i116 != 0) {
                    z8 = false;
                }
                if ((i104 & 262144) != 0) {
                    i106 &= -234881025;
                    str2 = str;
                }
                if (i118 != 0) {
                    Object objBV3 = bfVar.BV();
                    if (objBV3 == bsVar2) {
                        objBV3 = new e22.c((byte) 25);
                        bfVar.CQ(objBV3);
                    }
                    gVar5 = (p69.g) objBV3;
                }
                if (i120 != 0) {
                    z10 = true;
                }
                if (i121 != 0) {
                    Object objBV4 = bfVar.BV();
                    if (objBV4 == bsVar2) {
                        objBV4 = new e22.k((byte) 14);
                        bfVar.CQ(objBV4);
                    }
                    bVar5 = (p69.b) objBV4;
                }
                if (i122 != 0) {
                    Object objBV5 = bfVar.BV();
                    if (objBV5 == bsVar2) {
                        objBV5 = new e22.k((byte) 15);
                        bfVar.CQ(objBV5);
                    }
                    bVar6 = (p69.b) objBV5;
                }
                if (i123 != 0) {
                    z11 = true;
                }
                bsVar = (n4.bs) bfVar.Q(h0.kt.B);
                j93.b3 b3Var = j93.b4.B;
                klVar = h0.bg.H(j93.b4.B(bfVar).DR(), 0L, 0L, j93.b4.B(bfVar).DR(), 0L, 0L, bfVar, 2147483390);
                i109 = i119 & (-4128769);
                if (i124 != 0) {
                    i = 1;
                }
                if (i125 != 0) {
                    str3 = null;
                }
                if (i126 != 0) {
                    str4 = null;
                }
                if (i127 != 0) {
                    z12 = false;
                }
                if ((i105 & 1) != 0) {
                    Object objBV6 = bfVar.BV();
                    if (objBV6 == bsVar2) {
                        objBV6 = new d37.db(b);
                        bfVar.CQ(objBV6);
                    }
                    c8Var = k47.c7.D((p69.b) objBV6, bfVar);
                    i107 &= -113;
                }
                if (i129 != 0) {
                    str5 = null;
                }
                if (i130 != 0) {
                    Object objBV7 = bfVar.BV();
                    if (objBV7 == bsVar2) {
                        objBV7 = new e22.c((byte) 18);
                        bfVar.CQ(objBV7);
                    }
                    gVar7 = (p69.g) objBV7;
                }
                if (i131 != 0) {
                    Object objBV8 = bfVar.BV();
                    if (objBV8 == bsVar2) {
                        objBV8 = new e22.k((byte) 12);
                        bfVar.CQ(objBV8);
                    }
                    bVar7 = (p69.b) objBV8;
                }
                if ((i105 & 16) != 0) {
                    dlVar = d5.t.B0(0, bfVar, 0, 1);
                    i107 &= -458753;
                }
                if (i133 != 0) {
                    gVar8 = null;
                }
                if (i134 != 0) {
                    bgVar2 = null;
                }
                if (i135 != 0) {
                    l2Var = null;
                }
                if (i136 != 0) {
                    dVar2 = null;
                }
                if (i137 != 0) {
                    z13 = false;
                }
                if (i138 != 0) {
                    Object objBV9 = bfVar.BV();
                    if (objBV9 == bsVar2) {
                        objBV9 = new d37.db(b);
                        bfVar.CQ(objBV9);
                    }
                    bVar8 = (p69.b) objBV9;
                }
                if (i139 != 0) {
                    jVar = null;
                }
                if (i140 != 0) {
                    i24 = 10;
                }
                if (i141 != 0) {
                    z14 = false;
                }
            } else {
                bfVar.C4();
                if ((i104 & 262144) != 0) {
                    i106 &= -234881025;
                }
                i109 = i119 & (-4128769);
                if ((i105 & 1) != 0) {
                    i107 &= -113;
                }
                if ((i105 & 16) != 0) {
                    i107 &= -458753;
                }
            }
            bfVar.B0();
            m4.dh dhVar = (m4.dh) bfVar.Q(m4.cm.S);
            boolean zL = bfVar.L(dhVar) | ((i109 & 112) == 32) | ((i109 & 896) == 256);
            Object objBV10 = bfVar.BV();
            if (zL || objBV10 == bsVar2) {
                objBV10 = new b79.g(z10, (Object) dhVar, (Object) bVar5, (byte) 10);
                bfVar.CQ(objBV10);
            }
            h9.c6 c6VarBS = h9.j.BS((p69.b) objBV10, bfVar);
            h9.c6 c6VarBS2 = h9.j.BS(bVar6, bfVar);
            Object objBV11 = bfVar.BV();
            if (objBV11 == bsVar2) {
                objBV11 = new k47.cr(new e00.ck(c6VarBS, (byte) 19), new e00.ck(c6VarBS2, (byte) 20));
                bfVar.CQ(objBV11);
            }
            k47.cr crVar = (k47.cr) objBV11;
            n4.bs bsVarH = bsVar.H(new n4.bs(klVar.B, 0L, null, null, 0L, null, 0L, 0, 0, 0L, null, 0, 16777214));
            h9.c6 c6VarBS3 = h9.j.BS(gVar5, bfVar);
            h9.c6 c6VarBS4 = h9.j.BS(gVar6, bfVar);
            Object objBV12 = bfVar.BV();
            if (objBV12 == bsVar2) {
                objBV12 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV12);
            }
            h9.c6 c6Var = (h9.c6) objBV12;
            boolean zL2 = bfVar.L(c6VarBS3) | bfVar.L(c6VarBS4);
            Object objBV13 = bfVar.BV();
            if (zL2 || objBV13 == bsVar2) {
                objBV13 = new e19.z(c6VarBS3, c6VarBS4, (byte) 1);
                bfVar.CQ(objBV13);
            }
            h9.j.J(p51.b2.B, (p69.g) objBV13, bfVar);
            if (gVar2 == null) {
                bfVar.CD(-1644811938);
                bfVar.B4();
                dVarB1 = null;
            } else {
                bfVar.CD(-1644811937);
                dVarB1 = k7.B1(gVar2, bfVar);
                bfVar.B4();
            }
            Set set2 = set;
            if (set == null) {
                set2 = p52.bc_.CF;
            }
            h9.c6 c6VarBS5 = h9.j.BS(set2, bfVar);
            if (set != null) {
                bfVar.CD(-1644634028);
                Object objBV14 = bfVar.BV();
                if (objBV14 == bsVar2) {
                    objBV14 = k26.h.BR(new e00.ck(c6VarBS5, (byte) 21));
                    bfVar.CQ(objBV14);
                }
                dVar3 = (g3.d) objBV14;
                bfVar.B4();
            } else {
                bfVar.CD(-1644570293);
                bfVar.B4();
                dVar3 = null;
            }
            j93.b3 b3Var2 = j93.b4.B;
            long jBW = j93.b4.B(bfVar).BW();
            j93.b9 b9VarD = j93.b4.D(bfVar);
            boolean zL3 = bfVar.L(b9VarD.B(n8.b2.CM)) | bfVar.K(jBW);
            Object objBV15 = bfVar.BV();
            if (zL3 || objBV15 == bsVar2) {
                objBV15 = k47.h.D(jBW, b9VarD);
                bfVar.CQ(objBV15);
            }
            n4.bh bhVar = (n4.bh) objBV15;
            if (set != null) {
                bfVar.CD(-1644227649);
                boolean zL4 = bfVar.L(bhVar);
                Object objBV16 = bfVar.BV();
                if (zL4 || objBV16 == bsVar2) {
                    objBV16 = k47.h.B(new e00.ck(c6VarBS5, (byte) 22), bhVar);
                    bfVar.CQ(objBV16);
                }
                rmVar = (g3.j) objBV16;
                bfVar.B4();
            } else {
                bfVar.CD(-1644143733);
                bfVar.B4();
                rmVar = null;
            }
            if (gVar8 == null) {
                bfVar.CD(-1644087716);
                bfVar.B4();
                rmVar2 = null;
            } else {
                bfVar.CD(-1644087715);
                p69.g gVar9 = gVar8;
                boolean zL5 = bfVar.L(gVar9) | bfVar.K(jBW);
                if ((i107 & 29360128) != 8388608) {
                    z16 = false;
                    if ((i107 & 16777216) != 0 && bfVar.L(bgVar2)) {
                        z16 = true;
                    }
                } else {
                    z16 = true;
                }
                boolean z22 = z16 | zL5;
                Object objBV17 = bfVar.BV();
                if (z22 || objBV17 == bsVar2) {
                    objBV17 = k67.fq.BS(new n4.bh(jBW, 0L, (n8.b2) null, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, (o5.n) null, (k3.c0) null, 65534), bgVar2, gVar9);
                    bfVar.CQ(objBV17);
                }
                rmVar2 = (g3.j) objBV17;
                bfVar.B4();
            }
            if (dVar2 == null) {
                bfVar.CD(-1643899019);
                bfVar.B4();
                jVarBF = null;
            } else {
                bfVar.CD(-1643899018);
                boolean z23 = (i110 & 14) == 4;
                Object objBV18 = bfVar.BV();
                if (z23 || objBV18 == bsVar2) {
                    objBV18 = new d0(wVar, (byte) 0);
                    bfVar.CQ(objBV18);
                }
                jVarBF = k26.h.BF(dVar2, (p69.b) objBV18, klVar.B, z13, bfVar, (i108 << 9) & 7168);
                bfVar.B4();
            }
            boolean z24 = (1879048192 & i107) == 536870912;
            Object objBV19 = bfVar.BV();
            if (z24 || objBV19 == bsVar2) {
                objBV19 = h9.dl.C(new b15(dVar2, (byte) 29));
                bfVar.CQ(objBV19);
            }
            h9.dq dqVar = (h9.dq) objBV19;
            Boolean bool = (Boolean) dqVar.getValue();
            bool.getClass();
            boolean zL6 = bfVar.L(dqVar);
            Object objBV20 = bfVar.BV();
            if (zL6 || objBV20 == bsVar2) {
                objBV20 = new c69.g(crVar, dqVar, null, (byte) 21);
                bfVar.CQ(objBV20);
            }
            h9.j.L(bfVar, bool, (p69.j) objBV20);
            Object[] objArr = {wVar};
            int i143 = i110 & 14;
            boolean z25 = i143 == 4;
            Object objBV21 = bfVar.BV();
            if (z25 || objBV21 == bsVar2) {
                objBV21 = new d0(wVar, (byte) 1);
                bfVar.CQ(objBV21);
            }
            h9.c6 c6VarB4 = k67.bc_.B4(objArr, (p69.b) objBV21, bfVar);
            if (((Boolean) c6Var.getValue()).booleanValue()) {
                z17 = z11;
            }
            boolean zL7 = bfVar.L(c6VarB4);
            Object objBV22 = bfVar.BV();
            if (zL7 || objBV22 == bsVar2) {
                objBV22 = new d54.cd(c6VarB4, (byte) 20);
                bfVar.CQ(objBV22);
            }
            if (k7.S(z17, (p69.b) objBV22, bfVar)) {
                z18 = ((Boolean) dqVar.getValue()).booleanValue() ? false : true;
            }
            if (z14 && ((Boolean) c6Var.getValue()).booleanValue()) {
                z19 = z11;
            }
            k47.cl.B(crVar, z19, wVar, bfVar, ((i110 << 6) & 896) | 6);
            g3.j jVarC = k47.f0.C(wVar, bfVar, i143);
            if (z8) {
                jVarC = null;
            }
            boolean zL8 = bfVar.L(jVarC) | bfVar.L(rmVar) | bfVar.L(rmVar2) | bfVar.L(jVarBF);
            Object objBV23 = bfVar.BV();
            byte b44 = 0;
            if (zL8 || objBV23 == bsVar2) {
                if (jVarC != null) {
                    rmVar = rmVar == null ? jVarC : new rm(jVarC, rmVar, b44);
                }
                if (rmVar != null) {
                    rmVar2 = rmVar2 == null ? rmVar : new rm(rmVar, rmVar2, b44);
                }
                if (rmVar2 != null) {
                    jVarBF = jVarBF == null ? rmVar2 : new rm(rmVar2, jVarBF, b44);
                }
                bfVar.CQ(jVarBF);
                objBV23 = jVarBF;
            }
            g3.j jVar2 = (g3.j) objBV23;
            Object objBV24 = bfVar.BV();
            if (objBV24 == bsVar2) {
                objBV24 = new h9.cj(null, h9.bs.CH);
                bfVar.CQ(objBV24);
            }
            h9.c6 c6Var2 = (h9.c6) objBV24;
            Object objBV25 = bfVar.BV();
            if (objBV25 == bsVar2) {
                objBV25 = new d1(c6Var2, b44);
                bfVar.CQ(objBV25);
            }
            p69.j jVar3 = (p69.j) objBV25;
            Object objBV26 = bfVar.BV();
            if (objBV26 == bsVar2) {
                objBV26 = new e00.ck(c6Var2, (byte) 23);
                bfVar.CQ(objBV26);
            }
            k26.b4.C(wVar, dlVar, bVar8, (p69.b) objBV26, bfVar, ((i108 << 3) & 896) | i143 | 3072 | ((i107 >> 12) & 112));
            long jC0 = j93.b4.B(bfVar).C0();
            Object[] objArr2 = {wVar};
            boolean zL9 = bfVar.L(c6VarBS5) | (i143 == 4);
            Object objBV27 = bfVar.BV();
            if (zL9 || objBV27 == bsVar2) {
                objBV27 = new e27.c(c6VarBS5, wVar, (byte) 6);
                bfVar.CQ(objBV27);
            }
            h9.c6 c6VarB5 = k67.bc_.B4(objArr2, (p69.b) objBV27, bfVar);
            boolean zK = bfVar.K(jC0) | bfVar.M(((Boolean) c6VarB5.getValue()).booleanValue()) | bfVar.L(bhVar);
            int i144 = (i107 & 458752) ^ 196608;
            d5.dl dlVar2 = dlVar;
            if (i144 <= 131072 || !bfVar.L(dlVar2)) {
                z20 = (i107 & 196608) == 131072;
            }
            boolean z26 = z20 | zK;
            Object objBV28 = bfVar.BV();
            if (z26 || objBV28 == bsVar2) {
                if (((Boolean) c6VarB5.getValue()).booleanValue()) {
                    e00.ck ckVar = new e00.ck(c6Var2, (byte) 24);
                    d5.dj djVar = new d5.dj(dlVar2, (byte) 3);
                    n4.bh bhVar2 = k47.h.B;
                    wVarH = k0.l.H(wVarH, new d5.b2((Object) ckVar, (Object) djVar, (Object) bhVar, jC0, (byte) 17));
                }
                bfVar.CQ(wVarH);
                objBV28 = wVarH;
            }
            j6.w wVar5 = (j6.w) objBV28;
            Object objBV29 = bfVar.BV();
            if (objBV29 == bsVar2) {
                objBV29 = new e00.ck(c6Var2, (byte) 25);
                bfVar.CQ(objBV29);
            }
            p69.b bVar9 = (p69.b) objBV29;
            boolean z27 = true;
            if ((i144 <= 131072 || !bfVar.L(dlVar2)) && (i107 & 196608) != 131072) {
                z27 = false;
            }
            Object objBV30 = bfVar.BV();
            if (z27 || objBV30 == bsVar2) {
                objBV30 = new d5.dj(dlVar2, (byte) 4);
                bfVar.CQ(objBV30);
            }
            j6.w wVarD = k47.f0.D(wVar, bVar9, (p69.b) objBV30, bfVar, i143 | 48);
            Object objBV31 = bfVar.BV();
            if (objBV31 == bsVar2) {
                objBV31 = new e00.ck(c6Var2, (byte) 26);
                bfVar.CQ(objBV31);
            }
            j6.w wVarBC = k26.b0.BC(bsVarH, i24, (p69.b) objBV31, bfVar, ((i108 >> 6) & 112) | 384);
            Object objBV32 = bfVar.BV();
            if (objBV32 == bsVar2) {
                objBV32 = new e00.ck(c6Var2, (byte) 27);
                bfVar.CQ(objBV32);
            }
            j6.w wVarCB = b0.c.CB((p69.b) objBV32, dlVar2, bfVar, ((i107 >> 9) & 896) | 54);
            boolean z28 = (i106 & 7168) == 2048;
            Object objBV33 = bfVar.BV();
            if (z28 || objBV33 == bsVar2) {
                objBV33 = new d2(gVar4, (byte) 0);
                bfVar.CQ(objBV33);
            }
            g3.d dVar4 = (g3.d) objBV33;
            boolean z29 = (i106 & 458752) == 131072;
            Object objBV34 = bfVar.BV();
            if (z29 || objBV34 == bsVar2) {
                objBV34 = new d2(bVar4, (byte) 1);
                bfVar.CQ(objBV34);
            }
            g3.d dVar5 = (g3.d) objBV34;
            if ((i107 & 29360128) != 8388608) {
                z21 = false;
                if ((i107 & 16777216) != 0 && bfVar.L(bgVar2)) {
                    z21 = true;
                }
            } else {
                z21 = true;
            }
            Object objBV35 = bfVar.BV();
            if (z21 || objBV35 == bsVar2) {
                objBV35 = bgVar2 != null ? new d2(bgVar2, (byte) 2) : null;
                bfVar.CQ(objBV35);
            }
            g3.d dVar6 = (g3.d) objBV35;
            g3.d dVar7 = dVarB1;
            g3.d dVar8 = dVar3;
            boolean zL10 = bfVar.L(dVar7) | bfVar.L(dVar8) | bfVar.L(dVar6) | bfVar.L(dVar4) | bfVar.L(dVar5) | ((i106 & 3670016) == 1048576);
            Object objBV36 = bfVar.BV();
            if (zL10 || objBV36 == bsVar2) {
                objBV36 = k7.B4(k7.B4(k7.B4(k7.B4(k7.B4(k7.B4(dVar5, dVar7), dVar8), dVar6), dVar4), crVar.L), dVar);
                bfVar.CQ(objBV36);
            }
            h9.j.C(g8.cw.B.B(klVar.N), i9.k.G(-518139374, new cc(z, bVar, z8, z10, z18, klVar, i24, z15, wVar2, l2Var, wVar, bVar5, gVar6, b2Var, bVar3, gVar5, gVar, wVar4, gVar3, wVar3, bVar2, z11, (g3.d) objBV36, bsVarH, jVar3, crVar, jVar2, dlVar, gVar8, dqVar, str5, str, i, str3, str4, z12, str2, c6VarB4, jVar, c8Var, bVar7, c6Var2, wVarBC, wVarCB, wVarD, wVar5, gVar7, c6Var), bfVar), bfVar, 56);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final k67.bg bgVar3 = bgVar2;
            ctVarB5.J(new p69.j() { // from class: e32.d3
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i39 | 1);
                    int iC3 = h9.j.C2(i100);
                    int iC4 = h9.j.C2(i101);
                    int iC5 = h9.j.C2(i102);
                    int iC6 = h9.j.C2(i103);
                    g4.J(wVar, str, gVar, gVar2, bVar, b2Var, z, wVar2, gVar3, wVar3, bVar2, bVar3, set, gVar4, wVar4, bVar4, dVar, z8, str2, gVar5, gVar6, z10, bVar5, bVar6, z11, bsVar, klVar, i, str3, str4, z12, c8Var, str5, gVar7, bVar7, dlVar, gVar8, bgVar3, l2Var, dVar2, z13, bVar8, jVar, i24, z14, z15, (h9.m) obj, iC2, iC3, iC4, iC5, iC6, i104, i105);
                    return p51.b2.B;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    public static final void K(final k0 k0Var, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-650391768);
        int iH4 = g51.d.H4(bfVar, k0Var, i, i);
        if (g51.d.J9(bfVar, iH4)) {
            j77.dl dlVar = k0Var.PW;
            final byte b = 0;
            if (dlVar != null) {
                if (!k0Var.XM() || dlVar.PG() || dlVar.PH()) {
                    dlVar = null;
                }
                if (dlVar != null) {
                    if ((iH4 & 14) != 4) {
                        z = false;
                        if ((iH4 & 8) != 0 && bfVar.N(k0Var)) {
                            z = true;
                        }
                    } else {
                        z = true;
                    }
                    j77.d4.C(dlVar, (p69.g) g51.r.C(bfVar, z, new cg(k0Var, b)), bfVar, 8);
                }
                ctVarB5.F = jVar;
            }
            ctVarB5 = bfVar.B5();
            if (ctVarB5 != null) {
                jVar = new p69.j() { // from class: e32.cf
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i24 = i;
                        k0 k0Var2 = k0Var;
                        h9.m mVar2 = (h9.m) obj;
                        ((Integer) obj2).intValue();
                        switch (b44) {
                            case 0:
                                g4.K(k0Var2, mVar2, h9.j.C2(i24 | 1));
                                break;
                            default:
                                g4.K(k0Var2, mVar2, h9.j.C2(i24 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
                ctVarB5.F = jVar;
            }
            return;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: e32.cf
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    k0 k0Var2 = k0Var;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).intValue();
                    switch (b410) {
                        case 0:
                            g4.K(k0Var2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            g4.K(k0Var2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void L(mg mgVar, j6.w wVar, j6.w wVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1685467619);
        int iBN = g51.d.BN(bfVar, wVar2, i, 4, g51.d.V(bfVar, wVar, i, g51.d.F(bfVar, mgVar, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            WeakHashMap weakHashMap = e4.f4.B4;
            e4.f fVar = e4.cx.F(bfVar).H;
            p69.k kVar = (p69.k) g51.r.C(bfVar, g51.r.D(iBN, 4) | bfVar.L(fVar), new bs7(mgVar, fVar, (byte) 29));
            wVar2 = j6.s.CF;
            g51.h.B(bfVar, e4.dn.H(m1.x.P(wVar2, kVar).TS(wVar), 1.0f), e4.z.D(j6.c.CF, false));
            h0.ct.B1(0, mgVar.H, bfVar, true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e00.j9((Object) mgVar, (Object) wVar, (Object) wVar2, i, (byte) 19);
        }
    }

    public static final void M(k0 k0Var, p69.b bVar, p69.b bVar2, p69.b bVar3, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1596735847);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(k0Var) : bfVar.N(k0Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(bVar2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(bVar3) ? 2048 : 1024;
        }
        if (bfVar.C1((i24 & 1171) != 1170, i24 & 1)) {
            k47.bv bvVar = (k47.bv) bVar.invoke();
            j4.l lVarB = j4.k.B();
            p69.g gVarG = lVarB != null ? lVarB.G() : null;
            j4.l lVarC = j4.k.C(lVarB);
            try {
                g59.b2[] b2VarArr = {g04.b.BF("action", bvVar), new g59.b2("replyInFlight", Boolean.valueOf(k0Var.Z3())), new g59.b2("researching", Boolean.valueOf(k0Var.Z4())), new g59.b2("backgroundWork", Boolean.valueOf(k0Var.S5().D7())), new g59.b2("sendWhileReplying", (Boolean) bVar2.invoke()), new g59.b2("textEmpty", (Boolean) bVar3.invoke())};
                j4.k.F(lVarB, lVarC, gVarG);
                boolean zN = bfVar.N(b2VarArr);
                Object objBV = bfVar.BV();
                if (zN || objBV == h9.l.B) {
                    objBV = new c73.b(b2VarArr, null, (byte) 28);
                    bfVar.CQ(objBV);
                }
                h9.j.L(bfVar, bvVar, (p69.j) objBV);
            } catch (Throwable th) {
                j4.k.F(lVarB, lVarC, gVarG);
                throw th;
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.dd(k0Var, bVar, bVar2, bVar3, false, i, (byte) 18);
        }
    }

    public static final void N(p69.j jVar, String str, boolean z, List list, boolean z8, h9.m mVar, int i, int i24) {
        h9.ct ctVarB5;
        cd cdVar;
        i9.d dVarG;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-466595867);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.N(jVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.L(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.M(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i39 |= (i & 4096) == 0 ? bfVar.L(list) : bfVar.N(list) ? 2048 : 1024;
        }
        int i100 = i24 & 16;
        if (i100 != 0) {
            i39 |= 24576;
        } else if ((i & 24576) == 0) {
            i39 |= bfVar.M(z8) ? 16384 : 8192;
        }
        if (bfVar.C1((i39 & 9363) != 9362, i39 & 1)) {
            if (i100 != 0) {
                z8 = false;
            }
            if (z8) {
                bfVar.CD(-1722023108);
                k67.d6.C(bfVar, 0);
            } else {
                bfVar.CD(-1843086691);
            }
            bfVar.Z(false);
            if (((Boolean) ((p69.b) bfVar.Q(j93.br.C)).invoke()).booleanValue()) {
                bfVar.CD(-1842973603);
                bfVar.Z(false);
                if (jVar == null) {
                    bfVar.CD(-1842937334);
                    bfVar.Z(false);
                    dVarG = null;
                } else {
                    bfVar.CD(-1842937333);
                    dVarG = i9.k.G(1961058173, new d45.bv((Object) str, z8, (p51.d) jVar, (byte) 1), bfVar);
                    bfVar.Z(false);
                }
                B(dVarG, z, null, list, z8 ? N : P, R, z8 ? null : Q, bfVar, ((i39 >> 3) & 112) | 196608 | (i39 & 7168), 4);
            } else {
                bfVar.CD(-1843041834);
                B(jVar, z, null, list, null, null, null, bfVar, (i39 & 7168) | (i39 & 14) | ((i39 >> 3) & 112), 116);
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    cdVar = new cd(jVar, str, z, list, z8, i, i24, (byte) 0);
                }
            }
            ctVarB5.F = cdVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            cdVar = new cd(jVar, str, z, list, z8, i, i24, (byte) 1);
            ctVarB5.F = cdVar;
        }
    }

    public static final void P(boolean z, boolean z8, p69.j jVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(232416813);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.M(z) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.M(z8) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(jVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            Boolean boolValueOf = Boolean.valueOf(z);
            Boolean boolValueOf2 = Boolean.valueOf(z8);
            boolean z10 = ((i24 & 14) == 4) | ((i24 & 896) == 256) | ((i24 & 112) == 32);
            Object objBV = bfVar.BV();
            if (z10 || objBV == h9.l.B) {
                objBV = new ch(jVar, z, z8);
                bfVar.CQ(objBV);
            }
            h9.j.G(boolValueOf, boolValueOf2, jVar, (p69.g) objBV, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cj(z, z8, jVar, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x011a  */
    public static final void Q(final boolean z, final boolean z8, final boolean z10, final p69.b bVar, final k47.br brVar, final boolean z11, final boolean z12, final boolean z13, h9.m mVar, final int i) {
        h0.f4 f4VarQ;
        String str;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(799088092);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.M(z) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.M(z8) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.M(z10) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(bVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.L(brVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i24 |= bfVar.M(z11) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i24 |= bfVar.M(z12) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i24 |= bfVar.M(z13) ? 8388608 : 4194304;
        }
        if (bfVar.C1((4793491 & i24) != 4793490, i24 & 1)) {
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140b96, bfVar);
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140b90, bfVar);
            String strS3 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140b98, bfVar);
            String strS4 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140b95, bfVar);
            if (((k67.t) bfVar.Q(k67.dp.C)).B) {
                bfVar.CD(-875452746);
                f4VarQ = k47.b0.T(bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-875450980);
                h9.b0 b0Var = k47.bt.B;
                f4VarQ = h0.fz.Q(((k47.bs) bfVar.Q(b0Var)).F(bfVar), ((k47.bs) bfVar.Q(b0Var)).J(bfVar), 0L, 0L, bfVar, 24576, 12);
                bfVar.Z(false);
            }
            if (z12) {
                str = strS;
                if (z) {
                    str = null;
                }
            } else {
                str = null;
            }
            int i39 = i24;
            boolean zL = bfVar.L(strS) | ((458752 & i24) == 131072) | ((i39 & 896) == 256) | bfVar.L(strS2) | ((29360128 & i39) == 8388608) | bfVar.L(strS3);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = new cs(z11, strS, z10, strS2, z13, strS3);
                bfVar.CQ(objBV);
            }
            k47.b0.L(z, z8, strS4, bVar, n1.x.C(j6.s.CF, false, (p69.g) objBV), f4VarQ, str, null, brVar, bfVar, (i39 & 7294) | ((i24 << 12) & 234881024), 128);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: e32.ct
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    g4.Q(z, z8, z10, bVar, brVar, z11, z12, z13, (h9.m) obj, iC2);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void R(int i, int i24, h9.m mVar, p69.b bVar, boolean z, boolean z8) {
        j6.w wVarT;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(158526744);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.N(bVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.M(z) ? 32 : 16;
        }
        int i100 = i24 & 4;
        if (i100 != 0) {
            i39 |= 384;
        } else if ((i & 384) == 0) {
            i39 |= bfVar.M(z8) ? 256 : 128;
        }
        if (bfVar.C1((i39 & 147) != 146, i39 & 1)) {
            if (i100 != 0) {
                z8 = true;
            }
            k67.dn dnVar = (k67.dn) bfVar.Q(k67.dp.B);
            String strQ = dnVar != null ? dnVar.C : null;
            if (strQ == null) {
                strQ = d37.b5.Q(bfVar, 2020353277, R.string._0_resource_name_obfuscated_res_0x7f140b9b, bfVar, false);
            } else {
                bfVar.CD(2020351975);
                bfVar.Z(false);
            }
            h9.b7 b7Var = lp.B;
            bfVar.CD(332060142);
            lq lqVar = (lq) bfVar.Q(lp.G);
            if (lqVar == null) {
                bfVar.Z(false);
                wVarT = j6.s.CF;
            } else {
                d2.dr drVar = lqVar.B;
                d2.dq dqVarP = drVar.P("composer stop", bfVar, 6);
                d2.v vVar = lqVar.C;
                Object objBV = bfVar.BV();
                if (objBV == h9.l.B) {
                    objBV = new d2.d2((byte) 1);
                    bfVar.CQ(objBV);
                }
                wVarT = d2.dr.T(drVar, dqVarP, vVar, (d2.bn) objBV, null, 88);
                bfVar.Z(false);
            }
            int i101 = i39 << 6;
            k47.b0.M((i101 & 896) | ((i39 >> 3) & 14) | (i101 & 57344), 0, bfVar, wVarT, strQ, bVar, z, z8);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cn(bVar, z, z8, i, i24);
        }
    }

    public static final void S(p69.b bVar, p69.g gVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-23440441);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(bVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(gVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            String str = (String) bVar.invoke();
            boolean zL = bfVar.L(str) | ((i24 & 112) == 32);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = new c63.f(str, gVar, (byte) 2);
                bfVar.CQ(objBV);
            }
            h9.j.H(str, gVar, (p69.g) objBV, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d54.gj(bVar, gVar, i, (byte) 1);
        }
    }

    public static final void T(h9.bm bmVar, i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2005488263);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(bmVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(dVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            dVar.invoke(new o6.h(((o6.d) bfVar.Q(m4.cm.H)).D1(((h9.cf) bmVar).N())), bfVar, Integer.valueOf(i24 & 112));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d54.j2(bmVar, dVar, i, (byte) 29);
        }
    }

    public static final j6.w V(j6.w wVar, p69.b bVar, p69.b bVar2, h9.m mVar) {
        h9.c6 c6VarBS = h9.j.BS(bVar, mVar);
        h9.c6 c6VarBS2 = h9.j.BS(bVar2, mVar);
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(c6VarBS) | bfVar.L(c6VarBS2);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new b20(c6VarBS, c6VarBS2, (byte) 1);
            bfVar.CQ(objBV);
        }
        return l8.bd.C(wVar, p51.b2.B, (PointerInputEventHandler) objBV);
    }

    public static final h9.dq W(k0 k0Var, p69.b bVar, h9.m mVar) {
        boolean zL = ((h9.bf) mVar).L(k0Var);
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (zL || objBV == bsVar) {
            j4.l lVarB = j4.k.B();
            p69.g gVarG = lVarB != null ? lVarB.G() : null;
            j4.l lVarC = j4.k.C(lVarB);
            try {
                Boolean boolValueOf = Boolean.valueOf(k0Var.TW());
                j4.k.F(lVarB, lVarC, gVarG);
                objBV = h9.j.BH(boolValueOf);
                bfVar.CQ(objBV);
            } catch (Throwable th) {
                j4.k.F(lVarB, lVarC, gVarG);
                throw th;
            }
        }
        h9.c6 c6Var = (h9.c6) objBV;
        boolean zN = bfVar.N(k0Var) | bfVar.L(c6Var);
        Object objBV2 = bfVar.BV();
        if (zN || objBV2 == bsVar) {
            objBV2 = new g3(k0Var, c6Var, bVar, null);
            bfVar.CQ(objBV2);
        }
        h9.j.L(bfVar, k0Var, (p69.j) objBV2);
        boolean zL2 = bfVar.L(k0Var);
        Object objBV3 = bfVar.BV();
        if (zL2 || objBV3 == bsVar) {
            objBV3 = h9.dl.C(new e19.d1(c6Var, k0Var, (byte) 1));
            bfVar.CQ(objBV3);
        }
        return (h9.dq) objBV3;
    }

    public static final j6.w X(j6.s sVar, p69.b bVar, float f) {
        return m1.x.P(sVar, new d72.l1(f, (Object) bVar, (Object) new p70.b5(), (byte) 1));
    }

    public static final long Z(long j, int i) {
        if (!o6.b.G(j)) {
            return j;
        }
        int iL = o6.b.L(j) - i;
        int iN = o6.b.N(j);
        if (iL >= iN) {
            iN = iL;
        }
        return o6.b.C(j, 0, 0, 0, iN, 7);
    }

    /* JADX WARN: Code duplicated, block: B:656:0x074a  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:870:0x0966  */
    /* JADX WARN: Code duplicated, block: B:904:0x09db  */
    public static final void F(final k0 k0Var, final boolean z, final boolean z8, final p69.b bVar, final p69.b bVar2, final p69.b bVar3, final p69.b bVar4, final p69.b bVar5, final p69.b bVar6, final p69.b bVar7, final p69.g gVar, final p69.b bVar8, final x xVar, final p69.k kVar, final p69.j jVar, final mg mgVar, final p69.j jVar2, final boolean z10, final p69.j jVar3, final boolean z11, final p69.j jVar4, final p69.k kVar2, final p69.j jVar5, final p69.b bVar9, final boolean z12, final p69.b bVar10, final p69.b bVar11, final p69.b bVar12, final String str, final p69.b bVar13, final p69.b bVar14, final p69.b bVar15, final p69.j jVar6, final p69.j jVar7, final p69.b bVar16, final p69.b bVar17, final p69.b bVar18, final boolean z13, final boolean z14, final e33.b bVar19, final q9 q9Var, final p69.g gVar2, final p69.g gVar3, final boolean z15, final j6.w wVar, final j6.w wVar2, final p69.k kVar3, final k51.bz bzVar, final p69.j jVar8, final p69.j jVar9, final String str2, final pf pfVar, final p69.j jVar10, final p69.j jVar11, final p69.k kVar4, final boolean z16, final p69.k kVar5, final p69.b bVar20, final p69.j jVar12, final p69.m mVar, final p69.k kVar6, final j6.w wVar3, final c cVar, final c cVar2, final l8 l8Var, final int i, final md mdVar, final boolean z17, final p69.b bVar21, final p69.b bVar22, final List list, final p69.b bVar23, final p69.g gVar4, final p69.g gVar5, final p69.b bVar24, final k47.c0 c0Var, final p69.b bVar25, final p69.b bVar26, final k1.b2 b2Var, final k61.cp cpVar, final p69.g gVar6, final p69.g gVar7, final p69.b bVar27, final p69.b bVar28, final p69.b bVar29, final p69.g gVar8, final p69.g gVar9, final d5.dl dlVar, final p69.g gVar10, final k67.bg bgVar, final l2 l2Var, final kv kvVar, final k47.br brVar, final p69.j jVar13, final j77.f3 f3Var, final ks ksVar, h9.m mVar2, final int i24, final int i39, final int i100, final int i101, final int i102, final int i103, final int i104, final int i105, final int i106, final int i107, final int i108, final int i109, final int i110, final int i111) {
        int i112;
        int i113;
        int i114;
        int i115;
        int i116;
        int i117;
        int i118;
        boolean z18;
        boolean z19;
        int i119;
        int i120;
        h9.bf bfVar = (h9.bf) mVar2;
        bfVar.CG(1347756099);
        int i121 = i24;
        if ((i24 & 6) == 0) {
            i121 = i24 | ((i24 & 8) == 0 ? bfVar.L(k0Var) : bfVar.N(k0Var) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i121 |= bfVar.M(z) ? 32 : 16;
        }
        int i122 = i108 & 4;
        if (i122 != 0) {
            i121 |= 384;
        } else if ((i24 & 384) == 0) {
            i121 |= bfVar.M(z8) ? 256 : 128;
        }
        int i123 = i108 & 8;
        if (i123 != 0) {
            i121 |= 3072;
        } else if ((i24 & 3072) == 0) {
            i121 |= bfVar.N(bVar) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i121 |= bfVar.N(bVar2) ? 16384 : 8192;
        }
        if ((i24 & 196608) == 0) {
            int i124 = 65536;
            if ((i108 & 32) == 0 && bfVar.N(bVar3)) {
                i124 = 131072;
            }
            i121 |= i124;
        }
        int i125 = i108 & 64;
        if (i125 != 0) {
            i121 |= 1572864;
        } else if ((i24 & 1572864) == 0) {
            i121 |= bfVar.N(bVar4) ? 1048576 : 524288;
        }
        int i126 = i108 & 128;
        if (i126 != 0) {
            i121 |= 12582912;
        } else if ((i24 & 12582912) == 0) {
            i121 |= bfVar.N(bVar5) ? 8388608 : 4194304;
        }
        if ((i24 & 100663296) == 0) {
            i121 |= bfVar.N(bVar6) ? 67108864 : 33554432;
        }
        if ((i24 & 805306368) == 0) {
            if ((i108 & 512) == 0) {
                i120 = bfVar.N(bVar7) ? 536870912 : 268435456;
            }
            i121 |= i120;
        }
        int i127 = i108 & 1024;
        if (i127 != 0) {
            i112 = i39 | 6;
        } else {
            i112 = i39;
            if ((i39 & 6) == 0) {
                i112 = i39 | (bfVar.N(gVar) ? 4 : 2);
            }
        }
        int i128 = i108 & 2048;
        if (i128 != 0) {
            i112 |= 48;
        } else if ((i39 & 48) == 0) {
            i112 |= bfVar.N(bVar8) ? 32 : 16;
        }
        int i129 = i108 & 4096;
        if (i129 != 0) {
            i112 |= 384;
        } else if ((i39 & 384) == 0) {
            i112 |= (i39 & 512) == 0 ? bfVar.L(xVar) : bfVar.N(xVar) ? 256 : 128;
        }
        int i130 = i108 & 8192;
        if (i130 != 0) {
            i112 |= 3072;
        } else if ((i39 & 3072) == 0) {
            i112 |= bfVar.N(kVar) ? 2048 : 1024;
        }
        if ((i39 & 24576) == 0) {
            i112 |= bfVar.N(jVar) ? 16384 : 8192;
        }
        int i131 = i108 & 32768;
        if (i131 != 0) {
            i112 |= 196608;
        } else if ((i39 & 196608) == 0) {
            i112 |= bfVar.L(mgVar) ? 131072 : 65536;
        }
        int i132 = i108 & 65536;
        if (i132 != 0) {
            i112 |= 1572864;
        } else if ((i39 & 1572864) == 0) {
            i112 |= bfVar.N(jVar2) ? 1048576 : 524288;
        }
        int i133 = i108 & 131072;
        if (i133 != 0) {
            i112 |= 12582912;
        } else if ((i39 & 12582912) == 0) {
            i112 |= bfVar.M(z10) ? 8388608 : 4194304;
        }
        if ((i39 & 100663296) == 0) {
            i112 |= bfVar.N(jVar3) ? 67108864 : 33554432;
        }
        int i134 = i108 & 524288;
        if (i134 != 0) {
            i112 |= 805306368;
        } else if ((i39 & 805306368) == 0) {
            i112 |= bfVar.M(z11) ? 536870912 : 268435456;
        }
        int i135 = i108 & 1048576;
        if (i135 != 0) {
            i113 = i100 | 6;
        } else {
            i113 = i100;
            if ((i100 & 6) == 0) {
                i113 = i100 | (bfVar.N(jVar4) ? 4 : 2);
            }
        }
        int i136 = i108 & 2097152;
        if (i136 != 0) {
            i113 |= 48;
        } else if ((i100 & 48) == 0) {
            i113 |= bfVar.N(kVar2) ? 32 : 16;
        }
        int i137 = i108 & 4194304;
        if (i137 != 0) {
            i113 |= 384;
        } else if ((i100 & 384) == 0) {
            i113 |= bfVar.N(jVar5) ? 256 : 128;
        }
        int i138 = i108 & 8388608;
        if (i138 != 0) {
            i113 |= 3072;
        } else if ((i100 & 3072) == 0) {
            i113 |= bfVar.N(bVar9) ? 2048 : 1024;
        }
        if ((i100 & 24576) == 0) {
            i113 |= bfVar.M(z12) ? 16384 : 8192;
        }
        int i139 = i108 & 33554432;
        if (i139 != 0) {
            i113 |= 196608;
        } else if ((i100 & 196608) == 0) {
            i113 |= bfVar.N(bVar10) ? 131072 : 65536;
        }
        if ((i100 & 1572864) == 0) {
            int i140 = 524288;
            if ((i108 & 67108864) == 0 && bfVar.N(bVar11)) {
                i140 = 1048576;
            }
            i113 |= i140;
        }
        int i141 = i108 & 134217728;
        if (i141 != 0) {
            i113 |= 12582912;
        } else if ((i100 & 12582912) == 0) {
            i113 |= bfVar.N(bVar12) ? 8388608 : 4194304;
        }
        if ((i100 & 100663296) == 0) {
            i113 |= bfVar.L(str) ? 67108864 : 33554432;
        }
        if ((i100 & 805306368) == 0) {
            i113 |= bfVar.N(bVar13) ? 536870912 : 268435456;
        }
        int i142 = i101;
        if ((i101 & 6) == 0) {
            int i143 = 2;
            if ((i108 & 1073741824) == 0 && bfVar.N(bVar14)) {
                i143 = 4;
            }
            i142 = i101 | i143;
        }
        int i144 = i109 & 1;
        if (i144 != 0) {
            i142 |= 48;
        } else if ((i101 & 48) == 0) {
            i142 |= bfVar.N(bVar15) ? 32 : 16;
        }
        if ((i101 & 384) == 0) {
            i142 |= (i101 & 512) == 0 ? bfVar.L(jVar6) : bfVar.N(jVar6) ? 256 : 128;
        }
        if ((i101 & 3072) == 0) {
            int i145 = 1024;
            if ((i109 & 4) == 0) {
                if ((i101 & 4096) == 0 ? bfVar.L(jVar7) : bfVar.N(jVar7)) {
                    i145 = 2048;
                }
            }
            i142 |= i145;
        }
        int i146 = i109 & 8;
        if (i146 != 0) {
            i142 |= 24576;
        } else if ((i101 & 24576) == 0) {
            i142 |= bfVar.N(bVar16) ? 16384 : 8192;
        }
        int i147 = i109 & 16;
        if (i147 != 0) {
            i142 |= 196608;
        } else if ((i101 & 196608) == 0) {
            i142 |= bfVar.N(bVar17) ? 131072 : 65536;
        }
        if ((i101 & 1572864) == 0) {
            i142 |= bfVar.N(bVar18) ? 1048576 : 524288;
        }
        if ((i101 & 12582912) == 0) {
            int i148 = 4194304;
            if ((i109 & 64) == 0 && bfVar.M(z13)) {
                i148 = 8388608;
            }
            i142 |= i148;
        }
        int i149 = i109 & 128;
        if (i149 != 0) {
            i142 |= 100663296;
        } else if ((i101 & 100663296) == 0) {
            i142 |= bfVar.M(z14) ? 67108864 : 33554432;
        }
        int i150 = i109 & 256;
        if (i150 != 0) {
            i142 |= 805306368;
        } else if ((i101 & 805306368) == 0) {
            i142 |= bfVar.L(bVar19) ? 536870912 : 268435456;
        }
        int i151 = i102;
        if ((i102 & 6) == 0) {
            i151 = i102 | (bfVar.L(q9Var) ? 4 : 2);
        }
        if ((i102 & 48) == 0) {
            i151 |= bfVar.N(gVar2) ? 32 : 16;
        }
        if ((i102 & 384) == 0) {
            i151 |= bfVar.N(gVar3) ? 256 : 128;
        }
        if ((i102 & 3072) == 0) {
            i151 |= bfVar.M(z15) ? 2048 : 1024;
        }
        int i152 = i109 & 8192;
        if (i152 != 0) {
            i151 |= 24576;
        } else if ((i102 & 24576) == 0) {
            i151 |= bfVar.L(wVar) ? 16384 : 8192;
        }
        int i153 = i109 & 16384;
        if (i153 != 0) {
            i151 |= 196608;
        } else if ((i102 & 196608) == 0) {
            i151 |= bfVar.L(wVar2) ? 131072 : 65536;
        }
        int i154 = i109 & 32768;
        if (i154 != 0) {
            i151 |= 1572864;
        } else if ((i102 & 1572864) == 0) {
            i151 |= bfVar.N(kVar3) ? 1048576 : 524288;
        }
        if ((i102 & 12582912) == 0) {
            int i155 = 4194304;
            if ((i109 & 65536) == 0 && bfVar.L(bzVar)) {
                i155 = 8388608;
            }
            i151 |= i155;
        }
        if ((i102 & 100663296) == 0) {
            int i156 = 33554432;
            if ((i109 & 131072) == 0 && bfVar.N(jVar8)) {
                i156 = 67108864;
            }
            i151 |= i156;
        }
        int i157 = i109 & 262144;
        if (i157 != 0) {
            i151 |= 805306368;
        } else if ((i102 & 805306368) == 0) {
            i151 |= bfVar.N(jVar9) ? 536870912 : 268435456;
        }
        int i158 = i109 & 524288;
        if (i158 != 0) {
            i114 = i103 | 6;
        } else {
            i114 = i103;
            if ((i103 & 6) == 0) {
                i114 = i103 | (bfVar.L(str2) ? 4 : 2);
            }
        }
        int i159 = i109 & 1048576;
        if (i159 != 0) {
            i114 |= 48;
        } else if ((i103 & 48) == 0) {
            i114 |= bfVar.L(pfVar) ? 32 : 16;
        }
        if ((i103 & 384) == 0) {
            i114 |= bfVar.N(jVar10) ? 256 : 128;
        }
        int i160 = i109 & 4194304;
        if (i160 != 0) {
            i114 |= 3072;
        } else if ((i103 & 3072) == 0) {
            i114 |= bfVar.N(jVar11) ? 2048 : 1024;
        }
        int i161 = i109 & 8388608;
        if (i161 != 0) {
            i114 |= 24576;
        } else if ((i103 & 24576) == 0) {
            i114 |= bfVar.N(kVar4) ? 16384 : 8192;
        }
        int i162 = i109 & 16777216;
        if (i162 != 0) {
            i114 |= 196608;
        } else if ((i103 & 196608) == 0) {
            i114 |= bfVar.M(z16) ? 131072 : 65536;
        }
        int i163 = i109 & 33554432;
        if (i163 != 0) {
            i114 |= 1572864;
        } else if ((i103 & 1572864) == 0) {
            i114 |= bfVar.N(kVar5) ? 1048576 : 524288;
        }
        int i164 = i109 & 67108864;
        if (i164 != 0) {
            i114 |= 12582912;
        } else if ((i103 & 12582912) == 0) {
            i114 |= bfVar.N(bVar20) ? 8388608 : 4194304;
        }
        int i165 = i109 & 134217728;
        if (i165 != 0) {
            i114 |= 100663296;
        } else if ((i103 & 100663296) == 0) {
            i114 |= bfVar.N(jVar12) ? 67108864 : 33554432;
        }
        int i166 = i109 & 268435456;
        if (i166 != 0) {
            i114 |= 805306368;
        } else if ((i103 & 805306368) == 0) {
            i114 |= bfVar.N(mVar) ? 536870912 : 268435456;
        }
        int i167 = i109 & 536870912;
        if (i167 != 0) {
            i115 = i104 | 6;
        } else {
            i115 = i104;
            if ((i104 & 6) == 0) {
                i115 = i104 | (bfVar.N(kVar6) ? 4 : 2);
            }
        }
        int i168 = i109 & 1073741824;
        if (i168 != 0) {
            i115 |= 48;
        } else if ((i104 & 48) == 0) {
            i115 |= bfVar.L(wVar3) ? 32 : 16;
        }
        int i169 = i110 & 1;
        if (i169 != 0) {
            i115 |= 384;
        } else if ((i104 & 384) == 0) {
            i115 |= bfVar.L(cVar) ? 256 : 128;
        }
        int i170 = i110 & 2;
        if (i170 != 0) {
            i115 |= 3072;
        } else if ((i104 & 3072) == 0) {
            i115 |= bfVar.L(cVar2) ? 2048 : 1024;
        }
        int i171 = i110 & 4;
        if (i171 != 0) {
            i115 |= 24576;
        } else if ((i104 & 24576) == 0) {
            i115 |= bfVar.L(l8Var) ? 16384 : 8192;
        }
        int i172 = i110 & 8;
        if (i172 != 0) {
            i115 |= 196608;
        } else if ((i104 & 196608) == 0) {
            i115 |= bfVar.J(i) ? 131072 : 65536;
        }
        int i173 = i110 & 16;
        if (i173 != 0) {
            i115 |= 1572864;
        } else if ((i104 & 1572864) == 0) {
            i115 |= bfVar.J(mdVar != null ? mdVar.ordinal() : -1) ? 1048576 : 524288;
        }
        int i174 = i110 & 32;
        if (i174 != 0) {
            i115 |= 12582912;
        } else if ((i104 & 12582912) == 0) {
            i115 |= bfVar.M(z17) ? 8388608 : 4194304;
        }
        int i175 = i110 & 64;
        if (i175 != 0) {
            i115 |= 100663296;
        } else if ((i104 & 100663296) == 0) {
            i115 |= bfVar.N(bVar21) ? 67108864 : 33554432;
        }
        int i176 = i110 & 128;
        if (i176 != 0) {
            i115 |= 805306368;
        } else if ((i104 & 805306368) == 0) {
            i115 |= bfVar.N(bVar22) ? 536870912 : 268435456;
        }
        int i177 = i110 & 256;
        if (i177 != 0) {
            i116 = i105 | 6;
        } else {
            i116 = i105;
            if ((i105 & 6) == 0) {
                i116 = i105 | ((i105 & 8) == 0 ? bfVar.L(list) : bfVar.N(list) ? 4 : 2);
            }
        }
        int i178 = i110 & 512;
        if (i178 != 0) {
            i116 |= 48;
        } else if ((i105 & 48) == 0) {
            i116 |= bfVar.N(bVar23) ? 32 : 16;
        }
        int i179 = i110 & 1024;
        if (i179 != 0) {
            i116 |= 384;
        } else if ((i105 & 384) == 0) {
            i116 |= bfVar.N(gVar4) ? 256 : 128;
        }
        int i180 = i110 & 2048;
        if (i180 != 0) {
            i116 |= 3072;
        } else if ((i105 & 3072) == 0) {
            i116 |= bfVar.N(gVar5) ? 2048 : 1024;
        }
        int i181 = i110 & 4096;
        if (i181 != 0) {
            i116 |= 24576;
        } else if ((i105 & 24576) == 0) {
            i116 |= bfVar.N(bVar24) ? 16384 : 8192;
        }
        if ((i105 & 196608) == 0) {
            i116 |= bfVar.J(c0Var.ordinal()) ? 131072 : 65536;
        }
        if ((i105 & 1572864) == 0) {
            if ((i110 & 16384) == 0) {
                i119 = bfVar.N(bVar25) ? 1048576 : 524288;
            }
            i116 |= i119;
        }
        int i182 = i110 & 32768;
        if (i182 != 0) {
            i116 |= 12582912;
        } else if ((i105 & 12582912) == 0) {
            i116 |= bfVar.N(bVar26) ? 8388608 : 4194304;
        }
        int i183 = i110 & 65536;
        if (i183 != 0) {
            i116 |= 100663296;
        } else if ((i105 & 100663296) == 0) {
            i116 |= bfVar.L(b2Var) ? 67108864 : 33554432;
        }
        int i184 = i110 & 131072;
        if (i184 != 0) {
            i116 |= 805306368;
        } else if ((i105 & 805306368) == 0) {
            i116 |= (i105 & 1073741824) == 0 ? bfVar.L(cpVar) : bfVar.N(cpVar) ? 536870912 : 268435456;
        }
        int i185 = i110 & 262144;
        if (i185 != 0) {
            i117 = i106 | 6;
        } else {
            i117 = i106;
            if ((i106 & 6) == 0) {
                i117 = i106 | (bfVar.N(gVar6) ? 4 : 2);
            }
        }
        int i186 = i110 & 524288;
        if (i186 != 0) {
            i117 |= 48;
        } else if ((i106 & 48) == 0) {
            i117 |= bfVar.N(gVar7) ? 32 : 16;
        }
        int i187 = i110 & 1048576;
        if (i187 != 0) {
            i117 |= 384;
        } else if ((i106 & 384) == 0) {
            i117 |= bfVar.N(bVar27) ? 256 : 128;
        }
        int i188 = i110 & 2097152;
        if (i188 != 0) {
            i117 |= 3072;
        } else if ((i106 & 3072) == 0) {
            i117 |= bfVar.N(bVar28) ? 2048 : 1024;
        }
        int i189 = i110 & 4194304;
        if (i189 != 0) {
            i117 |= 24576;
        } else if ((i106 & 24576) == 0) {
            i117 |= bfVar.N(bVar29) ? 16384 : 8192;
        }
        int i190 = i110 & 8388608;
        if (i190 != 0) {
            i117 |= 196608;
        } else if ((i106 & 196608) == 0) {
            i117 |= bfVar.N(gVar8) ? 131072 : 65536;
        }
        int i191 = i110 & 16777216;
        if (i191 != 0) {
            i117 |= 1572864;
        } else if ((i106 & 1572864) == 0) {
            i117 |= !bfVar.N(gVar9) ? 524288 : 1048576;
        }
        if ((i106 & 12582912) == 0) {
            i117 |= ((i110 & 33554432) == 0 && bfVar.L(dlVar)) ? 8388608 : 4194304;
        }
        int i192 = i110 & 67108864;
        if (i192 != 0) {
            i117 |= 100663296;
        } else if ((i106 & 100663296) == 0) {
            i117 |= bfVar.N(gVar10) ? 67108864 : 33554432;
        }
        int i193 = i110 & 134217728;
        if (i193 != 0) {
            i117 |= 805306368;
        } else if ((i106 & 805306368) == 0) {
            i117 |= (i106 & 1073741824) == 0 ? bfVar.L(bgVar) : bfVar.N(bgVar) ? 536870912 : 268435456;
        }
        int i194 = i110 & 268435456;
        if (i194 != 0) {
            i118 = i107 | 6;
        } else {
            i118 = i107;
            if ((i107 & 6) == 0) {
                i118 = i107 | (!bfVar.L(l2Var) ? 2 : 4);
            }
        }
        int i195 = i110 & 536870912;
        if (i195 != 0) {
            i118 |= 48;
        } else if ((i107 & 48) == 0) {
            i118 |= bfVar.L(kvVar) ? 32 : 16;
        }
        int i196 = i110 & 1073741824;
        if (i196 != 0) {
            i118 |= 384;
        } else if ((i107 & 384) == 0) {
            i118 |= bfVar.L(brVar) ? 256 : 128;
        }
        int i197 = i111 & 1;
        if (i197 != 0) {
            i118 |= 3072;
        } else if ((i107 & 3072) == 0) {
            i118 |= !bfVar.N(jVar13) ? 1024 : 2048;
        }
        if ((i107 & 24576) == 0) {
            i118 |= !((i107 & 32768) == 0 ? bfVar.L(f3Var) : bfVar.N(f3Var)) ? 8192 : 16384;
        }
        int i198 = i111 & 4;
        if (i198 != 0) {
            i118 |= 196608;
        } else if ((i107 & 196608) == 0) {
            i118 |= bfVar.L(ksVar) ? 131072 : 65536;
        }
        if ((i121 & 306783379) == 306783378 && (i112 & 306783379) == 306783378 && (i113 & 306783379) == 306783378 && (i142 & 306783379) == 306783378 && (i151 & 306783379) == 306783378 && (i114 & 306783379) == 306783378 && (i115 & 306783379) == 306783378 && (i116 & 306783379) == 306783378 && (i117 & 306783379) == 306783378) {
            z18 = (i118 & 74899) != 74898;
        }
        if (bfVar.C1(z18, i121 & 1)) {
            bfVar.C6();
            if ((i24 & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            } else {
                if (i122 != 0) {
                    z8 = false;
                }
                if (i123 != 0) {
                    bVar = null;
                }
                if ((i108 & 32) != 0) {
                    i121 &= -458753;
                    bVar3 = bVar2;
                }
                h9.bs bsVar = h9.l.B;
                byte b = 26;
                if (i125 != 0) {
                    Object objBV = bfVar.BV();
                    if (objBV == bsVar) {
                        objBV = new d37.db(b);
                        bfVar.CQ(objBV);
                    }
                    bVar4 = (p69.b) objBV;
                }
                if (i126 != 0) {
                    Object objBV2 = bfVar.BV();
                    if (objBV2 == bsVar) {
                        objBV2 = new d37.db(b);
                        bfVar.CQ(objBV2);
                    }
                    bVar5 = (p69.b) objBV2;
                }
                byte b44 = 23;
                if ((i108 & 512) != 0) {
                    if ((i121 & 14) != 4) {
                        z19 = false;
                        if ((i121 & 8) != 0 && bfVar.N(k0Var)) {
                            z19 = true;
                        }
                    } else {
                        z19 = true;
                    }
                    Object objBV3 = bfVar.BV();
                    if (z19 || objBV3 == bsVar) {
                        objBV3 = new e09.d(k0Var, (byte) 23);
                        bfVar.CQ(objBV3);
                    }
                    bVar7 = (p69.b) ((p70.m) objBV3);
                }
                if (i127 != 0) {
                    Object objBV4 = bfVar.BV();
                    if (objBV4 == bsVar) {
                        objBV4 = c3.CH;
                        bfVar.CQ(objBV4);
                    }
                    gVar = (p69.g) objBV4;
                }
                if (i128 != 0) {
                    Object objBV5 = bfVar.BV();
                    if (objBV5 == bsVar) {
                        objBV5 = new d37.db(b);
                        bfVar.CQ(objBV5);
                    }
                    bVar8 = (p69.b) objBV5;
                }
                if (i129 != 0) {
                    xVar = null;
                }
                if (i130 != 0) {
                    Object objBV6 = bfVar.BV();
                    if (objBV6 == bsVar) {
                        objBV6 = fv.CG;
                        bfVar.CQ(objBV6);
                    }
                    kVar = (p69.k) objBV6;
                }
                if (i131 != 0) {
                    mgVar = null;
                }
                if (i132 != 0) {
                    jVar2 = null;
                }
                if (i133 != 0) {
                    z10 = false;
                }
                if (i134 != 0) {
                    z11 = false;
                }
                if (i135 != 0) {
                    jVar4 = null;
                }
                if (i136 != 0) {
                    kVar2 = null;
                }
                if (i137 != 0) {
                    jVar5 = null;
                }
                if (i138 != 0) {
                    Object objBV7 = bfVar.BV();
                    if (objBV7 == bsVar) {
                        objBV7 = new d37.db(b);
                        bfVar.CQ(objBV7);
                    }
                    bVar9 = (p69.b) objBV7;
                }
                if (i139 != 0) {
                    Object objBV8 = bfVar.BV();
                    if (objBV8 == bsVar) {
                        objBV8 = new d37.db(b);
                        bfVar.CQ(objBV8);
                    }
                    bVar10 = (p69.b) objBV8;
                }
                if ((i108 & 67108864) != 0) {
                    bVar11 = bVar10;
                }
                if (i141 != 0) {
                    Object objBV9 = bfVar.BV();
                    if (objBV9 == bsVar) {
                        objBV9 = new d37.db(b);
                        bfVar.CQ(objBV9);
                    }
                    bVar12 = (p69.b) objBV9;
                }
                if ((i108 & 1073741824) != 0) {
                    bVar14 = bVar13;
                }
                if (i144 != 0) {
                    Object objBV10 = bfVar.BV();
                    if (objBV10 == bsVar) {
                        objBV10 = new e22.k((byte) 8);
                        bfVar.CQ(objBV10);
                    }
                    bVar15 = (p69.b) objBV10;
                }
                if ((i109 & 4) != 0) {
                    jVar7 = jVar6;
                }
                if (i146 != 0) {
                    bVar16 = null;
                }
                if (i147 != 0) {
                    bVar17 = null;
                }
                if ((i109 & 64) != 0) {
                    z13 = true;
                    if (bVar18 == null) {
                        z13 = false;
                    }
                }
                if (i149 != 0) {
                    z14 = false;
                }
                if (i150 != 0) {
                    bVar19 = null;
                }
                j6.w wVar4 = j6.s.CF;
                if (i152 != 0) {
                    wVar = wVar4;
                }
                if (i153 != 0) {
                    wVar2 = wVar4;
                }
                if (i154 != 0) {
                    kVar3 = null;
                }
                if ((i109 & 65536) != 0) {
                    bzVar = k51.c0.K(bfVar);
                }
                if ((i109 & 131072) != 0) {
                    jVar8 = new d45.bx((Object) k0Var, (byte) 25);
                }
                if (i157 != 0) {
                    Object objBV11 = bfVar.BV();
                    if (objBV11 == bsVar) {
                        objBV11 = new e19.w((byte) 3);
                        bfVar.CQ(objBV11);
                    }
                    jVar9 = (p69.j) objBV11;
                }
                if (i158 != 0) {
                    str2 = null;
                }
                if (i159 != 0) {
                    Object objBV12 = bfVar.BV();
                    if (objBV12 == bsVar) {
                        objBV12 = new pf();
                        bfVar.CQ(objBV12);
                    }
                    pfVar = (pf) objBV12;
                }
                if (i160 != 0) {
                    jVar11 = null;
                }
                if (i161 != 0) {
                    kVar4 = null;
                }
                if (i162 != 0) {
                    z16 = false;
                }
                if (i163 != 0) {
                    kVar5 = null;
                }
                if (i164 != 0) {
                    Object objBV13 = bfVar.BV();
                    if (objBV13 == bsVar) {
                        objBV13 = new d37.db(b);
                        bfVar.CQ(objBV13);
                    }
                    bVar20 = (p69.b) objBV13;
                }
                if (i165 != 0) {
                    jVar12 = null;
                }
                if (i166 != 0) {
                    mVar = null;
                }
                if (i167 != 0) {
                    kVar6 = null;
                }
                if (i168 == 0) {
                    wVar4 = wVar3;
                }
                if (i169 != 0) {
                    cVar = null;
                }
                if (i170 != 0) {
                    cVar2 = null;
                }
                if (i171 != 0) {
                    l8Var = null;
                }
                if (i172 != 0) {
                    i = 1;
                }
                if (i173 != 0) {
                    mdVar = null;
                }
                if (i174 != 0) {
                    z17 = false;
                }
                if (i175 != 0) {
                    Object objBV14 = bfVar.BV();
                    if (objBV14 == bsVar) {
                        objBV14 = new d37.db(b);
                        bfVar.CQ(objBV14);
                    }
                    bVar21 = (p69.b) objBV14;
                }
                if (i176 != 0) {
                    Object objBV15 = bfVar.BV();
                    if (objBV15 == bsVar) {
                        objBV15 = new e22.k((byte) 7);
                        bfVar.CQ(objBV15);
                    }
                    bVar22 = (p69.b) objBV15;
                }
                if (i177 != 0) {
                    list = p52.b9.CF;
                }
                if (i178 != 0) {
                    Object objBV16 = bfVar.BV();
                    if (objBV16 == bsVar) {
                        objBV16 = new e22.k((byte) 10);
                        bfVar.CQ(objBV16);
                    }
                    bVar23 = (p69.b) objBV16;
                }
                if (i179 != 0) {
                    Object objBV17 = bfVar.BV();
                    if (objBV17 == bsVar) {
                        objBV17 = new e22.c((byte) 18);
                        bfVar.CQ(objBV17);
                    }
                    gVar4 = (p69.g) objBV17;
                }
                if (i180 != 0) {
                    Object objBV18 = bfVar.BV();
                    if (objBV18 == bsVar) {
                        objBV18 = new e22.c((byte) 19);
                        bfVar.CQ(objBV18);
                    }
                    gVar5 = (p69.g) objBV18;
                }
                if (i181 != 0) {
                    Object objBV19 = bfVar.BV();
                    if (objBV19 == bsVar) {
                        objBV19 = new d37.db(b);
                        bfVar.CQ(objBV19);
                    }
                    bVar24 = (p69.b) objBV19;
                }
                if ((i110 & 16384) != 0) {
                    bVar25 = bVar24;
                }
                if (i182 != 0) {
                    Object objBV20 = bfVar.BV();
                    if (objBV20 == bsVar) {
                        objBV20 = new d37.db(b);
                        bfVar.CQ(objBV20);
                    }
                    bVar26 = (p69.b) objBV20;
                }
                if (i183 != 0) {
                    Object objBV21 = bfVar.BV();
                    if (objBV21 == bsVar) {
                        objBV21 = e8.l.B0(bfVar);
                    }
                    b2Var = (k1.b2) objBV21;
                }
                if (i184 != 0) {
                    cpVar = null;
                }
                if (i185 != 0) {
                    Object objBV22 = bfVar.BV();
                    if (objBV22 == bsVar) {
                        objBV22 = new e22.c((byte) 20);
                        bfVar.CQ(objBV22);
                    }
                    gVar6 = (p69.g) objBV22;
                }
                if (i186 != 0) {
                    Object objBV23 = bfVar.BV();
                    if (objBV23 == bsVar) {
                        objBV23 = new e22.c((byte) 22);
                        bfVar.CQ(objBV23);
                    }
                    gVar7 = (p69.g) objBV23;
                }
                byte b56 = 13;
                if (i187 != 0) {
                    Object objBV24 = bfVar.BV();
                    if (objBV24 == bsVar) {
                        objBV24 = new c26.b5(b56);
                        bfVar.CQ(objBV24);
                    }
                    bVar27 = (p69.b) objBV24;
                }
                if (i188 != 0) {
                    Object objBV25 = bfVar.BV();
                    if (objBV25 == bsVar) {
                        objBV25 = new e22.k((byte) 13);
                        bfVar.CQ(objBV25);
                    }
                    bVar28 = (p69.b) objBV25;
                }
                if (i189 != 0) {
                    bVar29 = null;
                }
                if (i190 != 0) {
                    Object objBV26 = bfVar.BV();
                    if (objBV26 == bsVar) {
                        objBV26 = new e22.c(b44);
                        bfVar.CQ(objBV26);
                    }
                    gVar8 = (p69.g) objBV26;
                }
                if (i191 != 0) {
                    Object objBV27 = bfVar.BV();
                    if (objBV27 == bsVar) {
                        objBV27 = new e22.c((byte) 24);
                        bfVar.CQ(objBV27);
                    }
                    gVar9 = (p69.g) objBV27;
                }
                if ((i110 & 33554432) != 0) {
                    dlVar = d5.t.B0(0, bfVar, 0, 1);
                }
                if (i192 != 0) {
                    gVar10 = null;
                }
                if (i193 != 0) {
                    bgVar = null;
                }
                if (i194 != 0) {
                    l2Var = null;
                }
                if (i195 != 0) {
                    kvVar = null;
                }
                if (i196 != 0) {
                    brVar = null;
                }
                if (i197 != 0) {
                    jVar13 = null;
                }
                if (i198 != 0) {
                    ksVar = null;
                }
                wVar3 = wVar4;
            }
            bfVar.B0();
            G(i9.k.G(-39909740, new ft(k0Var, ksVar, mgVar, kVar3, jVar, z15, f3Var, bVar8, kVar, bVar16, bVar17, jVar7, jVar6, bVar7, bVar21, bVar6, z17, z, z10, bVar19, kVar5, bVar20, bVar2, gVar, xVar, bzVar, jVar9, jVar8, kVar6, b2Var, bVar18, mVar, jVar12, cVar, cVar2, bVar29, q9Var, c0Var, bVar23, gVar5, z14, bVar10, jVar2, str2, bVar, z8, bVar27, bVar28, wVar2, wVar, pfVar, bVar11, bVar12, jVar10, jVar11, brVar, jVar13, bVar13, bVar25, bVar26, z12, kvVar, gVar8, gVar9, bVar24, mdVar, bVar22, str, list, i, dlVar, cpVar, bVar3, bVar15, bVar4, bVar5, bVar14, gVar6, gVar7, gVar4, gVar10, bgVar, l2Var, z13, l8Var, wVar3, gVar2, kVar4, z16, jVar3, jVar4, jVar5, bVar9, z11, kVar2, gVar3), bfVar), bfVar, 6);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.J(new p69.j() { // from class: e32.d4
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i24 | 1);
                    int iC3 = h9.j.C2(i39);
                    int iC4 = h9.j.C2(i100);
                    int iC5 = h9.j.C2(i101);
                    int iC6 = h9.j.C2(i102);
                    int iC7 = h9.j.C2(i103);
                    int iC8 = h9.j.C2(i104);
                    int iC9 = h9.j.C2(i105);
                    int iC10 = h9.j.C2(i106);
                    int iC11 = h9.j.C2(i107);
                    g4.F(k0Var, z, z8, bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, gVar, bVar8, xVar, kVar, jVar, mgVar, jVar2, z10, jVar3, z11, jVar4, kVar2, jVar5, bVar9, z12, bVar10, bVar11, bVar12, str, bVar13, bVar14, bVar15, jVar6, jVar7, bVar16, bVar17, bVar18, z13, z14, bVar19, q9Var, gVar2, gVar3, z15, wVar, wVar2, kVar3, bzVar, jVar8, jVar9, str2, pfVar, jVar10, jVar11, kVar4, z16, kVar5, bVar20, jVar12, mVar, kVar6, wVar3, cVar, cVar2, l8Var, i, mdVar, z17, bVar21, bVar22, list, bVar23, gVar4, gVar5, bVar24, c0Var, bVar25, bVar26, b2Var, cpVar, gVar6, gVar7, bVar27, bVar28, bVar29, gVar8, gVar9, dlVar, gVar10, bgVar, l2Var, kvVar, brVar, jVar13, f3Var, ksVar, (h9.m) obj, iC2, iC3, iC4, iC5, iC6, iC7, iC8, iC9, iC10, iC11, i108, i109, i110, i111);
                    return p51.b2.B;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:451:0x0528  */
    /* JADX WARN: Code duplicated, block: B:482:0x0597  */
    /* JADX WARN: Code duplicated, block: B:489:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:501:0x0606  */
    /* JADX WARN: Code duplicated, block: B:548:0x071e  */
    /* JADX WARN: Code duplicated, block: B:551:0x0726  */
    /* JADX WARN: Code duplicated, block: B:553:0x072d  */
    /* JADX WARN: Code duplicated, block: B:556:0x0738  */
    /* JADX WARN: Code duplicated, block: B:558:0x073f  */
    /* JADX WARN: Code duplicated, block: B:561:0x074e A[EDGE_INSN: B:561:0x074e->B:562:0x074f BREAK  A[LOOP:0: B:557:0x073d->B:638:?]] */
    /* JADX WARN: Code duplicated, block: B:564:0x0753  */
    /* JADX WARN: Code duplicated, block: B:571:0x0786  */
    /* JADX WARN: Code duplicated, block: B:574:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:577:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:580:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:584:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:588:0x080b  */
    /* JADX WARN: Code duplicated, block: B:591:0x0854  */
    /* JADX WARN: Code duplicated, block: B:592:0x0883  */
    /* JADX WARN: Code duplicated, block: B:595:0x0894  */
    /* JADX WARN: Code duplicated, block: B:598:0x08a0  */
    /* JADX WARN: Code duplicated, block: B:601:0x08a8  */
    /* JADX WARN: Code duplicated, block: B:607:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:609:0x08f8  */
    /* JADX WARN: Code duplicated, block: B:612:0x0900 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:613:0x0902  */
    /* JADX WARN: Code duplicated, block: B:617:0x0923  */
    /* JADX WARN: Code duplicated, block: B:620:0x092b  */
    /* JADX WARN: Code duplicated, block: B:622:0x093e  */
    /* JADX WARN: Code duplicated, block: B:625:0x094f  */
    /* JADX WARN: Code duplicated, block: B:627:0x0958  */
    /* JADX WARN: Code duplicated, block: B:629:0x0960  */
    /* JADX WARN: Code duplicated, block: B:636:0x074e A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:551:0x0726, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:607:0x08ce, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:620:0x092b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:627:0x0958, please report this as an issue */
    public static final void H(final k1.b2 b2Var, final rd rdVar, final p69.b bVar, final p69.b bVar2, final p69.b bVar3, final p69.b bVar4, final h9.dq dqVar, final boolean z, final p69.g gVar, final boolean z8, final p69.j jVar, final p69.j jVar2, final e36.p pVar, final boolean z10, final String str, final p69.j jVar3, final String str2, final float f, final j6.w wVar, final p69.b bVar5, final o6.h hVar, final p69.g gVar2, final pf pfVar, final boolean z11, final p69.b bVar6, final p69.b bVar7, final i9.d dVar, final i9.d dVar2, final i9.d dVar3, final i9.d dVar4, final j6.w wVar2, final j6.w wVar3, final p69.j jVar4, final mg mgVar, final Set set, final p69.b bVar8, final p69.b bVar9, final k51.bz bzVar, final p69.b bVar10, final p69.j jVar5, final int i, final n nVar, final i9.d dVar5, final p69.j jVar6, final p69.b bVar11, final boolean z12, final boolean z13, final p69.g gVar3, final boolean z14, final p69.b bVar12, final p69.b bVar13, final p69.b bVar14, final p69.b bVar15, final p69.b bVar16, final p69.j jVar7, final j77.c0 c0Var, final p69.b bVar17, final j77.bl blVar, final j77.dl dlVar, final j77.b7 b7Var, final p69.b bVar18, final j77.f9 f9Var, final boolean z15, final boolean z16, final j6.w wVar4, final j6.w wVar5, final p69.j jVar8, final p69.j jVar9, final o6.h hVar2, h9.m mVar, final int i24, final int i39, final int i100, final int i101, final int i102, final int i103, final int i104) {
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        l4 l4Var;
        Object objBV;
        boolean z21;
        ArrayList arrayList;
        boolean z22;
        k61.cp cpVar;
        p69.j jVar10;
        Object objBV2;
        h9.c6 c6Var;
        boolean z23;
        Object objBV3;
        final e4.f fVar;
        final e4.dz dzVar;
        final e4.dz dzVar2;
        final h9.c6 c6VarBS;
        final k67.d9 d9Var;
        boolean zL;
        Object objBV4;
        j6.w wVarH;
        Object objBV5;
        m3.cf cfVar;
        Object objBV6;
        m3.cf cfVar2;
        l4 l4Var2;
        boolean zN;
        Object objBV7;
        Object objBV8;
        final h9.cf cfVar3;
        boolean z24;
        int size;
        int i105;
        int i106;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1810251982);
        int i107 = i24;
        if ((i24 & 6) == 0) {
            i107 = i24 | (bfVar.L(b2Var) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i107 |= (i24 & 64) == 0 ? bfVar.L(rdVar) : bfVar.N(rdVar) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i107 |= bfVar.N(bVar) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i107 |= bfVar.N(bVar2) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i107 |= bfVar.N(bVar3) ? 16384 : 8192;
        }
        if ((i24 & 196608) == 0) {
            i107 |= bfVar.N(bVar4) ? 131072 : 65536;
        }
        if ((i24 & 1572864) == 0) {
            i107 |= bfVar.L(dqVar) ? 1048576 : 524288;
        }
        if ((i24 & 12582912) == 0) {
            i107 |= bfVar.M(z) ? 8388608 : 4194304;
        }
        if ((i24 & 100663296) == 0) {
            i107 |= bfVar.N(gVar) ? 67108864 : 33554432;
        }
        if ((i24 & 805306368) == 0) {
            i107 |= bfVar.M(z8) ? 536870912 : 268435456;
        }
        int i108 = i39;
        if ((i39 & 6) == 0) {
            i108 = i39 | (bfVar.N(jVar) ? 4 : 2);
        }
        if ((i39 & 48) == 0) {
            i108 |= bfVar.N(jVar2) ? 32 : 16;
        }
        if ((i39 & 384) == 0) {
            i108 |= bfVar.L(pVar) ? 256 : 128;
        }
        if ((i39 & 3072) == 0) {
            i108 |= bfVar.M(z10) ? 2048 : 1024;
        }
        if ((i39 & 24576) == 0) {
            i108 |= bfVar.L(str) ? 16384 : 8192;
        }
        if ((i39 & 196608) == 0) {
            i108 |= bfVar.N(jVar3) ? 131072 : 65536;
        }
        if ((i39 & 1572864) == 0) {
            i108 |= bfVar.L(str2) ? 1048576 : 524288;
        }
        if ((i39 & 12582912) == 0) {
            i108 |= bfVar.H(f) ? 8388608 : 4194304;
        }
        if ((i39 & 100663296) == 0) {
            i108 |= bfVar.L(wVar) ? 67108864 : 33554432;
        }
        if ((i39 & 805306368) == 0) {
            i108 |= bfVar.N(bVar5) ? 536870912 : 268435456;
        }
        int i109 = i100;
        if ((i100 & 6) == 0) {
            i109 = i100 | (bfVar.L(hVar) ? 4 : 2);
        }
        if ((i100 & 48) == 0) {
            i109 |= bfVar.N(gVar2) ? 32 : 16;
        }
        if ((i100 & 384) == 0) {
            i109 |= bfVar.L(pfVar) ? 256 : 128;
        }
        if ((i100 & 3072) == 0) {
            i109 |= bfVar.M(z11) ? 2048 : 1024;
        }
        if ((i100 & 24576) == 0) {
            i109 |= bfVar.N(bVar6) ? 16384 : 8192;
        }
        if ((i100 & 196608) == 0) {
            i109 |= bfVar.N(bVar7) ? 131072 : 65536;
        }
        if ((i100 & 1572864) == 0) {
            i109 |= bfVar.N(dVar) ? 1048576 : 524288;
        }
        if ((i100 & 12582912) == 0) {
            i109 |= bfVar.N(dVar2) ? 8388608 : 4194304;
        }
        if ((i100 & 100663296) == 0) {
            i109 |= bfVar.N(dVar3) ? 67108864 : 33554432;
        }
        if ((i100 & 805306368) == 0) {
            i109 |= bfVar.N(dVar4) ? 536870912 : 268435456;
        }
        int i110 = i101;
        if ((i101 & 6) == 0) {
            i110 = i101 | (bfVar.L(wVar2) ? 4 : 2);
        }
        if ((i101 & 48) == 0) {
            i110 |= bfVar.L(wVar3) ? 32 : 16;
        }
        if ((i101 & 384) == 0) {
            i110 |= bfVar.N(jVar4) ? 256 : 128;
        }
        if ((i101 & 3072) == 0) {
            i110 |= bfVar.L(mgVar) ? 2048 : 1024;
        }
        if ((i101 & 24576) == 0) {
            i110 |= (32768 & i101) == 0 ? bfVar.L(set) : bfVar.N(set) ? 16384 : 8192;
        }
        if ((i101 & 196608) == 0) {
            i110 |= bfVar.N(bVar8) ? 131072 : 65536;
        }
        if ((i101 & 1572864) == 0) {
            i110 |= bfVar.N(bVar9) ? 1048576 : 524288;
        }
        if ((i101 & 12582912) == 0) {
            i110 |= bfVar.L(bzVar) ? 8388608 : 4194304;
        }
        if ((i101 & 100663296) == 0) {
            i110 |= bfVar.N(bVar10) ? 67108864 : 33554432;
        }
        if ((i101 & 805306368) == 0) {
            i110 |= bfVar.N(jVar5) ? 536870912 : 268435456;
        }
        int i111 = i102;
        if ((i102 & 6) == 0) {
            i111 = i102 | (bfVar.J(i) ? 4 : 2);
        }
        if ((i102 & 48) == 0) {
            i111 |= bfVar.L(nVar) ? 32 : 16;
        }
        if ((i102 & 384) == 0) {
            i111 |= bfVar.N(dVar5) ? 256 : 128;
        }
        if ((i102 & 3072) == 0) {
            i111 |= (i102 & 4096) == 0 ? bfVar.L(jVar6) : bfVar.N(jVar6) ? 2048 : 1024;
        }
        if ((i102 & 24576) == 0) {
            i111 |= bfVar.N(bVar11) ? 16384 : 8192;
        }
        if ((i102 & 196608) == 0) {
            i111 |= bfVar.M(z12) ? 131072 : 65536;
        }
        if ((i102 & 1572864) == 0) {
            i111 |= bfVar.M(z13) ? 1048576 : 524288;
        }
        if ((i102 & 12582912) == 0) {
            i111 |= bfVar.N(gVar3) ? 8388608 : 4194304;
        }
        if ((i102 & 100663296) == 0) {
            i111 |= bfVar.M(z14) ? 67108864 : 33554432;
        }
        if ((i102 & 805306368) == 0) {
            i111 |= bfVar.N(bVar12) ? 536870912 : 268435456;
        }
        int i112 = i103;
        if ((i103 & 6) == 0) {
            i112 = i103 | (bfVar.N(bVar13) ? 4 : 2);
        }
        if ((i103 & 48) == 0) {
            i112 |= bfVar.N(bVar14) ? 32 : 16;
        }
        if ((i103 & 384) == 0) {
            i112 |= bfVar.N(bVar15) ? 256 : 128;
        }
        if ((i103 & 3072) == 0) {
            i112 |= bfVar.N(bVar16) ? 2048 : 1024;
        }
        if ((i103 & 24576) == 0) {
            i112 |= bfVar.N(jVar7) ? 16384 : 8192;
        }
        if ((i103 & 196608) == 0) {
            i112 |= (i103 & 262144) == 0 ? bfVar.L(c0Var) : bfVar.N(c0Var) ? 131072 : 65536;
        }
        if ((i103 & 1572864) == 0) {
            i112 |= bfVar.N(bVar17) ? 1048576 : 524288;
        }
        if ((i103 & 12582912) == 0) {
            i112 |= (i103 & 16777216) == 0 ? bfVar.L(blVar) : bfVar.N(blVar) ? 8388608 : 4194304;
        }
        if ((i103 & 100663296) == 0) {
            i112 |= (i103 & 134217728) == 0 ? bfVar.L(dlVar) : bfVar.N(dlVar) ? 67108864 : 33554432;
        }
        if ((i103 & 805306368) == 0) {
            i112 |= bfVar.L(b7Var) ? 536870912 : 268435456;
        }
        int i113 = i104;
        if ((i104 & 6) == 0) {
            i113 = i104 | (bfVar.N(bVar18) ? 4 : 2);
        }
        if ((i104 & 48) == 0) {
            i113 |= bfVar.J(f9Var.ordinal()) ? 32 : 16;
        }
        if ((i104 & 384) == 0) {
            i113 |= bfVar.M(z15) ? 256 : 128;
        }
        if ((i104 & 3072) == 0) {
            i113 |= bfVar.M(z16) ? 2048 : 1024;
        }
        if ((i104 & 24576) == 0) {
            i113 |= bfVar.L(wVar4) ? 16384 : 8192;
        }
        if ((i104 & 196608) == 0) {
            i113 |= bfVar.L(wVar5) ? 131072 : 65536;
        }
        if ((i104 & 1572864) == 0) {
            i113 |= bfVar.N(jVar8) ? 1048576 : 524288;
        }
        if ((i104 & 12582912) == 0) {
            i113 |= bfVar.N(jVar9) ? 8388608 : 4194304;
        }
        if ((i104 & 100663296) == 0) {
            i113 |= 33554432;
        }
        if ((i107 & 306783379) == 306783378 && (i108 & 306783379) == 306783378 && (i109 & 306783379) == 306783378 && (i110 & 306783379) == 306783378 && (i111 & 306783379) == 306783378 && (i112 & 306783379) == 306783378) {
            z17 = (i113 & 38347923) != 38347922;
        }
        if (bfVar.C1(z17, i107 & 1)) {
            bfVar.C6();
            if ((i24 & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            } else {
                f3.l lVar = lv.B;
                hVar2 = new o6.h(48.0f);
            }
            bfVar.B0();
            l1 l1Var = l1.CF;
            l1 l1Var2 = l1.CH;
            l1 l1Var3 = l1Var2;
            if (c0Var == null) {
                l1Var3 = l1Var;
                if (z12) {
                    l1Var3 = l1.CG;
                }
            }
            l1 l1Var4 = l1Var3;
            boolean zL2 = bfVar.L(l1Var4 != l1Var2 ? Boolean.valueOf(z) : null);
            Object objBV9 = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zL2 || objBV9 == bsVar) {
                objBV9 = Boolean.valueOf(z);
                bfVar.CQ(objBV9);
            }
            final boolean zBooleanValue = ((Boolean) objBV9).booleanValue();
            boolean z25 = l1Var4 != l1Var;
            if (z25 && !z13) {
                z18 = (c0Var != null ? c0Var.D : null) != j77.bc_.TALK_BAR;
            }
            final h9.c6 c6VarBS2 = h9.j.BS(Boolean.valueOf(z25), bfVar);
            h9.c6 c6VarBS3 = h9.j.BS(Boolean.valueOf(z14), bfVar);
            h9.c6 c6VarBS4 = h9.j.BS(bVar18, bfVar);
            h9.c6 c6VarBS5 = h9.j.BS(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1425df, bfVar), bfVar);
            if ((i112 & 234881024) != 67108864) {
                z19 = false;
                if ((i112 & 134217728) != 0 && bfVar.L(dlVar)) {
                    z19 = true;
                }
            } else {
                z19 = true;
            }
            Object objBV10 = bfVar.BV();
            if (z19 || objBV10 == bsVar) {
                objBV10 = h9.dl.C(new d37.m(dlVar, c6VarBS4, c6VarBS5, c6VarBS2, c6VarBS3, (byte) 19));
                bfVar.CQ(objBV10);
            }
            final h9.dq dqVar2 = (h9.dq) objBV10;
            if (z25 && dlVar.PC()) {
                z20 = ((Boolean) bVar12.invoke()).booleanValue() ? false : true;
            }
            Object objBV11 = bfVar.BV();
            if (objBV11 == bsVar) {
                objBV11 = h9.j.BH(null);
                bfVar.CQ(objBV11);
            }
            final h9.c6 c6Var2 = (h9.c6) objBV11;
            Object[] objArr = new Object[0];
            Object objBV12 = bfVar.BV();
            if (objBV12 == bsVar) {
                objBV12 = new e22.k((byte) 11);
                bfVar.CQ(objBV12);
            }
            int[] iArr = (int[]) j3.b.H(objArr, (p69.b) objBV12, bfVar, 48);
            Object[] objArr2 = {l1Var3};
            boolean zJ = bfVar.J(l1Var3.ordinal()) | bfVar.N(iArr);
            Object objBV13 = bfVar.BV();
            byte b = 4;
            if (zJ || objBV13 == bsVar) {
                objBV13 = new e27.c(l1Var4, iArr, b);
                bfVar.CQ(objBV13);
            }
            final int iIntValue = ((Number) j3.b.H(objArr2, (p69.b) objBV13, bfVar, 0)).intValue();
            Object objBV14 = bfVar.BV();
            if (objBV14 == bsVar) {
                objBV14 = new bf();
                bfVar.CQ(objBV14);
            }
            bf bfVar2 = (bf) objBV14;
            mg mgVar2 = null;
            if (mgVar != null && mgVar.D && !z25) {
                mgVar2 = mgVar;
            }
            if (z25 || mgVar2 != null) {
                bfVar.CD(1618089327);
                bfVar.Z(false);
            } else {
                if (mgVar != null) {
                    bfVar.CD(1618149716);
                    boolean z26 = (i110 & 7168) == 2048;
                    Object objBV15 = bfVar.BV();
                    if (z26 || objBV15 == bsVar) {
                        objBV15 = new l4(mgVar.C, mgVar, i9.k.C(-657517999, new tq(bfVar2, bVar, mgVar, b)));
                        bfVar.CQ(objBV15);
                    }
                    l4Var = (l4) objBV15;
                    bfVar.Z(false);
                } else if (jVar4 != null) {
                    bfVar.CD(1618818479);
                    o6.h hVar3 = hVar2;
                    boolean zL3 = bfVar.L(hVar3) | ((i110 & 896) == 256);
                    Object objBV16 = bfVar.BV();
                    if (zL3 || objBV16 == bsVar) {
                        objBV16 = new l4(false, null, i9.k.C(-1207049935, new tq(bfVar2, jVar4, hVar3, (byte) 5)));
                        bfVar.CQ(objBV16);
                    }
                    l4Var = (l4) objBV16;
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1619270799);
                    bfVar.Z(false);
                }
                objBV = bfVar.BV();
                if (objBV == bsVar) {
                    objBV = ss.R(bfVar);
                }
                final k61.cp cpVar2 = (k61.cp) objBV;
                if (l4Var != null) {
                    z21 = l4Var.B ? false : true;
                }
                arrayList = bzVar.G;
                if (arrayList.isEmpty()) {
                    size = arrayList.size();
                    i105 = 0;
                    do {
                        if (i105 < size) {
                            z22 = false;
                            break;
                        }
                        Object obj = arrayList.get(i105);
                        i105++;
                        i106 = ((k51.kh) obj).CJ;
                        z22 = true;
                    } while (i106 != 4);
                } else {
                    z22 = false;
                    break;
                }
                cpVar = cpVar2;
                if (jVar == null) {
                    cpVar = null;
                }
                bd.B(z21, z22, bfVar2, set, bVar9, bVar8, cpVar, rdVar.F, bfVar, 2097152 | ((i110 >> 3) & 7168) | 512 | ((i110 >> 6) & 57344) | (458752 & i110));
                jVar10 = null;
                if (l4Var == null && !z25) {
                    jVar10 = jVar8;
                }
                objBV2 = bfVar.BV();
                if (objBV2 == bsVar) {
                    objBV2 = h9.j.BH(l4Var);
                    bfVar.CQ(objBV2);
                }
                c6Var = (h9.c6) objBV2;
                j6.k kVar = j6.c.K2;
                j6.w wVarH2 = e4.dn.H(wVar4, 1.0f);
                z23 = ((i110 & 234881024) == 67108864) | ((i108 & 234881024) == 67108864) | ((i111 & 14) == 4);
                objBV3 = bfVar.BV();
                if (!z23 || objBV3 == bsVar) {
                    objBV3 = new ck(c6Var, i, wVar, bVar10, (byte) 0);
                    bfVar.CQ(objBV3);
                }
                WeakHashMap weakHashMap = e4.f4.B4;
                fVar = e4.cx.F(bfVar).D;
                dzVar = e4.cx.F(bfVar).B0;
                dzVar2 = e4.cx.F(bfVar).Z;
                c6VarBS = h9.j.BS((p69.b) objBV3, bfVar);
                d9Var = (k67.d9) bfVar.Q(k67.dd.B);
                zL = bfVar.L(fVar) | bfVar.L(dzVar) | bfVar.L(dzVar2) | bfVar.L(d9Var);
                objBV4 = bfVar.BV();
                wVarH = j6.s.CF;
                if (!zL || objBV4 == bsVar) {
                    final p70.b7 b7Var2 = new p70.b7();
                    b7Var2.CF = new e4.bq(0, 0, 0);
                    final p70.b5 b5Var = new p70.b5();
                    b5Var.CF = Integer.MAX_VALUE;
                    final p70.b5 b5Var2 = new p70.b5();
                    objBV4 = m1.x.P(e4.q.B4(wVarH, new d38.z(b7Var2, (byte) 2)), new p69.k() { // from class: e32.m8
                        /* JADX WARN: Code duplicated, block: B:8:0x0037  */
                        @Override // p69.k
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            int iMax;
                            m1.cc ccVar = (m1.cc) obj2;
                            m1.c6 c6Var3 = (m1.c6) obj3;
                            o6.b bVar19 = (o6.b) obj4;
                            if (d9Var.G()) {
                                iMax = 0;
                            } else {
                                int iB = fVar.B(ccVar);
                                e4.f2 f2Var = dzVar2;
                                if (iB == f2Var.B(ccVar) || (iMax = Math.max(dzVar.B(ccVar), f2Var.B(ccVar)) - ((e4.f2) b7Var2.CF).B(ccVar)) < 0) {
                                    iMax = 0;
                                }
                            }
                            long jC = bVar19.B;
                            int iL = o6.b.L(jC) - iMax;
                            p70.b5 b5Var3 = b5Var;
                            boolean z27 = Math.max(b5Var3.CF, o6.b.N(jC)) < iL - ccVar.BX(4.0f);
                            if (iMax > 0 && o6.b.G(jC) && z27 && !((Boolean) ((p69.b) c6VarBS.getValue()).invoke()).booleanValue()) {
                                jC = o6.b.C(bVar19.B, 0, 0, 0, iL, 7);
                            }
                            m1.d2 d2VarBM = c6Var3.BM(jC);
                            boolean zBP = ccVar.BP();
                            p70.b5 b5Var4 = b5Var2;
                            if (zBP) {
                                b5Var4.CF = d2VarBM.CG;
                            } else {
                                b5Var3.CF = Math.max(d2VarBM.CG, b5Var4.CF);
                            }
                            return ccVar.C7(d2VarBM.CF, d2VarBM.CG, p52.bb.CF, new d98.ck(d2VarBM, (byte) 6));
                        }
                    });
                    bfVar.CQ(objBV4);
                }
                g51.h.B(bfVar, wVarH2.TS((j6.w) objBV4), e4.b5.B(e4.q.D, kVar, bfVar, 48));
                if (jVar10 != null) {
                    bfVar.CD(-190207980);
                    t6.b8.H(jVar10, bfVar, d37.b5.L(j6.c.CF, false, bfVar, e4.dn.H(e4.dn.B4(e4.q.B8(wVarH, lv.G, 0.0f, 2), 0.0f, d98.fq.B((Number) bfVar.Q(j93.d2.B), 768.0f, 0.0f), 1), 1.0f), 0), true, false);
                } else {
                    bfVar.CD(-189848566);
                    bfVar.Z(false);
                }
                objBV5 = bfVar.BV();
                if (objBV5 == bsVar) {
                    objBV5 = h0.ct.B0(bfVar);
                }
                cfVar = (m3.cf) objBV5;
                objBV6 = bfVar.BV();
                if (objBV6 == bsVar) {
                    objBV6 = h0.ct.B0(bfVar);
                }
                cfVar2 = (m3.cf) objBV6;
                if (mgVar2 != null) {
                    cfVar2.B = Boolean.TRUE;
                }
                if (!((k47.bs) bfVar.Q(k47.bt.B)).D() && !p70.q.H(cfVar2.B, Boolean.TRUE)) {
                    bfVar.CD(-189162102);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-189489803);
                    float f22 = lv.G;
                    j6.w wVarBB = e4.q.BB(wVarH, f22, f22, f22, 0.0f, 8);
                    j6.w wVarB4 = e4.dn.B4(new e4.cj(1.0f, false), 0.0f, lv.H(bfVar), 1);
                    l4Var2 = l4Var;
                    zN = bfVar.N(l4Var2) | ((i107 & 14) == 4);
                    objBV7 = bfVar.BV();
                    if (!zN || objBV7 == bsVar) {
                        objBV7 = new e27.c(l4Var2, b2Var, (byte) 5);
                        bfVar.CQ(objBV7);
                    }
                    lp.B(mgVar2, wVarBB, wVarB4, cfVar, (p69.b) objBV7, bfVar, 4096, 0);
                    bfVar.Z(false);
                }
                objBV8 = bfVar.BV();
                if (objBV8 == bsVar) {
                    objBV8 = h0.ct.M(0, bfVar);
                }
                cfVar3 = (h9.cf) objBV8;
                if (mgVar2 != null) {
                    bfVar.CD(-698833520);
                    wVarH = k47.b9.H(e4.dn.B4(wVarH, 0.0f, lv.H(bfVar), 1), lv.G, i > 0 ? T : 0.0f, new d54.rw(cfVar3, (byte) 9), bfVar);
                } else {
                    bfVar.CD(-698828608);
                }
                bfVar.Z(false);
                if (mgVar2 != null) {
                    z24 = mgVar2.F;
                }
                final boolean z27 = z20;
                final boolean z28 = z18;
                final boolean z29 = z25;
                final l1 l1Var5 = l1Var3;
                final mg mgVar3 = mgVar2;
                final o6.h hVar4 = hVar2;
                lp.C(l4Var, b2Var, bzVar.G(), e4.dn.H(wVarH, 1.0f), cfVar, c6Var, z24, i9.k.G(54442045, new p69.k() { // from class: e32.cl
                    @Override // p69.k
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        boolean z30;
                        i9.d dVarG;
                        j6.w wVar6;
                        boolean z31;
                        d5.b5 b5VarB;
                        j6.w wVarR;
                        j6.w wVar7 = (j6.w) obj2;
                        h9.m mVar2 = (h9.m) obj3;
                        int iIntValue2 = ((Integer) obj4).intValue();
                        if ((iIntValue2 & 6) == 0) {
                            iIntValue2 |= ((h9.bf) mVar2).L(wVar7) ? 4 : 2;
                        }
                        h9.bf bfVar3 = (h9.bf) mVar2;
                        if (bfVar3.C1((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                            j6.k kVar2 = j6.c.K2;
                            j6.w wVar8 = j6.s.CF;
                            j6.w wVarH3 = e4.dn.H(wVar8, 1.0f);
                            boolean z32 = z13;
                            h9.dq dqVar3 = c6Var2;
                            h9.dq dqVar4 = dqVar2;
                            h9.dq dqVar5 = dqVar4;
                            if (z32) {
                                dqVar5 = dqVar3;
                            }
                            boolean z33 = z27;
                            g51.h.B(bfVar3, j77.f0.L(wVarH3, dqVar5, z33, bfVar3, 6), e4.b5.B(e4.q.D, kVar2, bfVar3, 48));
                            h9.b0 b0Var = k47.bt.B;
                            final float fC = k47.bt.C((k47.bs) bfVar3.Q(b0Var), bfVar3);
                            float f59 = k47.b1.B;
                            final float f83 = 8.0f + fC + 0.0f;
                            final boolean z34 = z28;
                            final float f100 = f;
                            final float f101 = fC;
                            if (!z34) {
                                f101 = f100 + f83 + 0.0f;
                            }
                            bfVar3.CD(-1868026256);
                            final o6.h hVar5 = new o6.h((f100 - 8.0f) + 0.0f);
                            final mg mgVar4 = mgVar3;
                            if (mgVar4 != null) {
                                bfVar3.CD(1576357441);
                                z30 = !((k47.bs) bfVar3.Q(b0Var)).D();
                                bfVar3.Z(false);
                            } else {
                                bfVar3.CD(1622441652);
                                bfVar3.Z(false);
                                z30 = false;
                            }
                            if (!z30) {
                                hVar5 = null;
                            }
                            bfVar3.Z(false);
                            Object objBV17 = bfVar3.BV();
                            h9.bs bsVar2 = h9.l.B;
                            float f102 = f101;
                            if (objBV17 == bsVar2) {
                                objBV17 = h9.j.BH(new o6.h(f102));
                                bfVar3.CQ(objBV17);
                            }
                            h9.c6 c6Var3 = (h9.c6) objBV17;
                            final boolean z35 = z29;
                            if (z35) {
                                ss.T(f102, c6Var3);
                            }
                            Object objBV18 = bfVar3.BV();
                            if (objBV18 == bsVar2) {
                                objBV18 = ss.R(bfVar3);
                            }
                            k61.cp cpVar3 = (k61.cp) objBV18;
                            if (!z32) {
                                dqVar3 = dqVar4;
                            }
                            j77.f0.F(dqVar3, k61.cn.B(e4.q.BB(e4.q.B8(e4.dn.H(e4.dn.B4(e4.q.B8(k30.b.B2(wVar8, ss.B(lv.G, 2.0f, 0.0f, 16.0f, 0.0f) + ((o6.h) c6Var3.getValue()).CF + 0.0f), 16.0f, 0.0f, 2), 0.0f, d98.fq.B((Number) bfVar3.Q(j93.d2.B), 768.0f, 0.0f), 1), 1.0f), 8.0f, 0.0f, 2), 0.0f, 8.0f, 0.0f, 0.0f, 13), cpVar3), 0, false, 0L, z33, bfVar3, 0, 28);
                            j6.w wVarF = g92.h.F(wVar7, bfVar3);
                            final d3.j jVarC = d3.k.C(z34 ? 0.0f : 1.0f, null, 0.0f, "textfield-alpha", bfVar3, 3072, 22);
                            l1 l1Var6 = l1Var5;
                            int iOrdinal = l1Var6.ordinal();
                            j77.c0 c0Var2 = c0Var;
                            p69.b bVar19 = bVar11;
                            if (iOrdinal != 0) {
                                p69.b bVar20 = bVar13;
                                p69.j jVar11 = jVar7;
                                p69.j jVar12 = jVar6;
                                j77.dl dlVar2 = dlVar;
                                if (iOrdinal != 1) {
                                    bfVar3.CD(-1867913151);
                                    dVarG = i9.k.G(-1818673839, new d45.cp(c0Var2, bVar20, jVar11, jVar12, dlVar2, bVar16, (byte) 16), bfVar3);
                                    bfVar3.Z(false);
                                } else {
                                    bfVar3.CD(-1867944909);
                                    dVarG = i9.k.G(1001036530, new d37.jh(iIntValue, bVar20, jVar11, jVar12, dlVar2, f9Var, b7Var, bVar14, bVar19, bVar15), bfVar3);
                                    bfVar3.Z(false);
                                }
                            } else {
                                bfVar3.CD(-2071800906);
                                bfVar3.Z(false);
                                dVarG = null;
                            }
                            final n nVar2 = nVar;
                            if (nVar2 == null || (wVar6 = nVar2.B0) == null) {
                                wVar6 = wVar8;
                            }
                            j6.w wVarTS = wVar5.TS(wVar6);
                            final pf pfVar2 = pfVar;
                            pfVar2.getClass();
                            boolean zL4 = bfVar3.L(pfVar2);
                            Object objBV19 = bfVar3.BV();
                            if (zL4 || objBV19 == bsVar2) {
                                objBV19 = new p7(pfVar2, (byte) 0);
                                bfVar3.CQ(objBV19);
                            }
                            h9.j.J(pfVar2, (p69.g) objBV19, bfVar3);
                            final p69.b bVar21 = bVar;
                            boolean zL5 = bfVar3.L(bVar21);
                            final p69.b bVar22 = bVar2;
                            boolean zL6 = zL5 | bfVar3.L(bVar22) | bfVar3.H(fC) | bfVar3.L(pfVar2);
                            final p69.b bVar23 = bVar3;
                            boolean zL7 = zL6 | bfVar3.L(bVar23);
                            Object objBV20 = bfVar3.BV();
                            if (zL7 || objBV20 == bsVar2) {
                                objBV20 = new p69.k() { // from class: e32.p8
                                    @Override // p69.k
                                    public final Object invoke(Object obj5, Object obj6, Object obj7) {
                                        m1.cc ccVar = (m1.cc) obj5;
                                        m1.d2 d2VarBM = ((m1.c6) obj6).BM(((o6.b) obj7).B);
                                        float fFloatValue = 1.0f - ((Number) bVar21.invoke()).floatValue();
                                        float fJ = fFloatValue > 0.0f ? p76.v.J(1.0f - ((1.0f - ((Number) bVar22.invoke()).floatValue()) / fFloatValue), 0.0f, 1.0f) : 0.0f;
                                        int iBX = d2VarBM.CG - ccVar.BX(fC);
                                        if (iBX < 0) {
                                            iBX = 0;
                                        }
                                        int iD = p72.c.D(iBX * fJ);
                                        pf pfVar3 = pfVar2;
                                        pfVar3.F.P(iD);
                                        if (!((Boolean) bVar23.invoke()).booleanValue()) {
                                            iBX = iD;
                                        }
                                        pfVar3.G.P(iBX);
                                        return ccVar.C7(d2VarBM.CF, d2VarBM.CG, p52.bb.CF, new d98.ck(d2VarBM, (byte) 7));
                                    }
                                };
                                bfVar3.CQ(objBV20);
                            }
                            j6.w wVarP = m1.x.P(wVar8, (p69.k) objBV20);
                            if (mgVar4 != null) {
                                bfVar3.CD(-1867835344);
                                z31 = !((k47.bs) bfVar3.Q(b0Var)).D();
                                bfVar3.Z(false);
                            } else {
                                bfVar3.CD(-2068319579);
                                bfVar3.Z(false);
                                z31 = false;
                            }
                            final String str3 = str2;
                            if (str3 != null) {
                                bfVar3.CD(-1867830654);
                                b5VarB = e36.dm.BN(bfVar3);
                            } else {
                                bfVar3.CD(-1867829605);
                                b5VarB = g87.h.B(bfVar3);
                            }
                            bfVar3.Z(false);
                            j6.w wVar9 = (j6.w) bVar17.invoke();
                            j77.bl blVar2 = blVar;
                            if (blVar2 != null) {
                                bfVar3.CD(-1867548679);
                                boolean zN2 = bfVar3.N(blVar2);
                                Object objBV21 = bfVar3.BV();
                                if (zN2 || objBV21 == bsVar2) {
                                    objBV21 = new c32(blVar2, (byte) 9);
                                    bfVar3.CQ(objBV21);
                                }
                                wVarR = m1.x.R(wVar8, (p69.g) objBV21);
                                bfVar3.Z(false);
                            } else {
                                bfVar3.CD(-1867546929);
                                bfVar3.Z(false);
                                wVarR = wVar8;
                            }
                            j6.w wVarB = androidx.compose.ui.platform.b.B(wVar9.TS(wVarR), "chatComposerToolbar");
                            boolean z36 = zBooleanValue;
                            if (z36 || l1Var6 == l1.CF) {
                                wVar8 = wVar3;
                            }
                            j6.w wVarTS2 = wVarB.TS(wVar8).TS(wVar2);
                            if (blVar2 != null) {
                                bfVar3.CD(-2058247767);
                                boolean zN3 = bfVar3.N(blVar2) | bfVar3.M(z32) | bfVar3.N(c0Var2);
                                Object objBV22 = bfVar3.BV();
                                if (zN3 || objBV22 == bsVar2) {
                                    objBV22 = new d54.dh(blVar2, z32, c0Var2, (byte) 7);
                                    bfVar3.CQ(objBV22);
                                }
                                wVarF = m1.x.R(wVarF, (p69.g) objBV22);
                                bfVar3.Z(false);
                            } else {
                                bfVar3.CD(-2057976641);
                                bfVar3.Z(false);
                            }
                            final p69.g gVar4 = gVar3;
                            final j6.w wVar10 = wVar;
                            final h9.dq dqVar6 = dqVar;
                            final h9.c6 c6Var4 = c6VarBS2;
                            final p69.b bVar24 = bVar6;
                            final i9.d dVar6 = dVar;
                            final p69.b bVar25 = bVar7;
                            i9.d dVarG2 = i9.k.G(1034682062, new p69.j() { // from class: e32.cp
                                @Override // p69.j
                                public final Object invoke(Object obj5, Object obj6) {
                                    h9.m mVar3 = (h9.m) obj5;
                                    int iIntValue3 = ((Integer) obj6).intValue();
                                    byte b44 = 2;
                                    h9.bf bfVar4 = (h9.bf) mVar3;
                                    if (bfVar4.C1((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                                        p69.g gVar5 = gVar4;
                                        boolean zL8 = bfVar4.L(gVar5);
                                        Object objBV23 = bfVar4.BV();
                                        h9.dq dqVar7 = jVarC;
                                        h9.bs bsVar3 = h9.l.B;
                                        if (zL8 || objBV23 == bsVar3) {
                                            objBV23 = new fw(gVar5, dqVar7, c6Var4);
                                            bfVar4.CQ(objBV23);
                                        }
                                        fw fwVar = (fw) objBV23;
                                        float f103 = g4.F;
                                        float f104 = k47.b0.B;
                                        j6.w wVarM = j6.s.CF;
                                        j6.w wVarBB2 = e4.q.BB(wVarM, f103, 0.0f, 6.0f, 0.0f, 10);
                                        j6.w wVar11 = wVar10;
                                        if (wVar11 == null) {
                                            wVar11 = wVarM;
                                        }
                                        j6.w wVarTS3 = wVarBB2.TS(wVar11).TS(((Boolean) dqVar6.getValue()).booleanValue() ? k0.l.F(wVarM) : d2.r.W(wVarM, fwVar, 2));
                                        if (z34) {
                                            wVarM = e4.dn.M(wVarM, 0.0f, 0.0f, 1);
                                        }
                                        j6.w wVarTS4 = wVarTS3.TS(wVarM);
                                        boolean zL9 = bfVar4.L(dqVar7);
                                        Object objBV24 = bfVar4.BV();
                                        if (zL9 || objBV24 == bsVar3) {
                                            objBV24 = new b01(dqVar7, b44);
                                            bfVar4.CQ(objBV24);
                                        }
                                        g51.h.B(bfVar4, k3.k.S(wVarTS4, (p69.g) objBV24), e4.dc.B(e4.q.B, j6.c.JX, bfVar4, 0));
                                        g51.h.B(bfVar4, e4.dn.M(new e4.cj(1.0f, true), f100, 0.0f, 2), e4.z.D(j6.c.CJ, false));
                                        k51.dw.B(bVar24, i9.k.G(-747785592, new d98.q8(dVar6, bVar25, (byte) 12), bfVar4), bfVar4, 48);
                                        bfVar4.Z(true);
                                        bfVar4.Z(true);
                                    } else {
                                        bfVar4.C4();
                                    }
                                    return p51.b2.B;
                                }
                            }, bfVar3);
                            final p69.j jVar13 = jVar3;
                            final o6.h hVar6 = hVar;
                            final p69.j jVar14 = jVar;
                            final k61.cp cpVar4 = cpVar2;
                            final rd rdVar2 = rdVar;
                            final boolean z37 = z11;
                            final e36.p pVar2 = pVar;
                            final h9.cf cfVar4 = cfVar3;
                            final p69.j jVar15 = jVar2;
                            final String str4 = str;
                            final boolean z38 = z10;
                            i9.d dVarG3 = i9.k.G(-733605349, new p69.j() { // from class: e32.cq
                                /* JADX WARN: Code duplicated, block: B:26:0x0096  */
                                /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
                                /* JADX WARN: Code duplicated, block: B:44:0x00e4  */
                                @Override // p69.j
                                public final Object invoke(Object obj5, Object obj6) {
                                    float f103;
                                    boolean z39;
                                    h9.m mVar3 = (h9.m) obj5;
                                    int iIntValue3 = ((Integer) obj6).intValue();
                                    h9.bf bfVar4 = (h9.bf) mVar3;
                                    if (bfVar4.C1((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                                        d5.dl dlVarB0 = d5.t.B0(0, bfVar4, 0, 1);
                                        boolean zL8 = bfVar4.L(dlVarB0);
                                        Object objBV23 = bfVar4.BV();
                                        h9.bs bsVar3 = h9.l.B;
                                        if (zL8 || objBV23 == bsVar3) {
                                            objBV23 = h9.dl.C(new d5.dj(dlVarB0, (byte) 2));
                                            bfVar4.CQ(objBV23);
                                        }
                                        h9.dq dqVar7 = (h9.dq) objBV23;
                                        Object objBV24 = bfVar4.BV();
                                        if (objBV24 == bsVar3) {
                                            objBV24 = h0.ct.M(0, bfVar4);
                                        }
                                        final h9.cf cfVar5 = (h9.cf) objBV24;
                                        Object objBV25 = bfVar4.BV();
                                        if (objBV25 == bsVar3) {
                                            objBV25 = new int[1];
                                            bfVar4.CQ(objBV25);
                                        }
                                        final int[] iArr2 = (int[]) objBV25;
                                        Object objBV26 = bfVar4.BV();
                                        if (objBV26 == bsVar3) {
                                            objBV26 = h0.ct.M(0, bfVar4);
                                        }
                                        final h9.cf cfVar6 = (h9.cf) objBV26;
                                        int iBX = ((o6.d) bfVar4.Q(m4.cm.H)).BX(g4.C);
                                        boolean zJ2 = bfVar4.J(iBX);
                                        Object objBV27 = bfVar4.BV();
                                        if (zJ2 || objBV27 == bsVar3) {
                                            objBV27 = new fx(iBX, c6Var4, cfVar5, cfVar6);
                                            bfVar4.CQ(objBV27);
                                        }
                                        fx fxVar = (fx) objBV27;
                                        final p69.j jVar16 = jVar13;
                                        mg mgVar5 = mgVar4;
                                        final boolean z40 = z34;
                                        if (jVar16 != null) {
                                            f103 = 0.0f;
                                        } else if (mgVar5 != null) {
                                            f103 = f101;
                                        } else {
                                            o6.h hVar7 = hVar6;
                                            if (hVar7 == null) {
                                                f103 = 0.0f;
                                            } else if (z40) {
                                                f103 = f101;
                                            } else {
                                                f103 = hVar7.CF + f83 + 0.0f;
                                            }
                                        }
                                        j6.w wVarP2 = m1.x.P(j6.s.CF, new k47.cv(f103, jVar16 == null ? hVar5 : null));
                                        boolean zN4 = bfVar4.N(iArr2);
                                        Object objBV28 = bfVar4.BV();
                                        if (zN4 || objBV28 == bsVar3) {
                                            objBV28 = new d2.bd(iArr2, cfVar5, (byte) 6);
                                            bfVar4.CQ(objBV28);
                                        }
                                        j6.w wVarP3 = m1.x.P(wVarP2, (p69.k) objBV28);
                                        boolean zBooleanValue2 = ((Boolean) dqVar7.getValue()).booleanValue();
                                        if (mgVar5 != null) {
                                            z39 = jVar16 != null;
                                        }
                                        g51.h.B(bfVar4, d5.t.B7(wVarP3, dlVarB0, zBooleanValue2, null, z39, 4), e4.b5.B(e4.q.D, j6.c.K1, bfVar4, 0));
                                        h9.cs csVarB = e36.bp.B.B(fxVar);
                                        final String str5 = str3;
                                        final p69.j jVar17 = jVar14;
                                        final boolean z41 = z35;
                                        final k61.cp cpVar5 = cpVar4;
                                        final rd rdVar3 = rdVar2;
                                        final pf pfVar3 = pfVar2;
                                        final boolean z42 = z37;
                                        final e36.p pVar3 = pVar2;
                                        final h9.cf cfVar7 = cfVar4;
                                        final p69.j jVar18 = jVar15;
                                        final String str6 = str4;
                                        final boolean z43 = z38;
                                        h9.j.C(csVarB, i9.k.G(532969169, new p69.j() { // from class: e32.cz
                                            @Override // p69.j
                                            public final Object invoke(Object obj7, Object obj8) {
                                                i9.d dVarG4;
                                                List list = rdVar3.F;
                                                h9.m mVar4 = (h9.m) obj7;
                                                int iIntValue4 = ((Integer) obj8).intValue();
                                                h9.bf bfVar5 = (h9.bf) mVar4;
                                                if (bfVar5.C1((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                                                    String str7 = str5;
                                                    byte b44 = 1;
                                                    if (str7 == null) {
                                                        bfVar5.CD(-809519027);
                                                        bfVar5.Z(false);
                                                        dVarG4 = null;
                                                    } else {
                                                        bfVar5.CD(-809519026);
                                                        dVarG4 = i9.k.G(-447922465, new e19.bh(str7, b44), bfVar5);
                                                        bfVar5.Z(false);
                                                    }
                                                    g4.B(dVarG4, false, null, null, null, null, null, bfVar5, 48, 124);
                                                    p69.j jVar19 = jVar17;
                                                    boolean z44 = z41;
                                                    g4.B(jVar19, z44, cpVar5, list, null, null, null, bfVar5, 512, 112);
                                                    int[] iArr3 = iArr2;
                                                    boolean zN5 = bfVar5.N(iArr3);
                                                    Object objBV29 = bfVar5.BV();
                                                    h9.cf cfVar8 = cfVar6;
                                                    h9.bs bsVar4 = h9.l.B;
                                                    if (zN5 || objBV29 == bsVar4) {
                                                        objBV29 = new e19.bf(iArr3, cfVar5, cfVar8, (byte) 9);
                                                        bfVar5.CQ(objBV29);
                                                    }
                                                    p69.b bVar26 = (p69.b) objBV29;
                                                    pf pfVar4 = pfVar3;
                                                    pfVar4.getClass();
                                                    boolean zL9 = bfVar5.L(pfVar4);
                                                    Object objBV30 = bfVar5.BV();
                                                    if (zL9 || objBV30 == bsVar4) {
                                                        objBV30 = new p7(pfVar4, (byte) 1);
                                                        bfVar5.CQ(objBV30);
                                                    }
                                                    h9.j.J(pfVar4, (p69.g) objBV30, bfVar5);
                                                    Object objBV31 = bfVar5.BV();
                                                    if (objBV31 == bsVar4) {
                                                        objBV31 = h0.ct.B0(bfVar5);
                                                    }
                                                    m3.cf cfVar9 = (m3.cf) objBV31;
                                                    boolean zL10 = bfVar5.L(pfVar4);
                                                    Object objBV32 = bfVar5.BV();
                                                    p58.f fVar2 = null;
                                                    if (zL10 || objBV32 == bsVar4) {
                                                        objBV32 = new pc(pfVar4, fVar2, b44);
                                                        bfVar5.CQ(objBV32);
                                                    }
                                                    h9.j.L(bfVar5, pfVar4, (p69.j) objBV32);
                                                    boolean zL11 = bfVar5.L(bVar26) | bfVar5.N(cfVar9);
                                                    boolean z45 = z42;
                                                    boolean zM = zL11 | bfVar5.M(z45) | bfVar5.L(pfVar4);
                                                    Object objBV33 = bfVar5.BV();
                                                    if (zM || objBV33 == bsVar4) {
                                                        objBV33 = new p9(bVar26, cfVar9, pfVar4, z45);
                                                        bfVar5.CQ(objBV33);
                                                    }
                                                    j6.s sVar = j6.s.CF;
                                                    j6.w wVarP4 = m1.x.P(sVar, (p69.k) objBV33);
                                                    Object objBV34 = bfVar5.BV();
                                                    if (objBV34 == bsVar4) {
                                                        objBV34 = new bn1(cfVar7, (byte) 7);
                                                        bfVar5.CQ(objBV34);
                                                    }
                                                    j6.w wVarV = m1.x.V(wVarP4, (p69.g) objBV34);
                                                    j6.m mVar5 = j6.c.CF;
                                                    g51.h.B(bfVar5, wVarV, e4.z.D(mVar5, false));
                                                    g4.N(jVar18, str6, z44, list, z43, bfVar5, 0, 0);
                                                    bfVar5.Z(true);
                                                    e36.p pVar4 = pVar3;
                                                    if (pVar4 == null || z44) {
                                                        bfVar5.CD(-808806863);
                                                    } else {
                                                        bfVar5.CD(1082286904);
                                                        e36.l.P(pVar4, bfVar5, 0);
                                                    }
                                                    bfVar5.Z(false);
                                                    Object objBV35 = bfVar5.BV();
                                                    if (objBV35 == bsVar4) {
                                                        objBV35 = new bn1(cfVar8, (byte) 8);
                                                        bfVar5.CQ(objBV35);
                                                    }
                                                    g51.h.B(bfVar5, m1.x.V(sVar, (p69.g) objBV35), e4.z.D(mVar5, false));
                                                    g4.B(jVar16, z40, null, null, null, null, null, bfVar5, 0, 124);
                                                    bfVar5.Z(true);
                                                } else {
                                                    bfVar5.C4();
                                                }
                                                return p51.b2.B;
                                            }
                                        }, bfVar4), bfVar4, 48);
                                        bfVar4.Z(true);
                                    } else {
                                        bfVar4.C4();
                                    }
                                    return p51.b2.B;
                                }
                            }, bfVar3);
                            final p69.j jVar16 = jVar5;
                            final int i114 = i;
                            final p69.g gVar5 = gVar2;
                            final i9.d dVar7 = dVar5;
                            final float f103 = f101;
                            final o6.h hVar7 = hVar5;
                            g4.D(hVar4, bVar5, z15, bVar21, dVarG2, dVar2, dVar3, dVar4, wVarF, b5VarB, dVarG3, i9.k.G(-2073379846, new p69.j() { // from class: e32.cr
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
                                @Override // p69.j
                                public final Object invoke(Object obj5, Object obj6) {
                                    j6.w wVar11;
                                    h9.m mVar3 = (h9.m) obj5;
                                    int iIntValue3 = ((Integer) obj6).intValue();
                                    j6.m mVar4 = j6.c.CF;
                                    byte b44 = 2;
                                    h9.bf bfVar4 = (h9.bf) mVar3;
                                    boolean zC1 = bfVar4.C1((iIntValue3 & 3) != 2, iIntValue3 & 1);
                                    p51.b2 b2Var2 = p51.b2.B;
                                    if (!zC1) {
                                        bfVar4.C4();
                                        return b2Var2;
                                    }
                                    j6.w wVar12 = j6.s.CF;
                                    p69.j jVar17 = jVar16;
                                    if (jVar17 == null) {
                                        bfVar4.CD(-2134266807);
                                        bfVar4.Z(false);
                                    } else {
                                        bfVar4.CD(-2134266806);
                                        float f104 = k47.b1.B;
                                        g51.h.B(bfVar4, m1.x.P(wVar12, new e28.b(b44)), e4.z.D(mVar4, false));
                                        t6.b8.H(jVar17, bfVar4, 0, true, false);
                                    }
                                    int i115 = i114;
                                    n nVar3 = nVar2;
                                    if (i115 <= 0 && (nVar3 == null || !((Boolean) nVar3.X.getValue()).booleanValue())) {
                                        bfVar4.CD(-2133107096);
                                        bfVar4.Z(false);
                                        return b2Var2;
                                    }
                                    bfVar4.CD(-2133904726);
                                    h9.c6 c6VarBS6 = h9.j.BS(gVar5, bfVar4);
                                    if (nVar3 != null && (wVar11 = nVar3.B1) != null) {
                                        wVar12 = wVar11;
                                    }
                                    j6.w wVarP2 = m1.x.P(wVar12, new k47.cv(f103, hVar7));
                                    float f105 = k47.b1.B;
                                    j6.w wVarP3 = m1.x.P(wVarP2, new e28.b(b44));
                                    boolean zL8 = bfVar4.L(c6VarBS6) | bfVar4.L(nVar3);
                                    Object objBV23 = bfVar4.BV();
                                    h9.bs bsVar3 = h9.l.B;
                                    if (zL8 || objBV23 == bsVar3) {
                                        objBV23 = new e00.cv(nVar3, c6VarBS6, (byte) 14);
                                        bfVar4.CQ(objBV23);
                                    }
                                    g51.h.B(bfVar4, m1.x.V(wVarP3, (p69.g) objBV23), e4.z.D(mVar4, false));
                                    dVar7.invoke(bfVar4, 0);
                                    bfVar4.Z(true);
                                    boolean zL9 = bfVar4.L(c6VarBS6);
                                    Object objBV24 = bfVar4.BV();
                                    if (zL9 || objBV24 == bsVar3) {
                                        objBV24 = new d37.bq(c6VarBS6, (byte) 28);
                                        bfVar4.CQ(objBV24);
                                    }
                                    h9.j.J(b2Var2, (p69.g) objBV24, bfVar4);
                                    bfVar4.Z(false);
                                    return b2Var2;
                                }
                            }, bfVar3), jVar9, dVarG, wVarTS2, z36, z8, gVar, bVar4, wVarTS, wVarP, z16, z31, cpVar3, bVar19, bfVar3, 24576, 54, 4096, 0);
                            bfVar3.Z(true);
                        } else {
                            bfVar3.C4();
                        }
                        return p51.b2.B;
                    }
                }, bfVar), bfVar, ((i107 << 3) & 112) | 12812296);
                bfVar.Z(true);
            }
            l4Var = null;
            objBV = bfVar.BV();
            if (objBV == bsVar) {
                objBV = ss.R(bfVar);
            }
            final k61.cp cpVar3 = (k61.cp) objBV;
            if (l4Var != null) {
                if (l4Var.B) {
                }
            }
            arrayList = bzVar.G;
            if (arrayList.isEmpty()) {
                z22 = false;
                break;
            }
            size = arrayList.size();
            i105 = 0;
            do {
                if (i105 < size) {
                    z22 = false;
                    break;
                }
                Object obj2 = arrayList.get(i105);
                i105++;
                i106 = ((k51.kh) obj2).CJ;
                z22 = true;
            } while (i106 != 4);
            cpVar = cpVar3;
            if (jVar == null) {
                cpVar = null;
            }
            bd.B(z21, z22, bfVar2, set, bVar9, bVar8, cpVar, rdVar.F, bfVar, 2097152 | ((i110 >> 3) & 7168) | 512 | ((i110 >> 6) & 57344) | (458752 & i110));
            jVar10 = null;
            if (l4Var == null) {
                jVar10 = jVar8;
            }
            objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(l4Var);
                bfVar.CQ(objBV2);
            }
            c6Var = (h9.c6) objBV2;
            j6.k kVar2 = j6.c.K2;
            j6.w wVarH3 = e4.dn.H(wVar4, 1.0f);
            z23 = ((i110 & 234881024) == 67108864) | ((i108 & 234881024) == 67108864) | ((i111 & 14) == 4);
            objBV3 = bfVar.BV();
            if (!z23) {
                objBV3 = new ck(c6Var, i, wVar, bVar10, (byte) 0);
                bfVar.CQ(objBV3);
            } else {
                objBV3 = new ck(c6Var, i, wVar, bVar10, (byte) 0);
                bfVar.CQ(objBV3);
            }
            WeakHashMap weakHashMap2 = e4.f4.B4;
            fVar = e4.cx.F(bfVar).D;
            dzVar = e4.cx.F(bfVar).B0;
            dzVar2 = e4.cx.F(bfVar).Z;
            c6VarBS = h9.j.BS((p69.b) objBV3, bfVar);
            d9Var = (k67.d9) bfVar.Q(k67.dd.B);
            zL = bfVar.L(fVar) | bfVar.L(dzVar) | bfVar.L(dzVar2) | bfVar.L(d9Var);
            objBV4 = bfVar.BV();
            wVarH = j6.s.CF;
            if (!zL) {
                final p70.b7 b7Var3 = new p70.b7();
                b7Var3.CF = new e4.bq(0, 0, 0);
                final p70.b5 b5Var3 = new p70.b5();
                b5Var3.CF = Integer.MAX_VALUE;
                final p70.b5 b5Var4 = new p70.b5();
                objBV4 = m1.x.P(e4.q.B4(wVarH, new d38.z(b7Var3, (byte) 2)), new p69.k() { // from class: e32.m8
                    /* JADX WARN: Code duplicated, block: B:8:0x0037  */
                    @Override // p69.k
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        int iMax;
                        m1.cc ccVar = (m1.cc) obj3;
                        m1.c6 c6Var3 = (m1.c6) obj4;
                        o6.b bVar19 = (o6.b) obj5;
                        if (d9Var.G()) {
                            iMax = 0;
                        } else {
                            int iB = fVar.B(ccVar);
                            e4.f2 f2Var = dzVar2;
                            if (iB == f2Var.B(ccVar) || (iMax = Math.max(dzVar.B(ccVar), f2Var.B(ccVar)) - ((e4.f2) b7Var3.CF).B(ccVar)) < 0) {
                                iMax = 0;
                            }
                        }
                        long jC = bVar19.B;
                        int iL = o6.b.L(jC) - iMax;
                        p70.b5 b5Var5 = b5Var3;
                        boolean z210 = Math.max(b5Var5.CF, o6.b.N(jC)) < iL - ccVar.BX(4.0f);
                        if (iMax > 0 && o6.b.G(jC) && z210 && !((Boolean) ((p69.b) c6VarBS.getValue()).invoke()).booleanValue()) {
                            jC = o6.b.C(bVar19.B, 0, 0, 0, iL, 7);
                        }
                        m1.d2 d2VarBM = c6Var3.BM(jC);
                        boolean zBP = ccVar.BP();
                        p70.b5 b5Var6 = b5Var4;
                        if (zBP) {
                            b5Var6.CF = d2VarBM.CG;
                        } else {
                            b5Var5.CF = Math.max(d2VarBM.CG, b5Var6.CF);
                        }
                        return ccVar.C7(d2VarBM.CF, d2VarBM.CG, p52.bb.CF, new d98.ck(d2VarBM, (byte) 6));
                    }
                });
                bfVar.CQ(objBV4);
            } else {
                final p70.b7 b7Var4 = new p70.b7();
                b7Var4.CF = new e4.bq(0, 0, 0);
                final p70.b5 b5Var5 = new p70.b5();
                b5Var5.CF = Integer.MAX_VALUE;
                final p70.b5 b5Var6 = new p70.b5();
                objBV4 = m1.x.P(e4.q.B4(wVarH, new d38.z(b7Var4, (byte) 2)), new p69.k() { // from class: e32.m8
                    /* JADX WARN: Code duplicated, block: B:8:0x0037  */
                    @Override // p69.k
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        int iMax;
                        m1.cc ccVar = (m1.cc) obj3;
                        m1.c6 c6Var3 = (m1.c6) obj4;
                        o6.b bVar19 = (o6.b) obj5;
                        if (d9Var.G()) {
                            iMax = 0;
                        } else {
                            int iB = fVar.B(ccVar);
                            e4.f2 f2Var = dzVar2;
                            if (iB == f2Var.B(ccVar) || (iMax = Math.max(dzVar.B(ccVar), f2Var.B(ccVar)) - ((e4.f2) b7Var4.CF).B(ccVar)) < 0) {
                                iMax = 0;
                            }
                        }
                        long jC = bVar19.B;
                        int iL = o6.b.L(jC) - iMax;
                        p70.b5 b5Var7 = b5Var5;
                        boolean z210 = Math.max(b5Var7.CF, o6.b.N(jC)) < iL - ccVar.BX(4.0f);
                        if (iMax > 0 && o6.b.G(jC) && z210 && !((Boolean) ((p69.b) c6VarBS.getValue()).invoke()).booleanValue()) {
                            jC = o6.b.C(bVar19.B, 0, 0, 0, iL, 7);
                        }
                        m1.d2 d2VarBM = c6Var3.BM(jC);
                        boolean zBP = ccVar.BP();
                        p70.b5 b5Var8 = b5Var6;
                        if (zBP) {
                            b5Var8.CF = d2VarBM.CG;
                        } else {
                            b5Var7.CF = Math.max(d2VarBM.CG, b5Var8.CF);
                        }
                        return ccVar.C7(d2VarBM.CF, d2VarBM.CG, p52.bb.CF, new d98.ck(d2VarBM, (byte) 6));
                    }
                });
                bfVar.CQ(objBV4);
            }
            g51.h.B(bfVar, wVarH3.TS((j6.w) objBV4), e4.b5.B(e4.q.D, kVar2, bfVar, 48));
            if (jVar10 != null) {
                bfVar.CD(-190207980);
                t6.b8.H(jVar10, bfVar, d37.b5.L(j6.c.CF, false, bfVar, e4.dn.H(e4.dn.B4(e4.q.B8(wVarH, lv.G, 0.0f, 2), 0.0f, d98.fq.B((Number) bfVar.Q(j93.d2.B), 768.0f, 0.0f), 1), 1.0f), 0), true, false);
            } else {
                bfVar.CD(-189848566);
                bfVar.Z(false);
            }
            objBV5 = bfVar.BV();
            if (objBV5 == bsVar) {
                objBV5 = h0.ct.B0(bfVar);
            }
            cfVar = (m3.cf) objBV5;
            objBV6 = bfVar.BV();
            if (objBV6 == bsVar) {
                objBV6 = h0.ct.B0(bfVar);
            }
            cfVar2 = (m3.cf) objBV6;
            if (mgVar2 != null) {
                cfVar2.B = Boolean.TRUE;
            }
            if (!((k47.bs) bfVar.Q(k47.bt.B)).D()) {
                bfVar.CD(-189489803);
                float f210 = lv.G;
                j6.w wVarBB2 = e4.q.BB(wVarH, f210, f210, f210, 0.0f, 8);
                j6.w wVarB5 = e4.dn.B4(new e4.cj(1.0f, false), 0.0f, lv.H(bfVar), 1);
                l4Var2 = l4Var;
                zN = bfVar.N(l4Var2) | ((i107 & 14) == 4);
                objBV7 = bfVar.BV();
                if (!zN) {
                    objBV7 = new e27.c(l4Var2, b2Var, (byte) 5);
                    bfVar.CQ(objBV7);
                } else {
                    objBV7 = new e27.c(l4Var2, b2Var, (byte) 5);
                    bfVar.CQ(objBV7);
                }
                lp.B(mgVar2, wVarBB2, wVarB5, cfVar, (p69.b) objBV7, bfVar, 4096, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(-189489803);
                float f211 = lv.G;
                j6.w wVarBB3 = e4.q.BB(wVarH, f211, f211, f211, 0.0f, 8);
                j6.w wVarB6 = e4.dn.B4(new e4.cj(1.0f, false), 0.0f, lv.H(bfVar), 1);
                l4Var2 = l4Var;
                zN = bfVar.N(l4Var2) | ((i107 & 14) == 4);
                objBV7 = bfVar.BV();
                if (!zN) {
                    objBV7 = new e27.c(l4Var2, b2Var, (byte) 5);
                    bfVar.CQ(objBV7);
                } else {
                    objBV7 = new e27.c(l4Var2, b2Var, (byte) 5);
                    bfVar.CQ(objBV7);
                }
                lp.B(mgVar2, wVarBB3, wVarB6, cfVar, (p69.b) objBV7, bfVar, 4096, 0);
                bfVar.Z(false);
            }
            objBV8 = bfVar.BV();
            if (objBV8 == bsVar) {
                objBV8 = h0.ct.M(0, bfVar);
            }
            cfVar3 = (h9.cf) objBV8;
            if (mgVar2 != null) {
                bfVar.CD(-698833520);
                wVarH = k47.b9.H(e4.dn.B4(wVarH, 0.0f, lv.H(bfVar), 1), lv.G, i > 0 ? T : 0.0f, new d54.rw(cfVar3, (byte) 9), bfVar);
            } else {
                bfVar.CD(-698828608);
            }
            bfVar.Z(false);
            if (mgVar2 != null) {
                if (mgVar2.F) {
                }
            }
            final boolean z210 = z20;
            final boolean z211 = z18;
            final boolean z212 = z25;
            final l1 l1Var6 = l1Var3;
            final mg mgVar4 = mgVar2;
            final o6.h hVar5 = hVar2;
            lp.C(l4Var, b2Var, bzVar.G(), e4.dn.H(wVarH, 1.0f), cfVar, c6Var, z24, i9.k.G(54442045, new p69.k() { // from class: e32.cl
                @Override // p69.k
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    boolean z30;
                    i9.d dVarG;
                    j6.w wVar6;
                    boolean z31;
                    d5.b5 b5VarB;
                    j6.w wVarR;
                    j6.w wVar7 = (j6.w) obj3;
                    h9.m mVar2 = (h9.m) obj4;
                    int iIntValue2 = ((Integer) obj5).intValue();
                    if ((iIntValue2 & 6) == 0) {
                        iIntValue2 |= ((h9.bf) mVar2).L(wVar7) ? 4 : 2;
                    }
                    h9.bf bfVar3 = (h9.bf) mVar2;
                    if (bfVar3.C1((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                        j6.k kVar3 = j6.c.K2;
                        j6.w wVar8 = j6.s.CF;
                        j6.w wVarH4 = e4.dn.H(wVar8, 1.0f);
                        boolean z32 = z13;
                        h9.dq dqVar3 = c6Var2;
                        h9.dq dqVar4 = dqVar2;
                        h9.dq dqVar5 = dqVar4;
                        if (z32) {
                            dqVar5 = dqVar3;
                        }
                        boolean z33 = z210;
                        g51.h.B(bfVar3, j77.f0.L(wVarH4, dqVar5, z33, bfVar3, 6), e4.b5.B(e4.q.D, kVar3, bfVar3, 48));
                        h9.b0 b0Var = k47.bt.B;
                        final float fC = k47.bt.C((k47.bs) bfVar3.Q(b0Var), bfVar3);
                        float f59 = k47.b1.B;
                        final float f83 = 8.0f + fC + 0.0f;
                        final boolean z34 = z211;
                        final float f100 = f;
                        final float f101 = fC;
                        if (!z34) {
                            f101 = f100 + f83 + 0.0f;
                        }
                        bfVar3.CD(-1868026256);
                        final o6.h hVar6 = new o6.h((f100 - 8.0f) + 0.0f);
                        final mg mgVar5 = mgVar4;
                        if (mgVar5 != null) {
                            bfVar3.CD(1576357441);
                            z30 = !((k47.bs) bfVar3.Q(b0Var)).D();
                            bfVar3.Z(false);
                        } else {
                            bfVar3.CD(1622441652);
                            bfVar3.Z(false);
                            z30 = false;
                        }
                        if (!z30) {
                            hVar6 = null;
                        }
                        bfVar3.Z(false);
                        Object objBV17 = bfVar3.BV();
                        h9.bs bsVar2 = h9.l.B;
                        float f102 = f101;
                        if (objBV17 == bsVar2) {
                            objBV17 = h9.j.BH(new o6.h(f102));
                            bfVar3.CQ(objBV17);
                        }
                        h9.c6 c6Var3 = (h9.c6) objBV17;
                        final boolean z35 = z212;
                        if (z35) {
                            ss.T(f102, c6Var3);
                        }
                        Object objBV18 = bfVar3.BV();
                        if (objBV18 == bsVar2) {
                            objBV18 = ss.R(bfVar3);
                        }
                        k61.cp cpVar4 = (k61.cp) objBV18;
                        if (!z32) {
                            dqVar3 = dqVar4;
                        }
                        j77.f0.F(dqVar3, k61.cn.B(e4.q.BB(e4.q.B8(e4.dn.H(e4.dn.B4(e4.q.B8(k30.b.B2(wVar8, ss.B(lv.G, 2.0f, 0.0f, 16.0f, 0.0f) + ((o6.h) c6Var3.getValue()).CF + 0.0f), 16.0f, 0.0f, 2), 0.0f, d98.fq.B((Number) bfVar3.Q(j93.d2.B), 768.0f, 0.0f), 1), 1.0f), 8.0f, 0.0f, 2), 0.0f, 8.0f, 0.0f, 0.0f, 13), cpVar4), 0, false, 0L, z33, bfVar3, 0, 28);
                        j6.w wVarF = g92.h.F(wVar7, bfVar3);
                        final d3.j jVarC = d3.k.C(z34 ? 0.0f : 1.0f, null, 0.0f, "textfield-alpha", bfVar3, 3072, 22);
                        l1 l1Var7 = l1Var6;
                        int iOrdinal = l1Var7.ordinal();
                        j77.c0 c0Var2 = c0Var;
                        p69.b bVar19 = bVar11;
                        if (iOrdinal != 0) {
                            p69.b bVar20 = bVar13;
                            p69.j jVar11 = jVar7;
                            p69.j jVar12 = jVar6;
                            j77.dl dlVar2 = dlVar;
                            if (iOrdinal != 1) {
                                bfVar3.CD(-1867913151);
                                dVarG = i9.k.G(-1818673839, new d45.cp(c0Var2, bVar20, jVar11, jVar12, dlVar2, bVar16, (byte) 16), bfVar3);
                                bfVar3.Z(false);
                            } else {
                                bfVar3.CD(-1867944909);
                                dVarG = i9.k.G(1001036530, new d37.jh(iIntValue, bVar20, jVar11, jVar12, dlVar2, f9Var, b7Var, bVar14, bVar19, bVar15), bfVar3);
                                bfVar3.Z(false);
                            }
                        } else {
                            bfVar3.CD(-2071800906);
                            bfVar3.Z(false);
                            dVarG = null;
                        }
                        final n nVar2 = nVar;
                        if (nVar2 == null || (wVar6 = nVar2.B0) == null) {
                            wVar6 = wVar8;
                        }
                        j6.w wVarTS = wVar5.TS(wVar6);
                        final pf pfVar2 = pfVar;
                        pfVar2.getClass();
                        boolean zL4 = bfVar3.L(pfVar2);
                        Object objBV19 = bfVar3.BV();
                        if (zL4 || objBV19 == bsVar2) {
                            objBV19 = new p7(pfVar2, (byte) 0);
                            bfVar3.CQ(objBV19);
                        }
                        h9.j.J(pfVar2, (p69.g) objBV19, bfVar3);
                        final p69.b bVar21 = bVar;
                        boolean zL5 = bfVar3.L(bVar21);
                        final p69.b bVar22 = bVar2;
                        boolean zL6 = zL5 | bfVar3.L(bVar22) | bfVar3.H(fC) | bfVar3.L(pfVar2);
                        final p69.b bVar23 = bVar3;
                        boolean zL7 = zL6 | bfVar3.L(bVar23);
                        Object objBV20 = bfVar3.BV();
                        if (zL7 || objBV20 == bsVar2) {
                            objBV20 = new p69.k() { // from class: e32.p8
                                @Override // p69.k
                                public final Object invoke(Object obj6, Object obj7, Object obj8) {
                                    m1.cc ccVar = (m1.cc) obj6;
                                    m1.d2 d2VarBM = ((m1.c6) obj7).BM(((o6.b) obj8).B);
                                    float fFloatValue = 1.0f - ((Number) bVar21.invoke()).floatValue();
                                    float fJ = fFloatValue > 0.0f ? p76.v.J(1.0f - ((1.0f - ((Number) bVar22.invoke()).floatValue()) / fFloatValue), 0.0f, 1.0f) : 0.0f;
                                    int iBX = d2VarBM.CG - ccVar.BX(fC);
                                    if (iBX < 0) {
                                        iBX = 0;
                                    }
                                    int iD = p72.c.D(iBX * fJ);
                                    pf pfVar3 = pfVar2;
                                    pfVar3.F.P(iD);
                                    if (!((Boolean) bVar23.invoke()).booleanValue()) {
                                        iBX = iD;
                                    }
                                    pfVar3.G.P(iBX);
                                    return ccVar.C7(d2VarBM.CF, d2VarBM.CG, p52.bb.CF, new d98.ck(d2VarBM, (byte) 7));
                                }
                            };
                            bfVar3.CQ(objBV20);
                        }
                        j6.w wVarP = m1.x.P(wVar8, (p69.k) objBV20);
                        if (mgVar5 != null) {
                            bfVar3.CD(-1867835344);
                            z31 = !((k47.bs) bfVar3.Q(b0Var)).D();
                            bfVar3.Z(false);
                        } else {
                            bfVar3.CD(-2068319579);
                            bfVar3.Z(false);
                            z31 = false;
                        }
                        final String str3 = str2;
                        if (str3 != null) {
                            bfVar3.CD(-1867830654);
                            b5VarB = e36.dm.BN(bfVar3);
                        } else {
                            bfVar3.CD(-1867829605);
                            b5VarB = g87.h.B(bfVar3);
                        }
                        bfVar3.Z(false);
                        j6.w wVar9 = (j6.w) bVar17.invoke();
                        j77.bl blVar2 = blVar;
                        if (blVar2 != null) {
                            bfVar3.CD(-1867548679);
                            boolean zN2 = bfVar3.N(blVar2);
                            Object objBV21 = bfVar3.BV();
                            if (zN2 || objBV21 == bsVar2) {
                                objBV21 = new c32(blVar2, (byte) 9);
                                bfVar3.CQ(objBV21);
                            }
                            wVarR = m1.x.R(wVar8, (p69.g) objBV21);
                            bfVar3.Z(false);
                        } else {
                            bfVar3.CD(-1867546929);
                            bfVar3.Z(false);
                            wVarR = wVar8;
                        }
                        j6.w wVarB = androidx.compose.ui.platform.b.B(wVar9.TS(wVarR), "chatComposerToolbar");
                        boolean z36 = zBooleanValue;
                        if (z36 || l1Var7 == l1.CF) {
                            wVar8 = wVar3;
                        }
                        j6.w wVarTS2 = wVarB.TS(wVar8).TS(wVar2);
                        if (blVar2 != null) {
                            bfVar3.CD(-2058247767);
                            boolean zN3 = bfVar3.N(blVar2) | bfVar3.M(z32) | bfVar3.N(c0Var2);
                            Object objBV22 = bfVar3.BV();
                            if (zN3 || objBV22 == bsVar2) {
                                objBV22 = new d54.dh(blVar2, z32, c0Var2, (byte) 7);
                                bfVar3.CQ(objBV22);
                            }
                            wVarF = m1.x.R(wVarF, (p69.g) objBV22);
                            bfVar3.Z(false);
                        } else {
                            bfVar3.CD(-2057976641);
                            bfVar3.Z(false);
                        }
                        final p69.g gVar4 = gVar3;
                        final j6.w wVar10 = wVar;
                        final h9.dq dqVar6 = dqVar;
                        final h9.c6 c6Var4 = c6VarBS2;
                        final p69.b bVar24 = bVar6;
                        final i9.d dVar6 = dVar;
                        final p69.b bVar25 = bVar7;
                        i9.d dVarG2 = i9.k.G(1034682062, new p69.j() { // from class: e32.cp
                            @Override // p69.j
                            public final Object invoke(Object obj6, Object obj7) {
                                h9.m mVar3 = (h9.m) obj6;
                                int iIntValue3 = ((Integer) obj7).intValue();
                                byte b44 = 2;
                                h9.bf bfVar4 = (h9.bf) mVar3;
                                if (bfVar4.C1((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                                    p69.g gVar5 = gVar4;
                                    boolean zL8 = bfVar4.L(gVar5);
                                    Object objBV23 = bfVar4.BV();
                                    h9.dq dqVar7 = jVarC;
                                    h9.bs bsVar3 = h9.l.B;
                                    if (zL8 || objBV23 == bsVar3) {
                                        objBV23 = new fw(gVar5, dqVar7, c6Var4);
                                        bfVar4.CQ(objBV23);
                                    }
                                    fw fwVar = (fw) objBV23;
                                    float f103 = g4.F;
                                    float f104 = k47.b0.B;
                                    j6.w wVarM = j6.s.CF;
                                    j6.w wVarBB4 = e4.q.BB(wVarM, f103, 0.0f, 6.0f, 0.0f, 10);
                                    j6.w wVar11 = wVar10;
                                    if (wVar11 == null) {
                                        wVar11 = wVarM;
                                    }
                                    j6.w wVarTS3 = wVarBB4.TS(wVar11).TS(((Boolean) dqVar6.getValue()).booleanValue() ? k0.l.F(wVarM) : d2.r.W(wVarM, fwVar, 2));
                                    if (z34) {
                                        wVarM = e4.dn.M(wVarM, 0.0f, 0.0f, 1);
                                    }
                                    j6.w wVarTS4 = wVarTS3.TS(wVarM);
                                    boolean zL9 = bfVar4.L(dqVar7);
                                    Object objBV24 = bfVar4.BV();
                                    if (zL9 || objBV24 == bsVar3) {
                                        objBV24 = new b01(dqVar7, b44);
                                        bfVar4.CQ(objBV24);
                                    }
                                    g51.h.B(bfVar4, k3.k.S(wVarTS4, (p69.g) objBV24), e4.dc.B(e4.q.B, j6.c.JX, bfVar4, 0));
                                    g51.h.B(bfVar4, e4.dn.M(new e4.cj(1.0f, true), f100, 0.0f, 2), e4.z.D(j6.c.CJ, false));
                                    k51.dw.B(bVar24, i9.k.G(-747785592, new d98.q8(dVar6, bVar25, (byte) 12), bfVar4), bfVar4, 48);
                                    bfVar4.Z(true);
                                    bfVar4.Z(true);
                                } else {
                                    bfVar4.C4();
                                }
                                return p51.b2.B;
                            }
                        }, bfVar3);
                        final p69.j jVar13 = jVar3;
                        final o6.h hVar7 = hVar;
                        final p69.j jVar14 = jVar;
                        final k61.cp cpVar5 = cpVar3;
                        final rd rdVar2 = rdVar;
                        final boolean z37 = z11;
                        final e36.p pVar2 = pVar;
                        final h9.cf cfVar4 = cfVar3;
                        final p69.j jVar15 = jVar2;
                        final String str4 = str;
                        final boolean z38 = z10;
                        i9.d dVarG3 = i9.k.G(-733605349, new p69.j() { // from class: e32.cq
                            /* JADX WARN: Code duplicated, block: B:26:0x0096  */
                            /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
                            /* JADX WARN: Code duplicated, block: B:44:0x00e4  */
                            @Override // p69.j
                            public final Object invoke(Object obj6, Object obj7) {
                                float f103;
                                boolean z39;
                                h9.m mVar3 = (h9.m) obj6;
                                int iIntValue3 = ((Integer) obj7).intValue();
                                h9.bf bfVar4 = (h9.bf) mVar3;
                                if (bfVar4.C1((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                                    d5.dl dlVarB0 = d5.t.B0(0, bfVar4, 0, 1);
                                    boolean zL8 = bfVar4.L(dlVarB0);
                                    Object objBV23 = bfVar4.BV();
                                    h9.bs bsVar3 = h9.l.B;
                                    if (zL8 || objBV23 == bsVar3) {
                                        objBV23 = h9.dl.C(new d5.dj(dlVarB0, (byte) 2));
                                        bfVar4.CQ(objBV23);
                                    }
                                    h9.dq dqVar7 = (h9.dq) objBV23;
                                    Object objBV24 = bfVar4.BV();
                                    if (objBV24 == bsVar3) {
                                        objBV24 = h0.ct.M(0, bfVar4);
                                    }
                                    final h9.cf cfVar5 = (h9.cf) objBV24;
                                    Object objBV25 = bfVar4.BV();
                                    if (objBV25 == bsVar3) {
                                        objBV25 = new int[1];
                                        bfVar4.CQ(objBV25);
                                    }
                                    final int[] iArr2 = (int[]) objBV25;
                                    Object objBV26 = bfVar4.BV();
                                    if (objBV26 == bsVar3) {
                                        objBV26 = h0.ct.M(0, bfVar4);
                                    }
                                    final h9.cf cfVar6 = (h9.cf) objBV26;
                                    int iBX = ((o6.d) bfVar4.Q(m4.cm.H)).BX(g4.C);
                                    boolean zJ2 = bfVar4.J(iBX);
                                    Object objBV27 = bfVar4.BV();
                                    if (zJ2 || objBV27 == bsVar3) {
                                        objBV27 = new fx(iBX, c6Var4, cfVar5, cfVar6);
                                        bfVar4.CQ(objBV27);
                                    }
                                    fx fxVar = (fx) objBV27;
                                    final p69.j jVar16 = jVar13;
                                    mg mgVar6 = mgVar5;
                                    final boolean z40 = z34;
                                    if (jVar16 != null) {
                                        f103 = 0.0f;
                                    } else if (mgVar6 != null) {
                                        f103 = f101;
                                    } else {
                                        o6.h hVar8 = hVar7;
                                        if (hVar8 == null) {
                                            f103 = 0.0f;
                                        } else if (z40) {
                                            f103 = f101;
                                        } else {
                                            f103 = hVar8.CF + f83 + 0.0f;
                                        }
                                    }
                                    j6.w wVarP2 = m1.x.P(j6.s.CF, new k47.cv(f103, jVar16 == null ? hVar6 : null));
                                    boolean zN4 = bfVar4.N(iArr2);
                                    Object objBV28 = bfVar4.BV();
                                    if (zN4 || objBV28 == bsVar3) {
                                        objBV28 = new d2.bd(iArr2, cfVar5, (byte) 6);
                                        bfVar4.CQ(objBV28);
                                    }
                                    j6.w wVarP3 = m1.x.P(wVarP2, (p69.k) objBV28);
                                    boolean zBooleanValue2 = ((Boolean) dqVar7.getValue()).booleanValue();
                                    if (mgVar6 != null) {
                                        z39 = jVar16 != null;
                                    }
                                    g51.h.B(bfVar4, d5.t.B7(wVarP3, dlVarB0, zBooleanValue2, null, z39, 4), e4.b5.B(e4.q.D, j6.c.K1, bfVar4, 0));
                                    h9.cs csVarB = e36.bp.B.B(fxVar);
                                    final String str5 = str3;
                                    final p69.j jVar17 = jVar14;
                                    final boolean z41 = z35;
                                    final k61.cp cpVar6 = cpVar5;
                                    final rd rdVar3 = rdVar2;
                                    final pf pfVar3 = pfVar2;
                                    final boolean z42 = z37;
                                    final e36.p pVar3 = pVar2;
                                    final h9.cf cfVar7 = cfVar4;
                                    final p69.j jVar18 = jVar15;
                                    final String str6 = str4;
                                    final boolean z43 = z38;
                                    h9.j.C(csVarB, i9.k.G(532969169, new p69.j() { // from class: e32.cz
                                        @Override // p69.j
                                        public final Object invoke(Object obj8, Object obj9) {
                                            i9.d dVarG4;
                                            List list = rdVar3.F;
                                            h9.m mVar4 = (h9.m) obj8;
                                            int iIntValue4 = ((Integer) obj9).intValue();
                                            h9.bf bfVar5 = (h9.bf) mVar4;
                                            if (bfVar5.C1((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                                                String str7 = str5;
                                                byte b44 = 1;
                                                if (str7 == null) {
                                                    bfVar5.CD(-809519027);
                                                    bfVar5.Z(false);
                                                    dVarG4 = null;
                                                } else {
                                                    bfVar5.CD(-809519026);
                                                    dVarG4 = i9.k.G(-447922465, new e19.bh(str7, b44), bfVar5);
                                                    bfVar5.Z(false);
                                                }
                                                g4.B(dVarG4, false, null, null, null, null, null, bfVar5, 48, 124);
                                                p69.j jVar19 = jVar17;
                                                boolean z44 = z41;
                                                g4.B(jVar19, z44, cpVar6, list, null, null, null, bfVar5, 512, 112);
                                                int[] iArr3 = iArr2;
                                                boolean zN5 = bfVar5.N(iArr3);
                                                Object objBV29 = bfVar5.BV();
                                                h9.cf cfVar8 = cfVar6;
                                                h9.bs bsVar4 = h9.l.B;
                                                if (zN5 || objBV29 == bsVar4) {
                                                    objBV29 = new e19.bf(iArr3, cfVar5, cfVar8, (byte) 9);
                                                    bfVar5.CQ(objBV29);
                                                }
                                                p69.b bVar26 = (p69.b) objBV29;
                                                pf pfVar4 = pfVar3;
                                                pfVar4.getClass();
                                                boolean zL9 = bfVar5.L(pfVar4);
                                                Object objBV30 = bfVar5.BV();
                                                if (zL9 || objBV30 == bsVar4) {
                                                    objBV30 = new p7(pfVar4, (byte) 1);
                                                    bfVar5.CQ(objBV30);
                                                }
                                                h9.j.J(pfVar4, (p69.g) objBV30, bfVar5);
                                                Object objBV31 = bfVar5.BV();
                                                if (objBV31 == bsVar4) {
                                                    objBV31 = h0.ct.B0(bfVar5);
                                                }
                                                m3.cf cfVar9 = (m3.cf) objBV31;
                                                boolean zL10 = bfVar5.L(pfVar4);
                                                Object objBV32 = bfVar5.BV();
                                                p58.f fVar2 = null;
                                                if (zL10 || objBV32 == bsVar4) {
                                                    objBV32 = new pc(pfVar4, fVar2, b44);
                                                    bfVar5.CQ(objBV32);
                                                }
                                                h9.j.L(bfVar5, pfVar4, (p69.j) objBV32);
                                                boolean zL11 = bfVar5.L(bVar26) | bfVar5.N(cfVar9);
                                                boolean z45 = z42;
                                                boolean zM = zL11 | bfVar5.M(z45) | bfVar5.L(pfVar4);
                                                Object objBV33 = bfVar5.BV();
                                                if (zM || objBV33 == bsVar4) {
                                                    objBV33 = new p9(bVar26, cfVar9, pfVar4, z45);
                                                    bfVar5.CQ(objBV33);
                                                }
                                                j6.s sVar = j6.s.CF;
                                                j6.w wVarP4 = m1.x.P(sVar, (p69.k) objBV33);
                                                Object objBV34 = bfVar5.BV();
                                                if (objBV34 == bsVar4) {
                                                    objBV34 = new bn1(cfVar7, (byte) 7);
                                                    bfVar5.CQ(objBV34);
                                                }
                                                j6.w wVarV = m1.x.V(wVarP4, (p69.g) objBV34);
                                                j6.m mVar5 = j6.c.CF;
                                                g51.h.B(bfVar5, wVarV, e4.z.D(mVar5, false));
                                                g4.N(jVar18, str6, z44, list, z43, bfVar5, 0, 0);
                                                bfVar5.Z(true);
                                                e36.p pVar4 = pVar3;
                                                if (pVar4 == null || z44) {
                                                    bfVar5.CD(-808806863);
                                                } else {
                                                    bfVar5.CD(1082286904);
                                                    e36.l.P(pVar4, bfVar5, 0);
                                                }
                                                bfVar5.Z(false);
                                                Object objBV35 = bfVar5.BV();
                                                if (objBV35 == bsVar4) {
                                                    objBV35 = new bn1(cfVar8, (byte) 8);
                                                    bfVar5.CQ(objBV35);
                                                }
                                                g51.h.B(bfVar5, m1.x.V(sVar, (p69.g) objBV35), e4.z.D(mVar5, false));
                                                g4.B(jVar16, z40, null, null, null, null, null, bfVar5, 0, 124);
                                                bfVar5.Z(true);
                                            } else {
                                                bfVar5.C4();
                                            }
                                            return p51.b2.B;
                                        }
                                    }, bfVar4), bfVar4, 48);
                                    bfVar4.Z(true);
                                } else {
                                    bfVar4.C4();
                                }
                                return p51.b2.B;
                            }
                        }, bfVar3);
                        final p69.j jVar16 = jVar5;
                        final int i114 = i;
                        final p69.g gVar5 = gVar2;
                        final i9.d dVar7 = dVar5;
                        final float f103 = f101;
                        final o6.h hVar8 = hVar6;
                        g4.D(hVar5, bVar5, z15, bVar21, dVarG2, dVar2, dVar3, dVar4, wVarF, b5VarB, dVarG3, i9.k.G(-2073379846, new p69.j() { // from class: e32.cr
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
                            @Override // p69.j
                            public final Object invoke(Object obj6, Object obj7) {
                                j6.w wVar11;
                                h9.m mVar3 = (h9.m) obj6;
                                int iIntValue3 = ((Integer) obj7).intValue();
                                j6.m mVar4 = j6.c.CF;
                                byte b44 = 2;
                                h9.bf bfVar4 = (h9.bf) mVar3;
                                boolean zC1 = bfVar4.C1((iIntValue3 & 3) != 2, iIntValue3 & 1);
                                p51.b2 b2Var2 = p51.b2.B;
                                if (!zC1) {
                                    bfVar4.C4();
                                    return b2Var2;
                                }
                                j6.w wVar12 = j6.s.CF;
                                p69.j jVar17 = jVar16;
                                if (jVar17 == null) {
                                    bfVar4.CD(-2134266807);
                                    bfVar4.Z(false);
                                } else {
                                    bfVar4.CD(-2134266806);
                                    float f104 = k47.b1.B;
                                    g51.h.B(bfVar4, m1.x.P(wVar12, new e28.b(b44)), e4.z.D(mVar4, false));
                                    t6.b8.H(jVar17, bfVar4, 0, true, false);
                                }
                                int i115 = i114;
                                n nVar3 = nVar2;
                                if (i115 <= 0 && (nVar3 == null || !((Boolean) nVar3.X.getValue()).booleanValue())) {
                                    bfVar4.CD(-2133107096);
                                    bfVar4.Z(false);
                                    return b2Var2;
                                }
                                bfVar4.CD(-2133904726);
                                h9.c6 c6VarBS6 = h9.j.BS(gVar5, bfVar4);
                                if (nVar3 != null && (wVar11 = nVar3.B1) != null) {
                                    wVar12 = wVar11;
                                }
                                j6.w wVarP2 = m1.x.P(wVar12, new k47.cv(f103, hVar8));
                                float f105 = k47.b1.B;
                                j6.w wVarP3 = m1.x.P(wVarP2, new e28.b(b44));
                                boolean zL8 = bfVar4.L(c6VarBS6) | bfVar4.L(nVar3);
                                Object objBV23 = bfVar4.BV();
                                h9.bs bsVar3 = h9.l.B;
                                if (zL8 || objBV23 == bsVar3) {
                                    objBV23 = new e00.cv(nVar3, c6VarBS6, (byte) 14);
                                    bfVar4.CQ(objBV23);
                                }
                                g51.h.B(bfVar4, m1.x.V(wVarP3, (p69.g) objBV23), e4.z.D(mVar4, false));
                                dVar7.invoke(bfVar4, 0);
                                bfVar4.Z(true);
                                boolean zL9 = bfVar4.L(c6VarBS6);
                                Object objBV24 = bfVar4.BV();
                                if (zL9 || objBV24 == bsVar3) {
                                    objBV24 = new d37.bq(c6VarBS6, (byte) 28);
                                    bfVar4.CQ(objBV24);
                                }
                                h9.j.J(b2Var2, (p69.g) objBV24, bfVar4);
                                bfVar4.Z(false);
                                return b2Var2;
                            }
                        }, bfVar3), jVar9, dVarG, wVarTS2, z36, z8, gVar, bVar4, wVarTS, wVarP, z16, z31, cpVar4, bVar19, bfVar3, 24576, 54, 4096, 0);
                        bfVar3.Z(true);
                    } else {
                        bfVar3.C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, ((i107 << 3) & 112) | 12812296);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: e32.cm
                @Override // p69.j
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iC2 = h9.j.C2(i24 | 1);
                    int iC3 = h9.j.C2(i39);
                    int iC4 = h9.j.C2(i100);
                    int iC5 = h9.j.C2(i101);
                    int iC6 = h9.j.C2(i102);
                    int iC7 = h9.j.C2(i103);
                    int iC8 = h9.j.C2(i104);
                    g4.H(b2Var, rdVar, bVar, bVar2, bVar3, bVar4, dqVar, z, gVar, z8, jVar, jVar2, pVar, z10, str, jVar3, str2, f, wVar, bVar5, hVar, gVar2, pfVar, z11, bVar6, bVar7, dVar, dVar2, dVar3, dVar4, wVar2, wVar3, jVar4, mgVar, set, bVar8, bVar9, bzVar, bVar10, jVar5, i, nVar, dVar5, jVar6, bVar11, z12, z13, gVar3, z14, bVar12, bVar13, bVar14, bVar15, bVar16, jVar7, c0Var, bVar17, blVar, dlVar, b7Var, bVar18, f9Var, z15, z16, wVar4, wVar5, jVar8, jVar9, hVar2, (h9.m) obj3, iC2, iC3, iC4, iC5, iC6, iC7, iC8);
                    return p51.b2.B;
                }
            };
        }
    }
}
