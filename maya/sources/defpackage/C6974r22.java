package defpackage;

import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: r22, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6974r22 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Iterator R;
    public C8970z12 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C2723a32 V;
    public final /* synthetic */ Set W;
    public final /* synthetic */ long X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6974r22(C2723a32 c2723a32, ConcurrentHashMap.KeySetView keySetView, long j, CS cs) {
        super(2, cs);
        this.V = c2723a32;
        this.W = keySetView;
        this.X = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6974r22) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6974r22 c6974r22 = new C6974r22(this.V, (ConcurrentHashMap.KeySetView) this.W, this.X, cs);
        c6974r22.U = obj;
        return c6974r22;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00da -> B:9:0x004d). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        Iterator it;
        C8970z12 c8970z12;
        Iterator it2;
        InterfaceC7329sT interfaceC7329sT2;
        Object rk1;
        C7164ro0 c7164ro0;
        Object obj2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        C2723a32 c2723a32 = this.V;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT3 = (InterfaceC7329sT) this.U;
            C3160bo0 c3160bo0 = C2723a32.I;
            if (c2723a32.F()) {
                interfaceC7329sT = interfaceC7329sT3;
                it = c2723a32.b.b().iterator();
            }
            C3160bo0 c3160bo02 = C2723a32.I;
            c2723a32.G();
            return C0589Fq2.a;
        }
        if (i == 1) {
            c8970z12 = this.S;
            it = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.U;
            try {
                LX2.c(obj);
                obj2 = obj;
            } catch (Throwable th) {
                it2 = it;
                interfaceC7329sT2 = interfaceC7329sT;
                rk1 = new RK1(th);
            }
            rk1 = (C7164ro0) obj2;
            it2 = it;
            interfaceC7329sT2 = interfaceC7329sT;
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            c7164ro0 = (C7164ro0) rk1;
            if (c7164ro0 == null) {
                String str = c8970z12.a;
                C3160bo0 c3160bo03 = C2723a32.I;
                c2723a32.a(str, c8970z12.e, c7164ro0);
                C2723a32 c2723a322 = this.V;
                String str2 = c8970z12.a;
                String str3 = c8970z12.e;
                String str4 = c8970z12.h;
                this.U = interfaceC7329sT2;
                this.R = it2;
                this.S = null;
                this.T = 2;
                if (c2723a322.v(str2, str3, c7164ro0, str4, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                String str5 = c8970z12.a;
                C3160bo0 c3160bo04 = C2723a32.I;
                c2723a32.E(str5, false);
            }
            it = it2;
            interfaceC7329sT = interfaceC7329sT2;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Iterator it3 = this.R;
            InterfaceC7329sT interfaceC7329sT4 = (InterfaceC7329sT) this.U;
            try {
                LX2.c(obj);
            } catch (Throwable unused) {
            }
            it = it3;
            interfaceC7329sT = interfaceC7329sT4;
        }
        while (it.hasNext()) {
            c8970z12 = (C8970z12) it.next();
            String lowerCase = c8970z12.a.toLowerCase(Locale.ROOT);
            Long l = (Long) c2723a32.n.get(lowerCase);
            if (!this.W.contains(lowerCase) && (l == null || l.longValue() < this.X)) {
                if (!AbstractC2396Xa2.p(c8970z12.e)) {
                    this.U = interfaceC7329sT;
                    this.R = it;
                    this.S = c8970z12;
                    this.T = 1;
                    obj2 = c2723a32.q(c8970z12, this);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    rk1 = (C7164ro0) obj2;
                    it2 = it;
                    interfaceC7329sT2 = interfaceC7329sT;
                    if (rk1 instanceof RK1) {
                    }
                    c7164ro0 = (C7164ro0) rk1;
                    if (c7164ro0 == null) {
                    }
                    it = it2;
                    interfaceC7329sT = interfaceC7329sT2;
                    while (it.hasNext()) {
                    }
                }
            }
        }
        C3160bo0 c3160bo022 = C2723a32.I;
        c2723a32.G();
        return C0589Fq2.a;
    }
}
