package e32;

import i97.xl;

/* JADX INFO: loaded from: classes5.dex */
public final class mx extends p60.d {
    public final /* synthetic */ byte CF;
    public Object CG;
    public int CH;
    public Object CJ;
    public byte CK;
    public Object CL;
    public Object CM;
    public Object CN;
    public Object CP;
    public Object JX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx(mz mzVar, c73.g gVar) {
        super(gVar);
        this.CF = (byte) 0;
        this.CN = mzVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                this.CJ = obj;
                return ((mz) this.CN).L(null, null, this);
            case 1:
                this.CJ = obj;
                return ((com.anthropic.claude.chat.input.files.b) this.JX).D(null, null, 0, null, this);
            case 2:
                this.CJ = obj;
                return ((f16.fq) this.JX).F(null, null, null, null, null, this);
            case 3:
                this.CJ = obj;
                return ((f94.bc_) this.JX).DG(null, null, null, null, this);
            case 4:
                this.CJ = obj;
                return ((h82.fc) this.JX).C(null, this);
            case 5:
                this.CJ = obj;
                return ((h83.v) this.JX).BX(null, null, this);
            case 6:
                this.CJ = obj;
                return ((com.anthropic.claude.madewidget.artifactsync.b) this.JX).S(this);
            case 7:
                this.CJ = obj;
                return ((h91.bh) this.JX).D(null, null, this);
            case 8:
                this.CJ = obj;
                return ((i88.ck) this.JX).C3(null, null, this);
            case 9:
                this.CJ = obj;
                return ((xl) this.JX).F(null, null, null, null, null, this);
            case 10:
                this.CJ = obj;
                return ((j49.g4) this.JX).W(null, null, 0, null, this);
            case 11:
                this.CP = obj;
                return ((l19.mt) this.JX).BQ(null, null, null, null, this);
            default:
                this.CJ = obj;
                return ((com.anthropic.voice.internal.dictation.offline.b) this.JX).B8(null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mx(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.JX = obj;
    }
}
