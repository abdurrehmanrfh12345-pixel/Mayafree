package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: h40, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4480h40 implements S30, InterfaceC3888ei1 {
    public final LinkedHashMap N = new LinkedHashMap();
    public EnumC2361Ws O = EnumC2361Ws.O;
    public final ArrayList P = new ArrayList();
    public final /* synthetic */ C5731m40 Q;

    public C4480h40(C5731m40 c5731m40) {
        this.Q = c5731m40;
    }

    public final void a(boolean z) {
        EnumC2361Ws enumC2361Ws = EnumC2361Ws.O;
        EnumC2361Ws enumC2361Ws2 = z ? EnumC2361Ws.N : enumC2361Ws;
        if (this.O == enumC2361Ws2) {
            return;
        }
        this.O = enumC2361Ws2;
        if (enumC2361Ws2 == enumC2361Ws) {
            ArrayList arrayList = this.P;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceFutureC8790yJ0) it.next()).cancel(true);
            }
            arrayList.clear();
        }
        for (Map.Entry entry : this.N.entrySet()) {
            try {
                ((Executor) entry.getValue()).execute(new D7(26, entry, enumC2361Ws2));
            } catch (RejectedExecutionException unused) {
                String str = this.Q.a;
            }
        }
    }

    @Override // defpackage.InterfaceC3888ei1
    public final InterfaceFutureC8790yJ0 b() {
        return AbstractC4853iY2.b(new C3727e40(this, 0));
    }

    @Override // defpackage.InterfaceC3888ei1
    public final void c(Executor executor, InterfaceC3638di1 interfaceC3638di1) {
        this.Q.h.execute(new RunnableC3221c3(this, interfaceC3638di1, executor, 11));
    }

    @Override // defpackage.InterfaceC3888ei1
    public final void d(InterfaceC3638di1 interfaceC3638di1) {
        this.Q.h.execute(new D7(28, this, interfaceC3638di1));
    }
}
