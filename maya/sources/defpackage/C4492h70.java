package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.concurrent.ExecutorService;

/* renamed from: h70, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4492h70 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ C6264oC1 Q;
    public final /* synthetic */ ExecutorService R;
    public final /* synthetic */ int S;
    public final /* synthetic */ InterfaceC9036zI0 T;
    public final /* synthetic */ InterfaceC0543Ff0 U;
    public final /* synthetic */ InterfaceC0543Ff0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4492h70(boolean z, Context context, C6264oC1 c6264oC1, ExecutorService executorService, int i, InterfaceC9036zI0 interfaceC9036zI0, I i2, C1 c1) {
        super(1);
        this.O = z;
        this.P = context;
        this.Q = c6264oC1;
        this.R = executorService;
        this.S = i;
        this.T = interfaceC9036zI0;
        this.U = i2;
        this.V = c1;
    }

    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.Object, UG1] */
    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C9099zY c9099zY = (C9099zY) obj;
        final ?? obj2 = new Object();
        final ZB1 e = new C1322Ms0(2).e();
        C1322Ms0 c1322Ms0 = new C1322Ms0(0);
        c1322Ms0.f();
        c1322Ms0.g();
        final C1634Ps0 c = c1322Ms0.c();
        if (this.O) {
            final RunnableC3508dC b = EC1.b(this.P);
            final I i = (I) this.U;
            final C1 c1 = (C1) this.V;
            final C6264oC1 c6264oC1 = this.Q;
            final ExecutorService executorService = this.R;
            final int i2 = this.S;
            final InterfaceC9036zI0 interfaceC9036zI0 = this.T;
            final Context context = this.P;
            b.a(new Runnable() { // from class: e70
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, ny] */
                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = b;
                    UG1 ug1 = obj2;
                    ZB1 zb1 = e;
                    C6264oC1 c6264oC12 = c6264oC1;
                    C1634Ps0 c1634Ps0 = c;
                    ExecutorService executorService2 = executorService;
                    InterfaceC9036zI0 interfaceC9036zI02 = interfaceC9036zI0;
                    InterfaceC0543Ff0 interfaceC0543Ff0 = c1;
                    try {
                        EC1 ec1 = (EC1) interfaceFutureC8790yJ0.get();
                        ug1.N = ec1;
                        zb1.E(c6264oC12.getSurfaceProvider());
                        c1634Ps0.F(executorService2, new C3990f70((C1) interfaceC0543Ff0, 0));
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        int i3 = i2;
                        AbstractC9082zT2.h("The specified lens facing is invalid.", i3 != -1);
                        linkedHashSet.add(new C7532tH0(i3));
                        ?? obj3 = new Object();
                        obj3.a = linkedHashSet;
                        ec1.d(zb1, c1634Ps0);
                        ec1.a(interfaceC9036zI02, obj3, zb1, c1634Ps0);
                    } catch (Exception e2) {
                        i.l(AbstractC8320wQ2.h(context, R.string.settings_safety_capture_camera_busy, new Object[0]));
                        File file = W5.a;
                        String simpleName = e2.getClass().getSimpleName();
                        String message = e2.getMessage();
                        IB0.l("FACE capture bind failed ", simpleName, ": ", message != null ? AbstractC1564Pa2.p0(120, message) : null);
                    }
                }
            }, RQ2.c(context));
        }
        return new C4241g70(c, c9099zY, obj2, e, 0);
    }
}
