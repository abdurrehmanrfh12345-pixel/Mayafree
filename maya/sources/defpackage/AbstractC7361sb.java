package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: sb, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC7361sb {
    public static final CopyOnWriteArraySet a = new CopyOnWriteArraySet();
    public static final Map b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r2 = C0868Ii1.class.getPackage();
        String name = r2 != null ? r2.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        linkedHashMap.put(C0868Ii1.class.getName(), "okhttp.OkHttpClient");
        linkedHashMap.put(AbstractC5919mp0.class.getName(), "okhttp.Http2");
        linkedHashMap.put(C6885qg2.class.getName(), "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        b = CP0.m(linkedHashMap);
    }
}
