package defpackage;

import android.os.SystemClock;
import java.util.List;

/* renamed from: Lx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1239Lx1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ C0204By1 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1239Lx1(C0204By1 c0204By1, int i, String str) {
        super(0);
        this.P = c0204By1;
        this.Q = i;
        this.R = str;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        String str = this.R;
        int i = this.Q;
        C0204By1 c0204By1 = this.P;
        switch (this.O) {
            case 0:
                c0204By1.w(new C7326sS0(SystemClock.elapsedRealtime(), i, str));
                return c0204By1.w(new C6827qS0(str, new C6255oA0("unknown_game"), Integer.valueOf(i)));
            default:
                AbstractC2825aT0 abstractC2825aT0 = (AbstractC2825aT0) c0204By1.n.getValue();
                if (abstractC2825aT0.a()) {
                    if ((abstractC2825aT0 instanceof WS0 ? ((WS0) abstractC2825aT0).c : abstractC2825aT0 instanceof YS0 ? ((YS0) abstractC2825aT0).f : 2) != i) {
                        c0204By1.w(C7076rS0.d);
                        C3271cF1 c3271cF1 = c0204By1.E;
                        if (c3271cF1 != null && c0204By1.F) {
                            try {
                                int incrementAndGet = c0204By1.S.incrementAndGet();
                                List list = C2954az1.a;
                                c3271cF1.j(C2954az1.o(incrementAndGet));
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
                return Boolean.valueOf(!TX2.b((AbstractC2825aT0) c0204By1.n.getValue(), c0204By1.w(new C7326sS0(SystemClock.elapsedRealtime(), i, str))));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1239Lx1(C0204By1 c0204By1, String str, int i) {
        super(0);
        this.P = c0204By1;
        this.R = str;
        this.Q = i;
    }
}
