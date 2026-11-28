package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes.dex */
public abstract class Y10 {
    public static final HashMap a;
    public static final HashMap b;
    public static final HashMap c;

    static {
        HashMap hashMap = new HashMap();
        a = hashMap;
        HashMap hashMap2 = new HashMap();
        b = hashMap2;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        c = hashMap4;
        hashMap.put(8, new HashSet(Collections.singletonList(8)));
        hashMap.put(10, new HashSet(Collections.singletonList(10)));
        hashMap.put(0, new HashSet(Arrays.asList(8, 10)));
        hashMap2.put(0, new HashSet(Arrays.asList(0, 1, 2, 3, 4)));
        hashMap2.put(1, new HashSet(Collections.singletonList(0)));
        hashMap2.put(2, new HashSet(Arrays.asList(1, 2, 3, 4)));
        hashMap2.put(3, new HashSet(Collections.singletonList(1)));
        hashMap2.put(4, new HashSet(Collections.singletonList(2)));
        hashMap2.put(5, new HashSet(Collections.singletonList(3)));
        hashMap2.put(6, new HashSet(Collections.singletonList(4)));
        hashMap3.put(0, 1);
        hashMap3.put(1, 3);
        hashMap3.put(2, 4);
        hashMap3.put(3, 5);
        hashMap3.put(4, 6);
        HashMap hashMap5 = new HashMap();
        V10 v10 = V10.d;
        hashMap5.put(v10, 1);
        V10 v102 = V10.e;
        hashMap5.put(v102, 2);
        V10 v103 = V10.f;
        hashMap5.put(v103, 4096);
        V10 v104 = V10.g;
        hashMap5.put(v104, 8192);
        HashMap hashMap6 = new HashMap();
        hashMap6.put(v10, 1);
        hashMap6.put(v102, 2);
        hashMap6.put(v103, 4096);
        hashMap6.put(v104, 8192);
        HashMap hashMap7 = new HashMap();
        hashMap7.put(v10, 1);
        hashMap7.put(v102, 4);
        hashMap7.put(v103, 4096);
        hashMap7.put(v104, 16384);
        HashMap hashMap8 = new HashMap();
        hashMap8.put(V10.h, Integer.valueOf(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE));
        hashMap8.put(V10.i, 512);
        hashMap4.put("video/hevc", hashMap5);
        hashMap4.put("video/av01", hashMap6);
        hashMap4.put("video/x-vnd.on2.vp9", hashMap7);
        hashMap4.put("video/dolby-vision", hashMap8);
    }
}
