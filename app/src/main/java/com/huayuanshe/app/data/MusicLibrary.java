package com.huayuanshe.app.data;

import android.content.Context;
import android.content.SharedPreferences;
import android.support.v4.media.c;
import c7.d;
import c7.t;
import g6.g;
import h6.m;
import h6.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import m7.q0;
import n7.b;
import p.a;
import t5.j;
import t6.e;

/* loaded from: /root/hys/unzip/classes.dex */
public final class MusicLibrary {
    private static final String KEY = "music_playlists";
    public static final MusicLibrary INSTANCE = new MusicLibrary();
    private static final b json = d.u(MusicLibrary$json$1.INSTANCE);

    public static final class Song {
        public static final Companion Companion = new Companion(null);
        private final String artist;
        private final String pic;
        private final String title;
        private final String url;

        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(e eVar) {
                this();
            }

            public final KSerializer serializer() {
                return MusicLibrary$Song$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Song(int i9, String str, String str2, String str3, String str4, q0 q0Var) {
            if (7 != (i9 & 7)) {
                t.a0(i9, 7, MusicLibrary$Song$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.title = str;
            this.artist = str2;
            this.url = str3;
            if ((i9 & 8) == 0) {
                this.pic = "";
            } else {
                this.pic = str4;
            }
        }

        public static /* synthetic */ Song copy$default(Song song, String str, String str2, String str3, String str4, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                str = song.title;
            }
            if ((i9 & 2) != 0) {
                str2 = song.artist;
            }
            if ((i9 & 4) != 0) {
                str3 = song.url;
            }
            if ((i9 & 8) != 0) {
                str4 = song.pic;
            }
            return song.copy(str, str2, str3, str4);
        }

        public static final /* synthetic */ void write$Self$app_release(Song song, l7.b bVar, SerialDescriptor serialDescriptor) {
            d dVar = (d) bVar;
            dVar.W(serialDescriptor, 0, song.title);
            dVar.W(serialDescriptor, 1, song.artist);
            dVar.W(serialDescriptor, 2, song.url);
            if (dVar.o(serialDescriptor) || !j.f(song.pic, "")) {
                dVar.W(serialDescriptor, 3, song.pic);
            }
        }

        public final String component1() {
            return this.title;
        }

        public final String component2() {
            return this.artist;
        }

        public final String component3() {
            return this.url;
        }

        public final String component4() {
            return this.pic;
        }

        public final Song copy(String str, String str2, String str3, String str4) {
            j.r(str, "title");
            j.r(str2, "artist");
            j.r(str3, "url");
            j.r(str4, "pic");
            return new Song(str, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Song)) {
                return false;
            }
            Song song = (Song) obj;
            return j.f(this.title, song.title) && j.f(this.artist, song.artist) && j.f(this.url, song.url) && j.f(this.pic, song.pic);
        }

        public final String getArtist() {
            return this.artist;
        }

        public final String getPic() {
            return this.pic;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.pic.hashCode() + c.c(this.url, c.c(this.artist, this.title.hashCode() * 31, 31), 31);
        }

        public String toString() {
            return "Song(title=" + this.title + ", artist=" + this.artist + ", url=" + this.url + ", pic=" + this.pic + ")";
        }

        public Song(String str, String str2, String str3, String str4) {
            j.r(str, "title");
            j.r(str2, "artist");
            j.r(str3, "url");
            j.r(str4, "pic");
            this.title = str;
            this.artist = str2;
            this.url = str3;
            this.pic = str4;
        }

        public /* synthetic */ Song(String str, String str2, String str3, String str4, int i9, e eVar) {
            this(str, str2, str3, (i9 & 8) != 0 ? "" : str4);
        }
    }

    private MusicLibrary() {
    }

    private final void save(Context context, List<Playlist> list) {
        SharedPreferences.Editor edit = context.getSharedPreferences("hy_prefs", 0).edit();
        b bVar = json;
        bVar.getClass();
        edit.putString(KEY, bVar.b(new m7.c(Playlist.Companion.serializer()), list)).apply();
    }

