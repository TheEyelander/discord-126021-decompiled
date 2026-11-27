package com.discord.models.domain;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$LongRef;
import rx.functions.Action1;

/* JADX INFO: renamed from: com.discord.models.domain.ModelReadState$Parser$parse$1, reason: use source file name */
/* JADX INFO: compiled from: ModelReadState.kt */
/* JADX INFO: loaded from: classes.dex */
public final class ModelReadState2<T> implements Action1<String> {
    public final /* synthetic */ Ref$LongRef $channelId;
    public final /* synthetic */ Ref$LongRef $id;
    public final /* synthetic */ Ref$LongRef $lastMessageId;
    public final /* synthetic */ Ref$IntRef $mentionCount;
    public final /* synthetic */ Ref$LongRef $messageId;
    public final /* synthetic */ Model.JsonReader $reader;
    public final /* synthetic */ Ref$IntRef $version;

    public ModelReadState2(Ref$LongRef ref$LongRef, Model.JsonReader jsonReader, Ref$IntRef ref$IntRef, Ref$LongRef ref$LongRef2, Ref$LongRef ref$LongRef3, Ref$LongRef ref$LongRef4, Ref$IntRef ref$IntRef2) {
        this.$id = ref$LongRef;
        this.$reader = jsonReader;
        this.$mentionCount = ref$IntRef;
        this.$lastMessageId = ref$LongRef2;
        this.$messageId = ref$LongRef3;
        this.$channelId = ref$LongRef4;
        this.$version = ref$IntRef2;
    }

    @Override // rx.functions.Action1
    public /* bridge */ /* synthetic */ void call(String str) throws IOException {
        call2(str);
    }

    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public final void call2(String str) throws IOException {
        if (str != null) {
            switch (str) {
                case "channel_id":
                    Ref$LongRef ref$LongRef = this.$channelId;
                    ref$LongRef.element = this.$reader.nextLong(ref$LongRef.element);
                    return;
                case "message_id":
                    Ref$LongRef ref$LongRef2 = this.$messageId;
                    ref$LongRef2.element = this.$reader.nextLong(ref$LongRef2.element);
                    return;
                case "last_message_id":
                    Ref$LongRef ref$LongRef3 = this.$lastMessageId;
                    ref$LongRef3.element = this.$reader.nextLong(ref$LongRef3.element);
                    return;
                case "id":
                    this.$id.element = this.$reader.nextLong(0L);
                    return;
                case "version":
                    Ref$IntRef ref$IntRef = this.$version;
                    ref$IntRef.element = this.$reader.nextInt(ref$IntRef.element);
                    return;
                case "mention_count":
                    Ref$IntRef ref$IntRef2 = this.$mentionCount;
                    ref$IntRef2.element = this.$reader.nextInt(ref$IntRef2.element);
                    return;
            }
        }
        this.$reader.skipValue();
    }
}
