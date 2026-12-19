package com.anthropic.claude.chat.bottomsheet;

import d98.bc4;
import d98.bd1;
import d98.mm;
import d98.zv;
import f88.gq;
import f88.hn;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k09.p2;
import k09.pz;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends g51.f implements p69.g {
    public final /* synthetic */ mm CH;
    public final /* synthetic */ hn CJ;
    public final /* synthetic */ ArrayList CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(mm mmVar, hn hnVar, ArrayList arrayList) {
        super(1, null);
        this.CH = mmVar;
        this.CJ = hnVar;
        this.CK = arrayList;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        boolean z;
        boolean z8;
        p51.j.F(obj);
        bd1 bd1Var = this.CH.B54;
        ArrayList arrayList = this.CK;
        boolean zIsEmpty = arrayList.isEmpty();
        p2 p2Var = pz.B;
        if (!zIsEmpty) {
            int size = arrayList.size();
            int i = 0;
            do {
                if (i >= size) {
                    z = false;
                    break;
                }
                obj2 = arrayList.get(i);
                i++;
                z = true;
            } while (!p70.q.H(((gq) obj2).B, p2Var));
        } else {
            z = false;
            break;
        }
        bc4 bc4Var = bd1Var.B8;
        hn hnVar = this.CJ;
        String str = hnVar.B;
        int iW = zv.W(bd1Var.W(hnVar));
        List list = hnVar.H;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                z8 = true;
                if (p70.q.H(((gq) it.next()).B, p2Var)) {
                }
            }
            z8 = false;
        } else {
            z8 = false;
        }
        bc4Var.C(str, iW, true, null, z8, z);
        return p51.b2.B;
    }
}
