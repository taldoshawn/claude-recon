package d98;

import android.view.KeyEvent;
import com.anthropic.claude.api.result.SpendTagsNotSavedException;
import com.anthropic.claude.core.telemetry.SilentException;
import dalvik.annotation.optimization.NeverInline;
import e32.nj;
import e32.nk;
import e32.p2;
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
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class cz {
    public static final g16.v B = new g16.v(new d94.c7(13));
    public static final g16.v C = new g16.v(new d94.c7(21));
    public static final g16.v D = new g16.v(new d94.c7(23));
    public static final g16.v F = new g16.v(new fs(4));
    public static final g16.v G = new g16.v(new sz(6));
    public static final g16.v H = new g16.v(new sz(14));
    public static final d3.ck J;
    public static final d3.ck K;

    static {
        Float fValueOf = Float.valueOf(5.0E-4f);
        J = new d3.ck(0.84f, 150.0f, fValueOf);
        K = new d3.ck(0.88f, 300.0f, fValueOf);
    }

    public static final void B(e92.bj bjVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-939389976);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(bjVar) ? 4 : 2) | i;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            boolean z = (i24 & 14) == 4;
            Object objBV = bfVar.BV();
            if (z || objBV == h9.l.B) {
                objBV = new d93.l((Object) bjVar, (byte) 8);
                bfVar.CQ(objBV);
            }
            h9.j.J(bjVar, (p69.g) objBV, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d45.c0(bjVar, i, (byte) 25);
        }
    }

    @NeverInline
    public static final b96 B0(l01.bd bdVar) {
        HashMap map = bdVar.C;
        b96 b96Var = (b96) map.get("ChatSideSheets.saving");
        if (b96Var != null) {
            return b96Var;
        }
        b96 b96Var2 = new b96();
        map.put("ChatSideSheets.saving", b96Var2);
        return b96Var2;
    }

    public static final void B1(mm mmVar, boolean z) {
        mmVar.Q2.P.setValue(Boolean.valueOf(z));
    }

    public static final int B2(mm mmVar, c70.sr srVar) {
        if (!mmVar.PZ.C().L9) {
            return 3;
        }
        e92.gv gvVar = mmVar.RL;
        if (((Boolean) gvVar.B.K.getValue()).booleanValue() || ((Boolean) gvVar.J.invoke()).booleanValue()) {
            return 3;
        }
        return (srVar == null || BR(mmVar)) ? 2 : 1;
    }

    public static final boolean B3(e6.s sVar) {
        List<e6.n> listM = sVar.M();
        if (listM != null && listM.isEmpty()) {
            return false;
        }
        for (e6.n nVar : listM) {
            if (nVar.getKey() == f4.CN || nVar.getKey() == f4.JX) {
                return true;
            }
        }
        return false;
    }

    public static final d98 B4(e6.s sVar) {
        if (sVar.C() < 2) {
            return null;
        }
        return new d98(sVar.C() - 2, -k67.bc_.G(sVar));
    }

    public static final float B5(long j) {
        return (((float) Math.atan2(Float.intBitsToFloat((int) (4294967295L & j)), Float.intBitsToFloat((int) (j >> 32)))) * 180.0f) / 3.1415927f;
    }

    public static final int B6(e6.s sVar) {
        Object objPrevious;
        List listM = sVar.M();
        ListIterator listIterator = listM.listIterator(listM.size());
        do {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
        } while (((e6.n) objPrevious).getKey() == f4.JZ);
        e6.n nVar = (e6.n) objPrevious;
        if (nVar == null) {
            return 0;
        }
        return (nVar.getKey() == f4.JX ? nVar.getOffset() : nVar.getOffset() + nVar.C()) - k67.bc_.G(sVar);
    }

    public static final int B7(e6.s sVar) {
        e6.n nVarCF = CF(sVar, false, 3);
        int offset = nVarCF != null ? nVarCF.getOffset() + nVarCF.C() : 0;
        e6.n nVarBC = BC(sVar);
        return Math.max(offset, nVarBC != null ? nVarBC.getOffset() + nVarBC.C() : 0);
    }

    @NeverInline
    public static final bt8 B8(e6.s sVar, Integer num) {
        if (sVar.C() == 0) {
            return null;
        }
        return new bt8(sVar.C() - 1, -zv.X(sVar, num));
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:124:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:14:0x0045  */
    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:94:0x017a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v17 */
    public static final Map B9(c4 c4Var, Set set, String str, Set set2, Set set3, boolean z) {
        boolean z8;
        boolean z10;
        boolean z11;
        Object next;
        boolean z12;
        Object objPrevious;
        dn1 dn1VarM;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        List list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (List<d03> list2 : c4Var.C) {
            d03 d03Var = (d03) p52.b2.C1(list2);
            boolean zDW = DW(list2, set3);
            if (!zDW && !d54.ss.B8(d03Var.B, set)) {
                Set set4 = set;
                String str2 = d03Var.B5;
                z8 = p52.b2.BQ(set4, str2 != null ? new k32.d5(str2) : null);
            }
            String str3 = d03Var.B;
            String str4 = c4Var.D;
            if (!(str4 != null ? p70.q.H(str3, str4) : false)) {
                z10 = str != null ? p70.q.H(str3, str) : false;
            }
            if (!d54.ss.B8(str3, set2)) {
                Set set5 = set2;
                String str5 = d03Var.B5;
                z11 = p52.b2.BQ(set5, str5 != null ? new k32.d5(str5) : null);
            }
            Iterator it = list2.iterator();
            while (true) {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
                List list3 = ((d03) next).J;
                if (list3 == null || !list3.isEmpty()) {
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        if (CB((e65.c5) it2.next())) {
                            break;
                        }
                    }
                }
            }
            d03 d03Var2 = (d03) next;
            if (d03Var2 != null && !z11) {
                z12 = zDW ? false : true;
            }
            ListIterator listIterator = list2.listIterator(list2.size());
            do {
                objPrevious = null;
                if (!listIterator.hasPrevious()) {
                    break;
                }
                objPrevious = listIterator.previous();
            } while (((d03) objPrevious).C());
            d03 d03Var3 = (d03) objPrevious;
            if (d03Var3 == null) {
                d03Var3 = (d03) p52.b2.CC(list2);
            }
            if (!z12 || z10) {
                dn1VarM = null;
                break;
            }
            if (z) {
                Iterator itS = c68.p.S(list2);
                do {
                    ListIterator listIterator2 = ((p52.bm) itS).CG;
                    if (!listIterator2.hasPrevious()) {
                        dn1VarM = null;
                        break;
                    }
                    dn1VarM = ((d03) listIterator2.previous()).M(true);
                } while (dn1VarM == null);
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    dn1 dn1VarM2 = ((d03) it3.next()).M(false);
                    if (dn1VarM2 != null) {
                        arrayList.add(dn1VarM2);
                    }
                }
                Iterator it4 = arrayList.iterator();
                Object next2 = 0;
                if (it4.hasNext()) {
                    next2 = it4.next();
                    while (it4.hasNext()) {
                        dn1 dn1Var = (dn1) it4.next();
                        next2 = (dn1) next2;
                        if (dn1Var.B() >= next2.B()) {
                            next2 = dn1Var;
                        }
                    }
                }
                dn1VarM = (dn1) next2;
            }
            c2 c2VarC = dn1VarM != null ? dn1VarM.C() : null;
            for (d03 d03Var4 : list2) {
                k32.d5 d5Var = new k32.d5(d03Var4.B);
                String str6 = d03Var.B;
                if (d03Var4 == d03Var2) {
                    z13 = zDW ? false : true;
                }
                if (d03Var4 == d03Var3) {
                    z14 = true;
                } else {
                    if (z8 && !z11 && ((list = d03Var4.J) == null || !list.isEmpty())) {
                        Iterator it5 = list.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                if (CB((e65.c5) it5.next())) {
                                    z14 = true;
                                }
                            }
                        }
                    }
                    z14 = false;
                }
                boolean z17 = d03Var2 != null;
                c2 c2Var = c2VarC;
                if (d03Var4 != d03Var2) {
                    c2Var = null;
                }
                if (z) {
                    z15 = d03Var2 != null;
                }
                d03 d03Var5 = (d03) p52.b2.CC(list2);
                if (d03Var5.Q) {
                    Set set6 = c84.g4.B;
                    z16 = true;
                    if (!c84.g4.B(d03Var5.G())) {
                        z16 = false;
                    }
                } else {
                    z16 = false;
                }
                linkedHashMap.put(d5Var, new c0(str6, z8, z10, z13, z14, z17, z12, c2Var, z15, z16));
            }
        }
        return linkedHashMap.isEmpty() ? p52.bb.CF : linkedHashMap;
    }

    public static final void BB(mm mmVar) {
        p90.b9.BF(mmVar.CF, mmVar.M3.D(), 0, new mr(mmVar, null, (byte) 21), 2);
    }

    public static final e6.n BC(e6.s sVar) {
        Object objPrevious;
        List listM = sVar.M();
        ListIterator listIterator = listM.listIterator(listM.size());
        do {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
        } while (((e6.n) objPrevious).getKey() != f4.CN);
        return (e6.n) objPrevious;
    }

    public static final b50 BD(b50 b50Var) {
        if (!(b50Var.B instanceof k26.d) || !b50Var.F()) {
            return b50Var;
        }
        p52.b9 b9Var = p52.b9.CF;
        return b50.B(b50Var, null, null, null, false, null, false, false, false, false, false, false, false, false, null, null, false, null, false, null, null, null, null, false, false, false, null, null, null, b9Var, b9Var, null, null, null, null, false, null, false, null, false, false, null, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, false, 536870903, -1533, 4095);
    }

    public static final float BF(float f, float f22, float f59) {
        return p76.v.J((f - f22) / (f59 - f22), 0.0f, 1.0f);
    }

    public static final boolean BG(mm mmVar) {
        if (BJ(mmVar)) {
            return true;
        }
        Boolean boolL = mmVar.X3.L();
        return boolL != null ? boolL.booleanValue() : ((Boolean) mmVar.BD2.getValue()).booleanValue();
    }

    public static final boolean BH(mm mmVar) {
        return (mmVar.X3.H() == null || BG(mmVar)) ? false : true;
    }

    public static final boolean BJ(mm mmVar) {
        return mmVar.PZ.C().M0 == 3;
    }

    @NeverInline
    public static final String BK(k26.g gVar) {
        if (gVar instanceof k26.c) {
            return ((k26.c) gVar).B;
        }
        return gVar instanceof k26.f ? l60.d.J(((k26.f) gVar).C) : g18.g.B(((k26.d) gVar).B);
    }

    public static final boolean BL(f89.s sVar) {
        Collection collectionValues = sVar.B.B.B.values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            if (!((f88.k3) it.next()).M) {
                return true;
            }
        }
        return false;
    }

    public static final boolean BM(mm mmVar) {
        f75.q qVarCR = mmVar.PX.Q().CF.F().CR();
        return qVarCR != null && ((Boolean) ((h9.cj) qVarCR.CH).getValue()).booleanValue();
    }

    public static final boolean BN(mm mmVar) {
        String str;
        f88.f1 f1VarM = mmVar.PZ.D().M();
        if (f1VarM != null && (str = f1VarM.S) != null) {
            j4.x xVar = mmVar.S9;
            xVar.getClass();
            d07 d07Var = (d07) p52.b2.CF(j4.z.G(xVar).D);
            String strCK = d07Var != null ? d07Var.CK() : null;
            if ((strCK != null ? str.equals(strCK) : false) && !mmVar.X8()) {
                return mmVar.S9();
            }
        }
        return c92.bb.F(mmVar.WW.B());
    }

    public static final d14.h BP(mm mmVar) {
        d14.h hVar = (d14.h) mmVar.BH5.L.getValue();
        if (hVar == null) {
            return null;
        }
        if (!mmVar.RM() && mmVar.QV() == null) {
            hVar = null;
        }
        if (hVar == null) {
            return null;
        }
        d14.b bVar = hVar.D;
        if ((bVar != null ? bVar.C : null) == d14.f.CH && mmVar.QF.G()) {
            return null;
        }
        return hVar;
    }

    public static final boolean BQ(mm mmVar) {
        return (((Boolean) mmVar.V3.getValue()).booleanValue() || ((Boolean) mmVar.V2.getValue()).booleanValue()) && !mmVar.M9.D(mmVar.NH.B);
    }

    public static final boolean BR(mm mmVar) {
        if (mmVar.X9() || !BQ(mmVar)) {
            return false;
        }
        f60.db dbVarF = mmVar.PX.Q().CF.F();
        return dbVarF.M() == null || dbVarF.C4();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0028 A[RETURN] */
    public static final boolean BS(d07 d07Var) {
        int iX = d79.c6.X(d07Var);
        if (iX == -1) {
            o80.k.X();
            return false;
        }
        if (iX == 0) {
            if (((d05) d07Var).BF) {
                return false;
            }
            return true;
        }
        if (iX == 1) {
            return ((d06) d07Var).F();
        }
        if (p70.q.H(((d03) d07Var).F, f88.tx.D)) {
            return false;
        }
        return true;
    }

    public static final e20.b BT(mm mmVar) {
        g21.k kVar = mmVar.KK;
        d2.C.getClass();
        e20.b bVar = (e20.b) g21.p.J(kVar, d2.M(), g51.p.B(e20.b.class), g59.z.CH);
        return bVar == null ? new e20.b() : bVar;
    }

    public static final String BV(h3 h3Var) {
        if (h3Var.equals(gv.B)) {
            return "Idle";
        }
        if (h3Var instanceof gz) {
            return "Sending";
        }
        if (h3Var.equals(h2.B)) {
            return "Streaming";
        }
        if (h3Var.equals(h0.B)) {
            return "SettingUpWorkspace";
        }
        if (h3Var instanceof h1) {
            return "Stopping";
        }
        if (h3Var.equals(gw.B)) {
            return "PollingRecovery";
        }
        if (h3Var instanceof gx) {
            return "PollingRecoveryExhausted";
        }
        o80.k.X();
        return null;
    }

    public static final boolean BW(mm mmVar) {
        return mmVar.Q2.N() && mmVar.RL();
    }

    public static final boolean BX(mm mmVar) {
        if (mmVar.VR() != c70.m2.SSE) {
            return false;
        }
        k32.bp bpVar = (k32.bp) mmVar.KG.H().getValue();
        String str = bpVar != null ? bpVar.B : null;
        return str != null ? str.equals(mmVar.RP) : false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        if (r3 != r4) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006b, code lost:
    
        if (((java.lang.Boolean) r3).booleanValue() != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008a, code lost:
    
        if (r9.J(d5.cp.CF, r7, r15) == r4) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [p69.b] */
    /* JADX WARN: Type inference failed for: r13v0, types: [d54.wl, java.lang.Object, p69.b] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2, types: [p69.b] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object BZ(e6.b8 r9, g59.m r10, e58.x r11, d54.b69 r12, d54.wl r13, int r14, d98.f7 r15) {
        /*
            java.lang.Object r3 = r15.CH
            byte r5 = r15.CJ
            p51.b2 r6 = p51.b2.B
            p59.b r4 = p59.b.CF
            r2 = 1
            if (r5 == 0) goto L32
            int r14 = r15.CG
            java.lang.Object r13 = r15.CN
            p69.b r13 = (p69.b) r13
            if (r5 == r2) goto L22
            r0 = 2
            if (r5 == r0) goto L1a
            p51.j.F(r3)
            return r6
        L1a:
            java.lang.Object r9 = r15.CK
            e6.b8 r9 = (e6.b8) r9
            p51.j.F(r3)     // Catch: java.lang.IndexOutOfBoundsException -> L8d
            goto L8e
        L22:
            java.lang.Object r12 = r15.CM
            d54.b69 r12 = (d54.b69) r12
            java.lang.Object r11 = r15.CL
            e58.x r11 = (e58.x) r11
            java.lang.Object r9 = r15.CK
            e6.b8 r9 = (e6.b8) r9
            p51.j.F(r3)
            goto L65
        L32:
            p51.j.F(r3)
            e6.s r0 = r9.Z()
            java.lang.Object r1 = r12.invoke()
            java.lang.Integer r1 = (java.lang.Integer) r1
            d98.bt8 r0 = B8(r0, r1)
            if (r0 == 0) goto Lab
            java.lang.Integer r1 = C0(r9, r12, r13, r14)
            if (r1 != 0) goto L6d
            int r3 = r0.B()
            int r5 = r0.C()
            r15.CK = r9
            r15.CL = r11
            r15.CM = r12
            r15.CN = r13
            r15.CG = r14
            r15.CJ = r2
            java.lang.Object r3 = k67.fq.C7(r9, r3, r5, r10, r15)
            if (r3 == r4) goto Laa
        L65:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            if (r0 == 0) goto Lab
        L6d:
            d98.f9 r7 = new d98.f9     // Catch: java.lang.IndexOutOfBoundsException -> L8d
            r8 = r11
            r10 = r12
            r11 = r13
            r12 = r14
            r7.<init>(r8, r9, r10, r11, r12)     // Catch: java.lang.IndexOutOfBoundsException -> L8d
            r15.CK = r9     // Catch: java.lang.IndexOutOfBoundsException -> L8d
            r0 = 0
            r15.CL = r0     // Catch: java.lang.IndexOutOfBoundsException -> L8d
            r15.CM = r0     // Catch: java.lang.IndexOutOfBoundsException -> L8d
            r15.CN = r13     // Catch: java.lang.IndexOutOfBoundsException -> L8d
            r15.CG = r14     // Catch: java.lang.IndexOutOfBoundsException -> L8d
            r0 = 2
            r15.CJ = r0     // Catch: java.lang.IndexOutOfBoundsException -> L8d
            d5.cp r0 = d5.cp.CF     // Catch: java.lang.IndexOutOfBoundsException -> L8d
            java.lang.Object r0 = r9.J(r0, r7, r15)     // Catch: java.lang.IndexOutOfBoundsException -> L8d
            if (r0 != r4) goto L8e
            goto Laa
        L8d:
            r2 = 0
        L8e:
            if (r2 == 0) goto Lab
            d98.bt8 r0 = C1(r13, r9, r14)
            if (r0 != 0) goto Lac
            r0 = 0
            r15.CK = r0
            r15.CL = r0
            r15.CM = r0
            r15.CN = r0
            r15.CG = r14
            r0 = 3
            r15.CJ = r0
            java.lang.Object r15 = DQ(r9, r15)
            if (r15 != r4) goto Lab
        Laa:
            return r4
        Lab:
            return r6
        Lac:
            DD(r9)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: d98.cz.BZ(e6.b8, g59.m, e58.x, d54.b69, d54.wl, int, d98.f7):java.lang.Object");
    }

    public static final void C(String str, String str2, e4.bk bkVar, p69.b bVar, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1271498806);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(str) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.L(bkVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(bVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.L(wVar) ? 16384 : 8192;
        }
        if (bfVar.C1((i24 & 9363) != 9362, i24 & 1)) {
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.BH(str);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(str2);
                bfVar.CQ(objBV2);
            }
            h9.c6 c6Var2 = (h9.c6) objBV2;
            if (str != null) {
                c6Var.setValue(str);
                c6Var2.setValue(str2);
            }
            k58.j.H("app-opening", str != null, bVar, false, false, bfVar, ((i24 << 3) & 57344) | 390, 8);
            if (str != null) {
                bfVar.CD(2139656956);
                k56.dl.C(true, bVar, bfVar, ((i24 >> 6) & 112) | 6);
            } else {
                bfVar.CD(1904892716);
            }
            bfVar.Z(false);
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = new d3.bw(Boolean.valueOf(str != null));
                bfVar.CQ(objBV3);
            }
            d3.bw bwVar = (d3.bw) objBV3;
            bwVar.L(Boolean.valueOf(str != null));
            d2.r.H(bwVar, wVar, d2.c5.J(d3.h.B7(0, 0, null, 6), 0.0f, 2), d2.c5.K(d3.h.B7(220, 0, null, 6), 0.0f, 2), null, i9.k.G(-1824676258, new d2.k(bVar, bkVar, c6Var2, c6Var, (byte) 1), bfVar), bfVar, ((i24 >> 9) & 112) | 200064, 16);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.h(i, (Object) str, (Object) str2, (Object) bkVar, (Object) bVar, (Object) wVar, (byte) 16);
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0014  */
    public static final Integer C0(e6.b8 b8Var, p69.b bVar, p69.b bVar2, int i) {
        Integer numValueOf;
        e6.n nVar;
        e6.s sVarZ = b8Var.Z();
        bt8 bt8VarC1 = C1(bVar2, b8Var, i);
        bt8 bt8VarB8 = B8(sVarZ, (Integer) bVar.invoke());
        if (bt8VarB8 == null) {
            numValueOf = null;
        } else {
            List listC0 = p52.t.C0(new bt8[]{bt8VarC1, bt8VarB8});
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) listC0;
            int size = arrayList2.size();
            int i24 = 0;
            while (i24 < size) {
                Object obj = arrayList2.get(i24);
                i24++;
                bt8 bt8Var = (bt8) obj;
                Integer numCQ = CQ(sVarZ, bt8Var.B(), bt8Var.C());
                if (numCQ != null) {
                    arrayList.add(numCQ);
                }
            }
            numValueOf = (Integer) p52.b2.CN(arrayList);
            if (numValueOf == null) {
                if (bt8VarC1 == null || (nVar = (e6.n) p52.b2.CF(sVarZ.M())) == null) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(nVar.C() + nVar.getOffset() + bt8VarB8.C());
                }
            }
        }
        if (numValueOf == null) {
            return null;
        }
        int iIntValue = numValueOf.intValue();
        if (iIntValue < 0) {
            iIntValue = 0;
        }
        return Integer.valueOf(iIntValue);
    }

    public static final bt8 C1(p69.b bVar, e6.b8 b8Var, int i) {
        Integer num = (Integer) bVar.invoke();
        if (num == null) {
            return null;
        }
        if (d75.BM(b8Var.Z(), num.intValue())) {
            num = null;
        }
        if (num != null) {
            return new bt8(num.intValue(), -i);
        }
        return null;
    }

    public static final boolean C2(k26.g gVar, dg3 dg3Var) {
        return (gVar instanceof k26.c) && !dg3Var.C(((k26.c) gVar).B);
    }

    public static final boolean C3(k26.g gVar, e81.bl blVar, dg3 dg3Var) {
        return C2(gVar, dg3Var) && !blVar.B(BK(gVar));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x002d  */
    public static final e36.cc C4(h9.bf bfVar) {
        bfVar.CD(1612105549);
        bfVar.CD(-2144422174);
        i62.c9.C.getClass();
        final byte b = 0;
        i64.c.b bVarD = i64.d.D(i62.c9.V(), bfVar, 0);
        boolean zB = i64.d.B(bVarD.B);
        Object obj = h9.l.B;
        final i64.q qVar = null;
        if (zB) {
            i64.b bVar = (i64.b) g17.b.C(i64.b.class, bfVar);
            i62.df dfVar = (i62.df) h9.j.V(((i62.bj) bVar.B).BB, bfVar, 0, 3).getValue();
            if (dfVar == null || !bVar.C.N()) {
                dfVar = null;
            }
            if (dfVar != null) {
                String str = bVarD.J;
                if (!dfVar.B41() || !i64.d.B(str)) {
                    str = null;
                }
                if (str == null) {
                    str = "";
                }
                if (dfVar.B39().B39() != d04.g.CG) {
                    bfVar.CD(1547220650);
                    String str2 = bVarD.B;
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141479, bfVar);
                    d04.h hVarB39 = dfVar.B39();
                    g16.b0 b0Var = g16.b1.X;
                    g16.b2 b2VarB = g17.b.B(bfVar);
                    boolean zL = bfVar.L(b0Var) | bfVar.L(b2VarB);
                    Object objBV = bfVar.BV();
                    if (zL || objBV == obj) {
                        objBV = (String) b2VarB.G(String.class, b0Var);
                        bfVar.CQ(objBV);
                    }
                    qVar = new i64.q(str2, str, strS, h02.c.C8(hVarB39, (String) objBV));
                    bfVar.Z(false);
                } else if (i64.d.B(bVarD.D, bVarD.G, bVarD.H)) {
                    bfVar.CD(1547227960);
                    bfVar.Z(false);
                    qVar = new i64.q(bVarD.D, str, bVarD.G, bVarD.H);
                } else {
                    bfVar.CD(719496348);
                    bfVar.Z(false);
                }
                if (qVar == null || ((Set) bVar.D.getValue()).contains(qVar.getTitle())) {
                    qVar = null;
                }
                bfVar.Z(false);
            } else {
                bfVar.Z(false);
            }
        } else {
            bfVar.Z(false);
        }
        if (qVar == null) {
            bfVar.Z(false);
            return null;
        }
        final i64.b bVar2 = (i64.b) g17.b.C(i64.b.class, bfVar);
        Object objB = k54.w.B(bfVar);
        boolean zL2 = bfVar.L(qVar) | bfVar.L(bVar2) | bfVar.L(objB);
        Object objBV2 = bfVar.BV();
        if (zL2 || objBV2 == obj) {
            String title = qVar.getTitle();
            String title2 = qVar.getTitle();
            String strF2 = qVar.F2();
            if (strF2.length() == 0) {
                strF2 = null;
            }
            final byte b44 = 1;
            final byte b56 = 2;
            objBV2 = new e36.cc(title, title2, strF2, new e36.cm(qVar.B39(), (g86.bt) null, (Boolean) null, new qb(objB, qVar, b), 14), new p69.b() { // from class: d98.qc
                @Override // p69.b
                public final Object invoke() {
                    byte b78 = b;
                    p51.b2 b2Var = p51.b2.B;
                    i64.q qVar2 = qVar;
                    i64.b bVar3 = bVar2;
                    switch (b78) {
                        case 0:
                            bVar3.D.setValue(p52.bs.B9((Set) bVar3.D.getValue(), qVar2.getTitle()));
                            return b2Var;
                        case 1:
                            bVar3.F.add(qVar2.getTitle());
                            return b2Var;
                        default:
                            return Boolean.valueOf(!bVar3.F.contains(qVar2.getTitle()));
                    }
                }
            }, new p69.b() { // from class: d98.qc
                @Override // p69.b
                public final Object invoke() {
                    byte b78 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    i64.q qVar2 = qVar;
                    i64.b bVar3 = bVar2;
                    switch (b78) {
                        case 0:
                            bVar3.D.setValue(p52.bs.B9((Set) bVar3.D.getValue(), qVar2.getTitle()));
                            return b2Var;
                        case 1:
                            bVar3.F.add(qVar2.getTitle());
                            return b2Var;
                        default:
                            return Boolean.valueOf(!bVar3.F.contains(qVar2.getTitle()));
                    }
                }
            }, new p69.b() { // from class: d98.qc
                @Override // p69.b
                public final Object invoke() {
                    byte b78 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    i64.q qVar2 = qVar;
                    i64.b bVar3 = bVar2;
                    switch (b78) {
                        case 0:
                            bVar3.D.setValue(p52.bs.B9((Set) bVar3.D.getValue(), qVar2.getTitle()));
                            return b2Var;
                        case 1:
                            bVar3.F.add(qVar2.getTitle());
                            return b2Var;
                        default:
                            return Boolean.valueOf(!bVar3.F.contains(qVar2.getTitle()));
                    }
                }
            }, null, null, 0, null, null, null, null, null, null, false, 2088832);
            bfVar.CQ(objBV2);
        }
        e36.cc ccVar = (e36.cc) objBV2;
        bfVar.Z(false);
        return ccVar;
    }

    public static final boolean C5(d07 d07Var) {
        if (d07Var.CF() != c84.cd.CK) {
            return false;
        }
        int iL = d79.c6.L(d07Var);
        if (iL == -1) {
            o80.k.X();
            return false;
        }
        if (iL == 0) {
            List<e65.c5> list = ((d03) d07Var).J;
            if (list != null && list.isEmpty()) {
                return false;
            }
            for (e65.c5 c5Var : list) {
                if (!(c5Var instanceof e65.c0) || p79.x.D1(((e65.c0) c5Var).CF)) {
                }
            }
            return false;
        }
        if (iL != 1) {
            return false;
        }
        d06 d06Var = (d06) d07Var;
        if (d06Var.F() || p79.x.D1(d06Var.D())) {
            return false;
        }
        return true;
    }

    public static final boolean C6(mm mmVar, String str, boolean z) {
        f88.td tdVarB8;
        if (mmVar.PW.M) {
            return false;
        }
        f88.k3 k3Var = (f88.k3) p52.b2.D9(mmVar.PZ.D().BL().F);
        String str2 = k3Var != null ? k3Var.B : null;
        if (!(str2 != null ? str2.equals(str) : false) || (tdVarB8 = b0.c.B8(k3Var)) == null) {
            return false;
        }
        return z || !tdVarB8.F();
    }

    public static final boolean C7(d07 d07Var, Set set) {
        if (d54.ss.B8(d07Var.CK(), set)) {
            return true;
        }
        Set set2 = set;
        d03 d03Var = d07Var instanceof d03 ? (d03) d07Var : null;
        String str = d03Var != null ? d03Var.B5 : null;
        return p52.b2.BQ(set2, str != null ? new k32.d5(str) : null);
    }

    public static final boolean C8(mm mmVar) {
        return ((bp4) ((c63.d) mmVar.PX.CG).CF).B() && ((Boolean) ((p69.b) mmVar.R0.C1.getValue()).invoke()).booleanValue();
    }

    public static final boolean C9(f88.cw cwVar) {
        com.anthropic.claude.api.errors.b bVarB39;
        f88.ct ctVar = cwVar instanceof f88.ct ? (f88.ct) cwVar : null;
        return (ctVar == null || (bVarB39 = ctVar.B39()) == null || !p70.q.H(bVarB39.D(), "project_not_found")) ? false : true;
    }

    public static final boolean CB(e65.c5 c5Var) {
        if (!(c5Var instanceof e65.c0)) {
            return false;
        }
        e65.c0 c0Var = (e65.c0) c5Var;
        if (c0Var.JZ || p79.x.D1(c0Var.CF)) {
            return false;
        }
        return !c0Var.CM || c0Var.CL == null;
    }

    public static final boolean CC(mm mmVar) {
        return pd.BK(mmVar) && f60.gz.H(mmVar.RP) && mmVar.PZ.D().BL().C().isEmpty();
    }

    public static final e6.n CD(e6.s sVar, f4 f4Var, boolean z) {
        Object objPrevious;
        List listM = sVar.M();
        ListIterator listIterator = listM.listIterator(listM.size());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            e6.n nVar = (e6.n) objPrevious;
            if (nVar.getKey() != f4Var && nVar.getKey() != f4.JZ && nVar.getKey() != f4.JX && (z || nVar.getKey() != f4.CN)) {
                if (nVar.getKey() != f4.CP || nVar.C() > 0) {
                    break;
                }
            }
        }
        return (e6.n) objPrevious;
    }

    public static /* synthetic */ e6.n CF(e6.s sVar, boolean z, int i) {
        f4 f4Var = (i & 1) == 0 ? f4.CP : null;
        if ((i & 2) != 0) {
            z = false;
        }
        return CD(sVar, f4Var, z);
    }

    public static final boolean CG(mm mmVar, p80.n nVar) {
        c92.b9 b9VarB = mmVar.WW.B();
        c92.b6 b6Var = b9VarB instanceof c92.b6 ? (c92.b6) b9VarB : null;
        return b6Var != null && c92.bb.D(b6Var) && p70.q.H(c92.bb.G(b6Var), nVar);
    }

    public static final Integer CH(List list, String str, int i) {
        int i24;
        int i39;
        List listSubList;
        int iNextIndex;
        Iterator it = list.iterator();
        int i100 = 0;
        while (true) {
            if (!it.hasNext()) {
                i100 = -1;
                break;
            }
            if (p70.q.H(((d07) it.next()).CK(), str)) {
                break;
            }
            i100++;
        }
        if (i100 >= 0 && i > i100 && ((listSubList = list.subList((i24 = i100 + 1), (i39 = i + 1))) == null || !listSubList.isEmpty())) {
            Iterator it2 = listSubList.iterator();
            while (it2.hasNext()) {
                if (BS((d07) it2.next())) {
                    List listSubList2 = list.subList(0, i24);
                    ListIterator listIterator = listSubList2.listIterator(listSubList2.size());
                    while (true) {
                        iNextIndex = -1;
                        if (!listIterator.hasPrevious()) {
                            break;
                        }
                        if (BS((d07) listIterator.previous())) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    }
                    if (iNextIndex < 0) {
                        iNextIndex = 0;
                    }
                    List listSubList3 = list.subList(iNextIndex, i39);
                    int i101 = 0;
                    if (listSubList3 == null || !listSubList3.isEmpty()) {
                        Iterator it3 = listSubList3.iterator();
                        while (it3.hasNext()) {
                            if (C5((d07) it3.next()) && (i101 = i101 + 1) < 0) {
                                p52.v.B2();
                                throw null;
                            }
                        }
                    }
                    return Integer.valueOf(i101);
                }
            }
        }
        return null;
    }

    public static final boolean CJ(mm mmVar, f04.f7 f7Var) {
        if (BJ(mmVar) && f7Var.CF) {
            return false;
        }
        return !mmVar.Q2.C() || mmVar.WR();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static b50 CK(String str, String str2, String str3, boolean z, String str4, boolean z8, e37.bc_ bc_Var, boolean z10, boolean z11, boolean z12, k kVar, boolean z13, boolean z14, Long l, List list, List list2, e32.rs rsVar, boolean z15, boolean z16, boolean z17) {
        boolean z18;
        boolean z19;
        k26.c cVar = new k26.c(str);
        if (z13 && str3 != null) {
            z18 = p79.x.D1(str3) ? false : true;
        }
        if (z14 && z13 && str3 != null) {
            z19 = p79.x.D1(str3) ? false : true;
        }
        if (list.isEmpty()) {
            list2 = null;
        }
        if (list2 == null) {
            list2 = p52.b9.CF;
        }
        return new b50(cVar, str2, true, str3, null, str4, z8, null, false, false, bc_Var, z10, z16, z17, z11, z12, null, kVar, z18, z19, l, z, list, list2, 0, null, rsVar, null, false, z15, null, null, 534855504, -16842861, 4095);
    }

    public static Object CL(mm mmVar, kg kgVar) {
        p51.j.F(kgVar.CG);
        if (kgVar.CJ) {
            mmVar = kgVar.CH;
        } else {
            d54.d1 d1VarF = g10.b.F(new jj(mmVar, (byte) 25));
            d89.mj mjVar = new d89.mj((byte) 22);
            kgVar.CH = mmVar;
            kgVar.CJ = true;
            Object objB7 = p93.v.B7(d1VarF, mjVar, kgVar);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        f60.fq fqVarB = mmVar.Q2.B();
        return Boolean.valueOf((fqVarB != null ? fqVarB.JX : null) == f60.fk.CG);
    }

    public static final long CM(long j, float f) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) * 1.6f * ((float) Math.pow(1.0f - p76.v.J(f, 0.0f, 1.0f), 0.6000000238418579d));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public static final int CN(List list, c0 c0Var) {
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (c0Var.D((e55.bb) it.next())) {
                break;
            }
            i++;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (i < 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : list.size();
    }

    public static final h9.cs CP(mm mmVar, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        d77.d dVarC5 = f81.b9.C5("chat.artifact_card", h47.d.BK(mmVar.RP, mmVar.NH.BT), B0((l01.bd) bfVar.Q(l01.bf.B)).C, mmVar.QT, bfVar, 6, 0);
        g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1400f9, bfVar);
        h9.b7 b7Var = d75.f.B;
        boolean zL = bfVar.L(dVarC5) | bfVar.L(b2Var) | bfVar.L(strS);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new d37.bn((Object) dVarC5, (Object) b2Var, (Object) strS, (byte) 10);
            bfVar.CQ(objBV);
        }
        return b7Var.B((p69.j) objBV);
    }

    public static final Integer CQ(e6.s sVar, int i, int i24) {
        Object next;
        Object next2;
        int offset;
        Object next3;
        Iterator it = sVar.M().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (((e6.n) next).getIndex() != i);
        e6.n nVar = (e6.n) next;
        if (nVar != null) {
            offset = nVar.getOffset();
        } else {
            Iterator it2 = sVar.M().iterator();
            do {
                next2 = null;
                if (!it2.hasNext()) {
                    break;
                }
                next2 = it2.next();
            } while (((e6.n) next2).getIndex() != i - 1);
            e6.n nVar2 = (e6.n) next2;
            if (nVar2 == null) {
                return null;
            }
            offset = nVar2.getOffset() + nVar2.C();
        }
        Object objC1 = p52.b2.C1(sVar.M());
        if (((e6.n) objC1).getIndex() != 0) {
            objC1 = null;
        }
        e6.n nVar3 = (e6.n) objC1;
        int offset2 = nVar3 != null ? nVar3.getOffset() : Integer.MIN_VALUE;
        Iterator it3 = sVar.M().iterator();
        do {
            next3 = null;
            if (!it3.hasNext()) {
                break;
            }
            next3 = it3.next();
        } while (((e6.n) next3).getKey() != f4.JX);
        e6.n nVar4 = (e6.n) next3;
        int offset3 = Integer.MAX_VALUE;
        if (nVar4 != null && (offset3 = (nVar4.getOffset() + nVar4.C()) - k67.bc_.G(sVar)) < 0) {
            offset3 = 0;
        }
        int i39 = offset + i24;
        if (i39 >= offset2) {
            offset2 = i39;
        }
        if (offset2 <= offset3) {
            offset3 = offset2;
        }
        return Integer.valueOf(offset3);
    }

    public static final void CR(mm mmVar, int i) {
        mmVar.T0.G(new k42.g(new g35.h(i), k42.p.CH, null, null, 0, 28));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    public static final f04.f6 CS(mm mmVar, f04.f7 f7Var) {
        int iX = d2.fn.X(f7Var.CG);
        boolean zB = false;
        if (iX != 0) {
            zB = true;
            if (iX != 1) {
                zB = mp.B(mmVar);
            }
        }
        if (!mmVar.Q4.Q() && !mmVar.Q0.J().C()) {
            p51.p pVar = pd.B;
            if (mmVar.PZ.K()) {
                if (!zB) {
                    return f04.f6.CG;
                }
            }
        } else if (!zB && !DX(mmVar, f7Var) && (!BJ(mmVar) || !mp.B(mmVar))) {
            return f04.f6.CG;
        }
        if (!pd.V(mmVar) || DX(mmVar, f7Var)) {
            return null;
        }
        return f04.f6.CH;
    }

    public static final void CT(mm mmVar, boolean z) {
        p51.q qVar;
        Object obj;
        Set set;
        c72.bt btVar;
        p90.c7 c7VarK;
        f61.q qVar2 = mmVar.PX.Q().CH;
        if (qVar2.BB == mmVar.QS().M) {
            qVar2.BB = null;
        }
        k32.bp bpVar = (k32.bp) ((kl) mmVar.Q1.D).invoke();
        if ((bpVar != null ? bpVar.B : null) != null) {
            f61.q qVar3 = mmVar.PX.Q().CH;
            f15.fc fcVar = qVar3.B1;
            if (fcVar != null) {
                fcVar.BX();
            }
            f61.j jVar = qVar3.B5;
            if (jVar != null) {
                jVar.C(c72.bw.CH);
            }
        }
        if (z) {
            ct4 ct4VarQ = mmVar.PX.Q();
            f61.q qVar4 = ct4VarQ.CH;
            f60.db dbVarF = ct4VarQ.CF.F();
            qVar4.B(dbVarF.BC(), false);
            f15.fc fcVar2 = qVar4.B1;
            if (fcVar2 != null) {
                fcVar2.BT();
            }
            f61.j jVar2 = qVar4.B5;
            if (jVar2 != null) {
                jVar2.C(c72.bs.CH);
            }
            List listL = dbVarF.L();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listL) {
                if (p70.q.H(((f88.kt) obj2).KB, f88.lv.CH)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj3 = arrayList.get(i);
                i++;
                d54.ss.Z(((f88.kt) obj3).CG.B, arrayList2);
            }
            Iterator it = ((Map) qVar4.V.get()).keySet().iterator();
            while (it.hasNext()) {
                String str = ((k32.d5) it.next()).B;
                f88.tp tpVar = (f88.tp) fq.H(dbVarF.BC(), str);
                String str2 = tpVar != null ? tpVar.C : null;
                if (p52.b2.BQ(arrayList2, str2 != null ? new k32.d5(str2) : null)) {
                    btVar = new c72.bt("queued_at_detach");
                } else if (tpVar != null && tpVar.G()) {
                    btVar = new c72.bt("left_under_error");
                } else if (tpVar == null || !qVar4.C(tpVar)) {
                    if (tpVar != null && !tpVar.J()) {
                        f61.x xVar = qVar4.R;
                        if (xVar == null) {
                            Long l = tpVar.N;
                            if (l == null) {
                                l = tpVar.V;
                            }
                            if (l != null) {
                            }
                        }
                        if (xVar != null) {
                            c09.b6 b6Var = xVar.B;
                            AtomicReference atomicReference = xVar.K;
                            f61.t tVar = (f61.t) d54.ss.B9(str, (Map) atomicReference.get());
                            if (tVar != null) {
                                xVar.D(tVar, new c72.bt(xVar.G(tVar) ? "reply_timeout_navigated" : "session_switch"));
                                d48.cw cwVar = xVar.H;
                                if (cwVar != null) {
                                    if (tVar.K() != null) {
                                        cwVar = null;
                                    }
                                    if (cwVar != null) {
                                        b6Var.getClass();
                                        tVar.R(p90.b9.BF(xVar.D, null, 0, new f52.b0((Object) cwVar, (Object) new c72.c5(c72.h.CODE_TURN_COMPLETE, (String) ((f11.b8) b6Var.CJ).invoke(Boolean.valueOf(tVar.F())), "navigated_away", 0L, tVar.D(), null, null, 3448), (byte) 4), 3));
                                        if (!((Map) atomicReference.get()).containsKey(new k32.d5(str)) && (c7VarK = tVar.K()) != null) {
                                            ((p90.cm) c7VarK).J(null);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    btVar = qVar4.G("navigated_away", tpVar);
                } else {
                    btVar = qVar4.T(tpVar);
                }
                qVar4.S(str, btVar);
            }
            e98.bk bkVar = qVar4.B0;
            qVar4.R(qVar4.Z("navigated_away", bkVar != null ? (f88.tp) fq.H(dbVarF.BC(), bkVar.Z()) : null));
            HashSet hashSetL = f60.dc.L(dbVarF);
            Iterator it2 = p52.b2.D5(dbVarF.BC().entrySet()).iterator();
            do {
                qVar = null;
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it2.next();
                String str3 = ((k32.d5) entry.getKey()).B;
                f88.tp tpVar2 = (f88.tp) entry.getValue();
                if (!tpVar2.J() && !d54.ss.B7(tpVar2.C, hashSetL)) {
                    f88.ts tsVar = tpVar2.B;
                    f88.tq tqVar = tsVar instanceof f88.tq ? (f88.tq) tsVar : null;
                    if (tqVar != null) {
                        qVar = new p51.q(new k32.d5(str3), tpVar2, tqVar);
                    }
                }
            } while (qVar == null);
            if (qVar != null) {
                String str4 = ((k32.d5) qVar.CF).B;
                f88.tp tpVar3 = (f88.tp) qVar.CG;
                f88.tq tqVar2 = (f88.tq) qVar.CH;
                if (tpVar3.BJ == null) {
                    AtomicReference atomicReference2 = qVar4.W;
                    do {
                        obj = atomicReference2.get();
                        set = (Set) obj;
                    } while (!b05.dg.W(atomicReference2, obj, p52.bs.B9(set, new k32.d5(str4))));
                    if (!d54.ss.B8(str4, set)) {
                        qVar4.W(f07.bb.C7(qVar4.Q, tpVar3, tqVar2, ((Number) qVar4.F.invoke()).longValue(), qVar4.H.R()));
                    }
                }
            }
        }
        if (z) {
            mmVar.PX.Q().BX(null);
        }
        mmVar.M7.P(mmVar.RP, mmVar.NH.BS);
    }

    public static final Object CV(mm mmVar, g51.l lVar) {
        c70.m2 m2VarVR = mmVar.VR();
        g36.r rVar = mmVar.M4;
        if (m2VarVR == c70.m2.SSE) {
            f60.fq fqVarM = mmVar.Q2.M();
            if ((fqVarM != null ? fqVarM.JX : null) == f60.fk.CL && g36.s.G(rVar)) {
                DF(mmVar);
            }
            Object objJ = g36.s.J(rVar, new n4(mmVar, (byte) 1), new kt(mmVar, (byte) 4), new n4(mmVar, (byte) 2), lVar);
            if (objJ == p59.b.CF) {
                return objJ;
            }
        }
        return p51.b2.B;
    }

    public static final p51.h CW(h9.bf bfVar) {
        bfVar.CD(-1199140787);
        g16.b2 b2VarB = g17.b.B(bfVar);
        boolean zL = bfVar.L(b2VarB);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = p51.j.D(new d54.cv(b2VarB, (byte) 22));
            bfVar.CQ(objBV);
        }
        p51.h hVar = (p51.h) objBV;
        bfVar.Z(false);
        return hVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    public static final h9.c6 CX(c63.d dVar, e6.b8 b8Var, p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        o6.h hVar;
        p69.b bVarBJ = k67.bc_.BJ(mVar);
        boolean zD8 = D8(b8Var, mVar);
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            j4.l lVarB = j4.k.B();
            p69.g gVarG = lVarB != null ? lVarB.G() : null;
            j4.l lVarC = j4.k.C(lVarB);
            if (dVar != null) {
                try {
                    b76.v vVar = (b76.v) dVar.CG;
                    k32.d5 d5Var = (k32.d5) bVar.invoke();
                    hVar = (o6.h) vVar.BX(d5Var != null ? d5Var.B : null, ((o6.k) bVarBJ.invoke()).B);
                    if (hVar == null || (zD8 && !((Boolean) bVar2.invoke()).booleanValue())) {
                        hVar = null;
                    }
                } catch (Throwable th) {
                    j4.k.F(lVarB, lVarC, gVarG);
                    throw th;
                }
            } else {
                hVar = null;
            }
            j4.k.F(lVarB, lVarC, gVarG);
            objBV = h9.j.BH(new o6.h(hVar != null ? hVar.CF : 0.0f));
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        b76.v vVar2 = dVar != null ? (b76.v) dVar.CG : null;
        if (vVar2 == null) {
            bfVar.CD(-1357324794);
            bfVar.Z(false);
            return c6Var;
        }
        bfVar.CD(1895877979);
        boolean z = true;
        if ((((i & 896) ^ 384) <= 256 || !bfVar.L(bVar)) && (i & 384) != 256) {
            z = false;
        }
        boolean z8 = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar.L(b8Var)) && (i & 48) != 32) {
            z8 = false;
        }
        boolean z10 = z | z8;
        Object objBV2 = bfVar.BV();
        if (z10 || objBV2 == bsVar) {
            objBV2 = new d38.b2((Object) bVar, (Object) b8Var, (byte) 3);
            bfVar.CQ(objBV2);
        }
        p69.b bVar3 = (p69.b) objBV2;
        Object objBV3 = bfVar.BV();
        if (objBV3 == bsVar) {
            objBV3 = new d54.v3(c6Var, (byte) 24);
            bfVar.CQ(objBV3);
        }
        vVar2.B1(bVar3, bVarBJ, (p69.b) objBV3, bfVar, 4480);
        bfVar.Z(false);
        return c6Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0011  */
    public static final d5 CZ(d4 d4Var, h9.m mVar) {
        boolean z;
        h9.c6 c6VarBS = h9.j.BS(d4Var, mVar);
        if (!d4Var.L && !d4Var.M) {
            z = d4Var.N;
        }
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = h0.ct.M(0, bfVar);
        }
        h9.cf cfVar = (h9.cf) objBV;
        Boolean boolValueOf = Boolean.valueOf(z);
        boolean zM = bfVar.M(z);
        Object objBV2 = bfVar.BV();
        if (zM || objBV2 == bsVar) {
            objBV2 = new b7.b1(z, (Object) cfVar, (byte) 5);
            bfVar.CQ(objBV2);
        }
        h9.j.J(boolValueOf, (p69.g) objBV2, bfVar);
        Object objBV3 = bfVar.BV();
        if (objBV3 == bsVar) {
            objBV3 = new d5(new d78.b1(cfVar, c6VarBS));
            bfVar.CQ(objBV3);
        }
        return (d5) objBV3;
    }

    public static final void D(e6.b8 b8Var, d16 d16Var, db6 db6Var, boolean z, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1059789751);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(b8Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(d16Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.L(db6Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.M(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.N(bVar) ? 16384 : 8192;
        }
        if (bfVar.C1((i24 & 9363) != 9362, i24 & 1)) {
            h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
            Boolean boolValueOf = Boolean.valueOf(z);
            int i39 = i24 & 112;
            boolean z8 = (i39 == 32) | ((i24 & 7168) == 2048);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (z8 || objBV == bsVar) {
                objBV = new d70.br(z, d16Var, (p58.f) null);
                bfVar.CQ(objBV);
            }
            h9.j.P(d16Var, boolValueOf, (p69.j) objBV, bfVar);
            boolean zL = (i39 == 32) | bfVar.L(c6VarBS) | ((i24 & 14) == 4) | ((i24 & 896) == 256);
            Object objBV2 = bfVar.BV();
            if (zL || objBV2 == bsVar) {
                objBV2 = new d37.cc((Object) b8Var, (Object) db6Var, (Object) d16Var, (Object) c6VarBS, (p58.f) null, (byte) 14);
                bfVar.CQ(objBV2);
            }
            h9.j.N(b8Var, d16Var, db6Var, (p69.j) objBV2, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new br(b8Var, d16Var, db6Var, z, bVar, i, (byte) 0);
        }
    }

    public static final p69.j D0(final mm mmVar, final e6.b8 b8Var, final e32.k0 k0Var, final d9 d9Var, final p69.b bVar, final p69.b bVar2, final p69.b bVar3, final p69.g gVar, final p69.b bVar4, final boolean z, final e19.cw cwVar, final p69.b bVar5, final e32.rb rbVar, final p69.b bVar6, h9.m mVar) {
        e36.ds dsVar;
        e62.q qVar = (e62.q) ((h9.b3) mmVar.QG.V).getValue();
        boolean z8 = false;
        if (qVar != null && mmVar.PW.H()) {
            z8 = true;
        }
        boolean z10 = false;
        if (qVar != null && mmVar.WG()) {
            if (mmVar.PZ.B(f88.dz.JZ)) {
                z10 = true;
            }
        }
        p69.g gVar2 = d9Var.N;
        boolean zL = ((h9.bf) mVar).L(mmVar);
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        Class cls = null;
        byte b = 0;
        if (zL || objBV == bsVar) {
            objBV = new nv(0, mmVar, cls, "", "acd5e2d2e0e1", b, (byte) 8);
            bfVar.CQ(objBV);
        }
        p69.b bVar7 = (p69.b) ((p70.m) objBV);
        e62.r rVar = mmVar.QH;
        boolean zN = bfVar.N(rVar);
        Object objBV2 = bfVar.BV();
        if (zN || objBV2 == bsVar) {
            objBV2 = new b70.b6(2, rVar, cls, "", "9d7987ec44ad", b, (byte) 28);
            bfVar.CQ(objBV2);
        }
        p69.j jVar = (p69.j) ((p70.m) objBV2);
        bfVar.CD(-995237220);
        i88.bv bvVar = (i88.bv) g17.b.C(i88.bv.class, bfVar);
        i88.h hVar = (i88.h) g17.b.C(i88.h.class, bfVar);
        boolean zN2 = bfVar.N(bvVar);
        Object objBV3 = bfVar.BV();
        if (zN2 || objBV3 == bsVar) {
            objBV3 = new e62.s(bvVar, b);
            bfVar.CQ(objBV3);
        }
        p69.b bVar8 = (p69.b) objBV3;
        boolean zN3 = bfVar.N(hVar);
        Object objBV4 = bfVar.BV();
        if (zN3 || objBV4 == bsVar) {
            objBV4 = new e32.dt(hVar, (byte) 19);
            bfVar.CQ(objBV4);
        }
        p69.b bVar9 = (p69.b) objBV4;
        if (qVar == null || z8 || !((Boolean) bVar8.invoke()).booleanValue()) {
            dsVar = null;
        } else {
            String str = qVar.C;
            String str2 = null;
            if (str != null) {
                k32.f2 f2Var = new k32.f2(str);
                if (gVar2 == null || !((Boolean) bVar9.invoke()).booleanValue()) {
                    f2Var = null;
                }
                if (f2Var != null) {
                    str2 = f2Var.B;
                }
            }
            e62.t tVar = str2 != null ? new e62.t(gVar2, str2, (byte) 0) : null;
            p69.b bVar10 = bVar7;
            if (!z10) {
                bVar10 = null;
            }
            dsVar = new e36.ds(tVar, bVar10, new e54.bw(jVar, qVar, str2, (byte) 12));
        }
        e36.ds dsVar2 = null;
        if (dsVar != null) {
            boolean zM = bfVar.M(dsVar.B != null) | bfVar.M(dsVar.C != null) | bfVar.L(qVar) | bfVar.L(gVar2) | bfVar.L(bVar7) | bfVar.L(jVar);
            Object objBV5 = bfVar.BV();
            if (zM || objBV5 == bsVar) {
                bfVar.CQ(dsVar);
                objBV5 = dsVar;
            }
            dsVar2 = (e36.ds) objBV5;
        }
        bfVar.Z(false);
        boolean zL2 = bfVar.L(mmVar) | bfVar.L(b8Var) | bfVar.L(k0Var) | bfVar.L(d9Var) | bfVar.L(bVar) | bfVar.L(bVar2) | bfVar.L(bVar3) | bfVar.L(gVar) | bfVar.L(bVar4) | bfVar.L(dsVar2) | bfVar.M(z) | bfVar.L(cwVar) | bfVar.L(bVar5) | bfVar.L(rbVar) | bfVar.L(bVar6);
        Object objBV6 = bfVar.BV();
        if (zL2 || objBV6 == bsVar) {
            final e36.ds dsVar3 = dsVar2;
            objBV6 = new p69.j() { // from class: d98.q1
                /* JADX WARN: Code duplicated, block: B:148:0x0527  */
                /* JADX WARN: Code duplicated, block: B:389:0x0c8d  */
                /* JADX WARN: Code duplicated, block: B:413:0x0d89  */
                /* JADX WARN: Code duplicated, block: B:418:0x0d9c  */
                /* JADX WARN: Code duplicated, block: B:427:0x0dbd  */
                /* JADX WARN: Code duplicated, block: B:52:0x01b0  */
                /* JADX WARN: Code duplicated, block: B:96:0x03d2  */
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
                public final Object invoke(Object obj, Object obj2) {
                    e89.f1 f1VarBL;
                    e36.cc ccVar;
                    e89.f1 f1Var;
                    boolean z11;
                    e36.cc ccVar2;
                    String strS;
                    final e36.cc ccVar3;
                    e36.cc ccVar4;
                    e36.cc ccVar5;
                    e36.p pVar;
                    e36.cc ccVarC4;
                    i9.d dVar;
                    i9.d dVarG;
                    i9.d dVarG2;
                    i9.d dVarG3;
                    i9.d dVarG4;
                    i9.d dVarG5;
                    i9.d dVarG6;
                    i9.d dVarG7;
                    boolean z12;
                    i9.d dVarG8;
                    i9.d dVarG9;
                    i9.d dVarG10;
                    i9.d dVarG11;
                    i9.d dVarG12;
                    i9.d dVarG13;
                    boolean z13;
                    boolean z14;
                    boolean z15;
                    boolean z16;
                    String strS2;
                    String strS3;
                    ((Integer) obj2).getClass();
                    h9.bf bfVar2 = (h9.bf) ((h9.m) obj);
                    bfVar2.CD(2142918510);
                    final byte b44 = 0;
                    if (bfVar2.Q(gs.B) != null) {
                        o80.k.T();
                        return null;
                    }
                    bfVar2.CD(1146625817);
                    bfVar2.Z(false);
                    mm mmVar2 = mmVar;
                    boolean zL3 = bfVar2.L(mmVar2);
                    e32.k0 k0Var2 = k0Var;
                    boolean zL4 = zL3 | bfVar2.L(k0Var2);
                    d9 d9Var2 = d9Var;
                    boolean zL5 = zL4 | bfVar2.L(d9Var2);
                    p69.b bVar11 = bVar;
                    boolean zL6 = zL5 | bfVar2.L(bVar11);
                    Object objBV7 = bfVar2.BV();
                    h9.bs bsVar2 = h9.l.B;
                    if (zL6 || objBV7 == bsVar2) {
                        objBV7 = new qk(mmVar2, k0Var2, d9Var2, bVar11);
                        bfVar2.CQ(objBV7);
                    }
                    qk qkVar = (qk) objBV7;
                    e89.gj gjVar = mmVar2.XB;
                    e92.m6 m6Var = mmVar2.B79;
                    e92.bz bzVar = mmVar2.WW;
                    e92.l4 l4Var = mmVar2.W6;
                    e92.bj bjVar = mmVar2.BG5;
                    e89.cm cmVar = gjVar.H;
                    if (cmVar == null) {
                        bfVar2.CD(-708057729);
                        bfVar2.Z(false);
                        f1VarBL = null;
                    } else {
                        bfVar2.CD(2055369410);
                        f1VarBL = cmVar.BL(qkVar, bfVar2);
                        bfVar2.Z(false);
                    }
                    if (f1VarBL == null) {
                        bfVar2.CD(-707991916);
                        bfVar2.Z(false);
                        ccVar = null;
                    } else {
                        bfVar2.CD(-707991915);
                        boolean zL7 = bfVar2.L(f1VarBL);
                        Object objBV8 = bfVar2.BV();
                        if (zL7 || objBV8 == bsVar2) {
                            objBV8 = cz.DZ(f1VarBL);
                            bfVar2.CQ(objBV8);
                        }
                        ccVar = (e36.cc) objBV8;
                        bfVar2.Z(false);
                    }
                    p69.b bVar12 = bVar6;
                    boolean zL8 = bfVar2.L(bVar12);
                    Object objBV9 = bfVar2.BV();
                    if (zL8 || objBV9 == bsVar2) {
                        objBV9 = h9.dl.C(new c13.g(bVar12, (byte) 8));
                        bfVar2.CQ(objBV9);
                    }
                    kv kvVar = (kv) ((h9.dq) objBV9).getValue();
                    i9.d dVarG14 = null;
                    if (kvVar == null) {
                        bfVar2.CD(-707498985);
                        bfVar2.Z(false);
                        f1Var = null;
                    } else {
                        bfVar2.CD(2055387434);
                        bfVar2.CD(1416404631);
                        Iterator it = ((List) kvVar.Q.getValue()).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                bfVar2.Z(false);
                                f1Var = null;
                                break;
                            }
                            e30.b0 b0Var = (e30.b0) ((e89.hr) it.next());
                            e30.bq bqVar = b0Var.B;
                            e27.c cVar = bqVar.B5;
                            bfVar2.CD(1503197735);
                            String str3 = kvVar.L.RQ;
                            if (str3 != null && bqVar.W() && kvVar.B != null && b0Var.C(kvVar, str3)) {
                                h9.c6 c6VarW = f81.b9.W(((z9.b4) bfVar2.Q(b00.b1.B)).getLifecycle(), bfVar2);
                                p69.b bVar13 = (p69.b) g51.r.C(bfVar2, bfVar2.N(b0Var) | bfVar2.L(kvVar) | bfVar2.L(str3) | bfVar2.L(c6VarW), new e00.gd(b0Var, kvVar, str3, c6VarW, (byte) 12));
                                boolean zL9 = bfVar2.L(str3);
                                Object objBV10 = bfVar2.BV();
                                if (zL9 || objBV10 == bsVar2) {
                                    objBV10 = h9.j.BH(Boolean.FALSE);
                                    bfVar2.CQ(objBV10);
                                }
                                h9.c6 c6Var = (h9.c6) objBV10;
                                boolean zL10 = bfVar2.L(str3);
                                Object objBV11 = bfVar2.BV();
                                if (zL10 || objBV11 == bsVar2) {
                                    objBV11 = h9.j.BH(Boolean.FALSE);
                                    bfVar2.CQ(objBV11);
                                }
                                h9.c6 c6Var2 = (h9.c6) objBV11;
                                if (bqVar.X()) {
                                    z11 = ((Boolean) bVar13.invoke()).booleanValue();
                                }
                                k32.c7 c7Var = new k32.c7(str3);
                                Boolean bool = (Boolean) c6Var.getValue();
                                bool.getClass();
                                h9.j.P(c7Var, bool, (p69.j) g51.r.C(bfVar2, bfVar2.L(c6Var) | bfVar2.L(c6Var2), new d71.gv(c6Var, c6Var2, (byte) 3)), bfVar2);
                                k32.c7 c7Var2 = new k32.c7(str3);
                                Boolean bool2 = (Boolean) c6Var.getValue();
                                bool2.getClass();
                                Boolean boolValueOf = Boolean.valueOf(bqVar.Q());
                                d00.b5 b5Var = (d00.b5) cVar.invoke();
                                h9.j.Q(new Object[]{c7Var2, bool2, boolValueOf, b5Var != null ? b5Var.B : null, Boolean.valueOf(z11), Boolean.valueOf(bqVar.J()), Boolean.valueOf(bqVar.B2(str3))}, (p69.j) g51.r.C(bfVar2, bfVar2.L(c6Var) | bfVar2.N(b0Var) | bfVar2.L(str3) | bfVar2.L(bVar13), new b26((Object) b0Var, (Object) str3, (Object) bVar13, c6Var, (byte) 14)), bfVar2);
                                d00.ct ctVarV = bqVar.V();
                                if (ctVarV == null) {
                                    bfVar2.CD(-1859136196);
                                    if (!bqVar.Q() || ((Boolean) bqVar.BC.getValue()).booleanValue() || bqVar.B0() || ((Boolean) c6Var2.getValue()).booleanValue()) {
                                        bfVar2.Z(false);
                                        bfVar2.Z(false);
                                        f1Var = null;
                                    } else {
                                        d00.b5 b5Var2 = (d00.b5) cVar.invoke();
                                        boolean zL11 = bfVar2.L(str3) | bfVar2.L(b5Var2 != null ? b5Var2.B : null);
                                        Object objBV12 = bfVar2.BV();
                                        if (zL11 || objBV12 == bsVar2) {
                                            objBV12 = new e89.f1("guided-first-chat-card-deciding", "", null, p84.k.CG, null, new e06.b(c6Var, (byte) 27), false, null, false, null, 1984);
                                            bfVar2.CQ(objBV12);
                                        }
                                        f1Var = (e89.f1) objBV12;
                                        bfVar2.Z(false);
                                        bfVar2.Z(false);
                                    }
                                } else {
                                    bfVar2.CD(-1858614373);
                                    bfVar2.Z(false);
                                    String str4 = ctVarV.K;
                                    if (str4 == null || p79.x.D1(str4) || !bqVar.B2(str3) || bqVar.B0()) {
                                        bfVar2.Z(false);
                                        f1Var = null;
                                    } else {
                                        h9.j.L(bfVar2, p51.b2.B, (p69.j) g51.r.C(bfVar2, bfVar2.N(b0Var), new bb8(b0Var, (byte) 12)));
                                        k08.z zVarQ = b0Var.C.Q();
                                        List listT = bqVar.T();
                                        boolean zBooleanValue = ((Boolean) b0Var.D.invoke()).booleanValue();
                                        boolean zL12 = bfVar2.L(listT) | bfVar2.L(zVarQ) | bfVar2.M(zBooleanValue);
                                        Object objBV13 = bfVar2.BV();
                                        Object obj3 = objBV13;
                                        if (zL12 || objBV13 == bsVar2) {
                                            ArrayList arrayList = new ArrayList(p52.b3.B5(listT, 10));
                                            Iterator it2 = listT.iterator();
                                            while (it2.hasNext()) {
                                                arrayList.add(j77.z.BW((k09.np) it2.next(), zVarQ, zBooleanValue));
                                            }
                                            bfVar2.CQ(arrayList);
                                            obj3 = arrayList;
                                        }
                                        List list = (List) obj3;
                                        boolean zL13 = bfVar2.L(ctVarV) | bfVar2.L(list) | bfVar2.L(str3);
                                        Object objBV14 = bfVar2.BV();
                                        if (zL13 || objBV14 == bsVar2) {
                                            objBV14 = new e89.f1("guided-first-chat-card", ctVarV.C, ctVarV.D, p83.b.B(new e89.f0(str4, new e19.c5((Object) b0Var, (Object) str3, (byte) 14))), new e00.g6(b0Var, (byte) 15), new e19.c5((Object) b0Var, (Object) bVar13, (byte) 15), false, null, false, new i9.d(-1986268149, new d72.kj(list, (byte) 3), true), 3008);
                                            bfVar2.CQ(objBV14);
                                        }
                                        f1Var = (e89.f1) objBV14;
                                        bfVar2.Z(false);
                                    }
                                }
                            } else {
                                bfVar2.Z(false);
                                f1Var = null;
                            }
                            if (f1Var != null) {
                                bfVar2.Z(false);
                                break;
                            }
                        }
                        bfVar2.Z(false);
                    }
                    if (f1Var == null) {
                        bfVar2.CD(-707468326);
                        bfVar2.Z(false);
                        ccVar2 = null;
                    } else {
                        bfVar2.CD(-707468325);
                        boolean zL14 = bfVar2.L(f1Var);
                        Object objBV15 = bfVar2.BV();
                        if (zL14 || objBV15 == bsVar2) {
                            objBV15 = cz.DZ(f1Var);
                            bfVar2.CQ(objBV15);
                        }
                        ccVar2 = (e36.cc) objBV15;
                        bfVar2.Z(false);
                    }
                    boolean zL15 = bfVar2.L(mmVar2);
                    Object objBV16 = bfVar2.BV();
                    if (zL15 || objBV16 == bsVar2) {
                        objBV16 = h9.dl.C(new q2(mmVar2, (byte) 2));
                        bfVar2.CQ(objBV16);
                    }
                    h9.dq dqVar = (h9.dq) objBV16;
                    String strS4 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140b44, bfVar2);
                    boolean zL16 = bfVar2.L(mmVar2);
                    e6.b8 b8Var2 = b8Var;
                    boolean zL17 = zL16 | bfVar2.L(b8Var2);
                    p69.b bVar14 = bVar5;
                    boolean zL18 = zL17 | bfVar2.L(bVar14);
                    Object objBV17 = bfVar2.BV();
                    if (zL18 || objBV17 == bsVar2) {
                        objBV17 = h9.dl.C(new d54.vp(bVar14, mmVar2, b8Var2, (byte) 16));
                        bfVar2.CQ(objBV17);
                    }
                    h9.dq dqVar2 = (h9.dq) objBV17;
                    String text = null;
                    if (m6Var.N() && ((Boolean) dqVar2.getValue()).booleanValue()) {
                        bfVar2.CD(-706163504);
                        e89.t6 t6VarC8 = d72.nx.C8(m6Var.G(), bfVar2);
                        text = t6VarC8 != null ? t6VarC8.getText() : null;
                        bfVar2.Z(false);
                    } else {
                        bfVar2.CD(-706153585);
                        bfVar2.Z(false);
                    }
                    boolean zL19 = bfVar2.L(mmVar2);
                    Object objBV18 = bfVar2.BV();
                    if (zL19 || objBV18 == bsVar2) {
                        objBV18 = h9.dl.C(new q2(mmVar2, (byte) 3));
                        bfVar2.CQ(objBV18);
                    }
                    cw8 cw8Var = (cw8) ((h9.dq) objBV18).getValue();
                    if (cw8Var != null) {
                        bfVar2.CD(2055447808);
                        j77.f7.D(bfVar2, 6);
                    } else {
                        bfVar2.CD(-705579340);
                    }
                    bfVar2.Z(false);
                    if (cw8Var == null) {
                        bfVar2.CD(-705529772);
                        bfVar2.Z(false);
                        strS = null;
                    } else {
                        bfVar2.CD(-705529771);
                        strS = g35.f.S(cw8Var.C, bfVar2);
                        bfVar2.Z(false);
                    }
                    String str5 = null;
                    i9.d dVarG15 = null;
                    if (cw8Var == null || strS == null || ((Boolean) dqVar.getValue()).booleanValue()) {
                        bfVar2.CD(-703756912);
                        bfVar2.Z(false);
                        ccVar3 = null;
                    } else {
                        bfVar2.CD(-705263140);
                        boolean zN4 = bjVar.N();
                        if (!((Set) mmVar2.P5.getValue()).contains(cw8Var.getKey())) {
                            z16 = zN4;
                        }
                        g35.h hVar2 = cw8Var.D;
                        if (hVar2 == null) {
                            bfVar2.CD(-705003175);
                            bfVar2.Z(false);
                            strS2 = null;
                        } else {
                            bfVar2.CD(-705003174);
                            strS2 = g35.f.S(hVar2.B, bfVar2);
                            bfVar2.Z(false);
                        }
                        g35.h hVar3 = cw8Var.F;
                        if (hVar3 == null) {
                            bfVar2.CD(-704915879);
                            bfVar2.Z(false);
                            strS3 = null;
                        } else {
                            bfVar2.CD(-704915878);
                            strS3 = g35.f.S(hVar3.B, bfVar2);
                            bfVar2.Z(false);
                        }
                        boolean zL20 = bfVar2.L(cw8Var.getKey()) | bfVar2.L(strS) | bfVar2.L(strS2) | bfVar2.L(strS3) | bfVar2.M(z16);
                        Object objBV19 = bfVar2.BV();
                        if (zL20 || objBV19 == bsVar2) {
                            p51.k kVar = new p51.k(cw8Var.B, strS3);
                            String str6 = strS;
                            if (strS3 != null) {
                                str6 = null;
                            }
                            if (strS3 != null) {
                                strS2 = p52.b2.C9(p52.t.C0(new String[]{strS, strS2}), " ", null, null, null, 62);
                            }
                            e36.cm cmVar2 = strS3 != null ? new e36.cm(strS3, (g86.bt) null, (Boolean) null, new ql(k0Var2.PC, (byte) 9), 14) : null;
                            d68.hd hdVar = new d68.hd((byte) 28);
                            d47.dh dhVar = new d47.dh((byte) 0, z16);
                            d54.bm9 bm9Var = new d54.bm9(mmVar2, cw8Var, (byte) 29);
                            if (!z16) {
                                bm9Var = null;
                            }
                            objBV19 = new e36.cc(kVar, str6, strS2, cmVar2, null, hdVar, dhVar, bm9Var, null, 0, null, null, null, null, new p51.k(cw8Var.getKey(), Boolean.valueOf(z16)), null, false, 1769216);
                            bfVar2.CQ(objBV19);
                        }
                        ccVar3 = (e36.cc) objBV19;
                        bfVar2.Z(false);
                    }
                    String strQ = null;
                    i9.d dVarG16 = null;
                    if (((Boolean) dqVar.getValue()).booleanValue()) {
                        bfVar2.CD(-703654085);
                        boolean zL21 = bfVar2.L(strS4);
                        Object objBV20 = bfVar2.BV();
                        if (zL21 || objBV20 == bsVar2) {
                            objBV20 = new e36.cc("reply-waits-for-network", strS4, null, null, null, new d89.h6((byte) 19), null, null, null, 0, null, null, null, null, null, null, false, 2097088);
                            bfVar2.CQ(objBV20);
                        }
                        ccVar4 = (e36.cc) objBV20;
                        bfVar2.Z(false);
                    } else {
                        bfVar2.CD(2055513435);
                        bfVar2.Z(false);
                        ccVar4 = ccVar;
                    }
                    if (text == null) {
                        bfVar2.CD(-703520073);
                        bfVar2.Z(false);
                        ccVar5 = null;
                    } else {
                        bfVar2.CD(-703520072);
                        boolean zL22 = bfVar2.L(mmVar2) | bfVar2.L(text);
                        Object objBV21 = bfVar2.BV();
                        if (zL22 || objBV21 == bsVar2) {
                            objBV21 = new e36.cc("reconnecting", text, null, null, null, new q2(mmVar2, (byte) 5), new q2(mmVar2, (byte) 4), null, null, 0, null, null, null, null, null, null, false, 2097024);
                            bfVar2.CQ(objBV21);
                        }
                        ccVar5 = (e36.cc) objBV21;
                        bfVar2.Z(false);
                    }
                    d00.b5 b5VarK = bjVar.K();
                    if (b5VarK == null) {
                        bfVar2.CD(-703173927);
                        bfVar2.Z(false);
                        pVar = null;
                    } else {
                        bfVar2.CD(-703173926);
                        boolean zL23 = bfVar2.L(mmVar2) | bfVar2.L(b5VarK);
                        Object objBV22 = bfVar2.BV();
                        if (zL23 || objBV22 == bsVar2) {
                            objBV22 = new e36.p(b5VarK, new ql(bjVar, (byte) 8), new q2(mmVar2, (byte) 6), new dl(bjVar, (byte) 22), new dl(bjVar, (byte) 23), new dl(bjVar, (byte) 24), new q2(mmVar2, b44), b5VarK.D == d00.c8.CN ? new dl(mmVar2, (byte) 25) : null);
                            bfVar2.CQ(objBV22);
                        }
                        pVar = (e36.p) objBV22;
                        bfVar2.Z(false);
                    }
                    final e32.p2 p2VarN = e19.bw.N(mmVar2);
                    f60.fq fqVar = (f60.fq) mmVar2.PZ.H.getValue();
                    if (fqVar == null) {
                        bfVar2.CD(-702249352);
                        bfVar2.Z(false);
                    } else {
                        bfVar2.CD(-702249351);
                        ff ffVar = d9Var2.B6;
                        if (fqVar.JX == f60.fk.CK) {
                            strQ = d37.b5.Q(bfVar2, -1007993857, R.string._0_resource_name_obfuscated_res_0x7f141227, bfVar2, false);
                        } else {
                            if ((ffVar != null ? ffVar.D : null) != null) {
                                bfVar2.CD(-1182819169);
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(-1007985979);
                                bfVar2.Z(false);
                                strQ = fqVar.JZ;
                            }
                        }
                        bfVar2.Z(false);
                    }
                    d14.h hVarD = l4Var.D();
                    d14.h hVarBP = cz.BP(mmVar2);
                    p51.k kVar2 = hVarBP != null ? (p51.k) mmVar2.BH5.M.getValue() : null;
                    i9.d dVarB3 = e36.l.B3(bfVar2);
                    boolean z17 = z;
                    boolean zM2 = bfVar2.M(z17) | bfVar2.L(mmVar2);
                    Object objBV23 = bfVar2.BV();
                    if (zM2 || objBV23 == bsVar2) {
                        objBV23 = new q3(z17, mmVar2);
                        bfVar2.CQ(objBV23);
                    }
                    p69.b bVar15 = (p69.b) objBV23;
                    c86.g gVar3 = (c86.g) mmVar2.RW.getValue();
                    boolean zL24 = bfVar2.L(bVar15) | bfVar2.L(ccVar) | bfVar2.N(p2VarN) | bfVar2.L(hVarBP) | bfVar2.L(dVarB3);
                    Object objBV24 = bfVar2.BV();
                    if (zL24 || objBV24 == bsVar2) {
                        objBV24 = new d37.m(ccVar, p2VarN, hVarBP, dVarB3, bVar15, (byte) 10);
                        bfVar2.CQ(objBV24);
                    }
                    p69.b bVar16 = (p69.b) objBV24;
                    boolean zL25 = bfVar2.L(mmVar2);
                    e32.rb rbVar2 = rbVar;
                    boolean zL26 = zL25 | bfVar2.L(rbVar2);
                    Object objBV25 = bfVar2.BV();
                    if (zL26 || objBV25 == bsVar2) {
                        objBV25 = new d54.bm9(mmVar2, rbVar2, (byte) 27);
                        bfVar2.CQ(objBV25);
                    }
                    e36.cc ccVarC = e36.k.C(gVar3, bVar16, (p69.b) objBV25, bfVar2);
                    if (ccVarC == null) {
                        bfVar2.CD(-701194607);
                        ccVarC4 = cz.C4(bfVar2);
                        if (ccVarC4 == null || ((Boolean) bVar15.invoke()).booleanValue()) {
                            ccVarC4 = null;
                        }
                        bfVar2.Z(false);
                    } else {
                        bfVar2.CD(2055589747);
                        bfVar2.Z(false);
                        ccVarC4 = ccVarC;
                    }
                    e36.dt dtVarF3 = cz.F3(mmVar2, k0Var2, d9Var2, bVar11);
                    p69.g gVar4 = d9Var2.BV;
                    e36.dt dtVarB38 = dtVarF3;
                    if (gVar4 != null) {
                        dtVarB38 = e36.dt.B38(dtVarF3, new d54.x1(gVar4, (byte) 4), gVar4, null, 381);
                    }
                    m4.dt dtVar = (m4.dt) bfVar2.Q(m4.cm.X);
                    Object objBV26 = bfVar2.BV();
                    if (objBV26 == bsVar2) {
                        objBV26 = h9.j.B0(bfVar2);
                        bfVar2.CQ(objBV26);
                    }
                    p90.b8 b8Var3 = (p90.b8) objBV26;
                    d14.h hVarCD = bzVar.B().CD();
                    d14.b bVar17 = hVarCD != null ? hVarCD.D : null;
                    if (bVar17 == null) {
                        bfVar2.CD(-700822670);
                        bfVar2.Z(false);
                    } else {
                        bfVar2.CD(-700822669);
                        e36.bh bhVar = (e36.bh) g17.b.C(e36.bh.class, bfVar2);
                        boolean zN5 = bfVar2.N(bhVar) | bfVar2.L(bVar17);
                        Object objBV27 = bfVar2.BV();
                        if (zN5 || objBV27 == bsVar2) {
                            objBV27 = new d77.p(bhVar, bVar17, (byte) 15);
                            bfVar2.CQ(objBV27);
                        }
                        h9.j.L(bfVar2, bVar17, (p69.j) objBV27);
                        bfVar2.Z(false);
                    }
                    boolean zL27 = bfVar2.L(mmVar2) | bfVar2.N(k0Var2);
                    Object objBV28 = bfVar2.BV();
                    if (zL27 || objBV28 == bsVar2) {
                        objBV28 = new d37.bp(mmVar2, k0Var2, (byte) 28);
                        bfVar2.CQ(objBV28);
                    }
                    p69.j jVar2 = (p69.j) objBV28;
                    String strRK = k0Var2.RK();
                    final byte b56 = 1;
                    if (strRK == null) {
                        bfVar2.CD(-700059202);
                        bfVar2.Z(false);
                    } else {
                        bfVar2.CD(-700059201);
                        boolean zL28 = bfVar2.L(mmVar2) | bfVar2.L(strRK);
                        Object objBV29 = bfVar2.BV();
                        if (zL28 || objBV29 == bsVar2) {
                            objBV29 = h9.dl.C(new jd(mmVar2, strRK, b56));
                            bfVar2.CQ(objBV29);
                        }
                        str5 = (String) ((h9.dq) objBV29).getValue();
                        bfVar2.Z(false);
                    }
                    e92.l3 l3Var = (e92.l3) l4Var.BJ.getValue();
                    if (l3Var == null || k0Var2.Z9()) {
                        l3Var = null;
                    }
                    e19.cw cwVar2 = cwVar;
                    if (l3Var == null) {
                        bfVar2.CD(-699752519);
                        bfVar2.Z(false);
                    } else {
                        bfVar2.CD(-699752518);
                        dVarG14 = i9.k.G(758511692, new d45.cp(l3Var, bVar11, mmVar2, k0Var2, cwVar2, d9Var2, (byte) 9), bfVar2);
                        bfVar2.Z(false);
                    }
                    boolean zL29 = bfVar2.L(mmVar2) | bfVar2.L(dtVar);
                    Object objBV30 = bfVar2.BV();
                    if (zL29 || objBV30 == bsVar2) {
                        objBV30 = new d54.bm9(mmVar2, dtVar, (byte) 28);
                        bfVar2.CQ(objBV30);
                    }
                    p69.b bVar18 = (p69.b) objBV30;
                    boolean zL30 = bfVar2.L(mmVar2);
                    Object objBV31 = bfVar2.BV();
                    if (zL30 || objBV31 == bsVar2) {
                        objBV31 = new q2(mmVar2, b56);
                        bfVar2.CQ(objBV31);
                    }
                    final b76.v vVar = new b76.v(bVar18, (p69.b) objBV31);
                    boolean z18 = p2VarN instanceof e32.nj;
                    e32.nd ndVar = e32.nd.B;
                    final p69.b bVar19 = bVar3;
                    if (z18) {
                        dVar = new i9.d(-1339761765, new p69.j() { // from class: e36.s
                            @Override // p69.j
                            public final Object invoke(Object obj4, Object obj5) {
                                byte b78 = b44;
                                p51.b2 b2Var = p51.b2.B;
                                p2 p2Var = p2VarN;
                                switch (b78) {
                                    case 0:
                                        h9.m mVar2 = (h9.m) obj4;
                                        if (!g51.d.J9(mVar2, ((Integer) obj5).intValue())) {
                                            ((h9.bf) mVar2).C4();
                                        } else {
                                            l.H(((nj) p2Var).B, bVar19, vVar, mVar2, 0, 0);
                                        }
                                        break;
                                    default:
                                        h9.m mVar3 = (h9.m) obj4;
                                        if (!g51.d.J9(mVar3, ((Integer) obj5).intValue())) {
                                            ((h9.bf) mVar3).C4();
                                        } else {
                                            l.L(((nk) p2Var).B, bVar19, vVar, mVar3, 0);
                                        }
                                        break;
                                }
                                return b2Var;
                            }
                        }, true);
                    } else if (p70.q.H(p2VarN, e32.nn.B)) {
                        dVar = new i9.d(-484425084, new e00.bw(bVar19, (byte) 1), true);
                    } else if (p2VarN instanceof e32.nk) {
                        final p69.b bVar20 = bVar2;
                        dVar = new i9.d(697807651, new p69.j() { // from class: e36.s
                            @Override // p69.j
                            public final Object invoke(Object obj4, Object obj5) {
                                byte b78 = b56;
                                p51.b2 b2Var = p51.b2.B;
                                p2 p2Var = p2VarN;
                                switch (b78) {
                                    case 0:
                                        h9.m mVar2 = (h9.m) obj4;
                                        if (!g51.d.J9(mVar2, ((Integer) obj5).intValue())) {
                                            ((h9.bf) mVar2).C4();
                                        } else {
                                            l.H(((nj) p2Var).B, bVar20, vVar, mVar2, 0, 0);
                                        }
                                        break;
                                    default:
                                        h9.m mVar3 = (h9.m) obj4;
                                        if (!g51.d.J9(mVar3, ((Integer) obj5).intValue())) {
                                            ((h9.bf) mVar3).C4();
                                        } else {
                                            l.L(((nk) p2Var).B, bVar20, vVar, mVar3, 0);
                                        }
                                        break;
                                }
                                return b2Var;
                            }
                        }, true);
                    } else {
                        if (!p70.q.H(p2VarN, ndVar) && !p70.q.H(p2VarN, e32.nf.B) && !p70.q.H(p2VarN, e32.nh.B) && !p70.q.H(p2VarN, e32.p1.B) && !(p2VarN instanceof e32.nc) && !(p2VarN instanceof e32.nl) && !(p2VarN instanceof e32.nt) && !(p2VarN instanceof e32.nv) && !(p2VarN instanceof e32.nw) && !(p2VarN instanceof e32.nx) && !(p2VarN instanceof e32.nz) && !(p2VarN instanceof e32.p0) && p2VarN != null) {
                            o80.k.X();
                        }
                        dVar = null;
                    }
                    if (k0Var2.Z9()) {
                        dVar = null;
                    }
                    if (k0Var2.XQ()) {
                        bfVar2.CD(-697494261);
                        dVarG16 = i9.k.G(194614403, new d2.bt(k0Var2, cwVar2, mmVar2, ccVar3, (byte) 17), bfVar2);
                        bfVar2.Z(false);
                    } else if (k0Var2.Z9()) {
                        bfVar2.CD(-696488435);
                        if (ccVar == null) {
                            bfVar2.CD(-696488436);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(-696488435);
                            final e36.cc ccVar6 = ccVar;
                            dVarG16 = i9.k.G(1457648423, new p69.j() { // from class: d98.q5
                                @Override // p69.j
                                public final Object invoke(Object obj4, Object obj5) {
                                    byte b78 = b44;
                                    p51.b2 b2Var = p51.b2.B;
                                    e36.cc ccVar7 = ccVar6;
                                    h9.m mVar2 = (h9.m) obj4;
                                    int iIntValue = ((Integer) obj5).intValue();
                                    switch (b78) {
                                        case 0:
                                            h9.bf bfVar3 = (h9.bf) mVar2;
                                            if (!bfVar3.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                                bfVar3.C4();
                                            } else {
                                                e36.cl.C(ccVar7, null, bfVar3, 0);
                                            }
                                            break;
                                        case 1:
                                            h9.bf bfVar4 = (h9.bf) mVar2;
                                            if (!bfVar4.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                                bfVar4.C4();
                                            } else {
                                                e36.cl.C(ccVar7, null, bfVar4, 0);
                                            }
                                            break;
                                        case 2:
                                            h9.bf bfVar5 = (h9.bf) mVar2;
                                            if (!bfVar5.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                                bfVar5.C4();
                                            } else {
                                                e36.cl.C(ccVar7, null, bfVar5, 0);
                                            }
                                            break;
                                        default:
                                            h9.bf bfVar6 = (h9.bf) mVar2;
                                            if (!bfVar6.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                                bfVar6.C4();
                                            } else {
                                                e36.cl.C(ccVar7, null, bfVar6, 0);
                                            }
                                            break;
                                    }
                                    return b2Var;
                                }
                            }, bfVar2);
                            bfVar2.Z(false);
                        }
                        bfVar2.Z(false);
                    } else {
                        bfVar2.CD(-696425784);
                        bfVar2.B4();
                    }
                    boolean zL31 = bfVar2.L(mmVar2) | bfVar2.L(hVarD);
                    Object objBV32 = bfVar2.BV();
                    if (zL31 || objBV32 == bsVar2) {
                        objBV32 = new d68.k1(hVarD, mmVar2, (byte) 13);
                        bfVar2.CQ(objBV32);
                    }
                    p69.j jVarF7 = cz.F7(hVarD, dtVarF3, d9Var2, (p69.g) objBV32);
                    d14.h hVarCD2 = bzVar.B().CD();
                    boolean zL32 = bfVar2.L(mmVar2) | bfVar2.L(jVar2);
                    Object objBV33 = bfVar2.BV();
                    if (zL32 || objBV33 == bsVar2) {
                        objBV33 = new q6(mmVar2, jVar2);
                        bfVar2.CQ(objBV33);
                    }
                    p69.j jVarF8 = cz.F7(hVarCD2, dtVarB38, d9Var2, (p69.g) objBV33);
                    if (jVarF8 == null) {
                        bfVar2.CD(-695265579);
                        bfVar2.B4();
                        dVarG = null;
                    } else {
                        bfVar2.CD(-695265578);
                        dVarG = i9.k.G(914034773, new d37.bp(mmVar2, jVarF8, (byte) 29), bfVar2);
                        bfVar2.B4();
                    }
                    e75.t tVar2 = mmVar2.CN;
                    c92.b9 b9VarB = mmVar2.WW.B();
                    tVar2.getClass();
                    boolean z19 = e75.t.K(b9VarB) == 2;
                    if (str5 == null) {
                        bfVar2.CD(-695088290);
                        bfVar2.B4();
                        dVarG2 = null;
                    } else {
                        bfVar2.CD(-695088289);
                        dVarG2 = i9.k.G(1707235361, new d2.bt(k0Var2, str5, cwVar2, ccVar3, (byte) 18), bfVar2);
                        bfVar2.B4();
                    }
                    e32.nl nlVar = p2VarN instanceof e32.nl ? (e32.nl) p2VarN : null;
                    if (nlVar == null) {
                        bfVar2.CD(-694404709);
                        bfVar2.B4();
                    } else {
                        bfVar2.CD(-694404708);
                        dVarG15 = i9.k.G(171164529, new d2.bt(nlVar, mmVar2, gVar, bVar4, (byte) 19), bfVar2);
                        bfVar2.B4();
                    }
                    c86.b3 b3VarG = mmVar2.WV.G();
                    if (b3VarG == null) {
                        bfVar2.CD(-693554565);
                        bfVar2.B4();
                        dVarG3 = null;
                    } else {
                        bfVar2.CD(-693554564);
                        dVarG3 = i9.k.G(-1351254544, new d50.cw((Object) b3VarG, (Object) mmVar2, (Object) b8Var3, z17, (byte) 2), bfVar2);
                        bfVar2.B4();
                    }
                    e32.nz nzVar = p2VarN instanceof e32.nz ? (e32.nz) p2VarN : null;
                    if (nzVar == null) {
                        bfVar2.CD(-692682907);
                        bfVar2.B4();
                        dVarG4 = null;
                    } else {
                        bfVar2.CD(-692682906);
                        dVarG4 = i9.k.G(897617411, new d45.bx(nzVar, (byte) 17), bfVar2);
                        bfVar2.B4();
                    }
                    final byte b78 = 1;
                    if (ccVar3 == null) {
                        bfVar2.CD(-692523846);
                        bfVar2.B4();
                        dVarG5 = null;
                    } else {
                        bfVar2.CD(-692523845);
                        dVarG5 = i9.k.G(-1389115230, new p69.j() { // from class: d98.q5
                            @Override // p69.j
                            public final Object invoke(Object obj4, Object obj5) {
                                byte b710 = b78;
                                p51.b2 b2Var = p51.b2.B;
                                e36.cc ccVar7 = ccVar3;
                                h9.m mVar2 = (h9.m) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                switch (b710) {
                                    case 0:
                                        h9.bf bfVar3 = (h9.bf) mVar2;
                                        if (!bfVar3.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                            bfVar3.C4();
                                        } else {
                                            e36.cl.C(ccVar7, null, bfVar3, 0);
                                        }
                                        break;
                                    case 1:
                                        h9.bf bfVar4 = (h9.bf) mVar2;
                                        if (!bfVar4.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                            bfVar4.C4();
                                        } else {
                                            e36.cl.C(ccVar7, null, bfVar4, 0);
                                        }
                                        break;
                                    case 2:
                                        h9.bf bfVar5 = (h9.bf) mVar2;
                                        if (!bfVar5.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                            bfVar5.C4();
                                        } else {
                                            e36.cl.C(ccVar7, null, bfVar5, 0);
                                        }
                                        break;
                                    default:
                                        h9.bf bfVar6 = (h9.bf) mVar2;
                                        if (!bfVar6.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                            bfVar6.C4();
                                        } else {
                                            e36.cl.C(ccVar7, null, bfVar6, 0);
                                        }
                                        break;
                                }
                                return b2Var;
                            }
                        }, bfVar2);
                        bfVar2.B4();
                    }
                    if (strQ == null) {
                        bfVar2.CD(-692335583);
                        bfVar2.B4();
                        dVarG6 = null;
                    } else {
                        bfVar2.CD(-692335582);
                        dVarG6 = i9.k.G(394961130, new q8(strQ, mmVar2, (byte) 0), bfVar2);
                        bfVar2.B4();
                    }
                    i9.d dVarB7 = e36.l.B7(bzVar.B(), dtVarF3, jVar2);
                    if (ccVar4 == null) {
                        bfVar2.CD(-692047469);
                        bfVar2.B4();
                        dVarG7 = null;
                    } else {
                        bfVar2.CD(-692047468);
                        dVarG7 = i9.k.G(-318935642, new d2.bt(ccVar4, ccVar, f1VarBL, mmVar2, (byte) 20), bfVar2);
                        bfVar2.B4();
                    }
                    if (!((Boolean) dqVar.getValue()).booleanValue() && f1VarBL != null && f1VarBL.H()) {
                        z12 = ((f88.hn) mmVar2.B54.B7.getValue()) != null;
                    }
                    if (p70.q.H(p2VarN, ndVar)) {
                        bfVar2.CD(-691574005);
                        dVarG8 = i9.k.G(634360136, new q9(bVar19, mmVar2, b44), bfVar2);
                        bfVar2.B4();
                    } else {
                        bfVar2.CD(-691404280);
                        bfVar2.B4();
                        dVarG8 = null;
                    }
                    if (hVarBP == null) {
                        bfVar2.CD(-691288620);
                        bfVar2.B4();
                        dVarG9 = null;
                    } else {
                        bfVar2.CD(-691288619);
                        dVarG9 = i9.k.G(296374582, new d45.cp(hVarBP, kVar2, dtVarF3, bVar11, d9Var2, mmVar2, (byte) 10), bfVar2);
                        bfVar2.B4();
                    }
                    if (ccVarC4 == null) {
                        bfVar2.CD(-690303533);
                        bfVar2.B4();
                        dVarG10 = null;
                    } else {
                        bfVar2.CD(-690303532);
                        dVarG10 = i9.k.G(1018788843, new d37.bn((Object) ccVarC4, (Object) ccVarC, (Object) mmVar2, (byte) 11), bfVar2);
                        bfVar2.B4();
                    }
                    e36.ds dsVar4 = dsVar3;
                    if (dsVar4 == null) {
                        bfVar2.CD(-690026920);
                        bfVar2.B4();
                        dVarG11 = null;
                    } else {
                        bfVar2.CD(-690026919);
                        dVarG11 = i9.k.G(-1497917585, new d45.bx(dsVar4, (byte) 18), bfVar2);
                        bfVar2.B4();
                    }
                    if (ccVar2 == null) {
                        bfVar2.CD(-689892194);
                        bfVar2.B4();
                        dVarG12 = null;
                    } else {
                        bfVar2.CD(-689892193);
                        final e36.cc ccVar7 = ccVar2;
                        final byte b88 = 2;
                        dVarG12 = i9.k.G(-1417613118, new p69.j() { // from class: d98.q5
                            @Override // p69.j
                            public final Object invoke(Object obj4, Object obj5) {
                                byte b710 = b88;
                                p51.b2 b2Var = p51.b2.B;
                                e36.cc ccVar8 = ccVar7;
                                h9.m mVar2 = (h9.m) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                switch (b710) {
                                    case 0:
                                        h9.bf bfVar3 = (h9.bf) mVar2;
                                        if (!bfVar3.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                            bfVar3.C4();
                                        } else {
                                            e36.cl.C(ccVar8, null, bfVar3, 0);
                                        }
                                        break;
                                    case 1:
                                        h9.bf bfVar4 = (h9.bf) mVar2;
                                        if (!bfVar4.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                            bfVar4.C4();
                                        } else {
                                            e36.cl.C(ccVar8, null, bfVar4, 0);
                                        }
                                        break;
                                    case 2:
                                        h9.bf bfVar5 = (h9.bf) mVar2;
                                        if (!bfVar5.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                            bfVar5.C4();
                                        } else {
                                            e36.cl.C(ccVar8, null, bfVar5, 0);
                                        }
                                        break;
                                    default:
                                        h9.bf bfVar6 = (h9.bf) mVar2;
                                        if (!bfVar6.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                            bfVar6.C4();
                                        } else {
                                            e36.cl.C(ccVar8, null, bfVar6, 0);
                                        }
                                        break;
                                }
                                return b2Var;
                            }
                        }, bfVar2);
                        bfVar2.B4();
                    }
                    if (ccVar5 == null) {
                        bfVar2.CD(-689752198);
                        bfVar2.B4();
                        dVarG13 = null;
                    } else {
                        bfVar2.CD(-689752197);
                        final e36.cc ccVar8 = ccVar5;
                        final byte b100 = 3;
                        dVarG13 = i9.k.G(-1150068221, new p69.j() { // from class: d98.q5
                            @Override // p69.j
                            public final Object invoke(Object obj4, Object obj5) {
                                byte b710 = b100;
                                p51.b2 b2Var = p51.b2.B;
                                e36.cc ccVar9 = ccVar8;
                                h9.m mVar2 = (h9.m) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                switch (b710) {
                                    case 0:
                                        h9.bf bfVar3 = (h9.bf) mVar2;
                                        if (!bfVar3.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                            bfVar3.C4();
                                        } else {
                                            e36.cl.C(ccVar9, null, bfVar3, 0);
                                        }
                                        break;
                                    case 1:
                                        h9.bf bfVar4 = (h9.bf) mVar2;
                                        if (!bfVar4.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                            bfVar4.C4();
                                        } else {
                                            e36.cl.C(ccVar9, null, bfVar4, 0);
                                        }
                                        break;
                                    case 2:
                                        h9.bf bfVar5 = (h9.bf) mVar2;
                                        if (!bfVar5.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                            bfVar5.C4();
                                        } else {
                                            e36.cl.C(ccVar9, null, bfVar5, 0);
                                        }
                                        break;
                                    default:
                                        h9.bf bfVar6 = (h9.bf) mVar2;
                                        if (!bfVar6.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                            bfVar6.C4();
                                        } else {
                                            e36.cl.C(ccVar9, null, bfVar6, 0);
                                        }
                                        break;
                                }
                                return b2Var;
                            }
                        }, bfVar2);
                        bfVar2.B4();
                    }
                    if (p2VarN == null) {
                        z13 = hVarD != null;
                    }
                    e36.x xVarB0 = e36.l.B0(dVarG14, dVar, dVarG16, jVarF7, dVarG, z19, dVarG2, dVarG15, dVarG3, dVarG4, dVarG5, pVar, dVarG6, dVarB7, dVarG7, z12, dVarG8, dVarG9, dVarB3, dVarG10, dVarG11, dVarG12, dVarG13, z13);
                    if (xVarB0.B == null) {
                        z14 = xVarB0.C;
                    }
                    b97.N(z14, bjVar, bfVar2, 0);
                    if (pVar != null && xVarB0.J == null && xVarB0.D == null) {
                        z15 = ((Boolean) pVar.J.invoke()).booleanValue() ? false : true;
                    }
                    Object objBV34 = bfVar2.BV();
                    if (objBV34 == bsVar2) {
                        objBV34 = new b76.bg((byte) 27);
                        bfVar2.CQ(objBV34);
                    }
                    b97.K(z15, bjVar, (p69.j) objBV34, bfVar2, 384);
                    if (xVarB0.H) {
                        bfVar2.CD(-1276437346);
                        h11.k.B(bfVar2, 0);
                    } else {
                        bfVar2.CD(-914831879);
                    }
                    bfVar2.B4();
                    bfVar2.B4();
                    return xVarB0;
                }
            };
            bfVar.CQ(objBV6);
        }
        return (p69.j) objBV6;
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [d98.h6] */
    /* JADX WARN: Type inference failed for: r1v1, types: [d98.h6] */
    public static final h99.f D1(p69.j jVar, p69.g gVar, p69.j jVar2, final p69.g gVar2, h9.m mVar) {
        g35.j jVarB = g35.k.B(mVar);
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            g35.b bVar = (g35.b) jVarB;
            final String strC = bVar.C(R.string._0_resource_name_obfuscated_res_0x7f14281b);
            final String strC2 = bVar.C(R.string._0_resource_name_obfuscated_res_0x7f140d1c);
            final String strC3 = bVar.C(R.string._0_resource_name_obfuscated_res_0x7f1419e8);
            i13.cb cbVar = new i13.cb((Object) bVar, (byte) 11);
            final byte b = 0;
            final byte b44 = 1;
            objBV = new h99.f(new b00.j((byte) 27, (Object) gVar, (p51.d) jVar, gVar2), new p69.g() { // from class: d98.h6
                @Override // p69.g
                public final Object invoke(Object obj) {
                    byte b56 = b;
                    String str = strC;
                    String str2 = strC2;
                    p69.g gVar3 = gVar2;
                    String str3 = (String) obj;
                    switch (b56) {
                        case 0:
                            c85.b bVar2 = (c85.b) gVar3.invoke(str3);
                            if (bVar2 == null) {
                                return null;
                            }
                            return !bVar2.F() ? str : str2;
                        default:
                            c85.b bVar3 = (c85.b) gVar3.invoke(str3);
                            if (bVar3 == null) {
                                return null;
                            }
                            return !bVar3.F() ? str : str2;
                    }
                }
            }, new d2.c3((Object) gVar2, (Object) gVar, (Object) jVar2, (Object) cbVar, (byte) 18), new p69.g() { // from class: d98.h6
                @Override // p69.g
                public final Object invoke(Object obj) {
                    byte b56 = b44;
                    String str = strC3;
                    String str2 = strC2;
                    p69.g gVar3 = gVar2;
                    String str3 = (String) obj;
                    switch (b56) {
                        case 0:
                            c85.b bVar2 = (c85.b) gVar3.invoke(str3);
                            if (bVar2 == null) {
                                return null;
                            }
                            return !bVar2.F() ? str : str2;
                        default:
                            c85.b bVar3 = (c85.b) gVar3.invoke(str3);
                            if (bVar3 == null) {
                                return null;
                            }
                            return !bVar3.F() ? str : str2;
                    }
                }
            });
            bfVar.CQ(objBV);
        }
        return (h99.f) objBV;
    }

    public static final List D2(c85.b bVar, h9.m mVar) {
        g35.j jVarB = g35.k.B(mVar);
        boolean zL = ((h9.bf) mVar).L(bVar);
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL2 = zL | bfVar.L(jVarB);
        Object objBV = bfVar.BV();
        if (zL2 || objBV == h9.l.B) {
            objBV = k09.cc.W(bVar, new i13.cb((Object) jVarB, (byte) 11));
            bfVar.CQ(objBV);
        }
        return (List) objBV;
    }

    public static final p69.b D3(h9.m mVar) {
        g16.b2 b2VarB = g17.b.B(mVar);
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(b2VarB);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new d54.cv(b2VarB, (byte) 23);
            bfVar.CQ(objBV);
        }
        return (p69.b) objBV;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    public static final p69.b D4(mm mmVar, h9.m mVar, int i) {
        boolean z;
        p69.b bVarD3 = D3(mVar);
        if (((i & 14) ^ 6) <= 4 || !((h9.bf) mVar).L(mmVar)) {
            z = (i & 6) == 4;
        }
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(bVarD3) | z;
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new h8(mmVar, bVarD3, (byte) 0);
            bfVar.CQ(objBV);
        }
        return (p69.b) objBV;
    }

    public static final p69.j D5(mm mmVar, h9.m mVar) {
        boolean zL = ((h9.bf) mVar).L(mmVar);
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            e89.rd rdVar = mmVar.XB.BQ;
            objBV = rdVar != null ? new d45.bx((Object) rdVar, (byte) 20) : null;
            bfVar.CQ(objBV);
        }
        return (p69.j) objBV;
    }

    public static final p69.k D6(mm mmVar, p69.g gVar, h9.m mVar) {
        h9.c6 c6VarBS = h9.j.BS(gVar, mVar);
        boolean z = gVar != null;
        boolean zL = ((h9.bf) mVar).L(mmVar);
        h9.bf bfVar = (h9.bf) mVar;
        boolean zM = bfVar.M(z) | zL;
        Object objBV = bfVar.BV();
        if (zM || objBV == h9.l.B) {
            e89.rh rhVar = mmVar.XB.BR;
            objBV = null;
            if (rhVar != null) {
                objBV = new d2.bd(rhVar, new e89.rf(gVar != null ? new d37.bq(c6VarBS, (byte) 17) : null), (byte) 4);
            }
            bfVar.CQ(objBV);
        }
        return (p69.k) objBV;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a3  */
    public static final d84 D7(e6.b8 b8Var, Object obj, p69.b bVar, Object obj2, boolean z, h9.m mVar, int i) {
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(405267072);
        if ((i & 8) != 0) {
            z = false;
        }
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = new d84(obj2);
            bfVar.CQ(objBV);
        }
        d84 d84Var = (d84) objBV;
        if (p70.q.H(d84Var.B(), obj2) || d75.B2(b8Var)) {
            bfVar.Z(false);
            return d84Var;
        }
        j4.l lVarB = j4.k.B();
        p69.g gVarG = lVarB != null ? lVarB.G() : null;
        j4.l lVarC = j4.k.C(lVarB);
        try {
            List listM = b8Var.Z().M();
            j4.k.F(lVarB, lVarC, gVarG);
            Iterator it = listM.iterator();
            int i24 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i24 = -1;
                    break;
                }
                if (p70.q.H(((e6.n) it.next()).getKey(), obj)) {
                    break;
                }
                i24++;
            }
            e6.n nVar = null;
            if (i24 >= 0) {
                if (((e6.n) listM.get(i24)).getOffset() < 0) {
                    nVar = (e6.n) p52.b2.C4(listM, i24 + 1);
                } else if (z) {
                    j4.l lVarB2 = j4.k.B();
                    p69.g gVarG2 = lVarB2 != null ? lVarB2.G() : null;
                    j4.l lVarC2 = j4.k.C(lVarB2);
                    try {
                        if (!b8Var.P()) {
                            z8 = b8Var.N();
                        }
                        j4.k.F(lVarB2, lVarC2, gVarG2);
                        if (z8) {
                            nVar = (e6.n) p52.b2.C4(listM, i24 + 1);
                        }
                    } catch (Throwable th) {
                        j4.k.F(lVarB2, lVarC2, gVarG2);
                        throw th;
                    }
                }
            }
            d84Var.D(obj2);
            d84Var.C(nVar != null);
            if (nVar != null) {
                bfVar.CD(-1380336286);
                boolean zN = bfVar.N(nVar) | bfVar.L(b8Var) | bfVar.L(bVar);
                Object objBV2 = bfVar.BV();
                if (zN || objBV2 == bsVar) {
                    objBV2 = new d71.ql(b8Var, bVar, nVar, false, (byte) 22);
                    bfVar.CQ(objBV2);
                }
                h9.j.R((p69.b) objBV2, bfVar);
            } else {
                bfVar.CD(159311522);
            }
            bfVar.Z(false);
            bfVar.Z(false);
            return d84Var;
        } catch (Throwable th2) {
            j4.k.F(lVarB, lVarC, gVarG);
            throw th2;
        }
    }

    public static final boolean D8(e6.b8 b8Var, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            j4.l lVarB = j4.k.B();
            p69.g gVarG = lVarB != null ? lVarB.G() : null;
            j4.l lVarC = j4.k.C(lVarB);
            try {
                boolean z = ((h9.cf) b8Var.G.C).N() == Integer.MAX_VALUE;
                j4.k.F(lVarB, lVarC, gVarG);
                objBV = Boolean.valueOf(z);
                bfVar.CQ(objBV);
            } catch (Throwable th) {
                j4.k.F(lVarB, lVarC, gVarG);
                throw th;
            }
        }
        return ((Boolean) objBV).booleanValue();
    }

    public static final Set D9(c4 c4Var, boolean z, Set set) {
        int iNextIndex;
        String str;
        List list = c4Var.B;
        if (z && !set.isEmpty()) {
            ListIterator listIterator = list.listIterator(list.size());
            while (true) {
                iNextIndex = -1;
                if (!listIterator.hasPrevious()) {
                    break;
                }
                if (BS((d07) listIterator.previous())) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            if (iNextIndex < 0) {
                iNextIndex = 0;
            }
            List listSubList = list.subList(iNextIndex, list.size());
            if (listSubList == null || !listSubList.isEmpty()) {
                Iterator it = listSubList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        d07 d07Var = (d07) it.next();
                        if (d54.ss.B8(d07Var.CK(), set)) {
                            break;
                        }
                        d03 d03Var = d07Var instanceof d03 ? (d03) d07Var : null;
                        if (d03Var != null && (str = d03Var.B5) != null && d54.ss.B8(new k32.d5(str).B, set)) {
                            break;
                        }
                    }
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : listSubList) {
                    d07 d07Var2 = (d07) obj;
                    if ((d07Var2 instanceof d03) && ((d03) d07Var2).D == c84.cd.CK) {
                        arrayList.add(obj);
                    }
                }
                HashSet hashSet = new HashSet();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    d54.ss.B0(((d07) obj2).CK(), hashSet);
                }
                return hashSet;
            }
        }
        return p52.bc_.CF;
    }

    public static void DB(mm mmVar, boolean z, int i, boolean z8, String str, boolean z10, boolean z11, int i24) {
        e98.x xVar;
        if ((i24 & 8) != 0) {
            str = null;
        }
        if ((i24 & 16) != 0) {
            z10 = false;
        }
        if ((i24 & 32) != 0) {
            z11 = true;
        }
        if (z11) {
            pd.C4(mmVar, new e92.jg(str, z, z8, i));
        }
        if (!z10) {
            mmVar.BJ1.H();
        }
        if (!z && (xVar = mmVar.S5) != null) {
            xVar.P(f91.ck.CH);
        }
        mmVar.QR.G(r6.CH);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0202  */
    /* JADX WARN: Code duplicated, block: B:107:0x020f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0237  */
    /* JADX WARN: Code duplicated, block: B:152:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:158:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:163:0x0329  */
    /* JADX WARN: Code duplicated, block: B:170:0x0342  */
    /* JADX WARN: Code duplicated, block: B:198:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:210:0x0401  */
    /* JADX WARN: Code duplicated, block: B:246:0x048f  */
    /* JADX WARN: Code duplicated, block: B:260:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:283:0x0500  */
    /* JADX WARN: Code duplicated, block: B:304:0x0560  */
    /* JADX WARN: Code duplicated, block: B:305:0x0568  */
    /* JADX WARN: Code duplicated, block: B:340:0x060c  */
    /* JADX WARN: Code duplicated, block: B:343:0x0614  */
    /* JADX WARN: Code duplicated, block: B:383:0x069f  */
    /* JADX WARN: Code duplicated, block: B:416:0x0706  */
    /* JADX WARN: Code duplicated, block: B:418:0x070e  */
    /* JADX WARN: Code duplicated, block: B:419:0x0711  */
    /* JADX WARN: Code duplicated, block: B:41:0x011e  */
    /* JADX WARN: Code duplicated, block: B:425:0x0725  */
    /* JADX WARN: Code duplicated, block: B:54:0x016e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0198  */
    /* JADX WARN: Code duplicated, block: B:80:0x01be  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:88:0x01da  */
    public static final void DC(mm mmVar, f60.dq dqVar) {
        boolean z;
        boolean z8;
        boolean z10;
        com.anthropic.claude.api.errors.b bVar;
        p80.n nVarBF;
        f88.cw cwVarV;
        f88.ct ctVar;
        com.anthropic.claude.api.errors.b bVarB39;
        String strH;
        String str;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        e92.jh jhVar;
        com.anthropic.claude.api.errors.b bVarB310;
        int iOrdinal;
        p51.k kVar;
        boolean z24;
        f88.ct ctVar2;
        String strB39;
        boolean z25;
        p83.l lVarBC;
        f88.ct ctVarB38;
        boolean z26;
        com.anthropic.claude.api.errors.b bVarB311;
        f88.td tdVarB8;
        com.anthropic.claude.api.errors.b bVarB312;
        com.anthropic.claude.api.errors.b bVarB313;
        f88.td tdVarB9;
        s0 s0Var = mmVar.KX;
        e92.v vVar = mmVar.BJ1;
        e62.f fVar = mmVar.QG;
        e98.x xVar = mmVar.S5;
        e92.jt jtVar = mmVar.BD7;
        e92.kx kxVar = mmVar.BB6;
        e92.br brVar = mmVar.PW;
        g12.s sVar = mmVar.PC;
        p92.k kVarB = mmVar.QT;
        e92.f8 f8Var = mmVar.PZ;
        c09.b6 b6Var = mmVar.PX;
        int iB5 = d79.c6.B5(dqVar);
        f91.ck ckVar = f91.ck.CH;
        byte b = 1;
        byte b44 = 0;
        switch (iB5) {
            case -1:
                o80.k.X();
                return;
            case 0:
                f60.dk dkVar = (f60.dk) dqVar;
                d27.d dVarB38 = dkVar.B38();
                d27.c cVar = dVarB38 instanceof d27.c ? (d27.c) dVarB38 : null;
                if ((cVar != null ? cVar.B : null) instanceof SpendTagsNotSavedException) {
                    kVarB.G(new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140cfe), null, null, null, 1, 14));
                    return;
                } else {
                    com.anthropic.claude.ui.components.snackbar.b.B(dkVar.B38(), kVarB);
                    return;
                }
            case 1:
                f60.dl dlVar = (f60.dl) dqVar;
                mmVar.B75.C(dlVar.B39(), dlVar.B38());
                return;
            case 2:
                com.anthropic.claude.ui.components.snackbar.b.B(((f60.dv) dqVar).B38(), kVarB);
                return;
            case 3:
                f60.d4 d4VarB38 = ((f60.dw) dqVar).B38();
                c63.d dVar = (c63.d) b6Var.CG;
                c63.d dVar2 = (c63.d) b6Var.CG;
                boolean zBG = dVar.BG(d4VarB38.B);
                if (zBG || !f8Var.C().KD) {
                    if (d4VarB38.G != null) {
                        pd.C4(mmVar, new e92.jk(d4VarB38.B, zBG));
                        if (xVar != null) {
                            xVar.P(ckVar);
                            return;
                        }
                        return;
                    }
                    jtVar.getClass();
                    com.anthropic.claude.api.errors.b bVar2 = d4VarB38.D;
                    if (bVar2 != null && bVar2.B9(c98.d.CONVERSATION_UPGRADED) && !bVar2.B5()) {
                        z = jtVar.B.R() == c70.m2.SSE;
                    }
                    if (d4VarB38.C) {
                        z8 = false;
                    } else if (!zBG) {
                        String str2 = d4VarB38.B;
                        bp5 bp5Var = (bp5) dVar2.CG;
                        if (bp5Var == null) {
                            p70.q.M("screens");
                            throw null;
                        }
                        if (str2 != null) {
                            bp4 bp4VarC = bp5Var.C(str2);
                            String str3 = bp4VarC != null ? bp4VarC.F : null;
                            if (str3 != null ? str3.equals(str2) : false) {
                                z8 = false;
                            }
                        }
                        z8 = true;
                    } else if (mmVar.B69 || mmVar.RZ().QM(d4VarB38.B) != null) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    if (zBG && !z8 && (str = d4VarB38.B) != null) {
                        if (((bp5) dVar2.CG) == null) {
                            p70.q.M("screens");
                            throw null;
                        }
                        ((bp4) dVar2.CF).F = str;
                    }
                    if (zBG && brVar.H() && (C9(f07.b.V(d4VarB38)) || ((strH = fVar.H()) != null && ((i88.ck) ((i73.g) fVar.L)).B7(strH)))) {
                        g21.k kVar2 = s0Var.B;
                        b64.C.getClass();
                        z10 = g21.p.N(kVar2, b64.BQ());
                    }
                    if (z10) {
                        fVar.M(null);
                    }
                    if (!z) {
                        String str4 = d4VarB38.B;
                        k32.d5 d5Var = str4 != null ? new k32.d5(str4) : null;
                        if (!d4VarB38.C) {
                            d5Var = null;
                        }
                        p92.k kVarDV = DV(mmVar, d5Var != null ? d5Var.B : null);
                        e92.l4 l4Var = mmVar.W6;
                        f88.cw cwVarV2 = f07.b.V(d4VarB38);
                        String str5 = d4VarB38.B;
                        k32.d5 d5Var2 = str5 != null ? new k32.d5(str5) : null;
                        if (!dVar2.B0()) {
                            d5Var2 = null;
                        }
                        e92.l4.N(l4Var, cwVarV2, null, null, z8, d5Var2 != null ? d5Var2.B : null, kVarDV, false, 70);
                    }
                    if (!d4VarB38.C) {
                        int i = 2;
                        if (!p70.q.H(f07.b.V(d4VarB38), f88.cv.CH)) {
                            i = 4;
                            if (!z) {
                                com.anthropic.claude.api.errors.b bVar3 = d4VarB38.D;
                                if (bVar3 != null) {
                                    i = 5;
                                    if (!bVar3.B5()) {
                                        cwVarV = f07.b.V(d4VarB38);
                                        if (cwVarV instanceof f88.ct) {
                                            ctVar = (f88.ct) cwVarV;
                                        } else {
                                            ctVar = null;
                                        }
                                        if (ctVar != null || (bVarB39 = ctVar.B39()) == null) {
                                            i = 1;
                                        } else {
                                            i = 6;
                                            if (!p70.q.H(bVarB39.D(), "incognito_conflict")) {
                                                i = 1;
                                            }
                                        }
                                    }
                                } else {
                                    cwVarV = f07.b.V(d4VarB38);
                                    if (cwVarV instanceof f88.ct) {
                                        ctVar = (f88.ct) cwVarV;
                                    } else {
                                        ctVar = null;
                                    }
                                    if (ctVar != null) {
                                        i = 1;
                                    } else {
                                        i = 1;
                                    }
                                }
                            }
                        }
                        DB(mmVar, false, i, zBG, d4VarB38.B, false, false, 48);
                        e76.z zVar = mmVar.NN;
                        zVar.getClass();
                        String str6 = d4VarB38.B;
                        if (str6 != null) {
                            k32.d5 d5Var3 = new k32.d5(str6);
                            String str7 = d5Var3.B;
                            if (d4VarB38.C || !((Boolean) zVar.H.invoke(new k32.d5(str7))).booleanValue()) {
                                d5Var3 = null;
                            }
                            String str8 = d5Var3 != null ? d5Var3.B : null;
                            if (str8 != null && (nVarBF = d72.nh.BF(d4VarB38.D)) != null) {
                                zVar.B4.G(new e76.j(nVarBF, str8));
                            }
                        }
                    }
                    if (z10) {
                        mmVar.T1.G(new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140c5a), k42.p.CH, null, null, 0, 28));
                        sVar.BN(new m9(mmVar, (byte) 2));
                    }
                    if (z && zBG) {
                        LinkedHashSet linkedHashSet = jtVar.B7;
                        boolean zL = jtVar.L();
                        if (!zL) {
                            g59.b1 b1Var = g59.b1.B;
                            g59.b1.C("chat moved: send refused on the SSE store, re-reading the account", new g59.b2[0], "Log");
                            jtVar.G.B(null);
                        }
                        jtVar.B4.setValue(new e92.hs(zL));
                        if (!zL && (jtVar.B9 || ((bVar = d4VarB38.D) != null && p70.q.H(bVar.S(), "update_app")))) {
                            p90.cx cxVar = jtVar.B8;
                            if (cxVar != null) {
                                cxVar.J(null);
                            }
                            jtVar.B9 = true;
                            linkedHashSet.clear();
                            jtVar.Q.invoke(d4VarB38);
                            return;
                        }
                        String str9 = d4VarB38.B;
                        if (str9 != null) {
                            linkedHashSet.add(new k32.d5(str9));
                        }
                        p90.cx cxVar2 = jtVar.B8;
                        if (cxVar2 == null || !cxVar2.F()) {
                            jtVar.B8 = p90.b9.BF(jtVar.D, null, 0, new e81.fd((Object) jtVar, (Object) d4VarB38, (byte) 17), 3);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                c26.t tVar = mmVar.Q4;
                String strB38 = ((f60.f1) dqVar).B38();
                e92.gr grVarK = tVar.K();
                if (grVarK != null) {
                    if (!grVarK.C.equals(strB38)) {
                        grVarK = null;
                    }
                    if (grVarK != null) {
                        ((h9.cj) tVar.CK).setValue(grVarK);
                    }
                }
                if (xVar != null && ((d05) xVar.Z.getValue()) != null) {
                    xVar.P(ckVar);
                }
                vVar.H();
                return;
            case 5:
                if (brVar.H()) {
                    z11 = C9(((f60.f0) dqVar).B38());
                }
                if (z11) {
                    fVar.M(null);
                }
                vVar.H();
                f60.f0 f0Var = (f60.f0) dqVar;
                f88.k3 k3Var = (f88.k3) fq.H(f8Var.D().BL().B, f0Var.B39());
                if (k3Var != null && (tdVarB9 = b0.c.B8(k3Var)) != null && p70.q.H(f88.v5.D(tdVarB9.B()), f88.vc.INSTANCE) && !tdVarB9.F()) {
                    z12 = kxVar.N(f0Var.B39(), k3Var.P);
                }
                if (!z12) {
                    f88.cw cwVarB38 = f0Var.B38();
                    f88.ct ctVar3 = cwVarB38 instanceof f88.ct ? (f88.ct) cwVarB38 : null;
                    if (ctVar3 != null && (bVarB313 = ctVar3.B39()) != null && bVarB313.BC()) {
                        z13 = jtVar.B.R() == c70.m2.HUB;
                    }
                }
                if (!z12 && CC(mmVar)) {
                    f88.cw cwVarB39 = f0Var.B38();
                    f88.ct ctVar4 = cwVarB39 instanceof f88.ct ? (f88.ct) cwVarB39 : null;
                    if (ctVar4 != null && (bVarB312 = ctVar4.B39()) != null) {
                        z14 = f60.gz.G(bVarB312);
                    }
                }
                if (z14) {
                    z15 = C6(mmVar, f0Var.B39(), false);
                }
                if (z15) {
                    z16 = BM(mmVar);
                }
                if (!z12 && k3Var != null && (tdVarB8 = b0.c.B8(k3Var)) != null && tdVarB8.G()) {
                    f88.cw cwVarB310 = f0Var.B38();
                    f88.ct ctVar5 = cwVarB310 instanceof f88.ct ? (f88.ct) cwVarB310 : null;
                    if (ctVar5 != null) {
                        z17 = ctVar5.B40();
                    }
                }
                if (!z12 && z11) {
                    z18 = CC(mmVar);
                }
                if (!z13 && !z15) {
                    f88.cw cwVarB311 = f0Var.B38();
                    f88.ct ctVar6 = cwVarB311 instanceof f88.ct ? (f88.ct) cwVarB311 : null;
                    if ((ctVar6 == null || (bVarB311 = ctVar6.B39()) == null || !p70.q.H(bVarB311.D(), "incognito_conflict")) && !z17) {
                        z19 = z18;
                    }
                }
                p83.l lVarBC2 = f8Var.D().BC();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : lVarBC2.entrySet()) {
                    f88.k7 k7VarF = ((f88.tp) entry.getValue()).F();
                    String strFJ = k7VarF != null ? k7VarF.FJ() : null;
                    if (strFJ != null ? strFJ.equals(f0Var.B39()) : false) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Collection collectionValues = linkedHashMap.values();
                Collection collection = collectionValues;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    Iterator it = collection.iterator();
                    do {
                        z20 = it.hasNext();
                    } while (!((f88.tp) it.next()).D());
                }
                p70.b2 b2Var = new p70.b2();
                e92.km kmVar = e92.km.CH;
                e92.km kmVarR = kmVar;
                if (z19) {
                    String strB310 = f0Var.B39();
                    if (z15 && mmVar.NH.BC) {
                        z26 = mmVar.RZ().SW() ? false : true;
                    }
                    d71.lk lkVar = new d71.lk(mmVar, b2Var, z16, z20, collectionValues, z15, dqVar);
                    kxVar.getClass();
                    kmVarR = e92.kx.R(kxVar, strB310, null, lkVar, z26, 20);
                }
                b6Var.Q().CH.B(linkedHashMap, b2Var.CF);
                if (z16) {
                    z21 = kmVarR != kmVar;
                }
                if (z21) {
                    jtVar.getClass();
                    g59.b1.C("new chat not started by Claude Code Remote: reopening it as an ordinary one", new g59.b2[0], "Log");
                    jtVar.B6.setValue(Boolean.TRUE);
                }
                String strB311 = f0Var.B39();
                f88.cw cwVarB312 = f0Var.B38();
                f88.td tdVar = (f88.td) kxVar.B.invoke(new k32.d5(strB311));
                if (tdVar != null) {
                    if (!tdVar.F() && e92.kz.B(tdVar.B())) {
                        z22 = e92.kz.B(cwVarB312);
                    }
                    if (((Boolean) kxVar.F.invoke(new k32.d5(strB311))).booleanValue() && !((Boolean) kxVar.G.invoke(new k32.d5(strB311))).booleanValue() && z22) {
                        kxVar.B3.invoke(new k32.d5(strB311));
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                } else {
                    z23 = false;
                }
                e92.km kmVar2 = e92.km.CF;
                if (kmVarR == kmVar2 && xVar != null) {
                    xVar.P(ckVar);
                }
                if (z12) {
                    sVar.BN(new mt(mmVar, dqVar, b44));
                } else if (z13 || z14) {
                    if (kmVarR == kmVar2) {
                        sVar.BN(new mt(mmVar, dqVar, b));
                    } else {
                        mmVar.RZ().B23(f0Var.B39());
                    }
                } else if (brVar.H()) {
                    f88.cw cwVarB313 = f0Var.B38();
                    f88.ct ctVar7 = cwVarB313 instanceof f88.ct ? (f88.ct) cwVarB313 : null;
                    boolean zH = false;
                    if (ctVar7 != null && (bVarB310 = ctVar7.B39()) != null) {
                        zH = p70.q.H(bVarB310.H(), Boolean.FALSE);
                    }
                    if (zH) {
                        jhVar = new e92.jh(f0Var.B39());
                        if (brVar.H() || kmVarR != kmVar || z23 || z11 || mmVar.RZ().SW()) {
                            pd.C4(mmVar, jhVar);
                        } else {
                            g21.k kVar3 = s0Var.B;
                            b64.C.getClass();
                            if (!g21.p.N(kVar3, b64.CQ()) || C8(mmVar)) {
                                pd.C4(mmVar, jhVar);
                            } else {
                                p90.b9.BF(mmVar.CF, null, 0, new mk((byte) 2, mmVar, (Object) jhVar), 3);
                            }
                        }
                    }
                } else {
                    jhVar = new e92.jh(f0Var.B39());
                    if (brVar.H()) {
                        pd.C4(mmVar, jhVar);
                    } else {
                        pd.C4(mmVar, jhVar);
                    }
                }
                if (z23 || (iOrdinal = kmVarR.ordinal()) == 0) {
                    kVar = new p51.k(null, null);
                } else if (iOrdinal != 1) {
                    k32.d5 d5Var4 = new k32.d5(f0Var.B39());
                    if (d72.nw.B8(f0Var.B38()) == null) {
                        d5Var4 = null;
                    }
                    String str10 = d5Var4 != null ? d5Var4.B : null;
                    kVar = new p51.k(str10 != null ? new k32.d5(str10) : null, str10 != null ? new k32.d5(str10) : null);
                } else {
                    kVar = new p51.k(null, new k32.d5(f0Var.B39()));
                }
                k32.d5 d5Var5 = (k32.d5) kVar.CF;
                String str11 = d5Var5 != null ? d5Var5.B : null;
                k32.d5 d5Var6 = (k32.d5) kVar.CG;
                String str12 = d5Var6 != null ? d5Var6.B : null;
                if (f8Var.C().LV && !z23 && kmVarR == kmVar) {
                    z24 = str11 == null;
                }
                f88.cw cwVarB314 = f0Var.B38();
                f88.cq cqVar = cwVarB314 instanceof f88.cq ? (f88.cq) cwVarB314 : null;
                if (cqVar == null || (ctVarB38 = cqVar.B38()) == null || !CC(mmVar) || BM(mmVar)) {
                    ctVar2 = null;
                } else {
                    boolean zG = f60.gz.G(ctVarB38.B39());
                    ctVar2 = ctVarB38;
                    if (!zG) {
                        ctVar2 = null;
                    }
                }
                if (!z24 || (f0Var.B38() instanceof f88.ct)) {
                    e92.l4 l4Var2 = mmVar.W6;
                    f88.cw cwVarB315 = ctVar2;
                    if (ctVar2 == null) {
                        cwVarB315 = f0Var.B38();
                    }
                    if (k3Var == null || (strB39 = k3Var.B4) == null) {
                        strB39 = f0Var.B39();
                    }
                    k32.d5 d5Var7 = new k32.d5(strB39);
                    if (!((c63.d) b6Var.CG).B0()) {
                        d5Var7 = null;
                    }
                    String str13 = d5Var7 != null ? d5Var7.B : null;
                    if (z21 || z24) {
                        kVarB = m90.jm.B(0, 0, null, 7);
                    }
                    if (z17) {
                        z25 = kmVarR != kmVar;
                    }
                    e92.l4.N(l4Var2, cwVarB315, str11, str12, false, str13, kVarB, z25, 8);
                }
                f60.db dbVarD = f8Var.D();
                k26.s sVar2 = mmVar.XP.J;
                f60.jc jcVar = dbVarD instanceof f60.jc ? (f60.jc) dbVarD : null;
                if (jcVar == null || (lVarBC = ((f84.dl) jcVar).G9(sVar2).BN()) == null) {
                    lVarBC = dbVarD.BC();
                }
                Collection collectionValues2 = lVarBC.values();
                if (!(collectionValues2 instanceof Collection) || !collectionValues2.isEmpty()) {
                    Iterator it2 = collectionValues2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (f60.d9.J((f88.tp) it2.next())) {
                            }
                        } else if (mmVar.V9()) {
                            mmVar.QR.G(r6.CH);
                        } else {
                            DB(mmVar, true, 1, true, null, false, false, 40);
                        }
                    }
                } else if (mmVar.V9()) {
                    mmVar.QR.G(r6.CH);
                } else {
                    DB(mmVar, true, 1, true, null, false, false, 40);
                }
                if (z11) {
                    sVar.BN(new m9(mmVar, (byte) 3));
                    return;
                }
                return;
            case 6:
                sVar.BN(new d50.dq(mmVar, dqVar, (byte) 12));
                return;
            case 7:
                c63.d dVar3 = (c63.d) b6Var.CG;
                c63.d dVar4 = (c63.d) b6Var.CG;
                if (((bp4) dVar3.CF).B() || dVar4.B0()) {
                    e92.l4 l4Var3 = mmVar.W6;
                    f60.f5 f5Var = (f60.f5) dqVar;
                    f88.cw cwVarB = f5Var.B38().B();
                    k32.d5 d5Var8 = new k32.d5(f5Var.KZ());
                    if (!dVar4.B0()) {
                        d5Var8 = null;
                    }
                    e92.l4.N(l4Var3, cwVarB, null, null, false, d5Var8 != null ? d5Var8.B : null, DV(mmVar, f5Var.KZ()), false, 78);
                }
                f60.f5 f5Var2 = (f60.f5) dqVar;
                if (dVar4.BG(f5Var2.KZ())) {
                    String strSF = mmVar.RZ().SF();
                    if (strSF != null) {
                        k32.d5 d5Var9 = new k32.d5(strSF);
                        if (n2.J(f8Var.D(), d5Var9.B) != e32.hp.CF) {
                            d5Var9 = null;
                        }
                        String str14 = d5Var9 != null ? d5Var9.B : null;
                        if (str14 != null) {
                            mmVar.RZ().B23(new k32.d5(str14).B);
                        }
                    }
                    if (f5Var2.B39()) {
                        return;
                    }
                    DB(mmVar, true, 1, true, null, false, false, 56);
                    return;
                }
                return;
            case 8:
                kVarB.G(new k42.l(R.plurals._0_resource_name_obfuscated_res_0x7f1201ac, ((f60.dr) dqVar).B38().size(), null, 0, null, 28));
                return;
            default:
                kVarB.G(new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140c2a), null, null, null, 0, 30));
                return;
        }
    }

    public static final void DD(e6.b8 b8Var) {
        c48.d dVar = b8Var.G;
        if (b8Var.P() || !b8Var.N() || d75.B2(b8Var)) {
            return;
        }
        b8Var.B(((h9.cf) dVar.C).N(), ((h9.cf) dVar.D).N());
    }

    public static final void DF(mm mmVar) {
        boolean zDT = DT(mmVar, new g59.m("retry"));
        f60.fn fnVar = f60.fn.CH;
        if (!zDT) {
            mmVar.PX.Q().Z(fnVar);
        } else if (mmVar.X3.H() == null) {
            mmVar.B02(fnVar);
        }
    }

    public static final d79 DG(e6.s sVar) {
        int i;
        int iF = (int) (sVar.F() >> 32);
        int iG = k67.bc_.G(sVar);
        int i24 = 0;
        if (c14.C(sVar) && (i = -B6(sVar)) >= 0) {
            i24 = i;
        }
        return new d79(iF, iG, i24);
    }

    public static final boolean DH(e6.b8 b8Var, KeyEvent keyEvent, p90.b8 b8Var2, p69.b bVar, boolean z) {
        boolean zB = l6.c.B(l6.g.Q(keyEvent), 528280977408L);
        byte b = 0;
        if (l6.f.M(l6.g.R(keyEvent), 2) && ((zB || l6.c.B(l6.g.Q(keyEvent), 523986010112L)) && ((!l6.g.V(keyEvent) || z) && !l6.g.B0(keyEvent) && !l6.g.T(keyEvent) && !l6.g.Z(keyEvent)))) {
            if (zB ? b8Var.P() : b8Var.N()) {
                bVar.invoke();
                p90.b9.BF(b8Var2, null, 0, new fb(zB, b8Var, b), 3);
                return true;
            }
        }
        return false;
    }

    public static final boolean DJ(e6.n nVar, int i, int i24) {
        return nVar != null && nVar.getOffset() + nVar.C() > i - i24;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (r7.B1(r4, r6, r8) != r5) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        if (r7.B1(r3, r4, r8) == r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object DK(e6.b8 r7, c72.c7 r8) {
        /*
            java.lang.Object r4 = r8.CG
            byte r0 = r8.CH
            p59.b r5 = p59.b.CF
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1c
            java.lang.Object r3 = r8.CK
            d98.bt8 r3 = (d98.bt8) r3
            if (r0 == r1) goto L14
            p51.j.F(r4)     // Catch: java.lang.IndexOutOfBoundsException -> L6a
            goto L6a
        L14:
            java.lang.Object r7 = r8.CJ
            e6.b8 r7 = (e6.b8) r7
            p51.j.F(r4)     // Catch: java.lang.IndexOutOfBoundsException -> L3d
            goto L3d
        L1c:
            p51.j.F(r4)
            e6.s r0 = r7.Z()
            d98.bt8 r3 = B8(r0, r2)
            if (r3 == 0) goto L6a
            int r4 = r3.B()     // Catch: java.lang.IndexOutOfBoundsException -> L3d
            int r6 = r3.C()     // Catch: java.lang.IndexOutOfBoundsException -> L3d
            r8.CJ = r7     // Catch: java.lang.IndexOutOfBoundsException -> L3d
            r8.CK = r3     // Catch: java.lang.IndexOutOfBoundsException -> L3d
            r8.CH = r1     // Catch: java.lang.IndexOutOfBoundsException -> L3d
            java.lang.Object r0 = r7.B1(r4, r6, r8)     // Catch: java.lang.IndexOutOfBoundsException -> L3d
            if (r0 == r5) goto L69
        L3d:
            e6.s r0 = r7.Z()
            d98.bt8 r4 = B8(r0, r2)
            if (r4 == 0) goto L6a
            int r0 = r4.B()
            int r1 = r3.B()
            if (r0 != r1) goto L52
            r4 = 0
        L52:
            if (r4 == 0) goto L6a
            int r3 = r4.B()     // Catch: java.lang.IndexOutOfBoundsException -> L6a
            int r4 = r4.C()     // Catch: java.lang.IndexOutOfBoundsException -> L6a
            r8.CJ = r2     // Catch: java.lang.IndexOutOfBoundsException -> L6a
            r8.CK = r2     // Catch: java.lang.IndexOutOfBoundsException -> L6a
            r0 = 2
            r8.CH = r0     // Catch: java.lang.IndexOutOfBoundsException -> L6a
            java.lang.Object r0 = r7.B1(r3, r4, r8)     // Catch: java.lang.IndexOutOfBoundsException -> L6a
            if (r0 != r5) goto L6a
        L69:
            return r5
        L6a:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d98.cz.DK(e6.b8, c72.c7):java.lang.Object");
    }

    public static final Object DL(e6.b8 b8Var, p58.f fVar) {
        return DK(b8Var, new c72.c7(fVar, (byte) 26));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006e  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
    
        if (r9.B1(r4, r3, r10) != r5) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object DM(e6.b8 r9, c72.c7 r10) {
        /*
            java.lang.Object r4 = r10.CG
            byte r0 = r10.CH
            p51.b2 r6 = p51.b2.B
            p59.b r5 = p59.b.CF
            r2 = 2
            r7 = 0
            r8 = 1
            if (r0 == 0) goto L29
            if (r0 == r8) goto L1d
            if (r0 == r2) goto L15
            p51.j.F(r4)
            return r6
        L15:
            java.lang.Object r9 = r10.CJ
            e6.b8 r9 = (e6.b8) r9
            p51.j.F(r4)     // Catch: java.lang.IndexOutOfBoundsException -> L64
            goto L64
        L1d:
            java.lang.Object r3 = r10.CK
            d98.d98 r3 = (d98.d98) r3
            java.lang.Object r9 = r10.CJ
            e6.b8 r9 = (e6.b8) r9
            p51.j.F(r4)
            goto L46
        L29:
            p51.j.F(r4)
            e6.s r0 = r9.Z()
            d98.d98 r3 = B4(r0)
            if (r3 == 0) goto L7c
            int r0 = r3.B
            int r1 = r3.C
            r10.CJ = r9
            r10.CK = r3
            r10.CH = r8
            java.lang.Object r0 = r9.B1(r0, r1, r10)
            if (r0 == r5) goto L7b
        L46:
            e6.s r0 = r9.Z()
            d98.d98 r0 = B4(r0)
            if (r0 == 0) goto L7c
            int r4 = r0.B
            int r1 = r3.B
            if (r4 == r1) goto L64
            int r3 = r0.C     // Catch: java.lang.IndexOutOfBoundsException -> L64
            r10.CJ = r9     // Catch: java.lang.IndexOutOfBoundsException -> L64
            r10.CK = r7     // Catch: java.lang.IndexOutOfBoundsException -> L64
            r10.CH = r2     // Catch: java.lang.IndexOutOfBoundsException -> L64
            java.lang.Object r0 = r9.B1(r4, r3, r10)     // Catch: java.lang.IndexOutOfBoundsException -> L64
            if (r0 == r5) goto L7b
        L64:
            e6.s r0 = r9.Z()
            boolean r0 = d98.c14.C(r0)
            if (r0 != 0) goto L7c
            r10.CJ = r7
            r10.CK = r7
            r0 = 3
            r10.CH = r0
            java.lang.Object r0 = DL(r9, r10)
            if (r0 != r5) goto L7c
        L7b:
            return r5
        L7c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: d98.cz.DM(e6.b8, c72.c7):java.lang.Object");
    }

    public static final Map DN(c4 c4Var, List list) {
        Object next;
        d03 d03Var;
        Integer numCH;
        int i = 0;
        while (i < list.size()) {
            Object obj = list.get(i);
            d03 d03Var2 = obj instanceof d03 ? (d03) obj : null;
            List list2 = d03Var2 != null ? d03Var2.BC : null;
            if (list2 != null && !list2.isEmpty()) {
                break;
            }
            i++;
        }
        if (i != list.size()) {
            HashSet hashSet = new HashSet();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = list.size();
            while (i < size) {
                Object obj2 = list.get(i);
                if (!C5((d07) obj2)) {
                    obj2 = null;
                }
                d03 d03Var3 = obj2 instanceof d03 ? (d03) obj2 : null;
                List list3 = d03Var3 != null ? d03Var3.BC : null;
                if (list3 == null) {
                    list3 = p52.b9.CF;
                }
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    String str = ((k32.d5) it.next()).B;
                    Iterator it2 = c4Var.C.iterator();
                    while (true) {
                        next = null;
                        if (!it2.hasNext()) {
                            break;
                        }
                        next = it2.next();
                        List<d03> list4 = (List) next;
                        if (list4 == null || !list4.isEmpty()) {
                            for (d03 d03Var4 : list4) {
                                if (d54.ss.B3(str, d03Var4.B4) && !d03Var4.C()) {
                                    break;
                                }
                            }
                        }
                    }
                    List list5 = (List) next;
                    if (list5 != null && (d03Var = (d03) p52.b2.C1(list5)) != null) {
                        String str2 = d03Var.B;
                        if (d54.ss.B2(str2, hashSet) && (numCH = CH(list, str2, i)) != null) {
                        }
                    }
                }
                i++;
            }
            if (!linkedHashMap.isEmpty()) {
                return linkedHashMap;
            }
        }
        return p52.bb.CF;
    }

    public static Object DP(e6.b8 b8Var, c67.bq bqVar) {
        Object obj = bqVar.CG;
        boolean z = bqVar.CH;
        p51.b2 b2Var = p51.b2.B;
        try {
            if (z) {
                p51.j.F(obj);
                return b2Var;
            }
            p51.j.F(obj);
            if (!b8Var.P() && b8Var.N() && !d75.B2(b8Var)) {
                bqVar.CH = true;
                Object objDL = DL(b8Var, bqVar);
                p59.b bVar = p59.b.CF;
                return objDL == bVar ? bVar : b2Var;
            }
            return b2Var;
        } catch (CancellationException unused) {
            p90.b9.X(bqVar.getContext());
        }
    }

    public static final Object DQ(e6.b8 b8Var, p58.f fVar) {
        return DP(b8Var, new c67.bq(fVar, (byte) 28));
    }

    public static Object DR(mm mmVar, l19.q1 q1Var) {
        p51.j.F(q1Var.CG);
        if (!q1Var.CH) {
            c69.g gVar = new c69.g(mmVar, null, (byte) 16);
            q1Var.CH = true;
            Object objT = p90.b9.T(gVar, q1Var);
            p59.b bVar = p59.b.CF;
            if (objT == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00dd  */
    public static final void DS(mm mmVar, f89.s sVar, p69.b bVar) {
        boolean z;
        boolean zEquals;
        Object next;
        boolean z8;
        f88.k7 k7VarG;
        boolean z10;
        dn3 dn3Var = mmVar.MZ;
        List<d07> list = sVar.C;
        f89.w wVar = sVar.B;
        R(mmVar, sVar);
        e47.f fVar = mmVar.R3;
        List list2 = wVar.P;
        fVar.getClass();
        f88.dh dhVar = (f88.dh) p52.b2.C3(list2);
        h9.cj cjVar = fVar.F;
        e47.d dVar = (e47.d) cjVar.getValue();
        e47.c cVar = dVar instanceof e47.c ? (e47.c) dVar : null;
        f88.dh dhVarZP = cVar != null ? cVar.ZP() : null;
        cjVar.setValue(dhVar != null ? (dhVarZP == null || !e47.f.C(dhVar, dhVarZP)) ? new e47.b(dhVar) : new e47.c(dhVar) : null);
        e92.m6 m6Var = mmVar.B79;
        c89.q qVar = wVar.B.F().C;
        if (qVar == null || !q33.k.BB(wVar.L)) {
            qVar = null;
        }
        Long l = wVar.B0;
        m6Var.getClass();
        m6Var.W.setValue(qVar != null ? qVar.B : null);
        m6Var.X.setValue(l);
        bVar.invoke();
        if (mmVar.S5 == null) {
            e92.cc ccVar = mmVar.B82;
            if (ccVar.M() == b85.CF) {
                Object objCF = p52.b2.CF(list);
                d03 d03Var = objCF instanceof d03 ? (d03) objCF : null;
                List list3 = d03Var != null ? d03Var.B4 : null;
                if (list3 == null) {
                    list3 = p52.b9.CF;
                }
                f60.fv fvVar = wVar.J;
                f60.fr frVar = fvVar instanceof f60.fr ? (f60.fr) fvVar : null;
                if (frVar != null) {
                    f60.x xVar = frVar.CF;
                    if (xVar != null) {
                        z10 = xVar != f60.x.CH;
                    }
                    z = z10 ^ true;
                }
                b70.z zVar = ccVar.BL;
                String strF = ccVar.F();
                p83.l lVar = wVar.H;
                boolean z11 = zVar.C;
                h9.cj cjVar2 = (h9.cj) zVar.G;
                if (z11) {
                    String str = (String) zVar.J;
                    if (strF == null) {
                        zEquals = true;
                        if (str != null) {
                            zEquals = false;
                        }
                    } else if (str != null) {
                        zEquals = strF.equals(str);
                    } else {
                        zEquals = false;
                    }
                    if (!zEquals) {
                        zVar.J = null;
                    }
                } else {
                    k32.d5 d5Var = (k32.d5) p52.b2.C3(list3);
                    zVar.H = d5Var != null ? d5Var.B : null;
                    zVar.J = strF;
                    zVar.C = z;
                }
                if (strF != null) {
                    dp2 dp2VarR = zVar.R();
                    String strG = dp2VarR != null ? dp2VarR.G() : null;
                    if (!(strG != null ? strF.equals(strG) : false)) {
                        Iterator it = lVar.entrySet().iterator();
                        while (true) {
                            next = null;
                            if (!it.hasNext()) {
                                break;
                            }
                            next = it.next();
                            f88.tp tpVar = (f88.tp) ((Map.Entry) next).getValue();
                            if (!tpVar.J() && (d54.ss.B3(tpVar.C, list3) || d54.ss.B3(tpVar.C(), list3))) {
                                break;
                            }
                        }
                        Map.Entry entry = (Map.Entry) next;
                        if (entry != null) {
                            String str2 = ((k32.d5) entry.getKey()).B;
                            f88.tp tpVar2 = (f88.tp) entry.getValue();
                            if (d54.ss.B2(str2, (HashSet) zVar.K)) {
                                f88.ts tsVar = tpVar2.B;
                                boolean z12 = tsVar instanceof f88.tr;
                                if (!z12 || !ccVar.H()) {
                                    boolean z13 = tsVar instanceof f88.tq;
                                    boolean z14 = z13 && !d54.ss.B8(str2, (Set) ((hw) zVar.D).invoke());
                                    String str3 = (String) zVar.H;
                                    if (!(str3 == null ? false : strF.equals(str3)) || z14) {
                                        f88.tq tqVar = z13 ? (f88.tq) tsVar : null;
                                        String strB46 = null;
                                        if (tqVar != null && (k7VarG = tqVar.G()) != null) {
                                            if (!k7VarG.B51()) {
                                                k7VarG = null;
                                            }
                                            if (k7VarG != null) {
                                                strB46 = k7VarG.B46();
                                            }
                                        }
                                        if (strB46 == null || !((Boolean) ((d2.br) zVar.F).invoke(new k32.d5(strB46))).booleanValue()) {
                                            boolean zBG = d82.BG(tpVar2, lVar.values());
                                            if (zVar.B) {
                                                z8 = z12;
                                            }
                                            cjVar2.setValue(new dp2(str2, strF, strB46, zBG, z8, 0));
                                        }
                                    }
                                }
                            } else {
                                String strH = dp2VarR != null ? dp2VarR.H() : null;
                                if ((strH != null ? p70.q.H(str2, strH) : false) && !dp2VarR.B()) {
                                    cjVar2.setValue(new dp2(str2, strF, dp2VarR.F(), dp2VarR.D(), dp2VarR.C(), 0));
                                }
                            }
                        }
                    }
                }
                ccVar.B();
                ccVar.Z = false;
            }
        }
        f88.pg pgVar = wVar.Z;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (d07 d07Var : list) {
            if (d07Var instanceof d03) {
                Set set = ((d03) d07Var).B3;
                if (!set.isEmpty()) {
                    linkedHashSet.addAll(set);
                }
            }
        }
        if (mmVar.X4) {
            Iterator it2 = pgVar.B.values().iterator();
            while (it2.hasNext()) {
                Iterator it3 = ((List) it2.next()).iterator();
                while (it3.hasNext()) {
                    linkedHashSet.addAll(((f88.pd) it3.next()).B38().F9());
                }
            }
        }
        Set setH = p52.v.H(linkedHashSet);
        if (setH.contains(c89.cb.B)) {
            List listRV = mmVar.RV();
            if (!dn3Var.B()) {
                dn3Var.B.setValue(Boolean.TRUE);
            }
            h9.cj cjVar3 = dn3Var.C;
            if (!((Boolean) cjVar3.getValue()).booleanValue()) {
                cjVar3.setValue(Boolean.TRUE);
            }
            dn3Var.D.addAll(listRV);
        }
        Set set2 = setH;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return;
        }
        Iterator it4 = set2.iterator();
        while (it4.hasNext()) {
            if (((c89.cd) it4.next()).C()) {
                List listRV2 = mmVar.RV();
                h9.cj cjVar4 = dn3Var.C;
                if (!((Boolean) cjVar4.getValue()).booleanValue()) {
                    cjVar4.setValue(Boolean.TRUE);
                }
                dn3Var.F.addAll(listRV2);
                return;
            }
        }
    }

    public static final boolean DT(mm mmVar, g59.m mVar) {
        g59.m mVar2;
        if (mmVar.X3.H() != null && !BJ(mmVar)) {
            mVar2 = new g59.m("inputSession active");
        } else {
            if (!BX(mmVar)) {
                return false;
            }
            mVar2 = new g59.m("call live on this chat");
        }
        f60.b1.D("load skipped during a voice call", g04.b.BC("caller", mVar), g04.b.BC("reason", mVar2));
        return true;
    }

    public static final p92.k DV(mm mmVar, String str) {
        f60.db dbVarD = mmVar.PZ.D();
        if (str != null) {
            f88.tp tpVar = (f88.tp) fq.H(dbVarD.BC(), new k32.d5(str).B);
            if (tpVar != null) {
                ArrayList arrayListBL = g04.b8.BL(dbVarD.BL(), tpVar);
                f88.f1 f1VarM = dbVarD.M();
                String str2 = f1VarM != null ? f1VarM.T : null;
                if (p52.b2.BQ(arrayListBL, str2 != null ? new k32.d5(str2) : null)) {
                    return mmVar.QW;
                }
            }
        }
        return mmVar.QT;
    }

    public static final boolean DW(List list, Set set) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d03 d03Var = (d03) it.next();
            if (d03Var.BD) {
                return true;
            }
            Set set2 = set;
            String str = d03Var.B5;
            if (p52.b2.BQ(set2, str != null ? new k32.d5(str) : null)) {
                return true;
            }
            List list2 = d03Var.B4;
            if (list2 == null || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (d54.ss.B8(((k32.d5) it2.next()).B, set)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean DX(mm mmVar, f04.f7 f7Var) {
        if (f7Var.CF) {
            return BJ(mmVar) || mmVar.KG.S();
        }
        return false;
    }

    public static final e36.cc DZ(e89.f1 f1Var) {
        e36.cm cmVar;
        Object objG = f1Var.G();
        String strN = f1Var.N();
        String strC = f1Var.C();
        e89.f0 f0Var = (e89.f0) p52.b2.C3(f1Var.B());
        if (f0Var != null) {
            cmVar = new e36.cm(f0Var.B(), (g86.bt) null, (Boolean) null, f0Var.C(), 14);
            if (((p52.b) f1Var.B()).B() > 1) {
                cmVar = e36.cm.B38(cmVar);
            }
        } else {
            cmVar = null;
        }
        p69.b bVarJ = f1Var.J();
        p69.b bVarK = f1Var.K();
        g98.d dVarL = f1Var.L();
        int i = f1Var.P() ? 2 : 1;
        List<e89.f0> listBT = p52.b2.BT(f1Var.B(), 1);
        ArrayList arrayList = new ArrayList(p52.b3.B5(listBT, 10));
        for (e89.f0 f0Var2 : listBT) {
            arrayList.add(new e36.cm(f0Var2.B(), (g86.bt) null, (Boolean) null, f0Var2.C(), 14));
        }
        return new e36.cc(objG, strN, strC, cmVar, bVarJ, bVarK, null, null, dVarL, i, arrayList, null, null, null, null, f1Var.F(), f1Var.D(), 522432);
    }

    public static final void F(mm mmVar, h9.m mVar, int i) {
        h9.ct ctVarB5;
        qf qfVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(754119901);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(mmVar) ? 4 : 2) | i;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            e36.bm bmVar = (e36.bm) bfVar.Q(e36.bp.B);
            boolean zL = bfVar.L(bmVar);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            byte b = 0;
            if (zL || objBV == bsVar) {
                objBV = h9.dl.C(new qd(bmVar, (byte) 0));
                bfVar.CQ(objBV);
            }
            if (((Boolean) ((h9.dq) objBV).getValue()).booleanValue()) {
                b = (i24 & 14) == 4 ? (byte) 1 : (byte) 0;
                Object objBV2 = bfVar.BV();
                if (b != 0 || objBV2 == bsVar) {
                    objBV2 = new j4(mmVar, (byte) 3);
                    bfVar.CQ(objBV2);
                }
                h9.j.J(mmVar, (p69.g) objBV2, bfVar);
            } else {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    qfVar = new qf(mmVar, i, b);
                }
            }
            ctVarB5.F = qfVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            qfVar = new qf(mmVar, i, (byte) 1);
            ctVarB5.F = qfVar;
        }
    }

    public static final void F0(mm mmVar, f60.fk fkVar, boolean z, boolean z8, boolean z10) {
        int i;
        int i24;
        f60.b bVar;
        e92.dl dlVar = mmVar.Q2;
        c09.b6 b6Var = mmVar.PX;
        String str = mmVar.RP;
        e81.f7 f7Var = mmVar.K8;
        b50 b50Var = mmVar.NH;
        int iOrdinal = fkVar.ordinal();
        if (iOrdinal != 0) {
            i = 3;
            if (iOrdinal != 1 && iOrdinal != 2) {
                i = 6;
                if (iOrdinal != 3) {
                    i = 5;
                    if (iOrdinal == 4) {
                        i = 4;
                    }
                }
            }
        } else if (mmVar.WJ() || f7Var.C0(str)) {
            i = 7;
        } else {
            i = 8;
            if (!z10) {
                i = 2;
            }
        }
        c68.b1 b1Var = mmVar.KL;
        String str2 = mmVar.RP;
        c70.gn gnVarM = mmVar.Q3.M();
        c70.sm smVarBK = b97.BK(b50Var.B);
        Boolean boolXB = b50Var.B instanceof k26.f ? Boolean.FALSE : mmVar.XB();
        c70.m2 m2VarVR = mmVar.VR();
        if (f60.d9.F(b6Var.Q().CF.F())) {
            i24 = 4;
        } else {
            f60.fc fcVarDD = b6Var.Q().CF.F().DD();
            int iB = 0;
            if (fcVarDD != null && (bVar = fcVarDD.D) != null) {
                iB = bVar.B();
            }
            i24 = 3;
            if (iB <= 0) {
                i24 = 2;
            }
        }
        int i39 = 3;
        if (!mmVar.B86) {
            i39 = 5;
            if (!((Boolean) dlVar.P.getValue()).booleanValue()) {
                i39 = 4;
                if (!b50Var.CS) {
                    i39 = 2;
                }
            }
        }
        f60.fq fqVarB = dlVar.B();
        boolean z11 = true;
        if ((fqVarB == null || !fqVarB.K2) && !f7Var.C2(str)) {
            z11 = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z11);
        if (i != 2) {
            boolValueOf = null;
        }
        c68.m.H(b1Var, new c70.dt(str2, i, z, z8, gnVarM, smVarBK, boolXB, m2VarVR, i24, i39, boolValueOf));
    }

    public static Object F1(mm mmVar, String str, boolean z, n9 n9Var) {
        p51.j.F(n9Var.CG);
        boolean z8 = n9Var.CH;
        p51.b2 b2Var = p51.b2.B;
        if (z8) {
            return b2Var;
        }
        c84.j jVarQH = mmVar.QH();
        String strS7 = jVarQH != null ? jVarQH.S7() : null;
        if (!(strS7 != null ? strS7.equals(str) : false)) {
            e81.f7 f7Var = mmVar.K8;
            String str2 = mmVar.RP;
            lg lgVar = new lg(str, (byte) 8);
            n9Var.CH = true;
            Object objDS = f7Var.DS(str2, z, lgVar, n9Var);
            p59.b bVar = p59.b.CF;
            if (objDS == bVar) {
                return bVar;
            }
        }
        return b2Var;
    }

    public static final Object F2(mm mmVar, f60.k0 k0Var, boolean z, p60.l lVar) {
        return d82.CL(mmVar.PX.Q().CF.B5(), k0Var, z, mmVar.QT, lVar);
    }

    public static final e36.dt F3(mm mmVar, e32.k0 k0Var, d9 d9Var, p69.b bVar) {
        g66.b7 b7VarVH = k0Var.VH();
        byte b = 0;
        q0 q0Var = new q0(d9Var, b);
        if (!mmVar.QD.Z()) {
            bVar = null;
        }
        p69.b bVar2 = d9Var.BB;
        q4 q4Var = new q4(b, d9Var, mmVar);
        if (!k0Var.K0.B()) {
            q4Var = null;
        }
        p69.g gVar = d9Var.BR;
        q7 q7Var = gVar != null ? new q7(gVar, mmVar) : null;
        p69.j jVar = d9Var.BS;
        return new e36.dt(b7VarVH, q0Var, bVar, bVar2, q4Var, q7Var, jVar != null ? new q6(jVar, mmVar, (byte) 1) : null, 384);
    }

    public static Object F4(mm mmVar, kg kgVar) {
        p51.j.F(kgVar.CG);
        if (kgVar.CJ) {
            mmVar = kgVar.CH;
        } else {
            p80.h hVar = p80.j.CG;
            long jW = p80.l.W(BT(mmVar).J, p80.m.SECONDS);
            kgVar.CH = mmVar;
            kgVar.CJ = true;
            Object objW = p90.b9.W(jW, kgVar);
            p59.b bVar = p59.b.CF;
            if (objW == bVar) {
                return bVar;
            }
        }
        bh9 bh9Var = mmVar.X3;
        d38.gg ggVar = mmVar.Q0;
        f04.b0 b0VarH = bh9Var.H();
        p51.b2 b2Var = p51.b2.B;
        if (b0VarH == null) {
            h3 h3VarJ = ggVar.J();
            p51.p pVar = pd.B;
            boolean zK = mmVar.PZ.K();
            int i = n2.F;
            if (!zK) {
                if (h3VarJ instanceof gw) {
                    g59.b1 b1Var = g59.b1.B;
                    g59.b1.C("OAuth return: no live stream — kicking recovery refresh", new g59.b2[]{new g59.b2("response_state", BV(ggVar.J()))}, "Log");
                    if (!DT(mmVar, new g59.m("refresh"))) {
                        mmVar.PX.Q().Z(f60.fn.CH);
                        return b2Var;
                    }
                } else if (!h3VarJ.equals(gv.B) && !(h3VarJ instanceof gz) && !h3VarJ.equals(h2.B) && !h3VarJ.equals(h0.B) && !(h3VarJ instanceof h1) && !(h3VarJ instanceof gx)) {
                    o80.k.X();
                    return null;
                }
            }
        }
        return b2Var;
    }

    public static Object F5(mm mmVar, e37.bc_ bc_Var, kg kgVar) {
        p51.j.F(kgVar.CG);
        boolean z = kgVar.CJ;
        p51.b2 b2Var = p51.b2.B;
        if (z) {
            mmVar = kgVar.CH;
        } else {
            e32.k0 k0VarRZ = mmVar.RZ();
            boolean z8 = false;
            if (mmVar.PW.B() && bc_Var == e37.bc_.CF && !mmVar.RZ().SR() && mmVar.RZ().ZD()) {
                z8 = true;
            }
            if (z8) {
                k0VarRZ.LH = true;
            }
            k0VarRZ.LG.setValue(Boolean.valueOf(z8));
            if (!mmVar.RZ().WJ()) {
                return b2Var;
            }
            d54.d1 d1VarF = g10.b.F(new n4(mmVar, (byte) 3));
            d89.mj mjVar = new d89.mj((byte) 24);
            kgVar.CH = mmVar;
            kgVar.CJ = true;
            Object objB7 = p93.v.B7(d1VarF, mjVar, kgVar);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        mmVar.RZ().LG.setValue(Boolean.FALSE);
        return b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:156:0x0239  */
    /* JADX WARN: Code duplicated, block: B:158:0x0243  */
    /* JADX WARN: Code duplicated, block: B:160:0x0249  */
    /* JADX WARN: Code duplicated, block: B:162:0x0250  */
    /* JADX WARN: Code duplicated, block: B:164:0x0261  */
    /* JADX WARN: Code duplicated, block: B:166:0x0267 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x0269  */
    /* JADX WARN: Code duplicated, block: B:169:0x026c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0272  */
    /* JADX WARN: Code duplicated, block: B:175:0x0280  */
    /* JADX WARN: Code duplicated, block: B:179:0x028c A[EDGE_INSN: B:179:0x028c->B:180:0x028d BREAK  A[LOOP:9: B:161:0x024e->B:230:0x024e]] */
    /* JADX WARN: Code duplicated, block: B:225:0x028c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x028d A[EDGE_INSN: B:226:0x028d->B:180:0x028d BREAK  A[LOOP:9: B:161:0x024e->B:230:0x024e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x028d A[EDGE_INSN: B:227:0x028d->B:180:0x028d BREAK  A[LOOP:9: B:161:0x024e->B:230:0x024e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x028d A[EDGE_INSN: B:229:0x028d->B:180:0x028d BREAK  A[LOOP:9: B:161:0x024e->B:230:0x024e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00fc  */
    /* JADX WARN: Instruction removed from duplicated block: B:162:0x0250, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:167:0x0269, please report this as an issue */
    public static final c4 F6(List list, boolean z, boolean z8, Set set, String str, Map map, boolean z10) {
        d03 d03Var;
        int size;
        int i;
        d03 d03Var2;
        String str2;
        String str3;
        int i24;
        boolean zF;
        Object obj;
        boolean z11;
        int i39 = 0;
        while (i39 < list.size()) {
            d07 d07Var = (d07) list.get(i39);
            d03 d03Var3 = d07Var instanceof d03 ? (d03) d07Var : null;
            if (d03Var3 == null || !d03Var3.L()) {
                d03Var3 = null;
            }
            if (d03Var3 != null) {
                break;
            }
            if (z10) {
                d07 d07Var2 = (d07) list.get(i39);
                if (((d07Var2 instanceof d05) && ((d05) d07Var2).F()) || C7((d07) list.get(i39), set)) {
                    break;
                }
            }
            i39++;
        }
        if (i39 == list.size()) {
            return new c4(null, list, p52.b9.CF);
        }
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(0);
        ArrayList arrayList4 = null;
        boolean z12 = false;
        for (int i100 = 0; i100 < list.size(); i100 = i24) {
            i24 = i100 + 1;
            while (i24 < list.size() && !BS((d07) list.get(i24))) {
                i24++;
            }
            List<d07> listSubList = list.subList(i100, i24);
            boolean z13 = false;
            if (listSubList == null || !listSubList.isEmpty()) {
                for (d07 d07Var3 : listSubList) {
                    if (d07Var3 instanceof d05) {
                        zF = ((d05) d07Var3).F();
                    } else {
                        c84.cd cdVarCF = d07Var3.CF();
                        zF = true;
                        if (cdVarCF != c84.cd.CK) {
                            zF = false;
                        }
                    }
                    if (zF) {
                        z13 = true;
                        break;
                    }
                }
            }
            if (!(list.get(i100) instanceof d06)) {
                z12 = false;
                if (z10) {
                    d07 d07Var4 = (d07) list.get(i100);
                    if ((d07Var4 instanceof d05) && ((d05) d07Var4).F()) {
                        z12 = true;
                    }
                }
            }
            ArrayList arrayList5 = new ArrayList();
            for (d07 d07Var5 : listSubList) {
                if (z12) {
                    z11 = true;
                } else {
                    z11 = false;
                    if (z10 && C7(d07Var5, set)) {
                        z11 = true;
                    }
                }
                d03 d03Var4 = d07Var5 instanceof d03 ? (d03) d07Var5 : null;
                if (d03Var4 == null || (!d03Var4.L() && (!z11 || d03Var4.B9))) {
                    d03Var4 = null;
                }
                if (d03Var4 == null || (!z13 && !d03Var4.BD && !C7(d03Var4, set) && (!z || d03Var4.Q))) {
                    d03Var4 = null;
                }
                if (d03Var4 != null) {
                    arrayList5.add(d03Var4);
                }
            }
            for (Object obj2 : listSubList) {
                d07 d07Var6 = (d07) obj2;
                if (!arrayList5.isEmpty()) {
                    int size2 = arrayList5.size();
                    int i101 = 0;
                    do {
                        if (i101 < size2) {
                            obj = arrayList5.get(i101);
                            i101++;
                        }
                    } while (((d03) obj) != d07Var6);
                }
                arrayList.add(obj2);
            }
            d03 d03Var5 = (d03) p52.b2.C3(arrayList5);
            int iIntValue = 0;
            if (d03Var5 != null) {
                Integer num = (Integer) d54.ss.B9(d03Var5.B, map);
                if (num == null) {
                    String str4 = d03Var5.B5;
                    num = (Integer) map.get(str4 != null ? new k32.d5(str4) : null);
                }
                if (num != null) {
                    iIntValue = num.intValue();
                }
            }
            int i102 = 0;
            if ((iIntValue > 0 || !arrayList3.isEmpty()) && !listSubList.isEmpty()) {
                Iterator it = listSubList.iterator();
                while (it.hasNext()) {
                    if (C5((d07) it.next()) && (i102 = i102 + 1) < 0) {
                        p52.v.B2();
                        throw null;
                    }
                }
            }
            if (i102 > 0) {
                p52.b7.BG(arrayList3, new d54.tk(arrayList, i102), true);
            }
            if (iIntValue > i102) {
                arrayList3.add(new bq(arrayList5, iIntValue - i102, arrayList.size()));
            } else {
                p52.b7.BB(arrayList, arrayList5);
            }
            if (!arrayList5.isEmpty()) {
                arrayList2.add(arrayList5);
            }
            if (!arrayList5.isEmpty()) {
                arrayList4 = arrayList5;
            } else if (arrayList4 == null || (!z13 && (!z || ((d03) p52.b2.CC(arrayList4)).Q))) {
                arrayList4 = null;
            }
        }
        Iterator it2 = new p52.bn(arrayList3).iterator();
        while (true) {
            ListIterator listIterator = ((p52.bm) it2).CG;
            if (!listIterator.hasPrevious()) {
                break;
            }
            bq bqVar = (bq) listIterator.previous();
            arrayList.addAll(bqVar.C(), bqVar.B());
        }
        if (arrayList4 == null || !z8) {
            arrayList4 = null;
            break;
        }
        d03 d03Var6 = (d03) p52.b2.CC(arrayList4);
        if (d03Var6.Q) {
            Set set2 = c84.g4.B;
            if (c84.g4.B(d03Var6.G())) {
                arrayList4 = null;
                break;
            }
            if (((d03) p52.b2.CC(arrayList4)).Q) {
                if (!arrayList4.isEmpty()) {
                    arrayList4 = null;
                    break;
                }
                size = arrayList4.size();
                i = 0;
                while (true) {
                    if (i < size) {
                        arrayList4 = null;
                        break;
                    }
                    Object obj3 = arrayList4.get(i);
                    i++;
                    d03Var2 = (d03) obj3;
                    str2 = d03Var2.B;
                    str3 = d03Var2.B5;
                    if (str != null ? p70.q.H(str2, str) : false) {
                        break;
                    }
                    if (str3 != null) {
                        if (!(str != null ? str3.equals(str) : false)) {
                            break;
                        }
                        if (!d54.ss.B8(d03Var2.B, set)) {
                            if (!p52.b2.BQ(set, str3 != null ? new k32.d5(str3) : null)) {
                                break;
                            }
                        }
                    } else if (!d54.ss.B8(d03Var2.B, set)) {
                        if (!p52.b2.BQ(set, str3 != null ? new k32.d5(str3) : null)) {
                            break;
                            break;
                        }
                    }
                }
            }
        } else if (((d03) p52.b2.CC(arrayList4)).Q) {
            if (!arrayList4.isEmpty()) {
                arrayList4 = null;
                break;
            }
            size = arrayList4.size();
            i = 0;
            while (true) {
                if (i < size) {
                    arrayList4 = null;
                    break;
                }
                Object obj4 = arrayList4.get(i);
                i++;
                d03Var2 = (d03) obj4;
                str2 = d03Var2.B;
                str3 = d03Var2.B5;
                if (str != null ? p70.q.H(str2, str) : false) {
                    break;
                    break;
                }
                if (str3 != null) {
                    if (!(str != null ? str3.equals(str) : false)) {
                        break;
                        break;
                    }
                    if (!d54.ss.B8(d03Var2.B, set)) {
                        if (!p52.b2.BQ(set, str3 != null ? new k32.d5(str3) : null)) {
                            break;
                            break;
                        }
                    }
                } else if (!d54.ss.B8(d03Var2.B, set)) {
                    if (!p52.b2.BQ(set, str3 != null ? new k32.d5(str3) : null)) {
                        break;
                        break;
                    }
                }
            }
        }
        String str5 = null;
        if (arrayList4 != null && (d03Var = (d03) p52.b2.C1(arrayList4)) != null) {
            str5 = d03Var.B;
        }
        return new c4(str5, arrayList, arrayList2);
    }

    public static final p69.j F7(d14.h hVar, e36.dt dtVar, d9 d9Var, p69.g gVar) {
        Object obj;
        d14.b bVar;
        d14.n nVar;
        List listV = p52.v.V(hVar != null ? hVar.D : null);
        List list = null;
        if (hVar != null && (bVar = hVar.D) != null && (nVar = bVar.J) != null) {
            list = nVar.G;
        }
        if (list == null) {
            list = p52.b9.CF;
        }
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((d14.j) it.next()).B38());
        }
        ArrayList arrayListCZ = p52.b2.CZ(listV, arrayList);
        p69.b bVar2 = d9Var.BB;
        if (bVar2 != null) {
            if (!arrayListCZ.isEmpty()) {
                int size = arrayListCZ.size();
                int i = 0;
                do {
                    if (i >= size) {
                        bVar2 = null;
                        break;
                    }
                    obj = arrayListCZ.get(i);
                    i++;
                } while (((d14.b) obj).K != d14.p.CF);
            } else {
                bVar2 = null;
                break;
            }
            if (bVar2 != null) {
                if (((p69.j) gVar.invoke(dtVar)) != null) {
                    return new i9.d(799174863, new d37.bn(bVar2, gVar, dtVar), true);
                }
                return null;
            }
        }
        return (p69.j) gVar.invoke(dtVar);
    }

    public static final p69.b F8(e32.k0 k0Var, e19.cw cwVar, h9.m mVar, int i) {
        boolean zBZ;
        h9.bf bfVar = (h9.bf) mVar;
        m4.dt dtVar = (m4.dt) bfVar.Q(m4.cm.X);
        if (dtVar.C()) {
            bfVar.CD(-205365074);
            zBZ = k67.fq.BZ(3000L, bfVar, 6);
            bfVar.Z(false);
        } else {
            bfVar.CD(-2071348761);
            bfVar.Z(false);
            zBZ = false;
        }
        boolean z = true;
        if ((((i & 14) ^ 6) <= 4 || !bfVar.N(k0Var)) && (i & 6) != 4) {
            z = false;
        }
        boolean zM = z | bfVar.M(zBZ);
        boolean z8 = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar.L(cwVar)) && (i & 48) != 32) {
            z8 = false;
        }
        boolean zL = z8 | zM | bfVar.L(dtVar);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new d52.cn((Object) k0Var, zBZ, (Object) cwVar, (Object) dtVar, (byte) 18);
            bfVar.CQ(objBV);
        }
        return (p69.b) objBV;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0088  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a0  */
    public static final void G(b79 b79Var, f04.dr drVar, p69.b bVar, d9 d9Var, p69.b bVar2, f04.dq dqVar, h9.c6 c6Var, h9.c6 c6Var2, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        mm mmVar = b79Var.B;
        e32.k0 k0VarRZ = mmVar.RZ();
        g12.j jVar = (g12.j) g17.b.C(g12.j.class, mVar);
        h9.c6 c6VarBS = h9.j.BS(g35.k.B(mVar), mVar);
        k61.b8 b8VarB = k61.b9.B(mVar);
        k61.h hVarBJ = k26.h.BJ(mVar);
        int i24 = i & 14;
        p69.g gVarN = e19.d8.N(b79Var, hVarBJ, mVar, i24);
        h9.c6 c6VarBS2 = h9.j.BS(e54.d7.R(b79Var, mVar, i24), mVar);
        k64.n nVar = (k64.n) g17.b.C(k64.n.class, mVar);
        j73.b9 b9Var = (j73.b9) g17.b.C(j73.b9.class, mVar);
        p69.g gVarBJ = k26.b0.BJ(mmVar.QT, null, mVar, 0, 2);
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = h9.j.BH(null);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var3 = (h9.c6) objBV;
        Object objBV2 = bfVar.BV();
        if (objBV2 == bsVar) {
            objBV2 = h9.j.BH(null);
            bfVar.CQ(objBV2);
        }
        h9.c6 c6Var4 = (h9.c6) objBV2;
        h9.c6 c6VarBS3 = h9.j.BS(drVar, bfVar);
        int i39 = i24 ^ 6;
        if (i39 <= 4 || !bfVar.L(b79Var)) {
            z = (i & 6) == 4;
        }
        int i100 = (i & 7168) ^ 3072;
        if (i100 <= 2048 || !bfVar.L(d9Var)) {
            z8 = (i & 3072) == 2048;
        }
        boolean z10 = ((((57344 & i) ^ 24576) > 16384 && bfVar.L(bVar2)) || (i & 24576) == 16384) | z | z8;
        Object objBV3 = bfVar.BV();
        if (z10 || objBV3 == bsVar) {
            objBV3 = new d54.vp((Object) b79Var, (Object) d9Var, bVar2, (byte) 17);
            bfVar.CQ(objBV3);
        }
        h9.c6 c6VarBS4 = h9.j.BS((p69.b) objBV3, bfVar);
        boolean zN = ((((i & 896) ^ 384) > 256 && bfVar.L(bVar)) || (i & 384) == 256) | bfVar.N(jVar) | bfVar.N(k0VarRZ);
        Object objBV4 = bfVar.BV();
        if (zN || objBV4 == bsVar) {
            objBV4 = new d54.vp((Object) jVar, bVar, (Object) k0VarRZ, (byte) 18);
            bfVar.CQ(objBV4);
        }
        p69.b bVar3 = (p69.b) objBV4;
        p92.k kVar = mmVar.QR;
        boolean zN2 = bfVar.N(nVar) | bfVar.L(bVar3) | ((((458752 & i) ^ 196608) > 131072 && bfVar.L(dqVar)) || (i & 196608) == 131072) | bfVar.N(b9Var) | bfVar.L(c6VarBS4) | ((i39 > 4 && bfVar.L(b79Var)) || (i & 6) == 4) | bfVar.L(b8VarB) | bfVar.L(mmVar) | bfVar.L(hVarBJ) | bfVar.N(gVarN) | bfVar.N(k0VarRZ) | bfVar.L(c6VarBS) | bfVar.L(c6VarBS2) | bfVar.L(c6VarBS3) | ((((3670016 & i) ^ 1572864) > 1048576 && bfVar.L(c6Var)) || (i & 1572864) == 1048576) | ((((29360128 & i) ^ 12582912) > 8388608 && bfVar.L(c6Var2)) || (i & 12582912) == 8388608) | bfVar.L(gVarBJ);
        boolean z11 = true;
        if ((i100 <= 2048 || !bfVar.L(d9Var)) && (i & 3072) != 2048) {
            z11 = false;
        }
        boolean z12 = z11 | zN2;
        Object objBV5 = bfVar.BV();
        if (z12 || objBV5 == bsVar) {
            objBV5 = new rq(b79Var, b8VarB, mmVar, hVarBJ, b9Var, k0VarRZ, dqVar, bVar3, nVar, gVarBJ, d9Var, c6VarBS4, gVarN, c6VarBS, c6VarBS2, c6VarBS3, c6Var3, c6Var4, c6Var, c6Var2, null);
            bfVar.CQ(objBV5);
        }
        i3.b.K(kVar, (p69.j) objBV5, bfVar, 0);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00af  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d9  */
    public static final void H(final c25 c25Var, final boolean z, final boolean z8, final float f, h9.m mVar, final int i) {
        boolean z10;
        boolean z11;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1775937704);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(c25Var) : bfVar.N(c25Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.M(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.M(z8) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.H(f) ? 2048 : 1024;
        }
        if (bfVar.C1((i24 & 1171) != 1170, i24 & 1)) {
            float f22 = z ? 1.0f : 0.0f;
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = d3.h.B(f22);
                bfVar.CQ(objBV);
            }
            final d3.g gVar = (d3.g) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h0.ct.B0(bfVar);
            }
            m3.cf cfVar = (m3.cf) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h0.ct.B0(bfVar);
            }
            final m3.cf cfVar2 = (m3.cf) objBV3;
            boolean zN = bfVar.N(gVar);
            int i39 = i24 & 14;
            if (i39 != 4) {
                z10 = false;
                if ((i24 & 8) != 0 && bfVar.N(c25Var)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            boolean z12 = z10 | zN;
            Object objBV4 = bfVar.BV();
            if (z12 || objBV4 == bsVar) {
                objBV4 = new d68.k1((Object) c25Var, (Object) gVar, (byte) 26);
                bfVar.CQ(objBV4);
            }
            h9.j.J(c25Var, (p69.g) objBV4, bfVar);
            boolean zN2 = bfVar.N(cfVar);
            if (i39 != 4) {
                z11 = false;
                if ((i24 & 8) != 0 && bfVar.N(c25Var)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            boolean zN3 = bfVar.N(cfVar2) | z11 | zN2;
            Object objBV5 = bfVar.BV();
            if (zN3 || objBV5 == bsVar) {
                objBV5 = new b12((Object) cfVar, (Object) c25Var, (Object) cfVar2, (byte) 7);
                bfVar.CQ(objBV5);
            }
            p69.b bVar = (p69.b) objBV5;
            boolean zN4 = bfVar.N(gVar) | bfVar.L(bVar);
            Object objBV6 = bfVar.BV();
            if (zN4 || objBV6 == bsVar) {
                objBV6 = new bb5(gVar, bVar, (byte) 6);
                bfVar.CQ(objBV6);
            }
            final p69.b bVar2 = (p69.b) objBV6;
            Object objBV7 = bfVar.BV();
            if (objBV7 == bsVar) {
                objBV7 = h9.j.B0(bfVar);
                bfVar.CQ(objBV7);
            }
            p90.b8 b8Var = (p90.b8) objBV7;
            Float fValueOf = Float.valueOf(f22);
            Boolean boolValueOf = Boolean.valueOf(z8);
            int i100 = i24 & 112;
            boolean zN5 = bfVar.N(gVar) | ((i24 & 896) == 256) | bfVar.H(f22) | bfVar.N(b8Var) | (i100 == 32) | bfVar.N(cfVar2);
            Object objBV8 = bfVar.BV();
            if (zN5 || objBV8 == bsVar) {
                objBV8 = new c00(z8, gVar, f22, b8Var, z, cfVar2, null);
                bfVar.CQ(objBV8);
            }
            h9.j.P(fValueOf, boolValueOf, (p69.j) objBV8, bfVar);
            boolean z13 = i100 == 32;
            Object objBV9 = bfVar.BV();
            byte b = 0;
            if (z13 || objBV9 == bsVar) {
                objBV9 = new d47.dh(b, z);
                bfVar.CQ(objBV9);
            }
            boolean zN6 = k67.bc_.N(p51.b2.B, (p69.b) objBV9, bfVar);
            j6.s sVar = j6.s.CF;
            if (!zN6) {
                bfVar.CD(-1551165895);
                g98.j.D(g98.d.F.F7, null, e4.dn.W(sVar, f), null, 0L, bfVar, 48, 24);
                bfVar.Z(false);
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b44 = 1;
                    ctVarB5.F = new p69.j() { // from class: d98.bz8
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b56 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i101 = i;
                            switch (b56) {
                                case 0:
                                    ((Integer) obj2).intValue();
                                    int iC2 = h9.j.C2(i101 | 1);
                                    cz.H(c25Var, z, z8, f, (h9.m) obj, iC2);
                                    break;
                                default:
                                    ((Integer) obj2).intValue();
                                    int iC3 = h9.j.C2(i101 | 1);
                                    cz.H(c25Var, z, z8, f, (h9.m) obj, iC3);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            bfVar.CD(-1551088054);
            bfVar.Z(false);
            j6.w wVarW = e4.dn.W(sVar, f);
            boolean zN7 = bfVar.N(cfVar);
            Object objBV10 = bfVar.BV();
            if (zN7 || objBV10 == bsVar) {
                objBV10 = new d47.dd(cfVar, (byte) 2);
                bfVar.CQ(objBV10);
            }
            g51.h.B(bfVar, m1.x.T(wVarW, (p69.g) objBV10), e4.z.D(j6.c.CF, false));
            g98.c cVar = g98.d.F;
            g98.d dVar = cVar.LB;
            j6.w wVarW2 = e4.dn.W(sVar, f);
            boolean zN8 = bfVar.N(gVar);
            Object objBV11 = bfVar.BV();
            byte b56 = 1;
            if (zN8 || objBV11 == bsVar) {
                objBV11 = new bz7(gVar, b56);
                bfVar.CQ(objBV11);
            }
            g98.j.D(dVar, null, k3.k.S(wVarW2, (p69.g) objBV11), null, 0L, bfVar, 48, 24);
            j6.m mVar2 = j6.c.CK;
            j6.w wVarW3 = e4.dn.W(sVar, f);
            boolean zN9 = bfVar.N(gVar);
            Object objBV12 = bfVar.BV();
            if (zN9 || objBV12 == bsVar) {
                objBV12 = new bz3(gVar, b);
                bfVar.CQ(objBV12);
            }
            j6.w wVarJ = k65.c6.J(wVarW3, 1.0f, (p69.b) objBV12, bfVar);
            boolean zN10 = bfVar.N(gVar);
            Object objBV13 = bfVar.BV();
            if (zN10 || objBV13 == bsVar) {
                objBV13 = new bz3(gVar, b56);
                bfVar.CQ(objBV13);
            }
            j6.w wVarN = g86.fk.N(wVarJ, (p69.b) objBV13);
            int i101 = i24 & 7168;
            boolean zN11 = bfVar.N(gVar) | bfVar.L(bVar) | (i101 == 2048);
            Object objBV14 = bfVar.BV();
            if (zN11 || objBV14 == bsVar) {
                objBV14 = new bz4(gVar, bVar, f, b);
                bfVar.CQ(objBV14);
            }
            g51.h.B(bfVar, k3.k.S(wVarN, (p69.g) objBV14), e4.z.D(mVar2, false));
            g98.d dVar2 = cVar.F7;
            j6.w wVarW4 = e4.dn.W(sVar, f);
            boolean zN12 = bfVar.N(gVar) | bfVar.L(bVar2);
            Object objBV15 = bfVar.BV();
            if (zN12 || objBV15 == bsVar) {
                objBV15 = new d68.k1((Object) gVar, (Object) bVar2, (byte) 27);
                bfVar.CQ(objBV15);
            }
            g98.j.D(dVar2, null, k3.k.S(wVarW4, (p69.g) objBV15), null, 0L, bfVar, 48, 24);
            g98.d dVar3 = cVar.F8;
            j93.b3 b3Var = j93.b4.B;
            long jDR = j93.b4.B(bfVar).B.DR();
            j6.w wVarQ = e4.dn.Q(sVar, 43.0f);
            boolean zN13 = bfVar.N(gVar) | bfVar.N(cfVar2) | bfVar.L(bVar2) | (i101 == 2048);
            Object objBV16 = bfVar.BV();
            if (zN13 || objBV16 == bsVar) {
                objBV16 = new p69.g() { // from class: d98.bz6
                    @Override // p69.g
                    public final Object invoke(Object obj) {
                        k3.bx bxVar = (k3.bx) obj;
                        d3.g gVar2 = gVar;
                        float fBF = cz.BF(((Number) gVar2.G()).floatValue(), 0.1f, 0.45f);
                        float f59 = cfVar2.B == null ? 0.0f : 1.0f;
                        boolean zJ = gVar2.J();
                        bxVar.D(fBF * f59);
                        if (zJ) {
                            bxVar.L(1);
                        }
                        bxVar.W(((Number) bVar2.invoke()).floatValue());
                        bxVar.X(f / 43.0f);
                        bxVar.Z(bxVar.CG);
                        return p51.b2.B;
                    }
                };
                bfVar.CQ(objBV16);
            }
            j6.w wVarS = k3.k.S(wVarQ, (p69.g) objBV16);
            boolean zN14 = bfVar.N(gVar);
            Object objBV17 = bfVar.BV();
            if (zN14 || objBV17 == bsVar) {
                objBV17 = new bz7(gVar, b);
                bfVar.CQ(objBV17);
            }
            g98.j.D(dVar3, null, k0.l.J(wVarS, (p69.g) objBV17), null, jDR, bfVar, 48, 8);
            bfVar.Z(true);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b78 = 0;
            ctVarB6.F = new p69.j() { // from class: d98.bz8
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b510 = b78;
                    p51.b2 b2Var = p51.b2.B;
                    int i102 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj2).intValue();
                            int iC2 = h9.j.C2(i102 | 1);
                            cz.H(c25Var, z, z8, f, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).intValue();
                            int iC3 = h9.j.C2(i102 | 1);
                            cz.H(c25Var, z, z8, f, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    public static final void J(bb2 bb2Var, d9 d9Var, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-151619325);
        p69.j jVar = d9Var.BG;
        p58.f fVar = null;
        if (jVar == null) {
            bfVar.Z(false);
            return;
        }
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = new sz((byte) 5);
            bfVar.CQ(objBV);
        }
        String strL = l01.b.L(p70.b8.B(c99.class));
        c99 c99Var = (c99) l01.b.Q(p70.b8.B(c99.class), strL, null, (p69.g) objBV, bfVar, 4);
        boolean zL = bfVar.L(bb2Var) | bfVar.L(c99Var);
        Object objBV2 = bfVar.BV();
        if (zL || objBV2 == bsVar) {
            objBV2 = new b24((Object) bb2Var, (Object) c99Var, fVar, (byte) 3);
            bfVar.CQ(objBV2);
        }
        h9.j.L(bfVar, bb2Var, (p69.j) objBV2);
        boolean zL2 = bfVar.L(jVar) | bfVar.L(bb2Var) | bfVar.L(c99Var);
        Object objBV3 = bfVar.BV();
        if (zL2 || objBV3 == bsVar) {
            objBV3 = new tt(jVar, bb2Var, c99Var);
            bfVar.CQ(objBV3);
        }
        h9.j.H(bb2Var, jVar, (p69.g) objBV3, bfVar);
        bfVar.Z(false);
    }

    public static final void K(mm mmVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1051477893);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(mmVar) ? 4 : 2) | i;
        }
        byte b = 2;
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            c92.b9 b9VarB = mmVar.WW.B();
            c92.b7 b7Var = b9VarB instanceof c92.b7 ? (c92.b7) b9VarB : null;
            if (b7Var != null) {
                if (!mmVar.S9()) {
                    b7Var = null;
                }
                if (b7Var != null) {
                    m4.dt dtVar = (m4.dt) bfVar.Q(m4.cm.X);
                    bfVar.C8(1152947485, b7Var);
                    String strX = e8.l.X(e36.dm.BH(b7Var, bfVar), "\n", e36.dm.BG(b7Var, 0L, bfVar, 0, 2));
                    int i39 = i24 & 14;
                    boolean zL = (i39 == 4) | bfVar.L(dtVar);
                    Object objBV = bfVar.BV();
                    h9.bs bsVar = h9.l.B;
                    if (zL || objBV == bsVar) {
                        objBV = new d89.c1(mmVar, dtVar, (byte) 29);
                        bfVar.CQ(objBV);
                    }
                    p69.b bVar = (p69.b) objBV;
                    boolean zN = (i39 == 4) | bfVar.N(b7Var);
                    Object objBV2 = bfVar.BV();
                    byte b44 = 0;
                    if (zN || objBV2 == bsVar) {
                        objBV2 = new qh(mmVar, b7Var, b44);
                        bfVar.CQ(objBV2);
                    }
                    e36.dm.B8(strX, bVar, (p69.b) objBV2, bfVar, 0);
                    bfVar.Z(false);
                }
            }
            h9.ct ctVarB5 = bfVar.B5();
            if (ctVarB5 != null) {
                ctVarB5.F = new qf(mmVar, i, b);
                return;
            }
            return;
        }
        bfVar.C4();
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            ctVarB6.F = new qf(mmVar, i, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00b8  */
    public static final void L(final mm mmVar, final e32.k0 k0Var, final e19.cw cwVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        String strBH;
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-918320994);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(mmVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= (i & 64) == 0 ? bfVar.L(k0Var) : bfVar.N(k0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(cwVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            e92.l2 l2Var = (e92.l2) mmVar.W6.BM.getValue();
            if (l2Var == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: d98.qj
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i;
                        e19.cw cwVar2 = cwVar;
                        e32.k0 k0Var2 = k0Var;
                        mm mmVar2 = mmVar;
                        h9.m mVar2 = (h9.m) obj;
                        ((Integer) obj2).getClass();
                        switch (b44) {
                            case 0:
                                cz.L(mmVar2, k0Var2, cwVar2, mVar2, h9.j.C2(i39 | 1));
                                break;
                            default:
                                cz.L(mmVar2, k0Var2, cwVar2, mVar2, h9.j.C2(i39 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                bfVar.C8(-2038172429, l2Var);
                c92.b9 b9VarB = mmVar.WW.B();
                c92.b7 b7Var = b9VarB instanceof c92.b7 ? (c92.b7) b9VarB : null;
                if (b7Var == null) {
                    bfVar.CD(1241244711);
                    strBH = null;
                } else {
                    bfVar.CD(1241244712);
                    strBH = e36.dm.BH(b7Var, bfVar);
                }
                bfVar.Z(false);
                if (strBH == null) {
                    strBH = "";
                }
                int i39 = i24 >> 3;
                p69.b bVarF8 = F8(k0Var, cwVar, bfVar, (i39 & 112) | (i39 & 14) | 8);
                if ((i24 & 112) != 32) {
                    z = false;
                    if ((i24 & 64) != 0 && bfVar.N(k0Var)) {
                        z = true;
                    }
                } else {
                    z = true;
                }
                boolean zL = bfVar.L(strBH) | bfVar.N(l2Var) | z | ((i24 & 14) == 4) | bfVar.N(b9VarB);
                Object objBV = bfVar.BV();
                if (zL || objBV == h9.l.B) {
                    objBV = new d37.m(k0Var, mmVar, l2Var, b9VarB, strBH, (byte) 11);
                    bfVar.CQ(objBV);
                }
                e36.dm.B8(strBH, bVarF8, (p69.b) objBV, bfVar, 0);
                bfVar.Z(false);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: d98.qj
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i310 = i;
                    e19.cw cwVar2 = cwVar;
                    e32.k0 k0Var2 = k0Var;
                    mm mmVar2 = mmVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            cz.L(mmVar2, k0Var2, cwVar2, mVar2, h9.j.C2(i310 | 1));
                            break;
                        default:
                            cz.L(mmVar2, k0Var2, cwVar2, mVar2, h9.j.C2(i310 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void M(mm mmVar, p69.b bVar, h9.m mVar, int i) {
        h9.ct ctVarB5;
        vk vkVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1987878129);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(mmVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(bVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            bfVar.CD(909568501);
            g16.b2 b2VarB = g17.b.B(bfVar);
            boolean zL = bfVar.L(b2VarB);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zL || objBV == bsVar) {
                objBV = b2VarB.H(b82.class);
                bfVar.CQ(objBV);
            }
            List list = (List) objBV;
            bfVar.Z(false);
            if (list.isEmpty()) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    vkVar = new vk(mmVar, bVar, i, (byte) 1);
                }
            } else {
                h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
                h9.c6 c6VarN = l01.b.N(bfVar);
                boolean zN = bfVar.N(list) | ((i24 & 14) == 4) | bfVar.L(c6VarBS) | bfVar.L(c6VarN);
                Object objBV2 = bfVar.BV();
                if (zN || objBV2 == bsVar) {
                    objBV2 = new b83(list, mmVar, c6VarBS, c6VarN);
                    bfVar.CQ(objBV2);
                }
                h9.j.H(mmVar, list, (p69.g) objBV2, bfVar);
            }
            ctVarB5.F = vkVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            vkVar = new vk(mmVar, bVar, i, (byte) 2);
            ctVarB5.F = vkVar;
        }
    }

    public static final List N(p51.h hVar, e89.sw swVar, p92.k kVar, h9.bf bfVar, int i, int i24) {
        bfVar.CD(-1369352384);
        boolean z = (i24 & 8) == 0;
        p52.b9 b9Var = p52.b9.CF;
        if (swVar == null) {
            bfVar.Z(false);
            return b9Var;
        }
        List list = (List) hVar.getValue();
        if (list.isEmpty()) {
            bfVar.Z(false);
            return b9Var;
        }
        boolean zL = bfVar.L(swVar) | bfVar.L(kVar);
        boolean z8 = true;
        if ((((i & 7168) ^ 3072) <= 2048 || !bfVar.M(z)) && (i & 3072) != 2048) {
            z8 = false;
        }
        boolean z10 = z8 | zL;
        Object objBV = bfVar.BV();
        if (z10 || objBV == h9.l.B) {
            objBV = new e89.n();
            bfVar.CQ(objBV);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            j7.b.B1(it.next());
            throw null;
        }
        bfVar.Z(false);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0194 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:49:0x0100  */
    /* JADX WARN: Code duplicated, block: B:80:0x0196  */
    /* JADX WARN: Code duplicated, block: B:82:0x019d  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:88:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:95:0x01bc  */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x0196, please report this as an issue */
    public static final void P(mm mmVar, f89.s sVar) {
        boolean z;
        boolean z8;
        d73.b1 b1VarF;
        boolean z10;
        d77.g7 g7VarF;
        d77.g6 g6Var;
        d77.dz dzVarB38;
        d77.dp dpVar;
        d73.b bVarB;
        List list = sVar.C;
        e98.x xVar = mmVar.S5;
        if (xVar != null ? mmVar.XH() : sVar.B.N) {
            e64.w wVar = mmVar.R6;
            wVar.getClass();
            int size = list.size();
            loop0: for (int i = 0; i < size; i++) {
                d07 d07Var = (d07) list.get(i);
                if (d07Var instanceof d03) {
                    List list2 = ((d03) d07Var).J;
                    int size2 = list2.size();
                    for (int i24 = 0; i24 < size2; i24++) {
                        if (d72.nt.BN((e65.c5) list2.get(i24))) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                if (obj instanceof d03) {
                                    arrayList.add(obj);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList();
                            int size3 = arrayList.size();
                            int i39 = 0;
                            while (i39 < size3) {
                                Object obj2 = arrayList.get(i39);
                                i39++;
                                p52.b7.BB(arrayList2, ((d03) obj2).J);
                            }
                            ArrayList arrayListBB = d72.nt.BB(arrayList2);
                            int size4 = arrayListBB.size();
                            int i100 = 0;
                            while (i100 < size4) {
                                Object obj3 = arrayListBB.get(i100);
                                i100++;
                                e26.b bVar = (e26.b) obj3;
                                String strB = e65.f.B(bVar.B39());
                                if (bx3.C(strB, false)) {
                                    d77.dt dtVar = wVar.K9;
                                    d73.b5 b5Var = new d73.b5((String) wVar.CF.CM, strB);
                                    String strB38 = bVar.B38();
                                    String strB39 = bVar.B39();
                                    boolean zQ = bVar.Q();
                                    int iB40 = bVar.B40();
                                    j4.b1 b1Var = dtVar.N;
                                    d77.ck ckVar = (d77.ck) b1Var.get(b5Var);
                                    d73.g gVarB = (ckVar == null || (bVarB = ckVar.B()) == null) ? null : bVarB.B();
                                    d73.f fVar = gVarB instanceof d73.f ? (d73.f) gVarB : null;
                                    String strD = fVar != null ? fVar.D() : null;
                                    if (ckVar != null) {
                                        z = p70.q.H(strD, strB38);
                                    }
                                    if (z) {
                                        z8 = ckVar.B().D().K() == zQ;
                                    }
                                    d77.g7 g7VarF2 = ckVar != null ? ckVar.F() : null;
                                    int iBB = d55.fc.BB(g7VarF2);
                                    if (iBB != -1) {
                                        if (iBB != 0) {
                                            if (iB40 == 4) {
                                                b1Var.remove(b5Var);
                                            } else if (z8) {
                                                d77.g6 g6Var2 = (d77.g6) g7VarF2;
                                                d77.dz dzVarN = d77.dt.N(iB40, g6Var2.B38());
                                                if (dzVarN != g6Var2.B38()) {
                                                    dtVar.X(b5Var, new d77.ck(ckVar.B(), new d77.g6(dzVarN)));
                                                }
                                            } else {
                                                b1VarF = d77.dt.F(strB39);
                                                if (!(b1VarF instanceof d73.r)) {
                                                    if (strD != null) {
                                                        z10 = p79.b5.C5(strB38, strD, false);
                                                    }
                                                    g7VarF = ckVar != null ? ckVar.F() : null;
                                                    if (g7VarF instanceof d77.g6) {
                                                        g6Var = (d77.g6) g7VarF;
                                                    } else {
                                                        g6Var = null;
                                                    }
                                                    if (g6Var != null || (((dzVarB38 = g6Var.B38()) != d77.dz.Unwritten || !z10) && !z)) {
                                                        dzVarB38 = null;
                                                    }
                                                    dtVar.X(b5Var, new d77.ck(dtVar.G(b5Var, new d73.f(strB38), b1VarF, zQ, false), new d77.g6(d77.dt.N(iB40, dzVarB38))));
                                                } else if (dtVar.W.add(b5Var)) {
                                                    SilentException.B(new SilentException(e8.l.W("Unsupported type to cache ", b1VarF.C())), g59.z.CG, null, 6);
                                                }
                                            }
                                        } else if (iB40 != 3 && iB40 != 4 && !z8 && !p70.q.H(((d77.g5) g7VarF2).B39(), strB38)) {
                                            b1VarF = d77.dt.F(strB39);
                                            if (!(b1VarF instanceof d73.r)) {
                                                if (strD != null) {
                                                    if (p79.b5.C5(strB38, strD, false)) {
                                                    }
                                                }
                                                if (ckVar != null) {
                                                }
                                                if (g7VarF instanceof d77.g6) {
                                                    g6Var = (d77.g6) g7VarF;
                                                } else {
                                                    g6Var = null;
                                                }
                                                if (g6Var != null) {
                                                    dzVarB38 = null;
                                                } else {
                                                    dzVarB38 = null;
                                                }
                                                dtVar.X(b5Var, new d77.ck(dtVar.G(b5Var, new d73.f(strB38), b1VarF, zQ, false), new d77.g6(d77.dt.N(iB40, dzVarB38))));
                                            } else if (dtVar.W.add(b5Var)) {
                                                SilentException.B(new SilentException(e8.l.W("Unsupported type to cache ", b1VarF.C())), g59.z.CG, null, 6);
                                            }
                                        }
                                    } else if (iB40 != 4 && ((dpVar = (d77.dp) dtVar.P.get(b5Var)) == null || (iB40 != 3 && !p70.q.H(dpVar.B41(), strB38)))) {
                                        b1VarF = d77.dt.F(strB39);
                                        if (!(b1VarF instanceof d73.r)) {
                                            if (strD != null) {
                                                if (p79.b5.C5(strB38, strD, false)) {
                                                }
                                            }
                                            if (ckVar != null) {
                                            }
                                            if (g7VarF instanceof d77.g6) {
                                                g6Var = (d77.g6) g7VarF;
                                            } else {
                                                g6Var = null;
                                            }
                                            if (g6Var != null) {
                                                dzVarB38 = null;
                                            } else {
                                                dzVarB38 = null;
                                            }
                                            dtVar.X(b5Var, new d77.ck(dtVar.G(b5Var, new d73.f(strB38), b1VarF, zQ, false), new d77.g6(d77.dt.N(iB40, dzVarB38))));
                                        } else if (dtVar.W.add(b5Var)) {
                                            SilentException.B(new SilentException(e8.l.W("Unsupported type to cache ", b1VarF.C())), g59.z.CG, null, 6);
                                        }
                                    }
                                }
                            }
                            break loop0;
                        }
                    }
                }
            }
        }
        if (!mmVar.NH.CP) {
            mmVar.B83.B();
        }
        s0 s0Var = mmVar.KX;
        if (xVar == null && h95.cr.B && !mmVar.WJ) {
            Object objCF = p52.b2.CF(list);
            d03 d03Var = objCF instanceof d03 ? (d03) objCF : null;
            if (d03Var == null || d03Var.Q) {
                return;
            }
            boolean z11 = mmVar.WH;
            g21.k kVar = s0Var.B;
            b64 b64Var = b64.C;
            b64Var.getClass();
            if (z11 == g21.p.N(kVar, b64.C4())) {
                mmVar.WJ = true;
                g21.k kVar2 = s0Var.B;
                b64Var.getClass();
                g21.p.C(kVar2, b64.C4());
            }
        }
    }

    public static Object Q(e6.b8 b8Var, g59.m mVar, c67.bg bgVar) {
        bt8 bt8VarB8;
        bt8 bt8VarB9;
        bt8 bt8VarB10;
        Object objC7 = bgVar.CG;
        p51.j.F(objC7);
        byte b = bgVar.CH;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            bt8VarB8 = B8(b8Var.Z(), null);
            if (bt8VarB8 != null) {
                int iB = bt8VarB8.B();
                int iC = bt8VarB8.C();
                bgVar.CJ = b8Var;
                bgVar.CK = mVar;
                bgVar.CL = bt8VarB8;
                bgVar.CH = (byte) 1;
                objC7 = k67.fq.C7(b8Var, iB, iC, mVar, bgVar);
                if (objC7 != bVar) {
                }
                return bVar;
            }
            return b2Var;
        }
        if (b != 1) {
            bt8VarB9 = (bt8) bgVar.CM;
            if (b != 2) {
                return b2Var;
            }
            b8Var = (e6.b8) bgVar.CJ;
        } else {
            bt8VarB8 = (bt8) bgVar.CL;
            mVar = (g59.m) bgVar.CK;
            b8Var = (e6.b8) bgVar.CJ;
        }
        if (((Boolean) objC7).booleanValue() && ((bt8VarB10 = B8(b8Var.Z(), null)) == null || bt8VarB10.B() != bt8VarB9.B())) {
            bgVar.CJ = null;
            bgVar.CK = null;
            bgVar.CL = null;
            bgVar.CM = null;
            bgVar.CH = (byte) 3;
            if (DL(b8Var, bgVar) == bVar) {
                return bVar;
            }
        }
        return b2Var;
        if (((Boolean) objC7).booleanValue() && (bt8VarB9 = B8(b8Var.Z(), null)) != null) {
            if (bt8VarB9.B() == bt8VarB8.B()) {
                bt8VarB9 = null;
            }
            if (bt8VarB9 != null) {
                int iB2 = bt8VarB9.B();
                int iC2 = bt8VarB9.C();
                bgVar.CJ = b8Var;
                bgVar.CK = null;
                bgVar.CL = null;
                bgVar.CM = bt8VarB9;
                bgVar.CH = (byte) 2;
                objC7 = k67.fq.C7(b8Var, iB2, iC2, mVar, bgVar);
                if (objC7 != bVar) {
                    if (((Boolean) objC7).booleanValue()) {
                        bgVar.CJ = null;
                        bgVar.CK = null;
                        bgVar.CL = null;
                        bgVar.CM = null;
                        bgVar.CH = (byte) 3;
                        if (DL(b8Var, bgVar) == bVar) {
                        }
                    }
                }
                return bVar;
            }
        }
        return b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0073 A[EDGE_INSN: B:31:0x0073->B:39:0x008f BREAK  A[LOOP:0: B:35:0x007f->B:51:?]] */
    public static final void R(mm mmVar, f89.s sVar) {
        e92.dp dpVar;
        f89.w wVar = sVar.B;
        f60.fv fvVar = wVar.J;
        f60.fr frVar = fvVar instanceof f60.fr ? (f60.fr) fvVar : null;
        mmVar.B98.setValue(Boolean.valueOf((frVar != null ? frVar.CF : null) == f60.x.CG));
        boolean z = fvVar instanceof f60.fr;
        f60.fr frVar2 = z ? (f60.fr) fvVar : null;
        if ((frVar2 != null ? frVar2.CF : null) == f60.x.CH && (dpVar = mmVar.BB0) != null) {
            boolean zIsEmpty = sVar.C.isEmpty();
            dpVar.M.setValue(Boolean.TRUE);
            dpVar.H = !zIsEmpty;
            if (zIsEmpty) {
                h9.cj cjVar = dpVar.K;
                Boolean bool = Boolean.FALSE;
                cjVar.setValue(bool);
                dpVar.L.setValue(bool);
            }
        }
        e92.dl dlVar = mmVar.Q2;
        boolean z8 = wVar.W;
        List listC = wVar.B.C();
        boolean z10 = false;
        if (!listC.isEmpty()) {
            if (!listC.isEmpty()) {
                Iterator it = listC.iterator();
                do {
                    if (!it.hasNext()) {
                        z10 = true;
                        break;
                    }
                } while (((f88.k3) it.next()).M);
            } else {
                z10 = true;
                break;
            }
        } else if (mmVar.NH.C1 && !sVar.F.isEmpty()) {
            z10 = true;
            break;
        }
        f60.fk fkVar = wVar.X;
        if (dlVar.P(fkVar)) {
            return;
        }
        dlVar.J.setValue(Boolean.valueOf(z));
        dlVar.K.setValue(Boolean.valueOf(z8));
        dlVar.L.setValue(Boolean.valueOf(z10));
        if (fkVar == null || dlVar.F() == null) {
            fkVar = null;
        }
        dlVar.M.setValue(fkVar);
    }

    public static Object S(e6.b8 b8Var, c67.bq bqVar) {
        p51.j.F(bqVar.CG);
        if (!bqVar.CH) {
            d54.d1 d1VarF = g10.b.F(new bs(b8Var, (byte) 1));
            f6 f6Var = new f6(2, null);
            bqVar.CH = true;
            Object objB7 = p93.v.B7(d1VarF, f6Var, bqVar);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public static final Object T(e6.b8 b8Var, g51.l lVar) {
        return S(b8Var, new c67.bq(lVar, (byte) 26));
    }

    public static Object V(e6.b8 b8Var, c67.bq bqVar) {
        p51.j.F(bqVar.CG);
        if (!bqVar.CH) {
            d54.d1 d1VarF = g10.b.F(new dx(b8Var, (byte) 3));
            d89.mj mjVar = new d89.mj((byte) 7);
            bqVar.CH = true;
            Object objB7 = p93.v.B7(d1VarF, mjVar, bqVar);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public static final bv W(mm mmVar, c70.vh vhVar) {
        d12.x xVarH = mmVar.QD.H();
        String str = xVarH != null ? xVarH.B : null;
        k32.d7 d7Var = str != null ? new k32.d7(str) : null;
        if (!(mmVar.WW.B() instanceof c92.b6)) {
            d7Var = null;
        }
        return new bv(vhVar, d7Var != null ? d7Var.B : null);
    }

    public static final f88.bw X(g35.j jVar) {
        g35.b bVar = (g35.b) jVar;
        return new f88.bw(bVar.C(R.string._0_resource_name_obfuscated_res_0x7f1413de), bVar.C(R.string._0_resource_name_obfuscated_res_0x7f1413dd), new d54.n7(jVar, (byte) 24));
    }

    public static final String Z(String str) {
        return l60.d.J(str);
    }
}
