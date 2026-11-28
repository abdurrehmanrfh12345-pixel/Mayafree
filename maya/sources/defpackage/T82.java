package defpackage;

import android.content.Context;
import java.io.File;

/* loaded from: classes.dex */
public final class T82 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T82(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((T82) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new T82(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        String g = IW1.g.d(this.R).g();
        if (g.length() > 0) {
            return g;
        }
        long currentTimeMillis = System.currentTimeMillis();
        String str = K03.a;
        if (str.length() > 0 && currentTimeMillis - K03.b < 300000) {
            return str;
        }
        AbstractC2482Xw0 o = C2586Yw0.o(1, 300000L);
        if (o instanceof C2378Ww0) {
            C2378Ww0 c2378Ww0 = (C2378Ww0) o;
            K03.a = c2378Ww0.a;
            K03.b = currentTimeMillis;
            return c2378Ww0.a;
        }
        if (!(o instanceof C2274Vw0)) {
            throw new RuntimeException();
        }
        File file = W5.a;
        C2274Vw0 c2274Vw0 = (C2274Vw0) o;
        String str2 = c2274Vw0.a;
        String str3 = c2274Vw0.b;
        if (str3.length() == 0) {
            str3 = "(no reason given)";
        }
        W5.c("TTS no key — relay " + str2 + " " + ((Object) str3));
        return "";
    }
}
