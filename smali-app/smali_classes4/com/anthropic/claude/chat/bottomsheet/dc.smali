.class public final Lcom/anthropic/claude/chat/bottomsheet/dc;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CH:Ld98/d07;


# direct methods
.method public constructor <init>(Ld98/d07;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/dc;->CH:Ld98/d07;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/dc;->CH:Ld98/d07;

    if-eqz p0, :cond_0

    invoke-interface {p0}, Ld98/d07;->CP()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const/4 v0, 0x0

    new-array v2, v0, [Lg59/b2;

    sget-object v0, Lg59/z;->CH:Lg59/z;

    const-string v1, "Message has unexpected temporary id while giving feedback"

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x38

    invoke-static/range {v0 .. v5}, Lg59/b1;->K(Lg59/z;Ljava/lang/String;[Lg59/b2;Ljava/lang/Enum;Ljava/util/List;I)V

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
