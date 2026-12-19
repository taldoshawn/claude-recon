package f16;

import android.content.Context;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public abstract class cj3 {
    public static final q13.g B = new q13.g(g51.p.B(bl.class), (byte) 0);

    public static final p6 B(final String str, final bq2 bq2Var, final String str2, final String str3, final j18.dq0 dq0Var, final c43 c43Var, final c70.jt jtVar, final boolean z, final boolean z8, final String str4, final String str5, final p51.k kVar, final boolean z10, final Boolean bool, final p93.p pVar, final p93.p pVar2, final boolean z11, h9.m mVar, int i) {
        final g16.b2 b2VarB = g17.b.B(mVar);
        byte b = 3;
        final h9.c6 c6VarBG = i93.bm.BG(new Object[0], B, (p69.b) g51.r.C(mVar, false, new c70((byte) 3)), mVar);
        p70.b7 b7Var = new p70.b7();
        final List list = (List) j3.b.G(new Object[0], j3.b.C(new f19.hz(new e77.bh((Object) b7Var, z11, (byte) 14), (byte) 15), new f33.c1((byte) 9)), (p69.b) g51.r.C(mVar, false, new c70((byte) 4)), mVar, 384);
        h9.bf bfVar = (h9.bf) mVar;
        boolean zM = bfVar.M(z8) | bfVar.J(jtVar != null ? jtVar.ordinal() : -1) | bfVar.L(c43Var) | bfVar.L(str3 != null ? new k32.d9(str3) : null) | bfVar.N(b2VarB) | bfVar.L(str != null ? new k32.f5(str) : null) | bfVar.N(dq0Var) | bfVar.M(z) | bfVar.L(str4 != null ? new k32.f2(str4) : null);
        boolean z12 = true;
        if ((((57344 & i) ^ 24576) <= 16384 || !bfVar.N(pVar)) && (i & 24576) != 16384) {
            z12 = false;
        }
        boolean z13 = zM | z12;
        boolean z14 = true;
        if ((((458752 & i) ^ 196608) <= 131072 || !bfVar.N(pVar2)) && (i & 196608) != 131072) {
            z14 = false;
        }
        boolean z15 = z13 | z14;
        boolean z16 = true;
        if ((((i & 14) ^ 6) <= 4 || !bfVar.L(str5)) && (i & 6) != 4) {
            z16 = false;
        }
        boolean z17 = z15 | z16;
        boolean z18 = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar.L(kVar)) && (i & 48) != 32) {
            z18 = false;
        }
        boolean z19 = z17 | z18;
        boolean z20 = true;
        if ((((i & 896) ^ 384) <= 256 || !bfVar.M(z10)) && (i & 384) != 256) {
            z20 = false;
        }
        boolean z21 = z19 | z20;
        boolean z22 = true;
        if ((((i & 7168) ^ 3072) <= 2048 || !bfVar.L(bool)) && (i & 3072) != 2048) {
            z22 = false;
        }
        boolean zL = bfVar.L(str2) | bfVar.L(c6VarBG) | z22 | z21 | bfVar.L(bq2Var);
        boolean z23 = true;
        if ((((3670016 & i) ^ 1572864) <= 1048576 || !bfVar.M(z11)) && (i & 1572864) != 1048576) {
            z23 = false;
        }
        p6 p6Var = (p6) l01.b.Q(p70.b8.B(p6.class), l01.b.L(p70.b8.B(p6.class)), null, (p69.g) g51.r.C(mVar, bfVar.N(list) | z23 | zL, new p69.g() { // from class: f16.ch9
            /* JADX WARN: Code duplicated, block: B:38:0x0671  */
            /* JADX WARN: Code duplicated, block: B:99:0x077a  */
            @Override // p69.g
            public final Object invoke(Object obj) {
                boolean z24;
                boolean z25;
                String str6;
                l01.bd bdVar = (l01.bd) obj;
                g16.b2 b2Var = b2VarB;
                Context context = (Context) b2Var.G(Context.class, null);
                g25.m mVar2 = (g25.m) b2Var.G(g25.m.class, null);
                g12.j jVar = (g12.j) b2Var.G(g12.j.class, null);
                g37.j jVar2 = (g37.j) b2Var.G(g37.j.class, null);
                g73.b bVar = (g73.b) b2Var.G(g73.b.class, null);
                b09 b09Var = (b09) b2Var.G(b09.class, null);
                String str7 = str;
                String str8 = str3;
                if (str7 == null) {
                    str7 = null;
                    if (str8 != null) {
                        String strP = b09Var.P(str8);
                        k32.f5 f5Var = strP != null ? new k32.f5(strP) : null;
                        if (f5Var != null) {
                            str7 = f5Var.B;
                        }
                    }
                }
                d68.dm dmVar = (d68.dm) b2Var.G(d68.dm.class, null);
                if (b2Var.J(f36.b.class, null) == null) {
                    j10.nl nlVar = (j10.nl) b2Var.G(j10.nl.class, null);
                    zf zfVar = (zf) b2Var.G(zf.class, null);
                    e93.d dVar = (e93.d) b2Var.G(e93.d.class, null);
                    List listH = b2Var.H(xx.class);
                    zq zqVar = (zq) b2Var.G(zq.class, null);
                    xq xqVar = (xq) b2Var.G(xq.class, null);
                    List listH2 = b2Var.H(dh7.class);
                    j10.j2 j2Var = (j10.j2) b2Var.G(j10.j2.class, null);
                    j10.lh lhVar = (j10.lh) b2Var.G(j10.lh.class, null);
                    f33.c86 c86Var = (f33.c86) b2Var.G(f33.c86.class, null);
                    j10.f0 f0Var = (j10.f0) b2Var.G(j10.f0.class, null);
                    j10.f3 f3Var = (j10.f3) b2Var.G(j10.f3.class, null);
                    j10.lm lmVar = (j10.lm) b2Var.G(j10.lm.class, null);
                    j10.ct ctVar = (j10.ct) b2Var.G(j10.ct.class, null);
                    j10.b6 b6Var = (j10.b6) b2Var.G(j10.b6.class, null);
                    j10.h9 h9Var = (j10.h9) b2Var.G(j10.h9.class, null);
                    j10.fz fzVar = (j10.fz) b2Var.G(j10.fz.class, null);
                    d20.v vVar = (d20.v) b2Var.G(d20.v.class, null);
                    d10.l lVar = (d10.l) b2Var.G(d10.l.class, null);
                    d10.bb bbVar = (d10.bb) b2Var.G(d10.bb.class, null);
                    g68.l lVar2 = (g68.l) b2Var.G(g68.l.class, null);
                    j10.k3 k3Var = (j10.k3) b2Var.G(j10.k3.class, null);
                    f35.d dVar2 = (f35.d) b2Var.G(f35.d.class, null);
                    f33.fx fxVar = (f33.fx) b2Var.G(f33.fx.class, null);
                    h95.c cVar = (h95.c) b2Var.G(h95.c.class, null);
                    h95.n nVar = (h95.n) b2Var.G(h95.n.class, null);
                    g12.b bVar2 = (g12.b) b2Var.G(g12.b.class, null);
                    g12.z zVar = (g12.z) b2Var.G(g12.z.class, null);
                    f34.nj njVar = (f34.nj) b2Var.G(f34.nj.class, null);
                    com.anthropic.claude.code.remote.stores.b bVar3 = (com.anthropic.claude.code.remote.stores.b) b2Var.G(com.anthropic.claude.code.remote.stores.b.class, null);
                    f34.g5 g5Var = (f34.g5) b2Var.G(f34.g5.class, null);
                    f34.p pVarBL = f07.bv.BL((j10.fz) b2Var.G(j10.fz.class, null), jVar, (c68.b1) b2Var.G(c68.b1.class, null));
                    f34.d0 d0Var = (f34.d0) b2Var.G(f34.d0.class, null);
                    f34.hr hrVar = (f34.hr) b2Var.G(f34.hr.class, null);
                    f34.j1 j1Var = (f34.j1) b2Var.G(f34.j1.class, null);
                    f34.dd ddVar = (f34.dd) b2Var.G(f34.dd.class, null);
                    c68.b1 b1Var = (c68.b1) b2Var.G(c68.b1.class, null);
                    c72.bb bbVar2 = (c72.bb) b2Var.G(c72.bb.class, null);
                    f33.c31 c31VarC8 = f07.bs.C8("1.261211.51", 26121151, ((d57.b3) b2Var.G(d57.b3.class, null)).B, "release");
                    String str9 = ((k32.dg) b2Var.G(k32.dg.class, null)).B;
                    v3 v3Var = new v3(2, (f33.dg7) b2Var.G(f33.dg7.class, null), null, "", "cd4325daaa6c", 0, (byte) 25);
                    g42.bk bkVar = (g42.bk) b2Var.G(g42.bk.class, null);
                    g64.k kVar2 = (g64.k) b2Var.G(g64.k.class, null);
                    g07.b bVar4 = (g07.b) b2Var.G(g07.b.class, null);
                    q14.c cVar2 = (q14.c) b2Var.G(q14.c.class, null);
                    g66.b2 b2Var2 = (g66.b2) b2Var.G(g66.b2.class, null);
                    h68.b bVar5 = (h68.b) b2Var.G(h68.b.class, null);
                    i63.dx dxVar = (i63.dx) b2Var.G(i63.dx.class, null);
                    i70.d6 d6Var = (i70.d6) b2Var.J(i70.d6.class, null);
                    i70.d6 d6VarD = d6Var != null ? d6Var.D() : null;
                    i70.d6 d6Var2 = (i70.d6) b2Var.J(i70.d6.class, null);
                    i70.d6 d6VarD2 = d6Var2 != null ? d6Var2.D() : null;
                    i63.f1 f1Var = (i63.f1) b2Var.G(i63.f1.class, null);
                    i09.b bVar6 = (i09.b) b2Var.G(i09.b.class, null);
                    i11.g gVar = (i11.g) b2Var.G(i11.g.class, null);
                    g21.k kVar3 = (g21.k) b2Var.G(g21.k.class, null);
                    g20.b bVar7 = (g20.b) b2Var.G(g20.b.class, null);
                    f34.b9 b9Var = (f34.b9) b2Var.G(f34.b9.class, null);
                    g56.b9 b9Var2 = (g56.b9) b2Var.G(g56.b9.class, null);
                    f0 f0Var2 = (f0) b2Var.G(f0.class, null);
                    h32.h hVar = (h32.h) b2Var.G(h32.h.class, null);
                    fz fzVar2 = (fz) b2Var.G(fz.class, null);
                    if (b2Var.J(k32.f8.class, null) == null) {
                        f34.j9 j9Var = (f34.j9) b2Var.G(f34.j9.class, null);
                        j73.j jVar3 = (j73.j) b2Var.G(j73.j.class, null);
                        j77.c7 c7Var = (j77.c7) b2Var.G(j77.c7.class, null);
                        d89.d0 d0Var2 = (d89.d0) b2Var.G(d89.d0.class, null);
                        k73.gl glVar = (k73.gl) b2Var.G(k73.gl.class, null);
                        e75.b0 b0Var = (e75.b0) b2Var.G(e75.b0.class, null);
                        f15.ld ldVar = new f15.ld((e75.z) b2Var.G(e75.z.class, null), e75.z.class, "peekIsEnabled", "getPeekIsEnabled()Z", 0, (byte) 28);
                        e75.d dVar3 = (e75.d) b2Var.G(e75.d.class, null);
                        k73.bl blVar = (k73.bl) b2Var.G(k73.bl.class, null);
                        f34.mb mbVar = (f34.mb) b2Var.G(f34.mb.class, null);
                        k73.dt dtVar = (k73.dt) b2Var.G(k73.dt.class, null);
                        g66.bg bgVar = (g66.bg) b2Var.G(g66.bg.class, null);
                        cj6 cj6Var = (cj6) b2Var.J(cj6.class, null);
                        k08.bk bkVar2 = (k08.bk) b2Var.G(k08.bk.class, null);
                        j11.bq bqVar = (j11.bq) b2Var.G(j11.bq.class, null);
                        g67.v vVar2 = (g67.v) b2Var.G(g67.v.class, null);
                        g66.b6 b6Var2 = (g66.b6) b2Var.G(g66.b6.class, null);
                        f34.sf sfVar = (f34.sf) b2Var.G(f34.sf.class, null);
                        e37.c3 c3Var = (e37.c3) b2Var.J(e37.c3.class, null);
                        if (c3Var == null) {
                            c3Var = e37.c2.B;
                        }
                        f34.fs fsVar = (f34.fs) b2Var.G(f34.fs.class, null);
                        f34.rh rhVar = (f34.rh) b2Var.G(f34.rh.class, null);
                        f33.vx vxVar = (f33.vx) b2Var.G(f33.vx.class, null);
                        f34.kd kdVar = (f34.kd) b2Var.G(f34.kd.class, null);
                        j10.ms msVar = (j10.ms) b2Var.G(j10.ms.class, null);
                        d02.h hVar2 = (d02.h) b2Var.G(d02.h.class, null);
                        j10.lb lbVar = (j10.lb) b2Var.G(j10.lb.class, null);
                        if (b2Var.J(f33.b23.class, null) == null) {
                            k64.n nVar2 = (k64.n) b2Var.G(k64.n.class, null);
                            e92.fn fnVar = (e92.fn) b2Var.J(e92.fn.class, null);
                            f33.bk1 bk1Var = (f33.bk1) b2Var.G(f33.bk1.class, null);
                            f33.cn9 cn9Var = (f33.cn9) b2Var.G(f33.cn9.class, null);
                            f33.p pVar3 = (f33.p) b2Var.G(f33.p.class, null);
                            f33.fb fbVar = (f33.fb) b2Var.G(f33.fb.class, null);
                            f33.bd1 bd1Var = (f33.bd1) b2Var.G(f33.bd1.class, null);
                            c69 c69Var = new c69((d98.d12) b2Var.J(d98.d12.class, null), (byte) 4);
                            Object cj0Var = (d98.d11) b2Var.J(d98.d11.class, null);
                            if (cj0Var == null) {
                                cj0Var = new cj0();
                            }
                            w1 w1Var = new w1(0, cj0Var, null, "", "3f14f1b481ff", 0, (byte) 29);
                            j16.bt btVar = (j16.bt) b2Var.G(j16.bt.class, null);
                            j11.c8 c8Var = (j11.c8) b2Var.G(j11.c8.class, null);
                            j11.c7 c7Var2 = (j11.c7) b2Var.G(j11.c7.class, null);
                            g62.c cVar3 = (g62.c) b2Var.G(g62.c.class, null);
                            cj2 cj2Var = new cj2(0, (g30.h) b2Var.G(g30.h.class, null), null, "", "feeeafee8b12", 1, (byte) 0);
                            f92.c9 c9Var = new f92.c9((g34.g) b2Var.G(g34.g.class, null), (g62.c) b2Var.G(g62.c.class, null), (g48.k) b2Var.G(g48.k.class, null), (byte) 17);
                            f33.bz4 bz4Var = (f33.bz4) b2Var.G(f33.bz4.class, null);
                            f33.bm9 bm9Var = (f33.bm9) b2Var.G(f33.bm9.class, null);
                            f33.vh vhVar = (f33.vh) b2Var.G(f33.vh.class, null);
                            f33.bt btVar2 = (f33.bt) b2Var.G(f33.bt.class, null);
                            f33.xx xxVar = (f33.xx) b2Var.G(f33.xx.class, null);
                            f33.pg pgVar = (f33.pg) b2Var.G(f33.pg.class, null);
                            i73.g gVar2 = (i73.g) b2Var.G(i73.g.class, null);
                            i73.j jVar4 = (i73.j) b2Var.G(i73.j.class, null);
                            g29.d dVar4 = (g29.d) b2Var.G(g29.d.class, null);
                            f33.b13 b13Var = (f33.b13) b2Var.G(f33.b13.class, null);
                            f33.gp gpVar = (f33.gp) b2Var.G(f33.gp.class, null);
                            f30.b0 b0Var2 = (f30.b0) b2Var.G(f30.b0.class, null);
                            b88 b88Var = (b88) b2Var.G(b88.class, null);
                            g39.b7 b7Var2 = (g39.b7) b2Var.G(g39.b7.class, null);
                            c17.b4 b4Var = new c17.b4(new i33.b5(((f21.h) b2Var.G(f21.h.class, null)).H, (byte) 17), (byte) 13);
                            g36.r rVar = (g36.r) b2Var.G(g36.r.class, null);
                            e48.b5 b5Var = (e48.b5) b2Var.G(e48.b5.class, null);
                            f33.b70 b70Var = (f33.b70) b2Var.G(f33.b70.class, null);
                            e32.m3 m3Var = (e32.m3) b2Var.G(e32.m3.class, null);
                            ls lsVar = new ls((d54.m2) b2Var.G(d54.m2.class, null), (byte) 16);
                            b8 b8Var = (b8) b2Var.J(b8.class, null);
                            h29.b7 b7Var3 = (h29.b7) b2Var.J(h29.b7.class, null);
                            zr zrVar = (zr) b2Var.G(zr.class, null);
                            wj wjVar = (wj) b2Var.G(wj.class, null);
                            zt ztVar = (zt) b2Var.G(zt.class, null);
                            j16.q qVar = (j16.q) b2Var.G(j16.q.class, null);
                            p93.cd cdVar = ((j10.h2) b2Var.G(j10.h2.class, null)).C;
                            db4 db4Var = new db4((d29.b4) b2Var.G(d29.b4.class, null), ((g66.bg) b2Var.G(g66.bg.class, null)).F, new f15.h4((g20.b) b2Var.G(g20.b.class, null), (byte) 2));
                            f44.dw dwVar = (f44.dw) b2Var.J(f44.dw.class, null);
                            if (b2Var.J(c.class, null) == null) {
                                d71.h7 h7Var = new d71.h7(b2Var, mVar2, jVar, bVar, c6VarBG, (byte) 7);
                                f15.n2 n2Var = new f15.n2(jVar, context, b2Var, null, (byte) 2);
                                d72.cj cjVar = new d72.cj(b2Var, (p58.f) null, (byte) 4);
                                cj1 cj1Var = cj1.CF;
                                p6 p6Var2 = new p6(str7, str8, b09Var, dmVar, dq0Var, c43Var, jtVar, z, z8, str4, pVar, pVar2, str5, kVar, z10, bool, nlVar, zfVar, dVar, listH, zqVar, xqVar, listH2, j2Var, lhVar, c86Var, f0Var, f3Var, lmVar, ctVar, b6Var, h9Var, fzVar, vVar, lVar, bbVar, lVar2, k3Var, dVar2, fxVar, cVar, nVar, jVar, bVar2, zVar, njVar, bVar3, g5Var, pVarBL, d0Var, hrVar, j1Var, ddVar, b1Var, bbVar2, "android", c31VarC8, str9, h7Var, v3Var, n2Var, cjVar, bkVar, kVar2, bVar4, cVar2, b2Var2, bVar5, dxVar, d6VarD, d6VarD2, f1Var, bVar6, gVar, kVar3, bVar7, b9Var, b9Var2, f0Var2, hVar, fzVar2, j9Var, jVar3, c7Var, d0Var2, glVar, b0Var, ldVar, dVar3, blVar, mbVar, dtVar, bgVar, cj6Var, bkVar2, bqVar, vVar2, b6Var2, sfVar, c3Var, fsVar, rhVar, vxVar, kdVar, msVar, hVar2, lbVar, nVar2, fnVar, bk1Var, cn9Var, pVar3, fbVar, bd1Var, c69Var, new bm2(b2Var, (byte) 5), w1Var, btVar, jVar2, c8Var, c7Var2, cVar3, cj2Var, c9Var, bz4Var, bm9Var, vhVar, btVar2, xxVar, pgVar, bVar, gVar2, jVar4, dVar4, b13Var, gpVar, b0Var2, b88Var, b7Var2, b4Var, rVar, b5Var, new e78.n(b2Var, (byte) 2), new e78.m(b2Var, (byte) 8), new fs(b2Var, (byte) 8), new e78.n(b2Var, (byte) 3), new d43.k(b2Var, (byte) 8), b70Var, m3Var, lsVar, b8Var, zrVar, wjVar, ztVar, qVar, new d55.b(b2Var, jVar, (byte) 8), new hm(b2Var, bVar, (byte) 29), cdVar, new d43.k(b2Var, (byte) 9), db4Var, dwVar, b7Var3);
                                boolean z26 = p6Var2.BM8() instanceof f33.z2;
                                p90.b8 b8Var2 = p6Var2.CF;
                                if (z26) {
                                    p90.b9.BF(b8Var2, null, 0, new nb(p6Var2, (byte) 6), 3);
                                }
                                bq2 bq2Var2 = bq2Var;
                                if (bq2Var2 != null) {
                                    z24 = bq2Var2.equals(new bq2(null, bq2Var2.D, bq2Var2.H, null, 91));
                                }
                                boolean z27 = p6Var2.BM8() instanceof f33.z2;
                                boolean z28 = p6Var2.JX;
                                byte b44 = 7;
                                if (z27 && !z28 && z24) {
                                    p6Var2.BJ5.K();
                                    p90.b9.BF(b8Var2, null, 0, new nb(p6Var2, b44), 3);
                                }
                                g3.w wVar = p6Var2.WV;
                                f33.xs xsVar = p6Var2.BB7;
                                if (bq2Var2 != null) {
                                    String str10 = bq2Var2.JX;
                                    if (str10 != null) {
                                        p6Var2.RB();
                                        d68.q qVar2 = new d68.q(str10, null);
                                        if (!(p6Var2.BM8() instanceof f33.z2)) {
                                            p6Var2.BV0.setValue(Boolean.TRUE);
                                            p90.b9.BF(b8Var2, null, 0, new e92.d2(p6Var2, qVar2, (byte) 7), 3).BM(new kz(p6Var2, (byte) 20));
                                        }
                                    } else if (p6Var2.BM8() instanceof f33.z2) {
                                        String str11 = bq2Var2.B;
                                        f33.v6 v6Var = p6Var2.Z4;
                                        if (str11 != null && !p79.x.D1(str11)) {
                                            v6Var.B0.BH(true);
                                        }
                                        String str12 = bq2Var2.B;
                                        if (str12 != null) {
                                            p6Var2.BR8(str12, false);
                                            if (z28) {
                                                if (!p79.x.D1(str12)) {
                                                    p6Var2.W6.Q(true);
                                                }
                                                g3.k kVarL = wVar.L();
                                                try {
                                                    kVarL.F(0);
                                                    wVar.B(kVarL);
                                                    wVar.D();
                                                } catch (Throwable th) {
                                                    wVar.D();
                                                    throw th;
                                                }
                                            }
                                        }
                                        if (p6Var2.JZ == null) {
                                            p6Var2.Z7.BH.setValue(bq2Var2.G);
                                        }
                                        String str13 = bq2Var2.C;
                                        String lowerCase = null;
                                        if (str13 != null) {
                                            lowerCase = str13.toLowerCase(Locale.ROOT);
                                            lowerCase.getClass();
                                        }
                                        if (lowerCase != null) {
                                            switch (lowerCase.hashCode()) {
                                                case 3005871:
                                                    str6 = "auto";
                                                    lowerCase.equals(str6);
                                                    break;
                                                case 3059181:
                                                    if (lowerCase.equals("code")) {
                                                        xsVar.B9(j18.b45.CF, null);
                                                    }
                                                    break;
                                                case 3443497:
                                                    if (lowerCase.equals("plan")) {
                                                        xsVar.B9(j18.b45.CG, null);
                                                    }
                                                    break;
                                                case 633766817:
                                                    str6 = "acceptedits";
                                                    lowerCase.equals(str6);
                                                    break;
                                            }
                                        }
                                        String str14 = bq2Var2.D;
                                        if (str14 != null) {
                                            v6Var.B3.B5(str14, bq2Var2.H, bq2Var2.F, new kf(p6Var2, (byte) 0));
                                        }
                                    }
                                }
                                String str15 = str2;
                                if (str15 != null) {
                                    if (wVar.G().CH.length() == 0) {
                                        z25 = wVar.J.B7() ? false : true;
                                    }
                                    p6Var2.BR8(str15, true);
                                    if (z25 && p6Var2.LS.Q()) {
                                        p6Var2.PZ();
                                    }
                                    if (str15.length() <= 0) {
                                        str15 = null;
                                    }
                                    p6Var2.WD = str15;
                                }
                                boolean z29 = xsVar.BJ;
                                p90.b8 b8Var3 = xsVar.B;
                                if (!z29) {
                                    xsVar.BJ = true;
                                    p90.b9.BF(b8Var3, null, 0, new d48.ck(xsVar, (byte) 17), 3);
                                    p90.b9.BF(b8Var3, null, 0, new f33.xr(xsVar, (byte) 0), 3);
                                    p90.b9.BF(b8Var3, null, 0, new f33.xr(xsVar, (byte) 1), 3);
                                    p90.b9.BF(b8Var3, null, 0, new f33.xr(xsVar, (byte) 2), 3);
                                }
                                bdVar.B.B().D(k58.cq.CH, p6Var2.BG3);
                                l01.bt.F(bdVar, "session", new tx(p6Var2, (byte) 8));
                                if (!z11) {
                                    p90.b9.BF(b8Var2, null, 0, new lw(p6Var2, (byte) 12), 3);
                                }
                                p6Var2.B27.setValue((f33.z9) p52.b2.C3(list));
                                return p6Var2;
                            }
                            o80.k.T();
                            return null;
                        }
                        o80.k.T();
                        return null;
                    }
                    o80.k.T();
                    return null;
                }
                o80.k.T();
                return null;
            }
        }), mVar, 4);
        b7Var.CF = p6Var;
        h9.j.L(mVar, p6Var, (p69.j) g51.r.C(mVar, bfVar.L(p6Var) | bfVar.L(c6VarBG), new rs(p6Var, c6VarBG, b)));
        return p6Var;
    }
}
