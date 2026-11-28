package defpackage;

import android.content.Context;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* renamed from: km1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5408km1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ C5908mm1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5408km1(Context context, C5908mm1 c5908mm1, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = c5908mm1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5408km1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5408km1 c5408km1 = new C5408km1(this.S, this.T, cs);
        c5408km1.R = obj;
        return c5408km1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        int i = 0;
        LX2.c(obj);
        Context context = this.S;
        C5908mm1 c5908mm1 = this.T;
        try {
            InputStream open = context.getAssets().open("licences/" + c5908mm1.b);
            try {
                byte[] g = TX2.g(open);
                PZ2.s(open, null);
                rk1 = new String(g, GC.a);
            } finally {
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) != null) {
            return C8794yK0.a;
        }
        List list = AbstractC6908qm1.a;
        List d0 = AbstractC1564Pa2.d0(AbstractC2396Xa2.s((String) rk1, "\r\n", "\n", false), new char[]{'\n'}, 0, 6);
        ArrayList arrayList = new ArrayList((d0.size() / 40) + 1);
        while (i < d0.size()) {
            int min = Math.min(i + 40, d0.size());
            int min2 = Math.min(80 + i, d0.size());
            while (min < min2 && (!AbstractC2396Xa2.p((CharSequence) d0.get(min - 1)))) {
                min++;
            }
            arrayList.add(SK.R(d0.subList(i, min), "\n", null, null, null, 62));
            i = min;
        }
        return new AK0(arrayList);
    }
}
