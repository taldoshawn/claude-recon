.class public final Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerAlone;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/ClaudeAppOverlay;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/ClaudeAppOverlay;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ViewerAlone"
.end annotation


# static fields
.field public static final K:Ll04/fk; = null

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.ClaudeAppOverlay.ViewerAlone\nkind\nshown\nchatId\nkey\nfrom\nneeds\nsession\nc:T:T:V\u00ca?\u00c9:TnVm7?#0n?MnV\u00d2?\u00d3"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Ljava/lang/String;

.field public final D:Ljava/lang/String;

.field public final F:Ljava/lang/String;

.field public final G:Ljava/lang/String;

.field public final H:Lk26/x;

.field public final J:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk26/x;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerAlone;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerAlone;->C:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerAlone;->D:Ljava/lang/String;

    iput-object p4, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerAlone;->F:Ljava/lang/String;

    iput-object p5, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerAlone;->G:Ljava/lang/String;

    iput-object p6, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerAlone;->H:Lk26/x;

    iput-object p7, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerAlone;->J:Ljava/lang/String;

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Ll04/fj;->B:Ll04/fj;

    return-object v0
.end method


# virtual methods
.method public final CH()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "ViewerAlone"

    return-object v0
.end method
