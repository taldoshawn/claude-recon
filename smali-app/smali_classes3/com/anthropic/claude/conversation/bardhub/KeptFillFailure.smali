.class public final Lcom/anthropic/claude/conversation/bardhub/KeptFillFailure;
.super Ljava/lang/IllegalStateException;
.source "SourceFile"


# instance fields
.field public final CF:Lf62/jn;


# direct methods
.method public constructor <init>(Lf62/jn;)V
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lcom/anthropic/claude/conversation/bardhub/KeptFillFailure;->CF:Lf62/jn;

    return-void
.end method


# virtual methods
.method public final B()Lf62/jn;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/conversation/bardhub/KeptFillFailure;->CF:Lf62/jn;

    return-object v0
.end method
