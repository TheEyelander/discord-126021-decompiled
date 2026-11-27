package com.discord.models.domain;

import androidx.core.app.NotificationCompat;
import com.discord.api.application.Application;
import com.discord.models.deserialization.gson.InboundGatewayGsonParser;
import java.io.IOException;
import kotlin.jvm.internal.Ref$ObjectRef;
import rx.functions.Action1;

/* JADX INFO: renamed from: com.discord.models.domain.ModelLibraryApplication$Parser$parse$1, reason: use source file name */
/* JADX INFO: compiled from: ModelLibraryApplication.kt */
/* JADX INFO: loaded from: classes.dex */
public final class ModelLibraryApplication2<T> implements Action1<String> {
    public final /* synthetic */ Ref$ObjectRef $application;
    public final /* synthetic */ Ref$ObjectRef $branchId;
    public final /* synthetic */ Ref$ObjectRef $createdAt;
    public final /* synthetic */ Ref$ObjectRef $flags;
    public final /* synthetic */ Model.JsonReader $reader;
    public final /* synthetic */ Ref$ObjectRef $skuId;

    public ModelLibraryApplication2(Ref$ObjectRef ref$ObjectRef, Model.JsonReader jsonReader, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, Ref$ObjectRef ref$ObjectRef4, Ref$ObjectRef ref$ObjectRef5) {
        this.$application = ref$ObjectRef;
        this.$reader = jsonReader;
        this.$createdAt = ref$ObjectRef2;
        this.$skuId = ref$ObjectRef3;
        this.$flags = ref$ObjectRef4;
        this.$branchId = ref$ObjectRef5;
    }

    @Override // rx.functions.Action1
    public /* bridge */ /* synthetic */ void call(String str) throws IOException {
        call2(str);
    }

    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public final void call2(String str) throws IOException {
        if (str != null) {
            switch (str) {
                case "sku_id":
                    this.$skuId.element = (T) this.$reader.nextLongOrNull();
                    return;
                case "branch_id":
                    this.$branchId.element = (T) this.$reader.nextLongOrNull();
                    return;
                case "flags":
                    this.$flags.element = (T) this.$reader.nextIntOrNull();
                    return;
                case "created_at":
                    this.$createdAt.element = (T) this.$reader.nextStringOrNull();
                    return;
                case "application":
                    this.$application.element = (T) ((Application) InboundGatewayGsonParser.fromJson(this.$reader, Application.class));
                    return;
            }
        }
        this.$reader.skipValue();
    }
}
