package d37;

import android.os.MessageQueue;
import android.view.KeyEvent;
import com.anthropic.claude.app.shell.content.CoworkSessionHint;
import com.anthropic.claude.chat.navigation.Chat;
import com.anthropic.router.model.Destination;
import d71.n4;
import d71.qs;
import d72.ns;
import d72.nz;
import d72.r4;
import d98.b55;
import d98.br7;
import d98.cv4;
import d98.d03;
import d98.d06;
import d98.d07;
import d98.db4;
import d98.mm;
import d98.w4;
import d98.zq;
import e89.ln;
import e89.lp;
import e89.lq;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class hz implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public hz(db4 db4Var, Object obj) {
        this.CF = (byte) 16;
        this.CG = db4Var;
        this.CH = (String) obj;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x023f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0251  */
    /* JADX WARN: Code duplicated, block: B:83:0x0255  */
    /* JADX WARN: Code duplicated, block: B:84:0x0262  */
    /* JADX WARN: Code duplicated, block: B:97:0x02b0  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        g53.f fVar;
        boolean z;
        lq lqVar;
        String strN;
        k51.bk bkVar;
        switch (this.CF) {
            case 0:
                return Boolean.valueOf(((h8) this.CG).B(((g65.m) obj).B, (p69.j) this.CH));
            case 1:
                String str = ((k32.dg) obj).B;
                g53.m mVar = (g53.m) this.CG;
                String str2 = (String) this.CH;
                g16.b9 b9Var = g16.b9.H;
                b9Var.getClass();
                String str3 = "UserScope:" + str2 + ":" + str;
                synchronized (mVar.V) {
                    g16.b4 b4VarN = mVar.B.N(b9Var, str3);
                    if (b4VarN == null) {
                        b4VarN = null;
                    }
                    fVar = b4VarN != null ? new g53.f(b4VarN) : null;
                    break;
                }
                return Boolean.valueOf((fVar != null ? fVar.B : null) != null);
            case 2:
                String str4 = ((k32.bp) obj).B;
                ((h9.cf) ((h9.bm) this.CG)).N();
                return Boolean.valueOf(((e59.h) this.CH).B3(str4));
            case 3:
                k32.bp bpVar = (k32.bp) ((p69.g) this.CG).invoke(d55.bh.S((r4) obj, ((d55.c) this.CH).C));
                String str5 = bpVar != null ? bpVar.B : null;
                if (str5 != null) {
                    return new k32.bp(str5);
                }
                return null;
            case 4:
                ((k58.bb) this.CG).M((List) ((p69.g) this.CH).invoke(new k32.f2(((k32.f2) obj).B)));
                return p51.b2.B;
            case 5:
                ((k54.k) this.CH).B(g65.m.BD(new CoworkSessionHint(j77.z.C1(((k32.f5) obj).B)).R7(((f33.gq) ((g16.b2) this.CG).G(f33.gq.class, null)).C), "no_universal_links"), "OnOpenSharedCodeSessionEffect");
                return p51.b2.B;
            case 6:
                ((k58.bb) this.CG).L.invoke(new l04.d6((Destination) new Chat(d55.k1.C((b55) this.CH, ((k32.bp) obj).B)), "onDemandOne", (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1020));
                return p51.b2.B;
            case 7:
                ((d72.fg) this.CG).invoke(((List) this.CH).get(((Number) obj).intValue()));
                return nz.CH;
            case 8:
                ((d72.fg) this.CG).invoke(((List) this.CH).get(((Number) obj).intValue()));
                return nz.CN;
            case 9:
                ((qs) this.CG).invoke(((List) this.CH).get(((Number) obj).intValue()));
                return nz.CK;
            case 10:
                long j = ((k2.d) obj).B;
                h9.c6 c6Var = (h9.c6) this.CH;
                boolean z8 = d81.bh.B;
                c6Var.setValue(Boolean.TRUE);
                ((d81.b) this.CG).C.invoke();
                return p51.b2.B;
            case 11:
                int iIntValue = ((Number) obj).intValue();
                return ((d71.dm) this.CG).invoke(Integer.valueOf(iIntValue), ((List) this.CH).get(iIntValue));
            case 12:
                KeyEvent keyEvent = ((l6.d) obj).B;
                h9.c6 c6Var2 = (h9.c6) this.CG;
                if (((Boolean) c6Var2.getValue()).booleanValue()) {
                    z = l6.c.B(((long) keyEvent.getKeyCode()) << 32, 266287972352L);
                }
                if (z && l6.g.R(keyEvent) == 1) {
                    h9.c6 c6Var3 = (h9.c6) this.CH;
                    if (((Boolean) c6Var2.getValue()).booleanValue()) {
                        c6Var2.setValue(Boolean.FALSE);
                        ((p69.b) c6Var3.getValue()).invoke();
                    }
                }
                return Boolean.valueOf(z);
            case 13:
                String str6 = ((k32.d5) obj).B;
                String str7 = (String) d98.fq.G(((mm) this.CG).NM, str6);
                if (str7 == null || f60.gz.B0((f60.db) this.CH, str6)) {
                    return null;
                }
                return str7;
            case 14:
                String str8 = ((k32.d5) obj).B;
                p83.l lVar = ((mm) this.CG).PZ.D().BL().B;
                f88.k3 k3Var = (f88.k3) d98.fq.H(lVar, str8);
                if (k3Var == null) {
                    Collection collectionValues = lVar.values();
                    if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                        lqVar = (lq) ((e50.z) this.CH).invoke();
                        if (!p70.q.H(lqVar, ln.CH)) {
                            if (!(lqVar instanceof lp)) {
                                o80.k.X();
                                return null;
                            }
                            ((lp) lqVar).CF.invoke(new k32.d5(str8));
                        }
                    } else {
                        Iterator it = collectionValues.iterator();
                        while (it.hasNext()) {
                            String str9 = ((f88.k3) it.next()).B4;
                            boolean zEquals = false;
                            if (str9 != null) {
                                zEquals = str9.equals(str8);
                            }
                            if (zEquals) {
                            }
                        }
                        lqVar = (lq) ((e50.z) this.CH).invoke();
                        if (!p70.q.H(lqVar, ln.CH)) {
                            if (!(lqVar instanceof lp)) {
                                o80.k.X();
                                return null;
                            }
                            ((lp) lqVar).CF.invoke(new k32.d5(str8));
                        }
                    }
                } else if (!k3Var.M && k3Var.B5 == null) {
                    lqVar = (lq) ((e50.z) this.CH).invoke();
                    if (!p70.q.H(lqVar, ln.CH)) {
                        if (!(lqVar instanceof lp)) {
                            o80.k.X();
                            return null;
                        }
                        ((lp) lqVar).CF.invoke(new k32.d5(str8));
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((w4) this.CG).S.invoke(new k32.d5(((d03) ((d07) this.CH)).B), Integer.valueOf(((Number) obj).intValue()));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return new n4((db4) this.CG, (String) this.CH);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                br7 br7Var = (br7) obj;
                h9.c6 c6Var4 = (h9.c6) this.CH;
                e4.d3 d3Var = zq.B;
                p69.j jVar = ((w4) c6Var4.getValue()).D;
                if (jVar != null) {
                    p69.b bVar = (p69.b) ((m3.cf) this.CG).B;
                    List list = bVar != null ? (List) bVar.invoke() : null;
                    if (list == null) {
                        list = p52.b9.CF;
                    }
                    jVar.invoke(list, br7Var);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((p69.j) this.CH).invoke(new k32.d5(((d03) ((d07) this.CG)).B), (String) obj);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                ((d98.cs) this.CG).Z.invoke(new k32.d5(((d06) ((d07) this.CH)).B), (c89.cd) obj);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                int iIntValue2 = ((Number) obj).intValue();
                return ((d81.q) this.CG).invoke(Integer.valueOf(iIntValue2), ((List) this.CH).get(iIntValue2));
            case 21:
                int iIntValue3 = ((Number) obj).intValue();
                return ((d81.q) this.CG).invoke(Integer.valueOf(iIntValue3), ((List) this.CH).get(iIntValue3));
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                b55 b55Var = (b55) this.CH;
                if (((e92.jt) this.CG).K() == e92.jr.CG) {
                    strN = b55Var.P();
                } else if (zBooleanValue) {
                    strN = b55Var.G.C(false);
                    b55Var.B0(strN);
                } else {
                    strN = b55Var.N();
                }
                return new k32.bp(strN);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                ((MessageQueue) this.CG).removeIdleHandler((cv4) this.CH);
                return p51.b2.B;
            case 24:
                String str10 = ((k32.d5) obj).B;
                ((k51.hp) this.CG).B(str10);
                h14.h3 h3Var = (h14.h3) this.CH;
                e00.hc hcVar = new e00.hc(str10);
                l08.j jVar2 = h3Var.B;
                if (((e00.hf) h3Var.G()) instanceof e00.hc) {
                    jVar2.H(new h14.h2((byte) 2), new d51.q(hcVar, (byte) 26));
                } else {
                    h3Var.X(hcVar);
                }
                return p51.b2.B;
            case 25:
                return ((d99.c) this.CG).invoke(((List) this.CH).get(((Number) obj).intValue()));
            case 26:
                com.anthropic.claude.chat.bottomsheet.dq dqVar = (com.anthropic.claude.chat.bottomsheet.dq) this.CG;
                l01.b.M(((l01.bd) this.CH).B.D(), dqVar.CG, dqVar.CF, new e00.g6(dqVar, (byte) 3));
                return new e00.bz((byte) 2);
            case 27:
                e65.c6 c6Var5 = (e65.c6) ((Map) ((h9.dq) this.CH).getValue()).get(new k32.fm(((k32.fm) obj).B));
                return Boolean.valueOf(c6Var5 != null ? ((Boolean) ((p69.g) this.CG).invoke(c6Var5)).booleanValue() : false);
            case 28:
                return ((e00.g3) this.CG).invoke(((List) this.CH).get(((Number) obj).intValue()));
            default:
                if (ns.C0((mm) this.CG, ((k32.d5) obj).B, false, 6) && (bkVar = (k51.bk) this.CH) != null) {
                    bkVar.D(null);
                }
                return p51.b2.B;
        }
    }

    public hz(p69.j jVar, d07 d07Var) {
        this.CF = (byte) 18;
        this.CH = jVar;
        this.CG = d07Var;
    }

    public /* synthetic */ hz(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }
}
