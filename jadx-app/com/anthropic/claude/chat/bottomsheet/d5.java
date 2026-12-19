package com.anthropic.claude.chat.bottomsheet;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class d5 extends j6.v implements m3.j {
    public k61.d6 K3;
    public final /* synthetic */ d6 K4;

    public d5(d6 d6Var) {
        this.K4 = d6Var;
    }

    @Override // j6.v
    public final void FB() {
        k61.d7 d7VarB = k61.d8.B(this);
        Set setB1 = p52.v.B1(k61.c4.CF);
        final d6 d6Var = this.K4;
        this.K3 = d7VarB.B(setB1, new p69.g() { // from class: com.anthropic.claude.chat.bottomsheet.d4
            @Override // p69.g
            public final Object invoke(Object obj) {
                d6Var.CF.B = Boolean.TRUE;
                return p51.b2.B;
            }
        });
    }

    @Override // j6.v
    public final void FC() {
        k61.d6 d6Var = this.K3;
        if (d6Var != null) {
            d6Var.stop();
        }
    }
}
