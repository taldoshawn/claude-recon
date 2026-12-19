package d37;

import android.telephony.TelephonyManager;
import com.anthropic.claude.core.telemetry.SilentException;
import d54.b08;
import d54.bj1;
import d54.bj7;
import f33.dj9;
import java.util.Iterator;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class h4 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ Object CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(boolean z, l08.j jVar) {
        super(2, null);
        this.CH = (byte) 13;
        this.CJ = z;
        this.CK = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d9 A[LOOP:0: B:107:0x01d2->B:109:0x01d9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:229:0x01e5 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        String networkCountryIso;
        Iterator it;
        h48.ff ffVar;
        l04.bb bbVar;
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = p59.b.CF;
        Object obj3 = this.CK;
        byte b44 = 2;
        byte b56 = 3;
        p58.f fVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b78 = 6;
        switch (b) {
            case 0:
                hk hkVar = (hk) obj3;
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                c67.bf bfVar = new c67.bf(p93.v.J(new hg(hkVar, objArr2 == true ? 1 : 0)), hkVar, b56);
                h3 h3Var = new h3(hkVar, objArr == true ? 1 : 0);
                this.CJ = true;
                return bfVar.B(h3Var, this) == obj2 ? obj2 : b2Var;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                f43.g gVar = (f43.g) obj3;
                this.CJ = true;
                gVar.getClass();
                Object objB = new ff(h9.j.BX(new f41.gf((Object) gVar, (byte) 14)), (byte) 25).B(new dj9((Object) gVar, (byte) 9), this);
                if (objB != obj2) {
                    objB = b2Var;
                }
                return objB == obj2 ? obj2 : b2Var;
            case 2:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                c82.m mVar = ((d38.d) obj3).C;
                this.CJ = true;
                c82.n nVar = (c82.n) mVar;
                i22.k kVar = nVar.B;
                i22.m mVar2 = new i22.m(i22.bh.CF, "bootstrap");
                mVar2.H("Cache-Control", "no-cache, no-store");
                d38.bx bxVar = nVar.C;
                if (bxVar == null || !bxVar.B()) {
                    mVar2.R = true;
                }
                mVar2.S = true;
                mVar2.V = true;
                mVar2.S("growthbook_format", "sdk");
                mVar2.R("include_system_prompts", Boolean.FALSE);
                Object objC = kVar.C(mVar2.C(), g51.p.B(c78.bz.class), this);
                return objC == obj2 ? obj2 : objC;
            case 3:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                d38.cl clVar = (d38.cl) obj3;
                this.CJ = true;
                return clVar.H(new d38.cg(clVar, this, (byte) 0)) == obj2 ? obj2 : b2Var;
            case 4:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                d38.d dVar = ((d38.fw) obj3).H;
                this.CJ = true;
                Object objB2 = dVar.B(new c67.bp(dVar, this, (byte) 5));
                return objB2 == obj2 ? obj2 : objB2;
            case 5:
                p51.j.F(obj);
                if (!this.CJ) {
                    g67.bv bvVar = ((d39.bk) obj3).B;
                    this.CJ = true;
                    obj = bvVar.B(false, this);
                    if (obj == obj2) {
                        return obj2;
                    }
                }
                return Boolean.valueOf(obj == g67.bt.CF);
            case 6:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                d94.c2 c2Var = ((d40.n) obj3).B;
                this.CJ = true;
                c2Var.K();
                return b2Var == obj2 ? obj2 : b2Var;
            case 7:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                e81.f7 f7Var = ((d40.w) obj3).B;
                this.CJ = true;
                return f7Var.CZ(this) == obj2 ? obj2 : b2Var;
            case 8:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                i33.t tVar = ((d43.j) obj3).CH;
                this.CJ = true;
                return tVar.B(this) == obj2 ? obj2 : b2Var;
            case 9:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p93.cg cgVarBX = h9.j.BX((d45.cv) obj3);
                cm cmVar = new cm((byte) 6, 2, null);
                this.CJ = true;
                return p93.v.B7(cgVarBX, cmVar, this) == obj2 ? obj2 : b2Var;
            case 10:
                p51.j.F(obj);
                h9.cj cjVar = ((d44.hc) obj3).G;
                if (((Boolean) cjVar.getValue()) == null) {
                    cjVar.setValue(Boolean.valueOf(this.CJ));
                }
                return b2Var;
            case 11:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                h80.c3 c3Var = ((d45.ch) obj3).G;
                this.CJ = true;
                return c3Var.B(g33.h.USER_INITIATED_FORGET, true, this) == obj2 ? obj2 : b2Var;
            case 12:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                com.anthropic.claude.app.main.q qVar = ((com.anthropic.claude.app.main.j) obj3).D;
                this.CJ = true;
                return qVar.invoke(this) == obj2 ? obj2 : b2Var;
            case 13:
                p51.j.F(obj);
                if (this.CJ) {
                    g59.b1 b1Var = g59.b1.B;
                    g59.b1.C("Internal settings closed so a waiting request could open", new g59.b2[0], "Log");
                }
                ((l08.j) obj3).H(new d47.c((byte) 7), new d47.s((byte) 11));
                return b2Var;
            case 14:
                d48.d2 d2Var = (d48.d2) obj3;
                try {
                    if (this.CJ) {
                        p51.j.F(obj);
                        return b2Var;
                    }
                    p51.j.F(obj);
                    d13.b bVar = (d13.b) d2Var.L.getValue();
                    String str = d2Var.C;
                    String strH = d2Var.G.H();
                    try {
                        TelephonyManager telephonyManager = (TelephonyManager) d2Var.H.B.getSystemService(TelephonyManager.class);
                        if (telephonyManager == null || (networkCountryIso = telephonyManager.getNetworkCountryIso()) == null || networkCountryIso.length() == 0) {
                            networkCountryIso = null;
                        }
                    } catch (UnsupportedOperationException unused) {
                    }
                    this.CJ = true;
                    return ((d13.c) bVar).B(str, strH, networkCountryIso, this) == obj2 ? obj2 : b2Var;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e14) {
                    SilentException.B(new SilentException("Could not read or send a new account's time zone and network country: ".concat(i3.b.B4(e14))), g59.z.CG, null, 6);
                    return b2Var;
                }
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                d48.dh dhVar = (d48.dh) obj3;
                p51.j.F(obj);
                if (this.CJ) {
                    it = dhVar.F.iterator();
                    while (true) {
                        obj2 = b2Var;
                        if (it.hasNext()) {
                            dhVar.B.remove((String) it.next());
                        }
                    }
                } else {
                    p93.cg cgVarBX2 = h9.j.BX(new b72.h(dhVar, (byte) 24));
                    cm cmVar2 = new cm((byte) 11, 2, null);
                    this.CJ = true;
                    if (p93.v.B7(cgVarBX2, cmVar2, this) != obj2) {
                        it = dhVar.F.iterator();
                        while (true) {
                            obj2 = b2Var;
                            if (it.hasNext()) {
                                dhVar.B.remove((String) it.next());
                            }
                        }
                    }
                }
                return obj2;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    if (p90.b9.V(500L, this) == obj2) {
                        return obj2;
                    }
                }
                ((d50.dg) obj3).K(d50.cg.CH);
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p51.j.F(obj);
                if (this.CJ || (ffVar = (h48.ff) obj3) == null) {
                    return b2Var;
                }
                this.CJ = true;
                return ffVar.C(new h43.bh(ffVar, this, b56)) == obj2 ? obj2 : b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                ((d94.c2) obj3).K();
                return b2Var == obj2 ? obj2 : b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                p93.cz czVar = ((l04.b6) obj3).D;
                d27.t tVar2 = new d27.t((byte) 10, b44, fVar);
                this.CJ = true;
                Object objB7 = p93.v.B7(czVar, tVar2, this);
                return objB7 == obj2 ? obj2 : objB7;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                i33.b5 b5Var = new i33.b5(h9.j.BX(new bj7((bj1) obj3, (byte) 1)), (byte) 17);
                this.CJ = true;
                Object objB6 = p93.v.B6(b5Var, this);
                return objB6 == obj2 ? obj2 : objB6;
            case 21:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                cm cmVar3 = new cm((byte) 28, 2, null);
                this.CJ = true;
                Object objB8 = p93.v.B7((p93.cz) obj3, cmVar3, this);
                return objB8 == obj2 ? obj2 : objB8;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objInvoke = ((b08) obj3).invoke(this);
                return objInvoke == obj2 ? obj2 : objInvoke;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return ((d07.c) obj3).invoke(this) == obj2 ? obj2 : b2Var;
            case 24:
                p51.j.F(obj);
                k58.bb bbVar2 = (k58.bb) obj3;
                l04.bf bfVar2 = bbVar2.C;
                if (this.CJ && bfVar2 != null) {
                    l04.fq fqVarW = ((l04.cp) bbVar2.B.D.getValue()).W(bfVar2.CF);
                    l04.bf bfVar3 = null;
                    if (fqVarW != null && (bbVar = fqVarW.C) != null) {
                        bfVar3 = new l04.bf(bbVar.B);
                    }
                    if (!p70.q.H(bfVar3, bfVar2)) {
                        bbVar2.G.invoke();
                    }
                }
                return b2Var;
            case 25:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                f34.d0 d0Var = (f34.d0) ((d55.db) obj3).B.G(f34.d0.class, null);
                if (!d0Var.BK()) {
                    return b2Var;
                }
                this.CJ = true;
                return d0Var.BP(false, this) == obj2 ? obj2 : b2Var;
            case 26:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                d56.x xVar = (d56.x) obj3;
                this.CJ = true;
                xVar.getClass();
                Object objB3 = h9.j.BX(new d52.bq(xVar, b44)).B(new h3(xVar, b78), this);
                if (objB3 != obj2) {
                    objB3 = b2Var;
                }
                return objB3 == obj2 ? obj2 : b2Var;
            case 27:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return d58.p.L((g16.m) obj3, new c72.c7(this, (byte) 12)) == obj2 ? obj2 : b2Var;
            case 28:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                d64.dz dzVar = ((d64.bm) obj3).B;
                this.CJ = true;
                dzVar.getClass();
                Object objT = p90.b9.T(new j7(dzVar, (byte) 4), this);
                if (objT != obj2) {
                    objT = b2Var;
                }
                return objT == obj2 ? obj2 : b2Var;
            default:
                d64.dz dzVar2 = (d64.dz) obj3;
                p51.j.F(obj);
                if (!this.CJ) {
                    d55.gp gpVar = dzVar2.D;
                    this.CJ = true;
                    if (gpVar.invoke(this) == obj2) {
                        return obj2;
                    }
                }
                dzVar2.D();
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h4(Object obj, boolean z, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = obj;
        this.CJ = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h4(Object obj, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = obj;
    }
}
