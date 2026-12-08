package com.huayuanshe.app.data;

import com.huayuanshe.app.data.Bookshelf;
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
import m7.g0;
import m7.q0;
import m7.u;
import m7.u0;
import m7.v;
import org.luaj.vm2.Lua;
import t5.j;

/* loaded from: /root/hys/unzip/classes.dex */
public final class Bookshelf$Book$$serializer implements v {
    public static final Bookshelf$Book$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Bookshelf$Book$$serializer bookshelf$Book$$serializer = new Bookshelf$Book$$serializer();
        INSTANCE = bookshelf$Book$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.huayuanshe.app.data.Bookshelf.Book", bookshelf$Book$$serializer, 14);
        pluginGeneratedSerialDescriptor.k(false, "id");
        pluginGeneratedSerialDescriptor.k(false, "title");
        pluginGeneratedSerialDescriptor.k(false, "file");
        pluginGeneratedSerialDescriptor.k(false, "addedAt");
        pluginGeneratedSerialDescriptor.k(false, "sizeChars");
        pluginGeneratedSerialDescriptor.k(true, "progress");
        pluginGeneratedSerialDescriptor.k(true, "lastChapter");
        pluginGeneratedSerialDescriptor.k(true, "author");
        pluginGeneratedSerialDescriptor.k(true, "intro");
        pluginGeneratedSerialDescriptor.k(true, "cover");
        pluginGeneratedSerialDescriptor.k(true, "source");
        pluginGeneratedSerialDescriptor.k(true, "fetched");
        pluginGeneratedSerialDescriptor.k(true, "total");
        pluginGeneratedSerialDescriptor.k(true, "lastReadAt");
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private Bookshelf$Book$$serializer() {
    }

    @Override // m7.v
    public KSerializer[] childSerializers() {
        u0 u0Var = u0.f8489a;
        g0 g0Var = g0.f8439a;
        a0 a0Var = a0.f8407a;
        return new KSerializer[]{u0Var, u0Var, u0Var, g0Var, a0Var, u.f8487a, a0Var, u0Var, u0Var, u0Var, u0Var, a0Var, a0Var, g0Var};
    }

    @Override // j7.a
    public Bookshelf.Book deserialize(Decoder decoder) {
        int i9;
        int i10;
        int i11;
        j.r(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        a a9 = decoder.a(descriptor2);
        a9.w();
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        long j9 = 0;
        long j10 = 0;
        float f9 = 0.0f;
        boolean z8 = true;
        while (z8) {
            int v8 = a9.v(descriptor2);
            switch (v8) {
                case -1:
                    z8 = false;
                case 0:
                    i12 |= 1;
                    str = a9.n(descriptor2, 0);
                case 1:
                    str2 = a9.n(descriptor2, 1);
                    i12 |= 2;
                case 2:
                    i10 = i12 | 4;
                    str3 = a9.n(descriptor2, 2);
                    i12 = i10;
                case 3:
                    i9 = i12 | 8;
                    j9 = a9.A(descriptor2, 3);
                    i12 = i9;
                case 4:
                    i13 = a9.p(descriptor2, 4);
                    i11 = i12 | 16;
                    i12 = i11;
                case 5:
                    i10 = i12 | 32;
                    f9 = a9.C(descriptor2, 5);
                    i12 = i10;
                case 6:
                    i14 = a9.p(descriptor2, 6);
                    i11 = i12 | 64;
                    i12 = i11;
                case 7:
                    i10 = i12 | 128;
                    str4 = a9.n(descriptor2, 7);
                    i12 = i10;
                case 8:
                    i10 = i12 | 256;
                    str5 = a9.n(descriptor2, 8);
                    i12 = i10;
                case 9:
                    i10 = i12 | 512;
                    str6 = a9.n(descriptor2, 9);
                    i12 = i10;
                case 10:
                    i10 = i12 | 1024;
                    str7 = a9.n(descriptor2, 10);
                    i12 = i10;
                case 11:
                    i15 = a9.p(descriptor2, 11);
                    i11 = i12 | 2048;
                    i12 = i11;
                case 12:
                    i16 = a9.p(descriptor2, 12);
                    i11 = i12 | 4096;
                    i12 = i11;
                case Lua.OP_ADD /* 13 */:
                    i9 = i12 | 8192;
                    j10 = a9.A(descriptor2, 13);
                    i12 = i9;
                default:
                    throw new d(v8);
            }
        }
        a9.b(descriptor2);
        return new Bookshelf.Book(i12, str, str2, str3, j9, i13, f9, i14, str4, str5, str6, str7, i15, i16, j10, (q0) null);
    }

    @Override // j7.a
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public void serialize(Encoder encoder, Bookshelf.Book book) {
        j.r(encoder, "encoder");
        j.r(book, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        b a9 = encoder.a(descriptor2);
        Bookshelf.Book.write$Self$app_release(book, a9, descriptor2);
        a9.b(descriptor2);
    }

    @Override // m7.v
    public KSerializer[] typeParametersSerializers() {
        return e.f7103j;
    }
}
