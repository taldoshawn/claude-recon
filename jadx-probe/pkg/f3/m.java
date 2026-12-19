package f3;

import d3.bj;
import java.util.List;
import l09.f9;
import m90.jk;

/* JADX INFO: loaded from: classes.dex */
public final class m implements d {
    public final float CF;
    public final Object CG;
    public final Object CH;

    public m(float f, k6.m mVar) {
        this.CF = f;
        this.CG = mVar;
        this.CH = new bj(f);
    }

    @Override // f3.d
    public float F(long j, o6.d dVar) {
        return jk.C4(((d) this.CG).F(j, dVar), ((d) this.CH).F(j, dVar), this.CF);
    }

    public m(d dVar, d dVar2, float f) {
        this.CG = dVar;
        this.CH = dVar2;
        this.CF = f;
    }

    public m(List list, float f, f9 f9Var) {
        this.CG = list;
        this.CF = f;
        this.CH = f9Var;
    }
}
