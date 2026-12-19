package f92;

import d98.nv;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class cb implements gg {
    public final long CF;
    public final o88.f CG = new o88.f((byte) 3);
    public ArrayList CH;
    public int CJ;
    public final long CK;
    public final /* synthetic */ cj CL;

    public cb(cj cjVar, long j) {
        this.CL = cjVar;
        this.CF = j;
        this.CK = ((Number) ((nv) ((b64.q) cjVar.G.H).CG).invoke()).longValue();
    }

    public final Object B(byte[] bArr, f44.dp dpVar) {
        boolean z;
        ArrayList arrayListB;
        Object obj = dpVar.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj);
        if (dpVar.CH) {
            bArr = (byte[]) dpVar.CJ;
        } else {
            synchronized (this.CG) {
                z = false;
                if (this.CH != null && this.CJ + bArr.length > 32768) {
                    z = true;
                }
            }
            if (z) {
                g04.b2 b2Var = this.CL.S;
                f62.bx bxVar = new f62.bx((byte) 17);
                dpVar.CJ = bArr;
                dpVar.CH = true;
                if (b2Var.B(bxVar, dpVar) == bVar) {
                    return bVar;
                }
            }
        }
        synchronized (this.CG) {
            try {
                ArrayList arrayList = this.CH;
                if (arrayList == null || this.CJ + bArr.length > 32768) {
                    arrayList = null;
                }
                this.CJ = arrayList == null ? bArr.length : this.CJ + bArr.length;
                if (arrayList != null) {
                    arrayList.add(bArr);
                }
                arrayListB = null;
                if (arrayList == null) {
                    arrayListB = p52.v.B(bArr);
                    this.CH = arrayListB;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayListB == null) {
            return p51.b2.B;
        }
        cj cjVar = this.CL;
        cjVar.L(new c9(this, cjVar, arrayListB, (byte) 0));
        return p51.b2.B;
    }

    @Override // f92.gg
    public final Object G(byte[] bArr, p58.f fVar) {
        return B(bArr, new f44.dp(this, fVar, (byte) 22));
    }

    @Override // f92.gg
    public final void J(Map map) {
        cj cjVar = this.CL;
        cjVar.L(new c9(map, cjVar, this));
    }
}
