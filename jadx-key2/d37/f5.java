package d37;

import androidx.lifecycle.LifecycleDestroyedException;
import com.anthropic.claude.mainactivity.MainActivity;
import com.anthropic.claude.signinreport.AfterSignInReportWorker;
import d98.bb2;
import d98.bb9;
import j84.bt6;
import java.io.IOException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class f5 extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public /* synthetic */ boolean CH;
    public final /* synthetic */ Object CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(Map map, boolean z, boolean z8, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 15;
        this.CJ = map;
        this.CG = z;
        this.CH = z8;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        Object obj2 = this.CJ;
        switch (b) {
            case 0:
                f5 f5Var = new f5((h9.cq) obj2, fVar, (byte) 0);
                f5Var.CH = ((Boolean) obj).booleanValue();
                return f5Var;
            case 1:
                f5 f5Var2 = new f5((j9) obj2, fVar, (byte) 1);
                f5Var2.CH = ((Boolean) obj).booleanValue();
                return f5Var2;
            case 2:
                f5 f5Var3 = new f5((i62.d1) obj2, fVar, (byte) 2);
                f5Var3.CH = ((Boolean) obj).booleanValue();
                return f5Var3;
            case 3:
                return new f5(this.CH, obj2, fVar, (byte) 3);
            case 4:
                return new f5(this.CH, obj2, fVar, (byte) 4);
            case 5:
                return new f5(this.CG, this.CH, (p69.b) obj2, fVar);
            case 6:
                return new f5(this.CH, obj2, fVar, (byte) 6);
            case 7:
                f5 f5Var4 = new f5((e81.hq) obj2, fVar, (byte) 7);
                f5Var4.CH = ((Boolean) obj).booleanValue();
                return f5Var4;
            case 8:
                f5 f5Var5 = new f5((f67.f) obj2, fVar, (byte) 8);
                f5Var5.CH = ((Boolean) obj).booleanValue();
                return f5Var5;
            case 9:
                f5 f5Var6 = new f5((MainActivity) obj2, fVar, (byte) 9);
                f5Var6.CH = ((Boolean) obj).booleanValue();
                return f5Var6;
            case 10:
                f5 f5Var7 = new f5((i02.d3) obj2, fVar, (byte) 10);
                f5Var7.CH = ((Boolean) obj).booleanValue();
                return f5Var7;
            case 11:
                f5 f5Var8 = new f5((j49.cg) obj2, fVar, (byte) 11);
                f5Var8.CH = ((Boolean) obj).booleanValue();
                return f5Var8;
            case 12:
                f5 f5Var9 = new f5((j69.t) obj2, fVar, (byte) 12);
                f5Var9.CH = ((Boolean) obj).booleanValue();
                return f5Var9;
            case 13:
                f5 f5Var10 = new f5((j71.b) obj2, fVar, (byte) 13);
                f5Var10.CH = ((Boolean) obj).booleanValue();
                return f5Var10;
            case 14:
                f5 f5Var11 = new f5((j86.bt) obj2, fVar, (byte) 14);
                f5Var11.CH = ((Boolean) obj).booleanValue();
                return f5Var11;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return new f5((Map) obj2, this.CG, this.CH, fVar);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return new f5(obj2, this.CH, fVar, (byte) 16);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                f5 f5Var12 = new f5((m06.d) obj2, fVar, (byte) 17);
                f5Var12.CH = ((Boolean) obj).booleanValue();
                return f5Var12;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return new f5(this.CH, obj2, fVar, (byte) 18);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return new f5(obj2, this.CH, fVar, (byte) 19);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                f5 f5Var13 = new f5((k73.fc) obj2, fVar, (byte) 20);
                f5Var13.CH = ((Boolean) obj).booleanValue();
                return f5Var13;
            default:
                return new f5(obj2, this.CH, fVar, (byte) 21);
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x029b  */
    /* JADX WARN: Code duplicated, block: B:202:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:85:0x0222  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        h94.x xVar;
        byte b = this.CF;
        p59.b bVar = p59.b.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CJ;
        byte b44 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b56 = 1;
        switch (b) {
            case 0:
                boolean z = this.CH;
                p51.j.F(obj);
                if (!this.CG && z) {
                    long j = d44.z.C;
                    this.CH = z;
                    this.CG = true;
                    if (p90.b9.W(j, this) == bVar) {
                        return bVar;
                    }
                }
                ((h9.cq) obj2).setValue(Boolean.valueOf(z));
                return b2Var;
            case 1:
                j9 j9Var = (j9) obj2;
                boolean z8 = this.CH;
                p51.j.F(obj);
                if (!this.CG && !z8 && ((Boolean) j9Var.J.invoke()).booleanValue()) {
                    p93.cg cgVarBX = h9.j.BX(new b6.bd(j9Var, (byte) 18));
                    j8 j8Var = new j8((Object) j9Var, (p58.f) (objArr2 == true ? 1 : 0), (byte) (objArr == true ? 1 : 0));
                    this.CH = z8;
                    this.CG = true;
                    if (p93.v.P(cgVarBX, j8Var, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 2:
                boolean z10 = this.CH;
                p51.j.F(obj);
                if (this.CG || !z10) {
                    return b2Var;
                }
                this.CH = z10;
                this.CG = true;
                i62.bj bjVar = (i62.bj) ((i62.d1) obj2);
                bjVar.S(new c69.h(bjVar, this, (byte) 17));
                return bVar;
            case 3:
                p51.j.F(obj);
                if (this.CG) {
                    ((bb2) obj2).D.L(false);
                } else if (this.CH) {
                    long j30 = bb9.B;
                    this.CG = true;
                    if (p90.b9.W(j30, this) == bVar) {
                        return bVar;
                    }
                    ((bb2) obj2).D.L(false);
                }
                return b2Var;
            case 4:
                p51.j.F(obj);
                if (!this.CG && this.CH) {
                    h14.hm hmVar = (h14.hm) obj2;
                    this.CG = true;
                    Object objB = hmVar.D.B(hmVar.C, d5.cp.CF, new d81.bc_(), this);
                    if (objB != bVar) {
                        objB = b2Var;
                    }
                    if (objB != bVar) {
                        objB = b2Var;
                    }
                    if (objB == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 5:
                p51.j.F(obj);
                if (this.CG && this.CH) {
                    ((p69.b) obj2).invoke();
                }
                return b2Var;
            case 6:
                boolean z11 = this.CH;
                p51.j.F(obj);
                if (!this.CG && !z11) {
                    long j60 = e32.bd.F;
                    this.CG = true;
                    if (p90.b9.W(j60, this) == bVar) {
                        return bVar;
                    }
                }
                ((boolean[]) obj2)[0] = z11;
                return b2Var;
            case 7:
                boolean z12 = this.CH;
                p51.j.F(obj);
                if (!this.CG && z12) {
                    e81.hq hqVar = (e81.hq) obj2;
                    f86.n nVar = hqVar.B;
                    e81.hp hpVar = new e81.hp(hqVar, b56);
                    this.CH = z12;
                    this.CG = true;
                    if (nVar.B(hpVar, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 8:
                boolean z13 = this.CH;
                p51.j.F(obj);
                if (!this.CG) {
                    g12.k kVar = ((f67.f) obj2).C;
                    if (z13) {
                        this.CH = z13;
                        this.CG = true;
                        if (kVar.C(this) == bVar) {
                            return bVar;
                        }
                    } else {
                        kVar.B();
                    }
                }
                return b2Var;
            case 9:
                MainActivity mainActivity = (MainActivity) obj2;
                boolean z14 = this.CH;
                p51.j.F(obj);
                if (!this.CG && z14) {
                    z9.x lifecycle = mainActivity.getLifecycle();
                    p98.f fVar = p90.bm.B;
                    p91.d dVar = p96.q.B.CK;
                    boolean zFD = dVar.FD(getContext());
                    z9.w wVar = z9.w.CJ;
                    if (zFD) {
                        xVar = new h94.x((byte) 12);
                        this.CH = z14;
                        this.CG = true;
                        if (l58.b.BZ(lifecycle, wVar, zFD, dVar, xVar, this) == bVar) {
                            return bVar;
                        }
                    } else {
                        if (lifecycle.C() == z9.w.CF) {
                            throw new LifecycleDestroyedException();
                        }
                        if (lifecycle.C().compareTo(wVar) < 0) {
                            xVar = new h94.x((byte) 12);
                            this.CH = z14;
                            this.CG = true;
                            if (l58.b.BZ(lifecycle, wVar, zFD, dVar, xVar, this) == bVar) {
                                return bVar;
                            }
                        }
                    }
                }
                int i = MainActivity.LM;
                mainActivity.L0 = z14;
                h94.b4.C(mainActivity, z14);
                return b2Var;
            case 10:
                boolean z15 = this.CH;
                p51.j.F(obj);
                if (!this.CG) {
                    i02.d3 d3Var = (i02.d3) obj2;
                    if (z15) {
                        hx hxVar = new hx(d3Var.G, (byte) 26);
                        h41.l lVar = new h41.l(d3Var, (byte) 6);
                        this.CH = z15;
                        this.CG = true;
                        if (hxVar.B(lVar, this) == bVar) {
                            return bVar;
                        }
                    } else {
                        d3Var.G(i02.cv.GATE_OFF);
                    }
                }
                return b2Var;
            case 11:
                j49.cg cgVar = (j49.cg) obj2;
                boolean z16 = this.CH;
                p51.j.F(obj);
                if (this.CG) {
                    if (((Boolean) cgVar.F.invoke()).booleanValue()) {
                        p90.b9.BF(cgVar.B, null, 0, new j01.c3((Object) cgVar, (byte) 25), 3);
                    }
                } else if (z16) {
                    p80.h hVar = p80.j.CG;
                    long jW = p80.l.W(10, p80.m.SECONDS);
                    this.CH = z16;
                    this.CG = true;
                    if (p90.b9.W(jW, this) == bVar) {
                        return bVar;
                    }
                    if (((Boolean) cgVar.F.invoke()).booleanValue()) {
                        p90.b9.BF(cgVar.B, null, 0, new j01.c3((Object) cgVar, (byte) 25), 3);
                    }
                }
                return b2Var;
            case 12:
                boolean z17 = this.CH;
                p51.j.F(obj);
                boolean z18 = false;
                if (this.CG) {
                    if (((Boolean) obj).booleanValue()) {
                        z18 = true;
                    }
                } else if (z17) {
                    j69.t tVar = (j69.t) obj2;
                    this.CH = z17;
                    this.CG = true;
                    obj = tVar.D(new j69.s(tVar, this, b56));
                    if (obj == bVar) {
                        return bVar;
                    }
                    if (((Boolean) obj).booleanValue()) {
                        z18 = true;
                    }
                }
                return Boolean.valueOf(z18);
            case 13:
                j71.b bVar2 = (j71.b) obj2;
                String str = bVar2.D;
                String str2 = bVar2.C;
                boolean z19 = this.CH;
                p51.j.F(obj);
                if (!this.CG) {
                    c08.b2 b2Var2 = new c08.b2(AfterSignInReportWorker.class);
                    p51.k[] kVarArr = {new p51.k("account", str2), new p51.k("organization", str), new p51.k("queued_at", new Long(bVar2.H.D())), new p51.k("sign_in_sent_token", Boolean.valueOf(z19))};
                    b70.b3 b3Var = new b70.b3((byte) 1);
                    for (int i24 = 0; i24 < 4; i24++) {
                        p51.k kVar2 = kVarArr[i24];
                        b3Var.D((String) kVar2.CF, kVar2.CG);
                    }
                    c08.b2 b2Var3 = (c08.b2) ((c08.b2) ((c08.b2) ((c08.b2) b2Var2.M(b3Var.C())).B(f04.ds.DM(str2))).B(f04.ds.DN(str2, str))).H(new c08.d(14));
                    TimeUnit timeUnit = TimeUnit.MINUTES;
                    c08.b3 b3Var2 = (c08.b3) ((c08.b2) ((c08.b2) b2Var3.L(1L, timeUnit)).G(1, 1L, timeUnit)).C();
                    p58.k kVarC9 = m90.jk.C9(p90.cr.CG, bVar2.J.C());
                    i54.bt btVar = new i54.bt((Object) bVar2, (Object) b3Var2, (byte) 28);
                    this.CH = z19;
                    this.CG = true;
                    if (p90.b9.BX(kVarC9, btVar, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 14:
                boolean z20 = this.CH;
                p51.j.F(obj);
                if (!this.CG && z20) {
                    j86.p pVar = ((j86.bt) obj2).B;
                    this.CH = z20;
                    this.CG = true;
                    if (pVar.D(new d54.h(pVar, this, (byte) 20)) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p51.j.F(obj);
                j93.bv bvVar = j93.bv.B;
                j93.bv.C((Map) obj2, this.CG, this.CH);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p51.j.F(obj);
                if (!this.CG) {
                    d3.g gVar = (d3.g) obj2;
                    Float f = new Float(this.CH ? 1.0f : 0.0f);
                    d3.ck ckVar = j93.cp.C;
                    this.CG = true;
                    if (d3.g.C(gVar, f, ckVar, null, null, this, 12) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                boolean z21 = this.CH;
                p51.j.F(obj);
                boolean z22 = this.CG;
                while (z21) {
                    k19.c cVar = new k19.c((m06.d) obj2, (byte) 7);
                    this.CH = z21;
                    this.CG = true;
                    if (h9.j.B7(getContext()).BT(cVar, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                p51.j.F(obj);
                if (!this.CG && this.CH) {
                    this.CG = true;
                    if (((k65.w) obj2).C(this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p51.j.F(obj);
                if (!this.CG) {
                    k69.q qVar = (k69.q) obj2;
                    boolean z23 = this.CH;
                    this.CG = true;
                    qVar.getClass();
                    if (qVar.B(z23, new k59.fk(qVar, this, b56)) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                boolean z24 = this.CH;
                p51.j.F(obj);
                if (!this.CG && z24) {
                    k73.fc fcVar = (k73.fc) obj2;
                    this.CH = z24;
                    this.CG = true;
                    int i39 = k73.fc.K;
                    byte b78 = 23;
                    Object objB2 = p93.v.B0(new d38.ck(fcVar.D.CM, b78)).B(new bt6(fcVar, b78), this);
                    if (objB2 != bVar) {
                        objB2 = b2Var;
                    }
                    if (objB2 == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            default:
                p51.j.F(obj);
                if (!this.CG) {
                    k59.fl flVar = (k59.fl) obj2;
                    boolean z25 = this.CH;
                    this.CG = true;
                    flVar.getClass();
                    if (flVar.B(z25, new k59.fk(flVar, this, b44)) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(boolean z, boolean z8, p69.b bVar, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 5;
        this.CG = z;
        this.CH = z8;
        this.CJ = bVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f5(Object obj, boolean z, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CJ = obj;
        this.CH = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f5(boolean z, Object obj, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CH = z;
        this.CJ = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f5(Object obj, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CJ = obj;
    }
}
