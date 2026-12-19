.class public final synthetic Lcom/anthropic/claude/chat/bottomsheet/t;
.super Lp70/x;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 6

    const-string v4, "isDrawn()Z"

    const-class v2, Ld77/c0;

    const-string v3, "isDrawn"

    move-object v0, p0

    move-object v1, p1

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v5}, Lp70/b1;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lp70/f;->receiver:Ljava/lang/Object;

    check-cast v0, Ld77/c0;

    invoke-virtual {v0}, Ld77/c0;->C()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
