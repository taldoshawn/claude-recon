package p92;

import dalvik.annotation.optimization.NeverInline;
import i13.cb;
import j84.cf1;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import m90.kb;
import p90.b9;
import p90.d8;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements q, d8 {
    public Object CF = m.T;
    public p90.s CG;
    public final /* synthetic */ k CH;

    public b(k kVar) {
        this.CH = kVar;
    }

    public final Object B(p58.f fVar) throws Throwable {
        Boolean bool;
        Object obj = this.CF;
        boolean z = true;
        if (obj == m.T || obj == m.P) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k.CP;
            k kVar = this.CH;
            v vVar = (v) atomicReferenceFieldUpdater.get(kVar);
            while (!kVar.B7()) {
                long andIncrement = k.CK.getAndIncrement(kVar);
                int i = m.C;
                long j = andIncrement / ((long) i);
                int i24 = (int) (andIncrement % ((long) i));
                v vVarS = vVar;
                if (vVar.CJ == j || (vVarS = kVar.S(j, vVar)) != null) {
                    Object objBP = kVar.BP(vVarS, i24, andIncrement, null);
                    cb cbVar = m.Q;
                    if (objBP == cbVar) {
                        p99.d.Q("unreachable");
                        return null;
                    }
                    cb cbVar2 = m.S;
                    if (objBP == cbVar2) {
                        if (andIncrement < kVar.B1()) {
                            vVarS.C();
                        }
                        vVar = vVarS;
                    } else {
                        if (objBP == m.R) {
                            k kVar2 = this.CH;
                            p90.s sVarB6 = b9.B6(kb.Z(fVar));
                            try {
                                this.CG = sVarB6;
                                Object objBP2 = kVar2.BP(vVarS, i24, andIncrement, this);
                                p69.g gVar = kVar2.CG;
                                if (objBP2 != cbVar) {
                                    cf1 cf1Var = null;
                                    if (objBP2 == cbVar2) {
                                        if (andIncrement < kVar2.B1()) {
                                            vVarS.C();
                                        }
                                        v vVar2 = (v) k.CP.get(kVar2);
                                        while (true) {
                                            if (kVar2.B7()) {
                                                p90.s sVar = this.CG;
                                                sVar.getClass();
                                                this.CG = null;
                                                this.CF = m.P;
                                                Throwable thW = kVar.W();
                                                if (thW != null) {
                                                    sVar.resumeWith(new p51.l(thW));
                                                    break;
                                                }
                                                sVar.resumeWith(Boolean.FALSE);
                                                break;
                                            }
                                            long andIncrement2 = k.CK.getAndIncrement(kVar2);
                                            long j30 = m.C;
                                            long j60 = andIncrement2 / j30;
                                            int i39 = (int) (andIncrement2 % j30);
                                            if (vVar2.CJ != j60) {
                                                v vVarS2 = kVar2.S(j60, vVar2);
                                                if (vVarS2 != null) {
                                                    vVar2 = vVarS2;
                                                } else {
                                                    continue;
                                                }
                                            }
                                            Object objBP3 = kVar2.BP(vVar2, i39, andIncrement2, this);
                                            if (objBP3 == m.Q) {
                                                C(vVar2, i39);
                                                break;
                                            }
                                            if (objBP3 == m.S) {
                                                if (andIncrement2 < kVar2.B1()) {
                                                    vVar2.C();
                                                }
                                            } else {
                                                if (objBP3 == m.R) {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                                vVar2.C();
                                                this.CF = objBP3;
                                                this.CG = null;
                                                bool = Boolean.TRUE;
                                                if (gVar != null) {
                                                    cf1Var = new cf1(gVar, objBP3, (byte) 28);
                                                }
                                            }
                                        }
                                    } else {
                                        vVarS.C();
                                        this.CF = objBP2;
                                        this.CG = null;
                                        bool = Boolean.TRUE;
                                        if (gVar != null) {
                                            cf1Var = new cf1(gVar, objBP2, (byte) 28);
                                        }
                                    }
                                    sVarB6.X(bool, cf1Var);
                                    break;
                                }
                                C(vVarS, i24);
                                return sVarB6.V();
                            } catch (Throwable th) {
                                sVarB6.B7();
                                throw th;
                            }
                        }
                        vVarS.C();
                        this.CF = objBP;
                    }
                }
            }
            this.CF = m.P;
            Throwable thW2 = kVar.W();
            z = false;
            if (thW2 != null) {
                int i100 = p96.x.B;
                throw thW2;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // p90.d8
    public final void C(p96.w wVar, int i) {
        p90.s sVar = this.CG;
        if (sVar != null) {
            sVar.C(wVar, i);
        }
    }

    @NeverInline
    public final Object D() throws Throwable {
        Object obj = this.CF;
        cb cbVar = m.T;
        if (obj == cbVar) {
            p99.d.Q("`hasNext()` has not been invoked");
            return null;
        }
        this.CF = cbVar;
        if (obj != m.P) {
            return obj;
        }
        Throwable thX = this.CH.X();
        int i = p96.x.B;
        throw thX;
    }
}
