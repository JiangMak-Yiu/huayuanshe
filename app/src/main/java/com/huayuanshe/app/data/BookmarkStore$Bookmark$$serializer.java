package com.huayuanshe.app.data;

import com.huayuanshe.app.data.BookmarkStore;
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
import t5.j;

/* loaded from: /root/hys/unzip/classes.dex */
public final class BookmarkStore$Bookmark$$serializer implements v {
    public static final BookmarkStore$Bookmark$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        BookmarkStore$Bookmark$$serializer bookmarkStore$Bookmark$$serializer = new BookmarkStore$Bookmark$$serializer();
        INSTANCE = bookmarkStore$Bookmark$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.huayuanshe.app.data.BookmarkStore.Bookmark", bookmarkStore$Bookmark$$serializer, 9);
        pluginGeneratedSerialDescriptor.k(false, "id");
        pluginGeneratedSerialDescriptor.k(false, "name");
        pluginGeneratedSerialDescriptor.k(false, "url");
        pluginGeneratedSerialDescriptor.k(true, "desc");
        pluginGeneratedSerialDescriptor.k(true, "folder");
        pluginGeneratedSerialDescriptor.k(true, "pinned");
        pluginGeneratedSerialDescriptor.k(true, "order");
        pluginGeneratedSerialDescriptor.k(true, "icon");
        pluginGeneratedSerialDescriptor.k(true, "showOnHome");
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private BookmarkStore$Bookmark$$serializer() {
    }

    @Override // m7.v
    public KSerializer[] childSerializers() {
        u0 u0Var = u0.f8489a;
        f fVar = f.f8433a;
        return new KSerializer[]{u0Var, u0Var, u0Var, u0Var, u0Var, fVar, a0.f8407a, u0Var, fVar};
    }

    @Override // j7.a
    public BookmarkStore.Bookmark deserialize(Decoder decoder) {
        j.r(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        a a9 = decoder.a(descriptor2);
        a9.w();
        int i9 = 0;
        boolean z8 = false;
        int i10 = 0;
        boolean z9 = false;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        boolean z10 = true;
        while (z10) {
            int v8 = a9.v(descriptor2);
            switch (v8) {
                case -1:
                    z10 = false;
                    break;
                case 0:
                    str = a9.n(descriptor2, 0);
                    i9 |= 1;
                    break;
                case 1:
                    str2 = a9.n(descriptor2, 1);
                    i9 |= 2;
                    break;
                case 2:
                    i9 |= 4;
                    str3 = a9.n(descriptor2, 2);
                    break;
                case 3:
                    i9 |= 8;
                    str4 = a9.n(descriptor2, 3);
                    break;
                case 4:
                    i9 |= 16;
                    str5 = a9.n(descriptor2, 4);
                    break;
                case 5:
                    z8 = a9.g(descriptor2, 5);
                    i9 |= 32;
                    break;
                case 6:
                    i10 = a9.p(descriptor2, 6);
                    i9 |= 64;
                    break;
                case 7:
                    i9 |= 128;
                    str6 = a9.n(descriptor2, 7);
                    break;
                case 8:
                    z9 = a9.g(descriptor2, 8);
                    i9 |= 256;
                    break;
                default:
                    throw new d(v8);
            }
        }
        a9.b(descriptor2);
        return new BookmarkStore.Bookmark(i9, str, str2, str3, str4, str5, z8, i10, str6, z9, (q0) null);
    }

    @Override // j7.a
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public void serialize(Encoder encoder, BookmarkStore.Bookmark bookmark) {
        j.r(encoder, "encoder");
        j.r(bookmark, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        b a9 = encoder.a(descriptor2);
        BookmarkStore.Bookmark.write$Self$app_release(bookmark, a9, descriptor2);
        a9.b(descriptor2);
    }

    @Override // m7.v
    public KSerializer[] typeParametersSerializers() {
        return e.f7103j;
    }
}
