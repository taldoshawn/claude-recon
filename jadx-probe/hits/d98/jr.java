package d98;

/* JADX INFO: loaded from: classes.dex */
public final class jr extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public final /* synthetic */ mm CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jr(mm mmVar, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CH = mmVar;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        mm mmVar = this.CH;
        switch (b) {
            case 0:
                return new jr(mmVar, fVar, (byte) 0);
            case 1:
                return new jr(mmVar, fVar, (byte) 1);
            case 2:
                return new jr(mmVar, fVar, (byte) 2);
            case 3:
                return new jr(mmVar, fVar, (byte) 3);
            case 4:
                return new jr(mmVar, fVar, (byte) 4);
            case 5:
                return new jr(mmVar, fVar, (byte) 5);
            case 6:
                return new jr(mmVar, fVar, (byte) 6);
            case 7:
                return new jr(mmVar, fVar, (byte) 7);
            case 8:
                return new jr(mmVar, fVar, (byte) 8);
            case 9:
                return new jr(mmVar, fVar, (byte) 9);
            case 10:
                return new jr(mmVar, fVar, (byte) 10);
            case 11:
                return new jr(mmVar, fVar, (byte) 11);
            case 12:
                return new jr(mmVar, fVar, (byte) 12);
            case 13:
                return new jr(mmVar, fVar, (byte) 13);
            case 14:
                return new jr(mmVar, fVar, (byte) 14);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return new jr(mmVar, fVar, (byte) 15);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return new jr(mmVar, fVar, (byte) 16);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return new jr(mmVar, fVar, (byte) 17);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return new jr(mmVar, fVar, (byte) 18);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return new jr(mmVar, fVar, (byte) 19);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return new jr(mmVar, fVar, (byte) 20);
            case 21:
                return new jr(mmVar, fVar, (byte) 21);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return new jr(mmVar, fVar, (byte) 22);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return new jr(mmVar, fVar, (byte) 23);
            case 24:
                return new jr(mmVar, fVar, (byte) 24);
            case 25:
                return new jr(mmVar, fVar, (byte) 25);
            case 26:
                return new jr(mmVar, fVar, (byte) 26);
            case 27:
                return new jr(mmVar, fVar, (byte) 27);
            case 28:
                return new jr(mmVar, fVar, (byte) 28);
            default:
                return new jr(mmVar, fVar, (byte) 29);
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0227  */
    /* JADX WARN: Code duplicated, block: B:187:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:228:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:230:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:238:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:240:0x04da  */
    /* JADX WARN: Code duplicated, block: B:244:0x04e4  */
    /* JADX WARN: Instruction removed from duplicated block: B:238:0x04cb, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        f04.b0 b0VarH;
        d89.lg lgVar;
        String str;
        f04.bs bsVar;
        boolean z;
        boolean z8;
        s0 s0Var;
        g21.k kVar;
        b64 b64Var;
        Object objB;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = p59.b.CF;
        mm mmVar = this.CH;
        byte b44 = 8;
        byte b56 = 2;
        byte b78 = 5;
        byte b88 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object[] objArr9 = 0;
        Object[] objArr10 = 0;
        Object[] objArr11 = 0;
        byte b100 = 1;
        byte b101 = 3;
        byte b102 = 19;
        byte b103 = 21;
        byte b104 = 22;
        switch (b) {
            case 0:
                bh9 bh9Var = mmVar.X3;
                String str2 = mmVar.RP;
                p51.j.F(obj);
                if (this.CG) {
                    b0VarH = bh9Var.H();
                    if (b0VarH == null) {
                        b0VarH = null;
                    }
                    lgVar = null;
                    if (b0VarH != null) {
                        lgVar = (d89.lg) bsVar.L().getValue();
                    }
                    obj2 = b2Var;
                    if (lgVar == null) {
                        k32.bp bpVar = (k32.bp) mmVar.KG.H().getValue();
                        if (bpVar != null) {
                        }
                        if (str != null) {
                            bh9Var.F(d89.mk.NAVIGATED_AWAY, false);
                        } else {
                            bh9Var.F(d89.mk.NAVIGATED_AWAY, false);
                        }
                    }
                } else {
                    e81.f7 f7Var = mmVar.K8;
                    this.CG = true;
                    if (f7Var.DQ(str2, this) != obj2) {
                        b0VarH = bh9Var.H();
                        if (b0VarH == null) {
                            b0VarH = null;
                        }
                        lgVar = null;
                        if (b0VarH != null && (bsVar = b0VarH.B) != null) {
                            lgVar = (d89.lg) bsVar.L().getValue();
                        }
                        obj2 = b2Var;
                        if (lgVar == null) {
                            k32.bp bpVar2 = (k32.bp) mmVar.KG.H().getValue();
                            str = bpVar2 != null ? bpVar2.B : null;
                            if (str != null || str.equals(str2)) {
                                bh9Var.F(d89.mk.NAVIGATED_AWAY, false);
                            }
                        }
                    }
                }
                return obj2;
            case 1:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                p93.p pVarB0 = p93.v.B0(g10.b.F(new jf(mmVar, (byte) 29)));
                js jsVar = new js(mmVar, objArr == true ? 1 : 0);
                this.CG = true;
                return pVarB0.B(jsVar, this) == obj2 ? obj2 : b2Var;
            case 2:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                this.CG = true;
                p51.p pVar = pd.B;
                Object objB2 = new d54.d1(g10.b.F(new n4(mmVar, (byte) 17)), mmVar, (byte) 6).B(new js(mmVar, b102), this);
                if (objB2 != obj2) {
                    objB2 = b2Var;
                }
                return objB2 == obj2 ? obj2 : b2Var;
            case 3:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                e92.m6 m6Var = mmVar.B79;
                this.CG = true;
                m6Var.getClass();
                Object objP = p93.v.P(g10.b.F(new e92.m3(m6Var, b100)), new e92.m5(m6Var, null, (byte) 1), this);
                if (objP != obj2) {
                    objP = b2Var;
                }
                return objP == obj2 ? obj2 : b2Var;
            case 4:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                e92.m6 m6Var2 = mmVar.B79;
                this.CG = true;
                m6Var2.getClass();
                Object objP2 = p93.v.P(g10.b.F(new e92.m3(m6Var2, b56)), new e92.m5(m6Var2, null, (byte) 0), this);
                if (objP2 != obj2) {
                    objP2 = b2Var;
                }
                return objP2 == obj2 ? obj2 : b2Var;
            case 5:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                e92.m6 m6Var3 = mmVar.B79;
                this.CG = true;
                if (g36.s.H(m6Var3.M)) {
                    z = ((Boolean) ((g10.d) m6Var3.C.N).getValue()).booleanValue();
                }
                m6Var3.B6 = z;
                Object objB3 = g10.b.F(new e92.m3(m6Var3, b101)).B(new e92.m4(m6Var3, (byte) 0), this);
                if (objB3 != obj2) {
                    objB3 = b2Var;
                }
                return objB3 == obj2 ? obj2 : b2Var;
            case 6:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                e92.m6 m6Var4 = mmVar.B79;
                this.CG = true;
                m6Var4.getClass();
                Object objB4 = g10.b.F(new e92.m3(m6Var4, objArr2 == true ? 1 : 0)).B(new e92.m4(m6Var4, (byte) 1), this);
                if (objB4 != obj2) {
                    objB4 = b2Var;
                }
                return objB4 == obj2 ? obj2 : b2Var;
            case 7:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                p70.b7 b7Var = new p70.b7();
                p93.m mVarB1 = p93.v.B1(g10.b.F(new jt(mmVar, objArr4 == true ? 1 : 0)), new fs((byte) 27), p93.v.C);
                jv jvVar = new jv(b7Var, mmVar, (byte) (objArr3 == true ? 1 : 0));
                this.CG = true;
                return mVarB1.B(jvVar, this) == obj2 ? obj2 : b2Var;
            case 8:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                e32.mz mzVar = mmVar.B81;
                this.CG = true;
                mzVar.getClass();
                Object objB5 = g10.b.F(new e92.bl(mzVar, b78)).B(new b28(mzVar, b104), this);
                if (objB5 != obj2) {
                    objB5 = b2Var;
                }
                return objB5 == obj2 ? obj2 : b2Var;
            case 9:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                p93.cg cgVarBX = h9.j.BX(new jt(mmVar, b56));
                js jsVar2 = new js(mmVar, b100);
                this.CG = true;
                Object objB6 = cgVarBX.B(new j25.bg(jsVar2, (byte) 21), this);
                if (objB6 != obj2) {
                    objB6 = b2Var;
                }
                return objB6 == obj2 ? obj2 : b2Var;
            case 10:
                p51.j.F(obj);
                if (!this.CG) {
                    p93.cf cfVar = mmVar.N6;
                    js jsVar3 = new js(mmVar, b56);
                    this.CG = true;
                    if (cfVar.CF.B(jsVar3, this) == obj2) {
                        return obj2;
                    }
                }
                o80.k.N();
                return null;
            case 11:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                cv cvVar = mmVar.B57;
                this.CG = true;
                cvVar.getClass();
                Object objB7 = g10.b.F(new ct(cvVar, b56)).B(new d37.gp(cvVar.W, b78), this);
                if (objB7 != obj2) {
                    objB7 = b2Var;
                }
                return objB7 == obj2 ? obj2 : b2Var;
            case 12:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                cv cvVar2 = mmVar.B57;
                this.CG = true;
                cvVar2.getClass();
                Object objB8 = g10.b.F(new ct(cvVar2, objArr5 == true ? 1 : 0)).B(new c13.r(new p70.b7(), cvVar2, (byte) 12), this);
                if (objB8 != obj2) {
                    objB8 = b2Var;
                }
                return objB8 == obj2 ? obj2 : b2Var;
            case 13:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                d54.d1 d1VarF = g10.b.F(new jt(mmVar, (byte) 4));
                js jsVar4 = new js(mmVar, b101);
                this.CG = true;
                return d1VarF.B(jsVar4, this) == obj2 ? obj2 : b2Var;
            case 14:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                e48.c1 c1Var = mmVar.R0;
                jt jtVar = new jt(mmVar, b78);
                this.CG = true;
                c1Var.getClass();
                Object objB9 = g10.b.F(new e27.c(jtVar, c1Var, b102)).B(new b28(c1Var, b44), this);
                if (objB9 != obj2) {
                    objB9 = b2Var;
                }
                return objB9 == obj2 ? obj2 : b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p51.j.F(obj);
                if (this.CG) {
                    z8 = mmVar.S4;
                    s0Var = mmVar.KX;
                    kVar = s0Var.B;
                    b64Var = b64.C;
                    b64Var.getClass();
                    obj2 = b2Var;
                    if (z8 == g21.p.N(kVar, b64.CL())) {
                        g21.k kVar2 = s0Var.B;
                        b64Var.getClass();
                        g21.p.C(kVar2, b64.CL());
                    }
                } else {
                    d54.d1 d1VarF2 = g10.b.F(new jt(mmVar, b44));
                    c69.b bVar = new c69.b((byte) 18, b56, objArr6 == true ? 1 : 0);
                    this.CG = true;
                    if (p93.v.B7(d1VarF2, bVar, this) != obj2) {
                        z8 = mmVar.S4;
                        s0Var = mmVar.KX;
                        kVar = s0Var.B;
                        b64Var = b64.C;
                        b64Var.getClass();
                        obj2 = b2Var;
                        if (z8 == g21.p.N(kVar, b64.CL()) && !mmVar.PZ.F().LX) {
                            g21.k kVar3 = s0Var.B;
                            b64Var.getClass();
                            g21.p.C(kVar3, b64.CL());
                        }
                    }
                }
                return obj2;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p51.j.F(obj);
                if (!this.CG) {
                    p90.b4 b4Var = mmVar.M3.getDefault();
                    d38.gp gpVar = new d38.gp((Object) mmVar, (boolean) (objArr8 == true ? 1 : 0), (p58.f) (objArr7 == true ? 1 : 0), (byte) 7);
                    this.CG = true;
                    if (p90.b9.BX(b4Var, gpVar, this) == obj2) {
                        return obj2;
                    }
                }
                mmVar.NQ.setValue(Boolean.TRUE);
                mmVar.NP.C();
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                g39.b7 b7Var2 = mmVar.L5;
                d54.d1 d1VarF3 = g10.b.F(new lj(mmVar, (byte) 18));
                this.CG = true;
                b7Var2.getClass();
                Object objP3 = p93.v.P(d1VarF3, new e89.bl(b7Var2, (p58.f) null, (byte) 25), this);
                if (objP3 != obj2) {
                    objP3 = b2Var;
                }
                return objP3 == obj2 ? obj2 : b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                p51.p pVar2 = mmVar.B96;
                try {
                    if (!this.CG) {
                        p51.j.F(obj);
                        f67.f fVar = (f67.f) pVar2.getValue();
                        if (fVar != null) {
                            this.CG = true;
                            Object objP4 = p93.v.P(fVar.B, new d37.f5(fVar, null, (byte) 8), this);
                            if (objP4 != obj2) {
                                objP4 = b2Var;
                            }
                            if (objP4 != obj2) {
                            }
                        }
                        return obj2;
                    }
                    p51.j.F(obj);
                    f67.f fVar2 = (f67.f) pVar2.getValue();
                    obj2 = b2Var;
                    if (fVar2 != null) {
                        fVar2.C.B();
                    }
                    return obj2;
                } catch (Throwable th) {
                    f67.f fVar3 = (f67.f) pVar2.getValue();
                    if (fVar3 != null) {
                        fVar3.C.B();
                    }
                    throw th;
                }
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                this.CG = true;
                return mmVar.XR(new kh(mmVar, this, b100)) == obj2 ? obj2 : b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                this.CG = true;
                return mmVar.PB(new kh(mmVar, this, objArr9 == true ? 1 : 0)) == obj2 ? obj2 : b2Var;
            case 21:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                this.CG = true;
                mmVar.B08(new lt(mmVar, this, b100));
                return obj2;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                e64.w wVar = mmVar.R6;
                jt jtVar2 = new jt(mmVar, (byte) 20);
                jt jtVar3 = new jt(mmVar, b103);
                this.CG = true;
                if (wVar.KJ.isEmpty() || (objB = g10.b.F(new e54.bw(jtVar2, wVar, jtVar3, (byte) 13)).B(new b28(wVar, (byte) 13), this)) != obj2) {
                    objB = b2Var;
                }
                return objB == obj2 ? obj2 : b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                p51.j.F(obj);
                if (this.CG) {
                    o80.k.N();
                    return null;
                }
                c63.d dVar = (c63.d) mmVar.PX.CG;
                this.CG = true;
                dVar.getClass();
                dVar.B7(new e39.bn(dVar, this, (byte) 29));
                return obj2;
            case 24:
                p51.j.F(obj);
                if (this.CG) {
                    o80.k.N();
                    return null;
                }
                e57.k kVar4 = mmVar.WN;
                this.CG = true;
                kVar4.getClass();
                kVar4.L(new c69.h(kVar4, this, (byte) 5));
                return obj2;
            case 25:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                this.CG = true;
                b76.bg bgVar = n6.B;
                n6.C(mmVar, new l1(this));
                return obj2;
            case 26:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                e92.bj bjVar = mmVar.BG5;
                this.CG = true;
                bjVar.getClass();
                Object objT = p90.b9.T(new e89.bl(bjVar, (p58.f) null, (byte) 1), this);
                if (objT != obj2) {
                    objT = b2Var;
                }
                return objT == obj2 ? obj2 : b2Var;
            case 27:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                p90.b4 b4VarB = mmVar.M3.B();
                jr jrVar = new jr(mmVar, objArr10 == true ? 1 : 0, (byte) 26);
                this.CG = true;
                return p90.b9.BX(b4VarB, jrVar, this) == obj2 ? obj2 : b2Var;
            case 28:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                d54.d1 d1VarF4 = g10.b.F(new jt(mmVar, b104));
                k0 k0Var = new k0(mmVar, objArr11 == true ? 1 : 0, b100);
                this.CG = true;
                return p93.v.P(d1VarF4, k0Var, this) == obj2 ? obj2 : b2Var;
            default:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                p93.m mVarB2 = p93.v.B1(g10.b.F(new jt(mmVar, (byte) 23)), new fs((byte) 28), p93.v.C);
                mq mqVar = new mq(mmVar, b88);
                this.CG = true;
                return mVarB2.B(mqVar, this) == obj2 ? obj2 : b2Var;
        }
    }
}
