.class public final Lcom/anthropic/claude/code/remote/bottomsheet/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg82/p;


# instance fields
.field public final synthetic CF:Lf16/p6;

.field public final synthetic CG:Lh14/h3;

.field public final synthetic CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentViewer;

.field public final synthetic CJ:Ljava/util/List;

.field public final synthetic CK:Ljava/lang/String;

.field public final synthetic CL:Lj10/b;

.field public final synthetic CM:Lp69/b;


# direct methods
.method public constructor <init>(Lf16/p6;Lh14/h3;Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentViewer;Ljava/util/List;Ljava/lang/String;Lj10/b;Lp69/b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/m;->CF:Lf16/p6;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/m;->CG:Lh14/h3;

    iput-object p3, p0, Lcom/anthropic/claude/code/remote/bottomsheet/m;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentViewer;

    iput-object p4, p0, Lcom/anthropic/claude/code/remote/bottomsheet/m;->CJ:Ljava/util/List;

    iput-object p5, p0, Lcom/anthropic/claude/code/remote/bottomsheet/m;->CK:Ljava/lang/String;

    iput-object p6, p0, Lcom/anthropic/claude/code/remote/bottomsheet/m;->CL:Lj10/b;

    iput-object p7, p0, Lcom/anthropic/claude/code/remote/bottomsheet/m;->CM:Lp69/b;

    return-void
.end method


# virtual methods
.method public final WP(Lh9/m;I)V
    .locals 9

    .line 1
    check-cast p1, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x12dc941

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p1, p0, p2, p2}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p1, v0}, Lg51/d;->J9(Ljava/lang/Object;I)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/m;->CG:Lh14/h3;

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    iget-object v3, p0, Lcom/anthropic/claude/code/remote/bottomsheet/m;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentViewer;

    .line 26
    .line 27
    invoke-virtual {p1, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    or-int/2addr v1, v2

    .line 32
    new-instance v2, Lf19/bg;

    .line 33
    .line 34
    const/4 v4, 0x4

    .line 35
    invoke-direct {v2, v0, v3, v4}, Lf19/bg;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 36
    .line 37
    .line 38
    invoke-static {p1, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Lp69/b;

    .line 43
    .line 44
    invoke-virtual {p1, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    new-instance v2, Lf15/r0;

    .line 49
    .line 50
    const/16 v4, 0x17

    .line 51
    .line 52
    invoke-direct {v2, v3, v4}, Lf15/r0;-><init>(Ljava/lang/Object;B)V

    .line 53
    .line 54
    .line 55
    invoke-static {p1, v0, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Lp69/j;

    .line 60
    .line 61
    new-instance v0, Lf16/db3;

    .line 62
    .line 63
    iget-object v3, p0, Lcom/anthropic/claude/code/remote/bottomsheet/m;->CK:Ljava/lang/String;

    .line 64
    .line 65
    iget-object v4, p0, Lcom/anthropic/claude/code/remote/bottomsheet/m;->CL:Lj10/b;

    .line 66
    .line 67
    iget-object v5, p0, Lcom/anthropic/claude/code/remote/bottomsheet/m;->CM:Lp69/b;

    .line 68
    .line 69
    const/16 v6, 0x9

    .line 70
    .line 71
    invoke-direct {v0, v3, v4, v5, v6}, Lf16/db3;-><init>(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 72
    .line 73
    .line 74
    const v3, -0x4a92b36

    .line 75
    .line 76
    .line 77
    invoke-static {v3, v0, p1}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/m;->CF:Lf16/p6;

    .line 82
    .line 83
    iget-object v4, p0, Lcom/anthropic/claude/code/remote/bottomsheet/m;->CJ:Ljava/util/List;

    .line 84
    .line 85
    move-object v6, p1

    .line 86
    const/4 v3, 0x0

    .line 87
    const/high16 v7, 0x30000

    .line 88
    .line 89
    const/16 v8, 0x8

    .line 90
    .line 91
    invoke-static/range {v0 .. v8}, Lcom/anthropic/claude/code/remote/bottomsheet/w;->C(Lf16/p6;Lp69/b;Lp69/j;ZLjava/util/List;Li9/d;Lh9/m;II)V

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_0
    invoke-virtual {p1}, Lh9/bf;->C4()V

    .line 96
    .line 97
    .line 98
    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    if-eqz v0, :cond_1

    .line 103
    .line 104
    new-instance v1, Lf19/ck;

    .line 105
    .line 106
    const/4 v2, 0x0

    .line 107
    invoke-direct {v1, p0, p2, v2}, Lf19/ck;-><init>(Ljava/lang/Object;IB)V

    .line 108
    .line 109
    .line 110
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 111
    .line 112
    :cond_1
    return-void
.end method
