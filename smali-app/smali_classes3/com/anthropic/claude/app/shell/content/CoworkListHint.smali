.class public final Lcom/anthropic/claude/app/shell/content/CoworkListHint;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/shell/WebPageHint;
.implements Lcom/anthropic/router/model/SectionCheckHint;


# instance fields
.field public final B:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/shell/content/CoworkListHint;->B:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final R7(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/app/shell/content/CoworkListHint;->B:Ljava/lang/String;

    invoke-static {p0}, Ld54/cp;->J(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
