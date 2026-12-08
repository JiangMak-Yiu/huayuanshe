package com.huayuanshe.app.data.model;

import c7.d;
import c7.t;
import h6.o;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import l7.b;
import m7.c;
import m7.q0;
import t5.j;
import t6.e;

/* loaded from: /root/hys/unzip/classes.dex */
public final class SiteConfig {
    private final int schema;
    private final List<Site> sites;
    private final long version;
    public static final Companion Companion = new Companion(null);
    private static final KSerializer[] $childSerializers = {null, null, new c(Site$$serializer.INSTANCE)};

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final KSerializer serializer() {
            return SiteConfig$$serializer.INSTANCE;
        }
    }

    public SiteConfig() {
        this(0, 0L, (List) null, 7, (e) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SiteConfig copy$default(SiteConfig siteConfig, int i9, long j9, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i9 = siteConfig.schema;
        }
        if ((i10 & 2) != 0) {
            j9 = siteConfig.version;
        }
        if ((i10 & 4) != 0) {
            list = siteConfig.sites;
        }
        return siteConfig.copy(i9, j9, list);
    }

    public static final /* synthetic */ void write$Self$app_release(SiteConfig siteConfig, b bVar, SerialDescriptor serialDescriptor) {
        KSerializer[] kSerializerArr = $childSerializers;
        if (bVar.o(serialDescriptor) || siteConfig.schema != 1) {
            ((d) bVar).T(0, siteConfig.schema, serialDescriptor);
        }
        if (bVar.o(serialDescriptor) || siteConfig.version != 0) {
            ((d) bVar).U(serialDescriptor, 1, siteConfig.version);
        }
        if (bVar.o(serialDescriptor) || !j.f(siteConfig.sites, o.f5543b)) {
            ((d) bVar).V(serialDescriptor, 2, kSerializerArr[2], siteConfig.sites);
        }
    }

    public final int component1() {
        return this.schema;
    }

    public final long component2() {
        return this.version;
    }

    public final List<Site> component3() {
        return this.sites;
    }

    public final SiteConfig copy(int i9, long j9, List<Site> list) {
        j.r(list, "sites");
        return new SiteConfig(i9, j9, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SiteConfig)) {
            return false;
        }
        SiteConfig siteConfig = (SiteConfig) obj;
        return this.schema == siteConfig.schema && this.version == siteConfig.version && j.f(this.sites, siteConfig.sites);
    }

    public final int getSchema() {
        return this.schema;
    }

    public final List<Site> getSites() {
        return this.sites;
    }

    public final long getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.sites.hashCode() + ((Long.hashCode(this.version) + (Integer.hashCode(this.schema) * 31)) * 31);
    }

    public String toString() {
        return "SiteConfig(schema=" + this.schema + ", version=" + this.version + ", sites=" + this.sites + ")";
    }

    public /* synthetic */ SiteConfig(int i9, int i10, long j9, List list, q0 q0Var) {
        if ((i9 & 0) != 0) {
            t.a0(i9, 0, SiteConfig$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.schema = (i9 & 1) == 0 ? 1 : i10;
        if ((i9 & 2) == 0) {
            this.version = 0L;
        } else {
            this.version = j9;
        }
        if ((i9 & 4) == 0) {
            this.sites = o.f5543b;
        } else {
            this.sites = list;
        }
    }

    public SiteConfig(int i9, long j9, List<Site> list) {
        j.r(list, "sites");
        this.schema = i9;
        this.version = j9;
        this.sites = list;
    }

    public /* synthetic */ SiteConfig(int i9, long j9, List list, int i10, e eVar) {
        this((i10 & 1) != 0 ? 1 : i9, (i10 & 2) != 0 ? 0L : j9, (i10 & 4) != 0 ? o.f5543b : list);
    }
}
