package com.anthropic.claude.chat.bottomsheet;

/* JADX INFO: loaded from: classes4.dex */
final class d6 extends m3.bt {
    public final m3.cf CF;

    public d6(m3.cf cfVar) {
        this.CF = cfVar;
    }

    @Override // m3.bt
    public final j6.v create() {
        return new d5(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d6) && p70.q.H(this.CF, ((d6) obj).CF);
    }

    public final int hashCode() {
        return this.CF.hashCode();
    }
}
