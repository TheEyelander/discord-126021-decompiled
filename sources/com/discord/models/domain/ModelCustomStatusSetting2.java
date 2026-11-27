package com.discord.models.domain;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import kotlin.jvm.internal.Ref$ObjectRef;
import rx.functions.Action1;

/* JADX INFO: renamed from: com.discord.models.domain.ModelCustomStatusSetting$Parser$parse$1, reason: use source file name */
/* JADX INFO: compiled from: ModelCustomStatusSetting.kt */
/* JADX INFO: loaded from: classes.dex */
public final class ModelCustomStatusSetting2<T> implements Action1<String> {
    public final /* synthetic */ Ref$ObjectRef $emojiId;
    public final /* synthetic */ Ref$ObjectRef $emojiName;
    public final /* synthetic */ Ref$ObjectRef $expiresAt;
    public final /* synthetic */ Model.JsonReader $reader;
    public final /* synthetic */ Ref$ObjectRef $text;

    public ModelCustomStatusSetting2(Ref$ObjectRef ref$ObjectRef, Model.JsonReader jsonReader, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, Ref$ObjectRef ref$ObjectRef4) {
        this.$text = ref$ObjectRef;
        this.$reader = jsonReader;
        this.$emojiId = ref$ObjectRef2;
        this.$emojiName = ref$ObjectRef3;
        this.$expiresAt = ref$ObjectRef4;
    }

    @Override // rx.functions.Action1
    public /* bridge */ /* synthetic */ void call(String str) throws IOException {
        call2(str);
    }

    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public final void call2(String str) throws IOException {
        if (str != null) {
            switch (str) {
                case "expires_at":
                    this.$expiresAt.element = (T) this.$reader.nextStringOrNull();
                    return;
                case "text":
                    this.$text.element = (T) this.$reader.nextStringOrNull();
                    return;
                case "emoji_name":
                    this.$emojiName.element = (T) this.$reader.nextStringOrNull();
                    return;
                case "emoji_id":
                    this.$emojiId.element = (T) this.$reader.nextLongOrNull();
                    return;
            }
        }
        this.$reader.skipValue();
    }
}
