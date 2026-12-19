.class public final Lcom/anthropic/voice/internal/readaloud/f;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:B

.field public final synthetic CJ:Ll14/d;

.field public final synthetic CK:Lp70/b7;

.field public final synthetic CL:Lk63/cl;

.field public final synthetic CM:Lcom/anthropic/voice/internal/readaloud/h;

.field public final synthetic CN:Lp90/b8;

.field public final synthetic CP:Ll25/dk;

.field public final synthetic JX:Lp70/b5;

.field public final synthetic JZ:Lp70/b6;

.field public final synthetic K0:Lp70/b2;

.field public final synthetic K1:Ld57/g;

.field public final synthetic K2:Lj84/cf1;


# direct methods
.method public constructor <init>(Ll14/d;Lp70/b7;Lk63/cl;Lcom/anthropic/voice/internal/readaloud/h;Lp90/b8;Ll25/dk;Lp70/b5;Lp70/b6;Lp70/b2;Ld57/g;Lj84/cf1;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/voice/internal/readaloud/f;->CJ:Ll14/d;

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/f;->CK:Lp70/b7;

    iput-object p3, p0, Lcom/anthropic/voice/internal/readaloud/f;->CL:Lk63/cl;

    iput-object p4, p0, Lcom/anthropic/voice/internal/readaloud/f;->CM:Lcom/anthropic/voice/internal/readaloud/h;

    iput-object p5, p0, Lcom/anthropic/voice/internal/readaloud/f;->CN:Lp90/b8;

    iput-object p6, p0, Lcom/anthropic/voice/internal/readaloud/f;->CP:Ll25/dk;

    iput-object p7, p0, Lcom/anthropic/voice/internal/readaloud/f;->JX:Lp70/b5;

    iput-object p8, p0, Lcom/anthropic/voice/internal/readaloud/f;->JZ:Lp70/b6;

    iput-object p9, p0, Lcom/anthropic/voice/internal/readaloud/f;->K0:Lp70/b2;

    iput-object p10, p0, Lcom/anthropic/voice/internal/readaloud/f;->K1:Ld57/g;

    iput-object p11, p0, Lcom/anthropic/voice/internal/readaloud/f;->K2:Lj84/cf1;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    iget-byte v10, p0, Lcom/anthropic/voice/internal/readaloud/f;->CH:B

    .line 2
    .line 3
    iget-object v3, p0, Lcom/anthropic/voice/internal/readaloud/f;->K2:Lj84/cf1;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/anthropic/voice/internal/readaloud/f;->K1:Ld57/g;

    .line 6
    .line 7
    iget-object v6, p0, Lcom/anthropic/voice/internal/readaloud/f;->K0:Lp70/b2;

    .line 8
    .line 9
    iget-object v8, p0, Lcom/anthropic/voice/internal/readaloud/f;->JZ:Lp70/b6;

    .line 10
    .line 11
    iget-object v7, p0, Lcom/anthropic/voice/internal/readaloud/f;->JX:Lp70/b5;

    .line 12
    .line 13
    iget-object v5, p0, Lcom/anthropic/voice/internal/readaloud/f;->CP:Ll25/dk;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/anthropic/voice/internal/readaloud/f;->CM:Lcom/anthropic/voice/internal/readaloud/h;

    .line 16
    .line 17
    iget-object v4, p0, Lcom/anthropic/voice/internal/readaloud/f;->CL:Lk63/cl;

    .line 18
    .line 19
    iget-object v9, p0, Lcom/anthropic/voice/internal/readaloud/f;->CK:Lp70/b7;

    .line 20
    .line 21
    sget-object v13, Lp59/b;->CF:Lp59/b;

    .line 22
    .line 23
    const/4 v12, 0x1

    .line 24
    if-eqz v10, :cond_1

    .line 25
    .line 26
    if-eq v10, v12, :cond_0

    .line 27
    .line 28
    :try_start_0
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :try_start_1
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/f;->CJ:Ll14/d;

    .line 40
    .line 41
    invoke-interface {v0}, Ll14/b;->FT()Lp93/p;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, Lp93/v;->K(Lp93/p;)Lp93/f;

    .line 46
    .line 47
    .line 48
    move-result-object v11

    .line 49
    new-instance v0, Ll25/f3;

    .line 50
    .line 51
    iget-object v10, p0, Lcom/anthropic/voice/internal/readaloud/f;->CN:Lp90/b8;

    .line 52
    .line 53
    invoke-direct/range {v0 .. v10}, Ll25/f3;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Ld57/g;Lj84/cf1;Lk63/cl;Ll25/dk;Lp70/b2;Lp70/b5;Lp70/b6;Lp70/b7;Lp90/b8;)V

    .line 54
    .line 55
    .line 56
    iput-byte v12, p0, Lcom/anthropic/voice/internal/readaloud/f;->CH:B

    .line 57
    .line 58
    invoke-interface {v11, v0, p0}, Lp93/p;->B(Lp93/q;Lp58/f;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-eq v0, v13, :cond_2

    .line 63
    .line 64
    :goto_0
    iget-object v10, p0, Lcom/anthropic/voice/internal/readaloud/f;->CN:Lp90/b8;

    .line 65
    .line 66
    const/4 v0, 0x2

    .line 67
    iput-byte v0, p0, Lcom/anthropic/voice/internal/readaloud/f;->CH:B

    .line 68
    .line 69
    new-instance v12, Ll25/f5;

    .line 70
    .line 71
    const/4 v0, 0x0

    .line 72
    invoke-direct {v12, p0, v0}, Ll25/f5;-><init>(Lp58/f;B)V

    .line 73
    .line 74
    .line 75
    move-object v11, v3

    .line 76
    move-object v3, v1

    .line 77
    move-object v0, v2

    .line 78
    move-object v2, v4

    .line 79
    move-object v4, v10

    .line 80
    move-object v10, v0

    .line 81
    move-object v0, v6

    .line 82
    move-object v6, v7

    .line 83
    move-object v7, v9

    .line 84
    move-object v9, v0

    .line 85
    invoke-static/range {v2 .. v12}, Lcom/anthropic/voice/internal/readaloud/g;->L(Lk63/cl;Lcom/anthropic/voice/internal/readaloud/h;Lp90/b8;Ll25/dk;Lp70/b5;Lp70/b7;Lp70/b6;Lp70/b2;Ld57/g;Lj84/cf1;Ll25/f5;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 89
    if-ne v0, v13, :cond_3

    .line 90
    .line 91
    :cond_2
    return-object v13

    .line 92
    :cond_3
    :goto_1
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    .line 93
    .line 94
    return-object v0

    .line 95
    :catch_0
    move-exception v0

    .line 96
    new-instance v1, Lcom/anthropic/voice/internal/readaloud/AudioDecoderException;

    .line 97
    .line 98
    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 99
    .line 100
    .line 101
    throw v1

    .line 102
    :catch_1
    move-exception v0

    .line 103
    throw v0

    .line 104
    :catch_2
    move-exception v0

    .line 105
    throw v0
.end method
