package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.getmaya.android.R;

/* renamed from: qu0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6939qu0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ IW1 T;
    public final /* synthetic */ C6675pq2 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6939qu0(Context context, IW1 iw1, C6675pq2 c6675pq2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = iw1;
        this.U = c6675pq2;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
        this.X = interfaceC1367Nd13;
        this.Y = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6939qu0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6939qu0(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            IW1 iw1 = this.T;
            C1742Qt0 c1742Qt0 = new C1742Qt0(this.S, iw1.d(), iw1.g());
            C6216o02 c6216o02 = C1642Pu0.c;
            this.R = 1;
            obj = C1742Qt0.i(c1742Qt0, "A simple flat illustration of a blue paper aeroplane on a cream background", c6216o02, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        AbstractC1326Mt0 abstractC1326Mt0 = (AbstractC1326Mt0) obj;
        boolean z = abstractC1326Mt0 instanceof C1222Lt0;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.W;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
        if (z) {
            interfaceC1367Nd12.setValue(Boolean.TRUE);
            C1222Lt0 c1222Lt0 = (C1222Lt0) abstractC1326Mt0;
            interfaceC1367Nd1.setValue(this.U.a(new Object[]{c1222Lt0.c, c1222Lt0.b.a()}, R.string.settings_voice_images_worked));
            byte[] bArr = c1222Lt0.a;
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            this.X.setValue(decodeByteArray != null ? new C4109fb(decodeByteArray) : null);
        } else if (abstractC1326Mt0 instanceof C1119Kt0) {
            interfaceC1367Nd12.setValue(Boolean.FALSE);
            interfaceC1367Nd1.setValue(((C1119Kt0) abstractC1326Mt0).a);
        }
        this.Y.setValue(Boolean.FALSE);
        return C0589Fq2.a;
    }
}
