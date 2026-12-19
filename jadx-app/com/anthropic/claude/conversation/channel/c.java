package com.anthropic.claude.conversation.channel;

import c98.n;
import f04.ds;
import f60.dk;
import f84.b1;
import f84.cq;
import f84.dl;
import f84.v;
import f84.x;
import g04.bf;
import java.util.ArrayList;
import java.util.Set;
import p51.b2;
import p52.b3;
import p52.t;
import p69.j;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements j {
    public final /* synthetic */ f CF;
    public final /* synthetic */ x CG;
    public final /* synthetic */ p69.b CH;

    public /* synthetic */ c(f fVar, x xVar, p69.b bVar) {
        this.CF = fVar;
        this.CG = xVar;
        this.CH = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0097  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:63:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f7 A[SYNTHETIC] */
    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        x xVarJ;
        ArrayList arrayList;
        String strB1;
        bf bfVar = (bf) obj;
        d27.d dVar = (d27.d) obj2;
        b1 b1Var = this.CF.KB;
        bfVar.B();
        dl dlVar = (dl) bfVar.C;
        b1Var.getClass();
        x xVar = this.CG;
        x xVarJ2 = b1.J(dlVar, xVar);
        b2 b2Var = b2.B;
        if (xVarJ2 != null && (b1Var.D() == null || !ds.CD(xVar))) {
            if (((Boolean) this.CH.invoke()).booleanValue()) {
                z = false;
            } else {
                if (dVar instanceof d27.b) {
                    Set setD9 = t.D9(new Integer[]{404, 409, 410});
                    d27.b bVar = (d27.b) dVar;
                    com.anthropic.claude.api.errors.b bVar2 = bVar.CG;
                    if (!setD9.contains(Integer.valueOf(bVar.CF)) || !n.G(bVar2) || (strB1 = bVar2.B1()) == null || p79.x.D1(strB1) || strB1.equals("unknown")) {
                        bfVar.B();
                        xVarJ = b1.J(dlVar, xVar);
                        if (xVarJ == null) {
                            if (dlVar.FP() == null && xVarJ.G == dlVar.FP()) {
                                x xVar2 = new x(xVarJ.B, xVar.C, xVarJ.D.C3(), xVarJ.F, xVarJ.G, (String) null, 96);
                                p83.j<x> jVarFN = dlVar.FN();
                                ArrayList arrayList2 = new ArrayList(b3.B5(jVarFN, 10));
                                for (x xVar3 : jVarFN) {
                                    if (xVar3 == xVarJ) {
                                        xVar3 = xVar2;
                                    }
                                    arrayList2.add(xVar3);
                                }
                                dlVar.G4(p83.b.J(arrayList2));
                                z = true;
                            } else {
                                p83.j jVarFN2 = dlVar.FN();
                                arrayList = new ArrayList();
                                for (Object obj3 : jVarFN2) {
                                    if (((x) obj3) != xVarJ) {
                                        arrayList.add(obj3);
                                    }
                                }
                                dlVar.G4(p83.b.J(arrayList));
                            }
                        }
                    }
                } else {
                    Throwable th = ((d27.c) dVar).B;
                    if (!(th instanceof NotTheRequestDrawn) && !(th instanceof NotTheChannelsSession)) {
                        bfVar.B();
                        xVarJ = b1.J(dlVar, xVar);
                        if (xVarJ == null) {
                            if (dlVar.FP() == null) {
                            }
                            p83.j jVarFN3 = dlVar.FN();
                            arrayList = new ArrayList();
                            while (r4.hasNext()) {
                                if (((x) obj3) != xVarJ) {
                                    arrayList.add(obj3);
                                }
                            }
                            dlVar.G4(p83.b.J(arrayList));
                        }
                    }
                }
                z = false;
            }
            if (!z) {
                bfVar.B();
                x xVarJ3 = b1.J(dlVar, xVar);
                if (xVarJ3 != null) {
                    b1.B(dlVar, xVarJ3, f84.c.D);
                }
            }
            if (z && !(xVar.D instanceof v)) {
                return b2Var;
            }
            bfVar.D(new cq(new dk(dVar)));
        }
        return b2Var;
    }
}
