.class public final Lcom/anthropic/claude/conversation/bardhub/HubConversationStatusException;
.super Ljava/lang/Exception;
.source "SourceFile"


# instance fields
.field public final CF:Ljava/lang/String;

.field public final CG:Ljava/lang/Boolean;

.field public final CH:Z


# direct methods
.method public constructor <init>(ILjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 1

    and-int/lit8 v0, p1, 0x2

    if-eqz v0, :cond_0

    const/4 p4, 0x0

    :cond_0
    and-int/lit8 v0, p1, 0x8

    if-eqz v0, :cond_1

    const/4 p2, 0x0

    :cond_1
    and-int/lit8 v0, p1, 0x10

    if-eqz v0, :cond_2

    const/4 p5, 0x0

    :cond_2
    invoke-direct {p0, p3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    iput-object p4, p0, Lcom/anthropic/claude/conversation/bardhub/HubConversationStatusException;->CF:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/conversation/bardhub/HubConversationStatusException;->CG:Ljava/lang/Boolean;

    iput-boolean p5, p0, Lcom/anthropic/claude/conversation/bardhub/HubConversationStatusException;->CH:Z

    return-void
.end method


# virtual methods
.method public final B()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/conversation/bardhub/HubConversationStatusException;->CH:Z

    return v0
.end method
