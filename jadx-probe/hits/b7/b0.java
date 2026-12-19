package b7;

import android.net.ConnectivityManager;
import androidx.work.impl.WorkDatabase;
import b6.bd;
import b76.bg;
import c78.bj;
import c78.ch;
import d2.bl;
import d2.bx;
import d2.dd;
import d2.fs;
import d3.d6;
import d3.d8;
import d37.bk;
import d37.f9;
import d37.jg;
import d37.l3;
import d38.d4;
import d38.gj;
import d39.bh;
import d44.bp;
import d44.bw;
import d44.cs;
import d44.fr;
import d44.fv;
import d45.cn;
import d45.d0;
import d54.gg;
import d54.xg;
import d54.zn;
import h34.d1;
import h9.c6;
import h9.cj;
import i13.bt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import l04.g2;
import m4.dt;
import q41.bf;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ b0(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x01f2  */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        Object lVar;
        p58.f fVar = null;
        byte b = 3;
        switch (this.CF) {
            case 0:
                ((r) this.CG).F = (p69.j) this.CH;
                return p51.b2.B;
            case 1:
                ((p70.b2) this.CG).CF = ((Boolean) ((p69.b) this.CH).invoke()).booleanValue();
                return p51.b2.B;
            case 2:
                ((c03.b) ((b76.v) this.CG).CF).B((c02.l) this.CH);
                return p51.b2.B;
            case 3:
                ((c03.b) ((b76.v) this.CG).CF).B((c02.l) this.CH);
                return p51.b2.B;
            case 4:
                c09.b0 b0Var = (c09.b0) this.CG;
                c08.b3 b3Var = (c08.b3) this.CH;
                c09.g gVar = b0Var.H;
                gVar.getClass();
                WorkDatabase workDatabase = b0Var.D;
                workDatabase.getClass();
                c08.b bVar = b0Var.C;
                bVar.getClass();
                List list = b0Var.G;
                list.getClass();
                return q33.k.C1(b0Var, gVar, workDatabase, bVar, list, b3Var.C, b3Var.D);
            case 5:
                b2 b2Var = (b2) this.CG;
                ConnectivityManager connectivityManager = (ConnectivityManager) this.CH;
                synchronized (c13.l.C) {
                    LinkedHashMap linkedHashMap = c13.l.D;
                    linkedHashMap.remove(b2Var);
                    if (linkedHashMap.isEmpty()) {
                        c08.b1 b1VarD = c08.b1.D();
                        String str = c13.s.B;
                        b1VarD.getClass();
                        connectivityManager.unregisterNetworkCallback(c13.l.B);
                        c13.l.H = null;
                        c13.l.F = null;
                        c13.l.G = false;
                    }
                    break;
                }
                return p51.b2.B;
            case 6:
                String str2 = (String) this.CG;
                c09.b0 b0Var2 = (c09.b0) this.CH;
                WorkDatabase workDatabase2 = b0Var2.D;
                workDatabase2.getClass();
                workDatabase2.V(new bd(new c08.t((Object) workDatabase2, (Object) str2, (Object) b0Var2, (byte) 4), b));
                c09.l.C(b0Var2.C, workDatabase2, b0Var2.G);
                return p51.b2.B;
            case 7:
                return ((p69.g) this.CG).invoke((WorkDatabase) this.CH);
            case 8:
                return p52.v.S(new p51.k((c31.j) this.CG, (p70.h) this.CH));
            case 9:
                ((c69.l) this.CG).B.unregisterReceiver((c15.f) this.CH);
                return p51.b2.B;
            case 10:
                d6 d6Var = (d6) this.CG;
                cj cjVar = d6Var.D;
                p69.j jVar = (p69.j) this.CH;
                d8 d8Var = d6Var.B;
                Object objD = d8Var.D();
                bx bxVar = bx.CH;
                boolean zBooleanValue = false;
                if (objD == bxVar && cjVar.getValue() == bxVar) {
                    zBooleanValue = ((Boolean) jVar.invoke(d8Var.D(), cjVar.getValue())).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            case 11:
                d2.d8 d8Var2 = (d2.d8) this.CG;
                bl blVar = (bl) this.CH;
                d8Var2.L();
                d8Var2.P();
                blVar.F();
                dd ddVarD = d8Var2.D();
                if (ddVarD != null) {
                    ddVarD.D();
                }
                return p51.b2.B;
            case 12:
                d37.n nVar = (d37.n) this.CG;
                g21.n nVar2 = (g21.n) this.CH;
                g21.k kVar = nVar.B;
                Boolean boolValueOf = Boolean.valueOf(g21.p.N(kVar, nVar2));
                g21.m mVarP = g21.p.P(kVar, nVar2);
                return new p51.k(boolValueOf, mVarP != null ? mVarP.B() : null);
            case 13:
                return Boolean.valueOf(!((gg) this.CG).C((g74.b1) this.CH));
            case 14:
                i31.j jVar2 = (i31.j) this.CG;
                g21.k kVar2 = (g21.k) this.CH;
                f9 f9Var = new f9(kVar2);
                bt.C.getClass();
                g21.n nVarS = bt.S();
                p51.p pVar = g21.p.B;
                if (nVarS.C(kVar2.M(nVarS)) && jVar2.J.compareAndSet(false, true)) {
                    p90.b9.BF(jVar2.F, jVar2.D.C(), 0, new d1((Object) jVar2, (Object) f9Var, fVar, (byte) 7), 2);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((jg) this.CG).B((g74.b1) ((p69.b) ((c6) this.CH).getValue()).invoke());
                return Boolean.TRUE;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return Boolean.valueOf(((Boolean) ((p69.b) this.CG).invoke()).booleanValue() && ((g20.b) this.CH).H(d01.c.THIRD_PARTY_ANALYTICS) == ch.AVAILABLE);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                h32.h hVar = (h32.h) this.CG;
                g07.b bVar2 = (g07.b) this.CH;
                g20.b bVar3 = hVar.C;
                d01.c cVar = d01.c.CLAUDE_AI_PRODUCT_FEEDBACK;
                if (bVar3.B(cVar)) {
                    z = true;
                    if (!((i59.b) bVar2).B()) {
                        if (bVar3.B(cVar)) {
                            g21.k kVar3 = hVar.B;
                            h32.g.C.getClass();
                            if (!g21.p.N(kVar3, h32.g.J())) {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return ((b64.q) this.CG).BC((bk) this.CH);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                long jS = ((o6.d) this.CG).S(o6.p.B4(((dt) this.CH).B()));
                return e8.l.Q(p72.c.D(o6.k.F(jS)), "Window size ", " x ", p72.c.D(o6.k.D(jS)));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                l3 l3Var = (l3) this.CG;
                String str3 = (String) this.CH;
                if (!str3.equals(l3Var.B)) {
                    l3Var.B = str3;
                    if (!l3Var.D) {
                        l3Var.B();
                    }
                    l3Var.D = true;
                }
                return p51.b2.B;
            case 21:
                gj gjVar = (gj) this.CG;
                try {
                    lVar = new c63.d(gjVar.D, g51.p.B(bj.class), new d3.dd((byte) 27), new bg((byte) 6)).BC(gjVar.C, (bf) this.CH);
                    break;
                } catch (Throwable th) {
                    lVar = new p51.l(th);
                }
                if (lVar instanceof p51.l) {
                    lVar = null;
                }
                return (d4) lVar;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p90.b9.BF((p90.b8) this.CG, null, 0, new d38.b((bh) this.CH, (byte) 5), 3);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                ((bw) this.CG).D.remove((p69.b) this.CH);
                return p51.b2.B;
            case 24:
                cs csVar = (cs) this.CG;
                l04.dt dtVar = (l04.dt) this.CH;
                g35.h hVar2 = (g35.h) csVar.M.invoke(dtVar.B40());
                if (hVar2 == null) {
                    return null;
                }
                List list2 = csVar.K;
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (((fr) it.next()).B(dtVar.B40())) {
                            return null;
                        }
                    }
                }
                return hVar2;
            case 25:
                g66.bg bgVar = (g66.bg) this.CG;
                zn znVar = (zn) ((bp) this.CH);
                return new g2(bgVar.D, bgVar.F, xg.Z(znVar.B, znVar.C, znVar.D));
            case 26:
                d44.g2 g2Var = (d44.g2) this.CG;
                g2Var.B8.remove((fv) this.CH);
                ArrayList arrayList = g2Var.B8;
                if (arrayList.isEmpty()) {
                    g2Var.B9 = null;
                } else {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (((fv) obj).B == g2Var.B9) {
                        }
                    }
                    g2Var.B9 = null;
                }
                return p51.b2.B;
            case 27:
                ((l08.j) this.CG).H(new d0((byte) 1), new fs(new cn(((d45.h) this.CH).B), (byte) 3));
                return p51.b2.B;
            case 28:
                g16.b2 b2Var2 = (g16.b2) this.CG;
                g64.z zVar = (g64.z) this.CH;
                i14.f fVar2 = (i14.f) b2Var2.J(i14.f.class, null);
                boolean z8 = true;
                if (p70.q.H(fVar2 != null ? (i14.j) fVar2.M.getValue() : null, i14.g.B) && !((Boolean) ((g64.w) zVar).T.CF.getValue()).booleanValue()) {
                    z8 = false;
                }
                return Boolean.valueOf(z8);
            default:
                List list3 = (List) this.CG;
                String str4 = (String) this.CH;
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    ((h80.b) it2.next()).B(str4);
                }
                return p51.b2.B;
        }
    }
}
