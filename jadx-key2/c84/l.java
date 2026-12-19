package c84;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class l {
    public static final x Z = null;
    public static final String a = "com.anthropic.claude.api.chat.ChatConversationWithNestedMessage\nuuid\ncreated_at\nupdated_at\nname\nmodel\nsettings\nis_starred\nproject_uuid\nchat_messages\nis_temporary\ncurrent_leaf_message_uuid\nworkspace_upgraded\nmisty_jelly\nmoved_to_project\noffers_allowed\nguided_steps\nguided_steps_wait_seconds\nattachments_unavailable\nunavailable_actions\nc:VÊÉ:Ä:Ä:TnVÚ?Û:MzZnVÏ?Ðn?[mCn?ZnVÈ?ÇzZn?Zn?Mn?Zn?Mn?IzZl[#0";
    public final String B;
    public final p80.n C;
    public final p80.n D;
    public final String F;
    public final k H;
    public final List L;
    public String G = null;
    public final boolean J = false;
    public final String K = null;
    public final Boolean M = null;
    public final String N = null;
    public final boolean P = false;
    public final Boolean Q = null;
    public final d7 R = null;
    public final Boolean S = null;
    public final fj T = null;
    public final Integer V = null;
    public final boolean W = false;
    public final List X = p52.b9.CF;

    public l(String str, p80.n nVar, p80.n nVar2, String str2, k kVar, ArrayList arrayList) {
        this.B = str;
        this.C = nVar;
        this.D = nVar2;
        this.F = str2;
        this.H = kVar;
        this.L = arrayList;
    }

    public static Object a(int i, Object obj) {
        return bm.G;
    }

    public final boolean B() {
        return this.W;
    }

    public final List C() {
        return this.L;
    }

    public final p80.n D() {
        return this.C;
    }

    public final String F() {
        return this.N;
    }

    public final fj G() {
        return this.T;
    }

    public final Boolean H() {
        return this.Q;
    }

    public final String J() {
        return this.G;
    }

    public final d7 K() {
        return this.R;
    }

    public final String L() {
        return this.F;
    }

    public final Boolean M() {
        return this.S;
    }

    public final String N() {
        return this.K;
    }

    public final k P() {
        return this.H;
    }

    public final List Q() {
        return this.X;
    }

    public final p80.n R() {
        return this.D;
    }

    public final String S() {
        return this.B;
    }

    public final boolean T() {
        return this.P;
    }

    public final boolean V() {
        return this.J;
    }

    public final Boolean W() {
        return this.M;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0041  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (!p70.q.H(this.B, lVar.B) || !p70.q.H(this.C, lVar.C) || !p70.q.H(this.D, lVar.D) || !p70.q.H(this.F, lVar.F)) {
            return false;
        }
        String str = this.G;
        String str2 = lVar.G;
        if (str == null) {
            zEquals = true;
            if (str2 != null) {
                zEquals = false;
            }
        } else if (str2 != null) {
            zEquals = str.equals(str2);
        } else {
            zEquals = false;
        }
        if (!zEquals || !p70.q.H(this.H, lVar.H) || this.J != lVar.J) {
            return false;
        }
        String str3 = this.K;
        String str4 = lVar.K;
        if (str3 == null) {
            zEquals2 = true;
            if (str4 != null) {
                zEquals2 = false;
            }
        } else if (str4 != null) {
            zEquals2 = str3.equals(str4);
        } else {
            zEquals2 = false;
        }
        if (!zEquals2 || !p70.q.H(this.L, lVar.L) || !p70.q.H(this.M, lVar.M)) {
            return false;
        }
        String str5 = this.N;
        String str6 = lVar.N;
        if (str5 == null) {
            zEquals3 = true;
            if (str6 != null) {
                zEquals3 = false;
            }
        } else if (str6 != null) {
            zEquals3 = str5.equals(str6);
        } else {
            zEquals3 = false;
        }
        return zEquals3 && this.P == lVar.P && p70.q.H(this.Q, lVar.Q) && p70.q.H(this.R, lVar.R) && p70.q.H(this.S, lVar.S) && p70.q.H(this.T, lVar.T) && p70.q.H(this.V, lVar.V) && this.W == lVar.W && p70.q.H(this.X, lVar.X);
    }

    public final int hashCode() {
        int iF = e8.l.F(((((this.B.hashCode() * 31) + this.C.hashCode()) * 31) + this.D.hashCode()) * 31, 31, this.F);
        String str = this.G;
        int iJ = d2.fn.J((((iF + (str != null ? str.hashCode() : 0)) * 31) + this.H.hashCode()) * 31, 31, this.J);
        String str2 = this.K;
        int iHashCode = (iJ + (str2 != null ? str2.hashCode() : 0)) * 31;
        List list = this.L;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        Boolean bool = this.M;
        int iHashCode3 = (iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31;
        String str3 = this.N;
        int iJ2 = d2.fn.J((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.P);
        Boolean bool2 = this.Q;
        int iHashCode4 = (iJ2 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        d7 d7Var = this.R;
        int iHashCode5 = (iHashCode4 + (d7Var != null ? d7Var.hashCode() : 0)) * 31;
        Boolean bool3 = this.S;
        int iHashCode6 = (iHashCode5 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
        fj fjVar = this.T;
        int iHashCode7 = (iHashCode6 + (fjVar != null ? fjVar.hashCode() : 0)) * 31;
        Integer num = this.V;
        return d2.fn.J((iHashCode7 + (num != null ? num.hashCode() : 0)) * 31, 31, this.W) + this.X.hashCode();
    }
}
