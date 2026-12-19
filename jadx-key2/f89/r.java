package f89;

import g59.b1;
import g59.b2;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    public boolean B;
    public Object C;

    public r(q15.w wVar) {
        this.C = wVar;
        this.B = true;
    }

    public static void N(int i, boolean z, boolean z8) {
        if (z8) {
            b1 b1Var = b1.B;
            b1.K(g59.z.CF, "Our RUM client kept a batch that the route through our proxy refused. Only a process's first refusal is reported", new b2[]{new b2("http_status", Integer.valueOf(i))}, null, null, 56);
        } else {
            b1 b1Var2 = b1.B;
            b1.K(g59.z.CG, "Our RUM client dropped a batch, because the upload's status allows no retry. Reported once per endpoint in each process", new b2[]{new b2("http_status", Integer.valueOf(i)), new b2("spans", Boolean.valueOf(z))}, null, null, 56);
        }
    }

    public void B() {
        this.B = true;
    }

    public void C() {
        this.B = false;
    }

    public void D() {
        this.B = false;
    }

    public void F(byte b) {
        ((q15.w) this.C).writeLong(b);
    }

    public void G(char c) {
        ((q15.w) this.C).D(c);
    }

    public void H(int i) {
        ((q15.w) this.C).writeLong(i);
    }

    public void J(long j) {
        ((q15.w) this.C).writeLong(j);
    }

    public void K(String str) {
        ((q15.w) this.C).C(str);
    }

    public void L(short s) {
        ((q15.w) this.C).writeLong(s);
    }

    public void M(String str) {
        ((q15.w) this.C).K(str);
    }

    public void P() {
    }

    public void Q() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ r(Object obj, int i) {
        this.C = obj;
        this.B = i;
    }

    public /* synthetic */ r(Object obj, boolean z) {
        this.B = z;
        this.C = obj;
    }

    public r(p83.j jVar, boolean z) {
        this.C = jVar;
        this.B = z;
    }
}
