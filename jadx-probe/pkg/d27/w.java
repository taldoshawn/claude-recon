package d27;

import d54.ss;
import d72.d3;
import e90.bk;
import g59.b1;
import h82.dj;
import i97.m5;
import j82.fh;
import j83.bd;
import j84.bs6;
import j84.z7;
import k51.c0;
import k59.cz;
import k61.bg;
import k87.bc_;
import k89.b5;
import kotlin.KotlinNothingValueException;
import p51.b2;
import p90.b9;

/* JADX INFO: loaded from: classes5.dex */
public final class w extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(boolean z) {
        super(2, null);
        this.CH = (byte) 14;
        this.CJ = z;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p80.m mVar = p80.m.SECONDS;
        b2 b2Var = b2.B;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                long j = com.anthropic.claude.api.result.c.B;
                this.CJ = true;
                return b9.W(j, this) == bVar ? bVar : b2Var;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return g65.f.BB(new g36.q((p58.f) this, (byte) 17)) == bVar ? bVar : b2Var;
            case 2:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p80.h hVar = p80.j.CG;
                long jW = p80.l.W(1, mVar);
                this.CJ = true;
                return b9.W(jW, this) == bVar ? bVar : b2Var;
            case 3:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                long j30 = d53.h.B;
                this.CJ = true;
                return b9.W(j30, this) == bVar ? bVar : b2Var;
            case 4:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                j07.k kVar = j07.k.M;
                this.CJ = true;
                return kVar.B(this) == bVar ? bVar : b2Var;
            case 5:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                long j60 = d3.N;
                this.CJ = true;
                return b9.W(j60, this) == bVar ? bVar : b2Var;
            case 6:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                long j68 = d3.N;
                this.CJ = true;
                return b9.W(j68, this) == bVar ? bVar : b2Var;
            case 7:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                long j90 = e76.z.B8;
                this.CJ = true;
                return b9.W(j90, this) == bVar ? bVar : b2Var;
            case 8:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p80.h hVar2 = p80.j.CG;
                long jW2 = p80.l.W(4, mVar);
                this.CJ = true;
                return b9.W(jW2, this) == bVar ? bVar : b2Var;
            case 9:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                long j100 = bk.K1;
                this.CJ = true;
                return b9.W(j100, this) == bVar ? bVar : b2Var;
            case 10:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return b9.V(5000L, this) == bVar ? bVar : b2Var;
            case 11:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return b9.V(400L, this) == bVar ? bVar : b2Var;
            case 12:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                long j101 = g36.j.B;
                this.CJ = true;
                return b9.W(j101, this) == bVar ? bVar : b2Var;
            case 13:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                dj djVar = (dj) ss.H(dj.class, null);
                this.CJ = true;
                return djVar.R(false, true, this) == bVar ? bVar : b2Var;
            case 14:
                p51.j.F(obj);
                if (this.CJ) {
                    return null;
                }
                return h88.l.CG;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                try {
                    if (this.CJ) {
                        p51.j.F(obj);
                        throw new KotlinNothingValueException();
                    }
                    p51.j.F(obj);
                    this.CJ = true;
                    b9.N(this);
                    return bVar;
                } catch (Throwable th) {
                    i52.c.B();
                    throw th;
                }
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                long j102 = m5.M;
                this.CJ = true;
                return b9.W(j102, this) == bVar ? bVar : b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p80.h hVar3 = p80.j.CG;
                long jW3 = p80.l.W(10, mVar);
                this.CJ = true;
                return b9.W(jW3, this) == bVar ? bVar : b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return b9.V(250L, this) == bVar ? bVar : b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                b1 b1Var = b1.B;
                Object objQ = b1.Q(new g59.b0(this, (byte) 0));
                return objQ == bVar ? bVar : objQ;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                long j103 = bd.C;
                this.CJ = true;
                return b9.W(j103, this) == bVar ? bVar : b2Var;
            case 21:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                long j104 = j78.m5.D;
                this.CJ = true;
                return b9.W(j104, this) == bVar ? bVar : b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                long j105 = fh.BX;
                this.CJ = true;
                return b9.W(j105, this) == bVar ? bVar : b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                long j106 = z7.B;
                this.CJ = true;
                return b9.W(j106, this) == bVar ? bVar : b2Var;
            case 24:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return b9.V(500L, this) == bVar ? bVar : b2Var;
            case 25:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                long j107 = bs6.B;
                this.CJ = true;
                return b9.W(j107, this) == bVar ? bVar : b2Var;
            case 26:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                long j108 = c0.F;
                this.CJ = true;
                return b9.W(j108, this) == bVar ? bVar : b2Var;
            case 27:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                cz czVar = new cz((byte) 8);
                this.CJ = true;
                p58.k kVar2 = this.CG;
                kVar2.getClass();
                return h9.j.B7(kVar2).BT(czVar, this) == bVar ? bVar : b2Var;
            case 28:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                long j109 = bg.D;
                this.CJ = true;
                return b9.W(j109, this) == bVar ? bVar : b2Var;
            default:
                p51.j.F(obj);
                if (!this.CJ) {
                    k89.bd bdVar = (k89.bd) ss.H(k89.bd.class, null);
                    bc_ bc_Var = new bc_((byte) 10);
                    this.CJ = true;
                    if (bdVar.H(bc_Var, this) == bVar) {
                        return bVar;
                    }
                }
                ((k89.b2) ((b5) ss.H(b5.class, null))).C(false);
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(byte b) {
        super(2, null);
        this.CH = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(Object obj, byte b) {
        super(2, null);
        this.CH = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(byte b, int i, p58.f fVar) {
        super(i, fVar);
        this.CH = b;
    }
}
