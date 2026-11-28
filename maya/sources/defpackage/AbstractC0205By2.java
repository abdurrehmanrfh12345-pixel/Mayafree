package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: By2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0205By2 {
    public static final LinkedHashMap a = new LinkedHashMap();

    public static C0725Gy2 a(String str, String str2) {
        C0725Gy2 c0725Gy2;
        LinkedHashMap linkedHashMap = a;
        synchronized (linkedHashMap) {
            b();
            JT1 jt1 = JT1.a;
            c0725Gy2 = (C0725Gy2) linkedHashMap.get(JT1.c(str, str2));
        }
        return c0725Gy2;
    }

    public static void b() {
        long currentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = a;
        Set entrySet = linkedHashMap.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entrySet) {
            if (currentTimeMillis - ((C0725Gy2) ((Map.Entry) obj).getValue()).f > 600000) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.remove(entry.getKey());
            ((C0725Gy2) entry.getValue()).a.delete();
        }
    }

    public static void c(String str, String str2, C0725Gy2 c0725Gy2) {
        File file;
        LinkedHashMap linkedHashMap = a;
        synchronized (linkedHashMap) {
            try {
                b();
                JT1 jt1 = JT1.a;
                C0725Gy2 c0725Gy22 = (C0725Gy2) linkedHashMap.remove(JT1.c(str, str2));
                if (c0725Gy22 != null && !TX2.b(c0725Gy22.a, c0725Gy2.a)) {
                    c0725Gy22.a.delete();
                }
                linkedHashMap.put(JT1.c(str, str2), c0725Gy2);
                while (true) {
                    LinkedHashMap linkedHashMap2 = a;
                    if (linkedHashMap2.size() > 4) {
                        C0725Gy2 c0725Gy23 = (C0725Gy2) linkedHashMap2.remove(SK.J(linkedHashMap2.keySet()));
                        if (c0725Gy23 != null && (file = c0725Gy23.a) != null) {
                            file.delete();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void d(String str, String str2) {
        File file;
        LinkedHashMap linkedHashMap = a;
        synchronized (linkedHashMap) {
            JT1 jt1 = JT1.a;
            C0725Gy2 c0725Gy2 = (C0725Gy2) linkedHashMap.remove(JT1.c(str, str2));
            if (c0725Gy2 != null && (file = c0725Gy2.a) != null) {
                file.delete();
            }
        }
    }
}
