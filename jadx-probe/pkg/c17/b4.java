package c17;

import d37.ff;
import d37.hb;
import d45.cw;
import d54.dr;
import d68.h7;
import d89.md;
import d89.mf;
import d98.fq;
import d98.lm;
import e38.gk;
import e48.bx;
import e71.cn;
import e92.cb;
import e92.lf;
import f04.fb;
import f15.dx;
import f16.bk2;
import f16.vx;
import f16.zs;
import f19.c3;
import f52.c1;
import f62.dg;
import h83.c5;
import i82.c0;
import j10.l7;
import j10.l8;
import j25.cj;
import java.util.Iterator;
import java.util.List;
import k51.cv;
import l13.d9;
import p93.cd;
import p93.ct;
import p93.cz;

/* JADX INFO: loaded from: classes3.dex */
public final class b4 implements p93.p {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;

    public b4(cz czVar, byte b) {
        this.CF = b;
        switch (b) {
            case 28:
                this.CG = (p94.b3) czVar;
                break;
            default:
                d9 d9Var = d9.CF;
                this.CG = czVar;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:9:0x002a  */
    @Override // p93.p
    public final Object B(p93.q qVar, p58.f fVar) {
        p93.r rVar;
        int i;
        p93.s sVar;
        Iterator it;
        int i24;
        int i39;
        ct ctVar;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj = this.CG;
        p59.b bVar = p59.b.CF;
        byte b44 = 13;
        byte b56 = 0;
        byte b78 = 22;
        byte b88 = 2;
        byte b100 = 16;
        byte b101 = 7;
        switch (b) {
            case 0:
                Object objB = ((b72.r) obj).B(new b3(qVar, b56), fVar);
                return objB == bVar ? objB : b2Var;
            case 1:
                return J(qVar, new c63.c(this, fVar, b101));
            case 2:
                return K(qVar, new md(this, fVar, b100));
            case 3:
                return L(qVar, new lm(this, fVar, (byte) 9));
            case 4:
                return B1(qVar, new lm(this, fVar, (byte) 21));
            case 5:
                return M(qVar, new bx(this, fVar, b44));
            case 6:
                return N(qVar, new lf(this, fVar, (byte) 17));
            case 7:
                return B2(qVar, new lf(this, fVar, (byte) 19));
            case 8:
                return P(qVar, new fb(this, fVar, (byte) 5));
            case 9:
                return B3(qVar, new fb(this, fVar, b101));
            case 10:
                return B8(qVar, new fb(this, fVar, b78));
            case 11:
                return BB(qVar, new fb(this, fVar, (byte) 29));
            case 12:
                return Q(qVar, new zs(this, fVar, b88));
            case 13:
                return B4(qVar, new zs(this, fVar, b44));
            case 14:
                return R(qVar, new c3(this, fVar, b100));
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return S(qVar, new c1(this, fVar, b88));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return B5(qVar, new c1(this, fVar, (byte) 24));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return T(qVar, new h16.bc_(this, fVar, (byte) 11));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return V(qVar, new c5(this, fVar, (byte) 26));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return W(qVar, new i63.z(this, fVar, b56));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return B6(qVar, new i63.z(this, fVar, (byte) 12));
            case 21:
                return X(qVar, new l7(this, fVar, b44));
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return Z(qVar, new cj(this, fVar, b88));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return B0(qVar, new l13.b8(this, fVar, (byte) 6));
            case 24:
                return B7(qVar, new l13.b8(this, fVar, (byte) 8));
            case 25:
                return B9(qVar, new l13.b8(this, fVar, b78));
            case 26:
                if (fVar instanceof p93.r) {
                    rVar = (p93.r) fVar;
                    int i100 = rVar.CG;
                    if ((i100 & Integer.MIN_VALUE) != 0) {
                        rVar.CG = i100 - Integer.MIN_VALUE;
                    } else {
                        rVar = new p93.r(this, fVar);
                    }
                } else {
                    rVar = new p93.r(this, fVar);
                }
                Object objInvoke = rVar.CF;
                int i101 = rVar.CG;
                if (i101 == 0) {
                    p51.j.F(objInvoke);
                    rVar.CJ = qVar;
                    rVar.CK = 0;
                    rVar.CG = 1;
                    objInvoke = ((p69.g) obj).invoke(rVar);
                    i = 0;
                    if (objInvoke != bVar) {
                    }
                    return bVar;
                }
                if (i101 != 1) {
                    if (i101 == 2) {
                        p51.j.F(objInvoke);
                        return b2Var;
                    }
                    p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = rVar.CK;
                qVar = rVar.CJ;
                p51.j.F(objInvoke);
                rVar.CJ = null;
                rVar.CK = i;
                rVar.CG = 2;
                if (qVar.emit(objInvoke, rVar) != bVar) {
                    return b2Var;
                }
                return bVar;
            case 27:
                if (fVar instanceof p93.s) {
                    sVar = (p93.s) fVar;
                    int i102 = sVar.CG;
                    if ((i102 & Integer.MIN_VALUE) != 0) {
                        sVar.CG = i102 - Integer.MIN_VALUE;
                    } else {
                        sVar = new p93.s(this, fVar);
                    }
                } else {
                    sVar = new p93.s(this, fVar);
                }
                Object obj2 = sVar.CF;
                int i103 = sVar.CG;
                if (i103 == 0) {
                    p51.j.F(obj2);
                    it = ((List) obj).iterator();
                    i24 = 0;
                    i39 = 0;
                } else {
                    if (i103 != 1) {
                        p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i24 = sVar.CM;
                    i39 = sVar.CL;
                    it = sVar.CK;
                    qVar = sVar.CJ;
                    p51.j.F(obj2);
                }
                while (it.hasNext()) {
                    Object next = it.next();
                    sVar.CJ = qVar;
                    sVar.CK = it;
                    sVar.CL = i39;
                    sVar.CM = i24;
                    sVar.CG = 1;
                    if (qVar.emit(next, sVar) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            default:
                if (fVar instanceof ct) {
                    ctVar = (ct) fVar;
                    int i104 = ctVar.CG;
                    if ((i104 & Integer.MIN_VALUE) != 0) {
                        ctVar.CG = i104 - Integer.MIN_VALUE;
                    } else {
                        ctVar = new ct(this, fVar);
                    }
                } else {
                    ctVar = new ct(this, fVar);
                }
                Object obj3 = ctVar.CF;
                int i105 = ctVar.CG;
                if (i105 != 0) {
                    if (i105 == 1) {
                        throw e8.l.B1(obj3);
                    }
                    p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                h7 h7Var = new h7(fq.S(obj3), qVar, b88);
                ctVar.CG = 1;
                ((p94.b3) obj).B(h7Var, ctVar);
                return bVar;
        }
    }

    public Object B0(p93.q qVar, l13.b8 b8Var) {
        p51.j.F(b8Var.CG);
        if (!b8Var.CH) {
            l8 l8Var = (l8) this.CG;
            cv cvVar = new cv(qVar, (byte) 10);
            b8Var.CH = true;
            Object objB = l8Var.B(cvVar, b8Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B1(p93.q qVar, lm lmVar) {
        p51.j.F(lmVar.CG);
        if (!lmVar.CH) {
            hb hbVar = (hb) this.CG;
            mf mfVar = new mf(qVar, (byte) 13);
            lmVar.CH = true;
            Object objB = hbVar.B(mfVar, lmVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B2(p93.q qVar, lf lfVar) {
        p51.j.F(lfVar.CG);
        if (!lfVar.CH) {
            cb cbVar = (cb) this.CG;
            cn cnVar = new cn(qVar, (byte) 11);
            lfVar.CH = true;
            Object objB = cbVar.B(cnVar, lfVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B3(p93.q qVar, fb fbVar) {
        p51.j.F(fbVar.CG);
        if (!fbVar.CH) {
            ff ffVar = (ff) this.CG;
            cn cnVar = new cn(qVar, (byte) 19);
            fbVar.CH = true;
            Object objB = ffVar.B(cnVar, fbVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B4(p93.q qVar, zs zsVar) {
        p51.j.F(zsVar.CG);
        if (!zsVar.CH) {
            i33.b5 b5Var = (i33.b5) this.CG;
            vx vxVar = new vx(qVar, (byte) 4);
            zsVar.CH = true;
            Object objB = b5Var.B(vxVar, zsVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B5(p93.q qVar, c1 c1Var) {
        p51.j.F(c1Var.CG);
        if (!c1Var.CH) {
            c67.bf bfVar = (c67.bf) this.CG;
            dg dgVar = new dg(qVar, (byte) 0);
            c1Var.CH = true;
            Object objB = bfVar.B(dgVar, c1Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B6(p93.q qVar, i63.z zVar) {
        p51.j.F(zVar.CG);
        if (!zVar.CH) {
            p93.b5 b5Var = (p93.b5) this.CG;
            dg dgVar = new dg(qVar, (byte) 25);
            zVar.CH = true;
            Object objB = b5Var.B(dgVar, zVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B7(p93.q qVar, l13.b8 b8Var) {
        p51.j.F(b8Var.CG);
        if (!b8Var.CH) {
            l8 l8Var = (l8) this.CG;
            cv cvVar = new cv(qVar, (byte) 11);
            b8Var.CH = true;
            Object objB = l8Var.B(cvVar, b8Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B8(p93.q qVar, fb fbVar) {
        p51.j.F(fbVar.CG);
        if (!fbVar.CH) {
            d40.k kVar = (d40.k) this.CG;
            cn cnVar = new cn(qVar, (byte) 22);
            fbVar.CH = true;
            Object objB = kVar.B(cnVar, fbVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B9(p93.q qVar, l13.b8 b8Var) {
        p51.j.F(b8Var.CG);
        if (!b8Var.CH) {
            cz czVar = (cz) this.CG;
            d9 d9Var = d9.CF;
            cv cvVar = new cv(qVar);
            b8Var.CH = true;
            Object objB = czVar.B(cvVar, b8Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object BB(p93.q qVar, fb fbVar) {
        p51.j.F(fbVar.CG);
        if (!fbVar.CH) {
            gk gkVar = (gk) this.CG;
            cn cnVar = new cn(qVar, (byte) 23);
            fbVar.CH = true;
            Object objB = gkVar.B(cnVar, fbVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object J(p93.q qVar, c63.c cVar) {
        p51.j.F(cVar.CG);
        if (!cVar.CH) {
            c67.bc_ bc_Var = (c67.bc_) this.CG;
            b3 b3Var = new b3(qVar, (byte) 1);
            cVar.CH = true;
            Object objB = bc_Var.B(b3Var, cVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object K(p93.q qVar, md mdVar) {
        p51.j.F(mdVar.CG);
        if (!mdVar.CH) {
            cw cwVar = (cw) this.CG;
            mf mfVar = new mf(qVar, (byte) 5);
            mdVar.CH = true;
            Object objB = cwVar.B(mfVar, mdVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object L(p93.q qVar, lm lmVar) {
        p51.j.F(lmVar.CG);
        if (!lmVar.CH) {
            c67.bf bfVar = (c67.bf) this.CG;
            mf mfVar = new mf(qVar, (byte) 9);
            lmVar.CH = true;
            Object objB = bfVar.B(mfVar, lmVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object M(p93.q qVar, bx bxVar) {
        p51.j.F(bxVar.CG);
        if (!bxVar.CH) {
            gk gkVar = (gk) this.CG;
            mf mfVar = new mf(qVar, (byte) 25);
            bxVar.CH = true;
            Object objB = gkVar.B(mfVar, bxVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object N(p93.q qVar, lf lfVar) {
        p51.j.F(lfVar.CG);
        if (!lfVar.CH) {
            hb hbVar = (hb) this.CG;
            cn cnVar = new cn(qVar, (byte) 10);
            lfVar.CH = true;
            Object objB = hbVar.B(cnVar, lfVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object P(p93.q qVar, fb fbVar) {
        p51.j.F(fbVar.CG);
        if (!fbVar.CH) {
            ff ffVar = (ff) this.CG;
            cn cnVar = new cn(qVar, (byte) 18);
            fbVar.CH = true;
            Object objB = ffVar.B(cnVar, fbVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object Q(p93.q qVar, zs zsVar) {
        p51.j.F(zsVar.CG);
        if (!zsVar.CH) {
            dx dxVar = (dx) this.CG;
            vx vxVar = new vx(qVar, (byte) 1);
            zsVar.CH = true;
            Object objB = dxVar.B(vxVar, zsVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object R(p93.q qVar, c3 c3Var) {
        p51.j.F(c3Var.CG);
        if (!c3Var.CH) {
            c67.bf bfVar = (c67.bf) this.CG;
            vx vxVar = new vx(qVar, (byte) 11);
            c3Var.CH = true;
            Object objB = bfVar.B(vxVar, c3Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object S(p93.q qVar, c1 c1Var) throws Throwable {
        p51.j.F(c1Var.CG);
        if (!c1Var.CH) {
            c13.p pVar = (c13.p) this.CG;
            vx vxVar = new vx(qVar, (byte) 27);
            c1Var.CH = true;
            Object objB = pVar.B(vxVar, c1Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object T(p93.q qVar, h16.bc_ bc_Var) {
        p51.j.F(bc_Var.CG);
        if (!bc_Var.CH) {
            p93.p[] pVarArr = (p93.p[]) this.CG;
            bk2 bk2Var = new bk2(pVarArr, (byte) 18);
            dr drVar = new dr((byte) 2, 3, (p58.f) null);
            bc_Var.CH = true;
            Object objB = p94.c.B(qVar, pVarArr, bk2Var, drVar, bc_Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object V(p93.q qVar, c5 c5Var) {
        p51.j.F(c5Var.CG);
        if (!c5Var.CH) {
            hb hbVar = (hb) this.CG;
            dg dgVar = new dg(qVar, (byte) 17);
            c5Var.CH = true;
            Object objB = hbVar.B(dgVar, c5Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object W(p93.q qVar, i63.z zVar) {
        p51.j.F(zVar.CG);
        if (!zVar.CH) {
            cd cdVar = (cd) this.CG;
            dg dgVar = new dg(qVar, (byte) 23);
            zVar.CH = true;
            Object objB = cdVar.CF.B(dgVar, zVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object X(p93.q qVar, l7 l7Var) {
        p51.j.F(l7Var.CG);
        if (!l7Var.CH) {
            d40.k kVar = (d40.k) this.CG;
            c0 c0Var = new c0(qVar, (byte) 7);
            l7Var.CH = true;
            Object objB = kVar.B(c0Var, l7Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object Z(p93.q qVar, cj cjVar) {
        p51.j.F(cjVar.CG);
        if (!cjVar.CH) {
            dx dxVar = (dx) this.CG;
            c0 c0Var = new c0(qVar, (byte) 10);
            cjVar.CH = true;
            Object objB = dxVar.B(c0Var, cjVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public b4(Iterable iterable) {
        this.CF = (byte) 27;
        this.CG = (List) iterable;
    }

    public b4(p93.p pVar) {
        this.CF = (byte) 0;
        this.CG = (b72.r) pVar;
    }

    public /* synthetic */ b4(Object obj, byte b) {
        this.CF = b;
        this.CG = obj;
    }
}