    public final boolean addSong(Context context, String str, Song song) {
        boolean z8;
        j.r(context, "context");
        j.r(str, "playlistId");
        j.r(song, "song");
        ArrayList L0 = m.L0(list(context));
        Iterator it = L0.iterator();
        int i9 = 0;
        while (true) {
            if (!it.hasNext()) {
                i9 = -1;
                break;
            }
            if (j.f(((Playlist) it.next()).getId(), str)) {
                break;
            }
            i9++;
        }
        if (i9 < 0) {
            return false;
        }
        List<Song> songs = ((Playlist) L0.get(i9)).getSongs();
        if (!(songs instanceof Collection) || !songs.isEmpty()) {
            Iterator<T> it2 = songs.iterator();
            while (it2.hasNext()) {
                if (j.f(((Song) it2.next()).getUrl(), song.getUrl())) {
                    z8 = true;
                    break;
                }
            }
        }
        z8 = false;
        if (z8) {
            return false;
        }
        L0.set(i9, Playlist.copy$default((Playlist) L0.get(i9), null, null, null, null, m.E0(song, ((Playlist) L0.get(i9)).getSongs()), 15, null));
        save(context, L0);
        return true;
    }

    public final Playlist create(Context context, String str, String str2, String str3) {
        j.r(context, "context");
        j.r(str, "name");
        j.r(str2, "icon");
        j.r(str3, "color");
        Playlist playlist = new Playlist(a.i("pl_", Long.toString(System.currentTimeMillis(), 36)), str, str2, str3, (List) null, 16, (e) null);
        save(context, m.E0(playlist, list(context)));
        return playlist;
    }

