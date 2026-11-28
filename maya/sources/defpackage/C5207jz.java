package defpackage;

import android.util.ArrayMap;
import android.util.Range;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: jz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5207jz {
    public final HashSet a;
    public C0120Bd1 b;
    public int c;
    public final Range d;
    public final ArrayList e;
    public boolean f;
    public final C1679Qd1 g;
    public InterfaceC4197fx h;

    public C5207jz() {
        this.a = new HashSet();
        this.b = C0120Bd1.g();
        this.c = -1;
        this.d = C1086Kl.e;
        this.e = new ArrayList();
        this.f = false;
        this.g = C1679Qd1.a();
    }

    public final void a(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            b((AbstractC3195bx) it.next());
        }
    }

    public final void b(AbstractC3195bx abstractC3195bx) {
        ArrayList arrayList = this.e;
        if (arrayList.contains(abstractC3195bx)) {
            return;
        }
        arrayList.add(abstractC3195bx);
    }

    public final void c(InterfaceC5814mP interfaceC5814mP) {
        Object obj;
        for (C2641Zk c2641Zk : interfaceC5814mP.f()) {
            C0120Bd1 c0120Bd1 = this.b;
            c0120Bd1.getClass();
            try {
                obj = c0120Bd1.h(c2641Zk);
            } catch (IllegalArgumentException unused) {
                obj = null;
            }
            Object h = interfaceC5814mP.h(c2641Zk);
            if (obj instanceof C0510Ex) {
                C0510Ex c0510Ex = (C0510Ex) h;
                c0510Ex.getClass();
                ((C0510Ex) obj).a.addAll(Collections.unmodifiableList(new ArrayList(c0510Ex.a)));
            } else {
                if (h instanceof C0510Ex) {
                    C0510Ex c0510Ex2 = (C0510Ex) h;
                    c0510Ex2.getClass();
                    C0510Ex a = C0510Ex.a();
                    a.a.addAll(Collections.unmodifiableList(new ArrayList(c0510Ex2.a)));
                    h = a;
                }
                this.b.o(c2641Zk, interfaceC5814mP.b(c2641Zk), h);
            }
        }
    }

    public final C5458kz d() {
        ArrayList arrayList = new ArrayList(this.a);
        C7411sn1 e = C7411sn1.e(this.b);
        int i = this.c;
        ArrayList arrayList2 = new ArrayList(this.e);
        boolean z = this.f;
        C8380wf2 c8380wf2 = C8380wf2.b;
        ArrayMap arrayMap = new ArrayMap();
        C1679Qd1 c1679Qd1 = this.g;
        for (String str : c1679Qd1.a.keySet()) {
            arrayMap.put(str, c1679Qd1.a.get(str));
        }
        return new C5458kz(arrayList, e, i, this.d, arrayList2, z, new C8380wf2(arrayMap), this.h);
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [wf2, Qd1] */
    public C5207jz(C5458kz c5458kz) {
        HashSet hashSet = new HashSet();
        this.a = hashSet;
        this.b = C0120Bd1.g();
        this.c = -1;
        this.d = C1086Kl.e;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f = false;
        this.g = C1679Qd1.a();
        hashSet.addAll(c5458kz.a);
        this.b = C0120Bd1.m(c5458kz.b);
        this.c = c5458kz.c;
        this.d = c5458kz.d;
        arrayList.addAll(c5458kz.e);
        this.f = c5458kz.f;
        ArrayMap arrayMap = new ArrayMap();
        C8380wf2 c8380wf2 = c5458kz.g;
        for (String str : c8380wf2.a.keySet()) {
            arrayMap.put(str, c8380wf2.a.get(str));
        }
        this.g = new C8380wf2(arrayMap);
    }
}
