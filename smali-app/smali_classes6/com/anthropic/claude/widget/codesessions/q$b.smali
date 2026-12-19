.class public final Lcom/anthropic/claude/widget/codesessions/q$b;
.super Lg51/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/widget/codesessions/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.widget.codesessions.CodeSessionsWidgetSnapshot.Row\nsessionId\ntitle\nrepository\nbranch\nstatus\nupdatedAt\nplace\nc:V\u00d2\u00d3:?T:?T:?T:M:\u00c4:M"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Ljava/lang/String;

.field public final D:Ljava/lang/String;

.field public final F:Ljava/lang/String;

.field public final G:Lk89/b8;

.field public final H:Lp80/n;

.field public final J:Lk89/b7;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk89/b8;Lp80/n;Lk89/b7;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/widget/codesessions/q$b;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/widget/codesessions/q$b;->C:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/widget/codesessions/q$b;->D:Ljava/lang/String;

    iput-object p4, p0, Lcom/anthropic/claude/widget/codesessions/q$b;->F:Ljava/lang/String;

    iput-object p5, p0, Lcom/anthropic/claude/widget/codesessions/q$b;->G:Lk89/b8;

    iput-object p6, p0, Lcom/anthropic/claude/widget/codesessions/q$b;->H:Lp80/n;

    iput-object p7, p0, Lcom/anthropic/claude/widget/codesessions/q$b;->J:Lk89/b7;

    return-void
.end method

.method public static B38(Lcom/anthropic/claude/widget/codesessions/q$b;I)Lcom/anthropic/claude/widget/codesessions/q$b;
    .locals 8

    iget-object v1, p0, Lcom/anthropic/claude/widget/codesessions/q$b;->B:Ljava/lang/String;

    iget-object v2, p0, Lcom/anthropic/claude/widget/codesessions/q$b;->C:Ljava/lang/String;

    and-int/lit8 v0, p1, 0x4

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    iget-object v3, p0, Lcom/anthropic/claude/widget/codesessions/q$b;->D:Ljava/lang/String;

    :cond_0
    and-int/lit8 v0, p1, 0x8

    const/4 v4, 0x0

    if-eqz v0, :cond_1

    iget-object v4, p0, Lcom/anthropic/claude/widget/codesessions/q$b;->F:Ljava/lang/String;

    :cond_1
    and-int/lit8 v0, p1, 0x10

    if-eqz v0, :cond_2

    iget-object v5, p0, Lcom/anthropic/claude/widget/codesessions/q$b;->G:Lk89/b8;

    goto :goto_0

    :cond_2
    sget-object v5, Lk89/b8;->CH:Lk89/b8;

    :goto_0
    iget-object v6, p0, Lcom/anthropic/claude/widget/codesessions/q$b;->H:Lp80/n;

    iget-object v7, p0, Lcom/anthropic/claude/widget/codesessions/q$b;->J:Lk89/b7;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lcom/anthropic/claude/widget/codesessions/q$b;

    invoke-direct/range {v0 .. v7}, Lcom/anthropic/claude/widget/codesessions/q$b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk89/b8;Lp80/n;Lk89/b7;)V

    return-object v0
.end method


# virtual methods
.method public final B39()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/widget/codesessions/q$b;->B:Ljava/lang/String;

    return-object v0
.end method
