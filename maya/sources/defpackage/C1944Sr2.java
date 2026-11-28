package defpackage;

import java.io.File;
import java.util.concurrent.CancellationException;

/* renamed from: Sr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1944Sr2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C2360Wr2 S;
    public final /* synthetic */ C0801Hr2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1944Sr2(C2360Wr2 c2360Wr2, C0801Hr2 c0801Hr2, CS cs) {
        super(2, cs);
        this.S = c2360Wr2;
        this.T = c0801Hr2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1944Sr2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1944Sr2(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        Object obj2 = FZ.a;
        C0801Hr2 c0801Hr2 = this.T;
        C2360Wr2 c2360Wr2 = this.S;
        try {
            if (i == 0) {
                LX2.c(obj);
                this.R = 1;
                obj = C2360Wr2.a(c2360Wr2, c0801Hr2, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            File file = (File) obj;
            M92 m92 = c2360Wr2.e;
            HZ hz = new HZ(file);
            m92.getClass();
            m92.j(null, hz);
            C2360Wr2.n("UPDATE auto v" + c0801Hr2.a + ": ready " + (file.length() / 1024) + " KB");
            c2360Wr2.h();
        } catch (C1009Jr2 e) {
            int i2 = c0801Hr2.a;
            String message = e.getMessage();
            StringBuilder h = AbstractC1815Rl1.h("UPDATE auto v", i2, ": failed ");
            int i3 = e.N;
            h.append(AbstractC3830eU.r(i3));
            h.append(" ");
            h.append(message);
            String sb = h.toString();
            c2360Wr2.getClass();
            C2360Wr2.n(sb);
            int C = AbstractC8195vw.C(i3);
            if (C == 3 || C == 4) {
                obj2 = new EZ(i3, e.O);
            }
            M92 m922 = c2360Wr2.e;
            m922.getClass();
            m922.j(null, obj2);
        } catch (CancellationException unused) {
            M92 m923 = c2360Wr2.e;
            m923.getClass();
            m923.j(null, obj2);
        } catch (Throwable th) {
            String str = "UPDATE auto v" + c0801Hr2.a + ": failed " + th.getClass().getSimpleName();
            c2360Wr2.getClass();
            C2360Wr2.n(str);
            M92 m924 = c2360Wr2.e;
            m924.getClass();
            m924.j(null, obj2);
        }
        return C0589Fq2.a;
    }
}
