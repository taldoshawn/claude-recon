package d37;

import d54.xt;
import d89.mf;
import d98.lm;
import f16.vx;
import f16.zs;
import f36.lc;

/* JADX INFO: loaded from: classes3.dex */
public final class ff implements p93.p {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p93.cg CG;

    public /* synthetic */ ff(p93.cg cgVar, byte b) {
        this.CF = b;
        this.CG = cgVar;
    }

    @Override // p93.p
    public final Object B(p93.q qVar, p58.f fVar) {
        byte b = 4;
        byte b44 = 3;
        byte b56 = 9;
        byte b78 = 0;
        byte b88 = 13;
        byte b100 = 12;
        byte b101 = 10;
        switch (this.CF) {
            case 0:
                return J(qVar, new bh(this, fVar, b44));
            case 1:
                return B1(qVar, new bh(this, fVar, b56));
            case 2:
                return K(qVar, new xt(this, fVar, b78));
            case 3:
                return B2(qVar, new xt(this, fVar, b101));
            case 4:
                return BB(qVar, new xt(this, fVar, b100));
            case 5:
                return L(qVar, new d70.bg(this, fVar, (byte) 6));
            case 6:
                return B3(qVar, new d70.bg(this, fVar, (byte) 10));
            case 7:
                return BC(qVar, new d70.bg(this, fVar, (byte) 12));
            case 8:
                return BG(qVar, new d70.bg(this, fVar, (byte) 19));
            case 9:
                return BH(qVar, new d70.bg(this, fVar, (byte) 28));
            case 10:
                return M(qVar, new lm(this, fVar, (byte) 1));
            case 11:
                return N(qVar, new e48.bx(this, fVar, (byte) 25));
            case 12:
                return P(qVar, new e67.v(this, fVar, (byte) 2));
            case 13:
                return B4(qVar, new e67.v(this, fVar, (byte) 4));
            case 14:
                return Q(qVar, new f04.fb(this, fVar, b44));
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return B5(qVar, new f04.fb(this, fVar, b88));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return R(qVar, new f14.bh(this, fVar, (byte) 13));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return S(qVar, new zs(this, fVar, (byte) 6));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return B6(qVar, new zs(this, fVar, (byte) 17));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return BD(qVar, new zs(this, fVar, (byte) 27));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return T(qVar, new f19.c3(this, fVar, (byte) 0));
            case 21:
                return B7(qVar, new f19.c3(this, fVar, (byte) 3));
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return V(qVar, new f33.gt(this, fVar, (byte) 2));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return B8(qVar, new f33.gt(this, fVar, (byte) 4));
            case 24:
                return BF(qVar, new f33.gt(this, fVar, (byte) 14));
            case 25:
                return W(qVar, new lc(this, fVar, (byte) 23));
            case 26:
                return X(qVar, new g36.q(this, fVar, b56));
            case 27:
                return B9(qVar, new g36.q(this, fVar, (byte) 29));
            case 28:
                return Z(qVar, new h16.bc_(this, fVar, b));
            default:
                return B0(qVar, new i63.z(this, fVar, (byte) 14));
        }
    }

