package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.util.ArrayMap;
import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: iU1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4836iU1 {
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final C5458kz f;
    public final InputConfiguration g;

    public C4836iU1(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, C5458kz c5458kz, InputConfiguration inputConfiguration) {
        this.a = arrayList;
        this.b = Collections.unmodifiableList(arrayList2);
        this.c = Collections.unmodifiableList(arrayList3);
        this.d = Collections.unmodifiableList(arrayList4);
        this.e = Collections.unmodifiableList(arrayList5);
        this.f = c5458kz;
        this.g = inputConfiguration;
    }

    public static C4836iU1 a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(0);
        ArrayList arrayList3 = new ArrayList(0);
        ArrayList arrayList4 = new ArrayList(0);
        ArrayList arrayList5 = new ArrayList(0);
        HashSet hashSet = new HashSet();
        C0120Bd1 g = C0120Bd1.g();
        Range range = C1086Kl.e;
        ArrayList arrayList6 = new ArrayList();
        C1679Qd1 a = C1679Qd1.a();
        ArrayList arrayList7 = new ArrayList(hashSet);
        C7411sn1 e = C7411sn1.e(g);
        ArrayList arrayList8 = new ArrayList(arrayList6);
        C8380wf2 c8380wf2 = C8380wf2.b;
        ArrayMap arrayMap = new ArrayMap();
        Map map = a.a;
        for (String str : map.keySet()) {
            arrayMap.put(str, map.get(str));
        }
        return new C4836iU1(arrayList, arrayList2, arrayList3, arrayList4, arrayList5, new C5458kz(arrayList7, e, -1, range, arrayList8, false, new C8380wf2(arrayMap), null), null);
    }

    public final List b() {
        ArrayList arrayList = new ArrayList();
        for (C0774Hl c0774Hl : this.a) {
            arrayList.add(c0774Hl.a);
            Iterator it = c0774Hl.b.iterator();
            while (it.hasNext()) {
                arrayList.add((AbstractC4842iW) it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
