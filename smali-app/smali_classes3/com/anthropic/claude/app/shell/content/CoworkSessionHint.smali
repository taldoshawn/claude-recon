.class public final Lcom/anthropic/claude/app/shell/content/CoworkSessionHint;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/shell/content/CodeSessionWebLink;
.implements Lcom/anthropic/router/model/SectionCheckHint;


# instance fields
.field public final B:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/shell/content/CoworkSessionHint;->B:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 64
    invoke-direct {p0, p1}, Lcom/anthropic/claude/app/shell/content/CoworkSessionHint;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final R7(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    sget-object v0, Ld54/cp;->B:Ll04/g0;

    const-string v1, "cowork"

    iget-object p0, p0, Lcom/anthropic/claude/app/shell/content/CoworkSessionHint;->B:Ljava/lang/String;

    filled-new-array {v1, p0}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    sget-object v2, Lp52/b9;->CF:Lp52/b9;

    invoke-static {v0, p1, v1, v2}, Lj77/w;->C1(Ll04/g0;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
