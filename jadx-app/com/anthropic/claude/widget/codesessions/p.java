package com.anthropic.claude.widget.codesessions;

import f16.bb2;
import f16.ck8;
import f16.cm;
import j18.bp0;
import j18.d59;
import j18.d66;
import j18.df4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import k89.b6;
import k89.b7;
import k89.b8;
import p52.b2;
import p52.b3;
import p52.b9;
import p79.x;

/* JADX INFO: loaded from: classes6.dex */
public abstract class p {
    /* JADX WARN: Code duplicated, block: B:43:0x00af  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bb  */
    public static final ArrayList B(List list) {
        b8 b8Var;
        String str;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            d59 d59Var = (d59) obj;
            if (!df4.Q(d59Var) && !df4.B0(d59Var)) {
                Collection collection = d59Var.B2;
                if (collection == null) {
                    collection = b9.CF;
                }
                if (!collection.isEmpty()) {
                    Iterator it = collection.iterator();
                    do {
                        if (it.hasNext()) {
                            str = (String) it.next();
                            if (p70.q.H(str, "cowork-dispatch-local")) {
                                break;
                            }
                        }
                    } while (!p70.q.H(str, "cowork-dispatch-child"));
                }
                arrayList.add(obj);
                break;
            }
        }
        List<d59> listDJ = b2.DJ(b2.DD(arrayList, new b6()), 5);
        ArrayList arrayList2 = new ArrayList(b3.B5(listDJ, 10));
        for (d59 d59Var2 : listDJ) {
            String str2 = d59Var2.C;
            String strB = df4.B(d59Var2);
            String strC = ck8.C(d59Var2);
            String strF0 = strC != null ? x.F0(strC, '/', strC) : null;
            bp0 bp0VarB = bb2.B(d59Var2);
            String str3 = bp0VarB != null ? bp0VarB.C : null;
            d66 d66Var = d59Var2.B1;
            if (d66Var == null) {
                b8Var = b8.CK;
            } else {
                int iOrdinal = d66Var.ordinal();
                if (iOrdinal == 0) {
                    b8Var = b8.CJ;
                } else if (iOrdinal == 1) {
                    b8Var = b8.CF;
                } else if (iOrdinal == 2) {
                    b8Var = b8.CJ;
                } else if (iOrdinal == 3) {
                    b8Var = b8.CG;
                } else if (iOrdinal != 5) {
                    b8Var = b8.CK;
                } else {
                    b8Var = b8.CH;
                }
            }
            arrayList2.add(new q.b(str2, strB, strF0, str3, b8Var, d59Var2.K, df4.M(d59Var2) ? cm.C0(d59Var2, cm.BX(d59Var2, null, false)) ? b7.CJ : b7.CH : df4.N(d59Var2) ? b7.CG : b7.CF));
        }
        return arrayList2;
    }
}
