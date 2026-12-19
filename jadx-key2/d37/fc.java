package d37;

import com.anthropic.claude.chat.navigation.Chat;
import d54.ss;
import d98.b50;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fc implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ e59.h CG;

    public /* synthetic */ fc(e59.h hVar, byte b) {
        this.CF = b;
        this.CG = hVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        boolean z = false;
        e59.h hVar = this.CG;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    hVar.B7 = true;
                }
                return p51.b2.B;
            case 1:
                return Boolean.valueOf(hVar.BH(((b50) obj).C()));
            case 2:
                b50 b50Var = (b50) obj;
                if (ss.B4(b50Var.C(), (Set) hVar.BD.get()) || (b50Var.W && !b50Var.CJ && b50Var.G() && hVar.Q() && !hVar.BC(b50Var.C()) && !hVar.BF(b50Var.C()))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                b50 b50Var2 = ((Chat) obj).B;
                if (b50Var2.CH != null && ss.B4(b50Var2.C(), (Set) hVar.V.get())) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
