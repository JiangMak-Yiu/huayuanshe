package com.huayuanshe.app.data;

import android.content.Context;
import android.support.v4.media.c;
import g6.g;
import h6.m;
import h6.o;
import j5.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import t5.j;
import x6.f;

/* loaded from: /root/hys/unzip/classes.dex */
public final class VideoHistory {
    public static final VideoHistory INSTANCE = new VideoHistory();

    private VideoHistory() {
    }

    private final void save(Context context, List<Entry> list) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = m.H0(list, 50).iterator();
        while (it.hasNext()) {
            JSONObject json = INSTANCE.toJson((Entry) it.next());
            j.p(json, "null cannot be cast to non-null type kotlin.Any");
            jSONArray.put(json);
        }
        Prefs prefs = Prefs.INSTANCE;
        String jSONArray2 = jSONArray.toString();
        j.q(jSONArray2, "toString(...)");
        prefs.set(context, "video_history", jSONArray2);
    }

    private final JSONObject toJson(Entry entry) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", entry.getName());
        jSONObject.put("pic", entry.getPic());
        jSONObject.put("remark", entry.getRemark());
        jSONObject.put("sourceName", entry.getSourceName());
        jSONObject.put("sourceApi", entry.getSourceApi());
        jSONObject.put("vodId", entry.getVodId());
        jSONObject.put("score", new Double(entry.getScore()));
        jSONObject.put("ts", entry.getTs());
        jSONObject.put("epIndex", entry.getEpIndex());
        jSONObject.put("epName", entry.getEpName());
        jSONObject.put("posMs", entry.getPosMs());
        jSONObject.put("durMs", entry.getDurMs());
        return jSONObject;
    }

    public final void add(Context context, String str, String str2, String str3, String str4, String str5, String str6, float f9) {
        Object obj;
        String str7;
        j.r(context, "c");
        j.r(str, "name");
        j.r(str2, "pic");
        j.r(str3, "remark");
        j.r(str4, "sourceName");
        j.r(str5, "sourceApi");
        j.r(str6, "vodId");
        List<Entry> list = list(context);
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            Entry entry = (Entry) obj;
            if (j.f(entry.getVodId(), str6) && j.f(entry.getSourceApi(), str5)) {
                break;
            }
        }
        Entry entry2 = (Entry) obj;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            Entry entry3 = (Entry) obj2;
            if ((j.f(entry3.getVodId(), str6) && j.f(entry3.getSourceApi(), str5)) ? false : true) {
                arrayList.add(obj2);
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        int epIndex = entry2 != null ? entry2.getEpIndex() : -1;
        if (entry2 == null || (str7 = entry2.getEpName()) == null) {
            str7 = "";
        }
        Entry entry4 = new Entry(str, str2, str3, str4, str5, str6, f9, currentTimeMillis, epIndex, str7, entry2 != null ? entry2.getPosMs() : 0L, entry2 != null ? entry2.getDurMs() : 0L);
        JSONArray jSONArray = new JSONArray();
        JSONObject json = toJson(entry4);
        j.p(json, "null cannot be cast to non-null type kotlin.Any");
        jSONArray.put(json);
        Iterator it2 = m.H0(arrayList, 49).iterator();
        while (it2.hasNext()) {
            JSONObject json2 = INSTANCE.toJson((Entry) it2.next());
            j.p(json2, "null cannot be cast to non-null type kotlin.Any");
            jSONArray.put(json2);
        }
        Prefs prefs = Prefs.INSTANCE;
        String jSONArray2 = jSONArray.toString();
        j.q(jSONArray2, "toString(...)");
        prefs.set(context, "video_history", jSONArray2);
    }

    public final void clear(Context context) {
        j.r(context, "c");
        Prefs.INSTANCE.set(context, "video_history", "[]");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [g6.g] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.huayuanshe.app.data.VideoHistory$Entry] */
    public final List<Entry> list(Context context) {
        ?? S;
        j.r(context, "c");
        try {
            JSONArray jSONArray = new JSONArray(Prefs.INSTANCE.get(context, "video_history", "[]"));
            f n02 = e.n0(0, jSONArray.length());
            S = new ArrayList();
            x6.e it = n02.iterator();
            while (it.f12111i) {
                JSONObject optJSONObject = jSONArray.optJSONObject(it.b());
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("name");
                    j.q(optString, "optString(...)");
                    String optString2 = optJSONObject.optString("pic");
                    j.q(optString2, "optString(...)");
                    String optString3 = optJSONObject.optString("remark");
                    j.q(optString3, "optString(...)");
                    String optString4 = optJSONObject.optString("sourceName");
                    j.q(optString4, "optString(...)");
                    String optString5 = optJSONObject.optString("sourceApi");
                    j.q(optString5, "optString(...)");
                    String optString6 = optJSONObject.optString("vodId");
                    j.q(optString6, "optString(...)");
                    Double valueOf = Double.valueOf(optJSONObject.optDouble("score"));
                    r5 = Double.isNaN(valueOf.doubleValue()) ^ true ? valueOf : null;
                    float doubleValue = (float) (r5 != null ? r5.doubleValue() : 0.0d);
                    long optLong = optJSONObject.optLong("ts");
                    int optInt = optJSONObject.optInt("epIndex", -1);
                    String optString7 = optJSONObject.optString("epName");
                    j.q(optString7, "optString(...)");
                    r5 = new Entry(optString, optString2, optString3, optString4, optString5, optString6, doubleValue, optLong, optInt, optString7, optJSONObject.optLong("posMs"), optJSONObject.optLong("durMs"));
                }
                if (r5 != null) {
                    S.add(r5);
                }
            }
        } catch (Throwable th) {
            S = v0.j.S(th);
        }
        o oVar = o.f5543b;
        boolean z8 = S instanceof g;
        o oVar2 = S;
        if (z8) {
            oVar2 = oVar;
        }
        return oVar2;
    }

    public final void remove(Context context, Entry entry) {
        j.r(context, "c");
        j.r(entry, "entry");
        List<Entry> list = list(context);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Entry entry2 = (Entry) obj;
            if ((entry2.getTs() == entry.getTs() && j.f(entry2.getVodId(), entry.getVodId())) ? false : true) {
                arrayList.add(obj);
            }
        }
        save(context, arrayList);
    }

    public final Entry resume(Context context, String str, String str2) {
        Object obj;
        j.r(context, "c");
        j.r(str, "sourceApi");
        j.r(str2, "vodId");
        Iterator<T> it = list(context).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            Entry entry = (Entry) obj;
            if (j.f(entry.getVodId(), str2) && j.f(entry.getSourceApi(), str) && entry.getEpIndex() >= 0) {
                break;
            }
        }
        return (Entry) obj;
    }

    public final void updateProgress(Context context, String str, String str2, int i9, String str3, long j9, long j10) {
        j.r(context, "c");
        j.r(str, "sourceApi");
        j.r(str2, "vodId");
        j.r(str3, "epName");
        if (i9 < 0) {
            return;
        }
        List<Entry> list = list(context);
        Iterator<Entry> it = list.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            Entry next = it.next();
            if (j.f(next.getVodId(), str2) && j.f(next.getSourceApi(), str)) {
                break;
            } else {
                i10++;
            }
        }
        int i11 = i10;
        if (i11 < 0) {
            return;
        }
        Entry entry = list.get(i11);
        boolean z8 = j10 > 0 && j9 >= (((long) 9) * j10) / ((long) 10);
        int i12 = i11;
        Entry copy$default = Entry.copy$default(entry, null, null, null, null, null, null, 0.0f, System.currentTimeMillis(), z8 ? i9 + 1 : i9, str3, z8 ? 0L : j9, j10, 127, null);
        ArrayList arrayList = new ArrayList();
        int i13 = 0;
        for (Object obj : list) {
            int i14 = i13 + 1;
            if (i13 < 0) {
                e.k0();
                throw null;
            }
            int i15 = i12;
            if (i13 != i15) {
                arrayList.add(obj);
            }
            i13 = i14;
            i12 = i15;
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject json = toJson(copy$default);
        j.p(json, "null cannot be cast to non-null type kotlin.Any");
        jSONArray.put(json);
        Iterator it2 = m.H0(arrayList, 49).iterator();
        while (it2.hasNext()) {
            JSONObject json2 = INSTANCE.toJson((Entry) it2.next());
            j.p(json2, "null cannot be cast to non-null type kotlin.Any");
            jSONArray.put(json2);
        }
        Prefs prefs = Prefs.INSTANCE;
        String jSONArray2 = jSONArray.toString();
        j.q(jSONArray2, "toString(...)");
        prefs.set(context, "video_history", jSONArray2);
    }

    public static final class Entry {
        private final long durMs;
        private final int epIndex;
        private final String epName;
        private final String name;
        private final String pic;
        private final long posMs;
        private final String remark;
        private final float score;
        private final String sourceApi;
        private final String sourceName;
        private final long ts;
        private final String vodId;

        public Entry(String str, String str2, String str3, String str4, String str5, String str6, float f9, long j9, int i9, String str7, long j10, long j11) {
            j.r(str, "name");
            j.r(str2, "pic");
            j.r(str3, "remark");
            j.r(str4, "sourceName");
            j.r(str5, "sourceApi");
            j.r(str6, "vodId");
            j.r(str7, "epName");
            this.name = str;
            this.pic = str2;
            this.remark = str3;
            this.sourceName = str4;
            this.sourceApi = str5;
            this.vodId = str6;
            this.score = f9;
            this.ts = j9;
            this.epIndex = i9;
            this.epName = str7;
            this.posMs = j10;
            this.durMs = j11;
        }

        public static /* synthetic */ Entry copy$default(Entry entry, String str, String str2, String str3, String str4, String str5, String str6, float f9, long j9, int i9, String str7, long j10, long j11, int i10, Object obj) {
            return entry.copy((i10 & 1) != 0 ? entry.name : str, (i10 & 2) != 0 ? entry.pic : str2, (i10 & 4) != 0 ? entry.remark : str3, (i10 & 8) != 0 ? entry.sourceName : str4, (i10 & 16) != 0 ? entry.sourceApi : str5, (i10 & 32) != 0 ? entry.vodId : str6, (i10 & 64) != 0 ? entry.score : f9, (i10 & 128) != 0 ? entry.ts : j9, (i10 & 256) != 0 ? entry.epIndex : i9, (i10 & 512) != 0 ? entry.epName : str7, (i10 & 1024) != 0 ? entry.posMs : j10, (i10 & 2048) != 0 ? entry.durMs : j11);
        }

        public final String component1() {
            return this.name;
        }

        public final String component10() {
            return this.epName;
        }

        public final long component11() {
            return this.posMs;
        }

        public final long component12() {
            return this.durMs;
        }

        public final String component2() {
            return this.pic;
        }

        public final String component3() {
            return this.remark;
        }

        public final String component4() {
            return this.sourceName;
        }

        public final String component5() {
            return this.sourceApi;
        }

        public final String component6() {
            return this.vodId;
        }

        public final float component7() {
            return this.score;
        }

        public final long component8() {
            return this.ts;
        }

        public final int component9() {
            return this.epIndex;
        }

        public final Entry copy(String str, String str2, String str3, String str4, String str5, String str6, float f9, long j9, int i9, String str7, long j10, long j11) {
            j.r(str, "name");
            j.r(str2, "pic");
            j.r(str3, "remark");
            j.r(str4, "sourceName");
            j.r(str5, "sourceApi");
            j.r(str6, "vodId");
            j.r(str7, "epName");
            return new Entry(str, str2, str3, str4, str5, str6, f9, j9, i9, str7, j10, j11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) obj;
            return j.f(this.name, entry.name) && j.f(this.pic, entry.pic) && j.f(this.remark, entry.remark) && j.f(this.sourceName, entry.sourceName) && j.f(this.sourceApi, entry.sourceApi) && j.f(this.vodId, entry.vodId) && Float.compare(this.score, entry.score) == 0 && this.ts == entry.ts && this.epIndex == entry.epIndex && j.f(this.epName, entry.epName) && this.posMs == entry.posMs && this.durMs == entry.durMs;
        }

        public final long getDurMs() {
            return this.durMs;
        }

        public final int getEpIndex() {
            return this.epIndex;
        }

        public final String getEpName() {
            return this.epName;
        }

        public final String getName() {
            return this.name;
        }

        public final String getPic() {
            return this.pic;
        }

        public final long getPosMs() {
            return this.posMs;
        }

        public final String getRemark() {
            return this.remark;
        }

        public final float getScore() {
            return this.score;
        }

        public final String getSourceApi() {
            return this.sourceApi;
        }

        public final String getSourceName() {
            return this.sourceName;
        }

        public final long getTs() {
            return this.ts;
        }

        public final String getVodId() {
            return this.vodId;
        }

        public int hashCode() {
            return Long.hashCode(this.durMs) + ((Long.hashCode(this.posMs) + c.c(this.epName, c.b(this.epIndex, (Long.hashCode(this.ts) + ((Float.hashCode(this.score) + c.c(this.vodId, c.c(this.sourceApi, c.c(this.sourceName, c.c(this.remark, c.c(this.pic, this.name.hashCode() * 31, 31), 31), 31), 31), 31)) * 31)) * 31, 31), 31)) * 31);
        }

        public String toString() {
            return "Entry(name=" + this.name + ", pic=" + this.pic + ", remark=" + this.remark + ", sourceName=" + this.sourceName + ", sourceApi=" + this.sourceApi + ", vodId=" + this.vodId + ", score=" + this.score + ", ts=" + this.ts + ", epIndex=" + this.epIndex + ", epName=" + this.epName + ", posMs=" + this.posMs + ", durMs=" + this.durMs + ")";
        }

        public /* synthetic */ Entry(String str, String str2, String str3, String str4, String str5, String str6, float f9, long j9, int i9, String str7, long j10, long j11, int i10, t6.e eVar) {
            this(str, str2, str3, str4, str5, str6, f9, j9, (i10 & 256) != 0 ? -1 : i9, (i10 & 512) != 0 ? "" : str7, (i10 & 1024) != 0 ? 0L : j10, (i10 & 2048) != 0 ? 0L : j11);
        }
    }
}
