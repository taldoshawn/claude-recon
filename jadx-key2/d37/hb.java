package d37;

import d89.mf;
import d98.bv2;
import d98.lm;
import e92.lf;
import f16.vx;
import f16.zs;
import f33.c46;
import f36.lc;

/* JADX INFO: loaded from: classes4.dex */
public final class hb implements p93.p {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ d54.d1 CG;

    public /* synthetic */ hb(d54.d1 d1Var, byte b) {
        this.CF = b;
        this.CG = d1Var;
    }

    @Override // p93.p
    public final Object B(p93.q qVar, p58.f fVar) {
        byte b = 24;
        byte b44 = 10;
        byte b56 = 8;
        byte b78 = 19;
        byte b88 = 13;
        switch (this.CF) {
            case 0:
                return J(qVar, new bh(this, fVar, b88));
            case 1:
                return K(qVar, new d44.bk(this, fVar, (byte) 18));
            case 2:
                return L(qVar, new lm(this, fVar, b78));
            case 3:
                return X(qVar, new lm(this, fVar, b));
            case 4:
                return M(qVar, new bv2(this, fVar, (byte) 10));
            case 5:
                return Z(qVar, new bv2(this, fVar, (byte) 24));
            case 6:
                return N(qVar, new e48.bx(this, fVar, (byte) 0));
            case 7:
                return B0(qVar, new e48.bx(this, fVar, (byte) 2));
            case 8:
                return P(qVar, new lf(this, fVar, b88));
            case 9:
                return Q(qVar, new f14.bh(this, fVar, (byte) 3));
            case 10:
                return B1(qVar, new f14.bh(this, fVar, (byte) 8));
            case 11:
                return B4(qVar, new f14.bh(this, fVar, (byte) 15));
            case 12:
                return B6(qVar, new f14.bh(this, fVar, (byte) 17));
            case 13:
                return B7(qVar, new f14.bh(this, fVar, (byte) 19));
            case 14:
                return R(qVar, new zs(this, fVar, b56));
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return S(qVar, new f33.gt(this, fVar, (byte) 24));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return T(qVar, new c46(this, fVar, b44));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return B2(qVar, new c46(this, fVar, (byte) 12));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return V(qVar, new lc(this, fVar, (byte) 6));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return B3(qVar, new lc(this, fVar, (byte) 9));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return B5(qVar, new lc(this, fVar, (byte) 11));
            default:
                return W(qVar, new h83.c5(this, fVar, b));
        }
    }

