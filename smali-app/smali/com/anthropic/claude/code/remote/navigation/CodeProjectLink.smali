.class public final Lcom/anthropic/claude/code/remote/navigation/CodeProjectLink;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/navigation/CodePage;


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.code.remote.navigation.CodeProjectLink\nprojectId\nC:V\u00e0\u00e1"


# instance fields
.field public final B:Ljava/lang/String;

.field public JX:Lf23/bm;

.field public JZ:Z


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lf23/bm;I)V
    .locals 2

    and-int/lit8 v0, p3, 0x2

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    new-instance p2, Lf23/bj;

    invoke-direct {p2, v1}, Lf23/bj;-><init>(Lf16/c43;)V

    :cond_0
    invoke-direct {p0, p1, p2, v1}, Lcom/anthropic/claude/code/remote/navigation/CodeProjectLink;-><init>(Ljava/lang/String;Lf23/bm;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lf23/bm;Z)V
    .locals 0

    .line 64
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 65
    iput-object p1, p0, Lcom/anthropic/claude/code/remote/navigation/CodeProjectLink;->B:Ljava/lang/String;

    .line 66
    iput-object p2, p0, Lcom/anthropic/claude/code/remote/navigation/CodeProjectLink;->JX:Lf23/bm;

    .line 67
    iput-boolean p3, p0, Lcom/anthropic/claude/code/remote/navigation/CodeProjectLink;->JZ:Z

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lcom/anthropic/claude/code/remote/navigation/CodeProjectLink;

    new-instance v0, Lf23/bj;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lf23/bj;-><init>(Lf16/c43;)V

    iput-object v0, p1, Lcom/anthropic/claude/code/remote/navigation/CodeProjectLink;->JX:Lf23/bm;

    iput-boolean v1, p1, Lcom/anthropic/claude/code/remote/navigation/CodeProjectLink;->JZ:Z

    return-object v1
.end method


# virtual methods
.method public final B37()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeProjectLink;->B:Ljava/lang/String;

    new-instance v1, Lk32/f2;

    invoke-direct {v1, v0}, Lk32/f2;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeProjectLink;->JX:Lf23/bm;

    iget-boolean p0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeProjectLink;->JZ:Z

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    filled-new-array {v1, v0, v2}, [Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final BD()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method
