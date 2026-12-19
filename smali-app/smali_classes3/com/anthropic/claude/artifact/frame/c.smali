.class public final Lcom/anthropic/claude/artifact/frame/c;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Ld68/jk;

.field public final synthetic CK:Ljava/util/List;


# direct methods
.method public constructor <init>(Ld68/jk;Ljava/util/List;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/artifact/frame/c;->CJ:Ld68/jk;

    iput-object p2, p0, Lcom/anthropic/claude/artifact/frame/c;->CK:Ljava/util/List;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/artifact/frame/c;->CH:Z

    if-nez v0, :cond_0

    sget-wide v0, Ld68/jk;->H:J

    new-instance v2, Ld68/jj;

    iget-object v3, p0, Lcom/anthropic/claude/artifact/frame/c;->CJ:Ld68/jk;

    iget-object v4, p0, Lcom/anthropic/claude/artifact/frame/c;->CK:Ljava/util/List;

    invoke-direct {v2, v3, v4}, Ld68/jj;-><init>(Ld68/jk;Ljava/util/List;)V

    const/4 v3, 0x1

    iput-boolean v3, p0, Lcom/anthropic/claude/artifact/frame/c;->CH:Z

    invoke-static {v0, v1, v2, p0}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne p1, v0, :cond_0

    return-object v0

    :cond_0
    check-cast p1, Ld27/g;

    if-nez p1, :cond_1

    new-instance v0, Ld27/c;

    new-instance v1, Lcom/anthropic/claude/artifact/frame/OwnArtifactPages$TimedOut;

    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    invoke-direct {v0, v1}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    return-object v0

    :cond_1
    return-object p1
.end method
