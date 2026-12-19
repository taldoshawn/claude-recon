package com.anthropic.claude.madewidget.artifactsync;

import c70.nk;
import com.anthropic.claude.madewidget.contract.HostError;
import com.anthropic.claude.madewidget.contract.ScriptFailure;
import d2.fn;
import d54.bp4;
import d54.ss;
import d64.dl;
import e48.g;
import e67.bz;
import e8.l;
import f53.n;
import h75.bt;
import h75.hb;
import h77.bp;
import h82.bs;
import h83.b1;
import h83.b3;
import h83.b4;
import h83.b5;
import h83.b8;
import h83.f;
import h84.m;
import h88.bj;
import h88.bk;
import h88.c2;
import h88.c5;
import h88.c6;
import h88.c7;
import h88.cr;
import h88.ct;
import h88.d2;
import h88.d8;
import h88.dp;
import h88.dq;
import h91.dm;
import h91.f3;
import h92.z;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p51.j;
import p51.k;
import p52.b2;
import p52.b9;
import p52.bb;
import p52.bc_;
import p52.s;
import p52.t;
import p53.c;
import p53.d;
import p70.q;
import p79.v;
import p79.x;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static final Set V = t.D9(new String[]{"size", "aspectRatio", "matchParentSize"});
    public static final v W = new v("((?:Type|Reference|Range|Syntax)?Error: )?([\\s\\S]*?)( \\(line [\\d]+\\))?");
    public static final v X = new v("[\\w.$-]{1,40}");
    public static final v Z = new v("\\(reading '(.+)'\\)");
    public final dp B;
    public final String C;
    public final cr D;
    public final d2 F;
    public final bj G;
    public final bp H;
    public final Set J;
    public long N;
    public String T;
    public final LinkedHashMap K = new LinkedHashMap();
    public final LinkedHashMap L = new LinkedHashMap();
    public final LinkedHashSet M = new LinkedHashSet();
    public final s P = new s();
    public final LinkedHashSet Q = new LinkedHashSet();
    public final LinkedHashMap R = new LinkedHashMap();
    public final LinkedHashSet S = new LinkedHashSet();

    public b(dp dpVar, String str, cr crVar, d2 d2Var, bj bjVar, bp bpVar) {
        this.B = dpVar;
        this.C = str;
        this.D = crVar;
        this.F = d2Var;
        this.G = bjVar;
        this.H = bpVar;
        this.J = b2.DZ(((z) dpVar).S().B);
    }

    public static Object C(b bVar, c7 c7Var, String str, bp4 bp4Var) throws ScriptFailure {
        int i;
        Object objBH = bp4Var.CH;
        p59.b bVar2 = p59.b.CF;
        if (bp4Var.CJ) {
            i = bp4Var.CG;
            c7Var = (c7) bp4Var.CL;
            bVar = (b) bp4Var.CK;
            try {
                j.F(objBH);
                return new b5((String) objBH, false);
            } catch (ScriptFailure e) {
                e = e;
                if (!(e instanceof ScriptFailure.TimedOut) || (e instanceof ScriptFailure.NoEngine)) {
                    throw e;
                }
                if (q.H(c7Var, c6.INSTANCE)) {
                    bVar.T = e.CF;
                }
                com.anthropic.claude.madewidget.contract.b bVar3 = ((z) bVar.B).CN;
                return new b5(null, bVar3.Q + (bVar3.K + bVar3.J) > i);
            }
        }
        j.F(objBH);
        if (q.H(c7Var, c6.INSTANCE)) {
            bVar.T = null;
        }
        com.anthropic.claude.madewidget.contract.b bVar4 = ((z) bVar.B).CN;
        i = bVar4.Q + bVar4.K + bVar4.J;
        try {
            dp dpVar = bVar.B;
            c2 c2VarD = bVar.D(dq.Wide);
            bp4Var.CK = bVar;
            bp4Var.CL = c7Var;
            bp4Var.CG = i;
            bp4Var.CJ = true;
            try {
                z zVar = (z) dpVar;
                zVar.getClass();
                objBH = zVar.BH(c7Var, str, c2VarD, new f3(zVar, bp4Var, (byte) 3));
                if (objBH == bVar2) {
                    return bVar2;
                }
                return new b5((String) objBH, false);
            } catch (ScriptFailure e14) {
                e = e14;
                if (e instanceof ScriptFailure.TimedOut) {
                }
                throw e;
            }
        } catch (ScriptFailure e97) {
            e = e97;
        }
    }

    public static final String X(b3 b3Var) {
        return ss.N(b3Var.B, " ", b3Var.F);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0062  */
    /* JADX WARN: Code duplicated, block: B:17:0x0065  */
    /* JADX WARN: Code duplicated, block: B:19:0x0071  */
    /* JADX WARN: Code duplicated, block: B:21:0x0085 A[PHI: r3 r11
      0x0085: PHI (r3v5 java.lang.Object) = (r3v4 java.lang.Object), (r3v0 java.lang.Object) binds: [B:20:0x0083, B:9:0x0044] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r11v4 java.lang.String) = (r11v1 java.lang.String), (r11v6 java.lang.String) binds: [B:20:0x0083, B:9:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x008c  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a2 A[PHI: r3 r4 r11
      0x00a2: PHI (r3v8 java.lang.Object) = (r3v7 java.lang.Object), (r3v0 java.lang.Object) binds: [B:24:0x00a0, B:8:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x00a2: PHI (r4v2 h83.b5) = (r4v1 h83.b5), (r4v4 h83.b5) binds: [B:24:0x00a0, B:8:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x00a2: PHI (r11v7 java.lang.String) = (r11v4 java.lang.String), (r11v9 java.lang.String) binds: [B:24:0x00a0, B:8:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e6 A[PHI: r4 r11
      0x00e6: PHI (r4v5 h83.b5) = (r4v1 h83.b5), (r4v2 h83.b5), (r4v6 h83.b5) binds: [B:22:0x008a, B:26:0x00a6, B:37:0x00e3] A[DONT_GENERATE, DONT_INLINE]
      0x00e6: PHI (r11v10 java.lang.String) = (r11v4 java.lang.String), (r11v7 java.lang.String), (r11v13 java.lang.String) binds: [B:22:0x008a, B:26:0x00a6, B:37:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:55:0x0119 A[PHI: r3 r11
      0x0119: PHI (r3v16 h83.b4) = (r3v3 h83.b4), (r3v18 h83.b4) binds: [B:18:0x006f, B:49:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0119: PHI (r11v16 java.lang.String) = (r11v1 java.lang.String), (r11v17 java.lang.String) binds: [B:18:0x006f, B:49:0x010a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x0136  */
    /* JADX WARN: Code duplicated, block: B:60:0x0142  */
    /* JADX WARN: Code duplicated, block: B:62:0x0158 A[PHI: r3 r4 r11
      0x0158: PHI (r3v19 java.lang.Object) = (r3v0 java.lang.Object), (r3v23 java.lang.Object) binds: [B:5:0x001b, B:61:0x0156] A[DONT_GENERATE, DONT_INLINE]
      0x0158: PHI (r4v10 java.util.Iterator) = (r4v9 java.util.Iterator), (r4v11 java.util.Iterator) binds: [B:5:0x001b, B:61:0x0156] A[DONT_GENERATE, DONT_INLINE]
      0x0158: PHI (r11v22 java.lang.String) = (r11v21 java.lang.String), (r11v23 java.lang.String) binds: [B:5:0x001b, B:61:0x0156] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x015e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0164  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c2, code lost:
    
        if (r3 != r5) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0106, code lost:
    
        if (r3 != r5) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0177, code lost:
    
        if (r3 == r5) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x017a, code lost:
    
        if (r3 == null) goto L72;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0177 -> B:71:0x017a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(java.lang.String r11, d98.f7 r12) {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.madewidget.artifactsync.b.B(java.lang.String, d98.f7):java.lang.Object");
    }

    public final c2 D(dq dqVar) {
        dq dqVar2;
        double d = dqVar.CG;
        double d42 = dqVar.CH;
        if (d42 < 280.0d) {
            dqVar2 = d < 250.0d ? dq.Small : dq.Wide;
        } else {
            dqVar2 = d < 250.0d ? dq.Tall : dq.Large;
        }
        return new c2(new ct(d, d42, dqVar2, 1.0d), ((Number) this.H.invoke()).longValue(), true, this.T, false);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Code duplicated, block: B:16:0x0069 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0081 A[Catch: ScriptFailure -> 0x001b, LOOP:0: B:18:0x007b->B:20:0x0081, LOOP_END, TRY_LEAVE, TryCatch #0 {ScriptFailure -> 0x001b, blocks: (B:5:0x0017, B:17:0x006a, B:18:0x007b, B:20:0x0081, B:13:0x0039), top: B:41:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0093  */
    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    /* JADX WARN: Code duplicated, block: B:28:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0098 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0067 -> B:17:0x006a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:12:0x0033
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object F(java.lang.String r13, d38.d9 r14) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.madewidget.artifactsync.b.F(java.lang.String, d38.d9):java.lang.Object");
    }

    public final void G(b4 b4Var, String str) {
        List listDD = b2.DD(b4Var.B.values(), new g((byte) 29));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listDD) {
            if (this.Q.add(((b3) obj).B)) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            this.P.addLast(new h83.b2((b3) obj2, str, b4Var));
        }
    }

    public final boolean H() {
        if (this.D.B != null) {
            return true;
        }
        com.anthropic.claude.madewidget.contract.b bVar = ((z) this.B).CN;
        if (this.D.C.isEmpty()) {
            return false;
        }
        return bVar.L || bVar.K + bVar.J > 0 || !bVar.B.isEmpty();
    }

    public final int J() {
        return ((z) this.B).CN.J;
    }

    public final void K(ArrayList arrayList, dq dqVar, String str, b4 b4Var) {
        String strC;
        String strV = j7.b.V("render(", dqVar.CF, ")", str);
        boolean zIsEmpty = arrayList.isEmpty();
        cr crVar = this.D;
        LinkedHashMap linkedHashMap = this.K;
        if (!zIsEmpty) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                d8 d8Var = (d8) obj;
                if (!crVar.B51() && d8Var.B38(new f(this, (byte) 3))) {
                    linkedHashMap.put(strV.concat(": a widget with a connector or data.json can link only to hosts in `hosts`"), nk.LINK);
                    break;
                }
            }
        }
        int size2 = arrayList.size();
        int i24 = 0;
        int i39 = 0;
        while (true) {
            int i100 = i24;
            if (i100 >= size2) {
                return;
            }
            Object obj2 = arrayList.get(i100);
            i24 = i100 + 1;
            int i101 = i39 + 1;
            if (i39 < 0) {
                p52.v.B3();
                throw null;
            }
            d8 d8Var2 = (d8) obj2;
            hb hbVar = new hb(1, this, null, "", "f4d5e5615a17", 0, (byte) 11);
            byte b = 1;
            hb hbVar2 = new hb(b, this, null, "", "c85cb9586d6e", 0, (byte) 12);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            f39.b3 b3Var = new f39.b3((Object) linkedHashSet, (Object) hbVar2, (Object) hbVar, (Object) this.J, (Object) new p70.b5(), (byte) 23);
            Set set = d8.JX;
            b9 b9Var = b9.CF;
            d8Var2.B49(b9Var, b3Var);
            int iB42 = d8Var2.B42();
            nk nkVar = nk.LIMIT;
            if (iB42 > 400) {
                linkedHashSet.add(new k(l.P(d8Var2.B42(), "tree has ", " nodes, the cap is 400"), nkVar));
            }
            if (d8Var2.getCount() - d8Var2.B42() > 1600) {
                linkedHashSet.add(new k(l.P(d8Var2.getCount() - d8Var2.B42(), "the items of the list have ", " nodes, the cap is 1600"), nkVar));
            }
            for (k kVar : b2.DD(linkedHashSet, new b8(b))) {
                String str2 = (String) kVar.CF;
                linkedHashMap.put(strV + ": " + str2, (nk) kVar.CG);
            }
            h88.q qVar = crVar.B;
            nk nkVar2 = nk.ACCESS;
            if (qVar != null && !d8Var2.B47().isEmpty()) {
                linkedHashMap.put(strV.concat(": a widget with a connector has no Image. Use Icon or initials"), nkVar2);
            }
            d dVarB47 = d8Var2.B47();
            ArrayList arrayList2 = new ArrayList();
            ListIterator listIterator = dVarB47.listIterator(0);
            while (true) {
                c cVar = (c) listIterator;
                if (!cVar.hasNext()) {
                    break;
                }
                Object next = cVar.next();
                String str3 = (String) next;
                dm dmVar = dm.B;
                try {
                    strC = dm.C(str3, crVar.B45());
                } catch (HostError.Refused unused) {
                    strC = null;
                }
                if (strC != null) {
                    arrayList2.add(next);
                }
            }
            List<String> listDJ = b2.DJ(arrayList2, 8);
            if (!listDJ.isEmpty()) {
                for (String str4 : listDJ) {
                    if (crVar.B56(str4) && (!H() || x.CF(this.C, str4, false))) {
                        linkedHashMap.put("Image: with claude.ask or data.json, each load() and each action sends at most 24 requests. A GET has at most 400 bytes of address and headers, and an Image() address at most 400 bytes. Send fewer, shorten the address or the headers, or skip that picture", nkVar2);
                        break;
                    }
                }
            }
            d8Var2.B49(b9Var, new n((Object) this, strV, (Object) b4Var, (Object) dqVar, i39, (byte) 29));
            i39 = i101;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    public final Object L(dl dlVar) throws ScriptFailure, CheckRun$ScriptIsClosed {
        int iJ;
        Object objBH = dlVar.CH;
        if (!dlVar.CJ) {
            j.F(objBH);
            dp dpVar = this.B;
            if (((z) dpVar).S().C) {
                iJ = J();
                try {
                    c6 c6Var = c6.INSTANCE;
                    c2 c2VarD = D(dq.Wide);
                    dlVar.CG = iJ;
                    dlVar.CJ = true;
                    try {
                        z zVar = (z) dpVar;
                        zVar.getClass();
                        objBH = zVar.BH(c6Var, null, c2VarD, new f3(zVar, dlVar, (byte) 3));
                        p59.b bVar = p59.b.CF;
                        if (objBH == bVar) {
                            return bVar;
                        }
                    } catch (ScriptFailure e) {
                        e = e;
                        Q(nk.LOAD, "load()", e, J() == iJ);
                        if (J() > iJ) {
                            this.T = e.CF;
                        }
                        return null;
                    }
                } catch (ScriptFailure e14) {
                    e = e14;
                }
            }
            return null;
        }
        iJ = dlVar.CG;
        try {
            j.F(objBH);
        } catch (ScriptFailure e97) {
            e = e97;
            Q(nk.LOAD, "load()", e, J() == iJ);
            if (J() > iJ) {
                this.T = e.CF;
            }
            return null;
        }
        return (String) objBH;
    }

    public final void M(d8 d8Var, dq dqVar, String str) throws ScriptFailure.NoEngine {
        List<bk> listS;
        String str2;
        Object obj;
        if (d8Var.getCount() > 2000 || this.N > 20000) {
            return;
        }
        if (!this.M.add(new k(dqVar, Integer.valueOf(d8Var.hashCode()))) || d8Var.B38(new bt((byte) 27))) {
            return;
        }
        bp bpVar = this.H;
        long jLongValue = ((Number) bpVar.invoke()).longValue();
        double d = dqVar.CG;
        double d42 = dqVar.CH;
        ct ctVar = new ct(d, d42, d42 < 280.0d ? d < 250.0d ? dq.Small : dq.Wide : d < 250.0d ? dq.Tall : dq.Large, 1.0d);
        bs bsVar = (bs) this.G;
        float fG = bsVar.D.G();
        long jD = bsVar.F.D();
        m mVarB38 = m.B38(bsVar.F(), 47);
        bb bbVar = bb.CF;
        h84.l lVar = new h84.l(ctVar, d8Var, null, bbVar, bc_.CF, fG, jD, mVarB38, h84.g.CF, bbVar, false);
        try {
            List listT = p52.v.T("made_widget", "layout");
            List listS2 = p52.v.S(new bk("the app cannot lay this out. Use simpler views", null));
            try {
                listS = (ArrayList) ((h86.f) bsVar.C).B(lVar, new bz((byte) 1)).B.K;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e14) {
                f04.dp.C8(listT, g59.z.CG, "Laying out a made widget failed (" + i3.b.B4(e14) + ")", e14, false, bbVar, null, 168);
                listS = listS2;
            }
        } catch (OutOfMemoryError unused) {
            throw new ScriptFailure.NoEngine("no memory for the layout", false, 6);
        } catch (StackOverflowError unused2) {
            listS = p52.v.S(new bk("the parts and their modifiers are nested too deep", null));
        }
        for (bk bkVar : listS) {
            String strSubstring = bkVar.C;
            String str3 = bkVar.B;
            String strN = null;
            int iF = 0;
            if (strSubstring != null) {
                cr crVar = this.D;
                if (crVar.B52() || crVar.D) {
                    ArrayList arrayList = new ArrayList(3);
                    while (true) {
                        str2 = this.C;
                        if (iF >= 3) {
                            break;
                        }
                        char cCharAt = "'\"`".charAt(iF);
                        iF = z7.d.F(arrayList, x.CX(str2, cCharAt + strSubstring + cCharAt, 0, true, 2), iF, 1);
                    }
                    int size = arrayList.size();
                    int i = 0;
                    do {
                        obj = null;
                        if (i >= size) {
                            break;
                        }
                        obj = arrayList.get(i);
                        i++;
                    } while (((Number) obj).intValue() < 0);
                    Integer num = (Integer) obj;
                    if (num != null) {
                        int iIntValue = num.intValue() + 1;
                        strSubstring = str2.substring(iIntValue, strSubstring.length() + iIntValue);
                    } else {
                        strSubstring = null;
                    }
                }
                if (strSubstring != null) {
                    strN = ss.N("'", x.F8(strSubstring, 40), "' ");
                }
            }
            k kVar = new k(dqVar, str3);
            LinkedHashMap linkedHashMap = this.L;
            if (linkedHashMap.get(kVar) == null) {
                String str4 = dqVar.CF;
                if (strN == null) {
                    strN = "";
                }
                StringBuilder sbP = fn.P("cut(", str4, ")", str, ": ");
                sbP.append(strN);
                sbP.append(str3);
                linkedHashMap.put(kVar, sbP.toString());
            }
        }
        this.N += ((Number) bpVar.invoke()).longValue() - jLongValue;
    }

    public final String N(b3 b3Var) {
        return j7.b.V(P(b3Var.B), "(", x.F8(H() ? b3Var.F : b3Var.D, 40), ")");
    }

    public final String P(String str) {
        return ((!H() || x.CF(this.C, str, false)) && X.H(str)) ? str : "(a text that is left out)";
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000d  */
    public final void Q(nk nkVar, String str, ScriptFailure scriptFailure, boolean z) throws ScriptFailure, CheckRun$ScriptIsClosed {
        boolean z8;
        if (scriptFailure instanceof ScriptFailure.NoEngine) {
            throw scriptFailure;
        }
        boolean z10 = scriptFailure instanceof ScriptFailure.TimedOut;
        if (!z10) {
            z8 = scriptFailure instanceof ScriptFailure.OutOfMemory;
        }
        if (z || (scriptFailure instanceof ScriptFailure.OutOfMemory)) {
            String strX = l.X(str, ": ", b1.B(scriptFailure, this.C, H()));
            if (z10) {
                nkVar = nk.TIMEOUT;
            }
            this.K.put(strX, nkVar);
        }
        if (z8) {
            if (!z && !(scriptFailure instanceof ScriptFailure.OutOfMemory)) {
                throw new ScriptFailure.NoEngine("the network did not answer", false, 6);
            }
            throw new CheckRun$ScriptIsClosed();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Code duplicated, block: B:16:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0082 A[Catch: ScriptFailure -> 0x008e, LOOP:0: B:18:0x007c->B:20:0x0082, LOOP_END, TRY_LEAVE, TryCatch #1 {ScriptFailure -> 0x008e, blocks: (B:17:0x006b, B:18:0x007c, B:20:0x0082, B:24:0x0090, B:13:0x0039, B:26:0x009b), top: B:32:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:26:0x009b A[Catch: ScriptFailure -> 0x008e, TRY_LEAVE, TryCatch #1 {ScriptFailure -> 0x008e, blocks: (B:17:0x006b, B:18:0x007c, B:20:0x0082, B:24:0x0090, B:13:0x0039, B:26:0x009b), top: B:32:0x006b }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0099 -> B:10:0x002d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009b -> B:10:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:12:0x0033
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object R(java.lang.String r12, java.lang.String r13, java.util.List r14, d47.w r15) throws com.anthropic.claude.madewidget.contract.ScriptFailure, com.anthropic.claude.madewidget.artifactsync.CheckRun$ScriptIsClosed {
        /*
            r11 = this;
            java.lang.Object r3 = r15.CG
            boolean r0 = r15.CH
            r10 = 1
            if (r0 == 0) goto L21
            java.lang.Object r7 = r15.CN
            h88.dq r7 = (h88.dq) r7
            java.lang.Object r14 = r15.CM
            java.util.Iterator r14 = (java.util.Iterator) r14
            java.lang.Object r6 = r15.CL
            h83.b4 r6 = (h83.b4) r6
            java.lang.Object r13 = r15.CK
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r12 = r15.CJ
            java.lang.String r12 = (java.lang.String) r12
            p51.j.F(r3)     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L1f
            goto L6b
        L1f:
            r3 = move-exception
            goto L9f
        L21:
            p51.j.F(r3)
            h83.b4 r6 = new h83.b4
            r6.<init>()
            java.util.Iterator r14 = r14.iterator()
        L2d:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto Lb0
            java.lang.Object r7 = r14.next()
            h88.dq r7 = (h88.dq) r7
            h88.dp r1 = r11.B     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            h88.c2 r4 = r11.D(r7)     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            r15.CJ = r12     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            r15.CK = r13     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            r15.CL = r6     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            r15.CM = r14     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            r15.CN = r7     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            r15.CH = r10     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            h92.z r1 = (h92.z) r1     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            r1.getClass()     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            long r8 = h88.bl.C     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            h92.x r0 = new h92.x     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            h92.b3 r2 = r1.K4     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            r3 = r12
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            d62.w r2 = new d62.w     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            r3 = 12
            r2.<init>(r1, r15, r3)     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            java.lang.Object r3 = r1.B5(r8, r0, r2)     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            p59.b r0 = p59.b.CF
            if (r3 != r0) goto L6b
            return r0
        L6b:
            java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            r0 = 10
            int r0 = p52.b3.B5(r3, r0)     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            r4.<init>(r0)     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            java.util.Iterator r3 = r3.iterator()     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
        L7c:
            boolean r0 = r3.hasNext()     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            if (r0 == 0) goto L90
            java.lang.Object r0 = r3.next()     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            h88.cm r0 = (h88.cm) r0     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            h88.d8 r0 = r0.C     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            r4.add(r0)     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            goto L7c
        L8e:
            r3 = move-exception
            goto L9f
        L90:
            r11.K(r4, r7, r13, r6)     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            java.lang.Object r0 = p52.b2.C3(r4)     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            h88.d8 r0 = (h88.d8) r0     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            if (r0 == 0) goto L2d
            r11.M(r0, r7, r13)     // Catch: com.anthropic.claude.madewidget.contract.ScriptFailure -> L8e
            goto L2d
        L9f:
            java.lang.String r0 = r7.CF
            java.lang.String r1 = "render("
            java.lang.String r2 = ")"
            java.lang.String r0 = j7.b.V(r1, r0, r2, r13)
            c70.nk r1 = c70.nk.RENDER
            r11.Q(r1, r0, r3, r10)
            goto L2d
        Lb0:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.madewidget.artifactsync.b.R(java.lang.String, java.lang.String, java.util.List, d47.w):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0045  */
    /* JADX WARN: Code duplicated, block: B:22:0x0099  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:9:0x003d A[PHI: r6
      0x003d: PHI (r6v3 java.util.Set) = (r6v0 java.util.Set), (r6v1 java.util.Set), (r6v2 java.util.Set), (r6v2 java.util.Set), (r6v4 java.util.Set) binds: [B:8:0x0038, B:21:0x0097, B:15:0x0059, B:17:0x0067, B:30:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d7, code lost:
    
        if (r3 == r9) goto L28;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0059 -> B:9:0x003d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0067 -> B:9:0x003d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0097 -> B:9:0x003d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00d7 -> B:29:0x00da). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object S(e32.mx r13) throws com.anthropic.claude.madewidget.contract.ScriptFailure, com.anthropic.claude.madewidget.artifactsync.CheckRun$ScriptIsClosed {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.madewidget.artifactsync.b.S(e32.mx):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0075 A[Catch: CheckRun$ScriptIsClosed -> 0x0089, PHI: r4 r5
      0x0075: PHI (r4v7 java.lang.String) = (r4v6 java.lang.String), (r4v11 java.lang.String) binds: [B:21:0x0073, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r5v4 h83.b4) = (r5v3 h83.b4), (r5v6 h83.b4) binds: [B:21:0x0073, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {CheckRun$ScriptIsClosed -> 0x0089, blocks: (B:8:0x001f, B:9:0x0023, B:22:0x0075, B:12:0x002b, B:20:0x005d, B:13:0x002f, B:18:0x0045, B:16:0x0036), top: B:88:0x000f }] */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0086, code lost:
    
        if (W(r4, r5, new h83.b6(r12, r13)) == r6) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object T(h34.jl r13) {
        /*
            Method dump skipped, instruction units count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.madewidget.artifactsync.b.T(h34.jl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0049  */
    public final Object V(b3 b3Var, String str, dq dqVar, String str2, bp4 bp4Var) throws ScriptFailure, CheckRun$ScriptIsClosed {
        int iJ;
        Object objBH = bp4Var.CH;
        if (bp4Var.CJ) {
            iJ = bp4Var.CG;
            str2 = (String) bp4Var.CK;
            try {
                j.F(objBH);
            } catch (ScriptFailure e) {
                e = e;
                Q(nk.ACTION, str2, e, J() == iJ);
                return null;
            }
        } else {
            j.F(objBH);
            iJ = J();
            try {
                dp dpVar = this.B;
                c5 c5Var = b3Var.C;
                c2 c2VarD = D(dqVar);
                bp4Var.CK = str2;
                bp4Var.CG = iJ;
                bp4Var.CJ = true;
                try {
                    z zVar = (z) dpVar;
                    zVar.getClass();
                    objBH = zVar.BH(c5Var, str, c2VarD, new f3(zVar, bp4Var, (byte) 3));
                    p59.b bVar = p59.b.CF;
                    if (objBH == bVar) {
                        return bVar;
                    }
                } catch (ScriptFailure e14) {
                    e = e14;
                    Q(nk.ACTION, str2, e, J() == iJ);
                    return null;
                }
            } catch (ScriptFailure e97) {
                e = e97;
            }
        }
        return (String) objBH;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x008a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0096  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:33:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:40:0x0111  */
    /* JADX WARN: Code duplicated, block: B:42:0x0121  */
    /* JADX WARN: Code duplicated, block: B:44:0x0137  */
    /* JADX WARN: Code duplicated, block: B:49:0x01bc A[PHI: r3 r6 r7 r9 r10 r11 r12 r14 r16 r17 r18 r22 r23
      0x01bc: PHI (r3v1 java.lang.Object) = (r3v9 java.lang.Object), (r3v0 java.lang.Object) binds: [B:48:0x01ba, B:7:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x01bc: PHI (r6v0 int) = (r6v1 int), (r6v2 int) binds: [B:48:0x01ba, B:7:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x01bc: PHI (r7v0 h83.b3) = (r7v2 h83.b3), (r7v4 h83.b3) binds: [B:48:0x01ba, B:7:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x01bc: PHI (r9v2 h88.dq) = (r9v3 h88.dq), (r9v6 h88.dq) binds: [B:48:0x01ba, B:7:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x01bc: PHI (r10v1 java.util.Map) = (r10v2 java.util.Map), (r10v6 java.util.Map) binds: [B:48:0x01ba, B:7:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x01bc: PHI (r11v1 int) = (r11v2 int), (r11v6 int) binds: [B:48:0x01ba, B:7:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x01bc: PHI (r12v3 long) = (r12v6 long), (r12v9 long) binds: [B:48:0x01ba, B:7:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x01bc: PHI (r14v3 java.util.Iterator) = (r14v4 java.util.Iterator), (r14v7 java.util.Iterator) binds: [B:48:0x01ba, B:7:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x01bc: PHI (r16v1 java.util.Set) = (r16v2 java.util.Set), (r16v6 java.util.Set) binds: [B:48:0x01ba, B:7:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x01bc: PHI (r17v2 java.lang.String) = (r17v3 java.lang.String), (r17v6 java.lang.String) binds: [B:48:0x01ba, B:7:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x01bc: PHI (r18v1 h83.b4) = (r18v2 h83.b4), (r18v6 h83.b4) binds: [B:48:0x01ba, B:7:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x01bc: PHI (r22v3 java.lang.String) = (r22v4 java.lang.String), (r22v7 java.lang.String) binds: [B:48:0x01ba, B:7:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x01bc: PHI (r23v3 h83.b4) = (r23v4 h83.b4), (r23v7 h83.b4) binds: [B:48:0x01ba, B:7:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:54:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x011f A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0077 -> B:14:0x0086). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x01cd -> B:59:0x022b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0222 -> B:58:0x0225). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object W(java.lang.String r22, h83.b4 r23, h83.b6 r24) {
        /*
            Method dump skipped, instruction units count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.madewidget.artifactsync.b.W(java.lang.String, h83.b4, h83.b6):java.lang.Object");
    }
}
