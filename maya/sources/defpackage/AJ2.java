package defpackage;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.google.android.gms.common.internal.a;

/* loaded from: classes.dex */
public final class AJ2 extends ZH2 {
    public final /* synthetic */ a a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AJ2(a aVar, Looper looper) {
        super(looper, 3);
        this.a = aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r0 == 5) goto L18;
     */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleMessage(Message message) {
        Object obj;
        if (this.a.v.get() != message.arg1) {
            int i = message.what;
            if (i == 2 || i == 1 || i == 7) {
                AbstractC4036fI2 abstractC4036fI2 = (AbstractC4036fI2) message.obj;
                abstractC4036fI2.getClass();
                abstractC4036fI2.d();
                return;
            }
            return;
        }
        int i2 = message.what;
        if (i2 != 1 && i2 != 7) {
            if (i2 == 4) {
                this.a.getClass();
            }
        }
        if (!this.a.f()) {
            AbstractC4036fI2 abstractC4036fI22 = (AbstractC4036fI2) message.obj;
            abstractC4036fI22.getClass();
            abstractC4036fI22.d();
            return;
        }
        int i3 = message.what;
        if (i3 == 4) {
            a aVar = this.a;
            aVar.s = new C8313wP(message.arg2);
            if (!aVar.t && !TextUtils.isEmpty(aVar.r()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(aVar.r());
                    a aVar2 = this.a;
                    if (!aVar2.t) {
                        aVar2.v(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            a aVar3 = this.a;
            C8313wP c8313wP = aVar3.s;
            if (c8313wP == null) {
                c8313wP = new C8313wP(8);
            }
            aVar3.i.c(c8313wP);
            this.a.getClass();
            System.currentTimeMillis();
            return;
        }
        if (i3 == 5) {
            a aVar4 = this.a;
            C8313wP c8313wP2 = aVar4.s;
            if (c8313wP2 == null) {
                c8313wP2 = new C8313wP(8);
            }
            aVar4.i.c(c8313wP2);
            this.a.getClass();
            System.currentTimeMillis();
            return;
        }
        if (i3 == 3) {
            Object obj2 = message.obj;
            this.a.i.c(new C8313wP(message.arg2, obj2 instanceof PendingIntent ? (PendingIntent) obj2 : null));
            this.a.getClass();
            System.currentTimeMillis();
            return;
        }
        if (i3 == 6) {
            this.a.v(5, null);
            C1121Kt2 c1121Kt2 = this.a.n;
            if (c1121Kt2 != null) {
                ((InterfaceC0351Dj0) c1121Kt2.N).a(message.arg2);
            }
            this.a.getClass();
            System.currentTimeMillis();
            a.u(this.a, 5, 1, null);
            return;
        }
        if (i3 == 2 && !this.a.a()) {
            AbstractC4036fI2 abstractC4036fI23 = (AbstractC4036fI2) message.obj;
            abstractC4036fI23.getClass();
            abstractC4036fI23.d();
            return;
        }
        int i4 = message.what;
        if (i4 != 2 && i4 != 1 && i4 != 7) {
            new Exception();
            return;
        }
        AbstractC4036fI2 abstractC4036fI24 = (AbstractC4036fI2) message.obj;
        synchronized (abstractC4036fI24) {
            try {
                obj = abstractC4036fI24.a;
                if (abstractC4036fI24.b) {
                    abstractC4036fI24.toString();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            abstractC4036fI24.a();
        }
        synchronized (abstractC4036fI24) {
            abstractC4036fI24.b = true;
        }
        abstractC4036fI24.d();
    }
}
