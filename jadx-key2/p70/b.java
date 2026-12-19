package p70;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class b implements l, Serializable {
    public final Object CF;
    public final String CG;
    public final String CH;
    public final boolean CJ;
    public final byte CK;
    public final int CL;

    /* JADX WARN: Multi-variable type inference failed */
    public b(int i, int i24, Object obj, String str) {
        this.CF = obj;
        this.CG = "";
        this.CH = str;
        this.CJ = (i24 & 1) == 1;
        this.CK = i;
        this.CL = i24 >> 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.CJ == bVar.CJ && this.CK == bVar.CK && this.CL == bVar.CL && q.H(this.CF, bVar.CF) && this.CG.equals(bVar.CG) && this.CH.equals(bVar.CH);
    }

    @Override // p70.l
    public final int getArity() {
        return this.CK;
    }

    public final int hashCode() {
        Object obj = this.CF;
        return ((((e8.l.F(e8.l.F((obj != null ? obj.hashCode() : 0) * 961, 31, this.CG), 31, this.CH) + (this.CJ ? 1231 : 1237)) * 31) + this.CK) * 31) + this.CL;
    }

    public final String toString() {
        b8.B.getClass();
        return b9.B(this);
    }

    public b(int i, String str, int i24) {
        this(i, i24, f.NO_RECEIVER, str);
    }
}
