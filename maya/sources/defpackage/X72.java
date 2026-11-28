package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class X72 {
    public InterfaceC0543Ff0 c;
    public boolean d;
    public volatile int f;
    public volatile int g;
    public final AtomicInteger a = new AtomicInteger(0);
    public final ArrayList b = new ArrayList();
    public final NL e = AbstractC6717q03.a();

    public final E03 a(C7241s7 c7241s7) {
        synchronized (this) {
            if (!this.a.compareAndSet(0, 1)) {
                return V72.a;
            }
            StringBuilder sb = new StringBuilder();
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                sb.append(str);
                this.f++;
                if (!((Boolean) c7241s7.l(str)).booleanValue()) {
                    this.d = true;
                    this.b.clear();
                    return new W72(sb.toString());
                }
            }
            this.b.clear();
            this.c = c7241s7;
            return V72.b;
        }
    }
}
