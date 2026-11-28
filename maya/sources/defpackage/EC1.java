package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class EC1 {
    public static final EC1 e = new EC1();
    public C2477Xv b;
    public C0722Gy d;
    public final Object a = new Object();
    public final C6484p5 c = new C6484p5(10);

    public static RunnableC3508dC b(Context context) {
        C2477Xv c2477Xv;
        context.getClass();
        EC1 ec1 = e;
        synchronized (ec1.a) {
            try {
                c2477Xv = ec1.b;
                if (c2477Xv == null) {
                    c2477Xv = AbstractC4853iY2.b(new C0922Iw(4, ec1, new C0722Gy(context)));
                    ec1.b = c2477Xv;
                }
            } finally {
            }
        }
        C4011fC1 c4011fC1 = new C4011fC1(context, 1);
        return OJ2.j(c2477Xv, new C0123Be0(c4011fC1, 1), AbstractC7102rY2.k());
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, ny] */
    public final C6537pI0 a(InterfaceC9036zI0 interfaceC9036zI0, C6204ny c6204ny, AbstractC5933ms2... abstractC5933ms2Arr) {
        int i;
        C6537pI0 c6537pI0;
        Collection<C6537pI0> unmodifiableCollection;
        boolean contains;
        C0722Gy c0722Gy = this.d;
        if (c0722Gy == null) {
            i = 0;
        } else {
            C6402ol c6402ol = c0722Gy.f;
            if (c6402ol == null) {
                throw new IllegalStateException("CameraX not initialized yet.");
            }
            i = ((C8861yb) c6402ol.N).N;
        }
        if (i == 2) {
            throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first");
        }
        c(1);
        List emptyList = Collections.emptyList();
        AbstractC2811aP2.a();
        LinkedHashSet linkedHashSet = new LinkedHashSet(c6204ny.a);
        for (AbstractC5933ms2 abstractC5933ms2 : abstractC5933ms2Arr) {
            C6204ny c6204ny2 = (C6204ny) abstractC5933ms2.f.d(InterfaceC6683ps2.H, null);
            if (c6204ny2 != null) {
                Iterator it = c6204ny2.a.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add((C7532tH0) it.next());
                }
            }
        }
        ?? obj = new Object();
        obj.a = linkedHashSet;
        LinkedHashSet b = obj.b(this.d.a.a());
        if (b.isEmpty()) {
            throw new IllegalArgumentException("Provided camera selector unable to resolve a camera for the given use case");
        }
        C0098Ay c0098Ay = new C0098Ay(b);
        C6484p5 c6484p5 = this.c;
        synchronized (c6484p5.b) {
            c6537pI0 = (C6537pI0) ((HashMap) c6484p5.c).get(new C6152nl(interfaceC9036zI0, c0098Ay));
        }
        C6484p5 c6484p52 = this.c;
        synchronized (c6484p52.b) {
            unmodifiableCollection = Collections.unmodifiableCollection(((HashMap) c6484p52.c).values());
        }
        for (AbstractC5933ms2 abstractC5933ms22 : abstractC5933ms2Arr) {
            for (C6537pI0 c6537pI02 : unmodifiableCollection) {
                synchronized (c6537pI02.N) {
                    contains = ((ArrayList) c6537pI02.P.w()).contains(abstractC5933ms22);
                }
                if (contains && c6537pI02 != c6537pI0) {
                    throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", abstractC5933ms22));
                }
            }
        }
        if (c6537pI0 == null) {
            C6484p5 c6484p53 = this.c;
            C0722Gy c0722Gy2 = this.d;
            C6402ol c6402ol2 = c0722Gy2.f;
            if (c6402ol2 == null) {
                throw new IllegalStateException("CameraX not initialized yet.");
            }
            C8861yb c8861yb = (C8861yb) c6402ol2.N;
            C4275gF2 c4275gF2 = c0722Gy2.g;
            if (c4275gF2 == null) {
                throw new IllegalStateException("CameraX not initialized yet.");
            }
            C2585Yw c2585Yw = c0722Gy2.h;
            if (c2585Yw == null) {
                throw new IllegalStateException("CameraX not initialized yet.");
            }
            C0306Cy c0306Cy = new C0306Cy(b, c8861yb, c4275gF2, c2585Yw);
            synchronized (c6484p53.b) {
                try {
                    AbstractC9082zT2.d("LifecycleCamera already exists for the given LifecycleOwner and set of cameras", ((HashMap) c6484p53.c).get(new C6152nl(interfaceC9036zI0, c0306Cy.Q)) == null);
                    if (interfaceC9036zI0.f().d == EnumC6037nI0.N) {
                        throw new IllegalArgumentException("Trying to create LifecycleCamera with destroyed lifecycle.");
                    }
                    c6537pI0 = new C6537pI0(interfaceC9036zI0, c0306Cy);
                    if (((ArrayList) c0306Cy.w()).isEmpty()) {
                        c6537pI0.r();
                    }
                    c6484p53.y(c6537pI0);
                } finally {
                }
            }
        }
        Iterator it2 = c6204ny.a.iterator();
        while (it2.hasNext()) {
            ((C7532tH0) it2.next()).getClass();
        }
        c6537pI0.c(null);
        if (abstractC5933ms2Arr.length != 0) {
            C6484p5 c6484p54 = this.c;
            List asList = Arrays.asList(abstractC5933ms2Arr);
            C6402ol c6402ol3 = this.d.f;
            if (c6402ol3 == null) {
                throw new IllegalStateException("CameraX not initialized yet.");
            }
            c6484p54.f(c6537pI0, emptyList, asList, (C8861yb) c6402ol3.N);
        }
        return c6537pI0;
    }

    public final void c(int i) {
        C0722Gy c0722Gy = this.d;
        if (c0722Gy == null) {
            return;
        }
        C6402ol c6402ol = c0722Gy.f;
        if (c6402ol == null) {
            throw new IllegalStateException("CameraX not initialized yet.");
        }
        C8861yb c8861yb = (C8861yb) c6402ol.N;
        if (i != c8861yb.N) {
            Iterator it = ((ArrayList) c8861yb.O).iterator();
            while (it.hasNext()) {
                C7203ry c7203ry = (C7203ry) it.next();
                int i2 = c8861yb.N;
                synchronized (c7203ry.b) {
                    boolean z = true;
                    c7203ry.c = i == 2 ? 2 : 1;
                    boolean z2 = i2 != 2 && i == 2;
                    if (i2 != 2 || i == 2) {
                        z = false;
                    }
                    if (z2 || z) {
                        c7203ry.b();
                    }
                }
            }
        }
        if (c8861yb.N == 2 && i != 2) {
            ((ArrayList) c8861yb.Q).clear();
        }
        c8861yb.N = i;
    }

    public final void d(AbstractC5933ms2... abstractC5933ms2Arr) {
        int i;
        AbstractC2811aP2.a();
        C0722Gy c0722Gy = this.d;
        if (c0722Gy == null) {
            i = 0;
        } else {
            C6402ol c6402ol = c0722Gy.f;
            if (c6402ol == null) {
                throw new IllegalStateException("CameraX not initialized yet.");
            }
            i = ((C8861yb) c6402ol.N).N;
        }
        if (i == 2) {
            throw new UnsupportedOperationException("unbind usecase is not supported in concurrent camera mode, call unbindAll() first");
        }
        C6484p5 c6484p5 = this.c;
        List asList = Arrays.asList(abstractC5933ms2Arr);
        synchronized (c6484p5.b) {
            Iterator it = ((HashMap) c6484p5.c).keySet().iterator();
            while (it.hasNext()) {
                C6537pI0 c6537pI0 = (C6537pI0) ((HashMap) c6484p5.c).get((C6152nl) it.next());
                boolean z = !c6537pI0.q().isEmpty();
                synchronized (c6537pI0.N) {
                    ArrayList arrayList = new ArrayList(asList);
                    arrayList.retainAll(c6537pI0.P.w());
                    c6537pI0.P.y(arrayList);
                }
                if (z && c6537pI0.q().isEmpty()) {
                    c6484p5.B(c6537pI0.p());
                }
            }
        }
    }

    public final void e() {
        AbstractC2811aP2.a();
        c(0);
        C6484p5 c6484p5 = this.c;
        synchronized (c6484p5.b) {
            Iterator it = ((HashMap) c6484p5.c).keySet().iterator();
            while (it.hasNext()) {
                C6537pI0 c6537pI0 = (C6537pI0) ((HashMap) c6484p5.c).get((C6152nl) it.next());
                synchronized (c6537pI0.N) {
                    C0306Cy c0306Cy = c6537pI0.P;
                    c0306Cy.y((ArrayList) c0306Cy.w());
                }
                c6484p5.B(c6537pI0.p());
            }
        }
    }
}
