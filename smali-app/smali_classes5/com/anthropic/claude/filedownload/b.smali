.class public final Lcom/anthropic/claude/filedownload/b;
.super Lg51/g;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CJ:Lp90/b0;

.field public CK:Lp90/bf;

.field public CL:B

.field public final synthetic CM:Li22/k;

.field public final synthetic CN:Ljava/lang/String;

.field public final synthetic CP:Lh34/cr;

.field public final synthetic JX:Lh34/cp;

.field public final synthetic JZ:Z

.field public final synthetic K0:Lp70/b7;

.field public final synthetic K1:Lg29/j;

.field public final synthetic K2:Lh34/dh;

.field public final synthetic K3:Lh24/ch;

.field public final synthetic K4:Lp69/j;


# direct methods
.method public constructor <init>(Li22/k;Ljava/lang/String;Lh34/cr;Lh34/cp;ZLp70/b7;Lg29/j;Lh34/dh;Lh24/ch;Lp69/j;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/filedownload/b;->CM:Li22/k;

    iput-object p2, p0, Lcom/anthropic/claude/filedownload/b;->CN:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/filedownload/b;->CP:Lh34/cr;

    iput-object p4, p0, Lcom/anthropic/claude/filedownload/b;->JX:Lh34/cp;

    iput-boolean p5, p0, Lcom/anthropic/claude/filedownload/b;->JZ:Z

    iput-object p6, p0, Lcom/anthropic/claude/filedownload/b;->K0:Lp70/b7;

    iput-object p7, p0, Lcom/anthropic/claude/filedownload/b;->K1:Lg29/j;

    iput-object p8, p0, Lcom/anthropic/claude/filedownload/b;->K2:Lh34/dh;

    iput-object p9, p0, Lcom/anthropic/claude/filedownload/b;->K3:Lh24/ch;

    iput-object p10, p0, Lcom/anthropic/claude/filedownload/b;->K4:Lp69/j;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    iget-object v13, p0, Lg51/g;->CH:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v13, Lp90/b8;

    .line 4
    .line 5
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-byte v0, p0, Lcom/anthropic/claude/filedownload/b;->CL:B

    .line 9
    .line 10
    sget-object v12, Lp59/b;->CF:Lp59/b;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v3, p0, Lcom/anthropic/claude/filedownload/b;->CK:Lp90/bf;

    .line 15
    .line 16
    iget-object v10, p0, Lcom/anthropic/claude/filedownload/b;->CJ:Lp90/b0;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {}, Lp90/b9;->C()Lp90/b0;

    .line 23
    .line 24
    .line 25
    move-result-object v10

    .line 26
    new-instance v0, Lh34/jj;

    .line 27
    .line 28
    iget-object v9, p0, Lcom/anthropic/claude/filedownload/b;->K3:Lh24/ch;

    .line 29
    .line 30
    iget-object v11, p0, Lcom/anthropic/claude/filedownload/b;->K4:Lp69/j;

    .line 31
    .line 32
    iget-object v1, p0, Lcom/anthropic/claude/filedownload/b;->CM:Li22/k;

    .line 33
    .line 34
    iget-object v2, p0, Lcom/anthropic/claude/filedownload/b;->CN:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v3, p0, Lcom/anthropic/claude/filedownload/b;->CP:Lh34/cr;

    .line 37
    .line 38
    iget-object v4, p0, Lcom/anthropic/claude/filedownload/b;->JX:Lh34/cp;

    .line 39
    .line 40
    iget-boolean v5, p0, Lcom/anthropic/claude/filedownload/b;->JZ:Z

    .line 41
    .line 42
    iget-object v6, p0, Lcom/anthropic/claude/filedownload/b;->K0:Lp70/b7;

    .line 43
    .line 44
    iget-object v7, p0, Lcom/anthropic/claude/filedownload/b;->K1:Lg29/j;

    .line 45
    .line 46
    iget-object v8, p0, Lcom/anthropic/claude/filedownload/b;->K2:Lh34/dh;

    .line 47
    .line 48
    invoke-direct/range {v0 .. v11}, Lh34/jj;-><init>(Li22/k;Ljava/lang/String;Lh34/cr;Lh34/cp;ZLp70/b7;Lg29/j;Lh34/dh;Lh24/ch;Lp90/b0;Lp69/j;)V

    .line 49
    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    const/4 v2, 0x3

    .line 53
    invoke-static {v13, v1, v1, v0, v2}, Lp90/b9;->M(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/bf;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    new-instance v0, Ld70/c0;

    .line 58
    .line 59
    const/4 v4, 0x5

    .line 60
    invoke-direct {v0, v10, v4}, Ld70/c0;-><init>(Lp90/b0;B)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3, v0}, Lp90/cm;->BM(Lp69/g;)Lp90/bp;

    .line 64
    .line 65
    .line 66
    sget-wide v4, Lcom/anthropic/claude/filedownload/c;->D:J

    .line 67
    .line 68
    new-instance v0, Ld37/cx;

    .line 69
    .line 70
    invoke-direct {v0, v10, v2}, Ld37/cx;-><init>(Lp90/b0;B)V

    .line 71
    .line 72
    .line 73
    iput-object v1, p0, Lg51/g;->CH:Ljava/lang/Object;

    .line 74
    .line 75
    iput-object v10, p0, Lcom/anthropic/claude/filedownload/b;->CJ:Lp90/b0;

    .line 76
    .line 77
    iput-object v3, p0, Lcom/anthropic/claude/filedownload/b;->CK:Lp90/bf;

    .line 78
    .line 79
    const/4 v1, 0x1

    .line 80
    iput-byte v1, p0, Lcom/anthropic/claude/filedownload/b;->CL:B

    .line 81
    .line 82
    invoke-static {v4, v5, v0, p0}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    if-eq v0, v12, :cond_2

    .line 87
    .line 88
    :cond_1
    invoke-virtual {v10}, Lp90/cm;->S()Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    const/4 v1, 0x0

    .line 93
    if-eqz v0, :cond_4

    .line 94
    .line 95
    iput-object v1, p0, Lg51/g;->CH:Ljava/lang/Object;

    .line 96
    .line 97
    iput-object v1, p0, Lcom/anthropic/claude/filedownload/b;->CJ:Lp90/b0;

    .line 98
    .line 99
    iput-object v1, p0, Lcom/anthropic/claude/filedownload/b;->CK:Lp90/bf;

    .line 100
    .line 101
    const/4 v0, 0x2

    .line 102
    iput-byte v0, p0, Lcom/anthropic/claude/filedownload/b;->CL:B

    .line 103
    .line 104
    invoke-interface {v3, p0}, Lp90/bd;->B(Lp58/f;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    if-ne p1, v12, :cond_3

    .line 109
    .line 110
    :cond_2
    return-object v12

    .line 111
    :cond_3
    :goto_0
    check-cast p1, Ld27/g;

    .line 112
    .line 113
    return-object p1

    .line 114
    :cond_4
    invoke-interface {v3, v1}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    .line 115
    .line 116
    .line 117
    new-instance v3, Ld27/c;

    .line 118
    .line 119
    new-instance v0, Lcom/anthropic/claude/filedownload/NoAnswerException;

    .line 120
    .line 121
    sget-wide v1, Lcom/anthropic/claude/filedownload/c;->D:J

    .line 122
    .line 123
    invoke-static {v1, v2}, Lp80/j;->B7(J)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    const-string v2, "No answer within "

    .line 128
    .line 129
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-direct {v3, v0}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    .line 137
    .line 138
    .line 139
    return-object v3
.end method
