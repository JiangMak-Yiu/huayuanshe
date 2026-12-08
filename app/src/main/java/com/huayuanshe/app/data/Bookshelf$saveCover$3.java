package com.huayuanshe.app.data;

import com.huayuanshe.app.data.Bookshelf;
import s6.l;
import t5.j;
import t6.h;

/* loaded from: /root/hys/unzip/classes.dex */
public final class Bookshelf$saveCover$3 extends h implements l {
    final /* synthetic */ String $name;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bookshelf$saveCover$3(String str) {
        super(1);
        this.$name = str;
    }

    @Override // s6.l
    public final Bookshelf.Book invoke(Bookshelf.Book book) {
        j.r(book, "it");
        return Bookshelf.Book.copy$default(book, null, null, null, 0L, 0, 0.0f, 0, null, null, this.$name, null, 0, 0, 0L, 15871, null);
    }
}
