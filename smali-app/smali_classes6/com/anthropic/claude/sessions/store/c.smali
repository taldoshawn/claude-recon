.class public final Lcom/anthropic/claude/sessions/store/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp93/q;


# instance fields
.field public final synthetic CF:Lp90/bf;

.field public final synthetic CG:Lcom/anthropic/claude/sessions/store/f;

.field public final synthetic CH:Lp70/b5;


# direct methods
.method public constructor <init>(Lp90/bf;Lcom/anthropic/claude/sessions/store/f;Lp70/b5;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/sessions/store/c;->CF:Lp90/bf;

    iput-object p2, p0, Lcom/anthropic/claude/sessions/store/c;->CG:Lcom/anthropic/claude/sessions/store/f;

    iput-object p3, p0, Lcom/anthropic/claude/sessions/store/c;->CH:Lp70/b5;

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lj18/mf;

    instance-of v0, p1, Lj18/mc;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/sessions/store/c;->CH:Lp70/b5;

    check-cast p1, Lj18/mc;

    iget-object v1, p0, Lcom/anthropic/claude/sessions/store/c;->CG:Lcom/anthropic/claude/sessions/store/f;

    invoke-static {v1, v0, p1}, Lcom/anthropic/claude/sessions/store/f;->G(Lcom/anthropic/claude/sessions/store/f;Lp70/b5;Lj18/mc;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Lcom/anthropic/claude/sessions/store/SessionEventStore$StreamCouldNotBeRevived;

    const-string v1, "the stream failed again after its revives"

    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    iget-object p0, p0, Lcom/anthropic/claude/sessions/store/c;->CF:Lp90/bf;

    invoke-virtual {p0, v0}, Lp90/cm;->B1(Ljava/lang/Throwable;)V

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
