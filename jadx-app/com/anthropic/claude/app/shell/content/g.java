package com.anthropic.claude.app.shell.content;

import f34.p5;
import f34.p6;
import f34.p7;
import f34.p8;
import f34.p9;
import f34.qn;
import f34.qv;
import k58.bx;
import k58.bz;
import k58.c0;
import k58.c1;
import org.chromium.net.R;
import p51.p;
import p70.q;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends g51.f implements p69.g {
    public boolean CH;
    public final /* synthetic */ h CJ;
    public final /* synthetic */ CoworkDetail.CoworkScheduledTask CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, CoworkDetail.CoworkScheduledTask coworkScheduledTask) {
        super(1, null);
        this.CJ = hVar;
        this.CK = coworkScheduledTask;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (!this.CH) {
            h hVar = this.CJ;
            qv qvVar = (qv) hVar.F.getValue();
            String str = this.CK.B;
            boolean z = !hVar.B.D.G();
            this.CH = true;
            qvVar.getClass();
            obj = qvVar.B6(str, z, new qn(qvVar, this, (byte) 1));
            p59.b bVar = p59.b.CF;
            if (obj == bVar) {
                return bVar;
            }
        }
        p9 p9Var = (p9) obj;
        p pVar = d.B;
        if (q.H(p9Var, p7.CH)) {
            return c1.CH;
        }
        if (q.H(p9Var, p8.CH)) {
            return new bx(R.string._0_resource_name_obfuscated_res_0x7f1421c9, null);
        }
        if (q.H(p9Var, p5.CH)) {
            return bz.CH;
        }
        if (q.H(p9Var, p6.CH)) {
            return c0.CH;
        }
        o80.k.X();
        return null;
    }
}
