.class public final Lcom/anthropic/claude/bell/sdk/SdkCallRefused;
.super Ljava/lang/Exception;
.source "SourceFile"


# instance fields
.field public final CF:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Z)V
    .locals 1

    const-string v0, "The Voice SDK refused to make a voice call: "

    invoke-static {v0, p1}, Le8/l;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    iput-boolean p2, p0, Lcom/anthropic/claude/bell/sdk/SdkCallRefused;->CF:Z

    return-void
.end method
