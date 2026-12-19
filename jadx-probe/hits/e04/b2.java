package e04;

import d72.nt;
import e00.fs;
import e4.dn;
import e90.br;
import f04.fh;
import f36.fw;
import h0.kt;
import h14.fc;
import h14.h3;
import h9.bf;
import h9.ct;
import i52.b9;
import i54.cl;
import i54.f2;
import j18.d15;
import j82.bg;
import j83.v5;
import j84.b01;
import j84.c51;
import j93.cq;
import k51.bz;
import k51.k2;

/* JADX INFO: loaded from: classes4.dex */
public final class b2 implements g82.p {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    public b2(f2 f2Var, String str, i53.z zVar, p69.g gVar) {
        this.CF = (byte) 3;
        this.CH = f2Var;
        this.CG = str;
        this.CJ = zVar;
        this.CK = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x020f  */
    @Override // g82.p
    public final void WP(h9.m mVar, int i) {
        boolean z;
        boolean z8;
        byte b = this.CF;
        j6.s sVar = j6.s.CF;
        Object obj = this.CK;
        Object obj2 = this.CJ;
        Object obj3 = this.CG;
        Object obj4 = this.CH;
        switch (b) {
            case 0:
                bf bfVar = (bf) mVar;
                bfVar.CG(-239330512);
                if (g51.d.J9(bfVar, g51.d.F(bfVar, this, i, i))) {
                    String str = (String) obj3;
                    e89.m mVar2 = (e89.m) obj4;
                    String str2 = mVar2.H;
                    if (mVar2 == ((e89.m) obj2)) {
                        z = ((h3) obj).P() ? false : true;
                    }
                    nt.B0(str, str2, z, bfVar, 0);
                } else {
                    bfVar.C4();
                }
                ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    ctVarB5.F = new fs(this, i, (byte) 7);
                }
                break;
            case 1:
                bf bfVar2 = (bf) mVar;
                bfVar2.CG(-1907089001);
                if (g51.d.J9(bfVar2, g51.d.F(bfVar2, this, i, i))) {
                    fh.G(48, 1, bfVar2, i9.k.G(1649992732, new g((k2) obj4, (bz) obj2, (String) obj3, (i9.d) obj, (byte) 20), bfVar2), null);
                } else {
                    bfVar2.C4();
                }
                ct ctVarB6 = bfVar2.B5();
                if (ctVarB6 != null) {
                    ctVarB6.F = new br(this, i, (byte) 10);
                }
                break;
            case 2:
                p69.g gVar = (p69.g) obj3;
                bf bfVar3 = (bf) mVar;
                bfVar3.CG(-339130371);
                if (g51.d.J9(bfVar3, g51.d.F(bfVar3, this, i, i))) {
                    d15 d15Var = (d15) obj4;
                    p69.b bVar = (p69.b) obj2;
                    i9.d dVar = (i9.d) obj;
                    g51.h.B(bfVar3, e4.q.B8(m1.x.V(sVar, (p69.g) g51.r.C(bfVar3, bfVar3.L(gVar), new e46.l(gVar, (byte) 17))), 0.0f, ((Boolean) bfVar3.Q(cq.B)).booleanValue() ? 8.0f : 0.0f, 1), e4.z.D(j6.c.CF, false));
                    if (d15Var != null) {
                        bfVar3.CD(-436615461);
                        fw.B5(d15Var, bVar, null, bfVar3, 0);
                    } else {
                        e8.l.B5(bfVar3, -436613526, 0, dVar, bfVar3);
                    }
                    bfVar3.Z(false);
                    bfVar3.Z(true);
                } else {
                    bfVar3.C4();
                }
                ct ctVarB7 = bfVar3.B5();
                if (ctVarB7 != null) {
                    ctVarB7.F = new br(this, i, (byte) 15);
                }
                break;
            case 3:
                bf bfVar4 = (bf) mVar;
                bfVar4.CG(-1335418893);
                if (g51.d.J9(bfVar4, g51.d.F(bfVar4, this, i, i))) {
                    if (((f2) obj4) != null) {
                        bfVar4.CD(857666015);
                        z8 = !cl.F(bfVar4);
                        bfVar4.Z(false);
                    } else {
                        bfVar4.CD(817843926);
                        bfVar4.Z(false);
                        z8 = false;
                    }
                    if (z8) {
                        bfVar4.CD(857666529);
                        g51.h.B(bfVar4, dn.H(sVar, 1.0f), e4.z.D(j6.c.CK, false));
                        h05.k.B8((i53.z) obj2, (f2) obj4, (p69.g) obj, null, bfVar4, 0, 8);
                        bfVar4.Z(true);
                    } else {
                        bfVar4.CD(857669194);
                        fh.F((String) obj3, n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar4, false, new b9((byte) 11))), null, bfVar4, 0, 12);
                    }
                    bfVar4.Z(false);
                } else {
                    bfVar4.C4();
                }
                ct ctVarB8 = bfVar4.B5();
                if (ctVarB8 != null) {
                    ctVarB8.F = new fc(this, i, (byte) 20);
                }
                break;
            default:
                String str3 = (String) obj3;
                v5 v5Var = (v5) obj2;
                b01 b01Var = (b01) obj4;
                bf bfVar5 = (bf) mVar;
                bfVar5.CG(-1020177346);
                if (g51.d.J9(bfVar5, g51.d.F(bfVar5, this, i, i))) {
                    j93.b3 b3Var = j93.b4.B;
                    kt.C((String) obj, n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar5, bfVar5.L(b01Var) | bfVar5.L(v5Var) | bfVar5.L(str3), new c51(b01Var, v5Var, str3, (byte) 14))), 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, j93.b4.D(bfVar5).W.B.L, bfVar5, 0, 24960, 110588);
                } else {
                    bfVar5.C4();
                }
                ct ctVarB9 = bfVar5.B5();
                if (ctVarB9 != null) {
                    ctVarB9.F = new bg(this, i, (byte) 20);
                }
                break;
        }
    }

    public /* synthetic */ b2(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CK = obj4;
    }

    public /* synthetic */ b2(Object obj, Object obj2, String str, Object obj3, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CG = str;
        this.CK = obj3;
    }
}
