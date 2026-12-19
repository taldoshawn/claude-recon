.class public final Lcom/anthropic/claude/bardhub/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld85/d;


# static fields
.field public static final M:J


# instance fields
.field public final B:Ld85/c;

.field public final C:Lf15/gb;

.field public final D:Lg62/d;

.field public final F:Le92/bl;

.field public final G:Ljava/util/concurrent/atomic/AtomicReference;

.field public final H:Ljava/util/concurrent/atomic/AtomicReference;

.field public final J:Ljava/util/concurrent/atomic/AtomicReference;

.field public volatile K:Z

.field public volatile L:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Lp80/j;->CG:Lp80/h;

    sget-object v0, Lp80/m;->CL:Lp80/m;

    const/4 v1, 0x2

    invoke-static {v1, v0}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/bardhub/c;->M:J

    return-void
.end method

.method public constructor <init>(Ld85/c;Lf15/gb;Lg62/d;Le92/bl;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/bardhub/c;->B:Ld85/c;

    iput-object p2, p0, Lcom/anthropic/claude/bardhub/c;->C:Lf15/gb;

    iput-object p3, p0, Lcom/anthropic/claude/bardhub/c;->D:Lg62/d;

    iput-object p4, p0, Lcom/anthropic/claude/bardhub/c;->F:Le92/bl;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/anthropic/claude/bardhub/c;->G:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/anthropic/claude/bardhub/c;->H:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/anthropic/claude/bardhub/c;->J:Ljava/util/concurrent/atomic/AtomicReference;

    return-void
.end method

.method public static B2(Lp69/g;Lc67/bq;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p1, Lc67/bq;->CG:Ljava/lang/Object;

    iget-boolean v1, p1, Lc67/bq;->CH:Z

    if-eqz v1, :cond_0

    :try_start_0
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_0
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    const/4 v0, 0x1

    :try_start_1
    iput-boolean v0, p1, Lc67/bq;->CH:Z

    invoke-interface {p0, p1}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_1

    return-object v1

    :catch_0
    :cond_1
    :goto_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :catch_1
    move-exception v0

    throw v0
.end method

.method public static W(Lc61/fb6;)Z
    .locals 3

    iget-object v0, p0, Lc61/fb6;->CJ:Ljava/lang/String;

    iget-object v2, p0, Lc61/fb6;->CK:Ljava/lang/String;

    invoke-static {v0}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {v2}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lc61/fb6;->CL:Lq41/p;

    invoke-virtual {v0}, Lq41/p;->L()I

    move-result v0

    const/16 v1, 0x20

    if-ne v0, v1, :cond_1

    iget-object p0, p0, Lc61/fb6;->CJ:Ljava/lang/String;

    invoke-static {p0, v2}, Le8/l;->B8(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const/4 v2, 0x0

    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-ge v2, v0, :cond_0

    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v0

    invoke-static {v0}, Ljava/lang/Character;->isISOControl(C)Z

    move-result v0

    if-nez v0, :cond_1

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0
.end method


# virtual methods
.method public final B(Lc61/dt6;Ljava/lang/Long;Lp58/f;)Ljava/lang/Object;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/bardhub/c;->B:Ld85/c;

    invoke-virtual {p0, p1, p2, p3}, Ld85/c;->B(Lc61/dt6;Ljava/lang/Long;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final B0(Ljava/lang/String;Ljava/lang/String;Lc61/dw;Ld51/bb;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v7, Lp51/b2;->B:Lp51/b2;

    .line 2
    .line 3
    iget-object v3, p4, Ld51/bb;->CG:Ljava/lang/Object;

    .line 4
    .line 5
    sget-object v6, Lp59/b;->CF:Lp59/b;

    .line 6
    .line 7
    iget-byte v0, p4, Ld51/bb;->CH:B

    .line 8
    .line 9
    const/4 v8, 0x1

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    if-eq v0, v8, :cond_0

    .line 13
    .line 14
    iget-object v0, p4, Ld51/bb;->CN:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lc61/ck0;

    .line 17
    .line 18
    iget-object v4, p4, Ld51/bb;->CM:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v4, Ljava/util/concurrent/atomic/AtomicReference;

    .line 21
    .line 22
    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/claude/bardhub/BardError; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :catch_0
    move-exception v0

    .line 27
    goto :goto_2

    .line 28
    :cond_0
    iget-object p3, p4, Ld51/bb;->CL:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p3, Lc61/dw;

    .line 31
    .line 32
    iget-object p2, p4, Ld51/bb;->CK:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p2, Ljava/lang/String;

    .line 35
    .line 36
    iget-object p1, p4, Ld51/bb;->CJ:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, Ljava/lang/String;

    .line 39
    .line 40
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-boolean v0, p0, Lcom/anthropic/claude/bardhub/c;->L:Z

    .line 48
    .line 49
    if-nez v0, :cond_6

    .line 50
    .line 51
    iget-object v0, p0, Lcom/anthropic/claude/bardhub/c;->C:Lf15/gb;

    .line 52
    .line 53
    iput-object p1, p4, Ld51/bb;->CJ:Ljava/lang/Object;

    .line 54
    .line 55
    iput-object p2, p4, Ld51/bb;->CK:Ljava/lang/Object;

    .line 56
    .line 57
    iput-object p3, p4, Ld51/bb;->CL:Ljava/lang/Object;

    .line 58
    .line 59
    iput-byte v8, p4, Ld51/bb;->CH:B

    .line 60
    .line 61
    invoke-virtual {v0, p4}, Lf15/gb;->BB(Lp58/f;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    if-eq v3, v6, :cond_2

    .line 66
    .line 67
    :goto_0
    check-cast v3, Ljava/lang/Boolean;

    .line 68
    .line 69
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_6

    .line 74
    .line 75
    new-instance v0, Lc61/ck0;

    .line 76
    .line 77
    iget-object v1, p0, Lcom/anthropic/claude/bardhub/c;->F:Le92/bl;

    .line 78
    .line 79
    invoke-virtual {v1}, Le92/bl;->invoke()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    check-cast v2, Ljava/lang/String;

    .line 84
    .line 85
    move-object v1, p1

    .line 86
    move-object v3, p2

    .line 87
    move-object v4, p3

    .line 88
    const/16 v5, 0x3cc

    .line 89
    .line 90
    invoke-direct/range {v0 .. v5}, Lc61/ck0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc61/dw;I)V

    .line 91
    .line 92
    .line 93
    :try_start_1
    iget-object v4, p0, Lcom/anthropic/claude/bardhub/c;->J:Ljava/util/concurrent/atomic/AtomicReference;

    .line 94
    .line 95
    iget-object v3, p0, Lcom/anthropic/claude/bardhub/c;->B:Ld85/c;

    .line 96
    .line 97
    const/4 v1, 0x0

    .line 98
    iput-object v1, p4, Ld51/bb;->CJ:Ljava/lang/Object;

    .line 99
    .line 100
    iput-object v1, p4, Ld51/bb;->CK:Ljava/lang/Object;

    .line 101
    .line 102
    iput-object v1, p4, Ld51/bb;->CL:Ljava/lang/Object;

    .line 103
    .line 104
    iput-object v4, p4, Ld51/bb;->CM:Ljava/lang/Object;

    .line 105
    .line 106
    iput-object v0, p4, Ld51/bb;->CN:Ljava/lang/Object;

    .line 107
    .line 108
    const/4 v1, 0x2

    .line 109
    iput-byte v1, p4, Ld51/bb;->CH:B

    .line 110
    .line 111
    new-instance v1, Ld85/b;

    .line 112
    .line 113
    invoke-direct {v1, v3, p4, v8}, Ld85/b;-><init>(Ld85/c;Lp58/f;B)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v3, v0, v1}, Ld85/c;->V(Lc61/ck0;Ld85/b;)Ljava/io/Serializable;

    .line 117
    .line 118
    .line 119
    move-result-object v3
    :try_end_1
    .catch Lcom/anthropic/claude/bardhub/BardError; {:try_start_1 .. :try_end_1} :catch_0

    .line 120
    if-ne v3, v6, :cond_3

    .line 121
    .line 122
    :cond_2
    return-object v6

    .line 123
    :cond_3
    :goto_1
    :try_start_2
    new-instance v1, Lp51/k;

    .line 124
    .line 125
    invoke-direct {v1, v0, v3}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v4, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_2
    .catch Lcom/anthropic/claude/bardhub/BardError; {:try_start_2 .. :try_end_2} :catch_0

    .line 129
    .line 130
    .line 131
    return-object v7

    .line 132
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    const/4 v1, 0x0

    .line 137
    if-eqz v0, :cond_4

    .line 138
    .line 139
    invoke-static {v0}, Ld72/pf;->BF(Ljava/lang/Throwable;)Lcom/anthropic/claude/networking/rpc/contract/ConnectException;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    if-eqz v0, :cond_4

    .line 144
    .line 145
    iget-object v1, v0, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;->CF:Li28/b;

    .line 146
    .line 147
    :cond_4
    sget-object v0, Li28/b;->CP:Li28/b;

    .line 148
    .line 149
    const/4 v2, 0x1

    .line 150
    if-eq v1, v0, :cond_5

    .line 151
    .line 152
    sget-object v0, Li28/b;->JZ:Li28/b;

    .line 153
    .line 154
    if-eq v1, v0, :cond_5

    .line 155
    .line 156
    const/4 v2, 0x0

    .line 157
    :cond_5
    iput-boolean v2, p0, Lcom/anthropic/claude/bardhub/c;->L:Z

    .line 158
    .line 159
    :cond_6
    return-object v7
.end method

.method public final B1(Ljava/lang/String;Ljava/lang/String;Ld70/v;)Ljava/lang/Object;
    .locals 11

    sget-object v8, Lp51/b2;->B:Lp51/b2;

    iget-object v3, p3, Ld70/v;->CG:Ljava/lang/Object;

    sget-object v7, Lp59/b;->CF:Lp59/b;

    iget-byte v0, p3, Ld70/v;->CH:B

    const/4 v10, 0x1

    if-eqz v0, :cond_1

    if-eq v0, v10, :cond_0

    iget-object v6, p3, Ld70/v;->CM:Ljava/lang/Object;

    check-cast v6, Lp80/t;

    check-cast v6, Lp80/t;

    iget-object v2, p3, Ld70/v;->CL:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/claude/bardhub/BardError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    goto/16 :goto_2

    :cond_0
    iget-object p2, p3, Ld70/v;->CK:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    iget-object p1, p3, Ld70/v;->CJ:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/bardhub/c;->K:Z

    if-nez v0, :cond_7

    iget-object v0, p0, Lcom/anthropic/claude/bardhub/c;->G:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld85/b0;

    if-eqz v0, :cond_2

    iget-object v0, v0, Ld85/b0;->D:Lp80/t;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Lp80/t;->F()Z

    move-result v0

    if-eq v0, v10, :cond_7

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/bardhub/c;->C:Lf15/gb;

    iput-object p1, p3, Ld70/v;->CJ:Ljava/lang/Object;

    iput-object p2, p3, Ld70/v;->CK:Ljava/lang/Object;

    iput-byte v10, p3, Ld70/v;->CH:B

    invoke-virtual {v0, p3}, Lf15/gb;->BB(Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v7, :cond_3

    :goto_0
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, p0, Lcom/anthropic/claude/bardhub/c;->F:Le92/bl;

    invoke-virtual {v0}, Le92/bl;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iget-object v0, p0, Lcom/anthropic/claude/bardhub/c;->D:Lg62/d;

    invoke-virtual {v0}, Lp80/c;->B()Lp80/g;

    move-result-object v0

    sget-wide v3, Lcom/anthropic/claude/bardhub/c;->M:J

    check-cast v0, Lp80/b;

    invoke-virtual {v0, v3, v4}, Lp80/b;->D7(J)Lp80/g;

    move-result-object v6

    :try_start_1
    iget-object v9, p0, Lcom/anthropic/claude/bardhub/c;->B:Ld85/c;

    new-instance v0, Lc61/ck0;

    move-object v1, p1

    move-object v3, p2

    const/4 v4, 0x0

    const/16 v5, 0x3ec

    invoke-direct/range {v0 .. v5}, Lc61/ck0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc61/dw;I)V

    iput-object v4, p3, Ld70/v;->CJ:Ljava/lang/Object;

    iput-object v4, p3, Ld70/v;->CK:Ljava/lang/Object;

    iput-object v2, p3, Ld70/v;->CL:Ljava/lang/Object;

    iput-object v6, p3, Ld70/v;->CM:Ljava/lang/Object;

    const/4 v1, 0x2

    iput-byte v1, p3, Ld70/v;->CH:B

    new-instance v1, Ld85/b;

    invoke-direct {v1, v9, p3, v10}, Ld85/b;-><init>(Ld85/c;Lp58/f;B)V

    invoke-virtual {v9, v0, v1}, Ld85/c;->V(Lc61/ck0;Ld85/b;)Ljava/io/Serializable;

    move-result-object v3
    :try_end_1
    .catch Lcom/anthropic/claude/bardhub/BardError; {:try_start_1 .. :try_end_1} :catch_0

    if-ne v3, v7, :cond_4

    :cond_3
    return-object v7

    :cond_4
    :goto_1
    :try_start_2
    check-cast v3, Lc61/ck2;

    iget-object v0, p0, Lcom/anthropic/claude/bardhub/c;->G:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v1, Ld85/b0;

    invoke-direct {v1, v2, v3, v6}, Ld85/b0;-><init>(Ljava/lang/String;Lc61/ck2;Lp80/t;)V

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_2
    .catch Lcom/anthropic/claude/bardhub/BardError; {:try_start_2 .. :try_end_2} :catch_0

    return-object v8

    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-static {v0}, Ld72/pf;->BF(Ljava/lang/Throwable;)Lcom/anthropic/claude/networking/rpc/contract/ConnectException;

    move-result-object v0

    if-eqz v0, :cond_5

    iget-object v1, v0, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;->CF:Li28/b;

    :cond_5
    sget-object v0, Li28/b;->CP:Li28/b;

    const/4 v2, 0x1

    if-eq v1, v0, :cond_6

    sget-object v0, Li28/b;->JZ:Li28/b;

    if-eq v1, v0, :cond_6

    const/4 v2, 0x0

    :cond_6
    iput-boolean v2, p0, Lcom/anthropic/claude/bardhub/c;->K:Z

    :cond_7
    return-object v8
.end method

.method public final B3(Lc61/ch6;Ld64/fd;)Ljava/lang/Object;
    .locals 6

    iget-object v4, p2, Ld64/fd;->CG:Ljava/lang/Object;

    iget-boolean v0, p2, Ld64/fd;->CH:Z

    if-eqz v0, :cond_0

    iget-object v3, p2, Ld64/fd;->CJ:Ljava/lang/Object;

    check-cast v3, Lc61/fb6;

    :try_start_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p1, Lc61/ch6;->CK:Lc61/h;

    const-string v1, "Required value was null."

    const/4 v2, 0x0

    if-eqz v0, :cond_b

    iget-object v5, v0, Lc61/h;->CL:Ljava/lang/String;

    iget-object v4, v0, Lc61/h;->CK:Lc61/cc0;

    if-eqz v4, :cond_a

    :try_start_1
    iget-object v0, p1, Lc61/ch6;->CL:Lc61/d46;

    if-eqz v0, :cond_1

    invoke-virtual {p0, v0, v4}, Lcom/anthropic/claude/bardhub/c;->J(Lc61/d46;Lc61/cc0;)Lc61/fb6;

    move-result-object v3

    if-nez v3, :cond_2

    :cond_1
    iget-object p1, p1, Lc61/ch6;->CN:Lc61/d08;

    const/4 v3, 0x0

    if-eqz p1, :cond_2

    invoke-virtual {p0, p1, v5, v4}, Lcom/anthropic/claude/bardhub/c;->D(Lc61/d08;Ljava/lang/String;Lc61/cc0;)Lc61/fb6;

    move-result-object v3

    :cond_2
    if-eqz v3, :cond_9

    invoke-static {v3}, Lcom/anthropic/claude/bardhub/c;->W(Lc61/fb6;)Z

    move-result v0

    if-eqz v0, :cond_3

    const/4 v3, 0x0

    :cond_3
    if-eqz v3, :cond_9

    iget-object p0, p0, Lcom/anthropic/claude/bardhub/c;->C:Lf15/gb;

    invoke-static {v3}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iput-object v3, p2, Ld64/fd;->CJ:Ljava/lang/Object;

    const/4 v1, 0x1

    iput-boolean v1, p2, Ld64/fd;->CH:Z

    invoke-virtual {p0, v5, v0, p2}, Lf15/gb;->C4(Ljava/lang/String;Ljava/util/List;Lp58/f;)Ljava/lang/Object;

    move-result-object v4
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v4, v0, :cond_4

    return-object v0

    :cond_4
    :goto_0
    :try_start_2
    instance-of v0, v4, Ld85/s;

    if-eqz v0, :cond_5

    check-cast v4, Ld85/s;

    goto :goto_1

    :cond_5
    const/4 v4, 0x0

    :goto_1
    if-eqz v4, :cond_7

    iget-object p0, v4, Ld85/s;->B:Ljava/util/List;

    if-eqz p0, :cond_7

    new-instance p1, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {p0, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc61/bf7;

    iget-object v0, v0, Lc61/bf7;->CJ:Lc61/fb6;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_6
    invoke-static {v3}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    if-nez v0, :cond_8

    :cond_7
    const/4 p0, 0x0

    :cond_8
    if-eqz p0, :cond_9

    return-object p0

    :catch_0
    :cond_9
    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    return-object v0

    :catch_1
    move-exception v0

    throw v0

    :cond_a
    invoke-static {v1}, Lp99/d;->Q(Ljava/lang/String;)V

    return-object v2

    :cond_b
    invoke-static {v1}, Lp99/d;->Q(Ljava/lang/String;)V

    return-object v2
.end method

.method public final C(Lc61/br0;Lp58/f;)Ljava/lang/Object;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/bardhub/c;->B:Ld85/c;

    invoke-virtual {p0, p1, p2}, Ld85/c;->C(Lc61/br0;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final D(Lc61/d08;Ljava/lang/String;Lc61/cc0;)Lc61/fb6;
    .locals 12

    .line 1
    iget-object v3, p0, Lcom/anthropic/claude/bardhub/c;->J:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lp51/k;

    .line 8
    .line 9
    if-eqz p0, :cond_5

    .line 10
    .line 11
    iget-object v4, p0, Lp51/k;->CF:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v4, Lc61/ck0;

    .line 14
    .line 15
    iget-object v5, p0, Lp51/k;->CG:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v5, Lc61/ck2;

    .line 18
    .line 19
    iget-object v7, v4, Lc61/ck0;->CP:Lc61/dw;

    .line 20
    .line 21
    if-eqz v7, :cond_5

    .line 22
    .line 23
    new-instance v6, Lc61/cc0;

    .line 24
    .line 25
    iget-object v0, v4, Lc61/ck0;->CN:Ljava/lang/String;

    .line 26
    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    const-string v0, ""

    .line 30
    .line 31
    :cond_0
    iget-wide v1, v7, Lc61/dw;->CL:J

    .line 32
    .line 33
    invoke-direct {v6, v0, v1, v2}, Lc61/cc0;-><init>(Ljava/lang/String;J)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v6, p3}, Lc61/cc0;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result p3

    .line 40
    if-eqz p3, :cond_5

    .line 41
    .line 42
    :cond_1
    const/4 v0, 0x0

    .line 43
    invoke-virtual {v3, p0, v0}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    iget-object v0, v5, Lc61/ck2;->CL:Ljava/lang/String;

    .line 50
    .line 51
    invoke-static {v0, p2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    if-eqz p2, :cond_5

    .line 56
    .line 57
    iget-object v0, v5, Lc61/ck2;->CP:Ljava/util/List;

    .line 58
    .line 59
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    :cond_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    const/4 v8, 0x0

    .line 68
    if-eqz v0, :cond_3

    .line 69
    .line 70
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    move-object v0, v8

    .line 75
    check-cast v0, Lc61/ck4;

    .line 76
    .line 77
    iget-object v2, v0, Lc61/ck4;->CJ:Ljava/lang/String;

    .line 78
    .line 79
    new-instance v9, Lc61/d08;

    .line 80
    .line 81
    iget-object v11, v7, Lc61/dw;->CJ:Ljava/lang/String;

    .line 82
    .line 83
    new-instance v10, Lc61/bm6;

    .line 84
    .line 85
    new-instance v0, Lc61/bq8;

    .line 86
    .line 87
    const-string v1, "decision"

    .line 88
    .line 89
    const/4 v3, 0x0

    .line 90
    const/4 v4, 0x0

    .line 91
    const/16 v5, 0x3c

    .line 92
    .line 93
    invoke-direct/range {v0 .. v5}, Lc61/bq8;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lc61/dv0;I)V

    .line 94
    .line 95
    .line 96
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    iget-object v2, v7, Lc61/dw;->CK:Ljava/lang/String;

    .line 101
    .line 102
    move-object v0, v10

    .line 103
    const/4 v5, 0x0

    .line 104
    const/16 v6, 0x3fc

    .line 105
    .line 106
    invoke-direct/range {v0 .. v6}, Lc61/bm6;-><init>(Ljava/util/List;Ljava/lang/String;Lc61/bm5;Lc61/bm3;Lc61/bm0;I)V

    .line 107
    .line 108
    .line 109
    iget-object v0, v7, Lc61/dw;->CK:Ljava/lang/String;

    .line 110
    .line 111
    invoke-direct {v9, v11, v10, v0}, Lc61/d08;-><init>(Ljava/lang/String;Lc61/bm6;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v9, p1}, Lc61/d08;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-eqz v0, :cond_2

    .line 119
    .line 120
    :cond_3
    check-cast v8, Lc61/ck4;

    .line 121
    .line 122
    if-eqz v8, :cond_5

    .line 123
    .line 124
    iget-object v0, v8, Lc61/ck4;->CK:Lc61/fb6;

    .line 125
    .line 126
    if-eqz v0, :cond_5

    .line 127
    .line 128
    iget-object v1, v0, Lc61/fb6;->CK:Ljava/lang/String;

    .line 129
    .line 130
    const-string v2, "control_response"

    .line 131
    .line 132
    invoke-static {v1, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-eqz v1, :cond_5

    .line 137
    .line 138
    return-object v0

    .line 139
    :cond_4
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    if-eq v0, p0, :cond_1

    .line 144
    .line 145
    :cond_5
    const/4 v0, 0x0

    .line 146
    return-object v0
.end method

.method public final F(Lc61/cq4;Lp58/f;)Ljava/lang/Object;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/bardhub/c;->B:Ld85/c;

    invoke-virtual {p0, p1, p2}, Ld85/c;->F(Lc61/cq4;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final G(Lc61/d34;Lf41/kp;)Ljava/lang/Object;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/bardhub/c;->B:Ld85/c;

    invoke-virtual {p0, p1, p2}, Ld85/c;->G(Lc61/d34;Lf41/kp;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final H(Lc61/ch6;Ljava/util/Map;Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Ld85/b1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p3, v1}, Ld85/b1;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, p2, v0}, Lcom/anthropic/claude/bardhub/c;->Z(Lc61/ch6;Ljava/util/Map;Ld85/b1;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final J(Lc61/d46;Lc61/cc0;)Lc61/fb6;
    .locals 12

    iget-object v4, p0, Lcom/anthropic/claude/bardhub/c;->H:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ld85/b0;

    const/4 v6, 0x0

    if-eqz v3, :cond_3

    iget-object v0, v3, Ld85/b0;->B:Ljava/lang/String;

    iget-object v1, p1, Lc61/d46;->CK:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v11, 0x0

    if-eqz v0, :cond_2

    :cond_0
    invoke-virtual {v4, v3, v6}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, v3, Ld85/b0;->D:Lp80/t;

    invoke-interface {v0}, Lp80/t;->F()Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_1
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v3, :cond_0

    :cond_2
    const/4 v3, 0x0

    :goto_0
    if-eqz v3, :cond_3

    iget-object v3, v3, Ld85/b0;->C:Lc61/ck2;

    iget-object p0, p0, Lcom/anthropic/claude/bardhub/c;->C:Lf15/gb;

    iget-object v0, p0, Lf15/gb;->CF:Ljava/lang/Object;

    check-cast v0, Lo98/d;

    invoke-static {p1, p2, v3}, Lf78/bg;->B(Lc61/d46;Lc61/cc0;Lc61/ck2;)Lq14/b4;

    move-result-object p1

    if-eqz p1, :cond_3

    iget-object v0, v0, Lo98/d;->CF:Ljava/lang/Object;

    check-cast v0, Lf78/b0;

    invoke-interface {v0, p1}, Lf78/b0;->C(Lq14/b4;)[B

    move-result-object v8

    if-eqz v8, :cond_3

    new-instance v6, Lc61/fb6;

    iget-object v7, v3, Lc61/ck2;->CK:Ljava/lang/String;

    array-length v10, v8

    array-length v0, v8

    int-to-long v0, v0

    int-to-long v4, v10

    const-wide/16 v2, 0x0

    invoke-static/range {v0 .. v5}, Lm90/jk;->BL(JJJ)V

    new-instance v9, Lq41/p;

    invoke-static {v8, v11, v10}, Lp52/t;->BN([BII)[B

    move-result-object v0

    invoke-direct {v9, v0}, Lq41/p;-><init>([B)V

    const-string v8, "user"

    const/4 v10, 0x0

    const/16 v11, 0x18

    invoke-direct/range {v6 .. v11}, Lc61/fb6;-><init>(Ljava/lang/String;Ljava/lang/String;Lq41/p;Lq41/p;I)V

    :cond_3
    return-object v6
.end method

.method public final K(Lc61/cr0;Lp58/f;)Ljava/lang/Object;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/bardhub/c;->B:Ld85/c;

    invoke-virtual {p0, p1, p2}, Ld85/c;->K(Lc61/cr0;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final L(Lc61/cx4;Lg51/l;)Ljava/lang/Object;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/bardhub/c;->B:Ld85/c;

    invoke-virtual {p0, p1, p2}, Ld85/c;->L(Lc61/cx4;Lg51/l;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final N(Lc61/ch6;Ljava/util/Map;Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Ld70/bg;

    const/16 v1, 0x19

    invoke-direct {v0, p0, p3, v1}, Ld70/bg;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, p2, v0}, Lcom/anthropic/claude/bardhub/c;->X(Lc61/ch6;Ljava/util/Map;Ld70/bg;)Ljava/io/Serializable;

    move-result-object v0

    return-object v0
.end method

.method public final P()Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/bardhub/c;->G:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld85/b0;

    if-eqz v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/bardhub/c;->H:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    iget-object v0, v0, Ld85/b0;->B:Ljava/lang/String;

    return-object v0

    :cond_0
    return-object v1
.end method

.method public final Q(Ljava/lang/String;Ljava/lang/String;Le77/t;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Ld70/v;

    const/4 v1, 0x2

    invoke-direct {v0, p0, p3, v1}, Ld70/v;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, p2, v0}, Lcom/anthropic/claude/bardhub/c;->B1(Ljava/lang/String;Ljava/lang/String;Ld70/v;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final R(Ljava/lang/String;Ljava/lang/String;Lc61/dw;Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Ld51/bb;

    const/4 v1, 0x5

    invoke-direct {v0, p0, p4, v1}, Ld51/bb;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/anthropic/claude/bardhub/c;->B0(Ljava/lang/String;Ljava/lang/String;Lc61/dw;Ld51/bb;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final S(Lc61/cr6;Lp58/f;)Ljava/lang/Object;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/bardhub/c;->B:Ld85/c;

    invoke-virtual {p0, p1, p2}, Ld85/c;->S(Lc61/cr6;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final T(Ld85/q;Ld64/fd;)V
    .locals 3

    iget-object v0, p2, Ld64/fd;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Ld64/fd;->CH:Z

    if-nez v0, :cond_0

    new-instance v0, Ld50/dq;

    const/16 v1, 0x8

    invoke-direct {v0, p0, p1, v1}, Ld50/dq;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object p1, p2, Ld64/fd;->CJ:Ljava/lang/Object;

    const/4 v1, 0x1

    iput-boolean v1, p2, Ld64/fd;->CH:Z

    new-instance v1, Lc67/bq;

    const/16 v2, 0x18

    invoke-direct {v1, p0, p2, v2}, Lc67/bq;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-static {v0, v1}, Lcom/anthropic/claude/bardhub/c;->B2(Lp69/g;Lc67/bq;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_1

    return-void

    :cond_0
    iget-object p1, p2, Ld64/fd;->CJ:Ljava/lang/Object;

    check-cast p1, Ld85/q;

    :cond_1
    new-instance v0, Lcom/anthropic/claude/bardhub/BardError$Terminal;

    new-instance v1, Lcom/anthropic/claude/bardhub/DeviceSigningGaveUp;

    invoke-direct {v1, p1}, Lcom/anthropic/claude/bardhub/DeviceSigningGaveUp;-><init>(Ld85/q;)V

    invoke-direct {v0, v1}, Lcom/anthropic/claude/bardhub/BardError$Terminal;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public final V(Ld85/q;Lp58/f;)V
    .locals 2

    new-instance v0, Ld64/fd;

    const/16 v1, 0xc

    invoke-direct {v0, p0, p2, v1}, Ld64/fd;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/bardhub/c;->T(Ld85/q;Ld64/fd;)V

    return-void
.end method

.method public final X(Lc61/ch6;Ljava/util/Map;Ld70/bg;)Ljava/io/Serializable;
    .locals 2

    iget-object v1, p3, Ld70/bg;->CG:Ljava/lang/Object;

    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p3, Ld70/bg;->CH:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p3, Ld70/bg;->CH:Z

    invoke-virtual {p0, p1, p2, p3}, Lcom/anthropic/claude/bardhub/c;->H(Lc61/ch6;Ljava/util/Map;Lp58/f;)Ljava/lang/Object;

    move-result-object v1

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v1, v0, :cond_0

    return-object v0

    :cond_0
    check-cast v1, Lc61/ch8;

    iget-object v0, v1, Lc61/ch8;->CK:Lc61/cb6;

    return-object v0
.end method

.method public final Z(Lc61/ch6;Ljava/util/Map;Ld85/b1;)Ljava/lang/Object;
    .locals 27

    move-object/from16 v11, p1

    move-object/from16 v14, p2

    move-object/from16 v8, p3

    iget-object v3, v8, Ld85/b1;->CH:Ljava/lang/Object;

    iget-byte v0, v8, Ld85/b1;->CL:B

    move-object/from16 v10, p0

    iget-object v1, v10, Lcom/anthropic/claude/bardhub/c;->C:Lf15/gb;

    move-object/from16 v26, v1

    iget-object v6, v10, Lcom/anthropic/claude/bardhub/c;->B:Ld85/c;

    sget-object v13, Lp59/b;->CF:Lp59/b;

    const/4 v7, 0x0

    const/16 v18, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v0, v8, Ld85/b1;->K0:Ljava/lang/Object;

    check-cast v0, Lc61/bf4;

    check-cast v0, Ljava/lang/String;

    iget-object v4, v8, Ld85/b1;->JX:Ljava/lang/Object;

    check-cast v4, Lc61/ch8;

    iget-object v0, v8, Ld85/b1;->CN:Ljava/lang/Object;

    check-cast v0, Ljava/util/Map;

    check-cast v0, Ljava/util/Map;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_5

    :pswitch_0
    iget v9, v8, Ld85/b1;->CG:I

    iget-object v0, v8, Ld85/b1;->K0:Ljava/lang/Object;

    check-cast v0, Lc61/bf4;

    check-cast v0, Ljava/lang/String;

    iget-object v15, v8, Ld85/b1;->CJ:Ljava/lang/String;

    iget-object v4, v8, Ld85/b1;->JX:Ljava/lang/Object;

    check-cast v4, Lc61/ch8;

    iget-object v0, v8, Ld85/b1;->CN:Ljava/lang/Object;

    check-cast v0, Ljava/util/Map;

    check-cast v0, Ljava/util/Map;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_4

    :pswitch_1
    iget v9, v8, Ld85/b1;->CG:I

    iget-object v0, v8, Ld85/b1;->JZ:Ljava/lang/Object;

    check-cast v0, Lc61/ch8;

    check-cast v0, Ljava/util/List;

    iget-object v15, v8, Ld85/b1;->CJ:Ljava/lang/String;

    iget-object v12, v8, Ld85/b1;->CP:Ljava/lang/Object;

    check-cast v12, Lc61/h;

    iget-object v14, v8, Ld85/b1;->CN:Ljava/lang/Object;

    check-cast v14, Ljava/util/Map;

    check-cast v14, Ljava/util/Map;

    iget-object v11, v8, Ld85/b1;->CM:Ljava/lang/Object;

    check-cast v11, Lc61/ch6;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_a

    :pswitch_2
    iget-object v0, v8, Ld85/b1;->JZ:Ljava/lang/Object;

    check-cast v0, Lc61/ch8;

    iget-object v1, v8, Ld85/b1;->CN:Ljava/lang/Object;

    check-cast v1, Ljava/util/Map;

    check-cast v1, Ljava/util/Map;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    return-object v0

    :pswitch_3
    iget-object v0, v8, Ld85/b1;->CN:Ljava/lang/Object;

    check-cast v0, Ljava/util/Map;

    check-cast v0, Ljava/util/Map;

    invoke-static {v3}, Le8/l;->B1(Ljava/lang/Object;)Lkotlin/KotlinNothingValueException;

    move-result-object v0

    throw v0

    :pswitch_4
    iget v9, v8, Ld85/b1;->CG:I

    iget-object v15, v8, Ld85/b1;->K1:Ljava/lang/Object;

    check-cast v15, Ld85/t;

    iget-object v0, v8, Ld85/b1;->CN:Ljava/lang/Object;

    check-cast v0, Ljava/util/Map;

    check-cast v0, Ljava/util/Map;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_b

    :pswitch_5
    iget-object v0, v8, Ld85/b1;->CN:Ljava/lang/Object;

    check-cast v0, Ljava/util/Map;

    check-cast v0, Ljava/util/Map;

    invoke-static {v3}, Le8/l;->B1(Ljava/lang/Object;)Lkotlin/KotlinNothingValueException;

    move-result-object v0

    throw v0

    :pswitch_6
    iget v9, v8, Ld85/b1;->CG:I

    iget-object v5, v8, Ld85/b1;->K0:Ljava/lang/Object;

    check-cast v5, Lc61/bf4;

    iget-object v12, v8, Ld85/b1;->CP:Ljava/lang/Object;

    check-cast v12, Lc61/h;

    iget-object v14, v8, Ld85/b1;->CN:Ljava/lang/Object;

    check-cast v14, Ljava/util/Map;

    check-cast v14, Ljava/util/Map;

    iget-object v11, v8, Ld85/b1;->CM:Ljava/lang/Object;

    check-cast v11, Lc61/ch6;

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_6

    :catch_0
    move-exception v0

    goto/16 :goto_7

    :pswitch_7
    iget-object v0, v8, Ld85/b1;->CN:Ljava/lang/Object;

    check-cast v0, Ljava/util/Map;

    check-cast v0, Ljava/util/Map;

    invoke-static {v3}, Le8/l;->B1(Ljava/lang/Object;)Lkotlin/KotlinNothingValueException;

    move-result-object v0

    throw v0

    :pswitch_8
    iget-object v0, v8, Ld85/b1;->CN:Ljava/lang/Object;

    check-cast v0, Ljava/util/Map;

    check-cast v0, Ljava/util/Map;

    invoke-static {v3}, Le8/l;->B1(Ljava/lang/Object;)Lkotlin/KotlinNothingValueException;

    move-result-object v0

    throw v0

    :pswitch_9
    iget-object v0, v8, Ld85/b1;->CN:Ljava/lang/Object;

    check-cast v0, Ljava/util/Map;

    check-cast v0, Ljava/util/Map;

    invoke-static {v3}, Le8/l;->B1(Ljava/lang/Object;)Lkotlin/KotlinNothingValueException;

    move-result-object v0

    throw v0

    :pswitch_a
    iget-object v0, v8, Ld85/b1;->CN:Ljava/lang/Object;

    check-cast v0, Ljava/util/Map;

    check-cast v0, Ljava/util/Map;

    invoke-static {v3}, Le8/l;->B1(Ljava/lang/Object;)Lkotlin/KotlinNothingValueException;

    move-result-object v0

    throw v0

    :pswitch_b
    iget-object v0, v8, Ld85/b1;->CN:Ljava/lang/Object;

    check-cast v0, Ljava/util/Map;

    check-cast v0, Ljava/util/Map;

    invoke-static {v3}, Le8/l;->B1(Ljava/lang/Object;)Lkotlin/KotlinNothingValueException;

    move-result-object v0

    throw v0

    :pswitch_c
    iget-object v5, v8, Ld85/b1;->CK:Ljava/lang/Object;

    check-cast v5, Ljava/util/List;

    iget-object v12, v8, Ld85/b1;->CP:Ljava/lang/Object;

    check-cast v12, Lc61/h;

    iget-object v14, v8, Ld85/b1;->CN:Ljava/lang/Object;

    check-cast v14, Ljava/util/Map;

    check-cast v14, Ljava/util/Map;

    iget-object v11, v8, Ld85/b1;->CM:Ljava/lang/Object;

    check-cast v11, Lc61/ch6;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_2

    :pswitch_d
    iget-object v12, v8, Ld85/b1;->CP:Ljava/lang/Object;

    check-cast v12, Lc61/h;

    iget-object v14, v8, Ld85/b1;->CN:Ljava/lang/Object;

    check-cast v14, Ljava/util/Map;

    check-cast v14, Ljava/util/Map;

    iget-object v11, v8, Ld85/b1;->CM:Ljava/lang/Object;

    check-cast v11, Lc61/ch6;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_1

    :pswitch_e
    iget-object v0, v8, Ld85/b1;->CN:Ljava/lang/Object;

    check-cast v0, Ljava/util/Map;

    check-cast v0, Ljava/util/Map;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    return-object v3

    :pswitch_f
    iget-object v12, v8, Ld85/b1;->CP:Ljava/lang/Object;

    check-cast v12, Lc61/h;

    iget-object v14, v8, Ld85/b1;->CN:Ljava/lang/Object;

    check-cast v14, Ljava/util/Map;

    check-cast v14, Ljava/util/Map;

    iget-object v11, v8, Ld85/b1;->CM:Ljava/lang/Object;

    check-cast v11, Lc61/ch6;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_0

    :pswitch_10
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v12, v11, Lc61/ch6;->CK:Lc61/h;

    const/4 v0, 0x0

    if-eqz v12, :cond_0

    iget-object v0, v12, Lc61/h;->CK:Lc61/cc0;

    :cond_0
    if-eqz v0, :cond_18

    iput-object v11, v8, Ld85/b1;->CM:Ljava/lang/Object;

    move-object v0, v14

    check-cast v0, Ljava/util/Map;

    iput-object v0, v8, Ld85/b1;->CN:Ljava/lang/Object;

    iput-object v12, v8, Ld85/b1;->CP:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-byte v0, v8, Ld85/b1;->CL:B

    invoke-virtual {v1, v8}, Lf15/gb;->BB(Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v13, :cond_19

    :goto_0
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_18

    iput-object v11, v8, Ld85/b1;->CM:Ljava/lang/Object;

    move-object v0, v14

    check-cast v0, Ljava/util/Map;

    iput-object v0, v8, Ld85/b1;->CN:Ljava/lang/Object;

    iput-object v12, v8, Ld85/b1;->CP:Ljava/lang/Object;

    const/4 v0, 0x3

    iput-byte v0, v8, Ld85/b1;->CL:B

    new-instance v0, Ld64/fd;

    const/16 v1, 0xd

    invoke-direct {v0, v10, v8, v1}, Ld64/fd;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v10, v11, v0}, Lcom/anthropic/claude/bardhub/c;->B3(Lc61/ch6;Ld64/fd;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v13, :cond_19

    :goto_1
    move-object v5, v3

    check-cast v5, Ljava/util/List;

    new-instance v19, Lc61/bf8;

    move-object/from16 v0, v19

    const/16 v1, 0x7e

    invoke-direct {v0, v1, v5}, Lc61/bf8;-><init>(ILjava/util/List;)V

    move-object v15, v12

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v20, 0x0

    const v23, 0x3feffff

    invoke-static/range {v15 .. v23}, Lc61/h;->L(Lc61/h;Lc61/cc0;Lc61/g1;Ljava/lang/String;Lc61/bf8;ZLjava/lang/String;Lc61/bt2;I)Lc61/h;

    move-result-object v16

    move-object v15, v11

    const/16 v19, 0x0

    const/16 v23, -0x2

    const v24, 0x7ffffff

    invoke-static/range {v15 .. v24}, Lc61/ch6;->L(Lc61/ch6;Lc61/h;Lc61/d46;Lc61/f64;Lc61/cm0;Lc61/b20;Lc61/t8;Lc61/mj;II)Lc61/ch6;

    move-result-object v3

    iput-object v11, v8, Ld85/b1;->CM:Ljava/lang/Object;

    move-object v0, v14

    check-cast v0, Ljava/util/Map;

    iput-object v0, v8, Ld85/b1;->CN:Ljava/lang/Object;

    iput-object v12, v8, Ld85/b1;->CP:Ljava/lang/Object;

    iput-object v5, v8, Ld85/b1;->CK:Ljava/lang/Object;

    const/4 v0, 0x4

    iput-byte v0, v8, Ld85/b1;->CL:B

    invoke-virtual {v6, v3, v14, v8}, Ld85/c;->H(Lc61/ch6;Ljava/util/Map;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v13, :cond_19

    :goto_2
    move-object v4, v3

    check-cast v4, Lc61/ch8;

    invoke-static {v5}, Lp52/b2;->C3(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc61/bf7;

    const/4 v15, 0x0

    if-eqz v0, :cond_1

    iget-object v15, v0, Lc61/bf7;->CK:Ljava/lang/String;

    :cond_1
    const/4 v9, 0x0

    :goto_3
    iget-object v5, v4, Lc61/ch8;->CL:Lc61/bf4;

    const/16 v1, 0x10

    if-nez v5, :cond_4

    if-eqz v15, :cond_2

    iget-object v0, v4, Lc61/ch8;->CK:Lc61/cb6;

    if-eqz v0, :cond_2

    iget-object v0, v0, Lc61/cb6;->CL:Lc61/cb8;

    if-eqz v0, :cond_2

    iget-object v0, v0, Lc61/cb8;->CK:Lc61/dt2;

    if-eqz v0, :cond_2

    iget-object v0, v0, Lc61/dt2;->CK:Ljava/lang/String;

    if-eqz v0, :cond_2

    new-instance v3, Ld50/dq;

    const/16 v2, 0x9

    invoke-direct {v3, v10, v0, v2}, Ld50/dq;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v7, v8, Ld85/b1;->CM:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CN:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CP:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CK:Ljava/lang/Object;

    iput-object v4, v8, Ld85/b1;->JX:Ljava/lang/Object;

    iput-object v15, v8, Ld85/b1;->CJ:Ljava/lang/String;

    iput-object v7, v8, Ld85/b1;->K0:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->K1:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JZ:Ljava/lang/Object;

    iput v9, v8, Ld85/b1;->CG:I

    iput-byte v1, v8, Ld85/b1;->CL:B

    new-instance v0, Lc67/bq;

    const/16 v1, 0x18

    invoke-direct {v0, v10, v8, v1}, Lc67/bq;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-static {v3, v0}, Lcom/anthropic/claude/bardhub/c;->B2(Lp69/g;Lc67/bq;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v13, :cond_19

    :cond_2
    :goto_4
    iget-object v0, v4, Lc61/ch8;->CM:Lc61/bg0;

    if-eqz v0, :cond_3

    iget-boolean v0, v0, Lc61/bg0;->CJ:Z

    const/4 v1, 0x1

    if-ne v0, v1, :cond_3

    if-eqz v15, :cond_3

    new-instance v3, Lc62/b6;

    const/16 v0, 0x17

    invoke-direct {v3, v10, v15, v0}, Lc62/b6;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v7, v8, Ld85/b1;->CM:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CN:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CP:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CK:Ljava/lang/Object;

    iput-object v4, v8, Ld85/b1;->JX:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CJ:Ljava/lang/String;

    iput-object v7, v8, Ld85/b1;->K0:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->K1:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JZ:Ljava/lang/Object;

    iput v9, v8, Ld85/b1;->CG:I

    const/16 v0, 0x11

    iput-byte v0, v8, Ld85/b1;->CL:B

    new-instance v0, Lc67/bq;

    const/16 v1, 0x18

    invoke-direct {v0, v10, v8, v1}, Lc67/bq;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-static {v3, v0}, Lcom/anthropic/claude/bardhub/c;->B2(Lp69/g;Lc67/bq;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v13, :cond_19

    :cond_3
    :goto_5
    return-object v4

    :cond_4
    iget-object v4, v5, Lc61/bf4;->CK:Ljava/lang/String;

    iget-object v3, v5, Lc61/bf4;->CL:Ljava/util/List;

    const/4 v0, 0x3

    if-ne v9, v0, :cond_5

    new-instance v3, Ld85/n;

    invoke-direct {v3, v9}, Ld85/n;-><init>(I)V

    iput-object v7, v8, Ld85/b1;->CM:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CN:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CP:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CK:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JX:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CJ:Ljava/lang/String;

    iput-object v7, v8, Ld85/b1;->K0:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->K1:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JZ:Ljava/lang/Object;

    iput v9, v8, Ld85/b1;->CG:I

    const/4 v0, 0x5

    iput-byte v0, v8, Ld85/b1;->CL:B

    invoke-virtual {v10, v3, v8}, Lcom/anthropic/claude/bardhub/c;->V(Ld85/q;Lp58/f;)V

    return-object v13

    :cond_5
    iget-object v0, v12, Lc61/h;->CL:Ljava/lang/String;

    invoke-static {v4, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    iput-object v7, v8, Ld85/b1;->CM:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CN:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CP:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CK:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JX:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CJ:Ljava/lang/String;

    iput-object v7, v8, Ld85/b1;->K0:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->K1:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JZ:Ljava/lang/Object;

    iput v9, v8, Ld85/b1;->CG:I

    const/4 v0, 0x6

    iput-byte v0, v8, Ld85/b1;->CL:B

    sget-object v0, Ld85/j;->CH:Ld85/j;

    invoke-virtual {v10, v0, v8}, Lcom/anthropic/claude/bardhub/c;->V(Ld85/q;Lp58/f;)V

    return-object v13

    :cond_6
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v0

    if-le v0, v1, :cond_7

    new-instance v4, Ld85/h;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v0

    invoke-direct {v4, v0}, Ld85/h;-><init>(I)V

    iput-object v7, v8, Ld85/b1;->CM:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CN:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CP:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CK:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JX:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CJ:Ljava/lang/String;

    iput-object v7, v8, Ld85/b1;->K0:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->K1:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JZ:Ljava/lang/Object;

    iput v9, v8, Ld85/b1;->CG:I

    const/4 v0, 0x7

    iput-byte v0, v8, Ld85/b1;->CL:B

    invoke-virtual {v10, v4, v8}, Lcom/anthropic/claude/bardhub/c;->V(Ld85/q;Lp58/f;)V

    return-object v13

    :cond_7
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_17

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_9

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_8
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc61/fb6;

    invoke-static {v0}, Lcom/anthropic/claude/bardhub/c;->W(Lc61/fb6;)Z

    move-result v0

    if-eqz v0, :cond_8

    goto/16 :goto_c

    :cond_9
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_c

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_a
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc61/fb6;

    sget-object v1, Ld85/f;->B:Ljava/util/Set;

    iget-object v2, v0, Lc61/fb6;->CK:Ljava/lang/String;

    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_b

    iget-object v0, v0, Lc61/fb6;->CK:Ljava/lang/String;

    const-string v1, "control_cancel_request"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    iget-object v0, v11, Lc61/ch6;->KH:Lc61/dh;

    if-nez v0, :cond_a

    :cond_b
    iput-object v7, v8, Ld85/b1;->CM:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CN:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CP:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CK:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JX:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CJ:Ljava/lang/String;

    iput-object v7, v8, Ld85/b1;->K0:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->K1:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JZ:Ljava/lang/Object;

    iput v9, v8, Ld85/b1;->CG:I

    const/16 v0, 0x9

    iput-byte v0, v8, Ld85/b1;->CL:B

    sget-object v0, Ld85/p;->CH:Ld85/p;

    invoke-virtual {v10, v0, v8}, Lcom/anthropic/claude/bardhub/c;->V(Ld85/q;Lp58/f;)V

    return-object v13

    :cond_c
    :try_start_1
    iput-object v11, v8, Ld85/b1;->CM:Ljava/lang/Object;

    move-object v0, v14

    check-cast v0, Ljava/util/Map;

    iput-object v0, v8, Ld85/b1;->CN:Ljava/lang/Object;

    iput-object v12, v8, Ld85/b1;->CP:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CK:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JX:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CJ:Ljava/lang/String;

    iput-object v5, v8, Ld85/b1;->K0:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->K1:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JZ:Ljava/lang/Object;

    iput v9, v8, Ld85/b1;->CG:I

    const/16 v0, 0xa

    iput-byte v0, v8, Ld85/b1;->CL:B

    move-object/from16 v0, v26

    invoke-virtual {v0, v4, v3, v8}, Lf15/gb;->C4(Ljava/lang/String;Ljava/util/List;Lp58/f;)Ljava/lang/Object;

    move-result-object v3
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    if-eq v3, v13, :cond_19

    :goto_6
    move-object v15, v3

    :try_start_2
    check-cast v15, Ld85/t;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_8

    :catch_1
    move-exception v0

    goto :goto_7

    :catch_2
    move-exception v0

    :goto_7
    new-instance v15, Ld85/r;

    invoke-direct {v15, v0, v7}, Ld85/r;-><init>(Ljava/lang/Throwable;Z)V

    :goto_8
    if-eqz v15, :cond_16

    instance-of v0, v15, Ld85/s;

    move-object/from16 v16, v12

    const/16 v19, 0x0

    const/16 v23, 0x0

    const v24, 0x3feffff

    const v25, 0x7ffffff

    if-eqz v0, :cond_11

    check-cast v15, Ld85/s;

    iget-object v3, v15, Ld85/s;->B:Ljava/util/List;

    new-instance v4, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v3, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v4, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :goto_9
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc61/bf7;

    iget-object v0, v0, Lc61/bf7;->CJ:Lc61/fb6;

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_d
    iget-object v0, v5, Lc61/bf4;->CL:Ljava/util/List;

    invoke-virtual {v4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e

    const/4 v3, 0x0

    :cond_e
    if-nez v3, :cond_f

    iput-object v7, v8, Ld85/b1;->CM:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CN:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CP:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CK:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JX:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CJ:Ljava/lang/String;

    iput-object v7, v8, Ld85/b1;->K0:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->K1:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JZ:Ljava/lang/Object;

    iput v9, v8, Ld85/b1;->CG:I

    const/16 v0, 0xb

    iput-byte v0, v8, Ld85/b1;->CL:B

    sget-object v0, Ld85/l;->CH:Ld85/l;

    invoke-virtual {v10, v0, v8}, Lcom/anthropic/claude/bardhub/c;->V(Ld85/q;Lp58/f;)V

    return-object v13

    :cond_f
    invoke-static {v3}, Lp52/b2;->C3(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc61/bf7;

    const/4 v15, 0x0

    if-eqz v0, :cond_10

    iget-object v15, v0, Lc61/bf7;->CK:Ljava/lang/String;

    :cond_10
    new-instance v20, Lc61/bf8;

    move-object/from16 v0, v20

    const/16 v1, 0x7e

    invoke-direct {v0, v1, v3}, Lc61/bf8;-><init>(ILjava/util/List;)V

    const/16 v17, 0x0

    invoke-static/range {v16 .. v24}, Lc61/h;->L(Lc61/h;Lc61/cc0;Lc61/g1;Ljava/lang/String;Lc61/bf8;ZLjava/lang/String;Lc61/bt2;I)Lc61/h;

    move-result-object v17

    move-object/from16 v16, v11

    const/16 v20, 0x0

    const/16 v24, -0x2

    invoke-static/range {v16 .. v25}, Lc61/ch6;->L(Lc61/ch6;Lc61/h;Lc61/d46;Lc61/f64;Lc61/cm0;Lc61/b20;Lc61/t8;Lc61/mj;II)Lc61/ch6;

    move-result-object v3

    iput-object v11, v8, Ld85/b1;->CM:Ljava/lang/Object;

    move-object v0, v14

    check-cast v0, Ljava/util/Map;

    iput-object v0, v8, Ld85/b1;->CN:Ljava/lang/Object;

    iput-object v12, v8, Ld85/b1;->CP:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CK:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JX:Ljava/lang/Object;

    iput-object v15, v8, Ld85/b1;->CJ:Ljava/lang/String;

    iput-object v7, v8, Ld85/b1;->K0:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->K1:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JZ:Ljava/lang/Object;

    iput v9, v8, Ld85/b1;->CG:I

    const/16 v0, 0xf

    iput-byte v0, v8, Ld85/b1;->CL:B

    invoke-virtual {v6, v3, v14, v8}, Ld85/c;->H(Lc61/ch6;Ljava/util/Map;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v13, :cond_19

    :goto_a
    move-object v4, v3

    check-cast v4, Lc61/ch8;

    add-int/lit8 v9, v9, 0x1

    goto/16 :goto_3

    :cond_11
    move-object v0, v15

    check-cast v0, Ld85/r;

    iget-boolean v0, v0, Ld85/r;->C:Z

    const/4 v3, 0x0

    if-eqz v0, :cond_12

    new-instance v20, Lc61/bf8;

    move-object/from16 v0, v20

    const/16 v1, 0x7d

    invoke-direct {v0, v1, v7}, Lc61/bf8;-><init>(ILjava/util/List;)V

    const/16 v17, 0x0

    invoke-static/range {v16 .. v24}, Lc61/h;->L(Lc61/h;Lc61/cc0;Lc61/g1;Ljava/lang/String;Lc61/bf8;ZLjava/lang/String;Lc61/bt2;I)Lc61/h;

    move-result-object v17

    move-object/from16 v16, v11

    const/16 v20, 0x0

    const/16 v24, -0x2

    invoke-static/range {v16 .. v25}, Lc61/ch6;->L(Lc61/ch6;Lc61/h;Lc61/d46;Lc61/f64;Lc61/cm0;Lc61/b20;Lc61/t8;Lc61/mj;II)Lc61/ch6;

    move-result-object v3

    iput-object v7, v8, Ld85/b1;->CM:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CN:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CP:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CK:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JX:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CJ:Ljava/lang/String;

    iput-object v7, v8, Ld85/b1;->K0:Ljava/lang/Object;

    iput-object v15, v8, Ld85/b1;->K1:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JZ:Ljava/lang/Object;

    iput v9, v8, Ld85/b1;->CG:I

    const/16 v0, 0xc

    iput-byte v0, v8, Ld85/b1;->CL:B

    invoke-virtual {v6, v3, v14, v8}, Ld85/c;->H(Lc61/ch6;Ljava/util/Map;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v13, :cond_19

    :goto_b
    check-cast v3, Lc61/ch8;

    :cond_12
    if-eqz v3, :cond_15

    iget-object v0, v3, Lc61/ch8;->CL:Lc61/bf4;

    if-nez v0, :cond_15

    iget-object v0, v3, Lc61/ch8;->CK:Lc61/cb6;

    const/4 v1, 0x0

    if-eqz v0, :cond_13

    iget-object v1, v0, Lc61/cb6;->CL:Lc61/cb8;

    :cond_13
    const/4 v0, 0x1

    if-nez v1, :cond_14

    const/4 v0, 0x0

    :cond_14
    new-instance v4, Lc62/b6;

    invoke-direct {v4, v0, v10, v15}, Lc62/b6;-><init>(ZLcom/anthropic/claude/bardhub/c;Ld85/t;)V

    iput-object v7, v8, Ld85/b1;->CM:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CN:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CP:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CK:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JX:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CJ:Ljava/lang/String;

    iput-object v7, v8, Ld85/b1;->K0:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->K1:Ljava/lang/Object;

    iput-object v3, v8, Ld85/b1;->JZ:Ljava/lang/Object;

    iput v9, v8, Ld85/b1;->CG:I

    const/16 v0, 0xe

    iput-byte v0, v8, Ld85/b1;->CL:B

    new-instance v0, Lc67/bq;

    const/16 v1, 0x18

    invoke-direct {v0, v10, v8, v1}, Lc67/bq;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-static {v4, v0}, Lcom/anthropic/claude/bardhub/c;->B2(Lp69/g;Lc67/bq;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v13, :cond_19

    return-object v3

    :cond_15
    new-instance v3, Ld85/m;

    check-cast v15, Ld85/r;

    iget-object v0, v15, Ld85/r;->B:Ljava/lang/Throwable;

    invoke-direct {v3, v0}, Ld85/m;-><init>(Ljava/lang/Throwable;)V

    iput-object v7, v8, Ld85/b1;->CM:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CN:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CP:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CK:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JX:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CJ:Ljava/lang/String;

    iput-object v7, v8, Ld85/b1;->K0:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->K1:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JZ:Ljava/lang/Object;

    iput v9, v8, Ld85/b1;->CG:I

    const/16 v0, 0xd

    iput-byte v0, v8, Ld85/b1;->CL:B

    invoke-virtual {v10, v3, v8}, Lcom/anthropic/claude/bardhub/c;->V(Ld85/q;Lp58/f;)V

    return-object v13

    :cond_16
    invoke-static {}, Lo80/k;->X()V

    return-object v7

    :catch_3
    move-exception v0

    throw v0

    :cond_17
    :goto_c
    iput-object v7, v8, Ld85/b1;->CM:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CN:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CP:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CK:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JX:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CJ:Ljava/lang/String;

    iput-object v7, v8, Ld85/b1;->K0:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->K1:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->JZ:Ljava/lang/Object;

    iput v9, v8, Ld85/b1;->CG:I

    const/16 v0, 0x8

    iput-byte v0, v8, Ld85/b1;->CL:B

    sget-object v0, Ld85/k;->CH:Ld85/k;

    invoke-virtual {v10, v0, v8}, Lcom/anthropic/claude/bardhub/c;->V(Ld85/q;Lp58/f;)V

    return-object v13

    :cond_18
    iput-object v7, v8, Ld85/b1;->CM:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CN:Ljava/lang/Object;

    iput-object v7, v8, Ld85/b1;->CP:Ljava/lang/Object;

    const/4 v0, 0x2

    iput-byte v0, v8, Ld85/b1;->CL:B

    invoke-virtual {v6, v11, v14, v8}, Ld85/c;->H(Lc61/ch6;Ljava/util/Map;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v13, :cond_1a

    :cond_19
    return-object v13

    :cond_1a
    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
