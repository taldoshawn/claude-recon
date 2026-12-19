package b08;

import android.content.Context;
import android.os.Looper;
import d55.ls;
import f60.fk;
import f60.fq;
import f60.fr;
import f60.fs;
import f60.fv;
import f60.gv;
import f84.cg;
import f84.d7;
import f84.dl;
import f84.dr;
import h9.cj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import k32.d5;

/* JADX INFO: loaded from: classes5.dex */
public final class c1 {
    public final /* synthetic */ byte B;
    public Object C;
    public Object D;
    public boolean F;
    public boolean G;
    public Object H;

    public c1(Context context, Looper looper, bn bnVar, byte b) {
        this.B = b;
        switch (b) {
            case 1:
                this.H = new io.sentry.internal.debugmeta.d((Object) context.getApplicationContext());
                this.C = bnVar.B(looper, null);
                this.D = bnVar.B(Looper.getMainLooper(), null);
                break;
            default:
                this.H = new b59.bl(context.getApplicationContext());
                this.C = bnVar.B(looper, null);
                this.D = bnVar.B(Looper.getMainLooper(), null);
                break;
        }
    }

    public static void N(g04.bf bfVar) {
        fq fqVar;
        bfVar.B();
        dl dlVar = (dl) bfVar.C;
        fv fvVarCP = dlVar.B.CP();
        fq fqVar2 = fvVarCP instanceof fq ? (fq) fvVarCP : null;
        if ((fqVar2 != null ? fqVar2.JX : null) == fk.CL && !dlVar.FQ()) {
            dlVar.B3.setValue(Boolean.TRUE);
            dlVar.B.B2.setValue(new fs((fk) null, 3));
            bfVar.D(new d7(false, false));
        }
        cj cjVar = dlVar.BM;
        p83.n nVar = (p83.n) cjVar.getValue();
        p83.n nVarFM = dlVar.FM();
        ArrayList arrayList = new ArrayList();
        for (Object obj : nVarFM) {
            f84.c1 c1Var = (f84.c1) d98.fq.H(dlVar.FX(), ((d5) obj).B);
            if (p70.q.H(c1Var, f84.bz.CH) || p70.q.H(c1Var, f84.c0.CH)) {
                arrayList.add(obj);
            }
        }
        cjVar.setValue(nVar.BG(arrayList));
        p83.l lVarFX = dlVar.FX();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : lVarFX.entrySet()) {
            String str = ((d5) entry.getKey()).B;
            f84.c1 c1Var2 = (f84.c1) entry.getValue();
            f84.bw bwVar = c1Var2 instanceof f84.bw ? (f84.bw) c1Var2 : null;
            fk fkVar = null;
            if (bwVar != null && (fqVar = bwVar.B) != null) {
                fkVar = fqVar.JX;
            }
            if (fkVar == fk.CL || (p70.q.H(c1Var2, f84.bx.CH) && dlVar.FM().contains(new d5(str)))) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            dr.B(bfVar, ((d5) it.next()).B);
        }
    }

    public Map B() {
        return (Map) this.D;
    }

    public boolean C() {
        return this.F;
    }

    public f60.h D() {
        return (f60.h) this.C;
    }

    public f76.bd F() {
        return (f76.bd) this.H;
    }

    public f84.br G() {
        return (f84.br) ((cj) this.D).getValue();
    }

    public boolean H() {
        return this.G;
    }

    public boolean J() {
        int iOrdinal = P().ordinal();
        if (iOrdinal == 0) {
            this.F = true;
            return true;
        }
        if (iOrdinal != 1) {
            return false;
        }
        return this.F;
    }

    public void K(boolean z, boolean z8) {
        bq bqVar = (bq) this.C;
        if (z && z8) {
            bqVar.H(new bz(this, z, z8, (byte) 0));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        bq bqVar2 = (bq) this.D;
        bqVar2.B.postDelayed(new b05.d5(this, atomicBoolean, (byte) 6), 1000L);
        bqVar.H(new c0(this, atomicBoolean, z, z8, (byte) 0));
    }

    public void L(boolean z, boolean z8) {
        bq bqVar = (bq) this.C;
        byte b = 1;
        if (z && z8) {
            bqVar.H(new bz(this, z, z8, b));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        bq bqVar2 = (bq) this.D;
        bqVar2.B.postDelayed(new b05.d5(this, atomicBoolean, (byte) 8), 1000L);
        bqVar.H(new c0(this, atomicBoolean, z, z8, (byte) 1));
    }

    public void M(g04.bf bfVar) {
        bfVar.B();
        dl dlVar = (dl) bfVar.C;
        if (dlVar.FH() && (dlVar.B.CP() instanceof fr)) {
            com.anthropic.claude.conversation.channel.f.D7(bfVar);
        }
        N(bfVar);
    }

    public f84.h P() {
        f75.q qVar = j4.s.C;
        j4.l lVar = (j4.l) qVar.Z();
        if (lVar != null) {
            qVar.BX(null);
        }
        try {
            f84.h hVar = (f84.h) ((ls) this.C).invoke();
            if (lVar != null) {
            }
            return hVar;
        } finally {
            if (lVar != null) {
                j4.s.C.BX(lVar);
            }
        }
    }

    public void Q(boolean z) {
        switch (this.B) {
            case 0:
                if (this.G != z) {
                    this.G = z;
                    if (this.F) {
                        K(true, z);
                    }
                }
                break;
            default:
                if (this.G != z) {
                    this.G = z;
                    if (this.F) {
                        L(true, z);
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
    
        if (com.anthropic.claude.ui.components.error.b.C(com.anthropic.claude.ui.components.error.b.H(r5)) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void R(d27.d r5) {
        /*
            r4 = this;
            java.lang.Object r2 = r4.D
            i75.c1 r2 = (i75.c1) r2
            java.util.List r0 = i75.c1.MF
            g94.v r0 = r2.LC
            boolean r0 = r0.C()
            if (r0 != 0) goto L1a
            boolean r0 = r2.PB()
            if (r0 != 0) goto L1a
            boolean r0 = d27.n.C(r5)
            if (r0 != 0) goto L4c
        L1a:
            boolean r0 = r2.PB()
            if (r0 == 0) goto L4f
            boolean r0 = r2.PR()
            if (r0 != 0) goto L4f
            d27.z r0 = r2.PL()
            if (r0 != 0) goto L4f
            boolean r0 = d27.n.Q(r5)
            d27.z r3 = d27.z.CH
            if (r0 == 0) goto L37
            d27.z r0 = d27.z.CG
            goto L40
        L37:
            boolean r1 = d27.n.J(r5)
            r0 = r3
            if (r1 == 0) goto L40
            d27.z r0 = d27.z.CF
        L40:
            if (r0 != r3) goto L4c
            k42.t r0 = com.anthropic.claude.ui.components.error.b.H(r5)
            boolean r0 = com.anthropic.claude.ui.components.error.b.C(r0)
            if (r0 == 0) goto L4f
        L4c:
            r4.C = r5
            return
        L4f:
            r1 = 1
            r4.G = r1
            boolean r0 = d27.n.C(r5)
            if (r0 == 0) goto L5f
            boolean r0 = r4.F
            if (r0 == 0) goto L5d
            return
        L5d:
            r4.F = r1
        L5f:
            p92.k r0 = r2.KN
            com.anthropic.claude.ui.components.snackbar.b.B(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b08.c1.R(d27.d):void");
    }

    public void S(dl dlVar, f84.br brVar) {
        boolean zJ = J();
        boolean z = false;
        if (zJ && dlVar.FH() && (dlVar.B.CP() instanceof fr)) {
            z = true;
        }
        if (brVar == null) {
            brVar = new f84.br(0, true);
            if (!z) {
                brVar = null;
            }
        }
        f84.br brVarB38 = brVar != null ? f84.br.B38(brVar, 0, zJ, 1) : null;
        if (p70.q.H(brVarB38, G())) {
            return;
        }
        ((cj) this.D).setValue(brVarB38);
        f60.w wVar = null;
        if (brVarB38 != null) {
            int i = brVarB38.B;
            if (i >= 5) {
                wVar = f60.w.CG;
            } else if (brVarB38.C || i >= 2) {
                wVar = f60.w.CF;
            }
        }
        boolean z8 = wVar != null;
        gv gvVar = gv.CH;
        if (z8 && dlVar.B.G() == null) {
            dlVar.H(gvVar);
        }
        if (z8 || !p70.q.H(dlVar.B.G(), gvVar)) {
            return;
        }
        dlVar.H(null);
    }

    public c1(String str, i9.d dVar, i9.d dVar2, int i) {
        this.B = (byte) 2;
        boolean z = (i & 2) != 0;
        dVar = (i & 4) != 0 ? null : dVar;
        boolean z8 = (i & 8) == 0;
        this.H = str;
        this.F = z;
        this.C = dVar;
        this.G = z8;
        this.D = dVar2;
    }

    public c1(f76.bd bdVar, f60.h hVar, Map map, boolean z, int i) {
        this.B = (byte) 3;
        map = (i & 4) != 0 ? null : map;
        z = (i & 8) != 0 ? false : z;
        boolean z8 = (i & 16) == 0;
        this.H = bdVar;
        this.C = hVar;
        this.D = map;
        this.F = z;
        this.G = z8;
    }

    public c1(cg cgVar, ls lsVar) {
        this.B = (byte) 4;
        this.H = cgVar;
        this.C = lsVar;
        this.D = h9.j.BH(null);
    }

    public c1(i9.d dVar, String str, boolean z, p69.b bVar, boolean z8) {
        this.B = (byte) 7;
        this.H = dVar;
        this.C = str;
        this.F = z;
        this.D = bVar;
        this.G = z8;
    }

    public c1(List list, Set set, Set set2, boolean z, boolean z8) {
        this.B = (byte) 6;
        this.H = list;
        this.C = set;
        this.D = set2;
        this.F = z;
        this.G = z8;
    }

    public c1(i75.c1 c1Var) {
        this.B = (byte) 5;
        this.D = c1Var;
    }

    public /* synthetic */ c1() {
        this.B = (byte) 8;
    }
}
