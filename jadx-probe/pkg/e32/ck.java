package e32;

import d98.b79;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ck implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ int CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    public /* synthetic */ ck(b79 b79Var, String str, int i, p69.b bVar) {
        this.CF = (byte) 1;
        this.CJ = b79Var;
        this.CK = str;
        this.CG = i;
        this.CH = bVar;
    }

    @Override // p69.b
    public final Object invoke() {
        k65.w wVarG;
        byte b = this.CF;
        Object obj = this.CH;
        Object obj2 = this.CK;
        int i = this.CG;
        Object obj3 = this.CJ;
        switch (b) {
            case 0:
                j6.w wVar = (j6.w) obj2;
                p69.b bVar = (p69.b) obj;
                boolean z = true;
                if (((h9.c6) obj3).getValue() == null && i <= 0 && (wVar == null || !((Boolean) bVar.invoke()).booleanValue())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                p69.b bVar2 = (p69.b) obj;
                if (((b79) obj3).B.B13((String) obj2, i)) {
                    bVar2.invoke();
                }
                return p51.b2.B;
            default:
                k59.fm fmVar = (k59.fm) obj2;
                List list = (List) obj;
                if (((l07.g) obj3) != null || i != 1 || (wVarG = fmVar.G(((k59.gs) list.get(1)).B())) == null) {
                    return null;
                }
                if (!wVarG.K || !wVarG.L()) {
                    wVarG = null;
                }
                if (wVarG != null) {
                    return new k59.fl(wVarG);
                }
                return null;
        }
    }

    public /* synthetic */ ck(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CJ = obj;
        this.CG = i;
        this.CK = obj2;
        this.CH = obj3;
    }
}
