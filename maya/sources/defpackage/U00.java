package defpackage;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class U00 {
    public int a;
    public long b;
    public Object c;
    public Object d;
    public final Object e;

    public U00(C6885qg2 c6885qg2, TimeUnit timeUnit) {
        this.a = 5;
        this.b = timeUnit.toNanos(5L);
        this.c = c6885qg2.f();
        this.d = new C8668xp0(this, AbstractC6454oy.g(new StringBuilder(), AbstractC1013Js2.g, " ConnectionPool"));
        this.e = new ConcurrentLinkedQueue();
    }

    public boolean a(W2 w2, TE1 te1, ArrayList arrayList, boolean z) {
        Iterator it = ((ConcurrentLinkedQueue) this.e).iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            WE1 we1 = (WE1) it.next();
            synchronized (we1) {
                if (z) {
                    if (!(we1.g != null)) {
                        continue;
                    }
                }
                if (we1.h(w2, arrayList)) {
                    te1.b(we1);
                    return true;
                }
            }
        }
    }

    public int b(WE1 we1, long j) {
        byte[] bArr = AbstractC1013Js2.a;
        ArrayList arrayList = we1.p;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String str = "A connection to " + we1.b.a.i + " was leaked. Did you forget to close a response body?";
                C6948qw1 c6948qw1 = C6948qw1.a;
                C6948qw1.a.j(((RE1) reference).a, str);
                arrayList.remove(i);
                we1.j = true;
                if (arrayList.isEmpty()) {
                    we1.q = j - this.b;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    public U00() {
        this.b = 0L;
        this.a = 0;
        this.e = new C3954ez();
    }
}
