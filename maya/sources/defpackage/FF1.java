package defpackage;

import android.util.Size;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class FF1 {
    public final LinkedHashMap a = new LinkedHashMap();
    public final TreeMap b = new TreeMap(new JL(false));
    public final C2900am c;
    public final C2900am d;

    public FF1(C4526hF2 c4526hF2) {
        C0254Cl c0254Cl = C0254Cl.c;
        Iterator it = new ArrayList(C0254Cl.k).iterator();
        while (true) {
            C2900am c2900am = null;
            if (!it.hasNext()) {
                break;
            }
            C0254Cl c0254Cl2 = (C0254Cl) it.next();
            AbstractC9082zT2.h("Currently only support ConstantQuality", c0254Cl2 instanceof C0254Cl);
            InterfaceC6481p40 B = c4526hF2.B(c0254Cl2.a);
            if (B != null) {
                B.toString();
                if (!B.c().isEmpty()) {
                    int d = B.d();
                    int a = B.a();
                    List b = B.b();
                    List c = B.c();
                    AbstractC9082zT2.d("Should contain at least one VideoProfile.", !c.isEmpty());
                    c2900am = new C2900am(d, a, Collections.unmodifiableList(new ArrayList(b)), Collections.unmodifiableList(new ArrayList(c)), b.isEmpty() ? null : (C3397cl) b.get(0), (C3898el) c.get(0));
                }
                if (c2900am == null) {
                    Objects.toString(c0254Cl2);
                } else {
                    C3898el c3898el = c2900am.f;
                    this.b.put(new Size(c3898el.e, c3898el.f), c0254Cl2);
                    this.a.put(c0254Cl2, c2900am);
                }
            }
        }
        if (this.a.isEmpty()) {
            this.d = null;
            this.c = null;
        } else {
            ArrayDeque arrayDeque = new ArrayDeque(this.a.values());
            this.c = (C2900am) arrayDeque.peekFirst();
            this.d = (C2900am) arrayDeque.peekLast();
        }
    }

    public final C2900am a(C0254Cl c0254Cl) {
        AbstractC9082zT2.d("Unknown quality: " + c0254Cl, C0254Cl.j.contains(c0254Cl));
        return c0254Cl == C0254Cl.h ? this.c : c0254Cl == C0254Cl.g ? this.d : (C2900am) this.a.get(c0254Cl);
    }
}
