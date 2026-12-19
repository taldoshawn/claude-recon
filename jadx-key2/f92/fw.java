package f92;

import com.anthropic.claude.conversation.rust.NativeChatCore;
import f44.mp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class fw implements f72.c0 {
    public final NativeChatCore B;
    public final p58.k C;

    public fw(NativeChatCore nativeChatCore, p58.k kVar) {
        this.B = nativeChatCore;
        this.C = kVar;
    }

    @Override // f72.c0
    public final f72.bw B(String str, int i) {
        Integer numValueOf = Integer.valueOf(i);
        fm fmVar = fm.CF;
        f75.q qVarB = fz.B("RecentsService/ListRecents");
        bm bmVar = new bm();
        bmVar.H(str);
        t.BL(bmVar, numValueOf, null);
        return new fh(this, qVarB, 3, bmVar.L(), fmVar);
    }

    @Override // f72.c0
    public final f72.bw C(String str, String str2, String str3) {
        f75.q qVarB = fz.B("ChatSharingService/FindFileArtifact");
        fk fkVar = fk.CF;
        bm bmVar = new bm();
        bmVar.H(str);
        bmVar.H(str2);
        bmVar.H(str3);
        return new fh(this, qVarB, 13, bmVar.L(), fkVar);
    }

    @Override // f72.c0
    public final f72.bw D(String str, String str2, d23.b2 b2Var, int i) {
        fv fvVar = fv.CF;
        f75.q qVarB = fz.B("RecentsService/ListRecents");
        bm bmVar = new bm();
        bmVar.H(str);
        t.BL(bmVar, 30, null);
        int i24 = b2Var != d23.b2.CG ? 0 : 1;
        int i39 = b2Var != d23.b2.CH ? 0 : 1;
        int i100 = i != 2 ? 0 : 1;
        bmVar.H(str2);
        bmVar.M(i24);
        bmVar.M(i39);
        bmVar.M(i100);
        return new fh(this, qVarB, 1, bmVar.L(), fvVar);
    }

    @Override // f72.c0
    public final f72.bw F(String str, String str2) {
        f75.q qVarB = fz.B("RecentsService/SetSidebarPinned");
        f91.db dbVar = new f91.db((byte) 19);
        bm bmVar = new bm();
        bmVar.H(str);
        bmVar.H(str2);
        return new fh(this, qVarB, 15, bmVar.L(), dbVar);
    }

    @Override // f72.c0
    public final f72.bw G(String str, String str2) {
        f75.q qVarB = fz.B("ChatSharingService/FindConversationOrganization");
        fj fjVar = fj.CF;
        bm bmVar = new bm();
        bmVar.H(str);
        bmVar.H(str2);
        return new fh(this, qVarB, 14, bmVar.L(), fjVar);
    }

    @Override // f72.c0
    public final f72.bw H(String str, String str2) {
        fq fqVar = fq.CF;
        f75.q qVarB = fz.B("RecentsService/ListRecents");
        bm bmVar = new bm();
        bmVar.H(str);
        t.BL(bmVar, 100, null);
        bmVar.H(str2);
        return new fh(this, qVarB, 6, bmVar.L(), fqVar);
    }

    @Override // f72.c0
    public final f72.bw J(String str, d23.j jVar) {
        fg fgVar = fg.CF;
        f75.q qVarB = fz.B("RecentsService/ListRecents");
        bm bmVar = new bm();
        bmVar.H(str);
        t.BL(bmVar, 10, null);
        String str2 = jVar.B;
        boolean z = jVar.C;
        boolean z8 = jVar.D;
        List list = jVar.F;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((k32.c2) it.next()).B);
        }
        List list2 = jVar.G;
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((k32.z) it2.next()).B);
        }
        ArrayList arrayListCZ = p52.b2.CZ(arrayList, arrayList2);
        bmVar.H(str2);
        bmVar.M(z ? 1 : 0);
        bmVar.M(z8 ? 1 : 0);
        bmVar.J(arrayListCZ);
        return new fh(this, qVarB, 7, bmVar.L(), fgVar);
    }

    @Override // f72.c0
    public final f72.bw K(String str, boolean z, boolean z8, String str2, String str3, Set set) {
        f75.q qVarB = fz.B("RecentsService/ListRecentGroups");
        fr frVar = fr.CF;
        bm bmVar = new bm();
        bmVar.H(str);
        List listDT = p52.b2.DT(set);
        bmVar.M(z ? 1 : 0);
        bmVar.M(z8 ? 1 : 0);
        bmVar.H(str2);
        bmVar.G(str3);
        bmVar.J(listDT);
        return new fh(this, qVarB, 8, bmVar.L(), frVar);
    }

    @Override // f72.c0
    public final f72.bw L(String str, String str2) {
        ft ftVar = ft.CF;
        f75.q qVarB = fz.B("RecentsService/ListRecents");
        bm bmVar = new bm();
        bmVar.H(str);
        t.BL(bmVar, 100, null);
        bmVar.H(str2);
        return new fh(this, qVarB, 5, bmVar.L(), ftVar);
    }

    @Override // f72.c0
    public final f72.bw M(String str, boolean z) {
        ff ffVar = ff.CF;
        f75.q qVarB = fz.B("RecentsService/ListRecents");
        bm bmVar = new bm();
        bmVar.H(str);
        t.BL(bmVar, 100, null);
        bmVar.M(z ? 1 : 0);
        return new fh(this, qVarB, 2, bmVar.L(), ffVar);
    }

    @Override // f72.c0
    public final f72.q N(String str) {
        return f72.r.G(str, new k95.dt(null, p52.v.S(k95.dk.CJ), null, null, false, false, null, null, null, null, 196603), 1, new f70.x(false));
    }

    @Override // f72.c0
    public final f72.bw P(String str, String str2, List list) {
        f75.q qVarB = fz.B("RecentsService/ListRecentGroups");
        fl flVar = fl.CF;
        bm bmVar = new bm();
        bmVar.H(str);
        if (str2 == null) {
            str2 = null;
        }
        bmVar.G(str2);
        bmVar.D(100L);
        bmVar.P(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            t.B(bmVar, (d21.bn) it.next());
        }
        return new fh(this, qVarB, 0, bmVar.L(), flVar);
    }

    @Override // f72.c0
    public final f72.bw Q(String str, String str2, boolean z) {
        f75.q qVarB = fz.B("RecentsService/SetCodeProjectPinned");
        f91.db dbVar = new f91.db((byte) 19);
        bm bmVar = new bm();
        bmVar.H(str);
        bmVar.H(str2);
        bmVar.M(z ? 1 : 0);
        return new fh(this, qVarB, 10, bmVar.L(), dbVar);
    }

    @Override // f72.c0
    public final f72.bw R(String str, Set set, boolean z) {
        f75.q qVarB = fz.B("ChatPinService/SetChatsPinned");
        dv dvVar = new dv((byte) 3);
        bm bmVar = new bm();
        bmVar.H(str);
        Set set2 = set;
        ArrayList arrayList = new ArrayList(p52.b3.B5(set2, 10));
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            arrayList.add(((k32.bp) it.next()).B);
        }
        bmVar.J(arrayList);
        bmVar.M(z ? 1 : 0);
        return new fh(this, qVarB, 9, bmVar.L(), dvVar);
    }

    @Override // f72.c0
    public final f72.bw S(String str, String str2, boolean z) {
        f75.q qVarB = fz.B("RecentsService/SetCodeThreadPinned");
        f91.db dbVar = new f91.db((byte) 19);
        bm bmVar = new bm();
        bmVar.H(str);
        bmVar.H(str2);
        bmVar.M(z ? 1 : 0);
        return new fh(this, qVarB, 11, bmVar.L(), dbVar);
    }

    @Override // f72.c0
    public final f72.bw T(f72.bx bxVar, String str, String str2, int i) {
        Integer num = (Integer) fz.B.get(bxVar);
        if (num == null) {
            Integer numValueOf = Integer.valueOf(i);
            mp mpVar = new mp(bxVar, (byte) 23);
            List list = f72.r.B;
            return new f72.q(new f72.n(new k95.br(str, numValueOf, null, str2, null, 116), (byte) 2), mpVar);
        }
        int iIntValue = num.intValue();
        Integer numValueOf2 = Integer.valueOf(i);
        fn fnVar = fn.CF;
        f75.q qVarB = fz.B("RecentsService/ListRecents");
        bm bmVar = new bm();
        bmVar.H(str);
        t.BL(bmVar, numValueOf2, str2);
        return new fh(this, qVarB, iIntValue, bmVar.L(), fnVar);
    }

    @Override // f72.c0
    public final f72.bw V(String str, String str2) {
        fp fpVar = fp.CF;
        f75.q qVarB = fz.B("RecentsService/ListRecents");
        bm bmVar = new bm();
        bmVar.H(str);
        t.BL(bmVar, null, str2);
        return new fh(this, qVarB, 4, bmVar.L(), fpVar);
    }

    @Override // f72.c0
    public final f72.bw W(String str, String str2) {
        f75.q qVarB = fz.B("RecentsService/ListPinnedCodeThreads");
        dv dvVar = new dv((byte) 2);
        bm bmVar = new bm();
        bmVar.H(str);
        bmVar.H(str2);
        return new fh(this, qVarB, 12, bmVar.L(), dvVar);
    }

    @Override // f72.c0
    public final f72.bw X(String str, String str2, List list, int i) {
        Integer numValueOf = Integer.valueOf(i);
        fs fsVar = fs.CF;
        f75.q qVarB = fz.B("RecentsService/ListRecents");
        bm bmVar = new bm();
        bmVar.H(str);
        t.BL(bmVar, numValueOf, null);
        bmVar.H(str2);
        bmVar.P(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            t.B(bmVar, (d21.bn) it.next());
        }
        return new fh(this, qVarB, 4, bmVar.L(), fsVar);
    }
}
