package f92;

import d54.ss;
import f16.bz5;
import f16.db4;
import f34.kp;
import f88.k3;
import f88.k9;
import f88.tn;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class gb {
    public final cj B;
    public final HashSet B0;
    public final HashSet B1;
    public final HashSet B2;
    public final HashMap B3;
    public volatile Object B4;
    public final p51.p B5;
    public final gf C;
    public final dr D;
    public final db4 F;
    public boolean G;
    public final e98.bn H;
    public List J;
    public ArrayList K;
    public String L;
    public long M;
    public long N;
    public Long P;
    public boolean Q;
    public boolean R;
    public final HashSet S;
    public boolean T;
    public final e98.bn V;
    public int W;
    public boolean X;
    public String Z;

    public gb(cj cjVar) {
        this.B = cjVar;
        this.C = cjVar.J();
        this.D = cjVar.F.B4() ? new dr(cjVar, this) : null;
        this.F = new db4();
        this.H = new e98.bn(cjVar);
        this.J = p52.b9.CF;
        this.S = new HashSet();
        this.V = new e98.bn(cjVar);
        this.B0 = new HashSet();
        this.B1 = new HashSet();
        this.B2 = new HashSet();
        this.B3 = new HashMap();
        this.B5 = p51.j.D(new g8(this, (byte) 1));
    }

    public final ArrayList B(f88.dx dxVar) {
        List listC = dxVar.C();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (!D((k3) obj)) {
                break;
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    public final void C() {
        Object obj = new Object();
        this.B4 = obj;
        ((p92.p) this.B5.getValue()).G(new kp(this, obj, (byte) 20));
    }

    public final boolean D(k3 k3Var) {
        if (!k3Var.G || k3Var.M) {
            return false;
        }
        if (k3Var.H) {
            return true;
        }
        return !ss.B8(k3Var.B, this.C.K());
    }

    public final void F() {
        if (this.G || this.D != null) {
            return;
        }
        cj cjVar = this.B;
        if (cjVar.B8.B6()) {
            this.G = true;
            cjVar.L(new g8(this, (byte) 0));
        }
    }

    public final void G(tn tnVar, f88.f1 f1Var, p69.b bVar) {
        ArrayList arrayListCZ = p52.b2.CZ(p52.v.S(tnVar.B), tnVar.C);
        int size = arrayListCZ.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListCZ.get(i);
            i++;
            k9 k9Var = (k9) obj;
            ss.B0(k9Var.B.B, this.B1);
            this.S.remove(new k32.d5(k9Var.B.B));
        }
        ((p92.p) this.B5.getValue()).G(new c62.b1(this, new bz5((Object) this, (Object) tnVar, (Object) f1Var, (Object) bVar, (byte) 16), (byte) 18));
    }
}
