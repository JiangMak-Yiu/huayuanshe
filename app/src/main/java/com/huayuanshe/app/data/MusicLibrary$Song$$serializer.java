package com.huayuanshe.app.data;

import com.huayuanshe.app.data.MusicLibrary;
import j5.e;
import j7.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import l7.a;
import l7.b;
import m7.q0;
import m7.u0;
import m7.v;
import t5.j;

/* loaded from: /root/hys/unzip/classes.dex */
public final class MusicLibrary$Song$$serializer implements v {
    public static final MusicLibrary$Song$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        MusicLibrary$Song$$serializer musicLibrary$Song$$serializer = new MusicLibrary$Song$$serializer();
        INSTANCE = musicLibrary$Song$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.huayuanshe.app.data.MusicLibrary.Song", musicLibrary$Song$$serializer, 4);
        pluginGeneratedSerialDescriptor.k(false, "title");
        pluginGeneratedSerialDescriptor.k(false, "artist");
        pluginGeneratedSerialDescriptor.k(false, "url");
        pluginGeneratedSerialDescriptor.k(true, "pic");
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private MusicLibrary$Song$$serializer() {
    }

    @Override // m7.v
    public KSerializer[] childSerializers() {
        u0 u0Var = u0.f8489a;
        return new KSerializer[]{u0Var, u0Var, u0Var, u0Var};
    }

    @Override // j7.a
    public MusicLibrary.Song deserialize(Decoder decoder) {
        j.r(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        a a9 = decoder.a(descriptor2);
        a9.w();
        int i9 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        boolean z8 = true;
        while (z8) {
            int v8 = a9.v(descriptor2);
            if (v8 == -1) {
                z8 = false;
            } else if (v8 == 0) {
                str = a9.n(descriptor2, 0);
                i9 |= 1;
            } else if (v8 == 1) {
                str2 = a9.n(descriptor2, 1);
                i9 |= 2;
            } else if (v8 == 2) {
                str3 = a9.n(descriptor2, 2);
                i9 |= 4;
            } else {
                if (v8 != 3) {
                    throw new d(v8);
                }
                str4 = a9.n(descriptor2, 3);
                i9 |= 8;
            }
        }
        a9.b(descriptor2);
        return new MusicLibrary.Song(i9, str, str2, str3, str4, (q0) null);
    }

    @Override // j7.a
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public void serialize(Encoder encoder, MusicLibrary.Song song) {
        j.r(encoder, "encoder");
        j.r(song, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        b a9 = encoder.a(descriptor2);
        MusicLibrary.Song.write$Self$app_release(song, a9, descriptor2);
        a9.b(descriptor2);
    }

    @Override // m7.v
    public KSerializer[] typeParametersSerializers() {
        return e.f7103j;
    }
}
