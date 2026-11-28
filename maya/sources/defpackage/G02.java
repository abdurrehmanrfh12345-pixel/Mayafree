package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class G02 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Iterator R;
    public int S;
    public final /* synthetic */ List T;
    public final /* synthetic */ B02 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G02(ArrayList arrayList, B02 b02, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        super(2, cs);
        this.T = arrayList;
        this.U = b02;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
        this.X = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((G02) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new G02((ArrayList) this.T, this.U, this.V, this.W, this.X, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0055  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004e -> B:5:0x0051). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Iterator it;
        boolean hasNext;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        B02 b02 = this.U;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.V;
        if (i == 0) {
            LX2.c(obj);
            interfaceC1367Nd1.setValue(null);
            it = this.T.iterator();
            hasNext = it.hasNext();
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
            if (hasNext) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.R;
            LX2.c(obj);
            String str = (String) obj;
            if (str != null) {
                interfaceC1367Nd1.setValue(str);
            }
            this.X.setValue(b02.a());
            hasNext = it.hasNext();
            InterfaceC1367Nd1 interfaceC1367Nd122 = this.W;
            if (hasNext) {
                TB tb = (TB) it.next();
                interfaceC1367Nd122.setValue(tb.a);
                this.R = it;
                this.S = 1;
                b02.getClass();
                obj = KX2.h(AbstractC7349sY.b, new C7965v02(b02, tb, null), this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                String str2 = (String) obj;
                if (str2 != null) {
                }
                this.X.setValue(b02.a());
                hasNext = it.hasNext();
                InterfaceC1367Nd1 interfaceC1367Nd1222 = this.W;
                if (hasNext) {
                    interfaceC1367Nd1222.setValue(null);
                    return C0589Fq2.a;
                }
            }
        }
    }
}
