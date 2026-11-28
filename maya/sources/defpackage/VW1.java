package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class VW1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public EnumC4949ix0 R;
    public Map S;
    public InterfaceC1367Nd1 T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ EnumC4949ix0 X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VW1(Context context, EnumC4949ix0 enumC4949ix0, boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.W = context;
        this.X = enumC4949ix0;
        this.Y = z;
        this.Z = interfaceC1367Nd1;
        this.a0 = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((VW1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        VW1 vw1 = new VW1(this.W, this.X, this.Y, this.Z, this.a0, cs);
        vw1.V = obj;
        return vw1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0081 A[Catch: all -> 0x0094, TryCatch #1 {all -> 0x0094, blocks: (B:17:0x002f, B:18:0x007b, B:20:0x0081, B:21:0x008f, B:28:0x0086, B:33:0x0054), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0086 A[Catch: all -> 0x0094, TryCatch #1 {all -> 0x0094, blocks: (B:17:0x002f, B:18:0x007b, B:20:0x0081, B:21:0x008f, B:28:0x0086, B:33:0x0054), top: B:2:0x000c }] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        EnumC4949ix0 enumC4949ix0;
        Map map;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        Object h;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        Map map2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        Object obj2 = this.U;
        EnumC4949ix0 enumC4949ix02 = this.X;
        Context context = this.W;
        if (obj2 == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.V;
            AS as = FX1.a;
            boolean z = this.Y;
            this.V = interfaceC7329sT;
            this.U = 1;
            obj2 = interfaceC7329sT;
            if (FX1.a(context, enumC4949ix02, z, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (obj2 != 1) {
                if (obj2 != 2) {
                    if (obj2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC1367Nd12 = (InterfaceC1367Nd1) this.V;
                    LX2.c(obj);
                    float f = AbstractC2842aX1.a;
                    interfaceC1367Nd12.setValue((Map) obj);
                    return C0589Fq2.a;
                }
                interfaceC1367Nd1 = this.T;
                map = this.S;
                enumC4949ix0 = this.R;
                LX2.c(obj);
                if (map.isEmpty()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                    linkedHashMap.put(enumC4949ix0, obj);
                    map2 = linkedHashMap;
                } else {
                    map2 = Collections.singletonMap(enumC4949ix0, obj);
                }
                float f2 = AbstractC2842aX1.a;
                interfaceC1367Nd1.setValue(map2);
                InterfaceC1367Nd1 interfaceC1367Nd13 = this.a0;
                this.V = interfaceC1367Nd13;
                this.R = null;
                this.S = null;
                this.T = null;
                this.U = 3;
                h = KX2.h(AbstractC7349sY.b, new LX1(context, null), this);
                if (h != enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC1367Nd12 = interfaceC1367Nd13;
                obj = h;
                float f3 = AbstractC2842aX1.a;
                interfaceC1367Nd12.setValue((Map) obj);
                return C0589Fq2.a;
            }
            InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) this.V;
            LX2.c(obj);
            obj2 = interfaceC7329sT2;
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = this.Z;
        float f4 = AbstractC2842aX1.a;
        Map map3 = (Map) interfaceC1367Nd14.getValue();
        AS as2 = FX1.a;
        this.V = obj2;
        this.R = enumC4949ix02;
        this.S = map3;
        this.T = interfaceC1367Nd14;
        this.U = 2;
        Object h2 = KX2.h(AbstractC7349sY.b, new BX1(context, enumC4949ix02, null), this);
        if (h2 == enumC7579tT) {
            return enumC7579tT;
        }
        enumC4949ix0 = enumC4949ix02;
        map = map3;
        interfaceC1367Nd1 = interfaceC1367Nd14;
        obj = h2;
        if (map.isEmpty()) {
        }
        float f22 = AbstractC2842aX1.a;
        interfaceC1367Nd1.setValue(map2);
        InterfaceC1367Nd1 interfaceC1367Nd132 = this.a0;
        this.V = interfaceC1367Nd132;
        this.R = null;
        this.S = null;
        this.T = null;
        this.U = 3;
        h = KX2.h(AbstractC7349sY.b, new LX1(context, null), this);
        if (h != enumC7579tT) {
        }
    }
}
