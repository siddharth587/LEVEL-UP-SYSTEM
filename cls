[1mdiff --git a/src/main/java/com/levelup/level_up_backend/entity/Quest.java b/src/main/java/com/levelup/level_up_backend/entity/Quest.java[m
[1mindex 588ffb3..6c8069c 100644[m
[1m--- a/src/main/java/com/levelup/level_up_backend/entity/Quest.java[m
[1m+++ b/src/main/java/com/levelup/level_up_backend/entity/Quest.java[m
[36m@@ -27,6 +27,7 @@[m [mpublic class Quest {[m
     private Integer xpPenalty;[m
     @Enumerated(EnumType.STRING)[m
     private QuestStatus status;[m
[32m+[m[32m    private boolean xpAwarded = false;[m
     @NotNull[m
     @Column(nullable = false)[m
     @FutureOrPresent[m
