package j10;

import com.anthropic.claude.sessions.api.EventsPageTooLarge;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends q41.b0 {
    public long CG;
    public long CH;

    @Override // q41.b0, q41.bq
    public final long CC(q41.l lVar, long j) throws EventsPageTooLarge {
        long jCC = this.CF.CC(lVar, j);
        if (jCC > 0) {
            this.CG -= jCC;
        }
        if (this.CG >= 0) {
            return jCC;
        }
        throw new EventsPageTooLarge();
    }
}
