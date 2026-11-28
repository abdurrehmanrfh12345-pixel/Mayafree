package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: i32, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4729i32 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ List R;
    public final /* synthetic */ C2258Vs0 S;
    public final /* synthetic */ List T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4729i32(List list, C2258Vs0 c2258Vs0, List list2, String str, String str2, CS cs) {
        super(2, cs);
        this.R = list;
        this.S = c2258Vs0;
        this.T = list2;
        this.U = str;
        this.V = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4729i32) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4729i32(this.R, this.S, this.T, this.U, this.V, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0283 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        SSLSocket sSLSocket;
        SSLSocket sSLSocket2;
        C3976f32 c3976f32;
        BufferedReader bufferedReader;
        Charset charset;
        OutputStreamWriter outputStreamWriter;
        C3976f32 s;
        Object obj2 = ">";
        LX2.c(obj);
        List list = this.R;
        if (list.isEmpty()) {
            return new C3976f32("Koi valid email address nahi mila.", true);
        }
        UUID randomUUID = UUID.randomUUID();
        C2258Vs0 c2258Vs0 = this.S;
        String str = randomUUID + "@" + AbstractC1564Pa2.h0(((L20) c2258Vs0.O).a, '@', "maya.local");
        List list2 = this.T;
        String str2 = this.U;
        String str3 = this.V;
        L20 l20 = (L20) c2258Vs0.O;
        String c = l20.c();
        int d = l20.d();
        try {
            if (AbstractC2396Xa2.p(c)) {
                return new C3976f32("SMTP host set nahi hai — Settings → Email me address aur app password bharo.", true);
            }
            try {
                try {
                    if (l20.d() == 465) {
                        sSLSocket2 = (SSLSocket) SSLSocketFactory.getDefault().createSocket();
                        sSLSocket2.connect(new InetSocketAddress(c, d), 15000);
                        sSLSocket2.setSoTimeout(30000);
                        sSLSocket2.startHandshake();
                        try {
                            if (!C2258Vs0.l(c2258Vs0, c, sSLSocket2)) {
                                C2258Vs0.g(c2258Vs0, c);
                                sSLSocket2.close();
                            }
                        } catch (Exception e) {
                            e = e;
                            e.getMessage();
                            c3976f32 = new C3976f32("Mail server se baat nahi ho payi (" + e.getClass().getSimpleName() + ": " + e.getMessage() + "). Internet check karo, ya Settings → Email me host/port dekho.", false);
                            if (sSLSocket2 != null) {
                                try {
                                    sSLSocket2.close();
                                } catch (Throwable unused) {
                                }
                            }
                            return c3976f32;
                        }
                    } else {
                        Socket socket = new Socket();
                        socket.connect(new InetSocketAddress(c, d), 15000);
                        socket.setSoTimeout(30000);
                        sSLSocket2 = socket;
                    }
                    InputStream inputStream = sSLSocket2.getInputStream();
                    charset = StandardCharsets.UTF_8;
                    bufferedReader = new BufferedReader(new InputStreamReader(inputStream, charset));
                    outputStreamWriter = new OutputStreamWriter(sSLSocket2.getOutputStream(), charset);
                    s = C2258Vs0.s(bufferedReader, 220);
                } catch (Throwable unused2) {
                    return obj2;
                }
            } catch (Exception e2) {
                e = e2;
                sSLSocket2 = null;
            } catch (Throwable th) {
                th = th;
                sSLSocket = null;
            }
            if (s != null) {
                sSLSocket2.close();
                return s;
            }
            String i = C2258Vs0.i(c2258Vs0, bufferedReader, outputStreamWriter);
            if (i == null) {
                new C3976f32(c.concat(" ne EHLO accept nahi kiya — host/port galat lag raha hai (Settings → Email)."), false);
            } else {
                if (!(l20.d() == 465)) {
                    if (AbstractC1564Pa2.x(i, "STARTTLS", true)) {
                        c3976f32 = C2258Vs0.q(bufferedReader, outputStreamWriter, "STARTTLS", 220);
                        if (c3976f32 != null) {
                            sSLSocket2.close();
                            return c3976f32;
                        }
                        SSLSocket sSLSocket3 = (SSLSocket) ((SSLSocketFactory) SSLSocketFactory.getDefault()).createSocket((Socket) sSLSocket2, c, d, true);
                        sSLSocket3.setSoTimeout(30000);
                        sSLSocket3.startHandshake();
                        try {
                            if (C2258Vs0.l(c2258Vs0, c, sSLSocket3)) {
                                bufferedReader = new BufferedReader(new InputStreamReader(sSLSocket3.getInputStream(), charset));
                                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(sSLSocket3.getOutputStream(), charset);
                                i = C2258Vs0.i(c2258Vs0, bufferedReader, outputStreamWriter2);
                                if (i == null) {
                                    obj2 = new C3976f32(c.concat(" ne EHLO accept nahi kiya — host/port galat lag raha hai (Settings → Email)."), false);
                                } else {
                                    sSLSocket2 = sSLSocket3;
                                    outputStreamWriter = outputStreamWriter2;
                                }
                            } else {
                                obj2 = C2258Vs0.g(c2258Vs0, c);
                            }
                            sSLSocket3.close();
                            return obj2;
                        } catch (Exception e3) {
                            e = e3;
                            sSLSocket2 = sSLSocket3;
                            e.getMessage();
                            c3976f32 = new C3976f32("Mail server se baat nahi ho payi (" + e.getClass().getSimpleName() + ": " + e.getMessage() + "). Internet check karo, ya Settings → Email me host/port dekho.", false);
                            if (sSLSocket2 != null) {
                            }
                            return c3976f32;
                        } catch (Throwable th2) {
                            th = th2;
                            sSLSocket = sSLSocket3;
                            if (sSLSocket != null) {
                                try {
                                    sSLSocket.close();
                                } catch (Throwable unused3) {
                                }
                            }
                            throw th;
                        }
                    }
                    new C3976f32(c + ":" + d + " pe TLS available nahi hai — Maya bina encryption password nahi bhejegi. Settings → Email me port 465 try karo.", true);
                }
                BufferedReader bufferedReader2 = bufferedReader;
                C3976f32 d2 = C2258Vs0.d(c2258Vs0, bufferedReader2, outputStreamWriter, i);
                if (d2 != null) {
                    sSLSocket2.close();
                    return d2;
                }
                if (C2258Vs0.q(bufferedReader2, outputStreamWriter, "MAIL FROM:<" + l20.a + ">", 250) == null) {
                    Iterator it = SK.d0(list2, list).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (C2258Vs0.q(bufferedReader2, outputStreamWriter, "RCPT TO:<" + ((String) it.next()) + ">", 250, 251) != null) {
                                break;
                            }
                        } else if (C2258Vs0.q(bufferedReader2, outputStreamWriter, "DATA", 354) == null) {
                            DateTimeFormatter dateTimeFormatter = V91.a;
                            outputStreamWriter.write(V91.b(l20.a, l20.a(), list, list2, str2, str3, str));
                            outputStreamWriter.write(".\r\n");
                            outputStreamWriter.flush();
                            if (C2258Vs0.s(bufferedReader2, 250) == null) {
                                new C4227g32(str);
                            }
                        }
                    }
                }
                try {
                    C2258Vs0.A(outputStreamWriter, "QUIT");
                } catch (Throwable unused4) {
                }
            }
            sSLSocket2.close();
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
