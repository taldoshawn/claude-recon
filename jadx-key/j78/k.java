package j78;

import android.content.ClipDescription;
import android.content.Context;
import android.graphics.RenderNode;
import android.view.DragEvent;
import c70.qd;
import c70.ql;
import c70.qp;
import c70.qv;
import c70.r4;
import com.anthropic.voice.internal.readaloud.api.TextToSpeechUpgradeRejectedException;
import d54.b50;
import d54.bl1;
import d54.bq3;
import d54.ss;
import d54.wl;
import e4.dn;
import j83.s6;
import j84.bb2;
import j84.c01;
import j84.c40;
import j84.c70;
import j84.nw;
import j84.p3;
import j84.xx;
import java.io.IOException;
import java.text.Collator;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import k09.nf;
import okhttp3.OkHttpClient;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class k {
    public static volatile i9.d B = null;
    public static volatile i9.d C = null;
    public static final float D = 16.0f;
    public static final float F = 420.0f;
    public static final float G = 350.0f;
    public static final float H = 1.0f;
    public static final float J = 8.0f;
    public static final float K = 8.0f;
    public static volatile i9.d L;

    public static final void B(List list, p69.g gVar, String str, g3.w wVar, h14.fw fwVar, p69.g gVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1054540166);
        int iGM = g51.d.GM(bfVar, gVar2, i, g51.d.CB(bfVar, fwVar, i, g51.d.BT(bfVar, wVar, i, g51.d.BB(bfVar, str, i, g51.d.G7(bfVar, gVar, i, g51.d.H4(bfVar, list, i, i))))));
        if (g51.d.J5(bfVar, iGM)) {
            bfVar.CD(-199174411);
            ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                d98.fq.B1(str2, BP(str2, list, gVar, bfVar), arrayList);
            }
            byte b = 0;
            bfVar.Z(false);
            Collator collator = Collator.getInstance(f07.b5.B8(bfVar).B);
            collator.getClass();
            byte b44 = 1;
            List listDD = p52.b2.DD(arrayList, new i55.d(collator, (byte) 1));
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = new g30.f();
                bfVar.CQ(objBV);
            }
            ArrayList arrayListB = ((g30.f) objBV).B(listDD, wVar.G().CH.toString(), (p69.g) g51.r.C(bfVar, false, new k14.d(b)), (p69.g) g51.r.C(bfVar, false, new k14.d(b44)));
            i9.d dVar = j77.fg.D;
            if (dVar == null) {
                dVar = new i9.d(-1602270279, new k07.r((byte) 4), false);
                j77.fg.D = dVar;
            }
            h01.bk.BB(new h15.g(dVar, arrayListB), fwVar, null, (p69.g) g51.r.C(bfVar, false, new k14.d((byte) 2)), null, new h15.w(wVar, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1425eb, bfVar), null, 12), null, true, null, null, false, null, i9.k.G(-1379751505, new e07.m((Object) str, fwVar, gVar2, (byte) 9), bfVar), bfVar, ((iGM >> 9) & 112) | 12585984, 384, 3924);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j32.b8((byte) 29, i, list, gVar, str, wVar, fwVar, gVar2);
        }
    }

    public static final s6 B0(List list, List list2, i97.c8 c8Var, j85.hb hbVar, boolean z) {
        k09.b8 b8Var;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            k09.b8 b8Var2 = (k09.b8) obj;
            if (((Boolean) c8Var.invoke(b8Var2.C, b8Var2.F, Boolean.TRUE)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            k09.b8 b8Var3 = (k09.b8) obj2;
            if (((Boolean) c8Var.invoke(b8Var3.C, b8Var3.F, Boolean.FALSE)).booleanValue()) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayListCZ = p52.b2.CZ(arrayList, arrayList2);
        ArrayList arrayList3 = new ArrayList();
        int size = arrayListCZ.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayListCZ.get(i);
            i++;
            k09.b8 b8Var4 = (k09.b8) obj3;
            if (p70.q.H(b8Var4.G, Boolean.TRUE) && b8Var4.B != k09.b9.CG) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList(p52.b3.B5(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList4.add(((k09.b8) it.next()).F);
        }
        byte b = 22;
        p55.b bVarB = p55.c.B(new d51.w(p52.b2.DZ(arrayList4), (byte) 21), new j86.c3(b), new d51.w(arrayList3.size() > 1 ? (Set) hbVar.invoke() : p52.bc_.CF, b), new j86.c3((byte) 23));
        boolean z8 = true;
        if (!z) {
            if (list.isEmpty()) {
                z8 = false;
                break;
            }
            Iterator it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    z8 = false;
                    break;
                }
                b8Var = (k09.b8) it2.next();
            } while (((Boolean) c8Var.invoke(b8Var.C, b8Var.F, Boolean.TRUE)).booleanValue());
        }
        k09.b8 b8Var5 = (k09.b8) p52.b2.CV(arrayList3, bVarB);
        String str = b8Var5 != null ? b8Var5.F : null;
        Boolean boolValueOf = Boolean.valueOf(z8);
        if (!z8) {
            boolValueOf = null;
        }
        s6 s6Var = new s6();
        s6Var.CH = arrayListCZ;
        s6Var.CF = str;
        s6Var.CG = boolValueOf;
        int iB7 = p52.bl.B7(p52.b3.B5(arrayListCZ, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        int size2 = arrayListCZ.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj4 = arrayListCZ.get(i24);
            i24++;
            linkedHashMap.put(((k09.b8) obj4).F, obj4);
        }
        s6Var.CJ = linkedHashMap;
        return s6Var;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007f  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public static final i9.d B1(k19.d dVar, k51.bz bzVar, String str, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(2057082895);
        if (((i & 14) ^ 6) <= 4 || !bfVar.L(dVar)) {
            z = (i & 6) == 4;
        }
        f07.x.FD((p69.g) g51.r.C(bfVar, z, new k05.d(dVar, (byte) 8)), bfVar, 0);
        k19.k kVarC = dVar.C();
        k61.h hVarBJ = k26.h.BJ(bfVar);
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        boolean z10 = kVarC instanceof k19.j;
        p51.b2 b2Var = p51.b2.B;
        if (z10 || kVarC.equals(k19.f.CH)) {
            bfVar.CD(1963548216);
            k51.c0.B(bzVar, bfVar, (i >> 3) & 14);
            if (((i & 112) ^ 48) <= 32 || !bfVar.L(bzVar)) {
                z8 = (i & 48) == 32;
            }
            boolean zL = z8 | bfVar.L(hVarBJ);
            boolean z11 = true;
            if ((((i & 896) ^ 384) <= 256 || !bfVar.L(str)) && (i & 384) != 256) {
                z11 = false;
            }
            h9.j.L(bfVar, b2Var, (p69.j) g51.r.C(bfVar, zL | z11, new e12.b0(bzVar, hVarBJ, str, c6Var, (byte) 2)));
            bfVar.Z(false);
        } else {
            bfVar.CD(1963789427);
            bfVar.Z(false);
        }
        k19.g gVar = kVarC instanceof k19.g ? (k19.g) kVarC : null;
        k51.b9 b9VarX = k51.b4.X(bzVar, gVar != null ? Boolean.FALSE : null, bfVar, (i >> 3) & 14, 4);
        if (gVar == null) {
            bfVar.Z(false);
            return null;
        }
        h9.j.L(bfVar, b2Var, (p69.j) g51.r.C(bfVar, false, new d51.cn(c6Var, (byte) 26)));
        i9.d dVarG = i9.k.G(1556567547, new g01.k(gVar, bzVar.Q.N(), dVar, bzVar, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412e2, bfVar), b9VarX, c6Var), bfVar);
        bfVar.Z(false);
        return dVarG;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003f  */
    /* JADX WARN: Code duplicated, block: B:13:0x004e A[LOOP:0: B:9:0x003c->B:13:0x004e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0051 A[EDGE_INSN: B:26:0x0051->B:14:0x0051 BREAK  A[LOOP:0: B:9:0x003c->B:13:0x004e], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:6:0x0030 -> B:8:0x0033). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object B2(l8.bj r8, long r9, p69.g r11, p69.j r12, d68.jv r13) {
        /*
            java.lang.Object r4 = r13.CH
            p51.j.F(r4)
            boolean r0 = r13.CJ
            if (r0 == 0) goto L1a
            long r9 = r13.CG
            java.lang.Object r12 = r13.CM
            p69.j r12 = (p69.j) r12
            p69.j r12 = (p69.j) r12
            java.lang.Object r11 = r13.CL
            p69.g r11 = (p69.g) r11
            java.lang.Object r8 = r13.CK
            l8.bj r8 = (l8.bj) r8
            goto L33
        L1a:
            r13.CK = r8
            r13.CL = r11
            r0 = r12
            p69.j r0 = (p69.j) r0
            r13.CM = r0
            r13.CG = r9
            r0 = 1
            r13.CJ = r0
            l8.n r0 = l8.n.CF
            java.lang.Object r4 = r8.C(r0, r13)
            p59.b r0 = p59.b.CF
            if (r4 != r0) goto L33
            return r0
        L33:
            l8.l r4 = (l8.l) r4
            java.util.List r6 = r4.B
            int r7 = r6.size()
            r5 = 0
        L3c:
            r3 = 0
            if (r5 >= r7) goto L51
            java.lang.Object r3 = r6.get(r5)
            r0 = r3
            l8.x r0 = (l8.x) r0
            long r0 = r0.B
            boolean r0 = l8.w.C(r0, r9)
            if (r0 != 0) goto L51
            int r5 = r5 + 1
            goto L3c
        L51:
            l8.x r3 = (l8.x) r3
            if (r3 == 0) goto L1a
            long r5 = r3.D
            int r0 = r4.H
            r1 = 6
            if (r0 == r1) goto L1a
            r3.B()
            long r0 = r3.J
            k2.d r2 = new k2.d
            r2.<init>(r0)
            java.lang.Object r0 = r11.invoke(r2)
            java.lang.Number r0 = (java.lang.Number) r0
            float r4 = r0.floatValue()
            k2.d r0 = new k2.d
            r0.<init>(r5)
            java.lang.Object r0 = r11.invoke(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r1 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r1 == 0) goto L90
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r4)
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r0)
            r12.invoke(r1, r2)
        L90:
            boolean r0 = r3.F
            if (r0 != 0) goto L1a
            k2.d r0 = new k2.d
            r0.<init>(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j78.k.B2(l8.bj, long, p69.g, p69.j, d68.jv):java.lang.Object");
    }

    public static Object B3(l8.bj bjVar, long j, p69.j jVar, p60.k kVar) {
        return B2(bjVar, j, new k56.k7((byte) 15), jVar, new d68.jv(kVar, (byte) 8));
    }

    public static final OkHttpClient B4(OkHttpClient okHttpClient, String str) {
        q20.bn bnVarC = okHttpClient.C();
        bnVarC.D.add(0, new d94.r(str, (byte) 1));
        return new OkHttpClient(bnVarC);
    }

    public static final l35.bz B5(Long l, Long l52, Throwable th) {
        if (l == null && th == null) {
            return null;
        }
        return new l35.bz(l, l52, th != null ? B8(th, null, null, 30) : null);
    }

    public static final void B6(p90.b4 b4Var, p69.b bVar) {
        p58.l lVar = p58.l.CF;
        if (b4Var.FD(lVar)) {
            b4Var.CG(lVar, new f9.d(bVar, (byte) 15));
        } else {
            bVar.invoke();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0023  */
    public static final l35.c0 B7(Throwable th, Integer num, String str, boolean z, boolean z8) {
        boolean z10;
        Throwable cause;
        TextToSpeechUpgradeRejectedException textToSpeechUpgradeRejectedException = th instanceof TextToSpeechUpgradeRejectedException ? (TextToSpeechUpgradeRejectedException) th : null;
        TextToSpeechUpgradeRejectedException textToSpeechUpgradeRejectedException2 = null;
        if (textToSpeechUpgradeRejectedException != null && !textToSpeechUpgradeRejectedException.CH) {
            textToSpeechUpgradeRejectedException2 = textToSpeechUpgradeRejectedException;
        }
        Integer numValueOf = textToSpeechUpgradeRejectedException2 != null ? Integer.valueOf(textToSpeechUpgradeRejectedException2.CF) : null;
        if (textToSpeechUpgradeRejectedException2 != null) {
            z10 = textToSpeechUpgradeRejectedException2.CG;
        }
        if (textToSpeechUpgradeRejectedException == null || (cause = textToSpeechUpgradeRejectedException.getCause()) == null) {
            cause = th;
        }
        return new l35.c0(num, str, numValueOf, z10, cause, z, z8);
    }

    public static /* synthetic */ l35.c0 B8(Throwable th, Integer num, String str, int i) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return B7(th, num, str, false, false);
    }

    public static final String B9(double d, int i) {
        return String.format(Locale.ROOT, e8.l.P(i, "%.", "f"), Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
    }

    public static final boolean BB(c70.p pVar) {
        Set setD9;
        if (pVar instanceof qp) {
            if (((qp) pVar).B != qd.DEBT) {
                return false;
            }
        } else {
            if (!(pVar instanceof ql)) {
                return false;
            }
            ql qlVar = (ql) pVar;
            int iOrdinal = qlVar.C.ordinal();
            if (iOrdinal == 1 || iOrdinal == 2) {
                setD9 = p52.t.D9(new String[]{"categories", "merchants", "recent_transactions", "days", "spending"});
            } else {
                setD9 = iOrdinal != 3 ? p52.bc_.CF : p52.v.B1("calendar");
            }
            if (setD9.contains(qlVar.B.CF)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean BC(q14.b9 b9Var) {
        String strB = b9Var.B();
        for (int i = 0; i < strB.length(); i++) {
            char cCharAt = strB.charAt(i);
            if (('0' > cCharAt || cCharAt >= ':') && !p79.x.CG("+-eE \t\r\n", cCharAt)) {
                return false;
            }
        }
        return true;
    }

    public static final long BD(j9.g gVar) {
        DragEvent dragEvent = gVar.B;
        float x = dragEvent.getX();
        return (((long) Float.floatToRawIntBits(dragEvent.getY())) & 4294967295L) | (Float.floatToRawIntBits(x) << 32);
    }

    public static final int BF(fk fkVar) {
        if (fkVar.equals(fg.CF)) {
            return 2;
        }
        if (fkVar == fh.CF) {
            return 3;
        }
        if (fkVar == fh.CG) {
            return 4;
        }
        if (fkVar == fh.CH) {
            return 7;
        }
        if (fkVar instanceof ff) {
            return ((ff) fkVar).D ? 6 : 5;
        }
        o80.k.X();
        return 0;
    }

    public static final f56.bb BG(int i) {
        int iX = d2.fn.X(i);
        if (iX == 0) {
            return f56.bb.AccountKindChecking;
        }
        if (iX == 1) {
            return f56.bb.AccountKindSavings;
        }
        if (iX == 2) {
            return f56.bb.AccountKindCredit;
        }
        if (iX == 3) {
            return f56.bb.AccountKindBrokerage;
        }
        if (iX != 4) {
            return iX != 5 ? f56.bb.AccountKindOther : f56.bb.AccountKindLoan;
        }
        return f56.bb.AccountKindRetirement;
    }

    public static final Integer BH(q14.b9 b9Var) {
        if (BC(b9Var)) {
            return q14.p.M(b9Var);
        }
        return null;
    }

    public static final Long BJ(q14.b9 b9Var) {
        if (BC(b9Var)) {
            return q14.p.R(b9Var);
        }
        return null;
    }

    public static final qv BK(List list) {
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(BN(((d09.ct) it.next()).C));
        }
        return new qv(arrayList, list.size(), (byte) 0);
    }

    public static final k07.bn BL(float f) {
        float f22 = J;
        float f59 = (f - f22) + 0.0f;
        float f83 = G + H + 0.0f;
        float f100 = K;
        int i = (int) (f59 / ((f83 + f100) + 0.0f));
        if (i >= 2) {
            float f101 = i;
            float f102 = (((f59 - ((f100 * f101) + 0.0f)) + 0.0f) / f101) + 0.0f;
            return new k07.bn(f102, f100, f22, (f59 - f102) + 0.0f, i);
        }
        float f103 = D;
        float f104 = (((f - ((2.0f * f103) + 0.0f)) + 0.0f) * 0.95f) + 0.0f;
        float f105 = ((o6.h) d37.b5.J(F, new o6.h(f104))).CF;
        float f106 = f103;
        if (o6.h.D(f105, f104) < 0) {
            f106 = (((f - f103) + 0.0f) - f105) + 0.0f;
        }
        return new k07.bn(f105, f103, f103, f106, 1);
    }

    public static final Set BM(j9.g gVar) {
        ClipDescription clipDescription = gVar.B.getClipDescription();
        if (clipDescription == null) {
            return p52.bc_.CF;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(p52.bl.B7(clipDescription.getMimeTypeCount()));
        int mimeTypeCount = clipDescription.getMimeTypeCount();
        for (int i = 0; i < mimeTypeCount; i++) {
            linkedHashSet.add(clipDescription.getMimeType(i));
        }
        return p52.v.H(linkedHashSet);
    }

    public static final qd BN(String str) {
        Object next;
        String strC4 = bx.C4(str);
        p52.d dVar = new p52.d(qd.CK, (byte) 0);
        do {
            next = null;
            if (!dVar.hasNext()) {
                break;
            }
            next = dVar.next();
        } while (!((qd) next).CF.equals(strC4));
        qd qdVar = (qd) next;
        return qdVar == null ? qd.OTHER : qdVar;
    }

    public static final String BP(String str, List list, p69.g gVar, h9.m mVar) {
        Object next;
        if (list.contains(str)) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    o80.k.B0("Collection contains no element matching the predicate.");
                    return null;
                }
                next = it.next();
            } while (!j77.fc.B4((String) next).equals(j77.fc.B4(str)));
            if (!str.equals(next)) {
                h9.bf bfVar = (h9.bf) mVar;
                bfVar.CD(466328292);
                String strJ = g30.g.J(f07.b5.B8(bfVar), str);
                bfVar.Z(false);
                return strJ;
            }
        }
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CD(1571301516);
        String strJ2 = (String) gVar.invoke(str);
        if (strJ2 == null) {
            bfVar2.CD(466330444);
            strJ2 = g30.g.J(f07.b5.B8(bfVar2), j77.fc.B4(str));
        } else {
            bfVar2.CD(466329142);
        }
        bfVar2.Z(false);
        bfVar2.Z(false);
        return strJ2;
    }

    public static Object BQ(e0.fl flVar, float f, p69.b bVar, nw nwVar) {
        p51.j.F(nwVar.CJ);
        byte b = nwVar.CK;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar2 = p59.b.CF;
        byte b44 = 0;
        if (b == 0) {
            k57.b7 b7Var = new k57.b7(flVar, f, b44);
            nwVar.CL = flVar;
            nwVar.CG = bVar;
            nwVar.CH = f;
            nwVar.CK = (byte) 1;
            Object objT = p90.b9.T(new k57.b6(400, b7Var), nwVar);
            if (objT != bVar2) {
                objT = b2Var;
            }
            if (objT != bVar2) {
            }
            return bVar2;
        }
        f = nwVar.CH;
        bVar = nwVar.CG;
        if (b != 1) {
            return b2Var;
        }
        flVar = (e0.fl) nwVar.CL;
        if (BR(bVar, f, flVar)) {
            d89.bh bhVar = new d89.bh(bVar, f, flVar);
            nwVar.CL = null;
            nwVar.CG = null;
            nwVar.CH = f;
            nwVar.CK = (byte) 2;
            if (flVar.J(d5.cp.CG, bhVar, nwVar) == bVar2) {
                return bVar2;
            }
        }
        return b2Var;
    }

    public static final boolean BR(p69.b bVar, float f, e0.fl flVar) {
        if (((Boolean) bVar.invoke()).booleanValue()) {
            if (f > 0.0f ? flVar.P() : flVar.N()) {
                return true;
            }
        }
        return false;
    }

    public static final int BS(l04.ft ftVar) {
        return ftVar instanceof l04.fr ? 3 : 2;
    }

    public static k31.l BT(q14.b4 b4Var) {
        String strF;
        k31.q nVar;
        Set set = k31.s.K2;
        Map map = b4Var.CF;
        boolean zContainsAll = set.containsAll(map.keySet());
        k31.r rVar = k31.r.UNKNOWN_KEY;
        if (!zContainsAll) {
            return new k31.k(rVar);
        }
        HashMap map2 = new HashMap(map.size());
        k31.m mVar = null;
        boolean zBooleanValue = false;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            q14.n nVar2 = (q14.n) entry.getValue();
            if (!(nVar2 instanceof q14.b1)) {
                boolean zH = p70.q.H(str, "notifications");
                k31.r rVar2 = k31.r.VALUE_SHAPE;
                if (zH) {
                    q14.b4 b4Var2 = nVar2 instanceof q14.b4 ? (q14.b4) nVar2 : null;
                    if (b4Var2 == null) {
                        return new k31.k(rVar2);
                    }
                    Map map3 = b4Var2.CF;
                    if (!k31.s.K3.containsAll(map3.keySet())) {
                        return new k31.k(rVar);
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(p52.bl.B7(map3.size()));
                    Iterator it = map3.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            Boolean bool = (Boolean) linkedHashMap.get("push");
                            boolean zBooleanValue2 = bool != null ? bool.booleanValue() : false;
                            Boolean bool2 = (Boolean) linkedHashMap.get("email");
                            mVar = new k31.m(zBooleanValue2, bool2 != null ? bool2.booleanValue() : false);
                            break;
                        }
                        Map.Entry entry2 = (Map.Entry) it.next();
                        Object key = entry2.getKey();
                        q14.n nVar3 = (q14.n) entry2.getValue();
                        p79.v vVar = k31.s.JX;
                        q14.b9 b9Var = nVar3 instanceof q14.b9 ? (q14.b9) nVar3 : null;
                        Boolean boolH = null;
                        if (b9Var != null) {
                            if (b9Var.D()) {
                                b9Var = null;
                            }
                            if (b9Var != null) {
                                boolH = q14.p.H(b9Var);
                            }
                        }
                        mVar = null;
                        if (boolH == null) {
                            break;
                        }
                        linkedHashMap.put(key, boolH);
                    }
                    if (mVar == null) {
                        return new k31.k(rVar2);
                    }
                } else if (p70.q.H(str, "requires_local_device")) {
                    q14.b9 b9Var2 = nVar2 instanceof q14.b9 ? (q14.b9) nVar2 : null;
                    Boolean boolH2 = null;
                    if (b9Var2 != null) {
                        if (b9Var2.D()) {
                            b9Var2 = null;
                        }
                        if (b9Var2 != null) {
                            boolH2 = q14.p.H(b9Var2);
                        }
                    }
                    if (boolH2 == null) {
                        return new k31.k(rVar2);
                    }
                    zBooleanValue = boolH2.booleanValue();
                } else if (p70.q.H(str, "initiation")) {
                    continue;
                } else {
                    q14.b9 b9Var3 = nVar2 instanceof q14.b9 ? (q14.b9) nVar2 : null;
                    String strB = null;
                    if (b9Var3 != null) {
                        if (!b9Var3.D()) {
                            b9Var3 = null;
                        }
                        if (b9Var3 != null) {
                            strB = b9Var3.B();
                        }
                    }
                    if (strB == null) {
                        return new k31.k(rVar2);
                    }
                    map2.put(str, strB);
                }
            }
        }
        String str2 = (String) map2.get("name");
        k31.r rVar3 = k31.r.TEXT;
        if (str2 != null && (strF = k33.t.F(str2)) != null) {
            if (p79.x.D1(strF) || strF.length() > 10000) {
                strF = null;
            }
            if (strF != null) {
                String str3 = (String) map2.get("prompt");
                if (str3 != null) {
                    String strB5 = k33.t.B5(str3);
                    if (p79.x.D1(strB5) || strB5.length() > 10000) {
                        strB5 = null;
                    }
                    if (strB5 != null) {
                        String str4 = (String) map2.get("cron_expression");
                        if (str4 == null || str4.length() <= 0) {
                            str4 = null;
                        }
                        String str5 = (String) map2.get("run_once_at");
                        if (str5 == null || str5.length() <= 0) {
                            str5 = null;
                        }
                        k31.r rVar4 = k31.r.SCHEDULE;
                        if (str4 != null && str5 != null) {
                            return new k31.k(rVar4);
                        }
                        if (str4 != null) {
                            String str6 = k31.h.G(str4).B;
                            String str7 = null;
                            if (str6 == null || k31.h.F(str6)) {
                                String strConcat = str6 == null ? "" : p79.x.F2(str4, ' ', str4).concat(" ");
                                String strK = k31.s.JZ.K(p79.x.FH(p79.x.DF(str4, strConcat), ' ', '\t'), " ");
                                String strConcat2 = strConcat.concat(strK);
                                if (strK.length() <= 40 && k31.s.K0.H(strK)) {
                                    str7 = strConcat2;
                                }
                            }
                            if (str7 == null) {
                                return new k31.k(rVar4);
                            }
                            nVar = new k31.p(str7);
                        } else {
                            nVar = null;
                            if (str5 != null) {
                                if (!k31.s.K1.H(str5)) {
                                    str5 = null;
                                }
                                if (str5 != null) {
                                    p80.n nVar4 = p80.n.CH;
                                    p80.n nVarG = p80.h.G(str5);
                                    if (nVarG != null) {
                                        nVar = new k31.n(nVarG);
                                    }
                                }
                                return new k31.k(rVar4);
                            }
                        }
                        return new k31.j(new k31.s(strF, nVar, strB5, mVar, zBooleanValue));
                    }
                }
                return new k31.k(rVar3);
            }
        }
        return new k31.k(rVar3);
    }

    public static final k55.j BV(h9.m mVar, int i, int i24) {
        k55.c cVarC = k55.r.C((i24 & 1) == 0, mVar, 0);
        g30.d dVarK = g30.g.K(mVar);
        h9.bf bfVar = (h9.bf) mVar;
        Context context = (Context) bfVar.Q(m4.bf.C);
        g30.r rVar = g30.r.CF;
        boolean zL = bfVar.L(dVarK) | bfVar.L(context) | bfVar.J(g30.r.CG.N());
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (zL || objBV == bsVar) {
            c37.j jVar = g30.r.CN;
            if (jVar != null) {
                jVar.D();
            }
            objBV = Boolean.valueOf(g30.g.N(context));
            bfVar.CQ(objBV);
        }
        boolean zBooleanValue = ((Boolean) objBV).booleanValue();
        boolean zL2 = bfVar.L(cVarC) | bfVar.M(zBooleanValue);
        Object objBV2 = bfVar.BV();
        if (zL2 || objBV2 == bsVar) {
            objBV2 = new k55.j(cVarC, zBooleanValue);
            bfVar.CQ(objBV2);
        }
        return (k55.j) objBV2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:14:0x0055  */
    /* JADX WARN: Code duplicated, block: B:18:0x005d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0059 A[EDGE_INSN: B:22:0x0059->B:16:0x0059 BREAK  A[LOOP:0: B:7:0x003c->B:26:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x002e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0043  */
    public static final j6.w BW(p69.b bVar, h9.m mVar, int i) {
        Iterator it;
        String str;
        j6.s sVar;
        j6.w wVarD;
        Object obj;
        n4.s sVar2;
        Object obj2;
        p69.g gVarBX = BX(bVar, mVar, i & 14);
        n4.l lVarBB = j77.fg.BB(k42.n.CH, mVar, 6);
        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412c6, mVar);
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(lVarBB) | bfVar.L(gVarBX) | bfVar.L(strS);
        Object objBV = bfVar.BV();
        if (zL) {
            it = lVarBB.B(lVarBB.CG.length()).iterator();
            do {
                str = null;
                if (it.hasNext()) {
                    break;
                    break;
                }
                obj = ((n4.j) it.next()).B;
                if (obj instanceof n4.s) {
                    sVar2 = (n4.s) obj;
                } else {
                    sVar2 = null;
                }
                if (sVar2 != null) {
                    str = sVar2.C;
                }
            } while (str == null);
            sVar = j6.s.CF;
            wVarD = sVar;
            if (str != null) {
                wVarD = k67.gq.D(sVar, strS, new j39.l(gVarBX, str, (byte) 20));
            }
            bfVar.CQ(wVarD);
            obj2 = wVarD;
        } else {
            obj2 = objBV;
            if (objBV == h9.l.B) {
                it = lVarBB.B(lVarBB.CG.length()).iterator();
                do {
                    str = null;
                    if (it.hasNext()) {
                        break;
                    }
                    obj = ((n4.j) it.next()).B;
                    if (obj instanceof n4.s) {
                        sVar2 = (n4.s) obj;
                    } else {
                        sVar2 = null;
                    }
                    if (sVar2 != null) {
                        str = sVar2.C;
                    }
                } while (str == null);
                sVar = j6.s.CF;
                wVarD = sVar;
                if (str != null) {
                    wVarD = k67.gq.D(sVar, strS, new j39.l(gVarBX, str, (byte) 20));
                }
                bfVar.CQ(wVarD);
                obj2 = wVarD;
            }
        }
        return (j6.w) obj2;
    }

    public static final p69.g BX(p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        m4.dm dmVar = (m4.dm) bfVar.Q(m4.cm.V);
        h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
        boolean zL = bfVar.L(dmVar);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new j96.bf(dmVar, c6VarBS, (byte) 29);
            bfVar.CQ(objBV);
        }
        return (p69.g) objBV;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public static final k57.b4 BZ(k57.b2 b2Var, k57.bj bjVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        if (((i & 14) ^ 6) <= 4 || !((h9.bf) mVar).L(b2Var)) {
            z = (i & 6) == 4;
        }
        if (((i & 112) ^ 48) <= 32 || !((h9.bf) mVar).L(bjVar)) {
            z8 = (i & 48) == 32;
        }
        boolean z10 = z8 | z;
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (z10 || objBV == h9.l.B) {
            if (bjVar != null) {
                objBV = new k57.b4(new k07.fk(bjVar));
            } else {
                k57.bh bhVarC = b2Var.B.C();
                objBV = null;
                if (bhVarC != null) {
                    objBV = new k57.b4(new k57.f(bhVarC));
                }
            }
            bfVar.CQ(objBV);
        }
        return (k57.b4) objBV;
    }

    public static final void C(String str, List list, p69.g gVar, String str2, p69.g gVar2, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1501650799);
        int iGM = g51.d.GM(bfVar, bVar, i, g51.d.GJ(bfVar, gVar2, i, g51.d.BT(bfVar, str2, i, g51.d.GB(bfVar, gVar, i, g51.d.H7(bfVar, list, i, g51.d.F(bfVar, str, i, i))))));
        if (g51.d.J5(bfVar, iGM)) {
            h14.g6 g6VarC4 = f93.h.C4(null, null, null, false, null, false, null, null, null, null, null, bVar, bfVar, 0, (iGM >> 9) & 896, 4095);
            h14.gk.C(g6VarC4, str, null, null, null, 0, null, null, null, null, null, null, null, false, false, null, 0.0f, false, null, i9.k.G(1953726814, new h23.p(list, gVar, str2, gVar2, g6VarC4, (byte) 27), bfVar), bfVar, ((iGM << 3) & 112) | 8, 805306368, 524284);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j32.b8((byte) 28, i, str, list, gVar, str2, gVar2, bVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v4, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList] */
    public static final String C0(String str, List list, c91.c1 c1Var) {
        c91.bs bsVar = c1Var instanceof c91.bs ? (c91.bs) c1Var : null;
        ?? arrayList = 0;
        if (bsVar != null) {
            Map map = bsVar.CL;
            arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                String str2 = (String) entry.getValue();
                String str3 = (String) p52.b2.C4((List) bsVar.CF.get(iIntValue), 1);
                if (str3 == null) {
                    str3 = "";
                }
                arrayList.add(k33.t.B5(str3 + ", " + str2));
            }
        }
        if (arrayList == 0) {
            arrayList = p52.b9.CF;
        }
        List listS = p52.v.S(str);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!((k09.k) obj).F) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayList2, 10));
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            arrayList3.add(((k09.k) obj2).B);
        }
        return p52.b2.C9(p52.b2.CZ(p52.b2.CZ(listS, arrayList3), arrayList), " ", null, null, null, 62);
    }

    public static final j6.w C1(k57.b2 b2Var, k57.b4 b4Var, k51.fd fdVar, o6.r rVar, float f, float f22, e52.gg ggVar, k56.ml mlVar, k56.ml mlVar2) {
        k57.bc_ bc_Var = new k57.bc_(b4Var, b2Var, mlVar2, fdVar, rVar, ggVar, f22, mlVar, f);
        return l8.bd.F(j6.s.CF, new Object[]{b2Var, b4Var, rVar}, bc_Var);
    }

    public static final Object C2(k1.b8 b8Var, int i, p69.g gVar) {
        j6.v vVarR;
        m1.t tVarFT;
        e92.l lVar;
        if (!b8Var.CF.K2) {
            m0.b.D("visitAncestors called on an unattached node");
        }
        j6.v vVar = b8Var.CF.CK;
        m3.b9 b9VarW = m3.d.W(b8Var);
        loop0: while (true) {
            vVarR = null;
            if (b9VarW == null) {
                break;
            }
            if ((((j6.v) b9VarW.KN.K).CJ & 1024) != 0) {
                while (vVar != null) {
                    vVarR = vVar;
                    i0.c cVar = null;
                    if ((vVar.CH & 1024) != 0) {
                        while (vVarR != null) {
                            if (vVarR instanceof k1.b8) {
                                break loop0;
                            }
                            if ((vVarR.CH & 1024) != 0 && (vVarR instanceof m3.l)) {
                                int i24 = 0;
                                for (j6.v vVar2 = ((m3.l) vVarR).K4; vVar2 != null; vVar2 = vVar2.CL) {
                                    if ((vVar2.CH & 1024) != 0) {
                                        i24++;
                                        if (i24 == 1) {
                                            vVarR = vVar2;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new i0.c(new j6.v[16], 0);
                                            }
                                            if (vVarR != null) {
                                                cVar.D(vVarR);
                                                vVarR = null;
                                            }
                                            cVar.D(vVar2);
                                        }
                                    }
                                }
                                if (i24 != 1) {
                                }
                            }
                            vVarR = m3.d.R(cVar);
                        }
                    }
                    vVar = vVar.CK;
                }
            }
            b9VarW = b9VarW.BD();
            vVar = null;
            if (b9VarW != null && (lVar = b9VarW.KN) != null) {
                vVar = (m3.cj) lVar.J;
            }
        }
        k1.b8 b8Var2 = (k1.b8) vVarR;
        if ((b8Var2 == null || !p70.q.H(b8Var2.FT(), b8Var.FT())) && (tVarFT = b8Var.FT()) != null) {
            int i39 = 5;
            if (i != 5) {
                i39 = 6;
                if (i != 6) {
                    i39 = 3;
                    if (i != 3) {
                        i39 = 4;
                        if (i != 4) {
                            i39 = 2;
                            if (i != 1) {
                                i39 = 1;
                                if (i != 2) {
                                    p99.d.Q("Unsupported direction for beyond bounds layout");
                                }
                            }
                        }
                    }
                }
            }
            return tVarFT.DF(i39, gVar);
        }
        return null;
    }

    public static void C3(RenderNode renderNode, d3.d8 d8Var) {
        renderNode.setRenderEffect(d8Var != null ? d8Var.B() : null);
    }

    public static final j6.w C4(k07.ct ctVar) {
        k16.t tVar;
        float f = ctVar != null ? ctVar.C : 0.0f;
        j6.s sVar = j6.s.CF;
        return (ctVar == null || (tVar = ctVar.D) == null) ? e4.q.BB(e4.dn.H(sVar, 1.0f), 0.0f, 32.0f, 0.0f, f + 32.0f + 0.0f, 5) : e4.q.BB(e4.dn.B2(sVar, tVar.B), 0.0f, K, 0.0f, f + k07.cs.B + 0.0f, 5);
    }

    public static final void C5(e8.c4 c4Var, int i, int i24) {
        c4Var.G(i, i24);
        if (c4Var.D() == i && c4Var.C() == i24) {
            return;
        }
        c4Var.G(c4Var.D(), c4Var.C());
    }

    public static final l35.cc C6(l35.cc ccVar, Object obj) {
        if (ccVar instanceof l35.c2) {
            return new l35.c2(obj, ((l35.c2) ccVar).C);
        }
        if (ccVar instanceof l35.c5) {
            return new l35.c5(obj, ((l35.c5) ccVar).C);
        }
        if (ccVar instanceof l35.c7) {
            l35.c7 c7Var = (l35.c7) ccVar;
            return new l35.c7(obj, c7Var.C, c7Var.D, c7Var.F, c7Var.G);
        }
        if (ccVar instanceof l35.c3) {
            return new l35.c3(((l35.c3) ccVar).C, obj);
        }
        if (ccVar instanceof l35.c8) {
            l35.c8 c8Var = (l35.c8) ccVar;
            return new l35.c8(c8Var.C, c8Var.D, c8Var.F, obj);
        }
        if (ccVar instanceof l35.c9) {
            l35.c9 c9Var = (l35.c9) ccVar;
            return new l35.c9(obj, c9Var.JZ, c9Var.K0, c9Var.K1, c9Var.K2);
        }
        if (ccVar instanceof l35.cb) {
            l35.cb cbVar = (l35.cb) ccVar;
            return new l35.cb(obj, cbVar.C, cbVar.D, cbVar.F, cbVar.G);
        }
        if (!(ccVar instanceof l35.c4)) {
            return l35.c6.B38((l35.c6) ccVar, obj, 0, 0, null, null, -2);
        }
        l35.c4 c4Var = (l35.c4) ccVar;
        return new l35.c4(obj, c4Var.JZ, c4Var.K0);
    }

    public static final boolean C7(long j, long j30) {
        if (j > 0) {
            return j30 < j || j30 - j > 1000000;
        }
        return false;
    }

    public static final DragEvent C8(j9.g gVar) {
        return gVar.B;
    }

    public static int C9(d09.mx mxVar) {
        if (!(mxVar instanceof d09.n1)) {
            if (mxVar instanceof d09.n2) {
                Integer num = ((d09.n2) mxVar).B;
                return (num == null || num.intValue() != 429) ? 5 : 2;
            }
            if (mxVar.equals(d09.n0.CH) || mxVar.equals(d09.mw.CH)) {
                return 5;
            }
            o80.k.X();
            return 0;
        }
        String str = ((d09.n1) mxVar).B;
        if (str == null) {
            return 5;
        }
        switch (str.hashCode()) {
            case -1662503333:
                return str.equals("corrections_not_kept_here") ? 3 : 5;
            case -1625724613:
                return !str.equals("rate_limited") ? 5 : 2;
            case -1430205511:
                return str.equals("corrections_full") ? 1 : 5;
            case -1319590424:
                return str.equals("unknown_item") ? 4 : 5;
            case -376640346:
                return !str.equals("feature_off") ? 5 : 3;
            case 84661028:
                return !str.equals("no_linked_bank") ? 5 : 4;
            case 1167690506:
                return !str.equals("app_only") ? 5 : 3;
            default:
                return 5;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    public static final r4 CB(gh ghVar, int i) {
        int i24;
        gm gmVar = ghVar.C;
        String str = gmVar.D;
        String strF2 = p79.x.F2(str, ':', str);
        int iHashCode = strF2.hashCode();
        if (iHashCode == 97) {
            boolean zEquals = strF2.equals("a");
            i24 = 2;
            if (!zEquals) {
                i24 = 11;
            }
        } else if (iHashCode == 105) {
            boolean zEquals2 = strF2.equals("i");
            i24 = 7;
            if (!zEquals2) {
                i24 = 11;
            }
        } else if (iHashCode == 109) {
            boolean zEquals3 = strF2.equals("m");
            i24 = 5;
            if (!zEquals3) {
                i24 = 11;
            }
        } else if (iHashCode == 114) {
            boolean zEquals4 = strF2.equals("r");
            i24 = 10;
            if (!zEquals4) {
                i24 = 11;
            }
        } else if (iHashCode != 115) {
            switch (iHashCode) {
                case 99:
                    boolean zEquals5 = strF2.equals("c");
                    i24 = 3;
                    if (!zEquals5) {
                        i24 = 11;
                    }
                    break;
                case 100:
                    boolean zEquals6 = strF2.equals("d");
                    i24 = 4;
                    if (!zEquals6) {
                        i24 = 11;
                    }
                    break;
                case 101:
                    boolean zEquals7 = strF2.equals("e");
                    i24 = 8;
                    if (!zEquals7) {
                        i24 = 11;
                    }
                    break;
                case 102:
                    boolean zEquals8 = strF2.equals("f");
                    i24 = 9;
                    if (!zEquals8) {
                        i24 = 11;
                    }
                    break;
                default:
                    i24 = 11;
                    break;
            }
        } else {
            boolean zEquals9 = strF2.equals("s");
            i24 = 6;
            if (!zEquals9) {
                i24 = 11;
            }
        }
        int iOrdinal = gmVar.G.ordinal();
        int i39 = 2;
        if (iOrdinal != 0) {
            i39 = 3;
            if (iOrdinal != 1) {
                i39 = 4;
            }
        }
        int iX = d2.fn.X(ghVar.D);
        int i100 = 2;
        if (iX != 0) {
            i100 = 3;
            if (iX != 1) {
                i100 = 5;
                if (iX == 2) {
                    i100 = 4;
                }
            }
        }
        return new r4(i, i24, i39, i100);
    }

    public static final int CC(int i) {
        int iX = d2.fn.X(i);
        if (iX == 0) {
            return R.string._0_resource_name_obfuscated_res_0x7f142444;
        }
        if (iX == 1) {
            return R.string._0_resource_name_obfuscated_res_0x7f14244a;
        }
        if (iX == 2) {
            return R.string._0_resource_name_obfuscated_res_0x7f142445;
        }
        if (iX == 3) {
            return R.string._0_resource_name_obfuscated_res_0x7f142443;
        }
        if (iX != 4) {
            return iX != 5 ? R.string._0_resource_name_obfuscated_res_0x7f142448 : R.string._0_resource_name_obfuscated_res_0x7f142447;
        }
        return R.string._0_resource_name_obfuscated_res_0x7f142449;
    }

    public static final void D(boolean z, g98.d dVar, String str, p69.b bVar, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(64524553);
        int iCN = g51.d.CN(bfVar, wVar, i, 0, g51.d.GF(bfVar, bVar, i, g51.d.BB(bfVar, str, i, g51.d.V(bfVar, dVar, i, g51.d.G(bfVar, z, i, i)))));
        if (g51.d.J8(bfVar, iCN)) {
            d2.r.G(((iCN >> 9) & 112) | (iCN & 14) | 200064, 16, d2.c5.J(null, 0.01f, 1), d2.c5.K(null, 0.0f, 3), bfVar, wVar, null, i9.k.G(-1581423647, new k00.bb(dVar, str, bVar, (byte) 4), bfVar), z);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j46.c(z, dVar, str, bVar, wVar, i);
        }
    }

    public static final void F(f0.b8 b8Var, int i, j6.w wVar, h9.m mVar, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(192861119);
        int iBN = g51.d.BN(bfVar, wVar, i24, 0, g51.d.S(bfVar, i, i24, g51.d.F(bfVar, b8Var, i24, i24)));
        if (g51.d.JF(bfVar, iBN)) {
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            p90.b8 b8Var2 = (p90.b8) objBV;
            int iB5 = b8Var.B5() - i;
            g51.h.B(bfVar, e4.dn.H(wVar, 1.0f), e4.z.D(j6.c.CF, false));
            boolean z = b8Var.B9() > 0;
            g98.c cVar = g98.d.F;
            g98.d dVar = cVar.Q;
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141691, bfVar);
            p69.b bVar = (p69.b) g51.r.C(bfVar, bfVar.N(b8Var2) | g51.r.D(iBN, 4) | bfVar.J(iB5), new d93.bk(b8Var2, b8Var, iB5, (byte) 2));
            j6.m mVar2 = j6.c.CJ;
            e4.b3 b3Var = e4.b3.B;
            j6.s sVar = j6.s.CF;
            D(z, dVar, strS, bVar, b3Var.B(sVar, mVar2), bfVar, 0);
            D(b8Var.B9() + i < b8Var.B5(), cVar.V, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141686, bfVar), (p69.b) g51.r.C(bfVar, bfVar.N(b8Var2) | g51.r.D(iBN, 4) | bfVar.J(iB5), new d93.bk(b8Var2, b8Var, iB5, (byte) 3)), b3Var.B(sVar, j6.c.CL), bfVar, 0);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e08.s((Object) b8Var, i, (Object) wVar, i24, (byte) 27);
        }
    }

    public static final void G(boolean z, int i, p69.b bVar, j6.w wVar, j6.w wVar2, h9.m mVar, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1206027885);
        int iCN = g51.d.CN(bfVar, wVar2, i24, 0, g51.d.C5(bfVar, wVar, i24, 0, g51.d.GB(bfVar, bVar, i24, g51.d.S(bfVar, i, i24, g51.d.G(bfVar, z, i24, i24)))));
        if (g51.d.J8(bfVar, iCN)) {
            g51.h.B(bfVar, e4.q.B8(e4.dn.H(wVar, 1.0f), 0.0f, 48.0f, 1), e4.z.D(j6.c.CK, false));
            f07.b3.K(z, null, i, null, 0.0f, i9.k.G(688576463, new d72.dc((byte) 6, wVar2, bVar), bfVar), bfVar, ((iCN << 3) & 896) | (iCN & 14) | 196608, 26);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.cd(z, i, bVar, wVar, wVar2, i24);
        }
    }

    public static final void H(q02.b1 b1Var, String str, boolean z, h9.m mVar, int i) {
        LocalTime localTime = b1Var.CF;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1750474677);
        int iBC = g51.d.BC(bfVar, z, i, g51.d.V(bfVar, str, i, g51.d.G5(bfVar, b1Var, i, i)));
        if (g51.d.JF(bfVar, iBC)) {
            k55.b2 b2VarCH = j77.f6.CH(bfVar);
            boolean zL = bfVar.L(b1Var) | bfVar.L(b2VarCH);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = b2VarCH.B(localTime.getHour(), localTime.getMinute());
                bfVar.CQ(objBV);
            }
            String str2 = (String) objBV;
            String strQ = null;
            if (z) {
                strQ = d37.b5.Q(bfVar, 1421026075, R.string._0_resource_name_obfuscated_res_0x7f14007c, bfVar, false);
            } else {
                bfVar.CD(1102187570);
                bfVar.Z(false);
            }
            S(str2, str, strQ, bfVar, iBC & 112);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h98.r((Object) b1Var, (Object) str, z, i, (byte) 27);
        }
    }

    public static final void J(List list, List list2, p69.g gVar, p69.b bVar, p69.g gVar2, j6.w wVar, j6.w wVar2, p69.j jVar, h9.m mVar, int i, int i24) {
        p69.j jVar2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1346570787);
        int iGW = g51.d.GW(bfVar, jVar, i, i24, g51.d.DM(bfVar, wVar2, i, i24, g51.d.CT(bfVar, wVar, i, g51.d.GJ(bfVar, gVar2, i, g51.d.GF(bfVar, bVar, i, g51.d.GB(bfVar, gVar, i, g51.d.H7(bfVar, list2, i, g51.d.H4(bfVar, list, i, i))))))));
        if (g51.d.JB(bfVar, iGW)) {
            p69.j jVar3 = jVar;
            if ((i24 & 128) != 0) {
                i9.d dVar = j77.fg.C;
                jVar3 = dVar;
                if (dVar == null) {
                    i9.d dVar2 = new i9.d(1337513209, new k07.r((byte) 3), false);
                    j77.fg.C = dVar2;
                    jVar3 = dVar2;
                }
            }
            byte b = 9;
            e4.h.B(wVar2, new e4.m(8.0f, true, new f62.bs(b)), new e4.m(8.0f, true, new f62.bs(b)), null, 0, 0, i9.k.G(-1420126056, new d55.g0((Object) list, (Object) wVar, (Object) bVar, (Object) jVar3, (Object) list2, (Object) gVar, (Object) gVar2, (byte) 29), bfVar), bfVar, ((iGW >> 18) & 14) | 1573296, 56);
            jVar2 = jVar3;
        } else {
            bfVar.C4();
            jVar2 = jVar;
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d93.f(list, list2, gVar, bVar, gVar2, wVar, wVar2, jVar2, i, i24);
        }
    }

    public static final void K(int i, h9.m mVar, j6.w wVar, String str, String str2, String str3, String str4, p69.b bVar) {
        j6.w wVarC;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1385602127);
        int iD5 = g51.d.D5(bfVar, wVar, i, 0, g51.d.GJ(bfVar, bVar, i, g51.d.BT(bfVar, str4, i, g51.d.BB(bfVar, str3, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i))))));
        if (g51.d.J5(bfVar, iD5)) {
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVarB = n4.bs.B(j93.b4.D(bfVar).W.B.J, 0L, 0L, null, null, null, null, 0L, null, null, 0, 0, 0L, null, null, null, 66305, 2, 10485759);
            j93.b4.B.getClass();
            f3.l lVar = j93.b3.J;
            j6.w wVarK = d5.t.K(k0.l.D(k51.cx.C(wVar, lVar, null, bfVar, (iD5 >> 15) & 14, 2), lVar), j93.b4.B(bfVar).B.B3(), k3.k.C);
            j6.s sVar = j6.s.CF;
            if (bVar != null) {
                bfVar.CD(123798402);
                bfVar.Z(false);
                wVarC = k56.cr.N(sVar, false, str4, new n1.r(6), null, bVar, 9);
            } else {
                bfVar.CD(123801492);
                wVarC = n1.x.C(sVar, true, (p69.g) g51.r.C(bfVar, false, new d50.v((byte) 19)));
                bfVar.Z(false);
            }
            g51.h.B(bfVar, e4.q.B6(wVarK.TS(wVarC), 14.0f), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            h0.kt.C(str, null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, iD5 & 14, 0, 131066);
            g51.h.B(bfVar, sVar, e4.dc.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), j6.c.JX, bfVar, 6));
            h0.kt.C(str2, new e4.cj(1.0f, false), j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVarB, bfVar, (iD5 >> 3) & 14, 0, 131064);
            if (bVar != null) {
                bfVar.CD(984041310);
                g51.h.B(bfVar, e4.dn.K(sVar, j93.d9.B(bsVarB, bfVar)), e4.z.D(j6.c.CK, false));
                g98.j.C(g98.d.F.BM, null, g98.l.CH, bsVarB, null, j93.b4.B(bfVar).B.BQ(), bfVar, 432, 16);
                bfVar.Z(true);
                bfVar.Z(false);
            } else {
                bfVar.CD(984374777);
                bfVar.Z(false);
            }
            bfVar.Z(true);
            if (str3 != null) {
                bfVar.CD(1876626267);
                h0.kt.C(str3, null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, (iD5 >> 6) & 14, 0, 131066);
            } else {
                bfVar.CD(1876720445);
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d81.b1(str, str2, str3, str4, bVar, wVar, i);
        }
    }

    public static final void L(f0.b8 b8Var, j6.w wVar, int i, boolean z, i9.d dVar, h9.m mVar, int i24, int i39) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-697166499);
        int iGJ = g51.d.GJ(bfVar, dVar, i24, g51.d.C6(bfVar, z, i24, i39, g51.d.BL(bfVar, i, i24, i39, g51.d.B5(bfVar, wVar, i24, i39, g51.d.F(bfVar, b8Var, i24, i24)))));
        if (g51.d.J8(bfVar, iGJ)) {
            if ((i39 & 4) != 0) {
                i = 0;
            }
            e4.q.B(wVar, null, false, i9.k.G(215996083, new f09.bs((Object) b8Var, z, i, (Object) dVar, (byte) 8), bfVar), bfVar, ((iGJ >> 3) & 14) | 3072, 6);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d71.mm(b8Var, wVar, i, z, dVar, i24, i39);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0077  */
    public static final void M(String str, k14.b bVar, p69.g gVar, boolean z, String str2, p69.g gVar2, p69.g gVar3, k14.v vVar, p69.b bVar2, p69.g gVar4, p69.j jVar, p69.b bVar3, j6.w wVar, h9.m mVar, int i, int i24) {
        boolean z8;
        String strB6;
        List list;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2021398777);
        int iH1 = g51.d.H1(bfVar, gVar4, i, g51.d.GX(bfVar, bVar2, i, g51.d.HT(bfVar, vVar, i, g51.d.GQ(bfVar, gVar3, i, g51.d.GM(bfVar, gVar2, i, g51.d.CB(bfVar, str2, i, g51.d.BV(bfVar, z, i, g51.d.GB(bfVar, gVar, i, g51.d.V(bfVar, bVar, i, g51.d.F(bfVar, str, i, i))))))))));
        int iG7 = g51.d.G7(bfVar, bVar3, i24, g51.d.G5(bfVar, jVar, i24, i24));
        if ((i24 & 384) == 0) {
            iG7 |= bfVar.L(wVar) ? 256 : 128;
        }
        if ((306783379 & iH1) == 306783378) {
            z8 = (iG7 & 147) != 146;
        }
        if (bfVar.C1(z8, iH1 & 1)) {
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV2);
            }
            h9.c6 c6Var2 = (h9.c6) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV3);
            }
            h9.c6 c6Var3 = (h9.c6) objBV3;
            String str3 = null;
            if (str2 != null && bVar.D.contains(str2)) {
                str3 = str2;
            }
            String str4 = str3;
            if (str3 == null) {
                str4 = bVar.C;
            }
            k14.v vVar2 = null;
            if (z && str4 == null) {
                vVar2 = vVar;
            }
            k14.r rVar = vVar2 instanceof k14.r ? (k14.r) vVar2 : null;
            if (rVar != null && (list = rVar.B) != null) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        strB6 = null;
                        break;
                    }
                    strB6 = bj.B6(bVar, (String) it.next());
                } while (strB6 == null);
            } else {
                strB6 = null;
                break;
            }
            if (strB6 == null || !bVar.D.contains(strB6)) {
                strB6 = null;
            }
            if (z) {
                bfVar.CD(-1238968349);
                h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, g51.r.D(iH1, 536870944), new j77.n(gVar4, bVar, (byte) 21)));
            } else {
                bfVar.CD(246806011);
            }
            byte b = 0;
            bfVar.Z(false);
            p69.g gVar5 = (p69.g) g51.r.C(bfVar, g51.r.D(iH1, 131104), new j80.bm((Object) gVar2, (Object) bVar, (Object) c6Var3, (byte) 27));
            p69.g gVar6 = (p69.g) g51.r.C(bfVar, g51.r.D(iH1, 1048576), new d50.d(gVar3, c6Var3, (byte) 18));
            String str5 = strB6;
            if (str4 != null) {
                str5 = str4;
            }
            int i39 = iH1 & 896;
            N(str, bVar, gVar, str5, vVar2, z, ((Boolean) c6Var3.getValue()).booleanValue(), (p69.b) g51.r.C(bfVar, false, new k14.f(c6Var, b)), gVar5, (p69.b) g51.r.C(bfVar, false, new k14.f(c6Var2, (byte) 1)), gVar6, bVar2, (p69.g) g51.r.C(bfVar, g51.r.D(iG7, 4) | bfVar.L(str3) | bfVar.L(strB6), new c70((Object) jVar, (Object) str3, (Object) strB6, (Object) c6Var3, (byte) 20)), wVar, k51.l.BH(((Boolean) c6Var.getValue()).booleanValue(), null, bfVar, 0, 30), k51.l.BH(((Boolean) c6Var2.getValue()).booleanValue(), null, bfVar, 0, 30), bVar3, bfVar, (iH1 & 14) | 817889280 | (iH1 & 112) | i39 | ((iH1 << 6) & 458752), ((iH1 >> 21) & 112) | ((iG7 << 3) & 7168) | ((iG7 << 15) & 3670016));
            if (((Boolean) c6Var.getValue()).booleanValue()) {
                bfVar.CD(-1238928031);
                String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1425f0, bfVar);
                List list2 = bVar.D;
                if (str4 != null) {
                    strB6 = str4;
                }
                C(strS, list2, gVar, strB6, gVar5, (p69.b) g51.r.C(bfVar, false, new k14.f(c6Var, (byte) 2)), bfVar, i39 | 196608);
            } else {
                bfVar.CD(248115451);
            }
            bfVar.Z(false);
            if (((Boolean) c6Var2.getValue()).booleanValue()) {
                bfVar.CD(-1238921262);
                C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1425f1, bfVar), bVar.F, gVar, bVar.B, gVar6, (p69.b) g51.r.C(bfVar, false, new k14.f(c6Var2, (byte) 3)), bfVar, i39 | 196608);
            } else {
                bfVar.CD(248341627);
            }
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d64.cl(str, bVar, gVar, z, str2, gVar2, gVar3, vVar, bVar2, gVar4, jVar, bVar3, wVar, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:89:0x042e  */
    public static final void N(String str, k14.b bVar, p69.g gVar, String str2, k14.v vVar, boolean z, boolean z8, p69.b bVar2, p69.g gVar2, p69.b bVar3, p69.g gVar3, p69.b bVar4, p69.g gVar4, j6.w wVar, j6.w wVar2, j6.w wVar3, p69.b bVar5, h9.m mVar, int i, int i24) {
        boolean z10;
        boolean z11;
        j6.s sVar = j6.s.CF;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1309456834);
        int iH1 = g51.d.H1(bfVar, bVar3, i, g51.d.GX(bfVar, gVar2, i, g51.d.GT(bfVar, bVar2, i, g51.d.DC(bfVar, z8, i, g51.d.CV(bfVar, z, i, g51.d.HJ(bfVar, vVar, i, g51.d.BT(bfVar, str2, i, g51.d.GB(bfVar, gVar, i, g51.d.V(bfVar, bVar, i, g51.d.F(bfVar, str, i, i))))))))));
        int iGB = g51.d.GB(bfVar, gVar4, i24, g51.d.G7(bfVar, bVar4, i24, g51.d.G5(bfVar, gVar3, i24, i24)));
        if ((i24 & 3072) == 0) {
            iGB |= bfVar.L(wVar) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            iGB |= bfVar.L(wVar2) ? 16384 : 8192;
        }
        if ((196608 & i24) == 0) {
            iGB |= bfVar.L(wVar3) ? 131072 : 65536;
        }
        if ((1572864 & i24) == 0) {
            iGB |= bfVar.N(bVar5) ? 1048576 : 524288;
        }
        if ((306783379 & iH1) == 306783378) {
            z10 = (599187 & iGB) != 599186;
        }
        if (bfVar.C1(z10, iH1 & 1)) {
            k51.bz bzVarK = k51.c0.K(bfVar);
            String str3 = bVar.B;
            String str4 = bVar.G;
            if (!z || str2 == null) {
                str4 = null;
            }
            j93.b3 b3Var = j93.b4.B;
            int i39 = 0;
            n4.bs bsVarB = n4.bs.B(j93.b4.D(bfVar).W.B.P, j93.b4.B(bfVar).B.DR(), 0L, null, null, null, null, 0L, null, null, 0, 0, 0L, null, null, null, 0, 0, 16777214);
            byte b = 9;
            byte b44 = 1;
            e4.m mVar2 = new e4.m(12.0f, true, new f62.bs(b));
            j6.w wVarH = e4.dn.H(wVar, 1.0f);
            j93.b4.B.getClass();
            j6.w wVarB6 = e4.q.B6(g87.f.C(wVarH, j93.b3.N, false, j93.b4.B(bfVar).B.BK(), 0L, 0.0f, bfVar, 384, 24), 16.0f);
            j6.k kVar = j6.c.K1;
            g51.h.B(bfVar, wVarB6, e4.b5.B(mVar2, kVar, bfVar, 6));
            g51.h.B(bfVar, sVar, e4.dc.B(new e4.m(8.0f, true, new f62.bs(b)), j6.c.JZ, bfVar, 54));
            j6.l lVar = j6.c.JX;
            byte b56 = 0;
            g51.h.B(bfVar, e4.dn.K(new e4.f0(lVar), ((o6.h) h0.ct.N(j93.d9.B(bsVarB, bfVar), new o6.h(36.0f))).CF), e4.z.D(j6.c.CK, false));
            g98.j.D(g98.d.F.FN, null, null, g98.l.CJ, j93.b4.B(bfVar).B.DR(), bfVar, 3120, 4);
            bfVar.Z(true);
            if (1.0f <= 0.0d) {
                e5.b.B("invalid weight; must be greater than zero");
            }
            g51.h.B(bfVar, new e4.cj(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), e4.b5.B(e4.q.D, kVar, bfVar, 0));
            i9.d dVar = j77.fg.B;
            if (dVar == null) {
                dVar = new i9.d(1675678830, new k07.r((byte) 2), false);
                j77.fg.B = dVar;
            }
            f04.f2.R(str, dVar, n1.x.C(sVar, true, (p69.g) g51.r.C(bfVar, false, new k14.d((byte) 3))), null, bsVarB, 3, 0.0f, bfVar, (iH1 & 14) | 196656, 72);
            if (str4 == null) {
                bfVar.CD(1206727183);
                int i100 = R.string._0_resource_name_obfuscated_res_0x7f1425ef;
                if (z) {
                    i100 = R.string._0_resource_name_obfuscated_res_0x7f1425f1;
                    if (str3 != null) {
                        i100 = R.string._0_resource_name_obfuscated_res_0x7f1425f2;
                        if (str2 == null) {
                            i100 = R.string._0_resource_name_obfuscated_res_0x7f1425f0;
                        }
                    }
                }
                h0.kt.C(g35.f.S(i100, bfVar), n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar, g51.r.D(iH1, 1048576), new k14.c(b44, z8))), j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 0, 131064);
                bfVar.Z(false);
            } else {
                bfVar.CD(1207558448);
                bfVar.Z(false);
            }
            bfVar.Z(true);
            if (bVar5 != null) {
                bfVar.CD(1417803995);
                g86.cl.J((iGB >> 18) & 14, 60, bfVar, new e4.f0(lVar), null, null, bVar5, false, false);
            } else {
                bfVar.CD(1002330650);
            }
            bfVar.Z(false);
            bfVar.Z(true);
            if (str3 == null && str2 == null) {
                bfVar.CD(944070646);
                bfVar.Z(false);
            } else {
                bfVar.CD(307511139);
                T(i9.k.G(-185065225, new bq3(str3, bVar, gVar, bVar3, wVar3, bzVarK, str2, vVar, bVar2, wVar2), bfVar), bfVar, 6);
                bfVar.Z(false);
            }
            if (str3 == null) {
                bfVar.CD(944116371);
                List listBS = p52.b2.BS(p52.b2.CZ(p52.v.V(j77.fc.B6(bVar.F, f07.b5.B8(bfVar).C())), bVar.F));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listBS) {
                    if (!p70.q.H((String) obj, str2)) {
                        arrayList.add(obj);
                    }
                }
                J(p52.b2.DJ(arrayList, 4), bVar.F, gVar, bVar3, gVar3, wVar3, k51.c0.G(sVar, bzVarK, bfVar, 6), null, bfVar, (iH1 & 896) | ((iH1 >> 18) & 7168) | (57344 & (iGB << 12)) | (iGB & 458752), 128);
                bfVar.Z(false);
            } else if (str2 == null) {
                bfVar.CD(944530159);
                int i101 = iH1 >> 12;
                J(p52.b2.DJ(bVar.D, 4), bVar.D, gVar, bVar2, gVar2, wVar2, k51.c0.G(sVar, bzVarK, bfVar, 6), i9.k.G(2081089287, new j88.b(vVar, bVar4, (byte) 19), bfVar), bfVar, (iH1 & 896) | 12582912 | (i101 & 7168) | (57344 & i101) | ((iGB << 3) & 458752), 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(944813654);
                bfVar.Z(false);
            }
            if (str4 == null || str3 == null) {
                bfVar.CD(945193590);
                bfVar.Z(false);
            } else {
                bfVar.CD(944989548);
                i39 = 0;
                h0.kt.D(n4.m.B(str4, new n4.bh(0L, 0L, (n8.b2) null, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, new o1.c(str3), 0L, (o5.n) null, (k3.c0) null, 64511)), n1.x.C(e4.dn.H(sVar, 1.0f), false, (p69.g) g51.r.C(bfVar, g51.r.D(iH1, 1048576), new k14.c(b56, z8))), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, bsVarB, bfVar, 0, 0, 262140);
                bfVar.Z(false);
            }
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1425ed, bfVar);
            if (z && str3 != null) {
                z11 = str2 != null;
            }
            g86.w.C(strS, k51.ft.G(e4.dn.H(sVar, 1.0f), null, 3), z11, null, null, null, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1425ee, bfVar), null, null, 0, null, null, null, (p69.b) g51.r.C(bfVar, bfVar.L(str3) | g51.r.D(iH1, 2048) | g51.r.D(iGB, 256), new f15.k8(str3, str2, gVar4)), bfVar, 0, i39, 8120);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f16.h8(str, bVar, gVar, str2, vVar, z, z8, bVar2, gVar2, bVar3, gVar3, bVar4, gVar4, wVar, wVar2, wVar3, bVar5, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x011e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0143  */
    public static final void P(final Integer num, final k59.cw cwVar, int i, int i24, final l04.cp cpVar, final l02.c3 c3Var, final boolean z, final boolean z8, final k59.b6 b6Var, final List list, final k59.fq fqVar, final k59.bm bmVar, final k58.b3 b3Var, final l07.g gVar, final p69.m mVar, final i9.d dVar, final i9.d dVar2, final k41.n nVar, l02.fv fvVar, final p69.b bVar, final p69.b bVar2, boolean z10, final d3.bf bfVar, final k59.gh ghVar, boolean z11, final boolean z12, boolean z13, boolean z14, final h11.c cVar, final j6.w wVar, final boolean z15, final k59.fm fmVar, h9.bf bfVar2, int i39) {
        boolean z16;
        boolean z17;
        float f;
        h2.bc_ bc_Var = c3Var.B;
        final byte b = 0;
        if (num == null || cwVar == null) {
            bfVar2.CD(-405355966);
            bfVar2.Z(false);
            return;
        }
        h2.bs bsVar = cwVar.C;
        h2.x xVar = cwVar.B;
        bfVar2.CD(-420309126);
        boolean z18 = num.intValue() == i;
        String str = cpVar.C;
        if (str == null) {
            str = null;
        }
        h9.c6 c6VarBS = h9.j.BS(str, bfVar2);
        final int iC = l02.g.C(xVar.D());
        final boolean z19 = false;
        if (z18 && z10 && iC == 2 && gVar == null) {
            z19 = true;
        }
        if (fvVar == null || iC != 3 || !bsVar.H.isEmpty()) {
            fvVar = null;
        }
        final float f22 = bsVar.C;
        String str2 = cpVar.C;
        c40 c40Var = c3Var.S;
        boolean zL = bfVar2.L(str2 != null ? new l04.fk(str2) : null);
        if (((i39 & 3670016) ^ 1572864) <= 1048576 || !bfVar2.M(z)) {
            z16 = (i39 & 1572864) == 1048576;
        }
        boolean zL2 = bfVar2.L(c40Var) | z16 | zL;
        Object objBV = bfVar2.BV();
        Object obj = h9.l.B;
        if (zL2 || objBV == obj) {
            objBV = new b50(str2, z, c40Var);
            bfVar2.CQ(objBV);
        }
        p69.g gVar2 = (p69.g) objBV;
        bfVar2.C8(-1121876603, xVar);
        Object objBV2 = bfVar2.BV();
        Object obj2 = objBV2;
        if (objBV2 == obj) {
            boolean[] zArr = {false};
            bfVar2.CQ(zArr);
            obj2 = zArr;
        }
        boolean[] zArr2 = (boolean[]) obj2;
        Object objBV3 = bfVar2.BV();
        Object obj3 = objBV3;
        if (objBV3 == obj) {
            boolean[] zArr3 = {false};
            bfVar2.CQ(zArr3);
            obj3 = zArr3;
        }
        boolean[] zArr4 = (boolean[]) obj3;
        k1.p pVar = (k1.p) bfVar2.Q(m4.cm.J);
        l4.c cVar2 = (l4.c) bfVar2.Q(m4.cm.M);
        h9.j.R((p69.b) g51.r.C(bfVar2, bfVar2.M(z18) | bfVar2.N(zArr4) | bfVar2.N(zArr2) | bfVar2.N(cVar2) | bfVar2.N(cpVar) | bfVar2.N(pVar), new wl(z18, (Object) zArr4, (Object) zArr2, (Object) cVar2, (Object) cpVar, (Object) pVar, (byte) 26)), bfVar2);
        Boolean boolValueOf = Boolean.valueOf(z18);
        boolean zM = bfVar2.M(z18);
        if (((i39 & 112) ^ 48) <= 32 || !bfVar2.N(cwVar)) {
            z17 = (i39 & 48) == 32;
        }
        h9.j.L(bfVar2, boolValueOf, (p69.j) g51.r.C(bfVar2, z17 | zM, new p3(z18, (Object) cwVar, (byte) 3)));
        boolean zL3 = bfVar2.L(gVar);
        Object objBV4 = bfVar2.BV();
        if (zL3 || objBV4 == obj) {
            if (z14) {
                f = gVar == null ? 0.0f : 1.0f;
            }
            objBV4 = d3.h.B(f);
            bfVar2.CQ(objBV4);
        }
        final d3.g gVar3 = (d3.g) objBV4;
        h9.j.L(bfVar2, gVar3, (p69.j) g51.r.C(bfVar2, bfVar2.N(gVar3), new e29.c9(gVar3, (byte) 14)));
        boolean zL4 = bfVar2.L(gVar3);
        Object objBV5 = bfVar2.BV();
        if (zL4 || objBV5 == obj) {
            objBV5 = h9.dl.C(new e52.gg(gVar3, (byte) 15));
            bfVar2.CQ(objBV5);
        }
        final h9.dq dqVar = (h9.dq) objBV5;
        final boolean zBooleanValue = ((Boolean) k59.k4.D(Boolean.valueOf(z12), z13, bfVar2)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) k59.k4.D(Boolean.valueOf(z12), !z18, bfVar2)).booleanValue();
        if (num.intValue() != i24) {
            l02.dl dlVar = c3Var.D;
            h2.bc_ bc_Var2 = dlVar.B;
            if (!dlVar.Q() || bc_Var2 == bc_Var) {
                bc_Var2 = null;
            }
            bc_Var = bc_Var2;
            if (!zBooleanValue2) {
                bc_Var = null;
            }
        }
        j6.w wVar2 = j6.s.CF;
        j6.w wVarR = d5.t.R(k1.d.F(k1.d.N(j6.b.F(e4.dn.F(wVar2, 1.0f), z18 ? 1.0f : 0.0f), (p69.g) g51.r.C(bfVar2, bfVar2.N(zArr2), new f15.bm(zArr2, (byte) 13))), (p69.g) g51.r.C(bfVar2, bfVar2.M(z18), new k14.c((byte) 5, z18))));
        if (!z18) {
            wVar2 = k56.d3.B;
        }
        g51.h.B(bfVar2, wVarR.TS(wVar2), e4.z.D(j6.c.CF, false));
        final h2.bc_ bc_Var3 = bc_Var;
        final boolean z20 = z18;
        final l02.fv fvVar2 = fvVar;
        h9.j.C(k59.cd.B.B(gVar2), i9.k.G(976055096, new p69.j() { // from class: k59.h0
            @Override // p69.j
            public final Object invoke(Object obj4, Object obj5) {
                h9.m mVar2 = (h9.m) obj4;
                if (g51.d.J9(mVar2, ((Integer) obj5).intValue())) {
                    final cw cwVar2 = cwVar;
                    h2.bs bsVar2 = cwVar2.C;
                    h2.x xVar2 = cwVar2.B;
                    final l02.c3 c3Var2 = c3Var;
                    i9.d dVar3 = c3Var2.R;
                    final boolean z21 = z20;
                    if (!z21 || iC != 2 || ((Boolean) dqVar.getValue()).booleanValue()) {
                        dVar3 = null;
                    }
                    j6.w wVarF = e4.dn.F(j6.s.CF, 1.0f);
                    h2.bc_ bc_Var4 = bc_Var3;
                    j6.w wVarC = l02.dp.C(l02.q.Z(l02.q.N(wVarF, bc_Var4)), 2);
                    final l02.fv fvVar3 = fvVar2;
                    final p69.b bVar3 = bVar;
                    final float f59 = f22;
                    final h11.c cVar3 = cVar;
                    final boolean z22 = z;
                    final boolean z23 = z8;
                    final p69.b bVar4 = bVar2;
                    final i9.d dVar4 = dVar;
                    final Integer num2 = num;
                    final i9.d dVar5 = dVar2;
                    i9.d dVarG = i9.k.G(-1254159118, new p69.k() { // from class: k59.gt
                        @Override // p69.k
                        public final Object invoke(Object obj6, Object obj7, Object obj8) {
                            float fV;
                            h2.cb cbVar = (h2.cb) obj6;
                            h9.m mVar3 = (h9.m) obj7;
                            int iIntValue = ((Integer) obj8).intValue();
                            int iH4 = g51.d.H4(mVar3, cbVar, iIntValue, iIntValue);
                            if (g51.d.J6(mVar3, iH4)) {
                                l02.fv fvVar4 = fvVar3;
                                cw cwVar3 = cwVar2;
                                if (fvVar4 != null) {
                                    fV = fvVar4.V(((o6.h) bVar3.invoke()).CF, f59);
                                } else {
                                    o6.h hVar = cwVar3.F;
                                    fV = Float.NaN;
                                    if (hVar != null) {
                                        fV = hVar.CF;
                                    }
                                }
                                h11.c cVar4 = cVar3;
                                l02.f1.B(cbVar, fV, null, cVar4 != null, false, i9.k.G(-2006378386, new e41.q(c3Var2, z21, z22, z23, cwVar3, bVar4, cVar4, cbVar, dVar4, num2, dVar5), mVar3), mVar3, (iH4 & 14) | 196608, 10);
                            } else {
                                ((h9.bf) mVar3).C4();
                            }
                            return p51.b2.B;
                        }
                    }, mVar2);
                    fm fmVar2 = fmVar;
                    boolean z24 = z15;
                    final boolean z25 = z12;
                    boolean z26 = zBooleanValue;
                    boolean z27 = z19;
                    b6 b6Var2 = b6Var;
                    final fq fqVar2 = fqVar;
                    final List list2 = list;
                    k41.n nVar2 = nVar;
                    final p69.m mVar3 = mVar;
                    d3.bf bfVar3 = bfVar;
                    bm bmVar2 = bmVar;
                    final k58.b3 b3Var2 = b3Var;
                    i9.d dVarG2 = i9.k.G(1912192243, new f20.cf(cwVar2, fmVar2, z21, z24, fvVar3, c3Var2, z25, z26, bVar4, z27, dVar4, num2, b6Var2, fqVar2, list2, nVar2, dVar5, mVar3, bfVar3, bmVar2, b3Var2), mVar2);
                    final l07.g gVar4 = gVar;
                    final j6.w wVar3 = wVar;
                    final d3.g gVar5 = gVar3;
                    final l04.cp cpVar2 = cpVar;
                    h2.h.C(bsVar2, xVar2, dVarG, dVarG2, wVarC, i9.k.G(-345039627, new p69.k() { // from class: k59.gv
                        @Override // p69.k
                        public final Object invoke(Object obj6, Object obj7, Object obj8) {
                            h2.cb cbVar = (h2.cb) obj6;
                            h9.m mVar4 = (h9.m) obj7;
                            int iIntValue = ((Integer) obj8).intValue();
                            int iH4 = g51.d.H4(mVar4, cbVar, iIntValue, iIntValue);
                            if (g51.d.J6(mVar4, iH4)) {
                                l02.fv fvVar4 = fvVar3;
                                l02.f1.B(cbVar, fvVar4 != null ? fvVar4.B0(((o6.h) bVar3.invoke()).CF, f59) : Float.NaN, null, false, false, i9.k.G(-1097258895, new e99.dk(z21, gVar4, fqVar2, list2, wVar3, gVar5, cbVar, mVar3, cpVar2, b3Var2, dVar4, num2, z25, c3Var2, dVar5), mVar4), mVar4, (iH4 & 14) | 196608, 14);
                            } else {
                                ((h9.bf) mVar4).C4();
                            }
                            return p51.b2.B;
                        }
                    }, mVar2), dVar3, bc_Var4, mVar2, 200064);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return p51.b2.B;
            }
        }, bfVar2), bfVar2, 56);
        final byte b44 = 1;
        if (z18 && fvVar != null && p70.q.H(xVar.C(), xVar.D())) {
            bfVar2.CD(2064002356);
            bfVar2.C8(1036412710, fvVar);
            l02.fv fvVar3 = fvVar;
            fvVar3.F(((o6.h) bVar.invoke()).CF, f22, null, (p69.g) g51.r.C(bfVar2, bfVar2.N(ghVar), new p69.g() { // from class: k59.h1
                @Override // p69.g
                public final Object invoke(Object obj4) {
                    byte b56 = b;
                    p51.b2 b2Var = p51.b2.B;
                    gh ghVar2 = ghVar;
                    l02.z zVar = (l02.z) obj4;
                    switch (b56) {
                        case 0:
                            j77.fg.BN(ghVar2, zVar);
                            break;
                        default:
                            j77.fg.BN(ghVar2, zVar);
                            break;
                    }
                    return b2Var;
                }
            }), (p69.b) g51.r.C(bfVar2, bfVar2.L(c6VarBS), new k59.gj(c6VarBS, b44)), bfVar2, 0);
            if (gVar != null || z11) {
                bfVar2.CD(1036420903);
                fvVar3.G(((o6.h) bVar.invoke()).CF, f22, null, (p69.g) g51.r.C(bfVar2, bfVar2.N(ghVar), new p69.g() { // from class: k59.h1
                    @Override // p69.g
                    public final Object invoke(Object obj4) {
                        byte b56 = b44;
                        p51.b2 b2Var = p51.b2.B;
                        gh ghVar2 = ghVar;
                        l02.z zVar = (l02.z) obj4;
                        switch (b56) {
                            case 0:
                                j77.fg.BN(ghVar2, zVar);
                                break;
                            default:
                                j77.fg.BN(ghVar2, zVar);
                                break;
                        }
                        return b2Var;
                    }
                }), (p69.b) g51.r.C(bfVar2, bfVar2.L(c6VarBS), new k59.gj(c6VarBS, (byte) 2)), bfVar2, 0);
            } else {
                bfVar2.CD(2064383594);
            }
            bfVar2.Z(false);
            bfVar2.Z(false);
            bfVar2.Z(false);
        } else {
            bfVar2.CD(2064423274);
            bfVar2.Z(false);
        }
        h0.ct.B5(bfVar2, true, false, false);
    }

    public static final void Q(p69.b bVar, j6.w wVar, n4.bs bsVar, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-141123540);
        j6.w wVar2 = wVar;
        n4.bs bsVar2 = bsVar;
        int iBH = g51.d.BH(bfVar, bsVar2, i, i24, g51.d.B5(bfVar, wVar2, i, i24, g51.d.G5(bfVar, bVar, i, i)));
        if (g51.d.JF(bfVar, iBH)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 2) != 0) {
                    wVar2 = j6.s.CF;
                }
                if ((i24 & 4) != 0) {
                    bsVar2 = (n4.bs) bfVar.Q(h0.kt.B);
                    iBH &= -897;
                }
            } else {
                bfVar.C4();
                if ((i24 & 4) != 0) {
                    iBH &= -897;
                }
            }
            n4.bs bsVar3 = bsVar2;
            bfVar.B0();
            p69.g gVarBX = BX(bVar, bfVar, iBH & 14);
            n4.bh bhVar = null;
            n4.l lVarC = k67.f0.C(R.string._0_resource_name_obfuscated_res_0x7f141226, p52.b9.CF, new n4.bp(bhVar, bhVar, 15), new CharSequence[0], bfVar, 432, 0);
            boolean zL = bfVar.L(lVarC) | bfVar.L(gVarBX);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = lVarC.K(new j84.r4(gVarBX, (byte) 6));
                bfVar.CQ(objBV);
            }
            h0.kt.D((n4.l) objBV, wVar2, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, bsVar3, bfVar, iBH & 112, (iBH << 18) & 234881024, 262140);
            bfVar = bfVar;
            bsVar2 = bsVar3;
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h03.d0(bVar, (Object) wVar2, (Object) bsVar2, i, i24, (byte) 21);
        }
    }

    /* JADX WARN: Code duplicated, block: B:354:0x0412  */
    /* JADX WARN: Code duplicated, block: B:363:0x0424  */
    /* JADX WARN: Code duplicated, block: B:381:0x0475  */
    /* JADX WARN: Code duplicated, block: B:386:0x0487  */
    /* JADX WARN: Code duplicated, block: B:399:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:410:0x0535  */
    /* JADX WARN: Code duplicated, block: B:417:0x0545  */
    /* JADX WARN: Code duplicated, block: B:460:0x0694  */
    /* JADX WARN: Code duplicated, block: B:482:0x06e0  */
    public static final void R(final String str, final k09.p pVar, final nf nfVar, final String str2, final List list, final c91.c1 c1Var, final boolean z, final ArrayList arrayList, final p69.g gVar, final j6.w wVar, final boolean z8, final boolean z10, final boolean z11, final int i, final boolean z12, final int i24, final boolean z13, final String str3, final List list2, final k21.c2 c2Var, final p69.j jVar, final float f, final boolean z14, final p69.k kVar, final p69.k kVar2, final String str4, final boolean z15, final boolean z16, final p69.b bVar, final boolean z17, final boolean z18, final Integer num, final String str5, final List list3, final p69.k kVar3, final boolean z19, final boolean z20, final boolean z21, final String str6, h9.m mVar, final int i39, final int i100, final int i101, final int i102, final int i103, final int i104, final int i105) throws IOException {
        int i106;
        int i107;
        boolean z22;
        final p69.k kVar4;
        Object obj;
        boolean z23;
        Integer num2;
        final boolean z24;
        k09.r rVar;
        final boolean z25;
        final boolean z26;
        boolean zC;
        boolean z27;
        p69.k kVar5;
        i9.d dVarG;
        i9.d dVarG2;
        List list4;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1618860862);
        int iG3 = g51.d.G3(bfVar, wVar, i39, i104, g51.d.GX(bfVar, gVar, i39, g51.d.HT(bfVar, arrayList, i39, g51.d.DC(bfVar, z, i39, g51.d.CT(bfVar, c1Var, i39, g51.d.HJ(bfVar, list, i39, g51.d.C5(bfVar, str2, i39, i104, g51.d.BB(bfVar, nfVar, i39, g51.d.V(bfVar, pVar, i39, g51.d.F(bfVar, str, i39, i39))))))))));
        int i108 = i100;
        if ((i100 & 6) == 0) {
            i108 = i100 | (bfVar.M(z8) ? 4 : 2);
        }
        if ((i100 & 48) == 0) {
            i108 |= bfVar.M(z10) ? 32 : 16;
        }
        int i109 = i104 & 4096;
        if (i109 != 0) {
            i108 |= 384;
        } else if ((i100 & 384) == 0) {
            i108 |= bfVar.M(z11) ? 256 : 128;
        }
        if ((i100 & 3072) == 0) {
            i108 |= bfVar.J(i != 0 ? d2.fn.X(i) : -1) ? 2048 : 1024;
        }
        int i110 = i104 & 16384;
        if (i110 != 0) {
            i108 |= 24576;
        } else if ((i100 & 24576) == 0) {
            i108 |= bfVar.M(z12) ? 16384 : 8192;
        }
        int i111 = i104 & 32768;
        if (i111 != 0) {
            i108 |= 196608;
        } else if ((i100 & 196608) == 0) {
            i108 |= bfVar.J(i24 != 0 ? d2.fn.X(i24) : -1) ? 131072 : 65536;
        }
        int i112 = i104 & 65536;
        if (i112 != 0) {
            i108 |= 1572864;
        } else if ((i100 & 1572864) == 0) {
            i108 |= bfVar.M(z13) ? 1048576 : 524288;
        }
        int i113 = i108 | 113246208;
        if ((i100 & 805306368) == 0) {
            i113 |= bfVar.L(str3) ? 536870912 : 268435456;
        }
        int i114 = i101;
        if ((i101 & 6) == 0) {
            i114 = i101 | ((i101 & 8) == 0 ? bfVar.L(list2) : bfVar.N(list2) ? 4 : 2);
        }
        if ((i101 & 48) == 0) {
            i114 |= (i101 & 64) == 0 ? bfVar.L(c2Var) : bfVar.N(c2Var) ? 32 : 16;
        }
        int i115 = i104 & 4194304;
        if (i115 != 0) {
            i114 |= 384;
        } else if ((i101 & 384) == 0) {
            i114 |= bfVar.N(jVar) ? 256 : 128;
        }
        int i116 = i104 & 8388608;
        if (i116 != 0) {
            i114 |= 3072;
        } else if ((i101 & 3072) == 0) {
            i114 |= bfVar.H(f) ? 2048 : 1024;
        }
        int i117 = i104 & 16777216;
        if (i117 != 0) {
            i114 |= 24576;
        } else if ((i101 & 24576) == 0) {
            i114 |= bfVar.M(z14) ? 16384 : 8192;
        }
        if ((i101 & 196608) == 0) {
            i114 |= bfVar.N(kVar) ? 131072 : 65536;
        }
        int i118 = 67108864 & i104;
        if (i118 != 0) {
            i114 |= 1572864;
        } else if ((i101 & 1572864) == 0) {
            i114 |= bfVar.N(kVar2) ? 1048576 : 524288;
        }
        int i119 = 134217728 & i104;
        if (i119 != 0) {
            i114 |= 12582912;
        } else if ((i101 & 12582912) == 0) {
            i114 |= bfVar.L(str4) ? 8388608 : 4194304;
        }
        int i120 = i104 & 268435456;
        if (i120 != 0) {
            i114 |= 100663296;
        } else if ((i101 & 100663296) == 0) {
            i114 |= bfVar.M(z15) ? 67108864 : 33554432;
        }
        int i121 = i104 & 536870912;
        if (i121 != 0) {
            i114 |= 805306368;
        } else if ((i101 & 805306368) == 0) {
            i114 |= bfVar.M(z16) ? 536870912 : 268435456;
        }
        int i122 = i104 & 1073741824;
        if (i122 != 0) {
            i106 = i102 | 6;
        } else {
            i106 = i102;
            if ((i102 & 6) == 0) {
                i106 = i102 | (bfVar.N(bVar) ? 4 : 2);
            }
        }
        int i123 = i105 & 1;
        if (i123 != 0) {
            i106 |= 48;
        } else if ((i102 & 48) == 0) {
            i106 |= bfVar.M(z17) ? 32 : 16;
        }
        int i124 = i105 & 2;
        if (i124 != 0) {
            i106 |= 384;
        } else if ((i102 & 384) == 0) {
            i106 |= bfVar.M(z18) ? 256 : 128;
        }
        int i125 = i105 & 4;
        if (i125 != 0) {
            i106 |= 3072;
        } else if ((i102 & 3072) == 0) {
            i106 |= bfVar.L(num) ? 2048 : 1024;
        }
        int i126 = i105 & 8;
        if (i126 != 0) {
            i106 |= 24576;
        } else if ((i102 & 24576) == 0) {
            i106 |= bfVar.L(str5) ? 16384 : 8192;
        }
        int i127 = i105 & 16;
        if (i127 != 0) {
            i106 |= 196608;
        } else if ((i102 & 196608) == 0) {
            i106 |= (262144 & i102) == 0 ? bfVar.L(list3) : bfVar.N(list3) ? 131072 : 65536;
        }
        int i128 = i105 & 32;
        if (i128 != 0) {
            i106 |= 1572864;
        } else if ((i102 & 1572864) == 0) {
            i106 |= bfVar.N(kVar3) ? 1048576 : 524288;
        }
        if ((i102 & 12582912) == 0) {
            i106 |= bfVar.M(z19) ? 8388608 : 4194304;
        }
        if ((i102 & 100663296) == 0) {
            i106 |= bfVar.M(z20) ? 67108864 : 33554432;
        }
        int i129 = i105 & 256;
        if (i129 != 0) {
            i106 |= 805306368;
        } else if ((i102 & 805306368) == 0) {
            i106 |= !bfVar.M(z21) ? 268435456 : 536870912;
        }
        int i130 = i105 & 512;
        if (i130 != 0) {
            i107 = i103 | 6;
        } else {
            i107 = i103;
            if ((i103 & 6) == 0) {
                i107 = i103 | (bfVar.L(str6) ? 4 : 2);
            }
        }
        if (bfVar.C1(((iG3 & 306783379) == 306783378 && (i113 & 306783379) == 306783378 && (i114 & 306783379) == 306783378 && (i106 & 306783379) == 306783378 && (i107 & 3) == 2) ? false : true, iG3 & 1)) {
            bfVar.C6();
            int i131 = i39 & 1;
            List list5 = p52.b9.CF;
            if (i131 == 0 || bfVar.BC()) {
                if ((i104 & 512) != 0) {
                    wVar = j6.s.CF;
                }
                if (i109 != 0) {
                    z11 = false;
                }
                if (i110 != 0) {
                    z12 = false;
                }
                if (i111 != 0) {
                    i24 = 2;
                }
                if (i112 != 0) {
                    z13 = false;
                }
                if (i115 != 0) {
                    jVar = null;
                }
                if (i116 != 0) {
                    f = 0.0f;
                }
                if (i117 != 0) {
                    z14 = false;
                }
                if (i118 != 0) {
                    kVar2 = null;
                }
                if (i119 != 0) {
                    str4 = null;
                }
                if (i120 != 0) {
                    z15 = false;
                }
                if (i121 != 0) {
                    z16 = false;
                }
                if (i122 != 0) {
                    bVar = (p69.b) g51.r.C(bfVar, false, new k02.k((byte) 25));
                }
                if (i123 != 0) {
                    z17 = false;
                }
                if (i124 != 0) {
                    z18 = false;
                }
                if (i125 != 0) {
                    num = null;
                }
                if (i126 != 0) {
                    str5 = null;
                }
                if (i127 != 0) {
                    list3 = list5;
                }
                if (i128 != 0) {
                    kVar3 = null;
                }
                if (i129 != 0) {
                    z21 = true;
                }
                if (i130 != 0) {
                    str6 = null;
                }
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            int size = list3.size();
            if (size < 1) {
                size = 1;
            }
            final boolean z28 = size <= 1;
            c91.c1 c1Var2 = null;
            if (z20 && z28 && kVar == null && kVar3 == null) {
                c1Var2 = c1Var;
            }
            final i9.d dVarB9 = k21.cf.B9(c1Var2);
            final String strC9 = null;
            if (!z28) {
                List list6 = list3;
                if (list3.isEmpty()) {
                    list6 = null;
                }
                if (list6 != null) {
                    strC9 = p52.b2.C9(list6, "\n", null, null, new k14.d((byte) 29), 30);
                }
            } else if (dVarB9 == null) {
                strC9 = str2;
            }
            c91.c1 c1Var3 = null;
            if (z28 && dVarB9 == null) {
                c1Var3 = c1Var;
            }
            String str7 = null;
            if (z28 && dVarB9 == null) {
                str7 = str3;
            }
            List list7 = z28 ? list2 : null;
            if (list7 != null) {
                list5 = list7;
            }
            if (z) {
                z22 = z28;
            }
            final p69.k kVar6 = dVarB9;
            if (dVarB9 == null) {
                kVar6 = null;
                if (z28) {
                    kVar6 = kVar;
                }
            }
            if (z28) {
                kVar4 = kVar3;
                if (kVar != null) {
                    kVar4 = null;
                }
            } else {
                kVar4 = null;
            }
            final ArrayList arrayList2 = new ArrayList();
            final ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (((k09.k) obj2).D) {
                    arrayList2.add(obj2);
                } else {
                    arrayList3.add(obj2);
                }
            }
            if (arrayList.isEmpty()) {
                z23 = false;
                break;
            }
            int size2 = arrayList.size();
            int i132 = 0;
            do {
                if (i132 >= size2) {
                    z23 = false;
                    break;
                } else {
                    obj = arrayList.get(i132);
                    i132++;
                    z23 = true;
                }
            } while (!((k21.bt) obj).G);
            if (kVar6 != null) {
                num2 = num;
                if (z23) {
                    num2 = null;
                }
            } else {
                num2 = null;
            }
            if (arrayList3.isEmpty()) {
                z24 = bx.BV(nfVar, c1Var3, str7, list5, z22, num2);
            }
            h9.c6 c6Var = (h9.c6) j3.b.H(new Object[]{str}, (p69.b) g51.r.C(bfVar, false, new k02.k((byte) 26)), bfVar, 48);
            k21.bv bvVarC4 = j77.f7.C4(pVar, nfVar, size, str5, (p69.g) g51.r.C(bfVar, bfVar.L(c6Var), new k05.bs(c6Var, (byte) 6)), bfVar, ((iG3 >> 3) & 126) | ((i106 >> 3) & 7168));
            final n4.l lVar = bvVarC4.B;
            final String str8 = bvVarC4.C;
            Integer num3 = (Integer) c6Var.getValue();
            if (num3 != null) {
                int iIntValue = num3.intValue();
                k09.m mVar2 = pVar instanceof k09.m ? (k09.m) pVar : null;
                k09.q qVar = null;
                if (mVar2 != null && (list4 = mVar2.B) != null) {
                    qVar = (k09.q) p52.b2.C4(list4, iIntValue);
                }
                if (qVar != null) {
                    rVar = qVar.D;
                } else {
                    rVar = null;
                }
            } else {
                rVar = null;
            }
            if (rVar == null) {
                bfVar.CD(-695803428);
            } else {
                bfVar.CD(-695803427);
                k21.cg.C(rVar, (p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new k14.f(c6Var, (byte) 11)), bfVar, 0);
            }
            bfVar.Z(false);
            String strBL = k33.b1.BL(lVar.CG);
            final String strC0 = C0(strBL, arrayList2, c1Var3);
            if (!z23 && i != 3) {
                z25 = z17;
            }
            int i133 = z23 ? 3 : i;
            if (z24) {
                z26 = i133 != 3;
            }
            bfVar.C8(947424595, str);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.BH(new o6.h(0.0f));
                bfVar.CQ(objBV);
            }
            final h9.c6 c6Var2 = (h9.c6) objBV;
            bfVar.Z(false);
            bfVar.C8(947427155, str);
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(new o6.h(0.0f));
                bfVar.CQ(objBV2);
            }
            final h9.c6 c6Var3 = (h9.c6) objBV2;
            bfVar.Z(false);
            bfVar.C8(947429695, str);
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h0.ct.M(Integer.MAX_VALUE, bfVar);
            }
            final h9.cf cfVar = (h9.cf) objBV3;
            bfVar.Z(false);
            j93.b3 b3Var = j93.b4.B;
            final float fB = (j93.d9.B((n4.bs) j93.b4.D(bfVar).W.C.L, bfVar) * (z16 ? 2 : 4)) + 0.0f;
            final float fB2 = (j93.d9.B(j93.b4.D(bfVar).W.B.M, bfVar) * 2.0f) + 0.0f;
            if (kVar6 == null || str4 == null) {
                bfVar.CD(947444578);
                bfVar.Z(false);
            } else {
                bfVar.CD(947441561);
                strBL = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1426bc, new Object[]{strBL, str4}, bfVar);
                bfVar.Z(false);
            }
            boolean zD = g51.r.D(iG3, 4);
            Object objBV4 = bfVar.BV();
            if (zD || objBV4 == bsVar) {
                objBV4 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV4);
            }
            h9.c6 c6Var4 = (h9.c6) objBV4;
            if (!z11 || ((Boolean) c6Var4.getValue()).booleanValue() || z10) {
                bfVar.CD(-693812984);
                bfVar.Z(false);
                zC = false;
            } else {
                bfVar.CD(947450221);
                zC = ((m4.dt) bfVar.Q(m4.cm.X)).C();
                bfVar.Z(false);
            }
            if (zC) {
                bfVar.CD(-693792240);
                k61.h hVarBJ = k26.h.BJ(bfVar);
                h9.j.L(bfVar, str, (p69.j) g51.r.C(bfVar, bfVar.L(hVarBJ) | bfVar.L(strBL) | bfVar.L(c6Var4), new bl1(hVarBJ, strBL, c6Var4, (byte) 7)));
                bfVar.Z(false);
            } else {
                bfVar.CD(-693619260);
                bfVar.Z(false);
            }
            float f22 = z23 ? 10000.0f : ((o6.h) c6Var2.getValue()).CF;
            float f59 = 0.0f;
            if (z18 && z17 && z15) {
                f59 = ((o6.h) c6Var3.getValue()).CF;
            }
            if (z15) {
                z27 = z16 ? false : true;
            }
            boolean z29 = false;
            if (z17 && z15) {
                bfVar.CD(947483765);
                z29 = cfVar.N() > ((o6.d) bfVar.Q(m4.cm.H)).BX((fB + fB2) + 0.0f);
                bfVar.Z(false);
            } else {
                bfVar.CD(-692773120);
                bfVar.Z(false);
            }
            boolean z30 = kVar4 != null;
            boolean z31 = dVarB9 != null;
            boolean z32 = str6 == null;
            if (kVar2 == null || kVar6 == null) {
                kVar5 = null;
            } else {
                kVar5 = kVar2;
                if (!z26) {
                    kVar5 = null;
                }
            }
            if (kVar5 == null) {
                bfVar.CD(-692191649);
                bfVar.Z(false);
                dVarG = null;
            } else {
                bfVar.CD(-692191648);
                dVarG = i9.k.G(2113495643, new d71.lv(kVar5, (byte) 12), bfVar);
                bfVar.Z(false);
            }
            if (z24) {
                bfVar.CD(-692089317);
                final String str9 = str7;
                final c91.c1 c1Var4 = c1Var3;
                final List list8 = list5;
                final Integer num4 = num2;
                final boolean z33 = z22;
                dVarG2 = i9.k.G(93355630, new p69.k() { // from class: k21.s
                    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
                    @Override // p69.k
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        boolean z34;
                        h9.m mVar3 = (h9.m) obj4;
                        int iIntValue2 = ((Integer) obj5).intValue();
                        h9.bf bfVar2 = (h9.bf) mVar3;
                        if (bfVar2.C1((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                            boolean z35 = false;
                            if (z19 && !arrayList2.isEmpty()) {
                                z35 = true;
                            }
                            c2 c2Var2 = z28 ? c2Var : null;
                            if (dVarB9 == null) {
                                z34 = i == 3;
                            }
                            j6.w wVarH = dn.H(j6.s.CF, 1.0f);
                            h9.c6 c6Var5 = c6Var2;
                            p69.g gVar2 = (p69.g) g51.r.C(bfVar2, bfVar2.L(c6Var5), new k05.bs(c6Var5, (byte) 7));
                            h9.c6 c6Var6 = c6Var3;
                            cf.V(arrayList3, nfVar, c1Var4, z33, wVarH, str9, list8, c2Var2, z25, gVar2, (p69.g) g51.r.C(bfVar2, bfVar2.L(c6Var6), new k05.bs(c6Var6, (byte) 8)), num4, null, z35, z34, bfVar2, 24576, 0, 73728);
                        } else {
                            bfVar2.C4();
                        }
                        return p51.b2.B;
                    }
                }, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-691089784);
                bfVar.Z(false);
                dVarG2 = null;
            }
            final boolean z34 = z15;
            final p69.b bVar2 = bVar;
            final p69.k kVar7 = kVar2;
            int i134 = iG3 >> 15;
            int i135 = i114 >> 6;
            cf.B4(str, strBL, arrayList, gVar, wVar, z8, z32, str6, i133, f22, f59, i24, z13, dVarG2, dVarG, jVar, z27, z29, z12, z30, z31, f, z14, z21, null, i9.k.G(1106804019, new p69.l() { // from class: k21.t
                /* JADX WARN: Code duplicated, block: B:18:0x0057  */
                /* JADX WARN: Code duplicated, block: B:9:0x0044  */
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
                @Override // p69.l
                public final Object invoke(Object obj3, Object obj4, Object obj5, Object obj6) {
                    boolean z35;
                    j6.w wVar2;
                    j6.w wVarC;
                    e4.b7 b7Var = (e4.b7) obj3;
                    j6.w wVar3 = (j6.w) obj4;
                    h9.m mVar3 = (h9.m) obj5;
                    int iIntValue2 = ((Integer) obj6).intValue();
                    int iV = g51.d.V(mVar3, wVar3, iIntValue2, g51.d.F(mVar3, b7Var, iIntValue2, iIntValue2));
                    if (g51.d.JF(mVar3, iV)) {
                        h9.bf bfVar2 = (h9.bf) mVar3;
                        String str10 = str;
                        bfVar2.C8(-1513221150, str10);
                        boolean z36 = !z28;
                        boolean z37 = z24;
                        int i136 = i;
                        p69.k kVar8 = kVar6;
                        if (!z37 || i136 == 3) {
                            z35 = kVar8 != null;
                        }
                        boolean z38 = false;
                        if (z37 && i136 != 3) {
                            z38 = true;
                        }
                        j6.s sVar = j6.s.CF;
                        boolean z39 = z34;
                        if (kVar8 != null) {
                            wVar2 = sVar;
                            if (!z39) {
                                wVar2 = wVar3;
                            }
                        } else {
                            wVar2 = wVar3;
                        }
                        j6.w wVarTS = wVar2.TS(j77.b0.BX(z10, bfVar2, 0));
                        n4.l lVar2 = lVar;
                        String str11 = lVar2.CG;
                        String str12 = strC0;
                        if (str12.equals(str11)) {
                            bfVar2.CD(-1513189701);
                            bfVar2.Z(false);
                            wVarC = sVar;
                        } else {
                            bfVar2.CD(-1513191358);
                            wVarC = n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar2, bfVar2.L(str12), new k00.b4(str12, (byte) 22)));
                            bfVar2.Z(false);
                        }
                        cf.X(lVar2, nfVar, null, dn.H(sVar, 1.0f), str8, arrayList2, strC9, z36, null, wVarTS.TS(wVarC), null, null, kVar4, z38, z35, bfVar2, 3456, 0, 3328);
                        bfVar2.Z(false);
                        if (kVar8 != null) {
                            ss.S(16.0f, 335901259, bfVar2, bfVar2, sVar);
                            if (z39) {
                                bfVar2.CD(335975287);
                                bfVar2.C8(-1513174231, str10);
                                p69.b bVar3 = bVar2;
                                boolean zL = bfVar2.L(bVar3);
                                float f83 = fB;
                                boolean zH = zL | bfVar2.H(f83);
                                h9.cf cfVar2 = cfVar;
                                boolean zL2 = zH | bfVar2.L(cfVar2);
                                float f100 = fB2;
                                e4.q.F(e4.q.B1(sVar, (p69.g) g51.r.C(bfVar2, zL2 | bfVar2.H(f100), new g82.c2(bVar3, f83, f100, cfVar2, (byte) 5))).TS(wVar3), bfVar2);
                                bfVar2.Z(false);
                                g51.h.B(bfVar2, m1.x.V(sVar, (p69.g) g51.r.C(bfVar2, bfVar2.L(cfVar2), new j56.t(cfVar2, (byte) 19))), e4.b5.B(e4.q.D, j6.c.K1, bfVar2, 0));
                                kVar8.invoke(e4.b7.B, bfVar2, 6);
                                bfVar2.Z(true);
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(336528451);
                                kVar8.invoke(b7Var, bfVar2, Integer.valueOf(iV & 14));
                                bfVar2.Z(false);
                            }
                            if (z26) {
                                bfVar2.CD(336633231);
                            } else {
                                bfVar2.CD(-1513161920);
                                p69.k kVar9 = kVar7;
                                if (kVar9 == null) {
                                    bfVar2.CD(336620737);
                                } else {
                                    bfVar2.CD(-1513161920);
                                    kVar9.invoke(Boolean.FALSE, bfVar2, 6);
                                }
                                bfVar2.Z(false);
                            }
                            bfVar2.Z(false);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(336643151);
                            bfVar2.Z(false);
                        }
                    } else {
                        ((h9.bf) mVar3).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, (iG3 & 14) | (i134 & 896) | (i134 & 7168) | (i134 & 57344) | ((i113 << 15) & 458752) | ((i107 << 21) & 29360128), ((i113 >> 12) & 1008) | ((i114 << 9) & 458752) | ((i113 << 12) & 234881024), (i135 & 896) | (i135 & 112) | 196608 | ((i106 >> 18) & 7168), 16777216);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: k21.v
                @Override // p69.j
                public final Object invoke(Object obj3, Object obj4) throws IOException {
                    ((Integer) obj4).getClass();
                    int iC2 = h9.j.C2(i39 | 1);
                    int iC3 = h9.j.C2(i100);
                    int iC4 = h9.j.C2(i101);
                    int iC5 = h9.j.C2(i102);
                    int iC6 = h9.j.C2(i103);
                    j78.k.R(str, pVar, nfVar, str2, list, c1Var, z, arrayList, gVar, wVar, z8, z10, z11, i, z12, i24, z13, str3, list2, c2Var, jVar, f, z14, kVar, kVar2, str4, z15, z16, bVar, z17, z18, num, str5, list3, kVar3, z19, z20, z21, str6, (h9.m) obj3, iC2, iC3, iC4, iC5, iC6, i104, i105);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void S(String str, String str2, String str3, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1222460275);
        int iBB = g51.d.BB(bfVar, str3, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)));
        if (!g51.d.JF(bfVar, iBB)) {
            bfVar.C4();
        } else {
            if (((Boolean) bfVar.Q(g99.h.B)).booleanValue()) {
                bfVar.CD(-1286193375);
                j93.b3 b3Var = j93.b4.B;
                g99.h.C(null, i9.k.G(553418403, new c01((Object) str, (Object) j93.b4.D(bfVar).W.B, (Object) str2, (Object) str3, (byte) 6), bfVar), bfVar, 384);
                bfVar.Z(false);
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    ctVarB5.F = new d71.h2(str, str2, str3, i, (byte) 6);
                    return;
                }
                return;
            }
            bfVar.CD(-1285897387);
            bfVar.Z(false);
            j93.b3 b3Var2 = j93.b4.B;
            long jM = j93.bd.M(j93.b4.B(bfVar));
            k3.bw bwVar = k3.k.C;
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, e4.dn.H(d5.t.K(sVar, jM, bwVar), 1.0f), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            f07.x.B(1.0f, 384, 2, j93.b4.B(bfVar).DH, bfVar, null);
            e4.q.F(e4.dn.K(sVar, 12.0f), bfVar);
            n4.bs bsVar = j93.b4.D(bfVar).W.B.K;
            h0.kt.C(str, e4.q.B8(sVar, 16.0f, 0.0f, 2), 0L, null, o6.p.T(21), n8.b2.JZ, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, bfVar, (iBB & 14) | 1597488, 0, 130988);
            e4.q.F(e4.dn.K(sVar, 8.0f), bfVar);
            h0.kt.C(str2, e4.q.B8(sVar, 16.0f, 0.0f, 2), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.K, bfVar, ((iBB >> 3) & 14) | 48, 0, 131068);
            if (str3 != null) {
                ss.S(8.0f, -1794567918, bfVar, bfVar, sVar);
                h0.kt.C(str3, e4.q.B8(sVar, 16.0f, 0.0f, 2), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.V, bfVar, ((iBB >> 6) & 14) | 48, 0, 131068);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1794328629);
                bfVar.Z(false);
            }
            h0.ct.B6(sVar, 12.0f, bfVar, true);
        }
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            ctVarB6.F = new d71.h2(str, str2, str3, i, (byte) 7);
        }
    }

    public static final void T(i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1057924246);
        int iG5 = g51.d.G5(bfVar, dVar, i, i);
        if (g51.d.J9(bfVar, iG5)) {
            j6.w wVarH = e4.dn.H(j6.s.CF, 1.0f);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = k14.g.B;
                bfVar.CQ(objBV);
            }
            g51.h.B(bfVar, wVarH, (m1.c7) objBV);
            d98.fq.W((((((iG5 & 14) | 432) << 6) & 896) >> 6) & 14, dVar, bfVar, true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j84.dh(dVar, i, (byte) 12);
        }
    }

    public static final void V(int i, long j, h9.m mVar, String str, boolean z) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(550890063);
        int iBC = g51.d.BC(bfVar, z, i, g51.d.V(bfVar, str, i, g51.d.D(bfVar, j, i, i)));
        if (g51.d.JF(bfVar, iBC)) {
            k55.n nVarBS = j77.b0.BS(bfVar);
            k55.l lVarC0 = c0.C0(bfVar, 0, 1);
            boolean zD = g51.r.D(iBC, 4) | bfVar.L(nVarBS) | bfVar.L(lVarC0);
            Object objBV = bfVar.BV();
            if (zD || objBV == h9.l.B) {
                long jB6 = p80.j.B6(j, p80.m.HOURS);
                int iS = p80.j.S(j);
                int iV = p80.j.V(j);
                if (jB6 > 0) {
                    objBV = d98.fq.B5(nVarBS.F(jB6, 1), ":", nVarBS.F(iS, 2), ":", nVarBS.F(iV, 2));
                } else {
                    objBV = iS > 0 ? ss.N(nVarBS.F(iS, 1), ":", nVarBS.F(iV, 2)) : lVarC0.B(j, k55.b3.CF);
                }
                bfVar.CQ(objBV);
            }
            String str2 = (String) objBV;
            String strQ = null;
            if (z) {
                strQ = d37.b5.Q(bfVar, 1124401215, R.string._0_resource_name_obfuscated_res_0x7f142696, bfVar, false);
            } else {
                bfVar.CD(496751502);
                bfVar.Z(false);
            }
            S(str2, str, strQ, bfVar, iBC & 112);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j49.cp(j, str, z, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    /* JADX WARN: Code duplicated, block: B:17:0x006d A[PHI: r0
      0x006d: PHI (r0v40 java.lang.Boolean) = (r0v11 java.lang.Boolean), (r0v13 java.lang.Boolean) binds: [B:16:0x006b, B:24:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void W(e4.b7 b7Var, k73.gf gfVar, k76.s sVar, p69.b bVar, h9.m mVar, int i) {
        boolean z;
        boolean zBooleanValue;
        p69.b bVar2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-944318589);
        int iGF = g51.d.GF(bfVar, bVar, i, g51.d.BB(bfVar, sVar, i, g51.d.V(bfVar, gfVar, i, g51.d.F(bfVar, b7Var, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            List<k73.dv> listB = sVar == null ? k73.gz.B(gfVar) : p52.b9.CF;
            if (listB.isEmpty()) {
                z = sVar != null;
            }
            h9.c6 c6Var = (h9.c6) j3.b.H(new Object[]{Boolean.valueOf(z), Boolean.valueOf(sVar != null)}, (p69.b) g51.r.C(bfVar, false, new k63.c8((byte) 25)), bfVar, 48);
            Boolean boolValueOf = (Boolean) c6Var.getValue();
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            } else {
                boolValueOf = sVar != null ? Boolean.valueOf(sVar.C == null) : null;
                if (boolValueOf == null) {
                    p79.v vVar = k73.gz.B;
                    if (listB.isEmpty()) {
                        zBooleanValue = false;
                        break;
                    }
                    Iterator it = listB.iterator();
                    do {
                        if (!it.hasNext()) {
                            zBooleanValue = false;
                            break;
                        }
                        zBooleanValue = true;
                    } while (((k73.dv) it.next()).D <= 0);
                } else {
                    zBooleanValue = boolValueOf.booleanValue();
                }
            }
            for (k73.dv dvVar : gfVar.C) {
                bfVar.C8(38166410, bfVar.BK(dvVar.B, dvVar.C));
                if (listB.contains(dvVar)) {
                    bfVar.CD(38168011);
                    bfVar.Z(false);
                } else if (dvVar.B == c92.r.CG) {
                    bfVar.CD(1183299762);
                    Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue);
                    if (!z) {
                        boolValueOf2 = null;
                    }
                    if (z) {
                        bfVar.CD(1183556411);
                        bVar2 = (p69.b) g51.r.C(bfVar, bfVar.M(zBooleanValue) | g51.r.D(iGF, 2048) | bfVar.L(c6Var), new h05.h(zBooleanValue, bVar, c6Var, (byte) 4));
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(1183748735);
                        bfVar.Z(false);
                        bVar2 = null;
                    }
                    k73.gd.R(dvVar, null, false, boolValueOf2, bVar2, bfVar, 0, 6);
                    if (zBooleanValue) {
                        bfVar.CD(1183869108);
                        for (k73.dv dvVar2 : listB) {
                            bfVar.C8(-1387028146, bfVar.BK(dvVar2.B, dvVar2.C));
                            k73.gd.R(dvVar2, null, false, null, null, bfVar, 0, 30);
                            bfVar.Z(false);
                        }
                    } else {
                        bfVar.CD(1183937339);
                    }
                    bfVar.Z(false);
                    if (sVar != null) {
                        bfVar.CD(1183991124);
                        d2.r.L(b7Var, zBooleanValue, n1.x.C(j6.s.CF, false, (p69.g) g51.r.C(bfVar, g51.r.D(iGF, 256), new k51.kt(sVar, (byte) 26))), null, null, null, i9.k.G(1430011247, new k58.dz(sVar, (byte) 3), bfVar), bfVar, (iGF & 14) | 1572864, 28);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(1184305371);
                        bfVar.Z(false);
                    }
                    bfVar.Z(false);
                } else {
                    bfVar.CD(38204795);
                    k73.gd.R(dvVar, null, false, null, null, bfVar, 0, 30);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new xx((Object) b7Var, (Object) gfVar, (Object) sVar, bVar, i, (byte) 29);
        }
    }

    public static final void X(k14.v vVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1900070644);
        int iG7 = g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, vVar, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            boolean z = vVar instanceof k14.r;
            int i24 = R.string._0_resource_name_obfuscated_res_0x7f1425f4;
            if (z) {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f1425ea;
            }
            String strS = g35.f.S(i24, bfVar);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            k61.h hVarBJ = k26.h.BJ(bfVar);
            if (z && ((Boolean) c6Var.getValue()).booleanValue()) {
                bfVar.CD(606802889);
                h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, bfVar.L(hVarBJ) | bfVar.L(strS), new d55.lm((k61.cc) hVarBJ, strS, (byte) 23)));
            } else {
                bfVar.CD(1631071310);
            }
            bfVar.Z(false);
            g86.ds.B(strS, p70.q.H(vVar, k14.s.CH), null, !z, null, g86.bp.CH, g86.b6.H, null, null, null, 0, null, null, false, (p69.b) g51.r.C(bfVar, g51.r.D(iG7, 32), new j44.l(bVar, c6Var, (byte) 11)), bfVar, 1769472, 0, 32660);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bb2(vVar, bVar, i, (byte) 27);
        }
    }

    public static final k87.c9 Z(d27.d dVar) {
        return j82.g.V(dVar) ? k87.c8.CH : new k87.c6(d27.n.J(dVar));
    }
}
