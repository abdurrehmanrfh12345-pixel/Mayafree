package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* renamed from: o41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6232o41 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC0543Ff0 Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6232o41(U41 u41, W7 w7, boolean z, C2258Vs0 c2258Vs0, C4230g41 c4230g41, String str, String str2, List list) {
        super(1);
        this.R = u41;
        this.S = w7;
        this.P = z;
        this.T = c2258Vs0;
        this.Q = c4230g41;
        this.U = str;
        this.V = str2;
        this.W = list;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, UG1] */
    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                X7 x7 = (X7) obj;
                C4230g41 c4230g41 = (C4230g41) this.Q;
                C3233c6 c3233c6 = x7.a;
                return new C8231w41((U41) this.R, x7.g(), x7, (W7) this.S, c3233c6, this.P, (C2258Vs0) this.T, c4230g41, (String) this.U, (String) this.V, (List) this.W);
            default:
                C9099zY c9099zY = (C9099zY) obj;
                final ?? obj2 = new Object();
                final ZB1 e = new C1322Ms0(2).e();
                C1322Ms0 c1322Ms0 = new C1322Ms0(0);
                c1322Ms0.f();
                c1322Ms0.g();
                final C1634Ps0 c = c1322Ms0.c();
                C1322Ms0 c1322Ms02 = new C1322Ms0(1);
                c1322Ms02.b.p(C3931et0.O, 1);
                final C3680dt0 d = c1322Ms02.d();
                boolean z = this.P;
                InterfaceC0543Ff0 interfaceC0543Ff0 = this.Q;
                if (z) {
                    final RunnableC3508dC b = EC1.b((Context) this.R);
                    final PS1 ps1 = (PS1) interfaceC0543Ff0;
                    final PS1 ps12 = (PS1) ((InterfaceC0543Ff0) this.V);
                    final C6916qo1 c6916qo1 = (C6916qo1) ((InterfaceC0543Ff0) this.W);
                    final C6264oC1 c6264oC1 = (C6264oC1) this.S;
                    final ExecutorService executorService = (ExecutorService) this.T;
                    final InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) this.U;
                    final Context context = (Context) this.R;
                    b.a(new Runnable() { // from class: KS1
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, ny] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = b;
                            UG1 ug1 = obj2;
                            ZB1 zb1 = e;
                            C6264oC1 c6264oC12 = c6264oC1;
                            C1634Ps0 c1634Ps0 = c;
                            ExecutorService executorService2 = executorService;
                            C3680dt0 c3680dt0 = d;
                            InterfaceC9036zI0 interfaceC9036zI02 = interfaceC9036zI0;
                            InterfaceC0543Ff0 interfaceC0543Ff02 = ps1;
                            InterfaceC0543Ff0 interfaceC0543Ff03 = c6916qo1;
                            try {
                                EC1 ec1 = (EC1) interfaceFutureC8790yJ0.get();
                                ug1.N = ec1;
                                zb1.E(c6264oC12.getSurfaceProvider());
                                c1634Ps0.F(executorService2, new C3990f70((C6916qo1) interfaceC0543Ff03, 3));
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                linkedHashSet.add(new C7532tH0(0));
                                ?? obj3 = new Object();
                                obj3.a = linkedHashSet;
                                ec1.d(zb1, c1634Ps0, c3680dt0);
                                ec1.a(interfaceC9036zI02, obj3, zb1, c1634Ps0, c3680dt0);
                                interfaceC0543Ff02.l(c3680dt0);
                            } catch (Exception e2) {
                                ps12.l(AbstractC8320wQ2.h(context, R.string.settings_safety_capture_camera_busy, new Object[0]));
                                File file = W5.a;
                                String simpleName = e2.getClass().getSimpleName();
                                String message = e2.getMessage();
                                IB0.l("SELFIE bind failed ", simpleName, ": ", message != null ? AbstractC1564Pa2.p0(120, message) : null);
                            }
                        }
                    }, RQ2.c(context));
                }
                return new LS1((PS1) interfaceC0543Ff0, c, c9099zY, obj2, e, d);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6232o41(boolean z, Context context, C6264oC1 c6264oC1, ExecutorService executorService, InterfaceC9036zI0 interfaceC9036zI0, PS1 ps1, PS1 ps12, C6916qo1 c6916qo1) {
        super(1);
        this.P = z;
        this.R = context;
        this.S = c6264oC1;
        this.T = executorService;
        this.U = interfaceC9036zI0;
        this.Q = ps1;
        this.V = ps12;
        this.W = c6916qo1;
    }
}
