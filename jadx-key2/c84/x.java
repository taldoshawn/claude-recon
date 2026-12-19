package c84;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends g51.c {
    public static final g6 B0 = null;
    public static final cq B1 = null;
    public static final c89.cv B2 = null;
    public static final c89.b6 Z = null;
    public static final String a = "com.anthropic.claude.api.chat.ChatMessage\nuuid\nparent_message_uuid\nindex\ncreated_at\nupdated_at\ntext\ncontent\nsender\nattachments\nfiles\ninput_mode\nchat_feedback\nstop_reason\nstop_details\ncards\nquotes\nstep_prompt\nimage_count\nfile_count\nc:VÈÇnVÈ?Ç:I:Än?Ä:Tn?[mC:M:[mDn?[mEn?#0n?Mn?Tn?#1nVmF?#2n?#3n?ZzIzI";
    public final String B;
    public final String C;
    public final int D;
    public final p80.n F;
    public final p80.n G;
    public final String H;
    public final List J;
    public final d0 K;
    public final List L;
    public final List M;
    public final cd N;
    public final p P;
    public final String Q;
    public final f3 R;
    public final List S;
    public final List T;
    public final Boolean V;
    public final int W;
    public final int X;

    public x(String str, String str2, int i, p80.n nVar, p80.n nVar2, String str3, ArrayList arrayList, d0 d0Var, List list, List list2, cd cdVar, p pVar, String str4, f3 f3Var, List list3, List list4, Boolean bool, int i24, int i39) {
        this.B = str;
        this.C = str2;
        this.D = i;
        this.F = nVar;
        this.G = nVar2;
        this.H = str3;
        this.J = arrayList;
        this.K = d0Var;
        this.L = list;
        this.M = list2;
        this.N = cdVar;
        this.P = pVar;
        this.Q = str4;
        this.R = f3Var;
        this.S = list3;
        this.T = list4;
        this.V = bool;
        this.W = i24;
        this.X = i39;
    }

    public static x B38(x xVar, ArrayList arrayList) {
        return new x(xVar.B, xVar.C, xVar.D, xVar.F, xVar.G, xVar.H, arrayList, xVar.K, xVar.L, xVar.M, xVar.N, xVar.P, xVar.Q, xVar.R, xVar.S, xVar.T, xVar.V, xVar.W, xVar.X);
    }

    public static Object a(int i, Object obj) {
        if (i == 0) {
            return cf.G;
        }
        if (i != 1) {
            return i != 2 ? f9.F : c89.d1.F;
        }
        return fb.F;
    }

    public final List B39() {
        return this.S;
    }

    public final p B40() {
        return this.P;
    }

    public final List B41() {
        return this.J;
    }

    public final List B42() {
        return this.M;
    }

    public final int B43() {
        return this.D;
    }

    public final cd B44() {
        return this.N;
    }

    public final String B45() {
        return this.Q;
    }

    public final String B46() {
        return this.B;
    }

    public final p80.n FH() {
        return this.G;
    }

    public final p80.n RV() {
        return this.F;
    }
}
