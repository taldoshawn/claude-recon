.class public interface abstract Lcom/anthropic/claude/app/ClaudeAppOverlay;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/router/model/Overlay;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/anthropic/claude/app/ClaudeAppOverlay$ArtifactInvitationPage;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$ArtifactLinkViewer;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$BreakSuggestionSheet;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$BuyCreditsBottomSheet;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeArtifactViewer;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeSessionFeedback;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$CreateEnvironment;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$ExperienceSpotlightSheet;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$GroveNoticeBottomSheet;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$ImageGalleryFullScreen;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$LeftPurchase;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryManageWeb;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryPreview;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$None;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$PlanSheetAtARefusedSend;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$QuietHoursNotice;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$RipplingGarden;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$ShareTargetChooser;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$SharedChatFullScreen;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$ShellPlacedViewer;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$StaysUpOverLinks;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerAlone;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerCover;,
        Lcom/anthropic/claude/app/ClaudeAppOverlay$ZazzyCanyon;
    }
.end annotation


# static fields
.field public static final B:Lcom/anthropic/claude/app/ClaudeAppOverlay$ArtifactInvitationPage; = null

.field public static final B0:Lcom/anthropic/claude/app/ClaudeAppOverlay$PlanSheetAtARefusedSend; = null

.field public static final B1:Lcom/anthropic/claude/app/ClaudeAppOverlay$QuietHoursNotice; = null

.field public static final B2:Lcom/anthropic/claude/app/ClaudeAppOverlay$ShareTargetChooser; = null

.field public static final B3:Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet; = null

.field public static final B4:Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerAlone; = null

.field public static final B5:Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerCover; = null

.field public static final B6:Lcom/anthropic/claude/app/ClaudeAppOverlay$ZazzyCanyon; = null

.field public static final C:Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb; = null

.field public static final D:Lcom/anthropic/claude/app/ClaudeAppOverlay$ExperienceSpotlightSheet; = null

.field public static final F:Lcom/anthropic/claude/app/ClaudeAppOverlay$ImageGalleryFullScreen; = null

.field public static final G:Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryManageWeb; = null

.field public static final H:Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryPreview; = null

.field public static final J:Lcom/anthropic/claude/app/ClaudeAppOverlay$None; = null

.field public static final K:Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage; = null

.field public static final L:Lcom/anthropic/claude/app/ClaudeAppOverlay$RipplingGarden; = null

.field public static final M:Lcom/anthropic/claude/app/ClaudeAppOverlay$SharedChatFullScreen; = null

.field public static final N:Lcom/anthropic/claude/app/ClaudeAppOverlay$ArtifactLinkViewer; = null

.field public static final P:Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeArtifactViewer; = null

.field public static final Q:Lcom/anthropic/claude/app/h; = null

.field public static final R:Lcom/anthropic/claude/app/ClaudeAppOverlay$BreakSuggestionSheet; = null

.field public static final S:Lcom/anthropic/claude/app/ClaudeAppOverlay$BuyCreditsBottomSheet; = null

.field public static final T:Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeSessionFeedback; = null

.field public static final V:Lcom/anthropic/claude/app/ClaudeAppOverlay$CreateEnvironment; = null

.field public static final W:Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet; = null

.field public static final X:Lcom/anthropic/claude/app/ClaudeAppOverlay$GroveNoticeBottomSheet; = null

.field public static final Z:Lcom/anthropic/claude/app/ClaudeAppOverlay$LeftPurchase; = null

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.ClaudeAppOverlay\nsm0m1m2m3m4m5m6m7m8m9m:m;=m<m=m>m?m@mAmBmCmDmEmFmGmHmImJ"


# virtual methods
.method public B()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public BH()Z
    .locals 3

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$GroveNoticeBottomSheet;

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    return v2

    :cond_0
    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ExperienceSpotlightSheet;

    if-eqz v0, :cond_1

    check-cast p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ExperienceSpotlightSheet;

    iget-boolean v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ExperienceSpotlightSheet;->C:Z

    return v0

    :cond_1
    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;

    const/4 v1, 0x1

    if-nez v0, :cond_3

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$PlanSheetAtARefusedSend;

    if-nez v0, :cond_3

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$BuyCreditsBottomSheet;

    if-nez v0, :cond_3

    sget-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$LeftPurchase;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$LeftPurchase;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;

    if-nez v0, :cond_3

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ArtifactInvitationPage;

    if-nez v0, :cond_3

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CreateEnvironment;

    if-nez v0, :cond_3

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    if-nez v0, :cond_3

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeSessionFeedback;

    if-nez v0, :cond_3

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryManageWeb;

    if-nez v0, :cond_3

    sget-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$RipplingGarden;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$RipplingGarden;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ZazzyCanyon;

    if-nez v0, :cond_3

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;

    if-eqz v0, :cond_2

    return v2

    :cond_2
    sget-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$QuietHoursNotice;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$QuietHoursNotice;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_3

    sget-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$BreakSuggestionSheet;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$BreakSuggestionSheet;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    sget-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ShareTargetChooser;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$ShareTargetChooser;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    sget-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$None;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$None;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$SharedChatFullScreen;

    if-nez v0, :cond_3

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerAlone;

    if-nez v0, :cond_3

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeArtifactViewer;

    if-nez v0, :cond_3

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ArtifactLinkViewer;

    if-nez v0, :cond_3

    sget-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerCover;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerCover;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ImageGalleryFullScreen;

    if-nez v0, :cond_3

    instance-of p0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryPreview;

    if-nez p0, :cond_3

    invoke-static {}, Lo80/k;->X()V

    return v1

    :cond_3
    return v1
