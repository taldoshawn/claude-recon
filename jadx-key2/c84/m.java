package c84;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public static final String a = "com.anthropic.claude.api.chat.ChatConversationWithProjectReference\nuuid\ncreated_at\nupdated_at\nname\nmodel\nsettings\nis_starred\nproject_uuid\nproject\nis_temporary\ncurrent_leaf_message_uuid\nneeds_input\nneeds_input_kind\nlive_status\nunread\nproxied_session\nis_scheduled_task_row\nscheduled_task_id\nunavailable_actions\nread_action\nc:VÊÉ:Ä:Ä:TnVÚ?Ûc0MzZnVÏ?Ðn?MzZnVÈ?Çn?Zn?#1n?#2n?Zn?Mn?ZnVî?ïn?[#3n?#4";
    public final String B;
    public final p80.n C;
    public final p80.n D;
    public final String F;
    public String G;
    public final k H;
    public final boolean J;
    public final String K;
    public final db L;
    public final boolean M;
    public final String N;
    public final Boolean P;
    public final b0 Q;
    public final v R;
    public final Boolean S;
    public final dc T;
    public final Boolean V;
    public final String W;
    public final List X;
    public final bb Z;

    public m(String str, p80.n nVar, p80.n nVar2, String str2, String str3, k kVar, boolean z, String str4, db dbVar, boolean z8, String str5, Boolean bool, b0 b0Var, v vVar, Boolean bool2, dc dcVar, Boolean bool3, String str6, List list, bb bbVar) {
        this.B = str;
        this.C = nVar;
        this.D = nVar2;
        this.F = str2;
        this.G = str3;
        this.H = kVar;
        this.J = z;
        this.K = str4;
        this.L = dbVar;
        this.M = z8;
        this.N = str5;
        this.P = bool;
        this.Q = b0Var;
        this.R = vVar;
        this.S = bool2;
        this.T = dcVar;
        this.V = bool3;
        this.W = str6;
        this.X = list;
        this.Z = bbVar;
    }

    public static m B(m mVar, p80.n nVar, p80.n nVar2, String str, String str2, k kVar, boolean z, String str3, db dbVar, String str4, Boolean bool, b0 b0Var, v vVar, Boolean bool2, Boolean bool3, String str5, List list, bb bbVar, int i) {
        String str6 = mVar.B;
        if ((i & 2) != 0) {
            nVar = mVar.C;
        }
        if ((i & 4) != 0) {
            nVar2 = mVar.D;
        }
        if ((i & 8) != 0) {
            str = mVar.F;
        }
        if ((i & 16) != 0) {
            str2 = mVar.G;
        }
        if ((i & 32) != 0) {
            kVar = mVar.H;
        }
        if ((i & 64) != 0) {
            z = mVar.J;
        }
        if ((i & 128) != 0) {
            str3 = mVar.K;
        }
        if ((i & 256) != 0) {
            dbVar = mVar.L;
        }
        boolean z8 = mVar.M;
        if ((i & 1024) != 0) {
            str4 = mVar.N;
        }
        if ((i & 2048) != 0) {
            bool = mVar.P;
        }
        if ((i & 4096) != 0) {
            b0Var = mVar.Q;
        }
        if ((i & 8192) != 0) {
            vVar = mVar.R;
        }
        if ((i & 16384) != 0) {
            bool2 = mVar.S;
        }
        dc dcVar = mVar.T;
        if ((65536 & i) != 0) {
            bool3 = mVar.V;
        }
        if ((131072 & i) != 0) {
            str5 = mVar.W;
        }
        if ((262144 & i) != 0) {
            list = mVar.X;
        }
        if ((524288 & i) != 0) {
            bbVar = mVar.Z;
        }
        mVar.getClass();
        return new m(str6, nVar, nVar2, str, str2, kVar, z, str3, dbVar, z8, str4, bool, b0Var, vVar, bool2, dcVar, bool3, str5, list, bbVar);
    }

    public static Object a(int i, Object obj) {
        if (i == 0) {
            return new k(255, null, null, null, null);
        }
        if (i == 1) {
            return b1.G;
        }
        if (i != 2) {
            return i != 3 ? bc_.G : bw.G;
        }
        return w.G;
    }

    @NeverInline
    public final boolean C() {
        return p70.q.H(this.V, Boolean.TRUE);
    }

    public final boolean D(bv bvVar) {
        List list = this.X;
        if (list != null) {
            return !list.contains(bvVar);
        }
        return !C();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0041  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:81:0x00db  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        boolean zC;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (!p70.q.H(this.B, mVar.B) || !p70.q.H(this.C, mVar.C) || !p70.q.H(this.D, mVar.D) || !p70.q.H(this.F, mVar.F)) {
            return false;
        }
        String str = this.G;
        String str2 = mVar.G;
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
        if (!zEquals || !p70.q.H(this.H, mVar.H) || this.J != mVar.J) {
            return false;
        }
        String str3 = this.K;
        String str4 = mVar.K;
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
        if (!zEquals2 || !p70.q.H(this.L, mVar.L) || this.M != mVar.M) {
            return false;
        }
        String str5 = this.N;
        String str6 = mVar.N;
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
        if (!zEquals3 || !p70.q.H(this.P, mVar.P) || this.Q != mVar.Q || this.R != mVar.R || !p70.q.H(this.S, mVar.S) || !p70.q.H(this.T, mVar.T) || !p70.q.H(this.V, mVar.V)) {
            return false;
        }
        String str7 = this.W;
        String str8 = mVar.W;
        if (str7 == null) {
            zC = true;
            if (str8 != null) {
                zC = false;
            }
        } else if (str8 != null) {
            zC = k32.fq.C(str7, str8);
        } else {
            zC = false;
        }
        return zC && p70.q.H(this.X, mVar.X) && this.Z == mVar.Z;
    }

    public final int hashCode() {
        int iF = e8.l.F(((((this.B.hashCode() * 31) + this.C.hashCode()) * 31) + this.D.hashCode()) * 31, 31, this.F);
        String str = this.G;
        int iJ = d2.fn.J((((iF + (str != null ? str.hashCode() : 0)) * 31) + this.H.hashCode()) * 31, 31, this.J);
        String str2 = this.K;
        int iHashCode = (iJ + (str2 != null ? str2.hashCode() : 0)) * 31;
        db dbVar = this.L;
        int iJ2 = d2.fn.J((iHashCode + (dbVar != null ? dbVar.hashCode() : 0)) * 31, 31, this.M);
        String str3 = this.N;
        int iHashCode2 = (iJ2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Boolean bool = this.P;
        int iHashCode3 = (iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31;
        b0 b0Var = this.Q;
        int iHashCode4 = (iHashCode3 + (b0Var != null ? b0Var.hashCode() : 0)) * 31;
        v vVar = this.R;
        int iHashCode5 = (iHashCode4 + (vVar != null ? vVar.hashCode() : 0)) * 31;
        Boolean bool2 = this.S;
        int iHashCode6 = (iHashCode5 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        dc dcVar = this.T;
        int iHashCode7 = (iHashCode6 + (dcVar != null ? dcVar.hashCode() : 0)) * 31;
        Boolean bool3 = this.V;
        int iHashCode8 = (iHashCode7 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
        String str4 = this.W;
        int iD = (iHashCode8 + (str4 != null ? k32.fq.D(str4) : 0)) * 31;
        List list = this.X;
        int iHashCode9 = (iD + (list != null ? list.hashCode() : 0)) * 31;
        bb bbVar = this.Z;
        return iHashCode9 + (bbVar != null ? bbVar.hashCode() : 0);
    }

    public /* synthetic */ m(String str, p80.n nVar, p80.n nVar2, String str2, String str3, k kVar, boolean z, String str4, boolean z8, String str5, int i) {
        this(str, nVar, nVar2, str2, str3, kVar, z, str4, null, z8, (i & 1024) != 0 ? null : str5, null, null, null, null, null, null, null, null, null);
    }
}
