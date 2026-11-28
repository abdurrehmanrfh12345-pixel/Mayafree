package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: j32, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4978j32 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2258Vs0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4978j32(C2258Vs0 c2258Vs0, CS cs) {
        super(2, cs);
        this.R = c2258Vs0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4978j32) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4978j32(this.R, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x019f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Socket socket;
        C3976f32 d;
        Object obj2 = "STARTTLS";
        LX2.c(obj);
        C2258Vs0 c2258Vs0 = this.R;
        String c = ((L20) c2258Vs0.O).c();
        L20 l20 = (L20) c2258Vs0.O;
        int d2 = l20.d();
        if (AbstractC2396Xa2.p(c)) {
            return new C3976f32("SMTP host set nahi hai — Settings → Email me address aur app password bharo.", true);
        }
        SSLSocket sSLSocket = null;
        try {
            try {
                try {
                    if (l20.d() == 465) {
                        SSLSocket sSLSocket2 = (SSLSocket) SSLSocketFactory.getDefault().createSocket();
                        sSLSocket2.connect(new InetSocketAddress(c, d2), 15000);
                        sSLSocket2.setSoTimeout(30000);
                        sSLSocket2.startHandshake();
                        try {
                            boolean l = C2258Vs0.l(c2258Vs0, c, sSLSocket2);
                            socket = sSLSocket2;
                            if (!l) {
                                obj2 = C2258Vs0.g(c2258Vs0, c);
                                sSLSocket2.close();
                                return obj2;
                            }
                        } catch (Exception e) {
                            e = e;
                            sSLSocket = sSLSocket2;
                            e.getMessage();
                            C3976f32 c3976f32 = new C3976f32("Mail server se baat nahi ho payi (" + e.getClass().getSimpleName() + ": " + e.getMessage() + "). Internet check karo, ya Settings → Email me host/port dekho.", false);
                            if (sSLSocket != null) {
                            }
                            return c3976f32;
                        } catch (Throwable th) {
                            th = th;
                            sSLSocket = sSLSocket2;
                            if (sSLSocket != null) {
                            }
                            throw th;
                        }
                    } else {
                        Socket socket2 = new Socket();
                        socket2.connect(new InetSocketAddress(c, d2), 15000);
                        socket2.setSoTimeout(30000);
                        socket = socket2;
                    }
                    Socket socket3 = socket;
                    InputStream inputStream = socket3.getInputStream();
                    Charset charset = StandardCharsets.UTF_8;
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, charset));
                    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(socket3.getOutputStream(), charset);
                    C3976f32 s = C2258Vs0.s(bufferedReader, 220);
                    if (s != null) {
                        socket3.close();
                        return s;
                    }
                    String i = C2258Vs0.i(c2258Vs0, bufferedReader, outputStreamWriter);
                    if (i == null) {
                        obj2 = new C3976f32(c.concat(" ne EHLO accept nahi kiya — host/port galat lag raha hai (Settings → Email)."), false);
                    } else {
                        if (!(l20.d() == 465)) {
                            if (AbstractC1564Pa2.x(i, "STARTTLS", true)) {
                                d = C2258Vs0.q(bufferedReader, outputStreamWriter, "STARTTLS", 220);
                                if (d == null) {
                                    SSLSocket sSLSocket3 = (SSLSocket) ((SSLSocketFactory) SSLSocketFactory.getDefault()).createSocket(socket3, c, d2, true);
                                    sSLSocket3.setSoTimeout(30000);
                                    sSLSocket3.startHandshake();
                                    try {
                                        if (C2258Vs0.l(c2258Vs0, c, sSLSocket3)) {
                                            bufferedReader = new BufferedReader(new InputStreamReader(sSLSocket3.getInputStream(), charset));
                                            outputStreamWriter = new OutputStreamWriter(sSLSocket3.getOutputStream(), charset);
                                            i = C2258Vs0.i(c2258Vs0, bufferedReader, outputStreamWriter);
                                            if (i == null) {
                                                obj2 = new C3976f32(c.concat(" ne EHLO accept nahi kiya — host/port galat lag raha hai (Settings → Email)."), false);
                                            } else {
                                                socket3 = sSLSocket3;
                                            }
                                        } else {
                                            obj2 = C2258Vs0.g(c2258Vs0, c);
                                        }
                                        sSLSocket3.close();
                                        return obj2;
                                    } catch (Exception e2) {
                                        e = e2;
                                        sSLSocket = sSLSocket3;
                                        e.getMessage();
                                        C3976f32 c3976f322 = new C3976f32("Mail server se baat nahi ho payi (" + e.getClass().getSimpleName() + ": " + e.getMessage() + "). Internet check karo, ya Settings → Email me host/port dekho.", false);
                                        if (sSLSocket != null) {
                                            try {
                                                sSLSocket.close();
                                            } catch (Throwable unused) {
                                            }
                                        }
                                        return c3976f322;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        sSLSocket = sSLSocket3;
                                        if (sSLSocket != null) {
                                            try {
                                                sSLSocket.close();
                                            } catch (Throwable unused2) {
                                            }
                                        }
                                        throw th;
                                    }
                                }
                                socket3.close();
                                return d;
                            }
                            obj2 = new C3976f32(c + ":" + d2 + " pe TLS available nahi hai — Maya bina encryption password nahi bhejegi. Settings → Email me port 465 try karo.", true);
                        }
                        d = C2258Vs0.d(c2258Vs0, bufferedReader, outputStreamWriter, i);
                        if (d != null) {
                            socket3.close();
                            return d;
                        }
                        obj2 = new C4227g32("verified");
                        try {
                            C2258Vs0.A(outputStreamWriter, "QUIT");
                        } catch (Throwable unused3) {
                        }
                    }
                    socket3.close();
                    return obj2;
                } catch (Throwable unused4) {
                    return obj2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
