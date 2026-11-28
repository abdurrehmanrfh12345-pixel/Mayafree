package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* renamed from: zu2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9190zu2 implements InterfaceC3638di1 {
    public final /* synthetic */ C0397Du2 a;

    public C9190zu2(C0397Du2 c0397Du2) {
        this.a = c0397Du2;
    }

    @Override // defpackage.InterfaceC3638di1
    public final void a(Throwable th) {
    }

    @Override // defpackage.InterfaceC3638di1
    public final void b(Object obj) {
        C0982Jl c0982Jl = (C0982Jl) obj;
        if (c0982Jl == null) {
            throw new IllegalArgumentException("StreamInfo can't be null");
        }
        C0397Du2 c0397Du2 = this.a;
        if (c0397Du2.s == 3) {
            return;
        }
        Objects.toString(c0397Du2.o);
        c0982Jl.toString();
        C0982Jl c0982Jl2 = c0397Du2.o;
        c0397Du2.o = c0982Jl;
        C1086Kl c1086Kl = c0397Du2.g;
        c1086Kl.getClass();
        int i = c0982Jl2.a;
        Set set = C0982Jl.e;
        boolean contains = set.contains(Integer.valueOf(i));
        int i2 = c0982Jl.a;
        if ((!contains && !set.contains(Integer.valueOf(i2)) && i != i2) || (c0397Du2.x && c0982Jl2.c != null && c0982Jl.c == null)) {
            String e = c0397Du2.e();
            C0501Eu2 c0501Eu2 = (C0501Eu2) c0397Du2.f;
            C1086Kl c1086Kl2 = c0397Du2.g;
            c1086Kl2.getClass();
            c0397Du2.I(e, c0501Eu2, c1086Kl2);
            return;
        }
        int i3 = c0982Jl2.a;
        if ((i3 != -1 && i2 == -1) || (i3 == -1 && i2 != -1)) {
            c0397Du2.E(c0397Du2.p, c0982Jl, c1086Kl);
            c0397Du2.B(c0397Du2.p.d());
            c0397Du2.o();
        } else if (c0982Jl2.b != c0982Jl.b) {
            c0397Du2.E(c0397Du2.p, c0982Jl, c1086Kl);
            c0397Du2.B(c0397Du2.p.d());
            Iterator it = c0397Du2.a.iterator();
            while (it.hasNext()) {
                ((InterfaceC1030Jx) it.next()).n(c0397Du2);
            }
        }
    }
}
