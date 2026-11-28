package defpackage;

import android.content.Context;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: Lu0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1226Lu0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1226Lu0(CS cs, Context context, boolean z) {
        super(2, cs);
        this.U = z;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1226Lu0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1226Lu0 c1226Lu0 = new C1226Lu0(cs, this.V, this.U);
        c1226Lu0.T = obj;
        return c1226Lu0;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00ab A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00cc -> B:6:0x001a). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        int i;
        Object rk1;
        long[] jArr;
        boolean z;
        long[] jArr2;
        int i2;
        Object h;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i3 = this.S;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Context context = this.V;
        if (i3 == 0) {
            LX2.c(obj);
            C5744m71 c5744m71 = C2586Yw0.a;
            if (!C2586Yw0.a()) {
                return c0589Fq2;
            }
            i = 0;
            try {
                List list = AbstractC3184bu0.i(context).b;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (!AbstractC3184bu0.a.contains(((C2262Vt0) it.next()).a)) {
                            z = true;
                            break;
                        }
                    }
                }
                z = false;
                rk1 = Boolean.valueOf(z);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj2;
            }
            if (!((Boolean) rk1).booleanValue()) {
                return c0589Fq2;
            }
            jArr = this.U ? C1538Ou0.e : new long[0];
            C1538Ou0 c1538Ou0 = C1538Ou0.a;
            this.T = jArr;
            this.R = i;
            this.S = 1;
            h = KX2.h(AbstractC7349sY.b, new C1330Mu0(context, null), this);
            if (h == enumC7579tT) {
            }
        } else {
            if (i3 == 1) {
                i2 = this.R;
                jArr2 = (long[]) this.T;
                LX2.c(obj);
                if (TX2.b((AbstractC1019Ju0) obj, C0603Fu0.a)) {
                }
                return c0589Fq2;
            }
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = this.R;
            jArr2 = (long[]) this.T;
            LX2.c(obj);
            i = i4;
            jArr = jArr2;
            C1538Ou0 c1538Ou02 = C1538Ou0.a;
            this.T = jArr;
            this.R = i;
            this.S = 1;
            h = KX2.h(AbstractC7349sY.b, new C1330Mu0(context, null), this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
            long[] jArr3 = jArr;
            i2 = i;
            obj = h;
            jArr2 = jArr3;
            if (TX2.b((AbstractC1019Ju0) obj, C0603Fu0.a) || i2 >= jArr2.length) {
                return c0589Fq2;
            }
            i = i2 + 1;
            long j = jArr2[i2];
            this.T = jArr2;
            this.R = i;
            this.S = 2;
            if (AbstractC4040fJ2.d(j, this) == enumC7579tT) {
                return enumC7579tT;
            }
            jArr = jArr2;
            C1538Ou0 c1538Ou022 = C1538Ou0.a;
            this.T = jArr;
            this.R = i;
            this.S = 1;
            h = KX2.h(AbstractC7349sY.b, new C1330Mu0(context, null), this);
            if (h == enumC7579tT) {
            }
        }
    }
}
