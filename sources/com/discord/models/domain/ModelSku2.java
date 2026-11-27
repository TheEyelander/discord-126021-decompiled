package com.discord.models.domain;

import androidx.core.app.NotificationCompat;
import com.discord.api.application.Application;
import com.discord.models.deserialization.gson.InboundGatewayGsonParser;
import java.io.IOException;
import kotlin.jvm.internal.Ref$ObjectRef;
import rx.functions.Action1;

/* JADX INFO: renamed from: com.discord.models.domain.ModelSku$Parser$parse$1, reason: use source file name */
/* JADX INFO: compiled from: ModelSku.kt */
/* JADX INFO: loaded from: classes.dex */
public final class ModelSku2<T> implements Action1<String> {
    public final /* synthetic */ Ref$ObjectRef $application;
    public final /* synthetic */ Ref$ObjectRef $applicationId;
    public final /* synthetic */ Ref$ObjectRef $flags;
    public final /* synthetic */ Ref$ObjectRef $id;
    public final /* synthetic */ Ref$ObjectRef $name;
    public final /* synthetic */ Ref$ObjectRef $premium;
    public final /* synthetic */ Ref$ObjectRef $price;
    public final /* synthetic */ Model.JsonReader $reader;
    public final /* synthetic */ Ref$ObjectRef $type;

    public ModelSku2(Ref$ObjectRef ref$ObjectRef, Model.JsonReader jsonReader, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, Ref$ObjectRef ref$ObjectRef4, Ref$ObjectRef ref$ObjectRef5, Ref$ObjectRef ref$ObjectRef6, Ref$ObjectRef ref$ObjectRef7, Ref$ObjectRef ref$ObjectRef8) {
        this.$applicationId = ref$ObjectRef;
        this.$reader = jsonReader;
        this.$name = ref$ObjectRef2;
        this.$id = ref$ObjectRef3;
        this.$application = ref$ObjectRef4;
        this.$premium = ref$ObjectRef5;
        this.$type = ref$ObjectRef6;
        this.$price = ref$ObjectRef7;
        this.$flags = ref$ObjectRef8;
    }

    @Override // rx.functions.Action1
    public /* bridge */ /* synthetic */ void call(String str) throws IOException {
        call2(str);
    }

    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public final void call2(String str) throws IOException {
        if (str != null) {
            switch (str) {
                case "application_id":
                    this.$applicationId.element = (T) this.$reader.nextLongOrNull();
                    return;
                case "premium":
                    this.$premium.element = (T) this.$reader.nextBooleanOrNull();
                    return;
                case "id":
                    this.$id.element = (T) this.$reader.nextLongOrNull();
                    return;
                case "name":
                    this.$name.element = (T) this.$reader.nextStringOrNull();
                    return;
                case "type":
                    this.$type.element = (T) this.$reader.nextIntOrNull();
                    return;
                case "flags":
                    this.$flags.element = (T) this.$reader.nextIntOrNull();
                    return;
                case "price":
                    this.$price.element = (T) ModelSku.Price.Parser.INSTANCE.parse(this.$reader);
                    return;
                case "application":
                    this.$application.element = (T) ((Application) InboundGatewayGsonParser.fromJson(this.$reader, Application.class));
                    return;
            }
        }
        this.$reader.skipValue();
    }
}
