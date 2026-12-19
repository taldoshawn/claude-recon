.class public final Lcom/anthropic/claude/app/main/q;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Lg74/b1;

.field public final synthetic CK:Lz9/x;

.field public final synthetic CL:Ld47/bs;

.field public final synthetic CM:Lg56/d;

.field public final synthetic CN:Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

.field public final synthetic CP:Lg53/m;

.field public final synthetic JX:Lcom/anthropic/claude/app/main/MainAppScreens;

.field public final synthetic JZ:Ld59/h;

.field public final synthetic K0:Ll08/j;

.field public final synthetic K1:Ld47/t;

.field public final synthetic K2:Ljava/lang/String;

.field public final synthetic K3:Lg56/c;

.field public final synthetic K4:Lk64/n;

.field public final synthetic K5:Ld47/ct;

.field public final synthetic K6:Lg67/l;


# direct methods
.method public constructor <init>(Lg74/b1;Lz9/x;Ld47/bs;Lg56/d;Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;Lg53/m;Lcom/anthropic/claude/app/main/MainAppScreens;Ld59/h;Ll08/j;Ld47/t;Ljava/lang/String;Lg56/c;Lk64/n;Ld47/ct;Lg67/l;)V
    .locals 0

    iput-object p1, p0, Lcom/anthropic/claude/app/main/q;->CJ:Lg74/b1;

    iput-object p2, p0, Lcom/anthropic/claude/app/main/q;->CK:Lz9/x;

    iput-object p3, p0, Lcom/anthropic/claude/app/main/q;->CL:Ld47/bs;

    iput-object p4, p0, Lcom/anthropic/claude/app/main/q;->CM:Lg56/d;

    iput-object p5, p0, Lcom/anthropic/claude/app/main/q;->CN:Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    iput-object p6, p0, Lcom/anthropic/claude/app/main/q;->CP:Lg53/m;

    iput-object p7, p0, Lcom/anthropic/claude/app/main/q;->JX:Lcom/anthropic/claude/app/main/MainAppScreens;

    iput-object p8, p0, Lcom/anthropic/claude/app/main/q;->JZ:Ld59/h;

    iput-object p9, p0, Lcom/anthropic/claude/app/main/q;->K0:Ll08/j;

    iput-object p10, p0, Lcom/anthropic/claude/app/main/q;->K1:Ld47/t;

    iput-object p11, p0, Lcom/anthropic/claude/app/main/q;->K2:Ljava/lang/String;

    iput-object p12, p0, Lcom/anthropic/claude/app/main/q;->K3:Lg56/c;

    iput-object p13, p0, Lcom/anthropic/claude/app/main/q;->K4:Lk64/n;

    iput-object p14, p0, Lcom/anthropic/claude/app/main/q;->K5:Ld47/ct;

    iput-object p15, p0, Lcom/anthropic/claude/app/main/q;->K6:Lg67/l;

    const/4 p1, 0x1

    const/4 p2, 0x0

    invoke-direct {p0, p1, p2}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/anthropic/claude/app/main/q;->CH:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v13, Lc09/b3;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/anthropic/claude/app/main/q;->CM:Lg56/d;

    .line 11
    .line 12
    iget-object v2, p0, Lcom/anthropic/claude/app/main/q;->CN:Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    .line 13
    .line 14
    iget-object v4, p0, Lcom/anthropic/claude/app/main/q;->CP:Lg53/m;

    .line 15
    .line 16
    const/16 v0, 0xd

    .line 17
    .line 18
    invoke-direct {v13, v1, v2, v4, v0}, Lc09/b3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 19
    .line 20
    .line 21
    new-instance v0, Lc18/t;

    .line 22
    .line 23
    iget-object v3, p0, Lcom/anthropic/claude/app/main/q;->JX:Lcom/anthropic/claude/app/main/MainAppScreens;

    .line 24
    .line 25
    const/4 v5, 0x4

    .line 26
    invoke-direct/range {v0 .. v5}, Lc18/t;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 27
    .line 28
    .line 29
    new-instance v12, Ld47/cb;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/anthropic/claude/app/main/q;->JZ:Ld59/h;

    .line 32
    .line 33
    const/4 v11, 0x1

    .line 34
    invoke-direct {v12, v1, v11}, Ld47/cb;-><init>(Ld59/h;B)V

    .line 35
    .line 36
    .line 37
    new-instance v1, Ld44/h;

    .line 38
    .line 39
    iget-object v2, p0, Lcom/anthropic/claude/app/main/q;->K0:Ll08/j;

    .line 40
    .line 41
    iget-object v3, p0, Lcom/anthropic/claude/app/main/q;->CN:Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    .line 42
    .line 43
    iget-object v4, p0, Lcom/anthropic/claude/app/main/q;->CL:Ld47/bs;

    .line 44
    .line 45
    iget-object v5, p0, Lcom/anthropic/claude/app/main/q;->K1:Ld47/t;

    .line 46
    .line 47
    iget-object v6, p0, Lcom/anthropic/claude/app/main/q;->K2:Ljava/lang/String;

    .line 48
    .line 49
    iget-object v7, p0, Lcom/anthropic/claude/app/main/q;->K3:Lg56/c;

    .line 50
    .line 51
    iget-object v8, p0, Lcom/anthropic/claude/app/main/q;->K4:Lk64/n;

    .line 52
    .line 53
    iget-object v9, p0, Lcom/anthropic/claude/app/main/q;->K5:Ld47/ct;

    .line 54
    .line 55
    iget-object v10, p0, Lcom/anthropic/claude/app/main/q;->K6:Lg67/l;

    .line 56
    .line 57
    invoke-direct/range {v1 .. v11}, Ld44/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 58
    .line 59
    .line 60
    iput-boolean v11, p0, Lcom/anthropic/claude/app/main/q;->CH:Z

    .line 61
    .line 62
    new-instance p1, Ld47/w;

    .line 63
    .line 64
    const/4 v2, 0x0

    .line 65
    invoke-direct {p1, p0, v2}, Ld47/w;-><init>(Lp58/f;B)V

    .line 66
    .line 67
    .line 68
    iget-object v10, p0, Lcom/anthropic/claude/app/main/q;->CJ:Lg74/b1;

    .line 69
    .line 70
    iget-object v11, p0, Lcom/anthropic/claude/app/main/q;->CK:Lz9/x;

    .line 71
    .line 72
    move-object v8, v13

    .line 73
    move-object v9, v0

    .line 74
    move-object v13, v1

    .line 75
    move-object p0, v4

    .line 76
    invoke-static/range {v8 .. v15}, Lc00/h;->BC(Lc09/b3;Lc18/t;Lg74/b1;Lz9/x;Ld47/cb;Ld44/h;Ld47/bs;Ld47/w;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    sget-object v1, Lp59/b;->CF:Lp59/b;

    .line 81
    .line 82
    if-ne v0, v1, :cond_0

    .line 83
    .line 84
    return-object v1

    .line 85
    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    .line 86
    .line 87
    return-object v0
.end method
