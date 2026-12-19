package com.anthropic.claude.sessions.store;

import c68.c4;
import c68.m;
import d98.fq;
import f04.dp;
import g59.z;
import h9.cj;
import h9.j;
import h91.cl;
import i92.h;
import j03.bw;
import j10.hx;
import j10.k3;
import j10.l6;
import j10.l7;
import j11.cq;
import j11.w;
import j16.b1;
import j16.b2;
import j16.b3;
import j16.t;
import j18.b01;
import j18.b03;
import j18.b09;
import j18.b45;
import j18.cj7;
import j18.cl0;
import j18.cl1;
import j18.cl2;
import j18.cl3;
import j18.d04;
import j18.d70;
import j18.d71;
import j18.d73;
import j18.d74;
import j18.d75;
import j18.d76;
import j18.d77;
import j18.d78;
import j18.d79;
import j18.d80;
import j18.d81;
import j18.d82;
import j18.d83;
import j18.d84;
import j18.d85;
import j18.d86;
import j18.d87;
import j18.d89;
import j18.d90;
import j18.d91;
import j18.d93;
import j18.d94;
import j18.d95;
import j18.d96;
import j18.d97;
import j18.d98;
import j18.d99;
import j18.db0;
import j18.db1;
import j18.db2;
import j18.db3;
import j18.db4;
import j18.db5;
import j18.db6;
import j18.db7;
import j18.db8;
import j18.db9;
import j18.dc0;
import j18.dc1;
import j18.dc2;
import j18.dc3;
import j18.dc4;
import j18.dc5;
import j18.dc6;
import j18.dc7;
import j18.dc8;
import j18.dc9;
import j18.dd0;
import j18.dd1;
import j18.dd2;
import j18.dd3;
import j18.dd4;
import j18.dd5;
import j18.dd6;
import j18.dd7;
import j18.dd8;
import j18.dj5;
import j18.m8;
import j18.mb;
import j18.mc;
import j18.mf;
import j18.tt;
import j4.s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import p52.bl;
import p70.b5;
import p70.q;
import p83.l;
import p84.k;
import p90.b8;
import p90.b9;
import p90.cx;
import p93.cf;
import p93.d1;
import p93.p;
import p93.v;

/* JADX INFO: loaded from: classes6.dex */
public final class f {
    public final k3 B;
    public boolean B0;
    public final cj B1;
    public final LinkedHashMap B2;
    public String B3;
    public final ArrayList B4;
    public mc B5;
    public final b8 C;
    public final b3 D;
    public final w F;
    public final b8 G;
    public final cf H;
    public final p69.b J;
    public final cj K = j.BH(p85.f.CK);
    public final d1 L;
    public final cf M;
    public final d1 N;
    public String P;
    public final cf Q;
    public final d1 R;
    public String S;
    public final cf T;
    public final d1 V;
    public final cf W;
    public cx X;
    public b2 Z;

    public f(k3 k3Var, b8 b8Var, b3 b3Var, w wVar, b8 b8Var2, p pVar, cf cfVar, p69.b bVar) {
        this.B = k3Var;
        this.C = b8Var;
        this.D = b3Var;
        this.F = wVar;
        this.G = b8Var2;
        this.H = cfVar;
        this.J = bVar;
        d1 d1VarD = v.D(mb.CH);
        this.L = d1VarD;
        this.M = v.G(d1VarD);
        d1 d1VarD2 = v.D(null);
        this.N = d1VarD2;
        this.Q = v.G(d1VarD2);
        d1 d1VarD3 = v.D(null);
        this.R = d1VarD3;
        this.T = v.G(d1VarD3);
        d1 d1VarD4 = v.D(new d93(false, false, null));
        this.V = d1VarD4;
        this.W = v.G(d1VarD4);
        b9.BF(b8Var, null, 0, new cq((Object) pVar, (Object) this, (byte) 1), 3);
        this.B1 = j.BH(p52.b9.CF);
        this.B2 = new LinkedHashMap();
        this.B4 = new ArrayList();
    }

