.class public abstract Lcom/anthropic/claude/app/k;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lcom/anthropic/router/model/Overlay;Ljava/lang/String;)Z
    .locals 3

    invoke-static {p0}, Ld26/g;->L(Lcom/anthropic/router/model/Overlay;)I

    move-result v0

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_2

    check-cast p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeArtifactViewer;

    iget-object v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeArtifactViewer;->B:Ld68/gl;

    iget-object v0, v0, Ld68/gl;->C:Ld68/c8;

    instance-of v1, v0, Ld68/c0;

    if-eqz v1, :cond_0

    check-cast v0, Ld68/c0;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ld68/c0;->B39()Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    :cond_1
    check-cast p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ImageGalleryFullScreen;

    iget-object v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ImageGalleryFullScreen;->C:Ljava/lang/String;

    :cond_2
    :goto_1
    if-nez v2, :cond_3

    const/4 v0, 0x0

    return v0

    :cond_3
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    return v0
.end method

.method public static final C(Lcom/anthropic/router/model/Overlay;)Ljava/util/List;
    .locals 4

    instance-of v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p0, Lcom/anthropic/claude/app/ClaudeAppOverlay;

    goto :goto_0

    :cond_0
    move-object p0, v1

    :goto_0
    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    if-eqz p0, :cond_f

    instance-of v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ImageGalleryFullScreen;

    if-eqz v2, :cond_2

    check-cast p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ImageGalleryFullScreen;

    iget-object p0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ImageGalleryFullScreen;->C:Ljava/lang/String;

    if-eqz p0, :cond_1

    new-instance v1, Lk32/bp;

    invoke-direct {v1, p0}, Lk32/bp;-><init>(Ljava/lang/String;)V

    :cond_1
    invoke-static {v1}, Lp52/v;->V(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    :goto_1
    move-object v1, p0

    goto/16 :goto_5

    :cond_2
    instance-of v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerAlone;

    if-eqz v2, :cond_4

    check-cast p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerAlone;

    iget-object p0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerAlone;->D:Ljava/lang/String;

    if-eqz p0, :cond_3

    new-instance v1, Lk32/bp;

    invoke-direct {v1, p0}, Lk32/bp;-><init>(Ljava/lang/String;)V

    :cond_3
    invoke-static {v1}, Lp52/v;->V(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    goto :goto_1

    :cond_4
    instance-of v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeArtifactViewer;

    if-eqz v2, :cond_a

    check-cast p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeArtifactViewer;

    iget-object p0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeArtifactViewer;->B:Ld68/gl;

    iget-object p0, p0, Ld68/gl;->C:Ld68/c8;

    instance-of v2, p0, Ld68/c0;

    if-eqz v2, :cond_5

    check-cast p0, Ld68/c0;

    goto :goto_2

    :cond_5
    move-object p0, v1

    :goto_2
    if-eqz p0, :cond_8

    invoke-virtual {p0}, Ld68/c0;->B39()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_6

    new-instance v3, Lk32/bp;

    invoke-direct {v3, v2}, Lk32/bp;-><init>(Ljava/lang/String;)V

    goto :goto_3

    :cond_6
    move-object v3, v1

    :goto_3
    invoke-virtual {p0}, Ld68/c0;->J6()Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_7

    new-instance v1, Lk32/bp;

    invoke-direct {v1, p0}, Lk32/bp;-><init>(Ljava/lang/String;)V

    :cond_7
    filled-new-array {v3, v1}, [Lk32/bp;

    move-result-object p0

    invoke-static {p0}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    invoke-static {p0}, Lp52/b2;->BS(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    :cond_8
    if-nez v1, :cond_f

    :cond_9
    :goto_4
    move-object v1, v0

    goto/16 :goto_5

    :cond_a
    instance-of v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    if-eqz v2, :cond_c

    check-cast p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    iget-object v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->C:Ljava/lang/String;

    if-eqz v2, :cond_b

    new-instance v1, Lk32/bp;

    invoke-direct {v1, v2}, Lk32/bp;-><init>(Ljava/lang/String;)V

    :cond_b
    invoke-static {v1}, Lp52/v;->V(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    iget-object p0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->G:Ljava/util/List;

    invoke-static {v1, p0}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object p0

    invoke-static {p0}, Lp52/b2;->BS(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p0

    goto :goto_1

    :cond_c
    instance-of v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;

    if-eqz v2, :cond_d

    goto :goto_4

    :cond_d
    sget-object v2, Lcom/anthropic/claude/app/ClaudeAppOverlay$None;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$None;

    invoke-virtual {p0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    instance-of v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ArtifactLinkViewer;

    if-nez v2, :cond_9

    instance-of v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$SharedChatFullScreen;

    if-nez v2, :cond_9

    sget-object v2, Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerCover;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerCover;

    invoke-virtual {p0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    instance-of v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeSessionFeedback;

    if-nez v2, :cond_9

    instance-of v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;

    if-nez v2, :cond_9

    instance-of v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$PlanSheetAtARefusedSend;

    if-nez v2, :cond_9

    instance-of v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$BuyCreditsBottomSheet;

    if-nez v2, :cond_9

    sget-object v2, Lcom/anthropic/claude/app/ClaudeAppOverlay$LeftPurchase;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$LeftPurchase;

    invoke-virtual {p0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    instance-of v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$GroveNoticeBottomSheet;

    if-nez v2, :cond_9

    instance-of v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ExperienceSpotlightSheet;

    if-nez v2, :cond_9

    instance-of v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryPreview;

    if-nez v2, :cond_9

    instance-of v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryManageWeb;

    if-nez v2, :cond_9

    instance-of v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;

    if-nez v2, :cond_9

    instance-of v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ArtifactInvitationPage;

    if-nez v2, :cond_9

    sget-object v2, Lcom/anthropic/claude/app/ClaudeAppOverlay$RipplingGarden;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$RipplingGarden;

    invoke-virtual {p0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    instance-of v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ZazzyCanyon;

    if-nez v2, :cond_9

    instance-of v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CreateEnvironment;

    if-nez v2, :cond_9

    sget-object v2, Lcom/anthropic/claude/app/ClaudeAppOverlay$QuietHoursNotice;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$QuietHoursNotice;

    invoke-virtual {p0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    sget-object v2, Lcom/anthropic/claude/app/ClaudeAppOverlay$BreakSuggestionSheet;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$BreakSuggestionSheet;

    invoke-virtual {p0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    sget-object v2, Lcom/anthropic/claude/app/ClaudeAppOverlay$ShareTargetChooser;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$ShareTargetChooser;

    invoke-virtual {p0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_e

    goto/16 :goto_4

    :cond_e
    invoke-static {}, Lo80/k;->X()V

    return-object v1

    :cond_f
    :goto_5
    if-nez v1, :cond_10

    return-object v0

    :cond_10
    return-object v1
.end method

.method public static final D(Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeArtifactViewer;Ljava/lang/String;)Z
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeArtifactViewer;->B:Ld68/gl;

    iget-object v0, p0, Ld68/gl;->C:Ld68/c8;

    instance-of v1, v0, Ld68/c3;

    if-eqz v1, :cond_0

    check-cast v0, Ld68/c3;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    invoke-interface {v0}, Ld68/c3;->W2()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-static {v0}, Lj77/z;->C0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz p1, :cond_1

    invoke-static {p1}, Lj77/z;->C0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_1
    if-eqz v1, :cond_2

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    return v0

    :cond_2
    const/4 v0, 0x0

    return v0
.end method
