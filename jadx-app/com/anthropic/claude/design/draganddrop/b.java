package com.anthropic.claude.design.draganddrop;

import android.content.ClipDescription;
import android.content.Context;
import d2.f1;
import d54.v7;
import d6.h;
import d69.ft;
import f43.q;
import f44.pw;
import f94.v;
import g0.j;
import g90.bq;
import g90.n;
import g92.bn;
import g92.c0;
import g92.c2;
import g92.ck;
import h9.b7;
import h9.bf;
import h9.c6;
import h9.ct;
import h9.m;
import i9.d;
import j69.l;
import java.util.ArrayList;
import p52.b3;
import p69.g;
import p69.k;
import p70.b2;
import p90.b9;
import p90.cx;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final void B(d dVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1001836030);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(dVar) ? 4 : 2) | i;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            dVar.invoke(bfVar, Integer.valueOf(i24 & 14));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f1(dVar, i, (byte) 12);
        }
    }

    public static final h C(c6 c6Var, c6 c6Var2, c6 c6Var3, b2 b2Var, Context context, h hVar, boolean z) {
        g92.c cVarD = D(hVar.D());
        bn bnVar = (bn) c6Var.getValue();
        boolean zBooleanValue = ((Boolean) bnVar.B.invoke()).booleanValue();
        g92.c cVar = g92.c.CF;
        byte b = 2;
        v7 v7Var = null;
        if (zBooleanValue) {
            b7 b7Var = g92.h.B;
            int iOrdinal = cVarD.ordinal();
            if (iOrdinal == 1 || iOrdinal == 2 || !((Boolean) bnVar.K.invoke()).booleanValue()) {
                boolean z8 = false;
                if (cVarD == cVar && ((Boolean) bnVar.C.invoke()).booleanValue()) {
                    z8 = true;
                }
                if (z8 == z) {
                    v7Var = new v7(bnVar, cVarD, z8);
                }
            }
        }
        if (v7Var == null) {
            return hVar;
        }
        if (z) {
            h hVarH = l.H(hVar, new bq(v7Var, context, c6Var2, b));
            v7Var.BB();
            return hVarH;
        }
        f80.m mVar = new f80.m((Object) new pw(c6Var, (byte) 25), (Object) ((bn) c6Var.getValue()).D, (Object) ((ck) c6Var2.getValue()).C(hVar), (Object) new pw(c6Var, (byte) 26), (Object) new n(c6Var, cVarD, (byte) 12), (byte) 4);
        c cVar2 = (c) c6Var3.getValue();
        cVar2.getClass();
        k kVar = (k) ((pw) mVar.L()).invoke();
        g gVar = (g) ((n) mVar.M()).invoke();
        ft ftVar = new ft(kVar != null, kVar != null, gVar != null, mVar.P(), new j(mVar.R(), (byte) 14), new c0(cVar2, mVar));
        ClipDescription clipDescriptionB = hVar.C().B();
        int mimeTypeCount = clipDescriptionB.getMimeTypeCount();
        ArrayList arrayList = new ArrayList(mimeTypeCount);
        for (int i = 0; i < mimeTypeCount; i++) {
            arrayList.add(clipDescriptionB.getMimeType(i));
        }
        ArrayList arrayList2 = new ArrayList();
        h hVarH2 = l.H(hVar, new v((Object) cVarD, (Object) arrayList, (Object) ftVar, (Object) arrayList2, (byte) 9));
        boolean z10 = false;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i24 = 0;
            while (i24 < size) {
                Object obj = arrayList.get(i24);
                i24++;
                if ("vnd.android.document/directory".equalsIgnoreCase((String) obj)) {
                    z10 = true;
                    break;
                }
            }
        }
        ReceivedContentLookup$Clip receivedContentLookup$Clip = new ReceivedContentLookup$Clip(hVar, cVarD, arrayList2, mVar, ftVar, z10, kVar, gVar);
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i39 = 0;
        while (i39 < size2) {
            Object obj2 = arrayList2.get(i39);
            i39++;
            if (obj2 instanceof c2) {
                arrayList3.add(obj2);
            }
        }
        if (arrayList3.size() == arrayList2.size()) {
            ArrayList arrayList4 = new ArrayList(b3.B5(arrayList3, 10));
            int size3 = arrayList3.size();
            int i100 = 0;
            while (i100 < size3) {
                Object obj3 = arrayList3.get(i100);
                i100++;
                arrayList4.add(((c2) obj3).B());
            }
            cVar2.C(receivedContentLookup$Clip, arrayList4);
        } else {
            cVar2.F.G(receivedContentLookup$Clip);
            cx cxVar = cVar2.G;
            if (cxVar == null || !cxVar.F()) {
                cVar2.G = b9.BF(cVar2.B, null, 0, new q((Object) cVar2, (byte) 25), 3);
            }
        }
        boolean z11 = false;
        if (hVarH2 != null && cVarD == cVar) {
            z11 = true;
        }
        b2Var.CF = z11;
        return hVarH2;
    }

    public static final g92.c D(int i) {
        if (j69.h.L(i, 1)) {
            return g92.c.CF;
        }
        if (j69.h.L(i, 0)) {
            return g92.c.CG;
        }
        return j69.h.L(i, 2) ? g92.c.CH : g92.c.CJ;
    }
}
