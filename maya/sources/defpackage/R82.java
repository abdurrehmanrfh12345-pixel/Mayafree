package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.List;

/* loaded from: classes.dex */
public final class R82 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC3872ee1 R;
    public S82 S;
    public IW1 T;
    public int U;
    public final /* synthetic */ S82 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R82(S82 s82, CS cs) {
        super(2, cs);
        this.V = s82;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((R82) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new R82(this.V, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x007d A[Catch: all -> 0x0017, TryCatch #1 {all -> 0x0017, blocks: (B:7:0x0013, B:8:0x0075, B:10:0x007d, B:15:0x0087, B:18:0x009d, B:20:0x00b1, B:21:0x00ba, B:23:0x00c6, B:24:0x00ca, B:26:0x00ce), top: B:6:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0087 A[Catch: all -> 0x0017, TryCatch #1 {all -> 0x0017, blocks: (B:7:0x0013, B:8:0x0075, B:10:0x007d, B:15:0x0087, B:18:0x009d, B:20:0x00b1, B:21:0x00ba, B:23:0x00c6, B:24:0x00ca, B:26:0x00ce), top: B:6:0x0013 }] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC3872ee1 interfaceC3872ee1;
        S82 s82;
        InterfaceC3872ee1 interfaceC3872ee12;
        IW1 iw1;
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        try {
            if (i == 0) {
                LX2.c(obj);
                S82 s822 = this.V;
                C4625he1 c4625he1 = s822.j;
                this.R = c4625he1;
                this.S = s822;
                this.U = 1;
                if (c4625he1.d(this, null) == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC3872ee1 = c4625he1;
                s82 = s822;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    iw1 = this.T;
                    s82 = this.S;
                    interfaceC3872ee12 = this.R;
                    try {
                        LX2.c(obj);
                        str = (String) obj;
                        if (str.length() != 0) {
                            W5.c("EARS no key — platform recogniser instead");
                            s82.e = "no key";
                        } else {
                            List m = TK.m("hi-IN", "en-IN");
                            String E = iw1.E("deepgram_api_key");
                            if (E == null) {
                                E = "";
                            }
                            C5040jJ0 c5040jJ0 = new C5040jJ0();
                            c5040jJ0.add(new C5241k62(str, m, s82, 2));
                            if (E.length() > 0) {
                                c5040jJ0.add(new VZ1(2, E, s82));
                            }
                            s82.c = AbstractC4716i03.e(c5040jJ0);
                            if (!s82.d()) {
                                s82.e = "no transcriber";
                            }
                            if (s82.g) {
                                s82.b();
                            }
                        }
                        interfaceC3872ee1 = interfaceC3872ee12;
                        ((C4625he1) interfaceC3872ee1).f(null);
                        return C0589Fq2.a;
                    } catch (Throwable th) {
                        th = th;
                        ((C4625he1) interfaceC3872ee12).f(null);
                        throw th;
                    }
                }
                s82 = this.S;
                interfaceC3872ee1 = this.R;
                LX2.c(obj);
            }
            if (!s82.f && !s82.g) {
                s82.f = true;
                s82.h = SystemClock.elapsedRealtime();
                IW1 d = IW1.g.d(s82.a);
                Context context = s82.a;
                this.R = interfaceC3872ee1;
                this.S = s82;
                this.T = d;
                this.U = 2;
                Object h = KX2.h(AbstractC7349sY.b, new T82(context, null), this);
                if (h == enumC7579tT) {
                    return enumC7579tT;
                }
                iw1 = d;
                obj = h;
                interfaceC3872ee12 = interfaceC3872ee1;
                str = (String) obj;
                if (str.length() != 0) {
                }
                interfaceC3872ee1 = interfaceC3872ee12;
            }
            ((C4625he1) interfaceC3872ee1).f(null);
            return C0589Fq2.a;
        } catch (Throwable th2) {
            th = th2;
            interfaceC3872ee12 = interfaceC3872ee1;
            ((C4625he1) interfaceC3872ee12).f(null);
            throw th;
        }
    }
}
