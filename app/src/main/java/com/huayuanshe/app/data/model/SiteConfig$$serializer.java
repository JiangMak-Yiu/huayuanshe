package com.huayuanshe.app.data.model;

import j5.e;
import j7.d;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import l7.a;
import l7.b;
import m7.a0;
import m7.g0;
import m7.q0;
import m7.v;
import t5.j;

/* loaded from: /root/hys/unzip/classes.dex */
public final class SiteConfig$$serializer implements v {
    public static final SiteConfig$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        SiteConfig$$serializer siteConfig$$serializer = new SiteConfig$$serializer();
        INSTANCE = siteConfig$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.huayuanshe.app.data.model.SiteConfig", siteConfig$$serializer, 3);
        pluginGeneratedSerialDescriptor.k(true, "schema");
        pluginGeneratedSerialDescriptor.k(true, "version");
        pluginGeneratedSerialDescriptor.k(true, "sites");
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private SiteConfig$$serializer() {
    }

    @Override // m7.v
    public KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr;
        kSerializerArr = SiteConfig.$childSerializers;
        return new KSerializer[]{a0.f8407a, g0.f8439a, kSerializerArr[2]};
    }

    @Override // j7.a
    public SiteConfig deserialize(Decoder decoder) {
        KSerializer[] kSerializerArr;
        j.r(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        a a9 = decoder.a(descriptor2);
        kSerializerArr = SiteConfig.$childSerializers;
        a9.w();
        int i9 = 0;
        int i10 = 0;
        List list = null;
        long j9 = 0;
        boolean z8 = true;
        while (z8) {
            int v8 = a9.v(descriptor2);
            if (v8 == -1) {
                z8 = false;
            } else if (v8 == 0) {
                i10 = a9.p(descriptor2, 0);
                i9 |= 1;
            } else if (v8 == 1) {
                j9 = a9.A(descriptor2, 1);
                i9 |= 2;
            } else {
                if (v8 != 2) {
                    throw new d(v8);
                }
                list = (List) a9.k(descriptor2, 2, kSerializerArr[2], list);
                i9 |= 4;
            }
        }
        a9.b(descriptor2);
        return new SiteConfig(i9, i10, j9, list, (q0) null);
    }

    @Override // j7.a
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public void serialize(Encoder encoder, SiteConfig siteConfig) {
        j.r(encoder, "encoder");
        j.r(siteConfig, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        b a9 = encoder.a(descriptor2);
        SiteConfig.write$Self$app_release(siteConfig, a9, descriptor2);
        a9.b(descriptor2);
    }

    @Override // m7.v
    public KSerializer[] typeParametersSerializers() {
        return e.f7103j;
    }
}
