package d37;

import d54.xt;
import d89.md;
import d89.mf;
import d98.d89;
import d98.lm;
import e92.lf;
import f16.vx;
import f33.c46;
import f36.lc;

/* JADX INFO: loaded from: classes3.dex */
public final class hx implements p93.p {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p93.p CG;

    public /* synthetic */ hx(p93.p pVar, byte b) {
        this.CF = b;
        this.CG = pVar;
    }

    @Override // p93.p
    public final Object B(p93.q qVar, p58.f fVar) {
        byte b = 20;
        byte b44 = 27;
        byte b56 = 7;
        byte b78 = 17;
        byte b88 = 0;
        byte b100 = 23;
        switch (this.CF) {
            case 0:
                return J(qVar, new bh(this, fVar, (byte) 15));
            case 1:
                return K(qVar, new d44.bk(this, fVar, b));
            case 2:
                return L(qVar, new xt(this, fVar, (byte) 14));
            case 3:
                return B6(qVar, new xt(this, fVar, b78));
            case 4:
                return BF(qVar, new xt(this, fVar, (byte) 26));
            case 5:
                return M(qVar, new d70.bg(this, fVar, (byte) 3));
            case 6:
                return N(qVar, new md(this, fVar, b88));
            case 7:
                return B7(qVar, new md(this, fVar, (byte) 11));
            case 8:
                return P(qVar, new lm(this, fVar, b78));
            case 9:
                return B8(qVar, new lm(this, fVar, (byte) 29));
            case 10:
                return Q(qVar, new d89(this, fVar, b56));
            case 11:
                return R(qVar, new e48.bx(this, fVar, (byte) 4));
            case 12:
                return B9(qVar, new e48.bx(this, fVar, b56));
            case 13:
                return BG(qVar, new e48.bx(this, fVar, (byte) 18));
            case 14:
                return S(qVar, new e67.v(this, fVar, (byte) 10));
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return T(qVar, new lf(this, fVar, b100));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return BB(qVar, new lf(this, fVar, b44));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return V(qVar, new f14.bh(this, fVar, (byte) 27));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return W(qVar, new c46(this, fVar, (byte) 16));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return X(qVar, new lc(this, fVar, (byte) 17));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return Z(qVar, new g36.q(this, fVar, (byte) 19));
            case 21:
                return B0(qVar, new h16.bc_(this, fVar, b56));
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return BC(qVar, new h16.bc_(this, fVar, b100));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return BH(qVar, new h16.bc_(this, fVar, b44));
            case 24:
                return B1(qVar, new h43.bh(this, fVar, (byte) 6));
            case 25:
                return B2(qVar, new h83.c5(this, fVar, b));
            case 26:
                return BD(qVar, new h83.c5(this, fVar, (byte) 28));
            case 27:
                return B3(qVar, new i02.g8(this, fVar, b88));
            case 28:
                return B4(qVar, new i63.z(this, fVar, (byte) 9));
            default:
                return B5(qVar, new i87.j(this, fVar, b));
        }
    }

