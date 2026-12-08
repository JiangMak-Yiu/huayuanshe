package com.huayuanshe.app.data;

import com.huayuanshe.app.data.MusicLibrary;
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
import m7.q0;
import m7.u0;
import m7.v;
import t5.j;

/* loaded from: /root/hys/unzip/classes.dex */
public final class MusicLibrary$Playlist$$serializer implements v {
    public static final MusicLibrary$Playlist$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        MusicLibrary$Playlist$$serializer musicLibrary$Playlist$$serializer = new MusicLibrary$Playlist$$serializer();
        INSTANCE = musicLibrary$Playlist$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.huayuanshe.app.data.MusicLibrary.Playlist", musicLibrary$Playlist$$serializer, 5);
        pluginGeneratedSerialDescriptor.k(false, "id");
        pluginGeneratedSerialDescriptor.k(false, "name");
        pluginGeneratedSerialDescriptor.k(false, "icon");
        pluginGeneratedSerialDescriptor.k(false, "color");
        pluginGeneratedSerialDescriptor.k(true, "songs");
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private MusicLibrary$Playlist$$serializer() {
    }

    @Override // m7.v
    public KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr;
        kSerializerArr = MusicLibrary.Playlist.$childSerializers;
        u0 u0Var = u0.f8489a;
        return new KSerializer[]{u0Var, u0Var, u0Var, u0Var, kSerializerArr[4]};
    }

    @Override // j7.a
    public MusicLibrary.Playlist deserialize(Decoder decoder) {
        KSerializer[] kSerializerArr;
        j.r(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        a a9 = decoder.a(descriptor2);
        kSerializerArr = MusicLibrary.Playlist.$childSerializers;
        a9.w();
        int i9 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        List list = null;
        boolean z8 = true;
        while (z8) {
            int v8 = a9.v(descriptor2);
            if (v8 == -1) {
                z8 = false;
            } else if (v8 == 0) {
                str = a9.n(descriptor2, 0);
                i9 |= 1;
            } else if (v8 == 1) {
                i9 |= 2;
                str2 = a9.n(descriptor2, 1);
            } else if (v8 == 2) {
                i9 |= 4;
                str3 = a9.n(descriptor2, 2);
            } else if (v8 == 3) {
                i9 |= 8;
                str4 = a9.n(descriptor2, 3);
            } else {
                if (v8 != 4) {
                    throw new d(v8);
                }
                i9 |= 16;
                list = (List) a9.k(descriptor2, 4, kSerializerArr[4], list);
            }
        }
        a9.b(descriptor2);
        return new MusicLibrary.Playlist(i9, str, str2, str3, str4, list, (q0) null);
    }

    @Override // j7.a
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public void serialize(Encoder encoder, MusicLibrary.Playlist playlist) {
        j.r(encoder, "encoder");
        j.r(playlist, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        b a9 = encoder.a(descriptor2);
        MusicLibrary.Playlist.write$Self$app_release(playlist, a9, descriptor2);
        a9.b(descriptor2);
    }

    @Override // m7.v
    public KSerializer[] typeParametersSerializers() {
        return e.f7103j;
    }
}
