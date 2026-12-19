.class public final synthetic Lcom/anthropic/claude/chat/bottomsheet/bt;
.super Lp70/n;
.source "SourceFile"

# interfaces
.implements Lp69/b;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 7

    const-string v5, "c1bebb4ca5f4"

    const-string v4, ""

    move-object v0, p0

    move-object v2, p1

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x1

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lp70/f;->receiver:Ljava/lang/Object;

    check-cast v0, Ll08/j;

    invoke-static {v0}, Lcom/anthropic/claude/chat/bottomsheet/bp;->C(Ll08/j;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
