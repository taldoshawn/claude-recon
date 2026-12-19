package f93;

import android.content.Intent;
import android.net.Uri;
import c84.cp;
import c89.dd;
import c89.df;
import c91.c4;
import c92.b6;
import c92.b9;
import c92.bb;
import c92.bg;
import c92.bj;
import c92.bk;
import c92.bt;
import c92.r;
import com.anthropic.claude.db.ClaudeDatabase;
import d00.cl;
import d14.n;
import d2.fn;
import d3.d0;
import d3.d2;
import d3.d6;
import d3.d8;
import d3.dc;
import d37.bl;
import d54.b73;
import d54.ss;
import d72.rg;
import d74.bm;
import d98.c19;
import d98.c20;
import d98.m4;
import e19.dz;
import e38.f1;
import e4.cz;
import e4.d3;
import e4.dn;
import e71.cb;
import e89.sm;
import e89.wd;
import e96.x;
import f04.f2;
import f16.qb;
import f41.ff;
import f53.ch;
import f75.q;
import f89.t;
import f93.h;
import g21.p;
import g59.z;
import g74.b0;
import g80.bp;
import g82.dk;
import g82.fr;
import h0.bw;
import h0.fg;
import h0.fj;
import h0.fl;
import h0.fs;
import h0.fz;
import h0.kl;
import h0.kp;
import h0.kq;
import h0.mm;
import h0.mn;
import h0.ms;
import h02.b7;
import h11.cd;
import h14.f6;
import h14.g1;
import h14.g6;
import h14.gz;
import h14.h0;
import h14.h9;
import h14.hz;
import h14.j0;
import h34.cn;
import h34.db;
import h4.bn;
import h4.bx;
import h4.bz;
import h4.c1;
import h4.c2;
import h4.c5;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.cj;
import h9.ct;
import h9.dl;
import h9.dq;
import h9.l;
import h9.m;
import i9.k;
import io.sentry.util.s;
import j6.w;
import j93.b3;
import j93.b4;
import j93.bd;
import j93.bh;
import j93.cq;
import j93.d4;
import j93.d5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import k3.b1;
import k3.c0;
import k3.c3;
import k32.fp;
import k51.dx;
import k67.bc_;
import m1.c7;
import m4.cm;
import m90.jk;
import m90.jm;
import org.chromium.net.R;
import p51.b2;
import p52.v;
import p69.j;
import p79.b5;
import p90.b8;
import q20.bq;
import q20.br;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static volatile boolean B;
    public static volatile i9.d C;
    public static j7.h D;
    public static j7.h F;

    public static final void B(final p69.b bVar, final boolean z, m mVar, final int i, final int i24) {
        int i39;
        ct ctVarB5;
        j jVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(1555523008);
        int i100 = i24 & 1;
        if (i100 != 0) {
            i39 = i | 6;
        } else {
            i39 = i;
            if ((i & 6) == 0) {
                i39 = (bfVar.M(z) ? 4 : 2) | i;
            }
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.N(bVar) ? 32 : 16;
        }
        if (bfVar.C1((i39 & 19) != 18, i39 & 1)) {
            if (i100 != 0) {
                z = true;
            }
            b65.f fVarP = t.P(bfVar);
            if (fVarP == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new j() { // from class: g84.f
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        b2 b2Var = b2.B;
                        boolean z8 = i24;
                        int i101 = i;
                        p69.b bVar2 = bVar;
                        boolean z10 = z;
                        m mVar2 = (m) obj;
                        ((Integer) obj2).getClass();
                        switch (b44) {
                            case 0:
                                f93.h.B(bVar2, z10, mVar2, h9.j.C2(i101 | 1), z8 ? 1 : 0);
                                break;
                            default:
                                f93.h.B(bVar2, z10, mVar2, h9.j.C2(i101 | 1), z8 ? 1 : 0);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                h9.j.C(b66.c.B.B(fVarP), k.G(350370432, new x(z, bVar, (byte) 1), bfVar), bfVar, 48);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new j() { // from class: g84.f
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    b2 b2Var = b2.B;
                    boolean z8 = i24;
                    int i101 = i;
                    p69.b bVar2 = bVar;
                    boolean z10 = z;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            f93.h.B(bVar2, z10, mVar2, h9.j.C2(i101 | 1), z8 ? 1 : 0);
                            break;
                        default:
                            f93.h.B(bVar2, z10, mVar2, h9.j.C2(i101 | 1), z8 ? 1 : 0);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static w B0(w wVar) {
        return wVar.TS(new h4.x(new db((byte) 29)));
    }

    public static mm B1(long j, m mVar, int i, int i24) {
        if ((i24 & 1) != 0) {
            b3 b3Var = b4.B;
            long j30 = b4.B(mVar).D3;
            d4 d4Var = (d4) ((bf) mVar).Q(d5.B);
            if (d4Var == null) {
                d4Var = new d4(j30, j30);
            }
            j = d4Var.C;
        }
        d3 d3Var = mn.B;
        b3 b3Var2 = b4.B;
        long j60 = b4.B(mVar).X;
        bf bfVar = (bf) mVar;
        return mn.D(j, j, j60, ((b1) bfVar.Q(bw.B)).B, b4.B(bfVar).X, bfVar, 32);
    }

    public static final void B2(g60.c cVar) {
        byte b = cVar.C[cVar.D - 1];
        if (b == 91 || b == 123) {
            return;
        }
        cVar.H(",");
    }

    public static final String B3(String str) {
        int iCharAt = 0;
        if (str.length() <= 32) {
            return str;
        }
        for (int i = 0; i < str.length(); i++) {
            iCharAt = (iCharAt * 31) + str.charAt(i);
        }
        return ss.N("\"javahash:", p79.g.Q(iCharAt), "\"");
    }

    public static long B4(float f, float f22) {
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f22)) & 4294967295L);
    }

    public static final m06.d B5(h42.h hVar) {
        h42.g gVar = new h42.g(14);
        j09.b.C.getClass();
        return hVar.B(gVar, j09.b.BF());
    }

    public static final String B6(br brVar) {
        g37.m mVar = (g37.m) brVar.C(g37.m.class);
        if (mVar != null) {
            return mVar.B;
        }
        return null;
    }

    public static final void B7(bq bqVar, String str) {
        bqVar.G(g37.m.class, new g37.m(str));
    }

    public static final void B8(g60.c cVar, String str, Object obj) {
        if (obj == null) {
            return;
        }
        BX(cVar, str);
        cVar.M(obj);
    }

    public static String B9() {
        byte[] bArr = new byte[16];
        s.B().C(bArr);
        byte b = (byte) (bArr[6] & 15);
        bArr[6] = b;
        bArr[6] = (byte) (b | 64);
        byte b44 = (byte) (bArr[8] & 63);
        bArr[8] = b44;
        bArr[8] = (byte) (b44 | 128);
        long j = 0;
        long j30 = 0;
        for (int i = 0; i < 8; i++) {
            j30 = (j30 << 8) | ((long) (bArr[i] & 255));
        }
        for (int i24 = 8; i24 < 16; i24++) {
            j = (j << 8) | ((long) (bArr[i24] & 255));
        }
        return io.sentry.util.w.C(new UUID(j30, j));
    }

    public static final k2.f BB(k2.g gVar) {
        return new k2.f(gVar.B, gVar.C, gVar.D, gVar.F);
    }

    public static long BC(m mVar) {
        long jC2;
        b3 b3Var = b4.B;
        j93.x xVarB = b4.B(mVar);
        bf bfVar = (bf) mVar;
        boolean zBooleanValue = ((Boolean) bfVar.Q(cd.B)).booleanValue();
        bfVar.CD(-694638826);
        if (!zBooleanValue) {
            bfVar.CD(-694638299);
            bfVar.Z(false);
            jC2 = xVarB.D3;
        } else if (((Boolean) bfVar.Q(cq.B)).booleanValue()) {
            bfVar.CD(-694636822);
            jC2 = BH(bfVar);
            bfVar.Z(false);
        } else {
            boolean z = xVarB.C;
            j93.s sVar = xVarB.B;
            if (z) {
                bfVar.CD(-694634848);
                bfVar.Z(false);
                jC2 = k3.k.N(sVar.C5(), bd.H(xVarB));
            } else {
                bfVar.CD(-694633401);
                bfVar.Z(false);
                jC2 = sVar.C2();
            }
        }
        bfVar.Z(false);
        return jC2;
    }

    public static final long BD(k2.g gVar) {
        float fD = gVar.B + (gVar.D() / 2.0f);
        return (((long) Float.floatToRawIntBits(gVar.C + (gVar.C() / 2.0f))) & 4294967295L) | (Float.floatToRawIntBits(fD) << 32);
    }

    public static float BF(m mVar) {
        bf bfVar = (bf) mVar;
        if (!((Boolean) bfVar.Q(cd.B)).booleanValue()) {
            bfVar.CD(-1575585688);
            bfVar.Z(false);
            return 0.0f;
        }
        bfVar.CD(-1575586287);
        float fG = dk.G(bfVar);
        bfVar.Z(false);
        return fG;
    }

    public static final j6.d BG(fz fzVar) {
        if (fzVar instanceof kq) {
            return ((kq) fzVar).V();
        }
        if (fzVar instanceof kp) {
            return ((kp) fzVar).C;
        }
        sm.M(fzVar, "Unknown position: ");
        return null;
    }

    public static long BH(m mVar) {
        long jH;
        b3 b3Var = b4.B;
        j93.x xVarB = b4.B(mVar);
        bf bfVar = (bf) mVar;
        bfVar.CD(-1918841103);
        if (!((Boolean) bfVar.Q(cd.B)).booleanValue()) {
            bfVar.CD(-1918839260);
            long j = b4.B(bfVar).D3;
            d4 d4Var = (d4) bfVar.Q(d5.B);
            if (d4Var == null) {
                d4Var = new d4(j, j);
            }
            jH = d4Var.C;
            bfVar.Z(false);
        } else if (((Boolean) bfVar.Q(cq.B)).booleanValue()) {
            bfVar.CD(-1918837593);
            bfVar.Z(false);
            jH = xVarB.CK;
        } else {
            bfVar.CD(-1918837135);
            bfVar.Z(false);
            jH = bd.H(xVarB);
        }
        bfVar.Z(false);
        return jH;
    }

    public static final j6.d BJ(fz fzVar) {
        if (fzVar instanceof kq) {
            return ((kq) fzVar).W();
        }
        if (fzVar instanceof kp) {
            return ((kp) fzVar).B;
        }
        sm.M(fzVar, "Unknown position: ");
        return null;
    }

    public static final long BK(String str) {
        Long lC9 = b5.C9(p79.x.DX(str, '+', str), 10);
        if (lC9 != null) {
            return lC9.longValue();
        }
        return 0L;
    }

    public static float BL(m mVar) {
        bf bfVar = (bf) mVar;
        bfVar.CD(272884430);
        float f = bh.K().B6;
        if (Float.isNaN(f)) {
            f = 0.0f;
            if (((Boolean) bfVar.Q(cd.B)).booleanValue()) {
                f = 8.0f;
            }
        }
        bfVar.Z(false);
        return f;
    }

    public static final ArrayList BM(h1.c cVar) {
        List<h1.b> list = cVar.C;
        ArrayList arrayList = new ArrayList();
        for (h1.b bVar : list) {
            k2.f fVar = null;
            if (bVar.D && bVar.F) {
                fVar = bVar.B;
            }
            if (fVar != null) {
                arrayList.add(fVar);
            }
        }
        return arrayList;
    }

    public static boolean BN(m mVar) {
        bf bfVar = (bf) mVar;
        return ((Boolean) bfVar.Q(cd.B)).booleanValue() | ((Boolean) bfVar.Q(cq.B)).booleanValue();
    }

    public static final String BP(z zVar) {
        int iOrdinal = zVar.ordinal();
        if (iOrdinal == 0) {
            return "info";
        }
        if (iOrdinal != 1) {
            return iOrdinal != 2 ? "fatal" : "error";
        }
        return "warning";
    }

    public static final i12.w BQ(g21.k kVar) {
        i09.f.C.getClass();
        return (i12.w) p.J(kVar, i09.f.R(), g51.p.B(i12.w.class), z.CH);
    }

    public static final boolean BR(g48.j jVar) {
        int iOrdinal = jVar.ordinal();
        return iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 6 || iOrdinal == 7;
    }

    public static final boolean BS(g48.f fVar) {
        int i = fVar.K4;
        g48.j jVar = fVar.JZ;
        return jVar == g48.j.CM || (jVar == g48.j.CH && i != 9) || (jVar == g48.j.CG && i == 1);
    }

    public static final boolean BT(b9 b9Var) {
        bt btVarB38;
        d14.b bVar;
        d14.b bVar2;
        if (!(b9Var instanceof b6) || !bb.D(b9Var)) {
            return false;
        }
        b6 b6Var = (b6) b9Var;
        if (b6Var.D != null || bb.J(b9Var)) {
            return false;
        }
        d14.h hVar = b6Var.G;
        if ((hVar != null ? hVar.C : null) != null) {
            return false;
        }
        d14.f fVar = null;
        if (hVar != null && (bVar2 = hVar.D) != null) {
            fVar = bVar2.C;
        }
        if (fVar != d14.f.CF) {
            return false;
        }
        n nVar = null;
        if (hVar != null && (bVar = hVar.D) != null) {
            nVar = bVar.J;
        }
        if (nVar != null) {
            return false;
        }
        bk bkVar = b6Var.H;
        if (bkVar != null) {
            if (bkVar.B38() != c92.x.CF) {
                return false;
            }
            bj bjVarB39 = bkVar.B39();
            bg bgVar = bjVarB39 instanceof bg ? (bg) bjVarB39 : null;
            r rVarB38 = null;
            if (bgVar != null && (btVarB38 = bgVar.B38()) != null) {
                rVarB38 = btVarB38.B38();
            }
            if (rVarB38 == null) {
                return false;
            }
            int iOrdinal = rVarB38.ordinal();
            if (iOrdinal != 0 && iOrdinal != 1) {
                return false;
            }
        }
        return true;
    }

    public static final boolean BV(k2.g gVar) {
        long j = gVar.G;
        return (j >>> 32) == (4294967295L & j) && j == gVar.H && j == gVar.J && j == gVar.K;
    }

    public static final boolean BW(g21.k kVar) {
        i09.f.C.getClass();
        if (!p.C(kVar, i09.f.Q())) {
            return false;
        }
        i12.w wVarBQ = BQ(kVar);
        return (wVarBQ != null ? wVarBQ.B : null) != null;
    }

    public static final void BX(g60.c cVar, String str) {
        B2(cVar);
        cVar.H("\"");
        cVar.H(str);
        cVar.H("\":");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.List] */
    public static final boolean BZ(List list, Long l, p69.g gVar) {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((g48.f) obj).K5) {
                arrayList2.add(obj);
            }
        }
        if (l == null) {
            Iterator it = arrayList2.iterator();
            Object next = null;
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    long j = ((g48.f) next).K1;
                    do {
                        Object next2 = it.next();
                        long j30 = ((g48.f) next2).K1;
                        if (j < j30) {
                            next = next2;
                            j = j30;
                        }
                    } while (it.hasNext());
                }
            }
            arrayList = v.V(next);
        } else {
            arrayList = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                if (((g48.f) obj2).K1 > l.longValue()) {
                    arrayList.add(obj2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (((Boolean) gVar.invoke(it2.next())).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0169  */
    public static final void C(final CharSequence charSequence, final j jVar, final fz fzVar, final p69.k kVar, final j jVar2, final j jVar3, final j jVar4, final j jVar5, final j jVar6, final j jVar7, final boolean z, final boolean z8, final boolean z10, final e2.r rVar, final cz czVar, final kl klVar, j jVar8, m mVar, final int i, final int i24) {
        boolean z11;
        d2 d2VarW;
        d2 d2VarW2;
        Object objL;
        d2 d2VarW3;
        i9.d dVarG;
        final long j;
        i9.d dVarG2;
        final long j30;
        i9.d dVarG3;
        final long j60;
        i9.d dVarG4;
        final long j68;
        i9.d dVarG5;
        final long j90;
        i9.d dVarG6;
        final long j100;
        i9.d dVarG7;
        Object objL2;
        Object objL3;
        bs bsVar = bs.CL;
        dc dcVar = d3.h.M;
        final byte b = 0;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1478429597);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = i | ((i & 8) == 0 ? bfVar.L(charSequence) : bfVar.N(charSequence) ? 4 : 2);
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.N(jVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= (i & 512) == 0 ? bfVar.L(fzVar) : bfVar.N(fzVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i39 |= bfVar.N(kVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i39 |= bfVar.N(jVar2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i39 |= bfVar.N(jVar3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i39 |= bfVar.N(jVar4) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i39 |= bfVar.N(jVar5) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i39 |= bfVar.N(jVar6) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i39 |= bfVar.N(jVar7) ? 536870912 : 268435456;
        }
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = i24 | (bfVar.M(z) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i100 |= bfVar.M(z8) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i100 |= bfVar.M(z10) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i100 |= bfVar.L(rVar) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i100 |= bfVar.L(czVar) ? 16384 : 8192;
        }
        if ((i24 & 196608) == 0) {
            i100 |= bfVar.L(klVar) ? 131072 : 65536;
        }
        if ((i24 & 1572864) == 0) {
            i100 |= bfVar.N(jVar8) ? 1048576 : 524288;
        }
        if ((306783379 & i39) == 306783378) {
            z11 = (599187 & i100) != 599186;
        }
        if (bfVar.C1(z11, i39 & 1)) {
            boolean zBooleanValue = ((Boolean) h47.d.BN(rVar, bfVar, (i100 >> 9) & 14).getValue()).booleanValue();
            h4.b5 b5Var = h4.b5.CH;
            h4.b5 b5Var2 = h4.b5.CG;
            h4.b5 b5Var3 = h4.b5.CF;
            h4.b5 b5Var4 = b5Var3;
            if (!zBooleanValue) {
                b5Var4 = b5Var2;
                if (charSequence.length() != 0) {
                    b5Var4 = b5Var;
                }
            }
            ms msVar = ((fj) bfVar.Q(fl.B)).C;
            final n4.bs bsVar2 = msVar.M;
            final n4.bs bsVar3 = msVar.P;
            long jD = bsVar2.D();
            k5.t tVar = k5.d.B0;
            boolean z12 = true;
            if ((!p51.w.B(jD, k3.k.B(0.0f, 0.0f, 0.0f, 0.0f, tVar)) || p51.w.B(bsVar3.D(), k3.k.B(0.0f, 0.0f, 0.0f, 0.0f, tVar))) && (p51.w.B(bsVar2.D(), k3.k.B(0.0f, 0.0f, 0.0f, 0.0f, tVar)) || !p51.w.B(bsVar3.D(), k3.k.B(0.0f, 0.0f, 0.0f, 0.0f, tVar)))) {
                z12 = false;
            }
            d6 d6VarB9 = d3.h.B9(b5Var4, "TextFieldInputState", bfVar, 48, 0);
            d8 d8Var = d6VarB9.B;
            boolean z13 = false;
            if (kVar != null && ((fzVar instanceof kq) || (fzVar instanceof kp))) {
                z13 = true;
            }
            bs bsVar4 = l.B;
            if (kVar != null) {
                bfVar.CD(994993276);
                h4.bt btVar = new h4.bt(fz.T(1, bfVar), (byte) 1);
                if (d6VarB9.L()) {
                    objL3 = fn.L(bfVar, 1666827533, false, d8Var);
                } else {
                    bfVar.CD(1666573488);
                    boolean zL = bfVar.L(d6VarB9);
                    objL3 = bfVar.BV();
                    if (zL || objL3 == bsVar4) {
                        j4.l lVarB = j4.k.B();
                        p69.g gVarG = lVarB != null ? lVarB.G() : null;
                        j4.l lVarC = j4.k.C(lVarB);
                        try {
                            objL3 = d8Var.D();
                            j4.k.F(lVarB, lVarC, gVarG);
                            bfVar.CQ(objL3);
                        } catch (Throwable th) {
                            j4.k.F(lVarB, lVarC, gVarG);
                            throw th;
                        }
                    }
                    bfVar.Z(false);
                }
                bfVar.CD(1071902915);
                int iOrdinal = ((h4.b5) objL3).ordinal();
                float f = 1.0f;
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            o80.k.X();
                            return;
                        }
                    } else if (z13) {
                        f = 0.0f;
                    }
                }
                bfVar.Z(false);
                Float fValueOf = Float.valueOf(f);
                boolean zL2 = bfVar.L(d6VarB9);
                Object objBV = bfVar.BV();
                if (zL2 || objBV == bsVar4) {
                    objBV = dl.C(new g03.r((d3.d5) d6VarB9, (byte) 16));
                    bfVar.CQ(objBV);
                }
                h4.b5 b5Var5 = (h4.b5) ((dq) objBV).getValue();
                bfVar.CD(1071902915);
                int iOrdinal2 = b5Var5.ordinal();
                float f22 = 1.0f;
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            o80.k.X();
                            return;
                        }
                    } else if (z13) {
                        f22 = 0.0f;
                    }
                }
                bfVar.Z(false);
                Float fValueOf2 = Float.valueOf(f22);
                boolean zL3 = bfVar.L(d6VarB9);
                Object objBV2 = bfVar.BV();
                if (zL3 || objBV2 == bsVar4) {
                    objBV2 = dl.C(new g03.r((d3.d5) d6VarB9, (byte) 17));
                    bfVar.CQ(objBV2);
                }
                d2VarW = d3.h.W(d6VarB9, fValueOf, fValueOf2, (d3.bf) btVar.invoke(((dq) objBV2).getValue(), bfVar, 0), dcVar, bfVar, 196608);
                bfVar.Z(false);
            } else {
                bfVar.CD(995064483);
                bfVar.Z(false);
                d2VarW = null;
            }
            if (jVar2 != null) {
                bfVar.CD(995155127);
                d3.bf bfVarT = fz.T(4, bfVar);
                d3.bf bfVarT2 = fz.T(5, bfVar);
                if (d6VarB9.L()) {
                    objL2 = fn.L(bfVar, 1666827533, false, d8Var);
                } else {
                    bfVar.CD(1666573488);
                    boolean zL4 = bfVar.L(d6VarB9);
                    objL2 = bfVar.BV();
                    if (zL4 || objL2 == bsVar4) {
                        j4.l lVarB2 = j4.k.B();
                        p69.g gVarG2 = lVarB2 != null ? lVarB2.G() : null;
                        j4.l lVarC2 = j4.k.C(lVarB2);
                        try {
                            objL2 = d8Var.D();
                            j4.k.F(lVarB2, lVarC2, gVarG2);
                            bfVar.CQ(objL2);
                        } catch (Throwable th2) {
                            j4.k.F(lVarB2, lVarC2, gVarG2);
                            throw th2;
                        }
                    }
                    bfVar.Z(false);
                }
                bfVar.CD(-2037958114);
                int iOrdinal3 = ((h4.b5) objL2).ordinal();
                float f59 = 1.0f;
                if (iOrdinal3 != 0) {
                    if (iOrdinal3 != 1) {
                        if (iOrdinal3 != 2) {
                            o80.k.X();
                            return;
                        }
                    } else if (z13) {
                    }
                    f59 = 0.0f;
                }
                bfVar.Z(false);
                Float fValueOf3 = Float.valueOf(f59);
                boolean zL5 = bfVar.L(d6VarB9);
                Object objBV3 = bfVar.BV();
                if (zL5 || objBV3 == bsVar4) {
                    objBV3 = dl.C(new c1((d3.d5) d6VarB9, (byte) 0));
                    bfVar.CQ(objBV3);
                }
                h4.b5 b5Var6 = (h4.b5) ((dq) objBV3).getValue();
                bfVar.CD(-2037958114);
                int iOrdinal4 = b5Var6.ordinal();
                float f83 = 1.0f;
                if (iOrdinal4 != 0) {
                    if (iOrdinal4 != 1) {
                        if (iOrdinal4 != 2) {
                            o80.k.X();
                            return;
                        }
                    } else if (z13) {
                    }
                    f83 = 0.0f;
                }
                bfVar.Z(false);
                Float fValueOf4 = Float.valueOf(f83);
                boolean zL6 = bfVar.L(d6VarB9);
                Object objBV4 = bfVar.BV();
                if (zL6 || objBV4 == bsVar4) {
                    objBV4 = dl.C(new c1((d3.d5) d6VarB9, (byte) 1));
                    bfVar.CQ(objBV4);
                }
                d0 d0Var = (d0) ((dq) objBV4).getValue();
                bfVar.CD(-1370891590);
                if (!d0Var.J(b5Var3, b5Var2) && (d0Var.J(b5Var2, b5Var3) || d0Var.J(b5Var, b5Var2))) {
                    bfVarT = bfVarT2;
                }
                bfVar.Z(false);
                d2VarW2 = d3.h.W(d6VarB9, fValueOf3, fValueOf4, bfVarT, dcVar, bfVar, 196608);
                bfVar.Z(false);
            } else {
                bfVar.CD(995231139);
                bfVar.Z(false);
                d2VarW2 = null;
            }
            if (jVar5 == null && jVar6 == null) {
                bfVar.CD(995398787);
                bfVar.Z(false);
                d2VarW3 = null;
            } else {
                bfVar.CD(995328541);
                h4.bt btVar2 = new h4.bt(fz.T(4, bfVar), b);
                if (d6VarB9.L()) {
                    objL = fn.L(bfVar, 1666827533, false, d8Var);
                } else {
                    bfVar.CD(1666573488);
                    boolean zL7 = bfVar.L(d6VarB9);
                    objL = bfVar.BV();
                    if (zL7 || objL == bsVar4) {
                        j4.l lVarB3 = j4.k.B();
                        p69.g gVarG3 = lVarB3 != null ? lVarB3.G() : null;
                        j4.l lVarC3 = j4.k.C(lVarB3);
                        try {
                            objL = d8Var.D();
                            j4.k.F(lVarB3, lVarC3, gVarG3);
                            bfVar.CQ(objL);
                        } catch (Throwable th3) {
                            j4.k.F(lVarB3, lVarC3, gVarG3);
                            throw th3;
                        }
                    }
                    bfVar.Z(false);
                }
                bfVar.CD(-2144425951);
                int iOrdinal5 = ((h4.b5) objL).ordinal();
                float f100 = 1.0f;
                if (iOrdinal5 != 0) {
                    if (iOrdinal5 != 1) {
                        if (iOrdinal5 != 2) {
                            o80.k.X();
                            return;
                        }
                    } else if (z13) {
                        f100 = 0.0f;
                    }
                }
                bfVar.Z(false);
                Float fValueOf5 = Float.valueOf(f100);
                boolean zL8 = bfVar.L(d6VarB9);
                Object objBV5 = bfVar.BV();
                if (zL8 || objBV5 == bsVar4) {
                    objBV5 = dl.C(new g03.r((d3.d5) d6VarB9, (byte) 12));
                    bfVar.CQ(objBV5);
                }
                h4.b5 b5Var7 = (h4.b5) ((dq) objBV5).getValue();
                bfVar.CD(-2144425951);
                int iOrdinal6 = b5Var7.ordinal();
                float f101 = 1.0f;
                if (iOrdinal6 != 0) {
                    if (iOrdinal6 != 1) {
                        if (iOrdinal6 != 2) {
                            o80.k.X();
                            return;
                        }
                    } else if (z13) {
                        f101 = 0.0f;
                    }
                }
                bfVar.Z(false);
                Float fValueOf6 = Float.valueOf(f101);
                boolean zL9 = bfVar.L(d6VarB9);
                Object objBV6 = bfVar.BV();
                if (zL9 || objBV6 == bsVar4) {
                    objBV6 = dl.C(new g03.r((d3.d5) d6VarB9, (byte) 13));
                    bfVar.CQ(objBV6);
                }
                d2VarW3 = d3.h.W(d6VarB9, fValueOf5, fValueOf6, (d3.bf) btVar2.invoke(((dq) objBV6).getValue(), bfVar, 0), dcVar, bfVar, 196608);
                bfVar.Z(false);
            }
            if (kVar == null) {
                bfVar.CD(995475232);
                bfVar.Z(false);
                dVarG = null;
            } else {
                bfVar.CD(995475233);
                dVarG = k.G(-568812970, new bx(d2VarW, klVar, z8, z10, zBooleanValue, z12, d6VarB9, bsVar3, bsVar2, kVar), bfVar);
                bfVar.Z(false);
            }
            if (!z8) {
                j = klVar.B9;
            } else if (z10) {
                j = klVar.BB;
            } else {
                j = zBooleanValue ? klVar.B7 : klVar.B8;
            }
            Object objBV7 = bfVar.BV();
            d2 d2Var = d2VarW2;
            if (objBV7 == bsVar4) {
                e58.bq bqVar = new e58.bq(d2Var, (byte) 5);
                q qVar = dl.B;
                objBV7 = new h9.b3(bsVar, bqVar);
                bfVar.CQ(objBV7);
            }
            dq dqVar = (dq) objBV7;
            if (jVar2 != null && charSequence.length() == 0 && ((Boolean) dqVar.getValue()).booleanValue()) {
                bfVar.CD(996489057);
                dVarG2 = k.G(1789869489, new p69.k() { // from class: h4.bq
                    @Override // p69.k
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        j6.w wVar = (j6.w) obj;
                        h9.m mVar2 = (h9.m) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ((h9.bf) mVar2).L(wVar) ? 4 : 2;
                        }
                        h9.bf bfVar2 = (h9.bf) mVar2;
                        if (bfVar2.C1((iIntValue & 19) != 18, iIntValue & 1)) {
                            m1.c7 c7VarD = e4.z.D(j6.c.CF, false);
                            int iHashCode = Long.hashCode(bfVar2.BV);
                            i9.j jVarS = bfVar2.S();
                            j6.w wVarD = j6.b.D(bfVar2, wVar);
                            m3.h.JN.getClass();
                            bfVar2.CJ();
                            if (bfVar2.BT) {
                                bfVar2.R(m3.b9.L4);
                            } else {
                                bfVar2.CT();
                            }
                            h9.j.BW(bfVar2, c7VarD, m3.g.G);
                            h9.j.BW(bfVar2, jVarS, m3.g.F);
                            h9.j.BW(bfVar2, Integer.valueOf(iHashCode), m3.g.H);
                            h9.j.BR(bfVar2);
                            h9.j.BW(bfVar2, wVarD, m3.g.D);
                            f93.h.G(j, bsVar2, jVar2, bfVar2, 0);
                            bfVar2.Z(true);
                        } else {
                            bfVar2.C4();
                        }
                        return p51.b2.B;
                    }
                }, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(996800730);
                bfVar.Z(false);
                dVarG2 = null;
            }
            if (!z8) {
                j30 = klVar.BK;
            } else if (z10) {
                j30 = klVar.BL;
            } else {
                j30 = zBooleanValue ? klVar.BH : klVar.BJ;
            }
            Object objBV8 = bfVar.BV();
            d2 d2Var2 = d2VarW3;
            if (objBV8 == bsVar4) {
                e58.bq bqVar2 = new e58.bq(d2Var2, (byte) 6);
                q qVar2 = dl.B;
                objBV8 = new h9.b3(bsVar, bqVar2);
                bfVar.CQ(objBV8);
            }
            dq dqVar2 = (dq) objBV8;
            if (jVar5 == null || !((Boolean) dqVar2.getValue()).booleanValue()) {
                bfVar.CD(997244154);
                bfVar.Z(false);
                dVarG3 = null;
            } else {
                bfVar.CD(997096812);
                final byte b44 = 0;
                dVarG3 = k.G(863320535, new j() { // from class: h4.br
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b56 = b44;
                        p51.b2 b2Var = p51.b2.B;
                        switch (b56) {
                            case 0:
                                h9.m mVar2 = (h9.m) obj;
                                if (!g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                                    ((h9.bf) mVar2).C4();
                                } else {
                                    f93.h.G(j30, bsVar2, jVar5, mVar2, 0);
                                }
                                break;
                            case 1:
                                h9.m mVar3 = (h9.m) obj;
                                if (!g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                                    ((h9.bf) mVar3).C4();
                                } else {
                                    f93.h.G(j30, bsVar2, jVar5, mVar3, 0);
                                }
                                break;
                            default:
                                h9.m mVar4 = (h9.m) obj;
                                if (!g51.d.J9(mVar4, ((Integer) obj2).intValue())) {
                                    ((h9.bf) mVar4).C4();
                                } else {
                                    f93.h.G(j30, bsVar2, jVar5, mVar4, 0);
                                }
                                break;
                        }
                        return b2Var;
                    }
                }, bfVar);
                bfVar.Z(false);
            }
            if (!z8) {
                j60 = klVar.BP;
            } else if (z10) {
                j60 = klVar.BQ;
            } else {
                j60 = zBooleanValue ? klVar.BM : klVar.BN;
            }
            if (jVar6 == null || !((Boolean) dqVar2.getValue()).booleanValue()) {
                bfVar.CD(997564570);
                bfVar.Z(false);
                dVarG4 = null;
            } else {
                bfVar.CD(997417228);
                final byte b56 = 1;
                dVarG4 = k.G(-398947912, new j() { // from class: h4.br
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b510 = b56;
                        p51.b2 b2Var = p51.b2.B;
                        switch (b510) {
                            case 0:
                                h9.m mVar2 = (h9.m) obj;
                                if (!g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                                    ((h9.bf) mVar2).C4();
                                } else {
                                    f93.h.G(j60, bsVar2, jVar6, mVar2, 0);
                                }
                                break;
                            case 1:
                                h9.m mVar3 = (h9.m) obj;
                                if (!g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                                    ((h9.bf) mVar3).C4();
                                } else {
                                    f93.h.G(j60, bsVar2, jVar6, mVar3, 0);
                                }
                                break;
                            default:
                                h9.m mVar4 = (h9.m) obj;
                                if (!g51.d.J9(mVar4, ((Integer) obj2).intValue())) {
                                    ((h9.bf) mVar4).C4();
                                } else {
                                    f93.h.G(j60, bsVar2, jVar6, mVar4, 0);
                                }
                                break;
                        }
                        return b2Var;
                    }
                }, bfVar);
                bfVar.Z(false);
            }
            if (!z8) {
                j68 = klVar.W;
            } else if (z10) {
                j68 = klVar.X;
            } else {
                j68 = zBooleanValue ? klVar.T : klVar.V;
            }
            if (jVar3 == null) {
                bfVar.CD(997719105);
                bfVar.Z(false);
                dVarG5 = null;
            } else {
                bfVar.CD(997719106);
                dVarG5 = k.G(-341635739, new j() { // from class: h4.bs
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b78 = b;
                        p51.b2 b2Var = p51.b2.B;
                        p69.j jVar9 = jVar3;
                        long j101 = j68;
                        h9.m mVar2 = (h9.m) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        switch (b78) {
                            case 0:
                                h9.bf bfVar2 = (h9.bf) mVar2;
                                if (!bfVar2.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                    bfVar2.C4();
                                } else {
                                    f93.h.H(j101, jVar9, bfVar2, 0);
                                }
                                break;
                            default:
                                h9.bf bfVar3 = (h9.bf) mVar2;
                                if (!bfVar3.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                    bfVar3.C4();
                                } else {
                                    f93.h.H(j101, jVar9, bfVar3, 0);
                                }
                                break;
                        }
                        return b2Var;
                    }
                }, bfVar);
                bfVar.Z(false);
            }
            if (!z8) {
                j90 = klVar.B1;
            } else if (z10) {
                j90 = klVar.B2;
            } else {
                j90 = zBooleanValue ? klVar.Z : klVar.B0;
            }
            if (jVar4 == null) {
                bfVar.CD(997963168);
                bfVar.Z(false);
                dVarG6 = null;
            } else {
                bfVar.CD(997963169);
                final byte b78 = 1;
                dVarG6 = k.G(-1014805251, new j() { // from class: h4.bs
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b710 = b78;
                        p51.b2 b2Var = p51.b2.B;
                        p69.j jVar9 = jVar4;
                        long j101 = j90;
                        h9.m mVar2 = (h9.m) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        switch (b710) {
                            case 0:
                                h9.bf bfVar2 = (h9.bf) mVar2;
                                if (!bfVar2.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                    bfVar2.C4();
                                } else {
                                    f93.h.H(j101, jVar9, bfVar2, 0);
                                }
                                break;
                            default:
                                h9.bf bfVar3 = (h9.bf) mVar2;
                                if (!bfVar3.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                    bfVar3.C4();
                                } else {
                                    f93.h.H(j101, jVar9, bfVar3, 0);
                                }
                                break;
                        }
                        return b2Var;
                    }
                }, bfVar);
                bfVar.Z(false);
            }
            if (!z8) {
                j100 = klVar.BF;
            } else if (z10) {
                j100 = klVar.BG;
            } else {
                j100 = zBooleanValue ? klVar.BC : klVar.BD;
            }
            if (jVar7 == null) {
                bfVar.CD(998217523);
                bfVar.Z(false);
                dVarG7 = null;
            } else {
                bfVar.CD(998217524);
                final byte b88 = 2;
                dVarG7 = k.G(-1718586554, new j() { // from class: h4.br
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b510 = b88;
                        p51.b2 b2Var = p51.b2.B;
                        switch (b510) {
                            case 0:
                                h9.m mVar2 = (h9.m) obj;
                                if (!g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                                    ((h9.bf) mVar2).C4();
                                } else {
                                    f93.h.G(j100, bsVar3, jVar7, mVar2, 0);
                                }
                                break;
                            case 1:
                                h9.m mVar3 = (h9.m) obj;
                                if (!g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                                    ((h9.bf) mVar3).C4();
                                } else {
                                    f93.h.G(j100, bsVar3, jVar7, mVar3, 0);
                                }
                                break;
                            default:
                                h9.m mVar4 = (h9.m) obj;
                                if (!g51.d.J9(mVar4, ((Integer) obj2).intValue())) {
                                    ((h9.bf) mVar4).C4();
                                } else {
                                    f93.h.G(j100, bsVar3, jVar7, mVar4, 0);
                                }
                                break;
                        }
                        return b2Var;
                    }
                }, bfVar);
                bfVar.Z(false);
            }
            d2 d2Var3 = d2VarW;
            boolean zL10 = bfVar.L(d2Var3);
            Object objBV9 = bfVar.BV();
            if (zL10 || objBV9 == bsVar4) {
                objBV9 = new e58.bq(d2Var3, (byte) 7);
                bfVar.CQ(objBV9);
            }
            p69.b bVar = (p69.b) objBV9;
            boolean zL11 = bfVar.L(d2Var);
            Object objBV10 = bfVar.BV();
            if (zL11 || objBV10 == bsVar4) {
                objBV10 = new e58.bq(d2Var, (byte) 8);
                bfVar.CQ(objBV10);
            }
            p69.b bVar2 = (p69.b) objBV10;
            boolean zL12 = bfVar.L(d2Var2);
            Object objBV11 = bfVar.BV();
            if (zL12 || objBV11 == bsVar4) {
                objBV11 = new e58.bq(d2Var2, (byte) 9);
                bfVar.CQ(objBV11);
            }
            p69.b bVar3 = (p69.b) objBV11;
            if (fzVar instanceof kp) {
                bfVar.CD(998651493);
                Object objBV12 = bfVar.BV();
                if (objBV12 == bsVar4) {
                    objBV12 = h9.j.BH(new k2.h(0L));
                    bfVar.CQ(objBV12);
                }
                c6 c6Var = (c6) objBV12;
                i9.d dVarG8 = k.G(-852893942, new dz((Object) c6Var, (Object) fzVar, (Object) czVar, jVar8, (byte) 18), bfVar);
                kp kpVar = (kp) fzVar;
                c2 c2Var = new c2(bVar);
                c2 c2Var2 = new c2(bVar2);
                c2 c2Var3 = new c2(bVar3);
                boolean zL13 = bfVar.L(bVar);
                Object objBV13 = bfVar.BV();
                if (zL13 || objBV13 == bsVar4) {
                    objBV13 = new h21.l(bVar, c6Var, (byte) 1);
                    bfVar.CQ(objBV13);
                }
                D(jVar, charSequence, dVarG2, dVarG, dVarG5, dVarG6, dVarG3, dVarG4, z, kpVar, c2Var, c2Var2, c2Var3, (p69.g) objBV13, dVarG8, dVarG7, czVar, bfVar, (i39 & 112) | 6 | ((i39 << 6) & 896) | ((i100 << 27) & 1879048192), 196608 | ((i39 >> 6) & 14) | ((i100 << 9) & 29360128));
                bfVar.Z(false);
            } else {
                bfVar.CD(1000371776);
                J(jVar, charSequence, dVarG, dVarG2, dVarG5, dVarG6, dVarG3, dVarG4, z, fzVar, new c2(bVar), new c2(bVar2), new c2(bVar3), k.G(590261845, new bl((i9.d) jVar8, (byte) 11), bfVar), dVarG7, czVar, bfVar, (i39 & 112) | 6 | ((i39 << 6) & 896) | (1879048192 & (i100 << 27)), ((i39 >> 6) & 14) | 24584 | ((i100 << 6) & 3670016));
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final i9.d dVar = (i9.d) jVar8;
            ctVarB5.F = new j() { // from class: h4.bp
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    f93.h.C(charSequence, jVar, fzVar, kVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, z, z8, z10, rVar, czVar, klVar, dVar, (h9.m) obj, iC2, iC3);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final float C0(m mVar) {
        bf bfVar = (bf) mVar;
        long j = ((fj) bfVar.Q(fl.B)).C.P.C.F;
        long jS = o6.p.S(16.0d);
        if (!o6.t.G(j)) {
            j = jS;
        }
        return ((o6.d) bfVar.Q(cm.H)).V(j) / 2.0f;
    }

    public static final g06.q C1(g16.b2 b2Var, g06.s sVar, Object obj) {
        return new g06.q(((g16.b4) b2Var).L.M(sVar, new Object(), b2Var.B(sVar.J), obj));
    }

    public static long C2(long j, m mVar, int i) {
        if ((i & 1) != 0) {
            j = 0;
        }
        b3 b3Var = b4.B;
        j93.x xVarB = b4.B(mVar);
        return k3.k.N(xVarB.B.C5(), k3.k.N(j, xVarB.D3));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    public static final h62.b C3(Intent intent) {
        boolean z;
        String strB;
        String strK;
        g39.s sVarJ;
        Uri data = intent.getData();
        if (data != null) {
            z = f2.BM(data);
        }
        String strK2 = g28.c.K(intent, "com.anthropic.claude.intent.extra.ROUTINE_TRIGGER_ID");
        if (strK2 == null) {
            return null;
        }
        if (z) {
            strK2 = null;
        }
        if (strK2 == null || (strB = fp.B(strK2)) == null || (strK = g28.c.K(intent, "com.anthropic.claude.intent.extra.ORGANIZATION_ID")) == null) {
            return null;
        }
        String strB9 = b7.B9(v.T("routines", strB));
        String strK3 = g28.c.K(intent, "com.anthropic.claude.intent.extra.ACCOUNT_ID");
        if (strK3 == null) {
            strK3 = null;
        }
        String strQ = g28.c.Q(intent, "com.anthropic.claude.intent.extra.FEATURE_CATEGORY");
        String strB2 = null;
        if (strQ != null && (sVarJ = g39.b5.J(strQ)) != null) {
            strB2 = sVarJ.B();
        }
        Set set = g39.t.B;
        return new h62.b(strB, strB9, strK3, strK, strB2, g39.t.B(g28.c.Q(intent, "com.anthropic.claude.intent.extra.CCR_NOTIF_TRACE_ID")));
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0219  */
    /* JADX WARN: Code duplicated, block: B:78:0x012e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0144  */
    public static final g6 C4(h9 h9Var, gz gzVar, f6 f6Var, boolean z, Integer num, boolean z8, p69.b bVar, p69.b bVar2, Object obj, b8 b8Var, p69.b bVar3, p69.b bVar4, m mVar, int i, int i24, int i39) {
        boolean z10;
        boolean zBooleanValue;
        boolean z11;
        boolean z12;
        Integer num2 = num;
        if ((i39 & 1) != 0) {
            h9Var = g1.G;
        }
        int i100 = i39 & 2;
        gz gzVar2 = gz.CG;
        if (i100 != 0) {
            gzVar = gzVar2;
        }
        if ((i39 & 4) != 0) {
            f6Var = f6.CH;
        }
        if ((i39 & 8) != 0) {
            z = false;
        }
        p58.f fVar = null;
        if ((i39 & 16) != 0) {
            num2 = 0;
        }
        if ((i39 & 32) != 0) {
            z8 = true;
        }
        if ((i39 & 64) != 0) {
            bVar = null;
        }
        if ((i39 & 128) != 0) {
            bVar2 = null;
        }
        boolean z13 = (i39 & 256) == 0;
        if ((i39 & 512) != 0) {
            obj = null;
        }
        int i101 = i39 & 1024;
        bs bsVar = l.B;
        if (i101 != 0) {
            bf bfVar = (bf) mVar;
            Object objBV = bfVar.BV();
            if (objBV == bsVar) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            b8Var = (b8) objBV;
        }
        if ((i39 & 2048) != 0) {
            bVar3 = null;
        }
        bf bfVar2 = (bf) mVar;
        boolean zBN = bc_.BN(((Boolean) bfVar2.Q(cq.B)).booleanValue(), bfVar2, 0);
        p69.b bVar5 = (p69.b) bfVar2.Q(h0.B);
        boolean z14 = false;
        if (gzVar == gzVar2) {
            bfVar2.CD(1311429715);
            z14 = bfVar2.Q(hz.B) == null;
            bfVar2.Z(false);
        } else {
            bfVar2.CD(1999616738);
            bfVar2.Z(false);
        }
        if (z8) {
            bfVar2.CD(1311449599);
            Object[] objArr = {num2};
            boolean z15 = true;
            if ((((i & 57344) ^ 24576) <= 16384 || !bfVar2.L(num2)) && (i & 24576) != 16384) {
                z15 = false;
            }
            boolean zM = bfVar2.M(z14) | z15 | bfVar2.M(zBN) | bfVar2.L(bVar5);
            Object objBV2 = bfVar2.BV();
            if (zM || objBV2 == bsVar) {
                objBV2 = new b73(num2, z14, zBN, bVar5, (byte) 2);
                bfVar2.CQ(objBV2);
            }
            zBooleanValue = ((Boolean) j3.b.H(objArr, (p69.b) objBV2, bfVar2, 0)).booleanValue();
        } else {
            bfVar2.CD(2000282251);
            boolean z16 = true;
            if ((((i & 57344) ^ 24576) <= 16384 || !bfVar2.L(num2)) && (i & 24576) != 16384) {
                z16 = false;
            }
            Object objBV3 = bfVar2.BV();
            if (z16 || objBV3 == bsVar) {
                if (num2 != null && z14 && zBN) {
                    z10 = ((Boolean) bVar5.invoke()).booleanValue();
                }
                objBV3 = Boolean.valueOf(z10);
                bfVar2.CQ(objBV3);
            }
            zBooleanValue = ((Boolean) objBV3).booleanValue();
        }
        bfVar2.Z(false);
        if (zBooleanValue && num2 != null) {
            z11 = z14;
        }
        h9 h9Var2 = h9Var;
        c6 c6VarBS = h9.j.BS(h9Var2, bfVar2);
        c6 c6VarBS2 = h9.j.BS(bVar, bfVar2);
        int i102 = (i & 57344) ^ 24576;
        boolean z17 = true;
        if ((i102 <= 16384 || !bfVar2.L(num2)) && (i & 24576) != 16384) {
            z17 = false;
        }
        Object objBV4 = bfVar2.BV();
        if (z17 || objBV4 == bsVar) {
            objBV4 = new h14.c6(new g82.bh(c6VarBS2, (byte) 7));
            bfVar2.CQ(objBV4);
        }
        h14.c6 c6Var = (h14.c6) objBV4;
        boolean zN = bfVar2.N(c6Var);
        Object objBV5 = bfVar2.BV();
        if (zN || objBV5 == bsVar) {
            objBV5 = new f1(c6Var, fVar, (byte) 11);
            bfVar2.CQ(objBV5);
        }
        int i103 = (i >> 24) & 112;
        h9.j.P(c6Var, obj, (j) objBV5, bfVar2);
        boolean z18 = true;
        if ((i102 <= 16384 || !bfVar2.L(num2)) && (i & 24576) != 16384) {
            z18 = false;
        }
        boolean zN2 = bfVar2.N(c6Var) | z18;
        Object objBV6 = bfVar2.BV();
        if (zN2 || objBV6 == bsVar) {
            objBV6 = new g25.g((Object) num2, (Object) c6Var, (byte) 29);
            bfVar2.CQ(objBV6);
        }
        l01.bt.C((p69.b) objBV6, bfVar2, 0);
        k65.b9 b9Var = (k65.b9) bfVar2.Q(k65.b3.B);
        Object objBV7 = bfVar2.BV();
        h9 h9Var3 = h9.CH;
        if (objBV7 == bsVar) {
            objBV7 = null;
            if (z13 && h9Var2 == h9Var3 && bVar == null && b9Var != null) {
                objBV7 = b9Var.C();
            }
            bfVar2.CQ(objBV7);
        }
        k65.w wVar = (k65.w) objBV7;
        if (wVar == null) {
            bfVar2.CD(2001125264);
        } else {
            bfVar2.CD(1311478417);
            k65.b3.B(wVar, obj, bfVar2, i103 | 6);
        }
        bfVar2.Z(false);
        c6 c6VarBS3 = h9.j.BS(bVar2, bfVar2);
        f6 f6Var2 = f6Var;
        c6 c6VarBS4 = h9.j.BS(f6Var2, bfVar2);
        if (f6Var2 != f6.CL) {
            z12 = false;
            if (h9Var2 == h9Var3 && f6Var2 != f6.CH) {
                z12 = true;
            }
        } else {
            z12 = true;
        }
        c6 c6VarBS5 = h9.j.BS(Boolean.valueOf(z12), bfVar2);
        c6 c6VarBS6 = h9.j.BS(bVar4, bfVar2);
        c6 c6VarBS7 = h9.j.BS(bVar3, bfVar2);
        boolean zM2 = ((i102 > 16384 && bfVar2.L(num2)) || (i & 24576) == 16384) | bfVar2.M(z11) | ((((i24 & 14) ^ 6) > 4 && bfVar2.L(b8Var)) || (i24 & 6) == 4);
        Object objBV8 = bfVar2.BV();
        if (zM2 || objBV8 == bsVar) {
            objBV8 = new g6(new g82.bh(c6VarBS, (byte) 8), b8Var, new g82.bh(c6VarBS6, (byte) 9), new g82.bh(c6VarBS7, (byte) 10), z11, new g82.bh(c6VarBS4, (byte) 11), new g82.bh(c6VarBS5, (byte) 12), new g82.bh(c6VarBS3, (byte) 13), wVar, z8, c6Var, z);
            bfVar2.CQ(objBV8);
        }
        return (g6) objBV8;
    }

    public static final void C5(d27.g gVar, boolean z, boolean z8, p69.b bVar) {
        com.anthropic.claude.api.errors.b bVar2;
        if (z) {
            d27.b bVar3 = gVar instanceof d27.b ? (d27.b) gVar : null;
            if (bVar3 == null || (bVar2 = bVar3.CG) == null) {
                return;
            }
            bVar2.C = true;
            return;
        }
        if (gVar instanceof d27.f) {
            return;
        }
        if (gVar instanceof d27.c) {
            p6.f.CF(((d27.c) gVar).B, z8, bVar);
            return;
        }
        g31.c cVar = g31.c.CG;
        c48.m mVar = g31.l.B;
        if (mVar == null || !mVar.H(cVar)) {
            return;
        }
        mVar.J(cVar, "NetworkFailureReporting", "HTTP " + ((d27.b) gVar).CF + " " + bVar.invoke());
    }

    public static final String C6(String str) {
        int length;
        if (str == null || 1 > (length = str.length())) {
            return null;
        }
        if (length >= 65) {
            return null;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (('A' > cCharAt || cCharAt >= '[') && (('a' > cCharAt || cCharAt >= '{') && (('0' > cCharAt || cCharAt >= ':') && !p79.x.CG("_.:-", cCharAt)))) {
                return null;
            }
        }
        if (!p79.x.CG(str, '-') || g59.j.C(str).equals(str)) {
            return str;
        }
        return null;
    }

    public static final Long C7(p58.f fVar) {
        j6.x xVar = (j6.x) fVar.getContext().F0(j6.c.K4);
        float f = 1.0f;
        if (xVar != null) {
            float fBH = xVar.BH();
            if (fBH >= 1.0f) {
                f = fBH;
            }
        }
        return new Long((long) (f * 2000.0f));
    }

    public static final float C8(m mVar) {
        float f = ((o6.h) ((bf) mVar).Q(fg.D)).CF;
        if (Float.isNaN(f)) {
            f = 0.0f;
        }
        float f22 = (f - 24.0f) / 2.0f;
        if (f22 < 0.0f) {
            return 0.0f;
        }
        return f22;
    }

    public static String C9(long j) {
        return z7.d.Q("InlineDensity(density=", Float.intBitsToFloat((int) (j >> 32)), ", fontScale=", Float.intBitsToFloat((int) (j & 4294967295L)), ")");
    }

    public static final k2.g CB(k2.g gVar, long j) {
        int i = (int) (j >> 32);
        int i24 = (int) (j & 4294967295L);
        return new k2.g(gVar.B + Float.intBitsToFloat(i), gVar.C + Float.intBitsToFloat(i24), Float.intBitsToFloat(i) + gVar.D, Float.intBitsToFloat(i24) + gVar.F, gVar.G, gVar.H, gVar.J, gVar.K);
    }

    public static final w CC(w wVar, CharSequence charSequence, boolean z) {
        w wVarC = j6.s.CF;
        if (z && charSequence.length() > 0) {
            wVarC = n1.x.C(wVarC, false, new fr(charSequence, (byte) 12));
        }
        return wVar.TS(wVarC);
    }

    public static final Object CD(ClaudeDatabase claudeDatabase, String str, List list, j jVar, g51.l lVar) {
        Object objC2 = q33.k.C2(claudeDatabase, new bp(str, list, jVar, null, (byte) 1), lVar);
        return objC2 == p59.b.CF ? objC2 : b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:134:0x018e  */
    /* JADX WARN: Code duplicated, block: B:149:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:156:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:163:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:170:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:235:0x0484  */
    public static final void D(final j jVar, final CharSequence charSequence, final p69.k kVar, final j jVar2, final j jVar3, final j jVar4, final j jVar5, final j jVar6, final boolean z, final fz fzVar, h4.b4 b4Var, h4.b4 b4Var2, h4.b4 b4Var3, final p69.g gVar, j jVar7, final j jVar8, final cz czVar, m mVar, final int i, final int i24) {
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        j6.m mVar2 = j6.c.CF;
        bf bfVar = (bf) mVar;
        bfVar.CG(720589198);
        int i39 = i & 6;
        j6.s sVar = j6.s.CF;
        int i100 = i;
        if (i39 == 0) {
            i100 = i | (bfVar.L(sVar) ? 4 : 2);
        }
        if ((i & 48) == 0) {
            i100 |= bfVar.N(jVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i100 |= (i & 512) == 0 ? bfVar.L(charSequence) : bfVar.N(charSequence) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i100 |= bfVar.N(kVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i100 |= bfVar.N(jVar2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i100 |= bfVar.N(jVar3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i100 |= bfVar.N(jVar4) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i100 |= bfVar.N(jVar5) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i100 |= bfVar.N(jVar6) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i100 |= bfVar.M(z) ? 536870912 : 268435456;
        }
        int i101 = i24;
        if ((i24 & 6) == 0) {
            i101 = i24 | ((i24 & 8) == 0 ? bfVar.L(fzVar) : bfVar.N(fzVar) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i101 |= (i24 & 64) == 0 ? bfVar.L(b4Var) : bfVar.N(b4Var) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i101 |= (i24 & 512) == 0 ? bfVar.L(b4Var2) : bfVar.N(b4Var2) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i101 |= (i24 & 4096) == 0 ? bfVar.L(b4Var3) : bfVar.N(b4Var3) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i101 |= bfVar.N(gVar) ? 16384 : 8192;
        }
        if ((i24 & 196608) == 0) {
            i101 |= bfVar.N(jVar7) ? 131072 : 65536;
        }
        if ((i24 & 1572864) == 0) {
            i101 |= bfVar.N(jVar8) ? 1048576 : 524288;
        }
        if ((i24 & 12582912) == 0) {
            i101 |= bfVar.L(czVar) ? 8388608 : 4194304;
        }
        if ((306783379 & i100) == 306783378) {
            z8 = (4793491 & i101) != 4793490;
        }
        if (bfVar.C1(z8, i100 & 1)) {
            float fC8 = C8(bfVar);
            boolean z15 = ((57344 & i101) == 16384) | ((1879048192 & i100) == 536870912);
            if ((i101 & 14) != 4) {
                z10 = false;
                if ((i101 & 8) != 0 && bfVar.L(fzVar)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            boolean z16 = z15 | z10;
            int i102 = i101 & 112;
            if (i102 != 32) {
                z11 = false;
                if ((i101 & 64) != 0 && bfVar.L(b4Var)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            boolean z17 = z16 | z11;
            if ((i101 & 896) != 256) {
                z12 = false;
                if ((i101 & 512) != 0 && bfVar.L(b4Var2)) {
                    z12 = true;
                }
            } else {
                z12 = true;
            }
            boolean z18 = z17 | z12;
            if ((i101 & 7168) != 2048) {
                z13 = false;
                if ((i101 & 4096) != 0 && bfVar.L(b4Var3)) {
                    z13 = true;
                }
            } else {
                z13 = true;
            }
            boolean zH = bfVar.H(fC8) | z13 | z18 | ((29360128 & i101) == 8388608);
            Object objBV = bfVar.BV();
            bs bsVar = l.B;
            if (zH || objBV == bsVar) {
                objBV = new h4.bj(gVar, z, fzVar, b4Var, b4Var2, b4Var3, czVar, fC8);
                bfVar.CQ(objBV);
            }
            h4.bj bjVar = (h4.bj) objBV;
            o6.r rVar = (o6.r) bfVar.Q(cm.N);
            int iHashCode = Long.hashCode(bfVar.BV);
            i9.j jVarS = bfVar.S();
            w wVarD = j6.b.D(bfVar, sVar);
            m3.h.JN.getClass();
            bfVar.CJ();
            boolean z19 = bfVar.BT;
            m19.d dVar = m3.b9.L4;
            if (z19) {
                bfVar.R(dVar);
            } else {
                bfVar.CT();
            }
            dx dxVar = m3.g.G;
            h9.j.BW(bfVar, bjVar, dxVar);
            dx dxVar2 = m3.g.F;
            h9.j.BW(bfVar, jVarS, dxVar2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            dx dxVar3 = m3.g.H;
            h9.j.BW(bfVar, numValueOf, dxVar3);
            h9.j.BR(bfVar);
            dx dxVar4 = m3.g.D;
            h9.j.BW(bfVar, wVarD, dxVar4);
            ((i9.d) jVar7).invoke(bfVar, Integer.valueOf((i101 >> 15) & 14));
            fs fsVar = fs.CF;
            boolean z20 = true;
            if (jVar3 != null) {
                bfVar.CD(1958829341);
                w wVarTS = m1.x.Q(sVar, "Leading").TS(fsVar);
                c7 c7VarD = e4.z.D(j6.c.CK, false);
                int iHashCode2 = Long.hashCode(bfVar.BV);
                i9.j jVarS2 = bfVar.S();
                w wVarD2 = j6.b.D(bfVar, wVarTS);
                bfVar.CJ();
                if (bfVar.BT) {
                    bfVar.R(dVar);
                } else {
                    bfVar.CT();
                }
                h9.j.BW(bfVar, c7VarD, dxVar);
                h9.j.BW(bfVar, jVarS2, dxVar2);
                ss.V(iHashCode2, bfVar, dxVar3, bfVar);
                h9.j.BW(bfVar, wVarD2, dxVar4);
                h0.ct.B2((i100 >> 15) & 14, jVar3, bfVar, true, false);
            } else {
                bfVar.CD(1959075357);
                bfVar.Z(false);
            }
            if (jVar4 != null) {
                bfVar.CD(1959118075);
                w wVarTS2 = m1.x.Q(sVar, "Trailing").TS(fsVar);
                c7 c7VarD2 = e4.z.D(j6.c.CK, false);
                int iHashCode3 = Long.hashCode(bfVar.BV);
                i9.j jVarS3 = bfVar.S();
                w wVarD3 = j6.b.D(bfVar, wVarTS2);
                bfVar.CJ();
                if (bfVar.BT) {
                    bfVar.R(dVar);
                } else {
                    bfVar.CT();
                }
                h9.j.BW(bfVar, c7VarD2, dxVar);
                h9.j.BW(bfVar, jVarS3, dxVar2);
                ss.V(iHashCode3, bfVar, dxVar3, bfVar);
                h9.j.BW(bfVar, wVarD3, dxVar4);
                h0.ct.B2((i100 >> 18) & 14, jVar4, bfVar, true, false);
            } else {
                bfVar.CD(1959366013);
                bfVar.Z(false);
            }
            float fR = e4.q.R(czVar, rVar);
            float fQ = e4.q.Q(czVar, rVar);
            if (jVar3 != null) {
                fR -= fC8;
                if (fR < 0.0f) {
                    fR = 0.0f;
                }
            }
            if (jVar4 != null) {
                fQ -= fC8;
                if (fQ < 0.0f) {
                    fQ = 0.0f;
                }
            }
            if (jVar5 != null) {
                bfVar.CD(1960069992);
                w wVarBB = e4.q.BB(dn.B6(dn.M(m1.x.Q(sVar, "Prefix"), 24.0f, 0.0f, 2), null, 3), fR, 0.0f, 2.0f, 0.0f, 10);
                c7 c7VarD3 = e4.z.D(mVar2, false);
                int iHashCode4 = Long.hashCode(bfVar.BV);
                i9.j jVarS4 = bfVar.S();
                w wVarD4 = j6.b.D(bfVar, wVarBB);
                bfVar.CJ();
                if (bfVar.BT) {
                    bfVar.R(dVar);
                } else {
                    bfVar.CT();
                }
                h9.j.BW(bfVar, c7VarD3, dxVar);
                h9.j.BW(bfVar, jVarS4, dxVar2);
                ss.V(iHashCode4, bfVar, dxVar3, bfVar);
                h9.j.BW(bfVar, wVarD4, dxVar4);
                h0.ct.B2((i100 >> 21) & 14, jVar5, bfVar, true, false);
            } else {
                bfVar.CD(1960397693);
                bfVar.Z(false);
            }
            if (jVar6 != null) {
                bfVar.CD(1960440938);
                w wVarBB2 = e4.q.BB(dn.B6(dn.M(m1.x.Q(sVar, "Suffix"), 24.0f, 0.0f, 2), null, 3), 2.0f, 0.0f, fQ, 0.0f, 10);
                c7 c7VarD4 = e4.z.D(mVar2, false);
                int iHashCode5 = Long.hashCode(bfVar.BV);
                i9.j jVarS5 = bfVar.S();
                w wVarD5 = j6.b.D(bfVar, wVarBB2);
                bfVar.CJ();
                if (bfVar.BT) {
                    bfVar.R(dVar);
                } else {
                    bfVar.CT();
                }
                h9.j.BW(bfVar, c7VarD4, dxVar);
                h9.j.BW(bfVar, jVarS5, dxVar2);
                ss.V(iHashCode5, bfVar, dxVar3, bfVar);
                h9.j.BW(bfVar, wVarD5, dxVar4);
                h0.ct.B2((i100 >> 24) & 14, jVar6, bfVar, true, false);
            } else {
                bfVar.CD(1960766717);
                bfVar.Z(false);
            }
            w wVarB6 = dn.B6(dn.M(sVar, 24.0f, 0.0f, 2), null, 3);
            if (jVar5 != null) {
                fR = 0.0f;
            }
            if (jVar6 != null) {
                fQ = 0.0f;
            }
            w wVarBB3 = e4.q.BB(wVarB6, fR, 0.0f, fQ, 0.0f, 10);
            if (kVar != null) {
                bfVar.CD(1961136702);
                h0.ct.B3((i100 >> 6) & 112, kVar, m1.x.Q(sVar, "Hint").TS(wVarBB3), bfVar, false);
            } else {
                bfVar.CD(1961227997);
                bfVar.Z(false);
            }
            w wVarQ = m1.x.Q(sVar, "TextField");
            if (jVar5 == null) {
                z14 = jVar6 != null;
            }
            w wVarTS3 = CC(wVarQ, charSequence, z14).TS(wVarBB3);
            c7 c7VarD5 = e4.z.D(mVar2, true);
            int iHashCode6 = Long.hashCode(bfVar.BV);
            i9.j jVarS6 = bfVar.S();
            w wVarD6 = j6.b.D(bfVar, wVarTS3);
            bfVar.CJ();
            if (bfVar.BT) {
                bfVar.R(dVar);
            } else {
                bfVar.CT();
            }
            h9.j.BW(bfVar, c7VarD5, dxVar);
            h9.j.BW(bfVar, jVarS6, dxVar2);
            ss.V(iHashCode6, bfVar, dxVar3, bfVar);
            h9.j.BW(bfVar, wVarD6, dxVar4);
            h0.ct.B1((i100 >> 3) & 14, jVar, bfVar, true);
            if (jVar2 != null) {
                bfVar.CD(1962015552);
                boolean z21 = i102 == 32 || ((i101 & 64) != 0 && bfVar.N(b4Var));
                Object objBV2 = bfVar.BV();
                if (z21 || objBV2 == bsVar) {
                    objBV2 = new g82.cd((c2) b4Var, (byte) 14);
                    bfVar.CQ(objBV2);
                }
                w wVarTS4 = m1.x.Q(dn.B6(m1.x.P(sVar, new f53.h((p69.b) objBV2, (byte) 7)), null, 3), "Label").TS(sVar);
                c7 c7VarD6 = e4.z.D(mVar2, false);
                int iHashCode7 = Long.hashCode(bfVar.BV);
                i9.j jVarS7 = bfVar.S();
                w wVarD7 = j6.b.D(bfVar, wVarTS4);
                bfVar.CJ();
                if (bfVar.BT) {
                    bfVar.R(dVar);
                } else {
                    bfVar.CT();
                }
                h9.j.BW(bfVar, c7VarD6, dxVar);
                h9.j.BW(bfVar, jVarS7, dxVar2);
                ss.V(iHashCode7, bfVar, dxVar3, bfVar);
                h9.j.BW(bfVar, wVarD7, dxVar4);
                z20 = true;
                h0.ct.B2((i100 >> 12) & 14, jVar2, bfVar, true, false);
            } else {
                bfVar.CD(1962412445);
                bfVar.Z(false);
            }
            if (jVar8 != null) {
                bfVar.CD(1962460960);
                w wVarB5 = e4.q.B5(dn.B6(dn.M(m1.x.Q(sVar, "Supporting"), 16.0f, 0.0f, 2), null, 3), new d3(16.0f, 4.0f, 16.0f, 0.0f));
                c7 c7VarD7 = e4.z.D(mVar2, false);
                int iHashCode8 = Long.hashCode(bfVar.BV);
                i9.j jVarS8 = bfVar.S();
                w wVarD8 = j6.b.D(bfVar, wVarB5);
                bfVar.CJ();
                if (bfVar.BT) {
                    bfVar.R(dVar);
                } else {
                    bfVar.CT();
                }
                h9.j.BW(bfVar, c7VarD7, dxVar);
                h9.j.BW(bfVar, jVarS8, dxVar2);
                ss.V(iHashCode8, bfVar, dxVar3, bfVar);
                h9.j.BW(bfVar, wVarD8, dxVar4);
                z20 = true;
                h0.ct.B2((i101 >> 18) & 14, jVar8, bfVar, true, false);
            } else {
                bfVar.CD(1962796349);
                bfVar.Z(false);
            }
            bfVar.Z(z20);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final c2 c2Var = (c2) b4Var;
            final c2 c2Var2 = (c2) b4Var2;
            final c2 c2Var3 = (c2) b4Var3;
            final i9.d dVar2 = (i9.d) jVar7;
            ctVarB5.F = new j() { // from class: h4.bv
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    f93.h.D(jVar, charSequence, kVar, jVar2, jVar3, jVar4, jVar5, jVar6, z, fzVar, c2Var, c2Var2, c2Var3, gVar, dVar2, jVar8, czVar, (h9.m) obj, iC2, iC3);
                    return p51.b2.B;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:185:0x0423  */
    /* JADX WARN: Code duplicated, block: B:187:0x0426  */
    /* JADX WARN: Code duplicated, block: B:188:0x043d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:189:0x043f  */
    /* JADX WARN: Code duplicated, block: B:190:0x0453  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void F(dq dqVar, kl klVar, boolean z, boolean z8, boolean z10, boolean z11, d3.d5 d5Var, n4.bs bsVar, n4.bs bsVar2, p69.k kVar, m mVar, int i) {
        long j;
        d2 d2VarW;
        Object objL;
        boolean z12;
        c0 c0VarBK;
        Object objL2;
        d8 d8Var = d5Var.B;
        cj cjVar = d5Var.D;
        bf bfVar = (bf) mVar;
        bfVar.CG(376119213);
        int iH1 = g51.d.H1(bfVar, kVar, i, g51.d.F9(bfVar, bsVar2, i, g51.d.DS(bfVar, bsVar, i, g51.d.DB(bfVar, d5Var, i, g51.d.CV(bfVar, z11, i, g51.d.CC(bfVar, z10, i, g51.d.BV(bfVar, z8, i, g51.d.BC(bfVar, z, i, g51.d.V(bfVar, klVar, i, g51.d.F(bfVar, dqVar, i, i))))))))));
        if (g51.d.J4(bfVar, iH1)) {
            Object objBV = bfVar.BV();
            bs bsVar3 = l.B;
            if (objBV == bsVar3) {
                objBV = new bz();
                bfVar.CQ(objBV);
            }
            bz bzVar = (bz) objBV;
            if (!z) {
                j = klVar.B5;
            } else if (z8) {
                j = klVar.B6;
            } else {
                j = z10 ? klVar.B3 : klVar.B4;
            }
            d2.bq bqVar = d2.bq.CF;
            if (z11) {
                bfVar.CD(-601510006);
                long jD = bsVar.D();
                if (z11 && jD == 16) {
                    jD = j;
                }
                long jD2 = bsVar2.D();
                if (z11 && jD2 == 16) {
                    jD2 = j;
                }
                h4.bt btVar = new h4.bt(fz.T(4, bfVar), (byte) 2);
                int i24 = ((iH1 >> 18) & 14) | 384;
                h4.b5 b5Var = (h4.b5) cjVar.getValue();
                bfVar.CD(-759924327);
                int[] iArr = h4.c0.B;
                long j30 = jD2;
                if (iArr[b5Var.ordinal()] == 1) {
                    j30 = jD;
                }
                bfVar.Z(false);
                k5.c cVarH = b1.H(j30);
                boolean zL = bfVar.L(cVarH);
                Object objBV2 = bfVar.BV();
                boolean z13 = false;
                if (zL || objBV2 == bsVar3) {
                    objBV2 = new dc(bqVar, new d2.br(cVarH, z13, null == true ? 1 : 0));
                    bfVar.CQ(objBV2);
                }
                d3.db dbVar = (d3.db) objBV2;
                int i39 = (i24 & 14) | 3072;
                if (d5Var.L()) {
                    objL2 = fn.L(bfVar, 1666827533, false, d8Var);
                } else {
                    bfVar.CD(1666573488);
                    boolean z14 = true;
                    if ((((i39 & 14) ^ 6) <= 4 || !bfVar.L(d5Var)) && (i39 & 6) != 4) {
                        z14 = false;
                    }
                    objL2 = bfVar.BV();
                    if (z14 || objL2 == bsVar3) {
                        j4.l lVarB = j4.k.B();
                        p69.g gVarG = lVarB != null ? lVarB.G() : null;
                        j4.l lVarC = j4.k.C(lVarB);
                        try {
                            objL2 = d8Var.D();
                            j4.k.F(lVarB, lVarC, gVarG);
                            bfVar.CQ(objL2);
                        } catch (Throwable th) {
                            j4.k.F(lVarB, lVarC, gVarG);
                            throw th;
                        }
                    }
                    bfVar.Z(false);
                }
                bfVar.CD(-759924327);
                long j60 = jD2;
                if (iArr[((h4.b5) objL2).ordinal()] == 1) {
                    j60 = jD;
                }
                b1 b1VarW = h0.ct.W(bfVar, false, j60);
                int i100 = i39 & 14;
                int i101 = i100 ^ 6;
                boolean z15 = (i101 > 4 && bfVar.L(d5Var)) || (i39 & 6) == 4;
                Object objBV3 = bfVar.BV();
                if (z15 || objBV3 == bsVar3) {
                    objBV3 = dl.C(new g03.r(d5Var, (byte) 18));
                    bfVar.CQ(objBV3);
                }
                h4.b5 b5Var2 = (h4.b5) ((dq) objBV3).getValue();
                bfVar.CD(-759924327);
                if (iArr[b5Var2.ordinal()] != 1) {
                    jD = jD2;
                }
                b1 b1VarW2 = h0.ct.W(bfVar, false, jD);
                boolean z16 = true;
                if ((i101 <= 4 || !bfVar.L(d5Var)) && (i39 & 6) != 4) {
                    z16 = false;
                }
                Object objBV4 = bfVar.BV();
                if (z16 || objBV4 == bsVar3) {
                    objBV4 = dl.C(new g03.r(d5Var, (byte) 19));
                    bfVar.CQ(objBV4);
                }
                d2VarW = d3.h.W(d5Var, b1VarW, b1VarW2, (d3.bf) btVar.invoke(((dq) objBV4).getValue(), bfVar, 0), dbVar, bfVar, i100 | 196608);
                bfVar.Z(false);
            } else {
                bfVar.CD(-601031335);
                bfVar.Z(false);
                d2VarW = null;
            }
            h4.bt btVar2 = new h4.bt(fz.T(4, bfVar), (byte) 3);
            int i102 = ((iH1 >> 18) & 14) | 384;
            bfVar.CD(1139343725);
            boolean z17 = false;
            bfVar.Z(false);
            k5.c cVarH2 = b1.H(j);
            boolean zL2 = bfVar.L(cVarH2);
            Object objBV5 = bfVar.BV();
            if (zL2 || objBV5 == bsVar3) {
                objBV5 = new dc(bqVar, new d2.br(cVarH2, z17, null == true ? 1 : 0));
                bfVar.CQ(objBV5);
            }
            d3.db dbVar2 = (d3.db) objBV5;
            int i103 = (i102 & 14) | 3072;
            if (d5Var.L()) {
                objL = fn.L(bfVar, 1666827533, false, d8Var);
            } else {
                bfVar.CD(1666573488);
                boolean z18 = true;
                if ((((i103 & 14) ^ 6) <= 4 || !bfVar.L(d5Var)) && (i103 & 6) != 4) {
                    z18 = false;
                }
                objL = bfVar.BV();
                if (z18 || objL == bsVar3) {
                    j4.l lVarB2 = j4.k.B();
                    p69.g gVarG2 = lVarB2 != null ? lVarB2.G() : null;
                    j4.l lVarC2 = j4.k.C(lVarB2);
                    try {
                        objL = d8Var.D();
                        j4.k.F(lVarB2, lVarC2, gVarG2);
                        bfVar.CQ(objL);
                    } catch (Throwable th2) {
                        j4.k.F(lVarB2, lVarC2, gVarG2);
                        throw th2;
                    }
                }
                bfVar.Z(false);
            }
            bfVar.CD(1139343725);
            bfVar.Z(false);
            b1 b1Var = new b1(j);
            int i104 = i103 & 14;
            int i105 = i104 ^ 6;
            if (i105 <= 4 || !bfVar.L(d5Var)) {
                z12 = (i103 & 6) == 4;
            }
            Object objBV6 = bfVar.BV();
            if (z12 || objBV6 == bsVar3) {
                objBV6 = dl.C(new g03.r(d5Var, (byte) 14));
                bfVar.CQ(objBV6);
            }
            bfVar.CD(1139343725);
            bfVar.Z(false);
            b1 b1Var2 = new b1(j);
            boolean z19 = true;
            if ((i105 <= 4 || !bfVar.L(d5Var)) && (i103 & 6) != 4) {
                z19 = false;
            }
            Object objBV7 = bfVar.BV();
            if (z19 || objBV7 == bsVar3) {
                objBV7 = dl.C(new g03.r(d5Var, (byte) 15));
                bfVar.CQ(objBV7);
            }
            d2 d2VarW2 = d3.h.W(d5Var, b1Var, b1Var2, (d3.bf) btVar2.invoke(((dq) objBV7).getValue(), bfVar, 0), dbVar2, bfVar, i104 | 196608);
            float fFloatValue = dqVar != null ? ((Number) dqVar.getValue()).floatValue() : 1.0f;
            n4.bh bhVar = bsVar2.B;
            n4.bh bhVar2 = bsVar.B;
            o5.r rVar = n4.bj.D;
            o5.r rVar2 = bhVar.C;
            o5.r rVar3 = bhVar2.C;
            boolean z20 = rVar2 instanceof o5.c;
            o5.r cVar = o5.q.B;
            if (!z20 && !(rVar3 instanceof o5.c)) {
                long jX = k3.k.X(rVar2.C(), rVar3.C(), fFloatValue);
                if (jX != 16) {
                    cVar = new o5.d(jX);
                }
            } else if (z20 && (rVar3 instanceof o5.c)) {
                o5.c cVar2 = (o5.c) rVar2;
                o5.c cVar3 = (o5.c) rVar3;
                k3.x xVar = (k3.x) n4.bj.C(cVar2.B, cVar3.B, fFloatValue);
                float fC4 = jk.C4(cVar2.C, cVar3.C, fFloatValue);
                if (xVar != null) {
                    if (xVar instanceof c3) {
                        long jB7 = jm.B7(((c3) xVar).CF, fC4);
                        if (jB7 != 16) {
                            cVar = new o5.d(jB7);
                        }
                    } else {
                        if (!(xVar instanceof k3.bz)) {
                            o80.k.X();
                            return;
                        }
                        cVar = new o5.c((k3.bz) xVar, fC4);
                    }
                }
            } else {
                cVar = (o5.r) n4.bj.C(rVar2, rVar3, fFloatValue);
            }
            n8.p pVar = (n8.p) n4.bj.C(bhVar.J, bhVar2.J, fFloatValue);
            long jD3 = n4.bj.D(bhVar.D, bhVar2.D, fFloatValue);
            n8.b2 b2Var = bhVar.F;
            if (b2Var == null) {
                b2Var = n8.b2.CL;
            }
            n8.b2 b2Var2 = bhVar2.F;
            if (b2Var2 == null) {
                b2Var2 = n8.b2.CL;
            }
            n8.b2 b2VarB3 = l5.c.B3(b2Var, b2Var2, fFloatValue);
            n8.v vVar = (n8.v) n4.bj.C(bhVar.G, bhVar2.G, fFloatValue);
            n8.w wVar = (n8.w) n4.bj.C(bhVar.H, bhVar2.H, fFloatValue);
            String str = (String) n4.bj.C(bhVar.K, bhVar2.K, fFloatValue);
            long jD4 = n4.bj.D(bhVar.L, bhVar2.L, fFloatValue);
            o5.b bVar = bhVar.M;
            float f = bVar != null ? bVar.B : 0.0f;
            o5.b bVar2 = bhVar2.M;
            float fB3 = l45.v.B3(f, bVar2 != null ? bVar2.B : 0.0f, fFloatValue);
            o5.s sVar = bhVar.N;
            o5.s sVar2 = o5.s.D;
            if (sVar == null) {
                sVar = sVar2;
            }
            o5.s sVar3 = bhVar2.N;
            if (sVar3 != null) {
                sVar2 = sVar3;
            }
            o5.s sVarZ = l45.x.Z(sVar, sVar2, fFloatValue);
            o1.c cVar4 = (o1.c) n4.bj.C(bhVar.P, bhVar2.P, fFloatValue);
            long jX2 = k3.k.X(bhVar.Q, bhVar2.Q, fFloatValue);
            o5.n nVar = (o5.n) n4.bj.C(bhVar.R, bhVar2.R, fFloatValue);
            c0 c0Var = bhVar.S;
            c0 c0Var2 = bhVar2.S;
            if (c0Var == null) {
                c0VarBK = null;
                if (c0Var2 != null) {
                    if (c0Var == null) {
                        c0Var2.getClass();
                        c0VarBK = j77.fg.BK(new c0(c0Var2.D, b1.D(c0Var2.B, 0.0f), c0Var2.C), c0Var2, fFloatValue);
                    } else if (c0Var2 == null) {
                        c0VarBK = j77.fg.BK(c0Var, new c0(c0Var.D, b1.D(c0Var.B, 0.0f), c0Var.C), fFloatValue);
                    } else {
                        c0VarBK = j77.fg.BK(c0Var, c0Var2, fFloatValue);
                    }
                }
            } else if (c0Var == null) {
                c0Var2.getClass();
                c0VarBK = j77.fg.BK(new c0(c0Var2.D, b1.D(c0Var2.B, 0.0f), c0Var2.C), c0Var2, fFloatValue);
            } else if (c0Var2 == null) {
                c0VarBK = j77.fg.BK(c0Var, new c0(c0Var.D, b1.D(c0Var.B, 0.0f), c0Var.C), fFloatValue);
            } else {
                c0VarBK = j77.fg.BK(c0Var, c0Var2, fFloatValue);
            }
            n4.b6 b6Var = bhVar.T;
            n4.b6 b6Var2 = bhVar2.T;
            if (b6Var == null && b6Var2 == null) {
                b6Var = null;
            } else if (b6Var == null) {
                b6Var = n4.b6.B;
            }
            n4.bh bhVar3 = new n4.bh(cVar, jD3, b2VarB3, vVar, wVar, pVar, str, jD4, new o5.b(fB3), sVarZ, cVar4, jX2, nVar, c0VarBK, b6Var, (k6.j) n4.bj.C(bhVar.V, bhVar2.V, fFloatValue));
            n4.b2 b2Var3 = bsVar2.C;
            n4.b2 b2Var4 = bsVar.C;
            int i106 = n4.b3.C;
            int i107 = ((o5.m) n4.bj.C(new o5.m(b2Var3.C), new o5.m(b2Var4.C), fFloatValue)).B;
            int i108 = ((o5.p) n4.bj.C(new o5.p(b2Var3.D), new o5.p(b2Var4.D), fFloatValue)).B;
            long jD5 = n4.bj.D(b2Var3.F, b2Var4.F, fFloatValue);
            o5.t tVar = b2Var3.G;
            if (tVar == null) {
                tVar = o5.t.D;
            }
            o5.t tVar2 = b2Var4.G;
            if (tVar2 == null) {
                tVar2 = o5.t.D;
            }
            o5.t tVarB4 = l46.f.B4(tVar, tVar2, fFloatValue);
            n4.b5 b5Var3 = b2Var3.H;
            n4.b5 b5Var4 = b2Var4.H;
            if (b5Var3 == null && b5Var4 == null) {
                b5Var3 = null;
            } else {
                n4.b5 b5Var5 = n4.b5.D;
                if (b5Var3 == null) {
                    b5Var3 = b5Var5;
                }
                boolean z21 = b5Var3.B;
                if (b5Var4 == null) {
                    b5Var4 = b5Var5;
                }
                boolean z22 = b5Var4.B;
                if (z21 != z22) {
                    b5Var3 = new n4.b5(((n4.q) n4.bj.C(new n4.q(b5Var3.C), new n4.q(b5Var4.C), fFloatValue)).B, ((Boolean) n4.bj.C(Boolean.valueOf(z21), Boolean.valueOf(z22), fFloatValue)).booleanValue());
                }
            }
            n4.bs bsVar4 = new n4.bs(bhVar3, new n4.b2(i107, i108, jD5, tVarB4, b5Var3, (o5.l) n4.bj.C(b2Var3.J, b2Var4.J, fFloatValue), ((o5.g) n4.bj.C(new o5.g(b2Var3.K), new o5.g(b2Var4.K), fFloatValue)).B, ((o5.f) n4.bj.C(new o5.f(b2Var3.L), new o5.f(b2Var4.L), fFloatValue)).B, (o5.w) n4.bj.C(b2Var3.M, b2Var4.M, fFloatValue)));
            if (z11) {
                d2VarW.getClass();
                bsVar4 = n4.bs.B(bsVar4, ((b1) d2VarW.JX.getValue()).B, 0L, null, null, null, null, 0L, null, null, 0, 0, 0L, null, null, null, 0, 0, 16777214);
            }
            G(((b1) d2VarW2.JX.getValue()).B, bsVar4, k.G(57043598, new j0(kVar, bzVar, (byte) 25), bfVar), bfVar, 384);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cb(dqVar, klVar, z, z8, z10, z11, (d6) d5Var, bsVar, bsVar2, kVar, i);
        }
    }

    public static final void G(long j, n4.bs bsVar, j jVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(396611577);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.K(j) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(bsVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(jVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            f89.p.K(j, bsVar, jVar, bfVar, i24 & 1022);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bn(j, bsVar, jVar, i, (byte) 1);
        }
    }

    public static final void H(long j, j jVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(590397809);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.K(j) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(jVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            h9.j.C(e8.l.L(j, bw.B), jVar, bfVar, (i24 & 112) | 8);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k65.c(j, jVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:15:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:22:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:6:0x008c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0347  */
    public static final void J(j jVar, CharSequence charSequence, j jVar2, p69.k kVar, j jVar3, j jVar4, j jVar5, j jVar6, boolean z, fz fzVar, h4.b4 b4Var, h4.b4 b4Var2, h4.b4 b4Var3, j jVar7, j jVar8, cz czVar, m mVar, int i, int i24) {
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        j6.m mVar2 = j6.c.CK;
        j6.m mVar3 = j6.c.CF;
        bf bfVar = (bf) mVar;
        bfVar.CG(908032139);
        j6.s sVar = j6.s.CF;
        int iFT = g51.d.FT(bfVar, z, i, g51.d.GX(bfVar, jVar6, i, g51.d.GT(bfVar, jVar5, i, g51.d.GQ(bfVar, jVar4, i, g51.d.GM(bfVar, jVar3, i, g51.d.GJ(bfVar, kVar, i, g51.d.GF(bfVar, jVar2, i, g51.d.HB(bfVar, charSequence, i, g51.d.G7(bfVar, jVar, i, g51.d.F(bfVar, sVar, i, i))))))))));
        int iDB = g51.d.DB(bfVar, czVar, i24, g51.d.GM(bfVar, jVar8, i24, g51.d.GJ(bfVar, jVar7, i24, g51.d.HF(bfVar, b4Var3, i24, g51.d.HB(bfVar, b4Var2, i24, g51.d.H7(bfVar, b4Var, i24, g51.d.H4(bfVar, fzVar, i24, i24)))))));
        if ((iFT & 306783379) == 306783378) {
            z8 = (599187 & iDB) != 599186;
        }
        if (bfVar.C1(z8, iFT & 1)) {
            float fC0 = C0(bfVar);
            boolean zD = g51.r.D(iFT, 536870912);
            if ((iDB & 14) != 4) {
                z10 = false;
                if ((iDB & 8) != 0 && bfVar.L(fzVar)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            boolean z16 = zD | z10;
            int i39 = iDB & 112;
            if (i39 != 32) {
                z11 = false;
                if ((iDB & 64) != 0 && bfVar.L(b4Var)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            boolean z17 = z16 | z11;
            if ((iDB & 896) != 256) {
                z12 = false;
                if ((iDB & 512) != 0 && bfVar.L(b4Var2)) {
                    z12 = true;
                }
            } else {
                z12 = true;
            }
            boolean z18 = z17 | z12;
            if ((iDB & 7168) != 2048) {
                z13 = false;
                if ((iDB & 4096) != 0 && bfVar.L(b4Var3)) {
                    z13 = true;
                }
            } else {
                z13 = true;
            }
            boolean zD2 = g51.r.D(iDB, 1048576) | z13 | z18 | bfVar.H(fC0);
            Object objBV = bfVar.BV();
            if (zD2 || objBV == l.B) {
                objBV = new c5(z, fzVar, b4Var, b4Var2, b4Var3, czVar, fC0);
                bfVar.CQ(objBV);
            }
            c5 c5Var = (c5) objBV;
            o6.r rVar = (o6.r) bfVar.Q(cm.N);
            int iHashCode = Long.hashCode(bfVar.BV);
            i9.j jVarS = bfVar.S();
            w wVarD = j6.b.D(bfVar, sVar);
            m3.h.JN.getClass();
            bfVar.CJ();
            boolean z19 = bfVar.BT;
            m19.d dVar = m3.b9.L4;
            if (z19) {
                bfVar.R(dVar);
            } else {
                bfVar.CT();
            }
            dx dxVar = m3.g.G;
            h9.j.BW(bfVar, c5Var, dxVar);
            dx dxVar2 = m3.g.F;
            h9.j.BW(bfVar, jVarS, dxVar2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            dx dxVar3 = m3.g.H;
            h9.j.BW(bfVar, numValueOf, dxVar3);
            h9.j.BR(bfVar);
            dx dxVar4 = m3.g.D;
            h9.j.BW(bfVar, wVarD, dxVar4);
            ((i9.d) jVar7).invoke(bfVar, Integer.valueOf((iDB >> 12) & 14));
            fs fsVar = fs.CF;
            if (jVar3 != null) {
                bfVar.CD(-556998400);
                w wVarQ = m1.x.Q(sVar, "Leading");
                m1.b5 b5Var = fg.B;
                w wVarTS = wVarQ.TS(fsVar);
                c7 c7VarD = e4.z.D(mVar2, false);
                int iHashCode2 = Long.hashCode(bfVar.BV);
                i9.j jVarS2 = bfVar.S();
                w wVarD2 = j6.b.D(bfVar, wVarTS);
                bfVar.CJ();
                if (bfVar.BT) {
                    bfVar.R(dVar);
                } else {
                    bfVar.CT();
                }
                h9.j.BW(bfVar, c7VarD, dxVar);
                h9.j.BW(bfVar, jVarS2, dxVar2);
                ss.V(iHashCode2, bfVar, dxVar3, bfVar);
                h9.j.BW(bfVar, wVarD2, dxVar4);
                h0.ct.B2((iFT >> 15) & 14, jVar3, bfVar, true, false);
            } else {
                bfVar.CD(-556752384);
                bfVar.Z(false);
            }
            if (jVar4 != null) {
                bfVar.CD(-556709666);
                w wVarQ2 = m1.x.Q(sVar, "Trailing");
                m1.b5 b5Var2 = fg.B;
                w wVarTS2 = wVarQ2.TS(fsVar);
                c7 c7VarD2 = e4.z.D(mVar2, false);
                int iHashCode3 = Long.hashCode(bfVar.BV);
                i9.j jVarS3 = bfVar.S();
                w wVarD3 = j6.b.D(bfVar, wVarTS2);
                bfVar.CJ();
                if (bfVar.BT) {
                    bfVar.R(dVar);
                } else {
                    bfVar.CT();
                }
                h9.j.BW(bfVar, c7VarD2, dxVar);
                h9.j.BW(bfVar, jVarS3, dxVar2);
                ss.V(iHashCode3, bfVar, dxVar3, bfVar);
                h9.j.BW(bfVar, wVarD3, dxVar4);
                h0.ct.B2((iFT >> 18) & 14, jVar4, bfVar, true, false);
            } else {
                bfVar.CD(-556461728);
                bfVar.Z(false);
            }
            float fR = e4.q.R(czVar, rVar);
            float fQ = e4.q.Q(czVar, rVar);
            float fC8 = C8(bfVar);
            if (jVar3 != null) {
                fR -= fC8;
                if (fR < 0.0f) {
                    fR = 0.0f;
                }
            }
            if (jVar4 != null) {
                fQ -= fC8;
                if (fQ < 0.0f) {
                    fQ = 0.0f;
                }
            }
            if (jVar5 != null) {
                bfVar.CD(-555685333);
                w wVarBB = e4.q.BB(dn.B6(dn.M(m1.x.Q(sVar, "Prefix"), 24.0f, 0.0f, 2), null, 3), fR, 0.0f, 2.0f, 0.0f, 10);
                c7 c7VarD3 = e4.z.D(mVar3, false);
                int iHashCode4 = Long.hashCode(bfVar.BV);
                i9.j jVarS4 = bfVar.S();
                w wVarD4 = j6.b.D(bfVar, wVarBB);
                bfVar.CJ();
                if (bfVar.BT) {
                    bfVar.R(dVar);
                } else {
                    bfVar.CT();
                }
                h9.j.BW(bfVar, c7VarD3, dxVar);
                h9.j.BW(bfVar, jVarS4, dxVar2);
                ss.V(iHashCode4, bfVar, dxVar3, bfVar);
                h9.j.BW(bfVar, wVarD4, dxVar4);
                h0.ct.B2((iFT >> 21) & 14, jVar5, bfVar, true, false);
            } else {
                bfVar.CD(-555357632);
                bfVar.Z(false);
            }
            if (jVar6 != null) {
                bfVar.CD(-555314387);
                w wVarBB2 = e4.q.BB(dn.B6(dn.M(m1.x.Q(sVar, "Suffix"), 24.0f, 0.0f, 2), null, 3), 2.0f, 0.0f, fQ, 0.0f, 10);
                c7 c7VarD4 = e4.z.D(mVar3, false);
                int iHashCode5 = Long.hashCode(bfVar.BV);
                i9.j jVarS5 = bfVar.S();
                w wVarD5 = j6.b.D(bfVar, wVarBB2);
                bfVar.CJ();
                if (bfVar.BT) {
                    bfVar.R(dVar);
                } else {
                    bfVar.CT();
                }
                h9.j.BW(bfVar, c7VarD4, dxVar);
                h9.j.BW(bfVar, jVarS5, dxVar2);
                ss.V(iHashCode5, bfVar, dxVar3, bfVar);
                h9.j.BW(bfVar, wVarD5, dxVar4);
                h0.ct.B2((iFT >> 24) & 14, jVar6, bfVar, true, false);
            } else {
                bfVar.CD(-554988608);
                bfVar.Z(false);
            }
            w wVarBB3 = e4.q.BB(sVar, fR, 0.0f, fQ, 0.0f, 10);
            if (jVar2 != null) {
                bfVar.CD(-554488733);
                w wVarQ3 = m1.x.Q(sVar, "Label");
                if (i39 != 32) {
                    z15 = false;
                    if ((iDB & 64) != 0 && bfVar.N(b4Var)) {
                        z15 = true;
                    }
                } else {
                    z15 = true;
                }
                w wVarTS3 = dn.B6(m1.x.P(wVarQ3, new f53.h((p69.b) g51.r.C(bfVar, z15, new cn(b4Var, (byte) 11)), (byte) 7)), null, 3).TS(wVarBB3);
                c7 c7VarD5 = e4.z.D(mVar3, false);
                int iHashCode6 = Long.hashCode(bfVar.BV);
                i9.j jVarS6 = bfVar.S();
                w wVarD6 = j6.b.D(bfVar, wVarTS3);
                bfVar.CJ();
                if (bfVar.BT) {
                    bfVar.R(dVar);
                } else {
                    bfVar.CT();
                }
                h9.j.BW(bfVar, c7VarD5, dxVar);
                h9.j.BW(bfVar, jVarS6, dxVar2);
                ss.V(iHashCode6, bfVar, dxVar3, bfVar);
                h9.j.BW(bfVar, wVarD6, dxVar4);
                h0.ct.B2((iFT >> 9) & 14, jVar2, bfVar, true, false);
            } else {
                bfVar.CD(-554091840);
                bfVar.Z(false);
            }
            w wVarB6 = dn.B6(dn.M(sVar, 24.0f, 0.0f, 2), null, 3);
            if (jVar5 != null) {
                fR = 0.0f;
            }
            if (jVar6 != null) {
                fQ = 0.0f;
            }
            w wVarBB4 = e4.q.BB(wVarB6, fR, 0.0f, fQ, 0.0f, 10);
            if (kVar != null) {
                bfVar.CD(-553721855);
                h0.ct.B3((iFT >> 9) & 112, kVar, m1.x.Q(sVar, "Hint").TS(wVarBB4), bfVar, false);
            } else {
                bfVar.CD(-553630560);
                bfVar.Z(false);
            }
            w wVarQ4 = m1.x.Q(sVar, "TextField");
            if (jVar5 == null) {
                z14 = jVar6 != null;
            }
            w wVarTS4 = CC(wVarQ4, charSequence, z14).TS(wVarBB4);
            c7 c7VarD6 = e4.z.D(mVar3, true);
            int iHashCode7 = Long.hashCode(bfVar.BV);
            i9.j jVarS7 = bfVar.S();
            w wVarD7 = j6.b.D(bfVar, wVarTS4);
            bfVar.CJ();
            if (bfVar.BT) {
                bfVar.R(dVar);
            } else {
                bfVar.CT();
            }
            h9.j.BW(bfVar, c7VarD6, dxVar);
            h9.j.BW(bfVar, jVarS7, dxVar2);
            ss.V(iHashCode7, bfVar, dxVar3, bfVar);
            h9.j.BW(bfVar, wVarD7, dxVar4);
            boolean z20 = true;
            h0.ct.B1((iFT >> 3) & 14, jVar, bfVar, true);
            if (jVar8 != null) {
                bfVar.CD(-553246997);
                w wVarB5 = e4.q.B5(dn.B6(dn.M(m1.x.Q(sVar, "Supporting"), 16.0f, 0.0f, 2), null, 3), new d3(16.0f, 4.0f, 16.0f, 0.0f));
                c7 c7VarD7 = e4.z.D(mVar3, false);
                int iHashCode8 = Long.hashCode(bfVar.BV);
                i9.j jVarS8 = bfVar.S();
                w wVarD8 = j6.b.D(bfVar, wVarB5);
                bfVar.CJ();
                if (bfVar.BT) {
                    bfVar.R(dVar);
                } else {
                    bfVar.CT();
                }
                h9.j.BW(bfVar, c7VarD7, dxVar);
                h9.j.BW(bfVar, jVarS8, dxVar2);
                ss.V(iHashCode8, bfVar, dxVar3, bfVar);
                h9.j.BW(bfVar, wVarD8, dxVar4);
                z20 = true;
                h0.ct.B2((iDB >> 15) & 14, jVar8, bfVar, true, false);
            } else {
                bfVar.CD(-552857792);
                bfVar.Z(false);
            }
            bfVar.Z(z20);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f36.gz(jVar, charSequence, jVar2, kVar, jVar3, jVar4, jVar5, jVar6, z, fzVar, (c2) b4Var, (c2) b4Var2, (c2) b4Var3, (i9.d) jVar7, jVar8, czVar, i, i24);
        }
    }

    public static final void K(boolean z, e92.bj bjVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(429152969);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.M(z) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(bjVar) ? 32 : 16;
        }
        byte b = 1;
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean z8 = ((i24 & 14) == 4) | ((i24 & 112) == 32);
            Object objBV = bfVar.BV();
            if (z8 || objBV == l.B) {
                objBV = new c19(z, bjVar, b);
                bfVar.CQ(objBV);
            }
            h9.j.H(bjVar, boolValueOf, (p69.g) objBV, bfVar);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c20(z, bjVar, i, b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0040  */
    public static final void L(g06.s sVar, Object obj, j jVar, m mVar, int i) {
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1662542953);
        int iGB = g51.d.GB(bfVar, jVar, i, g51.d.H7(bfVar, obj, i, g51.d.G5(bfVar, sVar, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            l01.bd bdVar = (l01.bd) bfVar.Q(l01.bf.B);
            g16.b2 b2VarB = g17.b.B(bfVar);
            boolean zL = bfVar.L(bdVar) | bfVar.L(sVar);
            if ((iGB & 112) != 32) {
                z = false;
                if ((iGB & 64) != 0 && bfVar.L(obj)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean z8 = z | zL;
            Object objBV = bfVar.BV();
            if (z8 || objBV == l.B) {
                l55.b bVarB = bdVar.B.B();
                p51.k kVar = new p51.k(sVar, obj);
                l55.c cVarC = bVarB.C(kVar);
                if (cVarC == null) {
                    cVarC = new g06.r(C1(b2VarB, sVar, obj));
                    bVarB.D(kVar, cVarC);
                }
                objBV = ((g06.r) cVarC).B();
                bfVar.CQ(objBV);
            }
            h9.j.C(g17.b.B.B(((g06.q) objBV).B), jVar, bfVar, (iGB >> 3) & 112);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new ff(sVar, (d48.b6) obj, (i9.d) jVar, i, (byte) 21);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0156  */
    /* JADX WARN: Code duplicated, block: B:110:0x0169  */
    /* JADX WARN: Code duplicated, block: B:117:0x0183  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:96:0x0147  */
    public static final void M(final j63.c0 c0Var, final p51.h hVar, final j63.bz bzVar, final j63.c7 c7Var, m mVar, final int i, final int i24) {
        ct ctVarB5;
        j jVar;
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        bf bfVar = (bf) mVar;
        bfVar.CG(866945256);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = ((i & 8) == 0 ? bfVar.L(c0Var) : bfVar.N(c0Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= (i & 64) == 0 ? bfVar.L(hVar) : bfVar.N(hVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            int i100 = 128;
            if ((i24 & 4) == 0) {
                if ((i & 512) == 0 ? bfVar.L(bzVar) : bfVar.N(bzVar)) {
                    i100 = 256;
                }
            }
            i39 |= i100;
        }
        if ((i & 3072) == 0) {
            int i101 = 1024;
            if ((i24 & 8) == 0) {
                if ((i & 4096) == 0 ? bfVar.L(c7Var) : bfVar.N(c7Var)) {
                    i101 = 2048;
                }
            }
            i39 |= i101;
        }
        if (bfVar.C1((i39 & 1171) != 1170, i39 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 4) != 0) {
                    j63.bz.JG.getClass();
                    bzVar = j63.bx.CF;
                    i39 &= -897;
                }
                if ((i24 & 8) != 0) {
                    c7Var = (j63.c7) g17.b.C(j63.c7.class, bfVar);
                    i39 &= -7169;
                }
                ctVarB5.F = jVar;
            }
            bfVar.C4();
            if ((i24 & 4) != 0) {
                i39 &= -897;
            }
            if ((i24 & 8) != 0) {
                i39 &= -7169;
            }
            bfVar.B0();
            bfVar.C8(-89256428, c0Var);
            int i102 = (i39 & 7168) ^ 3072;
            if (i102 <= 2048 || !bfVar.N(c7Var)) {
                z = (i39 & 3072) == 2048;
            }
            int i103 = i39 & 14;
            if (i103 != 4) {
                z8 = false;
                if ((i39 & 8) != 0 && bfVar.N(c0Var)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean z14 = z8 | z;
            Object objBV = bfVar.BV();
            bs bsVar = l.B;
            p58.f fVar = null;
            if (z14 || objBV == bsVar) {
                objBV = new d45.bb(c7Var, c0Var, fVar, (byte) 2);
                bfVar.CQ(objBV);
            }
            l01.m.G((p69.g) objBV, bfVar, 0);
            bfVar.Z(false);
            b0 b0VarD = g74.q.D(bfVar);
            if (c7Var.B.Q(b0VarD, c0Var, true)) {
                k61.h hVarBJ = k26.h.BJ(bfVar);
                String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1413d5, bfVar);
                bfVar.C8(-89245307, bfVar.BK(bfVar.BK(c0Var, b0VarD), hVar));
                if (i102 <= 2048 || !bfVar.N(c7Var)) {
                    z10 = (i39 & 3072) == 2048;
                }
                if (i103 != 4) {
                    z11 = false;
                    if ((i39 & 8) != 0 && bfVar.N(c0Var)) {
                        z11 = true;
                    }
                } else {
                    z11 = true;
                }
                boolean z15 = z10 | z11;
                if ((i39 & 112) != 32) {
                    z12 = false;
                    if ((i39 & 64) != 0 && bfVar.N(hVar)) {
                        z12 = true;
                    }
                } else {
                    z12 = true;
                }
                boolean zN = z15 | z12 | bfVar.N(b0VarD);
                if (((i39 & 896) ^ 384) <= 256 || !bfVar.N(bzVar)) {
                    z13 = (i39 & 384) == 256;
                }
                boolean zL = bfVar.L(strS) | bfVar.L(hVarBJ) | z13 | zN;
                Object objBV2 = bfVar.BV();
                if (zL || objBV2 == bsVar) {
                    objBV2 = new m4((Object) c7Var, (Object) c0Var, (Object) hVar, (Object) b0VarD, (Object) bzVar, hVarBJ, strS, (byte) 15);
                    bfVar.CQ(objBV2);
                }
                l01.m.G((p69.g) objBV2, bfVar, 0);
                bfVar.Z(false);
            } else {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new j() { // from class: j64.b
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        b2 b2Var = b2.B;
                        int i104 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i104 | 1);
                                h.M(c0Var, hVar, bzVar, c7Var, (m) obj, iC2, i24);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i104 | 1);
                                h.M(c0Var, hVar, bzVar, c7Var, (m) obj, iC3, i24);
                                break;
                        }
                        return b2Var;
                    }
                };
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new j() { // from class: j64.b
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    b2 b2Var = b2.B;
                    int i104 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i104 | 1);
                            h.M(c0Var, hVar, bzVar, c7Var, (m) obj, iC2, i24);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i104 | 1);
                            h.M(c0Var, hVar, bzVar, c7Var, (m) obj, iC3, i24);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final k2.g N(float f, float f22, float f59, float f83, float f100, float f101) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f100)) << 32) | (((long) Float.floatToRawIntBits(f101)) & 4294967295L);
        return new k2.g(f, f22, f59, f83, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits);
    }

    public static final k2.g P(k2.f fVar, long j, long j30, long j60, long j68) {
        return new k2.g(fVar.B, fVar.C, fVar.D, fVar.F, j, j30, j60, j68);
    }

    public static final k2.g R(float f, float f22, float f59, float f83, long j) {
        return N(f, f22, f59, f83, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    public static final k2.g S(k2.f fVar, long j) {
        return N(fVar.B, fVar.C, fVar.D, fVar.F, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    public static final void T(j jVar, h31.j jVar2, p69.g gVar, p69.g gVar2, p69.g gVar3, p69.b bVar, w wVar, w wVar2, String str, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1523673111);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(jVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(jVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(gVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(gVar2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.N(gVar3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i24 |= bfVar.N(bVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i24 |= bfVar.L(wVar) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i24 |= bfVar.L(wVar2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i24 |= bfVar.L(str) ? 67108864 : 33554432;
        }
        if (bfVar.C1((38347923 & i24) != 38347922, i24 & 1)) {
            Object objBV = bfVar.BV();
            if (objBV == l.B) {
                objBV = new f53.j((byte) 26);
                bfVar.CQ(objBV);
            }
            t.F(jVar2, (p69.b) objBV, gVar, gVar2, gVar3, null, k.G(1368314932, new f39.b3(jVar, (Object) wVar, wVar2, str, (Object) bVar, (byte) 6), bfVar), bfVar, (i24 & 57344) | ((i24 >> 3) & 14) | 1572912 | (i24 & 896) | (i24 & 7168));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new rg(jVar, jVar2, gVar, gVar2, gVar3, bVar, wVar, wVar2, str, i);
        }
    }

    public static final void V(final wd wdVar, final e92.bj bjVar, final boolean z, final boolean z8, final w wVar, final w wVar2, m mVar, final int i) {
        ct ctVarB5;
        j jVar;
        String strQ;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1111273231);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(wdVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(bjVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.M(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.M(z8) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.L(wVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i24 |= bfVar.L(wVar2) ? 131072 : 65536;
        }
        if (bfVar.C1((74899 & i24) != 74898, i24 & 1)) {
            boolean z10 = false;
            byte b = 1;
            if (wdVar != null && wdVar.B()) {
                z10 = true;
            }
            int i39 = i24 & 112;
            K(!z10, bjVar, bfVar, i39);
            if (wdVar == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b44 = 0;
                jVar = new j() { // from class: f93.g
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b56 = b44;
                        b2 b2Var = b2.B;
                        int i100 = i;
                        switch (b56) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i100 | 1);
                                h.V(wdVar, bjVar, z, z8, wVar, wVar2, (m) obj, iC2);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i100 | 1);
                                h.V(wdVar, bjVar, z, z8, wVar, wVar2, (m) obj, iC3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC4 = h9.j.C2(i100 | 1);
                                h.V(wdVar, bjVar, z, z8, wVar, wVar2, (m) obj, iC4);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                if (z8) {
                    strQ = d37.b5.Q(bfVar, 1513294111, R.string._0_resource_name_obfuscated_res_0x7f14149a, bfVar, false);
                } else {
                    bfVar.CD(-332472532);
                    bfVar.Z(false);
                    strQ = null;
                }
                if (z10) {
                    bfVar.CD(-332177039);
                    bfVar.Z(false);
                    j jVarC = wdVar.C();
                    h31.j jVarC2 = bjVar.C(cl.CJ);
                    if (z) {
                        jVarC2 = null;
                    }
                    boolean z11 = i39 == 32;
                    Object objBV = bfVar.BV();
                    bs bsVar = l.B;
                    if (z11 || objBV == bsVar) {
                        objBV = new ch(bjVar, (byte) 26);
                        bfVar.CQ(objBV);
                    }
                    p69.g gVar = (p69.g) ((p70.m) objBV);
                    boolean z12 = i39 == 32;
                    Object objBV2 = bfVar.BV();
                    if (z12 || objBV2 == bsVar) {
                        objBV2 = new ch(bjVar, (byte) 27);
                        bfVar.CQ(objBV2);
                    }
                    p69.g gVar2 = (p69.g) ((p70.m) objBV2);
                    boolean z13 = i39 == 32;
                    Object objBV3 = bfVar.BV();
                    if (z13 || objBV3 == bsVar) {
                        objBV3 = new ch(bjVar, (byte) 28);
                        bfVar.CQ(objBV3);
                    }
                    p69.g gVar3 = (p69.g) ((p70.m) objBV3);
                    boolean z14 = i39 == 32;
                    Object objBV4 = bfVar.BV();
                    if (z14 || objBV4 == bsVar) {
                        objBV4 = new d(bjVar, (byte) 1);
                        bfVar.CQ(objBV4);
                    }
                    T(jVarC, jVarC2, gVar, gVar2, gVar3, (p69.b) ((p70.m) objBV4), wVar, wVar2, strQ, bfVar, (i24 << 6) & 33030144);
                } else {
                    bfVar.CD(-332434587);
                    bm.T(wdVar.C(), wVar, false, false, k.G(-2145549634, new qb(wVar2, strQ, b), bfVar), bfVar, ((i24 >> 9) & 112) | 24576, 12);
                    bfVar.Z(false);
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    }
                    final byte b56 = 1;
                    jVar = new j() { // from class: f93.g
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b510 = b56;
                            b2 b2Var = b2.B;
                            int i100 = i;
                            switch (b510) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i100 | 1);
                                    h.V(wdVar, bjVar, z, z8, wVar, wVar2, (m) obj, iC2);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iC3 = h9.j.C2(i100 | 1);
                                    h.V(wdVar, bjVar, z, z8, wVar, wVar2, (m) obj, iC3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC4 = h9.j.C2(i100 | 1);
                                    h.V(wdVar, bjVar, z, z8, wVar, wVar2, (m) obj, iC4);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b78 = 2;
            jVar = new j() { // from class: f93.g
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b510 = b78;
                    b2 b2Var = b2.B;
                    int i100 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i100 | 1);
                            h.V(wdVar, bjVar, z, z8, wVar, wVar2, (m) obj, iC2);
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i100 | 1);
                            h.V(wdVar, bjVar, z, z8, wVar, wVar2, (m) obj, iC3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC4 = h9.j.C2(i100 | 1);
                            h.V(wdVar, bjVar, z, z8, wVar, wVar2, (m) obj, iC4);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void W(i9.d dVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1741633729);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(dVar) ? 4 : 2) | i;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            i3.b.T(k.G(784186553, new bl(dVar, (byte) 9), bfVar), bfVar, 6);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d2.f1(dVar, i, (byte) 17);
        }
    }

    public static final i2.c X(i2.c cVar) {
        if (!(cVar instanceof i2.c)) {
            cVar = null;
        }
        if (cVar != null) {
            return cVar;
        }
        throw h0.ct.X("Inconsistent composition");
    }

    public static final q14.w Z() {
        kotlinx.serialization.modules.b bVar = new kotlinx.serialization.modules.b();
        c79.bs.CZ.getClass();
        c79.bf.C.B1(bVar);
        c89.b6.D1.getClass();
        c89.b5.C.B1(bVar);
        c89.b9.D2.getClass();
        c89.b8.C.B1(bVar);
        d00.bx.D8.getClass();
        d00.bw.D.B1(bVar);
        d22.n.DB.getClass();
        d22.j.C.B1(bVar);
        d22.b1.DC.getClass();
        d22.s.C.B1(bVar);
        c84.cq.D0.getClass();
        cp.C.B1(bVar);
        c91.bp.D4.getClass();
        c91.bn.C.B1(bVar);
        df.D3.getClass();
        dd.C.B1(bVar);
        d12.c1.D9.getClass();
        d12.bq.C.B1(bVar);
        c91.c1.D5.getClass();
        c91.c0.C.B1(bVar);
        c4.D6.getClass();
        c91.c3.C.B1(bVar);
        return h47.d.BJ(bVar.B());
    }
}
