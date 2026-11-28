package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: Ot0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1534Ot0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public List R;
    public Iterator S;
    public C5188ju0 T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ String W;
    public final /* synthetic */ C1742Qt0 X;
    public final /* synthetic */ C6216o02 Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1534Ot0(String str, C1742Qt0 c1742Qt0, C6216o02 c6216o02, int i, CS cs) {
        super(2, cs);
        this.W = str;
        this.X = c1742Qt0;
        this.Y = c6216o02;
        this.Z = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1534Ot0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1534Ot0 c1534Ot0 = new C1534Ot0(this.W, this.X, this.Y, this.Z, cs);
        c1534Ot0.V = obj;
        return c1534Ot0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00a2 -> B:7:0x00a5). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Iterator it;
        InterfaceC7329sT interfaceC7329sT;
        List list;
        Object rk1;
        Bitmap bitmap;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        C1742Qt0 c1742Qt0 = this.X;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) this.V;
            if (AbstractC2396Xa2.p(this.W)) {
                return new C1119Kt0("prompt khaali hai");
            }
            ArrayList arrayList = new ArrayList();
            it = c1742Qt0.j().iterator();
            interfaceC7329sT = interfaceC7329sT2;
            list = arrayList;
            while (it.hasNext()) {
            }
            if (!list.isEmpty()) {
            }
            C5744m71 c5744m71 = C1742Qt0.d;
            c1742Qt0.getClass();
            return new C1119Kt0(r14);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C5188ju0 c5188ju0 = this.T;
        it = this.S;
        list = this.R;
        interfaceC7329sT = (InterfaceC7329sT) this.V;
        try {
            LX2.c(obj);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        rk1 = (AbstractC1015Jt0) obj;
        Throwable a = SK1.a(rk1);
        if (a != null) {
            String message = a.getMessage();
            if (message == null) {
                message = a.getClass().getSimpleName();
            }
            rk1 = new C0807Ht0(message, false);
        }
        AbstractC1015Jt0 abstractC1015Jt0 = (AbstractC1015Jt0) rk1;
        if (abstractC1015Jt0 instanceof C0911It0) {
            if (abstractC1015Jt0 instanceof C0807Ht0) {
                C0807Ht0 c0807Ht0 = (C0807Ht0) abstractC1015Jt0;
                if (c0807Ht0.b) {
                    String str = c5188ju0.a;
                    c1742Qt0.getClass();
                    C1742Qt0.e.put(str, Long.valueOf(System.currentTimeMillis() + 90000));
                }
                StringBuilder i2 = AbstractC1815Rl1.i(c5188ju0.b, ": ");
                i2.append(c0807Ht0.a);
                list.add(i2.toString());
            }
            while (it.hasNext()) {
                c5188ju0 = (C5188ju0) it.next();
                String str2 = c5188ju0.a;
                c1742Qt0.getClass();
                long b = C1742Qt0.b(str2);
                if (b > 0) {
                    list.add(c5188ju0.b + ": rate limit (" + (b / 1000) + "s baaki)");
                } else {
                    C1742Qt0 c1742Qt02 = this.X;
                    String str3 = this.W;
                    C6216o02 c6216o02 = this.Y;
                    int i3 = this.Z;
                    this.V = interfaceC7329sT;
                    this.R = list;
                    this.S = it;
                    this.T = c5188ju0;
                    this.U = 1;
                    obj = C1742Qt0.a(c1742Qt02, c5188ju0, str3, c6216o02, i3, this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    rk1 = (AbstractC1015Jt0) obj;
                    Throwable a2 = SK1.a(rk1);
                    if (a2 != null) {
                    }
                    AbstractC1015Jt0 abstractC1015Jt02 = (AbstractC1015Jt0) rk1;
                    if (abstractC1015Jt02 instanceof C0911It0) {
                        byte[] bArr = ((C0911It0) abstractC1015Jt02).a;
                        try {
                            bitmap = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                        } catch (Throwable unused) {
                            bitmap = null;
                        }
                        C6216o02 c6216o022 = this.Y;
                        if (bitmap != null) {
                            try {
                                Bitmap c = RU2.c(bitmap, c6216o022);
                                byte[] b2 = RU2.b(c);
                                if (c != bitmap) {
                                    c.recycle();
                                }
                                bitmap.recycle();
                                if (b2 != null) {
                                    bArr = b2;
                                }
                            } catch (Throwable unused2) {
                            }
                        }
                        C5744m71 c5744m712 = C1742Qt0.d;
                        c1742Qt0.getClass();
                        return new C1222Lt0(bArr, c6216o022, c5188ju0.b);
                    }
                }
            }
            String R = !list.isEmpty() ? "koi image provider set nahi hai" : SK.R(list, "; ", null, null, null, 62);
            C5744m71 c5744m713 = C1742Qt0.d;
            c1742Qt0.getClass();
            return new C1119Kt0(R);
        }
    }
}
