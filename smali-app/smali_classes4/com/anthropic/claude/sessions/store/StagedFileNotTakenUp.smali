.class public final Lcom/anthropic/claude/sessions/store/StagedFileNotTakenUp;
.super Ljava/lang/Exception;
.source "SourceFile"


# instance fields
.field public final CF:Ljava/lang/String;

.field public final CG:Ljava/lang/Long;


# direct methods
.method public constructor <init>(Ljava/lang/Long;Ljava/lang/String;)V
    .locals 1

    const-string v0, "The session did not take up a staged file"

    invoke-direct {p0, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lcom/anthropic/claude/sessions/store/StagedFileNotTakenUp;->CF:Ljava/lang/String;

    iput-object p1, p0, Lcom/anthropic/claude/sessions/store/StagedFileNotTakenUp;->CG:Ljava/lang/Long;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 64
    const/4 v0, 0x0

    .line 65
    invoke-direct {p0, v0, p1}, Lcom/anthropic/claude/sessions/store/StagedFileNotTakenUp;-><init>(Ljava/lang/Long;Ljava/lang/String;)V

    return-void
.end method
