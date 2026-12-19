package com.anthropic.claude.widget.codesessions;

import java.util.List;
import k89.b7;
import k89.b8;
import k92.b6;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends g51.c {
    public static final b F = null;
    public static final String a = "com.anthropic.claude.widget.codesessions.CodeSessionsWidgetSnapshot\nidentity\nconfirmedAt\nrows\nc:M:Ä:[m3";
    public final b6 B;
    public final p80.n C;
    public final List D;

    /* JADX INFO: loaded from: classes6.dex */
    public static final class b extends g51.c {
        public static final String a = "com.anthropic.claude.widget.codesessions.CodeSessionsWidgetSnapshot.Row\nsessionId\ntitle\nrepository\nbranch\nstatus\nupdatedAt\nplace\nc:VÒÓ:?T:?T:?T:M:Ä:M";
        public final String B;
        public final String C;
        public final String D;
        public final String F;
        public final b8 G;
        public final p80.n H;
        public final b7 J;

        public b(String str, String str2, String str3, String str4, b8 b8Var, p80.n nVar, b7 b7Var) {
            this.B = str;
            this.C = str2;
            this.D = str3;
            this.F = str4;
            this.G = b8Var;
            this.H = nVar;
            this.J = b7Var;
        }

        public static b B38(b bVar, int i) {
            String str = bVar.B;
            String str2 = bVar.C;
            String str3 = (i & 4) != 0 ? bVar.D : null;
            String str4 = (i & 8) != 0 ? bVar.F : null;
            b8 b8Var = (i & 16) != 0 ? bVar.G : b8.CH;
            p80.n nVar = bVar.H;
            b7 b7Var = bVar.J;
            bVar.getClass();
            return new b(str, str2, str3, str4, b8Var, nVar, b7Var);
        }

        public final String B39() {
            return this.B;
        }
    }

    public q(b6 b6Var, p80.n nVar, List list) {
        this.B = b6Var;
        this.C = nVar;
        this.D = list;
    }
}
