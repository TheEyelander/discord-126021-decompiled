package com.discord.models.domain;

import androidx.core.app.NotificationCompat;
import d0.z.d.Intrinsics3;
import java.io.IOException;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import rx.functions.Action1;

/* JADX INFO: renamed from: com.discord.models.domain.StreamCreateOrUpdate$Parser$parse$1, reason: use source file name */
/* JADX INFO: compiled from: ModelApplicationStream.kt */
/* JADX INFO: loaded from: classes.dex */
public final class ModelApplicationStream4<T> implements Action1<String> {
    public final /* synthetic */ Ref$BooleanRef $paused;
    public final /* synthetic */ Model.JsonReader $reader;
    public final /* synthetic */ Ref$ObjectRef $rtcServerId;
    public final /* synthetic */ Ref$ObjectRef $streamKey;
    public final /* synthetic */ Ref$ObjectRef $viewerIds;

    /* JADX INFO: renamed from: com.discord.models.domain.StreamCreateOrUpdate$Parser$parse$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelApplicationStream.kt */
    public final class AnonymousClass1<T> implements Model.JsonReader.ItemFactory<Long> {
        public AnonymousClass1() {
        }

        @Override // com.discord.models.domain.Model.JsonReader.ItemFactory
        public /* bridge */ /* synthetic */ Long get() {
            return get();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.discord.models.domain.Model.JsonReader.ItemFactory
        public final Long get() {
            return Long.valueOf(ModelApplicationStream4.this.$reader.nextLong(0L));
        }
    }

    public ModelApplicationStream4(Ref$ObjectRef ref$ObjectRef, Model.JsonReader jsonReader, Ref$ObjectRef ref$ObjectRef2, Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef3) {
        this.$streamKey = ref$ObjectRef;
        this.$reader = jsonReader;
        this.$rtcServerId = ref$ObjectRef2;
        this.$paused = ref$BooleanRef;
        this.$viewerIds = ref$ObjectRef3;
    }

    @Override // rx.functions.Action1
    public /* bridge */ /* synthetic */ void call(String str) throws IOException {
        call2(str);
    }

    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public final void call2(String str) throws IOException {
        if (str != null) {
            switch (str) {
                case "viewer_ids":
                    this.$viewerIds.element = (T) this.$reader.nextList(new AnonymousClass1());
                    return;
                case "stream_key":
                    Ref$ObjectRef ref$ObjectRef = this.$streamKey;
                    T t = (T) this.$reader.nextStringOrNull();
                    Intrinsics3.checkNotNull(t);
                    ref$ObjectRef.element = t;
                    return;
                case "paused":
                    Ref$BooleanRef ref$BooleanRef = this.$paused;
                    Boolean boolNextBooleanOrNull = this.$reader.nextBooleanOrNull();
                    Intrinsics3.checkNotNullExpressionValue(boolNextBooleanOrNull, "reader.nextBooleanOrNull()");
                    ref$BooleanRef.element = boolNextBooleanOrNull.booleanValue();
                    return;
                case "rtc_server_id":
                    this.$rtcServerId.element = (T) this.$reader.nextStringOrNull();
                    return;
            }
        }
        this.$reader.skipValue();
    }
}
