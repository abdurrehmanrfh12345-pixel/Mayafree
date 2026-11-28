package defpackage;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* renamed from: l70, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5493l70 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC9036zI0 P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5493l70(InterfaceC9036zI0 interfaceC9036zI0, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(1);
        this.O = i;
        this.P = interfaceC9036zI0;
        this.Q = context;
        this.R = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                final Context context = this.Q;
                final InterfaceC1367Nd1 interfaceC1367Nd1 = this.R;
                final int i = 0;
                InterfaceC8286wI0 interfaceC8286wI0 = new InterfaceC8286wI0() { // from class: k70
                    @Override // defpackage.InterfaceC8286wI0
                    public final void w(InterfaceC9036zI0 interfaceC9036zI0, EnumC5787mI0 enumC5787mI0) {
                        Context context2 = context;
                        InterfaceC1367Nd1 interfaceC1367Nd12 = interfaceC1367Nd1;
                        switch (i) {
                            case 0:
                                if (enumC5787mI0 == EnumC5787mI0.ON_RESUME) {
                                    int i2 = AbstractC8992z70.b;
                                    if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                                        return;
                                    }
                                    interfaceC1367Nd12.setValue(Boolean.valueOf(RQ2.b(context2, "android.permission.CAMERA") == 0));
                                    return;
                                }
                                return;
                            default:
                                if (enumC5787mI0 == EnumC5787mI0.ON_RESUME) {
                                    ExecutorService executorService = XS1.b;
                                    if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                                        return;
                                    }
                                    interfaceC1367Nd12.setValue(Boolean.valueOf(RQ2.b(context2, "android.permission.CAMERA") == 0));
                                    return;
                                }
                                return;
                        }
                    }
                };
                InterfaceC9036zI0 interfaceC9036zI0 = this.P;
                interfaceC9036zI0.f().a(interfaceC8286wI0);
                return new C4215g1(interfaceC9036zI0, interfaceC8286wI0, 3);
            default:
                final Context context2 = this.Q;
                final InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
                final int i2 = 1;
                InterfaceC8286wI0 interfaceC8286wI02 = new InterfaceC8286wI0() { // from class: k70
                    @Override // defpackage.InterfaceC8286wI0
                    public final void w(InterfaceC9036zI0 interfaceC9036zI02, EnumC5787mI0 enumC5787mI0) {
                        Context context22 = context2;
                        InterfaceC1367Nd1 interfaceC1367Nd122 = interfaceC1367Nd12;
                        switch (i2) {
                            case 0:
                                if (enumC5787mI0 == EnumC5787mI0.ON_RESUME) {
                                    int i22 = AbstractC8992z70.b;
                                    if (((Boolean) interfaceC1367Nd122.getValue()).booleanValue()) {
                                        return;
                                    }
                                    interfaceC1367Nd122.setValue(Boolean.valueOf(RQ2.b(context22, "android.permission.CAMERA") == 0));
                                    return;
                                }
                                return;
                            default:
                                if (enumC5787mI0 == EnumC5787mI0.ON_RESUME) {
                                    ExecutorService executorService = XS1.b;
                                    if (((Boolean) interfaceC1367Nd122.getValue()).booleanValue()) {
                                        return;
                                    }
                                    interfaceC1367Nd122.setValue(Boolean.valueOf(RQ2.b(context22, "android.permission.CAMERA") == 0));
                                    return;
                                }
                                return;
                        }
                    }
                };
                InterfaceC9036zI0 interfaceC9036zI02 = this.P;
                interfaceC9036zI02.f().a(interfaceC8286wI02);
                return new C4215g1(interfaceC9036zI02, interfaceC8286wI02, 8);
        }
    }
}
