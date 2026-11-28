package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.getmaya.android.R;
import java.time.format.DateTimeFormatter;

/* renamed from: qe1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6876qe1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ AbstractC2054Tt0 U;
    public final /* synthetic */ InterfaceC0439Ef0 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ J92 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6876qe1(Context context, AbstractC2054Tt0 abstractC2054Tt0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Context context2, InterfaceC1367Nd1 interfaceC1367Nd14, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = abstractC2054Tt0;
        this.V = interfaceC0439Ef0;
        this.W = interfaceC1367Nd1;
        this.X = interfaceC1367Nd12;
        this.Y = interfaceC1367Nd13;
        this.Z = context2;
        this.a0 = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6876qe1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Y;
        C6876qe1 c6876qe1 = new C6876qe1(this.T, this.U, this.V, this.W, (InterfaceC1367Nd1) this.X, interfaceC1367Nd1, this.Z, this.a0, cs);
        c6876qe1.S = obj;
        return c6876qe1;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007c A[Catch: all -> 0x001e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x001e, blocks: (B:7:0x0018, B:9:0x0073, B:12:0x007c, B:16:0x008a, B:20:0x00b6, B:22:0x00bb, B:27:0x00b1, B:31:0x002d, B:33:0x0057, B:37:0x005f, B:41:0x003c, B:18:0x00a3), top: B:2:0x000e, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008a A[Catch: all -> 0x001e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x001e, blocks: (B:7:0x0018, B:9:0x0073, B:12:0x007c, B:16:0x008a, B:20:0x00b6, B:22:0x00bb, B:27:0x00b1, B:31:0x002d, B:33:0x0057, B:37:0x005f, B:41:0x003c, B:18:0x00a3), top: B:2:0x000e, inners: #0 }] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        Object e;
        Object h;
        Uri uri;
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        Object obj2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.a0;
        try {
            if (i == 0) {
                LX2.c(obj);
                interfaceC7329sT = (InterfaceC7329sT) this.S;
                Context context = this.T;
                AbstractC2054Tt0 abstractC2054Tt0 = this.U;
                InterfaceC0439Ef0 interfaceC0439Ef0 = this.V;
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
                J92 j92 = this.X;
                InterfaceC1367Nd1 interfaceC1367Nd13 = this.Y;
                this.S = interfaceC7329sT;
                this.R = 1;
                e = AbstractC8375we1.e(context, abstractC2054Tt0, interfaceC0439Ef0, interfaceC1367Nd12, (InterfaceC1367Nd1) j92, interfaceC1367Nd13, this);
                if (e == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    h = obj;
                    uri = (Uri) h;
                    InterfaceC1367Nd1 interfaceC1367Nd14 = this.Y;
                    if (uri != null) {
                        Integer num = new Integer(R.string.toolsui_images_share_failed);
                        DateTimeFormatter dateTimeFormatter = AbstractC8375we1.a;
                        interfaceC1367Nd14.setValue(num);
                        return obj2;
                    }
                    try {
                        this.Z.startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType("image/jpeg").putExtra("android.intent.extra.STREAM", uri).addFlags(1), null).addFlags(1));
                        rk1 = obj2;
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (!(!(rk1 instanceof RK1))) {
                        Integer num2 = new Integer(R.string.toolsui_images_share_failed);
                        DateTimeFormatter dateTimeFormatter2 = AbstractC8375we1.a;
                        interfaceC1367Nd14.setValue(num2);
                    }
                    return obj2;
                }
                InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) this.S;
                LX2.c(obj);
                interfaceC7329sT = interfaceC7329sT2;
                e = obj;
            }
            String str = (String) e;
            if (str == null) {
                return obj2;
            }
            LV lv = AbstractC7349sY.b;
            C6626pe1 c6626pe1 = new C6626pe1(null, this.T, str);
            this.S = interfaceC7329sT;
            this.R = 2;
            h = KX2.h(lv, c6626pe1, this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
            uri = (Uri) h;
            InterfaceC1367Nd1 interfaceC1367Nd142 = this.Y;
            if (uri != null) {
            }
        } finally {
            AbstractC8375we1.f(interfaceC1367Nd1, false);
        }
    }
}
