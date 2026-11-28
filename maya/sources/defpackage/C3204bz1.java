package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: bz1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3204bz1 {
    public static final C3204bz1 a = new Object();
    public static final List b = TK.m("chess", "ludo", "snakes", "carrom");
    public static volatile Map c = I30.N;

    public final synchronized void a(String str, InterfaceC0532Fc1 interfaceC0532Fc1) {
        Map map;
        Map map2 = c;
        if (map2.isEmpty()) {
            map = Collections.singletonMap(str, interfaceC0532Fc1);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
            linkedHashMap.put(str, interfaceC0532Fc1);
            map = linkedHashMap;
        }
        c = map;
    }
}
