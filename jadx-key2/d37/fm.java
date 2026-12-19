package d37;

import com.anthropic.claude.chat.navigation.Chat;
import com.anthropic.claude.project.navigation.ProjectDetails;
import com.anthropic.router.model.Destination;
import d98.b50;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class fm {
    public static final p51.p B = p51.j.D(new db((byte) 6));
    public static final long C;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.SECONDS;
        C = p80.l.W(1, mVar);
        p80.l.W(1, mVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object B(p93.k kVar, b7.b0 b0Var, kl klVar, km kmVar, c67.bq bqVar) {
        p51.j.F(bqVar.CG);
        if (!bqVar.CH) {
            p94.m mVarB = p93.br.B(p93.v.B0(p93.br.D(kVar, new fj(b0Var, klVar, null, (byte) 0))), new fk((Object) kmVar, (p58.f) null, (byte) (0 == true ? 1 : 0)));
            cm cmVar = new cm((byte) 1);
            bqVar.CH = true;
            Object objB7 = p93.v.B7(mVarB, cmVar, bqVar);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public static final ArrayList C(List list) {
        if (list.isEmpty()) {
            return null;
        }
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Destination) it.next()) instanceof ProjectDetails) {
                    return null;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Destination destination = (Destination) it2.next();
            Chat chat = destination instanceof Chat ? (Chat) destination : null;
            b50 b50Var = chat != null ? chat.B : null;
            if (b50Var != null) {
                arrayList.add(b50Var);
            }
        }
        return arrayList;
    }
}
