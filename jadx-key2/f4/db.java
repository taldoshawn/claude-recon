package f4;

import androidx.credentials.exceptions.GetCredentialCancellationException;
import k59.hv;

/* JADX INFO: loaded from: classes2.dex */
public final class db {
    public int B;
    public int C;
    public final Object D;

    public db(int i, int i24) {
        this.D = null;
        this.B = i;
        int i39 = i24 & 7;
        this.C = i39 == 0 ? 8 : i39;
    }

    public i42.b1 B(i42.x xVar) {
        h43.bv bvVarG = xVar.G();
        if (bvVarG == null) {
            return null;
        }
        Throwable thZ = bvVarG.Z();
        if (thZ != null && (thZ.getClass().equals(GetCredentialCancellationException.class) || xVar.F().isEmpty())) {
            return null;
        }
        i42.b1 b1Var = new i42.b1(xVar.H(), bvVarG.B5());
        b1Var.M().putAll(bvVarG.B9());
        b1Var.V(bvVarG.B6());
        b1Var.T(bvVarG.B2());
        b1Var.S(xVar.J() ? bvVarG.B1() : p52.bk.BD(bvVarG.B1(), i42.b7.B(bvVarG.B1())));
        b1Var.R(xVar.F());
        return b1Var;
    }

    public db() {
        this.D = new db[256];
        this.B = 0;
        this.C = 0;
    }

    public db(int i, int i24, p69.b bVar) {
        this.B = i;
        this.C = i24;
        this.D = bVar;
    }

    public db(int i, hv hvVar, int i24) {
        this.B = i;
        this.D = hvVar;
        this.C = i24;
    }

    public db(i42.bd bdVar) {
        this.D = bdVar;
    }
}
