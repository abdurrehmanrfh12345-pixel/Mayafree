package defpackage;

import java.time.ZoneId;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: li0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5641li0 {
    public static final C5641li0 b = new C5641li0(I30.N);
    public final Map a;

    public C5641li0(Map map) {
        this.a = map;
    }

    public final C5641li0 a(C8390wi0 c8390wi0, long j, ZoneId zoneId) {
        long j2 = AS2.j(j, zoneId);
        Map map = this.a;
        HashMap hashMap = new HashMap(map);
        Long valueOf = Long.valueOf(j2);
        C5891mi0 c5891mi0 = (C5891mi0) map.get(Long.valueOf(j2));
        if (c5891mi0 == null) {
            c5891mi0 = new C5891mi0();
        }
        long f = BU2.f(c8390wi0.b, 0L);
        hashMap.put(valueOf, new C5891mi0(c5891mi0.c + f, c5891mi0.a + (c8390wi0.a ? 1 : 0), c5891mi0.b + 1));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Number) entry.getKey()).longValue() > j2 - 21) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return new C5641li0(linkedHashMap);
    }

    public final String b() {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : this.a.entrySet()) {
            long longValue = ((Number) entry.getKey()).longValue();
            C5891mi0 c5891mi0 = (C5891mi0) entry.getValue();
            jSONObject.put(String.valueOf(longValue), new JSONObject().put("k", c5891mi0.a).put("t", c5891mi0.b).put("ms", c5891mi0.c));
        }
        return new JSONObject().put("v", 1).put("days", jSONObject).toString();
    }
}