    public Object B0(p93.q qVar, i63.z zVar) {
        p51.j.F(zVar.CG);
        if (!zVar.CH) {
            f62.dg dgVar = new f62.dg(qVar, (byte) 26);
            zVar.CH = true;
            Object objB = this.CG.B(dgVar, zVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B1(p93.q qVar, bh bhVar) {
        p51.j.F(bhVar.CG);
        if (!bhVar.CH) {
            c17.b3 b3Var = new c17.b3(qVar, (byte) 6);
            bhVar.CH = true;
            Object objB = this.CG.B(b3Var, bhVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B2(p93.q qVar, xt xtVar) {
        p51.j.F(xtVar.CG);
        if (!xtVar.CH) {
            c17.b3 b3Var = new c17.b3(qVar, (byte) 19);
            xtVar.CH = true;
            Object objB = this.CG.B(b3Var, xtVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B3(p93.q qVar, d70.bg bgVar) {
        p51.j.F(bgVar.CG);
        if (!bgVar.CH) {
            c17.b3 b3Var = new c17.b3(qVar, (byte) 26);
            bgVar.CH = true;
            Object objB = this.CG.B(b3Var, bgVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B4(p93.q qVar, e67.v vVar) {
        p51.j.F(vVar.CG);
        if (!vVar.CH) {
            e71.cn cnVar = new e71.cn(qVar, (byte) 0);
            vVar.CH = true;
            Object objB = this.CG.B(cnVar, vVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B5(p93.q qVar, f04.fb fbVar) {
        p51.j.F(fbVar.CG);
        if (!fbVar.CH) {
            e71.cn cnVar = new e71.cn(qVar, (byte) 21);
            fbVar.CH = true;
            Object objB = this.CG.B(cnVar, fbVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B6(p93.q qVar, zs zsVar) {
        p51.j.F(zsVar.CG);
        if (!zsVar.CH) {
            vx vxVar = new vx(qVar, (byte) 5);
            zsVar.CH = true;
            Object objB = this.CG.B(vxVar, zsVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B7(p93.q qVar, f19.c3 c3Var) {
        p51.j.F(c3Var.CG);
        if (!c3Var.CH) {
            vx vxVar = new vx(qVar, (byte) 10);
            c3Var.CH = true;
            Object objB = this.CG.B(vxVar, c3Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B8(p93.q qVar, f33.gt gtVar) {
        p51.j.F(gtVar.CG);
        if (!gtVar.CH) {
            vx vxVar = new vx(qVar, (byte) 14);
            gtVar.CH = true;
            Object objB = this.CG.B(vxVar, gtVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B9(p93.q qVar, g36.q qVar2) {
        p51.j.F(qVar2.CG);
        if (!qVar2.CH) {
            f62.dg dgVar = new f62.dg(qVar, (byte) 6);
            qVar2.CH = true;
            Object objB = this.CG.B(dgVar, qVar2);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object BB(p93.q qVar, xt xtVar) {
        p51.j.F(xtVar.CG);
        if (!xtVar.CH) {
            c17.b3 b3Var = new c17.b3(qVar, (byte) 20);
            xtVar.CH = true;
            Object objB = this.CG.B(b3Var, xtVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object BC(p93.q qVar, d70.bg bgVar) {
        p51.j.F(bgVar.CG);
        if (!bgVar.CH) {
            c17.b3 b3Var = new c17.b3(qVar, (byte) 27);
            bgVar.CH = true;
            Object objB = this.CG.B(b3Var, bgVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object BD(p93.q qVar, zs zsVar) {
        p51.j.F(zsVar.CG);
        if (!zsVar.CH) {
            vx vxVar = new vx(qVar, (byte) 8);
            zsVar.CH = true;
            Object objB = this.CG.B(vxVar, zsVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object BF(p93.q qVar, f33.gt gtVar) {
        p51.j.F(gtVar.CG);
        if (!gtVar.CH) {
            vx vxVar = new vx(qVar, (byte) 15);
            gtVar.CH = true;
            Object objB = this.CG.B(vxVar, gtVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object BG(p93.q qVar, d70.bg bgVar) {
        p51.j.F(bgVar.CG);
        if (!bgVar.CH) {
            c17.b3 b3Var = new c17.b3(qVar, (byte) 28);
            bgVar.CH = true;
            Object objB = this.CG.B(b3Var, bgVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object BH(p93.q qVar, d70.bg bgVar) {
        p51.j.F(bgVar.CG);
        if (!bgVar.CH) {
            c17.b3 b3Var = new c17.b3(qVar, (byte) 29);
            bgVar.CH = true;
            Object objB = this.CG.B(b3Var, bgVar);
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
            c17.b3 b3Var = new c17.b3(qVar, (byte) 3);
            bhVar.CH = true;
            Object objB = this.CG.B(b3Var, bhVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object K(p93.q qVar, xt xtVar) {
        p51.j.F(xtVar.CG);
        if (!xtVar.CH) {
            c17.b3 b3Var = new c17.b3(qVar, (byte) 18);
            xtVar.CH = true;
            Object objB = this.CG.B(b3Var, xtVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object L(p93.q qVar, d70.bg bgVar) {
        p51.j.F(bgVar.CG);
        if (!bgVar.CH) {
            c17.b3 b3Var = new c17.b3(qVar, (byte) 25);
            bgVar.CH = true;
            Object objB = this.CG.B(b3Var, bgVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object M(p93.q qVar, lm lmVar) {
        p51.j.F(lmVar.CG);
        if (!lmVar.CH) {
            mf mfVar = new mf(qVar, (byte) 7);
            lmVar.CH = true;
            Object objB = this.CG.B(mfVar, lmVar);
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
            mf mfVar = new mf(qVar, (byte) 28);
            bxVar.CH = true;
            Object objB = this.CG.B(mfVar, bxVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object P(p93.q qVar, e67.v vVar) {
        p51.j.F(vVar.CG);
        if (!vVar.CH) {
            mf mfVar = new mf(qVar, (byte) 29);
            vVar.CH = true;
            Object objB = this.CG.B(mfVar, vVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object Q(p93.q qVar, f04.fb fbVar) {
        p51.j.F(fbVar.CG);
        if (!fbVar.CH) {
            e71.cn cnVar = new e71.cn(qVar, (byte) 17);
            fbVar.CH = true;
            Object objB = this.CG.B(cnVar, fbVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object R(p93.q qVar, f14.bh bhVar) {
        p51.j.F(bhVar.CG);
        if (!bhVar.CH) {
            e71.cn cnVar = new e71.cn(qVar, (byte) 26);
            bhVar.CH = true;
            Object objB = this.CG.B(cnVar, bhVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object S(p93.q qVar, zs zsVar) {
        p51.j.F(zsVar.CG);
        if (!zsVar.CH) {
            vx vxVar = new vx(qVar, (byte) 2);
            zsVar.CH = true;
            Object objB = this.CG.B(vxVar, zsVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object T(p93.q qVar, f19.c3 c3Var) {
        p51.j.F(c3Var.CG);
        if (!c3Var.CH) {
            vx vxVar = new vx(qVar, (byte) 9);
            c3Var.CH = true;
            Object objB = this.CG.B(vxVar, c3Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object V(p93.q qVar, f33.gt gtVar) {
        p51.j.F(gtVar.CG);
        if (!gtVar.CH) {
            vx vxVar = new vx(qVar, (byte) 13);
            gtVar.CH = true;
            Object objB = this.CG.B(vxVar, gtVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object W(p93.q qVar, lc lcVar) {
        p51.j.F(lcVar.CG);
        if (!lcVar.CH) {
            vx vxVar = new vx(qVar, (byte) 26);
            lcVar.CH = true;
            Object objB = this.CG.B(vxVar, lcVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object X(p93.q qVar, g36.q qVar2) {
        p51.j.F(qVar2.CG);
        if (!qVar2.CH) {
            f62.dg dgVar = new f62.dg(qVar, (byte) 3);
            qVar2.CH = true;
            Object objB = this.CG.B(dgVar, qVar2);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object Z(p93.q qVar, h16.bc_ bc_Var) {
        p51.j.F(bc_Var.CG);
        if (!bc_Var.CH) {
            f62.dg dgVar = new f62.dg(qVar, (byte) 7);
            bc_Var.CH = true;
            Object objB = this.CG.B(dgVar, bc_Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
