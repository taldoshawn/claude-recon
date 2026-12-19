package com.anthropic.claude.project.navigation;

import com.anthropic.claude.project.knowledge.t;
import g51.r;
import h9.bf;
import i75.c9;
import i79.cl;
import i86.p;
import j6.w;
import k58.b0;
import k58.bb;
import k58.c6;
import k58.dm;
import p51.b2;
import p69.g;
import p69.m;
import p70.b8;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements m {
    @Override // p69.m
    public final Object X5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        bb bbVar = (bb) obj;
        ProjectKnowledge projectKnowledge = (ProjectKnowledge) obj2;
        w wVar = (w) obj3;
        h9.m mVar = (h9.m) obj4;
        int iIntValue = ((Integer) obj5).intValue();
        int iBB = g51.d.BB(mVar, wVar, iIntValue, g51.d.H7(mVar, projectKnowledge, iIntValue, g51.d.F(mVar, bbVar, iIntValue, iIntValue)));
        if (g51.d.JC(mVar, iBB)) {
            p.C(projectKnowledge.B.N1(), mVar, 0);
            cl clVar = projectKnowledge.B;
            p69.b bVar = bbVar.G;
            bf bfVar = (bf) mVar;
            c6 c6VarB = dm.B(dm.M(bbVar.B, b8.B(AddContentAsked.class), (l04.bf) bfVar.Q(b0.C), bfVar), (g) r.B(bfVar, new g() { // from class: com.anthropic.claude.project.navigation.b
                @Override // p69.g
                public final Object invoke(Object obj6) {
                    return b2.B;
                }
            }), bfVar);
            boolean zD = r.D(iBB, 4);
            boolean z = true;
            if ((iBB & 112) != 32 && ((iBB & 64) == 0 || !bfVar.N(projectKnowledge))) {
                z = false;
            }
            t.C(clVar, bVar, wVar, c6VarB, (p69.b) r.C(bfVar, z | zD, new c9(bbVar, projectKnowledge, (byte) 19)), null, null, bfVar, iBB & 896);
        } else {
            ((bf) mVar).C4();
        }
        return b2.B;
    }
}
