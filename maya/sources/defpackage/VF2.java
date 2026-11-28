package defpackage;

import android.content.Context;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public final class VF2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C6986r52 T;
    public final /* synthetic */ C6986r52 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ C6986r52 W;
    public final /* synthetic */ C6986r52 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VF2(C6986r52 c6986r52, C6986r52 c6986r522, Context context, C6986r52 c6986r523, C6986r52 c6986r524, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, CS cs) {
        super(2, cs);
        this.T = c6986r52;
        this.U = c6986r522;
        this.V = context;
        this.W = c6986r523;
        this.X = c6986r524;
        this.Y = interfaceC1367Nd1;
        this.Z = interfaceC1367Nd12;
        this.a0 = interfaceC1367Nd13;
        this.b0 = interfaceC1367Nd14;
        this.c0 = interfaceC1367Nd15;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((VF2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        VF2 vf2 = new VF2(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, cs);
        vf2.S = obj;
        return vf2;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x008c  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C7420sp2 c7420sp2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        Context context = this.V;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            LV lv = AbstractC7349sY.b;
            UF2 uf2 = new UF2(context, null);
            this.S = interfaceC7329sT;
            this.R = 1;
            obj = KX2.h(lv, uf2, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                c7420sp2 = (C7420sp2) obj;
                if (c7420sp2 != null) {
                    C6986r52 c6986r52 = this.T;
                    c6986r52.clear();
                    c6986r52.addAll((Collection) c7420sp2.N);
                    C6986r52 c6986r522 = this.U;
                    c6986r522.clear();
                    c6986r522.addAll((Collection) c7420sp2.O);
                    this.b0.setValue(Integer.valueOf(((Number) c7420sp2.P).intValue()));
                }
                this.c0.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        List list = (List) obj;
        if (list != null) {
            this.Y.setValue((UC1) list.get(0));
            C6986r52 c6986r523 = this.W;
            c6986r523.clear();
            c6986r523.addAll((List) list.get(1));
            C6986r52 c6986r524 = this.X;
            c6986r524.clear();
            c6986r524.addAll((List) list.get(2));
            this.Z.setValue((Boolean) list.get(3));
        }
        LV lv2 = AbstractC7349sY.b;
        TF2 tf2 = new TF2(null, this.a0, context);
        this.S = null;
        this.R = 2;
        obj = KX2.h(lv2, tf2, this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        c7420sp2 = (C7420sp2) obj;
        if (c7420sp2 != null) {
        }
        this.c0.setValue(Boolean.TRUE);
        return C0589Fq2.a;
    }
}