    public final void delete(Context context, String str) {
        j.r(context, "context");
        j.r(str, "id");
        List<Playlist> list = list(context);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!j.f(((Playlist) obj).getId(), str)) {
                arrayList.add(obj);
            }
        }
        save(context, arrayList);
    }

    public final List<Playlist> list(Context context) {
        Object S;
        String str = "";
        j.r(context, "context");
        try {
            b bVar = json;
            String string = context.getSharedPreferences("hy_prefs", 0).getString(KEY, "");
            if (string != null) {
                str = string;
            }
            bVar.getClass();
            S = (List) bVar.a(new m7.c(Playlist.Companion.serializer()), str);
        } catch (Throwable th) {
            S = v0.j.S(th);
        }
        Object obj = o.f5543b;
        if (S instanceof g) {
            S = obj;
        }
        return (List) S;
    }

    public final void removeSong(Context context, String str, int i9) {
        j.r(context, "context");
        j.r(str, "playlistId");
        ArrayList L0 = m.L0(list(context));
        Iterator it = L0.iterator();
        boolean z8 = false;
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            } else if (j.f(((Playlist) it.next()).getId(), str)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 < 0) {
            return;
        }
        ArrayList L02 = m.L0(((Playlist) L0.get(i10)).getSongs());
        if (i9 >= 0 && i9 < L02.size()) {
            z8 = true;
        }
        if (z8) {
            L02.remove(i9);
            L0.set(i10, Playlist.copy$default((Playlist) L0.get(i10), null, null, null, null, L02, 15, null));
            save(context, L0);
        }
    }

    public final void update(Context context, String str, String str2, String str3, String str4) {
        j.r(context, "context");
        j.r(str, "id");
        ArrayList L0 = m.L0(list(context));
        Iterator it = L0.iterator();
        int i9 = 0;
        while (true) {
            if (!it.hasNext()) {
                i9 = -1;
                break;
            } else if (j.f(((Playlist) it.next()).getId(), str)) {
                break;
            } else {
                i9++;
            }
        }
        if (i9 < 0) {
            return;
        }
        L0.set(i9, Playlist.copy$default((Playlist) L0.get(i9), null, str2 == null ? ((Playlist) L0.get(i9)).getName() : str2, str3 == null ? ((Playlist) L0.get(i9)).getIcon() : str3, str4 == null ? ((Playlist) L0.get(i9)).getColor() : str4, null, 17, null));
        save(context, L0);
    }

    public static final class Playlist {
        private final String color;
        private final String icon;
        private final String id;
        private final String name;
        private final List<Song> songs;
        public static final Companion Companion = new Companion(null);
        private static final KSerializer[] $childSerializers = {null, null, null, null, new m7.c(MusicLibrary$Song$$serializer.INSTANCE)};

        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(e eVar) {
                this();
            }

            public final KSerializer serializer() {
                return MusicLibrary$Playlist$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Playlist(int i9, String str, String str2, String str3, String str4, List list, q0 q0Var) {
            if (15 != (i9 & 15)) {
                t.a0(i9, 15, MusicLibrary$Playlist$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.id = str;
            this.name = str2;
            this.icon = str3;
            this.color = str4;
            if ((i9 & 16) == 0) {
                this.songs = o.f5543b;
            } else {
                this.songs = list;
            }
        }

        public static /* synthetic */ Playlist copy$default(Playlist playlist, String str, String str2, String str3, String str4, List list, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                str = playlist.id;
            }
            if ((i9 & 2) != 0) {
                str2 = playlist.name;
            }
            String str5 = str2;
            if ((i9 & 4) != 0) {
                str3 = playlist.icon;
            }
            String str6 = str3;
            if ((i9 & 8) != 0) {
                str4 = playlist.color;
            }
            String str7 = str4;
            if ((i9 & 16) != 0) {
                list = playlist.songs;
            }
            return playlist.copy(str, str5, str6, str7, list);
        }

        public static final /* synthetic */ void write$Self$app_release(Playlist playlist, l7.b bVar, SerialDescriptor serialDescriptor) {
            KSerializer[] kSerializerArr = $childSerializers;
            d dVar = (d) bVar;
            dVar.W(serialDescriptor, 0, playlist.id);
            dVar.W(serialDescriptor, 1, playlist.name);
            dVar.W(serialDescriptor, 2, playlist.icon);
            dVar.W(serialDescriptor, 3, playlist.color);
            if (dVar.o(serialDescriptor) || !j.f(playlist.songs, o.f5543b)) {
                dVar.V(serialDescriptor, 4, kSerializerArr[4], playlist.songs);
            }
        }

        public final String component1() {
            return this.id;
        }

        public final String component2() {
            return this.name;
        }

        public final String component3() {
            return this.icon;
        }

        public final String component4() {
            return this.color;
        }

        public final List<Song> component5() {
            return this.songs;
        }

        public final Playlist copy(String str, String str2, String str3, String str4, List<Song> list) {
            j.r(str, "id");
            j.r(str2, "name");
            j.r(str3, "icon");
            j.r(str4, "color");
            j.r(list, "songs");
            return new Playlist(str, str2, str3, str4, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Playlist)) {
                return false;
            }
            Playlist playlist = (Playlist) obj;
            return j.f(this.id, playlist.id) && j.f(this.name, playlist.name) && j.f(this.icon, playlist.icon) && j.f(this.color, playlist.color) && j.f(this.songs, playlist.songs);
        }

        public final String getColor() {
            return this.color;
        }

        public final String getIcon() {
            return this.icon;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final List<Song> getSongs() {
            return this.songs;
        }

        public int hashCode() {
            return this.songs.hashCode() + c.c(this.color, c.c(this.icon, c.c(this.name, this.id.hashCode() * 31, 31), 31), 31);
        }

        public String toString() {
            return "Playlist(id=" + this.id + ", name=" + this.name + ", icon=" + this.icon + ", color=" + this.color + ", songs=" + this.songs + ")";
        }

        public Playlist(String str, String str2, String str3, String str4, List<Song> list) {
            j.r(str, "id");
            j.r(str2, "name");
            j.r(str3, "icon");
            j.r(str4, "color");
            j.r(list, "songs");
            this.id = str;
            this.name = str2;
            this.icon = str3;
            this.color = str4;
            this.songs = list;
        }

        public /* synthetic */ Playlist(String str, String str2, String str3, String str4, List list, int i9, e eVar) {
            this(str, str2, str3, str4, (i9 & 16) != 0 ? o.f5543b : list);
        }
    }
}
