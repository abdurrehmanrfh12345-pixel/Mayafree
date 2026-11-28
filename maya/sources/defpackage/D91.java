package defpackage;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class D91 implements InterfaceC7688tu0, InterfaceC7374se0 {
    public final Object N;
    public final C91 O;
    public int P;
    public final N2 Q;
    public boolean R;
    public final InterfaceC7688tu0 S;
    public InterfaceC7438su0 T;
    public Executor U;
    public final LongSparseArray V;
    public final LongSparseArray W;
    public int X;
    public final ArrayList Y;
    public final ArrayList Z;

    public D91(int i, int i2, int i3, int i4) {
        C4862ib c4862ib = new C4862ib(ImageReader.newInstance(i, i2, i3, i4));
        this.N = new Object();
        this.O = new C91(this, 0);
        this.P = 0;
        this.Q = new N2(this, 16);
        this.R = false;
        this.V = new LongSparseArray();
        this.W = new LongSparseArray();
        this.Z = new ArrayList();
        this.S = c4862ib;
        this.X = 0;
        this.Y = new ArrayList(u());
    }

    @Override // defpackage.InterfaceC7688tu0
    public final int a() {
        int a;
        synchronized (this.N) {
            a = this.S.a();
        }
        return a;
    }

    @Override // defpackage.InterfaceC7688tu0
    public final int b() {
        int b;
        synchronized (this.N) {
            b = this.S.b();
        }
        return b;
    }

    @Override // defpackage.InterfaceC7374se0
    public final void c(InterfaceC7188ru0 interfaceC7188ru0) {
        synchronized (this.N) {
            d(interfaceC7188ru0);
        }
    }

    @Override // defpackage.InterfaceC7688tu0
    public final void close() {
        synchronized (this.N) {
            try {
                if (this.R) {
                    return;
                }
                Iterator it = new ArrayList(this.Y).iterator();
                while (it.hasNext()) {
                    ((InterfaceC7188ru0) it.next()).close();
                }
                this.Y.clear();
                this.S.close();
                this.R = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(InterfaceC7188ru0 interfaceC7188ru0) {
        synchronized (this.N) {
            try {
                int indexOf = this.Y.indexOf(interfaceC7188ru0);
                if (indexOf >= 0) {
                    this.Y.remove(indexOf);
                    int i = this.X;
                    if (indexOf <= i) {
                        this.X = i - 1;
                    }
                }
                this.Z.remove(interfaceC7188ru0);
                if (this.P > 0) {
                    g(this.S);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(C8335wU1 c8335wU1) {
        InterfaceC7438su0 interfaceC7438su0;
        Executor executor;
        synchronized (this.N) {
            try {
                if (this.Y.size() < u()) {
                    c8335wU1.c(this);
                    this.Y.add(c8335wU1);
                    interfaceC7438su0 = this.T;
                    executor = this.U;
                } else {
                    c8335wU1.close();
                    interfaceC7438su0 = null;
                    executor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (interfaceC7438su0 != null) {
            if (executor != null) {
                executor.execute(new RunnableC4731i40(13, this, interfaceC7438su0));
            } else {
                interfaceC7438su0.c(this);
            }
        }
    }

    @Override // defpackage.InterfaceC7688tu0
    public final Surface f() {
        Surface f;
        synchronized (this.N) {
            f = this.S.f();
        }
        return f;
    }

    public final void g(InterfaceC7688tu0 interfaceC7688tu0) {
        InterfaceC7188ru0 interfaceC7188ru0;
        synchronized (this.N) {
            try {
                if (this.R) {
                    return;
                }
                int size = this.W.size() + this.Y.size();
                if (size >= interfaceC7688tu0.u()) {
                    return;
                }
                do {
                    try {
                        interfaceC7188ru0 = interfaceC7688tu0.x();
                        if (interfaceC7188ru0 != null) {
                            this.P--;
                            size++;
                            this.W.put(interfaceC7188ru0.p().e(), interfaceC7188ru0);
                            h();
                        }
                    } catch (IllegalStateException unused) {
                        interfaceC7188ru0 = null;
                    }
                    if (interfaceC7188ru0 == null || this.P <= 0) {
                        break;
                    }
                } while (size < interfaceC7688tu0.u());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h() {
        synchronized (this.N) {
            try {
                for (int size = this.V.size() - 1; size >= 0; size--) {
                    InterfaceC3434cu0 interfaceC3434cu0 = (InterfaceC3434cu0) this.V.valueAt(size);
                    long e = interfaceC3434cu0.e();
                    InterfaceC7188ru0 interfaceC7188ru0 = (InterfaceC7188ru0) this.W.get(e);
                    if (interfaceC7188ru0 != null) {
                        this.W.remove(e);
                        this.V.removeAt(size);
                        e(new C8335wU1(interfaceC7188ru0, null, interfaceC3434cu0));
                    }
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        synchronized (this.N) {
            try {
                if (this.W.size() != 0 && this.V.size() != 0) {
                    long keyAt = this.W.keyAt(0);
                    Long valueOf = Long.valueOf(keyAt);
                    long keyAt2 = this.V.keyAt(0);
                    AbstractC9082zT2.e(!Long.valueOf(keyAt2).equals(valueOf));
                    if (keyAt2 > keyAt) {
                        for (int size = this.W.size() - 1; size >= 0; size--) {
                            if (this.W.keyAt(size) < keyAt2) {
                                ((InterfaceC7188ru0) this.W.valueAt(size)).close();
                                this.W.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.V.size() - 1; size2 >= 0; size2--) {
                            if (this.V.keyAt(size2) < keyAt) {
                                this.V.removeAt(size2);
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // defpackage.InterfaceC7688tu0
    public final InterfaceC7188ru0 k() {
        synchronized (this.N) {
            try {
                if (this.Y.isEmpty()) {
                    return null;
                }
                if (this.X >= this.Y.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.Y.size() - 1; i++) {
                    if (!this.Z.contains(this.Y.get(i))) {
                        arrayList.add((InterfaceC7188ru0) this.Y.get(i));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC7188ru0) it.next()).close();
                }
                int size = this.Y.size();
                ArrayList arrayList2 = this.Y;
                this.X = size;
                InterfaceC7188ru0 interfaceC7188ru0 = (InterfaceC7188ru0) arrayList2.get(size - 1);
                this.Z.add(interfaceC7188ru0);
                return interfaceC7188ru0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC7688tu0
    public final int m() {
        int m;
        synchronized (this.N) {
            m = this.S.m();
        }
        return m;
    }

    @Override // defpackage.InterfaceC7688tu0
    public final void p() {
        synchronized (this.N) {
            this.S.p();
            this.T = null;
            this.U = null;
            this.P = 0;
        }
    }

    @Override // defpackage.InterfaceC7688tu0
    public final void q(InterfaceC7438su0 interfaceC7438su0, Executor executor) {
        synchronized (this.N) {
            interfaceC7438su0.getClass();
            this.T = interfaceC7438su0;
            executor.getClass();
            this.U = executor;
            this.S.q(this.Q, executor);
        }
    }

    @Override // defpackage.InterfaceC7688tu0
    public final int u() {
        int u;
        synchronized (this.N) {
            u = this.S.u();
        }
        return u;
    }

    @Override // defpackage.InterfaceC7688tu0
    public final InterfaceC7188ru0 x() {
        synchronized (this.N) {
            try {
                if (this.Y.isEmpty()) {
                    return null;
                }
                if (this.X >= this.Y.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = this.Y;
                int i = this.X;
                this.X = i + 1;
                InterfaceC7188ru0 interfaceC7188ru0 = (InterfaceC7188ru0) arrayList.get(i);
                this.Z.add(interfaceC7188ru0);
                return interfaceC7188ru0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
