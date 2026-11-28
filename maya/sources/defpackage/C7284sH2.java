package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* renamed from: sH2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7284sH2 implements InterfaceC0351Dj0, InterfaceC0455Ej0 {
    public final InterfaceC1469Od b;
    public final C6374oe c;
    public final C6510pB1 d;
    public final int g;
    public final DH2 h;
    public boolean i;
    public final /* synthetic */ C0559Fj0 m;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList j = new ArrayList();
    public C8313wP k = null;
    public int l = 0;

    public C7284sH2(C0559Fj0 c0559Fj0, AbstractC0039Aj0 abstractC0039Aj0) {
        this.m = c0559Fj0;
        Looper looper = c0559Fj0.m.getLooper();
        C1476Oe2 a = abstractC0039Aj0.a();
        C6402ol c6402ol = new C6402ol((Account) a.O, (C5890mi) a.P, (String) a.Q, (String) a.R);
        C6035nH2 c6035nH2 = (C6035nH2) abstractC0039Aj0.c.O;
        AbstractC8082vT2.k(c6035nH2);
        InterfaceC1469Od k = c6035nH2.k(abstractC0039Aj0.a, looper, c6402ol, abstractC0039Aj0.d, this, this);
        String str = abstractC0039Aj0.b;
        if (str != null && (k instanceof a)) {
            ((a) k).r = str;
        }
        if (str != null && (k instanceof AbstractServiceConnectionC0860Ig1)) {
            AbstractC8232w42.l(k);
            throw null;
        }
        this.b = k;
        this.c = abstractC0039Aj0.e;
        this.d = new C6510pB1();
        this.g = abstractC0039Aj0.f;
        if (!k.l()) {
            this.h = null;
            return;
        }
        Context context = c0559Fj0.e;
        ZH2 zh2 = c0559Fj0.m;
        C1476Oe2 a2 = abstractC0039Aj0.a();
        this.h = new DH2(context, zh2, new C6402ol((Account) a2.O, (C5890mi) a2.P, (String) a2.Q, (String) a2.R));
    }

    @Override // defpackage.InterfaceC0351Dj0
    public final void a(int i) {
        Looper myLooper = Looper.myLooper();
        C0559Fj0 c0559Fj0 = this.m;
        if (myLooper == c0559Fj0.m.getLooper()) {
            j(i);
        } else {
            c0559Fj0.m.post(new RunnableC2581Yv(this, i, 3));
        }
    }

    @Override // defpackage.InterfaceC0455Ej0
    public final void b(C8313wP c8313wP) {
        p(c8313wP, null);
    }

    @Override // defpackage.InterfaceC0351Dj0
    public final void c() {
        Looper myLooper = Looper.myLooper();
        C0559Fj0 c0559Fj0 = this.m;
        if (myLooper == c0559Fj0.m.getLooper()) {
            i();
        } else {
            c0559Fj0.m.post(new RunnableC3353ca(this, 17));
        }
    }

    public final C3605da0 d(C3605da0[] c3605da0Arr) {
        if (c3605da0Arr != null && c3605da0Arr.length != 0) {
            C3605da0[] g = this.b.g();
            if (g == null) {
                g = new C3605da0[0];
            }
            ZY1 zy1 = new ZY1(g.length);
            for (C3605da0 c3605da0 : g) {
                zy1.put(c3605da0.N, Long.valueOf(c3605da0.a()));
            }
            for (C3605da0 c3605da02 : c3605da0Arr) {
                Long l = (Long) zy1.get(c3605da02.N);
                if (l == null || l.longValue() < c3605da02.a()) {
                    return c3605da02;
                }
            }
        }
        return null;
    }

    public final void e(C8313wP c8313wP) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        AbstractC8232w42.l(it.next());
        if (AbstractC8312wO2.a(c8313wP, C8313wP.R)) {
            this.b.h();
        }
        throw null;
    }

    public final void f(Status status) {
        AbstractC8082vT2.h(this.m.m);
        g(status, null, false);
    }

    public final void g(Status status, RuntimeException runtimeException, boolean z) {
        AbstractC8082vT2.h(this.m.m);
        if ((status == null) == (runtimeException == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            AbstractC9034zH2 abstractC9034zH2 = (AbstractC9034zH2) it.next();
            if (!z || abstractC9034zH2.a == 2) {
                if (status != null) {
                    abstractC9034zH2.c(status);
                } else {
                    abstractC9034zH2.d(runtimeException);
                }
                it.remove();
            }
        }
    }

    public final void h() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            AbstractC9034zH2 abstractC9034zH2 = (AbstractC9034zH2) arrayList.get(i);
            if (!this.b.a()) {
                return;
            }
            if (l(abstractC9034zH2)) {
                linkedList.remove(abstractC9034zH2);
            }
        }
    }

    public final void i() {
        C0559Fj0 c0559Fj0 = this.m;
        AbstractC8082vT2.h(c0559Fj0.m);
        this.k = null;
        e(C8313wP.R);
        if (this.i) {
            ZH2 zh2 = c0559Fj0.m;
            C6374oe c6374oe = this.c;
            zh2.removeMessages(11, c6374oe);
            c0559Fj0.m.removeMessages(9, c6374oe);
            this.i = false;
        }
        Iterator it = this.f.values().iterator();
        if (it.hasNext()) {
            throw null;
        }
        h();
        k();
    }

    public final void j(int i) {
        C0559Fj0 c0559Fj0 = this.m;
        AbstractC8082vT2.h(c0559Fj0.m);
        this.k = null;
        this.i = true;
        String j = this.b.j();
        C6510pB1 c6510pB1 = this.d;
        c6510pB1.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (j != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(j);
        }
        c6510pB1.v(true, new Status(20, sb.toString(), null, null));
        ZH2 zh2 = c0559Fj0.m;
        C6374oe c6374oe = this.c;
        zh2.sendMessageDelayed(Message.obtain(zh2, 9, c6374oe), 5000L);
        ZH2 zh22 = c0559Fj0.m;
        zh22.sendMessageDelayed(Message.obtain(zh22, 11, c6374oe), 120000L);
        ((SparseIntArray) c0559Fj0.g.O).clear();
        Iterator it = this.f.values().iterator();
        if (it.hasNext()) {
            ((CH2) it.next()).getClass();
            throw null;
        }
    }

    public final void k() {
        C0559Fj0 c0559Fj0 = this.m;
        ZH2 zh2 = c0559Fj0.m;
        C6374oe c6374oe = this.c;
        zh2.removeMessages(12, c6374oe);
        ZH2 zh22 = c0559Fj0.m;
        zh22.sendMessageDelayed(zh22.obtainMessage(12, c6374oe), c0559Fj0.a);
    }

    public final boolean l(AbstractC9034zH2 abstractC9034zH2) {
        if (!(abstractC9034zH2 instanceof AbstractC9034zH2)) {
            InterfaceC1469Od interfaceC1469Od = this.b;
            abstractC9034zH2.f(this.d, interfaceC1469Od.l());
            try {
                abstractC9034zH2.e(this);
            } catch (DeadObjectException unused) {
                a(1);
                interfaceC1469Od.d("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        C3605da0 d = d(abstractC9034zH2.b(this));
        if (d == null) {
            InterfaceC1469Od interfaceC1469Od2 = this.b;
            abstractC9034zH2.f(this.d, interfaceC1469Od2.l());
            try {
                abstractC9034zH2.e(this);
            } catch (DeadObjectException unused2) {
                a(1);
                interfaceC1469Od2.d("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        this.b.getClass();
        if (!this.m.n || !abstractC9034zH2.a(this)) {
            abstractC9034zH2.d(new C0177Br2(d));
            return true;
        }
        C7534tH2 c7534tH2 = new C7534tH2(this.c, d);
        int indexOf = this.j.indexOf(c7534tH2);
        if (indexOf >= 0) {
            C7534tH2 c7534tH22 = (C7534tH2) this.j.get(indexOf);
            this.m.m.removeMessages(15, c7534tH22);
            ZH2 zh2 = this.m.m;
            zh2.sendMessageDelayed(Message.obtain(zh2, 15, c7534tH22), 5000L);
            return false;
        }
        this.j.add(c7534tH2);
        ZH2 zh22 = this.m.m;
        zh22.sendMessageDelayed(Message.obtain(zh22, 15, c7534tH2), 5000L);
        ZH2 zh23 = this.m.m;
        zh23.sendMessageDelayed(Message.obtain(zh23, 16, c7534tH2), 120000L);
        C8313wP c8313wP = new C8313wP(2, null);
        if (m(c8313wP)) {
            return false;
        }
        this.m.b(c8313wP, this.g);
        return false;
    }

    public final boolean m(C8313wP c8313wP) {
        synchronized (C0559Fj0.q) {
            this.m.getClass();
        }
        return false;
    }

    public final void n() {
        C0559Fj0 c0559Fj0 = this.m;
        AbstractC8082vT2.h(c0559Fj0.m);
        InterfaceC1469Od interfaceC1469Od = this.b;
        if (interfaceC1469Od.a() || interfaceC1469Od.f()) {
            return;
        }
        try {
            C4275gF2 c4275gF2 = c0559Fj0.g;
            Context context = c0559Fj0.e;
            c4275gF2.getClass();
            AbstractC8082vT2.k(context);
            int e = interfaceC1469Od.e();
            SparseIntArray sparseIntArray = (SparseIntArray) c4275gF2.O;
            int i = sparseIntArray.get(e, -1);
            if (i == -1) {
                i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= sparseIntArray.size()) {
                        i = -1;
                        break;
                    }
                    int keyAt = sparseIntArray.keyAt(i2);
                    if (keyAt > e && sparseIntArray.get(keyAt) == 0) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i == -1) {
                    i = ((C0247Cj0) c4275gF2.P).c(context, e);
                }
                sparseIntArray.put(e, i);
            }
            if (i != 0) {
                C8313wP c8313wP = new C8313wP(i, null);
                c8313wP.toString();
                p(c8313wP, null);
                return;
            }
            C7785uI c7785uI = new C7785uI(c0559Fj0, interfaceC1469Od, this.c);
            if (interfaceC1469Od.l()) {
                DH2 dh2 = this.h;
                AbstractC8082vT2.k(dh2);
                RY1 ry1 = dh2.g;
                if (ry1 != null) {
                    ry1.k();
                }
                Integer valueOf = Integer.valueOf(System.identityHashCode(dh2));
                C6402ol c6402ol = dh2.f;
                c6402ol.Q = valueOf;
                Handler handler = dh2.c;
                dh2.g = (RY1) dh2.d.k(dh2.b, handler.getLooper(), c6402ol, (SY1) c6402ol.T, dh2, dh2);
                dh2.h = c7785uI;
                Set set = dh2.e;
                if (set == null || set.isEmpty()) {
                    handler.post(new RunnableC3353ca(dh2, 19));
                } else {
                    dh2.g.w();
                }
            }
            try {
                interfaceC1469Od.i(c7785uI);
            } catch (SecurityException e2) {
                p(new C8313wP(10), e2);
            }
        } catch (IllegalStateException e3) {
            p(new C8313wP(10), e3);
        }
    }

    public final void o(AbstractC9034zH2 abstractC9034zH2) {
        AbstractC8082vT2.h(this.m.m);
        boolean a = this.b.a();
        LinkedList linkedList = this.a;
        if (a) {
            if (l(abstractC9034zH2)) {
                k();
                return;
            } else {
                linkedList.add(abstractC9034zH2);
                return;
            }
        }
        linkedList.add(abstractC9034zH2);
        C8313wP c8313wP = this.k;
        if (c8313wP == null || c8313wP.O == 0 || c8313wP.P == null) {
            n();
        } else {
            p(c8313wP, null);
        }
    }

    public final void p(C8313wP c8313wP, RuntimeException runtimeException) {
        RY1 ry1;
        AbstractC8082vT2.h(this.m.m);
        DH2 dh2 = this.h;
        if (dh2 != null && (ry1 = dh2.g) != null) {
            ry1.k();
        }
        AbstractC8082vT2.h(this.m.m);
        this.k = null;
        ((SparseIntArray) this.m.g.O).clear();
        e(c8313wP);
        if ((this.b instanceof WH2) && c8313wP.O != 24) {
            C0559Fj0 c0559Fj0 = this.m;
            c0559Fj0.b = true;
            ZH2 zh2 = c0559Fj0.m;
            zh2.sendMessageDelayed(zh2.obtainMessage(19), 300000L);
        }
        if (c8313wP.O == 4) {
            f(C0559Fj0.p);
            return;
        }
        if (this.a.isEmpty()) {
            this.k = c8313wP;
            return;
        }
        if (runtimeException != null) {
            AbstractC8082vT2.h(this.m.m);
            g(null, runtimeException, false);
            return;
        }
        if (!this.m.n) {
            f(C0559Fj0.c(this.c, c8313wP));
            return;
        }
        g(C0559Fj0.c(this.c, c8313wP), null, true);
        if (this.a.isEmpty() || m(c8313wP) || this.m.b(c8313wP, this.g)) {
            return;
        }
        if (c8313wP.O == 18) {
            this.i = true;
        }
        if (!this.i) {
            f(C0559Fj0.c(this.c, c8313wP));
            return;
        }
        C0559Fj0 c0559Fj02 = this.m;
        C6374oe c6374oe = this.c;
        ZH2 zh22 = c0559Fj02.m;
        zh22.sendMessageDelayed(Message.obtain(zh22, 9, c6374oe), 5000L);
    }

    public final void q(C8313wP c8313wP) {
        AbstractC8082vT2.h(this.m.m);
        InterfaceC1469Od interfaceC1469Od = this.b;
        interfaceC1469Od.d("onSignInFailed for " + interfaceC1469Od.getClass().getName() + " with " + String.valueOf(c8313wP));
        p(c8313wP, null);
    }

    public final void r() {
        AbstractC8082vT2.h(this.m.m);
        Status status = C0559Fj0.o;
        f(status);
        this.d.v(false, status);
        for (IJ0 ij0 : (IJ0[]) this.f.keySet().toArray(new IJ0[0])) {
            o(new PH2(ij0, new C5885mg2()));
        }
        e(new C8313wP(4));
        InterfaceC1469Od interfaceC1469Od = this.b;
        if (interfaceC1469Od.a()) {
            interfaceC1469Od.b(new C9126ze2(this, 10));
        }
    }
}