.end method

.method public DW()Z
    .locals 2

    invoke-interface {p0}, Lcom/anthropic/router/model/Overlay;->CH()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$SharedChatFullScreen;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerAlone;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ImageGalleryFullScreen;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeSessionFeedback;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryManageWeb;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ArtifactInvitationPage;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$RipplingGarden;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$RipplingGarden;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ZazzyCanyon;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$QuietHoursNotice;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$QuietHoursNotice;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerCover;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerCover;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$None;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$None;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$PlanSheetAtARefusedSend;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$BuyCreditsBottomSheet;

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$LeftPurchase;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$LeftPurchase;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$GroveNoticeBottomSheet;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ExperienceSpotlightSheet;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CreateEnvironment;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryPreview;

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$BreakSuggestionSheet;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$BreakSuggestionSheet;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ShareTargetChooser;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$ShareTargetChooser;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeArtifactViewer;

    if-nez v0, :cond_1

    instance-of p0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ArtifactLinkViewer;

    if-nez p0, :cond_1

    invoke-static {}, Lo80/k;->X()V

    return v1

    :cond_0
    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ImageGalleryFullScreen;

    if-nez v0, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    return v1
.end method

.method public F3(Lcom/anthropic/router/model/Destination;)Z
    .locals 5

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeArtifactViewer;

    const/4 v4, 0x1

    if-eqz v0, :cond_3

    check-cast p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeArtifactViewer;

    move-object v0, p1

    check-cast v0, Lcom/anthropic/router/model/Destination;

    invoke-static {v0}, Ld26/g;->K(Lcom/anthropic/router/model/Destination;)I

    move-result v0

    if-eqz v0, :cond_1

    if-eq v0, v4, :cond_0

    const/4 v1, 0x0

    const/4 v2, 0x2

    if-ne v0, v2, :cond_2

    check-cast p1, Lcom/anthropic/claude/code/remote/navigation/CodeSharedSession;

    iget-object v1, p1, Lcom/anthropic/claude/code/remote/navigation/CodeSharedSession;->B:Ljava/lang/String;

    goto :goto_0

    :cond_0
    check-cast p1, Lcom/anthropic/claude/code/remote/navigation/SessionRouterLoadingPage;

    iget-object v1, p1, Lcom/anthropic/claude/code/remote/navigation/SessionRouterLoadingPage;->B:Ljava/lang/String;

    goto :goto_0

    :cond_1
    check-cast p1, Lk58/dn;

    invoke-interface {p1}, Lk58/dn;->B35()Ljava/lang/String;

    move-result-object v1

    :cond_2
    :goto_0
    invoke-static {p0, v1}, Lcom/anthropic/claude/app/k;->D(Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeArtifactViewer;Ljava/lang/String;)Z

    move-result v0

    return v0

    :cond_3
    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryPreview;

    const/4 v3, 0x0

    if-eqz v0, :cond_5

    instance-of v0, p1, Lcom/anthropic/claude/project/navigation/ProjectDetails;

    if-eqz v0, :cond_a

    check-cast p1, Lcom/anthropic/claude/project/navigation/ProjectDetails;

    iget-object v0, p1, Lcom/anthropic/claude/project/navigation/ProjectDetails;->B:Li75/cg;

    invoke-virtual {v0}, Li75/cg;->N1()Ljava/lang/String;

    move-result-object v0

    check-cast p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryPreview;

    iget-object v1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryPreview;->D:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_4

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    :cond_4
    if-eqz v2, :cond_a

    goto :goto_1

    :cond_5
    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryManageWeb;

    if-eqz v0, :cond_7

    instance-of v0, p1, Lcom/anthropic/claude/project/navigation/ProjectDetails;

    if-eqz v0, :cond_a

    check-cast p1, Lcom/anthropic/claude/project/navigation/ProjectDetails;

    iget-object v0, p1, Lcom/anthropic/claude/project/navigation/ProjectDetails;->B:Li75/cg;

    invoke-virtual {v0}, Li75/cg;->N1()Ljava/lang/String;

    move-result-object v0

    check-cast p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryManageWeb;

    iget-object v1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryManageWeb;->B:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_6

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    :cond_6
    if-eqz v2, :cond_a

    :goto_1
    return v4

    :cond_7
    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ImageGalleryFullScreen;

    if-eqz v0, :cond_8

    return v3

    :cond_8
    sget-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$None;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$None;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$StaysUpOverLinks;

    if-nez v0, :cond_a

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ExperienceSpotlightSheet;

    if-nez v0, :cond_a

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$SharedChatFullScreen;

    if-nez v0, :cond_a

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerAlone;

    if-nez v0, :cond_a

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ArtifactLinkViewer;

    if-nez v0, :cond_a

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ArtifactInvitationPage;

    if-nez v0, :cond_a

    sget-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerCover;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerCover;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;

    if-nez v0, :cond_a

    sget-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$RipplingGarden;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$RipplingGarden;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ZazzyCanyon;

    if-nez v0, :cond_a

    instance-of p0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;

    if-eqz p0, :cond_9

    return v3

    :cond_9
    invoke-static {}, Lo80/k;->X()V

    :cond_a
    return v3
.end method
