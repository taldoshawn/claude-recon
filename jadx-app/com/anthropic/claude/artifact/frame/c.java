package com.anthropic.claude.artifact.frame;

import d68.jj;
import d68.jk;
import g51.f;
import java.util.List;
import p51.j;
import p69.g;
import p90.b9;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends f implements g {
    public boolean CH;
    public final /* synthetic */ jk CJ;
    public final /* synthetic */ List CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(jk jkVar, List list) {
        super(1, null);
        this.CJ = jkVar;
        this.CK = list;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        j.F(obj);
        if (!this.CH) {
            long j = jk.H;
            jj jjVar = new jj(this.CJ, this.CK);
            this.CH = true;
            obj = b9.C2(j, jjVar, this);
            p59.b bVar = p59.b.CF;
            if (obj == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) obj;
        return gVar == null ? new d27.c(new OwnArtifactPages$TimedOut()) : gVar;
    }
}
