.class final Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:Lg92/c;

.field public final C:Ljava/util/ArrayList;

.field public final D:Lf80/m;

.field public final F:Ld69/ft;

.field public final G:Z

.field public final H:Lp69/k;

.field public final J:Lp69/g;

.field private final content:Ld6/h;


# direct methods
.method public constructor <init>(Ld6/h;Lg92/c;Ljava/util/ArrayList;Lf80/m;Ld69/ft;ZLp69/k;Lp69/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->content:Ld6/h;

    iput-object p2, p0, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->B:Lg92/c;

    iput-object p3, p0, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->C:Ljava/util/ArrayList;

    iput-object p4, p0, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->D:Lf80/m;

    iput-object p5, p0, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->F:Ld69/ft;

    iput-boolean p6, p0, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->G:Z

    iput-object p7, p0, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->H:Lp69/k;

    iput-object p8, p0, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->J:Lp69/g;

    return-void
.end method


# virtual methods
.method public final B()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->G:Z

    return v0
.end method

.method public final C()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->C:Ljava/util/ArrayList;

    return-object v0
.end method

.method public final D()Lp69/k;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->H:Lp69/k;

    return-object v0
.end method

.method public final F()Lp69/g;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->J:Lp69/g;

    return-object v0
.end method

.method public final G()Lf80/m;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->D:Lf80/m;

    return-object v0
.end method

.method public final H()Lg92/c;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->B:Lg92/c;

    return-object v0
.end method

.method public final J()Ld69/ft;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->F:Ld69/ft;

    return-object v0
.end method
