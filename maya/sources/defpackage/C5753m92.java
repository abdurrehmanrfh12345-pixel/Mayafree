package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* renamed from: m92, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5753m92 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public List R;
    public Iterator S;
    public int T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5753m92(Context context, CS cs) {
        super(2, cs);
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5753m92) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5753m92(this.U, cs);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x008f A[Catch: all -> 0x001c, CancellationException -> 0x001f, TryCatch #3 {CancellationException -> 0x001f, all -> 0x001c, blocks: (B:33:0x0017, B:7:0x002e, B:9:0x0088, B:11:0x008f, B:13:0x009d, B:25:0x00be, B:40:0x0032, B:41:0x0044, B:43:0x004c, B:46:0x0054, B:47:0x0067, B:49:0x006d, B:51:0x007b, B:55:0x0039), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00be A[SYNTHETIC] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        List list;
        Iterator it;
        C0460Ek1 f;
        ArrayList f2;
        XX1 xx1;
        C5253k92 c5253k92;
        Object h;
        int i = 4;
        int i2 = 2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i3 = this.T;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Context context = this.U;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            File file = W5.a;
            W5.c("TTS hunter-ondevice premake threw " + th.getClass().getSimpleName());
        }
        if (i3 == 0) {
            LX2.c(obj);
            this.T = 1;
            if (AbstractC4040fJ2.d(8000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    try {
                        if (i3 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        C7752u92.d.set(false);
                        return c0589Fq2;
                    } catch (Throwable th2) {
                        C7752u92.d.set(false);
                        throw th2;
                    }
                }
                it = this.S;
                list = this.R;
                LX2.c(obj);
                do {
                    CS cs = null;
                    if (!it.hasNext()) {
                        List list2 = (List) it.next();
                        C7752u92 c7752u92 = C7752u92.a;
                        if (C7752u92.c(context)) {
                            C0460Ek1 f3 = c7752u92.f(context);
                            WB0 wb0 = new WB0(list2, cs, i);
                            this.R = list;
                            this.S = it;
                            this.T = 2;
                            h = KX2.h(f3.k, new C9149zk1(f3, wb0, null), this);
                            if (h != enumC7579tT) {
                                h = c0589Fq2;
                            }
                        }
                    }
                    f = C7752u92.a.f(context);
                    f2 = Y82.f(list);
                    xx1 = new XX1(context, i2);
                    c5253k92 = C5253k92.Q;
                    this.R = null;
                    this.S = null;
                    this.T = 3;
                    if (KX2.h(f.k, new C8649xk1(f, f2, xx1, 8000L, c5253k92, null), this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    C7752u92.d.set(false);
                    return c0589Fq2;
                } while (h != enumC7579tT);
                return enumC7579tT;
            }
            LX2.c(obj);
        }
        if (C7752u92.a.g(context) && C7752u92.c(context)) {
            List b = C7752u92.b(context);
            ArrayList arrayList = new ArrayList(UK.t(b, 10));
            Iterator it2 = b.iterator();
            while (it2.hasNext()) {
                arrayList.add(Y82.c((String) it2.next()));
            }
            list = b;
            it = SK.u0(arrayList, 4, 4, true).iterator();
            do {
                CS cs2 = null;
                if (!it.hasNext()) {
                }
                f = C7752u92.a.f(context);
                f2 = Y82.f(list);
                xx1 = new XX1(context, i2);
                c5253k92 = C5253k92.Q;
                this.R = null;
                this.S = null;
                this.T = 3;
                if (KX2.h(f.k, new C8649xk1(f, f2, xx1, 8000L, c5253k92, null), this) == enumC7579tT) {
                }
                C7752u92.d.set(false);
                return c0589Fq2;
            } while (h != enumC7579tT);
            return enumC7579tT;
        }
        C7752u92.d.set(false);
        return c0589Fq2;
    }
}
