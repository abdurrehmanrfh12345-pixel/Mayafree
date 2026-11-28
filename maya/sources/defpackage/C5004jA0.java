package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: jA0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C5004jA0 implements InterfaceC1974Sz0, LF, InterfaceC4171fq1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater N = AtomicReferenceFieldUpdater.newUpdater(C5004jA0.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater O = AtomicReferenceFieldUpdater.newUpdater(C5004jA0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public C5004jA0(boolean z) {
        this._state$volatile = z ? WJ2.g : WJ2.f;
    }

    public static KF k0(ML0 ml0) {
        while (ml0.j()) {
            ML0 f = ml0.f();
            if (f == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ML0.O;
                Object obj = atomicReferenceFieldUpdater.get(ml0);
                while (true) {
                    ml0 = (ML0) obj;
                    if (!ml0.j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(ml0);
                }
            } else {
                ml0 = f;
            }
        }
        while (true) {
            ml0 = ml0.i();
            if (!ml0.j()) {
                if (ml0 instanceof KF) {
                    return (KF) ml0;
                }
                if (ml0 instanceof C0028Ag1) {
                    return null;
                }
            }
        }
    }

    public static String q0(Object obj) {
        if (!(obj instanceof C3501dA0)) {
            return obj instanceof InterfaceC7446sw0 ? ((InterfaceC7446sw0) obj).c() ? "Active" : "New" : obj instanceof RL ? "Cancelled" : "Completed";
        }
        C3501dA0 c3501dA0 = (C3501dA0) obj;
        return c3501dA0.d() ? "Cancelling" : c3501dA0.f() ? "Completing" : "Active";
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        r0 = defpackage.WJ2.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        if (r0 != defpackage.WJ2.b) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
    
        r0 = s0(r0, new defpackage.RL(M(r10), false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (r0 == defpackage.WJ2.c) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
    
        if (r0 != defpackage.WJ2.a) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003d, code lost:
    
        r0 = null;
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
    
        r4 = X();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0045, code lost:
    
        if ((r4 instanceof defpackage.C3501dA0) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009a, code lost:
    
        if ((r4 instanceof defpackage.InterfaceC7446sw0) == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009c, code lost:
    
        if (r1 != null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009e, code lost:
    
        r1 = M(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a2, code lost:
    
        r5 = (defpackage.InterfaceC7446sw0) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x0008, code lost:
    
        if (T() != false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a9, code lost:
    
        if (r5.c() == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00cd, code lost:
    
        r5 = s0(r4, new defpackage.RL(r1, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d8, code lost:
    
        if (r5 == defpackage.WJ2.a) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00dc, code lost:
    
        if (r5 == defpackage.WJ2.c) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00de, code lost:
    
        r0 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000a, code lost:
    
        r0 = X();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f7, code lost:
    
        throw new java.lang.IllegalStateException(("Cannot happen in " + r4).toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ab, code lost:
    
        r6 = U(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00af, code lost:
    
        if (r6 != null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b2, code lost:
    
        r7 = new defpackage.C3501dA0(r6, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b7, code lost:
    
        r4 = defpackage.C5004jA0.N;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00bd, code lost:
    
        if (r4.compareAndSet(r9, r5, r7) == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if ((r0 instanceof defpackage.InterfaceC7446sw0) == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c9, code lost:
    
        if (r4.get(r9) == r5) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00bf, code lost:
    
        l0(r6, r1);
        r10 = defpackage.WJ2.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0060, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f8, code lost:
    
        r10 = defpackage.WJ2.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0047, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0048, code lost:
    
        r5 = (defpackage.C3501dA0) r4;
        r5.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0056, code lost:
    
        if (defpackage.C3501dA0.Q.get(r5) != defpackage.WJ2.e) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0058, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x005b, code lost:
    
        if (r5 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x005d, code lost:
    
        r10 = defpackage.WJ2.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x005f, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0063, code lost:
    
        r5 = ((defpackage.C3501dA0) r4).d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if ((r0 instanceof defpackage.C3501dA0) == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x006a, code lost:
    
        if (r10 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x006c, code lost:
    
        if (r5 != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x007d, code lost:
    
        r10 = ((defpackage.C3501dA0) r4).b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0086, code lost:
    
        if ((!r5) == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0088, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0089, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x008a, code lost:
    
        if (r0 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x008c, code lost:
    
        l0(((defpackage.C3501dA0) r4).N, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0093, code lost:
    
        r10 = defpackage.WJ2.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x006e, code lost:
    
        if (r1 != null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0070, code lost:
    
        r1 = M(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0077, code lost:
    
        ((defpackage.C3501dA0) r4).a(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x005a, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0075, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0097, code lost:
    
        throw r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00fe, code lost:
    
        if (r0 != defpackage.WJ2.a) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        if (((defpackage.C3501dA0) r0).f() == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0110, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0104, code lost:
    
        if (r0 != defpackage.WJ2.b) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0109, code lost:
    
        if (r0 != defpackage.WJ2.d) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x010c, code lost:
    
        u(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:?, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A(Object obj) {
        Object obj2 = WJ2.a;
    }

    public void B(CancellationException cancellationException) {
        A(cancellationException);
    }

    @Override // defpackage.InterfaceC5580lT
    public final Object D(Object obj, InterfaceC0959Jf0 interfaceC0959Jf0) {
        return interfaceC0959Jf0.j(obj, this);
    }

    public final boolean E(Throwable th) {
        if (e0()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        JF jf = (JF) O.get(this);
        return (jf == null || jf == C0756Hg1.N) ? z : jf.d(th) || z;
    }

    public String F() {
        return "Job was cancelled";
    }

    @Override // defpackage.InterfaceC1974Sz0
    public final JF G(C5004jA0 c5004jA0) {
        return (JF) AbstractC3599dY2.f(this, true, new KF(c5004jA0), 2);
    }

    public boolean H(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return A(th) && S();
    }

    @Override // defpackage.InterfaceC5580lT
    public final InterfaceC5580lT I(InterfaceC5580lT interfaceC5580lT) {
        return AbstractC6588pV.c(this, interfaceC5580lT);
    }

    public Object J(CS cs) {
        return x(cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [TL, java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Throwable, TL] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r7v0, types: [jA0, java.lang.Object] */
    public final void L(InterfaceC7446sw0 interfaceC7446sw0, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = O;
        JF jf = (JF) atomicReferenceFieldUpdater.get(this);
        if (jf != null) {
            jf.a();
            atomicReferenceFieldUpdater.set(this, C0756Hg1.N);
        }
        ?? r1 = 0;
        RL rl = obj instanceof RL ? (RL) obj : null;
        Throwable th = rl != null ? rl.a : null;
        if (interfaceC7446sw0 instanceof AbstractC2749aA0) {
            try {
                ((AbstractC2749aA0) interfaceC7446sw0).b(th);
                return;
            } catch (Throwable th2) {
                Z(new RuntimeException("Exception in completion handler " + interfaceC7446sw0 + " for " + ((Object) this), th2));
                return;
            }
        }
        C0028Ag1 e = interfaceC7446sw0.e();
        if (e != null) {
            ML0 ml0 = (ML0) e.h();
            while (!ml0.equals(e)) {
                if (ml0 instanceof AbstractC2749aA0) {
                    AbstractC2749aA0 abstractC2749aA0 = (AbstractC2749aA0) ml0;
                    try {
                        abstractC2749aA0.b(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            AbstractC4817iP2.c(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + abstractC2749aA0 + " for " + ((Object) this), th3);
                        }
                    }
                }
                ml0 = ml0.i();
                r1 = r1;
            }
            if (r1 != 0) {
                Z(r1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Throwable] */
    public final Throwable M(Object obj) {
        CancellationException cancellationException;
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new C2182Uz0(F(), null, this) : th;
        }
        C5004jA0 c5004jA0 = (C5004jA0) ((InterfaceC4171fq1) obj);
        Object X = c5004jA0.X();
        if (X instanceof C3501dA0) {
            cancellationException = ((C3501dA0) X).b();
        } else if (X instanceof RL) {
            cancellationException = ((RL) X).a;
        } else {
            if (X instanceof InterfaceC7446sw0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + X).toString());
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        if (cancellationException2 == null) {
            cancellationException2 = new C2182Uz0("Parent job is ".concat(q0(X)), cancellationException, c5004jA0);
        }
        return cancellationException2;
    }

    public final Object N(C3501dA0 c3501dA0, Object obj) {
        Throwable Q;
        RL rl = obj instanceof RL ? (RL) obj : null;
        Throwable th = rl != null ? rl.a : null;
        synchronized (c3501dA0) {
            c3501dA0.d();
            ArrayList<Throwable> g = c3501dA0.g(th);
            Q = Q(c3501dA0, g);
            if (Q != null && g.size() > 1) {
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(g.size()));
                for (Throwable th2 : g) {
                    if (th2 != Q && th2 != Q && !(th2 instanceof CancellationException) && newSetFromMap.add(th2)) {
                        AbstractC4817iP2.c(Q, th2);
                    }
                }
            }
        }
        if (Q != null && Q != th) {
            obj = new RL(Q, false);
        }
        if (Q != null && (E(Q) || Y(Q))) {
            RL rl2 = (RL) obj;
            rl2.getClass();
            RL.b.compareAndSet(rl2, 0, 1);
        }
        m0(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = N;
        Object c7696tw0 = obj instanceof InterfaceC7446sw0 ? new C7696tw0((InterfaceC7446sw0) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, c3501dA0, c7696tw0) && atomicReferenceFieldUpdater.get(this) == c3501dA0) {
        }
        L(c3501dA0, obj);
        return obj;
    }

    public final Object O() {
        Object X = X();
        if (!(!(X instanceof InterfaceC7446sw0))) {
            throw new IllegalStateException("This job has not completed yet".toString());
        }
        if (X instanceof RL) {
            throw ((RL) X).a;
        }
        return WJ2.c(X);
    }

    @Override // defpackage.InterfaceC5580lT
    public final InterfaceC5079jT P(InterfaceC5330kT interfaceC5330kT) {
        return AbstractC7204ry0.b(this, interfaceC5330kT);
    }

    public final Throwable Q(C3501dA0 c3501dA0, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (c3501dA0.d()) {
                return new C2182Uz0(F(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof C3905em2) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                Throwable th3 = (Throwable) next;
                if (th3 != th2 && (th3 instanceof C3905em2)) {
                    obj2 = next;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean S() {
        return true;
    }

    public boolean T() {
        return this instanceof NL;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [ML0, Ag1] */
    public final C0028Ag1 U(InterfaceC7446sw0 interfaceC7446sw0) {
        C0028Ag1 e = interfaceC7446sw0.e();
        if (e != null) {
            return e;
        }
        if (interfaceC7446sw0 instanceof C30) {
            return new ML0();
        }
        if (interfaceC7446sw0 instanceof AbstractC2749aA0) {
            o0((AbstractC2749aA0) interfaceC7446sw0);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC7446sw0).toString());
    }

    @Override // defpackage.InterfaceC1974Sz0
    public final BY V(InterfaceC0543Ff0 interfaceC0543Ff0) {
        return b0(false, true, new C1970Sy0(interfaceC0543Ff0));
    }

    @Override // defpackage.InterfaceC1974Sz0
    public final CancellationException W() {
        CancellationException cancellationException;
        Object X = X();
        if (!(X instanceof C3501dA0)) {
            if (X instanceof InterfaceC7446sw0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(X instanceof RL)) {
                return new C2182Uz0(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((RL) X).a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new C2182Uz0(F(), th, this) : cancellationException;
        }
        Throwable b = ((C3501dA0) X).b();
        if (b == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = b instanceof CancellationException ? (CancellationException) b : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (concat == null) {
            concat = F();
        }
        return new C2182Uz0(concat, b, this);
    }

    public final Object X() {
        while (true) {
            Object obj = N.get(this);
            if (!(obj instanceof AbstractC1607Pl1)) {
                return obj;
            }
            ((AbstractC1607Pl1) obj).a(this);
        }
    }

    public boolean Y(Throwable th) {
        return false;
    }

    public void Z(TL tl) {
        throw tl;
    }

    public final void a0(InterfaceC1974Sz0 interfaceC1974Sz0) {
        C0756Hg1 c0756Hg1 = C0756Hg1.N;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = O;
        if (interfaceC1974Sz0 == null) {
            atomicReferenceFieldUpdater.set(this, c0756Hg1);
            return;
        }
        interfaceC1974Sz0.d();
        JF G = interfaceC1974Sz0.G(this);
        atomicReferenceFieldUpdater.set(this, G);
        if (d0()) {
            G.a();
            atomicReferenceFieldUpdater.set(this, c0756Hg1);
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [ML0, Ag1] */
    public final BY b0(boolean z, boolean z2, InterfaceC2074Ty0 interfaceC2074Ty0) {
        AbstractC2749aA0 abstractC2749aA0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable th;
        if (z) {
            abstractC2749aA0 = interfaceC2074Ty0 instanceof AbstractC2286Vz0 ? (AbstractC2286Vz0) interfaceC2074Ty0 : null;
            if (abstractC2749aA0 == null) {
                abstractC2749aA0 = new C0935Iz0(interfaceC2074Ty0);
            }
        } else {
            abstractC2749aA0 = interfaceC2074Ty0 instanceof AbstractC2749aA0 ? (AbstractC2749aA0) interfaceC2074Ty0 : null;
            if (abstractC2749aA0 == null) {
                abstractC2749aA0 = new DY(interfaceC2074Ty0, 1);
            }
        }
        abstractC2749aA0.Q = this;
        while (true) {
            Object X = X();
            if (X instanceof C30) {
                C30 c30 = (C30) X;
                if (c30.N) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = N;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, X, abstractC2749aA0)) {
                        if (atomicReferenceFieldUpdater2.get(this) != X) {
                            break;
                        }
                    }
                    return abstractC2749aA0;
                }
                ?? ml0 = new ML0();
                C6947qw0 c6947qw0 = c30.N ? ml0 : new C6947qw0(ml0);
                do {
                    atomicReferenceFieldUpdater = N;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, c30, c6947qw0)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == c30);
            } else {
                if (!(X instanceof InterfaceC7446sw0)) {
                    if (z2) {
                        RL rl = X instanceof RL ? (RL) X : null;
                        interfaceC2074Ty0.b(rl != null ? rl.a : null);
                    }
                    return C0756Hg1.N;
                }
                C0028Ag1 e = ((InterfaceC7446sw0) X).e();
                if (e == null) {
                    o0((AbstractC2749aA0) X);
                } else {
                    BY by = C0756Hg1.N;
                    if (z && (X instanceof C3501dA0)) {
                        synchronized (X) {
                            try {
                                th = ((C3501dA0) X).b();
                                if (th != null) {
                                    if ((interfaceC2074Ty0 instanceof KF) && !((C3501dA0) X).f()) {
                                    }
                                }
                                if (s((InterfaceC7446sw0) X, e, abstractC2749aA0)) {
                                    if (th == null) {
                                        return abstractC2749aA0;
                                    }
                                    by = abstractC2749aA0;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } else {
                        th = null;
                    }
                    if (th != null) {
                        if (z2) {
                            interfaceC2074Ty0.b(th);
                        }
                        return by;
                    }
                    if (s((InterfaceC7446sw0) X, e, abstractC2749aA0)) {
                        return abstractC2749aA0;
                    }
                }
            }
        }
    }

    @Override // defpackage.InterfaceC1974Sz0
    public boolean c() {
        Object X = X();
        return (X instanceof InterfaceC7446sw0) && ((InterfaceC7446sw0) X).c();
    }

    public final boolean c0() {
        Object X = X();
        return (X instanceof RL) || ((X instanceof C3501dA0) && ((C3501dA0) X).d());
    }

    @Override // defpackage.InterfaceC1974Sz0
    public final boolean d() {
        int p0;
        do {
            p0 = p0(X());
            if (p0 == 0) {
                return false;
            }
        } while (p0 != 1);
        return true;
    }

    public final boolean d0() {
        return !(X() instanceof InterfaceC7446sw0);
    }

    public boolean e0() {
        return this instanceof C2557Yp;
    }

    @Override // defpackage.InterfaceC5580lT
    public final InterfaceC5580lT f0(InterfaceC5330kT interfaceC5330kT) {
        return AbstractC7204ry0.d(this, interfaceC5330kT);
    }

    @Override // defpackage.InterfaceC1974Sz0
    public void g(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new C2182Uz0(F(), null, this);
        }
        B(cancellationException);
    }

    @Override // defpackage.InterfaceC5079jT
    public final InterfaceC5330kT getKey() {
        return C1779Rc1.S;
    }

    @Override // defpackage.InterfaceC1974Sz0
    public final InterfaceC1974Sz0 getParent() {
        JF jf = (JF) O.get(this);
        if (jf != null) {
            return jf.getParent();
        }
        return null;
    }

    public final boolean h0(Object obj) {
        Object s0;
        do {
            s0 = s0(X(), obj);
            if (s0 == WJ2.a) {
                return false;
            }
            if (s0 == WJ2.b) {
                return true;
            }
        } while (s0 == WJ2.c);
        u(s0);
        return true;
    }

    public final Object i0(Object obj) {
        Object s0;
        do {
            s0 = s0(X(), obj);
            if (s0 == WJ2.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                RL rl = obj instanceof RL ? (RL) obj : null;
                throw new IllegalStateException(str, rl != null ? rl.a : null);
            }
        } while (s0 == WJ2.c);
        return s0;
    }

    public String j0() {
        return getClass().getSimpleName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable, TL] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r6v0, types: [jA0, java.lang.Object] */
    public final void l0(C0028Ag1 c0028Ag1, Throwable th) {
        ML0 ml0 = (ML0) c0028Ag1.h();
        ?? r1 = 0;
        while (!ml0.equals(c0028Ag1)) {
            if (ml0 instanceof AbstractC2286Vz0) {
                AbstractC2749aA0 abstractC2749aA0 = (AbstractC2749aA0) ml0;
                try {
                    abstractC2749aA0.b(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        AbstractC4817iP2.c(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + abstractC2749aA0 + " for " + ((Object) this), th2);
                    }
                }
            }
            ml0 = ml0.i();
            r1 = r1;
        }
        if (r1 != 0) {
            Z(r1);
        }
        E(th);
    }

    public Object m() {
        return O();
    }

    public void m0(Object obj) {
    }

    public void n0() {
    }

    public final void o0(AbstractC2749aA0 abstractC2749aA0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        ML0 ml0 = new ML0();
        abstractC2749aA0.getClass();
        ML0.O.set(ml0, abstractC2749aA0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = ML0.N;
        atomicReferenceFieldUpdater2.set(ml0, abstractC2749aA0);
        loop0: while (true) {
            if (abstractC2749aA0.h() != abstractC2749aA0) {
                break;
            }
            while (!atomicReferenceFieldUpdater2.compareAndSet(abstractC2749aA0, abstractC2749aA0, ml0)) {
                if (atomicReferenceFieldUpdater2.get(abstractC2749aA0) != abstractC2749aA0) {
                    break;
                }
            }
            ml0.g(abstractC2749aA0);
        }
        ML0 i = abstractC2749aA0.i();
        do {
            atomicReferenceFieldUpdater = N;
            if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC2749aA0, i)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == abstractC2749aA0);
    }

    public final int p0(Object obj) {
        boolean z = obj instanceof C30;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = N;
        if (z) {
            if (((C30) obj).N) {
                return 0;
            }
            C30 c30 = WJ2.g;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c30)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            n0();
            return 1;
        }
        if (!(obj instanceof C6947qw0)) {
            return 0;
        }
        C0028Ag1 c0028Ag1 = ((C6947qw0) obj).N;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0028Ag1)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        n0();
        return 1;
    }

    @Override // defpackage.InterfaceC1974Sz0
    public final Object r0(CS cs) {
        boolean z;
        while (true) {
            Object X = X();
            if (!(X instanceof InterfaceC7446sw0)) {
                z = false;
                break;
            }
            if (p0(X) >= 0) {
                z = true;
                break;
            }
        }
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (!z) {
            AbstractC3599dY2.d(cs.h());
            return c0589Fq2;
        }
        C1865Ry c1865Ry = new C1865Ry(1, UX2.b(cs));
        c1865Ry.w();
        AbstractC7602tY2.b(c1865Ry, new C1034Jy(AbstractC3599dY2.f(this, false, new DY(c1865Ry, 3), 3), 2));
        Object u = c1865Ry.u();
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        if (u != enumC7579tT) {
            u = c0589Fq2;
        }
        return u == enumC7579tT ? u : c0589Fq2;
    }

    public final boolean s(InterfaceC7446sw0 interfaceC7446sw0, C0028Ag1 c0028Ag1, AbstractC2749aA0 abstractC2749aA0) {
        char c;
        C4002fA0 c4002fA0 = new C4002fA0(abstractC2749aA0, this, interfaceC7446sw0);
        do {
            ML0 f = c0028Ag1.f();
            if (f == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ML0.O;
                Object obj = atomicReferenceFieldUpdater.get(c0028Ag1);
                while (true) {
                    f = (ML0) obj;
                    if (!f.j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(f);
                }
            }
            ML0.O.set(abstractC2749aA0, f);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = ML0.N;
            atomicReferenceFieldUpdater2.set(abstractC2749aA0, c0028Ag1);
            c4002fA0.c = c0028Ag1;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(f, c0028Ag1, c4002fA0)) {
                    c = c4002fA0.a(f) == null ? (char) 1 : (char) 2;
                } else if (atomicReferenceFieldUpdater2.get(f) != c0028Ag1) {
                    c = 0;
                    break;
                }
            }
            if (c == 1) {
                return true;
            }
        } while (c != 2);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00c1, code lost:
    
        if (r2 != null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d1, code lost:
    
        if (defpackage.AbstractC3599dY2.f(r2.R, false, new defpackage.C3250cA0(r6, r1, r2, r8), 1) == defpackage.C0756Hg1.N) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d6, code lost:
    
        r2 = k0(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00da, code lost:
    
        if (r2 != null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:?, code lost:
    
        return defpackage.WJ2.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00e0, code lost:
    
        return N(r1, r8);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s0(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof InterfaceC7446sw0)) {
            return WJ2.a;
        }
        if (((obj instanceof C30) || (obj instanceof AbstractC2749aA0)) && !(obj instanceof KF) && !(obj2 instanceof RL)) {
            InterfaceC7446sw0 interfaceC7446sw0 = (InterfaceC7446sw0) obj;
            Object c7696tw0 = obj2 instanceof InterfaceC7446sw0 ? new C7696tw0((InterfaceC7446sw0) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = N;
                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC7446sw0, c7696tw0)) {
                    m0(obj2);
                    L(interfaceC7446sw0, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == interfaceC7446sw0);
            return WJ2.c;
        }
        InterfaceC7446sw0 interfaceC7446sw02 = (InterfaceC7446sw0) obj;
        C0028Ag1 U = U(interfaceC7446sw02);
        if (U == null) {
            return WJ2.c;
        }
        KF kf = null;
        C3501dA0 c3501dA0 = interfaceC7446sw02 instanceof C3501dA0 ? (C3501dA0) interfaceC7446sw02 : null;
        if (c3501dA0 == null) {
            c3501dA0 = new C3501dA0(U, null);
        }
        synchronized (c3501dA0) {
            try {
                if (c3501dA0.f()) {
                    return WJ2.a;
                }
                C3501dA0.O.set(c3501dA0, 1);
                if (c3501dA0 != interfaceC7446sw02) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = N;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, interfaceC7446sw02, c3501dA0)) {
                        if (atomicReferenceFieldUpdater2.get(this) != interfaceC7446sw02) {
                            return WJ2.c;
                        }
                    }
                }
                boolean d = c3501dA0.d();
                RL rl = obj2 instanceof RL ? (RL) obj2 : null;
                if (rl != null) {
                    c3501dA0.a(rl.a);
                }
                Throwable b = c3501dA0.b();
                if (!(!d)) {
                    b = null;
                }
                if (b != null) {
                    l0(U, b);
                }
                KF kf2 = interfaceC7446sw02 instanceof KF ? (KF) interfaceC7446sw02 : null;
                if (kf2 == null) {
                    C0028Ag1 e = interfaceC7446sw02.e();
                    if (e != null) {
                        kf = k0(e);
                    }
                } else {
                    kf = kf2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(j0() + '{' + q0(X()) + '}');
        sb.append('@');
        sb.append(AbstractC6588pV.b(this));
        return sb.toString();
    }

    public void u(Object obj) {
    }

    public void w(Object obj) {
        u(obj);
    }

    public final Object x(CS cs) {
        Object X;
        do {
            X = X();
            if (!(X instanceof InterfaceC7446sw0)) {
                if (X instanceof RL) {
                    throw ((RL) X).a;
                }
                return WJ2.c(X);
            }
        } while (p0(X) < 0);
        C3000bA0 c3000bA0 = new C3000bA0(UX2.b(cs), this);
        c3000bA0.w();
        AbstractC7602tY2.b(c3000bA0, new C1034Jy(AbstractC3599dY2.f(this, false, new DY(c3000bA0, 2), 3), 2));
        return c3000bA0.u();
    }

    @Override // defpackage.InterfaceC1974Sz0
    public final BY y(boolean z, boolean z2, U9 u9) {
        return b0(z, z2, new C1970Sy0(u9));
    }
}
