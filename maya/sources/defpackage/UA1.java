package defpackage;

import android.net.Uri;

/* loaded from: classes.dex */
public final class UA1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;
    public final /* synthetic */ VA1 T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UA1(String str, VA1 va1, int i, int i2, int i3, CS cs) {
        super(2, cs);
        this.S = str;
        this.T = va1;
        this.U = i;
        this.V = i2;
        this.W = i3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((UA1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        UA1 ua1 = new UA1(this.S, this.T, this.U, this.V, this.W, cs);
        ua1.R = obj;
        return ua1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String sb;
        Object rk1;
        LX2.c(obj);
        if (AbstractC2396Xa2.p(this.S)) {
            this.T.e = "empty prompt";
            return null;
        }
        byte[] b = this.T.b(this.U, this.V, this.W, this.S);
        if (b != null) {
            return b;
        }
        this.T.e = null;
        VA1 va1 = this.T;
        String str = this.S;
        int i = this.U;
        int i2 = this.V;
        int i3 = this.W;
        va1.getClass();
        String encode = Uri.encode(AbstractC1564Pa2.s0(str).toString());
        if (!AbstractC2396Xa2.p(va1.a)) {
            StringBuilder q = AbstractC5894mj.q("https://gen.pollinations.ai/image/", i, encode, "?model=flux&width=", "&height=");
            q.append(i2);
            q.append("&seed=");
            q.append(i3);
            sb = q.toString();
        } else {
            StringBuilder q2 = AbstractC5894mj.q("https://image.pollinations.ai/prompt/", i, encode, "?model=flux&width=", "&height=");
            q2.append(i2);
            q2.append("&seed=");
            q2.append(i3);
            q2.append("&nologo=true&referrer=maya-android");
            sb = q2.toString();
        }
        try {
            OJ1 oj1 = new OJ1();
            oj1.f(sb);
            oj1.c.p("User-Agent", "MayaAndroid/1.0");
            oj1.c.p("Accept", "image/*");
            if (!AbstractC2396Xa2.p(this.T.a)) {
                oj1.c.p("Authorization", "Bearer " + this.T.a);
            }
            JK1 f = this.T.c.b(oj1.a()).f();
            VA1 va12 = this.T;
            String str2 = this.S;
            int i4 = this.U;
            int i5 = this.V;
            int i6 = this.W;
            try {
                if (!f.c()) {
                    int i7 = f.Q;
                    va12.e = "HTTP " + i7 + (i7 == 429 ? " (rate limit — thoda ruko)" : "");
                    AbstractC1564Pa2.p0(40, str2);
                    PZ2.s(f, null);
                    return null;
                }
                YE1 ye1 = f.T;
                byte[] d = ye1 != null ? ye1.d() : null;
                if (d == null || d.length < 2048) {
                    va12.e = "empty/short response (" + (d != null ? d.length : 0) + " bytes)";
                    PZ2.s(f, null);
                    return null;
                }
                try {
                    AbstractC1250Ma0.n(va12.a(i4, i5, i6, str2), d);
                    rk1 = C0589Fq2.a;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                SK1.a(rk1);
                PZ2.s(f, null);
                return d;
            } finally {
            }
        } catch (Exception e) {
            VA1 va13 = this.T;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            va13.e = message;
            return null;
        }
    }
}
