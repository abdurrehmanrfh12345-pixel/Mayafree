package defpackage;

import android.util.ArrayMap;
import android.util.Range;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;

/* renamed from: wz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8457wz {
    public final C5458kz a;

    public C8457wz() {
        HashSet hashSet = new HashSet();
        C0120Bd1 g = C0120Bd1.g();
        Range range = C1086Kl.e;
        ArrayList arrayList = new ArrayList();
        C1679Qd1 a = C1679Qd1.a();
        ArrayList arrayList2 = new ArrayList(hashSet);
        C7411sn1 e = C7411sn1.e(g);
        ArrayList arrayList3 = new ArrayList(arrayList);
        C8380wf2 c8380wf2 = C8380wf2.b;
        ArrayMap arrayMap = new ArrayMap();
        Map map = a.a;
        for (String str : map.keySet()) {
            arrayMap.put(str, map.get(str));
        }
        this.a = new C5458kz(arrayList2, e, -1, range, arrayList3, false, new C8380wf2(arrayMap), null);
    }
}
