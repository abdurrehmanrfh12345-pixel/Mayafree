package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import java.io.File;
import java.util.Locale;
import java.util.Set;

/* renamed from: si2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7392si2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7392si2(Context context, Context context2, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = context2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7392si2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7392si2(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        Object rk12;
        File externalFilesDir;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i != 0) {
            if (i == 1) {
                LX2.c(obj);
            }
            if (i == 2) {
                LX2.c(obj);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        C7892ui2 c7892ui2 = C7892ui2.a;
        Context context = this.S;
        c7892ui2.g(context);
        M92 m92 = C7892ui2.c;
        AbstractC5643li2 abstractC5643li2 = (AbstractC5643li2) m92.getValue();
        if (abstractC5643li2 instanceof C4391gi2) {
            return c0589Fq2;
        }
        if (abstractC5643li2 instanceof C5393ki2 ? true : abstractC5643li2 instanceof C5142ji2) {
            C2646Zl0 c2646Zl0 = AbstractC5315kP0.a;
            C7142ri2 c7142ri2 = new C7142ri2(context, this.T, null);
            this.R = 1;
            return KX2.h(c2646Zl0, c7142ri2, this) == enumC7579tT ? enumC7579tT : c0589Fq2;
        }
        C4892ii2 c4892ii2 = C4892ii2.a;
        m92.getClass();
        m92.j(null, c4892ii2);
        this.R = 2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            OJ1 oj1 = new OJ1();
            oj1.f("https://api.github.com/repos/HunterisLive-1/Turmux-setup/releases/latest");
            oj1.c.p("Accept", "application/vnd.github+json");
            oj1.c.p("User-Agent", "Maya-Android");
            JK1 f = ((C0868Ii1) C7892ui2.i.getValue()).b(oj1.a()).f();
            try {
                if (f.c()) {
                    Set set = AbstractC5893mi2.a;
                    YE1 ye1 = f.T;
                    String y = ye1 != null ? ye1.y() : null;
                    if (y == null) {
                        y = "";
                    }
                    rk1 = AbstractC5893mi2.a(y);
                } else {
                    rk1 = null;
                }
                PZ2.s(f, null);
            } finally {
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        boolean z = rk1 instanceof RK1;
        if (z) {
            rk1 = null;
        }
        C3889ei2 c3889ei2 = (C3889ei2) rk1;
        M92 m922 = C7892ui2.c;
        if (c3889ei2 == null) {
            int i2 = z ? 1 : 2;
            File file = W5.a;
            StringBuilder n = AbstractC8195vw.n("TERMUX get find -> ", AbstractC2628Zg2.n(i2).toLowerCase(Locale.ROOT), " in ", SystemClock.elapsedRealtime() - elapsedRealtime);
            n.append("ms");
            W5.c(n.toString());
            C4642hi2 c4642hi2 = new C4642hi2(i2);
            m922.getClass();
            m922.j(null, c4642hi2);
        } else {
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    externalFilesDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                } else {
                    externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
                    if (externalFilesDir == null) {
                        externalFilesDir = context.getFilesDir();
                    }
                }
                if (!externalFilesDir.exists()) {
                    externalFilesDir = Environment.getExternalStorageDirectory();
                }
                rk12 = Long.valueOf(new StatFs(externalFilesDir.getPath()).getAvailableBytes());
            } catch (Throwable th2) {
                rk12 = new RK1(th2);
            }
            if (rk12 instanceof RK1) {
                rk12 = Long.MAX_VALUE;
            }
            if (((Number) rk12).longValue() < Math.max(136314880L, c3889ei2.b + 16777216)) {
                W5.c("TERMUX get find -> no_space");
                C4642hi2 c4642hi22 = new C4642hi2(4);
                m922.getClass();
                m922.j(null, c4642hi22);
            } else {
                c7892ui2.d(context, c3889ei2, (C1727Qp1) SK.K(c3889ei2.a()));
            }
        }
        return c0589Fq2 == enumC7579tT ? enumC7579tT : c0589Fq2;
    }
}
