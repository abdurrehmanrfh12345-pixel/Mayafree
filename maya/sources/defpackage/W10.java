package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class W10 {
    public static final HashMap a;
    public static final HashMap b;

    static {
        V10 v10;
        HashMap hashMap = new HashMap();
        a = hashMap;
        HashMap hashMap2 = new HashMap();
        b = hashMap2;
        V10 v102 = V10.d;
        hashMap.put(1L, v102);
        hashMap2.put(v102, Collections.singletonList(1L));
        hashMap.put(2L, V10.e);
        hashMap2.put((V10) hashMap.get(2L), Collections.singletonList(2L));
        V10 v103 = V10.f;
        hashMap.put(4L, v103);
        hashMap2.put(v103, Collections.singletonList(4L));
        V10 v104 = V10.g;
        hashMap.put(8L, v104);
        hashMap2.put(v104, Collections.singletonList(8L));
        List asList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator it = asList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            v10 = V10.h;
            if (!hasNext) {
                break;
            }
            a.put((Long) it.next(), v10);
        }
        b.put(v10, asList);
        List asList2 = Arrays.asList(1024L, 2048L, 256L, 512L);
        Iterator it2 = asList2.iterator();
        while (true) {
            boolean hasNext2 = it2.hasNext();
            V10 v105 = V10.i;
            if (!hasNext2) {
                b.put(v105, asList2);
                return;
            } else {
                a.put((Long) it2.next(), v105);
            }
        }
    }

    public static Long a(V10 v10, DynamicRangeProfiles dynamicRangeProfiles) {
        Set supportedProfiles;
        List<Long> list = (List) b.get(v10);
        if (list == null) {
            return null;
        }
        supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        for (Long l : list) {
            if (supportedProfiles.contains(l)) {
                return l;
            }
        }
        return null;
    }

    public static V10 b(long j) {
        return (V10) a.get(Long.valueOf(j));
    }
}
