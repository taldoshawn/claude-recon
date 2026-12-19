.class final Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;
.super Ljava/io/FileNotFoundException;
.source "SourceFile"

# interfaces
.implements Lg59/n;


# instance fields
.field public final CF:Z

.field public final CG:Z

.field public final CH:Z

.field public final CJ:Ljava/lang/String;


# direct methods
.method public constructor <init>(ILi22/bp;Ljava/lang/String;)V
    .locals 4

    .line 1024
    const-string v3, "/"

    if-nez p3, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-static {p1}, Lh75/kt;->V(I)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-static {p1}, Lh75/kt;->V(I)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " ("

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 1025
    :goto_0
    invoke-direct {p0, v0}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 1026
    sget-object v0, Li22/bp;->CL:Li22/bp;

    const/4 v1, 0x0

    if-ne p2, v0, :cond_1

    const/4 v1, 0x1

    :cond_1
    iput-boolean v1, p0, Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;->CF:Z

    .line 1027
    sget-object v0, Li22/bp;->CM:Li22/bp;

    const/4 v1, 0x0

    if-ne p2, v0, :cond_2

    const/4 v1, 0x1

    :cond_2
    iput-boolean v1, p0, Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;->CG:Z

    .line 1028
    iget-boolean v0, p2, Li22/bp;->CF:Z

    .line 1029
    iput-boolean v0, p0, Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;->CH:Z

    .line 1030
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-static {p1}, Lh75/kt;->V(I)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-string v1, "."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;->CJ:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(ILjava/lang/Exception;)V
    .locals 6

    instance-of v0, p2, Ljava/lang/SecurityException;

    sget-object v3, Li22/bp;->CG:Li22/bp;

    if-nez v0, :cond_b

    instance-of v0, p2, Ljava/nio/file/NoSuchFileException;

    sget-object v5, Li22/bp;->CL:Li22/bp;

    if-eqz v0, :cond_1

    :cond_0
    move-object v3, v5

    goto :goto_0

    :cond_1
    instance-of v0, p2, Ljava/nio/file/AccessDeniedException;

    if-nez v0, :cond_b

    instance-of v0, p2, Ljava/io/FileNotFoundException;

    const-string v4, ""

    const/4 v2, 0x0

    if-eqz v0, :cond_8

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    move-object v0, v4

    :cond_2
    const-string v1, "No content provider"

    invoke-static {v0, v1, v2}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v3, Li22/bp;->CK:Li22/bp;

    goto :goto_0

    :cond_3
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_4

    move-object v0, v4

    :cond_4
    const-string v1, "ENOENT"

    invoke-static {v0, v1, v2}, Lp79/x;->CF(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_5

    move-object v0, v4

    :cond_5
    const-string v1, "EACCES"

    invoke-static {v0, v1, v2}, Lp79/x;->CF(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_b

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_6

    move-object v4, v0

    :cond_6
    const-string v0, "No item at"

    invoke-static {v4, v0, v2}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_7

    sget-object v3, Li22/bp;->CP:Li22/bp;

    goto :goto_0

    :cond_7
    sget-object v3, Li22/bp;->JX:Li22/bp;

    goto :goto_0

    :cond_8
    instance-of v0, p2, Ljava/lang/IllegalArgumentException;

    if-eqz v0, :cond_9

    sget-object v3, Li22/bp;->CJ:Li22/bp;

    goto :goto_0

    :cond_9
    instance-of v0, p2, Ljava/lang/IllegalStateException;

    sget-object v3, Li22/bp;->K0:Li22/bp;

    if-eqz v0, :cond_b

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_a

    move-object v4, v0

    :cond_a
    const-string v0, "Only owner is able to interact with"

    invoke-static {v4, v0, v2}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_b

    sget-object v3, Li22/bp;->CH:Li22/bp;

    :cond_b
    :goto_0
    invoke-static {p2}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p1, v3, p2}, Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;-><init>(ILi22/bp;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final G()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;->CJ:Ljava/lang/String;

    return-object v0
.end method

.method public final H()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;->CG:Z

    return v0
.end method

.method public final J()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;->CH:Z

    return v0
.end method

.method public final K()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;->CF:Z

    return v0
.end method
