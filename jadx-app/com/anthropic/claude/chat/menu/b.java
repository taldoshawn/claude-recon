package com.anthropic.claude.chat.menu;

import e50.t;
import e50.v;
import g51.f;
import p51.b2;
import p69.j;
import p70.q;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends f implements j {
    public final /* synthetic */ v CH;
    public final /* synthetic */ l08.j CJ;
    public final /* synthetic */ p69.b CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(v vVar, l08.j jVar, p69.b bVar) {
        super(2, null);
        this.CH = vVar;
        this.CJ = jVar;
        this.CK = bVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        p51.j.F(obj);
        b2 b2Var = b2.B;
        v vVar = this.CH;
        if (vVar != null) {
            int iOrdinal = vVar.ordinal();
            if (iOrdinal != 0) {
                obj2 = iOrdinal != 1 ? ChatItemMenuDialogDestination.ChangeProject.INSTANCE : ChatItemMenuDialogDestination.Delete.INSTANCE;
            } else {
                obj2 = ChatItemMenuDialogDestination.Rename.INSTANCE;
            }
            l08.j jVar = this.CJ;
            if (q.H(((l51.b) jVar.CG.getValue()).B.B, ChatItemMenuDialogDestination.Dismissed.INSTANCE)) {
                jVar.H(new t((byte) 0), new d51.q(obj2, (byte) 16));
            }
            if (vVar == v.CH) {
                this.CK.invoke();
            }
        }
        return b2Var;
    }
}
