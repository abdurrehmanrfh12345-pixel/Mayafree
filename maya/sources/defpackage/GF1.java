package defpackage;

import android.util.Size;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class GF1 implements InterfaceC8690xu2 {
    public final C4521hE1 b;
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public GF1(InterfaceC0822Hx interfaceC0822Hx) {
        InterfaceC6231o40 k = interfaceC0822Hx.k();
        Iterator it = interfaceC0822Hx.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            V10 v10 = (V10) it.next();
            if (Integer.valueOf(v10.a).equals(3) && v10.b == 10) {
                k = new C4526hF2(k);
                break;
            }
        }
        this.b = new C4521hE1(new WW(k, interfaceC0822Hx.l()), interfaceC0822Hx, KX.a);
        for (V10 v102 : interfaceC0822Hx.a()) {
            FF1 ff1 = new FF1(new C4526hF2(this.b, v102));
            if (!new ArrayList(ff1.a.keySet()).isEmpty()) {
                this.c.put(v102, ff1);
            }
        }
    }

    public static boolean e(V10 v10) {
        int i = v10.a;
        return (i == 0 || i == 2 || v10.b == 0) ? false : true;
    }

    @Override // defpackage.InterfaceC8690xu2
    public final C2900am a(C0254Cl c0254Cl, V10 v10) {
        FF1 d = d(v10);
        if (d == null) {
            return null;
        }
        return d.a(c0254Cl);
    }

    @Override // defpackage.InterfaceC8690xu2
    public final C2900am b(Size size, V10 v10) {
        C0254Cl c0254Cl;
        FF1 d = d(v10);
        C2900am c2900am = null;
        if (d != null) {
            TreeMap treeMap = d.b;
            Map.Entry ceilingEntry = treeMap.ceilingEntry(size);
            if (ceilingEntry != null) {
                c0254Cl = (C0254Cl) ceilingEntry.getValue();
            } else {
                Map.Entry floorEntry = treeMap.floorEntry(size);
                c0254Cl = floorEntry != null ? (C0254Cl) floorEntry.getValue() : C0254Cl.i;
            }
            Objects.toString(c0254Cl);
            Objects.toString(size);
            if (c0254Cl != C0254Cl.i && (c2900am = d.a(c0254Cl)) == null) {
                throw new AssertionError("Camera advertised available quality but did not produce EncoderProfiles for advertised quality.");
            }
        }
        return c2900am;
    }

    @Override // defpackage.InterfaceC8690xu2
    public final ArrayList c(V10 v10) {
        FF1 d = d(v10);
        return d == null ? new ArrayList() : new ArrayList(d.a.keySet());
    }

    public final FF1 d(V10 v10) {
        boolean z;
        boolean e = e(v10);
        HashMap hashMap = this.c;
        if (e) {
            return (FF1) hashMap.get(v10);
        }
        HashMap hashMap2 = this.d;
        if (hashMap2.containsKey(v10)) {
            return (FF1) hashMap2.get(v10);
        }
        Set<V10> keySet = hashMap.keySet();
        if (e(v10)) {
            z = keySet.contains(v10);
        } else {
            for (V10 v102 : keySet) {
                AbstractC9082zT2.h("Fully specified range is not actually fully specified.", e(v102));
                int i = v10.b;
                if (i == 0 || i == v102.b) {
                    AbstractC9082zT2.h("Fully specified range is not actually fully specified.", e(v102));
                    int i2 = v10.a;
                    if (i2 != 0) {
                        int i3 = v102.a;
                        if ((i2 != 2 || i3 == 1) && i2 != i3) {
                        }
                    }
                    z = true;
                    break;
                }
            }
            z = false;
        }
        FF1 ff1 = !z ? null : new FF1(new C4526hF2(this.b, v10));
        hashMap2.put(v10, ff1);
        return ff1;
    }
}
