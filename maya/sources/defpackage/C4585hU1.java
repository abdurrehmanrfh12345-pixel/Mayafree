package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: hU1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4585hU1 extends AbstractC3832eU1 {
    public static final List k = Arrays.asList(1, 5, 3);
    public final C8655xm h = new C8655xm(6);
    public boolean i = true;
    public boolean j = false;

    public final void a(C4836iU1 c4836iU1) {
        Map map;
        Object obj;
        C5458kz c5458kz = c4836iU1.f;
        int i = c5458kz.c;
        C5207jz c5207jz = this.b;
        if (i != -1) {
            this.j = true;
            int i2 = c5207jz.c;
            Integer valueOf = Integer.valueOf(i);
            List list = k;
            if (list.indexOf(valueOf) < list.indexOf(Integer.valueOf(i2))) {
                i = i2;
            }
            c5207jz.c = i;
        }
        C2641Zk c2641Zk = C5458kz.k;
        Range range = C1086Kl.e;
        InterfaceC5814mP interfaceC5814mP = c5458kz.b;
        Range range2 = (Range) interfaceC5814mP.d(c2641Zk, range);
        Objects.requireNonNull(range2);
        if (!range2.equals(range)) {
            C0120Bd1 c0120Bd1 = c5207jz.b;
            c0120Bd1.getClass();
            try {
                obj = c0120Bd1.h(c2641Zk);
            } catch (IllegalArgumentException unused) {
                obj = range;
            }
            if (((Range) obj).equals(range)) {
                c5207jz.b.p(C5458kz.k, range2);
            } else {
                C0120Bd1 c0120Bd12 = c5207jz.b;
                C2641Zk c2641Zk2 = C5458kz.k;
                Object obj2 = C1086Kl.e;
                c0120Bd12.getClass();
                try {
                    obj2 = c0120Bd12.h(c2641Zk2);
                } catch (IllegalArgumentException unused2) {
                }
                if (!((Range) obj2).equals(range2)) {
                    this.i = false;
                }
            }
        }
        C5458kz c5458kz2 = c4836iU1.f;
        C8380wf2 c8380wf2 = c5458kz2.g;
        Map map2 = c5207jz.g.a;
        if (map2 != null && (map = c8380wf2.a) != null) {
            map2.putAll(map);
        }
        this.c.addAll(c4836iU1.b);
        this.d.addAll(c4836iU1.c);
        c5207jz.a(c5458kz2.e);
        this.f.addAll(c4836iU1.d);
        this.e.addAll(c4836iU1.e);
        InputConfiguration inputConfiguration = c4836iU1.g;
        if (inputConfiguration != null) {
            this.g = inputConfiguration;
        }
        LinkedHashSet<C0774Hl> linkedHashSet = this.a;
        linkedHashSet.addAll(c4836iU1.a);
        HashSet hashSet = c5207jz.a;
        hashSet.addAll(Collections.unmodifiableList(c5458kz.a));
        ArrayList arrayList = new ArrayList();
        for (C0774Hl c0774Hl : linkedHashSet) {
            arrayList.add(c0774Hl.a);
            Iterator it = c0774Hl.b.iterator();
            while (it.hasNext()) {
                arrayList.add((AbstractC4842iW) it.next());
            }
        }
        if (!arrayList.containsAll(hashSet)) {
            this.i = false;
        }
        c5207jz.c(interfaceC5814mP);
    }

    public final C4836iU1 b() {
        if (!this.i) {
            throw new IllegalArgumentException("Unsupported session configuration combination");
        }
        ArrayList arrayList = new ArrayList(this.a);
        C8655xm c8655xm = this.h;
        if (c8655xm.a) {
            Collections.sort(arrayList, new KL(c8655xm, 2));
        }
        return new C4836iU1(arrayList, new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.f), new ArrayList(this.e), this.b.d(), this.g);
    }
}
