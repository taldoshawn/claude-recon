package f92;

import com.anthropic.claude.core.telemetry.SilentException;
import d71.j7;
import d98.nv;
import e92.kl;
import f62.jm;
import f88.kv;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k09.pc;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 extends q {
    public final jm CH;
    public final ArrayList CJ;
    public final h9.cj CK;
    public final HashSet CL;
    public final HashSet CM;
    public boolean CN;
    public boolean CP;
    public final HashSet JX;
    public String JZ;
    public final HashMap K0;
    public List K1;
    public final HashMap K2;
    public Long K3;

    public d0(cj cjVar) {
        super(cjVar);
        this.CH = cjVar.D instanceof k26.c ? cjVar.H.C7 : null;
        this.CJ = new ArrayList();
        this.CK = h9.j.BH(p52.bb.CF);
        this.CL = new HashSet();
        this.CM = new HashSet();
        this.JX = new HashSet();
        this.K0 = new HashMap();
        this.K1 = p52.b9.CF;
        this.K2 = new HashMap();
    }

    public static Object Z(p69.b bVar) {
        try {
            f75.q qVar = j4.s.C;
            j4.l lVar = (j4.l) qVar.Z();
            if (lVar != null) {
                qVar.BX(null);
            }
            try {
                Object objInvoke = bVar.invoke();
                return lVar != null ? objInvoke : objInvoke;
            } finally {
                if (lVar != null) {
                    j4.s.C.BX(lVar);
                }
            }
        } catch (Exception e) {
            g59.b1 b1Var = g59.b1.B;
            g59.b1.L(e, "hub: a read of the view tools or the widget-context settings threw", g59.z.CG, 8);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0072  */
    @Override // f92.q
    public final void B() {
        boolean z;
        kv kvVarDS;
        cj cjVar = (cj) this.CF;
        gf gfVar = (gf) this.CG;
        byte b = 0;
        if (gfVar.J().D() && !this.CP) {
            p90.b9.BF(cjVar.P, null, 0, new f52.b0((Object) cjVar.H.M, (Object) this, (byte) 26), 3);
        }
        this.CP = gfVar.J().D();
        String str = this.JZ;
        if (str != null) {
            k32.d5 d5Var = new k32.d5(str);
            String str2 = d5Var.B;
            String strF = f60.dc.F(gfVar);
            if (strF != null ? p70.q.H(str2, strF) : false) {
                d5Var = null;
            }
            String str3 = d5Var != null ? d5Var.B : null;
            if (str3 != null) {
                this.JZ = null;
                cjVar.B(new cw(this, str3, b));
            }
        }
        if (cjVar.B8.B5()) {
            z = cjVar.B8.CP.P ? false : true;
        }
        ArrayList arrayList = this.CJ;
        boolean z8 = false;
        byte b44 = 1;
        if (!arrayList.isEmpty() && (((kvVarDS = gfVar.B.DS()) != null && kvVarDS.isOpen()) || (this.CN && (!gfVar.C0() || !z)))) {
            z8 = true;
        }
        this.CN = z8;
        while (!arrayList.isEmpty() && !this.CN) {
            Object objRemove = arrayList.remove(0);
            objRemove.getClass();
            cx cxVar = (cx) objRemove;
            String str4 = cxVar.B;
            String strF2 = f60.dc.F(gfVar);
            if (strF2 == null) {
                T(str4);
            } else {
                String str5 = cxVar.C;
                this.CL.add(new k32.fm(str4));
                if (str4.length() == 0) {
                    B2("hub client tool call carries no tool_use_id, so its result has nothing to name", str5);
                } else {
                    kl klVar = cjVar.G;
                    p96.f fVar = cjVar.P;
                    b64.q qVar = (b64.q) klVar.H;
                    Long l = cxVar.H;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        long jLongValue2 = ((Number) ((nv) qVar.CF).invoke()).longValue();
                        Long l52 = this.K3;
                        if (jLongValue < Math.min(jLongValue2, l52 != null ? ((Number) ((nv) qVar.CG).invoke()).longValue() + l52.longValue() : Long.MAX_VALUE) - 300000) {
                            B2("hub client tool call stated by a replayed event older than the live window; history is not executed", str5);
                        }
                    }
                    boolean zEquals = str5.equals("widget_context_v0");
                    HashMap map = this.K0;
                    if (zEquals) {
                        map.put(new k32.fm(str4), p90.b9.BF(fVar, null, 0, new cz(this, cxVar, b), 3));
                    } else if (this.CH != null && i02.fm.B().contains(str5)) {
                        map.put(new k32.fm(str4), p90.b9.BF(fVar, null, 0, new cz(this, cxVar, b44), 3));
                    } else if (W().B.G(str5)) {
                        this.JZ = strF2;
                        cjVar.B(new n(this, cxVar, strF2, (byte) 4));
                    } else {
                        B2("hub client tool call names a tool this client cannot run", str5);
                    }
                }
            }
        }
        HashMap map2 = this.K2;
        if (map2.isEmpty() || !z) {
            return;
        }
        Collection collectionValues = map2.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((p69.b) it.next()).invoke();
        }
        map2.clear();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0085 A[PHI: r3 r4 r5 r12
      0x0085: PHI (r3v2 f77.b) = (r3v1 f77.b), (r3v4 f77.b) binds: [B:19:0x004e, B:23:0x0078] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r4v3 f62.jm) = (r4v2 f62.jm), (r4v6 f62.jm) binds: [B:19:0x004e, B:23:0x0078] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r5v3 int) = (r5v1 int), (r5v5 int) binds: [B:19:0x004e, B:23:0x0078] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r12v1 f92.cx) = (r12v0 f92.cx), (r12v3 f92.cx) binds: [B:19:0x004e, B:23:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d4  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0074, code lost:
    
        if (r6 != r9) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bb, code lost:
    
        if (r6 == r9) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B0(f92.cx r12, f16.b63 r13) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f92.d0.B0(f92.cx, f16.b63):java.lang.Object");
    }

    public final void B1(String str, pc pcVar, List list) {
        ((cj) this.CF).L(new j7(this, str, f70.bw.B(str, pcVar.B, !pcVar.C, list), !pcVar.C, pcVar.D, false));
    }

    public final void B2(String str, String str2) {
        g59.b1.M(g59.b1.B, new SilentException(str), null, g59.z.CG, p52.bk.BC(new p51.k("tool_registered", Boolean.valueOf(W().B.G(str2))), new p51.k("tool_mcp_qualified", Boolean.valueOf(p79.x.CG(str2, ':'))), new p51.k("tool_name_length", Integer.valueOf(str2.length()))), null, 50);
    }

    @Override // f92.q
    public final void Q() {
        cj cjVar = (cj) this.CF;
        p90.b9.BF(cjVar.P, null, 0, new f52.b0((Object) cjVar.H.M, (Object) this, (byte) 26), 3);
    }

    public final void T(String str) {
        cj cjVar = (cj) this.CF;
        bm bmVar = new bm();
        bmVar.H(str);
        f88.g6.H(46, 0L, bmVar.L(), cjVar);
        this.CL.remove(new k32.fm(str));
        this.CK.setValue(p52.bk.BF(V(), new k32.fm(str)));
    }

    public final Map V() {
        return (Map) this.CK.getValue();
    }

    public final f98.l W() {
        return (f98.l) ((cj) this.CF).G.M;
    }
}
