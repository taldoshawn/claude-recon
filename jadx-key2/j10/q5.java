package j10;

import f33.d03;
import j18.cb5;
import j18.cb9;
import j18.cc0;
import j18.cc3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class q5 {
    public final j9 B;
    public final jv C;
    public final fv D;
    public final q14.c F;
    public final j11.c7 G;
    public final g62.c H;
    public final g73.b J;
    public final g36.r K;
    public final c98.k L;
    public final p74.f M;
    public final p69.b N;
    public final p69.b P;
    public final p69.b Q;

    static {
        new jf();
    }

    public q5(j9 j9Var, jv jvVar, fv fvVar, q14.c cVar, j11.c7 c7Var, g62.c cVar2, g73.b bVar, g36.r rVar, c98.m mVar, h41.z zVar) {
        p74.d dVar = p74.f.CF;
        pl plVar = pl.CF;
        pm pmVar = pm.CF;
        this.B = j9Var;
        this.C = jvVar;
        this.D = fvVar;
        this.F = cVar;
        this.G = c7Var;
        this.H = cVar2;
        this.J = bVar;
        this.K = rVar;
        this.L = mVar;
        this.M = dVar;
        this.N = plVar;
        this.P = pmVar;
        this.Q = zVar;
    }

    public static pn B(List list) {
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        int i = 0;
        String strT = null;
        while (it.hasNext()) {
            Object objB = ((fn) it.next()).B();
            Throwable thB = p51.m.B(objB);
            if (thB != null) {
                g31.j jVar = g31.j.CG;
                c48.m mVar = g31.l.B;
                if (mVar != null && mVar.H(jVar)) {
                    d55.fc.P("dropping an unparseable ClientEventV2: ", z7.d.T(thB), mVar, jVar, "Claude");
                }
                i++;
                if (strT == null) {
                    strT = z7.d.T(thB);
                }
            }
            if (objB instanceof p51.l) {
                objB = null;
            }
            arrayList.add((cc3) objB);
        }
        if (i > 0) {
            g59.b1 b1Var = g59.b1.B;
            StringBuilder sbR = c68.p.R("unparseable ClientEventV2 events: ", i, list.size(), "/", " in page first_class=");
            sbR.append((Object) strT);
            g59.b1.M(b1Var, new RuntimeException(sbR.toString()), "sessions/listClientEventsV2 page decode", g59.z.CG, null, null, 56);
        }
        Set linkedHashSet = new LinkedHashSet();
        int i24 = 0;
        for (Object obj : list) {
            int i39 = i24 + 1;
            if (i24 < 0) {
                p52.v.B3();
                throw null;
            }
            cc3 cc3Var = (cc3) arrayList.get(i24);
            if (p70.q.H(((fn) obj).F(), "client") && (cc3Var instanceof cb9)) {
                linkedHashSet.add(((cb9) cc3Var).D());
            }
            i24 = i39;
        }
        if (linkedHashSet.isEmpty()) {
            linkedHashSet = p52.bc_.CF;
        }
        Set set = linkedHashSet;
        p76.n nVarQ = p52.v.Q(list);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it2 = nVarQ.iterator();
        while (((p76.m) it2).CH) {
            int iNextInt = ((p52.bh) it2).nextInt();
            Object obj2 = arrayList.get(iNextInt);
            cc0 cc0Var = obj2 instanceof cc0 ? (cc0) obj2 : null;
            if (cc0Var == null || !p70.q.H(((fn) list.get(iNextInt)).F(), "worker") || ((fn) list.get(iNextInt)).G()) {
                cc0Var = null;
            }
            if (cc0Var != null) {
                linkedHashSet2.add(cc0Var);
            }
        }
        p76.n nVarQ2 = p52.v.Q(list);
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        Iterator it3 = nVarQ2.iterator();
        while (((p76.m) it3).CH) {
            int iNextInt2 = ((p52.bh) it3).nextInt();
            cc3 cc3Var2 = (cc3) arrayList.get(iNextInt2);
            if (cc3Var2 == null || !p70.q.H(((fn) list.get(iNextInt2)).F(), "client") || !i94.c2.B0(cc3Var2)) {
                cc3Var2 = null;
            }
            if (cc3Var2 != null) {
                linkedHashSet3.add(cc3Var2);
            }
        }
        Iterator it4 = list.iterator();
        Object next = null;
        if (it4.hasNext()) {
            next = it4.next();
            if (it4.hasNext()) {
                long jD = ((fn) next).D();
                do {
                    Object next2 = it4.next();
                    long jD2 = ((fn) next2).D();
                    if (jD < jD2) {
                        next = next2;
                        jD = jD2;
                    }
                } while (it4.hasNext());
            }
        }
        fn fnVar = (fn) next;
        p51.k kVar = fnVar != null ? new p51.k(Long.valueOf(fnVar.D()), fnVar.C()) : null;
        long jLongValue = 0;
        if (kVar != null) {
            long jLongValue2 = ((Number) kVar.CF).longValue();
            p78.k kVar2 = new p78.k(p78.t.BR(new p52.b0(p52.v.Q(list), (byte) 1), new g8.c5(arrayList, (byte) 7)));
            Long lValueOf = null;
            if (kVar2.hasNext()) {
                lValueOf = Long.valueOf(((fn) list.get(((Number) kVar2.next()).intValue())).D());
                while (kVar2.hasNext()) {
                    Long lValueOf2 = Long.valueOf(((fn) list.get(((Number) kVar2.next()).intValue())).D());
                    if (lValueOf.compareTo(lValueOf2) > 0) {
                        lValueOf = lValueOf2;
                    }
                }
            }
            jLongValue = 1 + (jLongValue2 - (lValueOf != null ? lValueOf.longValue() : ((Number) kVar.CF).longValue()));
        }
        return new pn(arrayList, set, linkedHashSet2, linkedHashSet3, kVar, jLongValue);
    }

    public static final boolean F(List list) {
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            pn pnVar = (pn) it.next();
            p51.k kVarG = pnVar.G();
            if ((kVarG != null ? ((Number) kVarG.CF).longValue() : 0L) > 0) {
                List listD = pnVar.D();
                if (((ArrayList) listD).isEmpty()) {
                    continue;
                } else {
                    ArrayList arrayList = (ArrayList) listD;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (!(((cc3) obj) instanceof cb5)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static Object G(q5 q5Var, List list, p70.b7 b7Var, p70.b2 b2Var, p70.b2 b2Var2, p70.b7 b7Var2, ft ftVar, w wVar, String str, fq fqVar, p70.b6 b6Var, String str2, int i, d03 d03Var) {
        boolean z;
        p70.b7 b7Var3 = b7Var2;
        p70.b2 b2Var3 = b2Var2;
        String str3 = str2;
        q5 q5Var2 = q5Var;
        Object objJ = d03Var.CH;
        p59.b bVar = p59.b.CF;
        p51.j.F(objJ);
        if (d03Var.CJ) {
            str3 = (String) d03Var.CK;
            b7Var3 = (p70.b7) d03Var.JX;
            b2Var3 = (p70.b2) d03Var.CP;
            b2Var = (p70.b2) d03Var.CN;
            b7Var = (p70.b7) d03Var.CM;
            list = (List) d03Var.CG;
            q5Var2 = (q5) d03Var.CL;
        } else {
            d03Var.CL = q5Var2;
            d03Var.CG = list;
            d03Var.CM = b7Var;
            d03Var.CN = b2Var;
            d03Var.CP = b2Var3;
            d03Var.JX = b7Var3;
            d03Var.CK = str3;
            d03Var.CJ = true;
            objJ = J(b7Var, list, ftVar, wVar, q5Var2, str, fqVar, b6Var, i, new d46.b(d03Var, (byte) 9));
            if (objJ == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objJ;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            g31.c cVar = g31.c.CG;
            c48.m mVar = g31.l.B;
            if (mVar != null && mVar.H(cVar)) {
                mVar.J(cVar, "Claude", e8.l.X(str3, " failed: ", i93.x.BV((d27.d) gVar)));
            }
            b7Var3.CF = gVar;
            z = false;
        } else {
            d27.f fVar = (d27.f) gVar;
            List listC = ((fp) fVar.CG).C();
            q5Var2.getClass();
            pn pnVarB = B(listC);
            list.add(pnVarB);
            String strB = j7.B(((fp) fVar.CG).B());
            if (jf.D(strB, (String) b7Var.CF, str3, "sessions/sse ramp precondition")) {
                b7Var.CF = null;
                b2Var.CF = true;
            } else {
                b7Var.CF = strB;
            }
            z = true;
            if (!b2Var3.CF) {
                List listD = pnVarB.D();
                boolean z8 = false;
                if (!((ArrayList) listD).isEmpty()) {
                    ArrayList arrayList = (ArrayList) listD;
                    int size = arrayList.size();
                    int i24 = 0;
                    while (i24 < size) {
                        Object obj = arrayList.get(i24);
                        i24++;
                        cc3 cc3Var = (cc3) obj;
                        if (cc3Var != null && i93.c4.BP(cc3Var)) {
                            z8 = true;
                            break;
                        }
                    }
                }
                b2Var3.CF = z8;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(31:(5:109|(1:111)|112|(1:114)(1:115)|116)(4:99|(2:101|(3:103|(1:105)|106))|107|108)|18|(1:20)|24|118|25|26|141|27|28|139|29|30|137|31|32|135|33|133|34|129|35|127|36|37|125|38|39|123|40|41) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:120|51|(1:53)(1:54)|(2:58|(1:62))|64|65) */
    /* JADX WARN: Code duplicated, block: B:101:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:103:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:105:0x0202  */
    /* JADX WARN: Code duplicated, block: B:109:0x0229  */
    /* JADX WARN: Code duplicated, block: B:111:0x022f  */
    /* JADX WARN: Code duplicated, block: B:114:0x023b  */
    /* JADX WARN: Code duplicated, block: B:115:0x023d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0247  */
    /* JADX WARN: Code duplicated, block: B:20:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:96:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:98:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c8  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x015b, code lost:
    
        if (r3 == r30) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0170, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x018b, code lost:
    
        if (r3 == null) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0192, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0194, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0196, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0198, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x019a, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x019c, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x019e, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01a0, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01a2, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01a4, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x015b -> B:121:0x015e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x01a9 -> B:89:0x01ab). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object H(j10.w r31, p70.b5 r32, j10.q5 r33, j10.pp r34, java.util.List r35, p70.b6 r36, p70.b7 r37, p70.b2 r38, p70.b2 r39, p70.b7 r40, p70.b2 r41, p70.b2 r42, j10.ft r43, java.lang.String r44, j10.fq r45, java.lang.String r46, int r47, e38.ck r48) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.q5.H(j10.w, p70.b5, j10.q5, j10.pp, java.util.List, p70.b6, p70.b7, p70.b2, p70.b2, p70.b7, p70.b2, p70.b2, j10.ft, java.lang.String, j10.fq, java.lang.String, int, e38.ck):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x006d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x006e  */
    /* JADX WARN: Code duplicated, block: B:28:0x008e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00dd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00de  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00eb  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0060, code lost:
    
        if (r3 != r16) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0116, code lost:
    
        if (r3 == r16) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object J(p70.b7 r7, java.util.List r8, j10.ft r9, j10.w r10, j10.q5 r11, java.lang.String r12, j10.fq r13, p70.b6 r14, int r15, d46.b r16) {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.q5.J(p70.b7, java.util.List, j10.ft, j10.w, j10.q5, java.lang.String, j10.fq, p70.b6, int, d46.b):java.lang.Object");
    }

    public static void L(int i, int i24, int i39, pp ppVar) {
        g59.b1 b1Var = g59.b1.B;
        String strName = ppVar.name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        lowerCase.getClass();
        RuntimeException runtimeException = new RuntimeException(j7.b.V("a session's ", lowerCase, " pages did not fit in memory: ", i97.bj.C(i)));
        p51.k kVar = new p51.k("limit", Integer.valueOf(i24));
        String lowerCase2 = i97.bj.L(i39).toLowerCase(locale);
        lowerCase2.getClass();
        Map mapBC = p52.bk.BC(kVar, new p51.k("cause", lowerCase2));
        String lowerCase3 = ppVar.name().toLowerCase(locale);
        lowerCase3.getClass();
        g59.b1.M(b1Var, runtimeException, "sessions/listClientEventsV2 byte budget", g59.z.CG, mapBC, p52.v.T("session-events-too-large", lowerCase3, i97.bj.D(i)), 16);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x009f  */
    /* JADX WARN: Code duplicated, block: B:15:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:19:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:22:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:24:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:30:0x0117  */
    /* JADX WARN: Code duplicated, block: B:32:0x011b  */
    /* JADX WARN: Code duplicated, block: B:35:0x012d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0130 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0056  */
    /* JADX WARN: Code duplicated, block: B:9:0x0093 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0091 -> B:10:0x0094). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object C(java.lang.String r20, long r21, j10.fq r23, int r24, int r25, j10.q3 r26) {
        /*
            Method dump skipped, instruction units count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.q5.C(java.lang.String, long, j10.fq, int, int, j10.q3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:101:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:105:0x02d6 A[LOOP:3: B:103:0x02d0->B:105:0x02d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x02f5 A[LOOP:4: B:107:0x02ef->B:109:0x02f5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x0312 A[LOOP:5: B:111:0x030c->B:113:0x0312, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x0326  */
    /* JADX WARN: Code duplicated, block: B:120:0x0208 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x01f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:20:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:36:0x0157  */
    /* JADX WARN: Code duplicated, block: B:38:0x015b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0161  */
    /* JADX WARN: Code duplicated, block: B:43:0x016f  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:59:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:64:0x0217  */
    /* JADX WARN: Code duplicated, block: B:66:0x0221  */
    /* JADX WARN: Code duplicated, block: B:69:0x0240  */
    /* JADX WARN: Code duplicated, block: B:74:0x024f  */
    /* JADX WARN: Code duplicated, block: B:82:0x026b A[LOOP:2: B:80:0x0265->B:82:0x026b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x0285  */
    /* JADX WARN: Code duplicated, block: B:87:0x029c  */
    /* JADX WARN: Code duplicated, block: B:89:0x029f  */
    /* JADX WARN: Code duplicated, block: B:93:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:95:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:98:0x02b5  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0145, code lost:
    
        if (r6 != r34) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01b7, code lost:
    
        if (r6 == r34) goto L45;
     */
    /* JADX WARN: Path cross not found for [B:20:0x00d7, B:34:0x0153], limit reached: 130 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x014f -> B:12:0x00aa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x01b7 -> B:46:0x01ba). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D(java.lang.String r38, j10.w r39, j10.fq r40, boolean r41, j10.pp r42, j10.ft r43, j10.q4 r44) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 824
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.q5.D(java.lang.String, j10.w, j10.fq, boolean, j10.pp, j10.ft, j10.q4):java.lang.Object");
    }

    public final Object K(String str, boolean z, boolean z8, d64.dl dlVar) {
        int i;
        Object objL = dlVar.CH;
        try {
            if (dlVar.CJ) {
                i = dlVar.CG;
                p51.j.F(objL);
            } else {
                p51.j.F(objL);
                j11.c7 c7Var = this.G;
                j11.bk bkVar = (j11.bk) c7Var;
                i = bkVar.D() ? 400 : 200;
                boolean z10 = true;
                if (!z && !z8) {
                    z10 = false;
                }
                l lVar = new l((byte) 12);
                if (!bkVar.D()) {
                    lVar = null;
                }
                g21.k kVar = bkVar.B;
                j09.b bVar = j09.b.C;
                bVar.getClass();
                fq fqVar = new fq(this.F, lVar, z10, g21.p.N(kVar, j09.b.W()), (List) null, 48);
                long jC = z10 ? i93.x.BF(((Number) this.N.invoke()).longValue()).C() : Long.MAX_VALUE;
                jv jvVar = this.C;
                g21.k kVar2 = ((j11.bk) c7Var).B;
                bVar.getClass();
                boolean zN = g21.p.N(kVar2, j09.b.T());
                dlVar.CG = i;
                dlVar.CJ = true;
                mk mkVar = (mk) jvVar;
                objL = mkVar.L(str, null, "desc", i, jC, fqVar, zN, z, new mj(mkVar, dlVar, (byte) 1));
                p59.b bVar2 = p59.b.CF;
                if (objL == bVar2) {
                    return bVar2;
                }
            }
            return new fs((d27.g) objL, i, this.H.B());
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }
}
