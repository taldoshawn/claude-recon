package com.anthropic.claude.db;

import b76.b2;
import com.anthropic.claude.db.ClaudeDatabase_Impl;
import f81.m;
import g80.bj;
import g80.d;
import g80.g;
import g80.l;
import g80.n;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p51.j;
import p51.p;
import p52.b9;
import p69.b;
import p70.b8;
import p70.h;

/* JADX INFO: loaded from: classes.dex */
public final class ClaudeDatabase_Impl extends ClaudeDatabase {
    public final p N;
    public final p P;
    public final p Q;
    public final p R;
    public final p S;
    public final p T;

    public ClaudeDatabase_Impl() {
        final byte b = 0;
        this.N = j.D(new b(this) { // from class: g80.b0
            public final /* synthetic */ ClaudeDatabase_Impl CG;

            {
                this.CG = this;
            }

            @Override // p69.b
            public final Object invoke() {
                byte b44 = b;
                ClaudeDatabase_Impl claudeDatabase_Impl = this.CG;
                switch (b44) {
                    case 0:
                        return new g(claudeDatabase_Impl);
                    case 1:
                        return new n(claudeDatabase_Impl);
                    case 2:
                        return new l(claudeDatabase_Impl);
                    case 3:
                        return new d(claudeDatabase_Impl);
                    case 4:
                        return new j(claudeDatabase_Impl);
                    default:
                        return new bj(claudeDatabase_Impl);
                }
            }
        });
        final byte b44 = 1;
        this.P = j.D(new b(this) { // from class: g80.b0
            public final /* synthetic */ ClaudeDatabase_Impl CG;

            {
                this.CG = this;
            }

            @Override // p69.b
            public final Object invoke() {
                byte b410 = b44;
                ClaudeDatabase_Impl claudeDatabase_Impl = this.CG;
                switch (b410) {
                    case 0:
                        return new g(claudeDatabase_Impl);
                    case 1:
                        return new n(claudeDatabase_Impl);
                    case 2:
                        return new l(claudeDatabase_Impl);
                    case 3:
                        return new d(claudeDatabase_Impl);
                    case 4:
                        return new j(claudeDatabase_Impl);
                    default:
                        return new bj(claudeDatabase_Impl);
                }
            }
        });
        final byte b56 = 2;
        this.Q = j.D(new b(this) { // from class: g80.b0
            public final /* synthetic */ ClaudeDatabase_Impl CG;

            {
                this.CG = this;
            }

            @Override // p69.b
            public final Object invoke() {
                byte b410 = b56;
                ClaudeDatabase_Impl claudeDatabase_Impl = this.CG;
                switch (b410) {
                    case 0:
                        return new g(claudeDatabase_Impl);
                    case 1:
                        return new n(claudeDatabase_Impl);
                    case 2:
                        return new l(claudeDatabase_Impl);
                    case 3:
                        return new d(claudeDatabase_Impl);
                    case 4:
                        return new j(claudeDatabase_Impl);
                    default:
                        return new bj(claudeDatabase_Impl);
                }
            }
        });
        final byte b78 = 3;
        this.R = j.D(new b(this) { // from class: g80.b0
            public final /* synthetic */ ClaudeDatabase_Impl CG;

            {
                this.CG = this;
            }

            @Override // p69.b
            public final Object invoke() {
                byte b410 = b78;
                ClaudeDatabase_Impl claudeDatabase_Impl = this.CG;
                switch (b410) {
                    case 0:
                        return new g(claudeDatabase_Impl);
                    case 1:
                        return new n(claudeDatabase_Impl);
                    case 2:
                        return new l(claudeDatabase_Impl);
                    case 3:
                        return new d(claudeDatabase_Impl);
                    case 4:
                        return new j(claudeDatabase_Impl);
                    default:
                        return new bj(claudeDatabase_Impl);
                }
            }
        });
        final byte b88 = 4;
        this.S = j.D(new b(this) { // from class: g80.b0
            public final /* synthetic */ ClaudeDatabase_Impl CG;

            {
                this.CG = this;
            }

            @Override // p69.b
            public final Object invoke() {
                byte b410 = b88;
                ClaudeDatabase_Impl claudeDatabase_Impl = this.CG;
                switch (b410) {
                    case 0:
                        return new g(claudeDatabase_Impl);
                    case 1:
                        return new n(claudeDatabase_Impl);
                    case 2:
                        return new l(claudeDatabase_Impl);
                    case 3:
                        return new d(claudeDatabase_Impl);
                    case 4:
                        return new j(claudeDatabase_Impl);
                    default:
                        return new bj(claudeDatabase_Impl);
                }
            }
        });
        final byte b100 = 5;
        this.T = j.D(new b(this) { // from class: g80.b0
            public final /* synthetic */ ClaudeDatabase_Impl CG;

            {
                this.CG = this;
            }

            @Override // p69.b
            public final Object invoke() {
                byte b410 = b100;
                ClaudeDatabase_Impl claudeDatabase_Impl = this.CG;
                switch (b410) {
                    case 0:
                        return new g(claudeDatabase_Impl);
                    case 1:
                        return new n(claudeDatabase_Impl);
                    case 2:
                        return new l(claudeDatabase_Impl);
                    case 3:
                        return new d(claudeDatabase_Impl);
                    case 4:
                        return new j(claudeDatabase_Impl);
                    default:
                        return new bj(claudeDatabase_Impl);
                }
            }
        });
    }

