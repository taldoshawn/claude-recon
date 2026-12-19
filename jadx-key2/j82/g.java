package j82;

import android.view.View;
import c70.sv;
import com.anthropic.claude.api.errors.ResponseJsonParseException;
import com.anthropic.claude.chat.navigation.Chat;
import com.anthropic.claude.code.remote.navigation.CodeRoutineDetails;
import com.anthropic.router.model.Destination;
import d37.hg;
import d54.ss;
import d54.vb;
import d55.h2;
import d55.hz;
import d55.l7;
import d55.m6;
import d71.kg;
import d71.mb;
import d71.n5;
import d72.gd;
import d72.kx;
import d72.l0;
import d72.m1;
import d72.q9;
import d72.rd;
import d89.ln;
import d98.b50;
import d98.bn1;
import e89.sm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import m90.kb;
import m90.l2;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    public static volatile i9.d B;
    public static volatile i9.d C;

    public static final void B(d60.g gVar, p69.b bVar, p69.b bVar2, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1322685738);
        if (g51.d.JC(bfVar, g51.d.C5(bfVar, wVar, i, 8, g51.d.GB(bfVar, bVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, gVar, i, i)))))) {
            j93.d8.B(false, null, i9.k.G(1539616904, new d60.b(gVar, bVar, bVar2, (byte) 1), bfVar), bfVar, 384, 3);
            wVar = j6.s.CF;
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.bg((Object) gVar, (Object) bVar, (Object) bVar2, (Object) wVar, i, (byte) 15);
        }
    }

    public static final boolean B0(fh fhVar) {
        return fhVar.B4() == d6.CG || fhVar.B4() == d6.CH || fhVar.BF();
    }

    public static final int B1(fh fhVar, p69.g gVar) {
        if (fhVar == null) {
            return 3;
        }
        return gVar == null ? 2 : 1;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0057  */
    /* JADX WARN: Code duplicated, block: B:11:0x0059  */
    /* JADX WARN: Code duplicated, block: B:14:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:18:0x0068  */
    /* JADX WARN: Code duplicated, block: B:21:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:50:0x0115  */
    /* JADX WARN: Code duplicated, block: B:52:0x011a  */
    /* JADX WARN: Code duplicated, block: B:54:0x012a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[LOOP:0: B:42:0x00f0->B:58:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00aa -> B:22:0x00ad). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object B2(c79.dd r10, java.lang.String r11, c79.c2 r12, c79.c7 r13, java.lang.String r14, java.lang.String r15, c79.bd r16, java.lang.String r17, boolean r18, boolean r19, c79.c4 r20, boolean r21, boolean r22, boolean r23, boolean r24, c79.dh r25) {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j82.g.B2(c79.dd, java.lang.String, c79.c2, c79.c7, java.lang.String, java.lang.String, c79.bd, java.lang.String, boolean, boolean, c79.c4, boolean, boolean, boolean, boolean, c79.dh):java.lang.Object");
    }

    public static Object B3(c79.dd ddVar, String str, c79.c2 c2Var, c79.c7 c7Var, String str2, String str3, String str4, boolean z, c79.c4 c4Var, boolean z8, boolean z10, boolean z11, p58.f fVar, int i) {
        if ((i & 2) != 0) {
            c2Var = null;
        }
        if ((i & 4) != 0) {
            c7Var = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        c79.bd bdVar = (i & 32) == 0 ? c79.bd.CF : null;
        if ((i & 64) != 0) {
            str4 = null;
        }
        if ((i & 128) != 0) {
            z = false;
        }
        boolean z12 = (i & 256) == 0;
        if ((i & 512) != 0) {
            c4Var = null;
        }
        boolean z13 = (i & 1024) == 0;
        if ((i & 2048) != 0) {
            z8 = false;
        }
        if ((i & 4096) != 0) {
            z10 = false;
        }
        if ((i & 8192) != 0) {
            z11 = false;
        }
        return B2(ddVar, str, c2Var, c7Var, str2, str3, bdVar, str4, z, z12, c4Var, z13, z8, z10, z11, new c79.dh(fVar));
    }

    public static d27.z B4(d27.d dVar) {
        if (d27.n.Q(dVar)) {
            return d27.z.CG;
        }
        return d27.n.J(dVar) ? d27.z.CF : d27.z.CH;
    }

    public static d27.z B5(Throwable th) {
        return B4(new d27.c(th));
    }

    public static void B6(b45.c cVar, int i, b08.p pVar) {
        long jH = cVar.H(i);
        ArrayList arrayListG = cVar.G(jH);
        if (arrayListG.isEmpty()) {
            return;
        }
        if (i == cVar.L() - 1) {
            sm.H();
            return;
        }
        long jH2 = cVar.H(i + 1) - cVar.H(i);
        if (jH2 > 0) {
            pVar.accept(new b45.b(jH, jH2, arrayListG));
        }
    }

    public static final String B7(d68.d6 d6Var, boolean z, int i) {
        if (p70.q.H(d6Var, d68.d2.CH)) {
            return "null";
        }
        if (d6Var instanceof d68.d0) {
            return String.valueOf(((d68.d0) d6Var).B);
        }
        if (d6Var instanceof d68.d3) {
            return ((d68.d3) d6Var).B;
        }
        if (d6Var instanceof d68.d5) {
            return B9(((d68.d5) d6Var).B);
        }
        if (d6Var instanceof d68.d1) {
            List list = ((d68.d1) d6Var).B;
            ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(B7((d68.d6) it.next(), z, i + 1));
            }
            return B8(z, i, arrayList, "[", "]");
        }
        if (!(d6Var instanceof d68.d4)) {
            o80.k.X();
            return null;
        }
        List<d68.cz> list2 = ((d68.d4) d6Var).B;
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(list2, 10));
        for (d68.cz czVar : list2) {
            String strB9 = B9(czVar.B);
            String str = z ? ": " : ":";
            arrayList2.add(strB9 + str + B7(czVar.C, z, i + 1));
        }
        return B8(z, i, arrayList2, "{", "}");
    }

    public static final String B8(boolean z, int i, ArrayList arrayList, String str, String str2) {
        if (arrayList.isEmpty()) {
            return str.concat(str2);
        }
        if (!z) {
            return p52.b2.C9(arrayList, ",", str, str2, null, 56);
        }
        String strC0 = p79.b5.C0("  ", i);
        return p52.b2.C9(arrayList, ",\n", str.concat("\n"), ss.N("\n", strC0, str2), new hz(strC0, (byte) 7), 24);
    }

    public static final String B9(String str) {
        Character chCR;
        Character chCR2;
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            boolean z = true;
            if ((!Character.isHighSurrogate(cCharAt) || ((chCR2 = p79.x.CR(str, i + 1)) != null && Character.isLowSurrogate(chCR2.charValue()))) && (!Character.isLowSurrogate(cCharAt) || ((chCR = p79.x.CR(str, i - 1)) != null && Character.isHighSurrogate(chCR.charValue())))) {
                z = false;
            }
            if (cCharAt == '\"') {
                sb.append("\\\"");
            } else if (cCharAt == '\\') {
                sb.append("\\\\");
            } else if (cCharAt == '\b') {
                sb.append("\\b");
            } else if (cCharAt == '\f') {
                sb.append("\\f");
            } else if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\t') {
                sb.append("\\t");
            } else if (cCharAt < ' ' || z) {
                sb.append("\\u");
                l2.J(16);
                String string = Integer.toString(cCharAt, 16);
                string.getClass();
                sb.append(p79.x.DB(string, 4, '0'));
            } else {
                sb.append(cCharAt);
            }
        }
        sb.append('\"');
        return sb.toString();
    }

    public static Object BB(b87.b bVar, String str, p58.f fVar) {
        return j69.l.W(bVar, str, fVar);
    }

    public static final p69.b BC(h9.m mVar) {
        ln lnVar = (ln) g17.b.C(ln.class, mVar);
        h9.bf bfVar = (h9.bf) mVar;
        g74.b1 b1Var = (g74.b1) bfVar.Q(g74.p.B);
        d89.fm fmVarBJ = d54.b7.BJ(bfVar);
        return (p69.b) g51.r.C(bfVar, bfVar.L(fmVarBJ) | bfVar.N(lnVar) | bfVar.L(b1Var), new vb(fmVarBJ, lnVar, b1Var, (byte) 26));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0048  */
    public static final boolean BD(fh fhVar, h9.m mVar) {
        boolean z;
        if (fhVar.B4().ordinal() != 2) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(-1706394216);
            bfVar.Z(false);
            return false;
        }
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CD(-1706800218);
        boolean zB = ((z9.w) f81.b9.W(((z9.b4) bfVar2.Q(b00.b1.B)).getLifecycle(), bfVar2).getValue()).B(z9.w.CK);
        boolean zBZ = k67.fq.BZ(2000L, bfVar2, 6);
        if (zB) {
            z = zBZ ? false : true;
        }
        bfVar2.Z(false);
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0048  */
    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:8:0x0031  */
    public static final p69.b BF(k58.bb bbVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        boolean z10;
        d37.n nVar = (d37.n) g17.b.C(d37.n.class, mVar);
        bn1 bn1Var = (bn1) g17.b.C(bn1.class, mVar);
        e59.h hVar = (e59.h) g17.b.C(e59.h.class, mVar);
        p69.b bVarBC = BC(mVar);
        if (((i & 14) ^ 6) <= 4 || !((h9.bf) mVar).L(bbVar)) {
            z = (i & 6) == 4;
        }
        if (((i & 896) ^ 384) <= 256 || !((h9.bf) mVar).N(bn1Var)) {
            z8 = (i & 384) == 256;
        }
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(bVarBC) | bfVar.N(hVar) | z8 | z;
        if (((i & 112) ^ 48) <= 32 || !bfVar.N(nVar)) {
            z10 = (i & 48) == 32;
        }
        return (p69.b) g51.r.C(bfVar, zL | z10, new c68.b2(bbVar, bn1Var, hVar, bVarBC, nVar, (byte) 14));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    public static final p69.g BG(k58.bb bbVar, h9.m mVar, int i) {
        boolean z;
        int i24 = i & 14;
        p69.b bVarBF = BF(bbVar, mVar, i24);
        if ((i24 ^ 6) <= 4 || !((h9.bf) mVar).L(bbVar)) {
            z = (i & 6) == 4;
        }
        h9.bf bfVar = (h9.bf) mVar;
        return (p69.g) g51.r.C(bfVar, bfVar.L(bVarBF) | z, new h2(bbVar, bVarBF, (byte) 3));
    }

    public static final String BH(k58.bb bbVar, h9.m mVar, int i) {
        String str;
        b50 b50Var;
        l04.bb bbVar2;
        d37.n nVar = (d37.n) g17.b.C(d37.n.class, mVar);
        bn1 bn1Var = (bn1) g17.b.C(bn1.class, mVar);
        k58.cm cmVarK = k58.b5.K(bbVar, (l04.c7) g17.b.C(l04.c7.class, mVar), mVar, i & 14);
        Destination destination = null;
        if (cmVarK != null && (bbVar2 = cmVarK.B) != null) {
            destination = bbVar2.C;
        }
        Chat chat = destination instanceof Chat ? (Chat) destination : null;
        String strC = null;
        if (chat != null && (b50Var = chat.B) != null) {
            strC = b50Var.C();
        }
        k32.bp bpVar = strC != null ? new k32.bp(strC) : null;
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(strC != null ? new k32.bp(strC) : null);
        boolean z = true;
        if ((((i & 896) ^ 384) <= 256 || !bfVar.N(bn1Var)) && (i & 384) != 256) {
            z = false;
        }
        h9.c6 c6VarBN = h9.j.BN(null, bpVar, (p69.j) g51.r.C(bfVar, z | zL, new hg(strC, bn1Var, (byte) 6)), bfVar, 6);
        CodeRoutineDetails codeRoutineDetails = destination instanceof CodeRoutineDetails ? (CodeRoutineDetails) destination : null;
        if (codeRoutineDetails != null) {
            str = codeRoutineDetails.B;
        } else {
            k32.fq fqVar = (k32.fq) c6VarBN.getValue();
            str = null;
            if (fqVar != null) {
                str = fqVar.B;
            }
        }
        if (str != null) {
            k32.fq fqVar2 = new k32.fq(str);
            g21.k kVar = nVar.B;
            d37.k.C.getClass();
            if (!g21.p.C(kVar, d37.k.D4())) {
                fqVar2 = null;
            }
            if (fqVar2 != null) {
                return fqVar2.B;
            }
        }
        return null;
    }

    public static g51.n BJ() {
        return g51.p.B(c78.fs.class);
    }

    public static q09.d BK() {
        return g51.p.C(c91.bv.class);
    }

    public static g51.n BL() {
        return g51.p.B(c84.bg.class);
    }

    public static g51.n BM() {
        return g51.p.B(c98.s.class);
    }

    public static g51.n BN() {
        return g51.p.B(d04.h.class);
    }

    public static g51.n BP() {
        return g51.p.B(d10.bd.class);
    }

    public static g51.n BQ() {
        return g51.p.B(d18.d.class);
    }

    public static g51.n BR() {
        return g51.p.B(d21.bh.class);
    }

    public static g51.n BS() {
        return g51.p.B(d33.l.class);
    }

    public static g51.n BT() {
        return g51.p.B(d36.t.class);
    }

    public static void BV(b45.c cVar, b45.h hVar, b08.p pVar) {
        long j = hVar.B;
        int iF = 0;
        if (j != -9223372036854775807L) {
            iF = cVar.F(j);
            if (iF == -1) {
                iF = cVar.L();
            }
            if (iF > 0 && cVar.H(iF - 1) == j) {
                iF--;
            }
        }
        boolean z = false;
        if (j != -9223372036854775807L && iF < cVar.L()) {
            ArrayList arrayListG = cVar.G(j);
            long jH = cVar.H(iF);
            if (!arrayListG.isEmpty()) {
                long j30 = hVar.B;
                if (j30 < jH) {
                    pVar.accept(new b45.b(j30, jH - j30, arrayListG));
                    z = true;
                }
            }
        }
        for (int i = iF; i < cVar.L(); i++) {
            B6(cVar, i, pVar);
        }
        if (hVar.C) {
            if (z) {
                iF--;
            }
            for (int i24 = 0; i24 < iF; i24++) {
                B6(cVar, i24, pVar);
            }
            if (z) {
                pVar.accept(new b45.b(cVar.H(iF), j - cVar.H(iF), cVar.G(j)));
            }
        }
    }

    public static final void BW(c68.b1 b1Var, String str, String str2) {
        String strC = g39.t.C(str2);
        if (strC == null) {
            strC = "";
        }
        String strC2 = g39.t.C(str);
        Set set = g39.r.CG;
        c68.m.H(b1Var, new sv(strC, strC2, "bogosort", null, null, null, "project_group_summary", 0, 0, null, 4024));
    }

    /* JADX WARN: Code duplicated, block: B:156:0x020f  */
    public static final void C(final d72.dn dnVar, final p69.b bVar, final p69.g gVar, final p69.g gVar2, final rd rdVar, final List list, final p69.b bVar2, final j6.w wVar, final p69.j jVar, final p69.g gVar3, final p69.g gVar4, final q9 q9Var, final p69.b bVar3, final p51.k kVar, final int i, final p69.g gVar5, final gd gdVar, final p69.g gVar6, final l0 l0Var, final p69.g gVar7, final d44.w wVar2, final h74.c cVar, final p69.g gVar8, final p69.j jVar2, final p69.g gVar9, final p69.g gVar10, final p69.g gVar11, final p69.g gVar12, final p69.g gVar13, final p69.g gVar14, final boolean z, final p69.g gVar15, h9.m mVar, final int i24, final int i39, final int i100, final int i101) {
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1756813580);
        int iH3 = g51.d.H3(bfVar, gVar3, i24, 0, g51.d.H0(bfVar, jVar, i24, 0, g51.d.F4(bfVar, wVar, i24, 0, g51.d.GQ(bfVar, bVar2, i24, g51.d.HM(bfVar, list, i24, g51.d.CB(bfVar, rdVar, i24, g51.d.GF(bfVar, gVar2, i24, g51.d.GB(bfVar, gVar, i24, g51.d.G7(bfVar, bVar, i24, g51.d.F(bfVar, dnVar, i24, i24))))))))));
        int i102 = i39;
        if ((i39 & 6) == 0) {
            i102 = i39 | (bfVar.N(gVar4) ? 4 : 2);
        }
        if ((i39 & 48) == 0) {
            i102 |= (i39 & 64) == 0 ? bfVar.L(q9Var) : bfVar.N(q9Var) ? 32 : 16;
        }
        if ((i39 & 384) == 0) {
            i102 |= bfVar.N(bVar3) ? 256 : 128;
        }
        if ((i39 & 3072) == 0) {
            i102 |= bfVar.L(kVar) ? 2048 : 1024;
        }
        if ((i39 & 24576) == 0) {
            i102 |= bfVar.J(i != 0 ? d2.fn.X(i) : -1) ? 16384 : 8192;
        }
        if ((i39 & 196608) == 0) {
            i102 |= bfVar.N(gVar5) ? 131072 : 65536;
        }
        if ((i39 & 1572864) == 0) {
            i102 |= bfVar.J(gdVar != null ? gdVar.ordinal() : -1) ? 1048576 : 524288;
        }
        if ((i39 & 12582912) == 0) {
            i102 |= bfVar.N(gVar6) ? 8388608 : 4194304;
        }
        if ((i39 & 100663296) == 0) {
            i102 |= bfVar.L(l0Var) ? 67108864 : 33554432;
        }
        if ((i39 & 805306368) == 0) {
            i102 |= bfVar.N(gVar7) ? 536870912 : 268435456;
        }
        int i103 = i100;
        if ((i100 & 6) == 0) {
            i103 = i100 | ((i100 & 8) == 0 ? bfVar.L(wVar2) : bfVar.N(wVar2) ? 4 : 2);
        }
        if ((i100 & 48) == 0) {
            i103 |= bfVar.L(cVar) ? 32 : 16;
        }
        if ((i100 & 384) == 0) {
            i103 |= bfVar.N(gVar8) ? 256 : 128;
        }
        if ((i100 & 3072) == 0) {
            i103 |= bfVar.N(jVar2) ? 2048 : 1024;
        }
        if ((i100 & 24576) == 0) {
            i103 |= bfVar.N(gVar9) ? 16384 : 8192;
        }
        if ((i100 & 196608) == 0) {
            i103 |= bfVar.N(gVar10) ? 131072 : 65536;
        }
        if ((i100 & 1572864) == 0) {
            i103 |= bfVar.N(gVar11) ? 1048576 : 524288;
        }
        if ((i100 & 12582912) == 0) {
            i103 |= bfVar.N(gVar12) ? 8388608 : 4194304;
        }
        if ((i100 & 100663296) == 0) {
            i103 |= bfVar.N(gVar13) ? 67108864 : 33554432;
        }
        if ((i100 & 805306368) == 0) {
            i103 |= bfVar.N(gVar14) ? 536870912 : 268435456;
        }
        int i104 = i101;
        if ((i101 & 6) == 0) {
            i104 = i101 | (bfVar.M(z) ? 4 : 2);
        }
        if ((i101 & 48) == 0) {
            i104 |= bfVar.N(gVar15) ? 32 : 16;
        }
        if ((iH3 & 306783379) == 306783378 && (i102 & 306783379) == 306783378 && (i103 & 306783379) == 306783378) {
            z8 = (i104 & 19) != 18;
        }
        if (bfVar.C1(z8, iH3 & 1)) {
            String str = dnVar.C().JZ;
            List list2 = (List) dnVar.H.getValue();
            d72.ct ctVar = (d72.ct) dnVar.L.getValue();
            e7.b9 b9Var = dnVar.C;
            Class cls = null;
            int i105 = 0;
            p77.b bVar4 = (p70.m) g51.r.C(bfVar, g51.r.D(iH3, 4), new mb(1, dnVar, cls, "", "17285826e42b", i105, (byte) 14));
            p77.b bVar5 = (p70.m) g51.r.C(bfVar, g51.r.D(iH3, 4), new kg(2, dnVar, cls, "", "4c6c4e8a6091", i105, (byte) 6));
            boolean zBooleanValue = ((Boolean) dnVar.S.getValue()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) dnVar.T.getValue()).booleanValue();
            int i106 = 0;
            p77.b bVar6 = (p70.m) g51.r.C(bfVar, g51.r.D(iH3, 4), new n5(i106, dnVar, cls, "", "93cd8a4cff69", i105, (byte) 7));
            p77.b bVar7 = (p70.m) g51.r.C(bfVar, g51.r.D(iH3, 4), new n5(i106, dnVar, cls, "", "7716b0219bf3", i105, (byte) 8));
            p77.b bVar8 = (p70.m) g51.r.C(bfVar, g51.r.D(iH3, 4), new n5(i106, dnVar, cls, "", "cce4548f968f", i105, (byte) 9));
            m1 m1Var = (m1) dnVar.G.getValue();
            p69.g gVar16 = (p69.g) ((p70.m) g51.r.C(bfVar, g51.r.D(iH3, 4), new mb(1, dnVar, cls, "", "c610ab808bb7", i105, (byte) 13)));
            int i107 = iH3 << 12;
            int i108 = ((iH3 << 9) & 57344) | (i107 & 3670016) | (i107 & 29360128);
            int i109 = iH3 << 3;
            int i110 = ((iH3 >> 15) & 112) | (i109 & 3670016) | (i109 & 234881024) | (i109 & 1879048192);
            int i111 = i102 >> 6;
            int i112 = i102 << 12;
            int i113 = ((iH3 >> 27) & 14) | ((iH3 >> 9) & 112) | (i111 & 896) | (i111 & 7168) | (i112 & 57344) | (i112 & 458752) | (i112 & 3670016) | (i112 & 29360128);
            int i114 = i102 << 6;
            int i115 = i103 << 6;
            int i116 = i104 << 6;
            G(str, list2, ctVar, b9Var, bVar, (p69.g) bVar4, gVar, gVar2, (p69.j) bVar5, zBooleanValue, zBooleanValue2, bVar2, (p69.b) bVar6, (p69.b) bVar7, (p69.b) bVar8, m1Var, list, gVar16, wVar, jVar, gVar3, rdVar, i, gVar5, gVar4, q9Var, bVar3, kVar, gdVar, gVar6, l0Var, gVar7, wVar2, cVar, gVar8, jVar2, gVar9, gVar10, gVar11, gVar12, gVar13, gVar14, z, gVar15, bfVar, i108, i110, i113 | (i114 & 234881024) | (i114 & 1879048192), ((i102 >> 24) & 126) | (i115 & 896) | (i115 & 7168) | (i115 & 57344) | (i115 & 458752) | (i115 & 3670016) | (i115 & 29360128) | (i115 & 234881024) | (i115 & 1879048192), ((i103 >> 24) & 126) | (i116 & 896) | (i116 & 7168));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: d72.d6
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i24 | 1);
                    int iC3 = h9.j.C2(i39);
                    int iC4 = h9.j.C2(i100);
                    int iC5 = h9.j.C2(i101);
                    j82.g.C(dnVar, bVar, gVar, gVar2, rdVar, list, bVar2, wVar, jVar, gVar3, gVar4, q9Var, bVar3, kVar, i, gVar5, gdVar, gVar6, l0Var, gVar7, wVar2, cVar, gVar8, jVar2, gVar9, gVar10, gVar11, gVar12, gVar13, gVar14, z, gVar15, (h9.m) obj, iC2, iC3, iC4, iC5);
                    return p51.b2.B;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008b  */
    public static final void D(final int i, final boolean z, final boolean z8, final p69.g gVar, final j6.w wVar, final int i24, h9.m mVar, final int i39, final int i100) {
        h9.ct ctVarB5;
        p69.j jVar;
        boolean z10;
        n4.l lVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2062890993);
        int i101 = i39;
        if ((i39 & 6) == 0) {
            i101 = (bfVar.J(d2.fn.X(i)) ? 4 : 2) | i39;
        }
        int iD3 = g51.d.D3(bfVar, i24, i39, i100, g51.d.CN(bfVar, wVar, i39, i100, g51.d.GF(bfVar, gVar, i39, g51.d.BC(bfVar, z8, i39, g51.d.W(bfVar, z, i39, i101)))));
        if (g51.d.J5(bfVar, iD3)) {
            int i102 = i100 & 16;
            j6.w wVarC = j6.s.CF;
            if (i102 != 0) {
                wVar = wVarC;
            }
            if ((i100 & 32) != 0) {
                i24 = Integer.MAX_VALUE;
            }
            if (i == 1) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: d64.fb
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i103 = i39;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i103 | 1);
                                j82.g.D(i, z, z8, gVar, wVar, i24, (h9.m) obj, iC2, i100);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i103 | 1);
                                j82.g.D(i, z, z8, gVar, wVar, i24, (h9.m) obj, iC3, i100);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                boolean z11 = i == 4;
                int i103 = R.string._0_resource_name_obfuscated_res_0x7f1400ed;
                if (z) {
                    i103 = R.string._0_resource_name_obfuscated_res_0x7f1400de;
                }
                String strS = g35.f.S(i103, bfVar);
                if (i != 3) {
                    z10 = i == 4;
                }
                if (z11) {
                    bfVar.CD(1836666307);
                    lVar = new n4.l(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1400ee, bfVar));
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1102167470);
                    bfVar.Z(false);
                    lVar = null;
                }
                boolean z12 = false;
                if (z8 && !z11) {
                    z12 = true;
                }
                float f = h13.q.B;
                j93.b3 b3Var = j93.b4.B;
                h13.n nVarB = h13.q.B(0L, 0L, 0L, 0L, 0L, j93.b4.B(bfVar).B.BQ(), bfVar, 31);
                float f22 = k47.b1.B;
                e4.d3 d3Var = new e4.d3(13.0f, z11 ? 12.0f : 0.0f, 8.0f, z11 ? 4.0f : 0.0f);
                j6.w wVarH = e4.dn.H(wVar, 1.0f);
                if (z11) {
                    bfVar.CD(1836699071);
                    wVarC = n1.x.C(wVarC, false, (p69.g) g51.r.C(bfVar, false, new m6((byte) 18)));
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1836700759);
                    bfVar.Z(false);
                }
                h13.j.F(null, strS, z10, gVar, wVarH.TS(wVarC), null, lVar, z12, false, null, nVarB, null, d3Var, 48.0f, null, null, 0L, 0.0f, null, i24, 0L, 0.0f, null, 0, true, bfVar, (iD3 & 7168) | 6, (iD3 << 12) & 1879048192, 24576, 16239392);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: d64.fb
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i104 = i39;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i104 | 1);
                            j82.g.D(i, z, z8, gVar, wVar, i24, (h9.m) obj, iC2, i100);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i104 | 1);
                            j82.g.D(i, z, z8, gVar, wVar, i24, (h9.m) obj, iC3, i100);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void F(d60.g gVar, String str, p69.b bVar, p69.b bVar2, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(219542098);
        byte b = 0;
        int iCN = g51.d.CN(bfVar, wVar, i, 0, g51.d.GF(bfVar, bVar2, i, g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, str, i, g51.d.H4(bfVar, gVar, i, i)))));
        if (g51.d.J8(bfVar, iCN)) {
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = e8.l.K(bfVar);
            }
            f1.d dVar = (f1.d) objBV;
            h9.c6 c6VarBS = h9.j.BS(gVar, bfVar);
            h9.j.L(bfVar, dVar, (p69.j) g51.r.C(bfVar, bfVar.L(c6VarBS) | bfVar.N(dVar), new d60.c(c6VarBS, dVar)));
            i9.d dVar2 = l60.d.B;
            if (dVar2 == null) {
                dVar2 = new i9.d(238534679, new c77.f((byte) 18), false);
                l60.d.B = dVar2;
            }
            i9.d dVarG = i9.k.G(-1418471562, new d52.b6(str, (byte) 2), bfVar);
            boolean zEquals = gVar.equals(d60.f.CH);
            int i24 = R.string._0_resource_name_obfuscated_res_0x7f14008f;
            if (!zEquals) {
                if (!(gVar instanceof d60.d)) {
                    o80.k.X();
                    return;
                }
                boolean z = ((d60.d) gVar).B;
                i24 = R.string._0_resource_name_obfuscated_res_0x7f14008d;
                if (z) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f14008e;
                }
            }
            g94.p.C(dVar2, dVarG, wVar, g35.f.S(i24, bfVar), n1.x.C(f1.f.C(j6.s.CF, dVar), false, (p69.g) g51.r.C(bfVar, false, new m6((byte) 6))), null, i9.k.G(-1113568175, new d60.b(gVar, bVar, bVar2, b), bfVar), bfVar, ((iCN >> 6) & 896) | 1572918, 32);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d48.d((Object) gVar, (Object) str, bVar, (Object) bVar2, (Object) wVar, i, (byte) 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:182:0x0281  */
    /* JADX WARN: Code duplicated, block: B:204:0x02e6  */
    public static final void G(final String str, final List list, final d72.ct ctVar, final e7.b9 b9Var, final p69.b bVar, final p69.g gVar, final p69.g gVar2, final p69.g gVar3, final p69.j jVar, final boolean z, final boolean z8, final p69.b bVar2, final p69.b bVar3, final p69.b bVar4, final p69.b bVar5, final m1 m1Var, final List list2, final p69.g gVar4, final j6.w wVar, final p69.j jVar2, final p69.g gVar5, final rd rdVar, final int i, final p69.g gVar6, final p69.g gVar7, final q9 q9Var, final p69.b bVar6, final p51.k kVar, final gd gdVar, final p69.g gVar8, final l0 l0Var, final p69.g gVar9, final d44.w wVar2, final h74.c cVar, final p69.g gVar10, final p69.j jVar3, final p69.g gVar11, final p69.g gVar12, final p69.g gVar13, final p69.g gVar14, final p69.g gVar15, final p69.g gVar16, final boolean z10, final p69.g gVar17, h9.m mVar, final int i24, final int i39, final int i100, final int i101, final int i102) {
        boolean z11;
        String strQ;
        boolean z12;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(192696104);
        int iFT = g51.d.FT(bfVar, z, i24, g51.d.GX(bfVar, jVar, i24, g51.d.GT(bfVar, gVar3, i24, g51.d.GQ(bfVar, gVar2, i24, g51.d.GM(bfVar, gVar, i24, g51.d.GJ(bfVar, bVar, i24, g51.d.BT(bfVar, b9Var, i24, g51.d.HB(bfVar, ctVar, i24, g51.d.H7(bfVar, list, i24, g51.d.F(bfVar, str, i24, i24))))))))));
        int iGT = g51.d.GT(bfVar, gVar4, i39, g51.d.HQ(bfVar, list2, i39, g51.d.CT(bfVar, m1Var, i39, g51.d.GJ(bfVar, bVar5, i39, g51.d.GF(bfVar, bVar4, i39, g51.d.GB(bfVar, bVar3, i39, g51.d.G7(bfVar, bVar2, i39, g51.d.G(bfVar, z8, i39, i39))))))));
        if ((i39 & 100663296) == 0) {
            iGT |= bfVar.L(wVar) ? 67108864 : 33554432;
        }
        if ((i39 & 805306368) == 0) {
            iGT |= bfVar.N(jVar2) ? 536870912 : 268435456;
        }
        int i103 = i100;
        if ((i100 & 6) == 0) {
            i103 = i100 | (bfVar.N(gVar5) ? 4 : 2);
        }
        if ((i100 & 48) == 0) {
            i103 |= bfVar.L(rdVar) ? 32 : 16;
        }
        if ((i100 & 384) == 0) {
            i103 |= bfVar.J(i != 0 ? d2.fn.X(i) : -1) ? 256 : 128;
        }
        if ((i100 & 3072) == 0) {
            i103 |= bfVar.N(gVar6) ? 2048 : 1024;
        }
        if ((i100 & 24576) == 0) {
            i103 |= bfVar.N(gVar7) ? 16384 : 8192;
        }
        if ((i100 & 196608) == 0) {
            i103 |= (i100 & 262144) == 0 ? bfVar.L(q9Var) : bfVar.N(q9Var) ? 131072 : 65536;
        }
        if ((i100 & 1572864) == 0) {
            i103 |= bfVar.N(bVar6) ? 1048576 : 524288;
        }
        if ((i100 & 12582912) == 0) {
            i103 |= bfVar.L(kVar) ? 8388608 : 4194304;
        }
        if ((i100 & 100663296) == 0) {
            i103 |= bfVar.J(gdVar != null ? gdVar.ordinal() : -1) ? 67108864 : 33554432;
        }
        if ((i100 & 805306368) == 0) {
            i103 |= bfVar.N(gVar8) ? 536870912 : 268435456;
        }
        int i104 = i101;
        if ((i101 & 6) == 0) {
            i104 = i101 | (bfVar.L(l0Var) ? 4 : 2);
        }
        if ((i101 & 48) == 0) {
            i104 |= bfVar.N(gVar9) ? 32 : 16;
        }
        if ((i101 & 384) == 0) {
            i104 |= (i101 & 512) == 0 ? bfVar.L(wVar2) : bfVar.N(wVar2) ? 256 : 128;
        }
        if ((i101 & 3072) == 0) {
            i104 |= bfVar.L(cVar) ? 2048 : 1024;
        }
        if ((i101 & 24576) == 0) {
            i104 |= bfVar.N(gVar10) ? 16384 : 8192;
        }
        if ((i101 & 196608) == 0) {
            i104 |= bfVar.N(jVar3) ? 131072 : 65536;
        }
        if ((i101 & 1572864) == 0) {
            i104 |= bfVar.N(gVar11) ? 1048576 : 524288;
        }
        if ((i101 & 12582912) == 0) {
            i104 |= bfVar.N(gVar12) ? 8388608 : 4194304;
        }
        if ((i101 & 100663296) == 0) {
            i104 |= bfVar.N(gVar13) ? 67108864 : 33554432;
        }
        if ((i101 & 805306368) == 0) {
            i104 |= bfVar.N(gVar14) ? 536870912 : 268435456;
        }
        int i105 = i102;
        if ((i102 & 6) == 0) {
            i105 = i102 | (bfVar.N(gVar15) ? 4 : 2);
        }
        if ((i102 & 48) == 0) {
            i105 |= bfVar.N(gVar16) ? 32 : 16;
        }
        if ((i102 & 384) == 0) {
            i105 |= bfVar.M(z10) ? 256 : 128;
        }
        if ((i102 & 3072) == 0) {
            i105 |= bfVar.N(gVar17) ? 2048 : 1024;
        }
        if ((iFT & 306783379) == 306783378 && (iGT & 306783379) == 306783378 && (i103 & 306783379) == 306783378 && (i104 & 306783379) == 306783378) {
            z11 = (i105 & 1171) != 1170;
        }
        if (bfVar.C1(z11, iFT & 1)) {
            if (str == null) {
                strQ = d37.b5.Q(bfVar, 497443157, R.string._0_resource_name_obfuscated_res_0x7f141303, bfVar, false);
            } else {
                bfVar.CD(497442878);
                bfVar.Z(false);
                strQ = str;
            }
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = e8.l.B0(bfVar);
            }
            k1.b2 b2Var = (k1.b2) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = e8.l.B0(bfVar);
            }
            k1.b2 b2Var2 = (k1.b2) objBV2;
            k51.bk bkVar = (k51.bk) bfVar.Q(k51.bl.B);
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h9.j.BH(null);
                bfVar.CQ(objBV3);
            }
            h9.c6 c6Var = (h9.c6) objBV3;
            if ((458752 & i103) != 131072) {
                z12 = false;
                if ((i103 & 262144) != 0 && bfVar.N(q9Var)) {
                    z12 = true;
                }
            } else {
                z12 = true;
            }
            boolean zD = z12 | g51.r.D(i103, 67108864);
            boolean z13 = true;
            if ((iFT & 112) != 32 && ((iFT & 64) == 0 || !bfVar.N(list))) {
                z13 = false;
            }
            h9.j.L(bfVar, q9Var, (p69.j) g51.r.C(bfVar, g51.r.D(iFT, 2048) | z13 | zD | bfVar.N(bkVar) | g51.r.D(i103, 1048576), new d72.df(q9Var, b2Var, b2Var2, bkVar, bVar6, gdVar, list, b9Var, c6Var)));
            boolean zL = bfVar.L((String) c6Var.getValue());
            Object objBV4 = bfVar.BV();
            if (zL || objBV4 == bsVar) {
                String str2 = (String) c6Var.getValue();
                objBV4 = str2 != null ? new p51.k(str2, k1.d.H(j6.s.CF, b2Var)) : null;
                bfVar.CQ(objBV4);
            }
            final p51.k kVar2 = (p51.k) objBV4;
            final k51.bz bzVarK = k51.c0.K(bfVar);
            final String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412e2, bfVar);
            h11.b1.C(wVar, strQ, i9.k.G(-934748307, new d72.d7(strQ, bVar, m1Var, list2, gVar4, ctVar, b2Var2, bzVarK, gdVar, gVar8, l0Var, gVar9, wVar2), bfVar), null, jVar2, null, 0, 0L, 0L, false, null, 0.0f, null, i9.k.G(434221666, new p69.k() { // from class: d72.d8
                @Override // p69.k
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    e4.cz czVar = (e4.cz) obj;
                    h9.m mVar2 = (h9.m) obj2;
                    if (d26.g.G((Integer) obj3, mVar2, czVar, mVar2)) {
                        j6.w wVarN = j6.s.CF;
                        j6.w wVarB5 = e4.q.B5(k67.d3.C(e4.dn.F(wVarN, 1.0f), mVar2), new k67.d0(k67.bc_.B0(czVar), new k67.cx(czVar)));
                        final k67.d0 d0Var = new k67.d0(new k67.cz(czVar, false), k67.d3.D(0.0f, mVar2, 1));
                        cs csVar = cs.CH;
                        final ct ctVar2 = ctVar;
                        boolean zH = p70.q.H(ctVar2, csVar);
                        final k51.bz bzVar = bzVarK;
                        final gd gdVar2 = gdVar;
                        if (zH) {
                            h9.bf bfVar2 = (h9.bf) mVar2;
                            bfVar2.CD(-543488887);
                            if (z) {
                                bfVar2.CD(675215914);
                                wVarN = k51.c0.N(wVarN, bzVar, bfVar2, 6);
                            } else {
                                bfVar2.CD(675217354);
                            }
                            bfVar2.Z(false);
                            g0.C(wVarB5.TS(wVarN), d0Var, gdVar2, bfVar2, 0);
                            bfVar2.Z(false);
                        } else {
                            boolean z14 = ctVar2 instanceof cp;
                            final String str3 = strS;
                            if (z14) {
                                h9.bf bfVar3 = (h9.bf) mVar2;
                                bfVar3.CD(675224340);
                                cp cpVar = (cp) ctVar2;
                                kx.F(cpVar.B, cpVar.C, bzVar, str3, d0Var, bVar4, jVar, bVar2, wVarB5, bfVar3, 0);
                                bfVar3.Z(false);
                            } else if (p70.q.H(ctVar2, cq.CH)) {
                                h9.bf bfVar4 = (h9.bf) mVar2;
                                bfVar4.CD(675242627);
                                kx.M(g98.w.B(g98.d.F.F4, bfVar4, 0), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140159, bfVar4), k51.c0.N(e4.dn.B8(e4.q.B5(wVarB5, d0Var), j6.c.CK, 2), bzVar, bfVar4, 0), null, bfVar4, 8, 8);
                                bfVar4.Z(false);
                            } else {
                                if (!(ctVar2 instanceof cr)) {
                                    throw d37.b5.W(675207945, false, (h9.bf) mVar2);
                                }
                                h9.bf bfVar5 = (h9.bf) mVar2;
                                bfVar5.CD(-541858659);
                                boolean z15 = ((cr) ctVar2).C instanceof hj;
                                p69.b bVar7 = (p69.b) g51.r.C(bfVar5, bfVar5.N(ctVar2), new d64.dx(ctVar2, (byte) 17));
                                final boolean z16 = z8;
                                final List list3 = list;
                                final m1 m1Var2 = m1Var;
                                final e7.b9 b9Var2 = b9Var;
                                final h74.c cVar2 = cVar;
                                final p51.k kVar3 = kVar2;
                                final p51.k kVar4 = kVar;
                                final p69.g gVar18 = gVar2;
                                final p69.g gVar19 = gVar3;
                                final p69.b bVar8 = bVar5;
                                final p69.j jVar4 = jVar3;
                                final p69.g gVar20 = gVar12;
                                final p69.g gVar21 = gVar13;
                                final p69.g gVar22 = gVar14;
                                final p69.g gVar23 = gVar15;
                                final p69.g gVar24 = gVar16;
                                final p69.g gVar25 = gVar7;
                                final p69.g gVar26 = gVar17;
                                final p69.g gVar27 = gVar;
                                final p69.g gVar28 = gVar11;
                                final p69.g gVar29 = gVar5;
                                final rd rdVar2 = rdVar;
                                final int i106 = i;
                                final p69.g gVar30 = gVar6;
                                final p69.g gVar31 = gVar10;
                                final boolean z17 = z10;
                                h09.c.B(z15, bVar3, wVarB5, null, false, null, null, false, false, bVar7, null, null, i9.k.G(-477229609, new p69.k() { // from class: d72.db
                                    @Override // p69.k
                                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                        boolean z18;
                                        h9.m mVar3 = (h9.m) obj5;
                                        int iIntValue = ((Integer) obj6).intValue();
                                        h9.bf bfVar6 = (h9.bf) mVar3;
                                        if (bfVar6.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                                            cr crVar = (cr) ctVar2;
                                            boolean z19 = crVar.C instanceof hj;
                                            k51.bz bzVar2 = bzVar;
                                            k51.c0.C(bzVar2, str3, z19, bfVar6, 0);
                                            hl hlVar = crVar.C;
                                            if (hlVar instanceof hf) {
                                                String str4 = ((hf) hlVar).B;
                                                z18 = true;
                                                if (str4 != null) {
                                                    z18 = false;
                                                }
                                            } else if (p70.q.H(hlVar, hj.CH)) {
                                                z18 = z16;
                                            } else {
                                                if (!(hlVar instanceof hg) && !(hlVar instanceof hh) && !(hlVar instanceof hk)) {
                                                    o80.k.X();
                                                    return null;
                                                }
                                                z18 = false;
                                            }
                                            List list4 = list3;
                                            boolean zIsEmpty = list4.isEmpty();
                                            j6.s sVar = j6.s.CF;
                                            k67.d0 d0Var2 = d0Var;
                                            m1 m1Var3 = m1Var2;
                                            if (zIsEmpty && crVar.B.isEmpty() && z18) {
                                                bfVar6.CD(-804731413);
                                                j6.w wVarN2 = k51.c0.N(sVar, bzVar2, bfVar6, 6);
                                                nr.F(e4.dn.F(sVar, 1.0f), null, d0Var2, false, null, null, null, false, null, null, (p69.g) g51.r.C(bfVar6, bfVar6.L(m1Var3) | bfVar6.L(wVarN2), new d71.hq(m1Var3, wVarN2, (byte) 16)), bfVar6, 6, 0, 1018);
                                                bfVar6.Z(false);
                                            } else {
                                                bfVar6.CD(-803738204);
                                                gd gdVar3 = gdVar2;
                                                String strF = gh.F(gdVar3, list4, 0);
                                                if (strF == null) {
                                                    gb gbVar = (gb) p52.b2.C3(crVar.B);
                                                    strF = null;
                                                    if (gbVar != null) {
                                                        strF = gbVar.getKey();
                                                    }
                                                }
                                                e7.b9 b9Var3 = b9Var2;
                                                k67.fq.L(b9Var3, strF, bfVar6, 0);
                                                List list5 = crVar.B;
                                                hl hlVar2 = crVar.C;
                                                h74.c cVar3 = cVar2;
                                                boolean z20 = false;
                                                if (cVar3 != null && cVar3.K()) {
                                                    z20 = true;
                                                }
                                                Set setJ = cVar3 != null ? cVar3.J() : null;
                                                if (setJ == null) {
                                                    setJ = p52.bc_.CF;
                                                }
                                                p51.k kVar5 = kVar3;
                                                if (kVar5 == null) {
                                                    kVar5 = kVar4;
                                                }
                                                g0.B(list5, hlVar2, b9Var3, gVar18, gVar19, bVar8, e4.dn.F(sVar, 1.0f), d0Var2, jVar4, gVar20, gVar21, gVar22, gVar23, null, null, null, gVar24, gVar25, gVar26, kVar5, null, null, list4, gVar27, gVar28, gVar29, null, rdVar2, i106, gVar30, k51.c0.L(sVar, bzVar2, bfVar6, 6), z20, setJ, (p69.j) g51.r.C(bfVar6, bfVar6.L(cVar3), new b63.g(cVar3, (byte) 21)), gVar31, gdVar3, false, m1Var3, null, null, false, null, z17, bfVar6, 1572864, 0, 0, 0, 0, 70311936, 1952);
                                                bfVar6.Z(false);
                                            }
                                        } else {
                                            bfVar6.C4();
                                        }
                                        return p51.b2.B;
                                    }
                                }, bfVar5), bfVar5, 0, 384, 3576);
                                bfVar5.Z(false);
                            }
                        }
                    } else {
                        ((h9.bf) mVar2).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, ((iGT >> 24) & 14) | 384 | ((iGT >> 15) & 57344), 3072, 8168);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: d72.d9
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i24 | 1);
                    int iC3 = h9.j.C2(i39);
                    int iC4 = h9.j.C2(i100);
                    int iC5 = h9.j.C2(i101);
                    int iC6 = h9.j.C2(i102);
                    j82.g.G(str, list, ctVar, b9Var, bVar, gVar, gVar2, gVar3, jVar, z, z8, bVar2, bVar3, bVar4, bVar5, m1Var, list2, gVar4, wVar, jVar2, gVar5, rdVar, i, gVar6, gVar7, q9Var, bVar6, kVar, gdVar, gVar8, l0Var, gVar9, wVar2, cVar, gVar10, jVar3, gVar11, gVar12, gVar13, gVar14, gVar15, gVar16, z10, gVar17, (h9.m) obj, iC2, iC3, iC4, iC5, iC6);
                    return p51.b2.B;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00aa  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void H(String str, p69.b bVar, m1 m1Var, List list, p69.g gVar, boolean z, j6.w wVar, k51.bz bzVar, gd gdVar, p69.g gVar2, l0 l0Var, p69.g gVar3, d44.w wVar2, h9.m mVar, int i, int i24) {
        boolean z8;
        j6.w wVarD;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-830923232);
        byte b = 0;
        Object[] objArr = 0;
        int iF4 = g51.d.F4(bfVar, bzVar, i, 0, g51.d.DM(bfVar, wVar, i, 0, g51.d.CV(bfVar, z, i, g51.d.GJ(bfVar, gVar, i, g51.d.HF(bfVar, list, i, g51.d.BB(bfVar, m1Var, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i))))))));
        if ((100663296 & i) == 0) {
            iF4 |= bfVar.J(gdVar != null ? gdVar.ordinal() : -1) ? 67108864 : 33554432;
        }
        int iH3 = g51.d.H3(bfVar, gVar2, i, 0, iF4);
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = (bfVar.L(l0Var) ? 4 : 2) | i24;
        }
        if ((i24 & 48) == 0) {
            i39 |= bfVar.N(gVar3) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i39 |= (i24 & 512) == 0 ? bfVar.L(wVar2) : bfVar.N(wVar2) ? 256 : 128;
        }
        if ((iH3 & 306783379) == 306783378) {
            z8 = (i39 & 147) != 146;
        }
        if (bfVar.C1(z8, iH3 & 1)) {
            g82.n nVarBX = f89.t.BX(bVar, i9.k.G(-1336767920, new d72.dc(b, wVar, bVar), bfVar));
            d72.dd ddVar = new d72.dd((Object) wVar, z, (Object) gdVar, (Object) l0Var, (Object) m1Var, (Object) list, (Object) gVar, (Object) gVar2, (Object) gVar3, (byte) 0);
            if (wVar2 == null) {
                bfVar.CD(-2135937458);
                j6.w wVar3 = j6.s.CF;
                if (bzVar == null) {
                    bfVar.CD(-2135859494);
                    bfVar.Z(false);
                    wVarD = null;
                } else {
                    bfVar.CD(-2135859493);
                    wVarD = k51.c0.D(wVar3, bzVar, new k51.bz[0], bfVar, 6);
                    bfVar.Z(false);
                }
                if (wVarD != null) {
                    wVar3 = wVarD;
                }
                g82.db.C(null, new g82.s(8, (i9.d) (objArr == true ? 1 : 0), wVar3, str), nVarBX, new g82.n(ddVar, null), 0.0f, null, null, false, 0, null, null, true, false, null, bfVar, 0, 384, 28657);
                bfVar.Z(false);
            } else {
                bfVar.CD(-2135622994);
                kx.N(wVar2, str, bzVar, nVarBX, ddVar, null, null, false, wVar2.C ? 2 : Integer.MAX_VALUE, false, bfVar, ((i39 >> 6) & 14) | 12582912 | ((iH3 << 3) & 112) | ((iH3 >> 15) & 896), 608);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d64.cl(str, bVar, m1Var, list, gVar, z, wVar, bzVar, gdVar, gVar2, l0Var, gVar3, wVar2, i, i24);
        }
    }

    public static final q14.b9 J(String str) {
        q14.b9 b9VarD;
        return (str == null || (b9VarD = q14.p.D(str)) == null) ? q14.b1.INSTANCE : b9VarD;
    }

    public static final boolean K(j11.c8 c8Var) {
        j11.cs csVar = (j11.cs) c8Var;
        boolean zB9 = csVar.B9();
        csVar.B7();
        return zB9;
    }

    public static final void L(i22.m mVar) {
        mVar.P = true;
        mVar.S("with_sharing", "true");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0025  */
    public static final c84.fj M(c84.fj fjVar, c84.fj fjVar2) {
        boolean z;
        if (fjVar2 == null) {
            return fjVar;
        }
        if (fjVar != null && fjVar.B && !fjVar2.B) {
            return fjVar;
        }
        String str = fjVar2.F;
        if (str == null) {
            str = null;
            if (fjVar != null) {
                str = fjVar.F;
            }
        }
        if (!fjVar2.B || fjVar == null) {
            z = false;
        } else {
            z = true;
            if (!fjVar.K0 && fjVar.B) {
                z = false;
            }
        }
        return c84.fj.B38(fjVar2, str, false, z, 55);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object N(z9.x xVar, p58.f fVar) throws Throwable {
        c48.n nVar;
        p70.b7 b7Var;
        z9.b3 b3Var;
        z9.b3 b3Var2;
        if (fVar instanceof c48.n) {
            nVar = (c48.n) fVar;
            int i = nVar.CJ;
            if ((i & Integer.MIN_VALUE) != 0) {
                nVar.CJ = i - Integer.MIN_VALUE;
            } else {
                nVar = new c48.n(fVar);
            }
        } else {
            nVar = new c48.n(fVar);
        }
        Object obj = nVar.CH;
        int i24 = nVar.CJ;
        p51.b2 b2Var = p51.b2.B;
        if (i24 == 0) {
            p51.j.F(obj);
            if (!xVar.C().B(z9.w.CJ)) {
                b7Var = new p70.b7();
                try {
                    nVar.CF = xVar;
                    nVar.CG = b7Var;
                    nVar.CJ = 1;
                    p90.s sVar = new p90.s(1, kb.Z(nVar));
                    sVar.B0();
                    c48.p pVar = new c48.p(sVar);
                    b7Var.CF = pVar;
                    xVar.B(pVar);
                    Object objV = sVar.V();
                    p59.b bVar = p59.b.CF;
                    if (objV == bVar) {
                        return bVar;
                    }
                    b3Var2 = (z9.b3) b7Var.CF;
                    if (b3Var2 != null) {
                        xVar.F(b3Var2);
                    }
                } catch (Throwable th) {
                    th = th;
                    b3Var = (z9.b3) b7Var.CF;
                    if (b3Var != null) {
                        xVar.F(b3Var);
                    }
                    throw th;
                }
            }
        } else {
            if (i24 != 1) {
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b7Var = nVar.CG;
            xVar = nVar.CF;
            try {
                p51.j.F(obj);
                b3Var2 = (z9.b3) b7Var.CF;
                if (b3Var2 != null) {
                    xVar.F(b3Var2);
                }
            } catch (Throwable th2) {
                th = th2;
                b3Var = (z9.b3) b7Var.CF;
                if (b3Var != null) {
                    xVar.F(b3Var);
                }
                throw th;
            }
        }
        return b2Var;
    }

    public static final ArrayList P(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((l7) obj).D) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayList2, 10));
        int size2 = arrayList2.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj2 = arrayList2.get(i24);
            i24++;
            arrayList3.add(new l04.d7(((l7) obj2).B.B, 4));
        }
        return arrayList3;
    }

    public static int Q(b69.bp bpVar, b69.b3 b3Var, View view, View view2, androidx.recyclerview.widget.g gVar, boolean z) {
        if (gVar.B0() == 0 || bpVar.C() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(androidx.recyclerview.widget.g.BD(view) - androidx.recyclerview.widget.g.BD(view2)) + 1;
        }
        return Math.min(b3Var.N(), b3Var.C(view2) - b3Var.G(view));
    }

    public static int R(b69.bp bpVar, b69.b3 b3Var, View view, View view2, androidx.recyclerview.widget.g gVar, boolean z, boolean z8) {
        if (gVar.B0() == 0 || bpVar.C() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z8 ? Math.max(0, (bpVar.C() - Math.max(androidx.recyclerview.widget.g.BD(view), androidx.recyclerview.widget.g.BD(view2))) - 1) : Math.max(0, Math.min(androidx.recyclerview.widget.g.BD(view), androidx.recyclerview.widget.g.BD(view2)));
        if (z) {
            return Math.round(((Math.abs(b3Var.C(view2) - b3Var.G(view)) / (Math.abs(androidx.recyclerview.widget.g.BD(view) - androidx.recyclerview.widget.g.BD(view2)) + 1)) * iMax) + (b3Var.M() - b3Var.G(view)));
        }
        return iMax;
    }

    public static int S(b69.bp bpVar, b69.b3 b3Var, View view, View view2, androidx.recyclerview.widget.g gVar, boolean z) {
        if (gVar.B0() == 0 || bpVar.C() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return bpVar.C();
        }
        return (int) (((b3Var.C(view2) - b3Var.G(view)) / (Math.abs(androidx.recyclerview.widget.g.BD(view) - androidx.recyclerview.widget.g.BD(view2)) + 1)) * bpVar.C());
    }

    public static final void T(i22.m mVar) {
        mVar.H("X-Frame-CP", "go");
        mVar.H("X-Frame-Platform", "android");
    }

    public static final boolean V(d27.d dVar) {
        Integer num;
        if (dVar instanceof d27.b) {
            return W(dVar);
        }
        Throwable th = ((d27.c) dVar).B;
        ResponseJsonParseException responseJsonParseException = th instanceof ResponseJsonParseException ? (ResponseJsonParseException) th : null;
        if (responseJsonParseException == null || (num = responseJsonParseException.CG) == null || num.intValue() != 404) {
            return false;
        }
        String str = responseJsonParseException.CF;
        return p70.q.H(str != null ? p79.x.FG(str).toString() : null, "not found");
    }

    public static final boolean W(d27.d dVar) {
        if (!(dVar instanceof d27.b) || !d27.n.L(dVar)) {
            return false;
        }
        com.anthropic.claude.api.errors.b bVar = ((d27.b) dVar).CG;
        return bVar.B1() == null && p70.q.H(bVar.R(), "not_found");
    }

    public static final boolean X(d27.d dVar) {
        if (!(dVar instanceof d27.b) || !d27.n.L(dVar)) {
            return false;
        }
        com.anthropic.claude.api.errors.b bVar = ((d27.b) dVar).CG;
        return bVar.B1() == null && p70.q.H(bVar.R(), "invitation_unavailable");
    }

    public static final boolean Z(d08.c6 c6Var) {
        return c6Var.R.contains(d08.k.CL);
    }
}
