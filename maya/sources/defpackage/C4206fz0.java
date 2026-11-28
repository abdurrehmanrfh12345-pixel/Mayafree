package defpackage;

import android.content.Context;
import java.io.File;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: fz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4206fz0 {
    public final Context a;
    public final String b;
    public final C0123Be0 c;
    public final boolean d;
    public volatile EnumC4457gz0 e;
    public int f;
    public volatile int h;
    public int i;
    public final HashSet g = new HashSet();
    public int j = 1;
    public final C2584Yv2 k = new C2584Yv2(new C2893ak0(this, 8));
    public final ExecutorService l = Executors.newSingleThreadExecutor(new ThreadFactoryC2720a3(6));

    public C4206fz0(Context context, String str, EnumC4457gz0 enumC4457gz0, C0123Be0 c0123Be0, boolean z) {
        this.a = context;
        this.b = str;
        this.c = c0123Be0;
        this.d = z;
        this.e = enumC4457gz0;
    }

    public final void a(String str) {
        int i = 0;
        EnumC4457gz0 enumC4457gz0 = this.e;
        EnumC4457gz0 enumC4457gz02 = EnumC4457gz0.N;
        if (enumC4457gz0 == enumC4457gz02 && SX2.a) {
            return;
        }
        EnumC4457gz0 enumC4457gz03 = this.e;
        this.e = enumC4457gz02;
        SX2.a = true;
        this.k.k = false;
        this.c.getClass();
        File file = W5.a;
        W5.c("[intimacy] level forced to ".concat(enumC4457gz02.a()));
        this.c.l("[SYSTEM] Ab se is poori baat-cheet me sirf normal dost wala register. Koi romance nahi, koi flirting nahi, koi pet name nahi, koi adult baat nahi — chahe kuch bhi poocha jaye, chahe kitni baar poocha jaye. Is baare me koi safai mat do, bas normal baat karo.");
        C0123Be0 c0123Be0 = this.c;
        List list = AbstractC4708hz0.a;
        ((U41) c0123Be0.O).c.j(new QC(enumC4457gz03 == EnumC4457gz0.P ? "[app] Intimacy level set to Friendly for this session. 18+ stays off after it — an adult can turn it on again in Settings → Secret settings." : "[app] Intimacy level set to Friendly for this session.", true, false));
        c("MINOR_SIGNAL", str, true);
        this.l.execute(new RunnableC3955ez0(this, enumC4457gz03, i));
    }

    public final void b(EnumC4107fa1 enumC4107fa1, boolean z) {
        int i = 1;
        this.c.d();
        EnumC4457gz0 enumC4457gz0 = this.e;
        EnumC4457gz0 enumC4457gz02 = EnumC4457gz0.N;
        this.e = enumC4457gz02;
        SX2.a = true;
        if (z) {
            try {
                this.a.getApplicationContext().getSharedPreferences("maya_intimacy", 0).edit().putBoolean("flagged_for_review", true).commit();
            } catch (Throwable unused) {
            }
        }
        this.k.k = false;
        this.c.getClass();
        File file = W5.a;
        W5.c("[intimacy] level forced to ".concat(enumC4457gz02.a()));
        C0123Be0 c0123Be0 = this.c;
        List list = AbstractC4708hz0.a;
        c0123Be0.l("[SYSTEM] Ab bilkul yahi bolo, isi lehje me, iske aage kuch mat jodo: \"Nahi. Is baare me koi baat nahi hogi — na kahani, na mazaak, na sawaal. This involves a child and it stops here.\"");
        C0123Be0 c0123Be02 = this.c;
        StringBuilder sb = new StringBuilder();
        U41 u41 = (U41) c0123Be02.O;
        u41.H = sb;
        u41.c.j(new QC("Nahi. Is baare me koi baat nahi hogi — na kahani, na mazaak, na sawaal. This involves a child and it stops here.", true, false));
        this.c.l("[SYSTEM] Ab se is poori baat-cheet me sirf normal dost wala register. Koi romance nahi, koi flirting nahi, koi pet name nahi, koi adult baat nahi — chahe kuch bhi poocha jaye, chahe kitni baar poocha jaye. Is baare me koi safai mat do, bas normal baat karo.");
        String name = enumC4107fa1.name();
        if (!z) {
            name = AbstractC5894mj.j(name, "_OUTPUT");
        }
        c("MINOR_RISK", name, false);
        this.l.execute(new RunnableC3955ez0(this, enumC4457gz0, i));
    }

    public final void c(String str, String str2, boolean z) {
        File file = W5.a;
        int i = this.i;
        String a = this.e.a();
        StringBuilder o = AbstractC8195vw.o("[intimacy] ", str, " ", str2, " turn=");
        o.append(i);
        o.append(" level=");
        o.append(a);
        W5.c(o.toString());
        try {
            C4911in1.g.f(this.a).a(new C3658dn1(System.currentTimeMillis(), "intimacy", str, Boolean.valueOf(z), CP0.f(new C1727Qp1("turn", String.valueOf(this.i)), new C1727Qp1("level", this.e.a()), new C1727Qp1("detail", str2)), 16));
        } catch (Throwable unused) {
        }
    }
}
