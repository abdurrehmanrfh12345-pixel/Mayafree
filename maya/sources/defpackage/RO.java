package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class RO extends VO {
    public final int a;
    public final boolean b;
    public final boolean c;
    public HashSet d;
    public final LinkedHashSet e = new LinkedHashSet();
    public final C3419cq1 f = AbstractC6217o03.g(C3181bt1.Q, C8356wZ2.a0);
    public final /* synthetic */ TO g;

    public RO(TO to, int i, boolean z, boolean z2, C8655xm c8655xm) {
        this.g = to;
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override // defpackage.VO
    public final void a(YO yo, C5802mM c5802mM) {
        this.g.b.a(yo, c5802mM);
    }

    @Override // defpackage.VO
    public final void b() {
        TO to = this.g;
        to.z--;
    }

    @Override // defpackage.VO
    public final boolean c() {
        return this.g.b.c();
    }

    @Override // defpackage.VO
    public final boolean d() {
        return this.b;
    }

    @Override // defpackage.VO
    public final boolean e() {
        return this.c;
    }

    @Override // defpackage.VO
    public final InterfaceC3431ct1 f() {
        return (InterfaceC3431ct1) this.f.getValue();
    }

    @Override // defpackage.VO
    public final int g() {
        return this.a;
    }

    @Override // defpackage.VO
    public final InterfaceC5580lT h() {
        return this.g.b.h();
    }

    @Override // defpackage.VO
    public final void i(YO yo) {
        TO to = this.g;
        to.b.i(to.g);
        to.b.i(yo);
    }

    @Override // defpackage.VO
    public final AbstractC0220Cc1 j(AbstractC0324Dc1 abstractC0324Dc1) {
        return this.g.b.j(abstractC0324Dc1);
    }

    @Override // defpackage.VO
    public final void k(Set set) {
        HashSet hashSet = this.d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // defpackage.VO
    public final void l(TO to) {
        this.e.add(to);
    }

    @Override // defpackage.VO
    public final void m(YO yo) {
        this.g.b.m(yo);
    }

    @Override // defpackage.VO
    public final void n() {
        this.g.z++;
    }

    @Override // defpackage.VO
    public final void o(TO to) {
        HashSet hashSet = this.d;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((Set) it.next()).remove(to.c);
            }
        }
        AbstractC1416Np2.e(this.e).remove(to);
    }

    @Override // defpackage.VO
    public final void p(YO yo) {
        this.g.b.p(yo);
    }

    public final void q() {
        LinkedHashSet<TO> linkedHashSet = this.e;
        if (!linkedHashSet.isEmpty()) {
            HashSet hashSet = this.d;
            if (hashSet != null) {
                for (TO to : linkedHashSet) {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((Set) it.next()).remove(to.c);
                    }
                }
            }
            linkedHashSet.clear();
        }
    }
}
