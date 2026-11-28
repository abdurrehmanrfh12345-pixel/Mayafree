package defpackage;

import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: v52, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7986v52 {
    public final InterfaceC0543Ff0 a;
    public boolean c;
    public C1267Me1 g;
    public boolean h;
    public C7736u52 i;
    public final AtomicReference b = new AtomicReference(null);
    public final RM1 d = new RM1(this, 7);
    public final C6428or1 e = new C6428or1(this, 27);
    public final C2199Vd1 f = new C2199Vd1(new C7736u52[16]);
    public long j = -1;

    public C7986v52(InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.a = interfaceC0543Ff0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean a(C7986v52 c7986v52) {
        boolean z;
        Set set;
        synchronized (c7986v52.f) {
            z = c7986v52.c;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = c7986v52.b;
            Object obj = atomicReference.get();
            Set set2 = null;
            r4 = null;
            List list = null;
            if (obj != null) {
                if (obj instanceof Set) {
                    set = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        ZE2.d("Unexpected notification");
                        throw null;
                    }
                    List list2 = (List) obj;
                    set = (Set) list2.get(0);
                    if (list2.size() == 2) {
                        list = list2.get(1);
                    } else if (list2.size() > 2) {
                        list = list2.subList(1, list2.size());
                    }
                }
                List list3 = list;
                while (!atomicReference.compareAndSet(obj, list3)) {
                    if (atomicReference.get() != obj) {
                        break;
                    }
                }
                set2 = set;
            }
            if (set2 == null) {
                return z2;
            }
            synchronized (c7986v52.f) {
                C2199Vd1 c2199Vd1 = c7986v52.f;
                int i = c2199Vd1.P;
                if (i > 0) {
                    Object[] objArr = c2199Vd1.N;
                    int i2 = 0;
                    do {
                        z2 = ((C7736u52) objArr[i2]).b(set2) || z2;
                        i2++;
                    } while (i2 < i);
                }
            }
        }
    }

    public final void b() {
        synchronized (this.f) {
            C2199Vd1 c2199Vd1 = this.f;
            int i = c2199Vd1.P;
            if (i > 0) {
                Object[] objArr = c2199Vd1.N;
                int i2 = 0;
                do {
                    C7736u52 c7736u52 = (C7736u52) objArr[i2];
                    ((C0640Gd1) c7736u52.e.O).a();
                    c7736u52.f.a();
                    ((C0640Gd1) c7736u52.k.O).a();
                    c7736u52.l.clear();
                    i2++;
                } while (i2 < i);
            }
        }
    }

    public final void c(Object obj, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0) {
        Object obj2;
        C7736u52 c7736u52;
        synchronized (this.f) {
            C2199Vd1 c2199Vd1 = this.f;
            int i = c2199Vd1.P;
            if (i > 0) {
                Object[] objArr = c2199Vd1.N;
                int i2 = 0;
                do {
                    obj2 = objArr[i2];
                    if (((C7736u52) obj2).a == interfaceC0543Ff0) {
                        break;
                    } else {
                        i2++;
                    }
                } while (i2 < i);
            }
            obj2 = null;
            c7736u52 = (C7736u52) obj2;
            if (c7736u52 == null) {
                AbstractC1416Np2.h(1, interfaceC0543Ff0);
                c7736u52 = new C7736u52(interfaceC0543Ff0);
                c2199Vd1.c(c7736u52);
            }
        }
        boolean z = this.h;
        C7736u52 c7736u522 = this.i;
        long j = this.j;
        if (j != -1 && j != AbstractC3571dR2.a()) {
            StringBuilder f = AbstractC8232w42.f(j, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
            f.append(AbstractC3571dR2.a());
            f.append(", name=");
            f.append(Thread.currentThread().getName());
            f.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            BT2.f(f.toString());
            throw null;
        }
        try {
            this.h = false;
            this.i = c7736u52;
            this.j = AbstractC3571dR2.a();
            c7736u52.a(obj, this.e, interfaceC0439Ef0);
        } finally {
            this.i = c7736u522;
            this.h = z;
            this.j = j;
        }
    }

    public final void d() {
        RM1 rm1 = this.d;
        C0556Fi1 c0556Fi1 = AbstractC2731a52.a;
        AbstractC2731a52.f(RU1.f0);
        synchronized (AbstractC2731a52.b) {
            AbstractC2731a52.g = SK.e0(rm1, AbstractC2731a52.g);
        }
        this.g = new C1267Me1(rm1);
    }
}
