package h29;

import android.content.Intent;
import c70.wz;
import com.anthropic.claude.core.telemetry.SilentException;
import d00.d3;
import d98.nk;
import f34.kq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k88.f3;
import k88.f4;
import k88.f5;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements p {
    public final bn B;
    public final g46.b C;
    public final d54.b1 D;
    public final f3 F;
    public final nk G;
    public final d54.b3 H;
    public volatile boolean J;

    public c(bn bnVar, g46.b bVar, d54.b1 b1Var, f3 f3Var, nk nkVar, d54.b3 b3Var) {
        this.B = bnVar;
        this.C = bVar;
        this.D = b1Var;
        this.F = f3Var;
        this.G = nkVar;
        this.H = b3Var;
    }

    @Override // h29.p
    public final Object B(d00.c cVar, p58.f fVar) {
        return G(cVar, new h16.bc_(this, fVar, (byte) 3));
    }

    @Override // h29.p
    public final boolean C(d3 d3Var) {
        if (b.B[d3Var.ordinal()] != 1) {
            o80.k.X();
            return false;
        }
        try {
            this.C.B.startActivity(new Intent("android.settings.VOICE_INPUT_SETTINGS").addFlags(268435456));
            return true;
        } catch (Exception e) {
            SilentException.B(new SilentException("Failed to open the default assistant's settings", e), g59.z.CG, null, 6);
            return false;
        }
    }

    @Override // h29.p
    public final Object D(ArrayList arrayList, p58.f fVar) {
        return H(arrayList, new c62.b2(this, fVar, (byte) 20));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:39:0x008d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a7 A[RETURN] */
    @Override // h29.p
    public final boolean F(d00.z zVar) {
        List list;
        switch (zVar.ordinal()) {
            case 1:
                g46.b bVar = this.C;
                Boolean bool = (Boolean) bVar.D.getValue();
                if (bool != null) {
                    return bool.booleanValue();
                }
                if (bVar.F.compareAndSet(false, true)) {
                    g59.b1 b1Var = g59.b1.B;
                    g59.b1.V("default_assistant_role.read_before_first_answer", p52.bb.CF);
                    return false;
                }
                return false;
            case 2:
                bn bnVar = this.B;
                if (bnVar == null || !((Boolean) ((h93.h) bnVar).F.getValue()).booleanValue()) {
                    return false;
                }
                return true;
            case 3:
                d54.b1 b1Var2 = this.D;
                if (b1Var2 == null || b1Var2.B.H.N() <= 0) {
                    return false;
                }
                return true;
            case 4:
                return this.J;
            case 5:
                nk nkVar = this.G;
                if (nkVar != null) {
                    j73.f fVar = (j73.f) nkVar.B;
                    if (fVar.F() && !fVar.D() && !fVar.B()) {
                        return true;
                    }
                }
                return false;
            case 6:
                d54.b3 b3Var = this.H;
                if (b3Var != null) {
                    kq kqVar = (kq) b3Var.B.getValue();
                    if (kqVar.D() && ((list = (List) kqVar.P.getValue()) == null || !list.isEmpty())) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (kqVar.F().contains(((d23.bf) it.next()).getId())) {
                            }
                        }
                    }
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    public final Object G(d00.c cVar, h16.bc_ bc_Var) {
        Object objBX = bc_Var.CG;
        p51.j.F(objBX);
        boolean z = false;
        z = false;
        if (bc_Var.CH) {
            if (((Boolean) objBX).booleanValue()) {
                z = true;
            }
        } else {
            if (b.C[cVar.ordinal()] != 1) {
                o80.k.X();
                return null;
            }
            f3 f3Var = this.F;
            if (f3Var != null) {
                bc_Var.CH = true;
                f5 f5Var = (f5) f3Var;
                objBX = p90.b9.BX(f5Var.C.C(), new f4(f5Var, wz.CODE_LIST, z ? (byte) 1 : (byte) 0), bc_Var);
                p59.b bVar = p59.b.CF;
                if (objBX == bVar) {
                    return bVar;
                }
                if (((Boolean) objBX).booleanValue()) {
                    z = true;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    public final Object H(ArrayList arrayList, c62.b2 b2Var) {
        Object objBX = b2Var.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(objBX);
        boolean z = false;
        if (!b2Var.CH) {
            if (arrayList.contains(d00.z.CJ)) {
                f3 f3Var = this.F;
                if (f3Var != null) {
                    wz wzVar = wz.CODE_LIST;
                    b2Var.CJ = this;
                    b2Var.CH = true;
                    f5 f5Var = (f5) f3Var;
                    objBX = p90.b9.BX(f5Var.C.C(), new k87.bl(f5Var, wzVar, (byte) 3), b2Var);
                    if (objBX == bVar) {
                        return bVar;
                    }
                }
                this.J = z;
            }
            return p51.b2.B;
        }
        this = (c) b2Var.CJ;
        if (((Boolean) objBX).booleanValue()) {
            z = true;
        }
        this.J = z;
        return p51.b2.B;
    }
}