    public Object B0(p93.q qVar, h16.bc_ bc_Var) {
        p51.j.F(bc_Var.CG);
        if (!bc_Var.CH) {
            f62.dg dgVar = new f62.dg(qVar, (byte) 8);
            bc_Var.CH = true;
            Object objB = this.CG.B(dgVar, bc_Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B1(p93.q qVar, h43.bh bhVar) {
        p51.j.F(bhVar.CG);
        if (!bhVar.CH) {
            f62.dg dgVar = new f62.dg(qVar, (byte) 13);
            bhVar.CH = true;
            Object objB = this.CG.B(dgVar, bhVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B2(p93.q qVar, h83.c5 c5Var) {
        p51.j.F(c5Var.CG);
        if (!c5Var.CH) {
            f62.dg dgVar = new f62.dg(qVar, (byte) 15);
            c5Var.CH = true;
            Object objB = this.CG.B(dgVar, c5Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B3(p93.q qVar, i02.g8 g8Var) {
        p51.j.F(g8Var.CG);
        if (!g8Var.CH) {
            f62.dg dgVar = new f62.dg(qVar, (byte) 19);
            g8Var.CH = true;
            Object objB = this.CG.B(dgVar, g8Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B4(p93.q qVar, i63.z zVar) {
        p51.j.F(zVar.CG);
        if (!zVar.CH) {
            f62.dg dgVar = new f62.dg(qVar, (byte) 24);
            zVar.CH = true;
            Object objB = this.CG.B(dgVar, zVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B5(p93.q qVar, i87.j jVar) {
        p51.j.F(jVar.CG);
        if (!jVar.CH) {
            i82.c0 c0Var = new i82.c0(qVar, (byte) 4);
            jVar.CH = true;
            Object objB = this.CG.B(c0Var, jVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B6(p93.q qVar, xt xtVar) {
        p51.j.F(xtVar.CG);
        if (!xtVar.CH) {
            c17.b3 b3Var = new c17.b3(qVar, (byte) 22);
            xtVar.CH = true;
            Object objB = this.CG.B(b3Var, xtVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B7(p93.q qVar, md mdVar) {
        p51.j.F(mdVar.CG);
        if (!mdVar.CH) {
            mf mfVar = new mf(qVar, (byte) 3);
            mdVar.CH = true;
            Object objB = this.CG.B(mfVar, mdVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B8(p93.q qVar, lm lmVar) {
        p51.j.F(lmVar.CG);
        if (!lmVar.CH) {
            mf mfVar = new mf(qVar, (byte) 15);
            lmVar.CH = true;
            Object objB = this.CG.B(mfVar, lmVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B9(p93.q qVar, e48.bx bxVar) {
        p51.j.F(bxVar.CG);
        if (!bxVar.CH) {
            mf mfVar = new mf(qVar, (byte) 24);
            bxVar.CH = true;
            Object objB = this.CG.B(mfVar, bxVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object BB(p93.q qVar, lf lfVar) {
        p51.j.F(lfVar.CG);
        if (!lfVar.CH) {
            e71.cn cnVar = new e71.cn(qVar, (byte) 14);
            lfVar.CH = true;
            Object objB = this.CG.B(cnVar, lfVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object BC(p93.q qVar, h16.bc_ bc_Var) {
        p51.j.F(bc_Var.CG);
        if (!bc_Var.CH) {
            f62.dg dgVar = new f62.dg(qVar, (byte) 11);
            bc_Var.CH = true;
            Object objB = this.CG.B(dgVar, bc_Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object BD(p93.q qVar, h83.c5 c5Var) {
        p51.j.F(c5Var.CG);
        if (!c5Var.CH) {
            f62.dg dgVar = new f62.dg(qVar, (byte) 18);
            c5Var.CH = true;
            Object objB = this.CG.B(dgVar, c5Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object BF(p93.q qVar, xt xtVar) {
        p51.j.F(xtVar.CG);
        if (!xtVar.CH) {
            c17.b3 b3Var = new c17.b3(qVar, (byte) 23);
            xtVar.CH = true;
            Object objB = this.CG.B(b3Var, xtVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object BG(p93.q qVar, e48.bx bxVar) {
        p51.j.F(bxVar.CG);
        if (!bxVar.CH) {
            mf mfVar = new mf(qVar, (byte) 27);
            bxVar.CH = true;
            Object objB = this.CG.B(mfVar, bxVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object BH(p93.q qVar, h16.bc_ bc_Var) {
        p51.j.F(bc_Var.CG);
        if (!bc_Var.CH) {
            f62.dg dgVar = new f62.dg(qVar, (byte) 12);
            bc_Var.CH = true;
            Object objB = this.CG.B(dgVar, bc_Var);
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
            c17.b3 b3Var = new c17.b3(qVar, (byte) 8);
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
            c17.b3 b3Var = new c17.b3(qVar, (byte) 15);
            bkVar.CH = true;
            Object objB = this.CG.B(b3Var, bkVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object L(p93.q qVar, xt xtVar) {
        p51.j.F(xtVar.CG);
        if (!xtVar.CH) {
            c17.b3 b3Var = new c17.b3(qVar, (byte) 21);
            xtVar.CH = true;
            Object objB = this.CG.B(b3Var, xtVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object M(p93.q qVar, d70.bg bgVar) {
        p51.j.F(bgVar.CG);
        if (!bgVar.CH) {
            c17.b3 b3Var = new c17.b3(qVar, (byte) 24);
            bgVar.CH = true;
            Object objB = this.CG.B(b3Var, bgVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object N(p93.q qVar, md mdVar) {
        p51.j.F(mdVar.CG);
        if (!mdVar.CH) {
            mf mfVar = new mf(qVar, (byte) 0);
            mdVar.CH = true;
            Object objB = this.CG.B(mfVar, mdVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object P(p93.q qVar, lm lmVar) {
        p51.j.F(lmVar.CG);
        if (!lmVar.CH) {
            mf mfVar = new mf(qVar, (byte) 11);
            lmVar.CH = true;
            Object objB = this.CG.B(mfVar, lmVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object Q(p93.q qVar, d89 d89Var) {
        p51.j.F(d89Var.CG);
        if (!d89Var.CH) {
            mf mfVar = new mf(qVar, (byte) 20);
            d89Var.CH = true;
            Object objB = this.CG.B(mfVar, d89Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object R(p93.q qVar, e48.bx bxVar) {
        p51.j.F(bxVar.CG);
        if (!bxVar.CH) {
            mf mfVar = new mf(qVar, (byte) 23);
            bxVar.CH = true;
            Object objB = this.CG.B(mfVar, bxVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object S(p93.q qVar, e67.v vVar) {
        p51.j.F(vVar.CG);
        if (!vVar.CH) {
            e71.cn cnVar = new e71.cn(qVar, (byte) 1);
            vVar.CH = true;
            Object objB = this.CG.B(cnVar, vVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object T(p93.q qVar, lf lfVar) {
        p51.j.F(lfVar.CG);
        if (!lfVar.CH) {
            e71.cn cnVar = new e71.cn(qVar, (byte) 12);
            lfVar.CH = true;
            Object objB = this.CG.B(cnVar, lfVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object V(p93.q qVar, f14.bh bhVar) {
        p51.j.F(bhVar.CG);
        if (!bhVar.CH) {
            vx vxVar = new vx(qVar, (byte) 0);
            bhVar.CH = true;
            Object objB = this.CG.B(vxVar, bhVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object W(p93.q qVar, c46 c46Var) {
        p51.j.F(c46Var.CG);
        if (!c46Var.CH) {
            vx vxVar = new vx(qVar, (byte) 20);
            c46Var.CH = true;
            Object objB = this.CG.B(vxVar, c46Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object X(p93.q qVar, lc lcVar) {
        p51.j.F(lcVar.CG);
        if (!lcVar.CH) {
            vx vxVar = new vx(qVar, (byte) 25);
            lcVar.CH = true;
            Object objB = this.CG.B(vxVar, lcVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object Z(p93.q qVar, g36.q qVar2) {
        p51.j.F(qVar2.CG);
        if (!qVar2.CH) {
            f62.dg dgVar = new f62.dg(qVar, (byte) 5);
            qVar2.CH = true;
            Object objB = this.CG.B(dgVar, qVar2);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
