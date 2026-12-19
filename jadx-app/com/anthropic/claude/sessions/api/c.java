package com.anthropic.claude.sessions.api;

import c70.wq;
import f14.b9;
import f16.js;
import f34.cr;
import f34.gp;
import f34.gs;
import f34.h0;
import g51.f;
import i22.bh;
import i22.k;
import i22.m;
import i90.h;
import i90.l;
import i93.b3;
import i93.b7;
import i93.cc;
import i93.p;
import i93.x;
import i94.bt;
import i94.bw;
import j10.fc;
import j10.ff;
import j10.fh;
import j18.c93;
import j18.ck0;
import j18.t6;
import j18.tp;
import m90.jm;
import q13.cm;
import q14.b4;
import q14.b5;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements fh {
    public final k B;
    public final String C;

    public c(k kVar, String str) {
        this.B = kVar;
        this.C = str;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x0070  */
    /* JADX WARN: Code duplicated, block: B:15:0x008b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0098  */
    /* JADX WARN: Code duplicated, block: B:19:0x009d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0029  */
    /* JADX WARN: Code duplicated, block: B:9:0x0064 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0062 -> B:10:0x0065). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object B(j18.ck0 r10, f14.b9 r11) {
        /*
            r9 = this;
            java.lang.Object r3 = r11.CJ
            p51.j.F(r3)
            boolean r0 = r11.CK
            if (r0 == 0) goto L1a
            int r6 = r11.CH
            int r7 = r11.CG
            java.lang.Object r4 = r11.CP
            p70.b7 r4 = (p70.b7) r4
            java.lang.Object r5 = r11.CN
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r10 = r11.CL
            j18.ck0 r10 = (j18.ck0) r10
            goto L65
        L1a:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            p70.b7 r4 = new p70.b7
            r4.<init>()
            r6 = 0
            r7 = 50
        L27:
            if (r6 >= r7) goto La2
            i22.m r3 = new i22.m
            i22.bh r0 = i22.bh.CF
            java.lang.String r1 = "v1/code/runners/self-hosted/pools"
            r3.<init>(r0, r1)
            r10.getClass()
            java.lang.String r0 = "POOL_VIEW_SNAPSHOT"
            java.lang.String r1 = "view"
            r3.S(r1, r0)
            java.lang.Object r0 = r4.CF
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "cursor"
            r3.S(r1, r0)
            i22.n r3 = r3.C()
            g51.n r8 = i93.b3.BH()
            r11.CL = r10
            r11.CN = r5
            r11.CP = r4
            r11.CG = r7
            r11.CH = r6
            r0 = 1
            r11.CK = r0
            i22.k r0 = r9.B
            java.lang.Object r3 = r0.C(r3, r8, r11)
            p59.b r0 = p59.b.CF
            if (r3 != r0) goto L65
            return r0
        L65:
            d27.g r3 = (d27.g) r3
            int r0 = d26.g.P(r3)
            r1 = -1
            if (r0 == r1) goto L9d
            if (r0 == 0) goto L9c
            d27.f r3 = (d27.f) r3
            java.lang.Object r0 = r3.CG
            j10.hs r0 = (j10.hs) r0
            java.util.List r0 = r0.B39()
            p52.b7.BB(r5, r0)
            java.lang.Object r0 = r3.CG
            j10.hs r0 = (j10.hs) r0
            java.lang.String r0 = r0.B38()
            java.lang.String r0 = j10.j7.B(r0)
            if (r0 != 0) goto L98
            d27.f r0 = new d27.f
            int r1 = r3.CF
            j18.zh r2 = new j18.zh
            r2.<init>(r5)
            r0.<init>(r1, r2)
            return r0
        L98:
            r4.CF = r0
            int r6 = r6 - r1
            goto L27
        L9c:
            return r3
        L9d:
            o80.k.X()
            r0 = 0
            return r0
        La2:
            d27.c r0 = new d27.c
            com.anthropic.claude.sessions.api.EnvironmentsApiImpl$SelfHostedPoolsNeverEnded r1 = new com.anthropic.claude.sessions.api.EnvironmentsApiImpl$SelfHostedPoolsNeverEnded
            r1.<init>()
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.sessions.api.c.B(j18.ck0, f14.b9):java.lang.Object");
    }

    @Override // j10.fh
    public final Object B5(js jsVar) {
        m mVar = new m(bh.CG, "v1/environment_providers/private/organizations/{organizationId}/cloud/ensure_default");
        mVar.P = true;
        mVar.N("organizationId", this.C);
        return this.B.C(mVar.C(), x.C3(), jsVar);
    }

    @Override // j10.fh
    public final Object BQ(String str, gp gpVar) {
        m mVar = new m(bh.CF, "v1/code/agent-proxy/environment-credentials");
        mVar.P = true;
        mVar.S("environment_id", str);
        return this.B.C(mVar.C(), l.BB(), gpVar);
    }

    @Override // j10.fh
    public final Object C(String str, tp tpVar, h0 h0Var) {
        m mVar = new m(bh.CG, "v1/environment_providers/private/organizations/{organizationId}/environments/{environmentId}");
        mVar.P = true;
        mVar.N("organizationId", this.C);
        mVar.N("environmentId", str);
        mVar.K(tpVar, b3.BG());
        return this.B.C(mVar.C(), x.C3(), h0Var);
    }

    @Override // j10.fh
    public final Object CK(js jsVar) {
        m mVar = new m(bh.CF, "v1/code/session-preselect");
        mVar.P = true;
        mVar.R("include_repositories", Boolean.TRUE);
        return this.B.C(mVar.C(), cc.BR(), jsVar);
    }

    @Override // j10.fh
    public final Object CP(String str, f fVar) {
        m mVar = new m(bh.CF, "v1/environment_providers/private/organizations/{organizationId}/environments/{environmentId}");
        mVar.P = true;
        return this.B.C(wq.K(mVar, "organizationId", this.C, "environmentId", str), x.C3(), fVar);
    }

    @Override // j10.fh
    public final Object CT(js jsVar) {
        m mVar = new m(bh.CF, "v1/code/session-preselect");
        mVar.R("include_fallback", Boolean.TRUE);
        return this.B.C(mVar.C(), b7.BQ(), jsVar);
    }

    @Override // j10.fh
    public final Object D(js jsVar) {
        return this.B.C(new m(bh.CF, "v1/code/environment-repositories").C(), p.C2(), jsVar);
    }

    @Override // j10.fh
    public final Object D8(String str, String str2, fc fcVar, f21.k kVar) {
        m mVar = new m(bh.CG, "v1/code/agent-proxy/environment-credentials");
        mVar.P = true;
        q09.d dVarSerializer = b4.Companion.serializer();
        b5 b5Var = new b5();
        jm.BG(b5Var, "environment_id", str);
        jm.BG(b5Var, "host", str2);
        bt.BC(b5Var, fcVar);
        mVar.K(b5Var.B(), dVarSerializer);
        return this.B.C(mVar.C(), x.C7(), kVar);
    }

    @Override // j10.fh
    public final Object DF(t6 t6Var, f fVar) {
        m mVar = new m(bh.CG, "v1/environment_providers/private/organizations/{organizationId}/cloud/create");
        mVar.P = true;
        mVar.N("organizationId", this.C);
        mVar.K(t6Var, h.BJ());
        return this.B.C(mVar.C(), x.C3(), fVar);
    }

    @Override // j10.fh
    public final Object DK(String str, String str2, gs gsVar) {
        m mVar = new m(bh.CK, "v1/code/agent-proxy/environment-credentials/{credentialId}");
        mVar.N("credentialId", str2);
        mVar.S("environment_id", str);
        return this.B.C(mVar.C(), cm.C, gsVar);
    }

    @Override // j10.fh
    public final Object DM(String str, String str2, gs gsVar) {
        m mVar = new m(bh.CG, "v1/code/environments/{environmentId}/directory_listing");
        mVar.P = true;
        mVar.N("environmentId", str);
        mVar.K(new ff(str2), bw.BL());
        return this.B.C(mVar.C(), i93.h.BK(), gsVar);
    }

    @Override // j10.fh
    public final Object DW(String str, c93 c93Var, cr crVar) {
        m mVar = new m(bh.CH, "v1/code/environment-repositories/{environmentId}");
        mVar.N("environmentId", str);
        mVar.K(c93Var, b3.BN());
        return this.B.C(mVar.C(), cm.C, crVar);
    }

    @Override // j10.fh
    public final Object FK(js jsVar) {
        return B(ck0.CF, new b9(this, jsVar, (byte) 5));
    }

    @Override // j10.fh
    public final Object G0(String str, f fVar) {
        return this.B.C(wq.K(new m(bh.CG, "v1/environment_providers/private/organizations/{organizationId}/environments/{environmentId}/archive"), "organizationId", this.C, "environmentId", str), cm.C, fVar);
    }

    @Override // j10.fh
    public final Object H(String str, Integer num, f fVar) {
        m mVar = new m(bh.CF, "v1/environment_providers/private/organizations/{organizationId}/environments");
        mVar.P = true;
        mVar.N("organizationId", this.C);
        mVar.S("after_id", str);
        mVar.P(num, "limit");
        mVar.R("include_personal_environments", Boolean.TRUE);
        return this.B.C(mVar.C(), i93.m.BN(), fVar);
    }
}
