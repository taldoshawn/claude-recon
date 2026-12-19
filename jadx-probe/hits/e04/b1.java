package e04;

import com.anthropic.claude.mainactivity.AssistantOverlayActivity;
import d08.c6;
import d09.fr;
import d3.ck;
import d37.db;
import d71.mj;
import d72.pf;
import e00.fs;
import e90.br;
import f16.p6;
import f19.cb;
import f19.gc;
import f34.fq;
import f36.jx;
import f36.l9;
import f44.ft;
import h0.kt;
import h07.bv;
import h14.f4;
import h14.fc;
import h14.g1;
import h75.bt;
import h9.bf;
import h9.ct;
import i79.cs;
import j24.cm;
import j34.b8;
import j82.bc_;
import j82.bg;
import j83.dt;
import j83.xd;
import j84.cw1;
import j84.h9;
import j84.vm;
import j93.cp;
import java.util.List;
import k51.bz;
import k51.c0;
import k61.cn;
import k73.bh;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final class b1 implements g82.p {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public b1(AssistantOverlayActivity assistantOverlayActivity, String str) {
        this.CF = (byte) 8;
        this.CH = assistantOverlayActivity;
        this.CG = str;
    }

    @Override // g82.p
    public final void WP(h9.m mVar, int i) {
        byte b = 25;
        byte b44 = 27;
        byte b56 = 26;
        byte b78 = 1;
        switch (this.CF) {
            case 0:
                bf bfVar = (bf) mVar;
                bfVar.CG(1434998772);
                if (g51.d.J9(bfVar, g51.d.F(bfVar, this, i, i))) {
                    g1.B.C(0, 3072, 4, bfVar, c0.D(j6.s.CF, (bz) this.CH, new bz[0], bfVar, 6), (String) this.CG);
                } else {
                    bfVar.C4();
                }
                ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    ctVarB5.F = new fs(this, i, (byte) 5);
                }
                break;
            case 1:
                bf bfVar2 = (bf) mVar;
                bfVar2.CG(-508965395);
                if (g51.d.J9(bfVar2, g51.d.F(bfVar2, this, i, i))) {
                    f07.b5.D((c6) this.CG, ((d) this.CH).K2, bfVar2, 0);
                } else {
                    bfVar2.C4();
                }
                ct ctVarB6 = bfVar2.B5();
                if (ctVarB6 != null) {
                    ctVarB6.F = new fs(this, i, (byte) 8);
                }
                break;
            case 2:
                bf bfVar3 = (bf) mVar;
                bfVar3.CG(1425955713);
                if (g51.d.J9(bfVar3, g51.d.F(bfVar3, this, i, i))) {
                    p51.k kVar = new p51.k((String) this.CG, (List) this.CH);
                    ck ckVar = cp.B2;
                    i9.d dVar = pf.D;
                    if (dVar == null) {
                        dVar = new i9.d(1764016840, new e28.b((byte) 24), false);
                        pf.D = dVar;
                    }
                    d2.r.R(kVar, null, ckVar, "Shared Chat Title", dVar, bfVar3, 27648, 2);
                } else {
                    bfVar3.C4();
                }
                ct ctVarB7 = bfVar3.B5();
                if (ctVarB7 != null) {
                    ctVarB7.F = new fs(this, i, b56);
                }
                break;
            case 3:
                gc gcVar = (gc) this.CH;
                bh bhVar = (bh) this.CG;
                bf bfVar4 = (bf) mVar;
                bfVar4.CG(1652575115);
                if (g51.d.J9(bfVar4, g51.d.F(bfVar4, this, i, i))) {
                    f08.b.B1(bhVar.B.J5(), (p69.b) g51.r.C(bfVar4, bfVar4.L(bhVar) | bfVar4.L(gcVar), new cb(bhVar, gcVar, (byte) 0)), bfVar4, 0);
                } else {
                    bfVar4.C4();
                }
                ct ctVarB8 = bfVar4.B5();
                if (ctVarB8 != null) {
                    ctVarB8.F = new br(this, i, (byte) 25);
                }
                break;
            case 4:
                bf bfVar5 = (bf) mVar;
                bfVar5.CG(470317494);
                if (g51.d.J9(bfVar5, g51.d.F(bfVar5, this, i, i))) {
                    String str = (String) this.CG;
                    fq fqVarBK = com.anthropic.claude.code.remote.bottomsheet.n.BK((p6) this.CH);
                    jx.Q(str, fqVarBK != null ? new l9(fqVarBK.JX.B.size(), fqVarBK.JZ, fqVarBK.K0) : null, null, bfVar5, 0);
                } else {
                    bfVar5.C4();
                }
                ct ctVarB9 = bfVar5.B5();
                if (ctVarB9 != null) {
                    ctVarB9.F = new br(this, i, (byte) 27);
                }
                break;
            case 5:
                bf bfVar6 = (bf) mVar;
                bfVar6.CG(-962892608);
                if (g51.d.J9(bfVar6, g51.d.F(bfVar6, this, i, i))) {
                    j6.w wVar = (j6.w) this.CG;
                    p69.j jVar = (p69.j) this.CH;
                    g51.h.B(bfVar6, wVar, e4.z.D(j6.c.CF, false));
                    j93.b3 b3Var = j93.b4.B;
                    kt.B(j93.b4.D(bfVar6).W.B.L, i9.k.G(1690039927, new mj(jVar, b), bfVar6), bfVar6, 48);
                    bfVar6.Z(true);
                } else {
                    bfVar6.C4();
                }
                ct ctVarB10 = bfVar6.B5();
                if (ctVarB10 != null) {
                    ctVarB10.F = new ft(this, i, (byte) 13);
                }
                break;
            case 6:
                bf bfVar7 = (bf) mVar;
                bfVar7.CG(-1344391151);
                int i24 = i;
                if ((i & 6) == 0) {
                    i24 = (bfVar7.L(this) ? 4 : 2) | i;
                }
                if (bfVar7.C1((i24 & 3) != 2, i24 & 1)) {
                    bv.F((j6.w) this.CH, (String) this.CG, bfVar7, 0);
                } else {
                    bfVar7.C4();
                }
                ct ctVarB11 = bfVar7.B5();
                if (ctVarB11 != null) {
                    ctVarB11.F = new ft(this, i, (byte) 22);
                }
                break;
            case 7:
                bf bfVar8 = (bf) mVar;
                bfVar8.CG(899525560);
                if (g51.d.J9(bfVar8, g51.d.F(bfVar8, this, i, i))) {
                    String str2 = ((g65.c) this.CG).JZ;
                    j93.b3 b3Var2 = j93.b4.B;
                    kt.C(str2, n1.x.C(c0.D(j6.s.CF, (bz) this.CH, new bz[0], bfVar8, 6), false, (p69.g) g51.r.C(bfVar8, false, new bt((byte) 15))), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar8).W.B.P, bfVar8, 0, 0, 131068);
                } else {
                    bfVar8.C4();
                }
                ct ctVarB12 = bfVar8.B5();
                if (ctVarB12 != null) {
                    ctVarB12.F = new fc(this, i, (byte) 7);
                }
                break;
            case 8:
                String str3 = (String) this.CG;
                AssistantOverlayActivity assistantOverlayActivity = (AssistantOverlayActivity) this.CH;
                bf bfVar9 = (bf) mVar;
                bfVar9.CG(-142729101);
                if (g51.d.J9(bfVar9, g51.d.F(bfVar9, this, i, i))) {
                    f4.B.F(g98.d.F.DR, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1402d8, bfVar9), null, null, false, null, null, null, null, null, null, (p69.b) g51.r.C(bfVar9, bfVar9.N(assistantOverlayActivity) | bfVar9.L(str3), new h93.c0(assistantOverlayActivity, str3, (byte) 7)), bfVar9, 0, 384, 2044);
                } else {
                    bfVar9.C4();
                }
                ct ctVarB13 = bfVar9.B5();
                if (ctVarB13 != null) {
                    ctVarB13.F = new fc(this, i, (byte) 13);
                }
                break;
            case 9:
                b8 b8Var = (b8) this.CH;
                j34.k kVar2 = (j34.k) this.CG;
                bf bfVar10 = (bf) mVar;
                bfVar10.CG(1441638106);
                if (g51.d.J9(bfVar10, g51.d.F(bfVar10, this, i, i))) {
                    i93.p.J((p69.b) g51.r.C(bfVar10, bfVar10.L(kVar2), new j34.j(kVar2, b78)), (p69.b) g51.r.C(bfVar10, bfVar10.L(kVar2) | bfVar10.N(b8Var), new cm(kVar2, b8Var, b44)), bfVar10, 0);
                } else {
                    bfVar10.C4();
                }
                ct ctVarB14 = bfVar10.B5();
                if (ctVarB14 != null) {
                    ctVarB14.F = new cs((Object) this, i, (byte) 17);
                }
                break;
            case 10:
                bf bfVar11 = (bf) mVar;
                bfVar11.CG(-1818194073);
                if (g51.d.J9(bfVar11, g51.d.F(bfVar11, this, i, i))) {
                    j34.w.M(((j34.n) this.CG).CP.H(), (p69.b) g51.r.C(bfVar11, false, new j27.k((h9.c6) this.CH, (byte) 17)), bfVar11, 48);
                } else {
                    bfVar11.C4();
                }
                ct ctVarB15 = bfVar11.B5();
                if (ctVarB15 != null) {
                    ctVarB15.F = new cs((Object) this, i, (byte) 18);
                }
                break;
            case 11:
                j82.b bVar = (j82.b) this.CG;
                bf bfVar12 = (bf) mVar;
                bfVar12.CG(1124426330);
                if (g51.d.J9(bfVar12, g51.d.F(bfVar12, this, i, i))) {
                    j82.bh.J(bVar.C().B42(), bVar.C, cn.B(j6.s.CF, (k61.cp) this.CH).TS(vm.P((p69.b) g51.r.C(bfVar12, bfVar12.L(bVar), new bc_(bVar, (byte) 4)), (p69.b) g51.r.C(bfVar12, false, new db((byte) 26)), null, bfVar12, 48, 4)), bfVar12, 0);
                } else {
                    bfVar12.C4();
                }
                ct ctVarB16 = bfVar12.B5();
                if (ctVarB16 != null) {
                    ctVarB16.F = new bg(this, i, (byte) 1);
                }
                break;
            case 12:
                bf bfVar13 = (bf) mVar;
                bfVar13.CG(-649370706);
                if (g51.d.J9(bfVar13, g51.d.F(bfVar13, this, i, i))) {
                    h9.B2((dt) this.CG, (p69.b) this.CH, bfVar13, 0);
                } else {
                    bfVar13.C4();
                }
                ct ctVarB17 = bfVar13.B5();
                if (ctVarB17 != null) {
                    ctVarB17.F = new bg(this, i, (byte) 6);
                }
                break;
            default:
                bf bfVar14 = (bf) mVar;
                bfVar14.CG(130438991);
                if (g51.d.J9(bfVar14, g51.d.F(bfVar14, this, i, i))) {
                    cw1.H((xd) this.CG, (fr) this.CH, bfVar14, 0);
                } else {
                    bfVar14.C4();
                }
                ct ctVarB18 = bfVar14.B5();
                if (ctVarB18 != null) {
                    ctVarB18.F = new bg(this, i, (byte) 26);
                }
                break;
        }
    }

    public /* synthetic */ b1(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }
}
