package defpackage;

import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: gE1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4270gE1 {
    public static final HashMap b;
    public static final HashMap c;
    public final HashMap a = new HashMap();

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(C0254Cl.f, Range.create(2160, 4319));
        hashMap.put(C0254Cl.e, Range.create(1080, 1439));
        hashMap.put(C0254Cl.d, Range.create(720, 1079));
        hashMap.put(C0254Cl.c, Range.create(241, 719));
        HashMap hashMap2 = new HashMap();
        c = hashMap2;
        hashMap2.put(0, AbstractC7889ui.a);
        hashMap2.put(1, AbstractC7889ui.c);
    }

    public C4270gE1(List list, HashMap hashMap) {
        HashMap hashMap2;
        Integer num;
        C0254Cl c0254Cl;
        HashMap hashMap3 = b;
        Iterator it = hashMap3.keySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            hashMap2 = c;
            if (!hasNext) {
                break;
            }
            C0254Cl c0254Cl2 = (C0254Cl) it.next();
            this.a.put(new C0150Bl(c0254Cl2, -1), new ArrayList());
            Iterator it2 = hashMap2.keySet().iterator();
            while (it2.hasNext()) {
                this.a.put(new C0150Bl(c0254Cl2, ((Integer) it2.next()).intValue()), new ArrayList());
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            List list2 = (List) this.a.get(new C0150Bl((C0254Cl) entry.getKey(), -1));
            Objects.requireNonNull(list2);
            list2.add((Size) entry.getValue());
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            Size size = (Size) it3.next();
            Iterator it4 = hashMap3.entrySet().iterator();
            while (true) {
                num = null;
                if (!it4.hasNext()) {
                    c0254Cl = null;
                    break;
                }
                Map.Entry entry2 = (Map.Entry) it4.next();
                if (((Range) entry2.getValue()).contains((Range) Integer.valueOf(size.getHeight()))) {
                    c0254Cl = (C0254Cl) entry2.getKey();
                    break;
                }
            }
            if (c0254Cl != null) {
                Iterator it5 = hashMap2.entrySet().iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Map.Entry entry3 = (Map.Entry) it5.next();
                    if (AbstractC7889ui.a(size, (Rational) entry3.getValue(), AbstractC6716q02.b)) {
                        num = (Integer) entry3.getKey();
                        break;
                    }
                }
                if (num != null) {
                    List list3 = (List) this.a.get(new C0150Bl(c0254Cl, num.intValue()));
                    Objects.requireNonNull(list3);
                    list3.add(size);
                }
            }
        }
        for (Map.Entry entry4 : this.a.entrySet()) {
            Size size2 = (Size) hashMap.get(((C0150Bl) entry4.getKey()).a);
            if (size2 != null) {
                Size size3 = AbstractC6716q02.a;
                Collections.sort((List) entry4.getValue(), new C1697Qi(size2.getHeight() * size2.getWidth(), 1));
            }
        }
    }
}