    public static void B1() {
        boolean zM;
        if (s.C.Z() != null) {
            return;
        }
        while (s.K().M()) {
            synchronized (s.F) {
                zM = s.N.M();
            }
            if (zM) {
                s.D();
            }
        }
    }

    public static j16.s B5(cl3 cl3Var, String str) {
        String message = cl3Var.B.getMessage();
        d27.d dVar = cl3Var.C;
        String strC = dVar != null ? c4.C(dVar) : m.D(cl3Var.B);
        d27.d cVar = cl3Var.C;
        if (cVar == null) {
            cVar = new d27.c(cl3Var.B);
        }
        return new j16.s(cVar, message, strC, str);
    }

    public static final boolean G(f fVar, b5 b5Var, mc mcVar) {
        if (fVar.T()) {
            return false;
        }
        int i = b5Var.CF;
        b5Var.CF = i - 1;
        if (i <= 0) {
            return false;
        }
        if (fVar.B5 == mcVar) {
            return true;
        }
        boolean Z = fVar.Z(1);
        if (Z) {
            fVar.B5 = mcVar;
        }
        return Z;
    }

    public static void J(f fVar, String str, boolean z, int i, boolean z8, int i24) {
        if ((i24 & 2) != 0) {
            z = false;
        }
        if ((i24 & 4) != 0) {
            i = 1;
        }
        if ((i24 & 8) != 0) {
            z8 = false;
        }
        if (((Boolean) fVar.H.CF.getValue()).booleanValue() && fVar.W()) {
            return;
        }
        w wVar = fVar.F;
        cx cxVar = wVar.F;
        if (cxVar != null) {
            cxVar.J(null);
        }
        wVar.F = null;
        wVar.G = 0;
        wVar.H = false;
        fVar.K(i, str, z, z8, 1);
    }

    public static void X(String str, String str2, d04 d04Var, int i, int i24, Integer num) {
        List listT = p52.v.T("session_event_store_out_of_step", str);
        String strConcat = "Code session transcript out of step (SessionEventStore and SessionEventProcessor, CCM-39): SessionEventStore ".concat(str2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("event_type", d04Var.getType());
        linkedHashMap.put("top_level", Boolean.valueOf(d04Var.G7() == null));
        linkedHashMap.put("rows_in_list", Integer.valueOf(i));
        linkedHashMap.put("index_given", Integer.valueOf(i24));
        if (num != null) {
            linkedHashMap.put("index_in_store", Integer.valueOf(num.intValue()));
        }
        dp.C8(listT, z.CG, strConcat, null, false, bl.B5(linkedHashMap), null, 184);
    }

    public final void B(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            String strG7 = ((d04) obj).G7();
            Object objF = linkedHashMap.get(strG7);
            if (objF == null) {
                objF = t6.b8.F(strG7, linkedHashMap);
            }
            ((List) objF).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List list2 = (List) entry.getValue();
            b1 b1VarH = H(str);
            b1VarH.C(((p84.b) b1VarH.B()).addAll((Collection) list2));
        }
    }

    public final void B0(String str, List list, String str2, String str3, b03 b03Var, b45 b45Var, hx hxVar, cj7 cj7Var, boolean z, boolean z8, boolean z10, boolean z11, tt ttVar) {
        d1 d1Var = this.N;
        d1Var.getClass();
        d1Var.R(null, str);
        this.P = str3;
        b9.BF(this.G, null, 0, new j16.b5(this, str, list, str2, str3, b03Var, b45Var, hxVar, cj7Var, z, z8, z10, z11, ttVar), 3);
    }

    public final void B2(mf mfVar) {
        this.L.Q(mfVar);
        if (mfVar instanceof mc) {
            d1 d1Var = this.V;
            d93 d93Var = (d93) d1Var.getValue();
            d93 d93Var2 = new d93(d93Var.JX, false, d93Var.K0);
            d1Var.getClass();
            d1Var.R(null, d93Var2);
        }
        this.D.K0(mfVar);
    }

