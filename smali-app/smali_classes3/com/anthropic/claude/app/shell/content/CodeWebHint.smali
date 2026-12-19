.class public final Lcom/anthropic/claude/app/shell/content/CodeWebHint;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/router/model/SectionCheckHint;


# instance fields
.field public final B:Ljava/util/List;

.field public final C:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;)V
    .locals 1

    .line 64
    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    .line 65
    invoke-direct {p0, p1, v0}, Lcom/anthropic/claude/app/shell/content/CodeWebHint;-><init>(Ljava/util/List;Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Ljava/util/List;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/shell/content/CodeWebHint;->B:Ljava/util/List;

    iput-object p2, p0, Lcom/anthropic/claude/app/shell/content/CodeWebHint;->C:Ljava/util/List;

    return-void
.end method
