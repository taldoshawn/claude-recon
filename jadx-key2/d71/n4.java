package d71;

import d98.bg6;
import d98.c51;
import d98.cz6;
import d98.cz9;
import d98.db4;
import e89.sw;
import i97.xl;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class n4 implements h9.b5 {
    public final /* synthetic */ byte B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;

    public n4(db4 db4Var, Object obj) {
        this.B = (byte) 8;
        this.C = db4Var;
        this.D = (String) obj;
    }

    @Override // h9.b5
    public final void B() {
        byte b = this.B;
        Object obj = this.D;
        Object obj2 = this.C;
        switch (b) {
            case 0:
                h9.cj cjVar = ((d69.g1) obj2).M8;
                if (((m4.dt) cjVar.getValue()) == ((m4.dt) obj)) {
                    cjVar.setValue(null);
                }
                break;
            case 1:
                ((r5) obj2).H.remove(obj);
                break;
            case 2:
                h9.cj cjVar2 = ((d69.g1) obj2).MG;
                if (((p93.p) cjVar2.getValue()) == ((p93.p) obj)) {
                    cjVar2.setValue(null);
                }
                break;
            case 3:
                d72.hb hbVar = (d72.hb) obj;
                h9.cj cjVar3 = ((d72.jg) obj2).NF;
                if (((d72.hb) cjVar3.getValue()) == hbVar) {
                    cjVar3.setValue(null);
                }
                break;
            case 4:
                if (!((Boolean) ((p69.b) obj2).invoke()).booleanValue()) {
                    ((d72.pd) obj).C.setValue(null);
                }
                break;
            case 5:
                d77.h hVar = (d77.h) obj2;
                if (((p69.b) hVar.KL.getValue()) == ((gq) obj)) {
                    hVar.KL.setValue(null);
                }
                break;
            case 6:
                d77.d dVar = (d77.d) obj2;
                d77.fh fhVar = (d77.fh) obj;
                d77.fs fsVar = dVar.B;
                String str = dVar.C;
                j4.b1 b1Var = fsVar.K8;
                if (b1Var.get(str) == fhVar) {
                    b1Var.remove(str);
                }
                break;
            case 7:
                ((d98.mm) obj2).R1.C(obj);
                break;
            case 8:
                db4 db4Var = (db4) obj2;
                p51.k kVar = (p51.k) db4Var.H.getValue();
                if (p70.q.H(kVar != null ? kVar.CF : null, (String) obj)) {
                    db4Var.H.setValue(null);
                }
                break;
            case 9:
                cz9 cz9Var = (cz9) obj2;
                cz6 cz6Var = (cz6) obj;
                cz9Var.getClass();
                cz6Var.G = null;
                cz9Var.K.remove(cz6Var);
                break;
            case 10:
                ((p69.g) ((h9.c6) obj).getValue()).invoke(obj2);
                break;
            case 11:
                ((bg6) obj2).H((h0.jh) obj, false);
                break;
            case 12:
                h9.c6 c6Var = (h9.c6) obj;
                if (((k65.w) c6Var.getValue()) == ((k65.w) obj2)) {
                    c6Var.setValue(null);
                }
                break;
            case 13:
                ((l54.g) obj2).Q((l54.b) obj);
                break;
            case 14:
                e32.rp rpVar = (e32.rp) obj2;
                rpVar.L = false;
                rpVar.P = null;
                rpVar.Q = null;
                if (rpVar.M() != e32.rq.CJ) {
                    rpVar.N(((e32.n) obj).C);
                }
                break;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                h9.cf cfVar = ((e32.rb) obj2).B;
                cfVar.P(cfVar.N() - 1);
                ((e32.gf) obj).invoke();
                break;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                ((e33.bj) obj2).F.remove(obj);
                break;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                g00.bs bsVar = ((e99.t) obj2).P.B;
                if (bsVar.N == ((d72.gq) obj)) {
                    bsVar.N = null;
                }
                break;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                d98.mm.PP((d98.mm) obj2, (e6.b8) obj, 2);
                break;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                ((k51.m) obj2).B(false);
                ((h9.c6) obj).setValue(false);
                break;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((j4.b1) ((e48.c1) obj2).S.CG).remove((e48.b3) obj);
                break;
            case 21:
                xl xlVar = (xl) obj2;
                i97.g6 g6Var = (i97.g6) obj;
                if (g6Var != null && xlVar.B3() == g6Var) {
                    xlVar.CJ(null);
                    xlVar.CM(null);
                    break;
                }
                break;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((e8.cf) obj2).CH.N(obj);
                break;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                e84.t tVar = (e84.t) obj2;
                if (tVar.M == ((e84.l) obj)) {
                    tVar.M = null;
                }
                break;
            case 24:
                p90.b8 b8Var = (p90.b8) obj;
                e89.ld ldVar = (e89.ld) obj2;
                p90.b8 b8Var2 = ldVar.C;
                if (b8Var2 != null && b8Var2 != b8Var) {
                    p90.cx cxVar = ldVar.D;
                    if ((cxVar != null ? cxVar.BQ() : null) != p90.b9.B5(b8Var.CG())) {
                    }
                }
                ldVar.B.F(0.0f);
                break;
            case 25:
                io.sentry.internal.debugmeta.d dVar2 = (io.sentry.internal.debugmeta.d) obj2;
                j4.x xVar = (j4.x) dVar2.CF;
                h9.cj cjVar4 = (h9.cj) dVar2.CG;
                sw swVar = (sw) obj;
                xVar.remove(swVar);
                if (!((j4.x) dVar2.CF).contains(swVar)) {
                    e89.m9 m9Var = (e89.m9) cjVar4.getValue();
                    if (p70.q.H(m9Var != null ? m9Var.B : null, swVar)) {
                        cjVar4.setValue(null);
                    }
                }
                break;
            case 26:
                ((Set) obj2).add(((e55.d4) obj).getKey());
                break;
            case 27:
                e99.dn dnVar = (e99.dn) obj2;
                if (((e83.h) ((h9.cj) dnVar.B6.D).getValue()) == ((e83.h) obj)) {
                    ((h9.cj) dnVar.B6.D).setValue(null);
                }
                break;
            case 28:
                ((z9.x) obj2).F((d47.v) obj);
                break;
            default:
                e99.d6 d6Var = (e99.d6) obj2;
                if (((c51) d6Var.C.getValue()) == ((c51) obj)) {
                    d6Var.C.setValue(null);
                }
                break;
        }
    }

    public n4(Object obj, h9.dq dqVar) {
        this.B = (byte) 10;
        this.C = obj;
        this.D = (h9.c6) dqVar;
    }

    public n4(k51.m mVar, h9.c6 c6Var, e89.qk qkVar) {
        this.B = (byte) 19;
        this.C = mVar;
        this.D = c6Var;
    }

    public /* synthetic */ n4(Object obj, Object obj2, byte b) {
        this.B = b;
        this.C = obj;
        this.D = obj2;
    }
}
