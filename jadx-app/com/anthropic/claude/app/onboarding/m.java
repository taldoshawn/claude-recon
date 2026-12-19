package com.anthropic.claude.app.onboarding;

import d51.b5;
import d51.bh;
import d51.bk;
import d51.cz;
import d51.d2;
import d51.w;
import g21.p;
import i13.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import p52.b2;
import p52.b3;
import p90.b8;
import p90.b9;
import p93.q;
import q13.c5;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements q {
    public final /* synthetic */ b CF;
    public final /* synthetic */ f CG;
    public final /* synthetic */ l08.j CH;

    public m(b bVar, f fVar, l08.j jVar) {
        this.CF = bVar;
        this.CG = fVar;
        this.CH = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00eb  */
    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        boolean z;
        if (((OnboardingPage) obj) instanceof OnboardingPage.Subscription) {
            OnboardingPage onboardingPage = (OnboardingPage) b2.CF(this.CF.B());
            if (p70.q.H(onboardingPage != null ? onboardingPage.getId() : null, "subscription")) {
                f fVar2 = this.CG;
                b8 b8Var = fVar2.CF;
                j06.j jVar = ((l51.b) this.CH.CG.getValue()).D;
                ArrayList arrayList = new ArrayList(b3.B5(jVar, 10));
                Iterator it = jVar.iterator();
                while (it.hasNext()) {
                    arrayList.add(((OnboardingPage) ((l39.b) it.next()).B).getId());
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (!p70.q.H((String) obj2, "subscription")) {
                        arrayList2.add(obj2);
                    }
                }
                Set setDZ = b2.DZ(arrayList2);
                bk bkVar = fVar2.CG;
                if (fVar2.M0 && !setDZ.isEmpty()) {
                    b9.BF(b8Var, null, 4, new d51.b9(fVar2, new w(setDZ, (byte) 0)), 1);
                }
                cz czVar = fVar2.LT;
                if (czVar != null && fVar2.LV == null && !fVar2.LP) {
                    boolean zG = bkVar.G();
                    g21.k kVar = bkVar.B;
                    if (zG) {
                        bh bhVar = bh.C;
                        bhVar.getClass();
                        d2 d2VarX = t.X((String) p.Q(kVar, bh.T(), c5.B, null));
                        bhVar.getClass();
                        g21.m mVarP = p.P(kVar, bh.T());
                        if ((mVarP != null && mVarP.D()) || d2VarX.B()) {
                            fVar2.LV = d2VarX;
                            fVar2.LZ = false;
                            if (d2VarX.B()) {
                                z = fVar2.LX ? false : true;
                            }
                            if (z) {
                                fVar2.PV(true);
                            }
                            fVar2.LW = b9.BF(b8Var, null, 0, new b5(fVar2, czVar, d2VarX, z, setDZ), 3);
                        }
                    }
                }
            }
        }
        return p51.b2.B;
    }
}