    public final void B3(t tVar, String str, boolean z) {
        boolean z8 = false;
        if (q.H(this.P, tVar.MJ())) {
            this.N.Q(null);
            this.P = null;
            z8 = true;
        }
        if (!z8) {
            str = null;
        }
        this.D.GF(tVar, str, z);
    }

    public final d04 B4(String str, String str2) {
        Object next;
        Object next2;
        Iterator<E> it = P(str2).iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!q.H(((d04) next).getId(), str));
        d04 d04Var = (d04) next;
        if (d04Var != null) {
            return d04Var;
        }
        Iterator it2 = R().iterator();
        do {
            next2 = null;
            if (!it2.hasNext()) {
                break;
            }
            next2 = it2.next();
        } while (!q.H(((b09) next2).B.JX, str));
        b09 b09Var = (b09) next2;
        if (b09Var != null) {
            return b09Var.B;
        }
        return null;
    }

    public final p83.j C() {
        l lVarQ = Q();
        p84.f fVarBuilder = k.CG.builder();
        b1 b1Var = (b1) lVarQ.get(null);
        if (b1Var != null) {
            fVarBuilder.addAll(b1Var.B());
        }
        for (Map.Entry entry : lVarQ.entrySet()) {
            String str = (String) entry.getKey();
            b1 b1Var2 = (b1) entry.getValue();
            if (str != null) {
                fVarBuilder.addAll(b1Var2.B());
            }
        }
        return fVarBuilder.G();
    }

    public final void D(dd8 dd8Var) {
        j4.f fVarB9;
        B1();
        j4.l lVarK = s.K();
        j4.f fVar = lVarK instanceof j4.f ? (j4.f) lVarK : null;
        if (fVar == null || (fVarB9 = fVar.B9(null, null)) == null) {
            p99.d.Q("Cannot create a mutable snapshot of a read-only snapshot");
            return;
        }
        try {
            j4.l lVarN = fVarB9.N();
            try {
                L(dd8Var);
                j4.l.W(lVarN);
                fq.Z(fVarB9);
            } catch (Throwable th) {
                j4.l.W(lVarN);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                fVarB9.D();
                throw th3;
            }
        }
    }

    public final Object F(String str, List list, p69.b bVar, cl clVar) {
        b5 b5Var;
        cf cfVar;
        p59.b bVar2;
        h hVar;
        Object obj = clVar.CH;
        p51.j.F(obj);
        byte b = clVar.CK;
        byte b44 = 1;
        if (b != 0) {
            b5Var = (b5) clVar.CM;
            if (b != 1) {
                return obj;
            }
            bVar = (p69.b) clVar.CJ;
            list = (List) clVar.CL;
            str = (String) clVar.CG;
        } else {
            b5Var = new b5();
            b5Var.CF = 2;
        }
        do {
            cfVar = this.M;
            Object value = cfVar.CF.getValue();
            mc mcVar = value instanceof mc ? (mc) value : null;
            bVar2 = p59.b.CF;
            if (mcVar == null) {
                if (!T()) {
                    d dVar = new d(this, str, list, bVar, b5Var);
                    clVar.CG = null;
                    clVar.CL = null;
                    clVar.CJ = null;
                    clVar.CM = null;
                    clVar.CK = (byte) 2;
                    Object objT = b9.T(dVar, clVar);
                    if (objT != bVar2) {
                        return objT;
                    }
                }
                return dj5.CH;
            }
            if (!G(this, b5Var, mcVar)) {
                return dj5.CH;
            }
            hVar = new h(mcVar, b44);
            clVar.CG = str;
            clVar.CL = list;
            clVar.CJ = bVar;
            clVar.CM = b5Var;
            clVar.CK = (byte) 1;
        } while (v.B7(cfVar, hVar, clVar) != bVar2);
        return bVar2;
    }

    public final b1 H(String str) {
        b1 b1Var = (b1) Q().get(str);
        if (b1Var != null) {
            return b1Var;
        }
        b1 b1Var2 = new b1();
        this.K.setValue(Q().BB(str, b1Var2));
        return b1Var2;
    }

    public final void K(int i, String str, boolean z, boolean z8, int i24) {
        this.Z = new b2(str, z, z8, i);
        this.B0 = false;
        cx cxVar = this.X;
        if (cxVar != null) {
            cxVar.J(null);
        }
        try {
            this.X = b9.BF(this.C, null, 0, new i55.m(((l6) this.B).P(str, z, i, z8, i24, C()), this, (byte) 8), 3);
        } catch (Exception e) {
            B2(new mc(e, false, null, null, 12));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void L(dd8 dd8Var) {
        d04 d04Var;
        if (dd8Var == null) {
            o80.k.X();
            return;
        }
        boolean z = dd8Var instanceof d96;
        cj cjVar = this.B1;
        d1 d1Var = this.V;
        w wVar = this.F;
        b3 b3Var = this.D;
        final byte b = 1;
        final byte b44 = 0;
        byte b56 = 19;
        byte b78 = 10;
        if (z) {
            N();
            d96 d96Var = (d96) dd8Var;
            d27.d dVar = d96Var.JZ;
            List list = d96Var.K6;
            List list2 = d96Var.JX;
            B(list2);
            cjVar.setValue(list);
            d79 d79Var = d96Var.K1;
            d79Var.getClass();
            if ((d79Var == d79.CH || d79Var == d79.CJ) && d96Var.K0 == 1) {
                d93 d93Var = new d93(false, false, null);
                d1Var.getClass();
                d1Var.R(null, d93Var);
            }
            String str = d96Var.K5;
            if (str != null) {
                b3Var.KF(str);
            }
            ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((b09) it.next()).B);
            }
            b3Var.B3(p52.b2.CZ(list2, arrayList), d96Var.K0, d96Var.K1, dVar != null, d96Var.K4, d96Var.K7, d96Var.K8);
            String str2 = d96Var.K3;
            String str3 = d96Var.K2;
            if (str2 != null) {
                b3Var.NS(str2, str3);
            } else if (str3 != null) {
                b3Var.FT(str3);
            }
            if (dVar != null) {
                d32.b bVarP = j69.h.P(dVar);
                if (bVarP != null) {
                    wVar.G(bVarP, new j10.l(b56), new p69.b(this) { // from class: j16.z
                        public final /* synthetic */ com.anthropic.claude.sessions.store.f CG;

                        {
                            this.CG = this;
                        }

                        @Override // p69.b
                        public final Object invoke() {
                            byte b88 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            com.anthropic.claude.sessions.store.f fVar = this.CG;
                            switch (b88) {
                                case 0:
                                    fVar.Z(1);
                                    break;
                                default:
                                    fVar.Z(1);
                                    break;
                            }
                            return b2Var;
                        }
                    }, new j10.d((Object) this, (Object) dVar, (byte) 9));
                    return;
                } else {
                    b3Var.MH(dVar);
                    return;
                }
            }
            return;
        }
        if (dd8Var instanceof d89) {
            boolean z8 = this.B0;
            d32.b bVar = ((d89) dd8Var).JX;
            wVar.G(bVar, new j10.l(b56), new p69.b(this) { // from class: j16.z
                public final /* synthetic */ com.anthropic.claude.sessions.store.f CG;

                {
                    this.CG = this;
                }

                @Override // p69.b
                public final Object invoke() {
                    byte b88 = b;
                    p51.b2 b2Var = p51.b2.B;
                    com.anthropic.claude.sessions.store.f fVar = this.CG;
                    switch (b88) {
                        case 0:
                            fVar.Z(1);
                            break;
                        default:
                            fVar.Z(1);
                            break;
                    }
                    return b2Var;
                }
            }, new j10.d(this, new mc(new ElevatedAuthRequiredException("Elevated auth required: " + bVar), z8, bVar, null, 8), b78));
            return;
        }
        if (dd8Var instanceof d93) {
            d1Var.getClass();
            d1Var.R(null, dd8Var);
            return;
        }
        boolean z10 = dd8Var instanceof d99;
        d1 d1Var2 = this.N;
        if (z10) {
            d99 d99Var = (d99) dd8Var;
            b01 b01Var = d99Var.B.B;
            p83.j jVarP = P(null);
            if (!jVarP.isEmpty()) {
                Iterator<E> it2 = jVarP.iterator();
                while (it2.hasNext()) {
                    if (q.H(((d04) it2.next()).getId(), b01Var.JX)) {
                        return;
                    }
                }
            }
            d1Var2.Q(null);
            List listR = R();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listR) {
                if (!q.H(((b09) obj).B.JX, b01Var.JX)) {
                    arrayList2.add(obj);
                }
            }
            cjVar.setValue(p52.b2.D0(arrayList2, d99Var.B));
            b3Var.KV(b01Var);
            return;
        }
        if (dd8Var instanceof d98) {
            d98 d98Var = (d98) dd8Var;
            d04 d04Var2 = d98Var.C;
            List listR2 = R();
            if (listR2 == null || !listR2.isEmpty()) {
                Iterator it3 = listR2.iterator();
                while (it3.hasNext()) {
                    if (q.H(((b09) it3.next()).B.JX, d04Var2.getId())) {
                        List listR3 = R();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj2 : listR3) {
                            if (!q.H(((b09) obj2).B.JX, d04Var2.getId())) {
                                arrayList3.add(obj2);
                            }
                        }
                        cjVar.setValue(arrayList3);
                        S(d98Var.B, d04Var2);
                        return;
                    }
                }
            }
            boolean z11 = d04Var2 instanceof b01;
            if (z11) {
                b01 b01Var2 = (b01) d04Var2;
                if (q.H(b01Var2.K0, "user") && !b01Var2.LF && d1Var2.getValue() != null) {
                    d1Var2.Q(null);
                }
            }
            if (z11) {
                b01 b01Var3 = (b01) d04Var2;
                if (b01Var3.K2) {
                    b3Var.B5(b01Var3);
                }
            }
            S(d98Var.B, d04Var2);
            b3Var.KV(d04Var2);
            return;
        }
        if (dd8Var instanceof dc1) {
            dc1 dc1Var = (dc1) dd8Var;
            int i = dc1Var.B;
            d04 d04Var3 = dc1Var.C;
            b1 b1VarH = H(d04Var3.G7());
            p83.j jVarB = b1VarH.B();
            d04 d04Var4 = (d04) p52.b2.C4(jVarB, i);
            int i24 = i;
            if (!q.H(d04Var4 != null ? d04Var4.getId() : null, d04Var3.getId())) {
                ListIterator listIterator = ((p84.b) jVarB).listIterator(0);
                i24 = 0;
                while (true) {
                    if (!listIterator.hasNext()) {
                        i24 = -1;
                        break;
                    } else if (q.H(((d04) listIterator.next()).getId(), d04Var3.getId())) {
                        break;
                    } else {
                        i24++;
                    }
                }
            }
            if (i24 < 0) {
                X("replace_dropped", "dropped an update for a row it does not show; that row (often a tool call waiting for its result) stays missing or out of date until the transcript is next loaded from history", d04Var3, ((p52.b) jVarB).B(), i, null);
                d04Var = null;
            } else {
                if (i24 != i) {
                    X("replace_found_by_id", "was asked to update a row at a position that does not hold it, so it found the row by id and updated it there; nothing was lost", d04Var3, ((p52.b) jVarB).B(), i, Integer.valueOf(i24));
                }
                b1VarH.C(((p84.b) jVarB).set(i24, (Object) d04Var3));
                d04Var = (d04) jVarB.get(i24);
            }
            if (d04Var != null) {
                b3Var.MX(d04Var, dc1Var.C);
                return;
            }
            return;
        }
        if (dd8Var instanceof dc0) {
            b1 b1Var = (b1) Q().get(null);
            if (b1Var != null) {
                b1Var.C(((p84.b) b1Var.B()).BS(new bw(dd8Var, (byte) 6)));
            }
            List listR4 = R();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : listR4) {
                if (!q.H(((b09) obj3).B.JX, ((dc0) dd8Var).B)) {
                    arrayList4.add(obj3);
                }
            }
            cjVar.setValue(arrayList4);
            if (((dc0) dd8Var).C) {
                b3Var.BZ();
                return;
            }
            return;
        }
        if (dd8Var instanceof dd1) {
            N();
            dd1 dd1Var = (dd1) dd8Var;
            if (q.H(dd1Var.B, this.S)) {
                return;
            }
            this.S = dd1Var.B;
            d93 d93Var2 = new d93(false, false, null);
            d1Var.getClass();
            d1Var.R(null, d93Var2);
            b3Var.M2(dd1Var.B);
            return;
        }
        if (dd8Var instanceof dc4) {
            mf mfVar = ((dc4) dd8Var).B;
            if (mfVar instanceof m8) {
                this.B0 = true;
            }
            B2(mfVar);
            return;
        }
        if (dd8Var instanceof db8) {
            b3Var.NN();
            return;
        }
        if (dd8Var instanceof dc2) {
            dc2 dc2Var = (dc2) dd8Var;
            b3Var.KL(dc2Var.B, dc2Var.C);
            return;
        }
        if (dd8Var instanceof d86) {
            if (V()) {
                this.B4.add(dd8Var);
            }
            d86 d86Var = (d86) dd8Var;
            if (q.H(d86Var.B, this.B3)) {
                this.B3 = null;
                b3Var.J7(d86Var.C);
                return;
            }
            return;
        }
        if (dd8Var instanceof d83) {
            b3Var.MK(((d83) dd8Var).B);
            return;
        }
        if (dd8Var instanceof d87) {
            N();
            d93 d93Var3 = new d93(false, false, null);
            d1Var.getClass();
            d1Var.R(null, d93Var3);
            b3Var.KQ(((d87) dd8Var).B);
            return;
        }
        if (dd8Var instanceof db3) {
            b3Var.GB(((db3) dd8Var).B);
            return;
        }
        if (dd8Var instanceof db4) {
            b3Var.H9(((db4) dd8Var).B);
            return;
        }
        if (dd8Var instanceof db1) {
            b3Var.MN(((db1) dd8Var).B);
            return;
        }
        if (dd8Var instanceof db2) {
            b3Var.GP(((db2) dd8Var).B);
            return;
        }
        if (dd8Var instanceof dc3) {
            dc3 dc3Var = (dc3) dd8Var;
            b3Var.KR(dc3Var.B, dc3Var.C);
            return;
        }
        if (dd8Var instanceof d81) {
            b3Var.D9(((d81) dd8Var).B);
            return;
        }
        if (dd8Var instanceof d97) {
            b3Var.G4(((d97) dd8Var).B);
            return;
        }
        if (dd8Var instanceof d80) {
            b3Var.V(((d80) dd8Var).B);
            return;
        }
        if (dd8Var instanceof dd3) {
            b3Var.GC(((dd3) dd8Var).B);
            return;
        }
        if (dd8Var instanceof dc5) {
            b3Var.HZ(((dc5) dd8Var).B);
            return;
        }
        if (dd8Var instanceof d94) {
            b3Var.G3(((d94) dd8Var).B);
            return;
        }
        if (dd8Var instanceof dd6) {
            b3Var.LR(((dd6) dd8Var).B);
            return;
        }
        if (dd8Var instanceof d82) {
            d82 d82Var = (d82) dd8Var;
            b3Var.C8(d82Var.C, d82Var.B);
            return;
        }
        if (dd8Var instanceof d95) {
            d95 d95Var = (d95) dd8Var;
            boolean z12 = d95Var.C;
            String str4 = d95Var.B;
            if (z12) {
                b3Var.FT(str4);
                return;
            } else {
                b3Var.NS(str4, null);
                return;
            }
        }
        if (dd8Var instanceof db6) {
            b3Var.LM(((db6) dd8Var).B);
            return;
        }
        if (dd8Var instanceof db7) {
            db7 db7Var = (db7) dd8Var;
            b3Var.F6(db7Var.B, db7Var.C, db7Var.D);
            return;
        }
        if (dd8Var instanceof d77) {
            b3Var.HR(((d77) dd8Var).B);
            return;
        }
        if (dd8Var instanceof dd2) {
            b3Var.JS();
            return;
        }
        if (dd8Var instanceof d75) {
            b3Var.BW(((d75) dd8Var).B);
            return;
        }
        if (dd8Var instanceof db0) {
            b3Var.M9(((db0) dd8Var).B);
            return;
        }
        if (dd8Var instanceof d74) {
            b3Var.JQ(((d74) dd8Var).B);
            return;
        }
        if (dd8Var instanceof d76) {
            b3Var.GS();
            return;
        }
        if (dd8Var instanceof d73) {
            b3Var.K9(((d73) dd8Var).JX);
            return;
        }
        if (dd8Var instanceof dd5) {
            b3Var.LH(((dd5) dd8Var).B);
            return;
        }
        if (dd8Var instanceof d91) {
            b3Var.K3(((d91) dd8Var).B);
            return;
        }
        if (dd8Var instanceof d90) {
            b3Var.FQ(((d90) dd8Var).B);
            return;
        }
        if (dd8Var instanceof dd4) {
            b3Var.DG(((dd4) dd8Var).B);
            return;
        }
        if (dd8Var instanceof db5) {
            db5 db5Var = (db5) dd8Var;
            b3Var.DX(db5Var.B, db5Var.C);
            return;
        }
        if (dd8Var instanceof dc7) {
            dc7 dc7Var = (dc7) dd8Var;
            b3Var.G2(dc7Var.B, dc7Var.C, dc7Var.D);
            return;
        }
        if (dd8Var instanceof dc6) {
            b3Var.F5();
            return;
        }
        if (dd8Var instanceof dd7) {
            b3Var.DD(((dd7) dd8Var).B);
            return;
        }
        if (dd8Var instanceof d78) {
            b3Var.HB(((d78) dd8Var).B);
            return;
        }
        if (dd8Var instanceof d84) {
            b3Var.B6(((d84) dd8Var).B);
            return;
        }
        if (dd8Var instanceof db9) {
            b3Var.HP(((db9) dd8Var).B);
            return;
        }
        if (dd8Var instanceof d85) {
            b3Var.FR(((d85) dd8Var).B);
            return;
        }
        if (dd8Var instanceof d70) {
            b3Var.G9(((d70) dd8Var).B);
            return;
        }
        if (dd8Var instanceof d71) {
            d71 d71Var = (d71) dd8Var;
            b3Var.N3(d71Var.B, d71Var.C);
        } else if (dd8Var instanceof dc8) {
            dc8 dc8Var = (dc8) dd8Var;
            b3Var.JT(dc8Var.B, dc8Var.C, dc8Var.D, dc8Var.F, dc8Var.G, dc8Var.H, dc8Var.J, dc8Var.K, dc8Var.L, dc8Var.M, dc8Var.N, dc8Var.P, dc8Var.Q, dc8Var.R, dc8Var.S, dc8Var.T, dc8Var.V, dc8Var.W, dc8Var.X, dc8Var.Z, dc8Var.B0, dc8Var.B1, dc8Var.B2, dc8Var.B3, dc8Var.B4, dc8Var.B5, dc8Var.B6, dc8Var.B7, dc8Var.B8, dc8Var.B9, dc8Var.BB, dc8Var.BC, dc8Var.BD, dc8Var.BF, dc8Var.BG, dc8Var.BH, dc8Var.BJ, dc8Var.BK, dc8Var.BL);
        } else if (dd8Var instanceof dc9) {
            b3Var.DJ(((dc9) dd8Var).B);
        } else {
            b3Var.N2(((dd0) dd8Var).B);
        }
    }

    public final Object M(l7 l7Var) {
        boolean z;
        Object objBK = l7Var.CG;
        p51.j.F(objBK);
        if (!l7Var.CH) {
            l7Var.CH = true;
            l6 l6Var = (l6) this.B;
            l6Var.getClass();
            objBK = l6Var.BK(new cl(l6Var, l7Var, (byte) 11));
            p59.b bVar = p59.b.CF;
            if (objBK == bVar) {
                return bVar;
            }
        }
        cl2 cl2Var = (cl2) objBK;
        if (cl2Var == null) {
            o80.k.X();
            return null;
        }
        boolean z8 = cl2Var instanceof cl1;
        b3 b3Var = this.D;
        d1 d1Var = this.R;
        if (z8) {
            d1Var.Q(null);
            b3Var.FN();
            this.B3 = ((cl1) cl2Var).B;
            ArrayList arrayList = this.B4;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                z = true;
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                d86 d86Var = (d86) obj;
                if (q.H(d86Var.B, this.B3)) {
                    this.B3 = null;
                    b3Var.J7(d86Var.C);
                }
            }
        } else {
            d1Var.Q(null);
            b3Var.C1((cl0) cl2Var);
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final void N() {
        Iterator it = ((p83.c) Q().values()).iterator();
        while (it.hasNext()) {
            ((b1) it.next()).C(k.CG);
        }
        this.K.setValue(p85.f.CK);
        this.B1.setValue(p52.b9.CF);
    }

    public final p83.j P(String str) {
        p83.j jVarB;
        b1 b1Var = (b1) Q().get(str);
        return (b1Var == null || (jVarB = b1Var.B()) == null) ? k.CG : jVarB;
    }

    public final l Q() {
        return (l) this.K.getValue();
    }

    public final List R() {
        return (List) this.B1.getValue();
    }

    public final void S(int i, d04 d04Var) {
        b1 b1VarH = H(d04Var.G7());
        Collection collectionB = b1VarH.B();
        ListIterator listIterator = ((p84.b) collectionB).listIterator(0);
        int iB = 0;
        while (true) {
            if (!listIterator.hasNext()) {
                iB = -1;
                break;
            } else if (q.H(((d04) listIterator.next()).getId(), d04Var.getId())) {
                break;
            } else {
                iB++;
            }
        }
        if (iB < 0) {
            b1VarH.C(((p84.b) collectionB).add((Object) d04Var));
            return;
        }
        X("insert_duplicate", "was asked to add a row it already shows, so it kept that one row (moving it to the end of the list if the position given was past where it was held) instead of showing it twice", d04Var, ((p52.b) collectionB).B(), i, Integer.valueOf(iB));
        Collection collectionC3 = ((p84.b) collectionB).C3(iB);
        if (i > iB) {
            iB = ((p52.b) collectionC3).B();
        }
        b1VarH.C(((p84.b) collectionC3).add(iB, (Object) d04Var));
    }

    public final boolean T() {
        return this.F.F() || ((Boolean) this.H.CF.getValue()).booleanValue() || W();
    }

    public final boolean V() {
        return this.R.getValue() != null;
    }

    public final boolean W() {
        Object value = this.L.getValue();
        mc mcVar = value instanceof mc ? (mc) value : null;
        return (mcVar == null || mcVar.K0 == null) ? false : true;
    }

    public final boolean Z(int i) {
        b2 b2Var = this.Z;
        if (b2Var == null) {
            return false;
        }
        if (((Boolean) this.H.CF.getValue()).booleanValue() && W()) {
            return true;
        }
        K(b2Var.K0, b2Var.JX, b2Var.JZ, b2Var.K1, i);
        return true;
    }
}