    @Override // b76.bf
    public final List C() {
        return new ArrayList();
    }

    @Override // b76.bf
    public final b2 D() {
        return new b2(this, new LinkedHashMap(), new LinkedHashMap(), "cachedMessages", "cachedConversations", "chatIdListEntries", "cachedCoworkSessions", "cachedArtifacts", "cachedProjects", "projectIdListEntries");
    }

    @Override // b76.bf
    public final m F() {
        return new m(this);
    }

    @Override // b76.bf
    public final Set H() {
        return new LinkedHashSet();
    }

    @Override // b76.bf
    public final Map J() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        h hVarB = b8.B(g.class);
        b9 b9Var = b9.CF;
        linkedHashMap.put(hVarB, b9Var);
        linkedHashMap.put(b8.B(n.class), b9Var);
        linkedHashMap.put(b8.B(l.class), b9Var);
        linkedHashMap.put(b8.B(d.class), b9Var);
        linkedHashMap.put(b8.B(g80.j.class), b9Var);
        linkedHashMap.put(b8.B(bj.class), b9Var);
        return linkedHashMap;
    }

    @Override // b76.bf
    public final Map K() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        h hVarB = b8.B(g.class);
        b9 b9Var = b9.CF;
        linkedHashMap.put(hVarB, b9Var);
        linkedHashMap.put(b8.B(n.class), b9Var);
        linkedHashMap.put(b8.B(l.class), b9Var);
        linkedHashMap.put(b8.B(d.class), b9Var);
        linkedHashMap.put(b8.B(g80.j.class), b9Var);
        linkedHashMap.put(b8.B(bj.class), b9Var);
        return linkedHashMap;
    }

    @Override // com.anthropic.claude.db.ClaudeDatabase
    public final d M() {
        return (d) this.R.getValue();
    }

    @Override // com.anthropic.claude.db.ClaudeDatabase
    public final g N() {
        return (g) this.N.getValue();
    }

    @Override // com.anthropic.claude.db.ClaudeDatabase
    public final g80.j P() {
        return (g80.j) this.S.getValue();
    }

    @Override // com.anthropic.claude.db.ClaudeDatabase
    public final l Q() {
        return (l) this.Q.getValue();
    }

    @Override // com.anthropic.claude.db.ClaudeDatabase
    public final n R() {
        return (n) this.P.getValue();
    }

    @Override // com.anthropic.claude.db.ClaudeDatabase
    public final bj S() {
        return (bj) this.T.getValue();
    }
}
