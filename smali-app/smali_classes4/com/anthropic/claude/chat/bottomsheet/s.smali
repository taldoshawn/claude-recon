.class public abstract Lcom/anthropic/claude/chat/bottomsheet/s;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ll08/j;)V
    .locals 3

    const/4 v0, 0x1

    new-array v0, v0, [Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination;

    sget-object v1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$Closed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$Closed;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    new-instance v1, Ld98/b75;

    const/16 v2, 0x11

    invoke-direct {v1, v0, v2}, Ld98/b75;-><init>([Ljava/lang/Object;B)V

    new-instance v0, Le00/bl;

    const/4 v2, 0x2

    invoke-direct {v0, v2}, Le00/bl;-><init>(B)V

    invoke-virtual {p0, v0, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    return-void
.end method

.method public static final C(Ld77/m;Ld77/m;)Z
    .locals 5

    instance-of v0, p0, Ld77/m$b;

    if-eqz v0, :cond_0

    instance-of v0, p1, Ld77/m$b;

    if-eqz v0, :cond_0

    new-instance v0, Ld98/df;

    check-cast p0, Ld77/m$b;

    invoke-virtual {p0}, Ld77/m$b;->F()Ld73/h;

    move-result-object v1

    const/4 v3, 0x0

    const/4 v4, 0x6

    invoke-direct {v0, v1, v3, v3, v4}, Ld98/df;-><init>(Ld73/h;Ld98/br7;Ljava/lang/String;I)V

    invoke-virtual {v0}, Ld98/df;->getKey()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ld98/df;

    check-cast p1, Ld77/m$b;

    invoke-virtual {p1}, Ld77/m$b;->F()Ld73/h;

    move-result-object v2

    invoke-direct {v1, v2, v3, v3, v4}, Ld98/df;-><init>(Ld73/h;Ld98/br7;Ljava/lang/String;I)V

    invoke-virtual {v1}, Ld98/df;->getKey()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    return v0

    :cond_0
    invoke-static {p0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    return v0
.end method
