.class public final Lcom/anthropic/claude/mcpapps/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final V:Li03/g;

.field public static final W:Li03/t;

.field public static final X:Ljava/util/Set;


# instance fields
.field public final B:Li02/h2;

.field public final C:Lg37/j;

.field public final D:Ljava/lang/String;

.field public final F:Lq14/c;

.field public final G:Ld03/b8;

.field public final H:Lg12/j;

.field public final J:Lh42/n;

.field public final K:Li02/cl;

.field public L:Ljava/util/List;

.field public final M:Lq00/d;

.field public final N:Lq00/k;

.field public final P:Ljava/util/concurrent/atomic/AtomicReference;

.field public final Q:Ljava/util/concurrent/atomic/AtomicReference;

.field public final R:Ljava/lang/AutoCloseable;

.field public final S:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final T:Le81/j3;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Li03/g;

    invoke-direct {v0}, Li03/g;-><init>()V

    sput-object v0, Lcom/anthropic/claude/mcpapps/b;->V:Li03/g;

    new-instance v3, Li03/t;

    new-instance v0, Li03/v;

    new-instance v1, Li03/b0;

    const-string v2, "text/html;profile=mcp-app"

    invoke-static {v2}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-direct {v1, v2}, Li03/b0;-><init>(Ljava/util/List;)V

    invoke-direct {v0, v1}, Li03/v;-><init>(Li03/b0;)V

    invoke-direct {v3, v0}, Li03/t;-><init>(Li03/v;)V

    sput-object v3, Lcom/anthropic/claude/mcpapps/b;->W:Li03/t;

    const-string v0, "ShttpNoResponse"

    const-string v1, "JsonRpcNoResult"

    const-string v2, "BootstrapSessionRefused"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->D9([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/mcpapps/b;->X:Ljava/util/Set;

    return-void
.end method

.method public constructor <init>(Li02/h2;Lg37/j;Ljava/lang/String;Lq14/c;Ld03/b8;Lg12/j;Lh42/n;Li02/cl;Lh25/q;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/mcpapps/b;->B:Li02/h2;

    iput-object p2, p0, Lcom/anthropic/claude/mcpapps/b;->C:Lg37/j;

    iput-object p3, p0, Lcom/anthropic/claude/mcpapps/b;->D:Ljava/lang/String;

    iput-object p4, p0, Lcom/anthropic/claude/mcpapps/b;->F:Lq14/c;

    iput-object p5, p0, Lcom/anthropic/claude/mcpapps/b;->G:Ld03/b8;

    iput-object p6, p0, Lcom/anthropic/claude/mcpapps/b;->H:Lg12/j;

    iput-object p7, p0, Lcom/anthropic/claude/mcpapps/b;->J:Lh42/n;

    iput-object p8, p0, Lcom/anthropic/claude/mcpapps/b;->K:Li02/cl;

    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    iput-object v0, p0, Lcom/anthropic/claude/mcpapps/b;->L:Ljava/util/List;

    new-instance v0, Lq00/d;

    invoke-direct {v0}, Lq00/d;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/mcpapps/b;->M:Lq00/d;

    new-instance v0, Lq00/k;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Lq00/j;-><init>(I)V

    iput-object v0, p0, Lcom/anthropic/claude/mcpapps/b;->N:Lq00/k;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v1, Lp52/bb;->CF:Lp52/bb;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/anthropic/claude/mcpapps/b;->P:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/anthropic/claude/mcpapps/b;->Q:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v2, Lh25/q;

    const-string p2, ""

    const-string p3, "ac48e155c521"

    const/4 v3, 0x1

    const/4 p1, 0x0

    const/4 p4, 0x0

    const/16 p5, 0x14

    invoke-direct/range {v2 .. v9}, Lh25/q;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-virtual {p9, v2}, Lh25/q;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/AutoCloseable;

    iput-object v0, p0, Lcom/anthropic/claude/mcpapps/b;->R:Ljava/lang/AutoCloseable;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v0, p1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    iput-object v0, p0, Lcom/anthropic/claude/mcpapps/b;->S:Ljava/util/concurrent/atomic/AtomicInteger;

    new-instance v0, Le81/j3;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Le81/j3;-><init>(B)V

    iput-object v0, p0, Lcom/anthropic/claude/mcpapps/b;->T:Le81/j3;

    return-void
.end method


# virtual methods
.method public final B(Ljava/lang/String;Li02/bd;Lg51/l;)Ljava/lang/Object;
    .locals 7

    iget-object v0, p0, Lcom/anthropic/claude/mcpapps/b;->L:Ljava/util/List;

    invoke-static {v0}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Le48/b8;

    if-eqz v4, :cond_2

    new-instance v0, Lk32/cz;

    invoke-direct {v0, p1}, Lk32/cz;-><init>(Ljava/lang/String;)V

    new-instance v3, Lf16/bz5;

    move-object v5, p1

    move-object v6, p2

    const/16 p1, 0x19

    invoke-direct/range {v3 .. v8}, Lf16/bz5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    iget-object v1, p0, Lcom/anthropic/claude/mcpapps/b;->P:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p0, v1, v0, v3, p3}, Lcom/anthropic/claude/mcpapps/b;->N(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    sget-object v2, Lp59/b;->CF:Lp59/b;

    if-eq v0, v2, :cond_0

    move-object v0, v1

    :cond_0
    if-ne v0, v2, :cond_1

    return-object v0

    :cond_1
    return-object v1

    :cond_2
    const-string v0, "MCP app authenticator not wired"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    const/4 v0, 0x0

    return-object v0
.end method

.method public final C(Ljava/lang/String;)Li02/b3;
    .locals 4

    sget-object v2, Lc92/j;->CJ:Lc92/j;

    iget-object p0, p0, Lcom/anthropic/claude/mcpapps/b;->F:Lq14/c;

    const/16 v0, 0x100

    invoke-static {p1, v0}, Lc92/bb;->K(Ljava/lang/String;I)Z

    move-result v0

    const-string v3, "McpJson.nesting"

    const/4 v1, 0x0

    if-nez v0, :cond_0

    :try_start_0
    invoke-static {}, Lh01/bs;->CG()Lg51/n;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, Lq14/c;->B(Lq09/c;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/StackOverflowError; {:try_start_0 .. :try_end_0} :catch_0

    check-cast v0, Li03/s;

    new-instance v1, Li02/b3;

    invoke-direct {v1, v0, p1}, Li02/b3;-><init>(Li03/s;Ljava/lang/String;)V

    return-object v1

    :catch_0
    sget-object v0, Lc92/k;->B:Lc92/h;

    const-string v0, "StackOverflowError"

    invoke-static {v2, v3, v0}, Lc92/k;->B(Lc92/j;Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "Nested too deep to read"

    invoke-static {v0}, Lf62/bs;->H(Ljava/lang/String;)V

    return-object v1

    :cond_0
    sget-object v0, Lc92/k;->B:Lc92/h;

    invoke-static {v2, v3, v1}, Lc92/k;->B(Lc92/j;Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "Nested deeper than 256 levels"

    invoke-static {v0}, Lf62/bs;->H(Ljava/lang/String;)V

    return-object v1
.end method

.method public final D(Ljava/lang/String;Lh91/dv;)Ljava/lang/Object;
    .locals 7

    iget-object v3, p2, Lh91/dv;->CG:Ljava/lang/Object;

    sget-object v4, Lp59/b;->CF:Lp59/b;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lh91/dv;->CH:Z

    if-eqz v0, :cond_0

    iget-object p1, p2, Lh91/dv;->CJ:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    iget-object v5, p0, Lcom/anthropic/claude/mcpapps/b;->G:Ld03/b8;

    iget-object p0, p0, Lcom/anthropic/claude/mcpapps/b;->D:Ljava/lang/String;

    new-instance v3, Lh98/l;

    const/16 v0, 0xf

    invoke-direct {v3, v0}, Lh98/l;-><init>(B)V

    iput-object p1, p2, Lh91/dv;->CJ:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, p2, Lh91/dv;->CH:Z

    check-cast v5, Ld03/b9;

    iget-object v5, v5, Ld03/b9;->B:Li22/k;

    new-instance v0, Li22/m;

    sget-object v1, Li22/bh;->CF:Li22/bh;

    const-string v2, "{organization}/files/{fileUuid}/preview"

    invoke-direct {v0, v1, v2}, Li22/m;-><init>(Li22/bh;Ljava/lang/String;)V

    const-string v1, "organization"

    const-string v2, "fileUuid"

    invoke-static {v0, v1, p0, v2, p1}, Lc70/wq;->K(Li22/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Li22/n;

    move-result-object v0

    invoke-virtual {v5, v0, v3, p2}, Li22/k;->G(Li22/n;Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v4, :cond_1

    return-object v4

    :cond_1
    :goto_0
    check-cast v3, Ld27/g;

    invoke-static {v3}, Lc68/p;->B2(Ld27/g;)I

    move-result v0

    const/4 v1, -0x1

    const/4 v2, 0x0

    if-eq v0, v1, :cond_4

    if-eqz v0, :cond_3

    sget-object v6, Lg31/j;->CG:Lg31/j;

    sget-object v5, Lg31/l;->B:Lc48/m;

    if-eqz v5, :cond_2

    invoke-virtual {v5, v6}, Lc48/m;->H(Lg31/k;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {p1}, Lk32/cp;->D(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v1, "fetchFilePreview failed: fileUuid="

    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", result="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Claude"

    invoke-virtual {v5, v6, v1, v0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    return-object v2

    :cond_3
    check-cast v3, Ld27/f;

    iget-object v0, v3, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Li02/b0;

    return-object v0

    :cond_4
    invoke-static {}, Lo80/k;->X()V

    return-object v2
.end method

.method public final F(Ljava/lang/String;Ln00/d;ZLp69/k;Le37/b1;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v3, p5, Le37/b1;->CJ:Ljava/lang/Object;

    .line 2
    .line 3
    iget-byte v0, p5, Le37/b1;->CL:B

    .line 4
    .line 5
    sget-object v5, Lp59/b;->CF:Lp59/b;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v7, 0x0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    iget-boolean p3, p5, Le37/b1;->CH:Z

    .line 12
    .line 13
    if-eq v0, v1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    if-eq v0, v1, :cond_0

    .line 17
    .line 18
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-object v3

    .line 22
    :cond_0
    iget-object p4, p5, Le37/b1;->CN:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p4, Lp69/k;

    .line 25
    .line 26
    iget-object p2, p5, Le37/b1;->CM:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p2, Ln00/d;

    .line 29
    .line 30
    iget-object p1, p5, Le37/b1;->CP:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p1, Ljava/lang/String;

    .line 33
    .line 34
    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$ShttpException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    .line 37
    return-object v3

    .line 38
    :catch_0
    move-exception v3

    .line 39
    goto :goto_2

    .line 40
    :catch_1
    move-exception v0

    .line 41
    goto :goto_3

    .line 42
    :cond_1
    iget-object v4, p5, Le37/b1;->CG:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v4, Li02/bw;

    .line 45
    .line 46
    iget-object p4, p5, Le37/b1;->CN:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p4, Lp69/k;

    .line 49
    .line 50
    iget-object p2, p5, Le37/b1;->CM:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p2, Ln00/d;

    .line 53
    .line 54
    iget-object p1, p5, Le37/b1;->CP:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast p1, Ljava/lang/String;

    .line 57
    .line 58
    :try_start_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$ShttpException; {:try_start_1 .. :try_end_1} :catch_2

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :catch_2
    move-exception v3

    .line 63
    goto :goto_2

    .line 64
    :catch_3
    move-exception v0

    .line 65
    goto :goto_3

    .line 66
    :cond_2
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    if-eqz p3, :cond_3

    .line 70
    .line 71
    sget-object v4, Li02/bw;->CH:Li02/bw;

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    sget-object v4, Li02/bw;->CG:Li02/bw;

    .line 75
    .line 76
    :goto_0
    :try_start_2
    iput-object p1, p5, Le37/b1;->CP:Ljava/lang/Object;

    .line 77
    .line 78
    iput-object p2, p5, Le37/b1;->CM:Ljava/lang/Object;
    :try_end_2
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException; {:try_start_2 .. :try_end_2} :catch_7
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$ShttpException; {:try_start_2 .. :try_end_2} :catch_6

    .line 79
    .line 80
    :try_start_3
    iput-object p4, p5, Le37/b1;->CN:Ljava/lang/Object;

    .line 81
    .line 82
    iput-object v4, p5, Le37/b1;->CG:Ljava/lang/Object;

    .line 83
    .line 84
    iput-boolean p3, p5, Le37/b1;->CH:Z

    .line 85
    .line 86
    iput-byte v1, p5, Le37/b1;->CL:B

    .line 87
    .line 88
    iget-object v0, p2, Ln00/d;->CG:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v0, Le48/c1;

    .line 91
    .line 92
    iget-object v0, v0, Le48/c1;->D:Lk08/bk;

    .line 93
    .line 94
    new-instance v1, Le30/p;

    .line 95
    .line 96
    const/4 v3, 0x2

    .line 97
    invoke-direct {v1, v0, p5, v3}, Le30/p;-><init>(Lk08/bk;Lp58/f;B)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, p1, p3, v1}, Lk08/bk;->H(Ljava/lang/String;ZLe30/p;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    if-eq v3, v5, :cond_6

    .line 105
    .line 106
    :goto_1
    check-cast v3, Ld08/c6;

    .line 107
    .line 108
    if-eqz v3, :cond_4

    .line 109
    .line 110
    iput-object p1, p5, Le37/b1;->CP:Ljava/lang/Object;

    .line 111
    .line 112
    iput-object p2, p5, Le37/b1;->CM:Ljava/lang/Object;

    .line 113
    .line 114
    iput-object p4, p5, Le37/b1;->CN:Ljava/lang/Object;

    .line 115
    .line 116
    iput-object v7, p5, Le37/b1;->CG:Ljava/lang/Object;

    .line 117
    .line 118
    iput-boolean p3, p5, Le37/b1;->CH:Z

    .line 119
    .line 120
    const/4 v0, 0x2

    .line 121
    iput-byte v0, p5, Le37/b1;->CL:B

    .line 122
    .line 123
    invoke-interface {p4, v3, v4, p5}, Lp69/k;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p5
    :try_end_3
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException; {:try_start_3 .. :try_end_3} :catch_5
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$ShttpException; {:try_start_3 .. :try_end_3} :catch_4

    .line 127
    if-eq p5, v5, :cond_6

    .line 128
    .line 129
    return-object p5

    .line 130
    :catch_4
    move-exception v3

    .line 131
    goto :goto_2

    .line 132
    :catch_5
    move-exception v0

    .line 133
    goto :goto_3

    .line 134
    :cond_4
    :try_start_4
    new-instance v0, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;

    .line 135
    .line 136
    const-string v1, "ConnectorUnavailable"

    .line 137
    .line 138
    invoke-direct {v0, v7, v1}, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;-><init>(Ljava/lang/Integer;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    throw v0
    :try_end_4
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException; {:try_start_4 .. :try_end_4} :catch_5
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$ShttpException; {:try_start_4 .. :try_end_4} :catch_4

    .line 142
    :catch_6
    move-exception v3

    .line 143
    goto :goto_2

    .line 144
    :catch_7
    move-exception v0

    .line 145
    goto :goto_3

    .line 146
    :goto_2
    new-instance v0, Ljava/lang/Integer;

    .line 147
    .line 148
    iget v1, v3, Lcom/anthropic/claude/mcpapps/McpAppApi$ShttpException;->CF:I

    .line 149
    .line 150
    invoke-direct {v0, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 151
    .line 152
    .line 153
    new-instance v4, Lp51/k;

    .line 154
    .line 155
    invoke-direct {v4, v3, v0}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    goto :goto_4

    .line 159
    :goto_3
    new-instance v4, Lp51/k;

    .line 160
    .line 161
    iget-object v1, v0, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;->CG:Ljava/lang/Integer;

    .line 162
    .line 163
    invoke-direct {v4, v0, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    :goto_4
    iget-object v3, v4, Lp51/k;->CF:Ljava/lang/Object;

    .line 167
    .line 168
    check-cast v3, Ljava/io/IOException;

    .line 169
    .line 170
    iget-object v4, v4, Lp51/k;->CG:Ljava/lang/Object;

    .line 171
    .line 172
    check-cast v4, Ljava/lang/Integer;

    .line 173
    .line 174
    invoke-static {v3}, Li02/bj;->Z(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    const/4 v1, 0x0

    .line 179
    if-eqz v0, :cond_5

    .line 180
    .line 181
    new-instance v1, Lg59/m;

    .line 182
    .line 183
    invoke-direct {v1, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    :cond_5
    const-string v0, "error_type"

    .line 187
    .line 188
    invoke-static {v0, v1}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    new-instance v1, Lg59/b2;

    .line 193
    .line 194
    const-string v2, "error_code"

    .line 195
    .line 196
    invoke-direct {v1, v2, v4}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    filled-new-array {v0, v1}, [Lg59/b2;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    const-string v6, "Log"

    .line 204
    .line 205
    const/4 v2, 0x2

    .line 206
    if-nez p3, :cond_8

    .line 207
    .line 208
    instance-of v0, v3, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;

    .line 209
    .line 210
    if-eqz v0, :cond_8

    .line 211
    .line 212
    check-cast v3, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;

    .line 213
    .line 214
    iget-object v0, v3, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;->CF:Ljava/lang/String;

    .line 215
    .line 216
    sget-object v1, Lcom/anthropic/claude/mcpapps/b;->X:Ljava/util/Set;

    .line 217
    .line 218
    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    if-eqz v0, :cond_8

    .line 223
    .line 224
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    .line 225
    .line 226
    invoke-static {v4, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    check-cast v0, [Lg59/b2;

    .line 231
    .line 232
    const-string v1, "[McpAppSession] bootstrap refetch"

    .line 233
    .line 234
    invoke-static {v1, v0, v6}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    iput-object v7, p5, Le37/b1;->CP:Ljava/lang/Object;

    .line 238
    .line 239
    iput-object v7, p5, Le37/b1;->CM:Ljava/lang/Object;

    .line 240
    .line 241
    iput-object v7, p5, Le37/b1;->CN:Ljava/lang/Object;

    .line 242
    .line 243
    iput-object v7, p5, Le37/b1;->CG:Ljava/lang/Object;

    .line 244
    .line 245
    iput-boolean p3, p5, Le37/b1;->CH:Z

    .line 246
    .line 247
    const/4 v0, 0x3

    .line 248
    iput-byte v0, p5, Le37/b1;->CL:B

    .line 249
    .line 250
    new-instance v0, Le37/b1;

    .line 251
    .line 252
    const/16 v1, 0xd

    .line 253
    .line 254
    invoke-direct {v0, p0, p5, v1}, Le37/b1;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 255
    .line 256
    .line 257
    move-object p5, v0

    .line 258
    const/4 p3, 0x1

    .line 259
    invoke-virtual/range {p0 .. p5}, Lcom/anthropic/claude/mcpapps/b;->F(Ljava/lang/String;Ln00/d;ZLp69/k;Le37/b1;)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object p0

    .line 263
    if-ne p0, v5, :cond_7

    .line 264
    .line 265
    :cond_6
    return-object v5

    .line 266
    :cond_7
    return-object p0

    .line 267
    :cond_8
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    .line 268
    .line 269
    new-instance v3, Lc13/q;

    .line 270
    .line 271
    invoke-direct {v3, v2}, Lc13/q;-><init>(I)V

    .line 272
    .line 273
    .line 274
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    new-instance v1, Lg59/b2;

    .line 279
    .line 280
    const-string v2, "refetched"

    .line 281
    .line 282
    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v3, v1}, Lc13/q;->B(Ljava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v3, v4}, Lc13/q;->C(Ljava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    iget-object v0, v3, Lc13/q;->B:Ljava/util/ArrayList;

    .line 292
    .line 293
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 294
    .line 295
    .line 296
    move-result v1

    .line 297
    new-array v1, v1, [Lg59/b2;

    .line 298
    .line 299
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    check-cast v0, [Lg59/b2;

    .line 304
    .line 305
    const-string v1, "[McpAppSession] bootstrap unusable; falling back to client handshake"

    .line 306
    .line 307
    invoke-static {v1, v0, v6}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    return-object v7
.end method

.method public final G(Ljava/lang/String;)V
    .locals 7

    :cond_0
    iget-object v4, p0, Lcom/anthropic/claude/mcpapps/b;->Q:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v5

    move-object v0, v5

    check-cast v0, Ljava/util/Map;

    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_1
    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li02/b1;

    invoke-virtual {v0}, Li02/b1;->B38()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v3, v0, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    invoke-static {v4, v5, v3}, Lh75/kt;->R(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/util/LinkedHashMap;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void
.end method

.method public final H(Lq41/p;Lq14/b9;)Li02/b3;
    .locals 8

    new-instance v0, Li22/c6;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Li22/c6;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v0}, Li22/c6;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v3, 0x0

    :cond_0
    move-object v0, p1

    check-cast v0, Lp78/b5;

    iget-object v1, v0, Lp78/b5;->CF:Ljava/util/Iterator;

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v4, 0x0

    if-eqz v1, :cond_4

    invoke-virtual {v0}, Lp78/b5;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lq41/p;

    :try_start_0
    invoke-virtual {v5}, Lq41/p;->B3()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/mcpapps/b;->C(Ljava/lang/String;)Li02/b3;

    move-result-object v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v3

    sget-object v7, Lg31/j;->CG:Lg31/j;

    sget-object v6, Lg31/l;->B:Lc48/m;

    if-eqz v6, :cond_1

    invoke-virtual {v6, v7}, Lc48/m;->H(Lg31/k;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {v5}, Lq41/p;->L()I

    move-result v0

    invoke-static {v3}, Lc68/p;->N(Ljava/lang/Exception;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "Skipped SSE event that is not a JSON-RPC response ("

    const-string v5, " bytes): "

    invoke-static {v0, v2, v5, v1}, Lh0/ct;->Q(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "McpAppApi"

    invoke-virtual {v6, v7, v1, v0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    :goto_0
    if-eqz v4, :cond_2

    invoke-virtual {v4}, Li02/b3;->B38()Li03/s;

    move-result-object v0

    invoke-virtual {v0}, Li03/s;->B39()Lq14/b9;

    move-result-object v0

    invoke-static {v0, p2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    :cond_2
    const/4 v4, 0x0

    :cond_3
    if-eqz v4, :cond_0

    :cond_4
    if-nez v4, :cond_5

    if-eqz v3, :cond_5

    sget-object v0, Lc92/k;->B:Lc92/h;

    sget-object v0, Lc92/j;->CJ:Lc92/j;

    const-string v1, "McpJson.sseEventSkipped"

    invoke-static {v3, v0, v1}, Lz7/d;->B1(Ljava/lang/Exception;Lc92/j;Ljava/lang/String;)V

    :cond_5
    return-object v4
.end method

.method public final J(Ld08/c6;Ljava/lang/String;Li02/bw;Li02/b2;Lb21/j;Li02/b6;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v9, p1

    move-object/from16 v10, p3

    move-object/from16 v8, p6

    iget-object v13, v8, Li02/b6;->CG:Ljava/lang/Object;

    sget-object v5, Lp59/b;->CF:Lp59/b;

    iget-boolean v0, v8, Li02/b6;->CH:Z

    const-string v12, "Log"

    move-object/from16 v11, p0

    if-eqz v0, :cond_0

    iget-object v6, v8, Li02/b6;->JZ:Ljava/lang/Object;

    check-cast v6, Lb21/j;

    iget-object v0, v8, Li02/b6;->JX:Ljava/lang/Object;

    move-object/from16 v16, v0

    check-cast v16, Li02/cp;

    iget-object v14, v8, Li02/b6;->CP:Ljava/lang/Object;

    check-cast v14, Lq41/p;

    iget-object v15, v8, Li02/b6;->CL:Ljava/lang/Object;

    check-cast v15, Ljava/lang/String;

    iget-object v7, v8, Li02/b6;->CN:Ljava/lang/Object;

    check-cast v7, Lb58/cg;

    iget-object v10, v8, Li02/b6;->CM:Ljava/lang/Object;

    check-cast v10, Li02/bw;

    iget-object v0, v8, Li02/b6;->CK:Ljava/lang/Object;

    move-object/from16 p2, v0

    check-cast p2, Ljava/lang/String;

    iget-object v9, v8, Li02/b6;->CJ:Ljava/lang/Object;

    check-cast v9, Ld08/c6;

    :try_start_0
    invoke-static {v13}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_3

    :catch_0
    move-exception v4

    goto/16 :goto_4

    :catch_1
    move-exception v3

    goto/16 :goto_5

    :cond_0
    invoke-static {v13}, Lp51/j;->F(Ljava/lang/Object;)V

    invoke-static/range {p1 .. p2}, Li02/fg;->C(Ld08/c6;Ljava/lang/String;)Lb58/cg;

    move-result-object v7

    iget-object v0, v9, Ld08/c6;->BJ:Ld08/c2;

    iget-object v15, v0, Ld08/c2;->B:Ljava/lang/String;

    const-string v3, "RawBootstrapMissing"

    const/4 v6, 0x0

    if-eqz v15, :cond_c

    iget-object v14, v0, Ld08/c2;->C:Lq41/p;

    if-eqz v14, :cond_b

    iget-object v4, v11, Lcom/anthropic/claude/mcpapps/b;->K:Li02/cl;

    iget-object v0, v9, Ld08/c6;->B:Ljava/lang/String;

    invoke-virtual {v7}, Lb58/cg;->C()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Li02/ch;

    invoke-direct {v2, v0, v1}, Li02/ch;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, v4, Li02/cl;->CH:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li02/ck;

    iget-object v0, v0, Li02/ck;->C:Ljava/util/Map;

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Li02/cg;

    if-nez v13, :cond_1

    :goto_0
    const/16 v16, 0x0

    goto :goto_1

    :cond_1
    invoke-virtual {v4, v13}, Li02/cl;->S(Li02/cg;)J

    move-result-wide v2

    const-wide/16 v0, 0x0

    invoke-static {v2, v3, v0, v1}, Lp80/j;->J(JJ)I

    move-result v0

    if-lez v0, :cond_2

    invoke-virtual {v13}, Li02/cg;->C()Li02/cp;

    move-result-object v16

    goto :goto_1

    :cond_2
    sget-object v0, Li02/cj;->CG:Li02/cj;

    new-instance v1, Lh40/c2;

    const/16 v2, 0x14

    invoke-direct {v1, v13, v2}, Lh40/c2;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v4, v0, v6, v1}, Li02/cl;->J(Li02/cj;ZLp69/j;)V

    goto :goto_0

    :goto_1
    if-eqz v16, :cond_3

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "[McpAppSession] handoff read skipped: cached result re-used"

    new-array v1, v6, [Lg59/b2;

    invoke-static {v0, v1, v12}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    goto :goto_2

    :cond_3
    const/16 v16, 0x0

    :goto_2
    move-object/from16 v3, v16

    if-nez v16, :cond_8

    :try_start_1
    iget-object v0, v11, Lcom/anthropic/claude/mcpapps/b;->K:Li02/cl;

    new-instance v6, Lb21/j;

    iget-object v0, v0, Li02/cl;->CG:Lh42/n;

    invoke-virtual {v0}, Lh42/n;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-virtual/range {p5 .. p5}, Lb21/j;->D()I

    move-result v2

    invoke-direct {v6, v0, v1, v2}, Lb21/j;-><init>(JI)V

    iput-object v9, v8, Li02/b6;->CJ:Ljava/lang/Object;
    :try_end_1
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException; {:try_start_1 .. :try_end_1} :catch_7
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_6

    move-object/from16 v0, p2

    :try_start_2
    iput-object v0, v8, Li02/b6;->CK:Ljava/lang/Object;
    :try_end_2
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException; {:try_start_2 .. :try_end_2} :catch_5
    .catch Ljava/lang/OutOfMemoryError; {:try_start_2 .. :try_end_2} :catch_4

    :try_start_3
    iput-object v10, v8, Li02/b6;->CM:Ljava/lang/Object;

    iput-object v7, v8, Li02/b6;->CN:Ljava/lang/Object;

    iput-object v15, v8, Li02/b6;->CL:Ljava/lang/Object;

    iput-object v14, v8, Li02/b6;->CP:Ljava/lang/Object;

    iput-object v3, v8, Li02/b6;->JX:Ljava/lang/Object;

    iput-object v6, v8, Li02/b6;->JZ:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, v8, Li02/b6;->CH:Z

    move-object/from16 v0, p4

    invoke-virtual {v0, v9, v7, v8}, Li02/b2;->J(Ld08/c6;Lb58/cg;Lp58/f;)Ljava/lang/Object;

    move-result-object v13
    :try_end_3
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljava/lang/OutOfMemoryError; {:try_start_3 .. :try_end_3} :catch_2

    if-ne v13, v5, :cond_4

    return-object v5

    :cond_4
    :goto_3
    :try_start_4
    check-cast v13, Li02/b4;

    iget-object v0, v11, Lcom/anthropic/claude/mcpapps/b;->T:Le81/j3;

    iget-object v1, v9, Ld08/c6;->B:Ljava/lang/String;

    invoke-virtual {v7}, Lb58/cg;->C()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v13}, Li02/b4;->C()Lq14/b4;

    move-result-object v3

    invoke-virtual {v13}, Li02/b4;->B()Ljava/lang/String;

    move-result-object v5

    const/4 v4, 0x1

    if-nez v5, :cond_5

    const/4 v4, 0x0

    :cond_5
    new-instance v5, Lh93/c0;

    const/16 v8, 0xd

    invoke-direct {v5, v13, v11, v8}, Lh93/c0;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual/range {v0 .. v5}, Le81/j3;->C(Ljava/lang/String;Ljava/lang/String;Lq14/b4;ZLh93/c0;)Li02/cp;

    move-result-object v3

    iget-object v0, v11, Lcom/anthropic/claude/mcpapps/b;->K:Li02/cl;

    iget-object v1, v9, Ld08/c6;->B:Ljava/lang/String;

    invoke-virtual {v7}, Lb58/cg;->C()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v13}, Li02/b4;->C()Lq14/b4;

    move-result-object v4

    invoke-static {v4}, Li02/bj;->K(Lq14/b4;)J

    move-result-wide v4

    invoke-virtual/range {v0 .. v6}, Li02/cl;->F(Ljava/lang/String;Ljava/lang/String;Li02/cp;JLb21/j;)V
    :try_end_4
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/lang/OutOfMemoryError; {:try_start_4 .. :try_end_4} :catch_2

    goto :goto_6

    :catch_2
    move-exception v4

    goto :goto_4

    :catch_3
    move-exception v3

    goto :goto_5

    :catch_4
    move-exception v4

    goto :goto_4

    :catch_5
    move-exception v3

    goto :goto_5

    :catch_6
    move-exception v4

    goto :goto_4

    :catch_7
    move-exception v3

    goto :goto_5

    :goto_4
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    sget-object v0, Lg59/z;->CG:Lg59/z;

    const/4 v1, 0x0

    new-array v2, v1, [Lg59/b2;

    const-string v1, "mcp_app_handoff_read_out_of_memory"

    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    const-string v1, "Memory ran out while an MCP app\'s resource was read for its wrapper page"

    const/16 v5, 0x20

    invoke-static/range {v0 .. v5}, Lg59/b1;->P(Lg59/z;Ljava/lang/String;[Lg59/b2;Ljava/util/List;Ljava/lang/Throwable;I)V

    move-object/from16 v0, p2

    invoke-static {v9, v0, v10}, Li02/fg;->D(Ld08/c6;Ljava/lang/String;Li02/bw;)Li02/c6;

    move-result-object v0

    return-object v0

    :goto_5
    sget-object v0, Li02/bw;->CH:Li02/bw;

    if-ne v10, v0, :cond_7

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    iget-object v0, v3, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;->CF:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_6

    new-instance v1, Lg59/m;

    invoke-direct {v1, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    :cond_6
    const-string v0, "error_type"

    invoke-static {v0, v1}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    iget-object v1, v3, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;->CG:Ljava/lang/Integer;

    new-instance v2, Lg59/b2;

    const-string v3, "error_code"

    invoke-direct {v2, v3, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v0, v2}, [Lg59/b2;

    move-result-object v0

    const-string v1, "[McpAppSession] bootstrap unusable after refetch; handing over the record only"

    invoke-static {v1, v0, v12}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    move-object/from16 v0, p2

    invoke-static {v9, v0, v10}, Li02/fg;->D(Ld08/c6;Ljava/lang/String;Li02/bw;)Li02/c6;

    move-result-object v0

    return-object v0

    :cond_7
    throw v3

    :cond_8
    :goto_6
    sget-object v5, Lg31/d;->CG:Lg31/d;

    sget-object v4, Lg31/l;->B:Lc48/m;

    if-eqz v4, :cond_9

    invoke-virtual {v4, v5}, Lc48/m;->H(Lg31/k;)Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-virtual {v10}, Li02/bw;->B()Ljava/lang/String;

    move-result-object v0

    const-string v1, "loadWrapperHandoff ("

    const-string v2, "): success"

    invoke-static {v1, v0, v2}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "McpAppApi"

    invoke-virtual {v4, v5, v1, v0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    :cond_9
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    invoke-virtual {v10}, Li02/bw;->B()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lg59/b2;

    const-string v2, "source"

    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "[McpAppSession] initialize_source"

    invoke-static {v1, v0, v12}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    new-instance v1, Li02/c6;

    invoke-virtual {v7}, Lb58/cg;->B()Ljava/lang/String;

    move-result-object v4

    new-instance v6, Lf11/b4;

    iget-object v0, v11, Lcom/anthropic/claude/mcpapps/b;->J:Lh42/n;

    invoke-virtual {v0}, Lh42/n;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v7

    const/4 v0, 0x1

    if-nez v16, :cond_a

    const/4 v0, 0x0

    :cond_a
    invoke-direct {v6, v3, v7, v8, v0}, Lf11/b4;-><init>(Li02/cp;JZ)V

    move-object v2, v15

    move-object v3, v14

    move-object v5, v10

    invoke-direct/range {v1 .. v6}, Li02/c6;-><init>(Ljava/lang/String;Lq41/p;Ljava/lang/String;Li02/bw;Lf11/b4;)V

    return-object v1

    :cond_b
    new-instance v0, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;

    invoke-direct {v0, v6, v3}, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;-><init>(Ljava/lang/Integer;Ljava/lang/String;)V

    throw v0

    :cond_c
    new-instance v0, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;

    invoke-direct {v0, v6, v3}, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;-><init>(Ljava/lang/Integer;Ljava/lang/String;)V

    throw v0
.end method

.method public final K(Ld08/c6;Lb58/cg;Ld72/hd;Ljava/lang/String;ZLh83/c5;)Ljava/lang/Object;
    .locals 7

    iget-object v3, p6, Lh83/c5;->CG:Ljava/lang/Object;

    iget-boolean v0, p6, Lh83/c5;->CH:Z

    if-eqz v0, :cond_0

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$ShttpException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iget-object p1, p1, Ld08/c6;->B:Ljava/lang/String;

    invoke-virtual {p2}, Lb58/cg;->C()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0, p4}, Lcom/anthropic/claude/mcpapps/b;->L(Ljava/lang/String;Ljava/lang/String;)Li03/r;

    move-result-object v6

    invoke-virtual {p2}, Lb58/cg;->B()Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x1

    iput-boolean v0, p6, Lh83/c5;->CH:Z

    iget-object v0, p0, Lcom/anthropic/claude/mcpapps/b;->H:Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v5, Li02/b7;

    move-object v1, p3

    move-object p3, p4

    move-object p4, v1

    invoke-direct/range {v5 .. v12}, Li02/b7;-><init>(Li03/r;Lcom/anthropic/claude/mcpapps/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ld72/hd;Z)V

    invoke-static {v0, v5, p6}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3
    :try_end_1
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$ShttpException; {:try_start_1 .. :try_end_1} :catch_0

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    :try_start_2
    check-cast v3, Li02/b3;
    :try_end_2
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$ShttpException; {:try_start_2 .. :try_end_2} :catch_0

    if-eqz v3, :cond_4

    invoke-virtual {v3}, Li02/b3;->B38()Li03/s;

    move-result-object v0

    invoke-virtual {v0}, Li03/s;->B40()Lq14/b4;

    move-result-object v0

    if-nez v0, :cond_3

    new-instance v4, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;

    invoke-virtual {v3}, Li02/b3;->B38()Li03/s;

    move-result-object v0

    invoke-virtual {v0}, Li03/s;->B38()Li03/h;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Li03/h;->B38()I

    move-result v0

    new-instance v1, Ljava/lang/Integer;

    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    :cond_2
    const-string v0, "JsonRpcNoResult"

    invoke-direct {v4, v1, v0}, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;-><init>(Ljava/lang/Integer;Ljava/lang/String;)V

    throw v4

    :cond_3
    new-instance v1, Li02/b4;

    invoke-virtual {v3}, Li02/b3;->B39()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2, v0}, Li02/b4;-><init>(Ljava/lang/String;Lq14/b4;)V

    return-object v1

    :cond_4
    new-instance v0, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;

    const-string v1, "ShttpNoResponse"

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;-><init>(Ljava/lang/Integer;Ljava/lang/String;)V

    throw v0

    :catch_0
    move-exception v0

    iget v1, v0, Lcom/anthropic/claude/mcpapps/McpAppApi$ShttpException;->CF:I

    const/16 v2, 0x191

    if-ne v1, v2, :cond_5

    throw v0

    :cond_5
    new-instance v0, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;

    new-instance v2, Ljava/lang/Integer;

    invoke-direct {v2, v1}, Ljava/lang/Integer;-><init>(I)V

    const-string v1, "BootstrapSessionRefused"

    invoke-direct {v0, v2, v1}, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;-><init>(Ljava/lang/Integer;Ljava/lang/String;)V

    throw v0
.end method

.method public final L(Ljava/lang/String;Ljava/lang/String;)Li03/r;
    .locals 4

    iget-object v0, p0, Lcom/anthropic/claude/mcpapps/b;->S:Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndAdd(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v0}, Lq14/p;->C(Ljava/lang/Number;)Lq14/b9;

    move-result-object v3

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    new-instance v0, Li03/x;

    sget-object v1, Lcom/anthropic/claude/mcpapps/b;->W:Li03/t;

    invoke-direct {v0, p2, v1}, Li03/x;-><init>(Ljava/lang/String;Li03/t;)V

    :cond_0
    new-instance v1, Li03/b5;

    invoke-direct {v1, p1, v0}, Li03/b5;-><init>(Ljava/lang/String;Li03/x;)V

    invoke-static {}, Lh01/bv;->CQ()Lg51/n;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/claude/mcpapps/b;->F:Lq14/c;

    invoke-static {p0, v1, v0}, Lq15/b1;->B5(Lq14/c;Ljava/lang/Object;Lq09/j;)Lq14/n;

    move-result-object v0

    invoke-static {v0}, Lq14/p;->P(Lq14/n;)Lq14/b4;

    move-result-object v0

    new-instance v1, Li03/r;

    const-string v2, "resources/read"

    invoke-direct {v1, v2, v0, v3}, Li03/r;-><init>(Ljava/lang/String;Lq14/b4;Lq14/b9;)V

    return-object v1
.end method

.method public final M(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Lp69/g;Le37/b1;)Ljava/lang/Object;
    .locals 9

    iget-object v3, p4, Le37/b1;->CG:Ljava/lang/Object;

    iget-byte v4, p4, Le37/b1;->CL:B

    sget-object v5, Lp59/b;->CF:Lp59/b;

    const/4 v0, 0x1

    const/4 v6, 0x0

    const/4 v7, 0x3

    const/4 v8, 0x2

    if-eqz v4, :cond_3

    if-eq v4, v0, :cond_2

    if-eq v4, v8, :cond_1

    iget-object v2, p4, Le37/b1;->CP:Ljava/lang/Object;

    check-cast v2, Lp90/bd;

    if-eq v4, v7, :cond_0

    iget-object p2, p4, Le37/b1;->CJ:Ljava/lang/Object;

    iget-object p1, p4, Le37/b1;->CM:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/atomic/AtomicReference;

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    goto/16 :goto_2

    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    return-object v3

    :cond_1
    iget-boolean v4, p4, Le37/b1;->CH:Z

    iget-object v0, p4, Le37/b1;->CP:Ljava/lang/Object;

    check-cast v0, Lp90/bd;

    iget-object p3, p4, Le37/b1;->CN:Ljava/lang/Object;

    check-cast p3, Lp69/g;

    iget-object p2, p4, Le37/b1;->CJ:Ljava/lang/Object;

    iget-object p1, p4, Le37/b1;->CM:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/atomic/AtomicReference;

    :try_start_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$LeaderCancelledException; {:try_start_1 .. :try_end_1} :catch_0

    return-object v3

    :cond_2
    iget-object v2, p4, Le37/b1;->CP:Ljava/lang/Object;

    check-cast v2, Lq00/b;

    iget-object p3, p4, Le37/b1;->CN:Ljava/lang/Object;

    check-cast p3, Lp69/g;

    iget-object p2, p4, Le37/b1;->CJ:Ljava/lang/Object;

    iget-object p1, p4, Le37/b1;->CM:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iput-object p1, p4, Le37/b1;->CM:Ljava/lang/Object;

    iput-object p2, p4, Le37/b1;->CJ:Ljava/lang/Object;

    iput-object p3, p4, Le37/b1;->CN:Ljava/lang/Object;

    iget-object v2, p0, Lcom/anthropic/claude/mcpapps/b;->M:Lq00/d;

    iput-object v2, p4, Le37/b1;->CP:Ljava/lang/Object;

    iput-byte v0, p4, Le37/b1;->CL:B

    invoke-virtual {v2, v6, p4}, Lq00/d;->B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v5, :cond_7

    :goto_0
    :try_start_2
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp90/bd;

    if-eqz v4, :cond_4

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v3, Lp51/k;

    invoke-direct {v3, v4, v0}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_4

    :cond_4
    invoke-static {}, Lp90/b9;->C()Lp90/b0;

    move-result-object v4

    :cond_5
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Ljava/util/Map;

    new-instance v1, Lp51/k;

    invoke-direct {v1, p2, v4}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0, v1}, Lp52/bk;->BL(Ljava/util/Map;Lp51/k;)Ljava/util/Map;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-static {p1, v3, v0}, Le19/cr;->T(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/util/Map;)Z

    move-result v0

    if-eqz v0, :cond_5

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    new-instance v3, Lp51/k;

    invoke-direct {v3, v4, v0}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_1
    invoke-interface {v2, v6}, Lq00/b;->S(Ljava/lang/Object;)V

    iget-object v2, v3, Lp51/k;->CF:Ljava/lang/Object;

    check-cast v2, Lp90/bd;

    iget-object v0, v3, Lp51/k;->CG:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-nez v4, :cond_6

    :try_start_3
    iput-object p1, p4, Le37/b1;->CM:Ljava/lang/Object;

    iput-object p2, p4, Le37/b1;->CJ:Ljava/lang/Object;

    iput-object p3, p4, Le37/b1;->CN:Ljava/lang/Object;

    iput-object v6, p4, Le37/b1;->CP:Ljava/lang/Object;

    iput-boolean v4, p4, Le37/b1;->CH:Z

    iput-byte v8, p4, Le37/b1;->CL:B

    invoke-interface {v2, p4}, Lp90/bd;->B(Lp58/f;)Ljava/lang/Object;

    move-result-object p4
    :try_end_3
    .catch Lcom/anthropic/claude/mcpapps/McpAppApi$LeaderCancelledException; {:try_start_3 .. :try_end_3} :catch_0

    if-eq p4, v5, :cond_7

    return-object p4

    :catch_0
    iput-object v6, p4, Le37/b1;->CM:Ljava/lang/Object;

    iput-object v6, p4, Le37/b1;->CJ:Ljava/lang/Object;

    iput-object v6, p4, Le37/b1;->CN:Ljava/lang/Object;

    iput-object v6, p4, Le37/b1;->CP:Ljava/lang/Object;

    iput-boolean v4, p4, Le37/b1;->CH:Z

    iput-byte v7, p4, Le37/b1;->CL:B

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/anthropic/claude/mcpapps/b;->N(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object p0

    if-eq p0, v5, :cond_7

    return-object p0

    :cond_6
    :try_start_4
    iput-object p1, p4, Le37/b1;->CM:Ljava/lang/Object;

    iput-object p2, p4, Le37/b1;->CJ:Ljava/lang/Object;

    iput-object v6, p4, Le37/b1;->CN:Ljava/lang/Object;

    iput-object v2, p4, Le37/b1;->CP:Ljava/lang/Object;

    iput-boolean v4, p4, Le37/b1;->CH:Z

    const/4 v0, 0x4

    iput-byte v0, p4, Le37/b1;->CL:B

    invoke-interface {p3, p4}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    if-ne v3, v5, :cond_8

    :cond_7
    return-object v5

    :cond_8
    :goto_2
    :try_start_5
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v0, v2

    check-cast v0, Lp90/z;

    check-cast v0, Lp90/b0;

    invoke-virtual {v0, v3}, Lp90/cm;->C5(Ljava/lang/Object;)Z

    :cond_9
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v5

    move-object v4, v5

    check-cast v4, Ljava/util/Map;

    invoke-interface {v4, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_a

    invoke-static {v4, p2}, Lp52/bk;->BF(Ljava/util/Map;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v4

    :cond_a
    check-cast v4, Ljava/util/Map;

    invoke-static {p1, v5, v4}, Lb05/dg;->X(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/util/Map;)Z

    move-result v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    if-eqz v0, :cond_9

    return-object v3

    :catchall_1
    move-exception v3

    goto :goto_3

    :catchall_2
    move-exception v3

    :cond_b
    :goto_3
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v4

    move-object v0, v4

    check-cast v0, Ljava/util/Map;

    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v2, :cond_c

    invoke-static {v0, p2}, Lp52/bk;->BF(Ljava/util/Map;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v0

    :cond_c
    check-cast v0, Ljava/util/Map;

    invoke-static {p1, v4, v0}, Lb05/dg;->X(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/util/Map;)Z

    move-result v0

    if-eqz v0, :cond_b

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    move-object v4, v3

    if-eqz v0, :cond_d

    new-instance v4, Lcom/anthropic/claude/mcpapps/McpAppApi$LeaderCancelledException;

    move-object v0, v3

    check-cast v0, Ljava/util/concurrent/CancellationException;

    const-string v1, "single-flight leader cancelled"

    invoke-direct {v4, v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_d
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v2, Lp90/z;

    check-cast v2, Lp90/b0;

    invoke-virtual {v2, v4}, Lp90/b0;->CP(Ljava/lang/Throwable;)Z

    throw v3

    :goto_4
    invoke-interface {v2, v6}, Lq00/b;->S(Ljava/lang/Object;)V

    throw v0
.end method

.method public final N(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Lp69/g;Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Le37/b1;

    const/16 v1, 0xe

    invoke-direct {v0, p0, p4, v1}, Le37/b1;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/anthropic/claude/mcpapps/b;->M(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Lp69/g;Le37/b1;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
