package c17;

import com.anthropic.claude.chat.navigation.Chat;
import com.anthropic.router.model.Destination;
import d2.fs;
import d44.bk;
import d54.kl;
import d54.qp;
import d54.xt;
import d89.md;
import d94.bq;
import d98.b50;
import d98.bv2;
import d98.db;
import d98.lm;
import d98.n5;
import f16.zk;
import f60.dk;
import f60.dq;
import f60.ds;
import i63.dz;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k32.f5;
import l04.cp;
import l04.fk;
import l04.fq;
import l09.h2;

/* JADX INFO: loaded from: classes.dex */
public final class b1 implements p93.q {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p93.q CG;

    public /* synthetic */ b1(p93.q qVar, byte b) {
        this.CF = b;
        this.CG = qVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    public Object B(Object obj, c62.bf bfVar) {
        p51.j.F(bfVar.CG);
        if (!bfVar.CH) {
            c67.b8 b8Var = (c67.b8) obj;
            boolean z = b8Var.H;
            c67.b bVar = c67.b.CH;
            if (!z) {
                c67.b1 b1Var = b8Var.G;
                if (p70.q.H(b1Var, c67.b0.CH)) {
                    bVar = null;
                } else {
                    boolean z8 = b1Var instanceof c67.w;
                    c67.b bVar2 = c67.b.CJ;
                    if (z8 || p70.q.H(b1Var, c67.z.CH)) {
                        bVar = bVar2;
                    } else {
                        if (!(b1Var instanceof c67.x)) {
                            o80.k.X();
                            return null;
                        }
                        c67.b bVarB38 = ((c67.x) b1Var).B38();
                        if (bVarB38 == bVar) {
                            bVarB38 = null;
                        }
                        bVar = bVarB38;
                        if (bVarB38 == null) {
                            bVar = bVar2;
                        }
                    }
                }
            }
            bfVar.CH = true;
            Object objEmit = this.CG.emit(bVar, bfVar);
            p59.b bVar3 = p59.b.CF;
            if (objEmit == bVar3) {
                return bVar3;
            }
        }
        return p51.b2.B;
    }

    public Object B0(Object obj, c62.bf bfVar) {
        p51.j.F(bfVar.CG);
        if (!bfVar.CH && ((Boolean) obj).booleanValue()) {
            bfVar.CH = true;
            Object objEmit = this.CG.emit(obj, bfVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B1(Object obj, qp qpVar) {
        p51.j.F(qpVar.CG);
        if (!qpVar.CH) {
            Boolean boolValueOf = Boolean.valueOf(((z9.w) obj).B(z9.w.CK));
            qpVar.CH = true;
            Object objEmit = this.CG.emit(boolValueOf, qpVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B2(Object obj, c62.bf bfVar) {
        p51.j.F(bfVar.CG);
        if (!bfVar.CH && ((Boolean) obj).booleanValue()) {
            bfVar.CH = true;
            Object objEmit = this.CG.emit(obj, bfVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B3(Object obj, qp qpVar) {
        p51.j.F(qpVar.CG);
        if (!qpVar.CH && !((Boolean) obj).booleanValue()) {
            qpVar.CH = true;
            Object objEmit = this.CG.emit(obj, qpVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B4(Object obj, c62.bf bfVar) {
        p51.j.F(bfVar.CG);
        if (!bfVar.CH && ((Boolean) obj).booleanValue()) {
            bfVar.CH = true;
            Object objEmit = this.CG.emit(obj, bfVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B5(Object obj, qp qpVar) {
        p51.j.F(qpVar.CG);
        if (!qpVar.CH && ((Boolean) obj).booleanValue()) {
            qpVar.CH = true;
            Object objEmit = this.CG.emit(obj, qpVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B6(Object obj, c62.bf bfVar) {
        p51.j.F(bfVar.CG);
        if (!bfVar.CH) {
            f23.b8 b8Var = f23.b8.B;
            fq fqVarV = ((cp) obj).V("code");
            List list = fqVarV != null ? fqVarV.D : null;
            if (list == null) {
                list = p52.b9.CF;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (kl.B4(((l04.bb) obj2).C) != null) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj3 = arrayList.get(i);
                i++;
                d37.b5.B2(arrayList2, ((l04.bb) obj3).B);
            }
            bfVar.CH = true;
            Object objEmit = this.CG.emit(arrayList2, bfVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B7(Object obj, qp qpVar) {
        p51.j.F(qpVar.CG);
        if (!qpVar.CH && !((Boolean) obj).booleanValue()) {
            qpVar.CH = true;
            Object objEmit = this.CG.emit(obj, qpVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B8(Object obj, c62.bf bfVar) {
        p51.j.F(bfVar.CG);
        if (!bfVar.CH) {
            fq fqVarV = ((cp) obj).V("incognitoChatApart");
            ArrayList arrayList = fqVarV != null ? fqVarV.H : null;
            bfVar.CH = true;
            Object objEmit = this.CG.emit(arrayList, bfVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object B9(Object obj, qp qpVar) {
        p51.j.F(qpVar.CG);
        if (!qpVar.CH) {
            Boolean boolValueOf = Boolean.valueOf(((Number) obj).intValue() > 0);
            qpVar.CH = true;
            Object objEmit = this.CG.emit(boolValueOf, qpVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object BB(Object obj, qp qpVar) {
        p51.j.F(qpVar.CG);
        if (!qpVar.CH && ((Boolean) obj).booleanValue()) {
            qpVar.CH = true;
            Object objEmit = this.CG.emit(obj, qpVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object D(Object obj, bk bkVar) {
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

    public Object F(Object obj, qp qpVar) {
        p51.j.F(qpVar.CG);
        if (!qpVar.CH) {
            Boolean boolValueOf = Boolean.valueOf(!((cp) obj).B.isEmpty());
            qpVar.CH = true;
            Object objEmit = this.CG.emit(boolValueOf, qpVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object H(Object obj, xt xtVar) {
        p51.j.F(xtVar.CG);
        boolean z = xtVar.CH;
        p51.b2 b2Var = p51.b2.B;
        if (z) {
            return b2Var;
        }
        ((Boolean) obj).getClass();
        xtVar.CH = true;
        Object objEmit = this.CG.emit(b2Var, xtVar);
        p59.b bVar = p59.b.CF;
        return objEmit == bVar ? bVar : b2Var;
    }

    public Object J(Object obj, d70.bg bgVar) {
        p51.j.F(bgVar.CG);
        boolean z = bgVar.CH;
        p51.b2 b2Var = p51.b2.B;
        if (z) {
            return b2Var;
        }
        ((Boolean) obj).getClass();
        bgVar.CH = true;
        Object objEmit = this.CG.emit(b2Var, bgVar);
        p59.b bVar = p59.b.CF;
        return objEmit == bVar ? bVar : b2Var;
    }

    public Object K(Object obj, md mdVar) {
        p51.j.F(mdVar.CG);
        if (!mdVar.CH) {
            int iOrdinal = ((h2) obj).ordinal();
            bq bqVar = null;
            if (iOrdinal != 0 && iOrdinal != 1) {
                bqVar = iOrdinal != 2 ? bq.CF : bq.CG;
            }
            if (bqVar != null) {
                mdVar.CH = true;
                Object objEmit = this.CG.emit(bqVar, mdVar);
                p59.b bVar = p59.b.CF;
                if (objEmit == bVar) {
                    return bVar;
                }
            }
        }
        return p51.b2.B;
    }

    public Object L(Object obj, lm lmVar) {
        p51.j.F(lmVar.CG);
        if (!lmVar.CH && (obj instanceof ds)) {
            lmVar.CH = true;
            Object objEmit = this.CG.emit(obj, lmVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object M(Object obj, n5 n5Var) {
        p51.j.F(n5Var.CG);
        if (!n5Var.CH && ((Boolean) obj).booleanValue()) {
            n5Var.CH = true;
            Object objEmit = this.CG.emit(obj, n5Var);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object N(Object obj, bv2 bv2Var) {
        p51.j.F(bv2Var.CG);
        if (!bv2Var.CH && !(((dq) obj) instanceof dk)) {
            bv2Var.CH = true;
            Object objEmit = this.CG.emit(obj, bv2Var);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object P(Object obj, c62.bf bfVar) {
        p51.j.F(bfVar.CG);
        if (!bfVar.CH && ((Boolean) obj).booleanValue()) {
            bfVar.CH = true;
            Object objEmit = this.CG.emit(obj, bfVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object Q(Object obj, qp qpVar) {
        p51.j.F(qpVar.CG);
        if (!qpVar.CH) {
            String str = ((cp) obj).C;
            fk fkVar = str != null ? new fk(str) : null;
            qpVar.CH = true;
            Object objEmit = this.CG.emit(fkVar, qpVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object R(Object obj, lm lmVar) {
        p51.j.F(lmVar.CG);
        if (!lmVar.CH) {
            db dbVar = db.K7;
            lmVar.CH = true;
            Object objEmit = this.CG.emit(dbVar, lmVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object S(Object obj, n5 n5Var) {
        p51.j.F(n5Var.CG);
        if (!n5Var.CH && ((Boolean) obj).booleanValue()) {
            n5Var.CH = true;
            Object objEmit = this.CG.emit(obj, n5Var);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object T(Object obj, c62.bf bfVar) {
        p51.j.F(bfVar.CG);
        if (!bfVar.CH && ((Boolean) obj).booleanValue()) {
            bfVar.CH = true;
            Object objEmit = this.CG.emit(obj, bfVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object V(Object obj, qp qpVar) {
        p51.j.F(qpVar.CG);
        if (!qpVar.CH) {
            Boolean boolValueOf = Boolean.valueOf(((z9.w) obj).B(z9.w.CK));
            qpVar.CH = true;
            Object objEmit = this.CG.emit(boolValueOf, qpVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object W(Object obj, lm lmVar) {
        p51.j.F(lmVar.CG);
        if (!lmVar.CH) {
            fs fsVar = new fs((dz) obj, false, (byte) 21);
            lmVar.CH = true;
            Object objEmit = this.CG.emit(fsVar, lmVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object X(Object obj, c62.bf bfVar) {
        p51.j.F(bfVar.CG);
        if (!bfVar.CH) {
            zk zkVar = new zk(((f5) obj).B, null, true);
            bfVar.CH = true;
            Object objEmit = this.CG.emit(zkVar, bfVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object Z(Object obj, qp qpVar) {
        p51.j.F(qpVar.CG);
        if (!qpVar.CH) {
            Destination destinationL = ((cp) obj).L();
            Chat chat = destinationL instanceof Chat ? (Chat) destinationL : null;
            b50 b50Var = chat != null ? chat.B : null;
            qpVar.CH = true;
            Object objEmit = this.CG.emit(b50Var, qpVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x015e  */
    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        b0 b0Var;
        byte b = 14;
        byte b44 = 26;
        byte b56 = 10;
        byte b78 = 4;
        byte b88 = 0;
        byte b100 = 22;
        byte b101 = 16;
        byte b102 = 7;
        byte b103 = 3;
        switch (this.CF) {
            case 0:
                if (fVar instanceof b0) {
                    b0Var = (b0) fVar;
                    int i = b0Var.CG;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        b0Var.CG = i - Integer.MIN_VALUE;
                    } else {
                        b0Var = new b0(this, fVar);
                    }
                } else {
                    b0Var = new b0(this, fVar);
                }
                Object obj2 = b0Var.CF;
                int i24 = b0Var.CG;
                if (i24 == 0) {
                    p51.j.F(obj2);
                    List list = (List) obj;
                    ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((x) it.next()).B());
                    }
                    b0Var.CG = 1;
                    Object objEmit = this.CG.emit(arrayList, b0Var);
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
                return B(obj, new c62.bf(this, fVar, b103));
            case 2:
                return P(obj, new c62.bf(this, fVar, b102));
            case 3:
                return T(obj, new c62.bf(this, fVar, b56));
            case 4:
                return X(obj, new c62.bf(this, fVar, b));
            case 5:
                return B0(obj, new c62.bf(this, fVar, b101));
            case 6:
                return B2(obj, new c62.bf(this, fVar, (byte) 19));
            case 7:
                return D(obj, new bk(this, fVar, b78));
            case 8:
                return B4(obj, new c62.bf(this, fVar, (byte) 23));
            case 9:
                return B6(obj, new c62.bf(this, fVar, b44));
            case 10:
                return B8(obj, new c62.bf(this, fVar, (byte) 28));
            case 11:
                return F(obj, new qp(this, fVar, (byte) 1));
            case 12:
                return Q(obj, new qp(this, fVar, (byte) 3));
            case 13:
                return V(obj, new qp(this, fVar, (byte) 5));
            case 14:
                return Z(obj, new qp(this, fVar, (byte) 7));
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return B1(obj, new qp(this, fVar, (byte) 9));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return B3(obj, new qp(this, fVar, (byte) 11));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return B5(obj, new qp(this, fVar, (byte) 13));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return H(obj, new xt(this, fVar, b100));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return B7(obj, new qp(this, fVar, (byte) 16));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return J(obj, new d70.bg(this, fVar, b88));
            case 21:
                return B9(obj, new qp(this, fVar, (byte) 21));
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return K(obj, new md(this, fVar, b100));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return L(obj, new lm(this, fVar, b88));
            case 24:
                return BB(obj, new qp(this, fVar, (byte) 29));
            case 25:
                return M(obj, new n5(this, fVar, b78));
            case 26:
                return S(obj, new n5(this, fVar, (byte) 8));
            case 27:
                return R(obj, new lm(this, fVar, b44));
            case 28:
                return W(obj, new lm(this, fVar, (byte) 27));
            default:
                return N(obj, new bv2(this, fVar, (byte) 14));
        }
    }
}
