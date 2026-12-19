package j10;

import com.anthropic.claude.sessions.api.UnsendablePrivateNoticeId;
import j18.z6;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bv implements bt {
    public static final p76.n C = new p76.n(16, 64, 1);
    public final i22.k B;

    public bv(i22.k kVar) {
        this.B = kVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0075  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00dd  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x009e -> B:21:0x00a1). Please report as a decompilation issue!!! */
    public final Object B(String str, String str2, e81.ct ctVar) {
        List arrayList;
        p70.b7 b7Var;
        p70.b5 b5Var;
        int i;
        String str3;
        String str4;
        p59.b bVar;
        Object objB = ctVar.CJ;
        p51.j.F(objB);
        if (ctVar.CK) {
            i = ctVar.CH;
            b5Var = (p70.b5) ctVar.CP;
            b7Var = (p70.b7) ctVar.CN;
            arrayList = (List) ctVar.CM;
            str2 = (String) ctVar.CL;
            str = ctVar.CG;
        } else {
            k32.cm cmVar = k32.cm.B;
            if (!k32.cm.D(str, "chan") || (str2 != null && !k32.cm.D(str2, "cmsg"))) {
                return new d27.c(new UnsendablePrivateNoticeId("Private-notice request not sent: an id is not in the form the server accepts."));
            }
            arrayList = new ArrayList();
            b7Var = new p70.b7();
            b5Var = new p70.b5();
            b5Var.CF = 200;
            i = 0;
            i++;
            String str5 = (String) b7Var.CF;
            ctVar.CG = str;
            ctVar.CL = str2;
            ctVar.CM = arrayList;
            ctVar.CN = b7Var;
            ctVar.CP = b5Var;
            ctVar.CH = i;
            ctVar.CK = true;
            i22.m mVar = new i22.m(i22.bh.CF, "v1/code/channels/{channel_id}/private_notices");
            mVar.N("channel_id", str);
            str3 = str2;
            if (str2 == null) {
                str3 = null;
            }
            mVar.S("thread_id", str3);
            str4 = null;
            if (str2 == null && str5 == null) {
                str4 = "true";
            }
            mVar.S("awaiting_in_threads", str4);
            mVar.S("cursor", str5);
            objB = b1.B(this.B, mVar.C(), g51.p.B(z6.class), ctVar);
            bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objB;
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (gVar instanceof d27.f) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        b5Var.CF = fVar.CF;
        z6 z6Var = (z6) fVar.CG;
        p52.b7.BB(arrayList, z6Var.B);
        String str6 = z6Var.C;
        if (str6 != null || p79.x.D1(str6)) {
            str6 = null;
        }
        if (p70.q.H(str6, b7Var.CF)) {
            str6 = null;
        }
        b7Var.CF = str6;
        if (str6 != null || i >= 10) {
            return new d27.f(b5Var.CF, arrayList);
        }
        i++;
        String str7 = (String) b7Var.CF;
        ctVar.CG = str;
        ctVar.CL = str2;
        ctVar.CM = arrayList;
        ctVar.CN = b7Var;
        ctVar.CP = b5Var;
        ctVar.CH = i;
        ctVar.CK = true;
        i22.m mVar2 = new i22.m(i22.bh.CF, "v1/code/channels/{channel_id}/private_notices");
        mVar2.N("channel_id", str);
        str3 = str2;
        if (str2 == null) {
            str3 = null;
        }
        mVar2.S("thread_id", str3);
        str4 = null;
        if (str2 == null) {
            str4 = "true";
        }
        mVar2.S("awaiting_in_threads", str4);
        mVar2.S("cursor", str7);
        objB = b1.B(this.B, mVar2.C(), g51.p.B(z6.class), ctVar);
        bVar = p59.b.CF;
        if (objB == bVar) {
            return bVar;
        }
        d27.g gVar2 = (d27.g) objB;
        if (gVar2 == null) {
            o80.k.X();
            return null;
        }
        if (gVar2 instanceof d27.f) {
            return gVar2;
        }
        d27.f fVar2 = (d27.f) gVar2;
        b5Var.CF = fVar2.CF;
        z6 z6Var2 = (z6) fVar2.CG;
        p52.b7.BB(arrayList, z6Var2.B);
        String str8 = z6Var2.C;
        if (str8 != null) {
            str8 = null;
        } else {
            str8 = null;
        }
        if (p70.q.H(str8, b7Var.CF)) {
            str8 = null;
        }
        b7Var.CF = str8;
        if (str8 != null) {
        }
        return new d27.f(b5Var.CF, arrayList);
    }
}
