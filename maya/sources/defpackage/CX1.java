package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class CX1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Context R;
    public LinkedHashMap S;
    public Iterator T;
    public LinkedHashMap U;
    public Object V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ Context Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CX1(Context context, CS cs) {
        super(2, cs);
        this.Y = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((CX1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        CX1 cx1 = new CX1(this.Y, cs);
        cx1.X = obj;
        return cx1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0097 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0078 -> B:7:0x0079). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        LinkedHashMap linkedHashMap;
        Iterator c2957b0;
        InterfaceC7329sT interfaceC7329sT;
        Context context;
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.W;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) this.X;
            C2980b50 c2980b50 = EnumC4949ix0.b0;
            int e = CP0.e(UK.t(c2980b50, 10));
            if (e < 16) {
                e = 16;
            }
            linkedHashMap = new LinkedHashMap(e);
            c2957b0 = new C2957b0(c2980b50, 0);
            interfaceC7329sT = interfaceC7329sT2;
            context = this.Y;
            if (c2957b0.hasNext()) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = this.V;
            linkedHashMap = this.U;
            c2957b0 = this.T;
            LinkedHashMap linkedHashMap2 = this.S;
            context = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.X;
            try {
                LX2.c(obj);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            rk1 = (Boolean) obj;
            rk1.getClass();
            Object obj3 = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj3;
            }
            linkedHashMap.put(obj2, (Boolean) rk1);
            linkedHashMap = linkedHashMap2;
            if (c2957b0.hasNext()) {
                obj2 = c2957b0.next();
                EnumC4949ix0 enumC4949ix0 = (EnumC4949ix0) obj2;
                try {
                } catch (Throwable th2) {
                    linkedHashMap2 = linkedHashMap;
                    rk1 = new RK1(th2);
                }
                AS as = FX1.a;
                this.X = interfaceC7329sT;
                this.R = context;
                this.S = linkedHashMap;
                this.T = c2957b0;
                this.U = linkedHashMap;
                this.V = obj2;
                this.W = 1;
                obj = KX2.h(AbstractC7349sY.b, new BX1(context, enumC4949ix0, null), this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                linkedHashMap2 = linkedHashMap;
                rk1 = (Boolean) obj;
                rk1.getClass();
                Object obj32 = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                }
                linkedHashMap.put(obj2, (Boolean) rk1);
                linkedHashMap = linkedHashMap2;
                if (c2957b0.hasNext()) {
                    return linkedHashMap;
                }
            }
        }
    }
}
