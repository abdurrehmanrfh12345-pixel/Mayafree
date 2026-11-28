package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* renamed from: iY2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4853iY2 {
    public static C5308kN1 a(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new C5308kN1();
            }
            HashMap hashMap = new HashMap();
            for (String str : bundle2.keySet()) {
                hashMap.put(str, bundle2.get(str));
            }
            return new C5308kN1(hashMap);
        }
        bundle.setClassLoader(C5308kN1.class.getClassLoader());
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state".toString());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i = 0; i < size; i++) {
            linkedHashMap.put((String) parcelableArrayList.get(i), parcelableArrayList2.get(i));
        }
        return new C5308kN1(linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [Uv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [oK1, java.lang.Object] */
    public static C2477Xv b(InterfaceC2269Vv interfaceC2269Vv) {
        ?? obj = new Object();
        obj.c = new Object();
        C2477Xv c2477Xv = new C2477Xv(obj);
        obj.b = c2477Xv;
        obj.a = interfaceC2269Vv.getClass();
        try {
            Object p = interfaceC2269Vv.p(obj);
            if (p != null) {
                obj.a = p;
            }
        } catch (Exception e) {
            c2477Xv.O.h(e);
        }
        return c2477Xv;
    }

    public static final String c(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }
}
