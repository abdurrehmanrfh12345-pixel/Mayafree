package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: fD0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4014fD0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4265gD0 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ Double T;
    public final /* synthetic */ XC0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4014fD0(C4265gD0 c4265gD0, long j, Double d, XC0 xc0, CS cs) {
        super(2, cs);
        this.R = c4265gD0;
        this.S = j;
        this.T = d;
        this.U = xc0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C4014fD0 c4014fD0 = (C4014fD0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4014fD0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4014fD0(this.R, this.S, this.T, this.U, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005e A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:4:0x000e, B:6:0x0026, B:7:0x0028, B:9:0x002f, B:12:0x003a, B:13:0x0043, B:15:0x005e, B:16:0x006b, B:22:0x0063, B:23:0x0040), top: B:3:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0063 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:4:0x000e, B:6:0x0026, B:7:0x0028, B:9:0x002f, B:12:0x003a, B:13:0x0043, B:15:0x005e, B:16:0x006b, B:22:0x0063, B:23:0x0040), top: B:3:0x000e }] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Map map;
        Map map2;
        LX2.c(obj);
        C4265gD0 c4265gD0 = this.R;
        Object obj2 = c4265gD0.b;
        long j = this.S;
        Double d = this.T;
        XC0 xc0 = this.U;
        synchronized (obj2) {
            try {
                c4265gD0.b();
                Map map3 = (Map) ((Map) c4265gD0.g.getValue()).get(new Long(j));
                if (map3 == null) {
                    map3 = I30.N;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(map3);
                if (d != null && d.doubleValue() > 0.0d) {
                    linkedHashMap.put(xc0, d);
                    List list = (List) c4265gD0.e.getValue();
                    map = (Map) c4265gD0.g.getValue();
                    Long l = new Long(j);
                    if (map.isEmpty()) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
                        linkedHashMap2.put(l, linkedHashMap);
                        map2 = linkedHashMap2;
                    } else {
                        map2 = Collections.singletonMap(l, linkedHashMap);
                    }
                    c4265gD0.c(list, map2);
                }
                linkedHashMap.remove(xc0);
                List list2 = (List) c4265gD0.e.getValue();
                map = (Map) c4265gD0.g.getValue();
                Long l2 = new Long(j);
                if (map.isEmpty()) {
                }
                c4265gD0.c(list2, map2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return C0589Fq2.a;
    }
}
