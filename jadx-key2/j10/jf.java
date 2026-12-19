package j10;

import j18.d71;
import j18.db4;
import j18.dc9;
import j18.dd8;

/* JADX INFO: loaded from: classes6.dex */
public final class jf implements j11.c5, j11.br {
    public static final jh B = new jh(null);

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00cb, code lost:
    
        if (r4 == r6) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object B(int r9, boolean r10, java.lang.Throwable r11, g36.r r12, p74.f r13, j10.q1 r14, e81.d r15) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.jf.B(int, boolean, java.lang.Throwable, g36.r, p74.f, j10.q1, e81.d):java.lang.Object");
    }

    public static dd8 C(String str, String str2) {
        if (p70.q.H(str, "ExitPlanMode")) {
            return new db4(str2, false);
        }
        return p70.q.H(str, "AskUserQuestion") ? new d71(str2, null) : new dc9(str2);
    }

    public static boolean D(String str, String str2, String str3, String str4) {
        if (str == null || !str.equals(str2)) {
            return false;
        }
        g31.j jVar = g31.j.CG;
        c48.m mVar = g31.l.B;
        if (mVar != null && mVar.H(jVar)) {
            mVar.J(jVar, "Claude", j7.b.V(str3, " stuck at cursor=", str2, "; stopping"));
        }
        g59.b1.M(g59.b1.B, new RuntimeException("listClientEventsV2 cursor echo — pagination stopped early"), str4, g59.z.CG, null, null, 56);
        return true;
    }
}
