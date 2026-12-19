package p93;

import f34.dr;

/* JADX INFO: loaded from: classes.dex */
public final class bc_ extends p60.d {
    public /* synthetic */ Object CF;
    public final /* synthetic */ dr CG;
    public int CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc_(dr drVar, p58.f fVar) {
        super(fVar);
        this.CG = drVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CF = obj;
        this.CH |= Integer.MIN_VALUE;
        return this.CG.emit(null, this);
    }
}
