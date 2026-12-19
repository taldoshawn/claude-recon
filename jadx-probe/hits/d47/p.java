package d47;

import android.view.KeyEvent;
import com.anthropic.claude.app.ClaudeAppOverlay;
import com.anthropic.claude.chat.navigation.Chat;
import com.anthropic.router.model.Destination;
import d55.ff;
import d98.b50;
import d98.b55;
import d98.bb5;
import d98.d16;
import d98.dj9;
import f15.h3;
import f15.l3;
import f16.fs;
import f16.fz;
import f60.gz;
import f62.h2;
import f88.dz;
import h34.gn;
import h34.gp;
import h34.gq;
import h34.hj;
import h34.k1;
import java.util.Iterator;
import java.util.List;
import k32.f2;
import k51.f1;
import k56.h8;

/* JADX INFO: loaded from: classes.dex */
public final class p implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ p(Object obj, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x029a  */
    /* JADX WARN: Code duplicated, block: B:111:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:23:0x0091  */
    /* JADX WARN: Code duplicated, block: B:46:0x011d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0158  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b8  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean z;
        boolean z8;
        dz dzVar;
        dz dzVar2;
        Object value;
        boolean z10;
        k1.b8 b8Var;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CJ;
        Object obj3 = this.CH;
        Object obj4 = this.CG;
        k2.f fVarK = null;
        switch (b) {
            case 0:
                p90.b9.BF((g12.b) obj4, (p90.b4) obj3, 0, new c67.bn((g53.m) obj2, ((k32.c) obj).B, (byte) 16), 2);
                return b2Var;
            case 1:
                return ff.P(((f2) obj).B, (f23.bl) obj4, (l04.cp) ((k58.bb) obj3).B.D.getValue(), ((Boolean) ((i88.bv) obj2).J.getValue()).booleanValue());
            case 2:
                KeyEvent keyEventC = ((l6.d) obj).C();
                if (l6.g.V(keyEventC)) {
                    z = d98.cz.DH((e6.b8) obj4, keyEventC, (p90.b8) obj3, (dj9) obj2, true);
                }
                return Boolean.valueOf(z);
            case 3:
                return Boolean.valueOf(d98.cz.DH((e6.b8) obj4, ((l6.d) obj).C(), (p90.b8) obj3, (bb5) obj2, true));
            case 4:
                k32.d5 d5Var = (k32.d5) obj;
                String str = d5Var != null ? d5Var.B : null;
                if (((Boolean) ((p69.g) obj4).invoke(str != null ? new k32.d5(str) : null)).booleanValue()) {
                    z8 = true;
                    if (!((Boolean) ((p69.b) obj3).invoke()).booleanValue() && ((Boolean) ((d16) obj2).L.invoke()).booleanValue()) {
                        z8 = false;
                    }
                } else {
                    z8 = false;
                }
                return Boolean.valueOf(z8);
            case 5:
                b50 b50Var = (b50) obj2;
                ((e58.ch) obj4).D.invoke(e58.c8.L(b55.K((b55) obj3, ((k32.bp) obj).B, null, null, b50Var.K, null, null, false, 118), b50Var));
                return b2Var;
            case 6:
                String strC = ((c91.t) obj).C();
                e58.bp bpVar = ((k58.bb) obj4).L;
                String strC2 = ((Chat) obj2).B.C();
                ((d55.j) ((e58.cc) obj3)).getClass();
                bpVar.invoke(new l04.dj(new ClaudeAppOverlay.ImageGalleryFullScreen(strC, strC2), null, false, null, 14));
                return b2Var;
            case 7:
                return Boolean.valueOf(!e58.c8.B1((l04.cp) ((k58.bb) obj4).B.D.getValue(), ((k32.bp) obj).B, (p69.b) obj3, new e54.df((d55.k) obj2, (byte) 22)));
            case 8:
                String str2 = ((k32.d5) obj).B;
                b55 b55Var = (b55) obj3;
                b50 b50Var2 = (b50) obj2;
                k26.g gVar = b50Var2.B;
                String str3 = b50Var2.C;
                b55Var.getClass();
                ((e58.bp) obj4).invoke(new l04.d6((Destination) new Chat(b55Var.J(gVar, str3, new k26.q(str2, 0), false, false, null)), (String) null, (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1022));
                return b2Var;
            case 9:
                d79.bs bsVarQ = ((f11.bt) ((f14.h) obj4)).Q(((k32.c7) obj).B);
                p51.p pVar = (p51.p) obj3;
                if (bsVarQ == null) {
                    dzVar = dz.CN;
                } else {
                    List list = (List) pVar.getValue();
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((f15.d3) ((f14.c2) it.next())).B(bsVarQ.C0()) != null) {
                                    dzVar = dz.CN;
                                }
                            }
                        }
                    }
                    dzVar = null;
                }
                p51.p pVar2 = (p51.p) obj2;
                if (bsVarQ != null) {
                    dzVar2 = null;
                    if (bsVarQ.BQ() == f14.x.CG && !((l3) ((f14.cq) pVar2.getValue())).B()) {
                        dzVar2 = dz.CF;
                    }
                } else {
                    dzVar2 = dz.CF;
                }
                return p52.bs.BD(dzVar, dzVar2);
            case 10:
                String str4 = ((f2) obj).B;
                boolean z11 = true;
                if (!((fz) ((p51.p) obj4).getValue()).C.J()) {
                    if (((f11.bt) ((f14.h) ((p51.p) obj3).getValue())).Q(str4) != null) {
                        h3 h3Var = (h3) obj2;
                        if (!h3Var.B(str4) && !h3Var.C(str4)) {
                            z11 = false;
                        }
                    } else {
                        z11 = false;
                    }
                }
                return Boolean.valueOf(z11);
            case 11:
                if (!gz.H(((k32.bp) obj).B)) {
                    value = ((p51.p) obj3).getValue();
                } else if (p52.b2.BQ(h2.F, ((h2) ((p51.p) obj2).getValue()).C())) {
                    value = ((p51.p) obj4).getValue();
                } else {
                    value = ((p51.p) obj3).getValue();
                }
                return (d85.d) value;
            case 12:
                String str5 = ((k32.dg) obj).B;
                return new g66.bg(new g66.bj((String) obj4, str5), (g67.h) obj3, ((g68.d) obj2).B(str5));
            case 13:
                g25.v vVar = (g25.v) obj;
                String str6 = vVar != null ? vVar.B : null;
                hj hjVar = (hj) obj4;
                p90.c7 c7Var = hjVar.G;
                fs fsVar = new fs((g16.b2) obj2, (byte) 26);
                gn gnVarC = ((gp) obj3).C(hjVar.D);
                hjVar.C();
                if (gnVarC != null && c7Var.F()) {
                    k1 k1Var = (k1) fsVar.invoke();
                    long jD = hjVar.B.D();
                    p92.k kVar = hjVar.F;
                    p92.k kVar2 = gq.B;
                    Long lValueOf = Long.valueOf(gnVarC.D);
                    if (!gnVarC.F) {
                        lValueOf = null;
                    }
                    gq.B(k1Var, gnVarC, str6, jD, kVar, c7Var, lValueOf);
                }
                return b2Var;
            default:
                KeyEvent keyEventC2 = ((l6.d) obj).C();
                f1 f1Var = (f1) obj4;
                if (h8.Q(keyEventC2) && l6.f.M(l6.g.R(keyEventC2), 2) && !k56.q.BB(keyEventC2) && (b8Var = f1Var.B) != null) {
                    fVarK = k1.d.K(b8Var);
                }
                if (fVarK != null) {
                    n4.bn bnVar = (n4.bn) ((p69.b) obj3).invoke();
                    n4.j jVarB6 = bnVar != null ? k51.l.B6(bnVar, fVarK) : null;
                    if (jVarB6 != null) {
                        p69.j jVar = (p69.j) obj2;
                        Object obj5 = jVarB6.B;
                        long jL = k2.d.L(fVarK.F(), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L));
                        k1.b8 b8Var2 = f1Var.B;
                        if (b8Var2 != null) {
                            m3.c3 c3VarV = m3.d.V(b8Var2);
                            jL = m1.x.M(c3VarV).B9(c3VarV, jL);
                        }
                        z10 = ((Boolean) jVar.invoke(obj5, new k2.d(jL))).booleanValue();
                    }
                }
                return Boolean.valueOf(z10);
        }
    }
}
