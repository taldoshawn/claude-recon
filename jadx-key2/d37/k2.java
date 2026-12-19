package d37;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import d98.dh9;
import f15.r4;
import h0.mx;
import j84.bn0;
import j84.x3;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import l19.b85;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k2 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ int CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    public /* synthetic */ k2(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CG = i;
        this.CH = obj;
        this.CJ = obj2;
        this.CK = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0328  */
    /* JADX WARN: Code duplicated, block: B:123:0x035f  */
    /* JADX WARN: Code duplicated, block: B:128:0x036c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x036e  */
    /* JADX WARN: Code duplicated, block: B:132:0x038c  */
    /* JADX WARN: Code duplicated, block: B:152:0x0456  */
    /* JADX WARN: Code duplicated, block: B:217:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:220:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:222:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:223:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:261:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:63:0x023c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0271  */
    /* JADX WARN: Code duplicated, block: B:91:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:93:0x02ec  */
    @Override // p69.b
    public final Object invoke() throws InterruptedException {
        List listDT;
        boolean z;
        Object next;
        e6.n nVar;
        Object key;
        d98.f4 f4Var;
        d68.bm bmVar;
        int iD;
        p90.cx cxVar;
        boolean z8;
        p90.cx cxVar2;
        List list;
        Object next2;
        j84.h2 h2Var;
        int iK;
        boolean z10;
        int iM;
        boolean z11;
        l19.h3 h3Var;
        byte b = 2;
        switch (this.CF) {
            case 0:
                j63.bb bbVar = (j63.bb) this.CH;
                j63.b9 b9Var = (j63.b9) this.CJ;
                k9.D((c68.b1) this.CK, this.CG, 4);
                c72.bf bfVar = bbVar.J;
                if (bfVar != null) {
                    bfVar.C(c72.bs.CH);
                }
                synchronized (bbVar.D) {
                    bbVar.N++;
                    try {
                        p52.b7.BG(bbVar.G, new j62.t(bbVar, b9Var, b), true);
                        int i = bbVar.N - 1;
                        bbVar.N = i;
                        if (i == 0) {
                            bbVar.BG();
                        }
                    } catch (Throwable th) {
                        int i24 = bbVar.N - 1;
                        bbVar.N = i24;
                        if (i24 == 0) {
                            bbVar.BG();
                        }
                        throw th;
                    }
                }
                return p51.b2.B;
            case 1:
                d38.f5 f5Var = (d38.f5) this.CH;
                n22.f fVar = (n22.f) this.CJ;
                d57.j jVar = (d57.j) this.CK;
                int i39 = this.CG;
                int i100 = 0;
                while (true) {
                    int i101 = i100 + 1;
                    if (i100 < 37 && !f5Var.JZ.await(40L, TimeUnit.MILLISECONDS)) {
                        synchronized (f5Var.CK) {
                            try {
                                if (f5Var.CN) {
                                    z = false;
                                } else {
                                    z = true;
                                    if (f5Var.CK.isEmpty()) {
                                        z = false;
                                    }
                                }
                                f5Var.CN = false;
                                if (z) {
                                    f5Var.CH++;
                                    f5Var.CM++;
                                    f5Var.CG.CG(p58.l.CF, f5Var);
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        i100 = i101;
                    }
                }
                synchronized (f5Var.CK) {
                    f5Var.CP = true;
                    listDT = p52.b2.DT(f5Var.CK);
                    f5Var.CK.clear();
                }
                Iterator it = listDT.iterator();
                while (it.hasNext()) {
                    f5Var.CG.CG(p58.l.CF, (Runnable) it.next());
                }
                fVar.join();
                if (f5Var.JX) {
                    jVar.invoke(Integer.valueOf(i39));
                }
                return p51.b2.B;
            case 2:
                d44.cp cpVar = (d44.cp) this.CH;
                d44.bb bbVar2 = (d44.bb) this.CJ;
                c68.m.H((c68.b1) cpVar.C.CF, new c70.gm(bbVar2.K1 ? 2 : 3, bbVar2.JX, this.CG, (String) this.CK, d44.ct.H(bbVar2)));
                return p51.b2.B;
            case 3:
                dh9 dh9Var = (dh9) this.CH;
                int i102 = this.CG;
                h9.dq dqVar = (h9.dq) this.CJ;
                List list2 = (List) this.CK;
                Integer numValueOf = Integer.valueOf(i102);
                if (list2 != null) {
                    numValueOf = null;
                }
                dh9Var.L = numValueOf;
                dh9Var.M = dqVar;
                return p51.b2.B;
            case 4:
                p90.c7 c7Var = (p90.c7) this.CH;
                e6.b8 b8Var = (e6.b8) this.CJ;
                int i103 = this.CG;
                Integer numValueOf2 = null;
                if (((p90.c7) ((h9.c6) this.CK).getValue()) == c7Var) {
                    e6.s sVarZ = b8Var.Z();
                    Iterator it2 = sVarZ.M().iterator();
                    do {
                        next = null;
                        if (it2.hasNext()) {
                            next = it2.next();
                        }
                        nVar = (e6.n) next;
                        if (nVar != null) {
                            int offset = nVar.getOffset();
                            for (e6.n nVar2 : sVarZ.M()) {
                                key = nVar2.getKey();
                                if (key instanceof d98.f4) {
                                    f4Var = (d98.f4) key;
                                } else {
                                    f4Var = null;
                                }
                                if (f4Var == null && f4Var.compareTo(d98.f4.CJ) > 0) {
                                    int offset2 = nVar2.getOffset();
                                    if (offset < k67.bc_.G(sVarZ) && offset2 < i103) {
                                        int iG = (k67.bc_.G(sVarZ) - i103) - (offset - offset2);
                                        if (iG < 0) {
                                            iG = 0;
                                        }
                                        numValueOf2 = Integer.valueOf(iG);
                                    }
                                }
                            }
                            o80.k.B0("Collection contains no element matching the predicate.");
                            return null;
                        }
                    } while (((e6.n) next).getKey() != d98.f4.JX);
                    nVar = (e6.n) next;
                    if (nVar != null) {
                        int offset3 = nVar.getOffset();
                        while (r18.hasNext()) {
                            key = nVar2.getKey();
                            if (key instanceof d98.f4) {
                                f4Var = (d98.f4) key;
                            } else {
                                f4Var = null;
                            }
                            if (f4Var == null) {
                            }
                        }
                        o80.k.B0("Collection contains no element matching the predicate.");
                        return null;
                    }
                }
                return new p51.k(numValueOf2, Boolean.valueOf(b8Var.M.G()));
            case 5:
                int i104 = this.CG;
                c70.cv cvVar = (c70.cv) this.CH;
                h9.c6 c6Var = (h9.c6) this.CJ;
                c68.b1 b1Var = (c68.b1) this.CK;
                Integer num = (Integer) c6Var.getValue();
                if (num == null || num.intValue() != i104) {
                    c6Var.setValue(Integer.valueOf(i104));
                    if (cvVar != null) {
                        c68.m.H(b1Var, cvVar);
                    }
                }
                return p51.b2.B;
            case 6:
                p70.b5 b5Var = (p70.b5) this.CH;
                g00.bs bsVar = (g00.bs) this.CJ;
                String str = (String) this.CK;
                int i105 = this.CG;
                Integer numDB = bsVar.DB(str);
                int iIntValue = i105;
                if (numDB != null) {
                    iIntValue = numDB.intValue();
                }
                b5Var.CF = iIntValue - i105;
                return p51.b2.B;
            case 7:
                f15.c6 c6Var2 = (f15.c6) this.CH;
                String str2 = (String) this.CJ;
                int i106 = this.CG;
                r4 r4Var = (r4) this.CK;
                String str3 = c6Var2.JZ;
                if (str3 != null) {
                    str2 = str3;
                }
                k26.z zVarB38 = f15.kx.B(f15.c6.B38(c6Var2, str2), i106).B38();
                if (((Boolean) r4Var.G.invoke(new k32.f2(c6Var2.JX))).booleanValue()) {
                    return zVarB38;
                }
                return null;
            case 8:
                return new o6.h(((o6.d) this.CH).D1(this.CG + ((h9.cf) this.CJ).N()) + ((o6.h) ((h9.dq) this.CK).getValue()).CF + 0.0f);
            case 9:
                com.anthropic.claude.code.remote.bottomsheet.p pVar = (com.anthropic.claude.code.remote.bottomsheet.p) this.CH;
                f19.dg dgVar = (f19.dg) this.CJ;
                String str4 = (String) this.CK;
                int i107 = this.CG;
                f19.df dfVar = pVar.CG;
                h9.cj cjVar = dfVar.N;
                h9.cj cjVar2 = dfVar.P;
                f19.dg dgVar2 = (f19.dg) cjVar2.getValue();
                f19.fj fjVar = str4 != null ? new f19.fj(str4, i107, dfVar.D.getValue()) : null;
                f19.fj fjVar2 = fjVar;
                if (fjVar == null) {
                    fjVar2 = dfVar.Q;
                }
                cjVar2.setValue(dgVar);
                dfVar.Q = fjVar;
                if (p70.q.H(dgVar2, dgVar) && dgVar.JZ && str4 != null) {
                    cjVar.setValue(null);
                }
                if (dgVar2 != null && dgVar2.JZ && !dgVar2.equals(dgVar) && fjVar2 != null) {
                    cjVar.setValue(fjVar2);
                }
                return p51.b2.B;
            case 10:
                p69.b bVar = (p69.b) this.CH;
                int i108 = this.CG;
                h9.c6 c6Var3 = (h9.c6) this.CJ;
                h9.c6 c6Var4 = (h9.c6) this.CK;
                boolean z12 = true;
                if (((Number) bVar.invoke()).intValue() == i108 && ((bmVar = (d68.bm) c6Var3.getValue()) == null || !((Boolean) ((p69.g) c6Var4.getValue()).invoke(bmVar)).booleanValue())) {
                    z12 = false;
                }
                return Boolean.valueOf(z12);
            case 11:
                mx mxVar = (mx) this.CH;
                int i109 = this.CG;
                h9.c6 c6Var5 = (h9.c6) this.CJ;
                h9.cf cfVar = (h9.cf) this.CK;
                View view = mxVar.B;
                Rect rect = new Rect();
                view.getWindowVisibleDisplayFrame(rect);
                int i110 = rect.top;
                int i111 = rect.bottom;
                m1.bh bhVar = (m1.bh) c6Var5.getValue();
                k2.f fVarQ = (bhVar == null || !bhVar.H()) ? k2.f.G : i3.b.Q(bhVar.B5(0L), o6.p.B4(bhVar.P()));
                int i112 = i110 + i109;
                int i113 = i111 - i109;
                float f = fVarQ.C;
                if (f <= i111) {
                    float f22 = fVarQ.F;
                    if (f22 >= i110) {
                        iD = p72.c.D(Math.max(f - i112, i113 - f22));
                    } else {
                        iD = i113 - i112;
                    }
                } else {
                    iD = i113 - i112;
                }
                cfVar.P(Math.max(iD, 0));
                return p51.b2.B;
            case 12:
                c42.l lVar = (c42.l) this.CH;
                Object obj = this.CJ;
                String str5 = (String) this.CK;
                int i114 = this.CG;
                c42.g gVarB5 = c42.l.B5(lVar);
                gVarB5.D = obj;
                gVarB5.H = e8.l.B8(str5, ":original");
                gVarB5.P(i114);
                c43.k kVarN = h45.b3.N(i114, i114);
                c26.p pVar2 = c42.m.B;
                gVarB5.H().B(c42.m.C, kVarN);
                return gVarB5.B();
            case 13:
                i56.m mVar = (i56.m) this.CH;
                int i115 = this.CG;
                i57.g gVar = (i57.g) this.CJ;
                i56.r rVar = (i56.r) this.CK;
                i56.m.M(mVar, gVar);
                i57.c cVar = i57.c.CH;
                Set set = i56.r.G;
                rVar.B(cVar, null);
                i56.p.M(i115, null, "timeout");
                return p51.b2.B;
            case 14:
                i99.bt btVar = (i99.bt) this.CH;
                int i116 = this.CG;
                i99.f0 f0Var = (i99.f0) this.CJ;
                p69.b bVar2 = (p69.b) this.CK;
                i99.f1 f1VarBS = btVar.BS();
                if (f1VarBS != null && ((cxVar = btVar.CJ) == null || !cxVar.F())) {
                    boolean z13 = i116 == 1;
                    if (z13) {
                        z8 = p70.q.H(f0Var.B, f1VarBS.C);
                    }
                    if (z8) {
                        if (z13 && btVar.CB()) {
                            btVar.L();
                        }
                        if (!z8) {
                            if (z13) {
                                btVar.DC(false);
                            }
                            i99.b1 b1Var2 = new i99.b1(i116, f0Var.B, f0Var.C, f1VarBS.C);
                            btVar.CK.setValue(new i99.bs(f0Var, !z13));
                            cxVar2 = btVar.CL;
                            if (cxVar2 != null) {
                                cxVar2.J(null);
                            }
                            btVar.CL = btVar.B(i99.bt.GR, new i99.bg(btVar, (byte) 9));
                            btVar.D7(b1Var2);
                        }
                        bVar2.invoke();
                    } else if (btVar.BT() && ((list = f1VarBS.B) == null || !list.isEmpty())) {
                        Iterator it3 = list.iterator();
                        do {
                            if (it3.hasNext()) {
                            }
                        } while (!p70.q.H(((i99.f0) it3.next()).B, f0Var.B));
                        if (z13 || f1VarBS.B.size() != 1) {
                            if (z13) {
                                btVar.L();
                            }
                            if (!z8) {
                                if (z13) {
                                    btVar.DC(false);
                                }
                                i99.b1 b1Var3 = new i99.b1(i116, f0Var.B, f0Var.C, f1VarBS.C);
                                btVar.CK.setValue(new i99.bs(f0Var, !z13));
                                cxVar2 = btVar.CL;
                                if (cxVar2 != null) {
                                    cxVar2.J(null);
                                }
                                btVar.CL = btVar.B(i99.bt.GR, new i99.bg(btVar, (byte) 9));
                                btVar.D7(b1Var3);
                            }
                            bVar2.invoke();
                        }
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                int i117 = this.CG;
                int[] iArr = (int[]) this.CH;
                j84.h4 h4Var = (j84.h4) this.CJ;
                p69.b bVar3 = (p69.b) this.CK;
                p51.b2 b2Var = p51.b2.B;
                int i118 = i117 - iArr[0];
                iArr[0] = i117;
                if (i118 > 0 && h4Var.H() && !h4Var.G()) {
                    j84.h3 h3VarK = h4Var.K();
                    Object objInvoke = bVar3.invoke();
                    Iterator it4 = h3VarK.M().iterator();
                    do {
                        next2 = null;
                        if (it4.hasNext()) {
                            next2 = it4.next();
                        }
                        h2Var = (j84.h2) next2;
                        if (h2Var != null) {
                            int i119 = (int) (h2Var.D & 4294967295L);
                            iK = p76.v.K((Math.min((int) (h2Var.F & 4294967295L), i118) + i119) - ((h3VarK.J() - h3VarK.G()) - i118), 0, Math.max(i119, 0));
                            if (iK > 0) {
                                h4Var.B(h4Var.D(), iK + h4Var.C());
                            }
                        }
                    } while (!((j84.h2) next2).C.equals(objInvoke));
                    h2Var = (j84.h2) next2;
                    if (h2Var != null) {
                        int i1110 = (int) (h2Var.D & 4294967295L);
                        iK = p76.v.K((Math.min((int) (h2Var.F & 4294967295L), i118) + i1110) - ((h3VarK.J() - h3VarK.G()) - i118), 0, Math.max(i1110, 0));
                        if (iK > 0) {
                            h4Var.B(h4Var.D(), iK + h4Var.C());
                        }
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                bn0 bn0Var = (bn0) this.CH;
                int i120 = this.CG;
                x3 x3Var = (x3) this.CJ;
                j84.kw kwVar = (j84.kw) this.CK;
                if (bn0Var.BZ == i120 && !x3Var.D()) {
                    z10 = ((Boolean) kwVar.B.invoke()).booleanValue();
                }
                return Boolean.valueOf(z10);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                x3 x3Var2 = (x3) this.CH;
                p69.b bVar4 = (p69.b) this.CJ;
                h9.cf cfVar2 = (h9.cf) this.CK;
                int i121 = this.CG;
                boolean zBooleanValue = ((Boolean) bVar4.invoke()).booleanValue();
                boolean z14 = cfVar2.N() > 0;
                if (zBooleanValue) {
                    boolean zD = x3Var2.D();
                    h9.cf cfVar3 = x3Var2.V;
                    if (zD || z14 || cfVar3.N() > x3Var2.T.N()) {
                        iM = cfVar3.N();
                    } else {
                        iM = x3Var2.M();
                    }
                } else {
                    iM = x3Var2.M();
                }
                return Integer.valueOf(iM <= 0 ? 0 : iM + i121);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                int i122 = this.CG;
                p69.g gVar2 = (p69.g) this.CH;
                j81.g8 g8Var = (j81.g8) this.CJ;
                h9.cf cfVar4 = (h9.cf) this.CK;
                if (i122 == 0) {
                    b5.X(1, cfVar4);
                }
                gVar2.invoke(g8Var);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                j85.hx hxVar = (j85.hx) this.CH;
                int i123 = this.CG;
                o6.d dVar = (o6.d) this.CJ;
                p69.b bVar5 = (p69.b) this.CK;
                h9.cf cfVar5 = hxVar.B;
                return Integer.valueOf(Math.max(j85.hx.B(i123 - cfVar5.N(), dVar), ((Number) bVar5.invoke()).intValue()) + cfVar5.N());
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((p69.k) this.CH).invoke((k05.bv) this.CJ, Integer.valueOf(this.CG), (k05.bt) this.CK);
                return p51.b2.B;
            case 21:
                p69.g gVar3 = (p69.g) this.CH;
                k07.dv dvVar = (k07.dv) this.CJ;
                int i124 = this.CG;
                k07.dd ddVar = (k07.dd) this.CK;
                gVar3.invoke(dvVar.B(5, 2, Integer.valueOf(i124), j78.bj.M(ddVar)));
                ddVar.P1(Integer.valueOf(i124));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p69.g gVar4 = (p69.g) this.CH;
                int i125 = this.CG;
                p90.b8 b8Var2 = (p90.b8) this.CJ;
                e6.b8 b8Var3 = (e6.b8) this.CK;
                gVar4.invoke(Integer.valueOf(i125));
                p90.b9.BF(b8Var2, null, 0, new e54.c8(b8Var3, i125, b), 3);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                k13.h hVar = (k13.h) this.CH;
                j99.g gVar5 = (j99.g) this.CJ;
                int i126 = this.CG;
                p69.b bVar6 = (p69.b) this.CK;
                hVar.NZ(gVar5, i126);
                bVar6.invoke();
                return p51.b2.B;
            case 24:
                com.anthropic.claude.ui.composeactivity.b.T((com.anthropic.claude.ui.composeactivity.b) this.CH, (Intent) this.CJ, this.CG, (Bundle) this.CK);
                return p51.b2.B;
            case 25:
                p70.b4 b4Var = (p70.b4) this.CH;
                l8.b2 b2Var2 = (l8.b2) this.CJ;
                int i127 = this.CG;
                h9.c6 c6Var6 = (h9.c6) this.CK;
                if (Math.abs(b4Var.CF) > ((l8.bk) b2Var2).B() * 70.0f) {
                    k3.b3 b3Var = k87.bw.B;
                    ((p69.g) c6Var6.getValue()).invoke(Integer.valueOf(((int) Math.signum(b4Var.CF)) * i127));
                }
                return p51.b2.B;
            case 26:
                return new o6.h(l02.fv.B4((l02.fv) this.CH, this.CG, ((o6.h) ((p69.b) this.CJ).invoke()).CF, ((o6.h) ((p69.b) this.CK).invoke()).CF));
            case 27:
                p93.d1 d1Var = (p93.d1) this.CH;
                int i128 = this.CG;
                p69.b bVar7 = (p69.b) this.CJ;
                AtomicReference atomicReference = (AtomicReference) this.CK;
                if (((Number) d1Var.getValue()).intValue() > i128) {
                    z11 = true;
                    if (((Boolean) bVar7.invoke()).booleanValue() && ((h3Var = (l19.h3) atomicReference.get()) == null || !((l19.j9) h3Var).K8())) {
                        z11 = false;
                    }
                } else {
                    z11 = false;
                }
                return Boolean.valueOf(z11);
            case 28:
                l32.b2 b2Var3 = (l32.b2) this.CH;
                l19.d5 d5Var = (l19.d5) this.CJ;
                g8.c5 c5Var = (g8.c5) this.CK;
                int i129 = this.CG;
                l32.w wVar = null;
                if (b2Var3 != null) {
                    b85 b85Var = (b85) b2Var3.G.CL;
                    l32.w wVar2 = b85Var instanceof l32.w ? (l32.w) b85Var : null;
                    if (wVar2 != null) {
                        wVar = new l32.w(wVar2.CF, wVar2.CG, d5Var, wVar2.CJ, wVar2.CK, wVar2.CL, wVar2.CM, wVar2.CN, 256);
                    }
                }
                return new b58.b7(wVar, c5Var, i129);
            default:
                List list3 = (List) this.CH;
                n4.bq bqVar = (n4.bq) this.CJ;
                n4.bs bsVar2 = (n4.bs) this.CK;
                int i130 = this.CG;
                int size = list3.size();
                int[] iArr2 = new int[size];
                for (int i131 = 0; i131 < size; i131++) {
                    iArr2[i131] = ((int) (n4.bq.B(bqVar, p79.x.F8((String) list3.get(i131), 200), bsVar2, 0, false, 0, 0L, null, null, null, false, 2044).D >> 32)) + i130;
                }
                return iArr2;
        }
    }

    public /* synthetic */ k2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CG = i;
        this.CJ = obj2;
        this.CK = obj3;
    }

    public /* synthetic */ k2(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CG = i;
        this.CK = obj3;
    }

    public /* synthetic */ k2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CK = obj3;
        this.CG = i;
    }
}
