package k67;

import com.anthropic.claude.core.telemetry.SilentException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final AtomicReference B = new AtomicReference(p52.bc_.CF);

    public static final n4.l B(String str, long j, h9.m mVar, int i, int i24) {
        if ((i24 & 2) != 0) {
            j = k3.k.B(0.0f, 0.0f, 0.0f, 0.0f, k5.d.B0);
        }
        n4.v vVarB0 = k54.g.B0(mVar);
        boolean z = true;
        if ((((i & 14) ^ 6) <= 4 || !((h9.bf) mVar).L(str)) && (i & 6) != 4) {
            z = false;
        }
        boolean z8 = true;
        if ((((i & 112) ^ 48) <= 32 || !((h9.bf) mVar).K(j)) && (i & 48) != 32) {
            z8 = false;
        }
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(vVarB0) | z8 | z;
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            br brVarF = bt.F(str);
            C(brVarF.D);
            if (brVarF.C.isEmpty()) {
                objBV = new n4.l(brVarF.B);
            } else {
                o5.n nVar = o5.n.D;
                n4.bp bpVar = new n4.bp(new n4.bh(j, 0L, (n8.b2) null, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, nVar, (k3.c0) null, 61438), j93.cg.B, 12);
                n4.h hVar = new n4.h(brVarF.B.length());
                hVar.K(brVarF.B);
                for (c1 c1Var : brVarF.C) {
                    c0 c0Var = c1Var.B;
                    if (p70.q.H(c0Var, bv.CH)) {
                        hVar.F(new n4.bh(0L, 0L, n8.b2.CP, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, (o5.n) null, (k3.c0) null, 65531), c1Var.C, c1Var.D);
                    } else if (p70.q.H(c0Var, bw.CH)) {
                        hVar.F(new n4.bh(0L, 0L, (n8.b2) null, new n8.v(1), (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, (o5.n) null, (k3.c0) null, 65527), c1Var.C, c1Var.D);
                    } else if (p70.q.H(c0Var, bz.CH)) {
                        hVar.F(new n4.bh(0L, 0L, (n8.b2) null, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, nVar, (k3.c0) null, 61439), c1Var.C, c1Var.D);
                    } else {
                        if (!(c0Var instanceof bx)) {
                            o80.k.X();
                            return null;
                        }
                        hVar.C(new n4.s(((bx) c0Var).CF, bpVar, vVarB0), c1Var.C, c1Var.D);
                    }
                }
                objBV = hVar.T();
            }
            bfVar.CQ(objBV);
        }
        return (n4.l) objBV;
    }

    public static final void C(List list) {
        Set set;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            AtomicReference atomicReference = B;
            if (!((Set) atomicReference.get()).contains(str)) {
                while (true) {
                    Object obj = atomicReference.get();
                    set = (Set) obj;
                    LinkedHashSet linkedHashSetB9 = p52.bs.B9(set, str);
                    while (true) {
                        if (atomicReference.compareAndSet(obj, linkedHashSetB9)) {
                            break;
                        } else if (atomicReference.get() != obj) {
                        }
                    }
                }
                if (!set.contains(str)) {
                    SilentException.B(new SilentException(d98.fq.B5("annotatedStringFromHtml cannot read ", str, ". The user sees that part without its styling or as written. ", p70.q.H(str, "a tag that has no end") ? "After a missing closing quote, words are lost. " : "", "The stack trace shows whose string it is.")), g59.z.CG, p52.v.T("annotatedStringFromHtml", str), 2);
                }
            }
        }
    }
}
