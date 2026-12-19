package g04;

import com.anthropic.claude.conversation.write.DeclineSignal;
import d98.nv;
import dalvik.annotation.optimization.NeverInline;
import e89.bl;
import f04.dp;
import f60.fv;
import f62.bx;
import f88.t8;
import f88.tb;
import f88.tc;
import f92.cl;
import f92.gc;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import p90.cr;
import p90.cx;

/* JADX INFO: loaded from: classes.dex */
public final class b2 {
    public final p96.f B;
    public final b64.q C;
    public final p69.g D;
    public final p69.g F;
    public final p69.g G;
    public final p69.g H;
    public final p69.j J;
    public final String K;
    public final p69.g L;
    public final p90.b4 M;
    public final h N;

    public /* synthetic */ b2(p90.b4 b4Var, p96.f fVar, b64.q qVar, fv fvVar, p69.g gVar, p69.g gVar2, p69.g gVar3, p69.g gVar4, p69.j jVar, String str, p69.g gVar5, int i) {
        this(b4Var, fVar, qVar, fvVar, gVar, gVar2, (i & 64) != 0 ? t8.CH : tb.CH, new cl((byte) 2), new f4.b5((byte) 12), new bx((byte) 17), gVar3, gVar4, jVar, str, gVar5);
    }

    public final Object B(p69.g gVar, p58.f fVar) {
        Object objBX = p90.b9.BX(cr.CG, new gc(this, gVar, (byte) 7), fVar);
        return objBX == p59.b.CF ? objBX : p51.b2.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NeverInline
    public final cx C(p69.g gVar) {
        return p90.b9.BF(this.B, this.M, 0, new b1(this, gVar, null, 0 == true ? 1 : 0), 2);
    }

    public final void D(Throwable th) {
        String strB4 = i3.b.B4(th);
        String str = this.K;
        dp.C8(p52.v.T("store_launched_fault", str, strB4), g59.z.CH, e8.l.X(str, ": work launched on its write lane threw; recovered by the store: ", strB4), th, false, null, null, 232);
        this.L.invoke(th);
    }

    public final bd F(p69.g gVar, p69.g gVar2) {
        j4.f fVarB9;
        bd bdVar;
        ArrayList arrayList = new ArrayList();
        h hVar = this.N;
        b64.q qVar = this.C;
        long jLongValue = ((Number) ((nv) qVar.CF).invoke()).longValue();
        f75.q qVar2 = (f75.q) qVar.CH;
        bf bfVar = new bf(hVar, arrayList, new b3(jLongValue, qVar2.R(), ((Number) ((nv) qVar.CG).invoke()).longValue(), qVar2.BF()));
        j4.l lVarK = j4.s.K();
        j4.f fVar = lVarK instanceof j4.f ? (j4.f) lVarK : null;
        p58.f fVar2 = null;
        if (fVar == null || (fVarB9 = fVar.B9(null, null)) == null) {
            p99.d.Q("Cannot create a mutable snapshot of a read-only snapshot");
            return null;
        }
        try {
            j4.l lVarN = fVarB9.N();
            try {
                try {
                    this.F.invoke(bfVar);
                    gVar.invoke(bfVar);
                    if (bfVar.H == null) {
                        this.G.invoke(bfVar);
                    }
                    bdVar = bfVar.H;
                } catch (DeclineSignal e) {
                    bdVar = e.CF;
                }
                j4.l.W(lVarN);
                if (bdVar == null) {
                    fVarB9.B3().F();
                }
                bfVar.G = true;
                fVarB9.D();
                if (bdVar != null) {
                    f60.b1.C(this.N, "transaction declined", b.BF("reason", bdVar));
                    this.D.invoke(p52.v.S(bdVar));
                    return bdVar;
                }
                int size = arrayList.size();
                Throwable th = null;
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    b6 b6Var = (b6) obj;
                    if (b6Var instanceof b5) {
                        try {
                            this.H.invoke(b6Var);
                        } catch (CancellationException e14) {
                            throw e14;
                        } catch (Throwable th2) {
                            if (th == null) {
                                th = th2;
                            } else {
                                l58.b.C(th, th2);
                            }
                        }
                    }
                }
                if (th != null) {
                    gVar2.invoke(th);
                }
                int size2 = arrayList.size();
                int i24 = 0;
                while (i24 < size2) {
                    Object obj2 = arrayList.get(i24);
                    i24++;
                    b6 b6Var2 = (b6) obj2;
                    if (!(b6Var2 instanceof b5)) {
                        if (!(b6Var2 instanceof b4)) {
                            p99.d.L(e8.l.W("an effect is Sequenced or Concurrent: ", p70.b8.B(b6Var2.getClass()).D()));
                            break;
                        }
                        p90.b9.BF(this.B, null, 0, new bl(this, (b4) b6Var2, fVar2, (byte) 23), 3);
                    }
                }
                return null;
            } catch (Throwable th3) {
                j4.l.W(lVarN);
                throw th3;
            }
        } catch (Throwable th4) {
            bfVar.G = true;
            fVarB9.D();
            throw th4;
        }
    }

    public final Object G(p69.g gVar, p58.f fVar) {
        return p90.b9.BX(this.M, new b1(this, gVar, null, (byte) 1), fVar);
    }

    public final Object H(p69.g gVar, c62.b2 b2Var) {
        p70.b7 b7Var;
        Object objG = b2Var.CG;
        p51.j.F(objG);
        if (b2Var.CH) {
            b7Var = (p70.b7) b2Var.CJ;
        } else {
            b7Var = new p70.b7();
            f73.j jVar = new f73.j((Object) b7Var, (Object) gVar, (byte) 2);
            b2Var.CJ = b7Var;
            b2Var.CH = true;
            objG = G(jVar, b2Var);
            p59.b bVar = p59.b.CF;
            if (objG == bVar) {
                return bVar;
            }
        }
        if (((bd) objG) == null) {
            return b7Var.CF;
        }
        return null;
    }

    public final Object J(p69.g gVar, p58.f fVar) {
        return H(gVar, new c62.b2(this, fVar, (byte) 15));
    }

    public b2(p90.b4 b4Var, p96.f fVar, b64.q qVar, fv fvVar, p69.g gVar, p69.g gVar2, tc tcVar, p69.g gVar3, p69.b bVar, p69.g gVar4, p69.g gVar5, p69.g gVar6, p69.j jVar, String str, p69.g gVar7) {
        this.B = fVar;
        this.C = qVar;
        this.D = gVar;
        this.F = gVar4;
        this.G = gVar5;
        this.H = gVar6;
        this.J = jVar;
        this.K = str;
        this.L = gVar7;
        f fVar2 = new f(fvVar, tcVar, gVar3, bVar);
        this.M = b4Var.FJ(1, null);
        this.N = (h) gVar2.invoke(fVar2);
    }
}
