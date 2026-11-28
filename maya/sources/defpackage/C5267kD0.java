package defpackage;

import java.net.InetSocketAddress;
import java.net.Socket;
import javax.net.SocketFactory;

/* renamed from: kD0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5267kD0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public BT1 R;
    public String S;
    public SocketFactory T;
    public int U;
    public int V;
    public int W;
    public final /* synthetic */ BT1 X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ int a0;
    public final /* synthetic */ SocketFactory b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5267kD0(ET1 et1, String str, int i, int i2, SocketFactory socketFactory, CS cs) {
        super(2, cs);
        this.X = et1;
        this.Y = str;
        this.Z = i;
        this.a0 = i2;
        this.b0 = socketFactory;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5267kD0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5267kD0((ET1) this.X, this.Y, this.Z, this.a0, this.b0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        SocketFactory socketFactory;
        int i;
        int i2;
        BT1 bt1;
        Socket createSocket;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i3 = this.W;
        if (i3 == 0) {
            LX2.c(obj);
            BT1 bt12 = this.X;
            this.R = bt12;
            str = this.Y;
            this.S = str;
            SocketFactory socketFactory2 = this.b0;
            this.T = socketFactory2;
            int i4 = this.Z;
            this.U = i4;
            int i5 = this.a0;
            this.V = i5;
            this.W = 1;
            ET1 et1 = (ET1) bt12;
            if (et1.a(this) == enumC7579tT) {
                return enumC7579tT;
            }
            socketFactory = socketFactory2;
            i = i4;
            i2 = i5;
            bt1 = et1;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = this.V;
            i = this.U;
            socketFactory = this.T;
            str = this.S;
            bt1 = this.R;
            LX2.c(obj);
        }
        if (socketFactory != null) {
            try {
                createSocket = socketFactory.createSocket();
            } catch (Exception unused) {
                str = null;
            } catch (Throwable th) {
                ((ET1) bt1).c();
                throw th;
            }
        } else {
            createSocket = null;
        }
        if (createSocket == null) {
            createSocket = new Socket();
        }
        try {
            createSocket.connect(new InetSocketAddress(str, i), i2);
            PZ2.s(createSocket, null);
            ((ET1) bt1).c();
            return str;
        } finally {
        }
    }
}
