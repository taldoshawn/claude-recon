package j10;

import c70.wq;
import f33.xd;
import j18.dk4;
import j18.dv5;
import j18.f24;
import j18.vf;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class f1 implements f0 {
    public final i22.k B;
    public final String C;

    public f1(i22.k kVar, String str) {
        this.B = kVar;
        this.C = str;
    }

    public final Object B(String str, String str2, i87.j jVar) {
        dk4 dk4Var;
        Object objBH = jVar.CG;
        p51.j.F(objBH);
        if (!jVar.CH) {
            List listS = p52.v.S(new dv5(str2, "always_allow"));
            jVar.CH = true;
            objBH = i94.b.BH(this.B, this.C, str, listS, jVar);
            p59.b bVar = p59.b.CF;
            if (objBH == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objBH;
        int iR = wq.R(gVar);
        if (iR == -1) {
            o80.k.X();
            return null;
        }
        if (iR == 0) {
            d27.f fVar = (d27.f) gVar;
            List listB38 = ((f24) fVar.CG).B38();
            return (listB38 == null || (dk4Var = (dk4) p52.b2.C3(listB38)) == null) ? new d27.f(fVar.CF, p51.b2.B) : hq.C(dk4Var.T());
        }
        if (iR != 1) {
            return gVar;
        }
        hq.B((d27.b) gVar);
        return gVar;
    }

    @Override // j10.f0
    public final Object B6(vf vfVar, d06.w wVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "api/organizations/{organizationId}/dust/generate_routine_draft");
        mVar.P = true;
        mVar.N("organizationId", this.C);
        mVar.K(vfVar, i93.b7.BL());
        return this.B.C(mVar.C(), i93.h.BP(), wVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0079  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a2 A[LOOP:1: B:17:0x009c->B:19:0x00a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:22:0x00e1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:29:0x0101 A[LOOP:0: B:27:0x00fb->B:29:0x0101, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0110  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00df -> B:23:0x00e2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object C(java.lang.String r13, java.util.List r14, d47.w r15) {
        /*
            Method dump skipped, instruction units count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.f1.C(java.lang.String, java.util.List, d47.w):java.lang.Object");
    }

    @Override // j10.f0
    public final Object C8(String str, List list, f33.t tVar) {
        return C(str, list, new d47.w(this, tVar, (byte) 13));
    }

    @Override // j10.f0
    public final Object C9(List list, d54.j8 j8Var) {
        i22.m mVar = new i22.m(i22.bh.CG, "api/organizations/{organizationId}/cowork/safety_flags/batch");
        mVar.N("organizationId", this.C);
        mVar.K(new j18.qv(list), i90.l.B9());
        return this.B.C(mVar.C(), i93.h.BJ(), j8Var);
    }

    @Override // j10.f0
    public final Object F2(String str, String str2, xd xdVar) {
        return B(str, str2, new i87.j(this, xdVar, (byte) 23));
    }

    @Override // j10.f0
    public final Object G(String str, g51.f fVar) {
        return this.B.C(wq.K(new i22.m(i22.bh.CF, "api/organizations/{organizationId}/cowork/messages/{messageId}/safety_flags"), "organizationId", this.C, "messageId", str), i93.m.BM(), fVar);
    }
}
