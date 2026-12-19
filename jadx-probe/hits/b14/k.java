package b14;

import androidx.media3.exoplayer.ExoPlaybackException;
import com.anthropic.claude.conversation.rust.NativeChatCore;
import d98.n9;
import f33.cb2;
import f92.g5;
import f92.gf;
import f92.gh;
import f92.h7;
import j10.ft;
import j10.g3;
import j83.tg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements bt {
    public boolean CF;
    public boolean CG;
    public Object CH;
    public Object CJ;
    public Object CK;
    public Object CL;

    public k(String str, boolean z, boolean z8, g3 g3Var, ft ftVar, j10.d dVar) {
        this.CH = str;
        this.CF = z;
        this.CG = z8;
        this.CJ = g3Var;
        this.CK = ftVar;
        this.CL = dVar;
    }

    @Override // b14.bt
    public boolean B() {
        if (this.CF) {
            return false;
        }
        bt btVar = (bt) this.CL;
        btVar.getClass();
        return btVar.B();
    }

    public Object C(String str, f92.l lVar, p69.g gVar, cb2 cb2Var) {
        byte[] bArr;
        f92.l lVar2;
        f92.cj cjVar = (f92.cj) this.CH;
        NativeChatCore nativeChatCore = cjVar.B;
        Object objC = cb2Var.CH;
        try {
            if (cb2Var.CJ) {
                gVar = (p69.g) cb2Var.CK;
                str = (String) cb2Var.CG;
                p51.j.F(objC);
            } else {
                p51.j.F(objC);
                g5 g5Var = new g5(3, e8.l.W("/anthropic.bard.api.v1alpha.ConversationService/", str), p52.b9.CF, (byte[]) lVar.D.invoke(new f92.bl(nativeChatCore.call(2L, lVar.B, lVar.C))));
                f62.b6 b6Var = cjVar.C;
                cb2Var.CG = str;
                cb2Var.CK = gVar;
                cb2Var.CJ = true;
                Set set = gh.B;
                objC = gh.C(b6Var, g5Var, new n9(cb2Var, (byte) 29));
                p59.b bVar = p59.b.CF;
                if (objC == bVar) {
                    return bVar;
                }
            }
            h7 h7Var = ((f92.bs) objC).B;
            if (h7Var.B != 2) {
                h7Var = null;
            }
            bArr = h7Var != null ? h7Var.C : null;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e14) {
            f60.b1.D("hub read failed", g04.b.BC("method", str != null ? new g59.m(str) : null), g04.b.BH("error", e14));
        }
        if (bArr == null || (lVar2 = (f92.l) gVar.invoke(bArr)) == null) {
            return null;
        }
        return lVar2.D.invoke(new f92.bl(nativeChatCore.call(2L, lVar2.B, lVar2.C)));
    }

    @Override // b14.bt
    public long D() {
        if (this.CF) {
            return ((cn) this.CH).D();
        }
        bt btVar = (bt) this.CL;
        btVar.getClass();
        return btVar.D();
    }

    public List F() {
        return (List) this.CK;
    }

    public List G() {
        return (List) this.CH;
    }

    public Map H() {
        return (Map) this.CL;
    }

    public Set J() {
        return (Set) this.CJ;
    }

    public boolean K() {
        return this.CF;
    }

    public boolean L() {
        return this.CG;
    }

    public void M(b bVar) throws ExoPlaybackException {
        bt btVar;
        bt btVarK = bVar.K();
        if (btVarK == null || btVarK == (btVar = (bt) this.CL)) {
            return;
        }
        if (btVar != null) {
            throw new ExoPlaybackException(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.CL = btVarK;
        this.CK = bVar;
        btVarK.R((b05.ch) ((cn) this.CH).CK);
    }

    public void N() {
        gf gfVar = (gf) this.CJ;
        f92.cj cjVar = (f92.cj) this.CH;
        if (cjVar.G.B && gfVar.Z() == null && !this.CF) {
            this.CF = true;
            gfVar.BD.setValue(Boolean.TRUE);
            p90.b9.BF(cjVar.P, null, 0, new f52.b0((Object) this, this.CK, (byte) 22), 3);
        }
    }

    public List P(long j) {
        Long l = (Long) this.CJ;
        if (l == null || l.longValue() != j || this.CF || this.CG) {
            return p52.b9.CF;
        }
        List list = (List) this.CH;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((tg) it.next()).B);
        }
        Set setDZ = p52.b2.DZ(p52.b2.DJ(p52.b2.BS(arrayList), 16));
        List list2 = (List) this.CH;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list2) {
            if (setDZ.contains(((tg) obj).B)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    @Override // b14.bt
    public void R(b05.ch chVar) {
        bt btVar = (bt) this.CL;
        if (btVar != null) {
            btVar.R(chVar);
            chVar = ((bt) this.CL).S();
        }
        ((cn) this.CH).R(chVar);
    }

    @Override // b14.bt
    public b05.ch S() {
        bt btVar = (bt) this.CL;
        return btVar != null ? btVar.S() : (b05.ch) ((cn) this.CH).CK;
    }

    public k(List list, Set set, boolean z, boolean z8, List list2, Map map) {
        this.CH = list;
        this.CJ = set;
        this.CF = z;
        this.CG = z8;
        this.CK = list2;
        this.CL = map;
    }
}