    public Object B0(p93.q qVar, e48.bx bxVar) {
        p51.j.F(bxVar.CG);
        if (!bxVar.CH) {
            mf mfVar = new mf(qVar, (byte) 22);
            bxVar.CH = true;
            Object objB = this.CG.B(mfVar, bxVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B1(p93.q qVar, f14.bh bhVar) {
        p51.j.F(bhVar.CG);
        if (!bhVar.CH) {
            e71.cn cnVar = new e71.cn(qVar, (byte) 25);
            bhVar.CH = true;
            Object objB = this.CG.B(cnVar, bhVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B2(p93.q qVar, c46 c46Var) {
        p51.j.F(c46Var.CG);
        if (!c46Var.CH) {
            vx vxVar = new vx(qVar, (byte) 19);
            c46Var.CH = true;
            Object objB = this.CG.B(vxVar, c46Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B3(p93.q qVar, lc lcVar) {
        p51.j.F(lcVar.CG);
        if (!lcVar.CH) {
            vx vxVar = new vx(qVar, (byte) 22);
            lcVar.CH = true;
            Object objB = this.CG.B(vxVar, lcVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B4(p93.q qVar, f14.bh bhVar) {
        p51.j.F(bhVar.CG);
        if (!bhVar.CH) {
            e71.cn cnVar = new e71.cn(qVar, (byte) 27);
            bhVar.CH = true;
            Object objB = this.CG.B(cnVar, bhVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B5(p93.q qVar, lc lcVar) {
        p51.j.F(lcVar.CG);
        if (!lcVar.CH) {
            vx vxVar = new vx(qVar, (byte) 23);
            lcVar.CH = true;
            Object objB = this.CG.B(vxVar, lcVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B6(p93.q qVar, f14.bh bhVar) {
        p51.j.F(bhVar.CG);
        if (!bhVar.CH) {
            e71.cn cnVar = new e71.cn(qVar, (byte) 28);
            bhVar.CH = true;
            Object objB = this.CG.B(cnVar, bhVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B7(p93.q qVar, f14.bh bhVar) {
        p51.j.F(bhVar.CG);
        if (!bhVar.CH) {
            e71.cn cnVar = new e71.cn(qVar, (byte) 29);
            bhVar.CH = true;
            Object objB = this.CG.B(cnVar, bhVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object J(p93.q qVar, bh bhVar) {
        p51.j.F(bhVar.CG);
        if (!bhVar.CH) {
            c17.b3 b3Var = new c17.b3(qVar, (byte) 7);
            bhVar.CH = true;
            Object objB = this.CG.B(b3Var, bhVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object K(p93.q qVar, d44.bk bkVar) {
        p51.j.F(bkVar.CG);
        if (!bkVar.CH) {
            c17.b3 b3Var = new c17.b3(qVar, (byte) 14);
            bkVar.CH = true;
            Object objB = this.CG.B(b3Var, bkVar);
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
            mf mfVar = new mf(qVar, (byte) 12);
            lmVar.CH = true;
            Object objB = this.CG.B(mfVar, lmVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object M(p93.q qVar, bv2 bv2Var) {
        p51.j.F(bv2Var.CG);
        if (!bv2Var.CH) {
            mf mfVar = new mf(qVar, (byte) 18);
            bv2Var.CH = true;
            Object objB = this.CG.B(mfVar, bv2Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object N(p93.q qVar, e48.bx bxVar) {
        p51.j.F(bxVar.CG);
        if (!bxVar.CH) {
            mf mfVar = new mf(qVar, (byte) 21);
            bxVar.CH = true;
            Object objB = this.CG.B(mfVar, bxVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object P(p93.q qVar, lf lfVar) {
        p51.j.F(lfVar.CG);
        if (!lfVar.CH) {
            e71.cn cnVar = new e71.cn(qVar, (byte) 8);
            lfVar.CH = true;
            Object objB = this.CG.B(cnVar, lfVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object Q(p93.q qVar, f14.bh bhVar) {
        p51.j.F(bhVar.CG);
        if (!bhVar.CH) {
            e71.cn cnVar = new e71.cn(qVar, (byte) 24);
            bhVar.CH = true;
            Object objB = this.CG.B(cnVar, bhVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object R(p93.q qVar, zs zsVar) {
        p51.j.F(zsVar.CG);
        if (!zsVar.CH) {
            vx vxVar = new vx(qVar, (byte) 3);
            zsVar.CH = true;
            Object objB = this.CG.B(vxVar, zsVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object S(p93.q qVar, f33.gt gtVar) {
        p51.j.F(gtVar.CG);
        if (!gtVar.CH) {
            vx vxVar = new vx(qVar, (byte) 16);
            gtVar.CH = true;
            Object objB = this.CG.B(vxVar, gtVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object T(p93.q qVar, c46 c46Var) {
        p51.j.F(c46Var.CG);
        if (!c46Var.CH) {
            vx vxVar = new vx(qVar, (byte) 18);
            c46Var.CH = true;
            Object objB = this.CG.B(vxVar, c46Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object V(p93.q qVar, lc lcVar) {
        p51.j.F(lcVar.CG);
        if (!lcVar.CH) {
            vx vxVar = new vx(qVar, (byte) 21);
            lcVar.CH = true;
            Object objB = this.CG.B(vxVar, lcVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object W(p93.q qVar, h83.c5 c5Var) {
        p51.j.F(c5Var.CG);
        if (!c5Var.CH) {
            f62.dg dgVar = new f62.dg(qVar, (byte) 16);
            c5Var.CH = true;
            Object objB = this.CG.B(dgVar, c5Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object X(p93.q qVar, lm lmVar) {
        p51.j.F(lmVar.CG);
        if (!lmVar.CH) {
            mf mfVar = new mf(qVar, (byte) 14);
            lmVar.CH = true;
            Object objB = this.CG.B(mfVar, lmVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object Z(p93.q qVar, bv2 bv2Var) {
        p51.j.F(bv2Var.CG);
        if (!bv2Var.CH) {
            mf mfVar = new mf(qVar, (byte) 19);
            bv2Var.CH = true;
            Object objB = this.CG.B(mfVar, bv2Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
