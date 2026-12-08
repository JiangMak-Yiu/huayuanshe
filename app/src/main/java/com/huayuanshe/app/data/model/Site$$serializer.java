package com.huayuanshe.app.data.model;

import j5.e;
import j7.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import l7.a;
import l7.b;
import m7.a0;
import m7.f;
import m7.q0;
import m7.u0;
import m7.v;
import org.luaj.vm2.Lua;
import t5.j;

/* loaded from: /root/hys/unzip/classes.dex */
public final class Site$$serializer implements v {
    public static final Site$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Site$$serializer site$$serializer = new Site$$serializer();
        INSTANCE = site$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.huayuanshe.app.data.model.Site", site$$serializer, 14);
        pluginGeneratedSerialDescriptor.k(false, "id");
        pluginGeneratedSerialDescriptor.k(false, "name");
        pluginGeneratedSerialDescriptor.k(false, "url");
        pluginGeneratedSerialDescriptor.k(true, "icon");
        pluginGeneratedSerialDescriptor.k(true, "slot");
        pluginGeneratedSerialDescriptor.k(true, "order");
        pluginGeneratedSerialDescriptor.k(true, "builtin");
        pluginGeneratedSerialDescriptor.k(true, "openMode");
        pluginGeneratedSerialDescriptor.k(true, "ua");
        pluginGeneratedSerialDescriptor.k(true, "allowJs");
        pluginGeneratedSerialDescriptor.k(true, "needLogin");
        pluginGeneratedSerialDescriptor.k(true, "tab");
        pluginGeneratedSerialDescriptor.k(true, "desc");
        pluginGeneratedSerialDescriptor.k(true, "group");
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private Site$$serializer() {
    }

    @Override // m7.v
    public KSerializer[] childSerializers() {
        u0 u0Var = u0.f8489a;
        f fVar = f.f8433a;
        return new KSerializer[]{u0Var, u0Var, u0Var, u0Var, u0Var, a0.f8407a, fVar, u0Var, u0Var, fVar, fVar, u0Var, u0Var, u0Var};
    }

    @Override // j7.a
    public Site deserialize(Decoder decoder) {
        int i9;
        j.r(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        a a9 = decoder.a(descriptor2);
        a9.w();
        int i10 = 0;
        int i11 = 0;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        boolean z11 = true;
        while (z11) {
            int v8 = a9.v(descriptor2);
            switch (v8) {
                case -1:
                    z11 = false;
                    continue;
                case 0:
                    i10 |= 1;
                    str = a9.n(descriptor2, 0);
                    continue;
                case 1:
                    str2 = a9.n(descriptor2, 1);
                    i10 |= 2;
                    continue;
                case 2:
                    i10 |= 4;
                    str3 = a9.n(descriptor2, 2);
                    continue;
                case 3:
                    i10 |= 8;
                    str4 = a9.n(descriptor2, 3);
                    continue;
                case 4:
                    i10 |= 16;
                    str5 = a9.n(descriptor2, 4);
                    continue;
                case 5:
                    i11 = a9.p(descriptor2, 5);
                    i9 = i10 | 32;
                    break;
                case 6:
                    z8 = a9.g(descriptor2, 6);
                    i9 = i10 | 64;
                    break;
                case 7:
                    i10 |= 128;
                    str6 = a9.n(descriptor2, 7);
                    continue;
                case 8:
                    i10 |= 256;
                    str7 = a9.n(descriptor2, 8);
                    continue;
                case 9:
                    z9 = a9.g(descriptor2, 9);
                    i9 = i10 | 512;
                    break;
                case 10:
                    z10 = a9.g(descriptor2, 10);
                    i9 = i10 | 1024;
                    break;
                case 11:
                    i10 |= 2048;
                    str8 = a9.n(descriptor2, 11);
                    continue;
                case 12:
                    i10 |= 4096;
                    str9 = a9.n(descriptor2, 12);
                    continue;
                case Lua.OP_ADD /* 13 */:
                    i10 |= 8192;
                    str10 = a9.n(descriptor2, 13);
                    continue;
                default:
                    throw new d(v8);
            }
            i10 = i9;
        }
        a9.b(descriptor2);
        return new Site(i10, str, str2, str3, str4, str5, i11, z8, str6, str7, z9, z10, str8, str9, str10, (q0) null);
    }

    @Override // j7.a
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public void serialize(Encoder encoder, Site site) {
        j.r(encoder, "encoder");
        j.r(site, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        b a9 = encoder.a(descriptor2);
        Site.write$Self$app_release(site, a9, descriptor2);
        a9.b(descriptor2);
    }

    @Override // m7.v
    public KSerializer[] typeParametersSerializers() {
        return e.f7103j;
    }
}
