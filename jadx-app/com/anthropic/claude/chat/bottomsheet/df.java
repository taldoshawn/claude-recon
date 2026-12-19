package com.anthropic.claude.chat.bottomsheet;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class df implements e25.j, p70.k {
    public final /* synthetic */ e25.m CF;

    public df(e25.m mVar) {
        this.CF = mVar;
    }

    @Override // p70.k
    public final p51.d F() {
        return new p70.n(3, this.CF, null, "", "efb4592f266e", 0);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof e25.j) && (obj instanceof p70.k)) {
            return p70.q.H(F(), ((p70.k) obj).F());
        }
        return false;
    }

    public final int hashCode() {
        return F().hashCode();
    }
}
