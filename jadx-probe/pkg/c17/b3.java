package c17;

import d37.bh;
import d44.bk;
import d54.b34;
import d54.qj;
import d54.xt;
import e81.cf;
import f16.zn;
import java.util.List;
import java.util.Map;
import l04.cp;
import l04.fq;

/* JADX INFO: loaded from: classes3.dex */
public final class b3 implements p93.q {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p93.q CG;

    public b3(p93.q qVar, qj qjVar) {
        this.CF = (byte) 16;
        this.CG = qVar;
    }

    public Object B(Object obj, c63.c cVar) {
        p51.j.F(cVar.CG);
        if (!cVar.CH) {
            cVar.CH = true;
            Object objEmit = this.CG.emit(null, cVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B0(Object obj, bh bhVar) {
        p51.j.F(bhVar.CG);
        if (!bhVar.CH && !((Boolean) obj).booleanValue()) {
            bhVar.CH = true;
            Object objEmit = this.CG.emit(obj, bhVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B1(Object obj, bk bkVar) {
        p51.j.F(bkVar.CG);
        if (!bkVar.CH && !((List) obj).isEmpty()) {
            bkVar.CH = true;
            Object objEmit = this.CG.emit(obj, bkVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B2(Object obj, xt xtVar) {
        p51.j.F(xtVar.CG);
        if (!xtVar.CH && ((Boolean) obj).booleanValue()) {
            xtVar.CH = true;
            Object objEmit = this.CG.emit(obj, xtVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B3(Object obj, d70.bg bgVar) {
        p51.j.F(bgVar.CG);
        if (!bgVar.CH && ((Number) ((p51.k) obj).CF).intValue() > 0) {
            bgVar.CH = true;
            Object objEmit = this.CG.emit(obj, bgVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B4(Object obj, bh bhVar) {
        p51.j.F(bhVar.CG);
        if (!bhVar.CH && ((Boolean) obj).booleanValue()) {
            bhVar.CH = true;
            Object objEmit = this.CG.emit(obj, bhVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B5(Object obj, bk bkVar) {
        p51.j.F(bkVar.CG);
        if (!bkVar.CH) {
            cp cpVar = (cp) obj;
            p51.k kVar = new p51.k(cpVar.L(), cpVar.D);
            bkVar.CH = true;
            Object objEmit = this.CG.emit(kVar, bkVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B6(Object obj, xt xtVar) {
        p51.j.F(xtVar.CG);
        if (!xtVar.CH) {
            Boolean boolValueOf = Boolean.valueOf(((z9.w) obj).B(z9.w.CJ));
            xtVar.CH = true;
            Object objEmit = this.CG.emit(boolValueOf, xtVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B7(Object obj, d70.bg bgVar) {
        p51.j.F(bgVar.CG);
        if (!bgVar.CH && ((Boolean) obj).booleanValue()) {
            bgVar.CH = true;
            Object objEmit = this.CG.emit(obj, bgVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B8(Object obj, bh bhVar) {
        p51.j.F(bhVar.CG);
        if (!bhVar.CH) {
            cf cfVar = (cf) obj;
            zn znVar = new zn(cfVar.B, cfVar.C, null);
            bhVar.CH = true;
            Object objEmit = this.CG.emit(znVar, bhVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    public Object B9(Object obj, bk bkVar) {
        boolean z;
        p51.j.F(bkVar.CG);
        if (!bkVar.CH) {
            cp cpVar = (cp) obj;
            String str = cpVar.C;
            String str2 = b34.H;
            if (str != null ? str.equals(str2) : false) {
                fq fqVarV = cpVar.V(str2);
                List list = fqVarV != null ? fqVarV.D : null;
                if (list != null && list.isEmpty()) {
                    z = cpVar.D.isEmpty();
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            bkVar.CH = true;
            Object objEmit = this.CG.emit(boolValueOf, bkVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object BB(Object obj, bk bkVar) {
        p51.j.F(bkVar.CG);
        if (!bkVar.CH && ((Boolean) obj).booleanValue()) {
            bkVar.CH = true;
            Object objEmit = this.CG.emit(obj, bkVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object D(Object obj, bh bhVar) {
        p51.j.F(bhVar.CG);
        boolean z = bhVar.CH;
        p51.b2 b2Var = p51.b2.B;
        if (z) {
            return b2Var;
        }
        ((Boolean) obj).getClass();
        bhVar.CH = true;
        Object objEmit = this.CG.emit(b2Var, bhVar);
        p59.b bVar = p59.b.CF;
        return objEmit == bVar ? bVar : b2Var;
    }

    public Object F(Object obj, bk bkVar) {
        p51.j.F(bkVar.CG);
        if (!bkVar.CH && ((Boolean) obj).booleanValue()) {
            bkVar.CH = true;
            Object objEmit = this.CG.emit(obj, bkVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object H(Object obj, xt xtVar) {
        p51.j.F(xtVar.CG);
        if (!xtVar.CH && ((Boolean) obj).booleanValue()) {
            xtVar.CH = true;
            Object objEmit = this.CG.emit(obj, xtVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object J(Object obj, d70.bg bgVar) {
        p51.j.F(bgVar.CG);
        if (!bgVar.CH) {
            Boolean boolValueOf = Boolean.valueOf(((Number) obj).intValue() > 0);
            bgVar.CH = true;
            Object objEmit = this.CG.emit(boolValueOf, bgVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object K(Object obj, c63.c cVar) {
        p51.j.F(cVar.CG);
        if (!cVar.CH) {
            cVar.CH = true;
            Object objEmit = this.CG.emit(null, cVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object L(Object obj, bh bhVar) {
        p51.j.F(bhVar.CG);
        boolean z = bhVar.CH;
        p51.b2 b2Var = p51.b2.B;
        if (z) {
            return b2Var;
        }
        ((Boolean) obj).getClass();
        bhVar.CH = true;
        Object objEmit = this.CG.emit(b2Var, bhVar);
        p59.b bVar = p59.b.CF;
        return objEmit == bVar ? bVar : b2Var;
    }

    public Object M(Object obj, bk bkVar) {
        p51.j.F(bkVar.CG);
        if (!bkVar.CH && !((List) obj).isEmpty()) {
            bkVar.CH = true;
            Object objEmit = this.CG.emit(obj, bkVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object N(Object obj, xt xtVar) {
        p51.j.F(xtVar.CG);
        if (!xtVar.CH && ((Boolean) obj).booleanValue()) {
            xtVar.CH = true;
            Object objEmit = this.CG.emit(obj, xtVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object P(Object obj, d70.bg bgVar) {
        p51.j.F(bgVar.CG);
        if (!bgVar.CH && ((Boolean) obj).booleanValue()) {
            bgVar.CH = true;
            Object objEmit = this.CG.emit(obj, bgVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object Q(Object obj, bh bhVar) {
        p51.j.F(bhVar.CG);
        boolean z = bhVar.CH;
        p51.b2 b2Var = p51.b2.B;
        if (z) {
            return b2Var;
        }
        bhVar.CH = true;
        Object objEmit = this.CG.emit(b2Var, bhVar);
        p59.b bVar = p59.b.CF;
        return objEmit == bVar ? bVar : b2Var;
    }

    public Object R(Object obj, bk bkVar) {
        p51.j.F(bkVar.CG);
        boolean z = bkVar.CH;
        p51.b2 b2Var = p51.b2.B;
        if (z) {
            return b2Var;
        }
        bkVar.CH = true;
        Object objEmit = this.CG.emit(b2Var, bkVar);
        p59.b bVar = p59.b.CF;
        return objEmit == bVar ? bVar : b2Var;
    }

    public Object S(Object obj, xt xtVar) {
        p51.j.F(xtVar.CG);
        if (!xtVar.CH) {
            String str = (String) obj;
            int i = 0;
            for (int i24 = 0; i24 < str.length(); i24++) {
                if (Character.isDigit(str.charAt(i24))) {
                    i++;
                }
            }
            if (i > 5) {
                xtVar.CH = true;
                Object objEmit = this.CG.emit(obj, xtVar);
                p59.b bVar = p59.b.CF;
                if (objEmit == bVar) {
                    return bVar;
                }
            }
        }
        return p51.b2.B;
    }

    public Object T(Object obj, d70.bg bgVar) {
        p51.j.F(bgVar.CG);
        if (!bgVar.CH && ((Boolean) obj).booleanValue()) {
            bgVar.CH = true;
            Object objEmit = this.CG.emit(obj, bgVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object V(Object obj, bh bhVar) {
        p51.j.F(bhVar.CG);
        boolean z = bhVar.CH;
        p51.b2 b2Var = p51.b2.B;
        if (z) {
            return b2Var;
        }
        ((Number) obj).intValue();
        bhVar.CH = true;
        Object objEmit = this.CG.emit(b2Var, bhVar);
        p59.b bVar = p59.b.CF;
        return objEmit == bVar ? bVar : b2Var;
    }

    public Object W(Object obj, bk bkVar) {
        p51.j.F(bkVar.CG);
        boolean z = bkVar.CH;
        p51.b2 b2Var = p51.b2.B;
        if (z) {
            return b2Var;
        }
        bkVar.CH = true;
        Object objEmit = this.CG.emit(b2Var, bkVar);
        p59.b bVar = p59.b.CF;
        return objEmit == bVar ? bVar : b2Var;
    }

    public Object X(Object obj, xt xtVar) {
        p51.j.F(xtVar.CG);
        if (!xtVar.CH && ((Boolean) obj).booleanValue()) {
            xtVar.CH = true;
            Object objEmit = this.CG.emit(obj, xtVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object Z(Object obj, d70.bg bgVar) {
        p51.j.F(bgVar.CG);
        if (!bgVar.CH && !((Map) obj).isEmpty()) {
            bgVar.CH = true;
            Object objEmit = this.CG.emit(obj, bgVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x015b  */
    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        b2 b2Var;
        byte b = 13;
        byte b44 = 1;
        byte b56 = 11;
        byte b78 = 8;
        byte b88 = 29;
        byte b100 = 4;
        byte b101 = 27;
        byte b102 = 14;
        switch (this.CF) {
            case 0:
                if (fVar instanceof b2) {
                    b2Var = (b2) fVar;
                    int i = b2Var.CG;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        b2Var.CG = i - Integer.MIN_VALUE;
                    } else {
                        b2Var = new b2(this, fVar);
                    }
                } else {
                    b2Var = new b2(this, fVar);
                }
                Object obj2 = b2Var.CF;
                int i24 = b2Var.CG;
                if (i24 == 0) {
                    p51.j.F(obj2);
                    x xVar = (x) p52.b2.C3((List) obj);
                    c08.bd bdVarB = xVar != null ? xVar.B() : null;
                    b2Var.CG = 1;
                    Object objEmit = this.CG.emit(bdVarB, b2Var);
                    p59.b bVar = p59.b.CF;
                    if (objEmit == bVar) {
                        return bVar;
                    }
                } else {
                    if (i24 != 1) {
                        p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    p51.j.F(obj2);
                }
                return p51.b2.B;
            case 1:
                return B(obj, new c63.c(this, fVar, b78));
            case 2:
                return K(obj, new c63.c(this, fVar, b102));
            case 3:
                return D(obj, new bh(this, fVar, b100));
            case 4:
                return L(obj, new bh(this, fVar, (byte) 6));
            case 5:
                return Q(obj, new bh(this, fVar, b78));
            case 6:
                return V(obj, new bh(this, fVar, (byte) 10));
            case 7:
                return B0(obj, new bh(this, fVar, b102));
            case 8:
                return B4(obj, new bh(this, fVar, (byte) 16));
            case 9:
                return B8(obj, new bh(this, fVar, (byte) 28));
            case 10:
                return F(obj, new bk(this, fVar, (byte) 2));
            case 11:
                return M(obj, new bk(this, fVar, b78));
            case 12:
                return R(obj, new bk(this, fVar, b56));
            case 13:
                return W(obj, new bk(this, fVar, b));
            case 14:
                return B1(obj, new bk(this, fVar, (byte) 19));
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return B5(obj, new bk(this, fVar, (byte) 21));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return B9(obj, new bk(this, fVar, b101));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return BB(obj, new bk(this, fVar, b88));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return H(obj, new xt(this, fVar, b44));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return N(obj, new xt(this, fVar, b56));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return S(obj, new xt(this, fVar, b));
            case 21:
                return X(obj, new xt(this, fVar, (byte) 15));
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return B2(obj, new xt(this, fVar, (byte) 18));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return B6(obj, new xt(this, fVar, b101));
            case 24:
                return J(obj, new d70.bg(this, fVar, b100));
            case 25:
                return P(obj, new d70.bg(this, fVar, (byte) 7));
            case 26:
                return T(obj, new d70.bg(this, fVar, b56));
            case 27:
                return Z(obj, new d70.bg(this, fVar, b));
            case 28:
                return B3(obj, new d70.bg(this, fVar, (byte) 20));
            default:
                return B7(obj, new d70.bg(this, fVar, b88));
        }
    }

    public /* synthetic */ b3(p93.q qVar, byte b) {
        this.CF = b;
        this.CG = qVar;
    }
}
