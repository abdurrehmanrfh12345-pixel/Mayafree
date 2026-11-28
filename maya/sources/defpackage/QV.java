package defpackage;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class QV implements InterfaceC8286wI0 {
    public final /* synthetic */ int N;
    public final Object O;
    public final Object P;

    public /* synthetic */ QV(int i, Object obj, Object obj2) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
    }

    @Override // defpackage.InterfaceC8286wI0
    public final void w(InterfaceC9036zI0 interfaceC9036zI0, EnumC5787mI0 enumC5787mI0) {
        switch (this.N) {
            case 0:
                int i = PV.a[enumC5787mI0.ordinal()];
                OV ov = (OV) this.O;
                switch (i) {
                    case 1:
                        ov.getClass();
                        break;
                    case 2:
                        ov.onStart(interfaceC9036zI0);
                        break;
                    case 3:
                        ov.onResume(interfaceC9036zI0);
                        break;
                    case 4:
                        ov.getClass();
                        break;
                    case 5:
                        ov.onStop(interfaceC9036zI0);
                        break;
                    case 6:
                        ov.getClass();
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                InterfaceC8286wI0 interfaceC8286wI0 = (InterfaceC8286wI0) this.P;
                if (interfaceC8286wI0 != null) {
                    interfaceC8286wI0.w(interfaceC9036zI0, enumC5787mI0);
                    return;
                }
                return;
            case 1:
                if (enumC5787mI0 == EnumC5787mI0.ON_START) {
                    ((BI0) this.O).f(this);
                    ((H50) this.P).f();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((XF) this.P).a;
                List list = (List) hashMap.get(enumC5787mI0);
                Object obj = this.O;
                XF.a(list, interfaceC9036zI0, enumC5787mI0, obj);
                XF.a((List) hashMap.get(EnumC5787mI0.ON_ANY), interfaceC9036zI0, enumC5787mI0, obj);
                return;
        }
    }

    public QV(Object obj) {
        this.N = 2;
        this.O = obj;
        ZF zf = ZF.c;
        Class<?> cls = obj.getClass();
        XF xf = (XF) zf.a.get(cls);
        this.P = xf == null ? zf.a(cls, null) : xf;
    }
}
