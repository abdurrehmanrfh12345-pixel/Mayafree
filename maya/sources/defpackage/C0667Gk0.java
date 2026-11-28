package defpackage;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.net.ssl.SSLException;

/* renamed from: Gk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0667Gk0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Object R;
    public boolean S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0667Gk0(CS cs, Context context, String str) {
        super(2, cs);
        this.U = context;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0667Gk0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0667Gk0(cs, this.U, this.V);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x017b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0160 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0161  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C1083Kk0 c1083Kk0;
        Object h;
        Object obj2;
        C9148zk0 c9148zk0;
        Object b;
        Object b2;
        boolean z;
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Context context = this.U;
        String str2 = this.V;
        try {
        } catch (Throwable th) {
            if (th instanceof CancellationException) {
                C0979Jk0.a(context, str2);
                C0979Jk0.c(str2, C0355Dk0.a);
                File file = W5.a;
                AbstractC8195vw.v("GUARDIAN model ", str2, " download cancelled");
                throw th;
            }
            C0979Jk0.a(context, str2);
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            C0979Jk0.c(str2, new C0147Bk0(((th instanceof UnknownHostException) || (th instanceof ConnectException) || (th instanceof SocketTimeoutException) || (th instanceof SSLException)) ? "No internet — try again on Wi-Fi." : message.equals("not-on-server") ? "This model is not on the server yet." : (message.equals("checksum") || AbstractC2396Xa2.u(message, "size ", false)) ? "The download was corrupted — tap Retry." : (AbstractC1564Pa2.x(message, "ENOSPC", true) || AbstractC1564Pa2.x(message, "No space", true)) ? "Not enough storage on the phone." : AbstractC2396Xa2.u(message, "HTTP ", false) ? AbstractC1815Rl1.g("The server answered ", message, " — try again later.") : AbstractC1815Rl1.g("Download failed (", th.getClass().getSimpleName(), ") — tap Retry.")));
            File file2 = W5.a;
            String simpleName = th.getClass().getSimpleName();
            String message2 = th.getMessage();
            AbstractC8195vw.y(AbstractC8195vw.o("GUARDIAN model ", str2, " download FAILED: ", simpleName, " "), message2 != null ? AbstractC1564Pa2.p0(80, message2) : null);
        }
        if (i == 0) {
            LX2.c(obj);
            C0979Jk0 c0979Jk0 = C0979Jk0.a;
            if (C0979Jk0.j(context, str2)) {
                C0979Jk0.c(str2, new C0251Ck0(new File(C0979Jk0.k(context, str2), "cohort.bin").length() + new File(C0979Jk0.k(context, str2), "model.tflite").length(), false));
                return c0589Fq2;
            }
            Long l = new Long(C0979Jk0.d(context, str2));
            if (l.longValue() <= 0) {
                l = null;
            }
            if (l != null) {
                C0979Jk0.c(str2, new C0251Ck0(l.longValue(), true));
                return c0589Fq2;
            }
            C0979Jk0.c(str2, new C0043Ak0(-1));
            c1083Kk0 = C1083Kk0.a;
            this.R = c1083Kk0;
            this.T = 1;
            h = KX2.h(AbstractC7349sY.b, new C0875Ik0(context, null), this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
        } else if (i == 1) {
            c1083Kk0 = (C1083Kk0) this.R;
            LX2.c(obj);
            h = obj;
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = this.S;
                C9148zk0 c9148zk02 = (C9148zk0) this.R;
                LX2.c(obj);
                c9148zk0 = c9148zk02;
                b2 = obj;
                boolean booleanValue = ((Boolean) b2).booleanValue();
                C0979Jk0 c0979Jk02 = C0979Jk0.a;
                AbstractC1250Ma0.o(C0979Jk0.l(context, str2), c9148zk0.g);
                I72.g.f(str2);
                synchronized (QO1.d) {
                    QO1.f.remove(str2);
                    QO1.g.remove(str2);
                }
                C0979Jk0.c(str2, new C0251Ck0(new File(C0979Jk0.k(context, str2), "cohort.bin").length() + new File(C0979Jk0.k(context, str2), "model.tflite").length(), false));
                File file3 = W5.a;
                if (z) {
                    str = "GUARDIAN model " + str2 + " downloaded " + ((int) (((c9148zk0.e + c9148zk0.f) + 524288) / 1048576)) + " MB";
                } else if (booleanValue) {
                    str = "GUARDIAN model " + str2 + " put back: the model file was already on the phone, only its cohort was fetched";
                } else {
                    str = "GUARDIAN model " + str2 + " put back from the files already on the phone, nothing fetched";
                }
                W5.c(str);
                return c0589Fq2;
            }
            C9148zk0 c9148zk03 = (C9148zk0) this.R;
            LX2.c(obj);
            c9148zk0 = c9148zk03;
            b = obj;
            boolean booleanValue2 = ((Boolean) b).booleanValue();
            C0979Jk0 c0979Jk03 = C0979Jk0.a;
            String str3 = c9148zk0.d;
            File file4 = new File(C0979Jk0.k(context, str2), "cohort.bin");
            long j = c9148zk0.f;
            String str4 = c9148zk0.h;
            C0551Fh0 c0551Fh0 = C0551Fh0.c0;
            this.R = c9148zk0;
            this.S = booleanValue2;
            this.T = 3;
            b2 = C0979Jk0.b(str3, file4, j, str4, c0551Fh0, this);
            if (b2 != enumC7579tT) {
                return enumC7579tT;
            }
            z = booleanValue2;
            boolean booleanValue3 = ((Boolean) b2).booleanValue();
            C0979Jk0 c0979Jk022 = C0979Jk0.a;
            AbstractC1250Ma0.o(C0979Jk0.l(context, str2), c9148zk0.g);
            I72.g.f(str2);
            synchronized (QO1.d) {
            }
        }
        c1083Kk0.getClass();
        Iterator it = ((List) h).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (TX2.b(((C9148zk0) obj2).a, str2)) {
                break;
            }
        }
        C9148zk0 c9148zk04 = (C9148zk0) obj2;
        if (c9148zk04 == null) {
            throw new IOException("not-on-server");
        }
        C0979Jk0 c0979Jk04 = C0979Jk0.a;
        File k = C0979Jk0.k(context, str2);
        if (!k.isDirectory() && !k.mkdirs()) {
            throw new IOException("mkdir");
        }
        C0979Jk0.l(context, str2).delete();
        String str5 = c9148zk04.c;
        File file5 = new File(C0979Jk0.k(context, str2), "model.tflite");
        long j2 = c9148zk04.e;
        String str6 = c9148zk04.g;
        J8 j8 = new J8(str2, 12);
        this.R = c9148zk04;
        this.T = 2;
        c9148zk0 = c9148zk04;
        b = C0979Jk0.b(str5, file5, j2, str6, j8, this);
        if (b == enumC7579tT) {
            return enumC7579tT;
        }
        boolean booleanValue22 = ((Boolean) b).booleanValue();
        C0979Jk0 c0979Jk032 = C0979Jk0.a;
        String str32 = c9148zk0.d;
        File file42 = new File(C0979Jk0.k(context, str2), "cohort.bin");
        long j3 = c9148zk0.f;
        String str42 = c9148zk0.h;
        C0551Fh0 c0551Fh02 = C0551Fh0.c0;
        this.R = c9148zk0;
        this.S = booleanValue22;
        this.T = 3;
        b2 = C0979Jk0.b(str32, file42, j3, str42, c0551Fh02, this);
        if (b2 != enumC7579tT) {
        }
    }
}
