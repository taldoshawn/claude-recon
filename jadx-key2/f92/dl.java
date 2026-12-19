package f92;

import c61.bx4;
import c61.dt2;
import com.anthropic.claude.api.result.NotSentAfterCheckException;
import com.anthropic.claude.bardhub.BardError;
import com.anthropic.claude.conversation.rust.HubNotAcknowledgedException;
import com.anthropic.claude.conversation.rust.HubSendDeadlineException;
import com.anthropic.claude.networking.rpc.contract.ConnectException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import m90.jk;

/* JADX INFO: loaded from: classes5.dex */
public final class dl {
    public final String B;
    public final String C;
    public final b58.dv D;
    public final int F;
    public final p51.k G;
    public final List H;
    public final Boolean J;
    public final Boolean K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final Throwable P;
    public final dt2 Q;
    public final Throwable R;
    public final p51.p S;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [p52.b9] */
    public dl(String str, String str2, b58.dv dvVar, int i, p51.k kVar, List list, Boolean bool, Boolean bool2, boolean z, boolean z8, boolean z10, byte[] bArr, Throwable th) {
        Throwable th2;
        byte[] bArr2;
        ?? arrayList;
        Object next;
        Throwable hubSendDeadlineException = th;
        this.B = str;
        this.C = str2;
        this.D = dvVar;
        this.F = i;
        this.G = kVar;
        this.H = list;
        this.J = bool;
        this.K = bool2;
        this.L = z;
        this.M = z8;
        this.N = z10;
        f15.gb gbVar = null;
        if (bArr.length != 0) {
            bl blVar = new bl(bArr);
            byte[] bArrC = blVar.B() ? blVar.C() : null;
            ConnectException connectException = null;
            if (blVar.B()) {
                String strL = blVar.L();
                String strK = blVar.K();
                int iD = blVar.D();
                if (iD == 0) {
                    arrayList = p52.b9.CF;
                } else {
                    arrayList = new ArrayList(iD);
                    do {
                        String strL2 = blVar.L();
                        byte[] bArrC2 = blVar.C();
                        int length = bArrC2.length;
                        jk.BL(bArrC2.length, 0L, length);
                        arrayList.add(new i28.c(strL2, new q41.p(p52.t.BN(bArrC2, 0, length))));
                        iD--;
                    } while (iD > 0);
                }
                Iterator it = i28.b.K4.iterator();
                do {
                    next = null;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                } while (!((i28.b) next).CF.equals(strL));
                i28.b bVar = (i28.b) next;
                connectException = new ConnectException(bVar == null ? i28.b.UNKNOWN : bVar, strK, null, null, arrayList, null, 44);
            }
            gbVar = new f15.gb(bArrC, connectException);
        }
        if (gbVar == null || (th2 = (ConnectException) gbVar.CG) == null) {
            th2 = null;
        } else if (p70.q.H(th2.getMessage(), "by a route") && (hubSendDeadlineException instanceof d85.w)) {
            th2 = hubSendDeadlineException;
        }
        this.P = th2;
        dt2 dt2Var = null;
        if (gbVar != null && (bArr2 = (byte[]) gbVar.CF) != null) {
            dt2Var = (dt2) dt2.K0.H(bArr2);
        }
        this.Q = dt2Var;
        boolean zD = D();
        b58.dv dvVar2 = this.D;
        if (zD) {
            hubSendDeadlineException = (dvVar2 == null || dvVar2.CJ != 3) ? new NotSentAfterCheckException() : new IllegalStateException("nobody answered the check");
        } else {
            if (p70.q.H(dvVar2 != null ? (String) dvVar2.CG : null, "HubDeviceSigner")) {
                hubSendDeadlineException = new IllegalStateException("not signed");
            } else {
                b58.dv dvVar3 = this.D;
                if (p70.q.H(dvVar3 != null ? (String) dvVar3.CG : null, "Overdue") && this.D.CJ == 0) {
                    hubSendDeadlineException = new HubSendDeadlineException("send deadline exceeded with no answer");
                } else {
                    b58.dv dvVar4 = this.D;
                    if (!p70.q.H(dvVar4 != null ? (String) dvVar4.CG : null, "Connection")) {
                        hubSendDeadlineException = null;
                    }
                }
            }
        }
        this.R = hubSendDeadlineException;
        this.S = p51.j.D(new f67.v(this, (byte) 24));
    }

    public final com.anthropic.claude.api.errors.b B() {
        return (com.anthropic.claude.api.errors.b) this.S.getValue();
    }

    public final d27.d C() {
        if (H()) {
            return new d27.c(new HubNotAcknowledgedException("not acknowledged by the server in time"));
        }
        com.anthropic.claude.api.errors.b bVarB = B();
        if (bVarB != null) {
            return new d27.b(0, bVarB, (p80.j) null, 12);
        }
        Throwable th = this.R;
        if (th != null) {
            return new d27.c(th);
        }
        p99.d.Q("Required value was null.");
        return null;
    }

    public final boolean D() {
        b58.dv dvVar = this.D;
        return p70.q.H(dvVar != null ? (String) dvVar.CG : null, "NotSentAfterCheck");
    }

    public final f88.cw F() {
        com.anthropic.claude.api.errors.b bVarB = B();
        if (bVarB == null) {
            Throwable th = this.R;
            if (th instanceof BardError.Terminal) {
                return new f88.cq(th, null, null, null, 14);
            }
            if (th != null) {
                return new f88.cs(th);
            }
            p99.d.Q("Required value was null.");
            return null;
        }
        HashSet hashSet = new HashSet();
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            hashSet.add(new k32.cp((String) it.next()));
        }
        boolean zH = p70.q.H(this.J, Boolean.TRUE);
        dt2 dt2Var = this.Q;
        return new f88.ct(bVarB, hashSet, zH, p70.q.H(dt2Var != null ? dt2Var.JX : null, new bx4()));
    }

    public final d27.d G() {
        b58.dv dvVar = this.D;
        return p70.q.H(dvVar != null ? (String) dvVar.CG : null, "ConnectError") ? new d27.c(new IllegalStateException("the hub refused the write")) : C();
    }

    public final boolean H() {
        b58.dv dvVar = this.D;
        return p70.q.H(dvVar != null ? (String) dvVar.CG : null, "Overdue") && this.R == null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0029  */
    public final boolean J() {
        String strB7;
        b58.dv dvVar = this.D;
        if (!p70.q.H(dvVar != null ? (String) dvVar.CG : null, "ConnectError")) {
            return false;
        }
        Throwable th = this.P;
        if (th != null) {
            q14.w wVar = f70.v.B;
            if (f70.v.D(th) != null) {
                com.anthropic.claude.api.errors.b bVarB = B();
                strB7 = null;
                if (bVarB != null) {
                    strB7 = bVarB.B7();
                }
            } else {
                strB7 = this.C;
            }
        } else {
            strB7 = this.C;
        }
        if (strB7 == null) {
            return true;
        }
        com.anthropic.claude.api.errors.b bVarB2 = B();
        return (bVarB2 != null ? c98.n.D(bVarB2) : null) == null;
    }
}
